# Section 10.5 知识点总结 - Map 集合

## 📚 目录结构

```
My_Java_Lessons.Section10/
└── No10_5/
    ├── SectionTen05.java     # Map 集合概述
    └── HashMapTest.java      # HashMap 示例
```

---

## 一、Map 集合的概念

**教材原话**：
> 在程序中，如果想存储具有映射关系的数据，那么就需要使用 Map 集合了，Map 集合由 Map 接口和 Map 接口的实现类组成。

**教材原话**：
> Map 接口虽然没有继承 Collection 接口，但是它和 Collection 接口一样，都是 Java 集合框架的根接口。并提供了 key-value 的映射关系。接口中不能包含重复的 key，每个 key 只能映射一个 value。

### 1.1 Map 集合的特点

| 特点 | 说明 |
|------|------|
| 键值对存储 | 以 key-value 对的形式存储数据 |
| 键唯一 | key 不能重复，每个 key 只能映射一个 value |
| 值可重复 | value 可以重复，不同的 key 可以映射相同的 value |
| 根接口 | Map 接口和 Collection 接口是 Java 集合框架的两大根接口 |

---

## 二、Map 接口

### 2.1 Map 接口常用方法

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| `put(K key, V value)` | V | 添加键值对，如果 key 已存在则替换旧值并返回旧值 |
| `get(Object key)` | V | 根据键获取值，如果 key 不存在则返回 null |
| `getOrDefault(Object key, V def)` | V | 根据键获取值，如果 key 不存在则返回默认值 |
| `remove(Object key)` | V | 根据键移除键值对，返回被移除的值 |
| `containsKey(Object key)` | boolean | 判断是否包含指定的键 |
| `containsValue(Object value)` | boolean | 判断是否包含指定的值 |
| `size()` | int | 获取 Map 中键值对的数量 |
| `isEmpty()` | boolean | 判断 Map 是否为空 |
| `clear()` | void | 清空 Map 中所有的键值对 |
| `keySet()` | Set<K> | 获取 Map 中所有的键的集合 |
| `values()` | Collection<V> | 获取 Map 中所有的值的集合 |
| `entrySet()` | Set<Map.Entry<K,V>> | 获取 Map 中所有的键值对的集合 |

### 2.2 JDK 8+ 新增方法

| 方法名 | 返回值 | 功能描述 |
|--------|--------|----------|
| `putIfAbsent(K key, V value)` | V | 仅当 key 不存在时才添加 |
| `replace(K key, V value)` | V | 仅当 key 已存在时才替换值 |
| `replace(K key, V oldValue, V newValue)` | boolean | 仅当 key 已存在且值等于 oldValue 时才替换 |
| `merge(K key, V value, BiFunction)` | V | 合并键值对 |
| `compute(K key, BiFunction)` | V | 计算键值对 |
| `computeIfAbsent(K key, Function)` | V | 仅当 key 不存在时计算 |
| `computeIfPresent(K key, BiFunction)` | V | 仅当 key 存在时计算 |

---

## 三、Map 接口的实现类

**教材原话**：
> Map 接口的实现类主要有 HashMap、LinkedHashMap 和 TreeMap 等。

### 3.1 HashMap

**教材原话**：
> HashMap 是 Map 接口的常用实现类，它基于哈希表实现，允许存储 null 键和 null 值。由于 key 是唯一的（不能重复），所以最多只有一个 key 为 null，但可以有无数个 value 为 null（可以重复）。

**特点**：
- ✅ 基于数组+链表+红黑树实现（JDK 8+）
- ✅ 允许存储 null 键和 null 值
- ✅ key 唯一，value 可重复
- ❌ 不保证元素的顺序

**适用场景**：快速查找、键值对存储。

### 3.2 LinkedHashMap

**教材原话**：
> LinkedHashMap 是 Map 接口的实现类，它基于哈希表和链表实现，允许存储 null 键和 null 值，并且保持插入顺序。

**特点**：
- ✅ 基于哈希表和双向链表实现
- ✅ 允许存储 null 键和 null 值
- ✅ 保持插入顺序

**适用场景**：需要保持插入顺序的键值对存储。

### 3.3 TreeMap

**教材原话**：
> TreeMap 是 Map 接口的实现类，它基于红黑树实现，允许存储 null 键和 null 值，并且按键的排序顺序进行排序。由于使用 TreeMap 类实现的 Map 集合存储 key-value 对时，需要根据 key 的排序规则进行排序、比较，因此 key 必须实现 Comparable 接口或在创建 TreeMap 对象时提供一个 Comparator 对象，所以 key 不能为 null。

**特点**：
- ✅ 基于红黑树实现
- ✅ 实现了 SortedMap 接口
- ✅ 按键的排序顺序进行排序
- ❌ key 不能为 null（需要排序、比较）
- ✅ value 可以为 null

**适用场景**：需要按键排序的场景。

### 3.4 实现类对比表

| 实现类 | 底层结构 | 允许 null 键 | 允许 null 值 | 元素顺序 | 查找性能 | 适用场景 |
|--------|---------|-------------|-------------|---------|---------|---------|
| HashMap | 数组+链表+红黑树 | 是 | 是 | 无序 | O(1) - 快 | 快速查找、键值对存储 |
| LinkedHashMap | 哈希表+双向链表 | 是 | 是 | 插入顺序 | O(1) - 快 | 需要保持插入顺序 |
| TreeMap | 红黑树 | 否 | 是 | 排序顺序 | O(log n) - 中 | 需要按键排序 |
| Hashtable | 哈希表 | 否 | 否 | 无序 | O(1) - 快 | 遗留类，不推荐新项目 |

---

## 四、HashMap 的底层原理

**教材原话**：
> JDK 8+ 的 HashMap 底层结构：数组 + 链表 + 红黑树

### 4.1 底层结构

1. 初始容量为 16，负载因子为 0.75
2. 当元素数量 > 容量 × 负载因子时，自动扩容为原来的 2 倍
3. 添加元素时，根据 key 的 `hashCode()` 计算哈希值，定位到数组的某个位置（桶）
4. 如果该位置没有元素，直接放入
5. 如果该位置有元素（哈希冲突），则以链表形式追加
6. 当链表长度超过 8 且数组长度 >= 64 时，链表转为红黑树，提高查找效率
7. 当红黑树的节点数减少到 6 时，退化回链表

---

## 五、Hashtable 已过时（JDK 25 LTS 开发者必读）

**教材原话**：
> Hashtable 是 JDK 1.0 引入的线程安全的 Map 实现类，但在 JDK 25 LTS 中已经不推荐使用。

### 5.1 Hashtable 的问题

- 所有方法都使用 synchronized 修饰，锁粒度太粗，性能较差
- 不允许 null 键和 null 值
- 是遗留类（Legacy Class），命名不符合 Java 命名规范（Hashtable 而非 HashTable）

### 5.2 JDK 25 LTS 推荐的替代方案

| 场景 | 推荐方案 |
|------|---------|
| 需要线程安全的 Map | `ConcurrentHashMap` |
| 不需要线程安全 | `HashMap` |

---

## 六、Map 的遍历方式

**教材原话**：
> Map 有四种遍历方式，推荐使用 entrySet() 或 forEach() 方法。

### 6.1 遍历所有的 key（通过 keySet()）

```java
for (String key : map.keySet()) {
    System.out.println(key + " = " + map.get(key));
}
```

### 6.2 遍历所有的 value（通过 values()）

```java
for (Integer value : map.values()) {
    System.out.println(value);
}
```

### 6.3 遍历所有的键值对（通过 entrySet()，推荐）

```java
for (Map.Entry<String, Integer> entry : map.entrySet()) {
    System.out.println(entry.getKey() + " = " + entry.getValue());
}
```

### 6.4 使用 forEach() 方法（JDK 8+）

```java
map.forEach((key, value) -> System.out.println(key + " = " + value));
```

---

## 七、JDK 25 LTS 推荐的 Map 创建方式

### 7.1 不可变 Map（JDK 9+）

```java
Map<String, Integer> immutableMap = Map.of("A", 1, "B", 2, "C", 3);
// 不允许 null 键和 null 值
// 不允许重复键
// 不保证遍历顺序
// 最多支持 10 个键值对
```

### 7.2 不可变 Map（超过 10 个键值对）

```java
Map<String, Integer> map = Map.ofEntries(
    Map.entry("A", 1),
    Map.entry("B", 2),
    Map.entry("C", 3)
);
```

### 7.3 从现有集合创建不可变副本（JDK 10+）

```java
Map<String, Integer> copy = Map.copyOf(existingMap);
```

---

## 八、知识点关系图

```
Map 集合
├─→ Map 集合的特点
│      ├─→ 键值对存储
│      ├─→ 键唯一
│      └─→ 值可重复
│
├─→ Map 接口
│      ├─→ 常用方法（put、get、remove 等）
│      └─→ JDK 8+ 新增方法（putIfAbsent、replace、merge 等）
│
├─→ Map 接口的实现类
│      ├─→ HashMap（哈希表，无序，允许 null 键/值）
│      ├─→ LinkedHashMap（哈希表+链表，插入顺序）
│      └─→ TreeMap（红黑树，排序顺序，key 不能为 null）
│
├─→ HashMap 底层原理
│      ├─→ 数组+链表+红黑树
│      ├─→ 初始容量 16，负载因子 0.75
│      └─→ 链表转红黑树（长度 > 8 且数组 >= 64）
│
├─→ Map 的遍历方式
│      ├─→ keySet()
│      ├─→ values()
│      ├─→ entrySet()（推荐）
│      └─→ forEach()（JDK 8+）
│
└─→ JDK 26 推荐的 Map 创建方式
       ├─→ Map.of()（不可变，最多 10 个键值对）
       ├─→ Map.ofEntries()（不可变，超过 10 个键值对）
       └─→ Map.copyOf()（不可变副本）
```

---

## 九、重点总结

### 9.1 必须掌握的知识点

| 知识点 | 重要程度 | 考试频率 | 实际应用 |
|--------|---------|---------|---------|
| Map 集合的特点 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| Map 接口常用方法 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| HashMap vs LinkedHashMap vs TreeMap | ⭐⭐⭐⭐⭐ | 高 | 高 |
| HashMap 底层原理 | ⭐⭐⭐⭐ | 高 | 中 |
| Map 的遍历方式 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| JDK 8+ 新增方法 | ⭐⭐⭐⭐ | 中 | 高 |

### 9.2 常见面试题

1. **Map 集合的特点是什么？**
2. **HashMap 和 Hashtable 有什么区别？**
3. **HashMap 的底层原理是什么？**
4. **HashMap 的初始容量和负载因子是多少？**
5. **HashMap 什么时候链表转为红黑树？**
6. **Map 有几种遍历方式？推荐使用哪种？**
7. **HashMap 和 LinkedHashMap 有什么区别？**
8. **TreeMap 的 key 为什么不能为 null？**
9. **put() 方法和 putIfAbsent() 方法有什么区别？**
10. **为什么 HashMap 的 key 必须重写 hashCode() 和 equals() 方法？**

### 9.3 易错点提醒

1. ❌ 误以为 Map 继承自 Collection 接口（实际是独立的根接口）
2. ❌ 混淆 HashMap 和 Hashtable 的区别
3. ❌ 误以为 TreeMap 允许 null 键（实际不允许）
4. ❌ 在遍历 Map 时直接调用 put/remove 方法（会导致 ConcurrentModificationException）
5. ❌ 使用 Map.of() 时添加 null 键或 null 值（会抛出 NullPointerException）
6. ❌ 误以为 HashMap 的遍历顺序是固定的
7. ❌ 忘记 put() 方法返回旧值（如果 key 已存在）

---

## 十、学习建议

### 10.1 学习顺序

1. **先理解 Map 集合的特点** → 键值对存储、键唯一
2. **学习 Map 接口** → 常用方法
3. **掌握实现类的区别** → HashMap vs LinkedHashMap vs TreeMap
4. **学习 HashMap 底层原理** → 数组+链表+红黑树
5. **掌握 Map 的遍历方式** → entrySet() 和 forEach()

### 10.2 实践建议

1. ✅ 多写代码，尝试 Map 的各种操作方法
2. ✅ 使用不同方式遍历 Map
3. ✅ 测试 JDK 8+ 新增方法
4. ✅ 对比不同实现类的遍历顺序

### 10.3 调试技巧

1. 使用 `System.out.println(map)` 直接输出 Map 内容
2. 使用 `map.size()` 随时检查键值对数量
3. 使用 `map.containsKey()` 和 `map.containsValue()` 验证键值是否存在
4. 使用 `map.getOrDefault()` 避免 null 值异常

---

## 十一、扩展阅读

### 11.1 相关知识点

- **Collection 接口**（与 Map 并列的根接口）
- **Set 集合类**（基于 Map 实现）
- **ConcurrentHashMap**（线程安全的 Map）
- **WeakHashMap**（弱引用 Map）
- **IdentityHashMap**（基于引用相等的 Map）

### 11.2 推荐资源

- 《Java 核心技术》第 9 章：集合
- 《Effective Java》第 3 章：对象通用方法，第 6 章：枚举和注解
- Oracle 官方文档：Collections Framework

---

## 十二、代码清单

示例代码位置：
```
d:\project\java_project\src\My_Java_Lessons.Section10\No10_5\SectionTen05.java     # Map 集合概述
d:\project\java_project\src\My_Java_Lessons.Section10\No10_5\HashMapTest.java      # HashMap 示例
```

运行示例：
```bash
# 编译
javac -d out/production/java_project src/My_Java_Lessons.Section10/No10_5/*.java

# 运行 Map 集合概述
java -cp out/production/java_project My_Java_Lessons.Section10.No10_5.SectionTen05

# 运行 HashMap 示例
java -cp out/production/java_project My_Java_Lessons.Section10.No10_5.HashMapTest
```

---

**📝 最后更新**：2026-05-24  
**✏️ 作者**：教学示例  
**📚 适用**：Java 初学者，第 10 章第 5 节学习总结
