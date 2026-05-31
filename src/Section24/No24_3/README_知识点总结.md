# Section 24.3 知识点总结 - Lambda表达式的语法

## 📚 目录结构

```
No24_3/
└── LambdaSyntaxDemo.java    # Lambda语法综合演示
```

---

## 一、基本语法结构

### 1.1 语法格式

```java
(参数列表) -> { 方法体 }
```

| 组成部分 | 说明 | 示例 |
|---------|------|------|
| **参数列表** | 逗号分隔的形参，类型可选 | `(int a, int b)` 或 `(a, b)` |
| **箭头符号** | `->` | 固定语法 |
| **方法体** | 单条语句或代码块 | `{ return a + b; }` |

### 1.2 五种基本形式

| 形式 | 语法 | 示例 |
|------|------|------|
| 无参数 | `() -> { ... }` | `() -> System.out.println("Hi")` |
| 单参数（带类型） | `(Type x) -> { ... }` | `(String s) -> s.length()` |
| 单参数（无类型） | `(x) -> { ... }` | `(s) -> s.length()` |
| 多参数 | `(x, y) -> { ... }` | `(a, b) -> a + b` |
| 有返回值 | `(...) -> { return ...; }` | `(a,b) -> { return a+b; }` |

---

## 二、语法的简化形式

### 2.1 简化规则

| 简化项 | 条件 | 简化前 | 简化后 |
|--------|------|--------|--------|
| 省略参数括号 `()` | 只有一个参数且不声明类型 | `(s) -> s.length()` | `s -> s.length()` |
| 省略参数类型 | 编译器可从上下文推断 | `(String s) -> s` | `(s) -> s` |
| 省略大括号 `{}` | 方法体只有一条语句 | `n -> { return n*n; }` | `n -> n * n` |
| 省略 `return` | 省略`{}`时必须同时省略 | `n -> { return n*n; }` | `n -> n * n` |

### 2.2 简化程度对比

同一个功能（检查字符串是否为空），从繁到简：

```java
// 最完整
Predicate<String> p1 = (String s) -> {
    if (s == null || s.isEmpty()) return true;
    else return false;
};

// 去类型
Predicate<String> p2 = (s) -> { return s == null || s.isEmpty(); };

// 去括号
Predicate<String> p3 = s -> { return s == null || s.isEmpty(); };

// 最简化（推荐）
Predicate<String> p4 = s -> s == null || s.isEmpty();
```

### 2.3 简化规则速查表

| 场景 | 完整写法 | 简化写法 |
|------|---------|---------|
| 无参数 | `() -> { doSomething(); }` | `() -> doSomething()` |
| 单参数+无类型 | `(s) -> { ... }` | `s -> { ... }` |
| 多参数+无类型 | `(int a,int b) -> a+b` | `(a, b) -> a+b` |
| 单语句表达式 | `(a,b) -> { return a+b; }` | `(a,b) -> a+b` |

---

## 三、类型推断

### 3.1 目标类型（Target Type）

Lambda 的参数类型由**赋值目标**或**方法参数的类型**自动推断，无需显式声明。

```java
// 编译器根据 Predicate<String> 推断 T=String → s 为 String 类型
Predicate<String> isEmpty = s -> s.isEmpty();

// 编译器根据 sort 方法的参数类型推断为 Comparator<String> → s1,s2 为 String
list.sort((s1, s2) -> s1.compareTo(s2));
```

### 3.2 同一Lambda，不同上下文

同一个Lambda表达式可用于不同的函数式接口：

```java
// 用作 Function<String, Integer>
Function<String, Integer> f = s -> s.length();

// 用作 ToIntFunction<String>（基本类型特化）
ToIntFunction<String> tf = s -> s.length();
```

### 3.3 var 与 Lambda（JDK 11+）

JDK 11+ 支持在 Lambda 参数中使用 `var`，主要用途是添加注解：

```java
// 添加注解
Consumer<String> c = (@Nullable var s) -> System.out.println(s);

// 注意：不能直接用 var 声明 Lambda
// var lambda = s -> s.length();  // ❌ 编译错误，无法推断目标类型
```

### 3.4 类型推断的局限

| 情况 | 是否可行 | 说明 |
|------|---------|------|
| 赋值给函数式接口变量 | ✅ | 编译器可推断 |
| 作为方法参数 | ✅ | 编译器可推断 |
| 用 var 声明 Lambda | ❌ | 无法推断目标类型 |
| 方法重载有歧义时 | ⚠️ | 可能需要显式类型转换 |

---

## 四、Lambda使用模式

| 模式 | 示例 | 说明 |
|------|------|------|
| **直接传递** | `list.forEach(x -> print(x))` | 最常见 |
| **赋值给变量** | `Comparator<String> c = String::compareTo` | 便于复用 |
| **作为返回值** | `return s -> s.startsWith(prefix)` | 高阶函数 |
| **作为集合元素** | `List<Runnable> tasks = List.of(...)` | 任务队列 |

---

## 五、重点总结

| 知识点 | 重要程度 | 说明 |
|--------|---------|------|
| 基本语法 | ⭐⭐⭐⭐⭐ | (参数)->{方法体} |
| 简化规则 | ⭐⭐⭐⭐⭐ | 单参/单语句省略 |
| 类型推断 | ⭐⭐⭐⭐ | 目标类型机制 |
| var与Lambda | ⭐⭐⭐ | JDK 11+ |

### 编码规范建议

1. ✅ 单行Lambda优先省略大括号和return
2. ✅ Lambda体超过3行时考虑提取为命名方法+方法引用
3. ✅ 优先使用方法引用提升可读性
4. ❌ 不要在Lambda参数列表中写类型（让编译器推断）

### 易错点

1. ❌ 省略`{}`时仍保留`return`关键字
2. ❌ 多条语句时省略了`{}`
3. ❌ 用var直接声明Lambda表达式
4. ❌ 方法重载歧义导致编译失败

---

**📝 最后更新**：2026-05-31  
**✏️ 作者**：教学示例  
**📚 适用**：Java 初学者，第 24 章第 3 节学习总结
