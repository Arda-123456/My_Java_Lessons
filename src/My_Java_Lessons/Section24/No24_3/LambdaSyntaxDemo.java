package My_Java_Lessons.Section24.No24_3;

import java.util.*;
import java.util.function.*;

/**
 * Lambda表达式的语法 —— 基本结构、简化形式、类型推断
 *
 * <p>本节演示以下内容：
 * <ul>
 *   <li>24.3.1 基本语法结构：(参数列表) -> { 方法体 }</li>
 *   <li>24.3.2 语法的简化形式</li>
 *   <li>24.3.3 类型推断</li>
 * </ul>
 *
 * <p><b>语法核心：</b>Lambda表达式由三部分组成 —— 参数列表、箭头符号、方法体。
 *
 * @author 教学示例
 * @version 1.0
 */
public class LambdaSyntaxDemo {

    // ========================================
    // 24.3.1 基本语法结构
    // ========================================

    /**
     * 演示 Lambda 基本语法结构
     *
     * <pre>
     *   (参数列表) -> { 方法体 }
     *
     *   参数列表：逗号分隔的形参，可省略类型
     *   箭头符号：->
     *   方法体：  单条语句或代码块
     * </pre>
     */
    public static void demoBasicSyntax() {
        System.out.println("========== 24.3.1 基本语法结构 ==========\n");

        // --- 形式1：无参数 ---
        Runnable noArg = () -> {
            System.out.println("无参数Lambda：() -> { ... }");
        };
        noArg.run();

        // --- 形式2：单个参数（带类型声明） ---
        Consumer<String> singleArgTyped = (String s) -> {
            System.out.println("单参Lambda(带类型): " + s);
        };
        singleArgTyped.accept("Hello");

        // --- 形式3：单个参数（省略类型） ---
        Consumer<String> singleArg = (s) -> {
            System.out.println("单参Lambda(省略类型): " + s);
        };
        singleArg.accept("World");

        // --- 形式4：多个参数 ---
        BinaryOperator<Integer> multiArg = (Integer a, Integer b) -> {
            int result = a + b;
            return result;
        };
        System.out.println("多参Lambda: 3 + 5 = " + multiArg.apply(3, 5));

        // --- 形式5：有返回值 ---
        Function<String, Integer> withReturn = (String s) -> {
            return s.length();
        };
        System.out.println("有返回值Lambda: \"Hello\"长度 = " + withReturn.apply("Hello"));
    }

    // ========================================
    // 24.3.2 语法的简化形式
    // ========================================

    /**
     * 演示 Lambda 语法的各种简化形式
     */
    public static void demoSimplifiedSyntax() {
        System.out.println("\n========== 24.3.2 语法的简化形式 ==========\n");

        // --- 简化1：无参数，省略大括号（单条语句） ---
        Runnable r1 = () -> System.out.println("简化1：无参 + 单语句 → 省略{}");
        r1.run();

        // --- 简化2：单个参数，省略括号 ---
        // 注意：只有单个参数且不声明类型时才能省略括号
        Consumer<String> c1 = s -> System.out.println("简化2：单参省略() → " + s);
        c1.accept("hello");

        // --- 简化3：多个参数，省略类型 ---
        BinaryOperator<Integer> add = (a, b) -> a + b;
        System.out.println("简化3：多参省略类型，3+5 = " + add.apply(3, 5));

        // --- 简化4：单条语句，省略大括号和return ---
        // 当方法体只有一条返回语句时，可同时省略 {}、return 和分号
        Function<String, Integer> len = s -> s.length();
        System.out.println("简化4：省略{}和return → \"Java\"长度=" + len.apply("Java"));

        // 对比：不简化的写法
        Function<String, Integer> lenVerbose = (String s) -> {
            return s.length();
        };
        System.out.println("未简化：\"Java\"长度=" + lenVerbose.apply("Java"));

        // --- 简化对照表 ---
        System.out.println("\n---------- 简化规则对照表 ----------");
        printSimplificationRules();
    }

    private static void printSimplificationRules() {
        System.out.println("┌────────────────────────┬──────────────────────────────┬──────────────────┐");
        System.out.println("│ 场景                     │ 完整写法                       │ 简化写法           │");
        System.out.println("├────────────────────────┼──────────────────────────────┼──────────────────┤");
        System.out.println("│ 无参数                   │ () -> { doSomething(); }     │ () -> doSomething()│");
        System.out.println("│ 单参数 + 省略类型        │ (s) -> { ... }               │ s -> { ... }      │");
        System.out.println("│ 多参数 + 省略类型        │ (int a,int b) -> a+b         │ (a, b) -> a+b     │");
        System.out.println("│ 单语句表达式             │ (a,b) -> { return a+b; }     │ (a,b) -> a+b      │");
        System.out.println("└────────────────────────┴──────────────────────────────┴──────────────────┘");
    }

    /**
     * 演示：各种简化形式的实际对比
     */
    public static void demoSimplificationComparison() {
        System.out.println("\n---------- 简化程度对比 ----------\n");

        // 同一个功能：检查字符串是否为空 —— 从最完整到最简化

        // 最完整写法
        Predicate<String> p1 = (String s) -> {
            if (s == null || s.isEmpty()) {
                return true;
            } else {
                return false;
            }
        };

        // 简化：去掉类型声明
        Predicate<String> p2 = (s) -> {
            return s == null || s.isEmpty();
        };

        // 简化：去掉参数括号（单参）
        Predicate<String> p3 = s -> {
            return s == null || s.isEmpty();
        };

        // 最简化：去掉 {} 和 return（单表达式）
        Predicate<String> p4 = s -> s == null || s.isEmpty();

        System.out.println("最完整 ：p1.test(\"\") = " + p1.test(""));
        System.out.println("去类型 ：p2.test(\"\") = " + p2.test(""));
        System.out.println("去括号 ：p3.test(\"\") = " + p3.test(""));
        System.out.println("最简化 ：p4.test(\"\") = " + p4.test(""));

        System.out.println("\n👉 4种写法功能完全相同，但越简化越清晰！");
    }

    // ========================================
    // 24.3.3 类型推断
    // ========================================

    /**
     * 演示 Lambda 的类型推断机制
     *
     * <p>Lambda 的参数类型由 <b>目标类型（Target Type）</b> 推断，
     * 即 Lambda 被赋值给的函数式接口的类型。
     */
    public static void demoTypeInference() {
        System.out.println("\n========== 24.3.3 类型推断 ==========\n");

        // --- 示例1：由赋值目标推断 ---
        // 编译器根据 Predicate<String> 推断 T 为 String
        Predicate<String> isEmpty = s -> s.isEmpty();
        // 等同于：Predicate<String> isEmpty = (String s) -> s.isEmpty();

        System.out.println("目标类型推断：Predicate<String> → 参数s为String类型");
        System.out.println("  isEmpty.test(\"\") = " + isEmpty.test(""));

        // --- 示例2：同一Lambda，不同目标类型 ---
        // 同一个Lambda (s -> s.length()) 可以用在不同上下文中

        // 上下文1：用作 Function<String, Integer>
        Function<String, Integer> strLen = s -> s.length();
        System.out.println("\n同一Lambda，不同上下文：");
        System.out.println("  Function<String,Integer>: s.length() = " + strLen.apply("hello"));

        // 上下文2：用作 ToIntFunction<String>
        ToIntFunction<String> strLenInt = s -> s.length();
        System.out.println("  ToIntFunction<String>:   s.length() = " + strLenInt.applyAsInt("hello"));

        // --- 示例3：方法参数推断 ---
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

        // 编译器根据 List<String> 推断 sort 的 Comparator 参数类型为 String
        names.sort((s1, s2) -> s1.length() - s2.length());
        System.out.println("\n方法参数推断：sort(Comparator<String>) → s1,s2为String");
        System.out.println("  按长度排序：" + names);

        // --- 示例4：var 与 Lambda ---
        // JDK 11+ 支持在 Lambda 参数中使用 var
        // 作用：可以在参数上添加注解
        System.out.println("\nvar 与 Lambda（JDK 11+）：");
        Consumer<String> consumer = (@Deprecated var s) -> System.out.println("var参数: " + s);
        consumer.accept("hello var");

        // --- 示例5：类型推断的局限 ---
        System.out.println("\n类型推断的局限：");

        // ❌ 以下代码无法编译，因为编译器无法确定目标类型
        // var lambda = s -> s.length();  // 错误！无法推断s的类型

        // ✅ 必须提供目标类型
        Function<String, Integer> lambda = s -> s.length(); // OK
        System.out.println("  必须提供目标类型：Function<String,Integer> lambda = s -> s.length()");
    }

    /**
     * 演示 Lambda 表达式的各种实际使用模式
     */
    public static void demoUsagePatterns() {
        System.out.println("\n---------- Lambda常用使用模式 ----------\n");

        // 模式1：直接传递给方法
        System.out.println("模式1：直接传递");
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        numbers.forEach(n -> System.out.print(n + " "));
        System.out.println();

        // 模式2：赋值给变量
        System.out.println("\n模式2：赋值给变量");
        BinaryOperator<Double> power = (base, exp) -> Math.pow(base, exp);
        System.out.println("2^10 = " + power.apply(2.0, 10.0));

        // 模式3：作为返回值
        System.out.println("\n模式3：作为返回值（高阶函数）");
        Function<String, Predicate<String>> startsWith = prefix -> s -> s.startsWith(prefix);
        Predicate<String> startsWithHello = startsWith.apply("Hello");
        System.out.println("\"HelloWorld\".startsWith(\"Hello\") = " + startsWithHello.test("HelloWorld"));
        System.out.println("\"Goodbye\".startsWith(\"Hello\") = " + startsWithHello.test("Goodbye"));

        // 模式4：作为集合元素
        System.out.println("\n模式4：Lambda作为集合元素");
        List<Runnable> tasks = Arrays.asList(
                () -> System.out.println("  任务1执行"),
                () -> System.out.println("  任务2执行"),
                () -> System.out.println("  任务3执行")
        );
        tasks.forEach(Runnable::run);
    }

    // ========================================
    // main 方法
    // ========================================

    public static void main(String[] args) {
        demoBasicSyntax();
        demoSimplifiedSyntax();
        demoSimplificationComparison();
        demoTypeInference();
        demoUsagePatterns();

        System.out.println("\n========== 24.3 总结 ==========");
        System.out.println("1. 基本语法：(参数列表) -> { 方法体 }");
        System.out.println("2. 简化规则：");
        System.out.println("   - 单参可省略()和无类型声明");
        System.out.println("   - 多参可省略类型声明");
        System.out.println("   - 单语句可省略{}和return");
        System.out.println("3. 类型推断：由目标类型（函数式接口）自动推断参数类型");
        System.out.println("4. Lambda体超过3行时，考虑提取为方法 + 方法引用");
    }
}
