# Section 11.2 知识点总结 - 常用窗体

## 📚 目录结构

```
My_Java_Lessons.Section11/
└── No11_2/
    ├── SectionEleven02.java    # 11.2 常用窗体（JFrame、JDialog、JOptionPane示例）
    └── MyDialog.java           # 自定义模态对话框示例（MyDialog + MyFrame）
```

---

## 一、JFrame窗体

**教材原话**：
> JFrame窗体是一个容器，它是Swing程序中各个组件的载体，可以将JFrame看作是承载这些Swing组件的容器。在开发应用程序时，可以通过继承javax.swing.JFrame类来创建一个自定义窗体。在这个窗体中添加组件，同时为组件设置事件。由于该窗体继承了JFrame类，所以它拥有"最大化""最小化""关闭"等按钮。

### 1.1 JFrame构造方法

| 构造方法 | 功能描述 |
|----------|----------|
| `JFrame()` | 创建一个初始不可见、无标题的窗口 |
| `JFrame(String title)` | 创建一个初始不可见但有指定具体标题的窗口 |

### 1.2 JFrame常用方法

| 方法名 | 功能描述 |
|--------|----------|
| `void setSize(int width, int height)` | 设置窗口大小 |
| `void setLocation(int x, int y)` | 设置窗口位置 |
| `void setBounds(int x, int y, int w, int h)` | 同时设置位置和大小 |
| `void setVisible(boolean b)` | 设置窗口是否可见 |
| `void setDefaultCloseOperation(int operation)` | 设置窗口关闭操作 |
| `void setTitle(String title)` | 设置窗口标题 |
| `Container getContentPane()` | 获取内容面板 |
| `void add(Component comp)` | 添加组件到内容面板 |
| `void setLayout(LayoutManager manager)` | 设置布局管理器 |
| `void setResizable(boolean resizable)` | 设置窗口是否可调整大小 |
| `void setLocationRelativeTo(Component c)` | 设置窗口相对于指定组件的位置 |

### 1.3 关闭操作4个常量

**教材原话**：
> setDefaultCloseOperation（JFrame窗体关闭的常用方式）的4个常量

| 常量名 | 值 | 功能描述 |
|--------|-----|----------|
| `EXIT_ON_CLOSE` | 3 | 关闭窗口时退出程序 |
| `HIDE_ON_CLOSE`（默认值） | 1 | 关闭窗口时隐藏窗口 |
| `DISPOSE_ON_CLOSE` | 2 | 关闭窗口时释放窗口资源 |
| `DO_NOTHING_ON_CLOSE` | 0 | 关闭窗口时不执行任何操作 |

### 1.4 JFrame创建示例

```java
SwingUtilities.invokeLater(() -> {
    JFrame frame = new JFrame("基本JFrame窗口");
    frame.setSize(400, 300);
    frame.setLocation(100, 100);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    JLabel label = new JLabel("这是一个基本的JFrame窗口", SwingConstants.CENTER);
    frame.add(label);

    frame.setVisible(true);
});
```

### 1.5 注意事项

- JFrame默认使用BorderLayout布局管理器
- JFrame默认大小为0×0，必须调用`setSize()`设置大小
- JFrame默认不可见，必须调用`setVisible(true)`才能显示
- JFrame默认关闭操作为`HIDE_ON_CLOSE`
- 向JFrame添加组件实际上是添加到JFrame的内容面板（Content Pane）上
- 应该在EDT上创建和操作Swing组件

---

## 二、JDialog对话框窗体

**教材原话**：
> JDialog是Swing中的对话框窗口，用于显示临时窗口或与用户交互。JDialog继承自java.awt.Dialog类。

### 2.1 模态对话框 vs 非模态对话框

| 类型 | 说明 | 行为 |
|------|------|------|
| 模态对话框（modal） | 打开后必须先处理对话框才能回到父窗口 | 对话框会阻塞父窗口 |
| 非模态对话框（modalless） | 打开后可以在对话框和父窗口之间自由切换 | 不阻塞父窗口 |

### 2.2 JDialog构造方法

| 构造方法 | 功能描述 |
|----------|----------|
| `JDialog()` | 创建无标题无所有者的对话框 |
| `JDialog(Frame owner)` | 创建指定所有者的非模态对话框 |
| `JDialog(Frame owner, boolean modal)` | 创建指定所有者和模态的对话框 |
| `JDialog(Frame owner, String title)` | 创建指定所有者和标题的对话框 |
| `JDialog(Frame owner, String title, boolean modal)` | 创建指定所有者、标题和模态的对话框 |

### 2.3 JDialog常用方法

| 方法名 | 功能描述 |
|--------|----------|
| `void setModal(boolean modal)` | 设置是否为模态对话框 |
| `void setModalityType(ModalityType type)` | 设置模态类型 |
| `boolean isModal()` | 判断是否为模态对话框 |

### 2.4 ModalityType枚举

| 枚举值 | 功能描述 |
|--------|----------|
| `MODELESS` | 非模态，不阻塞任何窗口 |
| `DOCUMENT_MODAL` | 文档模态，阻塞同一文档中的所有窗口 |
| `APPLICATION_MODAL` | 应用程序模态，阻塞同一应用中的所有窗口 |
| `TOOLKIT_MODAL` | 工具箱模态，阻塞同一工具箱中的所有窗口 |

### 2.5 模态对话框示例

```java
JDialog modalDialog = new JDialog(parentFrame, "模态对话框", true);
modalDialog.setSize(300, 200);
modalDialog.setLocationRelativeTo(parentFrame);
modalDialog.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

JLabel label = new JLabel("这是一个模态对话框", SwingConstants.CENTER);
modalDialog.add(label, BorderLayout.CENTER);

JButton btnClose = new JButton("关闭");
btnClose.addActionListener(ev -> modalDialog.dispose());
modalDialog.add(btnClose, BorderLayout.SOUTH);

modalDialog.setVisible(true);
System.out.println("模态对话框已关闭");
```

### 2.6 非模态对话框示例

```java
JDialog nonModalDialog = new JDialog(parentFrame, "非模态对话框", false);
nonModalDialog.setSize(300, 200);
nonModalDialog.setLocationRelativeTo(parentFrame);
nonModalDialog.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

JLabel label = new JLabel("这是一个非模态对话框", SwingConstants.CENTER);
nonModalDialog.add(label, BorderLayout.CENTER);

nonModalDialog.setVisible(true);
System.out.println("非模态对话框已打开");
```

---

## 三、Content Pane内容面板

**教材原话**：
> JFrame的Content Pane（内容面板）是JFrame中用于放置其他组件的容器。

### 3.1 核心要点

- JFrame本身是一个顶层容器，不直接添加组件
- 组件应该添加到Content Pane上
- 获取Content Pane：`Container contentPane = frame.getContentPane();`
- 直接使用`frame.add(comp)`等同于`frame.getContentPane().add(comp)`
- Content Pane默认使用BorderLayout布局管理器
- 可以通过`frame.setContentPane(container)`替换Content Pane

### 3.2 Content Pane操作示例

```java
JFrame frame = new JFrame("Content Pane操作");
Container contentPane = frame.getContentPane();

System.out.println("Content Pane类型：" + contentPane.getClass().getName());
System.out.println("Content Pane布局：" + contentPane.getLayout().getClass().getName());

contentPane.setBackground(Color.LIGHT_GRAY);

JPanel panel = new JPanel();
panel.setBackground(Color.WHITE);
panel.add(new JLabel("这是JPanel中的标签"));
panel.add(new JButton("按钮"));

frame.add(panel, BorderLayout.CENTER);
```

---

## 四、窗口居中显示

### 4.1 方法一：setLocationRelativeTo(null)（推荐）

```java
frame.setLocationRelativeTo(null);
```
传入`null`表示相对于屏幕居中，最简单的方式。

### 4.2 方法二：手动计算位置

```java
Toolkit toolkit = Toolkit.getDefaultToolkit();
Dimension screenSize = toolkit.getScreenSize();
int x = (screenSize.width - frame.getWidth()) / 2;
int y = (screenSize.height - frame.getHeight()) / 2;
frame.setLocation(x, y);
```

### 4.3 方法三：使用setBounds居中

```java
Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
frame.setBounds(
    (screenSize.width - 400) / 2,
    (screenSize.height - 300) / 2,
    400, 300
);
```

---

## 五、JOptionPane快捷对话框

**教材原话**：
> JOptionPane提供了快速创建标准对话框的静态方法，无需手动创建JDialog。

### 5.1 四种快捷对话框

| 方法 | 功能 | 返回值 |
|------|------|--------|
| `showMessageDialog()` | 消息提示对话框 | void |
| `showConfirmDialog()` | 确认对话框 | int（YES_OPTION/NO_OPTION/CANCEL_OPTION） |
| `showInputDialog()` | 输入对话框 | String（用户输入内容，取消返回null） |
| `showOptionDialog()` | 自定义选项对话框 | int（选中按钮的索引） |

### 5.2 showMessageDialog() - 消息提示对话框

```java
JOptionPane.showMessageDialog(frame,
    "操作成功！", "提示",
    JOptionPane.INFORMATION_MESSAGE);
```

参数说明：
- 第1个参数：父窗口
- 第2个参数：要显示的消息内容
- 第3个参数：对话框标题
- 第4个参数：图标类型（INFORMATION_MESSAGE = 信息图标）

### 5.3 showConfirmDialog() - 确认对话框

```java
int result = JOptionPane.showConfirmDialog(frame,
    "确定要删除吗？", "确认",
    JOptionPane.YES_NO_OPTION);

if (result == JOptionPane.YES_OPTION) {
    System.out.println("用户选择了：是");
} else {
    System.out.println("用户选择了：否");
}
```

参数说明：
- 第1个参数：父窗口
- 第2个参数：提示消息
- 第3个参数：对话框标题
- 第4个参数：按钮选项（YES_NO_OPTION = 显示"是"和"否"按钮）
- 返回值：YES_OPTION / NO_OPTION / CANCEL_OPTION

### 5.4 showInputDialog() - 输入对话框

```java
String input = JOptionPane.showInputDialog(frame, "请输入姓名：");
System.out.println("用户输入：" + input);
```

参数说明：
- 第1个参数：父窗口
- 第2个参数：提示用户输入的文字
- 返回值：用户输入的字符串（点"取消"返回null）

### 5.5 showOptionDialog() - 自定义选项对话框

```java
Object[] options = {"确定", "取消", "帮助"};
int result = JOptionPane.showOptionDialog(frame,
    "请选择操作：", "选项",
    JOptionPane.DEFAULT_OPTION,
    JOptionPane.QUESTION_MESSAGE,
    null, options, options[0]);
System.out.println("用户选择索引：" + result);
```

参数说明：
- 第1个参数：父窗口
- 第2个参数：提示消息
- 第3个参数：对话框标题
- 第4个参数：选项类型（DEFAULT_OPTION = 自定义选项）
- 第5个参数：图标类型（QUESTION_MESSAGE = 问号图标）
- 第6个参数：自定义图标（null = 使用默认图标）
- 第7个参数：按钮数组（自定义的按钮文本）
- 第8个参数：默认选中的按钮

---

## 六、知识点关系图

```
常用窗体
├─→ JFrame窗体
│      ├─→ 构造方法（JFrame() / JFrame(String title)）
│      ├─→ 常用方法（setSize / setLocation / setVisible等）
│      ├─→ 关闭操作4个常量（EXIT / HIDE / DISPOSE / DO_NOTHING）
│      └─→ Content Pane内容面板（默认BorderLayout）
│
├─→ JDialog对话框
│      ├─→ 模态 vs 非模态
│      ├─→ 构造方法（owner / title / modal）
│      └─→ ModalityType枚举（MODELESS / DOCUMENT / APPLICATION / TOOLKIT）
│
├─→ 窗口居中显示
│      ├─→ setLocationRelativeTo(null)（推荐）
│      ├─→ 手动计算位置
│      └─→ setBounds居中
│
└─→ JOptionPane快捷对话框
       ├─→ showMessageDialog()（消息提示）
       ├─→ showConfirmDialog()（确认选择）
       ├─→ showInputDialog()（输入内容）
       └─→ showOptionDialog()（自定义选项）
```

---

## 七、重点总结

### 7.1 必须掌握的知识点

| 知识点 | 重要程度 | 考试频率 | 实际应用 |
|--------|---------|---------|---------|
| JFrame构造方法和常用方法 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| 关闭操作4个常量的区别 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| Content Pane内容面板 | ⭐⭐⭐⭐ | 中 | 高 |
| 模态对话框 vs 非模态对话框 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| JDialog构造方法 | ⭐⭐⭐⭐ | 中 | 高 |
| ModalityType枚举 | ⭐⭐⭐ | 低 | 中 |
| 窗口居中显示 | ⭐⭐⭐⭐ | 中 | 高 |
| JOptionPane四种快捷对话框 | ⭐⭐⭐⭐⭐ | 中 | 高 |

### 7.2 常见面试题

1. **JFrame的关闭操作有哪几种？默认是哪种？**
2. **JFrame的Content Pane是什么？默认使用什么布局？**
3. **模态对话框和非模态对话框的区别？**
4. **JDialog的ModalityType有哪些？**
5. **如何让窗口居中显示？**
6. **JOptionPane提供了哪几种快捷对话框？**
7. **frame.add(comp)和frame.getContentPane().add(comp)有什么关系？**

### 7.3 易错点提醒

1. ❌ 忘记调用`setVisible(true)`导致窗口不显示
2. ❌ 忘记调用`setSize()`导致窗口大小为0×0
3. ❌ 混淆EXIT_ON_CLOSE和DISPOSE_ON_CLOSE（前者退出程序，后者仅释放资源）
4. ❌ 误以为JFrame可以直接添加组件（实际是添加到Content Pane）
5. ❌ 在模态对话框中不理解`setVisible(true)`的阻塞行为
6. ❌ JOptionPane.showInputDialog()点"取消"返回null，忘记判空
7. ❌ 使用绝对布局（setLayout(null)）时忘记调用setBounds()

---

## 八、学习建议

### 8.1 学习顺序

1. **掌握JFrame基本创建** → 构造方法、setSize、setVisible
2. **理解关闭操作** → 4个常量的区别与适用场景
3. **学习Content Pane** → 内容面板的概念和操作
4. **掌握JDialog** → 模态与非模态的区别
5. **学习窗口居中** → setLocationRelativeTo(null)
6. **掌握JOptionPane** → 四种快捷对话框的使用

### 8.2 实践建议

1. ✅ 运行SectionEleven02.java，观察5个示例的效果
2. ✅ 运行MyDialog.java，体验模态对话框的阻塞行为
3. ✅ 尝试不同的关闭操作常量，观察行为差异
4. ✅ 尝试JOptionPane的四种对话框，理解返回值含义
5. ✅ 尝试手动计算窗口居中位置，对比setLocationRelativeTo(null)

### 8.3 调试技巧

1. 使用`frame.getDefaultCloseOperation()`查看当前关闭操作
2. 使用`frame.getContentPane().getLayout().getClass().getName()`查看Content Pane的布局类型
3. 在模态对话框`setVisible(true)`前后添加打印语句，验证阻塞行为

---

## 九、扩展阅读

### 9.1 相关知识点

- **Swing概述**（11.1）
- **常用布局管理器**（11.3）
- **JPanel和JScrollPane**（11.4）
- **Swing事件处理**（11.9）
- **WindowListener窗口事件**

### 9.2 推荐资源

- 《Java 核心技术》第 8 章：对话框与框架
- Oracle 官方文档：How to Make Dialogs
- JDK 25 API 文档：JFrame、JDialog、JOptionPane

---

## 十、代码清单

示例代码位置：
```
d:\project\java_project\src\My_Java_Lessons.Section11\No11_2\SectionEleven02.java
d:\project\java_project\src\My_Java_Lessons.Section11\No11_2\MyDialog.java
```

运行示例：
```bash
# 编译
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_2/SectionEleven02.java
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_2/MyDialog.java

# 运行 SectionEleven02（JFrame、JDialog、JOptionPane演示）
java -cp out/production/java_project My_Java_Lessons.Section11.No11_2.SectionEleven02

# 运行 MyDialog（自定义模态对话框）
java -cp out/production/java_project My_Java_Lessons.Section11.No11_2.MyFrame
```

---

**📝 最后更新**：2026-05-31
**✏️ 作者**：教学示例
**📚 适用**：Java 初学者，第 11 章第 2 节学习总结
**☕ JDK**：JDK 25 LTS
