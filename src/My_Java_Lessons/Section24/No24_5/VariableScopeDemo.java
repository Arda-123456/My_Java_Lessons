package My_Java_Lessons.Section24.No24_5;

import java.util.function.*;

/**
 * Lambda表达式中的变量作用域 —— effectively final、成员变量、this指向
 *
 * <p>本节演示以下内容：
 * <ul>
 *   <li>24.5.1 捕获局部变量（effectively final）</li>
 *   <li>24.5.2 捕获成员变量与静态变量</li>
 *   <li>24.5.3 this关键字的指向</li>
 * </ul>
 *
 * <p><b>核心规则：Lambda只能捕获"有效最终"（effectively final）的局部变量。</b>
 * 但可以自由读写成员变量和静态变量。
 *
 * @author 教学示例
 * @version 1.0
 */
public class VariableScopeDemo {

    // ========================================
    // 成员变量 和 静态变量
    // ========================================

    /** 实例成员变量 —— Lambda 可以自由读写 */
    private int instanceCounter = 0;

    /** 静态成员变量 —— Lambda 可以自由读写 */
    private static int staticCounter = 0;

    // ========================================
    // 24.5.1 捕获局部变量（effectively final）
    // ========================================

    /**
     * 演示 effectively final 规则
     *
     * <p>Lambda（以及匿名内部类）只能捕获 <b>effectively final</b> 的局部变量：
     * 即变量在初始化后不再被修改（虽然未显式声明为 final）。
     *
     * <p><b>为什么有这个限制？</b>
     * Lambda被调用的时机可能晚于其所在方法的栈帧销毁。捕获的变量实际上
     * 是被<b>复制</b>进Lambda对象的字段。如果允许修改，外部修改与Lambda
     * 内部读到的就会不一致，因此Java在编译期就直接禁止。
     */
    public void demoEffectivelyFinal() {
        System.out.println("========== 24.5.1 effectively final ==========\n");

        // ✅ 有效的 effectively final 变量
        String message = "Hello Lambda";       // 初始化后不再修改
        int number = 42;

        Runnable r = () -> {
            System.out.println("捕获局部变量：message = " + message);
            System.out.println("捕获局部变量：number = " + number);
        };
        r.run();

        // ✅ 显式声明 final
        final String finalMessage = "显式final变量";
        Runnable r2 = () -> System.out.println("捕获final变量：" + finalMessage);
        r2.run();

        // ❌ 以下代码无法编译：变量被修改了，不再是 effectively final
        // int count = 0;
        // Runnable r3 = () -> System.out.println(count);  // 错误！
        // count++;  // 修改了 count，不再是 effectively final

        // ---------- 常见错误演示 ----------
        System.out.println("\n---------- 常见编译错误 ----------");
        System.out.println("❌ 错误1：Lambda内修改变量");
        System.out.println("  int x = 0;");
        System.out.println("  Runnable r = () -> x++;  // 编译错误！");
        System.out.println();
        System.out.println("❌ 错误2：Lambda外修改变量");
        System.out.println("  int x = 0;");
        System.out.println("  Runnable r = () -> System.out.println(x);");
        System.out.println("  x = 1;  // 编译错误！x 不再是 effectively final");
        System.out.println();
        System.out.println("❌ 错误3：循环变量");
        System.out.println("  for (int i = 0; i < 10; i++) {");
        System.out.println("      Runnable r = () -> System.out.println(i);  // 编译错误！");
        System.out.println("  }");
        System.out.println("  // 解决方案：用临时变量保存");
        System.out.println("  for (int i = 0; i < 10; i++) {");
        System.out.println("      final int temp = i;");
        System.out.println("      Runnable r = () -> System.out.println(temp);  // ✅");
        System.out.println("  }");
    }

    /**
     * 演示：effectively final 的正确使用方式
     */
    public void demoEffectivelyFinalCorrect() {
        System.out.println("\n---------- effectively final 正确示例 ----------\n");

        // 示例1：方法参数（默认 effectively final）
        processWithLambda("Hello", 100);

        // 示例2：try-with-resources 中的变量
        String prefix = "MSG: ";
        Consumer<String> printer = s -> System.out.println(prefix + s);
        printer.accept("这是一条消息");

        // 示例3：在循环中使用临时变量
        System.out.println("\n循环中捕获变量：");
        for (int i = 1; i <= 5; i++) {
            final int temp = i;  // 创建 effectively final 副本
            Runnable task = () -> System.out.println("  任务 #" + temp);
            task.run();
        }
    }

    private void processWithLambda(String text, int value) {
        // text 和 value 都是 effectively final（方法参数默认不修改）
        Runnable r = () -> System.out.println("处理：text=" + text + ", value=" + value);
        r.run();
    }

    // ========================================
    // 24.5.2 捕获成员变量与静态变量
    // ========================================

    /**
     * 演示：Lambda访问成员变量和静态变量
     *
     * <p>与局部变量不同，成员变量和静态变量不受 effectively final 限制：
     * <ul>
     *   <li>Lambda 可以自由读写成员变量</li>
     *   <li>Lambda 可以自由读写静态变量</li>
     *   <li>原因：这些变量存储在堆上，生命周期与对象一致</li>
     * </ul>
     */
    public void demoMemberAndStaticVariables() {
        System.out.println("\n========== 24.5.2 捕获成员变量与静态变量 ==========\n");

        // --- 读写成员变量 ---
        System.out.println("初始 instanceCounter = " + instanceCounter);

        Runnable increment = () -> {
            instanceCounter++;  // ✅ 可以修改成员变量
        };
        increment.run();
        increment.run();
        increment.run();

        System.out.println("3次自增后 instanceCounter = " + instanceCounter);

        // --- 读写静态变量 ---
        System.out.println("\n初始 staticCounter = " + staticCounter);

        Consumer<Integer> addToStatic = value -> {
            staticCounter += value;  // ✅ 可以修改静态变量
        };
        addToStatic.accept(10);
        addToStatic.accept(20);

        System.out.println("+10+20后 staticCounter = " + staticCounter);

        // --- 对比表 ---
        System.out.println("\n---------- 变量捕获规则对比 ----------");
        System.out.println("┌──────────────┬──────────┬──────────────────────────────────┐");
        System.out.println("│ 变量类型       │ 能否修改  │ 说明                               │");
        System.out.println("├──────────────┼──────────┼──────────────────────────────────┤");
        System.out.println("│ 局部变量       │ ❌ 不能   │ 必须 effectively final            │");
        System.out.println("│ 成员变量       │ ✅ 可以   │ 存储在堆上，Lambda持有this引用       │");
        System.out.println("│ 静态变量       │ ✅ 可以   │ 存储在方法区，全局可访问             │");
        System.out.println("└──────────────┴──────────┴──────────────────────────────────┘");
    }

    // ========================================
    // 24.5.3 this关键字的指向
    // ========================================

    /**
     * 演示：Lambda中 this 的指向
     *
     * <p>这是 Lambda 和匿名内部类的重要区别之一：
     * <ul>
     *   <li><b>Lambda中的this</b>：指向定义它的<b>外部类实例</b></li>
     *   <li><b>匿名内部类中的this</b>：指向<b>匿名类实例自身</b></li>
     * </ul>
     *
     * <p>这意味着在Lambda中，你可以直接通过 this 访问外部类的成员，
     * 而在匿名内部类中则需要用 OuterClass.this。
     */
    public void demoThisReference() {
        System.out.println("\n========== 24.5.3 this关键字的指向 ==========\n");

        // --- Lambda 中的 this ---
        System.out.println("【Lambda 中的 this】");
        Runnable lambdaRunnable = () -> {
            // this 指向 VariableScopeDemo 实例
            System.out.println("  this.getClass() = " + this.getClass().getSimpleName());
            // 可以直接访问外部类的成员
            System.out.println("  this.instanceCounter = " + this.instanceCounter);
        };
        lambdaRunnable.run();

        // --- 匿名内部类中的 this ---
        System.out.println("\n【匿名内部类中的 this】");
        Runnable anonymousRunnable = new Runnable() {
            @Override
            public void run() {
                // this 指向匿名 Runnable 实例
                System.out.println("  this.getClass() = " + this.getClass().getSimpleName());
                // 访问外部类成员需要用 OuterClass.this
                System.out.println("  VariableScopeDemo.this.instanceCounter = "
                        + VariableScopeDemo.this.instanceCounter);
            }
        };
        anonymousRunnable.run();

        System.out.println("\n---------- this 指向对比 ----------");
        System.out.println("外部类 = " + this.getClass().getSimpleName());
        System.out.println("Lambda中的this → 指向外部类: " + this.getClass().getSimpleName());
        System.out.println("匿名内部类中的this → 指向匿名类自身: $1/$2...");
    }

    /**
     * 演示：Lambda 中 this 的实际应用 —— 事件回调和成员访问
     */
    public void demoThisPracticalUsage() {
        System.out.println("\n---------- this 实际应用场景 ----------\n");

        // 场景：使用 Lambda 时，this 就是当前对象
        String outerName = "外部上下文";

        Supplier<String> contextSupplier = () -> {
            // this 可用，直接访问当前对象的成员
            return outerName + " | counter=" + this.instanceCounter;
        };

        System.out.println("Lambda中使用this获取上下文：" + contextSupplier.get());
    }

    // ========================================
    // 综合演示
    // ========================================

    public void demoComprehensive() {
        System.out.println("\n========== 综合演示 ==========\n");

        // 局部变量 —— 只能读
        final String prefix = "[LOG] ";

        // Lambda：读取局部变量 + 修改成员变量
        Consumer<String> logger = msg -> {
            // ✅ 读取局部变量（effectively final）
            // ✅ 修改成员变量
            instanceCounter++;
            System.out.println(prefix + "#" + instanceCounter + " " + msg);
            // ✅ this 指向外部类
            System.out.println("  来源类：" + this.getClass().getSimpleName());
        };

        logger.accept("第一条日志");
        logger.accept("第二条日志");
    }

    // ========================================
    // main 方法
    // ========================================

    public static void main(String[] args) {
        VariableScopeDemo demo = new VariableScopeDemo();

        demo.demoEffectivelyFinal();
        demo.demoEffectivelyFinalCorrect();
        demo.demoMemberAndStaticVariables();
        demo.demoThisReference();
        demo.demoThisPracticalUsage();
        demo.demoComprehensive();

        System.out.println("\n========== 24.5 总结 ==========");
        System.out.println("1. effectively final：局部变量在初始化后不能修改，Lambda才能捕获");
        System.out.println("2. 成员变量/静态变量：可以自由读写，不受限制");
        System.out.println("3. this指向：Lambda中的this指向外部类实例");
        System.out.println("   （匿名内部类的this指向自身 —— 这是两者的重要区别！）");
    }
}
