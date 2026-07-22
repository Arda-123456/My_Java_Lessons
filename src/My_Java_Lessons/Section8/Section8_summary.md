# My_Java_Lessons.Section8 异常处理 - 知识总结

## 📖 章节概述

本章主要介绍 Java 异常处理机制，包括异常的概念、分类、捕获处理以及声明抛出。通过本章的学习，你将掌握如何编写健壮的 Java 程序，正确处理运行时可能出现的各种异常情况。

---

## 📚 章节结构

```
第八章 异常处理
├── 8.1 异常概述
├── 8.2 捕捉处理异常
├── 8.3 在方法中抛出异常
│   ├── 8.3.1 使用 throws 关键字抛出异常
│   └── 8.3.2 使用 throw 关键字抛出异常（自定义异常）
└── 8.4 难点解答
    ├── 8.4.1 throws 关键字和 throw 关键字的区别
    └── 8.4.2 异常的使用原则
```

---

## 8.1 异常概述

### 📌 核心概念

**教材原话**：
> 在 Java 中，异常就是在程序运行时产生的错误，例如：向一个不存在的文本文件写入数据时，就会产生 FileNotFoundException 异常（系统找到不到指定文件）。

### 🔑 知识点

1. **异常的分类**

```
Throwable（所有异常和错误的根类）
├── Error（错误，程序无法处理）
│   ├── VirtualMachineError（虚拟机错误）
│   ├── StackOverflowError（栈溢出错误）
│   └── OutOfMemoryError（内存溢出错误）
│
└── Exception（异常，程序可以处理）
    ├── RuntimeException（运行时异常）
    │   ├── ArithmeticException（算术异常）
    │   ├── NullPointerException（空指针异常）
    │   ├── ArrayIndexOutOfBoundsException（数组下标越界异常）
    │   ├── ClassCastException（类型转换异常）
    │   └── IllegalArgumentException（非法参数异常）
    │
    └── 非运行时异常（编译时异常，必须处理）
        ├── IOException（输入输出异常）
        ├── FileNotFoundException（文件未找到异常）
        ├── ClassNotFoundException（类未找到异常）
        ├── SQLException（数据库操作异常）
        └── InterruptedException（中断异常）
```

2. **三大分类详细说明**

**编译时异常（Checked Exception）**：

**教材原话**：
> 在编译阶段就会产生的异常，例如：FileNotFoundException

**特点**：
- ✅ 必须在代码中显式处理（try-catch 或 throws），否则编译失败
- ✅ 编译器会强制要求处理
- ✅ 通常是由外部环境引起的（文件不存在、网络断开等）

**常见类型**：
- `IOException`：输入输出异常
- `SQLException`：数据库操作异常
- `ClassNotFoundException`：类未找到异常
- `FileNotFoundException`：文件未找到异常

**运行时异常（Runtime Exception）**：

**教材原话**：
> 在运行阶段就会产生的异常，例如：ArithmeticException

**特点**：
- ✅ 编译器不强制要求处理，可以选择性捕获
- ✅ 通常是由程序逻辑错误引起的
- ✅ 继承自 `RuntimeException`

**常见类型**：
- `ArithmeticException`：算术异常（如除零操作）
- `NullPointerException`：空指针异常
- `ArrayIndexOutOfBoundsException`：数组下标越界异常
- `ClassCastException`：类型转换异常
- `IllegalArgumentException`：非法参数异常

**错误（Error）**：

**教材原话**：
> 错误不是异常，而是程序无法克服的严重问题，例如：StackOverflowError、OutOfMemoryError

**特点**：
- ❌ 程序无法处理
- ❌ 通常会导致 JVM 终止
- ❌ 继承自 `Error`

3. **异常处理机制**

**教材原话**：
> 当程序执行到某一方法处产生异常时，Java 虚拟机 JVM 就会创建一个与已产生异常向匹配的异常对象，并将该异常对象抛出，如果程序没有捕捉到该异常对象（即没有对异常对象进行异常处理），则程序会中断。所有的异常和错误都继承自 Throwable 类。

**异常处理流程**：
1. 程序执行到某方法处产生异常
2. JVM 创建与异常匹配的异常对象
3. 将异常对象抛出
4. 如果程序捕获了异常，则执行异常处理代码
5. 如果程序未捕获异常，则程序中断

4. **除零异常示例**

**教材原话**：
> 运行该实例时，产生了算术异常 ArithmeticException，导致算术异常的根源在于代码中算术表达式"3/0"中，0 作为除数出现存在除零操作。所以正在执行的程序被中断（第 23 行以后，包括第 23 行的代码都不会执行）

```java
public static void main(String[] args) {
    int result = 3 / 0;  // 除零操作，抛出 ArithmeticException
    System.out.println(result);  // 这行代码不会执行
}
```

### 📝 示例代码位置
```
SectionEight01.java    # 8.1 异常概述（除零异常示例）
```

---

## 8.2 捕捉处理异常

### 📌 核心概念

**教材原话**：
> try-catch 代码块主要用于捕捉并处理异常，实际应用时，该代码块还有一个可选的 finally 代码块，try-catch-finally 代码块的语法结构如下：

### 🔑 知识点

1. **try-catch-finally 语法结构**

```java
try {
    // 可能会产生异常的代码
} catch (ExceptionType1 e1) {
    // 当产生 ExceptionType1 类型的异常时的处理代码
} catch (ExceptionType2 e2) {
    // 当产生 ExceptionType2 类型的异常时的处理代码
} finally {
    // 无论是否产生异常都会执行的代码
}
```

**各部分说明**：

| 部分 | 说明 | 是否必需 |
|------|------|---------|
| try | 存放可能会产生异常的代码 | 必需 |
| catch | 捕获并处理特定类型的异常 | 至少一个 catch 或 finally |
| finally | 无论是否产生异常都会执行的代码 | 可选 |

2. **finally 块的特性**

- ✅ 无论是否产生异常，finally 块都会被执行
- ✅ 即使 try 或 catch 块中有 return、break、continue 语句，finally 块也会执行
- ❌ 只有在以下情况 finally 块不会执行：
  - 在 try 或 catch 块中调用了 `System.exit()` 终止 JVM
  - 程序所在的线程死亡
  - 计算机断电或崩溃

**典型使用场景**：
- 关闭文件流（FileInputStream、FileOutputStream 等）
- 关闭数据库连接（Connection、ResultSet、Statement 等）
- 释放锁资源
- 清理临时文件

> 💡 **现代写法：try-with-resources（JDK 7+，JDK 25 推荐）**
>
> 上述在 finally 块中手动关闭资源的写法已经过时。Java 7 引入了 **try-with-resources** 语句，可以自动关闭实现了 `AutoCloseable` 接口的资源，代码更简洁、更安全：
>
> ```java
> // 旧写法：finally 中手动关闭（冗长，容易遗漏）
> FileInputStream fis = null;
> try {
>     fis = new FileInputStream("data.txt");
>     // 使用资源
> } catch (FileNotFoundException e) {
>     e.printStackTrace();
> } finally {
>     if (fis != null) {
>         try {
>             fis.close();
>         } catch (IOException e) {
>             e.printStackTrace();
>         }
>     }
> }
>
> // 新写法：try-with-resources（推荐，自动关闭）
> try (FileInputStream fis = new FileInputStream("data.txt")) {
>     // 使用资源
> } catch (IOException e) {
>     e.printStackTrace();
> }  // 离开 try 块后自动调用 fis.close()
>
> // 同时管理多个资源（用分号分隔）
> try (FileInputStream fis = new FileInputStream("input.txt");
>      FileOutputStream fos = new FileOutputStream("output.txt")) {
>     // 使用多个资源
> } catch (IOException e) {
>     e.printStackTrace();
> }  // 自动按声明的逆序关闭资源
> ```
>
> **新旧对比**：
>
> | 特性 | try-finally 手动关闭 | try-with-resources |
> |------|-------------------|-------------------|
> | 代码量 | 冗长 | 简洁 |
> | 关闭顺序 | 手动控制 | 自动按逆序关闭 |
> | 异常安全 | close() 异常可能被吞掉 | 保留原始异常，close() 异常作为抑制异常 |
> | null 检查 | 需要手动判空 | 自动处理 |
> | 忘记关闭 | 容易遗漏 | 不可能遗漏 |
>
> **AutoCloseable 接口**：所有可关闭的资源类都实现了 `java.lang.AutoCloseable` 接口，包括：
> - `InputStream` / `OutputStream`
> - `Reader` / `Writer`
> - `Connection` / `Statement` / `ResultSet`
> - `Scanner`
> - 自定义类（实现 `AutoCloseable` 接口并重写 `close()` 方法即可）

3. **多重 catch 块**

**使用规则**：
1. 一个 try 块可以对应多个 catch 块，用于处理不同类型的异常
2. 当 try 块中产生异常时，Java 会按 catch 块的顺序依次匹配异常类型
3. 一旦找到匹配的 catch 块，就执行该块中的代码，然后跳过其他 catch 块
4. catch 块的排列顺序：子类异常必须在前，父类异常必须在后（从具体到一般）
5. 如果父类异常在前，会导致后面的子类 catch 块永远无法到达，编译器会报错

**异常匹配规则**：
- `instanceof` 检查：异常对象必须是 catch 参数类型或其子类的实例
- 精确匹配优先：如果有多个 catch 块都能匹配，执行最先出现的那个
- 兜底原则：Exception 作为所有异常的父类，通常放在最后作为兜底

**示例**：
```java
try {
    String[] strArr = message.split(":");
    String unitPriceStr = strArr[1].substring(0, strArr[1].length() - 1);
    double unitPriceDou = Double.parseDouble(unitPriceStr);
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("错误：商品格式不正确，缺少价格信息");
} catch (NumberFormatException e) {
    System.out.println("错误：价格格式不正确，无法解析为数字");
} catch (NullPointerException e) {
    System.out.println("错误：商品描述信息为空");
} catch (Exception e) {
    System.out.println("错误：价格信息解析失败，发生未知异常");
}
```

4. **异常对象的常用方法**

| 方法 | 说明 | 返回值 |
|------|------|--------|
| `getMessage()` | 返回异常的详细描述信息 | String |
| `toString()` | 返回异常的完整描述（类名 + 消息） | String |
| `printStackTrace()` | 打印异常的堆栈跟踪信息 | void |
| `getCause()` | 返回导致当前异常的原因异常 | Throwable |
| `getStackTrace()` | 返回堆栈跟踪信息的数组 | StackTraceElement[] |
| `fillInStackTrace()` | 重新填充当前异常的堆栈跟踪信息 | Throwable |

5. **System.err 打印错误信息对比异常对象的常用方法**

### 5.1 System.err 与 System.out 的区别

| 特性 | System.err | System.out |
|------|-----------|-----------|
| **用途** | 专门用于输出错误信息 | 用于输出普通信息 |
| **输出流** | 标准错误流（stderr） | 标准输出流（stdout） |
| **颜色显示** | 通常为红色（取决于 IDE/控制台） | 通常为白色或默认色 |
| **缓冲区** | 无缓冲或行缓冲，立即输出 | 全缓冲，可能延迟输出 |
| **重定向** | 可单独重定向错误输出 | 可单独重定向普通输出 |

### 5.2 异常对象常用方法对比

| 方法 | 输出内容 | 输出位置 | 详细程度 | 使用场景 |
|------|---------|---------|---------|---------|
| `e.getMessage()` | 仅异常描述信息 | 需配合 System.out/err | ⭐ | 获取简要错误描述 |
| `e.toString()` | 类名 + 异常描述 | 需配合 System.out/err | ⭐⭐ | 快速查看异常类型和描述 |
| `e.printStackTrace()` | 完整堆栈跟踪 | 自动输出到 System.err | ⭐⭐⭐⭐⭐ | 调试、开发环境 |
| `e.getCause()` | 原因异常对象 | 需配合其他方法使用 | ⭐⭐ | 查看异常的根本原因 |

### 5.3 详细对比示例

```java
try {
    int result = 3 / 0;
} catch (ArithmeticException e) {
    // 1. getMessage() - 仅返回异常描述
    System.err.println("getMessage(): " + e.getMessage());
    // 输出：getMessage(): / by zero
    
    // 2. toString() - 返回类名和描述
    System.err.println("toString(): " + e.toString());
    // 输出：toString(): java.lang.ArithmeticException: / by zero
    
    // 3. printStackTrace() - 打印完整堆栈（推荐）
    e.printStackTrace();
    // 输出：
    // java.lang.ArithmeticException: / by zero
    //     at My_Java_Lessons.Section8.No8_2.TestClass.main(TestClass.java:5)
    
    // 4. 组合使用（生产环境推荐）
    System.err.println("异常类型：" + e.getClass().getName());
    System.err.println("异常信息：" + e.getMessage());
    System.err.println("完整描述：" + e.toString());
}
```

### 5.4 不同场景的使用建议

| 场景 | 推荐方法 | 原因 |
|------|---------|------|
| **开发调试** | `printStackTrace()` | 完整的堆栈信息，便于定位问题 |
| **生产环境日志** | `getMessage()` + 日志框架 | 简洁明了，配合日志级别 |
| **用户友好提示** | `getMessage()` | 避免暴露技术细节 |
| **异常链分析** | `getCause()` + `printStackTrace()` | 追踪根本原因 |
| **简单错误输出** | `System.err.println(e.toString())` | 快速查看异常类型和信息 |

### 5.5 最佳实践代码示例

```java
// ❌ 不推荐：只打印简单信息，没有堆栈
System.out.println("出错了：" + e);

// ❌ 不推荐：使用 System.out 输出错误
System.out.println("异常：" + e.getMessage());

// ✅ 推荐：使用 System.err 和 printStackTrace()
System.err.println("处理数据时发生异常");
e.printStackTrace();

// ✅ 推荐：生产环境使用日志框架
logger.error("处理数据时发生异常：{}", e.getMessage(), e);

// ✅ 推荐：区分异常类型处理
if (e instanceof IllegalArgumentException) {
    System.err.println("参数错误：" + e.getMessage());
} else {
    System.err.println("未知错误，请联系管理员");
    e.printStackTrace();
}
```

### 📝 示例代码位置
```
No8_2/
├── SectionEight02.java    # 8.2 捕捉处理异常（基础示例）
├── Example01.java         # 8.2 多重 catch 块示例
└── Example02.java         # 8.2 try-catch-finally 完整示例
```

---

## 8.3 在方法中抛出异常

### 📌 核心概念

在方法中声明可能抛出的异常，让调用者进行处理。

### 8.3.1 使用 throws 关键字抛出异常

**教材原话**：
> throws 关键字常被应用于方法上，表示该方法可能抛出异常，调用该方法时必须处理异常。当方法抛出异常时，可用逗号分隔异常类型名。使用 throws 关键字抛出异常的语法如下：

**语法**：
```java
访问修饰符 返回值类型名 方法名(参数列表) throws 异常类型1, 异常类型2, ... {
    // 方法体
    使用 throw 关键字抛出异常
}
```

**示例**：
```java
public void methodName() throws ExceptionType1, ExceptionType2, ... {
    // 方法体
    throw new ExceptionType("异常信息");
}
```

**使用规则**：
1. 编译时异常（Checked Exception）必须在方法签名中声明（使用 throws）
2. 运行时异常（Runtime Exception）可以不在方法签名中声明
3. 调用带有 throws 声明的方法时，必须处理这些异常（try-catch 或继续 throws）
4. 子类重写父类方法时，不能抛出比父类方法更多的异常（可以少抛或不抛）

**多异常声明示例**：
```java
public void method2(String input) throws NumberFormatException, IllegalArgumentException {
    if (input == null || input.isEmpty()) {
        throw new IllegalArgumentException("输入参数不能为空");
    }
    int number = Integer.parseInt(input);
    if (number < 0) {
        throw new IllegalArgumentException("输入参数不能为负数");
    }
}
```

### 8.3.2 使用 throw 关键字抛出异常（自定义异常）

**教材原话**：
> throw 关键字虽然可以用于抛出 Exception 异常、Exception 中的子类异常，但更重要的用途是抛出自定义异常。注意：throw 不能用于抛出错误（Error）。使用 throw 关键字抛出异常的语法如下：

```java
throw new ExceptionType("异常信息");
```

**使用场景**：

1. **抛出自定义异常**
   ```java
   throw new AgeException("年龄不合法，必须在 0-150 之间");
   ```

2. **在特定业务逻辑下抛出异常（如参数校验失败）**
   ```java
   if (age < 0 || age > 150) {
       throw new IllegalArgumentException("年龄不合法");
   }
   ```

3. **包装异常（捕获一个异常后，包装成另一个异常抛出）**
   ```java
   try {
       // 可能抛出 IOException 的代码
   } catch (IOException e) {
       throw new RuntimeException("文件操作失败", e);
   }
   ```

4. **重新抛出异常（在 catch 块中再次 throw）**
   ```java
   try {
       // 可能抛出异常的代码
   } catch (Exception e) {
       log.error("发生异常", e);
       throw e;
   }
   ```

**自定义异常示例**：
```java
public class AgeException extends Exception {
    public AgeException() {
        super();
    }
    
    public AgeException(String message) {
        super(message);
    }
    
    public AgeException(Throwable cause) {
        super(cause);
    }
    
    public AgeException(String message, Throwable cause) {
        super(message, cause);
    }
}
```

### 📝 示例代码位置
```
No8_3/
├── SectionEight03.java      # 8.3 声明异常（抛出异常）
├── SectionEight03_Test.java # 8.3 测试类
└── AgeException.java        # 自定义异常类
```

---

## 8.4 难点解答

### 8.4.1 throws 关键字和 throw 关键字的区别

**教材原话**：
> throws 关键字和 throw 关键字的区别如下：
> 
> （1）throws 用在方法声明后面，表示抛出异常，由方法的调用者处理，而 throw 用在方法体内，用来制造一个异常，由方法体内的语句进行处理。
> 
> （2）throws 是声明这个方法会抛出这种类型的异常，以便他的调用者知道要捕捉这个异常，而 throw 是直接抛出一个异常实例。
> 
> （3）throws 表示出现异常的一种可能性，并不一定会产生这些异常，但如果使用 throw，就一定会产生某种异常。

**对比表**：

| 特性 | throws | throw |
|------|--------|-------|
| 位置 | 方法声明处 | 方法体内 |
| 后面跟的内容 | 异常类名（可以多个） | 异常对象实例（一次一个） |
| 含义 | 表示可能性（可能抛出，也可能不抛出） | 表示确定的动作（一定会抛出） |
| 用途 | 声明方法可能抛出的异常类型 | 实际抛出一个具体的异常对象 |

### 8.4.2 异常的使用原则

**教材原话**：
> 异常处理的主要作用是捕捉并处理程序在运行时产生的异常。编写代码处理某个方法可能出现的异常时，可遵循一下原则：

1. **不要过度使用异常**。虽然通过异常可以增强程序的健壮性，但使用过多不必要的异常处理，可能会影响程序的执行效率；

2. **不要使用过于庞大的 try-catch 块**。在一个 try 块中放置大量的代码，这种写法看上去"很简单"，但是由于 try 块中的代码过于庞大，业务过于复杂，会增加太容易块中出现异常的几率，从而增加分析产生异常原因的难度；

3. **避免使用 catch(Exception e)**。如果所有异常都采用相同的处理方式，那么将导致无法对不同异常进行分类处理；

4. **不要忽略捕捉到的异常，遇到异常一定要及时处理**

5. **如果父类抛出多个异常，则覆盖方法必须抛出相同异常的异类或其异常的子类，不能抛出新异常。**

---

## 📊 知识点关系图

```
第八章 异常处理
│
├── 异常概述（8.1）
│   ├── 异常的概念
│   ├── 异常的分类
│   │   ├── 编译时异常（Checked Exception）
│   │   ├── 运行时异常（Runtime Exception）
│   │   └── 错误（Error）
│   │
│   └── 异常处理机制
│       ├── JVM 创建异常对象
│       ├── 抛出异常对象
│       └── 捕获或程序中断
│
├── 捕捉处理异常（8.2）
│   ├── try-catch-finally 代码块
│   │   ├── try 块：可能产生异常的代码
│   │   ├── catch 块：捕获并处理异常
│   │   └── finally 块：释放资源
│   │
│   ├── finally 块特性
│   │   ├── 总是执行（除非 JVM 终止）
│   │   └── 典型使用场景
│   │
│   ├── 多重 catch 块
│   │   ├── 从具体到一般
│   │   └── 异常匹配规则
│   │
│   └── 异常对象方法
│       ├── getMessage()
│       ├── toString()
│       └── printStackTrace()
│
├── 在方法中抛出异常（8.3）
│   ├── throws 关键字（8.3.1）
│   │   ├── 位置：方法声明处
│   │   ├── 含义：可能抛出异常
│   │   └── 使用规则
│   │
│   └── throw 关键字（8.3.2）
│       ├── 位置：方法体内
│       ├── 含义：实际抛出异常
│       └── 自定义异常
│
└── 难点解答（8.4）
    ├── throws 和 throw 的区别（8.4.1）
    └── 异常的使用原则（8.4.2）
```

---

## 🎯 重点总结

### 重要程度表格

| 知识点 | 重要程度 | 考试频率 | 实际应用 | 优先级 |
|--------|---------|---------|---------|--------|
| 异常的分类 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| 编译时异常 vs 运行时异常 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| try-catch-finally 语法 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| 多重 catch 块顺序 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| finally 块特性 | ⭐⭐⭐⭐ | 中 | 高 | P1 |
| try-with-resources | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| throws 关键字 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| throw 关键字 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| throws 和 throw 的区别 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| 自定义异常 | ⭐⭐⭐⭐ | 中 | 高 | P1 |
| 异常对象常用方法 | ⭐⭐⭐⭐ | 中 | 高 | P1 |
| 异常的使用原则 | ⭐⭐⭐ | 中 | 高 | P1 |

### 常见面试题

1. **异常的分类及其区别？**
2. **编译时异常和运行时异常的区别？**
3. **Error 和 Exception 的区别？**
4. **try-catch-finally 的执行顺序？**
5. **finally 块一定会执行吗？**
6. **try-with-resources 的原理和优势？**
6. **多重 catch 块的顺序要求？**
7. **throw 和 throws 的区别？**
8. **如何自定义异常？**
9. **异常处理的最佳实践？**
10. **Throwable、Exception、Error 的关系？**

### 易错点提醒

1. ❌ catch 块顺序错误：父类异常在前，子类异常在后
2. ❌ 忘记处理编译时异常（编译失败）
3. ❌ catch 块中不做任何处理（空 catch 块）
4. ❌ finally 块中使用 return（会覆盖 try/catch 的返回值）
5. ❌ 使用通用的 Exception 捕获所有异常
6. ❌ 混淆异常和错误的概念
7. ❌ 忘记关闭资源（推荐使用 try-with-resources 自动关闭）
8. ❌ 混淆 throws 和 throw 的位置
9. ❌ 子类重写方法时抛出更多异常
10. ❌ throw 尝试抛出 Error

---

## 📖 学习建议

### 学习顺序

1. **先学异常概述** → 理解异常的概念和分类
2. **学习异常处理机制** → 理解 JVM 如何处理异常
3. **学习 try-catch-finally** → 掌握异常捕获的语法
4. **学习多重 catch 块** → 理解异常匹配规则
5. **学习 throws 和 throw** → 掌握异常的声明和抛出
6. **学习自定义异常** → 掌握如何创建业务异常

### 实践建议

1. ✅ 多写代码，亲自动手实现各种异常处理
2. ✅ 尝试产生不同的异常，观察程序行为
3. ✅ 使用多重 catch 块处理不同类型的异常
4. ✅ 在 finally 块中释放资源
5. ✅ 使用异常对象方法获取异常信息
6. ✅ 结合实际场景练习异常处理

### 调试技巧

1. 使用 `printStackTrace()` 查看异常的完整堆栈信息
2. 使用 `getMessage()` 获取异常的详细描述
3. 使用 `getCause()` 查看异常的原因
4. 尝试错误的用法，观察编译错误
5. 使用 IDE 的断点调试功能

---

## 📚 扩展阅读

### 相关知识点

- **try-with-resources**（Java 7+）—— 已在本章补充介绍
- **异常链**
- **日志框架**（Log4j、SLF4J 等）
- **Lambda 表达式**（Java 8+）
- **函数式接口**

### 推荐资源

- 《Java 核心技术》第 7 章：异常、断言和日志
- 《Effective Java》第 9 章：异常
- Oracle 官方文档：Exceptions

---

## 📁 代码清单

所有示例代码位置：
```
d:\project\java_project\src\My_Java_Lessons.Section8\
```

知识点总结文档：
```
No8_1/README_8.1_异常概述.md ✅
No8_2/README_8.2_捕捉处理异常.md ✅
No8_3/README_8.3_声明异常.md ✅
```

运行示例：
```bash
# 编译所有文件
javac -d out/production/java_project src/My_Java_Lessons.Section8/SectionEight01.java
javac -d out/production/java_project src/My_Java_Lessons.Section8/No8_2/*.java
javac -d out/production/java_project src/My_Java_Lessons.Section8/No8_3/*.java

# 运行 8.1 异常概述示例
java -cp out/production/java_project My_Java_Lessons.Section8.No8_1.SectionEight01

# 运行 8.2 捕捉处理异常示例
java -cp out/production/java_project My_Java_Lessons.Section8.No8_2.SectionEight02
java -cp out/production/java_project My_Java_Lessons.Section8.No8_2.Example01
java -cp out/production/java_project My_Java_Lessons.Section8.No8_2.Example02

# 运行 8.3 声明异常示例
java -cp out/production/java_project My_Java_Lessons.Section8.No8_3.SectionEight03_Test
```

---

**📝 最后更新**：2026-04-19  
**✏️ 作者**：教学示例  
**📚 适用**：Java 初学者，第八章异常处理完整总结  
**🎓 目标**：掌握异常处理机制，编写健壮的 Java 程序
