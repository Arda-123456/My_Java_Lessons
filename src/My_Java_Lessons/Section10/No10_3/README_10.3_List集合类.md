# Section 10.3 知识点总结 - List 集合类

## 📚 目录结构

```
My_Java_Lessons.Section10/
└── No10_3/
    ├── SectionTen03.java     # List 集合类概述
    ├── ListTest.java         # List 集合操作示例
    └── IteratorTest.java     # Iterator 迭代器示例
```

---

## 一、List 集合类的概念

**教材原话**：
> List 集合包括 List 接口以及 List 接口的所有实现类（如 ArrayList、LinkedList）。List 集合中的元素允许重复，且各元素的顺序就是添加元素的顺序。类似于 Java 数组，List 集合也可以看作是一个有序的集合，其中的元素可以通过索引（元素在集合中的位置，从 0 开始）对集合中的元素进行访问。

### 1.1 List 集合的特点

| 特点 | 说明 |
|------|------|
| 有序 | 元素的顺序就是添加元素的顺序 |
| 可重复 | 允许存储重复的元素 |
| 基于索引 | 可以通过索引访问元素（从 0 开始） |
| 动态大小 | 集合大小可以动态增长和缩小 |

---

## 二、List 接口

**教材原话**：
> List 接口继承自 Collection 接口，因此 List 接口继承了 Collection 接口中定义的全部方法，并且 List 接口中新增了以下方法。

### 2.1 List 接口新增方法

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| `int size()` | int | 返回列表中元素的数量 |
| `boolean isEmpty()` | boolean | 如果列表不包含元素，则返回 true |
| `boolean contains(Object o)` | boolean | 如果列表包含指定的元素，则返回 true |
| `E get(int index)` | E | 返回列表中指定位置的元素 |
| `E set(int index, E element)` | E | 用指定元素替换列表中指定位置的元素 |
| `void add(int index, E element)` | void | 在列表中指定位置插入指定元素 |
| `E remove(int index)` | E | 删除列表中指定位置的元素 |
| `int indexOf(Object o)` | int | 返回指定元素第一次出现的索引 |
| `int lastIndexOf(Object o)` | int | 返回指定元素最后一次出现的索引 |

### 2.2 继承自 Collection 接口的常用方法

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| `boolean add(E e)` | boolean | 添加元素到列表末尾 |
| `boolean remove(Object o)` | boolean | 删除指定元素 |
| `boolean containsAll(Collection<?> c)` | boolean | 如果列表包含指定集合的所有元素，则返回 true |
| `boolean addAll(Collection<? extends E> c)` | boolean | 添加指定集合的所有元素 |
| `boolean removeAll(Collection<?> c)` | boolean | 删除指定集合中包含的所有元素 |
| `void clear()` | void | 删除列表中的所有元素 |

---

## 三、List 接口的实现类

**教材原话**：
> List 接口的实现类主要有 ArrayList、LinkedList 和 Vector。

### 3.1 ArrayList

**特点**：
- ✅ 基于数组实现
- ✅ 允许重复元素
- ✅ 元素的顺序就是添加的顺序
- ✅ 查询效率高（基于索引的随机访问）
- ❌ 插入和删除效率低（需要移动元素）
- ❌ 不是线程安全的

**适用场景**：频繁查询、少量插入和删除的场景。

### 3.2 LinkedList

**特点**：
- ✅ 基于链表实现
- ✅ 允许重复元素
- ✅ 元素的顺序就是添加的顺序
- ✅ 插入和删除效率高
- ❌ 查询效率低（需要遍历链表）
- ❌ 不是线程安全的

**适用场景**：频繁插入和删除、少量查询的场景。

### 3.3 Vector

**特点**：
- ✅ 基于数组实现
- ✅ 允许重复元素
- ✅ 元素的顺序就是添加的顺序
- ✅ 线程安全（方法使用 synchronized 修饰）
- ❌ 性能较低（同步开销）
- ⚠️ 遗留类，不推荐在新代码中使用

**适用场景**：需要线程安全的场景（但推荐使用 `Collections.synchronizedList()` 或 `CopyOnWriteArrayList`）。

### 3.4 三种实现类对比

| 特性 | ArrayList | LinkedList | Vector |
|------|-----------|------------|--------|
| 底层实现 | 数组 | 双向链表 | 数组 |
| 线程安全 | ❌ | ❌ | ✅ |
| 查询效率 | ⭐⭐⭐⭐⭐ | ⭐⭐ | ⭐⭐⭐⭐ |
| 插入/删除效率 | ⭐⭐ | ⭐⭐⭐⭐⭐ | ⭐⭐ |
| 内存占用 | 少 | 多（需要存储节点指针） | 少 |
| 推荐程度 | ⭐⭐⭐⭐⭐ | ⭐⭐⭐⭐ | ⭐⭐ |

---

## 四、Iterator 迭代器

**教材原话**：
> Iterator 迭代器是 Java 集合框架中用于遍历集合的接口。Iterator 迭代器提供了一种统一的方式来遍历集合中的元素，而不需要了解集合的底层实现。

### 4.1 Iterator 接口的常用方法

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| `boolean hasNext()` | boolean | 如果迭代器还有元素，则返回 true |
| `E next()` | E | 返回迭代器的下一个元素 |
| `void remove()` | void | 删除迭代器返回的最后一个元素 |

### 4.2 使用 Iterator 的步骤

**教材原话**：
> 使用 Iterator 迭代器时，需使用 Collection 接口的 iterator() 方法创建一个 Iterator 迭代器对象。

**具体步骤**：
1. 创建一个 Collection 集合对象，例如 ArrayList 对象
2. 调用 Collection 接口的 iterator() 方法，创建一个 Iterator 迭代器对象
3. 使用 Iterator 迭代器的 hasNext() 方法判断是否还有元素
4. 使用 Iterator 迭代器的 next() 方法获取下一个元素
5. 使用 Iterator 迭代器的 remove() 方法删除当前元素

### 4.3 示例代码

```java
Collection<String> list = new ArrayList<>();
list.add("A");
list.add("B");
list.add("C");
list.add("D");
list.add("E");
list.add("F");
list.add("G");

// 创建迭代器
Iterator<String> iterator = list.iterator();

// 遍历集合
while (iterator.hasNext()) {
    String element = iterator.next();
    System.out.println(element);
}
```

---

## 五、List 集合操作示例

### 5.1 基本操作

```java
List<String> list = new ArrayList<>();

// 添加元素
list.add("A");
list.add("B");
list.add("C");

// 获取元素
String first = list.get(0);  // 获取第一个元素

// 修改元素
list.set(0, "Z");  // 将第一个元素改为 "Z"

// 删除元素
list.remove(0);  // 删除第一个元素

// 获取大小
int size = list.size();  // 获取列表大小

// 判断是否为空
boolean isEmpty = list.isEmpty();  // 判断列表是否为空

// 判断是否包含
boolean contains = list.contains("A");  // 判断是否包含 "A"
```

### 5.2 随机访问和删除

```java
List<String> list = new ArrayList<>();
list.add("A");
list.add("B");
list.add("C");
list.add("D");
list.add("E");
list.add("F");
list.add("G");

// 随机获取一个索引
int index = (int) (Math.random() * list.size());

// 获取随机元素
System.out.println("Random element: " + list.get(index));

// 删除随机元素
list.remove(index);

// 输出删除元素后的集合
System.out.println("List after removal: " + list);
```

### 5.3 遍历 List 的四种方式

```java
List<String> list = new ArrayList<>();
list.add("A");
list.add("B");
list.add("C");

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

---

## 六、知识点关系图

```
List 集合类
├─→ List 集合的特点
│      ├─→ 有序
│      ├─→ 可重复
│      └─→ 基于索引
│
├─→ List 接口
│      ├─→ 继承自 Collection 接口
│      └─→ 新增方法（get、set、add、remove 等）
│
├─→ List 接口的实现类
│      ├─→ ArrayList（数组实现，查询快）
│      ├─→ LinkedList（链表实现，插入/删除快）
│      └─→ Vector（线程安全，遗留类）
│
└─→ Iterator 迭代器
       ├─→ 统一遍历集合的方式
       ├─→ 常用方法（hasNext、next、remove）
       └─→ 使用步骤
```

---

## 七、重点总结

### 7.1 必须掌握的知识点

| 知识点 | 重要程度 | 考试频率 | 实际应用 |
|--------|---------|---------|---------|
| List 集合的特点 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| List 接口常用方法 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| ArrayList vs LinkedList | ⭐⭐⭐⭐⭐ | 高 | 高 |
| Iterator 迭代器 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| Vector 线程安全 | ⭐⭐⭐ | 中 | 低 |

### 7.2 常见面试题

1. **List 集合的特点是什么？**
2. **ArrayList 和 LinkedList 有什么区别？**
3. **ArrayList 和 Vector 有什么区别？**
4. **Iterator 迭代器的作用是什么？**
5. **Iterator 的 remove() 方法和 List 的 remove() 方法有什么区别？**
6. **如何遍历 List 集合？**
7. **什么场景下使用 ArrayList？什么场景下使用 LinkedList？**
8. **List 集合允许 null 值吗？**

### 7.3 易错点提醒

1. ❌ 混淆 ArrayList 和 LinkedList 的性能特点
2. ❌ 使用 Iterator 遍历时调用 List.remove() 导致 ConcurrentModificationException
3. ❌ 忘记 List 索引从 0 开始
4. ❌ 误以为 Vector 是推荐的线程安全 List（实际应使用 `Collections.synchronizedList()`）
5. ❌ 在增强 for 循环中修改集合（会导致 ConcurrentModificationException）
6. ❌ 忘记泛型声明，导致类型安全问题

---

## 八、学习建议

### 8.1 学习顺序

1. **先理解 List 集合的特点** → 有序、可重复、基于索引
2. **学习 List 接口** → 常用方法
3. **掌握实现类的区别** → ArrayList vs LinkedList vs Vector
4. **学习 Iterator 迭代器** → 统一的遍历方式

### 8.2 实践建议

1. ✅ 多写代码，尝试 List 的各种操作方法
2. ✅ 使用 Iterator 遍历集合
3. ✅ 对比 ArrayList 和 LinkedList 的性能差异
4. ✅ 尝试在遍历时删除元素，观察 ConcurrentModificationException

### 8.3 调试技巧

1. 使用 `System.out.println(list)` 直接输出 List 内容
2. 使用 `list.size()` 随时检查集合大小
3. 使用 `list.contains()` 验证元素是否存在
4. 在 Iterator 遍历中使用 `iterator.remove()` 安全删除元素

---

## 九、扩展阅读

### 9.1 相关知识点

- **Collection 接口**（List 的父接口）
- **Set 集合类**（不允许重复元素）
- **Map 集合类**（键值对存储）
- **并发集合类**（CopyOnWriteArrayList、ConcurrentHashMap）
- **Stream API**（Java 8+ 集合处理方式）

### 9.2 推荐资源

- 《Java 核心技术》第 9 章：集合
- 《Effective Java》第 6 章：枚举和注解，第 11 章：并发
- Oracle 官方文档：Collections Framework

---

## 十、代码清单

示例代码位置：
```
d:\project\java_project\src\My_Java_Lessons.Section10\No10_3\SectionTen03.java     # List 集合类概述
d:\project\java_project\src\My_Java_Lessons.Section10\No10_3\ListTest.java         # List 集合操作示例
d:\project\java_project\src\My_Java_Lessons.Section10\No10_3\IteratorTest.java     # Iterator 迭代器示例
```

运行示例：
```bash
# 编译
javac -d out/production/java_project src/My_Java_Lessons.Section10/No10_3/*.java

# 运行 List 集合操作示例
java -cp out/production/java_project My_Java_Lessons.Section10.No10_3.ListTest

# 运行 Iterator 迭代器示例
java -cp out/production/java_project My_Java_Lessons.Section10.No10_3.IteratorTest
```

---

**📝 最后更新**：2026-05-24  
**✏️ 作者**：教学示例  
**📚 适用**：Java 初学者，第 10 章第 3 节学习总结
