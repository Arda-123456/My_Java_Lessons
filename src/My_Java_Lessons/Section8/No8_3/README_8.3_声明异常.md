# Section 8.3 知识点总结 - 声明异常（抛出异常）

## 📚 目录结构

```
My_Java_Lessons.Section8/No8_3/
├── SectionEight03.java      # 8.3 声明异常（抛出异常）
├── SectionEight03_Test.java # 8.3 测试类
└── AgeException.java        # 自定义异常类
```

---

## 一、throws 关键字

### 1.1 语法结构

**教材原话**：
> throws 关键字常被应用于方法上，表示该方法可能抛出异常，调用该方法时必须处理异常。当方法抛出异常时，可用逗号分隔异常类型名。使用 throws 关键字抛出异常的语法如下：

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

### 1.2 throws 的使用规则

1. **编译时异常（Checked Exception）**必须在方法签名中声明（使用 throws）
2. **运行时异常（Runtime Exception）**可以不在方法签名中声明
3. **调用带有 throws 声明的方法时**，必须处理这些异常（try-catch 或继续 throws）
4. **子类重写父类方法时**，不能抛出比父类方法更多的异常（可以少抛或不抛）

### 1.3 多异常声明

当方法可能抛出多种异常时，可以用逗号分隔列出所有异常类型：

```java
public void method2(String input) throws NumberFormatException, IllegalArgumentException {
    // 参数校验
    if (input == null || input.isEmpty()) {
        throw new IllegalArgumentException("输入参数不能为空");
    }
    
    // 尝试将字符串解析为整数
    int number = Integer.parseInt(input);
    
    // 业务逻辑校验
    if (number < 0) {
        throw new IllegalArgumentException("输入参数不能为负数");
    }
}
```

**说明**：
- 调用者需要分别处理这些异常，或者使用通用的 Exception 捕获

---

## 二、throw 关键字

### 2.1 语法结构

**教材原话**：
> throw 关键字虽然可以用于抛出 Exception 异常、Exception 中的子类异常，但更重要的用途是抛出自定义异常。注意：throw 不能用于抛出错误（Error）。使用 throw 关键字抛出异常的语法如下：

```java
throw new ExceptionType("异常信息");
```

### 2.2 throw 的使用场景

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
       // 记录日志
       log.error("发生异常", e);
       // 重新抛出
       throw e;
   }
   ```

---

## 三、throws 和 throw 的区别

| 特性 | throws | throw |
|------|--------|-------|
| 位置 | 方法声明处 | 方法体内 |
| 后面跟的内容 | 异常类名（可以多个） | 异常对象实例（一次一个） |
| 含义 | 表示可能性（可能抛出，也可能不抛出） | 表示确定的动作（一定会抛出） |
| 用途 | 声明方法可能抛出的异常类型 | 实际抛出一个具体的异常对象 |

---

## 四、自定义异常

### 4.1 什么时候使用自定义异常

1. 当标准异常类无法准确描述业务错误时
2. 需要区分不同类型的业务错误时
3. 需要为特定异常提供额外信息时

### 4.2 自定义异常的创建

**继承规则**：
- 继承 `Exception`：编译时异常，必须在方法签名中声明（使用 throws）
- 继承 `RuntimeException`：运行时异常，可以不声明

### 4.3 自定义异常示例

```java
public class AgeException extends Exception {
    
    /**
     * 无参构造函数
     */
    public AgeException() {
        super();
    }
    
    /**
     * 带消息的构造函数
     */
    public AgeException(String message) {
        super(message);
    }
    
    /**
     * 带原因异常的构造函数
     */
    public AgeException(Throwable cause) {
        super(cause);
    }
    
    /**
     * 带消息和原因异常的构造函数
     */
    public AgeException(String message, Throwable cause) {
        super(message, cause);
    }
}
```

### 4.4 自定义异常的使用

```java
public void setAge(int age) throws AgeException {
    if (age < 0 || age > 150) {
        throw new AgeException("年龄不合法，必须在 0-150 之间");
    }
    System.out.println("设置的年龄是：" + age);
}
```

---

## 五、System.err 打印错误信息对比异常对象的常用方法

### 5.1 System.err 与 System.out 的区别

| 特性 | System.err | System.out |
|------|-----------|-----------|
| **用途** | 专门用于输出错误信息 | 用于输出普通信息 |
| **输出流** | 标准错误流（stderr） | 标准输出流（stdout） |
| **颜色显示** | 通常为红色（取决于 IDE/控制台） | 通常为白色或默认色 |
| **缓冲区** | 无缓冲或行缓冲，立即输出 | 全缓冲，可能延迟输出 |
| **重定向** | 可单独重定向错误输出 | 可单独重定向普通输出 |

**示例**：
```java
try {
    int result = 3 / 0;
} catch (ArithmeticException e) {
    // 错误输出（推荐用于异常信息）
    System.err.println("发生算术异常：" + e.getMessage());
    
    // 普通输出（不推荐用于错误信息）
    System.out.println("发生算术异常：" + e.getMessage());
}
```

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
    //     at My_Java_Lessons.Section8.No8_3.TestClass.main(TestClass.java:5)
    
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

---

## 六、知识点关系图

```
声明异常（抛出异常）
├─→ throws 关键字
│      ├─→ 位置：方法声明处
│      ├─→ 含义：可能抛出异常
│      ├─→ 多个异常用逗号分隔
│      └─→ 使用规则
│             ├─→ 编译时异常必须声明
│             ├─→ 运行时异常可不声明
│             ├─→ 调用者必须处理
│             └─→ 子类重写不能抛更多异常
│
├─→ throw 关键字
│      ├─→ 位置：方法体内
│      ├─→ 含义：实际抛出异常
│      ├─→ 后面跟异常对象实例
│      └─→ 使用场景
│             ├─→ 抛出自定义异常
│             ├─→ 参数校验失败
│             ├─→ 包装异常
│             └─→ 重新抛出异常
│
├─→ throws vs throw
│      ├─→ 位置不同
│      ├─→ 内容不同
│      └─→ 含义不同
│
└─→ 自定义异常
       ├─→ 什么时候使用
       ├─→ 继承 Exception（编译时异常）
       ├─→ 继承 RuntimeException（运行时异常）
       └─→ 构造函数
              ├─→ 无参
              ├─→ 带消息
              ├─→ 带原因
              └─→ 带消息和原因
```

---

## 七、重点总结

### 7.1 必须掌握的知识点

| 知识点 | 重要程度 | 考试频率 | 实际应用 |
|--------|---------|---------|---------|
| throws 关键字语法 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| throw 关键字语法 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| throws 和 throw 的区别 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| 自定义异常创建 | ⭐⭐⭐⭐ | 中 | 高 |
| throws 的使用规则 | ⭐⭐⭐⭐ | 高 | 高 |
| throw 的使用场景 | ⭐⭐⭐ | 中 | 高 |

### 7.2 常见面试题

1. **throw 和 throws 的区别？**
2. **什么时候使用 throws，什么时候使用 throw？**
3. **如何自定义异常？**
4. **编译时异常和运行时异常在 throws 声明上的区别？**
5. **子类重写父类方法时异常声明的限制？**
6. **异常包装的使用场景？**
7. **什么时候应该使用自定义异常？**

### 7.3 易错点提醒

1. ❌ 混淆 throws 和 throw 的位置
2. ❌ 忘记处理带有 throws 声明的方法
3. ❌ 子类重写方法时抛出更多异常
4. ❌ throw 后面不跟异常对象实例
5. ❌ 自定义异常忘记继承 Exception 或 RuntimeException
6. ❌ throws 后面跟异常对象而不是异常类名
7. ❌ throw 尝试抛出 Error

### 6.1 System.err 与 System.out 的区别

| 特性 | System.err | System.out |
|------|-----------|-----------|
| **用途** | 专门用于输出错误信息 | 用于输出普通信息 |
| **输出流** | 标准错误流（stderr） | 标准输出流（stdout） |
| **颜色显示** | 通常为红色（取决于 IDE/控制台） | 通常为白色或默认色 |
| **缓冲区** | 无缓冲或行缓冲，立即输出 | 全缓冲，可能延迟输出 |
| **重定向** | 可单独重定向错误输出 | 可单独重定向普通输出 |

**示例**：
```java
try {
    int result = 3 / 0;
} catch (ArithmeticException e) {
    // 错误输出（推荐用于异常信息）
    System.err.println("发生算术异常：" + e.getMessage());
    
    // 普通输出（不推荐用于错误信息）
    System.out.println("发生算术异常：" + e.getMessage());
}
```

### 6.2 异常对象常用方法对比

| 方法 | 输出内容 | 输出位置 | 详细程度 | 使用场景 |
|------|---------|---------|---------|---------|
| `e.getMessage()` | 仅异常描述信息 | 需配合 System.out/err | ⭐ | 获取简要错误描述 |
| `e.toString()` | 类名 + 异常描述 | 需配合 System.out/err | ⭐⭐ | 快速查看异常类型和描述 |
| `e.printStackTrace()` | 完整堆栈跟踪 | 自动输出到 System.err | ⭐⭐⭐⭐⭐ | 调试、开发环境 |
| `e.getCause()` | 原因异常对象 | 需配合其他方法使用 | ⭐⭐ | 查看异常的根本原因 |

### 6.3 详细对比示例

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
    //     at My_Java_Lessons.Section8.No8_3.TestClass.main(TestClass.java:5)
    
    // 4. 组合使用（生产环境推荐）
    System.err.println("异常类型：" + e.getClass().getName());
    System.err.println("异常信息：" + e.getMessage());
    System.err.println("完整描述：" + e.toString());
}
```

### 6.4 不同场景的使用建议

| 场景 | 推荐方法 | 原因 |
|------|---------|------|
| **开发调试** | `printStackTrace()` | 完整的堆栈信息，便于定位问题 |
| **生产环境日志** | `getMessage()` + 日志框架 | 简洁明了，配合日志级别 |
| **用户友好提示** | `getMessage()` | 避免暴露技术细节 |
| **异常链分析** | `getCause()` + `printStackTrace()` | 追踪根本原因 |
| **简单错误输出** | `System.err.println(e.toString())` | 快速查看异常类型和信息 |

### 6.5 最佳实践代码示例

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

---

## 八、学习建议

### 8.1 学习顺序

1. **先学 throws 关键字** → 理解方法声明异常的语法
2. **学习 throw 关键字** → 理解实际抛出异常的语法
3. **区分两者** → 理解位置、内容、含义的区别
4. **学习自定义异常** → 掌握如何创建业务异常

### 8.2 实践建议

1. ✅ 多写代码，亲自动手实现 throws 和 throw 的使用
2. ✅ 尝试编译时异常和运行时异常的 throws 声明
3. ✅ 创建自定义异常类
4. ✅ 使用自定义异常表达业务错误
5. ✅ 练习异常的包装和重新抛出
6. ✅ 对比 System.err 和异常对象方法的不同输出效果

### 8.3 调试技巧

1. 使用 `printStackTrace()` 查看异常的完整堆栈信息
2. 使用 `getMessage()` 获取自定义异常的描述
3. 使用 `getCause()` 查看异常的原因（包装异常时）
4. 尝试错误的用法，观察编译错误
5. 使用 IDE 的断点调试功能
6. 使用 `System.err` 输出错误信息，与 `System.out` 区分

---

## 九、扩展阅读

### 9.1 相关知识点

- **异常概述**（8.1）
- **try-catch-finally 代码块**（8.2）
- **异常链**
- **try-with-resources**（Java 7+）
- **日志框架**（Log4j、SLF4J 等）

### 9.2 推荐资源

- 《Java 核心技术》第 7 章：异常、断言和日志
- 《Effective Java》第 9 章：异常
- Oracle 官方文档：Exceptions

---

## 十、代码清单

所有示例代码位置：
```
d:\project\java_project\src\My_Java_Lessons.Section8\No8_3\
```

运行示例：
```bash
# 编译所有文件
javac -d out/production/java_project src/My_Java_Lessons.Section8/No8_3/*.java

# 运行测试类
java -cp out/production/java_project My_Java_Lessons.Section8.No8_3.SectionEight03_Test
```

---

**📝 最后更新**：2026-04-19  
**✏️ 作者**：教学示例  
**📚 适用**：Java 初学者，第 8 章第 3 节学习总结
