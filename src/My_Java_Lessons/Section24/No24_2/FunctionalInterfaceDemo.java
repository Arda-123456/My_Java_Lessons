package My_Java_Lessons.Section24.No24_2;

import java.util.function.*;
import java.util.*;

/**
 * 函数式接口 —— 自定义接口与 java.util.function 内置接口
 *
 * <p>本节演示以下内容：
 * <ul>
 *   <li>24.2.1 函数式接口的定义 — SAM原则 + @FunctionalInterface</li>
 *   <li>24.2.2 自定义函数式接口</li>
 *   <li>24.2.3 java.util.function 常用内置接口</li>
 * </ul>
 *
 * <p><b>核心概念：函数式接口 = 只包含一个抽象方法的接口（SAM — Single Abstract Method）。</b>
 * 它可以有多个 default 方法、static 方法，以及 Object 类的 public 方法，这些都不计入抽象方法数量。
 *
 * @author 教学示例
 * @version 1.0
 */
public class FunctionalInterfaceDemo {

    // ========================================
    // 24.2.1 函数式接口的定义
    // ========================================

    /**
     * 自定义函数式接口 —— 数学运算
     *
     * <p>该接口只有一个抽象方法 operate，因此是函数式接口。
     * {@code @FunctionalInterface} 注解不是必须的，但推荐加上：
     * <ul>
     *   <li>编译器会检查该接口是否真的只有一个抽象方法</li>
     *   <li>防止他人误添加第二个抽象方法</li>
     *   <li>明确表达设计意图</li>
     * </ul>
     */
    @FunctionalInterface
    interface MathOperation {
        /** 对两个整数执行某种运算 */
        int operate(int a, int b);

        // ✅ default方法 —— 不计入抽象方法
        default String describe() {
            return "这是一个数学运算函数式接口";
        }

        // ✅ static方法 —— 不计入抽象方法
        static MathOperation identity() {
            return (a, b) -> a;
        }

        // ✅ Object类的public方法 —— 不计入抽象方法
        String toString();
        boolean equals(Object obj);
    }

    /**
     * 自定义函数式接口 —— 字符串转换器
     */
    @FunctionalInterface
    interface StringTransformer {
        String transform(String input);
    }

    /**
     * 自定义函数式接口 —— 条件判断（带泛型）
     */
    @FunctionalInterface
    interface Checker<T> {
        boolean check(T t);
    }

    // ========================================
    // 24.2.2 自定义函数式接口的使用
    // ========================================

    public static void demoCustomFunctionalInterface() {
        System.out.println("========== 24.2.1~2 自定义函数式接口 ==========\n");

        // --- MathOperation ---
        // 使用Lambda实现加法
        MathOperation add = (a, b) -> a + b;
        System.out.println("加法 3 + 5 = " + add.operate(3, 5));

        // 使用Lambda实现乘法
        MathOperation multiply = (a, b) -> a * b;
        System.out.println("乘法 3 * 5 = " + multiply.operate(3, 5));

        // 调用default方法
        System.out.println("描述：" + add.describe());

        // 调用static方法
        MathOperation identity = MathOperation.identity();
        System.out.println("identity(10, 20) = " + identity.operate(10, 20));

        // --- StringTransformer ---
        StringTransformer toUpper = s -> s.toUpperCase();
        StringTransformer reverse = s -> new StringBuilder(s).reverse().toString();

        System.out.println("\n大写转换：" + toUpper.transform("hello lambda"));
        System.out.println("反转字符：" + reverse.transform("hello lambda"));

        // --- Checker<T> ---
        Checker<Integer> isPositive = n -> n > 0;
        Checker<String> isNotEmpty = s -> s != null && !s.isEmpty();

        System.out.println("\n正数检查：10 -> " + isPositive.check(10));
        System.out.println("正数检查：-5 -> " + isPositive.check(-5));
        System.out.println("非空检查：\"\"  -> " + isNotEmpty.check(""));
        System.out.println("非空检查：\"Hi\"-> " + isNotEmpty.check("Hi"));

        System.out.println("\n👉 自定义函数式接口让你按业务语义命名，代码更清晰。");
        System.out.println("👉 但大多数场景下，优先使用 java.util.function 的内置接口。\n");
    }

    // ========================================
    // 24.2.3 java.util.function 常用内置接口
    // ========================================

    /**
     * 演示 Predicate<T> —— 断言型接口
     * <p>方法签名：{@code boolean test(T t)}
     * <p>用途：接收一个参数，返回布尔值。常用于条件过滤。
     */
    public static void demoPredicate() {
        System.out.println("---------- Predicate<T> 断言型 ----------\n");

        // 基本使用
        Predicate<Integer> isEven = n -> n % 2 == 0;
        Predicate<Integer> isPositive = n -> n > 0;
        Predicate<String> isLong = s -> s.length() > 5;

        System.out.println("isEven(4)  = " + isEven.test(4));
        System.out.println("isEven(5)  = " + isEven.test(5));
        System.out.println("isLong(\"Hi\") = " + isLong.test("Hi"));
        System.out.println("isLong(\"HelloWorld\") = " + isLong.test("HelloWorld"));

        // 组合操作
        Predicate<Integer> isEvenAndPositive = isEven.and(isPositive);  // 逻辑与
        Predicate<Integer> isEvenOrPositive = isEven.or(isPositive);    // 逻辑或
        Predicate<Integer> notEven = isEven.negate();                   // 逻辑非

        System.out.println("\n组合判断言：");
        System.out.println("  偶数且正数(4): " + isEvenAndPositive.test(4));
        System.out.println("  偶数且正数(-4): " + isEvenAndPositive.test(-4));
        System.out.println("  偶数或正数(-3): " + isEvenOrPositive.test(-3));
        System.out.println("  不是偶数(3): " + notEven.test(3));
    }

    /**
     * 演示 Function<T,R> —— 函数型接口
     * <p>方法签名：{@code R apply(T t)}
     * <p>用途：接收一个参数，返回一个结果。常用于类型转换、数据映射。
     */
    public static void demoFunction() {
        System.out.println("\n---------- Function<T,R> 函数型 ----------\n");

        // 基本使用
        Function<String, Integer> strLength = s -> s.length();
        Function<Integer, String> intToStr = n -> "数字：" + n;
        Function<String, String> toUpperCase = s -> s.toUpperCase();

        System.out.println("字符串\"Hello\"的长度 = " + strLength.apply("Hello"));
        System.out.println("intToStr(42) = " + intToStr.apply(42));
        System.out.println("大写转换 = " + toUpperCase.apply("lambda"));

        // 函数组合
        // compose: 先执行 before，再执行自己
        Function<Integer, Integer> multiplyBy2 = n -> n * 2;
        Function<Integer, Integer> add3 = n -> n + 3;
        Function<Integer, Integer> multiplyThenAdd = add3.compose(multiplyBy2);
        Function<Integer, Integer> addThenMultiply = multiplyBy2.compose(add3);

        System.out.println("\n函数组合：");
        System.out.println("  (5*2)+3 = " + multiplyThenAdd.apply(5));   // 13
        System.out.println("  (5+3)*2 = " + addThenMultiply.apply(5));   // 16

        // andThen: 先执行自己，再执行 after
        Function<String, String> trimThenUpper = ((Function<String, String>) String::trim).andThen(String::toUpperCase);
        System.out.println("  trim→大写：\"" + trimThenUpper.apply("  hello  ") + "\"");

        // identity: 返回自身的函数
        Function<String, String> identity = Function.identity();
        System.out.println("  identity(\"不变\") = " + identity.apply("不变"));
    }

    /**
     * 演示 Consumer<T> —— 消费型接口
     * <p>方法签名：{@code void accept(T t)}
     * <p>用途：接收一个参数，不返回结果。常用于打印、存储、发送等操作。
     */
    public static void demoConsumer() {
        System.out.println("\n---------- Consumer<T> 消费型 ----------\n");

        // 基本使用
        Consumer<String> printer = s -> System.out.println("  打印：" + s);
        Consumer<String> logger = s -> System.out.println("  [LOG] " + s);

        printer.accept("Hello Consumer!");

        // 链式消费
        Consumer<String> printAndLog = printer.andThen(logger);
        printAndLog.accept("链式消费消息");

        // 集合遍历
        List<String> fruits = Arrays.asList("苹果", "香蕉", "橙子", "葡萄");
        System.out.println("\n  遍历水果列表：");
        fruits.forEach(fruit -> System.out.println("    🍎 " + fruit));
    }

    /**
     * 演示 Supplier<T> —— 供给型接口
     * <p>方法签名：{@code T get()}
     * <p>用途：无参数，返回一个结果。常用于延迟计算、工厂方法、默认值生成。
     */
    public static void demoSupplier() {
        System.out.println("\n---------- Supplier<T> 供给型 ----------\n");

        // 基本使用
        Supplier<Double> random = () -> Math.random();
        Supplier<String> timestamp = () -> "当前时间戳: " + System.currentTimeMillis();
        Supplier<List<String>> emptyList = () -> new ArrayList<>();

        System.out.println("随机数：" + random.get());
        System.out.println(timestamp.get());

        // 懒加载示例
        System.out.println("\n懒加载演示：");
        String cachedValue = getOrCompute("缓存值", () -> {
            System.out.println("  ⚡ 正在执行昂贵计算...");
            return "计算结果";
        });
        System.out.println("  获取到：" + cachedValue);
    }

    /**
     * 懒加载工具方法 —— 如果缓存值为null，则通过Supplier计算
     */
    private static String getOrCompute(String cached, Supplier<String> computer) {
        if (cached != null) {
            return cached;
        }
        return computer.get();
    }

    /**
     * 演示 UnaryOperator<T> —— 一元运算
     * <p>继承 Function<T,T>，输入输出类型相同。
     */
    public static void demoUnaryOperator() {
        System.out.println("\n---------- UnaryOperator<T> 一元运算 ----------\n");

        UnaryOperator<Integer> square = n -> n * n;
        UnaryOperator<Integer> negate = n -> -n;
        UnaryOperator<String> trim = String::trim;

        System.out.println("平方(5) = " + square.apply(5));
        System.out.println("取反(5) = " + negate.apply(5));
        System.out.println("trim(\"  hi  \") = \"" + trim.apply("  hi  ") + "\"");
    }

    /**
     * 演示 BinaryOperator<T> —— 二元运算
     * <p>继承 BiFunction<T,T,T>，两个参数和返回类型都相同。
     */
    public static void demoBinaryOperator() {
        System.out.println("\n---------- BinaryOperator<T> 二元运算 ----------\n");

        BinaryOperator<Integer> add = (a, b) -> a + b;
        BinaryOperator<Integer> max = (a, b) -> a > b ? a : b;
        BinaryOperator<String> concat = (a, b) -> a + b;

        System.out.println("add(3, 5) = " + add.apply(3, 5));
        System.out.println("max(3, 5) = " + max.apply(3, 5));
        System.out.println("concat(\"Hello\", \" World\") = \"" + concat.apply("Hello", " World") + "\"");

        // maxBy / minBy 静态方法
        BinaryOperator<Integer> maxBy = BinaryOperator.maxBy(Integer::compareTo);
        BinaryOperator<Integer> minBy = BinaryOperator.minBy(Integer::compareTo);
        System.out.println("maxBy(10, 20) = " + maxBy.apply(10, 20));
        System.out.println("minBy(10, 20) = " + minBy.apply(10, 20));
    }

    /**
     * 演示 双参版本接口 —— BiFunction / BiPredicate / BiConsumer
     */
    public static void demoBiInterfaces() {
        System.out.println("\n---------- 双参版本接口 ----------\n");

        // BiFunction<T, U, R> —— 双参函数型
        BiFunction<Integer, Integer, String> formatSum = (a, b) -> a + " + " + b + " = " + (a + b);
        System.out.println("BiFunction: " + formatSum.apply(3, 5));

        // BiPredicate<T, U> —— 双参断言型
        BiPredicate<String, Integer> isLongerThan = (s, len) -> s.length() > len;
        System.out.println("BiPredicate: \"Hello\"长度>3? " + isLongerThan.test("Hello", 3));

        // BiConsumer<T, U> —— 双参消费型
        BiConsumer<String, Integer> printItem = (name, count) ->
                System.out.println("  " + name + " 数量: " + count);
        printItem.accept("苹果", 5);
    }

    /**
     * 演示 基本类型特化接口 —— 避免装箱/拆箱开销
     */
    public static void demoPrimitiveSpecializations() {
        System.out.println("\n---------- 基本类型特化接口 ----------\n");

        // IntPredicate —— 避免 Predicate<Integer> 的装箱
        IntPredicate isEven = n -> n % 2 == 0;
        System.out.println("IntPredicate isEven(4) = " + isEven.test(4));

        // IntFunction<R> —— 输入int，输出R
        IntFunction<String> intToHexStr = n -> "0x" + Integer.toHexString(n);
        System.out.println("IntFunction: 255 -> " + intToHexStr.apply(255));

        // ToIntFunction<T> —— 输入T，输出int
        ToIntFunction<String> strLength = String::length;
        System.out.println("ToIntFunction: \"Java\"长度 = " + strLength.applyAsInt("Java"));

        // IntConsumer —— 只消费int
        IntConsumer printSquare = n -> System.out.println("  " + n + "² = " + (n * n));
        System.out.println("IntConsumer:");
        printSquare.accept(5);
        printSquare.accept(10);

        System.out.println("\n💡 大数据量运算时推荐使用基本类型特化接口，避免自动装箱/拆箱性能损耗。");
    }

    // ========================================
    // 24.2 总结表：内置函数式接口速查
    // ========================================

    public static void printSummaryTable() {
        System.out.println("\n\n========== java.util.function 内置接口速查表 ==========\n");

        System.out.println("┌─────────────────────┬─────────────────────┬──────────────────────────────┐");
        System.out.println("│ 接口名               │ 方法签名              │ 用途                         │");
        System.out.println("├─────────────────────┼─────────────────────┼──────────────────────────────┤");
        System.out.println("│ Predicate<T>        │ T -> boolean        │ 断言/条件判断                │");
        System.out.println("│ Function<T,R>       │ T -> R              │ 类型转换/数据映射            │");
        System.out.println("│ Consumer<T>         │ T -> void           │ 消费数据（打印/存储）         │");
        System.out.println("│ Supplier<T>         │ () -> T             │ 供给数据（工厂/懒加载）       │");
        System.out.println("│ UnaryOperator<T>    │ T -> T              │ 一元运算                     │");
        System.out.println("│ BinaryOperator<T>   │ (T,T) -> T          │ 二元运算                     │");
        System.out.println("│ BiFunction<T,U,R>   │ (T,U) -> R          │ 双参函数                     │");
        System.out.println("│ BiPredicate<T,U>    │ (T,U) -> boolean    │ 双参断言                     │");
        System.out.println("│ BiConsumer<T,U>     │ (T,U) -> void       │ 双参消费                     │");
        System.out.println("│ IntPredicate        │ int -> boolean      │ 基本类型断言（无装箱）        │");
        System.out.println("│ IntFunction<R>      │ int -> R            │ 基本类型输入函数              │");
        System.out.println("│ ToIntFunction<T>    │ T -> int            │ 基本类型输出函数              │");
        System.out.println("│ IntConsumer         │ int -> void         │ 基本类型消费                 │");
        System.out.println("│ IntSupplier         │ () -> int           │ 基本类型供给                 │");
        System.out.println("└─────────────────────┴─────────────────────┴──────────────────────────────┘");
    }

    // ========================================
    // main 方法
    // ========================================

    public static void main(String[] args) {
        demoCustomFunctionalInterface();
        demoPredicate();
        demoFunction();
        demoConsumer();
        demoSupplier();
        demoUnaryOperator();
        demoBinaryOperator();
        demoBiInterfaces();
        demoPrimitiveSpecializations();
        printSummaryTable();
    }
}
