package My_Java_Lessons.Section9;

import java.util.Random;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class SectionNight03 {
    /**
     * 9.3 Random 类
     * 
     * 在实际开发过程中随机数的应用很普遍，为此Java的java.util包中提供了一个随机数生成器Random类，通过实例化一个Random类的对象，就可以调用该类
     * 中生成随机数的方法。语法如下：
     * Random r = new Random();
     * 
     * 其中r是指Random类对象的名称，在程序中可以任意指定。Random类提供了一系列生成随机数的方法，具体如下：
     * | 方法名        | 返回类型 | 描述                               |
     * |---|---|---|
     * | int nextInt() | int    | 生成一个随机的int型数据            |
     * | int nextInt(int bound) | int | 生成一个随机的int型数据，范围是0到bound-1 |
     * | double nextDouble() | double | 生成一个随机的double型数据，范围是0.0到1.0 |
     * | boolean nextBoolean() | boolean | 生成一个随机的boolean型数据        |
     * | long nextLong() | long | 生成一个随机的long型数据           |
     * | float nextFloat() | float | 生成一个随机的float型数据          |
     * | double nextGaussian() | double | 生成一个随机的double型数据，符合正态分布 |
     * 
     * 以上方法都是public的，因此可以在程序中直接调用。
     * 
     * 
     * ==============================================================================
     * ⚠️ Random 类的现状（JDK 26 开发者必读）
     * ==============================================================================
     * 
     * 1. java.util.Random 类在 JDK 17+ 中已被标记为 "legacy"（遗留类）
     * 2. JDK 26 推荐使用的替代方案：
     *    - java.util.concurrent.ThreadLocalRandom：多线程场景，性能更好，线程安全
     *    - java.util.SplittableRandom：单线程场景，性能最佳
     *    - java.util.random.RandomGenerator：JDK 17 引入的统一随机数生成器接口
     * 3. Random 类仍然存在但仅建议用于学习或遗留代码兼容
     * 
     * 【现代替代方案对照】
     * | 场景 | 遗留 API | 现代 API（JDK 26 推荐） |
     * |---|---|---|
     * | 单线程 | new Random().nextInt(bound) | ThreadLocalRandom.current().nextInt(bound) |
     * | 多线程 | new Random().nextInt(bound) | ThreadLocalRandom.current().nextInt(bound) |
     * | 更高性能 | new Random().nextInt(bound) | SplittableRandom.current().nextInt(bound) |
     * 
     * 
     * ==============================================================================
     * 补充知识点：Random 类的构造方法
     * ==============================================================================
     * 
     * | 构造方法 | 描述 |
     * |---|---|
     * | Random() | 使用当前系统时间作为种子，创建随机数生成器 |
     * | Random(long seed) | 使用指定种子创建随机数生成器（相同种子产生相同随机序列） |
     * 
     * 
     * ==============================================================================
     * 补充知识点：JDK 17+ 新增方法
     * ==============================================================================
     * 
     * Random 类在 JDK 17+ 中实现了 RandomGenerator 接口，新增了以下方法：
     * | 方法名 | 描述 |
     * |---|---|
     * | nextInt(int origin, int bound) | 生成 [origin, bound) 范围内的随机 int |
     * | nextLong(long origin, long bound) | 生成 [origin, bound) 范围内的随机 long |
     * | nextDouble(double origin, double bound) | 生成 [origin, bound) 范围内的随机 double |
     * | nextInt(int origin, int bound, RandomGenerator.SplittableGenerator g) | 带指定生成器的随机 int |
     * 
     * 
     * ==============================================================================
     * 补充知识点：随机数生成算法
     * ==============================================================================
     * 
     * Random 类使用线性同余算法（LCG），生成的随机数是伪随机数。
     * 公式：X(n+1) = (a * X(n) + c) mod m
     * 其中 a = 25214903917, c = 11, m = 2^48
     * 
     * 如果需要加密安全的随机数，应使用 java.security.SecureRandom 类。
     */
    public static void main(String[] args) {
        System.out.println("===== 抢红包模拟器 =====");
        Scanner sc = new Scanner(System.in);

        System.out.println("请输入红包个数：（单位：个）");
        int count = sc.nextInt();
        System.out.println("请输入红包总金额：（单位：元）");
        double totalAmount = sc.nextDouble();

        final double min = 0.01; // 单个红包最低金额

        // 1. 输入合法性校验
        if (count <= 0) {   // 红包个数必须大于0
            System.out.println("红包个数必须大于0");
            sc.close();
            return;
        }
        if (totalAmount < count * min) {    // 红包总金额不足，至少需要count * min元
            System.out.println("红包总金额不足，至少需要" + (count * min) + "元");
            sc.close();
            return;
        }

        // ========================================================================
        // 遗留 API 演示（仅用于学习，JDK 26 不推荐）
        // ========================================================================
        Random r = new Random();
        // 用"分"为单位进行整数运算，避免double精度丢失
        long remainingFen = Math.round(totalAmount * 100);  // 将总金额转换为分
        long minFen = 1; // 0.01元 = 1分  // 单个红包最低金额

        for (int i = 1; i <= count; i++) {  // 遍历每个红包
            long moneyFen;
            int leftPeople = count - i;     // 当前红包派发后，还剩可发的红包个数
            if (leftPeople == 0) {
                // 最后一个人，直接拿走剩余全部
                moneyFen = remainingFen;
            } else {
                // 二倍均值法：上限 = 剩余金额 / 剩余人数 * 2
                // 同时要保证剩下的钱能让后面每人至少拿到 min
                long avgMax = remainingFen / (leftPeople + 1) * 2;
                long safeMax = remainingFen - leftPeople * minFen;
                long max = Math.min(avgMax, safeMax);
                // 随机范围 [minFen, max]
                int bound = (int) (max - minFen);
                moneyFen = (bound > 0 ? r.nextInt(bound) : 0) + minFen;
            }
            remainingFen -= moneyFen;
            double money = moneyFen / 100.0;
            System.out.println("第" + i + "个红包：金额：" + money + "元");
        }

        // ========================================================================
        // 现代 API 演示（JDK 26 推荐）
        // ========================================================================
        System.out.println("\n===== 现代 API 演示（ThreadLocalRandom） =====");
        System.out.println("使用 ThreadLocalRandom.current().nextInt(bound) 替代 new Random().nextInt(bound)");
        System.out.println("生成 [0, 100) 的随机整数：" + ThreadLocalRandom.current().nextInt(100));
        System.out.println("生成 [50, 100] 的随机整数：" + ThreadLocalRandom.current().nextInt(50, 101));
        System.out.println("生成 [0.0, 1.0) 的随机小数：" + ThreadLocalRandom.current().nextDouble());

        sc.close();
    }
}
