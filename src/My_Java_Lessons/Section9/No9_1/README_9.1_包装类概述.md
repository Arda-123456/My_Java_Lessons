# Section 9.1 知识点总结 - 包装类概述

## 📚 目录结构

```
My_Java_Lessons.Section9/
└── No9_1/
    ├── SectionNight01.java              # 包装类概述
    ├── SectionNignt01_Integer.java      # Integer 类详解
    ├── StctionNight01_Number.java       # Number 类详解
    ├── Integer_ConstantDemo.java        # Integer 类常量演示
    └── Integer_FunctionDemo.java        # Integer 类常用方法演示
```

---

## 一、包装类的概念

**教材原话**：
> Java 是一种面向对象的编程语言，为了能把基本数据类型当作对象处理，Java 提出了包装类的概念，包装类分别把 Java 中 8 个基本数据类型包装成相应的类，这样就可以通过对象来调用各自包装类中许多实用的方法。

### 1.1 基本数据类型与包装类对应关系

| 基本数据类型 | 对应的包装类 | 继承自 |
|-------------|-------------|--------|
| byte        | Byte        | Number |
| short       | Short       | Number |
| int         | Integer     | Number |
| long        | Long        | Number |
| float       | Float       | Number |
| double      | Double      | Number |
| char        | Character   | Object |
| boolean     | Boolean     | Object |

---

## 二、Number 抽象类

**教材原话**：
> Number 类是一个抽象类，是 Byte、Short、Integer、Long、Float、Double、BigDecimal、BigInteger 等类的父类。要把 Number 类的对象转换为对应的基本数据类型，需使用 Number 类对应子类中的方法。

### 2.1 Number 类继承体系

```
Object
└── Number（抽象类）
    ├── Byte
    ├── Short
    ├── Integer
    ├── Long
    ├── Float
    ├── Double
    ├── BigDecimal（java.math 包）
    ├── BigInteger（java.math 包）
    ├── AtomicInteger（java.util.concurrent.atomic 包）
    └── AtomicLong（java.util.concurrent.atomic 包）

Object
├── Character（不继承 Number）
└── Boolean（不继承 Number）
```

### 2.2 Number 类常用方法

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| byteValue() | byte | 返回此 Number 对象的值（转换为 byte） |
| shortValue() | short | 返回此 Number 对象的值（转换为 short） |
| intValue() | int | 返回此 Number 对象的值（转换为 int） |
| longValue() | long | 返回此 Number 对象的值（转换为 long） |
| floatValue() | float | 返回此 Number 对象的值（转换为 float） |
| doubleValue() | double | 返回此 Number 对象的值（转换为 double） |

**💡 补充**：Java 21+ 为 Number 类新增了精确转换方法（如 `intValueExact()`），溢出时会抛出 ArithmeticException，与 Math.addExact() 类似。

### 2.3 数值转换注意事项

**类型截断**：
```java
Number bigNum = 1000;
byte b = bigNum.byteValue();  // 1000 超出 byte 范围，发生截断
```

**精度损失**：
```java
Double preciseNum = 123456789.123456789;
float f = preciseNum.floatValue();  // float 只有约 7 位有效数字
```

**小数丢失**：
```java
Double d = 123.456;
int i = d.intValue();  // 丢失小数部分，结果为 123
```

---

## 三、Integer 类详解

### 3.1 构造方法（Java 9+ 已过时）

**教材原话**：
> Integer 类的构造方法有 4 个，分别如下：

| 构造方法 | 说明 | 状态 |
|----------|------|------|
| `Integer(int value)` | 以 int 值创建 Integer 对象 | ⚠️ 已过时（Java 9+） |
| `Integer(String s)` | 以字符串创建 Integer 对象 | ⚠️ 已过时（Java 9+） |
| `Integer(long value)` | 以 long 值创建 Integer 对象 | ⚠️ 已过时（Java 9+） |
| `Integer(Integer value)` | 以 Integer 对象创建新 Integer 对象 | ⚠️ 已过时（Java 9+） |

**⚠️ 注意**：Integer 的构造方法自 Java 9 起被标记为过时（@Deprecated），推荐使用 `valueOf()` 或自动装箱。

**推荐的创建方式（Java 9+）**：
```java
// 使用 valueOf() 方法（可利用缓存，性能更好）
Integer i = Integer.valueOf(10);

// 使用自动装箱（编译器自动调用 valueOf()）
Integer i = 10;
```

### 3.2 Integer 类常用常量

| 常量名 | 值 | 功能描述 |
|--------|-----|----------|
| MAX_VALUE | 2147483647 | int 数据类型的最大值（2³¹ - 1） |
| MIN_VALUE | -2147483648 | int 数据类型的最小值（-2³¹） |
| SIZE | 32 | int 数据类型所占的位数（bit） |
| BYTES | 4 | int 数据类型所占的字节数 |
| TYPE | int.class | 表示基本类型 int 的 Class 实例 |

**实际应用场景**：
```java
// 查找最小值时，初始值设为 Integer.MAX_VALUE
int minNum = Integer.MAX_VALUE;

// 查找最大值时，初始值设为 Integer.MIN_VALUE
int maxNum = Integer.MIN_VALUE;

// 溢出检测
long sum = (long) a + b;
if (sum > Integer.MAX_VALUE) {
    System.out.println("超出 int 范围！");
}
```

### 3.3 Integer 类常用方法

#### 3.3.1 字符串与整数转换

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| parseInt(String str) | int | 将字符串转换为 int 基本类型 |
| parseInt(String str, int radix) | int | 以指定进制解析字符串，返回 int |
| valueOf(String str) | Integer | 将字符串转换为 Integer 对象 |
| valueOf(String str, int radix) | Integer | 以指定进制解析字符串，返回 Integer 对象 |
| valueOf(int i) | Integer | 返回指定 int 值的 Integer 对象 |

**parseInt() 和 valueOf() 的区别**：
```java
// parseInt() 返回基本数据类型 int，性能更好
int primitiveInt = Integer.parseInt("456");

// valueOf() 返回包装类 Integer 对象，可利用缓存
Integer objectInt = Integer.valueOf("456");

// valueOf() 内部实现：先调用 parseInt()，再调用 valueOf(int)
```

#### 3.3.2 进制转换方法

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| toBinaryString(int i) | String | 转换为二进制字符串（无符号） |
| toOctalString(int i) | String | 转换为八进制字符串（无符号） |
| toHexString(int i) | String | 转换为十六进制字符串（无符号） |
| toString(int i, int radix) | String | 转换为指定进制字符串（2~36） |
| decode(String nm) | Integer | 解码字符串，支持 0x、0X、#、0 前缀 |

**进制转换示例**：
```java
// 十进制转其他进制
Integer.toBinaryString(123)   // -> "1111011"
Integer.toOctalString(123)    // -> "173"
Integer.toHexString(123)      // -> "7b"
Integer.toString(123, 20)     // -> "63"（20进制）

// 其他进制转十进制
Integer.parseInt("1111011", 2)   // -> 123
Integer.parseInt("173", 8)       // -> 123
Integer.parseInt("7b", 16)       // -> 123
Integer.decode("0x7b")           // -> 123
Integer.decode("0173")           // -> 123
```

#### 3.3.3 比较方法

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| equals(Object obj) | boolean | 比较 Integer 对象与指定对象是否相等 |
| compareTo(Integer another) | int | 比较两个 Integer 对象的值 |
| compare(int x, int y) | int | 静态方法，比较两个 int 值（Java 7+） |

#### 3.3.4 其他常用方法

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| intValue() | int | 返回此 Integer 对象的 int 值 |
| hashCode() | int | 返回此 Integer 对象的哈希码 |
| sum(int a, int b) | int | 返回两个 int 值的和（Java 8+） |
| max(int a, int b) | int | 返回两个 int 值中的较大值（Java 8+） |
| min(int a, int b) | int | 返回两个 int 值中的较小值（Java 8+） |
| bitCount(int i) | int | 返回二进制表示中 1 的个数 |
| signum(int i) | int | 返回符号函数值：负数-1，0返回0，正数1 |

### 3.4 整数转字符串

| 方法 | 说明 |
|------|------|
| `String.valueOf(123)` | 通用方式 |
| `Integer.toString(123)` | Integer 类的静态方法 |
| `123 + ""` | 隐式转换（性能较差，不推荐） |

---

## 四、自动装箱与自动拆箱

**教材原话**：
> Java 5.0 引入了自动装箱和自动拆箱机制，可以在基本数据类型和对应的包装类之间自动转换。

### 4.1 自动装箱（Autoboxing）

**基本数据类型 → 包装类**
```java
Integer i = 100;  // 编译器自动转换为 Integer i = Integer.valueOf(100);
```

### 4.2 自动拆箱（Unboxing）

**包装类 → 基本数据类型**
```java
Integer i = 100;
int n = i;  // 编译器自动转换为 int n = i.intValue();
```

### 4.3 注意事项

**空指针异常风险**：
```java
Integer num = null;
int value = num;  // 抛出 NullPointerException（自动拆箱时发生）
```

**最佳实践**：在拆箱前应先检查包装类对象是否为 null。

---

## 五、包装类的缓存机制

**教材原话**：
> 为了提高性能，某些包装类会对常用值进行缓存，避免重复创建对象。

### 5.1 各包装类的缓存范围

| 包装类 | 缓存范围 | 说明 |
|--------|---------|------|
| Integer | -128 ~ 127 | 缓存常用整数值 |
| Long | -128 ~ 127 | 缓存常用长整数值 |
| Short | -128 ~ 127 | 缓存常用短整数值 |
| Byte | -128 ~ 127 | 缓存所有值（范围就是 -128 ~ 127） |
| Character | 0 ~ 127 | 缓存常用字符值 |
| Boolean | TRUE 和 FALSE | 只缓存两个对象 |
| Float | 无缓存 | 浮点数取值范围太大 |
| Double | 无缓存 | 浮点数取值范围太大 |

### 5.2 缓存机制示例

```java
// 缓存范围内的对象比较（指向同一个对象）
Integer a = 100;
Integer b = 100;
System.out.println(a == b);  // true

// 缓存范围外的对象比较（创建新对象）
Integer c = 200;
Integer d = 200;
System.out.println(c == d);  // false
```

---

## 六、为什么需要包装类

1. ✅ 使基本数据类型能够作为对象使用，可以调用方法
2. ✅ 集合类（如 ArrayList、HashMap）只能存储对象，不能存储基本数据类型
3. ✅ 提供类型转换、进制转换等实用方法
4. ✅ 支持泛型（如 `List<Integer>`）
5. ✅ 在反射（Reflection）中作为类型标识
6. ✅ 包装类是对象，可以为 null，而基本数据类型不能为 null

---

## 七、异常处理

### 7.1 NumberFormatException

**教材原话**：
> 当字符串无法解析为整数时，会抛出 NumberFormatException 异常。

**常见情况**：
- 字符串包含非数字字符：`Integer.parseInt("abc")`
- 字符串为空：`Integer.parseInt("")`
- 字符串为 null：`Integer.parseInt(null)`
- 超出 int 范围：`Integer.parseInt("9999999999")`

**最佳实践**：
```java
try {
    int num = Integer.parseInt(str);
} catch (NumberFormatException e) {
    // 处理异常，如设置默认值或提示用户
}
```

---

## 八、知识点关系图

```
包装类概述
├─→ Number 抽象类
│      ├─→ 继承体系（Byte、Short、Integer、Long、Float、Double）
│      ├─→ 类型转换方法（byteValue、intValue、doubleValue 等）
│      └─→ 数值截断与精度损失
│
├─→ Integer 类
│      ├─→ 构造方法（已过时，推荐 valueOf()）
│      ├─→ 常量（MAX_VALUE、MIN_VALUE、SIZE、BYTES、TYPE）
│      ├─→ 字符串转换（parseInt、valueOf）
│      ├─→ 进制转换（toBinaryString、toOctalString、toHexString）
│      └─→ 比较方法（equals、compareTo、compare）
│
├─→ 自动装箱与自动拆箱
│      ├─→ 基本类型 → 包装类（自动装箱）
│      └─→ 包装类 → 基本类型（自动拆箱）
│
├─→ 缓存机制
│      └─→ -128 ~ 127 范围内的值会被缓存
│
└─→ 异常处理
       └─→ NumberFormatException（数字格式异常）
```

---

## 九、重点总结

### 9.1 必须掌握的知识点

| 知识点 | 重要程度 | 考试频率 | 实际应用 |
|--------|---------|---------|---------|
| 包装类与基本类型对应关系 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| Number 类继承体系 | ⭐⭐⭐⭐ | 中 | 高 |
| Integer 类常用方法 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| 自动装箱与自动拆箱 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| 包装类缓存机制 | ⭐⭐⭐⭐ | 高 | 中 |
| parseInt() 与 valueOf() 区别 | ⭐⭐⭐⭐ | 高 | 高 |
| 进制转换 | ⭐⭐⭐ | 中 | 中 |

### 9.2 常见面试题

1. **Java 中为什么需要包装类？**
2. **自动装箱和自动拆箱的原理是什么？**
3. **Integer a = 100; Integer b = 100; a == b 的结果是什么？为什么？**
4. **parseInt() 和 valueOf() 的区别是什么？**
5. **Number 类的作用是什么？**
6. **包装类的缓存机制是如何工作的？**
7. **如何将字符串转换为整数？有几种方式？**
8. **Integer 的构造方法为什么在 Java 9 中被标记为过时？**

### 9.3 易错点提醒

1. ❌ 混淆 parseInt() 和 valueOf() 的返回值类型
2. ❌ 忘记缓存机制，误认为 `==` 比较的是值
3. ❌ 自动拆箱时未检查 null 导致 NullPointerException
4. ❌ 使用 new Integer() 而不是 valueOf()（性能差，且已过时）
5. ❌ 分不清哪些包装类继承自 Number，哪些继承自 Object
6. ❌ 大类型转小类型时忽略截断和精度损失问题

---

## 十、学习建议

### 10.1 学习顺序

1. **先理解包装类的概念** → 为什么需要包装类
2. **学习 Number 抽象类** → 继承体系和转换方法
3. **掌握 Integer 类** → 常量、方法、进制转换
4. **理解自动装箱/拆箱** → 编译器如何处理
5. **了解缓存机制** → 性能优化原理

### 10.2 实践建议

1. ✅ 多写代码，尝试不同的包装类操作
2. ✅ 观察缓存机制对 `==` 比较的影响
3. ✅ 尝试不合法的字符串转换，观察 NumberFormatException
4. ✅ 使用自动装箱/拆箱，理解编译器行为
5. ✅ 测试不同类型转换时的截断和精度损失

### 10.3 调试技巧

1. 使用 `e.printStackTrace()` 查看 NumberFormatException 的完整堆栈信息
2. 使用 `num.getClass().getSimpleName()` 查看 Number 对象的实际类型
3. 使用 `==` 和 `equals()` 对比，理解缓存机制

---

## 十一、扩展阅读

### 11.1 相关知识点

- **其他数值包装类**（Byte、Short、Long、Float、Double）
- **Character 和 Boolean 包装类**
- **BigDecimal 和 BigInteger**（高精度计算）
- **泛型与包装类**（如 `List<Integer>`）
- **集合框架**（需要包装类存储基本类型）

### 11.2 推荐资源

- 《Java 核心技术》第 5 章：面向对象编程
- 《Effective Java》第 6 章：枚举和注解，第 11 章：并发
- Oracle 官方文档：Number Classes
- 《Java 编程思想》第 5 章：初始化和清理

---

## 十二、代码清单

示例代码位置：
```
d:\project\java_project\src\My_Java_Lessons.Section9\No9_1\SectionNight01.java              # 包装类概述
d:\project\java_project\src\My_Java_Lessons.Section9\No9_1\SectionNignt01_Integer.java      # Integer 类详解
d:\project\java_project\src\My_Java_Lessons.Section9\No9_1\StctionNight01_Number.java       # Number 类详解
d:\project\java_project\src\My_Java_Lessons.Section9\No9_1\Integer_ConstantDemo.java        # Integer 常量演示
d:\project\java_project\src\My_Java_Lessons.Section9\No9_1\Integer_FunctionDemo.java        # Integer 方法演示
```

运行示例：
```bash
# 编译
javac -d out/production/java_project src/My_Java_Lessons.Section9/No9_1/*.java

# 运行 Number 类演示
java -cp out/production/java_project My_Java_Lessons.Section9.No9_1.StctionNight01_Number

# 运行 Integer 常量演示
java -cp out/production/java_project My_Java_Lessons.Section9.No9_1.Integer_ConstantDemo

# 运行 Integer 方法演示
java -cp out/production/java_project My_Java_Lessons.Section9.No9_1.Integer_FunctionDemo
```

---

**📝 最后更新**：2026-05-24  
**✏️ 作者**：教学示例  
**📚 适用**：Java 初学者，第 9 章第 1 节学习总结
