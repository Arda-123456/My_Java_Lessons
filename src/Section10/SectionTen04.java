package Section10;

public class SectionTen04 {
    /**
     * 10.4 Set 集合
     *
     * Set 集合是由Set接口和Set接口的实现类组成的集合框架的一部分。Set 集合中的元素是不重复的，即 Set 集合中不允许有重复的元素。Set 集合中的元
     * 素是无序的，即 Set 集合中的元素没有固定的索引。Set 集合中的元素是不可重复的，即 Set 集合中的元素不能重复。Set集合中的元素只是简单地被存放
     * 在集合中。
     *
     * 10.4.1 Set 接口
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
     * 10.4.2 Set 接口的实现类
     *
     * Set接口的实现类主要有HashSet、LinkedHashSet和TreeSet。
     * HashSet：HashSet是Set接口的最常用实现类，它基于哈希表实现，允许存储null元素，不允许有重复元素，并且不保证元素的顺序。
     * LinkedHashSet：LinkedHashSet是Set接口的实现类，它基于哈希表和链表实现，允许存储null元素，不允许有重复元素，并且保证元素的插入顺序。
     * TreeSet：TreeSet是Set接口的实现类，它基于红黑树实现，不允许存储null元素，不允许有重复元素，并且保证元素的排序顺序。TreeSet不仅实现了
     * Set接口，还实现了java.util.SortedSet接口，因此TreeSet不仅可以作为Set集合使用，还可以作为SortedSet集合使用。在遍历
     *
     */
}

