# My_Java_Lessons.Section11 用户界面与Swing程序设计 - 知识总结

## 📖 章节概述

本章主要介绍 Java 中的 Swing 图形用户界面（GUI）程序设计，包括 Swing 概述、常用窗体、布局管理器、面板、标签与图标、文本组件、按钮组件、列表组件和事件监听器。通过本章的学习，你将掌握如何使用 Swing 组件构建图形用户界面，理解布局管理器的作用，以及熟练使用事件监听器处理用户交互。

---

## ⚠️ Swing 编程重要规范

> **在开始学习 Swing 之前，必须先了解以下核心规范。** 违反这些规范是 Swing 编程中最常见也最难以排查的 Bug 来源。

### 1. 线程安全：EDT（事件分发线程）

Swing 采用**单线程模型**，所有与界面相关的操作都必须在 EDT（Event Dispatch Thread，事件分发线程）上执行，否则会导致线程安全问题。

**规范要求**：

```java
// ✅ 正确做法：在 EDT 线程中创建和操作 GUI
SwingUtilities.invokeLater(() -> {
    JFrame frame = new JFrame("示例窗口");
    frame.setSize(400, 300);
    frame.setVisible(true);
});

// ❌ 错误做法：在主线程直接创建 GUI
public static void main(String[] args) {
    JFrame frame = new JFrame("示例窗口");  // 可能导致界面异常
    frame.setVisible(true);
}
```

**不遵守 EDT 规范可能出现的问题**：

| 问题 | 表现 |
|------|------|
| 界面显示不完整 | 窗口空白或部分组件不显示 |
| 偶发性崩溃 | 难以复现的 Bug |
| 事件处理异常 | 按钮点击无响应 |
| 组件状态不同步 | 数据与界面不一致 |

**EDT 工作流程**：

```mermaid
sequenceDiagram
    participant Main as 主线程
    participant EDT as EDT 线程

    Main->>Main: 程序启动 (main 方法)
    Main->>EDT: SwingUtilities.invokeLater()
    Note over EDT: 将任务提交到 EDT 队列
    Main-->>Main: main() 结束
    EDT->>EDT: 创建窗口
    EDT->>EDT: 添加组件
    EDT->>EDT: 显示界面
    EDT->>EDT: 处理用户事件
    Note over EDT: 持续监听并处理事件
```

**EDT 相关工具方法**：

| 方法 | 说明 |
|------|------|
| `SwingUtilities.invokeLater(Runnable)` | 将任务异步提交到 EDT 队列，不阻塞当前线程 |
| `SwingUtilities.invokeAndWait(Runnable)` | 将任务同步提交到 EDT 队列，阻塞当前线程直到任务完成 |
| `SwingUtilities.isEventDispatchThread()` | 判断当前是否在 EDT 上执行 |

**EDT 规范速查**：

- ✅ 所有 GUI 的创建、更新和事件处理都必须在 EDT 上执行
- ✅ 使用 `SwingUtilities.invokeLater()` 在 EDT 上创建 GUI
- ✅ 使用 `SwingUtilities.isEventDispatchThread()` 判断当前线程
- ❌ 不要在 EDT 上执行耗时操作（会阻塞界面，导致卡顿）
- ❌ 耗时操作（如文件读取、网络请求）应使用 `SwingWorker` 或独立线程
- ❌ 在非 EDT 线程中直接操作 Swing 组件会导致不可预知的错误

> **记忆口诀**："Swing 的 GUI 代码，全部放进 invokeLater"

### 2. 内容面板（Content Pane）规范

JFrame 不直接添加组件，而是添加到其**内容面板（Content Pane）**中。

```java
// ✅ 正确做法：通过 getContentPane() 获取内容面板
Container container = frame.getContentPane();
container.add(new JButton("按钮"));

// ✅ 正确做法：JDK 5+ 的 add() 会自动转发到 ContentPane
frame.add(new JButton("按钮"));

// ❌ 错误做法：直接向 JFrame 添加组件（旧版本会抛出异常）
// frame.getContentPane().add(...) 和 frame.add(...) 效果相同（JDK 5+）
```

**关键要点**：
- JFrame 的 ContentPane 默认使用 **BorderLayout**
- 设置布局时应操作 ContentPane：`frame.getContentPane().setLayout(new FlowLayout())`
- 设置背景色时应操作 ContentPane：`frame.getContentPane().setBackground(Color.WHITE)`

### 3. 组件创建与显示顺序

```java
// ✅ 正确顺序：先创建组件 → 设置属性 → 添加到容器 → 最后显示
JFrame frame = new JFrame("示例");
frame.setLayout(new FlowLayout());
frame.add(new JButton("按钮"));
frame.setSize(400, 300);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.setVisible(true);  // ← 最后才调用

// ❌ 错误顺序：先显示再添加组件
frame.setVisible(true);  // 先显示了
frame.add(new JButton("按钮"));  // 后添加的组件可能不显示
```

**关键要点**：
- `setVisible(true)` 应在所有组件添加完毕后调用
- 若在显示后动态添加组件，需调用 `revalidate()` + `repaint()` 刷新界面
- `setDefaultCloseOperation(EXIT_ON_CLOSE)` 必须设置，否则关闭窗口后程序不退出

### 4. 事件监听器规范

```java
// ✅ 使用 Lambda 简化单方法监听器（JDK 8+）
button.addActionListener(e -> System.out.println("点击了按钮"));

// ✅ 使用适配器类避免实现所有方法
frame.addWindowListener(new WindowAdapter() {
    @Override
    public void windowClosing(WindowEvent e) {
        System.out.println("窗口关闭");
    }
});

// ❌ 直接实现 WindowListener 必须重写全部 7 个方法
frame.addWindowListener(new WindowListener() {
    // 必须实现 7 个方法，即使只需要 windowClosing
});
```

**适配器类速查**：

| 适配器类 | 对应接口 | 方法数 | 说明 |
|---------|---------|--------|------|
| WindowAdapter | WindowListener | 7 | 窗体事件 |
| KeyAdapter | KeyListener | 3 | 键盘事件 |
| MouseAdapter | MouseListener + MouseMotionListener | 7 | 鼠标事件 |
| FocusAdapter | FocusListener | 2 | 焦点事件 |

### 5. 其他重要规范

| 规范 | 说明 | 违反后果 |
|------|------|----------|
| JRadioButton 必须配合 ButtonGroup | 否则无法实现单选互斥 | 多个单选按钮可同时选中 |
| JScrollPane 不直接 add 组件 | 使用构造方法或 setViewportView() | 组件不显示或滚动不生效 |
| JPasswordField 使用 getPassword() | 返回 char[] 而非 String | getText() 已过时，存在安全风险 |
| 密码数组使用后清零 | `Arrays.fill(arr, '\0')` | 内存中残留密码明文 |
| JTextArea 设置自动换行 | `setLineWrap(true)` | 文本水平滚动，用户体验差 |
| 避免使用 null 布局 | 使用布局管理器 | 窗口缩放时组件不跟随调整 |

---

## 📚 章节结构

```
第十一章 用户界面与Swing程序设计
├── 11.1 Swing概述
│   ├── 11.1.1 Swing特点
│   ├── 11.1.2 Swing包
│   └── 11.1.3 常用Swing组件概述
├── 11.2 常用窗体
│   ├── 11.2.1 JFrame窗体
│   └── 11.2.2 JDialog对话框窗体
├── 11.3 常用布局管理器
│   ├── 11.3.1 FlowLayout流布局管理器
│   ├── 11.3.2 BorderLayout边界布局管理器
│   └── 11.3.3 GridLayout网格布局管理器
├── 11.4 常用面板
│   ├── 11.4.1 JPanel面板
│   └── 11.4.2 JScrollPane滚动面板
├── 11.5 JLabel标签组件与图标
│   ├── 11.5.1 JLabel标签组件
│   └── 11.5.2 图标的使用
├── 11.6 文本组件
│   ├── 11.6.1 JTextField文本框组件
│   ├── 11.6.2 JPasswordField密码框组件
│   └── 11.6.3 JTextArea文本域组件
├── 11.7 按钮组件
│   ├── 11.7.1 JButton按钮组件
│   ├── 11.7.2 JRadioButton单选按钮组件
│   └── 11.7.3 JCheckBox复选框组件
├── 11.8 列表组件
│   ├── 11.8.1 JComboBox下拉列表框组件
│   └── 11.8.2 JList列表框组件
├── 11.9 事件监听器
│   ├── 11.9.1 动作事件监听器
│   ├── 11.9.2 键盘事件
│   ├── 11.9.3 鼠标事件
│   └── 11.9.4 窗体事件
├── 11.10 难点解答
│   ├── 11.10.1 Swing组件的层级关系
│   └── 11.10.2 布局的使用
└── 11.11 小结及补充
```

---

## 11.1 Swing概述

### 📌 核心概念

**教材原话**：
> Swing 是 Java Foundation Classes（JFC）的一部分，是 AWT（Abstract Window Toolkit）的扩展和增强。

### 🔑 知识点

1. **Swing 的特点**

| 特点 | 说明 |
|------|------|
| 轻量级组件 | Swing 组件不依赖本地平台的 GUI 组件，完全由 Java 实现 |
| MVC 设计模式 | Swing 组件采用 Model-View-Controller 设计模式，分离数据和显示 |
| 可插拔外观 | Swing 支持可插拔外观（Pluggable Look and Feel），可动态切换界面风格 |
| J 前缀命名 | 所有 Swing 组件都以 "J" 开头（如 JFrame、JButton），以区别于 AWT 组件 |
| 纯 Java 实现 | Swing 组件完全由 Java 绘制，跨平台表现一致 |

2. **Swing 相关包**

| 包名 | 说明 |
|------|------|
| javax.swing | Swing 核心组件包（JFrame、JButton、JLabel 等） |
| javax.swing.event | Swing 专用事件包（ChangeEvent、ListSelectionEvent 等） |
| javax.swing.border | 边框包（EtchedBorder、LineBorder 等） |
| java.awt | AWT 包（布局管理器、Dimension、Color 等） |
| java.awt.event | AWT 事件包（ActionEvent、MouseEvent、KeyListener 等） |

3. **常用 Swing 组件分类**

| 分类 | 组件 | 说明 |
|------|------|------|
| 顶层容器 | JFrame, JDialog, JApplet | 顶层窗口，可以直接显示在屏幕上 |
| 中间容器 | JPanel, JScrollPane, JTabbedPane, JToolBar | 不能独立显示，需要添加到顶层容器中 |
| 基本组件 | JLabel, JButton, JTextField, JTextArea, JRadioButton, JCheckBox, JComboBox, JList | 具体功能的交互组件 |

4. **Swing 组件层次结构**

```
JComponent（所有 Swing 组件的基类）
├── JPanel（面板）
├── JLabel（标签）
├── JButton（按钮）
├── JToggleButton（切换按钮）
│   ├── JRadioButton（单选按钮）
│   └── JCheckBox（复选框）
├── JTextField（文本框）
├── JPasswordField（密码框）
├── JTextArea（文本域）
├── JComboBox（下拉列表框）
├── JList（列表框）
└── JScrollPane（滚动面板）
```

### 📝 示例代码位置
```
No11_1/
└── SectionEleven01.java     # Swing概述
```

---

## 11.2 常用窗体

### 📌 核心概念

**教材原话**：
> JFrame 窗体是 Swing 中最常用的顶层容器，用于创建应用程序的主窗口。

### 🔑 知识点

1. **JFrame 窗体**

**常用构造方法**：

| 构造方法 | 说明 |
|---------|------|
| JFrame() | 创建一个无标题的窗体 |
| JFrame(String title) | 创建一个指定标题的窗体 |

**常用方法**：

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| setSize(int width, int height) | void | 设置窗体大小 |
| setLocation(int x, int y) | void | 设置窗体位置 |
| setBounds(int x, int y, int width, int height) | void | 设置窗体位置和大小 |
| setVisible(boolean b) | void | 设置窗体是否可见 |
| setDefaultCloseOperation(int operation) | void | 设置关闭操作 |
| setTitle(String title) | void | 设置窗体标题 |
| getContentPane() | Container | 获取内容面板 |
| add(Component comp) | void | 添加组件 |
| setLocationRelativeTo(Component c) | void | 设置相对位置（null 表示居中） |

**关闭操作常量**：

| 常量 | 值 | 说明 |
|------|---|------|
| EXIT_ON_CLOSE | 3 | 关闭窗体并退出程序 |
| HIDE_ON_CLOSE | 1 | 隐藏窗体（默认） |
| DISPOSE_ON_CLOSE | 2 | 释放窗体资源 |
| DO_NOTHING_ON_CLOSE | 0 | 不执行任何操作 |

2. **JDialog 对话框窗体**

**教材原话**：
> JDialog 是对话框窗口，分为模态对话框和非模态对话框。模态对话框在关闭之前会阻止用户与父窗口交互，非模态对话框则不会。

**模态 vs 非模态**：

| 类型 | 说明 | 使用场景 |
|------|------|----------|
| 模态对话框（Modal） | 阻塞父窗口，必须先处理对话框 | 确认操作、输入信息、错误提示 |
| 非模态对话框（Modalless） | 不阻塞父窗口，可同时操作 | 查找替换、工具面板 |

**ModalityType 枚举**：

| 枚举值 | 说明 |
|--------|------|
| MODELESS | 非模态 |
| DOCUMENT_MODAL | 文档级模态 |
| APPLICATION_MODAL | 应用级模态 |
| TOOLKIT_MODAL | 工具包级模态 |

### 📝 示例代码位置
```
No11_2/
└── SectionEleven02.java     # 常用窗体
```

---

## 11.3 常用布局管理器

### 📌 核心概念

**教材原话**：
> 布局管理器负责管理容器中组件的排列方式，不同的布局管理器有不同的排列规则。

### 🔑 知识点

1. **FlowLayout 流布局管理器**

**教材原话**：
> FlowLayout 是最简单的布局管理器，组件按从左到右的顺序排列，排满一行后自动换行。

**构造方法**：

| 构造方法 | 说明 |
|---------|------|
| FlowLayout() | 居中对齐，默认间距 |
| FlowLayout(int align) | 指定对齐方式 |
| FlowLayout(int align, int hgap, int vgap) | 指定对齐方式和间距 |

**对齐常量**：

| 常量 | 说明 |
|------|------|
| FlowLayout.LEFT | 左对齐 |
| FlowLayout.CENTER | 居中对齐（默认） |
| FlowLayout.RIGHT | 右对齐 |
| FlowLayout.LEADING | 与容器方向起始边对齐 |
| FlowLayout.TRAILING | 与容器方向结束边对齐 |

2. **BorderLayout 边界布局管理器**

**教材原话**：
> BorderLayout 将容器分为 5 个区域：北（NORTH）、南（SOUTH）、东（EAST）、西（WEST）、中（CENTER），每个区域只能放置一个组件。

**5 个区域常量**：

| 常量 | 说明 | 特点 |
|------|------|------|
| BorderLayout.NORTH | 北部 | 高度固定，宽度自适应 |
| BorderLayout.SOUTH | 南部 | 高度固定，宽度自适应 |
| BorderLayout.EAST | 东部 | 宽度固定，高度自适应 |
| BorderLayout.WEST | 西部 | 宽度固定，高度自适应 |
| BorderLayout.CENTER | 中部 | 填充剩余空间（默认区域） |

3. **GridLayout 网格布局管理器**

**教材原话**：
> GridLayout 将容器分为规则的网格，所有单元格大小相等。

**构造方法**：

| 构造方法 | 说明 |
|---------|------|
| GridLayout() | 1 行 1 列 |
| GridLayout(int rows, int cols) | 指定行数和列数 |
| GridLayout(int rows, int cols, int hgap, int vgap) | 指定行数、列数和间距 |

4. **三种布局对比表**

| 特性 | FlowLayout | BorderLayout | GridLayout |
|------|-----------|-------------|-----------|
| 排列方式 | 从左到右流式排列 | 5 个区域 | 网格排列 |
| 组件大小 | 保持首选大小 | 根据区域拉伸 | 所有单元格等大 |
| 适用场景 | 按钮行、简单面板 | 主窗口布局 | 计算器键盘、表格 |
| 默认布局 | JPanel 的默认布局 | JFrame 的默认布局 | 无默认使用 |

### 📝 示例代码位置
```
No11_3/
└── SectionEleven03.java     # 常用布局管理器
```

---

## 11.4 常用面板

### 📌 核心概念

**教材原话**：
> JPanel 是最常用的中间容器，不能独立显示，需要添加到顶层容器中。

### 🔑 知识点

1. **JPanel 面板**

**常用构造方法**：

| 构造方法 | 说明 |
|---------|------|
| JPanel() | 默认 FlowLayout 布局 |
| JPanel(LayoutManager layout) | 指定布局管理器 |

**常用方法**：

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| add(Component comp) | void | 添加组件 |
| setLayout(LayoutManager mgr) | void | 设置布局管理器 |
| setBackground(Color bg) | void | 设置背景色 |
| setBorder(Border border) | void | 设置边框 |

**JPanel 的特点**：
- ✅ 默认使用 FlowLayout 布局
- ✅ 可以嵌套使用（面板中放面板）
- ✅ 可以设置边框（TitledBorder、EtchedBorder 等）
- ✅ 可以设置背景色和透明度

2. **JScrollPane 滚动面板**

**教材原话**：
> JScrollPane 为组件提供滚动功能，当组件内容超出显示区域时，会自动显示滚动条。

**滚动条策略常量**：

| 常量 | 说明 |
|------|------|
| VERTICAL_SCROLLBAR_ALWAYS | 始终显示垂直滚动条 |
| VERTICAL_SCROLLBAR_AS_NEEDED | 需要时显示垂直滚动条（默认） |
| VERTICAL_SCROLLBAR_NEVER | 从不显示垂直滚动条 |
| HORIZONTAL_SCROLLBAR_ALWAYS | 始终显示水平滚动条 |
| HORIZONTAL_SCROLLBAR_AS_NEEDED | 需要时显示水平滚动条（默认） |
| HORIZONTAL_SCROLLBAR_NEVER | 从不显示水平滚动条 |

### 📝 示例代码位置
```
No11_4/
└── SectionEleven04.java     # 常用面板
```

---

## 11.5 JLabel标签组件与图标

### 📌 核心概念

**教材原话**：
> JLabel 标签组件用于显示文本或图标，是最基本的显示组件。

### 🔑 知识点

1. **JLabel 标签组件**

**常用构造方法**：

| 构造方法 | 说明 |
|---------|------|
| JLabel() | 创建无文本的标签 |
| JLabel(String text) | 创建指定文本的标签 |
| JLabel(Icon icon) | 创建指定图标的标签 |
| JLabel(String text, Icon icon, int horizontalAlignment) | 创建指定文本、图标和对齐方式的标签 |

**对齐常量**：

| 常量 | 说明 |
|------|------|
| JLabel.LEFT | 左对齐 |
| JLabel.CENTER | 居中对齐 |
| JLabel.RIGHT | 右对齐 |
| JLabel.LEADING | 与容器方向起始边对齐 |
| JLabel.TRAILING | 与容器方向结束边对齐 |

2. **图标的使用**

**教材原话**：
> Swing 中的图标通过 Icon 接口和 ImageIcon 类实现。ImageIcon 是 Icon 接口的常用实现类。

**创建图标的方式**：
```java
// 方式1：从文件创建
Icon icon = new ImageIcon("image.png");

// 方式2：从 URL 创建
Icon icon = new ImageIcon(new URL("http://example.com/image.png"));

// 方式3：程序化创建（自定义 Icon 实现）
Icon icon = new Icon() {
    public void paintIcon(Component c, Graphics g, int x, int y) { ... }
    public int getIconWidth() { return 16; }
    public int getIconHeight() { return 16; }
};
```

### 📝 示例代码位置
```
No11_5/
└── SectionEleven05.java     # JLabel标签组件与图标
```

---

## 11.6 文本组件

### 📌 核心概念

**教材原话**：
> Swing 提供了多种文本组件，包括单行文本框（JTextField）、密码框（JPasswordField）和多行文本域（JTextArea）。

### 🔑 知识点

1. **JTextField 文本框组件**

**常用构造方法**：

| 构造方法 | 说明 |
|---------|------|
| JTextField() | 创建空文本框 |
| JTextField(String text) | 创建指定文本的文本框 |
| JTextField(int columns) | 创建指定列数的文本框 |
| JTextField(String text, int columns) | 创建指定文本和列数的文本框 |

**常用方法**：

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| getText() | String | 获取文本内容 |
| setText(String text) | void | 设置文本内容 |
| setColumns(int columns) | void | 设置列数 |
| setEditable(boolean b) | void | 设置是否可编辑 |
| setHorizontalAlignment(int alignment) | void | 设置文本水平对齐方式 |

2. **JPasswordField 密码框组件**

**教材原话**：
> JPasswordField 继承自 JTextField，用于输入密码。输入的字符会被替换为回显字符（默认为圆点），以保护密码安全。

**安全注意事项**：
- `getPassword()` 返回 `char[]` 而非 `String`（安全考虑）
- 使用后应调用 `Arrays.fill(passwordArray, '\0')` 清零密码数组
- 不推荐使用 `getText()` 方法（已过时）

3. **JTextArea 文本域组件**

**常用构造方法**：

| 构造方法 | 说明 |
|---------|------|
| JTextArea() | 创建空文本域 |
| JTextArea(String text) | 创建指定文本的文本域 |
| JTextArea(int rows, int columns) | 创建指定行数和列数的文本域 |
| JTextArea(String text, int rows, int columns) | 创建指定文本、行数和列数的文本域 |

**常用方法**：

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| setLineWrap(boolean wrap) | void | 设置是否自动换行 |
| setWrapStyleWord(boolean word) | void | 设置是否在单词边界换行 |
| append(String str) | void | 追加文本 |
| setRows(int rows) | void | 设置行数 |
| setColumns(int columns) | void | 设置列数 |

4. **三种文本组件对比**

| 特性 | JTextField | JPasswordField | JTextArea |
|------|-----------|---------------|-----------|
| 行数 | 单行 | 单行 | 多行 |
| 用途 | 普通文本输入 | 密码输入 | 多行文本输入 |
| 回显 | 原样显示 | 隐藏字符 | 原样显示 |
| 获取内容 | getText() | getPassword() | getText() |
| 自动换行 | 不支持 | 不支持 | 支持 |

### 📝 示例代码位置
```
No11_6/
└── SectionEleven06.java     # 文本组件
```

---

## 11.7 按钮组件

### 📌 核心概念

**教材原话**：
> Swing 提供了多种按钮组件，包括普通按钮（JButton）、单选按钮（JRadioButton）和复选框（JCheckBox）。

### 🔑 知识点

1. **JButton 按钮组件**

**常用构造方法**：

| 构造方法 | 说明 |
|---------|------|
| JButton() | 创建无文本的按钮 |
| JButton(String text) | 创建指定文本的按钮 |
| JButton(Icon icon) | 创建指定图标的按钮 |
| JButton(String text, Icon icon) | 创建指定文本和图标的按钮 |

**常用方法**：

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| setText(String text) | void | 设置按钮文本 |
| getText() | String | 获取按钮文本 |
| setEnabled(boolean b) | void | 设置按钮是否可用 |
| setMnemonic(int mnemonic) | void | 设置快捷键（Alt+键） |
| addActionListener(ActionListener l) | void | 添加动作监听器 |

2. **JRadioButton 单选按钮组件**

**教材原话**：
> JRadioButton 是单选按钮，必须配合 ButtonGroup 使用才能实现单选效果。同一 ButtonGroup 中的单选按钮只能选中一个。

**关键要点**：
- JRadioButton 本身不互斥，必须使用 ButtonGroup 分组
- ButtonGroup 的 `add()` 方法将单选按钮加入同一组
- 同一组中只能选中一个按钮
- ButtonGroup 不是可视化组件，不会显示在界面上

3. **JCheckBox 复选框组件**

**教材原话**：
> JCheckBox 是复选框，可以同时选中多个。每个复选框的选中状态是独立的。

4. **三种按钮组件对比**

| 特性 | JButton | JRadioButton | JCheckBox |
|------|---------|-------------|-----------|
| 选中状态 | 无 | 单选 | 多选 |
| 需要分组 | 否 | 是（ButtonGroup） | 否 |
| 触发事件 | 点击 | 选中状态改变 | 选中状态改变 |
| 使用场景 | 提交、确认 | 性别、等级 | 爱好、权限 |

### 📝 示例代码位置
```
No11_7/
└── SectionEleven07.java     # 按钮组件
```

---

## 11.8 列表组件

### 📌 核心概念

**教材原话**：
> Swing 提供了两种列表组件：下拉列表框（JComboBox）和列表框（JList）。

### 🔑 知识点

1. **JComboBox 下拉列表框组件**

**常用构造方法**：

| 构造方法 | 说明 |
|---------|------|
| JComboBox() | 创建空下拉列表 |
| JComboBox(Object[] items) | 创建包含指定数组的下拉列表 |
| JComboBox(Vector items) | 创建包含指定向量的下拉列表 |

**常用方法**：

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| getSelectedItem() | Object | 获取选中项 |
| getSelectedIndex() | int | 获取选中项索引 |
| addItem(Object item) | void | 添加选项 |
| removeItem(Object item) | void | 移除选项 |
| setEditable(boolean b) | void | 设置是否可编辑 |
| getItemCount() | int | 获取选项数量 |

2. **JList 列表框组件**

**常用构造方法**：

| 构造方法 | 说明 |
|---------|------|
| JList() | 创建空列表 |
| JList(Object[] listData) | 创建包含指定数组的列表 |
| JList(ListModel model) | 创建指定数据模型的列表 |

**选择模式**：

| 模式 | 说明 |
|------|------|
| ListSelectionModel.SINGLE_SELECTION | 单选 |
| ListSelectionModel.SINGLE_INTERVAL_SELECTION | 连续多选 |
| ListSelectionModel.MULTIPLE_INTERVAL_SELECTION | 任意多选（默认） |

3. **JComboBox 与 JList 对比**

| 特性 | JComboBox | JList |
|------|-----------|-------|
| 显示方式 | 下拉展开 | 直接显示 |
| 选择模式 | 单选 | 单选/多选 |
| 可编辑 | 支持 | 不支持 |
| 占用空间 | 小 | 大 |
| 适用场景 | 选项较少 | 选项较多、需多选 |

### 📝 示例代码位置
```
No11_8/
└── SectionEleven08.java     # 列表组件
```

---

## 11.9 事件监听器

### 📌 核心概念

**教材原话**：
> 事件监听器是 Swing 事件处理的核心机制，采用委托事件模型（Delegation Event Model）：事件源产生事件，委托给事件监听器处理。

### 🔑 知识点

1. **动作事件监听器（ActionListener）**

**教材原话**：
> ActionListener 是最常用的事件监听器，用于处理按钮点击、菜单选择、文本框回车等动作事件。

**ActionEvent 常用方法**：

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| getActionCommand() | String | 获取命令字符串 |
| getSource() | Object | 获取事件源对象 |
| getModifiers() | int | 获取修饰键 |
| getWhen() | long | 获取事件发生时间 |

**常见事件源**：
- JButton 点击
- JMenuItem 选择
- JTextField 回车
- JRadioButton/JCheckBox 状态改变

2. **键盘事件（KeyListener）**

**KeyListener 接口的三个方法**：

| 方法名 | 触发时机 |
|--------|---------|
| keyTyped(KeyEvent e) | 输入字符时 |
| keyPressed(KeyEvent e) | 按下键时 |
| keyReleased(KeyEvent e) | 释放键时 |

**KeyEvent 常用方法**：

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| getKeyCode() | int | 获取键码 |
| getKeyChar() | char | 获取键字符 |
| getKeyText(int keyCode) | String | 获取键描述文本 |
| isShiftDown() | boolean | Shift 键是否按下 |
| isControlDown() | boolean | Ctrl 键是否按下 |
| isAltDown() | boolean | Alt 键是否按下 |

**常用键码常量**：
- KeyEvent.VK_ENTER、KeyEvent.VK_ESCAPE
- KeyEvent.VK_UP、KeyEvent.VK_DOWN、KeyEvent.VK_LEFT、KeyEvent.VK_RIGHT
- KeyEvent.VK_A ~ KeyEvent.VK_Z

3. **鼠标事件（MouseListener / MouseMotionListener）**

**MouseListener 接口的五个方法**：

| 方法名 | 触发时机 |
|--------|---------|
| mouseClicked(MouseEvent e) | 鼠标点击 |
| mousePressed(MouseEvent e) | 鼠标按下 |
| mouseReleased(MouseEvent e) | 鼠标释放 |
| mouseEntered(MouseEvent e) | 鼠标进入 |
| mouseExited(MouseEvent e) | 鼠标离开 |

**MouseMotionListener 接口的两个方法**：

| 方法名 | 触发时机 |
|--------|---------|
| mouseDragged(MouseEvent e) | 鼠标拖动 |
| mouseMoved(MouseEvent e) | 鼠标移动 |

**MouseEvent 常用方法**：

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| getX() | int | 获取 X 坐标 |
| getY() | int | 获取 Y 坐标 |
| getButton() | int | 获取鼠标按钮 |
| getClickCount() | int | 获取点击次数 |
| getSource() | Object | 获取事件源 |

**鼠标按钮常量**：
- MouseEvent.BUTTON1（左键）
- MouseEvent.BUTTON2（中键）
- MouseEvent.BUTTON3（右键）

4. **窗体事件（WindowListener）**

**WindowListener 接口的七个方法**：

| 方法名 | 触发时机 |
|--------|---------|
| windowOpened(WindowEvent e) | 窗体首次打开 |
| windowClosing(WindowEvent e) | 窗体正在关闭 |
| windowClosed(WindowEvent e) | 窗体已关闭 |
| windowIconified(WindowEvent e) | 窗体最小化 |
| windowDeiconified(WindowEvent e) | 窗体恢复 |
| windowActivated(WindowEvent e) | 窗体激活 |
| windowDeactivated(WindowEvent e) | 窗体失活 |

**WindowAdapter 适配器类**：
- WindowAdapter 实现了 WindowListener 接口的所有方法（空实现）
- 继承 WindowAdapter 可以只重写需要的方法
- 避免实现 WindowListener 时必须重写所有 7 个方法

5. **四种事件监听器对比**

| 监听器 | 接口方法数 | 适配器类 | 常见事件源 |
|--------|----------|---------|-----------|
| ActionListener | 1 | 无 | JButton, JTextField, JMenuItem |
| KeyListener | 3 | KeyAdapter | 任何可聚焦组件 |
| MouseListener | 5 | MouseAdapter | 任何组件 |
| WindowListener | 7 | WindowAdapter | JFrame, JDialog |

### 📝 示例代码位置
```
No11_9/
└── SectionEleven09.java     # 事件监听器
```

---

## 11.10 难点解答

### 11.10.1 Swing组件的层级关系

**教材原话**：
> Swing 组件的层级关系

**Swing 组件的层次结构**：

```
java.lang.Object
└── java.awt.Component
    ├── java.awt.Container
    │   ├── javax.swing.JComponent
    │   │   ├── JPanel
    │   │   ├── JLabel
    │   │   ├── JButton
    │   │   ├── JToggleButton
    │   │   │   ├── JRadioButton
    │   │   │   └── JCheckBox
    │   │   ├── JTextField
    │   │   │   └── JPasswordField
    │   │   ├── JTextArea
    │   │   ├── JComboBox
    │   │   └── JList
    │   ├── java.awt.Window
    │   │   ├── java.awt.Frame
    │   │   │   └── javax.swing.JFrame
    │   │   └── java.awt.Dialog
    │   │       └── javax.swing.JDialog
    │   └── javax.swing.JScrollPane
    └── javax.swing.JApplet
```

**关键要点**：
- JFrame 和 JDialog 继承自 AWT 的 Window，是重量级组件
- JComponent 是所有 Swing 轻量级组件的基类
- JPanel 默认使用 FlowLayout，JFrame 的 ContentPane 默认使用 BorderLayout

### 11.10.2 布局的使用

**教材原话**：
> 布局的使用

**布局选择建议**：

| 场景 | 推荐布局 | 原因 |
|------|---------|------|
| 主窗口 | BorderLayout | 五区域划分，适合主界面 |
| 按钮行 | FlowLayout | 按钮自动排列，保持首选大小 |
| 表单 | GridBagLayout | 灵活控制单元格大小和位置 |
| 键盘/网格 | GridLayout | 所有单元格等大 |
| 复杂界面 | 嵌套布局 | 外层 BorderLayout，内层按需选择 |

**嵌套布局的原则**：
1. 外层使用 BorderLayout 划分大区域
2. 每个区域内部使用 JPanel + 适合的布局
3. 避免过度嵌套，3 层以内为佳
4. 复杂表单考虑使用 GridBagLayout

---

## 11.11 小结及补充

### EDT（事件分发线程）

> ⚠️ EDT 线程安全的详细规范和代码示例请参见文档开头的 **「Swing 编程重要规范 → 线程安全：EDT」** 部分。

**核心回顾**：

Swing 采用单线程模型，所有 GUI 操作必须在 EDT 上执行。使用 `SwingUtilities.invokeLater()` 将 GUI 创建代码提交到 EDT，避免在主线程中直接操作 Swing 组件。耗时操作不应在 EDT 上执行，应使用 `SwingWorker` 或独立线程处理。

**invokeLater() vs invokeAndWait()**：

| 方法 | 阻塞行为 | 使用场景 |
|------|----------|----------|
| `invokeLater(Runnable)` | 异步，不阻塞 | GUI 创建和更新（**推荐**） |
| `invokeAndWait(Runnable)` | 同步，阻塞 | 需要等待 GUI 操作完成后继续 |
| `isEventDispatchThread()` | — | 检查当前是否在 EDT 上 |

> ⚠️ `invokeAndWait()` 不能在 EDT 内部调用，否则会造成死锁。

### 适配器模式

> 适配器类的详细规范请参见文档开头的 **「Swing 编程重要规范 → 事件监听器规范」** 部分。

Swing 事件处理中大量使用了适配器模式，将接口的空实现封装为抽象类，开发者只需重写需要的方法：

| 适配器类 | 对应接口 | 方法数 |
|---------|---------|--------|
| WindowAdapter | WindowListener | 7 |
| KeyAdapter | KeyListener | 3 |
| MouseAdapter | MouseListener + MouseMotionListener | 7 |
| FocusAdapter | FocusListener | 2 |

---

## 📊 知识点关系图

```
第十一章 用户界面与Swing程序设计
│
├── Swing概述（11.1）
│   ├── Swing特点
│   │   ├── 轻量级组件
│   │   ├── MVC设计模式
│   │   ├── 可插拔外观
│   │   └── J前缀命名
│   ├── Swing包
│   │   ├── javax.swing（核心组件）
│   │   ├── javax.swing.event（事件）
│   │   └── java.awt.event（事件监听器）
│   └── 常用Swing组件概述
│       ├── 顶层容器（JFrame, JDialog）
│       ├── 中间容器（JPanel, JScrollPane）
│       └── 基本组件（JLabel, JButton, JTextField 等）
│
├── 常用窗体（11.2）
│   ├── JFrame窗体
│   │   ├── 构造方法
│   │   ├── 常用方法
│   │   └── 关闭操作常量
│   └── JDialog对话框窗体
│       ├── 模态对话框
│       └── 非模态对话框
│
├── 常用布局管理器（11.3）
│   ├── FlowLayout（流布局）
│   ├── BorderLayout（边界布局）
│   └── GridLayout（网格布局）
│
├── 常用面板（11.4）
│   ├── JPanel面板
│   │   ├── 默认FlowLayout
│   │   └── 嵌套使用
│   └── JScrollPane滚动面板
│       └── 滚动条策略
│
├── JLabel标签与图标（11.5）
│   ├── JLabel标签组件
│   │   ├── 文本显示
│   │   └── 对齐方式
│   └── 图标的使用
│       ├── Icon接口
│       └── ImageIcon类
│
├── 文本组件（11.6）
│   ├── JTextField（单行文本框）
│   ├── JPasswordField（密码框）
│   └── JTextArea（多行文本域）
│
├── 按钮组件（11.7）
│   ├── JButton（普通按钮）
│   ├── JRadioButton（单选按钮）+ ButtonGroup
│   └── JCheckBox（复选框）
│
├── 列表组件（11.8）
│   ├── JComboBox（下拉列表框）
│   └── JList（列表框）
│
├── 事件监听器（11.9）
│   ├── ActionListener（动作事件）
│   ├── KeyListener（键盘事件）
│   ├── MouseListener（鼠标事件）
│   └── WindowListener（窗体事件）
│
└── 难点解答（11.10）
    ├── Swing组件的层级关系
    └── 布局的使用
│
└── 小结及补充（11.11）
    ├── EDT事件分发线程
    └── 适配器模式
```

---

## 🎯 重点总结

### 重要程度表格

| 知识点 | 重要程度 | 考试频率 | 实际应用 | 优先级 |
|--------|---------|---------|---------|--------|
| JFrame 窗体的创建和配置 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| 布局管理器（FlowLayout, BorderLayout, GridLayout） | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| 事件监听器（ActionListener） | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| JPanel 面板的使用 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| JButton 按钮的使用 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| JTextField 文本框的使用 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| JRadioButton + ButtonGroup 单选 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| JCheckBox 复选框的使用 | ⭐⭐⭐⭐ | 高 | 高 | P1 |
| JComboBox 下拉列表框 | ⭐⭐⭐⭐ | 高 | 高 | P1 |
| JList 列表框 | ⭐⭐⭐⭐ | 高 | 高 | P1 |
| JScrollPane 滚动面板 | ⭐⭐⭐⭐ | 中 | 高 | P1 |
| JLabel 标签与图标 | ⭐⭐⭐⭐ | 中 | 高 | P1 |
| JPasswordField 密码框 | ⭐⭐⭐⭐ | 中 | 高 | P1 |
| JTextArea 文本域 | ⭐⭐⭐⭐ | 中 | 高 | P1 |
| 键盘事件（KeyListener） | ⭐⭐⭐ | 中 | 中 | P2 |
| 鼠标事件（MouseListener） | ⭐⭐⭐ | 中 | 中 | P2 |
| 窗体事件（WindowListener） | ⭐⭐⭐ | 中 | 中 | P2 |
| JDialog 对话框 | ⭐⭐⭐ | 中 | 中 | P2 |
| Swing 组件层级关系 | ⭐⭐⭐ | 中 | 低 | P2 |
| EDT 事件分发线程 | ⭐⭐⭐⭐⭐ | 中 | 高 | P0 |

### 常见面试题

1. **Swing 和 AWT 有什么区别？**
2. **什么是轻量级组件和重量级组件？**
3. **JFrame 的默认布局管理器是什么？JPanel 的默认布局管理器是什么？**
4. **FlowLayout、BorderLayout 和 GridLayout 有什么区别？**
5. **JRadioButton 如何实现单选效果？**
6. **JPasswordField 的 getPassword() 方法为什么返回 char[] 而不是 String？**
7. **JComboBox 和 JList 有什么区别？**
8. **什么是事件监听器？Swing 的事件处理模型是什么？**
9. **ActionListener 和 ItemListener 有什么区别？**
10. **什么是适配器类（Adapter）？为什么需要适配器类？**
11. **什么是 EDT？为什么 Swing 操作要在 EDT 上执行？**
12. **JScrollPane 的滚动条策略有哪些？**
13. **JFrame 的 setDefaultCloseOperation 有哪些常量？**
14. **模态对话框和非模态对话框有什么区别？**
15. **如何在 Swing 中实现窗口居中显示？**

### 易错点提醒

1. ❌ 忘记调用 `setVisible(true)` 导致窗口不显示
2. ❌ 忘记设置 `setDefaultCloseOperation(EXIT_ON_CLOSE)` 导致关闭窗口后程序不退出
3. ❌ 直接向 JFrame 添加组件（应添加到 ContentPane）
4. ❌ JRadioButton 不使用 ButtonGroup 导致无法实现单选
5. ❌ 在非 EDT 线程中操作 Swing 组件
6. ❌ 在 EDT 中执行耗时操作导致界面卡顿
7. ❌ 混淆 FlowLayout 的对齐常量（LEFT/CENTER/RIGHT）
8. ❌ BorderLayout 添加组件时不指定区域（默认添加到 CENTER）
9. ❌ GridLayout 行数和列数都设为 0（至少一个为非零）
10. ❌ JPasswordField 使用 getText() 获取密码（应使用 getPassword()）
11. ❌ 使用完密码数组后不清零（安全风险）
12. ❌ 实现 WindowListener 时忘记重写所有 7 个方法（应使用 WindowAdapter）
13. ❌ 误以为 ButtonGroup 是可视化组件（实际只是逻辑分组）
14. ❌ JScrollPane 直接 add 组件（应使用构造方法或 setViewportView）
15. ❌ JTextArea 不设置自动换行导致水平滚动

---

## 📖 学习建议

### 学习顺序

1. **先阅读 Swing 编程重要规范** → 掌握线程安全（EDT）等核心规范
2. **学习 Swing 概述** → 理解 Swing 的特点和组件分类
3. **学习 JFrame 窗体** → 掌握窗口创建、配置和显示
4. **学习布局管理器** → 掌握 FlowLayout、BorderLayout、GridLayout
5. **学习 JPanel 面板** → 掌握面板嵌套和布局组合
6. **学习基本组件** → JLabel、JButton、JTextField、JTextArea
7. **学习选择组件** → JRadioButton、JCheckBox、JComboBox、JList
8. **学习事件监听器** → 掌握 ActionListener、KeyListener、MouseListener
9. **学习难点解答** → 理解组件层级关系和布局使用技巧

### 实践建议

1. ✅ 从简单的 JFrame 开始，逐步添加组件
2. ✅ 尝试不同的布局管理器，观察组件排列效果
3. ✅ 练习使用 JPanel 嵌套实现复杂布局
4. ✅ 为按钮添加 ActionListener，实现交互功能
5. ✅ 综合运用所有组件，制作一个简单的注册表单
6. ✅ 尝试使用不同的 Look and Feel，体验界面风格切换

### 调试技巧

1. 使用 `System.out.println()` 在事件处理方法中输出调试信息
2. 使用 `pack()` 方法自动调整窗口大小
3. 使用 `setBorder(BorderFactory.createLineBorder(Color.RED))` 可视化面板边界
4. 使用 `SwingUtilities.isEventDispatchThread()` 检查是否在 EDT 上
5. 使用 `revalidate()` + `repaint()` 在动态修改组件后刷新界面

---

## 📚 扩展阅读

### 相关知识点

- **GridBagLayout**（最灵活的布局管理器）
- **CardLayout**（卡片布局，切换面板）
- **BoxLayout**（盒式布局）
- **JTabbedPane**（选项卡面板）
- **JTable**（表格组件）
- **JTree**（树组件）
- **JMenuBar / JMenu / JMenuItem**（菜单系统）
- **JFileChooser**（文件选择对话框）
- **JOptionPane**（标准对话框）
- **SwingWorker**（后台任务执行）
- **JavaFX**（Swing 的现代替代方案）

### 推荐资源

- 《Java 核心技术》第 11 章：事件处理
- 《Java 核心技术》第 12 章：Swing 用户界面组件
- Oracle 官方文档：The Java Tutorials - Creating a GUI with Swing
- Oracle 官方文档：How to Use Various Layout Managers

---

## 📁 代码清单

所有示例代码位置：
```
d:\project\java_project\src\My_Java_Lessons.Section11\
```

代码结构：
```
My_Java_Lessons.Section11/
├── No11_1/
│   ├── SectionEleven01.java     # Swing概述
│   └── JFrameTest.java          # JFrame基础示例
├── No11_2/
│   ├── SectionEleven02.java     # 常用窗体
│   └── MyDialog.java            # 自定义模态对话框
├── No11_3/
│   ├── SectionEleven03.java     # 常用布局管理器
│   ├── FlowLayoutPosition.java  # FlowLayout示例
│   ├── BorderLayoutPosition.java # BorderLayout示例
│   └── GridLayoutPosition.java  # GridLayout示例
├── No11_4/
│   ├── SectionEleven04.java     # 常用面板
│   ├── JPanelTest.java          # JPanel嵌套面板示例
│   └── JScrollPaneTest.java     # JScrollPane滚动面板示例
├── No11_5/
│   ├── SectionEleven05.java     # JLabel标签与图标
│   └── MyImageIcon.java         # ImageIcon图标示例
├── No11_6/
│   ├── SectionEleven06.java     # 文本组件
│   ├── JTextFileTest.java       # JTextField示例（匿名内部类）
│   ├── JTextFileTest_Lambda.java # JTextField示例（Lambda）
│   ├── JPassWordTest.java       # JPasswordField登录表单示例
│   └── JTextAreaTest.java       # JTextArea文本域示例
├── No11_7/
│   ├── SectionEleven07.java     # 按钮组件
│   ├── JButtonTest.java         # JButton按钮样式示例
│   ├── RadioButtonTest.java     # JRadioButton单选按钮示例
│   └── CheckBoxTest.java        # JCheckBox复选框示例
├── No11_8/
│   ├── SectionEleven08.java     # 列表组件
│   ├── JComboBoxTest.java       # JComboBox下拉列表示例
│   └── JListTest.java           # JList列表示例
├── No11_9/
│   ├── SectionEleven09.java     # 事件监听器
│   ├── SimpleEvent.java         # 简单按钮事件示例
│   ├── KeyBoard_Example.java    # 虚拟键盘示例
│   ├── MouseOper_Example.java   # 鼠标事件示例
│   └── WindowListener_Example.java # 窗体事件示例
├── Section11_TestCollection.java # 综合测试集（JTabbedPane）
├── Section11_summary.md         # 知识总结
└── readme.txt                   # 章节大纲
```

运行示例：
```bash
# 编译所有文件
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_1/*.java
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_2/*.java
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_3/*.java
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_4/*.java
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_5/*.java
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_6/*.java
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_7/*.java
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_8/*.java
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_9/*.java

# 运行 11.1 Swing概述示例
java -cp out/production/java_project My_Java_Lessons.Section11.No11_1.SectionEleven01

# 运行 11.2 常用窗体示例
java -cp out/production/java_project My_Java_Lessons.Section11.No11_2.SectionEleven02

# 运行 11.3 布局管理器示例
java -cp out/production/java_project My_Java_Lessons.Section11.No11_3.SectionEleven03

# 运行 11.4 常用面板示例
java -cp out/production/java_project My_Java_Lessons.Section11.No11_4.SectionEleven04

# 运行 11.5 标签与图标示例
java -cp out/production/java_project My_Java_Lessons.Section11.No11_5.SectionEleven05

# 运行 11.6 文本组件示例
java -cp out/production/java_project My_Java_Lessons.Section11.No11_6.SectionEleven06

# 运行 11.7 按钮组件示例
java -cp out/production/java_project My_Java_Lessons.Section11.No11_7.SectionEleven07

# 运行 11.8 列表组件示例
java -cp out/production/java_project My_Java_Lessons.Section11.No11_8.SectionEleven08

# 运行 11.9 事件监听器示例
java -cp out/production/java_project My_Java_Lessons.Section11.No11_9.SectionEleven09
```

---

**📝 最后更新**：2026-05-31  
**✏️ 作者**：教学示例  
**📚 适用**：Java 初学者，第十一章用户界面与Swing程序设计完整总结  
**🎓 目标**：掌握 Swing 图形用户界面程序设计，熟练使用常用组件和事件监听器构建交互式应用
