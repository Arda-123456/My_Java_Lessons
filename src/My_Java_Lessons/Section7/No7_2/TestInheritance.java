package My_Java_Lessons.Section7.No7_2;

/**
 * 测试类 - 演示 Example01 和 Example02 的使用
 * <p>
 * 本测试类展示了：
 * 1. 使用 Example01（科学计算器）- extends 关键字
 * 2. 使用 Example02（累加累乘计算器）- 方法的重写
 * 3. 对比父类和子类的不同行为
 */
public class TestInheritance {
    /**
     * 测试父类 SectionSeven_father
     */
    public static void testFatherClass() {
        SectionSeven_father father = new SectionSeven_father();

        System.out.println("1. 基础加法：5 + 3 = ");
        father.add(5, 3);

        System.out.println("2. 基础减法：10 - 4 = ");
        father.minus(10, 4);

        System.out.println("3. 基础乘法：6 × 7 = ");
        father.multiply(6, 7);

        System.out.println("4. 基础除法：20 ÷ 4 = ");
        father.division(20, 4);

        System.out.println("\n父类特点：只能进行基本的四则运算");
    }

    /**
     * 测试 Example01（科学计算器）
     */
    public static void testExample01() {
        Example01 sciCalculator = new Example01();

        System.out.println("1. 继承父类的加法：5 + 3 = ");
        sciCalculator.add(5, 3);

        System.out.println("2. 新增科学计算 - 幂运算：2^10 = ");
        double powerResult = sciCalculator.power(2, 10);
        System.out.println(powerResult);

        System.out.println("3. 新增科学计算 - 平方根：√144 = ");
        double sqrtResult = sciCalculator.sqrt(144);
        System.out.println(sqrtResult);

        System.out.println("4. 新增科学计算 - 正弦：sin(π/2) = ");
        double sinResult = sciCalculator.sin(Math.PI / 2);
        System.out.println(sinResult);

        System.out.println("5. 新增科学计算 - 对数：ln(e) = ");
        double logResult = sciCalculator.ln(Math.E);
        System.out.println(logResult);

        System.out.println("\nExample01 特点：在继承父类四则运算的基础上，增加了科学计算功能");
    }

    /**
     * 测试 Example02（累加累乘计算器）
     */
    public static void testExample02() {
        Example02 accumulator = new Example02();

        System.out.println("1. 重写的加法（累加）：从 1 累加到 5 = ");
        accumulator.add(1, 5);

        System.out.println("2. 重写的减法（累减）：从 10 累减到 5 = ");
        accumulator.minus(10, 5);

        System.out.println("3. 重写的乘法（累乘）：从 1 累乘到 5 = ");
        accumulator.multiply(1, 5);

        System.out.println("4. 重写的除法（因式分解）：15 ÷ 3 = ");
        accumulator.division(15, 3);

        System.out.println("\nExample02 特点：重写了父类的四则运算方法，实现了累加、累减、累乘、因式分解功能");
    }

    /**
     * 对比父类和子类的区别
     */
    public static void compareFatherAndSon() {
        System.out.println("=== 对比：父类 vs Example01 vs Example02 ===\n");

        // 创建三个对象
        SectionSeven_father father = new SectionSeven_father();
        Example01 example01 = new Example01();
        Example02 example02 = new Example02();

        // 对比加法
        System.out.println("【加法对比】计算 5 + 3：");
        System.out.print("  父类：");
        father.add(5, 3);
        System.out.print("  Example01：");
        example01.add(5, 3);
        System.out.print("  Example02：");
        example02.add(5, 3);
        System.out.println("  说明：父类和 Example01 是普通加法，Example02 是累加\n");

        // 对比乘法
        System.out.println("【乘法对比】计算 2 × 4：");
        System.out.print("  父类：");
        father.multiply(2, 4);
        System.out.print("  Example01：");
        example01.multiply(2, 4);
        System.out.print("  Example02：");
        example02.multiply(2, 4);
        System.out.println("  说明：父类和 Example01 是普通乘法，Example02 是累乘\n");

        // 对比除法
        System.out.println("【除法对比】计算 10 ÷ 2：");
        System.out.print("  父类：");
        father.division(10, 2);
        System.out.print("  Example01：");
        example01.division(10, 2);
        System.out.print("  Example02：");
        example02.division(10, 2);
        System.out.println("  说明：父类和 Example01 是普通除法，Example02 是因式分解\n");

        // 科学计算功能对比
        System.out.println("【科学计算对比】计算 2^8：");
        System.out.print("  父类：");
        System.out.println("❌ 不支持科学计算");
        System.out.print("  Example01：");
        double result = example01.power(2, 8);
        System.out.println(result + " ✅");
        System.out.print("  Example02：");
        System.out.println("❌ 不支持科学计算\n");

        // 累加功能对比
        System.out.println("【累加功能对比】计算从 1 加到 10：");
        System.out.print("  父类：");
        System.out.println("❌ 不支持累加");
        System.out.print("  Example01：");
        System.out.println("❌ 不支持累加");
        System.out.print("  Example02：");
        example02.add(1, 10);
        System.out.println("✅\n");

        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println("总结：");
        System.out.println("• 父类：基础四则运算（add, minus, multiply, division）");
        System.out.println("• Example01：继承父类 + 科学计算（power, sqrt, sin, cos 等）");
        System.out.println("• Example02：重写父类 + 累加累乘 + 因式分解");
        System.out.println("═══════════════════════════════════════════════════════");
    }

    public static void main(String[] args) {               // 测试入口
        System.out.println("╔═════════════════════════════════════════════════════════╗");
        System.out.println("║          Section 7.2 继承与重写测试                        ║");
        System.out.println("╚═════════════════════════════════════════════════════════╝\n");

        // ========== 第一部分：测试父类（基础四则运算） ==========
        System.out.println("【第一部分】测试父类 SectionSeven_father（基础四则运算）");
        System.out.println("═══════════════════════════════════════════════════════");
        testFatherClass();

        System.out.println("\n");

        // ========== 第二部分：测试 Example01（科学计算器） ==========
        System.out.println("【第二部分】测试 Example01（科学计算器）");
        System.out.println("═══════════════════════════════════════════════════════");
        testExample01();

        System.out.println("\n");

        // ========== 第三部分：测试 Example02（累加累乘计算器） ==========
        System.out.println("【第三部分】测试 Example02（累加累乘计算器）");
        System.out.println("═══════════════════════════════════════════════════════");
        testExample02();

        System.out.println("\n");

        // ========== 第四部分：对比父类和子类的区别 ==========
        System.out.println("【第四部分】对比父类和子类的区别");
        System.out.println("═══════════════════════════════════════════════════════");
        compareFatherAndSon();

        System.out.println("\n");
        System.out.println("╔═════════════════════════════════════════════════════════╗");
        System.out.println("║                    测试完成！                             ║");
        System.out.println("╚═════════════════════════════════════════════════════════╝");
    }
}
