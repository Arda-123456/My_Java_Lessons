# Section 24.2 知识点总结 - 函数式接口

## 📚 目录结构

```
No24_2/
└── FunctionalInterfaceDemo.java    # 函数式接口综合演示
```

---

## 一、函数式接口的定义

### 1.1 SAM（Single Abstract Method）原则

**函数式接口** = 只包含**一个抽象方法**的接口。

```java
@FunctionalInterface
interface MathOperation {
    int operate(int a, int b);          // ✅ 唯一的抽象方法

    default String describe() { ... }    // ✅ default方法 — 不计入
    static MathOperation identity() { }  // ✅ static方法 — 不计入
    String toString();                    // ✅ Object类方法 — 不计入
}
```

### 1.2 @FunctionalInterface 注解

| 特性 | 说明 |
|------|------|
| **是否必须** | 不是必须的，但强烈推荐 |
| **作用** | 编译器校验接口是否真的只有一个抽象方法 |
| **文档作用** | 明确表达"这是一个函数式接口"的设计意图 |
| **防止误改** | 防止后续维护人员误添加第二个抽象方法 |

### 1.3 不计入抽象方法的情况

| 类型 | 示例 | 原因 |
|------|------|------|
| default 方法 | `default void log(){}` | 有默认实现，不需子类实现 |
| static 方法 | `static void helper(){}` | 属于接口本身，与实例无关 |
| Object 类 public 方法 | `toString()`、`equals()`、`hashCode()` | 所有类已隐式继承 |

---

## 二、自定义函数式接口

### 2.1 基本格式

```java
@FunctionalInterface
interface 接口名 {
    返回类型 方法名(参数列表);    // 唯一的抽象方法

    // 可选：default方法、static方法
}
```

### 2.2 自定义 vs 内置

| 对比 | 自定义函数式接口 | java.util.function 内置接口 |
|------|----------------|---------------------------|
| 语义 | ✅ 业务语义更明确 | 通用 |
| 可读性 | ✅ 方法名按业务命名 | 方法名固定(test/apply/accept) |
| 维护成本 | 需自己定义 | 零成本 |
| 复用性 | 低 | 高 |
| **推荐** | 业务含义独特时使用 | **大多数场景优先使用** |

---

## 三、java.util.function 常用内置接口

### 3.1 接口速查表

| 接口 | 方法签名 | 用途 | 常用场景 |
|------|---------|------|---------|
| **Predicate\<T\>** | `T → boolean` | 断言/条件判断 | 集合过滤、参数校验 |
| **Function\<T,R\>** | `T → R` | 类型转换/映射 | 数据转换、提取字段 |
| **Consumer\<T\>** | `T → void` | 消费数据 | 打印、存储、发送 |
| **Supplier\<T\>** | `() → T` | 供给数据 | 工厂、懒加载、默认值 |
| **UnaryOperator\<T\>** | `T → T` | 一元运算 | 数学运算、字符串处理 |
| **BinaryOperator\<T\>** | `(T,T) → T` | 二元运算 | 加减乘除、合并 |
| **BiFunction\<T,U,R\>** | `(T,U) → R` | 双参函数 | 多参数转换 |
| **BiPredicate\<T,U\>** | `(T,U) → boolean` | 双参断言 | 多条件判断 |
| **BiConsumer\<T,U\>** | `(T,U) → void` | 双参消费 | Map遍历 |

### 3.2 Predicate — 断言型

```java
Predicate<Integer> isEven = n -> n % 2 == 0;
Predicate<Integer> isPositive = n -> n > 0;

// 组合操作
isEven.and(isPositive);    // 逻辑与
isEven.or(isPositive);     // 逻辑或
isEven.negate();           // 逻辑非
```

### 3.3 Function — 函数型

```java
Function<String, Integer> strLength = String::length;
Function<Integer, Integer> multiply2 = n -> n * 2;

// 函数组合
add3.compose(multiply2);   // 先乘2再加3: (x*2)+3
multiply2.andThen(add3);   // 先乘2再加3: (x*2)+3（与上面等效）
Function.identity();        // 返回自身的函数
```

### 3.4 Consumer — 消费型

```java
Consumer<String> printer = System.out::println;
Consumer<String> logger = s -> log.info(s);

// 链式消费
printer.andThen(logger).accept("message");
```

### 3.5 Supplier — 供给型

```java
Supplier<Double> random = Math::random;
Supplier<String> defaultValue = () -> "默认值";

// 懒加载模式
String value = getOrCompute(cache, () -> expensiveOperation());
```

### 3.6 基本类型特化接口

大数据量运算时推荐使用，避免自动装箱/拆箱性能损耗：

| 接口 | 签名 | 对应泛型版本 |
|------|------|------------|
| `IntPredicate` | `int → boolean` | `Predicate<Integer>` |
| `LongPredicate` | `long → boolean` | `Predicate<Long>` |
| `DoublePredicate` | `double → boolean` | `Predicate<Double>` |
| `IntFunction<R>` | `int → R` | `Function<Integer,R>` |
| `ToIntFunction<T>` | `T → int` | `Function<T,Integer>` |
| `IntConsumer` | `int → void` | `Consumer<Integer>` |
| `IntSupplier` | `() → int` | `Supplier<Integer>` |
| `IntUnaryOperator` | `int → int` | `UnaryOperator<Integer>` |

---

## 四、重点总结

| 知识点 | 重要程度 | 说明 |
|--------|---------|------|
| 函数式接口定义 | ⭐⭐⭐⭐⭐ | SAM原则 |
| @FunctionalInterface | ⭐⭐⭐⭐ | 编译期校验 |
| Predicate | ⭐⭐⭐⭐⭐ | 条件判断+过滤 |
| Function | ⭐⭐⭐⭐⭐ | 转换+映射 |
| Consumer | ⭐⭐⭐⭐⭐ | forEach/回调 |
| Supplier | ⭐⭐⭐⭐ | 懒加载/工厂 |
| 函数组合 | ⭐⭐⭐⭐ | compose/andThen |
| 基本类型特化 | ⭐⭐⭐ | 性能优化 |

### 常见面试题

1. **什么是函数式接口？@FunctionalInterface 注解的作用？**
2. **Predicate、Function、Consumer、Supplier 的区别？**
3. **如何自定义函数式接口？什么情况下自定义？**

### 易错点

1. ❌ 忘记 default/static 方法不计入抽象方法数
2. ❌ 滥用原生类型导致频繁装箱/拆箱
3. ❌ compose 和 andThen 的调用顺序搞反

---

**📝 最后更新**：2026-05-31  
**✏️ 作者**：教学示例  
**📚 适用**：Java 初学者，第 24 章第 2 节学习总结
