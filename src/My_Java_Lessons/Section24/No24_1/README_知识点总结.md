# Section 24.1 知识点总结 - Lambda表达式概述

## 📚 目录结构

```
No24_1/
└── LambdaOverviewDemo.java    # Lambda概述综合演示
```

---

## 一、什么是Lambda表达式

### 1.1 定义

**Lambda表达式** 是一种匿名函数，它可以像数据一样被传递和使用。它是Java 8（2014年）引入的最重要特性之一。

**核心本质**：把"行为"（一段代码）作为参数传递给方法。

### 1.2 从匿名内部类到Lambda的演进

```java
// 方式1：传统类（最繁琐）
class MyRunnable implements Runnable {
    public void run() { System.out.println("Hello"); }
}
new Thread(new MyRunnable()).start();

// 方式2：匿名内部类（简化）
new Thread(new Runnable() {
    @Override
    public void run() { System.out.println("Hello"); }
}).start();

// 方式3：Lambda表达式（极简）
new Thread(() -> System.out.println("Hello")).start();
```

**演进对比**：

| 方式 | 代码行数 | 可读性 | 生成.class文件 | JDK版本 |
|------|---------|--------|---------------|---------|
| 传统类 | 5行 + 单独文件 | 差 | 1个 | 1.0 |
| 匿名内部类 | 5行 | 一般 | 1个（每次new创建对象） | 1.1 |
| Lambda | 1行 | 好 | 无（invokedynamic） | 8+ |

---

## 二、为什么需要Lambda表达式

### 2.1 匿名内部类的局限

| 问题 | 说明 |
|------|------|
| 语法臃肿 | `new Xxx() { @Override ... }` 模板代码冗长 |
| 可读性差 | 核心逻辑淹没在大量模板代码中 |
| this语义混乱 | 匿名内部类的`this`指向自身，Lambda指向外部类 |
| 性能开销 | 每次使用都创建新的匿名类对象 |
| 无法表达意图 | 代码即数据的函数式思想无法体现 |

### 2.2 "代码即数据"的思想

在函数式编程中，**函数（行为）可以像数据一样被赋值、传递、组合**：

```java
// 把行为赋值给变量
Runnable sayHello = () -> System.out.println("你好！");
Runnable sayBye = () -> System.out.println("再见！");

// 像数据一样传递
executeAction(sayHello);
executeAction(sayBye);
executeAction(() -> System.out.println("动态行为"));
```

---

## 三、Lambda与函数式编程

### 3.1 两种编程范式对比

**命令式编程（传统Java）**：
```java
List<Integer> result = new ArrayList<>();
for (Integer n : numbers) {
    if (n % 2 == 0) {
        result.add(n * n);
    }
}
```

**函数式编程（Lambda + Stream）**：
```java
List<Integer> result = numbers.stream()
        .filter(n -> n % 2 == 0)
        .map(n -> n * n)
        .toList();
```

### 3.2 函数式编程核心原则

| 原则 | 说明 | 示例 |
|------|------|------|
| **声明式** | 描述"做什么"，而非"怎么做" | `filter(n -> n > 0)` 而非 `for + if` |
| **不可变性** | 避免修改外部状态 | 使用 `.toList()` 创建新集合 |
| **无副作用** | 函数结果只依赖输入 | Lambda内不修改外部变量 |
| **高阶函数** | 函数可作参数或返回值 | `list.sort(Comparator.comparing(User::getName))` |

### 3.3 Lambda常见使用场景

| 场景 | Lambda写法 | 传统写法 |
|------|-----------|---------|
| 线程创建 | `new Thread(() -> task()).start()` | 匿名内部类 |
| 集合排序 | `list.sort((a,b) -> a.compareTo(b))` | `new Comparator(){...}` |
| 事件回调 | `btn.onClick(() -> handle())` | `new Listener(){...}` |
| 集合遍历 | `list.forEach(System.out::println)` | `for (item : list)` |
| 条件过滤 | `stream.filter(x -> x > 0)` | `for + if` |

---

## 四、Lambda底层机制（invokedynamic）

Lambda表达式不是匿名内部类的"语法糖"，底层实现完全不同：

| 特性 | 匿名内部类 | Lambda表达式 |
|------|----------|-------------|
| 编译产物 | 生成独立的 `.class` 文件 | 无新 `.class` |
| 底层指令 | `new` 指令 | `invokedynamic` 指令 |
| 对象创建 | 每次 `new` 都创建新对象 | 无状态Lambda复用单例 |
| 实现方式 | 编译时生成匿名类 | 运行时 `LambdaMetafactory` 按需生成 |

---

## 五、重点总结

### 5.1 必须掌握的知识点

| 知识点 | 重要程度 | 说明 |
|--------|---------|------|
| Lambda本质 | ⭐⭐⭐⭐⭐ | 把行为作为参数传递 |
| 匿名内部类→Lambda | ⭐⭐⭐⭐⭐ | 理解演进过程 |
| 函数式编程思想 | ⭐⭐⭐⭐ | 声明式 vs 命令式 |
| Lambda vs 匿名内部类区别 | ⭐⭐⭐⭐⭐ | this指向、底层机制 |

### 5.2 常见面试题

1. **Lambda表达式是什么？它解决了什么问题？**
2. **Lambda表达式和匿名内部类有什么区别？**
3. **什么是函数式编程？Java如何支持函数式编程？**

### 5.3 易错点提醒

1. ❌ 认为Lambda只是匿名内部类的语法糖（底层机制完全不同）
2. ❌ 在非函数式接口上使用Lambda
3. ❌ 混淆Lambda中this的指向（指向外部类，非Lambda自身）

---

**📝 最后更新**：2026-05-31  
**✏️ 作者**：教学示例  
**📚 适用**：Java 初学者，第 24 章第 1 节学习总结
