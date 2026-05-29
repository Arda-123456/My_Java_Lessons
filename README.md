# Java 代码规范

> 本规范基于 Oracle 官方 Java 代码规范整理，结合业界最佳实践，旨在提高代码的可读性、可维护性和一致性。

## 目录

- [1. 概述](#1-概述)
- [2. 文件规范](#2-文件规范)
- [3. 文件组织](#3-文件组织)
- [4. 格式规范](#4-格式规范)
- [5. 注释规范](#5-注释规范)
- [6. 声明规范](#6-声明规范)
- [7. 语句规范](#7-语句规范)
- [8. 空行与空格](#8-空行与空格)
- [9. 命名规范](#9-命名规范)
- [10. 编程实践](#10-编程实践)
- [11. 关键字使用](#11-关键字使用)

---

## 1. 概述

### 1.1 为什么要遵守代码规范？

- **提高可读性**：统一的代码风格让其他开发者更容易理解你的代码
- **便于维护**：规范的代码更容易修改和扩展
- **减少错误**：良好的编码习惯可以避免很多常见的编程错误
- **团队协作**：统一的规范让团队协作更加顺畅
- **专业素养**：规范的代码体现了开发者的专业素养

---

## 2. 文件规范

### 2.1 文件扩展名

| 文件类型    | 扩展名   | 说明               |
| ----------- | -------- | ------------------ |
| Java 源代码 | `.java`  | Java 源文件        |
| Java 字节码 | `.class` | 编译后的字节码文件 |

### 2.2 特殊文件命名

- **`GNUmakefile`** 或 **`makefile`**：软件开发的首选构建文件
- **`README`** 或 **`README.md`**：总结特定目录内容的文件

### 2.3 公共类命名规则

- **公共类**：文件名必须与公共类名完全一致（包括大小写）
- **示例**：`public class HelloWorld` → 文件名必须是 `HelloWorld.java`

---

## 3. 文件组织

### 3.1 Java 源文件结构顺序

一个标准的 Java 源文件应按照以下顺序组织：

```
1. 开场注释（文件头注释）
2. 包声明语句（package）
3. 导入语句（import）
4. 类和接口声明
   4.1 类/接口文档注释
   4.2 class/interface 声明
   4.3 类/接口注释
   4.4 类变量（static）
   4.5 实例变量
   4.6 构造函数
   4.7 方法/函数
```

### 3.2 开场注释

开场注释应包含以下信息：

```java
/**
 * 类名称：HelloWorld
 * 版本：1.0
 * 日期：2024-01-15
 * 作者：张三
 * 版权：Copyright © 2024 XXX Company
 * 描述：这是一个示例类，用于演示 Java 代码规范
 */
```

### 3.3 包和导入语句

```java
// 包声明（必须位于文件开头，注释之后）
package com.example.project;

// 导入语句（按以下顺序组织）
import java.util.List;      // 1. Java 标准库
import java.util.ArrayList; // 1. Java 标准库
import org.apache.commons;  // 2. 第三方库
import com.example.utils;   // 3. 自定义库
```

### 3.4 类和接口声明结构

```java
/**
 * 类的文档注释
 * 描述类的功能、用途和使用方法
 */
public class MyClass {
    
    // 1. 类变量（static）
    private static int count = 0;
    
    // 2. 实例变量
    private String name;
    private int age;
    
    // 3. 构造函数
    public MyClass() {
        // 构造方法体
    }
    
    // 4. 方法/函数
    public void doSomething() {
        // 方法体
    }
}
```

---

## 4. 格式规范

### 4.1 缩进

- **缩进单位**：使用 4 个空格（不推荐使用 Tab）
- **缩进规则**：
  - 类、方法、代码块内的内容需要缩进
  - 嵌套层次不宜超过 4 层

```java
// 正确示例
public class Example {
    public void method() {
        if (condition) {
            // 代码块
        }
    }
}

// 错误示例（使用 Tab）
public class Example {
	public void method() {  // 不推荐使用 Tab
	}
}
```

### 4.2 行长度

- **推荐长度**：每行不超过 80-120 个字符
- **超出处理**：如果一行代码过长，应该适当换行

```java
// 过长的方法调用应该换行
StringBuilder sb = new StringBuilder()
    .append("Hello")
    .append(" ")
    .append("World");
```

### 4.3 断行规则

- **运算符后断行**（推荐）：

  ```java
  String result = "Hello"
      + " "
      + "World";
  ```

- **运算符前断行**（也可接受）：

  ```java
  String result = "Hello" +
      " " +
      "World";
  ```

---

## 5. 注释规范

### 5.1 三种注释类型

#### 5.1.1 文档注释（Documentation Comments）

- **语法**：`/** ... */`
- **用途**：用于类、方法、字段的说明，可被 javadoc 工具提取
- **位置**：放在被说明对象之前

```java
/**
 * 计算两个整数的和
 * 
 * @param a 第一个整数
 * @param b 第二个整数
 * @return 两个整数的和
 * @throws IllegalArgumentException 如果参数为负数
 */
public int add(int a, int b) {
    return a + b;
}
```

#### 5.1.2 单行注释（Single-line Comments）

- **语法**：`// 注释内容`
- **用途**：简短的说明或解释
- **位置**：可单独一行或放在语句末尾

```java
// 初始化计数器
int count = 0;

int size = 10;  // 设置初始大小
```

#### 5.1.3 多行注释（Multi-line Comments）

- **语法**：`/* ... */`
- **用途**：较长的说明或临时注释掉代码块

```java
/*
 * 这是一个多行注释
 * 用于说明复杂的逻辑
 * 或者临时注释掉一段代码
 */
```

### 5.2 注释原则

- **注释应该解释"为什么"而不是"是什么"**
- **避免无意义的注释**
- **及时更新过时的注释**
- **注释应该简洁明了**

---

## 6. 声明规范

### 6.1 每行声明一个变量

```java
// 推荐
int level;
int size;

// 不推荐
int level, size;  // 不要在同一行声明多个变量
```

### 6.2 变量初始化

- **局部变量**：在声明时立即初始化

```java
// 推荐
int count = 0;
String name = "Unknown";

// 不推荐
int count;  // 未初始化
String name;
// ... 多行代码后 ...
count = 0;  // 才初始化
name = "Unknown";
```

### 6.3 变量作用域

- **声明位置**：变量应该在其首次使用之前声明
- **避免隐藏**：不要在内层块中声明与外层同名的变量

```java
// 推荐
public void method() {
    int count = 0;
    // 使用 count
}

// 不推荐
public void method() {
    int count = 0;
    {
        int count = 1;  // 隐藏了外层的 count
    }
}
```

### 6.4 类与接口的声明格式

```java
// 方法名与括号之间无空格
public void methodName() {
    // 方法体
}

// 参数列表格式
public void method(int param1, String param2) {
    // 方法体
}

// 开括号与声明语句同行
public class MyClass {
    // 类体
}

// 闭括号单独一行，缩进匹配开头
public class MyClass {
    // 类体
}  // 与方法声明对齐

// 方法之间用空行隔开
public void method1() {
    // 方法体
}

public void method2() {
    // 方法体
}
```

---

## 7. 语句规范

### 7.1 简单语句

- **规则**：每行最多包含一个语句

```java
// 推荐
argv++;
argc--;

// 不推荐
argv++; argc--;  // 不要在一行写多个语句
```

### 7.2 复合语句

- **规则**：使用大括号 `{}` 包裹代码块

```java
// 推荐
if (condition) {
    statement1;
    statement2;
}

// 不推荐（即使只有一条语句也建议使用大括号）
if (condition)
    statement;
```

### 7.3 return 语句

- **规则**：return 关键字后不加括号（除非返回值本身需要括号）

```java
// 推荐
return result;
return (a + b);  // 返回值是表达式时可以加括号

// 不推荐
return(result);  // 不要给 return 加括号
```

### 7.4 if 语句

```java
// 基本 if 语句
if (condition) {
    statements;
}

// if-else 语句
if (condition) {
    statements;
} else {
    statements;
}

// if-else if-else 语句
if (condition1) {
    statements;
} else if (condition2) {
    statements;
} else {
    statements;
}
```

### 7.5 for 循环

```java
// 基本 for 循环
for (initialization; condition; update) {
    statements;
}

// 空循环体（谨慎使用）
for (initialization; condition; update);
```

### 7.6 while 循环

```java
// while 循环
while (condition) {
    statements;
}

// 空循环体（谨慎使用）
while (condition);
```

### 7.7 do-while 循环

```java
do {
    statements;
} while (condition);
```

### 7.8 switch 语句

```java
switch (condition) {
    case ABC:
        statements;
        break;
    case DEF:
        statements;
        break;
    case XYZ:
        statements;
        break;
    default:
        statements;
        break;
}
```

### 7.9 try-catch-finally 语句

```java
// try-catch
try {
    statements;
} catch (ExceptionClass e) {
    statements;
}

// try-catch-finally
try {
    statements;
} catch (ExceptionClass e) {
    statements;
} finally {
    statements;
}

// try-with-resources（推荐用于资源管理）
try (FileInputStream fis = new FileInputStream("file.txt")) {
    statements;
} catch (IOException e) {
    statements;
}
```

---

## 8. 空行与空格

### 8.1 空行规则

#### 空两行的场景：

- 源文件的各个主要部分之间
- 类定义与接口定义之间

#### 空一行的场景：

- 方法与方法之间
- 方法中的局部变量声明与第一个语句之间
- 块注释或单行注释之间
- 方法的逻辑部分之间

```java
public class Example {
    
    private int field1;
    private int field2;
    
    // 空一行
    
    public Example() {
        int localVariable = 0;
        // 空一行
        doSomething();
    }
    
    // 空一行
    
    public void method1() {
        // 方法体
    }
    
    // 空一行
    
    public void method2() {
        // 方法体
    }
}
```

### 8.2 空格规则

#### 必须使用空格的场景：

```java
// 1. 关键字后加括号空一格
if (condition) { }
for (int i = 0; i < 10; i++) { }
while (condition) { }
switch (value) { }

// 2. 逗号后空一格
method(param1, param2, param3);
int[] array = {1, 2, 3, 4, 5};

// 3. 算术运算符之间空格分隔
int sum = a + b;
int diff = a - b;
int product = a * b;
int quotient = a / b;

// 4. 关系运算符之间空格分隔
if (a == b) { }
if (a != b) { }
if (a > b) { }
if (a < b) { }

// 5. 逻辑运算符之间空格分隔
if (a && b) { }
if (a || b) { }

// 6. 赋值运算符之间空格分隔
int a = 10;
a += 5;

// 7. 三元运算符周围空格分隔
int max = (a > b) ? a : b;
```

#### 不使用空格的场景：

```java
// 1. 方法名与括号之间无空格
method();  // 正确
method (); // 错误

// 2. 数组声明的方括号周围无空格
int[] array;  // 正确
int [] array; // 不推荐

// 3. 类型转换的括号周围无空格
int a = (int) value;
```

---

## 9. 命名规范

### 9.1 包（Package）

- **规则**：
  - 全部小写字母
  - 使用反域名（避免命名冲突）
  - 使用有意义的单词，避免缩写

```java
// 推荐
package com.example.project;
package edu.university.course;
package org.apache.commons;

// 不推荐
package Com.Example.Project;  // 不要大写
package com.example.proj;     // 避免无意义缩写
```

### 9.2 类（Class）

- **规则**：
  - 使用名词
  - 驼峰命名法（CamelCase）
  - 每个单词首字母大写
  - 使用完整单词，避免缩写（通用缩写除外）

```java
// 推荐
public class ImageSprite;
public class StudentManager;
public class DataProcessor;

// 不推荐
public class imageSprite;      // 首字母应大写
public class StudentMgr;       // 避免缩写
public class data_processor;   // 不要用下划线
```

### 9.3 接口（Interface）

- **规则**：与类名一致，使用驼峰命名法

```java
// 推荐
public interface RasterDelegate;
public interface Runnable;
public interface Comparable;
```

### 9.4 方法（Method）

- **规则**：
  - 使用动词或动宾短语
  - 驼峰命名法
  - 第一个单词首字母小写，后续单词首字母大写

```java
// 推荐
public void run();
public void runFast();
public String getBackground();
public void calculateTotalPrice();

// 不推荐
public void Run();            // 首字母不应大写
public void RUN_FAST();       // 不要全大写
public void get_background(); // 不要用下划线
```

### 9.5 变量（Variable）

- **规则**：
  - 首字母小写
  - 驼峰命名法
  - 不应以下划线 `_` 或美元符号 `$` 开头
  - 使用有意义的名称

```java
// 推荐
int i;
char c;
float myWidth;
String studentName;
int itemCount;

// 不推荐
int _count;        // 不要以下划线开头
int $value;        // 不要以美元符号开头
int StudentName;   // 首字母不应大写
int student_name;  // 不要用下划线分隔
```

### 9.6 常量（Constant）

- **规则**：
  - 全部字母大写
  - 单词间用下划线 `_` 分隔
  - 使用 `final` 或 `static final` 修饰

```java
// 推荐
final int MIN_WIDTH = 4;
final int MAX_WIDTH = 999;
static final int GET_THE_CPU = 1;
static final String DEFAULT_NAME = "Unknown";

// 不推荐
final int minWidth = 4;      // 应全大写
final int MAXWIDTH = 999;    // 单词间应用下划线分隔
```

### 9.7 泛型类型参数

- **规则**：使用单个大写字母

```java
// 常见约定
T - Type（类型）
E - Element（元素）
K - Key（键）
V - Value（值）
N - Number（数字）
? - 通配符

// 示例
public class Box<T> { }
public interface List<E> { }
public interface Map<K, V> { }
```

---

## 10. 编程实践

### 10.1 封装原则

- **规则**：类应该封装其内部实现细节

```java
// 推荐
public class Person {
    private String name;  // 私有字段
    
    public String getName() {  // 公共访问方法
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
}

// 不推荐
public class Person {
    public String name;  // 公共字段 - 破坏了封装
}
```

### 10.2 静态成员访问

- **规则**：通过类名访问静态变量或方法，而不是通过对象

```java
// 推荐
Math.sqrt(16);
Integer.parseInt("123");
MyClass.staticMethod();

// 不推荐
Math m = new Math();  // Math 不能被实例化
m.sqrt(16);           // 应通过类名访问
```

### 10.3 避免魔法数字

- **规则**：数值常数不应该直接编码，应定义为常量

```java
// 推荐
final int MAX_RETRY_COUNT = 3;
for (int i = 0; i < MAX_RETRY_COUNT; i++) {
    // 重试逻辑
}

// 不推荐
for (int i = 0; i < 3; i++) {  // 魔法数字
    // 重试逻辑
}
```

**例外**：`-1`、`0`、`1` 可以在循环中作为计数器值出现

```java
// 可以接受
for (int i = 0; i < 10; i++) {
    // 循环
}

int result = value * -1;  // 取反
```

### 10.4 避免链式赋值

- **规则**：不要在单个语句中将多个变量分配给同一个值

```java
// 不推荐
fooBar.fChar = barFoo.lChar = 'c';  // 链式赋值

// 推荐
fooBar.fChar = 'c';
barFoo.lChar = 'c';
```

### 10.5 避免赋值与比较混淆

- **规则**：不要在容易与等号运算符混淆的地方使用赋值运算符

```java
// 错误（Java 不允许）
if (c++ = d++) {  // 编译错误
    // AVOID!
}

// 正确
if ((c++ = d++) != 0) {
    // 正确的写法
}
```

### 10.6 避免嵌入式赋值

- **规则**：不要使用嵌入式赋值来试图提升运行性能

```java
// 不推荐
d = (a = b + c) + r;  // 嵌入式赋值

// 推荐
a = b + c;
d = a + r;
```

### 10.7 使用括号避免运算符优先级问题

- **规则**：在涉及混合运算符的表达式中广泛使用括号

```java
// 推荐
if ((a == b) && (c == d)) {
    // 清晰的逻辑
}

int result = (a + b) * c;  // 明确运算顺序

// 三元运算符中使用括号
int abs = (x >= 0) ? x : -x;
```

### 10.8 简化返回值

- **规则**：尽量让代码简洁明了

```java
// 不推荐
if (condition) {
    return x;
}
return y;

// 推荐（使用三元运算符）
return (condition ? x : y);
```

---

## 11. 关键字使用

### 11.1 访问控制关键字

| 关键字      | 说明     | 使用场景                   |
| ----------- | -------- | -------------------------- |
| `public`    | 公开的   | 类、方法、变量对所有类可见 |
| `private`   | 私有的   | 类、方法、变量仅对本类可见 |
| `protected` | 受保护的 | 对同包类和子类可见         |

### 11.2 类、方法、变量修饰关键字

| 关键字         | 说明                   |
| -------------- | ---------------------- |
| `final`        | 最终的，不可变的       |
| `static`       | 静态的，属于类而非实例 |
| `synchronized` | 同步的，线程安全       |
| `transient`    | 瞬态的，序列化时忽略   |
| `volatile`     | 易失的，保证可见性     |

### 11.3 流程控制关键字

| 类别     | 关键字                                    |
| -------- | ----------------------------------------- |
| 条件判断 | `if`、`else`、`switch`、`case`、`default` |
| 循环     | `for`、`while`、`do`                      |
| 跳转     | `break`、`continue`、`return`             |

### 11.4 异常处理关键字

| 关键字    | 说明                         |
| --------- | ---------------------------- |
| `try`     | 尝试执行可能抛出异常的代码   |
| `catch`   | 捕获并处理异常               |
| `finally` | 无论是否异常都会执行的代码块 |
| `throw`   | 抛出异常                     |
| `throws`  | 声明方法可能抛出的异常       |

### 11.5 类与对象相关关键字

| 关键字       | 说明     |
| ------------ | -------- |
| `class`      | 定义类   |
| `interface`  | 定义接口 |
| `enum`       | 定义枚举 |
| `extends`    | 继承父类 |
| `implements` | 实现接口 |

### 11.6 基本数据类型关键字

| 类型   | 关键字    | 大小  | 范围           |
| ------ | --------- | ----- | -------------- |
| 布尔型 | `boolean` | 1 位  | true/false     |
| 字节型 | `byte`    | 8 位  | -128 ~ 127     |
| 短整型 | `short`   | 16 位 | -32768 ~ 32767 |
| 整型   | `int`     | 32 位 | -2³¹ ~ 2³¹-1   |
| 长整型 | `long`    | 64 位 | -2⁶³ ~ 2⁶³-1   |
| 浮点型 | `float`   | 32 位 | 单精度         |
| 双精度 | `double`  | 64 位 | 双精度         |
| 字符型 | `char`    | 16 位 | Unicode 字符   |

### 11.7 其他关键字

| 关键字     | 说明                     |
| ---------- | ------------------------ |
| `assert`   | 断言，用于调试           |
| `native`   | 本地的，调用非 Java 代码 |
| `strictfp` | 严格浮点运算             |
| `package`  | 包声明                   |
| `import`   | 导入类或包               |

---

## 12. 最佳实践建议

### 12.1 代码可读性

- 使用有意义的变量名和方法名
- 保持方法短小精悍（建议不超过 50 行）
- 一个方法只做一件事
- 使用空行和空格提高代码可读性

### 12.2 代码可维护性

- 遵循 DRY 原则（Don't Repeat Yourself）
- 保持代码简洁，避免过度设计
- 及时重构代码，消除技术债务
- 编写单元测试，保证代码质量

### 12.3 代码性能

- 避免不必要的对象创建
- 使用 StringBuilder 进行字符串拼接
- 合理选择数据结构
- 避免在循环中进行重复计算

### 12.4 代码安全性

- 验证所有输入参数
- 处理所有可能的异常
- 避免 SQL 注入等安全漏洞
- 不要硬编码敏感信息（密码、密钥等）

---

## 13. 参考资料

- [Oracle Java Code Conventions](https://www.oracle.com/java/technologies/javase/codeconventions-introduction.html)
- [Google Java Style Guide](https://google.github.io/styleguide/javaguide.html)
- [Alibaba Java Coding Guidelines](https://github.com/alibaba/p3c)

---

## 14. 总结

遵守 Java 代码规范是每个 Java 开发者应该具备的基本素养。良好的代码规范可以：

- ✅ 提高代码的可读性和可维护性
- ✅ 减少团队协作的沟通成本
- ✅ 降低代码出错的概率
- ✅ 提升个人和团队的专业形象

希望本规范能够帮助你写出更优雅、更专业的 Java 代码！

---

*最后更新时间：2024-01-15*
