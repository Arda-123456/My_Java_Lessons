package My_Java_Lessons.Section10.No10_5;

import java.util.*;

public class SectionTen05 {
    /**
     * 10.5 Map集合
     *
     * 在程序中，如果想存储具有映射关系的数据，那么就需要使用 Map 集合了， Map 集合由 Map 接口和 Map 接口的实现类组成。
     *
     *
     * ==============================================================================
     * 10.5.1 Map 接口
     * ==============================================================================
     *
     * Map 接口虽然没有继承 Collection 接口，但是它和 Collection 接口一样，都是 Java 集合框架的根接口。并提供了key-value 的映射关系。接口
     * 中不能包含重复的 key，每个 key 只能映射一个 value。
     *
     * 常用方法：
     * | 方法名                         | 返回值           | 功能描述                                       |
     * |--------------------------------|-----------------|------------------------------------------------|
     * | put(K key, V value)            | V               | 添加键值对，如果 key 已存在则替换旧值并返回旧值 |
     * | get(Object key)                | V               | 根据键获取值，如果 key 不存在则返回 null       |
     * | getOrDefault(Object key, V def)| V               | 根据键获取值，如果 key 不存在则返回默认值      |
     * | remove(Object key)             | V               | 根据键移除键值对，返回被移除的值               |
     * | containsKey(Object key)        | boolean         | 判断是否包含指定的键                           |
     * | containsValue(Object value)    | boolean         | 判断是否包含指定的值                           |
     * | size()                         | int             | 获取 Map 中键值对的数量                        |
     * | isEmpty()                      | boolean         | 判断 Map 是否为空                              |
     * | clear()                        | void            | 清空 Map 中所有的键值对                        |
     * | keySet()                       | Set<K>          | 获取 Map 中所有的键的集合                      |
     * | values()                       | Collection<V>   | 获取 Map 中所有的值的集合                      |
     * | entrySet()                     | Set<Map.Entry<K,V>> | 获取 Map 中所有的键值对的集合              |
     * | putIfAbsent(K key, V value)    | V               | 仅当 key 不存在时才添加（JDK 8+）              |
     * | replace(K key, V value)        | V               | 仅当 key 已存在时才替换值（JDK 8+）            |
     * | merge(K key, V value, BiFunction)| V             | 合并键值对（JDK 8+）                           |
     *
     *
     * ==============================================================================
     * 10.5.2 Map 接口的实现类
     * ==============================================================================
     *
     * Map 接口的实现类主要有 HashMap、LinkedHashMap 和 TreeMap 等。
     *
     * HashMap
     * HashMap 是 Map 接口的常用实现类，它基于哈希表实现，允许存储 null 键和 null 值。HashMap虽然能够通过哈希表快速查找其内部的映射关系，但不
     * 保证元素的唯一性和顺序性。在key-value 对（键值对）中，由于key 是唯一的（不能重复），所以最多只有一个key为null，但可以有无数个 value 可
     * 以为null可以重复。
     *
     * LinkedHashMap
     * LinkedHashMap 是 Map 接口的实现类，它基于哈希表和链表实现，允许存储 null 键和 null 值，并且保持插入顺序。
     *
     * TreeMap
     * TreeMap 是 Map 接口的实现类，它基于红黑树实现，允许存储 null 键和 null 值，并且按键的排序顺序进行排序。TreeMap还实现了
     * java.util.SortedMap接口，因此可以按键的排序顺序进行遍历。由于使用TreeMap类实现的Map集合存储key-value对时，需要根据key的排序规则进行
     * 排序、比较，因此key必须实现Comparable接口或在创建TreeMap对象时提供一个Comparator对象，所以key不能为null。
     *
     *
     * ==============================================================================
     * Map 接口实现类对比表
     * ==============================================================================
     *
     * | 实现类        | 底层结构         | 允许 null 键 | 允许 null 值 | 元素顺序     | 查找性能       | 适用场景                 |
     * |--------------|------------------|-------------|-------------|---------------|---------------|--------------------------|
     * | HashMap      | 数组+链表+红黑树 | 是          | 是          | 无序           | O(1) - 快     | 快速查找、键值对存储     |
     * | LinkedHashMap| 哈希表+双向链表   | 是          | 是          | 插入顺序       | O(1) - 快     | 需要保持插入顺序         |
     * | TreeMap      | 红黑树           | 否          | 是          | 排序顺序       | O(log n) - 中 | 需要按键排序             |
     * | Hashtable    | 哈希表           | 否          | 否          | 无序           | O(1) - 快     | 遗留类，不推荐新项目     |
     *
     *
     * ==============================================================================
     * HashMap 的底层原理
     * ==============================================================================
     *
     * JDK 8+ 的 HashMap 底层结构：数组 + 链表 + 红黑树
     *
     * 1. 初始容量为 16，负载因子为 0.75
     * 2. 当元素数量 > 容量 × 负载因子时，自动扩容为原来的 2 倍
     * 3. 添加元素时，根据 key 的 hashCode() 计算哈希值，定位到数组的某个位置（桶）
     * 4. 如果该位置没有元素，直接放入
     * 5. 如果该位置有元素（哈希冲突），则以链表形式追加
     * 6. 当链表长度超过 8 且数组长度 >= 64 时，链表转为红黑树，提高查找效率
     * 7. 当红黑树的节点数减少到 6 时，退化回链表
     *
     *
     * ==============================================================================
     * Hashtable 已过时（JDK 26 开发者必读）
     * ==============================================================================
     *
     * Hashtable 是 JDK 1.0 引入的线程安全的 Map 实现类，但在 JDK 26 中已经不推荐使用：
     *
     * Hashtable 的问题：
     * - 所有方法都使用 synchronized 修饰，锁粒度太粗，性能较差
     * - 不允许 null 键和 null 值
     * - 是遗留类（Legacy Class），命名不符合 Java 命名规范（Hashtable 而非 HashTable）
     *
     * JDK 26 推荐的替代方案：
     * - 如果需要线程安全的 Map，使用 ConcurrentHashMap
     * - 如果不需要线程安全，直接使用 HashMap
     *
     *
     * ==============================================================================
     * 补JDK 26 推荐的 Map 创建方式
     * ==============================================================================
     *
     * 1. 不可变 Map（JDK 9+）：
     *    Map<String, Integer> immutableMap = Map.of("A", 1, "B", 2, "C", 3);
     *    - 不允许 null 键和 null 值
     *    - 不允许重复键
     *    - 不保证遍历顺序
     *    - 最多支持 10 个键值对
     *
     * 2. 不可变 Map（超过 10 个键值对）：
     *    Map<String, Integer> map = Map.ofEntries(
     *        Map.entry("A", 1),
     *        Map.entry("B", 2),
     *        Map.entry("C", 3)
     *    );
     *
     * 3. 从现有集合创建不可变副本（JDK 10+）：
     *    Map<String, Integer> copy = Map.copyOf(existingMap);
     *
     *
     * ==============================================================================
     * Map 的遍历方式
     * ==============================================================================
     *
     * 1. 遍历所有的 key（通过 keySet()）：
     *    for (String key : map.keySet()) {
     *        System.out.println(key + " = " + map.get(key));
     *    }
     *
     * 2. 遍历所有的 value（通过 values()）：
     *    for (Integer value : map.values()) {
     *        System.out.println(value);
     *    }
     *
     * 3. 遍历所有的键值对（通过 entrySet()，推荐）：
     *    for (Map.Entry<String, Integer> entry : map.entrySet()) {
     *        System.out.println(entry.getKey() + " = " + entry.getValue());
     *    }
     *
     * 4. 使用 forEach() 方法（JDK 8+）：
     *    map.forEach((key, value) -> System.out.println(key + " = " + value));
     */

    public static void main(String[] args) {
        // ========================================================================
        // 示例 1：HashMap 的基本操作
        // ========================================================================
        System.out.println("===== HashMap 基本操作 =====");

        // 创建 HashMap 集合
        Map<String, Integer> hashMap = new HashMap<>();

        // put()：添加键值对
        hashMap.put("Apple", 3);
        hashMap.put("Banana", 5);
        hashMap.put("Orange", 2);
        System.out.println("HashMap 元素：" + hashMap);

        // put() 返回旧值
        Integer oldValue = hashMap.put("Apple", 10); // key 已存在，替换旧值
        System.out.println("替换 Apple 的旧值：" + oldValue);
        System.out.println("替换后：" + hashMap);

        // get()：根据键获取值
        System.out.println("Apple 的数量：" + hashMap.get("Apple"));
        System.out.println("不存在的键：" + hashMap.get("Grape")); // 返回 null

        // getOrDefault()：获取值，不存在时返回默认值
        System.out.println("Grape 的数量（默认0）：" + hashMap.getOrDefault("Grape", 0));

        // containsKey() 和 containsValue()
        System.out.println("是否包含 Apple 键：" + hashMap.containsKey("Apple"));
        System.out.println("是否包含值 10：" + hashMap.containsValue(10));

        // remove()：根据键移除键值对
        hashMap.remove("Banana");
        System.out.println("移除 Banana 后：" + hashMap);

        // HashMap 允许 null 键和 null 值
        hashMap.put(null, 0);
        hashMap.put("Grape", null);
        System.out.println("添加 null 键和 null 值后：" + hashMap);


        // ========================================================================
        // 示例 2：LinkedHashMap 保持插入顺序
        // ========================================================================
        System.out.println("\n===== LinkedHashMap 保持插入顺序 =====");

        Map<String, Integer> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("Orange", 3);
        linkedHashMap.put("Apple", 1);
        linkedHashMap.put("Banana", 2);

        // LinkedHashMap 按插入顺序遍历
        System.out.println("LinkedHashMap（插入顺序）：" + linkedHashMap);

        // 对比 HashMap 的无序性
        Map<String, Integer> plainHashMap = new HashMap<>();
        plainHashMap.put("Orange", 3);
        plainHashMap.put("Apple", 1);
        plainHashMap.put("Banana", 2);
        System.out.println("HashMap（无序）：" + plainHashMap);


        // ========================================================================
        // 示例 3：TreeMap 的排序特性
        // ========================================================================
        System.out.println("\n===== TreeMap 的排序特性 =====");

        // TreeMap 默认按键的升序排列
        Map<String, Integer> treeMap = new TreeMap<>();
        treeMap.put("Orange", 3);
        treeMap.put("Apple", 1);
        treeMap.put("Banana", 2);
        System.out.println("TreeMap（按键升序）：" + treeMap);

        // TreeMap 不允许 null 键
        try {
            treeMap.put(null, 0); // 抛出 NullPointerException
        } catch (NullPointerException e) {
            System.out.println("TreeMap 不允许 null 键！");
        }

        // TreeMap 允许 null 值
        treeMap.put("Grape", null);
        System.out.println("TreeMap 允许 null 值：" + treeMap);


        // ========================================================================
        // 示例 4：TreeMap 自定义排序规则
        // ========================================================================
        System.out.println("\n===== TreeMap 自定义排序规则 =====");

        // 按键降序排列
        Map<String, Integer> descendingMap = new TreeMap<>(Comparator.reverseOrder());
        descendingMap.put("Orange", 3);
        descendingMap.put("Apple", 1);
        descendingMap.put("Banana", 2);
        System.out.println("TreeMap（按键降序）：" + descendingMap);

        // 使用 Lambda 表达式自定义排序
        Map<String, Integer> customMap = new TreeMap<>((s1, s2) -> s2.length() - s1.length());
        customMap.put("Apple", 1);
        customMap.put("Watermelon", 2);
        customMap.put("Banana", 3);
        System.out.println("TreeMap（按 key 长度降序）：" + customMap);


        // ========================================================================
        // 示例 5：TreeMap 的导航方法
        // ========================================================================
        System.out.println("\n===== TreeMap 的导航方法 =====");

        TreeMap<Integer, String> navMap = new TreeMap<>();
        navMap.put(10, "Ten");
        navMap.put(20, "Twenty");
        navMap.put(30, "Thirty");
        navMap.put(40, "Forty");
        navMap.put(50, "Fifty");
        System.out.println("TreeMap 元素：" + navMap);

        // firstEntry() 和 lastEntry()
        System.out.println("第一个键值对：" + navMap.firstEntry());
        System.out.println("最后一个键值对：" + navMap.lastEntry());

        // higherEntry() 和 lowerEntry()
        System.out.println("键大于 20 的最小键值对：" + navMap.higherEntry(20));
        System.out.println("键小于 30 的最大键值对：" + navMap.lowerEntry(30));

        // headMap()、tailMap()、subMap()
        System.out.println("键小于 30 的键值对：" + navMap.headMap(30));
        System.out.println("键大于等于 30 的键值对：" + navMap.tailMap(30));
        System.out.println("键在 [20, 40) 范围内的键值对：" + navMap.subMap(20, 40));

        // pollFirstEntry() 和 pollLastEntry()
        System.out.println("移除并返回第一个键值对：" + navMap.pollFirstEntry());
        System.out.println("移除并返回最后一个键值对：" + navMap.pollLastEntry());
        System.out.println("操作后元素：" + navMap);


        // ========================================================================
        // 示例 6：Map 的四种遍历方式
        // ========================================================================
        System.out.println("\n===== Map 的四种遍历方式 =====");

        Map<String, Integer> fruits = new HashMap<>();
        fruits.put("Apple", 3);
        fruits.put("Banana", 5);
        fruits.put("Orange", 2);

        // 方式一：遍历所有的 key（通过 keySet()）
        System.out.println("方式一：通过 keySet() 遍历");
        for (String key : fruits.keySet()) {
            System.out.println("  " + key + " = " + fruits.get(key));
        }

        // 方式二：遍历所有的 value（通过 values()）
        System.out.println("\n方式二：通过 values() 遍历");
        for (Integer value : fruits.values()) {
            System.out.println("  " + value);
        }

        // 方式三：遍历所有的键值对（通过 entrySet()，推荐）
        System.out.println("\n方式三：通过 entrySet() 遍历（推荐）");
        for (Map.Entry<String, Integer> entry : fruits.entrySet()) {
            System.out.println("  " + entry.getKey() + " = " + entry.getValue());
        }

        // 方式四：使用 forEach() 方法（JDK 8+）
        System.out.println("\n方式四：使用 forEach() 遍历");
        fruits.forEach((key, value) -> System.out.println("  " + key + " = " + value));


        // ========================================================================
        // 示例 7：JDK 8+ 新增方法
        // ========================================================================
        System.out.println("\n===== JDK 8+ 新增方法 =====");

        Map<String, Integer> scores = new HashMap<>();
        scores.put("张三", 80);
        scores.put("李四", 90);

        // putIfAbsent()：仅当 key 不存在时才添加
        scores.putIfAbsent("张三", 100); // 张三已存在，不会替换
        scores.putIfAbsent("王五", 70);  // 王五不存在，会添加
        System.out.println("putIfAbsent 后：" + scores);

        // replace()：仅当 key 已存在时才替换
        scores.replace("张三", 85);      // 张三已存在，替换为 85
        scores.replace("赵六", 60);      // 赵六不存在，不会添加
        System.out.println("replace 后：" + scores);

        // getOrDefault()：获取值，不存在时返回默认值
        System.out.println("赵六的分数（默认0）：" + scores.getOrDefault("赵六", 0));

        // merge()：合并键值对
        scores.merge("张三", 10, Integer::sum); // 张三的值变为 85 + 10 = 95
        System.out.println("merge 后：" + scores);


        // ========================================================================
        // 示例 8：JDK 26 推荐的 Map 创建方式
        // ========================================================================
        System.out.println("\n===== JDK 26 推荐的 Map 创建方式 =====");

        // 不可变 Map
        Map<String, Integer> immutableMap = Map.of("A", 1, "B", 2, "C", 3);
        System.out.println("不可变 Map：" + immutableMap);

        // 尝试修改不可变 Map
        try {
            immutableMap.put("D", 4);
        } catch (UnsupportedOperationException e) {
            System.out.println("不可变 Map 不允许修改！");
        }

        // 尝试添加 null 键
        try {
            Map.of(null, 1);
        } catch (NullPointerException e) {
            System.out.println("Map.of 不允许 null 键！");
        }

        // 使用 Map.ofEntries() 创建超过 10 个键值对的不可变 Map
        Map<String, Integer> bigMap = Map.ofEntries(
                Map.entry("A", 1),
                Map.entry("B", 2),
                Map.entry("C", 3),
                Map.entry("D", 4),
                Map.entry("E", 5),
                Map.entry("F", 6),
                Map.entry("G", 7),
                Map.entry("H", 8),
                Map.entry("I", 9),
                Map.entry("J", 10),
                Map.entry("K", 11)
        );
        System.out.println("超过 10 个键值对的不可变 Map：" + bigMap);

        // 从现有集合创建不可变副本
        Map<String, Integer> copyMap = Map.copyOf(fruits);
        System.out.println("不可变副本：" + copyMap);
    }
}
