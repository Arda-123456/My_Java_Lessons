# My_Java_Lessons.Section24 Lambda表达式 - 知识总结

## 📖 章节概述

本章是 Java 函数式编程的核心入门，涵盖 Lambda 表达式从语法到实战的完整知识体系。通过本章的学习，你将掌握如何用 Lambda 表达式替代匿名内部类、使用函数式接口、方法引用，以及通过 Stream API 以声明式风格处理集合数据。

> Lambda 表达式由 Java 8（2014年）引入，是 Java 迈向函数式编程的标志性特性，至 JDK 25 LTS 已成为日常开发的核心工具。

---

## 📚 章节结构

```
第二十四章 Lambda表达式
├── 24.1 Lambda表达式概述
│   ├── 24.1.1 什么是Lambda表达式
│   ├── 24.1.2 为什么需要Lambda表达式
│   └── 24.1.3 Lambda表达式与函数式编程
├── 24.2 函数式接口
│   ├── 24.2.1 函数式接口的定义（SAM原则）
│   ├── 24.2.2 自定义函数式接口
│   └── 24.2.3 java.util.function 常用内置接口
├── 24.3 Lambda表达式的语法
│   ├── 24.3.1 基本语法结构
│   ├── 24.3.2 语法的简化形式
│   └── 24.3.3 类型推断
├── 24.4 方法引用
│   ├── 24.4.1 方法引用的四种形式
│   └── 24.4.2 方法引用与Lambda的等价转换
├── 24.5 Lambda表达式中的变量作用域
│   ├── 24.5.1 捕获局部变量（effectively final）
│   ├── 24.5.2 捕获成员变量与静态变量
│   └── 24.5.3 this关键字的指向
├── 24.6 Lambda与Stream API
│   ├── 24.6.1 Stream简介
│   ├── 24.6.2 中间操作
│   ├── 24.6.3 终端操作
│   └── 24.6.4 集合的Lambda风格遍历与处理
├── 24.7 难点解答
└── 24.8 小结及补充
```

---

## 24.1 Lambda表达式概述

### 📌 核心概念

**Lambda表达式** 是一种匿名函数，它可以像数据一样被传递和使用。

**核心本质**：把"行为"（一段代码）作为参数传递给方法。

### 🔑 知识点

1. **从匿名内部类到Lambda的演进**

```java
// 传统类
class MyRunnable implements Runnable {
    public void run() { System.out.println("Hello"); }
}
new Thread(new MyRunnable()).start();

// 匿名内部类
new Thread(new Runnable() {
    @Override
    public void run() { System.out.println("Hello"); }
}).start();

// Lambda 表达式
new Thread(() -> System.out.println("Hello")).start();
```

2. **"代码即数据"的思想**

```java
// 把行为赋值给变量
Runnable sayHello = () -> System.out.println("你好！");
// 像数据一样传递
executeAction(sayHello);
executeAction(() -> System.out.println("动态行为"));
```

3. **函数式编程 vs 命令式编程**

```java
// 命令式（怎么做）
List<Integer> result = new ArrayList<>();
for (Integer n : numbers) {
    if (n % 2 == 0) { result.add(n * n); }
}

// 函数式（做什么）
List<Integer> result = numbers.stream()
        .filter(n -> n % 2 == 0)
        .map(n -> n * n)
        .toList();
```

4. **Lambda底层机制：invokedynamic**

| 特性 | 匿名内部类 | Lambda表达式 |
|------|----------|-------------|
| 编译产物 | 生成 `.class` 文件 | 无新 `.class` |
| 底层指令 | `new` | `invokedynamic` |
| 对象创建 | 每次 `new` 都创建新对象 | 无状态Lambda复用单例 |

### 📝 示例代码位置
```
No24_1/
└── LambdaOverviewDemo.java    # Lambda概述综合演示（246行）
```

---

## 24.2 函数式接口

### 📌 核心概念

**函数式接口** = 只包含**一个抽象方法**的接口（SAM — Single Abstract Method）。

### 🔑 知识点

1. **@FunctionalInterface 注解**

```java
@FunctionalInterface
interface MathOperation {
    int operate(int a, int b);          // ✅ 唯一的抽象方法
    default String describe() { ... }    // ✅ default — 不计入
    static MathOperation identity() { }  // ✅ static — 不计入
    String toString();                    // ✅ Object方法 — 不计入
}
```

2. **java.util.function 内置接口速查**

| 接口 | 方法签名 | 用途 |
|------|---------|------|
| **Predicate\<T\>** | `T → boolean` | 断言/条件判断 |
| **Function\<T,R\>** | `T → R` | 类型转换/映射 |
| **Consumer\<T\>** | `T → void` | 消费数据 |
| **Supplier\<T\>** | `() → T` | 供给数据/懒加载 |
| **UnaryOperator\<T\>** | `T → T` | 一元运算 |
| **BinaryOperator\<T\>** | `(T,T) → T` | 二元运算 |
| **BiFunction\<T,U,R\>** | `(T,U) → R` | 双参函数 |
| **BiPredicate\<T,U\>** | `(T,U) → boolean` | 双参断言 |
| **BiConsumer\<T,U\>** | `(T,U) → void` | 双参消费 |

3. **基本类型特化接口**

| 接口 | 签名 | 对应泛型版本 |
|------|------|------------|
| `IntPredicate` | `int → boolean` | `Predicate<Integer>` |
| `IntFunction<R>` | `int → R` | `Function<Integer,R>` |
| `ToIntFunction<T>` | `T → int` | `Function<T,Integer>` |
| `IntConsumer` | `int → void` | `Consumer<Integer>` |

> 💡 大数据量运算时推荐使用基本类型特化接口，避免自动装箱/拆箱性能损耗。

4. **函数组合**

```java
// Predicate 组合
predicate.and(other)     // 逻辑与
predicate.or(other)      // 逻辑或
predicate.negate()       // 逻辑非

// Function 组合
f1.compose(f2)           // 先执行 f2，再执行 f1
f1.andThen(f2)           // 先执行 f1，再执行 f2

// Consumer 链式
consumer1.andThen(consumer2)  // 依次消费
```

### 📝 示例代码位置
```
No24_2/
└── FunctionalInterfaceDemo.java    # 函数式接口综合演示（377行）
```

---

## 24.3 Lambda表达式的语法

### 📌 核心概念

Lambda表达式由三部分组成：**参数列表**、**箭头符号**、**方法体**。

### 🔑 知识点

1. **基本语法结构**

```java
(参数列表) -> { 方法体 }
```

| 形式 | 语法 | 示例 |
|------|------|------|
| 无参数 | `() -> { ... }` | `() -> System.out.println("Hi")` |
| 单参数 | `x -> { ... }` | `s -> s.length()` |
| 多参数 | `(x, y) -> { ... }` | `(a, b) -> a + b` |

2. **简化规则**

| 简化项 | 条件 | 简化前 | 简化后 |
|--------|------|--------|--------|
| 省略 `()` | 单参数+不声明类型 | `(s) -> s.length()` | `s -> s.length()` |
| 省略类型 | 编译器可推断 | `(String s) -> s` | `s -> s` |
| 省略 `{}` + `return` | 方法体只有一条语句 | `n -> { return n*n; }` | `n -> n * n` |

3. **类型推断：目标类型机制**

Lambda 的参数类型由**赋值目标**或**方法参数的函数式接口类型**自动推断：

```java
// 编译器根据 Predicate<String> 推断 s 为 String 类型
Predicate<String> isEmpty = s -> s.isEmpty();

// 编译器根据 sort 方法推断为 Comparator<String>
list.sort((s1, s2) -> s1.compareTo(s2));
```

4. **编码规范建议**

- ✅ 单行Lambda优先省略大括号和return
- ✅ Lambda体超过3行时考虑提取为命名方法 + 方法引用
- ❌ 不要在Lambda参数列表中显式写类型（让编译器推断）

### 📝 示例代码位置
```
No24_3/
└── LambdaSyntaxDemo.java    # Lambda语法综合演示（275行）
```

---

## 24.4 方法引用

### 📌 核心概念

当Lambda体只是简单调用一个已有方法时，用方法引用更简洁。语法：`类名/对象::方法名`

### 🔑 知识点

**四种形式总览**：

| 形式 | 语法 | 等价Lambda | 示例 |
|------|------|-----------|------|
| 1. 静态方法引用 | `ClassName::staticMethod` | `(args) → ClassName.method(args)` | `Math::max` |
| 2. 特定对象实例方法引用 | `instance::method` | `(args) → instance.method(args)` | `sb::append` |
| 3. 类的实例方法引用 | `ClassName::instMethod` | `(obj,args) → obj.method(args)` | `String::length` |
| 4. 构造方法引用 | `ClassName::new` | `(args) → new ClassName(args)` | `User::new` |

**形式3（类的实例方法引用）是重点和易混淆点**：

```java
// 关键规则：第一个参数成为方法调用的接收者
Function<String, Integer> f = String::length;  // s -> s.length()
//                                 ^接收者   ^实例方法

// 双参数时：第一个是接收者，第二个是方法参数
BinaryOperator<Integer> b = Integer::compareTo;  // (a,b) -> a.compareTo(b)
```

**方法引用 vs Lambda 选择原则**：

| 场景 | 推荐 |
|------|------|
| Lambda体只有一行方法调用 | **方法引用** |
| 需要额外参数处理/逻辑 | **Lambda** |
| Lambda体超过3行 | 提取命名方法 + **方法引用** |

### 📝 示例代码位置
```
No24_4/
└── MethodReferenceDemo.java    # 方法引用综合演示（311行）
```

---

## 24.5 Lambda表达式中的变量作用域

### 📌 核心概念

Lambda只能捕获 **effectively final**（有效最终）的局部变量，但可以自由读写成员变量和静态变量。

### 🔑 知识点

1. **effectively final 规则**

```java
// ✅ 正确：初始化后不再修改
String msg = "hello";
Runnable r = () -> System.out.println(msg);

// ❌ 错误：变量被修改了
int x = 0;
Runnable r = () -> System.out.println(x);  // 编译错误！
x = 1;  // x 不再是 effectively final
```

2. **变量捕获规则对比**

| 变量类型 | 能否在Lambda中修改 | 原因 |
|---------|------------------|------|
| 局部变量 | ❌ | 存于栈，被复制到Lambda字段 |
| 成员变量 | ✅ | 存于堆，Lambda持有this引用 |
| 静态变量 | ✅ | 存于方法区，全局可访问 |

3. **this关键字的指向**

| 特性 | Lambda | 匿名内部类 |
|------|--------|----------|
| **this 指向** | **外部类实例** | **匿名类自身** |
| 访问外部类成员 | 直接 `this.field` | `OuterClass.this.field` |
| getClass() | 外部类 | `$1`/`$2` 匿名类 |

```java
// Lambda
Runnable r1 = () -> System.out.println(this.getClass());  // 外部类

// 匿名内部类
Runnable r2 = new Runnable() {
    public void run() {
        System.out.println(this.getClass());  // 匿名类 $1
    }
};
```

### 📝 示例代码位置
```
No24_5/
└── VariableScopeDemo.java    # 变量作用域综合演示（284行）
```

---

## 24.6 Lambda与Stream API

### 📌 核心概念

**Stream** 不是数据结构，而是数据的"流水线"视图。操作分为**中间操作**（惰性）和**终端操作**（求值）。

### 🔑 知识点

```
数据源  →  中间操作（惰性）  →  终端操作（求值）
list    →  .filter().map()  →  .toList() / .forEach()
```

**中间操作**（返回新Stream，惰性求值）：

| 操作 | 说明 | 示例 |
|------|------|------|
| `filter` | 过滤 | `.filter(p -> p.getAge() >= 18)` |
| `map` | 映射转换 | `.map(Person::getName)` |
| `sorted` | 排序 | `.sorted(Comparator.comparing(...))` |
| `distinct` | 去重 | `.distinct()` |
| `limit` | 取前N个 | `.limit(3)` |
| `skip` | 跳过前N个 | `.skip(3)` |
| `flatMap` | 扁平映射 | `.flatMap(List::stream)` |

**终端操作**（触发计算，只能用一次）：

| 操作 | 返回类型 | 说明 |
|------|---------|------|
| `forEach` | void | 遍历 |
| `collect` | R | 收集到集合 |
| `toList()` | List\<T\> | JDK 16+ 不可变List |
| `reduce` | Optional\<T\> | 归约聚合 |
| `count` | long | 计数 |
| `anyMatch/allMatch/noneMatch` | boolean | 条件判断 |
| `findFirst/findAny` | Optional\<T\> | 查找 |
| `min/max` | Optional\<T\> | 极值 |

**collect 收集器**：

```java
// 分组
.collect(Collectors.groupingBy(Person::getCity))

// 二分区
.collect(Collectors.partitioningBy(p -> p.getAge() >= 18))

// 字符串拼接
.collect(Collectors.joining(", "))

// 收集为 Map
.collect(Collectors.toMap(Person::getName, Person::getAge))
```

**实战示例**：

```java
// 找出北京成年人，按年龄降序，取前2名
List<Person> top2 = people.stream()
    .filter(p -> "北京".equals(p.getCity()))
    .filter(p -> p.getAge() >= 18)
    .sorted(Comparator.comparingInt(Person::getAge).reversed())
    .limit(2)
    .toList();
```

### 📝 示例代码位置
```
No24_6/
└── StreamDemo.java    # Stream API 综合演示（554行）
```

---

## 24.7 难点解答

### 24.7.1 Lambda表达式与匿名内部类的区别

表面上Lambda是匿名内部类的简写，但二者底层机制不同：
- 匿名内部类编译后会生成独立的 `.class` 文件（如 `Outer$1.class`），每次 `new` 都会创建新对象；
- Lambda 在底层使用 `invokedynamic` 指令配合 `LambdaMetafactory` 按需生成实现，无新增 `.class` 文件，且对无状态 Lambda 会复用同一个实例；
- 二者 `this` 含义不同：匿名内部类的 `this` 指向匿名类实例本身，Lambda 的 `this` 指向定义它的外部类实例。因此在 Lambda 中可以直接访问外部类的成员，而匿名内部类需要用 `OuterClass.this`。

### 24.7.2 effectively final 是什么意思

Lambda（以及匿名内部类）只能捕获"有效最终"（effectively final）的局部变量 —— 即变量虽未显式声明 `final`，但在初始化后不再被修改。原因在于 Lambda 被调用的时机可能晚于其所在方法的栈帧销毁，捕获的变量实际上是被**复制**进 Lambda 对象的字段。如果允许修改，外部修改与 Lambda 内部读到的就会不一致，因此 Java 在编译期就直接禁止。

常见错误及解决方案：

| 错误场景 | 解决方案 |
|---------|---------|
| Lambda 内修改变量 `x++` | 改用成员变量或 `AtomicInteger` |
| Lambda 外修改变量后捕获 | 确保变量只赋值一次 |
| 循环中捕获循环变量 `i` | `final int temp = i;` |

### 24.7.3 函数式接口与SAM类型

"函数式接口"指仅含一个抽象方法的接口（Single Abstract Method）。它可以同时声明若干 `default` 方法、`static` 方法、以及继承自 `Object` 的 `public` 方法（如 `equals`、`toString`），这些都不计入"抽象方法"数量。`@FunctionalInterface` 不是必须，但加上后编译器会校验，避免后续误改导致接口不再函数式。

### 24.7.4 什么时候用Lambda，什么时候用方法引用？

当 Lambda 体只是简单调用某个已有方法时优先使用方法引用，如 `list.forEach(System.out::println)` 比 `list.forEach(x -> System.out.println(x))` 更简洁、可读性更好。但若 Lambda 体需要做额外逻辑、参数顺序需要调整、或要捕获额外上下文时，仍应使用 Lambda 表达式。

### 24.7.5 Lambda会带来性能问题吗？

首次调用 Lambda 时 JVM 会触发 `invokedynamic` 的链接过程，这一次有少量开销；之后调用与普通方法基本相当。无状态 Lambda（不捕获外部变量）会被缓存复用，几乎无额外对象分配开销；有状态 Lambda 每次都会创建新对象，热点路径中需注意。总体来说，Lambda 的性能在绝大多数业务场景下完全可接受，不必为微优化而回退到匿名内部类。

---

## 24.8 小结及补充

### 补充知识

1. **Lambda的历史地位**：Lambda表达式由 Java 8（2014年）引入，是 Java 迈向函数式编程的标志性特性，至 JDK 25 LTS 已成为日常开发的核心工具。

2. **Lambda的本质**：把"行为"作为参数传递。它配合 Stream、Optional、CompletableFuture 等 API，可极大简化集合处理、异步编程的代码。

3. **函数式接口的常用扩展**：
   - `BiFunction<T,U,R>`、`BiPredicate<T,U>`、`BiConsumer<T,U>`：双参版本
   - `IntFunction`、`LongFunction`、`DoubleFunction`：避免基本类型的装箱拆箱
   - 推荐：处理基本类型的大数据量运算时，优先使用基本类型特化接口

4. **Lambda的常见使用场景**：
   - 集合遍历与转换：`list.stream().map(...).filter(...).toList()`
   - 事件回调：`button.addActionListener(e -> handle())`
   - 比较器：`list.sort(Comparator.comparing(User::getAge))`
   - 资源处理：`Optional.ofNullable(x).ifPresent(...)`
   - 多线程任务：`new Thread(() -> task()).start()`、`Thread.startVirtualThread(() -> task())`

5. **与现代Java特性的协同（JDK 25 LTS可用）**：
   - **Records**：Records 天然不可变，配合 Stream/Lambda 做数据流转更简洁
   - **Switch 表达式**：复杂判断逻辑可用 Switch 表达式替代多重三元/if-else
   - **var 关键字**：局部变量类型推断让 Lambda 链式调用更紧凑
   - **虚拟线程**：`Thread.startVirtualThread(() -> task())` 轻量级并发
   - **Stream.toList()**（JDK 16+）：比 `.collect(Collectors.toList())` 更简洁，返回不可变列表

6. **编码规范建议**：
   - 单行 Lambda 优先省略大括号和 `return`
   - Lambda 体超过3行时考虑提取为命名方法 + 方法引用
   - 避免在 Lambda 里做副作用过强的操作（违反函数式风格、难以调试）
   - 优先使用方法引用提升可读性

7. **学习路径建议**：先掌握函数式接口与基本 Lambda 语法 → 熟练四种方法引用 → 学习 Stream API 的常用算子 → 在实际项目里替换旧式循环和匿名内部类。

---

## 📊 知识点关系图

```
第二十四章 Lambda表达式
│
├── 函数式接口（24.2）
│   ├── SAM 原则
│   ├── @FunctionalInterface
│   ├── 内置接口（Predicate/Function/Consumer/Supplier）
│   └── 基本类型特化接口
│
├── Lambda 语法（24.3）
│   ├── 基本结构：(参数) -> { 方法体 }
│   ├── 简化形式（省略括号/类型/return）
│   ├── 类型推断（目标类型机制）
│   └── 编码规范
│
├── 方法引用（24.4）
│   ├── 静态方法引用    Class::staticMethod
│   ├── 对象实例方法引用    obj::method
│   ├── 类实例方法引用    Class::instMethod（重点）
│   └── 构造方法引用    Class::new
│
├── 变量作用域（24.5）
│   ├── effectively final（局部变量）
│   ├── 成员变量/静态变量（自由读写）
│   └── this 指向（Lambda→外部类，匿名类→自身）
│
└── Stream API（24.6）
    ├── 中间操作（惰性）：filter/map/sorted/distinct/limit/skip
    ├── 终端操作（求值）：forEach/collect/reduce/count
    └── 收集器：groupingBy/partitioningBy/joining
```

---

## 🎯 重点总结

### 重要程度表格

| 知识点 | 重要程度 | 考试频率 | 实际应用 | 优先级 |
|--------|---------|---------|---------|--------|
| Lambda 表达式语法 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| 函数式接口 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| Predicate/Function/Consumer/Supplier | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| 方法引用（四种形式） | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| effectively final | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| Stream API（filter/map/collect） | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| Lambda vs 匿名内部类 | ⭐⭐⭐⭐ | 中 | 高 | P1 |
| 类型推断 | ⭐⭐⭐⭐ | 中 | 高 | P1 |
| this 指向区别 | ⭐⭐⭐⭐ | 中 | 中 | P1 |
| Stream 归约（reduce） | ⭐⭐⭐ | 低 | 中 | P2 |
| 基本类型特化接口 | ⭐⭐⭐ | 低 | 中 | P2 |

### 常见面试题

1. **Lambda表达式是什么？它解决了什么问题？**
2. **Lambda表达式和匿名内部类有什么区别？**
3. **什么是函数式接口？@FunctionalInterface 注解的作用？**
4. **Predicate、Function、Consumer、Supplier 的区别？**
5. **Java中有哪几种方法引用？**
6. **什么是 effectively final？为什么 Lambda 只能捕获 effectively final 的局部变量？**
7. **Lambda 中的 this 指向谁？和匿名内部类有何不同？**
8. **Stream 的中间操作和终端操作有什么区别？**
9. **map 和 flatMap 的区别？**
10. **collect 和 reduce 的区别？**

### 易错点提醒

1. ❌ 认为 Lambda 只是匿名内部类的语法糖（底层机制完全不同）
2. ❌ 在非函数式接口上使用 Lambda
3. ❌ 在 Lambda 中修改局部变量（违反 effectively final）
4. ❌ 循环中直接捕获循环变量
5. ❌ 混淆类的实例方法引用和静态方法引用
6. ❌ 省略 `{}` 时仍保留 `return` 关键字
7. ❌ 对同一个 Stream 多次调用终端操作
8. ❌ 混淆中间操作和终端操作的执行时机
9. ❌ forEach 中修改外部集合（副作用）
10. ❌ 认为 Lambda 的 this 指向自身（实际指向外部类）

---

## 📖 学习建议

### 学习顺序

1. **先学 Lambda 概述** → 理解"为什么需要Lambda"
2. **再学函数式接口** → 理解 Lambda 的类型基础
3. **学习 Lambda 语法** → 掌握各种写法
4. **学习方法引用** → 让代码更简洁
5. **学习变量作用域** → 掌握变量捕获规则
6. **最后学 Stream API** → 实战应用

### 实践建议

1. ✅ 以实际项目中的匿名内部类为素材，用 Lambda 替代
2. ✅ 多使用 Stream 替代传统 for 循环处理集合
3. ✅ 优先使用方法引用提升代码可读性
4. ✅ 遇到 Lambda 编译错误时，先检查是否是 effectively final 问题
5. ✅ 注意 Stream 只能用一次，避免重复消费

### 调试技巧

1. 使用 `peek()` 在 Stream 流水线中观察数据流转
2. 先写完整 Lambda，编译通过后再逐步简化
3. Lambda 编译错误时，尝试显式声明参数类型定位问题
4. 复杂的 Lambda 逻辑先用普通方法实现，再转为方法引用

---

## 📚 扩展阅读

### 相关知识点

- 匿名内部类（Lambda 的前身）
- Optional API（与 Lambda 配合使用）
- CompletableFuture（异步编程 + Lambda）
- Records（JDK 16+，与 Stream/Lambda 天然配合）
- Switch 表达式（JDK 14+，函数式风格的条件判断）
- 虚拟线程（JDK 21+，Lambda 创建轻量级线程）

### 推荐资源

- 《Java 核心技术》第 6 章：接口、Lambda 与内部类
- 《Effective Java》第 7 章：Lambda 和 Stream
- Oracle 官方文档：The Java Tutorials — Lambda Expressions
- 《Java 8 实战》（Manning）

---

## 📁 代码清单

所有示例代码位置：
```
d:\project\java_project\src\My_Java_Lessons.Section24\
```

| 子目录 | 代码文件 | 说明 | 行数 |
|--------|---------|------|------|
| No24_1/ | `LambdaOverviewDemo.java` | Lambda概述（演进、函数式编程、使用场景） | 246 |
| No24_2/ | `FunctionalInterfaceDemo.java` | 函数式接口（自定义+内置+特化接口） | 377 |
| No24_3/ | `LambdaSyntaxDemo.java` | Lambda语法（基本语法+简化+类型推断） | 275 |
| No24_4/ | `MethodReferenceDemo.java` | 方法引用（四种形式+等价转换） | 311 |
| No24_5/ | `VariableScopeDemo.java` | 变量作用域（effectively final+this指向） | 284 |
| No24_6/ | `StreamDemo.java` | Stream API（中间操作+终端操作+实战） | 554 |

知识点总结文档：
```
No24_1/README_知识点总结.md ✅
No24_2/README_知识点总结.md ✅
No24_3/README_知识点总结.md ✅
No24_4/README_知识点总结.md ✅
No24_5/README_知识点总结.md ✅
No24_6/README_知识点总结.md ✅
```

---

**📝 最后更新**：2026-05-31  
**✏️ 作者**：教学示例  
**📚 适用**：Java 初学者，第二十四章完整总结  
**🎓 目标**：掌握 Lambda 表达式，迈入 Java 函数式编程世界
