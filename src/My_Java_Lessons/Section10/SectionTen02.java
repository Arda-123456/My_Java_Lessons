package My_Java_Lessons.Section10;

import java.util.*;

public class SectionTen02 {
    /**
     * 10.2 集合类概述
     * <p>
     * java.util 包中的集合类就像是一个装有多个对象的容器，提到容器就不难想到数组，数组与集合的不同之处在于：数组的长度是固定的，而集合的长度是可
     * 变的。数组既可以存放基本数据类型，也可以存放对象。而集合类只能存放对象。集合类包括List集合、Set集合和Map集合。其中List集合是有序的，可以重
     * 复的集合，Set集合是无序的，不重复的集合，Map集合是键值对的集合。其中List集合和Set集合继承自Collection接口，Map集合继承自Map接口。三者
     * 还提供了不同的实现这些接口的类，如ArrayList、LinkedList、HashSet、TreeSet、HashMap、TreeMap等。
     * <p>
     * <p>
     * ==============================================================================
     * 集合类的继承关系
     * ==============================================================================
     * <p>
     * Collection接口：List接口、Set接口
     * Map接口：HashMap、TreeMap、LinkedHashMap
     * <p>
     * 集合类的实现类：
     * Collection->List->ArrayList、LinkedList
     * Collection->Set->HashSet、TreeSet、LinkedHashSet
     * <p>
     * Map->HashMap、TreeMap、LinkedHashMap
     * <p>
     * <p>
     * ==============================================================================
     * Collection 接口的常用方法及说明
     * ==============================================================================
     * <p>
     * | 方法名称             | 返回值类型    | 功能描述                                                  |
     * |----------------------|--------------|-------------------------------------------------------|
     * | add(E e)             | boolean      | 将指定的元素添加到此集合的末尾                        |
     * | remove(Object o)     | boolean      | 从此集合中移除指定元素的单个实例                      |
     * | contains(Object o)   | boolean      | 如果此集合包含指定的元素，则返回 true                 |
     * | size()               | int          | 返回此集合中的元素数量                                |
     * | isEmpty()            | boolean      | 如果此集合不包含任何元素，则返回 true                 |
     * | clear()              | void         | 从此集合中移除所有元素                                |
     * | iterator()           | Iterator<E>  | 返回在此集合中的元素上进行迭代的迭代器                |
     * | toArray()            | Object[]     | 返回包含此集合中所有元素的数组                        |
     * <p>
     * <p>
     * ==============================================================================
     * Map 接口的常用方法及说明
     * ==============================================================================
     * <p>
     * | 方法名称              | 返回值类型      | 功能描述                                              |
     * |-----------------------|----------------|-------------------------------------------------------|
     * | put(K key, V value)   | V              | 将指定的值与此映射中的指定键关联                      |
     * | get(Object key)       | V              | 返回指定键所映射的值                                  |
     * | remove(Object key)    | V              | 从此映射中移除指定键的映射关系                        |
     * | containsKey(Object k) | boolean        | 如果此映射包含指定键的映射关系，则返回 true           |
     * | containsValue(Object v)| boolean       | 如果此映射将一个或多个键映射到指定值，则返回 true     |
     * | keySet()              | Set<K>         | 返回此映射中包含的键的 Set 视图                       |
     * | values()              | Collection<V>  | 返回此映射中包含的值的 Collection 视图                |
     * | entrySet()            | Set<Map.Entry<K,V>> | 返回此映射中包含的映射关系的 Set 视图             |
     * | size()                | int            | 返回此映射中的键值映射关系数量                        |
     * | isEmpty()             | boolean        | 如果此映射不包含键值映射关系，则返回 true             |
     * | clear()               | void           | 从此映射中移除所有映射关系                            |
     * <p>
     * <p>
     * ==============================================================================
     * 补充知识点：迭代器（Iterator）
     * ==============================================================================
     * <p>
     * Iterator 是遍历集合的标准方式，提供了统一的遍历接口。
     * 常用方法：
     * - hasNext()：判断是否还有下一个元素
     * - next()：返回下一个元素
     * - remove()：删除当前元素（安全删除，不会抛出 ConcurrentModificationException）
     * <p>
     * <p>
     * ==============================================================================
     * 补充知识点：泛型支持
     * ==============================================================================
     * <p>
     * JDK 5+ 引入了泛型，集合类可以指定元素类型，避免运行时类型转换错误。
     * 示例：List<String> list = new ArrayList<>();  // 只能存储 String 类型
     * <p>
     * <p>
     * ==============================================================================
     * 补充知识点：实现类对比
     * ==============================================================================
     * <p>
     * | 实现类               | 底层结构            | 查找性能         | 插入/删除性能       | 有序 | 线程安全 | 典型应用场景           |
     * |----------------------|---------------------|------------------|---------------------|------|----------|------------------------|
     * | ArrayList            | 动态数组            | O(1) - 快        | O(n) - 慢           | 是   | 否       | 频繁查询，少量增删     |
     * | LinkedList           | 双向链表            | O(n) - 慢        | O(1) - 快           | 是   | 否       | 频繁插入/删除          |
     * | HashSet              | 哈希表              | O(1) - 快        | O(1) - 快           | 否   | 否       | 去重、快速查找         |
     * | TreeSet              | 红黑树              | O(log n) - 中等  | O(log n) - 中等     | 是   | 否       | 需要元素排序的场景     |
     * | HashMap              | 数组+链表+红黑树    | O(1) - 快        | O(1) - 快           | 否   | 否       | 键值对存储、快速查找   |
     * | TreeMap              | 红黑树              | O(log n) - 中等  | O(log n) - 中等     | 是   | 否       | 需要按键排序的场景     |
     * <p>
     * <p>
     * ==============================================================================
     * 补充知识点：JDK 26 推荐用法
     * ==============================================================================
     * <p>
     * 1. 不可变集合（JDK 9+）：
     * List.of("a", "b", "c")    // 创建不可变 List
     * Set.of("a", "b", "c")     // 创建不可变 Set
     * Map.of("k1", "v1", "k2", "v2")  // 创建不可变 Map
     * <p>
     * 2. var 类型推断（JDK 10+）：
     * var list = new ArrayList<String>();  // 自动推断类型
     * <p>
     * 3. 集合工厂方法（JDK 26 推荐）：
     * 对于固定数据的集合，优先使用 of() 方法创建不可变集合，性能更好且线程安全。
     */

    public static void main(String[] args) {
        // ========================================================================
        // 示例 1：ArrayList 的基本操作
        // ========================================================================
        System.out.println("===== ArrayList 基本操作 =====");

        // 创建 ArrayList 集合，泛型指定元素类型为 String
        List<String> list = new ArrayList<>();

        // add()：添加元素
        list.add("Apple");
        list.add("Banana");
        list.add("Orange");
        System.out.println("添加元素后：" + list);

        // get()：根据索引获取元素
        System.out.println("第一个元素：" + list.get(0));

        // remove()：根据索引删除元素
        list.remove(1); // 删除索引为 1 的元素（Banana）
        System.out.println("删除索引 1 后：" + list);

        // size()：获取集合大小
        System.out.println("集合大小：" + list.size());

        // contains()：判断是否包含某个元素
        System.out.println("是否包含 Apple：" + list.contains("Apple"));

        // isEmpty()：判断集合是否为空
        System.out.println("集合是否为空：" + list.isEmpty());


        // ========================================================================
        // 示例 2：HashSet 的去重特性
        // ========================================================================
        System.out.println("\n===== HashSet 去重特性 =====");

        // 创建 HashSet 集合
        Set<String> set = new HashSet<>();

        // 添加元素（重复元素会被自动忽略）
        set.add("Apple");
        set.add("Banana");
        set.add("Apple"); // 重复添加，不会生效
        System.out.println("HashSet 元素：" + set);
        System.out.println("集合大小（去重后）：" + set.size());


        // ========================================================================
        // 示例 3：HashMap 的键值对操作
        // ========================================================================
        System.out.println("\n===== HashMap 键值对操作 =====");

        // 创建 HashMap 集合，键为 String，值为 Integer
        Map<String, Integer> map = new HashMap<>();

        // put()：添加键值对
        map.put("Apple", 1);
        map.put("Banana", 2);
        map.put("Orange", 3);
        System.out.println("HashMap 元素：" + map);

        // get()：根据键获取值
        System.out.println("Apple 的数量：" + map.get("Apple"));

        // containsKey()：判断是否包含指定键
        System.out.println("是否包含 Banana 键：" + map.containsKey("Banana"));

        // keySet()：获取所有键
        System.out.println("所有键：" + map.keySet());

        // values()：获取所有值
        System.out.println("所有值：" + map.values());


        // ========================================================================
        // 示例 4：三种遍历方式演示
        // ========================================================================
        System.out.println("\n===== 三种遍历方式演示 =====");

        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");

        // 方式一：for-each 循环（最常用）
        System.out.println("for-each 遍历：");
        for (String fruit : fruits) {
            System.out.println("  " + fruit);
        }

        // 方式二：Iterator 迭代器（支持安全删除）
        System.out.println("Iterator 遍历：");
        Iterator<String> it = fruits.iterator();
        while (it.hasNext()) {
            System.out.println("  " + it.next());
        }

        // 方式三：Lambda 表达式（JDK 8+）
        System.out.println("Lambda 遍历：");
        fruits.forEach(fruit -> System.out.println("  " + fruit));


        // ========================================================================
        // 示例 5：泛型的使用和类型安全
        // ========================================================================
        System.out.println("\n===== 泛型的使用和类型安全 =====");

        // 泛型集合只能存储指定类型的元素
        List<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        // numbers.add("hello");  // 编译错误！不能存储 String 类型

        // 获取元素时不需要强制类型转换
        int first = numbers.get(0);
        System.out.println("第一个数字：" + first);


        // ========================================================================
        // 示例 6：集合与数组的相互转换
        // ========================================================================
        System.out.println("\n===== 集合与数组的相互转换 =====");

        // 集合转数组
        List<String> listForArray = new ArrayList<>();
        listForArray.add("A");
        listForArray.add("B");
        listForArray.add("C");

        String[] array = listForArray.toArray(new String[0]);
        System.out.println("集合转数组：" + Arrays.toString(array));

        // 数组转集合
        String[] strArray = {"X", "Y", "Z"};
        List<String> listFromArray = Arrays.asList(strArray);
        System.out.println("数组转集合：" + listFromArray);


        // ========================================================================
        // 示例 7：JDK 26 推荐的不可变集合
        // ========================================================================
        System.out.println("\n===== JDK 26 推荐的不可变集合 =====");

        // 使用 of() 方法创建不可变集合（JDK 9+）
        List<String> immutableList = List.of("A", "B", "C");
        System.out.println("不可变 List：" + immutableList);

        Set<String> immutableSet = Set.of("A", "B", "C");
        System.out.println("不可变 Set：" + immutableSet);

        Map<String, Integer> immutableMap = Map.of("A", 1, "B", 2, "C", 3);
        System.out.println("不可变 Map：" + immutableMap);

        // 不可变集合不支持修改操作
        try {
            immutableList.add("D"); // 抛出 UnsupportedOperationException
        } catch (UnsupportedOperationException e) {
            System.out.println("不可变集合不允许修改！");
        }


        // ========================================================================
        // 示例 8：LinkedList 作为队列/栈的应用
        // ========================================================================
        System.out.println("\n===== LinkedList 作为队列/栈的应用 =====");

        LinkedList<String> queue = new LinkedList<>();

        // 作为队列使用（先进先出 FIFO）
        queue.offer("任务1");
        queue.offer("任务2");
        queue.offer("任务3");
        System.out.println("队列：" + queue);
        System.out.println("出队：" + queue.poll());
        System.out.println("队列剩余：" + queue);

        // 作为栈使用（后进先出 LIFO）
        LinkedList<String> stack = new LinkedList<>();
        stack.push("元素1");
        stack.push("元素2");
        stack.push("元素3");
        System.out.println("栈：" + stack);
        System.out.println("出栈：" + stack.pop());
        System.out.println("栈剩余：" + stack);
    }
}
