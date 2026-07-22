# Section 11.7 知识点总结 - 按钮组件

## 📚 目录结构

```
My_Java_Lessons.Section11/No11_7/
├── SectionEleven07.java    # 11.7 按钮组件综合演示
├── JButtonTest.java        # JButton 按钮样式示例
├── CheckBoxTest.java       # JCheckBox 复选框示例
├── RadioButtonTest.java    # JRadioButton 单选按钮示例
└── icon.png                # 图标资源文件
```

---

## 一、按钮组件的概念

**教材原话**：
> Swing 中按钮组件是 GUI 编程中最常用的组件之一，包括普通按钮（JButton）、单选按钮（JRadioButton）和复选框（JCheckBox）。它们都继承自 AbstractButton 类，因此具有许多共同的方法和特性。

---

## 二、AbstractButton——所有按钮的父类

### 2.1 继承体系

```
JComponent
└── AbstractButton（所有按钮的公共父类）
    ├── JButton（普通按钮）
    ├── JToggleButton（切换按钮）
    │   ├── JRadioButton（单选按钮）
    │   └── JCheckBox（复选框）
    └── JMenuItem（菜单项）
        ├── JMenu（菜单）
        ├── JMenuItem（菜单项）
        ├── JCheckBoxMenuItem（复选框菜单项）
        └── JRadioButtonMenuItem（单选按钮菜单项）
```

### 2.2 AbstractButton 通用方法

| 方法 | 说明 |
|------|------|
| `setText(String text)` | 设置按钮文本 |
| `getText()` | 获取按钮文本 |
| `setIcon(Icon icon)` | 设置按钮图标 |
| `getIcon()` | 获取按钮图标 |
| `setSelected(boolean b)` | 设置选中状态 |
| `isSelected()` | 判断是否选中 |
| `setEnabled(boolean b)` | 设置是否可用 |
| `setMnemonic(int mnemonic)` | 设置快捷键（助记符） |
| `setToolTipText(String text)` | 设置提示文本 |
| `addActionListener(ActionListener l)` | 添加动作监听器 |
| `removeActionListener(ActionListener l)` | 移除动作监听器 |
| `addItemListener(ItemListener l)` | 添加项监听器 |
| `setHorizontalAlignment(int alignment)` | 设置水平对齐方式 |
| `setVerticalAlignment(int alignment)` | 设置垂直对齐方式 |

---

## 三、JButton 普通按钮

### 3.1 概述

**教材原话**：
> JButton 是 Swing 中最常用的按钮组件，用于触发某个动作事件。JButton 可以显示文本、图标或同时显示文本和图标。

### 3.2 构造方法

| 构造方法 | 说明 |
|---------|------|
| `JButton()` | 创建一个无文本、无图标的按钮 |
| `JButton(String text)` | 创建一个带文本的按钮 |
| `JButton(Icon icon)` | 创建一个带图标的按钮 |
| `JButton(String text, Icon icon)` | 创建一个带文本和图标的按钮 |
| `JButton(Action a)` | 创建一个带 Action 的按钮 |

### 3.3 常用方法

| 方法 | 说明 |
|------|------|
| `setText(String text)` | 设置按钮上显示的文本 |
| `getText()` | 获取按钮上显示的文本 |
| `setEnabled(boolean b)` | 设置按钮是否可用（false 时按钮变灰） |
| `setMnemonic(int mnemonic)` | 设置快捷键，如 `KeyEvent.VK_A` |
| `addActionListener(ActionListener l)` | 添加按钮点击事件监听器 |
| `setToolTipText(String text)` | 设置鼠标悬停时的提示文本 |
| `setIcon(Icon icon)` | 设置按钮图标 |
| `setPressedIcon(Icon icon)` | 设置按下时的图标 |
| `setRolloverIcon(Icon icon)` | 设置鼠标经过时的图标 |
| `setBorderPainted(boolean b)` | 设置是否绘制边框 |
| `setContentAreaFilled(boolean b)` | 设置是否填充内容区域 |
| `setFocusPainted(boolean b)` | 设置是否绘制焦点边框 |

### 3.4 代码示例

```java
JButton btn = new JButton("点击我");
btn.setToolTipText("这是一个按钮");
btn.setMnemonic(KeyEvent.VK_C);
btn.addActionListener(e -> {
    System.out.println("按钮被点击了！");
});
```

### 3.5 按钮样式设置示例

```java
JButton disabledBtn = new JButton("不可用按钮");
disabledBtn.setEnabled(false);

JButton bgBtn = new JButton("背景色按钮");
bgBtn.setBackground(Color.YELLOW);
bgBtn.setOpaque(true);

JButton borderBtn = new JButton("无边框按钮");
borderBtn.setBorderPainted(false);

JButton iconBtn = new JButton("图标按钮", new ImageIcon("icon.png"));
```

---

## 四、JRadioButton 单选按钮

### 4.1 概述

**教材原话**：
> JRadioButton 是单选按钮，在同一按钮组中只能选择其中一个选项。JRadioButton 本身并不具备互斥功能，必须配合 ButtonGroup 类才能实现单选效果。

### 4.2 构造方法

| 构造方法 | 说明 |
|---------|------|
| `JRadioButton()` | 创建一个无文本、未选中的单选按钮 |
| `JRadioButton(String text)` | 创建一个带文本、未选中的单选按钮 |
| `JRadioButton(String text, boolean selected)` | 创建一个带文本的单选按钮，并指定选中状态 |
| `JRadioButton(Icon icon)` | 创建一个带图标、未选中的单选按钮 |
| `JRadioButton(String text, Icon icon)` | 创建一个带文本和图标的单选按钮 |
| `JRadioButton(String text, Icon icon, boolean selected)` | 创建一个带文本、图标和选中状态的单选按钮 |

### 4.3 常用方法

| 方法 | 说明 |
|------|------|
| `setSelected(boolean b)` | 设置选中状态 |
| `isSelected()` | 判断是否选中 |

### 4.4 ButtonGroup 按钮组

ButtonGroup 用于将多个 JRadioButton 组合在一起，实现互斥选择效果。

| 方法 | 说明 |
|------|------|
| `add(AbstractButton b)` | 将按钮添加到按钮组 |
| `remove(AbstractButton b)` | 从按钮组中移除按钮 |
| `getButtonCount()` | 获取按钮组中按钮的数量 |
| `clearSelection()` | 清除按钮组中所有按钮的选中状态 |
| `getElements()` | 获取按钮组中所有按钮的枚举 |

### 4.5 代码示例

```java
JRadioButton maleBtn = new JRadioButton("男", true);
JRadioButton femaleBtn = new JRadioButton("女");

ButtonGroup genderGroup = new ButtonGroup();
genderGroup.add(maleBtn);
genderGroup.add(femaleBtn);

maleBtn.addActionListener(e -> {
    System.out.println("选择了：男");
});
```

> ⚠️ **注意**：ButtonGroup 不是可视化组件，不会在界面上显示。它仅用于逻辑上的分组，控制互斥行为。界面布局仍需单独添加每个 JRadioButton。

---

## 五、JCheckBox 复选框

### 5.1 概述

**教材原话**：
> JCheckBox 是复选框组件，用户可以同时选中多个复选框，各选项之间不存在互斥关系。复选框通常用于让用户选择一个或多个选项。

### 5.2 构造方法

| 构造方法 | 说明 |
|---------|------|
| `JCheckBox()` | 创建一个无文本、未选中的复选框 |
| `JCheckBox(String text)` | 创建一个带文本、未选中的复选框 |
| `JCheckBox(String text, boolean selected)` | 创建一个带文本的复选框，并指定选中状态 |
| `JCheckBox(Icon icon)` | 创建一个带图标、未选中的复选框 |
| `JCheckBox(String text, Icon icon)` | 创建一个带文本和图标的复选框 |
| `JCheckBox(String text, Icon icon, boolean selected)` | 创建一个带文本、图标和选中状态的复选框 |

### 5.3 常用方法

| 方法 | 说明 |
|------|------|
| `setSelected(boolean b)` | 设置选中状态 |
| `isSelected()` | 判断是否选中 |

### 5.4 代码示例

```java
JCheckBox readBox = new JCheckBox("阅读");
JCheckBox musicBox = new JCheckBox("音乐");
JCheckBox sportBox = new JCheckBox("运动", true);

readBox.addItemListener(e -> {
    if (e.getStateChange() == ItemEvent.SELECTED) {
        System.out.println("选中了阅读");
    }
});
```

---

## 六、JRadioButton vs JCheckBox 对比

| 对比项 | JRadioButton | JCheckBox |
|--------|-------------|-----------|
| 选择方式 | 单选（同一组中只能选一个） | 多选（可同时选多个） |
| 互斥性 | 互斥（需配合 ButtonGroup） | 非互斥 |
| 典型场景 | 性别选择、支付方式选择 | 爱好选择、功能开关 |
| 默认图标 | 圆形 ○/◉ | 方形 □/☑ |
| 配合组件 | ButtonGroup | 无需 |
| 事件监听 | ActionListener / ItemListener | ItemListener |
| 选中切换 | 选中后不可取消（除非选其他项） | 选中后可再次点击取消 |

---

## 七、知识点关系图

```
按钮组件
├─→ AbstractButton（公共父类）
│      ├─→ 通用方法：setText / getText / setIcon / setEnabled
│      └─→ 通用事件：ActionListener / ItemListener
│
├─→ JButton（普通按钮）
│      ├─→ 构造方法：文本 / 图标 / 文本+图标
│      ├─→ 常用方法：setToolTipText / setMnemonic
│      └─→ 用途：触发动作
│
├─→ JRadioButton（单选按钮）
│      ├─→ 构造方法：文本 / 图标 / 选中状态
│      ├─→ 常用方法：setSelected / isSelected
│      ├─→ ButtonGroup（按钮组）
│      │      ├─→ add / remove
│      │      ├─→ getButtonCount
│      │      └─→ clearSelection
│      └─→ 用途：互斥选择
│
└─→ JCheckBox（复选框）
       ├─→ 构造方法：文本 / 图标 / 选中状态
       ├─→ 常用方法：setSelected / isSelected
       └─→ 用途：多选选择
```

---

## 八、重点总结

### 8.1 必须掌握的知识点

| 知识点 | 重要程度 | 考试频率 | 实际应用 |
|--------|---------|---------|---------|
| JButton 构造方法与常用方法 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| JRadioButton 与 ButtonGroup 配合 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| JCheckBox 的使用 | ⭐⭐⭐⭐ | 中 | 高 |
| AbstractButton 公共方法 | ⭐⭐⭐⭐ | 中 | 高 |
| JRadioButton vs JCheckBox 区别 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| 按钮事件监听（ActionListener / ItemListener） | ⭐⭐⭐⭐⭐ | 高 | 高 |

### 8.2 常见面试题

1. **JRadioButton 如何实现单选效果？**
2. **JRadioButton 和 JCheckBox 的区别是什么？**
3. **ButtonGroup 的作用是什么？它是可视化组件吗？**
4. **AbstractButton 有哪些子类？**
5. **如何设置 JButton 不可用？不可用时外观有什么变化？**
6. **JButton 上如何同时显示文本和图标？**

### 8.3 易错点提醒

1. ❌ 忘记将 JRadioButton 添加到 ButtonGroup，导致无法实现互斥效果
2. ❌ 误以为 ButtonGroup 是可视化组件，将其添加到容器中
3. ❌ 混淆 JRadioButton 和 JCheckBox 的使用场景
4. ❌ 在 JRadioButton 的 ActionListener 中直接判断选中状态，应使用 isSelected() 方法
5. ❌ 以为 JRadioButton 选中后可以点击取消选中，实际上需要选择同组其他按钮才能切换

---

## 九、学习建议

### 9.1 学习顺序

1. **先学习 JButton** → 最基础的按钮组件
2. **学习 JRadioButton** → 理解单选与 ButtonGroup
3. **学习 JCheckBox** → 理解多选
4. **对比 JRadioButton 与 JCheckBox** → 理解互斥与非互斥
5. **理解 AbstractButton** → 掌握公共父类

### 9.2 实践建议

1. ✅ 创建一个包含各种样式 JButton 的窗口，观察不同属性的效果
2. ✅ 实现一个性别选择界面，练习 JRadioButton + ButtonGroup
3. ✅ 实现一个爱好选择界面，练习 JCheckBox
4. ✅ 尝试不使用 ButtonGroup，观察 JRadioButton 的行为

### 9.3 调试技巧

1. 使用 `isSelected()` 在控制台输出按钮的选中状态
2. 使用 `getButtonCount()` 检查 ButtonGroup 中的按钮数量
3. 使用 `setToolTipText()` 为按钮添加提示信息，方便调试

---

## 十、扩展阅读

### 10.1 相关知识点

- **Swing 常用窗体**（11.1）
- **常用布局管理器**（11.2）
- **标签组件与图标**（11.3）
- **事件监听器**（11.9）

### 10.2 推荐资源

- 《Java 核心技术》卷Ⅱ：Swing 按钮组件
- Oracle 官方文档：[JButton](https://docs.oracle.com/en/java/javase/25/docs/api/java.desktop/javax/swing/JButton.html)
- Oracle 官方文档：[JRadioButton](https://docs.oracle.com/en/java/javase/25/docs/api/java.desktop/javax/swing/JRadioButton.html)
- Oracle 官方文档：[JCheckBox](https://docs.oracle.com/en/java/javase/25/docs/api/java.desktop/javax/swing/JCheckBox.html)

---

## 十一、代码清单

示例代码位置：
```
d:\project\java_project\src\My_Java_Lessons.Section11\No11_7\SectionEleven07.java
d:\project\java_project\src\My_Java_Lessons.Section11\No11_7\JButtonTest.java
d:\project\java_project\src\My_Java_Lessons.Section11\No11_7\CheckBoxTest.java
d:\project\java_project\src\My_Java_Lessons.Section11\No11_7\RadioButtonTest.java
```

运行示例：
```bash
# 编译
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_7/SectionEleven07.java

# 运行
java -cp out/production/java_project My_Java_Lessons.Section11.No11_7.SectionEleven07

# 编译运行 JButtonTest
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_7/JButtonTest.java
java -cp out/production/java_project My_Java_Lessons.Section11.No11_7.JButtonTest

# 编译运行 CheckBoxTest
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_7/CheckBoxTest.java
java -cp out/production/java_project My_Java_Lessons.Section11.No11_7.CheckBoxTest

# 编译运行 RadioButtonTest
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_7/RadioButtonTest.java
java -cp out/production/java_project My_Java_Lessons.Section11.No11_7.RadioButtonTest
```

---

**📝 最后更新**：2026-05-31
**✏️ 作者**：教学示例
**📚 适用**：Java 初学者，第 11 章第 7 节学习总结
