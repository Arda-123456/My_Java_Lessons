# My_Java_Lessons.Section9 Java常用类和枚举类型 - 知识总结

## 📖 章节概述

本章主要介绍 Java 中的常用类和枚举类型，包括包装类、Math 类、Random 类、Date 类以及枚举类型。通过本章的学习，你将掌握如何使用包装类将基本数据类型当作对象处理，使用 Math 类进行数学运算，使用 Random 类生成随机数，使用 Date 类处理日期时间，以及使用枚举类型定义安全的常量集合。

---

## ⚠️ 常用类编程重要规范

> **在开始学习常用类之前，必须先了解以下核心规范。** 违反这些规范是初学者最常犯的错误。

### 1. 自动装箱/拆箱的 NullPointerException 陷阱

自动拆箱时，如果包装类对象为 null，会抛出 NullPointerException，且错误不明显、难以排查。

**规范要求**：

```java
// ❌ 危险做法：未检查 null 就自动拆箱
Integer num = getNumberFromSomewhere();  // 可能返回 null
int value = num;                          // 如果 num 是 null，这里抛 NPE！

// ✅ 正确做法：拆箱前检查 null
Integer num = getNumberFromSomewhere();
if (num != null) {
    int value = num;
}
// 或使用默认值
int value = (num != null) ? num : 0;
```

**常见陷阱场景**：
```java
// 陷阱：包装类比较时用 == 而非 equals()
Integer a = 128;
Integer b = 128;
System.out.println(a == b);       // false！超出缓存范围（-128~127），不是同一对象
System.out.println(a.equals(b));  // true！内容相同
```

### 2. SimpleDateFormat 线程安全问题

SimpleDateFormat 不是线程安全的，在多线程环境下共享同一实例会导致格式化错误或抛出异常。

```java
// ❌ 错误做法：多线程共享 SimpleDateFormat
static SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
// 多线程同时调用 sdf.format() 或 sdf.parse() 会出错！

// ✅ 正确做法：每次使用创建新实例（单线程）
SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
String result = sdf.format(new Date());

// ✅ 最佳做法：使用 Java 8+ 的 DateTimeFormatter（线程安全）
DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
String result = dtf.format(LocalDate.now());
```

### 3. 包装类构造方法已过时（Java 9+）

```java
// ❌ 已过时：使用 new 创建包装类对象
Integer i = new Integer(10);       // @Deprecated(since="9")
Integer j = new Integer("10");     // @Deprecated(since="9")

// ✅ 正确做法：使用 valueOf() 或自动装箱
Integer i = Integer.valueOf(10);   // 利用缓存（-128~127 范围内复用对象）
Integer j = 10;                     // 自动装箱（编译器自动调用 valueOf()）
```

### 4. 其他重要规范

| 规范 | 说明 | 违反后果 |
|------|------|----------|
| 包装类比较用 equals() | `a.equals(b)` 而非 `a == b` | 逻辑错误（缓存范围外不相等） |
| Math.random() 范围 | 返回 [0.0, 1.0)，不包含 1.0 | 随机数范围错误 |
| Date 类已过时 | 推荐使用 java.time 包（Java 8+） | 代码风格老旧、线程不安全 |
| 枚举用 == 比较 | 枚举单例，用 == 比 equals() 更安全 | 无后果，但 == 性能更好 |

---

## 📚 章节结构

```
第九章 Java常用类和枚举类型
├── 9.1 包装类
│   ├── 9.1.1 Integer 类
│   │   ├── 构造方法
│   │   ├── 常用方法
│   │   └── 常量
│   └── 9.1.2 Number 类
├── 9.2 Math 类
│   ├── 9.2.1 Math 类概述
│   └── 9.2.2 常用数学运算方法
│       ├── 指数函数方法
│       ├── 取整函数方法
│       └── 取最大值、最小值、绝对值函数方法
├── 9.3 Random 类
├── 9.4 Date 类
└── 9.5 枚举类型
    └── 9.6 难点解答
        ├── 9.6.1 注意随机数的取值范围
        └── 9.6.2 "装箱"与"拆箱"
```

---

## 9.1 包装类

### 📌 核心概念

**教材原话**：
> Java 是一种面向对象的编程语言，为了能把基本数据类型当作对象处理，Java 提出了包装类的概念，包装类分别把 Java 中 8 个基本数据类型包装成相应的类，这样就可以通过对象来调用各自包装类中许多实用的方法。

### 🔑 知识点

1. **基本数据类型与包装类对应关系**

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

2. **Number 抽象类**

**教材原话**：
> Number 类是一个抽象类，是 Byte、Short、Integer、Long、Float、Double、BigDecimal、BigInteger 等类的父类。要把 Number 类的对象转换为对应的基本数据类型，需使用 Number 类对应子类中的方法。

**Number 类继承体系**：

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
    └── BigInteger（java.math 包）

Object
├── Character（不继承 Number）
└── Boolean（不继承 Number）
```

**Number 类常用方法**：

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| byteValue() | byte | 返回此 Number 对象的值（转换为 byte） |
| shortValue() | short | 返回此 Number 对象的值（转换为 short） |
| intValue() | int | 返回此 Number 对象的值（转换为 int） |
| longValue() | long | 返回此 Number 对象的值（转换为 long） |
| floatValue() | float | 返回此 Number 对象的值（转换为 float） |
| doubleValue() | double | 返回此 Number 对象的值（转换为 double） |

**数值转换注意事项**：

- **类型截断**：大类型转小类型时可能发生截断
  ```java
  Number bigNum = 1000;
  byte b = bigNum.byteValue();  // 1000 超出 byte 范围，发生截断
  ```

- **精度损失**：高精度转低精度时可能损失精度
  ```java
  Double preciseNum = 123456789.123456789;
  float f = preciseNum.floatValue();  // float 只有约 7 位有效数字
  ```

- **小数丢失**：浮点型转整型会丢失小数部分
  ```java
  Double d = 123.456;
  int i = d.intValue();  // 丢失小数部分，结果为 123
  ```

3. **Integer 类详解**

**教材原话**：
> java.lang 包中的 Byte 类、Short 类、Integer 类、Long 类分别对应基本数据类型 byte、short、int、long。由于上述包装类都是 Number 类的子类，都继承了 Number 类中的方法，且都是对整数进行操作，所以上述 4 个包装类包含的方法也基本相同。下面将以 Integer 类为例，介绍这些类中的构造方法、常用的方法和常用属性、常量。

**构造方法（Java 9+ 已过时）**：

| 构造方法 | 说明 | 状态 |
|----------|------|------|
| `Integer(int value)` | 以 int 值创建 Integer 对象 | ⚠️ 已过时（Java 9+） |
| `Integer(String s)` | 以字符串创建 Integer 对象 | ⚠️ 已过时（Java 9+） |

**推荐的创建方式（Java 9+）**：
```java
Integer i = Integer.valueOf(10);  // 使用 valueOf() 方法（可利用缓存，性能更好）
Integer i = 10;                   // 使用自动装箱（编译器自动调用 valueOf()）
```

**Integer 类常用常量**：

| 常量名 | 值 | 功能描述 |
|--------|-----|----------|
| MAX_VALUE | 2147483647 | int 数据类型的最大值（2³¹ - 1） |
| MIN_VALUE | -2147483648 | int 数据类型的最小值（-2³¹） |
| SIZE | 32 | int 数据类型所占的位数（bit） |
| BYTES | 4 | int 数据类型所占的字节数 |
| TYPE | int.class | 表示基本类型 int 的 Class 实例 |

**Integer 类常用方法**：

**字符串与整数转换**：

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| parseInt(String str) | int | 将字符串转换为 int 基本类型 |
| parseInt(String str, int radix) | int | 以指定进制解析字符串，返回 int |
| valueOf(String str) | Integer | 将字符串转换为 Integer 对象 |
| valueOf(String str, int radix) | Integer | 以指定进制解析字符串，返回 Integer 对象 |
| valueOf(int i) | Integer | 返回指定 int 值的 Integer 对象 |

**parseInt() 和 valueOf() 的区别**：
```java
int primitiveInt = Integer.parseInt("456");     // 返回基本数据类型 int，性能更好
Integer objectInt = Integer.valueOf("456");     // 返回包装类 Integer 对象，可利用缓存
```

**进制转换方法**：

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| toBinaryString(int i) | String | 转换为二进制字符串（无符号） |
| toOctalString(int i) | String | 转换为八进制字符串（无符号） |
| toHexString(int i) | String | 转换为十六进制字符串（无符号） |
| toString(int i, int radix) | String | 转换为指定进制字符串（2~36） |
| decode(String nm) | Integer | 解码字符串，支持 0x、0X、#、0 前缀 |

**进制转换示例**：
```java
Integer.toBinaryString(123)   // -> "1111011"
Integer.toOctalString(123)    // -> "173"
Integer.toHexString(123)      // -> "7b"

Integer.parseInt("1111011", 2)   // -> 123
Integer.parseInt("173", 8)       // -> 123
Integer.parseInt("7b", 16)       // -> 123
Integer.decode("0x7b")           // -> 123
```

**比较方法**：

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| equals(Object obj) | boolean | 比较 Integer 对象与指定对象是否相等 |
| compareTo(Integer another) | int | 比较两个 Integer 对象的值 |
| compare(int x, int y) | int | 静态方法，比较两个 int 值（Java 7+） |

4. **自动装箱与自动拆箱**

**教材原话**：
> Java 5.0 引入了自动装箱和自动拆箱机制，可以在基本数据类型和对应的包装类之间自动转换。

**自动装箱（Autoboxing）**：基本数据类型 → 包装类
```java
Integer i = 100;  // 编译器自动转换为 Integer i = Integer.valueOf(100);
```

**自动拆箱（Unboxing）**：包装类 → 基本数据类型
```java
Integer i = 100;
int n = i;  // 编译器自动转换为 int n = i.intValue();
```

**空指针异常风险**：
```java
Integer num = null;
int value = num;  // 抛出 NullPointerException（自动拆箱时发生）
```

5. **包装类的缓存机制**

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

**缓存机制示例**：
```java
Integer a = 100;
Integer b = 100;
System.out.println(a == b);  // true（缓存范围内，指向同一个对象）

Integer c = 200;
Integer d = 200;
System.out.println(c == d);  // false（缓存范围外，创建新对象）
```

6. **为什么需要包装类**

- ✅ 使基本数据类型能够作为对象使用，可以调用方法
- ✅ 集合类（如 ArrayList、HashMap）只能存储对象，不能存储基本数据类型
- ✅ 提供类型转换、进制转换等实用方法
- ✅ 支持泛型（如 `List<Integer>`）
- ✅ 在反射（Reflection）中作为类型标识
- ✅ 包装类是对象，可以为 null，而基本数据类型不能为 null

7. **NumberFormatException 异常处理**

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
    System.err.println("数字格式错误：" + e.getMessage());
}
```

### 📝 示例代码位置
```
No9_1/
├── SectionNight01.java              # 包装类概述（自动装箱/拆箱、缓存机制）
├── SectionNignt01_Integer.java      # Integer 类详解
├── StctionNight01_Number.java       # Number 类详解
├── Integer_ConstantDemo.java        # Integer 类常量演示
└── Integer_FunctionDemo.java        # Integer 类常用方法演示
```

---

## 9.2 Math 类

### 📌 核心概念

**教材原话**：
> 开发者可以使用"+"、"-"、"*"、"/"、"%" 等算术运算符完成一些简单的数学运算，但是如果遇到一些复杂的数学运算，可以使用 Math 类。Math 类中包含了大量的数学运算方法，例如求绝对值、求平方根、求幂、求三角函数、指数、对数、取整、求随机数等。除此之外，Math 类还包含了一些常量，例如 PI、E 等。

### 🔑 知识点

1. **Math 类的特点**

| 特点 | 说明 |
|------|------|
| 包位置 | java.lang 包，无需 import 即可使用 |
| 类修饰 | final 类，不能被继承 |
| 构造方法 | private，不能实例化（不能 new Math()） |
| 方法类型 | 所有方法都是 static，直接通过类名调用 |
| 常量类型 | 所有常量都是 public static final 类型 |

**调用语法**：
```java
Math.方法名(参数列表);  // 调用方法
Math.常量名;            // 调用常量
```

2. **Math 类的常量**

| 常量名 | 类型 | 值 | 描述 |
|--------|------|-----|------|
| PI | double | 3.141592653589793 | 圆周率 π（圆的周长与直径之比） |
| E | double | 2.718281828459045 | 自然对数的底数 e |

3. **基本运算方法**

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| max(x, y) | 同参数类型 | 返回 x 和 y 中的最大值 |
| min(x, y) | 同参数类型 | 返回 x 和 y 中的最小值 |
| abs(x) | 同参数类型 | 返回 x 的绝对值 |

**重载支持**：上述方法均支持 int、long、float、double 四种参数类型。

**注意事项**：对于 `Integer.MIN_VALUE` 和 `Long.MIN_VALUE`，`abs()` 返回原值（因为超出正数范围）。

4. **指数与平方根方法**

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| sqrt(x) | double | 返回 x 的正平方根 |
| cbrt(x) | double | 返回 x 的立方根 |
| pow(x, y) | double | 返回 x 的 y 次幂（x^y） |
| exp(x) | double | 返回 e 的 x 次幂（e^x） |

**示例**：
```java
Math.sqrt(16);          // 返回 4.0
Math.sqrt(-1);          // 返回 NaN（负数无实数平方根）
Math.pow(2, 10);        // 返回 1024.0
Math.exp(1);            // 返回 2.718281828459045（即 e）
```

5. **对数函数方法**

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| log(x) | double | 返回 x 的自然对数（以 e 为底） |
| log10(x) | double | 返回 x 的以 10 为底的对数 |
| log1p(x) | double | 返回 ln(x + 1)，对于小值 x 精度更高 |

6. **三角函数方法**

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| sin(x) | double | 返回 x 的正弦值（x 为弧度） |
| cos(x) | double | 返回 x 的余弦值（x 为弧度） |
| tan(x) | double | 返回 x 的正切值（x 为弧度） |
| asin(x) | double | 返回 x 的反正弦值（返回弧度） |
| acos(x) | double | 返回 x 的反余弦值（返回弧度） |
| atan(x) | double | 返回 x 的反正切值（返回弧度） |
| atan2(y, x) | double | 返回从原点到点 (x, y) 的角度（弧度） |

**注意**：三角函数参数必须是弧度，不是角度！需要使用 `Math.toRadians()` 转换。

**示例**：
```java
double radians = Math.toRadians(45.0);
Math.sin(radians);      // 45度的正弦值
Math.toDegrees(Math.asin(0.5));   // 返回 30.0度
```

7. **取整函数方法**

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| ceil(x) | double | 向上取整，返回大于或等于 x 的最小整数 |
| floor(x) | double | 向下取整，返回小于或等于 x 的最大整数 |
| round(x) | int/long | 四舍五入（float 返回 int，double 返回 long） |
| rint(x) | double | 返回最接近 x 的整数 |

**取整函数对比**：
```java
// 正数示例
Math.ceil(3.7);     // 返回 4.0
Math.floor(3.7);    // 返回 3.0
Math.round(3.7);    // 返回 4
Math.rint(3.7);     // 返回 4.0

// 负数示例
Math.ceil(-3.7);    // 返回 -3.0
Math.floor(-3.7);   // 返回 -4.0
Math.round(-3.7);   // 返回 -4
Math.rint(-3.7);    // 返回 -4.0
```

**round() 实现原理**：`(long)Math.floor(x + 0.5)`

8. **角度转换方法**

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| toRadians(degrees) | double | 将角度转换为弧度 |
| toDegrees(radians) | double | 将弧度转换为角度 |

9. **随机数方法**

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| random() | double | 返回 [0.0, 1.0) 范围内的随机数 |

**常用随机数生成公式**：
```java
// 生成 [0, n) 的随机整数
int random1 = (int)(Math.random() * n);

// 生成 [min, max] 的随机整数
int random2 = (int)(Math.random() * (max - min + 1)) + min;

// 生成 [min, max) 的随机小数
double random3 = Math.random() * (max - min) + min;
```

10. **Math 与 StrictMath 的区别**

| 特性 | Math | StrictMath |
|------|------|------------|
| 性能 | 更高（允许平台优化） | 略低（保证一致性） |
| 结果一致性 | 可能因平台而异 | 所有平台结果相同 |
| 底层实现 | 部分使用 CPU 指令 | 使用软件算法 |
| 使用场景 | 一般场景 | 需要精确复现实验结果的场景 |

### 📝 示例代码位置
```
No9_2/
├── SectionNight02.java              # Math 类概述
├── SectionNight02_Calculate.java    # Math 类常用数学运算方法演示
└── SectionNight02_Math.java         # Math 类常量与基本方法演示
```

---

## 9.3 Random 类

### 📌 核心概念

**教材原话**：
> 在实际开发过程中随机数的应用很普遍，为此 Java 的 java.util 包中提供了一个随机数生成器 Random 类，通过实例化一个 Random 类的对象，就可以调用该类中生成随机数的方法。

### 🔑 知识点

1. **Random 类的构造方法**

| 构造方法 | 描述 |
|----------|------|
| Random() | 使用当前系统时间作为种子，创建随机数生成器 |
| Random(long seed) | 使用指定种子创建随机数生成器（相同种子产生相同随机序列） |

2. **Random 类常用方法**

| 方法名 | 返回类型 | 描述 |
|--------|---------|------|
| nextInt() | int | 生成一个随机的 int 型数据 |
| nextInt(int bound) | int | 生成一个随机的 int 型数据，范围是 0 到 bound-1 |
| nextDouble() | double | 生成一个随机的 double 型数据，范围是 0.0 到 1.0 |
| nextBoolean() | boolean | 生成一个随机的 boolean 型数据 |
| nextLong() | long | 生成一个随机的 long 型数据 |
| nextFloat() | float | 生成一个随机的 float 型数据 |
| nextGaussian() | double | 生成一个随机的 double 型数据，符合正态分布 |

3. **随机数生成算法**

Random 类使用线性同余算法（LCG），生成的随机数是伪随机数。
公式：`X(n+1) = (a * X(n) + c) mod m`

如果需要加密安全的随机数，应使用 `java.security.SecureRandom` 类。

4. **现代替代方案（JDK 17+）**

| 场景 | 遗留 API | 现代 API（推荐） |
|------|---------|-----------------|
| 单线程 | new Random().nextInt(bound) | ThreadLocalRandom.current().nextInt(bound) |
| 多线程 | new Random().nextInt(bound) | ThreadLocalRandom.current().nextInt(bound) |
| 更高性能 | new Random().nextInt(bound) | SplittableRandom.current().nextInt(bound) |

### 📝 示例代码位置
```
SectionNight03.java    # Random 类（抢红包模拟器）
```

---

## 9.4 Date 类

### 📌 核心概念

**教材原话**：
> Java 的 java.util 中提供了 Date 类，用于表示和操作日期和时间。

### 🔑 知识点

1. **Date 类的构造方法**

| 构造方法 | 功能描述 |
|----------|----------|
| Date() | 创建一个表示当前时间的 Date 对象（精确到毫秒） |
| Date(long date) | 创建一个表示指定时间的 Date 对象（自 1970年1月1日 00:00:00 GMT 以来的毫秒数） |

**已过时的构造方法（JDK 1.1 起标记为 @Deprecated）**：

| 构造方法 | 功能描述 |
|----------|----------|
| Date(String s) | 以字符串创建 Date 对象 |
| Date(int year, int month, int day) | 以年月日创建 Date 对象 |
| Date(int year, int month, int day, int hour, int minute) | 以年月日时分创建 Date 对象 |
| Date(int year, int month, int day, int hour, int minute, int second) | 以年月日时分秒创建 Date 对象 |

2. **Date 类的常用方法**

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| getTime() | long | 获取时间戳（自 1970年1月1日以来的毫秒数） |
| setTime(long time) | void | 设置时间 |
| before(Date when) | boolean | 判断此日期是否在指定日期之前 |
| after(Date when) | boolean | 判断此日期是否在指定日期之后 |
| equals(Object obj) | boolean | 判断两个日期是否相等 |
| compareTo(Date anotherDate) | int | 比较两个日期的顺序 |
| toString() | String | 转换为字符串 |

3. **DateFormat 类**

**教材原话**：
> DateFormat 类还可以自定义日期、时间的格式。由于 DateFormat 类是抽象类，因此不能直接实例化，需要使用 DateFormat 类的静态方法 getInstance() 获取一个 DateFormat 类的对象。

**DateFormat 类常用方法**：

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| format(Date date) | String | 将一个 Date 对象格式化为字符串 |
| parse(String source) | Date | 将字符串解析为 Date 对象（需处理 ParseException） |
| getInstance() | DateFormat | 获取默认语言和默认时区的日期/时间格式化器 |
| getDateInstance() | DateFormat | 获取默认语言的日期格式化器 |
| getTimeInstance() | DateFormat | 获取默认语言的时间格式化器 |
| getDateTimeInstance() | DateFormat | 获取默认语言的日期/时间格式化器 |

**SimpleDateFormat 自定义格式**：
```java
DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
String formatted = df.format(new Date());

DateFormat parser = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
Date parsedDate = parser.parse("2023-04-01 12:30:00");
```

**⚠️ SimpleDateFormat 线程安全问题**：SimpleDateFormat 不是线程安全的。在多线程环境下，共享同一个 SimpleDateFormat 实例可能导致格式化错误或抛出异常。

4. **Java 8+ 推荐的替代方案（java.time 包）**

| 遗留 API | 现代 API | 说明 |
|---------|---------|------|
| Date | Instant | 时间戳（精确到纳秒） |
| Date | LocalDateTime | 日期和时间 |
| SimpleDateFormat | DateTimeFormatter | 线程安全的格式化器 |
| Calendar | LocalDate / LocalTime | 日期 / 时间 |
| - | ZonedDateTime | 带时区的日期和时间 |
| - | Duration / Period | 时间段 |

**现代 API 示例**：
```java
// 获取当前时间
LocalDateTime now = LocalDateTime.now();

// 格式化
DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
String formatted = now.format(formatter);

// 解析
LocalDateTime parsed = LocalDateTime.parse("2023-04-01 12:30:00", formatter);

// 日期运算
now.plusDays(1);          // 加1天
now.minusHours(1);        // 减1小时
now.withDayOfMonth(1);    // 设置为当月第一天
```

### 📝 示例代码位置
```
SectionNight04.java    # Date 类与 DateFormat 类
```

---

## 9.5 枚举类型

### 📌 核心概念

**教材原话**：
> 枚举类型是一种特殊的数据类型，它允许你定义一组常量。传统常量开发中习惯性地被定义在接口中。

**教材原话**：
> 由于枚举类型是一种数据类型，因此它被视为一系列具有名称的常量的集合，从而在程序编译时检查数据类型的功能，使得枚举类型定义的常量更加安全和可靠，也逐渐取代了传统的常量定义方式。使用枚举类型定义常量，可以避免使用静态常量定义时可能出现的命名冲突问题。

### 🔑 知识点

1. **传统常量定义方式（接口常量）**

```java
public interface Constants {
    public static final int Constants_A = 1;
    public static final int Constants_B = 12;
}
```

**缺点**：

| 缺点 | 说明 |
|------|------|
| 无法限制传入值的范围 | 任何 int 值都能通过编译 |
| 没有类型安全 | 编译时无法检查合法性 |
| 常量之间没有关联 | 容易被误用 |

2. **枚举常量定义方式（推荐）**

```java
public enum Constants {
    Constants_A, Constants_B;
}
```

**优点**：

| 优点 | 说明 |
|------|------|
| 类型安全 | 编译器会强制检查类型，传入非枚举值会报编译错误 |
| 自带方法 | name()、ordinal()、values()、valueOf() 等 |
| 功能强大 | 可以定义字段、方法，实现接口等 |
| switch 友好 | switch 语句可以直接使用，case 标签无需加枚举类名前缀 |

3. **枚举的常用方法**

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| name() | String | 返回枚举常量的名称 |
| ordinal() | int | 返回枚举常量的序号（从 0 开始） |
| values() | Enum[] | 返回包含所有枚举常量的数组 |
| valueOf(String name) | Enum | 根据名称获取枚举常量 |
| toString() | String | 返回枚举常量的字符串表示（默认与 name() 相同） |

**方法示例**：
```java
Constants_E.Constants_A.name();       // 返回 "Constants_A"
Constants_E.Constants_A.ordinal();    // 返回 0

for (Constants_E c : Constants_E.values()) {
    System.out.println(c.name() + " (ordinal: " + c.ordinal() + ")");
}

Constants_E fromName = Constants_E.valueOf("Constants_A");
```

4. **枚举在 switch 语句中的使用**

**接口常量的 switch（不推荐）**：
```java
public static void doit_1(int c) {
    switch (c) {
        case Constants_I.Constants_A:
            System.out.println("Constants.A");
            break;
        default:
            System.out.println("Unknown value: " + c);
            break;
    }
}
doit_1(999);  // 任何 int 都能传入，编译不报错
```

**枚举常量的 switch（推荐）**：
```java
public static void doit_2(Constants_E c) {
    switch (c) {
        case Constants_A:  // 注意：case 标签不需要加枚举类名前缀
            System.out.println("Constants.A");
            break;
        case Constants_B:
            System.out.println("Constants.B");
            break;
    }
}
// doit_2(999);  // 编译错误！无法将 int 转换为枚举类型
```

5. **接口常量 vs 枚举常量对比**

| 特性 | 接口常量 | 枚举常量 |
|------|---------|---------|
| 定义方式 | `interface` + `public static final` | `enum` |
| 类型安全 | ❌ 无，任何值都能传入 | ✅ 有，编译时强制检查 |
| 自带方法 | ❌ 无 | ✅ name()、ordinal()、values() 等 |
| 扩展能力 | ❌ 仅能定义常量 | ✅ 可定义字段、方法、构造函数 |
| switch 使用 | 需要加接口名前缀 | case 标签无需加枚举名前缀 |
| 遍历常量 | ❌ 不支持 | ✅ values() 方法 |
| 根据名称获取 | ❌ 不支持 | ✅ valueOf() 方法 |
| 推荐程度 | ⭐⭐ 不推荐 | ⭐⭐⭐⭐⭐ 推荐 |

6. **枚举的高级用法**

**枚举带字段和方法**：
```java
public enum Color {
    RED("红色", 1),
    GREEN("绿色", 2),
    BLUE("蓝色", 3);

    private String name;
    private int code;

    Color(String name, int code) {
        this.name = name;
        this.code = code;
    }

    public String getName() { return name; }
    public int getCode() { return code; }
}
```

**枚举实现接口**：
```java
public enum BasicOperation implements Operation {
    PLUS("+") {
        public double apply(double x, double y) { return x + y; }
    },
    MINUS("-") {
        public double apply(double x, double y) { return x - y; }
    };

    private String symbol;

    BasicOperation(String symbol) {
        this.symbol = symbol;
    }
}
```

### 📝 示例代码位置
```
No9_5/
├── SectionNight05.java              # 枚举类型概述
├── ConstantsTest.java               # 常量定义方式对比：接口常量 vs 枚举常量
├── Interface_Exam/
│   └── Constants.java               # 接口定义常量示例
└── enum_Exam/
    └── Constants.java               # 枚举定义常量示例
```

---

## 9.6 难点解答

### 9.6.1 注意随机数的取值范围

**教材原话**：
> 随机数的取值范围是大于或等于 0，小于指定值。例如 random.nextInt(100) 取不到 100 这个数值，想要在 1~100 这个范围中取值，需要将取值范围定为 101，代码如：random.nextInt(101)。

**关键要点**：
- `nextInt(bound)` 的范围是 `[0, bound)`，即包含 0，不包含 bound
- 要生成 `[1, 100]` 的随机整数，需要使用 `nextInt(101)`（范围 0~100，再加 0 就是 0~100）
- 更准确的做法：`nextInt(100) + 1`（范围 1~100）

**范围对照表**：

| 代码 | 范围 | 说明 |
|------|------|------|
| `nextInt(100)` | [0, 99] | 0 到 99，不包含 100 |
| `nextInt(101)` | [0, 100] | 0 到 100，包含 100 |
| `nextInt(100) + 1` | [1, 100] | 1 到 100，推荐写法 |
| `nextInt(50) + 50` | [50, 99] | 50 到 99 |
| `nextInt(51) + 50` | [50, 100] | 50 到 100 |

### 9.6.2 "装箱"与"拆箱"

**教材原话**：
> Java 语言中有个"装箱"和"拆箱"的概念。
> "装箱"是指将基本数据类型赋值给封装类对象，例如：int 值变为 Integer 对象，可以这样写：
> `int a = 100; Integer i = new Integer(a);`
> "拆箱"就是将封装类对象赋值给基本数据类型，例如：将 Integer 对象的值变为 int 值，可以直接写成：
> `int i = new Integer(100);`

**装箱与拆箱对比**：

| 概念 | 方向 | 手动方式 | 自动方式（Java 5+） |
|------|------|---------|-------------------|
| 装箱 | 基本类型 → 包装类 | `Integer i = Integer.valueOf(100);` | `Integer i = 100;` |
| 拆箱 | 包装类 → 基本类型 | `int n = i.intValue();` | `int n = i;` |

**注意事项**：
- 自动装箱底层调用的是 `Integer.valueOf()`，而非 `new Integer()`
- 自动拆箱底层调用的是 `intValue()` 等方法
- 自动拆箱时如果包装类对象为 null，会抛出 NullPointerException
- 缓存范围内的自动装箱会复用缓存对象（-128 ~ 127）

---

## 📊 知识点关系图

```
第九章 Java常用类和枚举类型
│
├── 包装类（9.1）
│   ├── 基本数据类型与包装类对应关系
│   ├── Number 抽象类
│   │   ├── 继承体系（Byte、Short、Integer、Long、Float、Double）
│   │   ├── 类型转换方法（byteValue、intValue、doubleValue 等）
│   │   └── 数值截断与精度损失
│   │
│   ├── Integer 类
│   │   ├── 构造方法（已过时，推荐 valueOf()）
│   │   ├── 常量（MAX_VALUE、MIN_VALUE、SIZE、BYTES、TYPE）
│   │   ├── 字符串转换（parseInt、valueOf）
│   │   ├── 进制转换（toBinaryString、toOctalString、toHexString）
│   │   └── 比较方法（equals、compareTo、compare）
│   │
│   ├── 自动装箱与自动拆箱
│   │   ├── 基本类型 → 包装类（自动装箱）
│   │   └── 包装类 → 基本类型（自动拆箱）
│   │
│   └── 缓存机制
│       └── -128 ~ 127 范围内的值会被缓存
│
├── Math 类（9.2）
│   ├── Math 类的特点
│   │   ├── java.lang 包，无需 import
│   │   ├── final 类，不能继承
│   │   ├── 构造方法 private，不能实例化
│   │   └── 所有方法和常量都是 static
│   │
│   ├── 常量（PI、E）
│   │
│   ├── 基本运算方法（max、min、abs）
│   │
│   ├── 指数与对数运算（sqrt、pow、log）
│   │
│   ├── 三角函数（sin、cos、tan）
│   │
│   ├── 取整函数（ceil、floor、round）
│   │
│   └── 随机数（random）
│
├── Random 类（9.3）
│   ├── 构造方法（Random()、Random(long seed)）
│   ├── 常用方法（nextInt、nextDouble、nextBoolean 等）
│   └── 现代替代方案（ThreadLocalRandom）
│
├── Date 类（9.4）
│   ├── Date 类
│   │   ├── 构造方法（Date()、Date(long)）
│   │   └── 常用方法（getTime、before、after、equals）
│   │
│   ├── DateFormat 类
│   │   ├── 格式化（format）
│   │   ├── 解析（parse）
│   │   └── SimpleDateFormat（自定义格式）
│   │
│   └── Java 8+ 替代方案
│       ├── Instant（替代 Date）
│       ├── LocalDateTime（日期和时间）
│       ├── DateTimeFormatter（替代 SimpleDateFormat）
│       └── ZonedDateTime（带时区）
│
└── 枚举类型（9.5）
    ├── 传统常量定义方式（接口常量）
    │   └── 缺点：无类型安全、无法限制范围
    │
    ├── 枚举常量定义方式
    │   ├── 优点：类型安全、自带方法
    │   └── switch 语句中使用
    │
    ├── 枚举常用方法
    │   ├── name()（获取名称）
    │   ├── ordinal()（获取序号）
    │   ├── values()（获取所有枚举）
    │   └── valueOf()（根据名称获取）
    │
    └── 高级用法
        ├── 枚举带字段和方法
        └── 枚举实现接口
```

---

## 🎯 重点总结

### 重要程度表格

| 知识点 | 重要程度 | 考试频率 | 实际应用 | 优先级 |
|--------|---------|---------|---------|--------|
| 包装类与基本类型对应关系 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| 自动装箱与自动拆箱 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| Integer 类常用方法 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| parseInt() 与 valueOf() 区别 | ⭐⭐⭐⭐ | 高 | 高 | P1 |
| 包装类缓存机制 | ⭐⭐⭐⭐ | 高 | 中 | P1 |
| Math 类的特点（static 调用） | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| abs()、max()、min() | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| sqrt()、pow() | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| 取整函数（ceil、floor、round） | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| 三角函数（参数为弧度） | ⭐⭐⭐⭐ | 高 | 中 | P1 |
| random() 及随机数生成公式 | ⭐⭐⭐⭐ | 高 | 高 | P1 |
| Random 类常用方法 | ⭐⭐⭐⭐ | 中 | 高 | P1 |
| 随机数取值范围 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| Date 类与 DateFormat 类 | ⭐⭐⭐⭐ | 中 | 高 | P1 |
| 枚举的概念和语法 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| 枚举 vs 接口常量 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| 枚举常用方法 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| 枚举在 switch 中的使用 | ⭐⭐⭐⭐ | 高 | 高 | P1 |
| 装箱与拆箱的区别 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| Number 类继承体系 | ⭐⭐⭐⭐ | 中 | 高 | P1 |
| 进制转换 | ⭐⭐⭐ | 中 | 中 | P2 |

### 常见面试题

1. **Java 中为什么需要包装类？**
2. **自动装箱和自动拆箱的原理是什么？**
3. **Integer a = 100; Integer b = 100; a == b 的结果是什么？为什么？**
4. **parseInt() 和 valueOf() 的区别是什么？**
5. **Math 类能否被实例化？为什么？**
6. **Math.round() 的实现原理是什么？**
7. **Math.random() 的返回值范围是什么？**
8. **如何生成 [min, max] 范围内的随机整数？**
9. **Math.abs(Integer.MIN_VALUE) 的结果是什么？为什么？**
10. **枚举和接口定义常量有什么区别？**
11. **枚举有哪些常用方法？**
12. **枚举在 switch 语句中使用时 case 标签需要加枚举名前缀吗？**
13. **"装箱"和"拆箱"分别是什么？**
14. **SimpleDateFormat 有什么线程安全问题？如何解决？**
15. **Date 类有什么问题？Java 8 推荐用什么替代？**

### 易错点提醒

1. ❌ 混淆 parseInt() 和 valueOf() 的返回值类型
2. ❌ 忘记缓存机制，误认为 `==` 比较的是值
3. ❌ 自动拆箱时未检查 null 导致 NullPointerException
4. ❌ 使用 new Integer() 而不是 valueOf()（性能差，且已过时）
5. ❌ 忘记三角函数参数必须是弧度，直接使用角度
6. ❌ 误以为 Math 类可以 new 对象
7. ❌ 忽略 abs(Integer.MIN_VALUE) 的边界情况
8. ❌ 混淆 ceil()、floor()、round() 的取整规则
9. ❌ 忘记 Math.random() 不包含 1.0
10. ❌ 随机数范围计算错误：nextInt(100) 取不到 100
11. ❌ 枚举 switch 的 case 标签加了枚举类名前缀
12. ❌ 误以为枚举可以 new 对象（枚举构造函数是 private 的）
13. ❌ 忘记 ordinal() 是从 0 开始的
14. ❌ 混淆装箱和拆箱的方向
15. ❌ SimpleDateFormat 在多线程中共享使用（线程不安全）

---

## 📖 学习建议

### 学习顺序

1. **先学包装类** → 理解基本数据类型与包装类的对应关系
2. **学习 Number 类** → 理解数值型包装类的继承体系
3. **掌握 Integer 类** → 常量、方法、进制转换
4. **理解自动装箱/拆箱** → 编译器如何处理，缓存机制
5. **学习 Math 类** → 常量、基本运算、取整函数
6. **学习 Random 类** → 随机数生成及范围计算
7. **学习 Date 类** → 日期时间处理及格式化
8. **学习枚举类型** → 枚举语法、常用方法、与接口常量对比

### 实践建议

1. ✅ 多写代码，尝试不同的包装类操作
2. ✅ 观察缓存机制对 `==` 比较的影响
3. ✅ 尝试不合法的字符串转换，观察 NumberFormatException
4. ✅ 使用 Math 类完成实际数学计算（圆面积、距离等）
5. ✅ 测试不同取整函数的结果差异
6. ✅ 练习生成不同范围的随机数
7. ✅ 使用 Date 和 SimpleDateFormat 格式化日期
8. ✅ 定义不同的枚举类型，使用 values() 遍历
9. ✅ 对比接口常量和枚举常量的使用体验

### 调试技巧

1. 使用 `num.getClass().getSimpleName()` 查看 Number 对象的实际类型
2. 使用 `==` 和 `equals()` 对比，理解缓存机制
3. 使用 `e.printStackTrace()` 查看 NumberFormatException 的完整堆栈信息
4. 使用 `Math.toRadians()` 和 `Math.toDegrees()` 验证角度与弧度转换
5. 对于复杂公式，分步计算并验证每一步结果
6. 使用 `name()` 和 `ordinal()` 查看枚举的基本信息

---

## 📚 扩展阅读

### 相关知识点

- **其他数值包装类**（Byte、Short、Long、Float、Double）
- **Character 和 Boolean 包装类**
- **BigDecimal 和 BigInteger**（高精度计算）
- **泛型与包装类**（如 `List<Integer>`）
- **StrictMath 类**（保证跨平台结果一致性）
- **java.util.concurrent.ThreadLocalRandom**（多线程随机数）
- **java.security.SecureRandom**（加密安全随机数）
- **java.time 包**（Java 8+ 日期时间 API）
- **EnumSet 和 EnumMap**（专门用于枚举的集合类）
- **RandomGenerator 接口**（JDK 17+ 统一随机数生成器接口）

### 推荐资源

- 《Java 核心技术》第 3 章：Java 的基本程序设计结构
- 《Java 核心技术》第 5 章：面向对象编程
- 《Effective Java》第 6 章：枚举和注解
- Oracle 官方文档：Number Classes、Math Class、Enum Types

---

## 📁 代码清单

所有示例代码位置：
```
d:\project\java_project\src\My_Java_Lessons.Section9\
```

知识点总结文档：
```
No9_1/README_9.1_包装类概述.md ✅
No9_2/README_9.2_Math类.md ✅
No9_5/README_9.5_枚举类型.md ✅
```

运行示例：
```bash
# 编译所有文件
javac -d out/production/java_project src/My_Java_Lessons.Section9/No9_1/*.java
javac -d out/production/java_project src/My_Java_Lessons.Section9/No9_2/*.java
javac -d out/production/java_project src/My_Java_Lessons.Section9/SectionNight03.java
javac -d out/production/java_project src/My_Java_Lessons.Section9/SectionNight04.java
javac -d out/production/java_project src/My_Java_Lessons.Section9/No9_5/*.java

# 运行 9.1 包装类示例
java -cp out/production/java_project My_Java_Lessons.Section9.No9_1.SectionNight01
java -cp out/production/java_project My_Java_Lessons.Section9.No9_1.StctionNight01_Number
java -cp out/production/java_project My_Java_Lessons.Section9.No9_1.Integer_ConstantDemo
java -cp out/production/java_project My_Java_Lessons.Section9.No9_1.Integer_FunctionDemo

# 运行 9.2 Math 类示例
java -cp out/production/java_project My_Java_Lessons.Section9.No9_2.SectionNight02
java -cp out/production/java_project My_Java_Lessons.Section9.No9_2.SectionNight02_Math
java -cp out/production/java_project My_Java_Lessons.Section9.No9_2.SectionNight02_Calculate

# 运行 9.3 Random 类示例
java -cp out/production/java_project My_Java_Lessons.Section9.SectionNight03

# 运行 9.4 Date 类示例
java -cp out/production/java_project My_Java_Lessons.Section9.SectionNight04

# 运行 9.5 枚举类型示例
java -cp out/production/java_project My_Java_Lessons.Section9.No9_5.ConstantsTest
```

---

**📝 最后更新**：2026-05-25  
**✏️ 作者**：教学示例  
**📚 适用**：Java 初学者，第九章 Java 常用类和枚举类型完整总结  
**🎓 目标**：掌握包装类、Math 类、Random 类、Date 类和枚举类型，编写实用的 Java 程序
