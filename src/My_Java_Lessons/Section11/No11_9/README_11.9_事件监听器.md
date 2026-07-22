# Section 11.9 知识点总结 - 事件监听器

## 📚 目录结构

```
My_Java_Lessons.Section11/No11_9/
├── SectionEleven09.java        # 11.9 事件监听器综合演示
├── SimpleEvent.java            # 简单按钮点击事件示例
├── MouseOper_Example.java      # 鼠标事件示例（MouseAdapter）
├── KeyBoard_Example.java       # 虚拟键盘示例（KeyListener）
└── WindowListener_Example.java # 窗体生命周期事件示例
```

---

## 一、事件监听器的概念

**教材原话**：
> Swing 中的事件处理机制采用委托事件模型（Delegation Event Model），由事件源、事件和事件监听器三部分组成。当用户在事件源上执行操作时，事件源会生成相应的事件对象，并通知已注册的事件监听器，由监听器中的方法来处理该事件。

---

## 二、动作事件监听器（ActionListener）

### 2.1 概述

**教材原话**：
> ActionListener 是最常用的事件监听器，用于处理按钮点击、菜单项选择、文本框回车等动作事件。ActionListener 接口只有一个方法 actionPerformed，当动作事件发生时被调用。

### 2.2 接口方法

| 方法 | 说明 |
|------|------|
| `void actionPerformed(ActionEvent e)` | 当动作事件发生时调用 |

### 2.3 ActionEvent 常用方法

| 方法 | 说明 |
|------|------|
| `getActionCommand()` | 获取与事件关联的命令字符串 |
| `getSource()` | 获取事件源对象 |
| `getModifiers()` | 获取事件发生时按下的修饰键 |
| `getWhen()` | 获取事件发生的时间戳 |
| `getID()` | 获取事件类型 |

### 2.4 常见事件源

| 事件源 | 触发时机 |
|--------|---------|
| JButton | 按钮被点击 |
| JTextField | 文本框中按回车键 |
| JMenuItem | 菜单项被选择 |
| JRadioButton | 单选按钮被选择 |
| JCheckBox | 复选框被点击 |
| Timer | 定时器触发 |

### 2.5 代码示例

```java
JButton btn = new JButton("点击我");
btn.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("按钮被点击了！");
        System.out.println("命令：" + e.getActionCommand());
        System.out.println("事件源：" + e.getSource());
    }
});
```

Lambda 简写：
```java
btn.addActionListener(e -> System.out.println("按钮被点击了！"));
```

---

## 三、键盘事件监听器（KeyListener）

### 3.1 概述

**教材原话**：
> KeyListener 用于监听键盘事件，当用户按下、释放或敲击键盘上的键时触发。KeyListener 接口定义了三个方法，分别对应三种键盘事件。

### 3.2 接口方法

| 方法 | 说明 |
|------|------|
| `void keyTyped(KeyEvent e)` | 键入某个键时调用（字符输入） |
| `void keyPressed(KeyEvent e)` | 按下某个键时调用 |
| `void keyReleased(KeyEvent e)` | 释放某个键时调用 |

> ⚠️ **注意**：`keyTyped` 只在产生字符输入时触发（如字母、数字），不产生字符的键（如 Shift、Ctrl、方向键）不会触发 `keyTyped`，但会触发 `keyPressed` 和 `keyReleased`。

### 3.3 KeyEvent 常用方法

| 方法 | 说明 |
|------|------|
| `getKeyCode()` | 获取键码（整数） |
| `getKeyChar()` | 获取键入的字符 |
| `getKeyText(int keyCode)` | 获取键码对应的文本描述 |
| `isShiftDown()` | 判断 Shift 键是否按下 |
| `isControlDown()` | 判断 Ctrl 键是否按下 |
| `isAltDown()` | 判断 Alt 键是否按下 |
| `isMetaDown()` | 判断 Meta 键是否按下 |
| `getModifiersEx()` | 获取扩展修饰键 |

### 3.4 常用键码常量

| 键码常量 | 说明 |
|---------|------|
| `KeyEvent.VK_ENTER` | 回车键 |
| `KeyEvent.VK_ESCAPE` | Esc 键 |
| `KeyEvent.VK_TAB` | Tab 键 |
| `KeyEvent.VK_BACK_SPACE` | 退格键 |
| `KeyEvent.VK_DELETE` | 删除键 |
| `KeyEvent.VK_UP` | 上方向键 |
| `KeyEvent.VK_DOWN` | 下方向键 |
| `KeyEvent.VK_LEFT` | 左方向键 |
| `KeyEvent.VK_RIGHT` | 右方向键 |
| `KeyEvent.VK_SPACE` | 空格键 |
| `KeyEvent.VK_SHIFT` | Shift 键 |
| `KeyEvent.VK_CONTROL` | Ctrl 键 |
| `KeyEvent.VK_ALT` | Alt 键 |
| `KeyEvent.VK_A` ~ `KeyEvent.VK_Z` | A~Z 字母键 |
| `KeyEvent.VK_0` ~ `KeyEvent.VK_9` | 0~9 数字键 |
| `KeyEvent.VK_F1` ~ `KeyEvent.VK_F12` | F1~F12 功能键 |

### 3.5 代码示例

```java
component.addKeyListener(new KeyListener() {
    @Override
    public void keyTyped(KeyEvent e) {
        System.out.println("键入字符：" + e.getKeyChar());
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        System.out.println("按下键：" + KeyEvent.getKeyText(code));
        if (code == KeyEvent.VK_ENTER) {
            System.out.println("按下了回车键");
        }
        if (e.isControlDown() && code == KeyEvent.VK_S) {
            System.out.println("Ctrl+S 保存");
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        System.out.println("释放键：" + KeyEvent.getKeyText(e.getKeyCode()));
    }
});
```

---

## 四、鼠标事件监听器（MouseListener + MouseMotionListener）

### 4.1 概述

**教材原话**：
> 鼠标事件由 MouseListener 和 MouseMotionListener 两个接口来处理。MouseListener 处理鼠标的点击、按下、释放、进入和退出事件；MouseMotionListener 处理鼠标的移动和拖动事件。

### 4.2 MouseListener 接口方法

| 方法 | 说明 |
|------|------|
| `void mouseClicked(MouseEvent e)` | 鼠标点击（按下并释放）时调用 |
| `void mousePressed(MouseEvent e)` | 鼠标按下时调用 |
| `void mouseReleased(MouseEvent e)` | 鼠标释放时调用 |
| `void mouseEntered(MouseEvent e)` | 鼠标进入组件区域时调用 |
| `void mouseExited(MouseEvent e)` | 鼠标离开组件区域时调用 |

### 4.3 MouseMotionListener 接口方法

| 方法 | 说明 |
|------|------|
| `void mouseDragged(MouseEvent e)` | 鼠标拖动时调用（按住按钮移动） |
| `void mouseMoved(MouseEvent e)` | 鼠标移动时调用（未按按钮移动） |

### 4.4 MouseEvent 常用方法

| 方法 | 说明 |
|------|------|
| `getX()` | 获取鼠标相对于组件的 X 坐标 |
| `getY()` | 获取鼠标相对于组件的 Y 坐标 |
| `getXOnScreen()` | 获取鼠标相对于屏幕的 X 坐标 |
| `getYOnScreen()` | 获取鼠标相对于屏幕的 Y 坐标 |
| `getButton()` | 获取按下的鼠标按钮 |
| `getClickCount()` | 获取鼠标点击次数 |
| `getPoint()` | 获取鼠标位置（Point 对象） |
| `isPopupTrigger()` | 判断是否为弹出菜单触发事件 |

### 4.5 鼠标按钮常量

| 常量 | 说明 |
|------|------|
| `MouseEvent.BUTTON1` | 左键 |
| `MouseEvent.BUTTON2` | 中键 |
| `MouseEvent.BUTTON3` | 右键 |

### 4.6 代码示例

```java
component.addMouseListener(new MouseListener() {
    @Override
    public void mouseClicked(MouseEvent e) {
        System.out.println("点击位置：(" + e.getX() + ", " + e.getY() + ")");
        System.out.println("点击次数：" + e.getClickCount());
        if (e.getButton() == MouseEvent.BUTTON1) {
            System.out.println("左键点击");
        } else if (e.getButton() == MouseEvent.BUTTON3) {
            System.out.println("右键点击");
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {}

    @Override
    public void mouseReleased(MouseEvent e) {}

    @Override
    public void mouseEntered(MouseEvent e) {
        System.out.println("鼠标进入组件");
    }

    @Override
    public void mouseExited(MouseEvent e) {
        System.out.println("鼠标离开组件");
    }
});

component.addMouseMotionListener(new MouseMotionListener() {
    @Override
    public void mouseDragged(MouseEvent e) {
        System.out.println("拖动到：(" + e.getX() + ", " + e.getY() + ")");
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        System.out.println("移动到：(" + e.getX() + ", " + e.getY() + ")");
    }
});
```

---

## 五、窗体事件监听器（WindowListener）

### 5.1 概述

**教材原话**：
> WindowListener 用于监听窗体的状态变化事件，包括窗体的打开、关闭、图标化（最小化）、取消图标化（还原）、激活和停用等。

### 5.2 接口方法

| 方法 | 说明 |
|------|------|
| `void windowOpened(WindowEvent e)` | 窗体首次打开时调用 |
| `void windowClosing(WindowEvent e)` | 窗体正在关闭时调用（可取消关闭） |
| `void windowClosed(WindowEvent e)` | 窗体已关闭后调用 |
| `void windowIconified(WindowEvent e)` | 窗体被最小化时调用 |
| `void windowDeiconified(WindowEvent e)` | 窗体从最小化还原时调用 |
| `void windowActivated(WindowEvent e)` | 窗体被激活时调用 |
| `void windowDeactivated(WindowEvent e)` | 窗体失去激活时调用 |

### 5.3 WindowAdapter 适配器类

WindowAdapter 是 WindowListener 的适配器类，提供了所有方法的空实现，使用时只需重写需要的方法即可。

```java
frame.addWindowListener(new WindowAdapter() {
    @Override
    public void windowClosing(WindowEvent e) {
        System.out.println("窗体正在关闭");
        System.exit(0);
    }

    @Override
    public void windowIconified(WindowEvent e) {
        System.out.println("窗体被最小化");
    }
});
```

### 5.4 windowClosing vs windowClosed

| 方法 | 触发时机 | 能否阻止关闭 |
|------|---------|------------|
| `windowClosing` | 窗体正在关闭时 | ✅ 可以（调用 setDefaultCloseOperation） |
| `windowClosed` | 窗体已关闭后 | ❌ 不能（窗体已关闭） |

---

## 六、适配器类（Adapter）vs 监听器接口（Listener）

### 6.1 概念对比

| 对比项 | 监听器接口（Listener） | 适配器类（Adapter） |
|--------|---------------------|-------------------|
| 定义方式 | 接口 | 抽象类 |
| 方法数量 | 必须实现所有方法 | 只需重写需要的方法 |
| 使用方式 | `implements XxxListener` | `extends XxxAdapter` |
| 适用场景 | 需要实现大部分方法 | 只需要实现少数方法 |
| 实例化 | 可以直接用 Lambda（单方法接口） | 不能用 Lambda |

### 6.2 常用适配器类

| 适配器类 | 对应的监听器接口 |
|---------|----------------|
| `WindowAdapter` | WindowListener |
| `MouseAdapter` | MouseListener + MouseMotionListener + MouseWheelListener |
| `KeyAdapter` | KeyListener |
| `FocusAdapter` | FocusListener |
| `ComponentAdapter` | ComponentListener |
| `ContainerAdapter` | ContainerListener |
| `HierarchyBoundsAdapter` | HierarchyBoundsListener |

### 6.3 使用示例对比

**使用监听器接口（必须实现所有方法）**：
```java
frame.addWindowListener(new WindowListener() {
    @Override public void windowOpened(WindowEvent e) {}
    @Override public void windowClosing(WindowEvent e) { System.exit(0); }
    @Override public void windowClosed(WindowEvent e) {}
    @Override public void windowIconified(WindowEvent e) {}
    @Override public void windowDeiconified(WindowEvent e) {}
    @Override public void windowActivated(WindowEvent e) {}
    @Override public void windowDeactivated(WindowEvent e) {}
});
```

**使用适配器类（只需重写需要的方法）**：
```java
frame.addWindowListener(new WindowAdapter() {
    @Override
    public void windowClosing(WindowEvent e) {
        System.exit(0);
    }
});
```

---

## 七、知识点关系图

```
事件监听器
├─→ ActionListener（动作事件）
│      ├─→ actionPerformed 方法
│      ├─→ ActionEvent：getActionCommand / getSource / getModifiers / getWhen
│      └─→ 事件源：JButton / JTextField / JMenuItem / Timer
│
├─→ KeyListener（键盘事件）
│      ├─→ keyTyped / keyPressed / keyReleased
│      ├─→ KeyEvent：getKeyCode / getKeyChar / getKeyText / isShiftDown / isControlDown
│      ├─→ 键码常量：VK_ENTER / VK_ESCAPE / VK_UP 等
│      └─→ KeyAdapter（适配器类）
│
├─→ MouseListener（鼠标事件）
│      ├─→ mouseClicked / mousePressed / mouseReleased / mouseEntered / mouseExited
│      ├─→ MouseMotionListener：mouseDragged / mouseMoved
│      ├─→ MouseEvent：getX / getY / getButton / getClickCount
│      ├─→ 按钮常量：BUTTON1 / BUTTON2 / BUTTON3
│      └─→ MouseAdapter（适配器类）
│
└─→ WindowListener（窗体事件）
       ├─→ windowOpened / windowClosing / windowClosed
       ├─→ windowIconified / windowDeiconified
       ├─→ windowActivated / windowDeactivated
       └─→ WindowAdapter（适配器类）
```

---

## 八、重点总结

### 8.1 必须掌握的知识点

| 知识点 | 重要程度 | 考试频率 | 实际应用 |
|--------|---------|---------|---------|
| ActionListener 动作事件 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| ActionEvent 常用方法 | ⭐⭐⭐⭐ | 中 | 高 |
| KeyListener 键盘事件 | ⭐⭐⭐⭐ | 中 | 高 |
| KeyEvent 键码常量 | ⭐⭐⭐ | 中 | 中 |
| MouseListener 鼠标事件 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| MouseEvent 常用方法 | ⭐⭐⭐⭐ | 中 | 高 |
| WindowListener 窗体事件 | ⭐⭐⭐⭐ | 中 | 中 |
| Adapter 适配器类 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| Listener vs Adapter 区别 | ⭐⭐⭐⭐⭐ | 高 | 高 |

### 8.2 常见面试题

1. **Swing 事件处理机制的三个组成部分是什么？**
2. **ActionListener 和 ItemListener 的区别？**
3. **KeyListener 的三个方法分别在什么时候触发？**
4. **keyTyped 和 keyPressed 有什么区别？**
5. **MouseListener 和 MouseMotionListener 的区别？**
6. **适配器类（Adapter）和监听器接口（Listener）的区别？为什么要用适配器类？**
7. **windowClosing 和 windowClosed 的区别？**
8. **MouseEvent.BUTTON1、BUTTON2、BUTTON3 分别代表什么？**

### 8.3 易错点提醒

1. ❌ 实现 Listener 接口时忘记实现所有方法（应使用 Adapter 类简化）
2. ❌ 混淆 `keyTyped` 和 `keyPressed`，方向键不会触发 `keyTyped`
3. ❌ 混淆 `mouseClicked` 和 `mousePressed`，click 是按下并释放才触发
4. ❌ 混淆 `windowClosing` 和 `windowClosed`，前者可以阻止关闭
5. ❌ 在 MouseMotionListener 中使用 `getButton()`，移动事件没有按钮信息
6. ❌ 忘记给组件调用 `requestFocus()` 或 `setFocusable(true)`，导致 KeyListener 不生效

---

## 九、学习建议

### 9.1 学习顺序

1. **先学习 ActionListener** → 最简单、最常用的事件监听器
2. **学习 KeyListener** → 理解键盘事件的三种触发方式
3. **学习 MouseListener** → 理解鼠标点击与移动事件
4. **学习 WindowListener** → 理解窗体生命周期事件
5. **学习 Adapter 适配器类** → 简化事件监听器的编写

### 9.2 实践建议

1. ✅ 实现一个按钮点击计数器，练习 ActionListener
2. ✅ 实现一个虚拟键盘，按下物理键盘时在界面上高亮对应按键
3. ✅ 实现一个简单画板，用鼠标拖动绘制线条
4. ✅ 实现一个窗体关闭确认对话框，练习 WindowListener

### 9.3 调试技巧

1. 在每个事件方法中打印 `System.out.println` 确认事件是否触发
2. 使用 `e.toString()` 输出完整的事件信息
3. 使用 `KeyEvent.getKeyText(e.getKeyCode())` 查看按键名称
4. 使用 `e.getSource().getClass().getSimpleName()` 查看事件源类型

---

## 十、扩展阅读

### 10.1 相关知识点

- **Swing 常用窗体**（11.1）
- **按钮组件**（11.7）
- **列表组件**（11.8）
- **FocusListener 焦点事件**
- **ComponentListener 组件事件**
- **PropertyChangeListener 属性变化事件**

### 10.2 推荐资源

- 《Java 核心技术》卷Ⅱ：事件处理
- Oracle 官方文档：[ActionListener](https://docs.oracle.com/en/java/javase/25/docs/api/java.desktop/java/awt/event/ActionListener.html)
- Oracle 官方文档：[KeyListener](https://docs.oracle.com/en/java/javase/25/docs/api/java.desktop/java/awt/event/KeyListener.html)
- Oracle 官方文档：[MouseListener](https://docs.oracle.com/en/java/javase/25/docs/api/java.desktop/java/awt/event/MouseListener.html)
- Oracle 官方文档：[WindowListener](https://docs.oracle.com/en/java/javase/25/docs/api/java.desktop/java/awt/event/WindowListener.html)

---

## 十一、代码清单

示例代码位置：
```
d:\project\java_project\src\My_Java_Lessons.Section11\No11_9\SectionEleven09.java
d:\project\java_project\src\My_Java_Lessons.Section11\No11_9\SimpleEvent.java
d:\project\java_project\src\My_Java_Lessons.Section11\No11_9\MouseOper_Example.java
d:\project\java_project\src\My_Java_Lessons.Section11\No11_9\KeyBoard_Example.java
d:\project\java_project\src\My_Java_Lessons.Section11\No11_9\WindowListener_Example.java
```

运行示例：
```bash
# 编译
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_9/SectionEleven09.java

# 运行
java -cp out/production/java_project My_Java_Lessons.Section11.No11_9.SectionEleven09

# 编译运行 SimpleEvent
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_9/SimpleEvent.java
java -cp out/production/java_project My_Java_Lessons.Section11.No11_9.SimpleEvent

# 编译运行 MouseOper_Example
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_9/MouseOper_Example.java
java -cp out/production/java_project My_Java_Lessons.Section11.No11_9.MouseOper_Example

# 编译运行 KeyBoard_Example
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_9/KeyBoard_Example.java
java -cp out/production/java_project My_Java_Lessons.Section11.No11_9.KeyBoard_Example

# 编译运行 WindowListener_Example
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_9/WindowListener_Example.java
java -cp out/production/java_project My_Java_Lessons.Section11.No11_9.WindowListener_Example
```

---

**📝 最后更新**：2026-05-31
**✏️ 作者**：教学示例
**📚 适用**：Java 初学者，第 11 章第 9 节学习总结
