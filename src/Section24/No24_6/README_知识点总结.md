# Section 24.6 知识点总结 - Lambda与Stream API

## 📚 目录结构

```
No24_6/
└── StreamDemo.java    # Stream API综合演示
```

---

## 一、Stream简介

### 1.1 什么是Stream

Stream 不是数据结构，而是**数据的"流水线"视图**。它不存储数据，而是按需处理。

```
数据源  →  中间操作（惰性）  →  终端操作（求值）
list    →  .filter().map()  →  .toList()
```

### 1.2 核心特点

| 特点 | 说明 |
|------|------|
| 不存储数据 | 只是数据的视图 |
| 函数式风格 | 声明式，描述"做什么" |
| 惰性求值 | 中间操作不立即执行 |
| 链式调用 | 形成处理流水线 |
| 一次性 | 终端操作后Stream关闭 |

---

## 二、中间操作（Intermediate Operations）

中间操作返回新的Stream，**惰性求值**，可链式调用。

### 2.1 操作速查表

| 操作 | 方法签名 | 说明 | 示例 |
|------|---------|------|------|
| **filter** | `Stream<T> filter(Predicate<T>)` | 保留满足条件的元素 | `.filter(p -> p.getAge() >= 18)` |
| **map** | `Stream<R> map(Function<T,R>)` | 元素类型转换 | `.map(Person::getName)` |
| **flatMap** | `Stream<R> flatMap(Function<T,Stream<R>>)` | 扁平化映射 | `.flatMap(List::stream)` |
| **sorted** | `Stream<T> sorted(Comparator<T>)` | 排序 | `.sorted(Comparator.comparing(Person::getAge))` |
| **distinct** | `Stream<T> distinct()` | 去重 | `.distinct()` |
| **limit** | `Stream<T> limit(long n)` | 取前n个 | `.limit(3)` |
| **skip** | `Stream<T> skip(long n)` | 跳过前n个 | `.skip(3)` |
| **peek** | `Stream<T> peek(Consumer<T>)` | 调试用 | `.peek(System.out::println)` |

### 2.2 常用组合

```java
// 链式调用示例
list.stream()
    .filter(p -> p.getAge() >= 18)      // 过滤
    .sorted(Comparator.comparing(Person::getName))  // 排序
    .map(Person::getName)               // 映射
    .distinct()                         // 去重
    .limit(5)                           // 限制
    .toList();                          // 收集
```

### 2.3 map vs flatMap

| 操作 | 输入 | 输出 | 用途 |
|------|------|------|------|
| `map` | T | R | 一对一的转换 |
| `flatMap` | T | Stream\<R\> | 一对多的展平 |

```java
// map: 每个Person → 一个姓名
people.stream().map(Person::getName)

// flatMap: 每个嵌套List → 展开为单个元素
nested.stream().flatMap(List::stream)
```

---

## 三、终端操作（Terminal Operations）

终端操作触发Stream计算，**只能调用一次**。

### 3.1 操作速查表

| 操作 | 返回类型 | 说明 |
|------|---------|------|
| **forEach** | void | 遍历每个元素 |
| **collect** | R | 收集到集合 |
| **toList()** | List\<T\> | JDK 16+ 收集为不可变List |
| **reduce** | Optional\<T\> | 归约聚合 |
| **count** | long | 计数 |
| **anyMatch** | boolean | 任一匹配 |
| **allMatch** | boolean | 全部匹配 |
| **noneMatch** | boolean | 无一匹配 |
| **findFirst** | Optional\<T\> | 查找第一个 |
| **findAny** | Optional\<T\> | 查找任意一个 |
| **min/max** | Optional\<T\> | 最小/最大值 |

### 3.2 collect 常用收集器

| 收集器 | 用途 | 示例 |
|--------|------|------|
| `Collectors.toList()` | 收集为List | `.collect(Collectors.toList())` |
| `Collectors.toSet()` | 收集为Set | `.collect(Collectors.toSet())` |
| `Collectors.toMap()` | 收集为Map | `.collect(Collectors.toMap(k,v))` |
| `Collectors.groupingBy()` | 分组 | `.collect(Collectors.groupingBy(Person::getCity))` |
| `Collectors.partitioningBy()` | 二分区 | `.collect(Collectors.partitioningBy(p -> p.getAge()>=18))` |
| `Collectors.joining()` | 字符串拼接 | `.collect(Collectors.joining(", "))` |
| `Collectors.averagingInt()` | 平均值 | `.collect(Collectors.averagingInt(Person::getAge))` |

### 3.3 reduce 归约

```java
// 求和
int sum = stream.reduce(0, (a, b) -> a + b);
// 求最大值
int max = stream.reduce(Integer.MIN_VALUE, Integer::max);
```

---

## 四、命令式 vs Stream 对比

同一需求两种写法：

```java
// 需求：找年龄>=18的人名，按长度排序，逗号拼接

// 命令式（传统）
List<String> temp = new ArrayList<>();
for (Person p : people) {
    if (p.getAge() >= 18) temp.add(p.getName());
}
temp.sort((a,b) -> Integer.compare(a.length(), b.length()));
StringBuilder sb = new StringBuilder();
for (int i=0; i<temp.size(); i++) {
    if (i>0) sb.append(", ");
    sb.append(temp.get(i));
}

// Stream（声明式，1行）
String result = people.stream()
    .filter(p -> p.getAge() >= 18)
    .map(Person::getName)
    .sorted(Comparator.comparing(String::length))
    .collect(Collectors.joining(", "));
```

---

## 五、重点总结

| 知识点 | 重要程度 | 说明 |
|--------|---------|------|
| filter + map + collect | ⭐⭐⭐⭐⭐ | 最常用三件套 |
| 中间操作 vs 终端操作 | ⭐⭐⭐⭐⭐ | 核心概念 |
| sorted + Comparator | ⭐⭐⭐⭐ | 排序 |
| collect groupBy | ⭐⭐⭐⭐ | 分组统计 |
| reduce | ⭐⭐⭐ | 归约聚合 |
| flatMap | ⭐⭐⭐ | 扁平化 |

### 易错点

1. ❌ 对同一个Stream多次调用终端操作（Stream只能用一次）
2. ❌ 混淆中间操作和终端操作的执行时机
3. ❌ forEach中修改外部集合（副作用）
4. ❌ 在并行流中使用非线程安全的集合

---

**📝 最后更新**：2026-05-31  
**✏️ 作者**：教学示例  
**📚 适用**：Java 初学者，第 24 章第 6 节学习总结
