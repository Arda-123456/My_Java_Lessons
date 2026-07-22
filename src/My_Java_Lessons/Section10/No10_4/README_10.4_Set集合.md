# Section 10.4 知识点总结 - Set 集合

## 📚 目录结构

```
My_Java_Lessons.Section10/
└── No10_4/
    ├── SectionTen04.java     # Set 集合概述
    └── TreeSetTest.java      # TreeSet 示例
```

---

## 一、Set 集合的概念

**教材原话**：
> Set 集合是由 Set 接口和 Set 接口的实现类组成的集合框架的一部分。Set 集合中的元素是不重复的，即 Set 集合中不允许有重复的元素。Set 集合中的元素是无序的，即 Set 集合中的元素没有固定的索引。

### 1.1 Set 集合的特点

| 特点 | 说明 |
|------|------|
| 不重复 | 不允许存储重复的元素 |
| 无序 | 元素没有固定的索引（LinkedHashSet 和 TreeSet 除外） |
| 基于 Collection | Set 接口继承自 Collection 接口 |

---

## 二、Set 接口

**教材原话**：
> Set 接口继承了 Collection 接口，因此 Set 接口继承了 Collection 接口中的所有方法。由于 Set 集合中的元素不能重复，因此在向 Set 集合中添加元素时，需要先判断新增元素是否已经存在于集合中，再确定是否执行添加操作。

### 2.1 Set 接口常用方法

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| `boolean add(E e)` | boolean | 添加元素，如果元素已存在则返回 false |
| `boolean contains(Object o)` | boolean | 判断是否包含指定元素 |
| `boolean remove(Object o)` | boolean | 删除指定元素 |
| `int size()` | int | 返回元素个数 |
| `boolean isEmpty()` | boolean | 判断是否为空 |
| `void clear()` | void | 清空集合 |

### 2.2 添加元素的流程

1. 创建一个 HashSet 对象
2. 调用 HashSet 对象的 add() 方法，将元素添加到集合中
3. 根据哈希值计算元素的存储位置
4. 判断该存储位置是否已经存在元素：
   - 不存在：将新增元素添加到集合中
   - 存在：调用 equals() 方法比较元素
     - 相等：舍弃新增元素
     - 不相等：添加元素（哈希冲突）
5. 如果元素成功添加到集合中，则返回 true，否则返回 false

---

## 三、Set 接口的实现类

**教材原话**：
> Set 接口的实现类主要有：HashSet、LinkedHashSet 和 TreeSet。

### 3.1 HashSet

**特点**：
- ✅ 基于哈希表实现
- ✅ 允许存储 null 元素
- ✅ 不允许有重复元素
- ❌ 不保证元素的顺序

**适用场景**：去重、快速查找。

### 3.2 LinkedHashSet

**特点**：
- ✅ 基于哈希表和双向链表实现
- ✅ 允许存储 null 元素
- ✅ 不允许有重复元素
- ✅ 保证元素的插入顺序

**适用场景**：需要保持插入顺序的去重。

### 3.3 TreeSet

**特点**：
- ✅ 基于红黑树实现
- ❌ 不允许存储 null 元素
- ✅ 不允许有重复元素
- ✅ 保证元素的排序顺序
- ✅ 实现了 SortedSet 接口

**适用场景**：需要排序的场景。

### 3.4 实现类对比表

| 实现类 | 底层结构 | 允许 null | 元素顺序 | 查找性能 | 适用场景 |
|--------|---------|----------|---------|---------|---------|
| HashSet | 哈希表 | 是 | 无序 | O(1) - 快 | 去重、快速查找 |
| LinkedHashSet | 哈希表+双向链表 | 是 | 插入顺序 | O(1) - 快 | 需要保持插入顺序的去重 |
| TreeSet | 红黑树 | 否 | 排序顺序 | O(log n) - 中 | 需要排序的场景 |

---

## 四、TreeSet 的排序规则

**教材原话**：
> 如果想指定 TreeSet 的排序规则，可以在实例化 TreeSet 对象时，通过传入一个 Comparator 对象来实现。

### 4.1 默认排序（自然升序）

```java
Set<Integer> treeSet = new TreeSet<>();
treeSet.add(5);
treeSet.add(1);
treeSet.add(3);
// 输出：[1, 3, 5]
```

### 4.2 匿名内部类实现降序

```java
Set<Integer> descendingSet = new TreeSet<>(new Comparator<Integer>() {
    @Override
    public int compare(Integer o1, Integer o2) {
        return o2 - o1;
    }
});
```

### 4.3 Lambda 表达式实现降序

```java
Set<Integer> descendingSet = new TreeSet<>((o1, o2) -> o2 - o1);
```

### 4.4 Comparator.reverseOrder()

```java
Set<Integer> descendingSet = new TreeSet<>(Comparator.reverseOrder());
```

---

## 五、TreeSet 的导航方法

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| `first()` | E | 返回 Set 集合中的第一个元素 |
| `last()` | E | 返回 Set 集合中的最后一个元素 |
| `higher(E e)` | E | 返回 Set 集合中大于给定元素 e 的最小元素 |
| `lower(E e)` | E | 返回 Set 集合中小于给定元素 e 的最大元素 |
| `pollFirst()` | E | 移除并返回 Set 集合中的第一个元素 |
| `pollLast()` | E | 移除并返回 Set 集合中的最后一个元素 |
| `comparator()` | Comparator<? super E> | 返回 Set 集合中元素的比较器 |
| `headSet(E e)` | SortedSet<E> | 返回 Set 集合中所有小于给定元素 e 的元素 |
| `tailSet(E e)` | SortedSet<E> | 返回 Set 集合中所有大于等于给定元素 e 的元素 |
| `subSet(E e1, E e2)` | SortedSet<E> | 返回 Set 集合中所有大于等于 e1 且小于 e2 的元素 |

---

## 六、HashSet 的去重原理

**教材原话**：
> HashSet 判断两个元素是否重复的依据：先调用元素的 hashCode() 方法计算哈希值，如果哈希值不同，则元素一定不同；如果哈希值相同，再调用 equals() 方法比较。

### 6.1 去重流程

1. 调用元素的 `hashCode()` 方法计算哈希值
2. 如果哈希值不同，则元素一定不同，直接添加
3. 如果哈希值相同，再调用 `equals()` 方法比较：
   - `equals()` 返回 true：元素重复，不添加
   - `equals()` 返回 false：元素不重复，添加（哈希冲突）

### 6.2 自定义类的注意事项

**教材原话**：
> 当自定义类需要存入 HashSet 或作为 HashMap 的键时，必须重写 hashCode() 和 equals() 方法。

**规则**：
- 如果只重写 `equals()` 而不重写 `hashCode()`，两个逻辑上相等的对象可能被存储在不同的哈希桶中
- 如果只重写 `hashCode()` 而不重写 `equals()`，两个哈希值相同的对象可能被判断为不相等
- 两者必须同时重写，且保持一致：`equals()` 返回 true 的两个对象，`hashCode()` 必须返回相同的值

**示例**：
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

---

## 七、JDK 25 LTS 推荐的 Set 创建方式

### 7.1 不可变 Set（JDK 9+）

```java
Set<String> immutableSet = Set.of("A", "B", "C");
// 不允许 null 元素
// 不允许重复元素
// 不保证遍历顺序
```

### 7.2 可变 Set（传统方式）

```java
Set<String> mutableSet = new HashSet<>();
mutableSet.add("A");
mutableSet.add("B");
```

### 7.3 从集合创建不可变 Set（JDK 10+）

```java
Set<String> copy = Set.copyOf(existingSet);
// 创建现有 Set 的不可变副本
```

---

## 八、Set 的集合运算

### 8.1 交集（A ∩ B）

```java
Set<Integer> setA = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));
Set<Integer> setB = new HashSet<>(Arrays.asList(3, 4, 5, 6, 7));
Set<Integer> intersection = new HashSet<>(setA);
intersection.retainAll(setB);
// 结果：[3, 4, 5]
```

### 8.2 并集（A ∪ B）

```java
Set<Integer> union = new HashSet<>(setA);
union.addAll(setB);
// 结果：[1, 2, 3, 4, 5, 6, 7]
```

### 8.3 差集（A - B）

```java
Set<Integer> difference = new HashSet<>(setA);
difference.removeAll(setB);
// 结果：[1, 2]
```

---

## 九、知识点关系图

```
Set 集合
├─→ Set 集合的特点
│      ├─→ 不重复
│      └─→ 无序
│
├─→ Set 接口
│      ├─→ 继承自 Collection 接口
│      └─→ 常用方法（add、contains、remove 等）
│
├─→ Set 接口的实现类
│      ├─→ HashSet（哈希表，无序）
│      ├─→ LinkedHashSet（哈希表+链表，插入顺序）
│      └─→ TreeSet（红黑树，排序顺序）
│
├─→ TreeSet 排序规则
│      ├─→ 自然升序（默认）
│      ├─→ 匿名内部类
│      ├─→ Lambda 表达式
│      └─→ Comparator.reverseOrder()
│
├─→ HashSet 去重原理
│      ├─→ hashCode() 方法
│      └─→ equals() 方法
│
└─→ JDK 25 LTS 推荐的 Set 创建方式
       ├─→ Set.of()（不可变）
       └─→ Set.copyOf()（不可变副本）
```

---

## 十、重点总结

### 10.1 必须掌握的知识点

| 知识点 | 重要程度 | 考试频率 | 实际应用 |
|--------|---------|---------|---------|
| Set 集合的特点 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| HashSet vs LinkedHashSet vs TreeSet | ⭐⭐⭐⭐⭐ | 高 | 高 |
| TreeSet 排序规则 | ⭐⭐⭐⭐ | 高 | 高 |
| HashSet 去重原理 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| hashCode() 和 equals() 方法 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| TreeSet 导航方法 | ⭐⭐⭐ | 中 | 中 |

### 10.2 常见面试题

1. **Set 集合的特点是什么？**
2. **HashSet 和 TreeSet 有什么区别？**
3. **HashSet 是如何判断元素是否重复的？**
4. **为什么自定义类存入 HashSet 时必须重写 hashCode() 和 equals() 方法？**
5. **TreeSet 如何自定义排序规则？**
6. **LinkedHashSet 和 HashSet 有什么区别？**
7. **Set.of() 和 new HashSet<>() 有什么区别？**
8. **Set 集合允许 null 值吗？**

### 10.3 易错点提醒

1. ❌ 误以为 Set 集合有序（实际只有 LinkedHashSet 和 TreeSet 有序）
2. ❌ 只重写 equals() 而不重写 hashCode()
3. ❌ 误以为 TreeSet 允许 null 元素
4. ❌ 在遍历时修改 Set 集合（会导致 ConcurrentModificationException）
5. ❌ 使用 Set.of() 时添加 null 元素（会抛出 NullPointerException）
6. ❌ 误以为 HashSet 的遍历顺序是固定的

---

## 十一、学习建议

### 11.1 学习顺序

1. **先理解 Set 集合的特点** → 不重复、无序
2. **学习 Set 接口** → 常用方法
3. **掌握实现类的区别** → HashSet vs LinkedHashSet vs TreeSet
4. **学习 TreeSet 排序规则** → 默认、Lambda、Comparator
5. **理解 HashSet 去重原理** → hashCode() 和 equals()

### 11.2 实践建议

1. ✅ 多写代码，尝试 Set 的各种操作方法
2. ✅ 使用 TreeSet 进行排序
3. ✅ 测试自定义类的去重效果
4. ✅ 对比不同实现类的遍历顺序

### 11.3 调试技巧

1. 使用 `System.out.println(set)` 直接输出 Set 内容
2. 使用 `set.size()` 随时检查集合大小
3. 使用 `set.contains()` 验证元素是否存在
4. 使用 `set.add()` 的返回值判断添加是否成功

---

## 十二、扩展阅读

### 12.1 相关知识点

- **Collection 接口**（Set 的父接口）
- **List 集合类**（有序、可重复）
- **Map 集合类**（键值对存储）
- **并发集合类**（ConcurrentHashMap、CopyOnWriteArraySet）

### 12.2 推荐资源

- 《Java 核心技术》第 9 章：集合
- 《Effective Java》第 3 章：对象通用方法（hashCode 和 equals）
- Oracle 官方文档：Collections Framework

---

## 十三、代码清单

示例代码位置：
```
d:\project\java_project\src\My_Java_Lessons.Section10\No10_4\SectionTen04.java     # Set 集合概述
d:\project\java_project\src\My_Java_Lessons.Section10\No10_4\TreeSetTest.java      # TreeSet 示例
```

运行示例：
```bash
# 编译
javac -d out/production/java_project src/My_Java_Lessons.Section10/No10_4/*.java

# 运行 Set 集合概述
java -cp out/production/java_project My_Java_Lessons.Section10.No10_4.SectionTen04

# 运行 TreeSet 示例
java -cp out/production/java_project My_Java_Lessons.Section10.No10_4.TreeSetTest
```

---

**📝 最后更新**：2026-05-24  
**✏️ 作者**：教学示例  
**📚 适用**：Java 初学者，第 10 章第 4 节学习总结
