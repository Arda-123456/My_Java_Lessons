# Section 11.6 知识点总结 - 文本组件

## 📚 目录结构

```
My_Java_Lessons.Section11/No11_6/
├── SectionEleven06.java         # 11.6 文本组件（JTextField, JPasswordField, JTextArea 演示）
├── JPassWordTest.java           # JPasswordField 密码框登录示例
├── JTextAreaTest.java           # JTextArea 文本域示例
├── JTextFileTest.java           # JTextField 匿名内部类事件监听器示例
└── JTextFileTest_Lambda.java    # JTextField Lambda 表达式事件监听器示例
```

---

## 一、文本组件的概念

**教材原话**：
> 文本组件在实际项目开发中使用最为广泛，尤其是文本框与密码框组件，通过文本组件可以很轻松地处理单行文字、多行文字、口令字段等。本节将对文本组件的定义以及使用进行详细讲解。

**教材原话**：
> Swing 提供了多种文本组件，用于接收用户输入或显示文本信息。常用的文本组件包括 JTextField（单行文本框）、JPasswordField（密码框）和 JTextArea（多行文本域）。

---

## 二、JTextField 文本框

### 2.1 JTextField 概述

**教材原话**：
> 文本框JTextField 用来显示或编辑一个单行文本，在Swing 中通过javax.swing.JTextField类对象创建，该类继承了javax.swing.JComponent类、javax.swing.text.JTextComponent 类和 javax.swing.text.BoxView 类。

JTextField 是一个轻量级组件，用于接收单行文本输入，是最常用的文本输入组件。

### 2.2 构造方法

| 构造方法 | 功能描述 |
|---|---|
| `JTextField()` | 创建一个默认的文本框 |
| `JTextField(String text)` | 创建一个显示指定文本的文本框 |
| `JTextField(int columns)` | 创建一个指定列数的文本框 |

### 2.3 常用方法

| 方法名 | 功能描述 |
|---|---|
| `getText()` | 获取文本框中的文本 |
| `setText(String text)` | 设置文本框中的文本 |
| `setColumns(int columns)` | 设置文本框的列数（宽度） |
| `setEditable(boolean b)` | 设置文本框是否可编辑 |
| `setHorizontalAlignment(int alignment)` | 设置文本的水平对齐方式 |

### 2.4 使用示例

```java
JTextField field1 = new JTextField();
JTextField field2 = new JTextField("默认文本");
JTextField field3 = new JTextField(20);
JTextField field4 = new JTextField("不可编辑的文本框");
field4.setEditable(false);
```

---

## 三、JPasswordField 密码框

### 3.1 JPasswordField 概述

**教材原话**：
> 密码框JPasswordField 与文本框的定义与用法基本相同，唯一不同的是密码框中的字符会被替换为回显字符，以防止密码被旁人看到。密码框对象是通过 javax.swing.JPasswordField 类对象创建，该类继承了 javax.swing.JTextField 类。

JPasswordField 是 JTextField 的子类，专门用于密码输入。输入的字符会被替换为回显字符（默认为圆点），以防止密码被旁人看到。

### 3.2 构造方法

| 构造方法 | 功能描述 |
|---|---|
| `JPasswordField()` | 创建一个默认的密码框 |
| `JPasswordField(int columns)` | 创建一个指定列数的密码框 |
| `JPasswordField(String text)` | 创建一个显示指定文本的密码框 |
| `JPasswordField(String text, int columns)` | 创建一个显示指定文本和列数的密码框 |

### 3.3 常用方法

| 方法名 | 功能描述 |
|---|---|
| `setEchoChar(char c)` | 设置回显字符 |
| `getPassword()` | 获取密码，返回 `char[]` 而非 `String` |
| `getEchoChar()` | 获取回显字符 |

### 3.4 安全注意事项

**教材原话**：
> getPassword() 返回 char[] 而非 String，这是出于安全考虑：String 对象在 Java 中是不可变的，创建后会一直存在于内存中直到垃圾回收；char[] 可以在使用后立即清零（将数组元素设为 0），减少密码在内存中的驻留时间；因此，使用完 char[] 后应尽快将其清零。

```java
char[] password = passwordField.getPassword();
// 使用密码...
java.util.Arrays.fill(password, '\0'); // 使用后立即清零
```

### 3.5 回显字符示例

```java
JPasswordField field1 = new JPasswordField();       // 默认圆点回显
JPasswordField field2 = new JPasswordField();
field2.setEchoChar('*');                              // 星号回显
JPasswordField field3 = new JPasswordField();
field3.setEchoChar('\0');                             // 无回显字符
```

---

## 四、JTextArea 文本域

### 4.1 JTextArea 概述

**教材原话**：
> JTextArea 表示文本域组件（是一个多行文本输入组件），它可以在程序中接收或显示多行文本。JTextArea 默认不自动换行，需要通过 setLineWrap() 方法设置。

### 4.2 构造方法

| 构造方法 | 功能描述 |
|---|---|
| `JTextArea()` | 创建一个默认的文本域 |
| `JTextArea(String text)` | 创建一个显示指定文本的文本域 |
| `JTextArea(int rows, int columns)` | 创建一个指定行数和列数的文本域 |

### 4.3 常用方法

| 方法名 | 功能描述 |
|---|---|
| `getText()` | 获取文本域中的文本 |
| `setText(String text)` | 设置文本域中的文本 |
| `setLineWrap(boolean wrap)` | 设置是否自动换行 |
| `setWrapStyleWord(boolean word)` | 设置是否在单词边界处换行（需先开启换行） |
| `append(String str)` | 在文本末尾追加文本 |
| `setRows(int rows)` | 设置文本域的行数 |
| `setColumns(int columns)` | 设置文本域的列数 |

### 4.4 自动换行示例

```java
JTextArea textArea = new JTextArea(3, 20);
textArea.setLineWrap(true);        // 开启自动换行
textArea.setWrapStyleWord(true);   // 在单词边界处换行
JScrollPane scrollPane = new JScrollPane(textArea);
```

> **注意**：`setWrapStyleWord(true)` 必须在 `setLineWrap(true)` 之后调用才有效。JTextArea 通常需要配合 JScrollPane 使用，以在内容超出可视区域时提供滚动条。

---

## 五、事件监听器写法对比

### 5.1 匿名内部类写法（传统方式）

```java
textField.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        textField.setText("回车触发事件");
    }
});

button.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        textField.setText("");
    }
});
```

### 5.2 Lambda 表达式写法（Java 8+）

```java
textField.addActionListener(e -> textField.setText("keyboard which"));

button.addActionListener(e -> textField.setText(""));
```

### 5.3 两种写法对比

| 对比项 | 匿名内部类 | Lambda 表达式 |
|---|---|---|
| 代码量 | 多（需要 new ActionListener + override） | 少（一行即可） |
| 可读性 | 结构清晰，适合复杂逻辑 | 简洁，适合简单逻辑 |
| 兼容性 | Java 1.1+ | Java 8+ |
| this 引用 | 指向匿名内部类自身 | 指向外部类实例 |
| 变量捕获 | 可捕获 effectively final 变量 | 同左 |
| 适用场景 | 逻辑复杂、需要多个方法实现 | 函数式接口、逻辑简单 |

> **建议**：在 JDK 25 LTS 环境下，优先使用 Lambda 表达式，代码更简洁。当监听器逻辑较复杂时，可使用匿名内部类或单独定义类。

---

## 六、知识点关系图

```
文本组件
├─→ JTextField 文本框
│      ├─→ 构造方法（默认/文本/列数）
│      ├─→ 常用方法（getText, setText, setColumns, setEditable）
│      └─→ 事件监听（回车事件 ActionListener）
│
├─→ JPasswordField 密码框
│      ├─→ 继承自 JTextField
│      ├─→ 构造方法（默认/列数/文本）
│      ├─→ 常用方法（setEchoChar, getPassword）
│      └─→ 安全注意事项（getPassword 返回 char[]）
│
├─→ JTextArea 文本域
│      ├─→ 构造方法（默认/文本/行数+列数）
│      ├─→ 常用方法（setLineWrap, setWrapStyleWord, append）
│      └─→ 配合 JScrollPane 使用
│
└─→ 事件监听器写法
       ├─→ 匿名内部类（传统方式）
       └─→ Lambda 表达式（Java 8+）
```

---

## 七、重点总结

### 7.1 必须掌握的知识点

| 知识点 | 重要程度 | 考试频率 | 实际应用 |
|---|---|---|---|
| JTextField 构造方法与常用方法 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| JPasswordField 回显字符设置 | ⭐⭐⭐⭐ | 中 | 高 |
| getPassword() 返回 char[] 的安全原因 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| JTextArea 自动换行设置 | ⭐⭐⭐⭐ | 中 | 高 |
| JTextArea 配合 JScrollPane | ⭐⭐⭐⭐⭐ | 高 | 高 |
| 匿名内部类 vs Lambda 表达式 | ⭐⭐⭐⭐ | 中 | 高 |

### 7.2 常见面试题

1. **JTextField 和 JTextArea 的区别是什么？**
2. **JPasswordField 的 getPassword() 为什么返回 char[] 而不是 String？**
3. **如何设置 JTextArea 的自动换行？setWrapStyleWord 的前提条件是什么？**
4. **匿名内部类和 Lambda 表达式在事件监听中的区别？**
5. **JTextArea 为什么需要配合 JScrollPane 使用？**
6. **如何清零 char[] 类型的密码数组？为什么？**

### 7.3 易错点提醒

1. ❌ 使用 `getText()` 获取密码框内容，应该使用 `getPassword()`
2. ❌ 忘记使用 `Arrays.fill(password, '\0')` 清零密码数组
3. ❌ 调用 `setWrapStyleWord(true)` 前没有先调用 `setLineWrap(true)`
4. ❌ JTextArea 不配合 JScrollPane，导致内容超出时无法滚动查看
5. ❌ 混淆 `setLineWrap`（是否换行）和 `setWrapStyleWord`（在哪里换行）
6. ❌ Lambda 表达式中使用 this 指向与匿名内部类不同，this 在 Lambda 中指向外部类

---

## 八、学习建议

### 8.1 学习顺序

1. **先学习 JTextField** → 单行文本输入，最基础的文本组件
2. **学习 JPasswordField** → 密码框，理解回显字符和安全注意事项
3. **学习 JTextArea** → 多行文本域，掌握自动换行和 JScrollPane 配合
4. **对比事件监听器写法** → 匿名内部类 vs Lambda 表达式

### 8.2 实践建议

1. ✅ 创建一个登录表单，综合使用 JTextField、JPasswordField 和 JTextArea
2. ✅ 尝试不同的回显字符设置，观察密码框的显示效果
3. ✅ 对比 JTextArea 开启和关闭自动换行的效果差异
4. ✅ 分别用匿名内部类和 Lambda 表达式实现相同的事件监听，对比代码量
5. ✅ 练习密码安全操作：获取 char[] → 使用 → Arrays.fill 清零

### 8.3 调试技巧

1. 在事件监听器中使用 `System.out.println()` 输出获取到的文本内容
2. 为文本组件设置不同的边框和背景色，方便区分
3. 使用 `setEditable(false)` 创建只读文本框，用于显示提示信息

---

## 九、扩展阅读

### 9.1 相关知识点

- **常用面板**（11.4 JScrollPane 包裹 JTextArea）
- **标签组件**（11.5 JLabel 配合文本组件使用）
- **按钮组件**（11.7 JButton 事件监听器）
- **Swing 事件机制**（11.9 事件监听与处理）

### 9.2 推荐资源

- 《Java 核心技术》第 12 章：Swing 基础
- Oracle 官方文档：How to Use Text Fields
- Oracle 官方文档：How to Use Password Fields
- Oracle 官方文档：How to Use Text Areas

---

## 十、代码清单

示例代码位置：
```
d:\project\java_project\src\My_Java_Lessons.Section11\No11_6\SectionEleven06.java         # JTextField, JPasswordField, JTextArea 演示
d:\project\java_project\src\My_Java_Lessons.Section11\No11_6\JPassWordTest.java           # JPasswordField 登录示例
d:\project\java_project\src\My_Java_Lessons.Section11\No11_6\JTextAreaTest.java           # JTextArea 示例
d:\project\java_project\src\My_Java_Lessons.Section11\No11_6\JTextFileTest.java           # 匿名内部类事件监听器
d:\project\java_project\src\My_Java_Lessons.Section11\No11_6\JTextFileTest_Lambda.java    # Lambda 表达式事件监听器
```

运行示例：
```bash
# 编译
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_6/SectionEleven06.java

# 运行
java -cp out/production/java_project My_Java_Lessons.Section11.No11_6.SectionEleven06
```

```bash
# 编译 JPassWordTest
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_6/JPassWordTest.java

# 运行
java -cp out/production/java_project My_Java_Lessons.Section11.No11_6.JPassWordTest
```

```bash
# 编译 JTextAreaTest
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_6/JTextAreaTest.java

# 运行
java -cp out/production/java_project My_Java_Lessons.Section11.No11_6.JTextAreaTest
```

```bash
# 编译 JTextFileTest（匿名内部类版本）
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_6/JTextFileTest.java

# 运行
java -cp out/production/java_project My_Java_Lessons.Section11.No11_6.JTextFileTest
```

```bash
# 编译 JTextFileTest_Lambda（Lambda 版本）
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_6/JTextFileTest_Lambda.java

# 运行
java -cp out/production/java_project My_Java_Lessons.Section11.No11_6.JTextFileTest_Lambda
```

---

**📝 最后更新**：2026-05-31
**✏️ 作者**：教学示例
**📚 适用**：Java 初学者，第 11 章第 6 节学习总结
**☕ JDK**：JDK 25 LTS