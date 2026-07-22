package My_Java_Lessons.Section10.No10_4;

import java.util.*;

public class SectionTen04 {
    /**
     * 10.4 Set 集合
     *
     * Set 集合是由Set接口和Set接口的实现类组成的集合框架的一部分。Set 集合中的元素是不重复的，即 Set 集合中不允许有重复的元素。Set 集合中的元
     * 素是无序的，即 Set 集合中的元素没有固定的索引。Set 集合中的元素是不可重复的，即 Set 集合中的元素不能重复。Set集合中的元素只是简单地被存放
     * 在集合中。
     *
     *
     * ==============================================================================
     * 10.4.1 Set 接口
     * ==============================================================================
     *
     * Set接口继承了Collection接口，因此Set接口继承了Collection接口中的所有方法。
     * 由于Set集合中的元素不能重复，因此在向Set集合中添加元素时，需要先判断新增元素是否已经存在于集合中，再确定是否执行添加操作。如果添加的元素已经
     * 存在于Set集合中，则添加操作将失败。例如，向使用HashSet实现的Set集合中添加元素的流程如下：
     * 使用add()方法向Set集合中添加元素
     * 1. 创建一个HashSet对象。
     * 2. 调用HashSet对象的add()方法，将元素添加到集合中。
     * 3. 根据哈希值计算元素的存储位置
     * 4. 判断该存储位置是否已经存在元素，如果不存在则添加元素，如果存在则不添加元素
     *      是：调用equals()方法比较元素，如果相等则不添加元素，如果不相等则添加元素→舍弃新增元素
     *      否：将新增元素添加到集合中
     * 5. 如果元素成功添加到集合中，则返回true，否则返回false。
     *
     * Set接口中定义了两个方法，用于判断Set集合中是否包含某个元素，以及用于获取Set集合中元素个数的方法。
     * 1. boolean contains(Object o)：判断Set集合中是否包含指定的元素o。
     * 2. int size()：返回Set集合中元素的个数。
     *
     *
     * ==============================================================================
     * 10.4.2 Set 接口的实现类
     * ==============================================================================
     *
     * Set接口的实现类主要有：HashSet、LinkedHashSet和TreeSet。
     * HashSet：HashSet是Set接口的最常用实现类，它基于哈希表实现，允许存储null元素，不允许有重复元素，并且不保证元素的顺序。
     * LinkedHashSet：LinkedHashSet是Set接口的实现类，它基于哈希表和链表实现，允许存储null元素，不允许有重复元素，并且保证元素的插入顺序。
     * TreeSet：TreeSet是Set接口的实现类，它基于红黑树实现，不允许存储null元素，不允许有重复元素，并且保证元素的排序顺序。TreeSet不仅实现了
     * Set接口，还实现了java.util.SortedSet接口，因此TreeSet不仅可以作为Set集合使用，还可以作为SortedSet集合使用。因此在遍历使用TreeSet类
     * 实现的Set集合中的元素时，会默认地将元素按升序排列。在创建TreeSet对象时，可以通过使用Comparator接口来自定义元素的排序规则（降序）。
     *
     * 如果想指定TreeSet的排序规则，可以在实例化TreeSet对象时，通过传入一个Comparator对象（将一个已经写好的比较器作为构造参数传入）来实现。
     * 例如：
     * new TreeSet<>(new Comparator<Integer>() {
     *     @Override
     *     public int compare(Integer o1, Integer o2) {
     *         return o2 - o1;
     *     }
     * });
     * 或者让TreeSet中的所有元素都实现Comparable接口，并重写compareTo()方法，指定元素的排序规则。
     * 例如：
     * class MyComparator implements Comparator<Integer> {
     *     @Override
     *     public int compare(Integer o1, Integer o2) {
     *         return o2 - o1;
     *     }
     * }
     *
     * TreeSet类还可以使用Lambda表达式来实现元素的排序规则。
     * 例如：
     * new TreeSet<>((o1, o2) -> o2 - o1);
     *
     * 一些其他操作集合中的元素的方法：
     * | 方法名              | 功能描述                                         |
     * |---------------------|--------------------------------------------------|
     * | first()             | 返回Set集合中的第一个元素                         |
     * | last()              | 返回Set集合中的最后一个元素                       |
     * | higher(E e)         | 返回Set集合中大于给定元素e的最小元素              |
     * | lower(E e)          | 返回Set集合中小于给定元素e的最大元素              |
     * | pollFirst()         | 移除并返回Set集合中的第一个元素                   |
     * | pollLast()          | 移除并返回Set集合中的最后一个元素                 |
     * | comparator()        | 返回Set集合中元素的比较器                         |
     * | headSet(E e)        | 返回Set集合中所有小于给定元素e的元素              |
     * | tailSet(E e)        | 返回Set集合中所有大于给定元素e的元素              |
     * | subSet(E e1, E e2)  | 返回Set集合中所有大于给定元素e1且小于给定元素e2的元素 |
     *
     *
     * ==============================================================================
     * 补充知识点：Set 接口实现类对比表
     * ==============================================================================
     *
     * | 实现类        | 底层结构        | 允许 null | 元素顺序     | 查找性能       | 适用场景                 |
     * |--------------|-----------------|----------|-------------|---------------|--------------------------|
     * | HashSet      | 哈希表          | 是       | 无序         | O(1) - 快     | 去重、快速查找           |
     * | LinkedHashSet| 哈希表+双向链表  | 是       | 插入顺序     | O(1) - 快     | 需要保持插入顺序的去重   |
     * | TreeSet      | 红黑树          | 否       | 排序顺序     | O(log n) - 中 | 需要排序的场景           |
     *
     *
     * ==============================================================================
     * HashSet 的去重原理
     * ==============================================================================
     *
     * HashSet 判断两个元素是否重复的依据：
     * 1. 先调用元素的 hashCode() 方法计算哈希值
     * 2. 如果哈希值不同，则元素一定不同，直接添加
     * 3. 如果哈希值相同，再调用 equals() 方法比较
     *    - equals() 返回 true：元素重复，不添加
     *    - equals() 返回 false：元素不重复，添加（哈希冲突）
     *
     * 因此，自定义类如果需要存入 HashSet，必须同时重写 hashCode() 和 equals() 方法。
     *
     *
     * ==============================================================================
     * JDK 26 推荐的 Set 创建方式
     * ==============================================================================
     *
     * 1. 不可变 Set（JDK 9+）：
     *    Set<String> immutableSet = Set.of("A", "B", "C");
     *    - 不允许 null 元素
     *    - 不允许重复元素
     *    - 不保证遍历顺序
     *
     * 2. 可变 Set（传统方式）：
     *    Set<String> mutableSet = new HashSet<>();
     *    mutableSet.add("A");
     *
     * 3. 从集合创建不可变 Set（JDK 10+）：
     *    Set<String> copy = Set.copyOf(existingSet);
     *    - 创建现有 Set 的不可变副本
     *
     *
     * ==============================================================================
     * 自定义类存入 HashSet 的注意事项
     * ==============================================================================
     *
     * 当自定义类需要存入 HashSet 或作为 HashMap 的键时，必须重写 hashCode() 和 equals() 方法：
     * - 如果只重写 equals() 而不重写 hashCode()，两个逻辑上相等的对象可能被存储在不同的哈希桶中
     * - 如果只重写 hashCode() 而不重写 equals()，两个哈希值相同的对象可能被判断为不相等
     * - 两者必须同时重写，且保持一致：equals() 返回 true 的两个对象，hashCode() 必须返回相同的值
     *
     * JDK 26 推荐使用 java.util.Objects.equals() 和 Objects.hash() 来简化重写。
     */

    public static void main(String[] args) {
        // ========================================================================
        // 示例 1：HashSet 的基本操作
        // ========================================================================
        System.out.println("===== HashSet 基本操作 =====");

        // 创建 HashSet 集合
        Set<String> hashSet = new HashSet<>();

        // add()：添加元素
        hashSet.add("Apple");
        hashSet.add("Banana");
        hashSet.add("Orange");
        hashSet.add("Apple"); // 重复添加，不会生效
        System.out.println("HashSet 元素：" + hashSet);

        // add() 返回值演示
        boolean added = hashSet.add("Grape");
        System.out.println("添加 Grape 成功：" + added);
        boolean addedAgain = hashSet.add("Apple");
        System.out.println("再次添加 Apple 成功：" + addedAgain);

        // contains()：判断是否包含元素
        System.out.println("是否包含 Banana：" + hashSet.contains("Banana"));

        // remove()：移除元素
        hashSet.remove("Banana");
        System.out.println("移除 Banana 后：" + hashSet);

        // size()：获取元素个数
        System.out.println("元素个数：" + hashSet.size());

        // HashSet 允许存储 null
        hashSet.add(null);
        System.out.println("添加 null 后：" + hashSet);


        // ========================================================================
        // 示例 2：LinkedHashSet 保持插入顺序
        // ========================================================================
        System.out.println("\n===== LinkedHashSet 保持插入顺序 =====");

        Set<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("Orange");
        linkedHashSet.add("Apple");
        linkedHashSet.add("Banana");

        // LinkedHashSet 按插入顺序遍历
        System.out.println("LinkedHashSet（插入顺序）：" + linkedHashSet);

        // 对比 HashSet 的无序性
        Set<String> plainHashSet = new HashSet<>();
        plainHashSet.add("Orange");
        plainHashSet.add("Apple");
        plainHashSet.add("Banana");
        System.out.println("HashSet（无序）：" + plainHashSet);


        // ========================================================================
        // 示例 3：TreeSet 的排序特性
        // ========================================================================
        System.out.println("\n===== TreeSet 的排序特性 =====");

        // TreeSet 默认按升序排列
        Set<Integer> treeSet = new TreeSet<>();
        treeSet.add(5);
        treeSet.add(1);
        treeSet.add(3);
        treeSet.add(2);
        treeSet.add(4);
        System.out.println("TreeSet（升序）：" + treeSet);

        // TreeSet 不允许存储 null
        try {
            treeSet.add(null); // 抛出 NullPointerException
        } catch (NullPointerException e) {
            System.out.println("TreeSet 不允许存储 null！");
        }


        // ========================================================================
        // 示例 4：TreeSet 自定义排序规则
        // ========================================================================
        System.out.println("\n===== TreeSet 自定义排序规则 =====");

        // 方式一：使用匿名内部类实现降序
        Set<Integer> descendingSet1 = new TreeSet<>(new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2 - o1;
            }
        });
        descendingSet1.add(5);
        descendingSet1.add(1);
        descendingSet1.add(3);
        System.out.println("匿名内部类降序：" + descendingSet1);

        // 方式二：使用 Lambda 表达式实现降序
        Set<Integer> descendingSet2 = new TreeSet<>((o1, o2) -> o2 - o1);
        descendingSet2.add(5);
        descendingSet2.add(1);
        descendingSet2.add(3);
        System.out.println("Lambda 降序：" + descendingSet2);

        // 方式三：使用 Comparator.reverseOrder()
        Set<Integer> descendingSet3 = new TreeSet<>(Comparator.reverseOrder());
        descendingSet3.add(5);
        descendingSet3.add(1);
        descendingSet3.add(3);
        System.out.println("Comparator.reverseOrder() 降序：" + descendingSet3);


        // ========================================================================
        // 示例 5：TreeSet 的导航方法
        // ========================================================================
        System.out.println("\n===== TreeSet 的导航方法 =====");

        TreeSet<Integer> navSet = new TreeSet<>();
        navSet.add(10);
        navSet.add(20);
        navSet.add(30);
        navSet.add(40);
        navSet.add(50);
        System.out.println("TreeSet 元素：" + navSet);

        // first() 和 last()
        System.out.println("第一个元素：" + navSet.first());
        System.out.println("最后一个元素：" + navSet.last());

        // higher() 和 lower()
        System.out.println("大于 20 的最小元素：" + navSet.higher(20));
        System.out.println("小于 30 的最大元素：" + navSet.lower(30));

        // headSet()、tailSet()、subSet()
        System.out.println("小于 30 的元素：" + navSet.headSet(30));
        System.out.println("大于等于 30 的元素：" + navSet.tailSet(30));
        System.out.println("[20, 40) 范围内的元素：" + navSet.subSet(20, 40));

        // pollFirst() 和 pollLast()
        System.out.println("移除并返回第一个元素：" + navSet.pollFirst());
        System.out.println("移除并返回最后一个元素：" + navSet.pollLast());
        System.out.println("操作后元素：" + navSet);


        // ========================================================================
        // 示例 6：自定义类存入 HashSet
        // ========================================================================
        System.out.println("\n===== 自定义类存入 HashSet =====");

        Set<Student> studentSet = new HashSet<>();
        studentSet.add(new Student("张三", 20));
        studentSet.add(new Student("李四", 21));
        studentSet.add(new Student("张三", 20)); // 重复元素，不会添加

        System.out.println("学生集合大小：" + studentSet.size());
        for (Student s : studentSet) {
            System.out.println("  " + s);
        }


        // ========================================================================
        // 示例 7：JDK 26 推荐的 Set 创建方式
        // ========================================================================
        System.out.println("\n===== JDK 26 推荐的 Set 创建方式 =====");

        // 不可变 Set
        Set<String> immutableSet = Set.of("A", "B", "C");
        System.out.println("不可变 Set：" + immutableSet);

        // 尝试修改不可变 Set
        try {
            immutableSet.add("D");
        } catch (UnsupportedOperationException e) {
            System.out.println("不可变 Set 不允许修改！");
        }

        // 尝试添加 null
        try {
            Set.of("A", null, "B"); // Set.of 不允许 null
        } catch (NullPointerException e) {
            System.out.println("Set.of 不允许 null 元素！");
        }

        // 从现有集合创建不可变副本
        Set<String> copySet = Set.copyOf(plainHashSet);
        System.out.println("不可变副本：" + copySet);


        // ========================================================================
        // 示例 8：Set 的交集、并集、差集运算
        // ========================================================================
        System.out.println("\n===== Set 的交集、并集、差集运算 =====");

        Set<Integer> setA = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));
        Set<Integer> setB = new HashSet<>(Arrays.asList(3, 4, 5, 6, 7));
        System.out.println("集合 A：" + setA);
        System.out.println("集合 B：" + setB);

        // 交集：A ∩ B
        Set<Integer> intersection = new HashSet<>(setA);
        intersection.retainAll(setB);
        System.out.println("交集 A ∩ B：" + intersection);

        // 并集：A ∪ B
        Set<Integer> union = new HashSet<>(setA);
        union.addAll(setB);
        System.out.println("并集 A ∪ B：" + union);

        // 差集：A - B
        Set<Integer> difference = new HashSet<>(setA);
        difference.removeAll(setB);
        System.out.println("差集 A - B：" + difference);
    }
}

/**
 * 自定义类存入 HashSet 时，必须重写 hashCode() 和 equals() 方法
 */
class Student {
    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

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

    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age + "}";
    }
}
