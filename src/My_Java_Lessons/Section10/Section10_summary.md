# My_Java_Lessons.Section10 泛型与集合类 - 知识总结

## 📖 章节概述

本章主要介绍 Java 中的泛型与集合类，包括泛型的概念与用法、集合类概述、List 集合、Set 集合和 Map 集合。通过本章的学习，你将掌握如何使用泛型实现类型安全，理解集合框架的继承体系，以及熟练使用 List、Set、Map 三大集合进行数据的存储和操作。

---

## ⚠️ 泛型与集合编程重要规范

> **在开始学习泛型与集合之前，必须先了解以下核心规范。** 违反这些规范是初学者最常见的错误来源。

### 1. 遍历时修改集合：ConcurrentModificationException

在使用 Iterator 或增强 for 循环遍历集合时，直接调用集合的 `add()`/`remove()` 方法会抛出 `ConcurrentModificationException`。

**规范要求**：

```java
List<String> list = new ArrayList<>(Arrays.asList("A", "B", "C"));

// ❌ 错误做法：增强 for 循环中直接删除
for (String s : list) {
    if (s.equals("B")) {
        list.remove(s);    // 抛出 ConcurrentModificationException！
    }
}

// ✅ 正确做法：使用 Iterator 的 remove() 方法
Iterator<String> it = list.iterator();
while (it.hasNext()) {
    if (it.next().equals("B")) {
        it.remove();       // Iterator 的 remove() 是安全的
    }
}

// ✅ 最佳做法：使用 removeIf()（Java 8+）
list.removeIf(s -> s.equals("B"));
```

### 2. hashCode() 与 equals() 必须同时重写

当自定义类需要存入 HashSet 或作为 HashMap 的键时，**必须同时重写** `hashCode()` 和 `equals()`。

```java
public class Student {
    private String name;
    private int age;

    // ✅ 必须同时重写 equals() 和 hashCode()
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student s)) return false;
        return age == s.age && Objects.equals(name, s.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }
}
```

| 只重写其中一个 | 后果 |
|-------------------|------|
| 只重写 equals() | 两个相等对象可能存储在不同的哈希桶中，HashSet 无法正确去重 |
| 只重写 hashCode() | 两个哈希值相同的对象可能被判断为不相等 |

> **规则**：`equals()` 返回 true 的两个对象，`hashCode()` 必须返回相同的值。

### 3. 泛型擦除

Java 泛型是**编译期检查**，运行时会被擦除为原始类型（Raw Type），这意味着泛型信息在运行时不存在。

```java
List<String> strList = new ArrayList<>();
List<Integer> intList = new ArrayList<>();

// 运行时类型相同！
System.out.println(strList.getClass() == intList.getClass());  // true

// ❌ 错误理解：以为运行时能获取泛型类型
// if (obj instanceof List<String>) { ... }   // 编译错误！不能检查泛型类型
```

### 4. 其他重要规范

| 规范 | 说明 | 违反后果 |
|------|------|----------|
| 始终使用泛型 | `List<String>` 而非 `List` | 类型不安全，运行时 ClassCastException |
| ArrayList vs LinkedList | 随机访问用 ArrayList，频繁插入删除用 LinkedList | 性能差 |
| HashMap 的 key 不可变 | 最好用 String/Integer 等不可变类做 key | 找不到已存入的值 |
| Arrays.asList() 返回固定大小列表 | 不能调用 add()/remove() | UnsupportedOperationException |
| TreeMap 不允许 null 键 | HashMap 允许一个 null 键，TreeMap 不允许 | NullPointerException |

---

## 📚 章节结构

```
第十章 泛型与集合类
├── 10.1 泛型
│   ├── 10.1.1 定义泛型类
│   └── 10.1.2 泛型的用法
│       ├── 定义泛型类时声明多个类型
│       ├── 定义泛型类时声明数组类型
│       └── 集合类声明元素的类型
├── 10.2 集合类概述
├── 10.3 List 集合
│   ├── 10.3.1 List 接口
│   ├── 10.3.2 List 接口的实现类
│   └── 10.3.3 Iterator 迭代器
├── 10.4 Set 集合
│   ├── 10.4.1 Set 接口
│   └── 10.4.2 Set 接口的实现类
├── 10.5 Map 集合
│   ├── 10.5.1 Map 接口
│   └── 10.5.2 Map 接口的实现类
└── 10.6 难点解答
    ├── 10.6.1 集合的使用场景
    └── 10.6.2 集合的元素数量是变化的
```

---

## 10.1 泛型

### 📌 核心概念

**教材原话**：
> Java 中的参数化类型被称作泛型。以集合为例，集合可以使用泛型限制被添加元素的数据类型，如果将不符合指定数据类型的元素添加到集合内，编译器就会报错。

**教材原话**：
> 除了集合，泛型还允许在定义类、接口和方法时声明类型形参，通过类型形参在创建对象、调用方法时指定参数的数据类型。

### 🔑 知识点

1. **泛型的作用**

| 作用 | 说明 |
|------|------|
| 类型安全 | 编译时检查类型，避免运行时 ClassCastException |
| 消除强制类型转换 | 不需要手动进行类型转换 |
| 代码复用 | 一套代码可以处理多种数据类型 |

**泛型示例**：
```java
// 不使用泛型（类型不安全）
Set set = new HashSet();
set.add("Hello");
set.add(123);  // 编译通过，但可能导致运行时错误
String s = (String) set.iterator().next();  // 可能抛出 ClassCastException

// 使用泛型（类型安全）
Set<String> set = new HashSet<>();
set.add("Hello");
set.add(123);  // 编译错误！123 不是 String 类型
```

2. **定义泛型类**

**基本语法**：
```java
public class class_name<T1, T2, ...> { }
```

**说明**：
- `class_name` 是类的名称
- `T1, T2, ...` 是类型形参列表，代表被传入参数的数据类型
- 类型形参通常使用单个大写字母表示

**常见类型形参命名约定**：

| 字母 | 含义 | 常见场景 |
|------|------|----------|
| T | Type | 任意类型 |
| E | Element | 集合元素类型 |
| K | Key | 键值对的键 |
| V | Value | 键值对的值 |
| N | Number | 数值类型 |
| R | Result | 返回值类型 |

3. **泛型的用法**

**教材原话**：
> 在开发过程中，如果需要动态地指定参数类型，那么就需要使用泛型。泛型有多种用法。

**声明单个类型形参**：
```java
public class Book_Exam01<T> {
    private T bookInfo;

    public Book_Exam01(T bookInfo) {
        this.bookInfo = bookInfo;
    }

    public T getBookInfo() {
        return bookInfo;
    }
}

Book_Exam01<String> bookName = new Book_Exam01<String>("Java基础知识");
Book_Exam01<Double> bookPrice = new Book_Exam01<Double>(108.00);
```

**声明多个类型形参**：
```java
public class Book_Exam02<T1, T2, T3> {
    private T1 t1;
    private T2 t2;
    private T3 t3;

    public Book_Exam02(T1 t1, T2 t2, T3 t3) {
        this.t1 = t1;
        this.t2 = t2;
        this.t3 = t3;
    }
}

Book_Exam02<String, Integer, Double> book =
    new Book_Exam02<String, Integer, Double>("Java基础知识", 20260101, 108.00);
```

**声明数组类型**：
```java
public class Book_Exam03<T> {
    private T[] bookInfo;

    public Book_Exam03(T[] bookInfo) {
        this.bookInfo = bookInfo;
    }
}

String[] info = {"Java基础知识", "Arda", "108.00"};
Book_Exam03<String> book = new Book_Exam03<String>(info);
```

**声明集合类型**：
```java
public class BookManager<T> {
    private List<T> books = new ArrayList<>();

    public void addBook(T book) { books.add(book); }
    public List<T> getBooks() { return books; }
}
```

**定义泛型方法**：
```java
public <T> T method_name(T t) {
    return t;
}
```

**定义泛型接口**：
```java
public interface interface_name<T> {
    T process(T data);
}
```

### 📝 示例代码位置
```
No10_1/
├── SectionTen01.java     # 泛型类概述
├── Book_Exam01.java      # 泛型类示例（单类型参数）
├── Book_Exam02.java      # 泛型类示例（多类型参数）
├── Book_Exam03.java      # 泛型类示例（泛型数组）
└── Ranking.java          # 综合示例
```

---

## 10.2 集合类概述

### 📌 核心概念

**教材原话**：
> java.util 包中的集合类就像是一个装有多个对象的容器，提到容器就不难想到数组，数组与集合的不同之处在于：数组的长度是固定的，而集合的长度是可变的。数组既可以存放基本数据类型，也可以存放对象。而集合类只能存放对象。

### 🔑 知识点

1. **数组与集合的区别**

| 特性 | 数组 | 集合 |
|------|------|------|
| 长度 | 固定 | 可变 |
| 存储内容 | 基本数据类型 + 对象 | 仅对象 |
| 类型安全 | 无泛型约束 | 支持泛型约束 |

2. **集合类的继承关系**

```
Collection 接口
├── List 接口
│   ├── ArrayList
│   ├── LinkedList
│   └── Vector（遗留类）
└── Set 接口
    ├── HashSet
    ├── LinkedHashSet
    └── TreeSet

Map 接口（独立根接口，不继承 Collection）
├── HashMap
├── LinkedHashMap
└── TreeMap
```

3. **Collection 接口常用方法**

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| add(E e) | boolean | 将指定的元素添加到此集合的末尾 |
| remove(Object o) | boolean | 从此集合中移除指定元素 |
| contains(Object o) | boolean | 如果此集合包含指定的元素，则返回 true |
| size() | int | 返回此集合中的元素数量 |
| isEmpty() | boolean | 如果此集合不包含任何元素，则返回 true |
| clear() | void | 从此集合中移除所有元素 |
| iterator() | Iterator<E> | 返回在此集合中的元素上进行迭代的迭代器 |
| toArray() | Object[] | 返回包含此集合中所有元素的数组 |

4. **三大集合对比**

| 集合类型 | 特点 | 存储方式 | 继承关系 |
|---------|------|---------|---------|
| List | 有序、可重复 | 单个元素 | 继承 Collection |
| Set | 无序、不重复 | 单个元素 | 继承 Collection |
| Map | 键值对、键唯一 | key-value 对 | 独立根接口 |

### 📝 示例代码位置
```
SectionTen02.java    # 集合类概述
```

---

## 10.3 List 集合

### 📌 核心概念

**教材原话**：
> List 集合包括 List 接口以及 List 接口的所有实现类（如 ArrayList、LinkedList）。List 集合中的元素允许重复，且各元素的顺序就是添加元素的顺序。类似于 Java 数组，List 集合也可以看作是一个有序的集合，其中的元素可以通过索引（元素在集合中的位置，从 0 开始）对集合中的元素进行访问。

### 🔑 知识点

1. **List 集合的特点**

| 特点 | 说明 |
|------|------|
| 有序 | 元素的顺序就是添加元素的顺序 |
| 可重复 | 允许存储重复的元素 |
| 基于索引 | 可以通过索引访问元素（从 0 开始） |
| 动态大小 | 集合大小可以动态增长和缩小 |

2. **List 接口新增方法**

**教材原话**：
> List 接口继承自 Collection 接口，因此 List 接口继承了 Collection 接口中定义的全部方法，并且 List 接口中新增了以下方法。

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| get(int index) | E | 返回列表中指定位置的元素 |
| set(int index, E element) | E | 用指定元素替换列表中指定位置的元素 |
| add(int index, E element) | void | 在列表中指定位置插入指定元素 |
| remove(int index) | E | 删除列表中指定位置的元素 |
| indexOf(Object o) | int | 返回指定元素第一次出现的索引 |
| lastIndexOf(Object o) | int | 返回指定元素最后一次出现的索引 |
| subList(int from, int to) | List<E> | 返回从 from（包含）到 to（不包含）的子列表 |

3. **List 接口的实现类**

**教材原话**：
> List 接口的实现类主要有 ArrayList、LinkedList 和 Vector。

**ArrayList**：
- ✅ 基于数组实现
- ✅ 查询效率高（基于索引的随机访问，O(1)）
- ❌ 插入和删除效率低（需要移动元素，O(n)）
- ❌ 不是线程安全的
- 适用场景：频繁查询、少量插入和删除

**LinkedList**：
- ✅ 基于双向链表实现
- ✅ 插入和删除效率高（O(1)）
- ❌ 查询效率低（需要遍历链表，O(n)）
- ❌ 不是线程安全的
- 适用场景：频繁插入和删除、少量查询

**Vector**：
- ✅ 基于数组实现，线程安全（方法使用 synchronized 修饰）
- ❌ 性能较低（同步开销）
- ⚠️ 遗留类，不推荐在新代码中使用

**三种实现类对比**：

| 特性 | ArrayList | LinkedList | Vector |
|------|-----------|------------|--------|
| 底层实现 | 动态数组 | 双向链表 | 动态数组 |
| 线程安全 | ❌ | ❌ | ✅ |
| 查询效率 | O(1) ⭐⭐⭐⭐⭐ | O(n) ⭐⭐ | O(1) ⭐⭐⭐⭐ |
| 插入/删除效率 | O(n) ⭐⭐ | O(1) ⭐⭐⭐⭐⭐ | O(n) ⭐⭐ |
| 推荐程度 | ⭐⭐⭐⭐⭐ | ⭐⭐⭐⭐ | ⭐⭐ |

4. **Iterator 迭代器**

**教材原话**：
> Iterator 迭代器是 Java 集合框架中用于遍历集合的接口。Iterator 迭代器提供了一种统一的方式来遍历集合中的元素，而不需要了解集合的底层实现。

**Iterator 接口的常用方法**：

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| hasNext() | boolean | 如果迭代器还有元素，则返回 true |
| next() | E | 返回迭代器的下一个元素 |
| remove() | void | 删除迭代器返回的最后一个元素（安全删除） |

**使用 Iterator 的步骤**：

1. 创建一个 Collection 集合对象
2. 调用 Collection 接口的 `iterator()` 方法，创建 Iterator 对象
3. 使用 `hasNext()` 方法判断是否还有元素
4. 使用 `next()` 方法获取下一个元素
5. 使用 `remove()` 方法删除当前元素

**示例**：
```java
Collection<String> list = new ArrayList<>();
list.add("A");
list.add("B");
list.add("C");

Iterator<String> iterator = list.iterator();
while (iterator.hasNext()) {
    String element = iterator.next();
    System.out.println(element);
}
```

5. **遍历 List 的四种方式**

```java
// 方式1：for 循环（基于索引）
for (int i = 0; i < list.size(); i++) {
    System.out.println(list.get(i));
}

// 方式2：增强 for 循环
for (String s : list) {
    System.out.println(s);
}

// 方式3：Iterator 迭代器
Iterator<String> iterator = list.iterator();
while (iterator.hasNext()) {
    System.out.println(iterator.next());
}

// 方式4：forEach + Lambda（Java 8+）
list.forEach(System.out::println);
```

### 📝 示例代码位置
```
No10_3/
├── SectionTen03.java     # List 集合类概述
├── ListTest.java         # List 集合操作示例
└── IteratorTest.java     # Iterator 迭代器示例
```

---

## 10.4 Set 集合

### 📌 核心概念

**教材原话**：
> Set 集合是由 Set 接口和 Set 接口的实现类组成的集合框架的一部分。Set 集合中的元素是不重复的，即 Set 集合中不允许有重复的元素。Set 集合中的元素是无序的，即 Set 集合中的元素没有固定的索引。

### 🔑 知识点

1. **Set 集合的特点**

| 特点 | 说明 |
|------|------|
| 不重复 | 不允许存储重复的元素 |
| 无序 | 元素没有固定的索引（LinkedHashSet 和 TreeSet 除外） |
| 基于 Collection | Set 接口继承自 Collection 接口 |

2. **Set 接口常用方法**

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| add(E e) | boolean | 添加元素，如果元素已存在则返回 false |
| contains(Object o) | boolean | 判断是否包含指定元素 |
| remove(Object o) | boolean | 删除指定元素 |
| size() | int | 返回元素个数 |
| isEmpty() | boolean | 判断是否为空 |
| clear() | void | 清空集合 |

3. **Set 接口的实现类**

**教材原话**：
> Set 接口的实现类主要有：HashSet、LinkedHashSet 和 TreeSet。

**HashSet**：
- ✅ 基于哈希表实现
- ✅ 允许存储 null 元素
- ✅ 不允许有重复元素
- ❌ 不保证元素的顺序
- 适用场景：去重、快速查找

**LinkedHashSet**：
- ✅ 基于哈希表和双向链表实现
- ✅ 允许存储 null 元素
- ✅ 不允许有重复元素
- ✅ 保证元素的插入顺序
- 适用场景：需要保持插入顺序的去重

**TreeSet**：
- ✅ 基于红黑树实现
- ✅ 不允许有重复元素
- ✅ 保证元素的排序顺序
- ✅ 实现了 SortedSet 接口
- ❌ 不允许存储 null 元素
- 适用场景：需要排序的场景

**实现类对比表**：

| 实现类 | 底层结构 | 允许 null | 元素顺序 | 查找性能 | 适用场景 |
|--------|---------|----------|---------|---------|---------|
| HashSet | 哈希表 | 是 | 无序 | O(1) | 去重、快速查找 |
| LinkedHashSet | 哈希表+双向链表 | 是 | 插入顺序 | O(1) | 需要保持插入顺序的去重 |
| TreeSet | 红黑树 | 否 | 排序顺序 | O(log n) | 需要排序的场景 |

4. **TreeSet 的排序规则**

**教材原话**：
> 如果想指定 TreeSet 的排序规则，可以在实例化 TreeSet 对象时，通过传入一个 Comparator 对象来实现。

**默认排序（自然升序）**：
```java
Set<Integer> treeSet = new TreeSet<>();
treeSet.add(5);
treeSet.add(1);
treeSet.add(3);
// 输出：[1, 3, 5]
```

**匿名内部类实现降序**：
```java
Set<Integer> descendingSet = new TreeSet<>(new Comparator<Integer>() {
    @Override
    public int compare(Integer o1, Integer o2) {
        return o2 - o1;
    }
});
```

**Lambda 表达式实现降序**：
```java
Set<Integer> descendingSet = new TreeSet<>((o1, o2) -> o2 - o1);
```

**Comparator.reverseOrder()**：
```java
Set<Integer> descendingSet = new TreeSet<>(Comparator.reverseOrder());
```

5. **TreeSet 的导航方法**

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| first() | E | 返回 Set 集合中的第一个元素 |
| last() | E | 返回 Set 集合中的最后一个元素 |
| higher(E e) | E | 返回大于给定元素 e 的最小元素 |
| lower(E e) | E | 返回小于给定元素 e 的最大元素 |
| pollFirst() | E | 移除并返回第一个元素 |
| pollLast() | E | 移除并返回最后一个元素 |
| headSet(E e) | SortedSet | 返回所有小于 e 的元素 |
| tailSet(E e) | SortedSet | 返回所有大于等于 e 的元素 |
| subSet(E e1, E e2) | SortedSet | 返回 [e1, e2) 范围内的元素 |

6. **HashSet 的去重原理**

**教材原话**：
> HashSet 判断两个元素是否重复的依据：先调用元素的 hashCode() 方法计算哈希值，如果哈希值不同，则元素一定不同；如果哈希值相同，再调用 equals() 方法比较。

**去重流程**：

1. 调用元素的 `hashCode()` 方法计算哈希值
2. 如果哈希值不同，则元素一定不同，直接添加
3. 如果哈希值相同，再调用 `equals()` 方法比较：
   - `equals()` 返回 true：元素重复，不添加
   - `equals()` 返回 false：元素不重复，添加（哈希冲突）

**自定义类的注意事项**：

**教材原话**：
> 当自定义类需要存入 HashSet 或作为 HashMap 的键时，必须重写 hashCode() 和 equals() 方法。

- 如果只重写 `equals()` 而不重写 `hashCode()`，两个逻辑上相等的对象可能被存储在不同的哈希桶中
- 如果只重写 `hashCode()` 而不重写 `equals()`，两个哈希值相同的对象可能被判断为不相等
- 两者必须同时重写，且保持一致：`equals()` 返回 true 的两个对象，`hashCode()` 必须返回相同的值

```java
class Student {
    String name;
    int age;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return age == student.age && Objects.equals(name, student.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }
}
```

7. **Set 的集合运算**

```java
Set<Integer> setA = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));
Set<Integer> setB = new HashSet<>(Arrays.asList(3, 4, 5, 6, 7));

// 交集（A ∩ B）
Set<Integer> intersection = new HashSet<>(setA);
intersection.retainAll(setB);  // 结果：[3, 4, 5]

// 并集（A ∪ B）
Set<Integer> union = new HashSet<>(setA);
union.addAll(setB);  // 结果：[1, 2, 3, 4, 5, 6, 7]

// 差集（A - B）
Set<Integer> difference = new HashSet<>(setA);
difference.removeAll(setB);  // 结果：[1, 2]
```

### 📝 示例代码位置
```
No10_4/
├── SectionTen04.java     # Set 集合概述
└── TreeSetTest.java      # TreeSet 示例
```

---

## 10.5 Map 集合

### 📌 核心概念

**教材原话**：
> 在程序中，如果想存储具有映射关系的数据，那么就需要使用 Map 集合了，Map 集合由 Map 接口和 Map 接口的实现类组成。

**教材原话**：
> Map 接口虽然没有继承 Collection 接口，但是它和 Collection 接口一样，都是 Java 集合框架的根接口。并提供了 key-value 的映射关系。接口中不能包含重复的 key，每个 key 只能映射一个 value。

### 🔑 知识点

1. **Map 集合的特点**

| 特点 | 说明 |
|------|------|
| 键值对存储 | 以 key-value 对的形式存储数据 |
| 键唯一 | key 不能重复，每个 key 只能映射一个 value |
| 值可重复 | value 可以重复，不同的 key 可以映射相同的 value |
| 根接口 | Map 接口和 Collection 接口是 Java 集合框架的两大根接口 |

2. **Map 接口常用方法**

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| put(K key, V value) | V | 添加键值对，如果 key 已存在则替换旧值并返回旧值 |
| get(Object key) | V | 根据键获取值，如果 key 不存在则返回 null |
| getOrDefault(Object key, V def) | V | 根据键获取值，如果 key 不存在则返回默认值 |
| remove(Object key) | V | 根据键移除键值对，返回被移除的值 |
| containsKey(Object key) | boolean | 判断是否包含指定的键 |
| containsValue(Object value) | boolean | 判断是否包含指定的值 |
| size() | int | 获取 Map 中键值对的数量 |
| isEmpty() | boolean | 判断 Map 是否为空 |
| clear() | void | 清空 Map 中所有的键值对 |
| keySet() | Set<K> | 获取 Map 中所有的键的集合 |
| values() | Collection<V> | 获取 Map 中所有的值的集合 |
| entrySet() | Set<Map.Entry<K,V>> | 获取 Map 中所有的键值对的集合 |

3. **Map 接口的实现类**

**教材原话**：
> Map 接口的实现类主要有 HashMap、LinkedHashMap 和 TreeMap 等。

**HashMap**：

**教材原话**：
> HashMap 是 Map 接口的常用实现类，它基于哈希表实现，允许存储 null 键和 null 值。由于 key 是唯一的（不能重复），所以最多只有一个 key 为 null，但可以有无数个 value 为 null。

- ✅ 基于数组+链表+红黑树实现（JDK 8+）
- ✅ 允许存储 null 键和 null 值
- ✅ key 唯一，value 可重复
- ❌ 不保证元素的顺序
- 适用场景：快速查找、键值对存储

**LinkedHashMap**：
- ✅ 基于哈希表和双向链表实现
- ✅ 允许存储 null 键和 null 值
- ✅ 保持插入顺序
- 适用场景：需要保持插入顺序的键值对存储

**TreeMap**：

**教材原话**：
> TreeMap 是 Map 接口的实现类，它基于红黑树实现，并且按键的排序顺序进行排序。由于使用 TreeMap 类实现的 Map 集合存储 key-value 对时，需要根据 key 的排序规则进行排序、比较，因此 key 必须实现 Comparable 接口或在创建 TreeMap 对象时提供一个 Comparator 对象，所以 key 不能为 null。

- ✅ 基于红黑树实现
- ✅ 实现了 SortedMap 接口
- ✅ 按键的排序顺序进行排序
- ❌ key 不能为 null（需要排序、比较）
- ✅ value 可以为 null
- 适用场景：需要按键排序的场景

**实现类对比表**：

| 实现类 | 底层结构 | 允许 null 键 | 允许 null 值 | 元素顺序 | 查找性能 | 适用场景 |
|--------|---------|-------------|-------------|---------|---------|---------|
| HashMap | 数组+链表+红黑树 | 是 | 是 | 无序 | O(1) | 快速查找、键值对存储 |
| LinkedHashMap | 哈希表+双向链表 | 是 | 是 | 插入顺序 | O(1) | 需要保持插入顺序 |
| TreeMap | 红黑树 | 否 | 是 | 排序顺序 | O(log n) | 需要按键排序 |
| Hashtable | 哈希表 | 否 | 否 | 无序 | O(1) | 遗留类，不推荐新项目 |

4. **HashMap 的底层原理**

**教材原话**：
> JDK 8+ 的 HashMap 底层结构：数组 + 链表 + 红黑树

1. 初始容量为 16，负载因子为 0.75
2. 当元素数量 > 容量 × 负载因子时，自动扩容为原来的 2 倍
3. 添加元素时，根据 key 的 `hashCode()` 计算哈希值，定位到数组的某个位置（桶）
4. 如果该位置没有元素，直接放入
5. 如果该位置有元素（哈希冲突），则以链表形式追加
6. 当链表长度超过 8 且数组长度 >= 64 时，链表转为红黑树，提高查找效率
7. 当红黑树的节点数减少到 6 时，退化回链表

5. **Map 的遍历方式**

**教材原话**：
> Map 有四种遍历方式，推荐使用 entrySet() 或 forEach() 方法。

```java
// 方式1：遍历所有的 key（通过 keySet()）
for (String key : map.keySet()) {
    System.out.println(key + " = " + map.get(key));
}

// 方式2：遍历所有的 value（通过 values()）
for (Integer value : map.values()) {
    System.out.println(value);
}

// 方式3：遍历所有的键值对（通过 entrySet()，推荐）
for (Map.Entry<String, Integer> entry : map.entrySet()) {
    System.out.println(entry.getKey() + " = " + entry.getValue());
}

// 方式4：使用 forEach() 方法（JDK 8+）
map.forEach((key, value) -> System.out.println(key + " = " + value));
```

6. **JDK 8+ 新增方法**

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| putIfAbsent(K key, V value) | V | 仅当 key 不存在时才添加 |
| replace(K key, V value) | V | 仅当 key 已存在时才替换值 |
| replace(K key, V oldValue, V newValue) | boolean | 仅当 key 已存在且值等于 oldValue 时才替换 |
| merge(K key, V value, BiFunction) | V | 合并键值对 |
| compute(K key, BiFunction) | V | 计算键值对 |
| computeIfAbsent(K key, Function) | V | 仅当 key 不存在时计算 |
| computeIfPresent(K key, BiFunction) | V | 仅当 key 存在时计算 |

### 📝 示例代码位置
```
No10_5/
├── SectionTen05.java     # Map 集合概述
└── HashMapTest.java      # HashMap 示例
```

---

## 10.6 难点解答

### 10.6.1 集合的使用场景

**教材原话**：
> 集合的使用场景

| 场景 | 推荐集合 | 原因 |
|------|---------|------|
| 需要按索引访问元素 | ArrayList | 基于数组，随机访问 O(1) |
| 频繁在头部/中间插入删除 | LinkedList | 基于链表，插入删除 O(1) |
| 去重 | HashSet | 不允许重复元素 |
| 去重且保持插入顺序 | LinkedHashSet | 不允许重复 + 保持插入顺序 |
| 去重且需要排序 | TreeSet | 不允许重复 + 自动排序 |
| 键值对存储 | HashMap | key-value 映射 |
| 键值对且保持插入顺序 | LinkedHashMap | key-value 映射 + 保持插入顺序 |
| 键值对且需要按键排序 | TreeMap | key-value 映射 + 自动排序 |

### 10.6.2 集合的元素数量是变化的

**教材原话**：
> 集合的元素数量是变化的

**关键要点**：
- 数组的长度是固定的，一旦创建就不能改变
- 集合的长度是可变的，可以动态添加和删除元素
- ArrayList 在元素数量超过当前容量时会自动扩容（默认扩容 1.5 倍）
- HashMap 在元素数量 > 容量 × 负载因子时自动扩容为原来的 2 倍
- 集合只能存储对象，基本数据类型需要使用对应的包装类

---

## 📊 知识点关系图

```
第十章 泛型与集合类
│
├── 泛型（10.1）
│   ├── 泛型的概念
│   │   ├── 参数化类型
│   │   ├── 类型安全
│   │   └── 消除强制类型转换
│   │
│   ├── 定义泛型类
│   │   ├── 基本语法：class_name<T>
│   │   └── 类型形参命名约定（T、E、K、V 等）
│   │
│   └── 泛型的用法
│       ├── 单个类型形参
│       ├── 多个类型形参
│       ├── 泛型数组
│       ├── 泛型集合
│       ├── 泛型方法
│       └── 泛型接口
│
├── 集合类概述（10.2）
│   ├── 数组与集合的区别
│   ├── 集合类的继承关系
│   │   ├── Collection 接口（List、Set）
│   │   └── Map 接口（独立根接口）
│   └── Collection 接口常用方法
│
├── List 集合（10.3）
│   ├── List 集合的特点（有序、可重复、基于索引）
│   ├── List 接口新增方法（get、set、add、remove 等）
│   ├── List 接口的实现类
│   │   ├── ArrayList（数组实现，查询快）
│   │   ├── LinkedList（链表实现，插入/删除快）
│   │   └── Vector（线程安全，遗留类）
│   └── Iterator 迭代器
│       ├── 统一遍历集合的方式
│       ├── 常用方法（hasNext、next、remove）
│       └── 使用步骤
│
├── Set 集合（10.4）
│   ├── Set 集合的特点（不重复、无序）
│   ├── Set 接口的实现类
│   │   ├── HashSet（哈希表，无序）
│   │   ├── LinkedHashSet（哈希表+链表，插入顺序）
│   │   └── TreeSet（红黑树，排序顺序）
│   ├── TreeSet 排序规则
│   │   ├── 自然升序（默认）
│   │   ├── 匿名内部类
│   │   ├── Lambda 表达式
│   │   └── Comparator.reverseOrder()
│   ├── TreeSet 导航方法
│   └── HashSet 去重原理
│       ├── hashCode() 方法
│       └── equals() 方法
│
├── Map 集合（10.5）
│   ├── Map 集合的特点（键值对、键唯一）
│   ├── Map 接口常用方法（put、get、remove 等）
│   ├── Map 接口的实现类
│   │   ├── HashMap（哈希表，无序，允许 null 键/值）
│   │   ├── LinkedHashMap（哈希表+链表，插入顺序）
│   │   └── TreeMap（红黑树，排序顺序，key 不能为 null）
│   ├── HashMap 底层原理
│   │   ├── 数组+链表+红黑树
│   │   ├── 初始容量 16，负载因子 0.75
│   │   └── 链表转红黑树（长度 > 8 且数组 >= 64）
│   ├── Map 的遍历方式
│   │   ├── keySet()
│   │   ├── values()
│   │   ├── entrySet()（推荐）
│   │   └── forEach()（JDK 8+）
│   └── JDK 8+ 新增方法
│       ├── putIfAbsent()
│       ├── replace()
│       └── merge()
│
└── 难点解答（10.6）
    ├── 集合的使用场景
    └── 集合的元素数量是变化的
```

---

## 🎯 重点总结

### 重要程度表格

| 知识点 | 重要程度 | 考试频率 | 实际应用 | 优先级 |
|--------|---------|---------|---------|--------|
| 泛型的概念和作用 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| 定义泛型类 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| 集合类的继承关系 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| List 集合的特点 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| List 接口常用方法 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| ArrayList vs LinkedList | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| Iterator 迭代器 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| Set 集合的特点 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| HashSet vs LinkedHashSet vs TreeSet | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| HashSet 去重原理 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| hashCode() 和 equals() 方法 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| Map 集合的特点 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| Map 接口常用方法 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| HashMap vs LinkedHashMap vs TreeMap | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| Map 的遍历方式 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| TreeSet 排序规则 | ⭐⭐⭐⭐ | 高 | 高 | P1 |
| HashMap 底层原理 | ⭐⭐⭐⭐ | 高 | 中 | P1 |
| 泛型方法 | ⭐⭐⭐⭐ | 高 | 高 | P1 |
| 泛型接口 | ⭐⭐⭐⭐ | 中 | 高 | P1 |
| 多个类型形参 | ⭐⭐⭐⭐ | 中 | 高 | P1 |
| TreeSet 导航方法 | ⭐⭐⭐ | 中 | 中 | P2 |
| 泛型数组 | ⭐⭐⭐ | 中 | 中 | P2 |

### 常见面试题

1. **什么是泛型？为什么需要泛型？**
2. **泛型类和普通类有什么区别？**
3. **ArrayList 和 LinkedList 有什么区别？**
4. **ArrayList 和 Vector 有什么区别？**
5. **Iterator 迭代器的作用是什么？**
6. **Iterator 的 remove() 方法和 List 的 remove() 方法有什么区别？**
7. **Set 集合的特点是什么？**
8. **HashSet 和 TreeSet 有什么区别？**
9. **HashSet 是如何判断元素是否重复的？**
10. **为什么自定义类存入 HashSet 时必须重写 hashCode() 和 equals() 方法？**
11. **TreeSet 如何自定义排序规则？**
12. **Map 集合的特点是什么？**
13. **HashMap 和 Hashtable 有什么区别？**
14. **HashMap 的底层原理是什么？**
15. **HashMap 的初始容量和负载因子是多少？**
16. **Map 有几种遍历方式？推荐使用哪种？**
17. **put() 方法和 putIfAbsent() 方法有什么区别？**
18. **为什么 HashMap 的 key 必须重写 hashCode() 和 equals() 方法？**
19. **集合的使用场景有哪些？**
20. **数组和集合有什么区别？**

### 易错点提醒

1. ❌ 忘记在创建泛型对象时指定类型参数
2. ❌ 在泛型类中使用基本数据类型作为类型参数（应使用包装类）
3. ❌ 误以为泛型在运行时有类型信息（实际是类型擦除）
4. ❌ 混淆 ArrayList 和 LinkedList 的性能特点
5. ❌ 使用 Iterator 遍历时调用 List.remove() 导致 ConcurrentModificationException
6. ❌ 在增强 for 循环中修改集合（会导致 ConcurrentModificationException）
7. ❌ 误以为 Set 集合有序（实际只有 LinkedHashSet 和 TreeSet 有序）
8. ❌ 只重写 equals() 而不重写 hashCode()
9. ❌ 误以为 TreeSet 允许 null 元素
10. ❌ 误以为 Map 继承自 Collection 接口（实际是独立的根接口）
11. ❌ 混淆 HashMap 和 Hashtable 的区别
12. ❌ 误以为 TreeMap 允许 null 键（实际不允许）
13. ❌ 在遍历 Map 时直接调用 put/remove 方法（会导致 ConcurrentModificationException）
14. ❌ 忘记 put() 方法返回旧值（如果 key 已存在）
15. ❌ 误以为 HashMap 的遍历顺序是固定的

---

## 📖 学习建议

### 学习顺序

1. **先学泛型** → 理解泛型的概念、定义泛型类和泛型方法
2. **学习集合类概述** → 理解数组与集合的区别、集合的继承关系
3. **学习 List 集合** → 掌握 List 接口方法、ArrayList/LinkedList 区别、Iterator 迭代器
4. **学习 Set 集合** → 掌握 Set 接口方法、三种实现类区别、HashSet 去重原理
5. **学习 Map 集合** → 掌握 Map 接口方法、三种实现类区别、遍历方式
6. **学习难点解答** → 理解集合的使用场景和动态特性

### 实践建议

1. ✅ 多写代码，定义不同的泛型类
2. ✅ 使用 ArrayList 和 LinkedList，对比性能差异
3. ✅ 使用 Iterator 遍历集合，练习安全删除元素
4. ✅ 使用 HashSet 进行去重操作
5. ✅ 使用 TreeSet 进行排序，尝试自定义排序规则
6. ✅ 自定义类存入 HashSet，重写 hashCode() 和 equals() 方法
7. ✅ 使用 HashMap 存储键值对，练习四种遍历方式
8. ✅ 尝试在遍历时修改集合，观察 ConcurrentModificationException

### 调试技巧

1. 使用 `System.out.println(list)` 直接输出集合内容
2. 使用 `list.size()` 随时检查集合大小
3. 使用 `list.contains()` 验证元素是否存在
4. 在 Iterator 遍历中使用 `iterator.remove()` 安全删除元素
5. 使用 `set.add()` 的返回值判断添加是否成功
6. 使用 `map.containsKey()` 和 `map.containsValue()` 验证键值是否存在
7. 使用 `map.getOrDefault()` 避免 null 值异常

---

## 📚 扩展阅读

### 相关知识点

- **泛型的类型擦除**（运行时泛型信息丢失）
- **泛型的通配符**（`?`、`? extends T`、`? super T`）
- **泛型的约束和限制**（不能创建泛型数组、不能使用基本类型等）
- **类型形参的边界**（`<T extends Number>`）
- **ListIterator**（双向迭代器）
- **并发集合类**（CopyOnWriteArrayList、ConcurrentHashMap）
- **Stream API**（Java 8+ 集合处理方式）
- **不可变集合**（List.of()、Set.of()、Map.of()）
- **EnumSet 和 EnumMap**（专门用于枚举的集合类）
- **WeakHashMap**（弱引用 Map）

### 推荐资源

- 《Java 核心技术》第 9 章：集合
- 《Java 核心技术》第 12 章：泛型
- 《Effective Java》第 3 章：对象通用方法（hashCode 和 equals）
- 《Effective Java》第 5 章：泛型
- Oracle 官方文档：Collections Framework

---

## 📁 代码清单

所有示例代码位置：
```
d:\project\java_project\src\My_Java_Lessons.Section10\
```

知识点总结文档：
```
No10_1/README_10.1_泛型类.md ✅
No10_3/README_10.3_List集合类.md ✅
No10_4/README_10.4_Set集合.md ✅
No10_5/README_10.5_Map集合.md ✅
```

运行示例：
```bash
# 编译所有文件
javac -d out/production/java_project src/My_Java_Lessons.Section10/No10_1/*.java
javac -d out/production/java_project src/My_Java_Lessons.Section10/SectionTen02.java
javac -d out/production/java_project src/My_Java_Lessons.Section10/No10_3/*.java
javac -d out/production/java_project src/My_Java_Lessons.Section10/No10_4/*.java
javac -d out/production/java_project src/My_Java_Lessons.Section10/No10_5/*.java

# 运行 10.1 泛型示例
java -cp out/production/java_project My_Java_Lessons.Section10.No10_1.Book_Exam01
java -cp out/production/java_project My_Java_Lessons.Section10.No10_1.Book_Exam02
java -cp out/production/java_project My_Java_Lessons.Section10.No10_1.Book_Exam03

# 运行 10.2 集合类概述示例
java -cp out/production/java_project My_Java_Lessons.Section10.SectionTen02

# 运行 10.3 List 集合示例
java -cp out/production/java_project My_Java_Lessons.Section10.No10_3.SectionTen03
java -cp out/production/java_project My_Java_Lessons.Section10.No10_3.ListTest
java -cp out/production/java_project My_Java_Lessons.Section10.No10_3.IteratorTest

# 运行 10.4 Set 集合示例
java -cp out/production/java_project My_Java_Lessons.Section10.No10_4.SectionTen04
java -cp out/production/java_project My_Java_Lessons.Section10.No10_4.TreeSetTest

# 运行 10.5 Map 集合示例
java -cp out/production/java_project My_Java_Lessons.Section10.No10_5.SectionTen05
java -cp out/production/java_project My_Java_Lessons.Section10.No10_5.HashMapTest
```

---

**📝 最后更新**：2026-05-25  
**✏️ 作者**：教学示例  
**📚 适用**：Java 初学者，第十章泛型与集合类完整总结  
**🎓 目标**：掌握泛型与集合框架，熟练使用 List、Set、Map 进行数据存储和操作
