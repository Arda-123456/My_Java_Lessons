package My_Java_Lessons.Section24.No24_4;

import java.util.*;
import java.util.function.*;

/**
 * 方法引用 —— 四种形式及其与Lambda的等价转换
 *
 * <p>本节演示以下内容：
 * <ul>
 *   <li>24.4.1 方法引用的四种形式</li>
 *   <li>24.4.2 方法引用与Lambda的等价转换</li>
 * </ul>
 *
 * <p><b>核心思想：当Lambda体只是调用一个已有方法时，用方法引用更简洁。</b>
 * <p>语法：{@code 类名/对象::方法名}
 *
 * @author 教学示例
 * @version 1.0
 */
public class MethodReferenceDemo {

    // ========================================
    // 辅助类：用于演示
    // ========================================

    /** 用户类 —— 演示构造方法引用和实例方法引用 */
    static class User {
        String name;
        int age;

        public User() { this.name = "匿名"; this.age = 0; }

        public User(String name) { this.name = name; this.age = 0; }

        public User(String name, int age) { this.name = name; this.age = age; }

        public String getName() { return name; }
        public int getAge() { return age; }

        /** 实例方法：自我介绍 */
        public String introduce() {
            return name + "（" + age + "岁）";
        }

        @Override
        public String toString() {
            return "User{name='" + name + "', age=" + age + "}";
        }
    }

    /** 工具类 —— 演示静态方法引用 */
    static class StringUtils {
        /** 静态方法：反转字符串 */
        public static String reverse(String s) {
            return new StringBuilder(s).reverse().toString();
        }

        /** 静态方法：比较字符串长度 */
        public static int compareByLength(String a, String b) {
            return Integer.compare(a.length(), b.length());
        }

        /** 静态方法：判断是否非空 */
        public static boolean isNotEmpty(String s) {
            return s != null && !s.isEmpty();
        }
    }

    // ========================================
    // 24.4.1 方法引用的四种形式
    // ========================================

    /**
     * 形式1：静态方法引用  — ClassName::staticMethod
     *
     * <p>语法：{@code 类名::静态方法名}
     * <p>等价Lambda：{@code (args) -> ClassName.staticMethod(args)}
     */
    public static void demoStaticMethodReference() {
        System.out.println("========== 形式1：静态方法引用 ==========\n");

        // --- 示例1：Function ---
        // Lambda写法
        Function<String, String> lambda1 = s -> new StringBuilder(s).reverse().toString();
        // 方法引用写法
        Function<String, String> mr1 = StringUtils::reverse;

        System.out.println("Lambda: \"hello\" → " + lambda1.apply("hello"));
        System.out.println("方法引用: \"hello\" → " + mr1.apply("hello"));

        // --- 示例2：Integer.parseInt ---
        Function<String, Integer> lambda2 = s -> Integer.parseInt(s);
        Function<String, Integer> mr2 = Integer::parseInt;
        System.out.println("Integer::parseInt(\"123\") = " + mr2.apply("123"));

        // --- 示例3：Math.max ---
        BinaryOperator<Integer> lambda3 = (a, b) -> Math.max(a, b);
        BinaryOperator<Integer> mr3 = Math::max;
        System.out.println("Math::max(10, 20) = " + mr3.apply(10, 20));

        // --- 示例4：System.out.println ---
        Consumer<String> lambda4 = s -> System.out.println(s);
        Consumer<String> mr4 = System.out::println;
        System.out.print("System.out::println → ");
        mr4.accept("Hello Method Reference!");

        // --- 示例5：Comparator ---
        List<String> names = new ArrayList<>(Arrays.asList("Charlie", "Alice", "Bob"));
        names.sort(StringUtils::compareByLength);
        System.out.println("按长度排序（StringUtils::compareByLength）：" + names);
    }

    /**
     * 形式2：特定对象的实例方法引用 — instance::method
     *
     * <p>语法：{@code 对象::实例方法名}
     * <p>等价Lambda：{@code (args) -> instance.method(args)}
     */
    public static void demoInstanceMethodReference() {
        System.out.println("\n========== 形式2：特定对象的实例方法引用 ==========\n");

        User user = new User("张三", 25);

        // --- 示例1：Supplier ---
        Supplier<String> lambda1 = () -> user.introduce();
        Supplier<String> mr1 = user::introduce;
        System.out.println("user::introduce = " + mr1.get());

        // --- 示例2：Consumer ---
        StringBuilder sb = new StringBuilder();
        Consumer<String> lambda2 = s -> sb.append(s);
        Consumer<String> mr2 = sb::append;

        mr2.accept("Hello ");
        mr2.accept("World");
        System.out.println("sb::append 结果 = " + sb.toString());

        // --- 示例3：自定义对象 ---
        String prefix = "Hello, ";
        Function<String, String> lambda3 = s -> prefix.concat(s);
        Function<String, String> mr3 = prefix::concat;
        System.out.println("prefix::concat(\"Lambda\") = " + mr3.apply("Lambda"));
    }

    /**
     * 形式3：类的实例方法引用 — ClassName::instanceMethod
     *
     * <p>语法：{@code 类名::实例方法名}
     * <p>等价Lambda：{@code (obj, args) -> obj.instanceMethod(args)}
     * <p><b>关键：第一个参数成为方法调用的接收者（this）。</b>
     *
     * 这是最容易混淆的一种形式，需要特别注意！
     */
    public static void demoClassInstanceMethodReference() {
        System.out.println("\n========== 形式3：类的实例方法引用 ==========\n");

        // --- 示例1：String::length ---
        // Lambda写法：s 是接收者，调用 s.length()
        Function<String, Integer> lambda1 = s -> s.length();
        // 方法引用写法
        Function<String, Integer> mr1 = String::length;
        System.out.println("String::length(\"hello\") = " + mr1.apply("hello"));

        // --- 示例2：String::toUpperCase ---
        Function<String, String> mr2 = String::toUpperCase;
        System.out.println("String::toUpperCase(\"hello\") = " + mr2.apply("hello"));

        // --- 示例3：String::compareTo ---
        // 两个参数时：第一个参数作为接收者，调用 compareTo(第二个参数)
        BinaryOperator<Integer> lambda3 = (a, b) -> a.compareTo(b);
        BinaryOperator<Integer> mr3 = Integer::compareTo;
        System.out.println("Integer::compareTo(10, 5) = " + mr3.apply(10, 5));

        // --- 示例4：Comparator —— 最常用的场景 ---
        List<String> names = new ArrayList<>(Arrays.asList("Charlie", "Bob", "Alice"));
        names.sort(String::compareTo);  // (s1, s2) -> s1.compareTo(s2)
        System.out.println("按字母排序（String::compareTo）：" + names);

        // --- 示例5：User::getName ---
        List<User> users = Arrays.asList(
                new User("张三", 25),
                new User("李四", 30),
                new User("王五", 20)
        );

        // 提取所有用户名
        List<String> userNames = users.stream()
                .map(User::getName)   // user -> user.getName()
                .toList();
        System.out.println("提取用户名（User::getName）：" + userNames);
    }

    /**
     * 形式4：构造方法引用 — ClassName::new
     *
     * <p>语法：{@code 类名::new}
     * <p>等价Lambda：{@code (args) -> new ClassName(args)}
     * <p>根据参数个数自动匹配对应的构造方法。
     */
    public static void demoConstructorReference() {
        System.out.println("\n========== 形式4：构造方法引用 ==========\n");

        // --- 无参构造：Supplier ---
        Supplier<User> lambda1 = () -> new User();
        Supplier<User> mr1 = User::new;
        User u1 = mr1.get();
        System.out.println("User::new() = " + u1);

        // --- 单参构造：Function ---
        Function<String, User> lambda2 = name -> new User(name);
        Function<String, User> mr2 = User::new;
        User u2 = mr2.apply("赵六");
        System.out.println("User::new(name) = " + u2);

        // --- 双参构造：BiFunction ---
        BiFunction<String, Integer, User> mr3 = User::new;
        User u3 = mr3.apply("钱七", 28);
        System.out.println("User::new(name, age) = " + u3);

        // --- 数组构造 ---
        Function<Integer, String[]> arrayCreator = String[]::new;
        String[] arr = arrayCreator.apply(5);
        System.out.println("\nString[]::new(5) → 长度 = " + arr.length);

        // --- 实际应用：Stream 中创建对象 ---
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        List<User> users = names.stream()
                .map(User::new)      // name -> new User(name)
                .toList();
        System.out.println("Stream中构造对象：" + users);
    }

    // ========================================
    // 24.4.2 方法引用与Lambda的等价转换
    // ========================================

    /**
     * 演示：四种方法引用的等价Lambda对照
     */
    public static void demoEquivalenceTable() {
        System.out.println("\n========== 24.4.2 等价转换对照表 ==========\n");

        System.out.println("┌──────────────────────────────────────────────────────────────────────┐");
        System.out.println("│ 方法引用类型                  │ 方法引用写法          │ 等价Lambda                    │");
        System.out.println("├──────────────────────────────────────────────────────────────────────┤");
        System.out.println("│ 1. 静态方法引用               │ ClassName::staticMethod│ (args) -> ClassName.method(args)│");
        System.out.println("│    示例                       │ Math::max              │ (a,b) -> Math.max(a,b)         │");
        System.out.println("│                               │ Integer::parseInt      │ s -> Integer.parseInt(s)       │");
        System.out.println("├──────────────────────────────┼───────────────────────┼──────────────────────────────┤");
        System.out.println("│ 2. 特定对象实例方法引用       │ instance::method       │ (args) -> instance.method(args)│");
        System.out.println("│    示例                       │ sb::append             │ s -> sb.append(s)              │");
        System.out.println("│                               │ System.out::println    │ x -> System.out.println(x)     │");
        System.out.println("├──────────────────────────────┼───────────────────────┼──────────────────────────────┤");
        System.out.println("│ 3. 类实例方法引用             │ ClassName::instMethod  │ (obj,args) -> obj.method(args) │");
        System.out.println("│    示例                       │ String::length         │ s -> s.length()                │");
        System.out.println("│                               │ String::compareTo      │ (a,b) -> a.compareTo(b)        │");
        System.out.println("│                               │ User::getName          │ user -> user.getName()         │");
        System.out.println("├──────────────────────────────┼───────────────────────┼──────────────────────────────┤");
        System.out.println("│ 4. 构造方法引用               │ ClassName::new         │ (args) -> new ClassName(args)  │");
        System.out.println("│    示例 — 无参                │ User::new              │ () -> new User()               │");
        System.out.println("│    示例 — 单参                │ User::new              │ name -> new User(name)         │");
        System.out.println("│    示例 — 数组                │ String[]::new          │ n -> new String[n]             │");
        System.out.println("└──────────────────────────────────────────────────────────────────────┘");
    }

    /**
     * 演示：什么时候用Lambda，什么时候用方法引用
     */
    public static void demoWhenToUseWhich() {
        System.out.println("\n========== Lambda vs 方法引用：什么时候用哪个？ ==========\n");

        // ✅ 适合方法引用：Lambda体仅调用一个已有方法
        System.out.println("✅ 适合方法引用的场景：");
        System.out.println("  list.forEach(System.out::println)    // 优于 x -> System.out.println(x)");
        System.out.println("  list.stream().map(String::toUpperCase)");
        System.out.println("  list.sort(String::compareTo)");
        System.out.println("  list.stream().map(User::new)");

        // ✅ 适合Lambda：需要额外逻辑、参数调整
        System.out.println("\n✅ 适合Lambda的场景：");
        System.out.println("  // 需要额外逻辑");
        System.out.println("  x -> { log(x); return x.toUpperCase(); }");
        System.out.println("  // 参数顺序调整");
        System.out.println("  (a, b) -> someMethod(b, a)");
        System.out.println("  // 需要捕获外部变量");
        System.out.println("  x -> prefix + x.toUpperCase()");
    }

    // ========================================
    // main 方法
    // ========================================

    public static void main(String[] args) {
        demoStaticMethodReference();
        demoInstanceMethodReference();
        demoClassInstanceMethodReference();
        demoConstructorReference();
        demoEquivalenceTable();
        demoWhenToUseWhich();

        System.out.println("\n========== 24.4 总结 ==========");
        System.out.println("四种方法引用：");
        System.out.println("  1. ClassName::staticMethod   — 静态方法引用");
        System.out.println("  2. instance::method          — 特定对象的实例方法引用");
        System.out.println("  3. ClassName::instanceMethod — 类的实例方法引用（第一个参数是接收者）");
        System.out.println("  4. ClassName::new            — 构造方法引用");
        System.out.println("\n原则：当Lambda体只是简单调用已有方法时，优先使用方法引用！");
    }
}
