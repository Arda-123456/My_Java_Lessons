package My_Java_Lessons.Section24.No24_1;

import java.util.*;

/**
 * Lambda表达式概述 —— 从匿名内部类到Lambda的演进
 *
 * <p>本节演示以下内容：
 * <ul>
 *   <li>24.1.1 什么是Lambda表达式</li>
 *   <li>24.1.2 为什么需要Lambda —— 匿名内部类的局限与"代码即数据"思想</li>
 *   <li>24.1.3 Lambda表达式与函数式编程</li>
 * </ul>
 *
 * <p><b>核心思想：把"行为"作为参数传递。</b>
 * Lambda表达式由 Java 8（2014年）引入，至 JDK 25 LTS 已成为日常开发的核心工具。
 *
 * @author 教学示例
 * @version 1.0
 */
public class LambdaOverviewDemo {

    // ========================================
    // 24.1.1 什么是Lambda表达式
    // ========================================

    /**
     * 演示：匿名内部类 vs Lambda 表达式
     *
     * <p>场景：创建一个线程，打印一句话。
     * 对比三种写法：传统类 → 匿名内部类 → Lambda表达式
     */
    public static void demoBasicComparison() {
        System.out.println("========== 24.1.1 什么是Lambda表达式 ==========\n");

        // ---------- 方式1：传统写法 — 单独定义一个类 ----------
        // 需要单独创建文件，代码分散

        // ---------- 方式2：匿名内部类 ----------
        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("【匿名内部类】Hello, 我是匿名内部类创建的线程！");
            }
        });
        t1.start();
        try { t1.join(); } catch (InterruptedException ignored) {}

        // ---------- 方式3：Lambda表达式 ----------
        Thread t2 = new Thread(() -> {
            System.out.println("【Lambda表达式】Hello, 我是Lambda创建的线程！");
        });
        t2.start();
        try { t2.join(); } catch (InterruptedException ignored) {}

        System.out.println("\n👉 对比：匿名内部类需要5行代码，Lambda只需1行！");
        System.out.println("👉 Lambda本质：把一段『行为代码』当作参数传给方法。\n");
    }

    // ========================================
    // 24.1.2 为什么需要Lambda表达式
    // ========================================

    /**
     * 演示：匿名内部类的局限
     *
     * <p>匿名内部类的问题：
     * <ol>
     *   <li>语法臃肿：必须写 new Xxx() { @Override ... }，代码冗长</li>
     *   <li>可读性差：核心逻辑淹没在模板代码中</li>
     *   <li>this 语义混乱：匿名内部类的 this 指向自身，而非外部类</li>
     *   <li>每次使用都创建新的 .class 文件</li>
     * </ol>
     */
    public static void demoAnonymousClassLimitations() {
        System.out.println("========== 24.1.2 为什么需要Lambda ==========\n");

        // 场景：对字符串列表排序
        List<String> names = Arrays.asList("Charlie", "Alice", "Bob", "David");

        // 旧写法：匿名内部类 —— 7行代码，核心逻辑只有1行
        System.out.println("【匿名内部类 — 集合排序】");
        List<String> list1 = new ArrayList<>(names);
        Collections.sort(list1, new Comparator<String>() {
            @Override
            public int compare(String s1, String s2) {
                return s1.compareTo(s2); // 这才是真正的逻辑！
            }
        });
        System.out.println("排序结果：" + list1);

        // 新写法：Lambda表达式 —— 1行搞定
        List<String> list2 = new ArrayList<>(names);
        list2.sort((s1, s2) -> s1.compareTo(s2));
        System.out.println("Lambda排序：" + list2);

        // 更简洁：方法引用
        List<String> list3 = new ArrayList<>(names);
        list3.sort(String::compareTo);
        System.out.println("方法引用  ：" + list3);

        System.out.println("\n👉 匿名内部类的核心逻辑被淹没在模板中，Lambda让逻辑一目了然。\n");
    }

    /**
     * 演示："代码即数据"的思想
     *
     * <p>在函数式编程中，函数（行为）可以像数据一样被传递、存储和组合。
     * 这是 Lambda 表达式的核心哲学。
     */
    public static void demoCodeAsData() {
        System.out.println("---------- 代码即数据 ----------\n");

        // 把"行为"赋值给变量
        Runnable sayHello = () -> System.out.println("你好，世界！");
        Runnable sayGoodbye = () -> System.out.println("再见，世界！");

        // 像传递数据一样传递行为
        executeAction(sayHello);
        executeAction(sayGoodbye);

        // 也可以直接传递
        executeAction(() -> System.out.println("这是一个动态行为！"));

        System.out.println("\n👉 '行为'被当作普通变量一样传递和使用。\n");
    }

    /**
     * 接收一个"行为"并执行它
     */
    private static void executeAction(Runnable action) {
        System.out.print("执行行为：");
        action.run();
    }

    // ========================================
    // 24.1.3 Lambda表达式与函数式编程
    // ========================================

    /**
     * 演示：函数式编程风格 vs 命令式编程风格
     *
     * <p>函数式编程强调：
     * <ul>
     *   <li>声明式：描述"做什么"，而非"怎么做"</li>
     *   <li>不可变性：避免修改外部状态</li>
     *   <li>无副作用：函数结果只依赖输入</li>
     *   <li>高阶函数：函数可以作为参数或返回值</li>
     * </ul>
     */
    public static void demoFunctionalStyle() {
        System.out.println("========== 24.1.3 Lambda与函数式编程 ==========\n");

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // ---------- 命令式编程（传统Java） ----------
        System.out.println("【命令式编程】筛选偶数并求平方：");
        List<Integer> result1 = new ArrayList<>();
        for (Integer n : numbers) {
            if (n % 2 == 0) {
                result1.add(n * n);
            }
        }
        System.out.println("结果：" + result1);

        // ---------- 函数式编程（Lambda + Stream） ----------
        System.out.println("\n【函数式编程】筛选偶数并求平方：");
        List<Integer> result2 = numbers.stream()
                .filter(n -> n % 2 == 0)   // 筛选偶数
                .map(n -> n * n)            // 求平方
                .toList();                  // JDK 16+ 不可变列表
        System.out.println("结果：" + result2);

        System.out.println("\n👉 命令式：告诉计算机『怎么做』（一步步循环、判断、添加）");
        System.out.println("👉 函数式：告诉计算机『做什么』（筛选、映射、收集）");
        System.out.println("👉 函数式代码更接近人类思维，更易读、更少bug。\n");
    }

    /**
     * 综合演示：Lambda在日常开发中的常见场景
     */
    public static void demoCommonScenarios() {
        System.out.println("---------- Lambda常见使用场景 ----------\n");

        // 1. 集合遍历
        System.out.println("1️⃣ 集合遍历：");
        List<String> items = Arrays.asList("Java", "Python", "Go", "Rust");
        items.forEach(item -> System.out.println("    " + item));

        // 2. 比较器
        System.out.println("\n2️⃣ 自定义排序（按长度）：");
        items.sort((a, b) -> Integer.compare(a.length(), b.length()));
        System.out.println("    按长度排序：" + items);

        // 3. 事件回调
        System.out.println("\n3️⃣ 事件回调（模拟按钮点击）：");
        ButtonSimulator button = new ButtonSimulator();
        button.setOnClick(() -> System.out.println("    按钮被点击了！—— Lambda回调"));
        button.click();

        // 4. 多线程（虚拟线程 — JDK 21+ / JDK 25可用）
        System.out.println("\n4️⃣ 多线程任务：");
        Thread vt = Thread.startVirtualThread(() ->
                System.out.println("    虚拟线程执行中...")
        );
        try { vt.join(); } catch (InterruptedException ignored) {}

        System.out.println("\n👉 Lambda已渗透到Java开发的方方面面！");
    }

    // ========================================
    // main 方法
    // ========================================

    public static void main(String[] args) {
        demoBasicComparison();
        demoAnonymousClassLimitations();
        demoCodeAsData();
        demoFunctionalStyle();
        demoCommonScenarios();

        System.out.println("\n========== 24.1 总结 ==========");
        System.out.println("1. Lambda表达式 = 匿名函数，本质是把行为当参数传递");
        System.out.println("2. 替代匿名内部类：更简洁、更可读、性能更好");
        System.out.println("3. 函数式编程思想：声明式、无副作用、关注『做什么』而非『怎么做』");
        System.out.println("4. Java 8引入，JDK 25 LTS全面成熟的核心特性");
    }
}

/**
 * 模拟按钮类 —— 演示Lambda作为回调
 */
class ButtonSimulator {
    private Runnable onClickAction;

    public void setOnClick(Runnable action) {
        this.onClickAction = action;
    }

    public void click() {
        if (onClickAction != null) {
            onClickAction.run();
        }
    }
}
