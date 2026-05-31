package Section24.No24_6;

import java.util.*;
import java.util.stream.*;
import java.util.function.*;

/**
 * Lambda与Stream API —— 集合的声明式处理
 *
 * <p>本节演示以下内容：
 * <ul>
 *   <li>24.6.1 Stream简介</li>
 *   <li>24.6.2 中间操作：filter / map / sorted / distinct / limit / skip</li>
 *   <li>24.6.3 终端操作：forEach / collect / reduce / count / anyMatch / allMatch</li>
 *   <li>24.6.4 集合的Lambda风格遍历与处理</li>
 * </ul>
 *
 * <p><b>Stream 不是数据结构，而是数据的"流水线"视图。</b>
 * 它不存储数据，而是按需处理。操作分为中间操作（惰性）和终端操作（求值）。
 *
 * @author 教学示例
 * @version 1.0
 */
public class StreamDemo {

    // ========================================
    // 辅助数据
    // ========================================

    static class Person {
        String name;
        int age;
        String city;

        Person(String name, int age, String city) {
            this.name = name;
            this.age = age;
            this.city = city;
        }

        public String getName() { return name; }
        public int getAge() { return age; }
        public String getCity() { return city; }

        @Override
        public String toString() {
            return name + "(" + age + "岁, " + city + ")";
        }
    }

    private static final List<Person> people = Arrays.asList(
            new Person("张三", 25, "北京"),
            new Person("李四", 17, "上海"),
            new Person("王五", 30, "北京"),
            new Person("赵六", 22, "广州"),
            new Person("孙七", 16, "上海"),
            new Person("周八", 28, "北京"),
            new Person("吴九", 35, "深圳"),
            new Person("郑十", 19, "广州")
    );

    private static final List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

    // ========================================
    // 24.6.1 Stream简介
    // ========================================

    /**
     * Stream 的核心概念
     *
     * <pre>
     *   数据源  →  中间操作（惰性）  →  终端操作（求值）
     *   list    →  .filter().map()  →  .toList() / .forEach()
     *           →  可链式调用多次    →  只能调用一次
     * </pre>
     */
    public static void demoStreamIntro() {
        System.out.println("========== 24.6.1 Stream简介 ==========\n");

        // Stream的特点
        System.out.println("Stream 核心特点：");
        System.out.println("  1. 不存储数据 — 只是数据的'视图'");
        System.out.println("  2. 函数式风格 — 声明式，描述'做什么'而非'怎么做'");
        System.out.println("  3. 惰性求值 — 中间操作不会立即执行");
        System.out.println("  4. 可链式调用 — 形成处理流水线");
        System.out.println("  5. 一次性 — 终端操作后Stream就关闭了\n");

        // 基本示例
        System.out.println("【基本示例】筛选>5的偶数并求平方：");
        List<Integer> result = numbers.stream()
                .filter(n -> n > 5)      // 中间操作：过滤
                .filter(n -> n % 2 == 0) // 中间操作：再次过滤
                .map(n -> n * n)         // 中间操作：映射
                .toList();               // JDK 16+ 终端操作：收集

        System.out.println("  输入：" + numbers);
        System.out.println("  输出：" + result);
    }

    // ========================================
    // 24.6.2 中间操作
    // ========================================

    /**
     * filter —— 过滤
     * 保留满足条件的元素
     */
    public static void demoFilter() {
        System.out.println("\n---------- filter 过滤 ----------\n");

        // 筛选成年人（>=18岁）
        List<Person> adults = people.stream()
                .filter(p -> p.getAge() >= 18)
                .toList();
        System.out.println("成年人(>=18)：");
        adults.forEach(p -> System.out.println("  " + p));

        // 筛选北京的人
        List<Person> beijingers = people.stream()
                .filter(p -> "北京".equals(p.getCity()))
                .toList();
        System.out.println("北京人：");
        beijingers.forEach(p -> System.out.println("  " + p));

        // 组合条件
        List<Person> beijingAdults = people.stream()
                .filter(p -> p.getAge() >= 18)
                .filter(p -> "北京".equals(p.getCity()))
                .toList();
        System.out.println("北京的成年人：");
        beijingAdults.forEach(p -> System.out.println("  " + p));
    }

    /**
     * map —— 映射/转换
     * 将每个元素转换成另一种形式
     */
    public static void demoMap() {
        System.out.println("\n---------- map 映射 ----------\n");

        // 类型转换：Person → String（姓名）
        List<String> names = people.stream()
                .map(Person::getName)
                .toList();
        System.out.println("所有人名：" + names);

        // 计算：数字 → 平方
        List<Integer> squares = numbers.stream()
                .map(n -> n * n)
                .toList();
        System.out.println("平方值：" + squares);

        // 提取年龄
        List<Integer> ages = people.stream()
                .map(Person::getAge)
                .toList();
        System.out.println("所有人年龄：" + ages);

        // mapToInt：返回 IntStream（避免装箱）
        int totalAge = people.stream()
                .mapToInt(Person::getAge)
                .sum();
        System.out.println("总年龄（mapToInt + sum）：" + totalAge);
    }

    /**
     * sorted —— 排序
     */
    public static void demoSorted() {
        System.out.println("\n---------- sorted 排序 ----------\n");

        // 自然排序
        List<String> names = people.stream()
                .map(Person::getName)
                .sorted()
                .toList();
        System.out.println("按姓名排序：" + names);

        // 按年龄升序
        List<Person> byAge = people.stream()
                .sorted(Comparator.comparingInt(Person::getAge))
                .toList();
        System.out.println("按年龄升序：");
        byAge.forEach(p -> System.out.println("  " + p));

        // 按年龄降序
        List<Person> byAgeDesc = people.stream()
                .sorted(Comparator.comparingInt(Person::getAge).reversed())
                .toList();
        System.out.println("按年龄降序：");
        byAgeDesc.forEach(p -> System.out.println("  " + p));

        // 多级排序：先城市，再年龄
        List<Person> byCityThenAge = people.stream()
                .sorted(Comparator.comparing(Person::getCity)
                        .thenComparingInt(Person::getAge))
                .toList();
        System.out.println("先城市后年龄：");
        byCityThenAge.forEach(p -> System.out.println("  " + p));
    }

    /**
     * distinct —— 去重
     */
    public static void demoDistinct() {
        System.out.println("\n---------- distinct 去重 ----------\n");

        List<Integer> dupNumbers = Arrays.asList(1, 2, 2, 3, 3, 3, 4, 5, 5);
        List<Integer> unique = dupNumbers.stream()
                .distinct()
                .toList();
        System.out.println("去重前：" + dupNumbers);
        System.out.println("去重后：" + unique);

        // 提取不重复的城市
        List<String> cities = people.stream()
                .map(Person::getCity)
                .distinct()
                .sorted()
                .toList();
        System.out.println("不重复城市：" + cities);
    }

    /**
     * limit / skip —— 截取 / 跳过
     */
    public static void demoLimitSkip() {
        System.out.println("\n---------- limit / skip ----------\n");

        // limit：取前N个
        List<Integer> first3 = numbers.stream()
                .limit(3)
                .toList();
        System.out.println("limit(3)：" + first3);

        // skip：跳过前N个
        List<Integer> skip3 = numbers.stream()
                .skip(3)
                .toList();
        System.out.println("skip(3) ：" + skip3);

        // 分页：跳过2个，取3个
        List<Person> page = people.stream()
                .skip(2)
                .limit(3)
                .toList();
        System.out.println("分页(skip2,limit3)：");
        page.forEach(p -> System.out.println("  " + p));
    }

    /**
     * flatMap —— 扁平映射
     * 将每个元素映射为Stream，然后合并为一个Stream
     */
    public static void demoFlatMap() {
        System.out.println("\n---------- flatMap 扁平映射 ----------\n");

        List<List<String>> nested = Arrays.asList(
                Arrays.asList("a", "b", "c"),
                Arrays.asList("d", "e"),
                Arrays.asList("f", "g", "h")
        );

        // flatMap 将嵌套结构展平
        List<String> flat = nested.stream()
                .flatMap(List::stream)   // 每个List → Stream
                .toList();
        System.out.println("嵌套：" + nested);
        System.out.println("展平：" + flat);

        // 实际应用：提取所有人的技能
        // （此处用字符拆分模拟）
        List<String> words = Arrays.asList("Hello", "World");
        List<String> chars = words.stream()
                .flatMap(w -> Arrays.stream(w.split("")))
                .distinct()
                .toList();
        System.out.println("拆分为字符：" + chars);
    }

    // ========================================
    // 24.6.3 终端操作
    // ========================================

    /**
     * forEach / forEachOrdered —— 遍历
     */
    public static void demoForEach() {
        System.out.println("\n========== 24.6.3 终端操作 ==========\n");
        System.out.println("---------- forEach 遍历 ----------\n");

        System.out.println("所有人员（Lambda风格遍历）：");
        people.stream()
                .map(Person::getName)
                .forEach(name -> System.out.println("  👤 " + name));

        System.out.println("\n并行流遍历（顺序可能不同）：");
        people.parallelStream()
                .map(Person::getName)
                .forEach(name -> System.out.print(name + " "));
        System.out.println();
    }

    /**
     * collect —— 收集
     * 最强大的终端操作之一
     */
    public static void demoCollect() {
        System.out.println("\n---------- collect 收集 ----------\n");

        // --- 收集为 List ---
        List<String> names = people.stream()
                .map(Person::getName)
                .collect(Collectors.toList());  // 可变列表
        // JDK 16+ 简化：.toList()  // 不可变列表
        System.out.println("collect → List：" + names);

        // --- 收集为 Set ---
        Set<String> cities = people.stream()
                .map(Person::getCity)
                .collect(Collectors.toSet());
        System.out.println("collect → Set：" + cities);

        // --- 收集为 Map ---
        Map<String, Integer> nameAgeMap = people.stream()
                .collect(Collectors.toMap(
                        Person::getName,    // key: 姓名
                        Person::getAge      // value: 年龄
                ));
        System.out.println("collect → Map<姓名,年龄>：" + nameAgeMap);

        // --- 分组：按城市分组 ---
        Map<String, List<Person>> byCity = people.stream()
                .collect(Collectors.groupingBy(Person::getCity));
        System.out.println("\n按城市分组：");
        byCity.forEach((city, persons) ->
                System.out.println("  " + city + " → " + persons));

        // --- 分区：按是否成年 ---
        Map<Boolean, List<Person>> adultPartition = people.stream()
                .collect(Collectors.partitioningBy(p -> p.getAge() >= 18));
        System.out.println("\n按是否成年分区：");
        System.out.println("  成年人：" + adultPartition.get(true));
        System.out.println("  未成年：" + adultPartition.get(false));

        // --- joining：字符串拼接 ---
        String joined = people.stream()
                .map(Person::getName)
                .collect(Collectors.joining(", ", "[", "]"));
        System.out.println("\njoining拼接：" + joined);
    }

    /**
     * reduce —— 归约
     * 将所有元素聚合为一个值
     */
    public static void demoReduce() {
        System.out.println("\n---------- reduce 归约 ----------\n");

        // 求和
        int sum = numbers.stream()
                .reduce(0, (a, b) -> a + b);
        System.out.println("reduce 求和：" + sum);
        // 等价于
        System.out.println("  .mapToInt(n->n).sum() = " + numbers.stream().mapToInt(n -> n).sum());

        // 求最大值
        int max = numbers.stream()
                .reduce(Integer.MIN_VALUE, Integer::max);
        System.out.println("reduce 求最大值：" + max);

        // 求乘积
        int product = numbers.stream()
                .reduce(1, (a, b) -> a * b);
        System.out.println("reduce 求乘积：" + product);

        // 字符串拼接
        String concat = people.stream()
                .map(Person::getName)
                .reduce("", (a, b) -> a + (a.isEmpty() ? "" : ", ") + b);
        System.out.println("reduce 拼接：" + concat);
    }

    /**
     * 统计型终端操作
     */
    public static void demoStatistics() {
        System.out.println("\n---------- 统计型终端操作 ----------\n");

        // count —— 计数
        long adultCount = people.stream()
                .filter(p -> p.getAge() >= 18)
                .count();
        System.out.println("成年人数：" + adultCount);

        // anyMatch —— 任一匹配
        boolean hasTeen = people.stream()
                .anyMatch(p -> p.getAge() < 18);
        System.out.println("存在未成年人？" + hasTeen);

        // allMatch —— 全部匹配
        boolean allAdult = people.stream()
                .allMatch(p -> p.getAge() >= 18);
        System.out.println("全是成年人？" + allAdult);

        // noneMatch —— 无一匹配
        boolean noneOld = people.stream()
                .noneMatch(p -> p.getAge() > 60);
        System.out.println("没有60岁以上？" + noneOld);

        // findFirst —— 找第一个
        Optional<Person> first = people.stream()
                .filter(p -> p.getAge() > 30)
                .findFirst();
        first.ifPresent(p -> System.out.println("第一个>30岁：" + p));

        // findAny —— 找任意一个（并行流时更高效）
        Optional<Person> any = people.stream()
                .filter(p -> "广州".equals(p.getCity()))
                .findAny();
        any.ifPresent(p -> System.out.println("任意一个广州人：" + p));

        // 数值统计
        IntSummaryStatistics stats = people.stream()
                .mapToInt(Person::getAge)
                .summaryStatistics();
        System.out.println("\n年龄统计：");
        System.out.println("  人数：" + stats.getCount());
        System.out.println("  总和：" + stats.getSum());
        System.out.println("  最小值：" + stats.getMin());
        System.out.println("  最大值：" + stats.getMax());
        System.out.println("  平均值：" + String.format("%.1f", stats.getAverage()));
    }

    // ========================================
    // 24.6.4 综合实战
    // ========================================

    /**
     * 综合演示 —— 多个Stream操作组合
     */
    public static void demoComprehensive() {
        System.out.println("\n========== 综合实战 ==========\n");

        // 实战1：找出北京成年人，按年龄降序，取前2名
        System.out.println("实战1：北京成年人Top2（按年龄降序）");
        List<Person> top2 = people.stream()
                .filter(p -> "北京".equals(p.getCity()))
                .filter(p -> p.getAge() >= 18)
                .sorted(Comparator.comparingInt(Person::getAge).reversed())
                .limit(2)
                .toList();
        top2.forEach(p -> System.out.println("  🏆 " + p));

        // 实战2：按城市统计平均年龄
        System.out.println("\n实战2：各城市平均年龄");
        Map<String, Double> avgAgeByCity = people.stream()
                .collect(Collectors.groupingBy(
                        Person::getCity,
                        Collectors.averagingInt(Person::getAge)
                ));
        avgAgeByCity.forEach((city, avg) ->
                System.out.println("  " + city + "：" + String.format("%.1f岁", avg)));

        // 实战3：命令式 vs Stream 对比
        System.out.println("\n实战3：命令式 vs Stream（筛选、转换、排序）");
        System.out.println("  需求：找出年龄>=18的人名，按长度排序，用逗号连接");

        // 命令式
        List<String> temp = new ArrayList<>();
        for (Person p : people) {
            if (p.getAge() >= 18) {
                temp.add(p.getName());
            }
        }
        temp.sort((a, b) -> Integer.compare(a.length(), b.length()));
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < temp.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(temp.get(i));
        }
        System.out.println("  命令式：" + sb.toString());

        // Stream式（1行搞定）
        String streamResult = people.stream()
                .filter(p -> p.getAge() >= 18)
                .map(Person::getName)
                .sorted(Comparator.comparingInt(String::length))
                .collect(Collectors.joining(", "));
        System.out.println("  Stream：" + streamResult);
    }

    // ========================================
    // 24.6 总结速查表
    // ========================================

    public static void printSummaryTable() {
        System.out.println("\n\n========== Stream API 速查表 ==========\n");

        System.out.println("┌──────────────────────┬──────────┬──────────────────────────────────────┐");
        System.out.println("│ 操作                   │ 类型      │ 说明                                   │");
        System.out.println("├──────────────────────┼──────────┼──────────────────────────────────────┤");
        System.out.println("│ filter(Predicate)     │ 中间/惰性  │ 保留满足条件的元素                        │");
        System.out.println("│ map(Function)         │ 中间/惰性  │ 将元素转换为另一种形式                     │");
        System.out.println("│ flatMap(Function)     │ 中间/惰性  │ 扁平化映射（一对多展开）                   │");
        System.out.println("│ sorted()/sorted(Cmp)  │ 中间/惰性  │ 排序                                    │");
        System.out.println("│ distinct()            │ 中间/惰性  │ 去重                                    │");
        System.out.println("│ limit(n)              │ 中间/惰性  │ 取前n个                                 │");
        System.out.println("│ skip(n)               │ 中间/惰性  │ 跳过前n个                               │");
        System.out.println("│ peek(Consumer)        │ 中间/惰性  │ 调试用，执行操作但不改变元素               │");
        System.out.println("├──────────────────────┼──────────┼──────────────────────────────────────┤");
        System.out.println("│ forEach(Consumer)     │ 终端       │ 遍历每个元素                             │");
        System.out.println("│ collect(Collector)    │ 终端       │ 收集到集合                              │");
        System.out.println("│ toList()              │ 终端       │ JDK 16+ 收集为不可变List                │");
        System.out.println("│ reduce(identity, op)  │ 终端       │ 归约聚合                                │");
        System.out.println("│ count()               │ 终端       │ 计数                                    │");
        System.out.println("│ anyMatch/allMatch     │ 终端       │ 条件判断                                │");
        System.out.println("│ findFirst/findAny     │ 终端       │ 查找元素                                │");
        System.out.println("│ min()/max()           │ 终端       │ 找最小/最大值                            │");
        System.out.println("└──────────────────────┴──────────┴──────────────────────────────────────┘");
    }

    // ========================================
    // main 方法
    // ========================================

    public static void main(String[] args) {
        demoStreamIntro();

        System.out.println("\n========== 24.6.2 中间操作 ==========");
        demoFilter();
        demoMap();
        demoSorted();
        demoDistinct();
        demoLimitSkip();
        demoFlatMap();

        System.out.println("\n========== 24.6.3 终端操作 ==========");
        demoForEach();
        demoCollect();
        demoReduce();
        demoStatistics();

        demoComprehensive();
        printSummaryTable();

        System.out.println("\n========== 24.6 总结 ==========");
        System.out.println("1. Stream不是数据结构，是数据流水线");
        System.out.println("2. 中间操作惰性求值，终端操作触发计算");
        System.out.println("3. 最常用操作：filter → map → sorted → collect/toList");
        System.out.println("4. Lambda让集合处理从命令式变为声明式，大幅提升可读性");
    }
}
