# Section 11.4 知识点总结 - 常用面板

## 📚 目录结构

```
My_Java_Lessons.Section11/No11_4/
├── SectionEleven04.java    # 11.4 常用面板（JPanel 和 JScrollPane 演示）
├── JPanelTest.java         # JPanel 嵌套布局示例
└── JScrollPaneTest.java    # JScrollPane 滚动面板示例
```

---

## 一、面板的概念

**教材原话**：
> 在 Swing 中，面板（Panel）是一种中间容器，用于将多个组件组合在一起，形成更复杂的布局结构。面板不能独立显示，必须添加到顶层容器（如 JFrame）中。Swing 提供了多种面板，其中最常用的是 JPanel 和 JScrollPane。

---

## 二、JPanel 面板

### 2.1 JPanel 概述

**教材原话**：
> JPanel 是最常用的中间容器，继承自 java.awt.Container，它是一个轻量级容器，可以包含其他组件，也可以嵌套使用，但不能独立显示，必须依赖于顶层容器（如 JFrame、JDialog、JApplet（已过时）、JWindow）。JPanel 默认使用 FlowLayout 布局管理器，可以通过构造方法或 setLayout() 方法指定其他布局。

### 2.2 构造方法

| 构造方法 | 功能描述 |
|---|---|
| `JPanel()` | 创建一个默认 FlowLayout 的面板 |
| `JPanel(LayoutManager layout)` | 创建一个指定布局管理器的面板 |

### 2.3 常用方法

| 方法名 | 功能描述 |
|---|---|
| `add(Component comp)` | 向面板中添加组件 |
| `setLayout(LayoutManager manager)` | 设置面板的布局管理器 |
| `setBackground(Color bg)` | 设置面板的背景颜色 |
| `setBorder(Border border)` | 设置面板的边框 |

### 2.4 JPanel 的特点

- ✅ 默认使用 FlowLayout 布局
- ✅ 可以嵌套使用（面板中可以再放面板）
- ✅ 可以设置边框（如 TitledBorder、EmptyBorder 等）
- ✅ 可以设置背景颜色和透明度

### 2.5 JPanel 嵌套布局示例

**教材原话**：
> 面板中可以再放面板，这是实际开发中最常用的布局方式：外层用 BorderLayout 划分大区域，每个区域内部再用不同的布局管理器放置子组件。

```java
JPanel outerPanel = new JPanel(new BorderLayout());
outerPanel.setBorder(new TitledBorder("外部面板 (BorderLayout)"));

JPanel northPanel = new JPanel();
northPanel.setBackground(Color.LIGHT_GRAY);
northPanel.add(new JLabel("北部面板"));
outerPanel.add(northPanel, BorderLayout.NORTH);

JPanel centerPanel = new JPanel(new FlowLayout());
centerPanel.setBorder(new TitledBorder("中部面板 (FlowLayout)"));
centerPanel.add(new JButton("按钮1"));
centerPanel.add(new JButton("按钮2"));
outerPanel.add(centerPanel, BorderLayout.CENTER);
```

---

## 三、JScrollPane 滚动面板

### 3.1 JScrollPane 概述

**教材原话**：
> JScrollPane 为组件提供滚动功能，当组件的内容超出可视区域时，可以通过滚动条来查看全部内容。JScrollPane 常用于包裹 JTextArea、JList、JTable 等组件。

### 3.2 构造方法

| 构造方法 | 功能描述 |
|---|---|
| `JScrollPane()` | 创建一个空的滚动面板 |
| `JScrollPane(Component view)` | 创建一个包含指定组件的滚动面板 |

### 3.3 常用方法

| 方法名 | 功能描述 |
|---|---|
| `setHorizontalScrollBarPolicy(int policy)` | 设置水平滚动条策略 |
| `setVerticalScrollBarPolicy(int policy)` | 设置垂直滚动条策略 |

### 3.4 滚动条策略常量

| 常量 | 功能描述 |
|---|---|
| `HORIZONTAL_SCROLLBAR_ALWAYS` | 水平滚动条始终显示 |
| `HORIZONTAL_SCROLLBAR_AS_NEEDED` | 水平滚动条需要时显示（默认） |
| `HORIZONTAL_SCROLLBAR_NEVER` | 水平滚动条从不显示 |
| `VERTICAL_SCROLLBAR_ALWAYS` | 垂直滚动条始终显示 |
| `VERTICAL_SCROLLBAR_AS_NEEDED` | 垂直滚动条需要时显示（默认） |
| `VERTICAL_SCROLLBAR_NEVER` | 垂直滚动条从不显示 |

### 3.5 JScrollPane 使用示例

```java
JTextArea textArea = new JTextArea();
for (int i = 1; i <= 50; i++) {
    textArea.append("第 " + i + " 行：这是一段很长的文本内容。\n");
}
textArea.setLineWrap(true);

JScrollPane scrollPane = new JScrollPane(textArea);
scrollPane.setBorder(new TitledBorder("带滚动条的文本区域"));
frame.add(scrollPane);
```

---

## 四、常用边框类型

### 4.1 边框概述

Swing 提供了多种边框类型，用于美化面板外观。边框可以通过 `setBorder()` 方法设置，也可以通过 `BorderFactory` 工厂类创建。

### 4.2 边框类型一览

| 边框类型 | 功能描述 | 创建方式 |
|---|---|---|
| `TitledBorder` | 带标题的边框，常用于分组显示 | `BorderFactory.createTitledBorder("标题")` 或 `new TitledBorder("标题")` |
| `EmptyBorder` | 空边框，只留空白，不显示边框线 | `BorderFactory.createEmptyBorder(10, 10, 10, 10)` 或 `new EmptyBorder(10, 10, 10, 10)` |
| `LineBorder` | 线条边框，显示简单的线条 | `BorderFactory.createLineBorder(Color.GRAY)` |
| `EtchedBorder` | 蚀刻边框，有立体感的凹陷或凸起效果 | `BorderFactory.createEtchedBorder()` |
| `BevelBorder` | 斜面边框，有凸起或凹陷的斜面效果 | `BorderFactory.createBevelBorder(BevelBorder.RAISED)` |
| `CompoundBorder` | 复合边框，可以组合两个边框 | `BorderFactory.createCompoundBorder(outer, inner)` |

### 4.3 边框使用示例

```java
panel.setBorder(BorderFactory.createTitledBorder("标题"));
panel.setBorder(new EmptyBorder(10, 10, 10, 10));
panel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
```

---

## 五、知识点关系图

```
常用面板
├─→ JPanel 面板
│      ├─→ 构造方法（默认 FlowLayout / 指定布局）
│      ├─→ 常用方法（add, setLayout, setBackground, setBorder）
│      ├─→ 特点（可嵌套, 可设边框, 可设背景色）
│      └─→ 嵌套布局（外层 BorderLayout + 内层各种布局）
│
├─→ JScrollPane 滚动面板
│      ├─→ 构造方法（空面板 / 包含组件）
│      ├─→ 常用方法（setHorizontalScrollBarPolicy, setVerticalScrollBarPolicy）
│      └─→ 滚动条策略（ALWAYS / AS_NEEDED / NEVER）
│
└─→ 常用边框类型
       ├─→ TitledBorder（带标题边框）
       ├─→ EmptyBorder（空边框/留白）
       ├─→ LineBorder（线条边框）
       ├─→ EtchedBorder（蚀刻边框）
       ├─→ BevelBorder（斜面边框）
       └─→ CompoundBorder（复合边框）
```

---

## 六、重点总结

### 6.1 必须掌握的知识点

| 知识点 | 重要程度 | 考试频率 | 实际应用 |
|---|---|---|---|
| JPanel 的概念与构造方法 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| JPanel 默认 FlowLayout | ⭐⭐⭐⭐ | 高 | 高 |
| JPanel 嵌套布局 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| JScrollPane 的用法 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| 滚动条策略常量 | ⭐⭐⭐⭐ | 中 | 高 |
| 常用边框类型 | ⭐⭐⭐ | 中 | 中 |

### 6.2 常见面试题

1. **JPanel 和 JFrame 的区别是什么？**
2. **JPanel 默认使用什么布局管理器？**
3. **JScrollPane 的作用是什么？常用于包裹哪些组件？**
4. **JScrollPane 的三种滚动条策略分别是什么？**
5. **如何在 JPanel 中实现嵌套布局？**
6. **TitledBorder 和 EmptyBorder 的区别是什么？**

### 6.3 易错点提醒

1. ❌ 忘记 JPanel 不能独立显示，必须添加到顶层容器
2. ❌ 不知道 JPanel 默认使用 FlowLayout，误以为是 BorderLayout
3. ❌ 将组件直接添加到 JScrollPane，而不是通过构造方法包裹
4. ❌ 混淆滚动条策略常量的水平（HORIZONTAL）和垂直（VERTICAL）
5. ❌ 使用 EmptyBorder 时参数顺序记错（上、左、下、右 vs 上、右、下、左），正确顺序为上、左、下、右
6. ❌ 忘记 JTextArea 需要配合 JScrollPane 才能显示滚动条

---

## 七、学习建议

### 7.1 学习顺序

1. **先理解面板的概念** → 面板是中间容器，不能独立显示
2. **学习 JPanel** → 构造方法、常用方法、默认布局
3. **掌握 JPanel 嵌套** → 外层 BorderLayout + 内层各种布局
4. **学习 JScrollPane** → 滚动面板的用法和滚动条策略
5. **了解常用边框** → TitledBorder、EmptyBorder 等

### 7.2 实践建议

1. ✅ 动手创建多个不同颜色的 JPanel，观察布局效果
2. ✅ 尝试 JPanel 嵌套布局，模拟实际项目中的界面结构
3. ✅ 将 JTextArea 放入 JScrollPane，对比有无滚动条的效果
4. ✅ 分别设置三种滚动条策略，观察显示差异
5. ✅ 为面板设置不同类型的边框，观察视觉效果

### 7.3 调试技巧

1. 为每个面板设置不同的背景颜色，方便区分面板边界
2. 使用 TitledBorder 为面板添加标题，便于识别各区域
3. 调整窗口大小，观察滚动条的显示与隐藏行为

---

## 八、扩展阅读

### 8.1 相关知识点

- **Swing 顶层容器**（11.1 JFrame）
- **布局管理器**（11.3 BorderLayout / FlowLayout / GridLayout）
- **JLabel 标签组件**（11.5）
- **文本组件**（11.6 JTextArea 配合 JScrollPane）

### 8.2 推荐资源

- 《Java 核心技术》第 12 章：Swing 基础
- Oracle 官方文档：How to Use Panels
- Oracle 官方文档：How to Use Scroll Panes

---

## 九、代码清单

示例代码位置：
```
d:\project\java_project\src\My_Java_Lessons.Section11\No11_4\SectionEleven04.java    # JPanel 和 JScrollPane 演示
d:\project\java_project\src\My_Java_Lessons.Section11\No11_4\JPanelTest.java         # JPanel 嵌套布局示例
d:\project\java_project\src\My_Java_Lessons.Section11\No11_4\JScrollPaneTest.java    # JScrollPane 滚动面板示例
```

运行示例：
```bash
# 编译
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_4/SectionEleven04.java

# 运行
java -cp out/production/java_project My_Java_Lessons.Section11.No11_4.SectionEleven04
```

```bash
# 编译 JPanelTest
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_4/JPanelTest.java

# 运行
java -cp out/production/java_project My_Java_Lessons.Section11.No11_4.JPanelTest
```

```bash
# 编译 JScrollPaneTest
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_4/JScrollPaneTest.java

# 运行
java -cp out/production/java_project My_Java_Lessons.Section11.No11_4.JScrollPaneTest
```

---

**📝 最后更新**：2026-05-31
**✏️ 作者**：教学示例
**📚 适用**：Java 初学者，第 11 章第 4 节学习总结
**☕ JDK**：JDK 25 LTS