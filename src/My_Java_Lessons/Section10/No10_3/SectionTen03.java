package My_Java_Lessons.Section10.No10_3;

import java.util.*;

public class SectionTen03 {
    /**
     * 10.3 List 集合类
     *
     * List集合包括List接口以及List接口的所有实现类（如ArrayList、LinkedList）。List集合中的元素允许重复，且各元素的顺序就是添加元素的顺序。
     * 类似于Java数组，List集合也可以看作是一个有序的集合，其中的元素可以通过索引（元素在集合中的位置，从0开始）对集合中的元素进行访问。
     *
     *
     * ==============================================================================
     * 10.3.1 List接口
     * ==============================================================================
     *
     * List接口继承自Collection接口，因此List接口继承了Collection接口中定义的全部方法，并且List接口中新增了以下方法：
     * - int size()：返回列表中元素的数量。
     * - boolean isEmpty()：如果列表不包含元素，则返回true。
     * - boolean contains(Object o)：如果列表包含指定的元素，则返回true。
     * - E get(int index)：返回列表中指定位置的元素。
     * - E set(int index, E element)：用指定元素替换列表中指定位置的元素。
     * - void add(int index, E element)：在列表中指定位置插入指定元素。
     * - E remove(int index)：删除列表中指定位置的元素。
     *
     * List接口新增方法表：
     * | 方法名                        | 返回值    | 功能描述                                   |
     * |-------------------------------|-----------|--------------------------------------------|
     * | E get(int index)              | E         | 返回列表中指定位置的元素                   |
     * | E set(int index, E element)   | E         | 用指定元素替换列表中指定位置的元素         |
     * | void add(int index, E e)      | void      | 在列表中指定位置插入指定元素               |
     * | E remove(int index)           | E         | 删除列表中指定位置的元素                   |
     * | int indexOf(Object o)         | int       | 返回指定元素首次出现的索引，不存在返回-1   |
     * | int lastIndexOf(Object o)     | int       | 返回指定元素最后一次出现的索引             |
     * | List<E> subList(int from, to) | List<E>   | 返回从 from（包含）到 to（不包含）的子列表 |
     * | boolean addAll(int index, c)  | boolean   | 将指定集合中的所有元素插入到列表中         |
     * | ListIterator<E> listIterator()| ListIterator| 返回此列表元素的列表迭代器（按适当顺序）   |
     *
     *
     * ==============================================================================
     * 10.3.2 List接口的实现类
     * ==============================================================================
     *
     * List接口的实现类主要有ArrayList、LinkedList和Vector。
     * ArrayList：基于数组实现的List集合，允许重复元素，且元素的顺序就是添加的顺序。
     * LinkedList：基于链表实现的List集合，允许重复元素，且元素的顺序就是添加的顺序。
     * Vector：基于数组实现的List集合，允许重复元素，且元素的顺序就是添加的顺序。Vector是线程安全的，而ArrayList和LinkedList不是。
     *
     * List接口实现类对比表：
     * | 实现类     | 底层结构   | 随机访问 | 插入/删除 | 线程安全 | 适用场景               |
     * |------------|-----------|---------|----------|---------|------------------------|
     * | ArrayList  | 动态数组   | O(1)    | O(n)     | 否      | 频繁查询，少量增删     |
     * | LinkedList | 双向链表   | O(n)    | O(1)     | 否      | 频繁插入/删除          |
     * | Vector     | 动态数组   | O(1)    | O(n)     | 是      | 遗留代码，不推荐新项目 |
     *
     *
     * ==============================================================================
     * 10.3.3 Iterator迭代器
     * ==============================================================================
     *
     * Iterator迭代器是Java集合框架中用于遍历集合的接口。Iterator迭代器提供了一种统一的方式来遍历集合中的元素，而不需要了解集合的底层实现。
     * 在java.util包中提供了一个Iterator接口，Iterator接口是一个专门对集合进行迭代的迭代器，其常用方法如下：
     * | 方法名 | 功能描述 |
     * |----|------------------|
     * | boolean hasNext() | 如果迭代器还有元素，则返回true |
     * | E next() | 返回迭代器的下一个元素 |
     * | void remove() | 删除迭代器返回的最后一个元素 |
     * 使用Iterator迭代器时，需使用Collection接口的iterator()方法创建一个Iterator迭代器对象。具体步骤如下：
     * 1. 创建一个Collection集合对象，例如ArrayList对象。
     * 2. 调用Collection接口的iterator()方法，创建一个Iterator迭代器对象。
     * 3. 使用Iterator迭代器的hasNext()方法判断是否还有元素。
     * 4. 使用Iterator迭代器的next()方法获取下一个元素。
     * 5. 使用Iterator迭代器的remove()方法删除当前元素。
     *
     * Iterator 方法表：
     * | 方法名              | 返回值   | 功能描述                                       |
     * |---------------------|----------|------------------------------------------------|
     * | boolean hasNext()   | boolean  | 如果迭代器还有元素，则返回 true                 |
     * | E next()            | E        | 返回迭代器的下一个元素                          |
     * | void remove()       | void     | 删除迭代器返回的最后一个元素（安全删除）        |
     * | void forEachRemaining| void     | 对剩余的每个元素执行给定操作（JDK 8+）         |
     *
     *
     * ==============================================================================
     * 补充知识点：List 接口的其他常用方法
     * ==============================================================================
     *
     * | 方法名                        | 返回值    | 功能描述                                   |
     * |-------------------------------|-----------|--------------------------------------------|
     * | int indexOf(Object o)         | int       | 返回指定元素首次出现的索引，不存在返回 -1  |
     * | int lastIndexOf(Object o)     | int       | 返回指定元素最后一次出现的索引             |
     * | List<E> subList(int from, to) | List<E>   | 返回从 from（包含）到 to（不包含）的子列表 |
     * | boolean addAll(int index, c)  | boolean   | 将指定集合中的所有元素插入到列表中         |
     * | ListIterator<E> listIterator()| ListIterator| 返回此列表元素的列表迭代器（按适当顺序）   |
     *
     *
     * ==============================================================================
     * 补充知识点：ArrayList vs LinkedList 性能对比
     * ==============================================================================
     *
     * ArrayList 和 LinkedList 都是 List 接口的实现类，但它们的底层实现不同，导致性能特点也不同：
     *
     * ArrayList 特点：
     * - 基于动态数组实现，内存连续，随机访问性能优异 O(1)
     * - 在末尾添加元素性能好 O(1)，在中间插入/删除元素需要移动后续元素 O(n)
     * - 扩容时会有性能损耗（默认扩容 1.5 倍）
     * - 适用于：频繁查询、末尾添加的场景
     *
     * LinkedList 特点：
     * - 基于双向链表实现，随机访问需要从头/尾遍历 O(n)
     * - 在任意位置插入/删除元素只需要修改指针 O(1)，但定位位置需要 O(n)
     * - 额外开销：每个节点需要存储前驱和后继指针
     * - 适用于：频繁在中间插入/删除的场景
     *
     * 使用建议：
     * - 大多数情况下，推荐使用 ArrayList，因为随机访问更常见
     * - 如果需要在列表中间频繁插入/删除，考虑使用 LinkedList
     * - 如果只是作为队列使用，推荐使用 ArrayDeque 而非 LinkedList
     *
     *
     * ==============================================================================
     * 补充知识点：Vector 已过时（JDK 26 开发者必读）
     * ==============================================================================
     *
     * Vector 是 JDK 1.0 引入的线程安全的动态数组实现，但在 JDK 26 中已经不推荐使用：
     *
     * Vector 的问题：
     * - 所有方法都使用 synchronized 修饰，锁粒度太粗，性能较差
     * - 即使不需要线程安全的场景，也要承担同步开销
     * - 是遗留类（Legacy Class），与现代集合框架设计不兼容
     *
     * JDK 26 推荐的替代方案：
     * - 如果需要线程安全的 List，使用 Collections.synchronizedList(new ArrayList<>())
     * - 如果需要高并发场景，使用 java.util.concurrent.CopyOnWriteArrayList
     * - 如果不需要线程安全，直接使用 ArrayList
     *
     *
     * ==============================================================================
     * 补充知识点：JDK 26 推荐的 List 创建方式
     * ==============================================================================
     *
     * 1. 不可变 List（JDK 9+）：
     *    List<String> immutableList = List.of("A", "B", "C");
     *    - 创建后不能添加、删除或修改元素
     *    - 性能更好，内存占用更小
     *    - 线程安全
     *
     * 2. 可变 List（传统方式）：
     *    List<String> mutableList = new ArrayList<>();
     *    mutableList.add("A");
     *    mutableList.add("B");
     *    mutableList.add("C");
     *    - 创建后可以进行任何修改操作
     *    - 适用于需要动态添加/删除元素的场景
     *
     * 3. 使用 var 类型推断（JDK 10+）：
     *    var list = new ArrayList<String>();
     *    - 编译器自动推断类型，代码更简洁
     *
     *
     * ==============================================================================
     * 补充知识点：Iterator 的现代替代方案
     * ==============================================================================
     *
     * 1. for-each 循环（最常用）：
     *    for (String item : list) {
     *        System.out.println(item);
     *    }
     *    - 语法简洁，底层自动使用 Iterator
     *    - 不能在遍历时删除元素
     *
     * 2. forEach() 方法（JDK 8+）：
     *    list.forEach(item -> System.out.println(item));
     *    - 使用 Lambda 表达式，更简洁
     *    - 不能在遍历时删除元素
     *
     * 3. ListIterator（双向迭代器）：
     *    ListIterator<String> it = list.listIterator();
     *    - 支持向前和向后遍历
     *    - 支持在遍历时添加、修改、删除元素
     *    - 可以获取当前元素的索引
     *
     * 4. 流式遍历（JDK 8+）：
     *    list.stream().forEach(System.out::println);
     *    - 支持并行处理（parallelStream）
     *    - 可以配合 filter、map 等操作
     */

    public static void main(String[] args) {
        // ========================================================================
        // 示例 1：ArrayList 的基本操作
        // ========================================================================
        System.out.println("===== ArrayList 基本操作 =====");

        // 创建 ArrayList 集合
        List<String> list = new ArrayList<>();

        // add()：添加元素
        list.add("Apple");
        list.add("Banana");
        list.add("Orange");
        System.out.println("添加元素后：" + list);

        // get()：根据索引获取元素
        System.out.println("第一个元素：" + list.get(0));

        // set()：替换指定位置的元素
        list.set(1, "Blueberry");
        System.out.println("替换索引 1 后：" + list);

        // add(int index, E element)：在指定位置插入元素
        list.add(1, "Banana");
        System.out.println("在索引 1 插入后：" + list);

        // remove(int index)：删除指定位置的元素
        list.remove(1);
        System.out.println("删除索引 1 后：" + list);

        // size()：获取集合大小
        System.out.println("集合大小：" + list.size());


        // ========================================================================
        // 示例 2：List 接口的其他方法
        // ========================================================================
        System.out.println("\n===== List 接口的其他方法 =====");

        // indexOf()：获取元素首次出现的索引
        System.out.println("Apple 首次出现的索引：" + list.indexOf("Apple"));

        // lastIndexOf()：获取元素最后一次出现的索引
        list.add("Apple");
        System.out.println("Apple 最后一次出现的索引：" + list.lastIndexOf("Apple"));

        // subList()：获取子列表
        List<String> subList = list.subList(1, 3);
        System.out.println("子列表 [1, 3)：" + subList);

        // contains()：判断是否包含指定元素
        System.out.println("是否包含 Banana：" + list.contains("Banana"));


        // ========================================================================
        // 示例 3：Iterator 迭代器遍历
        // ========================================================================
        System.out.println("\n===== Iterator 迭代器遍历 =====");

        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");

        // 使用 Iterator 遍历
        Iterator<String> it = fruits.iterator();
        System.out.println("使用 Iterator 遍历：");
        while (it.hasNext()) {
            System.out.println("  " + it.next());
        }

        // 使用 Iterator 遍历并删除元素
        Iterator<String> it2 = fruits.iterator();
        System.out.println("\n遍历并删除包含 'a' 的元素：");
        while (it2.hasNext()) {
            String fruit = it2.next();
            if (fruit.toLowerCase().contains("a")) {
                it2.remove();
                System.out.println("  删除：" + fruit);
            }
        }
        System.out.println("删除后：" + fruits);


        // ========================================================================
        // 示例 4：ListIterator 双向迭代器
        // ========================================================================
        System.out.println("\n===== ListIterator 双向迭代器 =====");

        List<String> numbers = new ArrayList<>();
        numbers.add("One");
        numbers.add("Two");
        numbers.add("Three");

        // 正向遍历
        System.out.println("正向遍历：");
        ListIterator<String> listIt = numbers.listIterator();
        while (listIt.hasNext()) {
            System.out.println("  索引 " + listIt.nextIndex() + "：" + listIt.next());
        }

        // 反向遍历
        System.out.println("\n反向遍历：");
        while (listIt.hasPrevious()) {
            System.out.println("  索引 " + listIt.previousIndex() + "：" + listIt.previous());
        }

        // 遍历时修改元素
        System.out.println("\n遍历时修改元素：");
        ListIterator<String> modifyIt = numbers.listIterator();
        while (modifyIt.hasNext()) {
            String item = modifyIt.next();
            if (item.equals("Two")) {
                modifyIt.set("Modified");
            }
        }
        System.out.println("修改后：" + numbers);


        // ========================================================================
        // 示例 5：forEach() 方法遍历
        // ========================================================================
        System.out.println("\n===== forEach() 方法遍历 =====");

        List<String> colors = List.of("Red", "Green", "Blue");
        System.out.println("使用 forEach() 遍历：");
        colors.forEach(color -> System.out.println("  " + color));

        // 方法引用简写
        System.out.println("\n使用方法引用遍历：");
        colors.forEach(System.out::println);


        // ========================================================================
        // 示例 6：JDK 26 推荐的 List 创建方式
        // ========================================================================
        System.out.println("\n===== JDK 26 推荐的 List 创建方式 =====");

        // 不可变 List
        List<String> immutableList = List.of("A", "B", "C");
        System.out.println("不可变 List：" + immutableList);

        // 尝试修改不可变 List
        try {
            immutableList.add("D");
        } catch (UnsupportedOperationException e) {
            System.out.println("不可变 List 不允许修改！");
        }

        // 可变 List
        List<String> mutableList = new ArrayList<>();
        mutableList.add("X");
        mutableList.add("Y");
        mutableList.add("Z");
        System.out.println("可变 List：" + mutableList);

        // 使用 var 类型推断
        var inferredList = new ArrayList<String>();
        inferredList.add("Var");
        System.out.println("使用 var 创建的 List：" + inferredList);


        // ========================================================================
        // 示例 7：ArrayList vs LinkedList 性能对比
        // ========================================================================
        System.out.println("\n===== ArrayList vs LinkedList 性能对比 =====");

        // 随机访问性能对比
        int size = 100000;
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        for (int i = 0; i < size; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }

        // ArrayList 随机访问
        long start = System.nanoTime();
        for (int i = 0; i < size; i++) {
            arrayList.get(i);
        }
        long arrayListTime = System.nanoTime() - start;

        // LinkedList 随机访问
        start = System.nanoTime();
        for (int i = 0; i < size; i++) {
            linkedList.get(i);
        }
        long linkedListTime = System.nanoTime() - start;

        System.out.println("ArrayList 随机访问耗时：" + arrayListTime / 1000 + " μs");
        System.out.println("LinkedList 随机访问耗时：" + linkedListTime / 1000 + " μs");
        System.out.println("ArrayList 随机访问速度是 LinkedList 的 " + (linkedListTime / Math.max(arrayListTime, 1)) + " 倍");


        // ========================================================================
        // 示例 8：流式遍历（JDK 8+）
        // ========================================================================
        System.out.println("\n===== 流式遍历（JDK 8+） =====");

        List<String> words = List.of("Apple", "Banana", "Orange", "Grape", "Watermelon");

        // 过滤包含 'a' 的元素
        System.out.println("过滤包含 'a' 的元素：");
        words.stream()
                .filter(w -> w.toLowerCase().contains("a"))
                .forEach(w -> System.out.println("  " + w));

        // 转换为大写并排序
        System.out.println("\n转换为大写并排序：");
        words.stream()
                .map(String::toUpperCase)
                .sorted()
                .forEach(w -> System.out.println("  " + w));
    }
}
