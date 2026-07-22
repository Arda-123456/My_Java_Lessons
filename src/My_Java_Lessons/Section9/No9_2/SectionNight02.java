package My_Java_Lessons.Section9.No9_2;

/**
 * 9.2 Math 类
 * 
 * Math类概述
 * 
 * 开发者可以使用"+"、"-"、"*"、"/"、"%"等算术运算符完成一些简单的数学运算，但是如果遇到一些复杂的数学运算，可以使用Math类。Math类中包含了
 * 大量的数学运算方法，例如求绝对值、求平方根、求幂、求三角函数、指数、对数、取整、求随机数等。除此之外，Math类中还包含了一些常量，例如PI、E等。
 * 
 * 位于java.lang包中的Math类表示数学类，其中包含了大量的数学运算方法。因为Math类中的所有方法都被定义为static形式，所以可以直接通过Math的类
 * 名直接调用某个方法，而不需要创建Math类的对象。语法格式如下：
 * Math.方法名(参数列表);
 * 
 * 在Math类中除了数学方法，还有一些常量，例如PI、E等。这些常量都是public static final类型，作为Math类的成员变量出现，可以直接通过Math类
 * 名调用。语法格式如下：
 * Math.常量名
 * 
 * 
 * ==============================================================================
 * 一、Math 类的特点
 * ==============================================================================
 * 
 * 1. Math 类位于 java.lang 包，无需 import 即可使用
 * 2. Math 类是 final 类，不能被继承
 * 3. Math 类的构造方法是 private 的，不能实例化（不能 new Math()）
 * 4. 所有方法都是 static 的，直接通过类名调用
 * 5. 所有常量都是 public static final 类型
 * 
 * 
 * ==============================================================================
 * 二、Math 类的常量
 * ==============================================================================
 * 
 * | 常量名 | 类型 | 值 | 描述 |
 * | ---- | ---- | ---- | ---- |
 * | PI | double | 3.141592653589793 | 圆周率 π（圆的周长与直径之比） |
 * | E | double | 2.718281828459045 | 自然对数的底数 e |
 * | NaN | double | 非数字值 | 表示"不是数字"（Not a Number） |
 * | POSITIVE_INFINITY | double | 正无穷大 | 表示正无穷大 |
 * | NEGATIVE_INFINITY | double | 负无穷大 | 表示负无穷大 |
 * 
 * 
 * ==============================================================================
 * 三、Math 类的方法分类
 * ==============================================================================
 * 
 * 1. 基本运算：abs()、max()、min()、multiplyExact() 等
 * 2. 指数运算：pow()、sqrt()、cbrt()、exp()、expm1() 等
 * 3. 对数运算：log()、log10()、log1p() 等
 * 4. 三角函数：sin()、cos()、tan()、asin()、acos()、atan()、atan2() 等
 * 5. 双曲函数：sinh()、cosh()、tanh() 等
 * 6. 取整函数：ceil()、floor()、round()、rint()、trunc() 等
 * 7. 角度转换：toRadians()、toDegrees() 等
 * 8. 随机数：random()
 * 9. 精确运算（Java 8+）：addExact()、subtractExact()、multiplyExact()、incrementExact()、decrementExact()、negateExact()
 * 10. 浮点运算（Java 8+）：nextAfter()、nextUp()、nextDown()、ulp()、scalb()、copySign()、getExponent()
 * 11. 符号运算：signum()、IEEEremainder()
 * 
 * 
 * ==============================================================================
 * 四、Math 类的底层实现
 * ==============================================================================
 * 
 * 1. Math 类的大多数方法都是对底层原生（native）方法的封装
 * 2. 在 Java 中，Math 类的方法调用通常会被 JVM 优化为 CPU 指令（如 SSE、AVX 指令集）
 * 3. StrictMath 类：与 Math 类似，但保证在所有平台上得到相同的结果（性能略低）
 *    - Math 类允许平台相关的优化，性能更高
 *    - StrictMath 类保证跨平台结果一致性
 * 
 * 
 * ==============================================================================
 * 五、Math.random() 详解
 * ==============================================================================
 * 
 * Math.random() 方法返回一个 [0.0, 1.0) 范围内的 double 类型随机数
 * 包括 0.0，但不包括 1.0
 * 
 * 常用随机数生成公式：
 * - 生成 [0, n) 的随机整数：(int)(Math.random() * n)
 * - 生成 [min, max] 的随机整数：(int)(Math.random() * (max - min + 1)) + min
 * - 生成 [min, max) 的随机小数：Math.random() * (max - min) + min
 * 
 * 示例：
 * int random1 = (int)(Math.random() * 100);        // [0, 100)
 * int random2 = (int)(Math.random() * 51) + 50;    // [50, 100]
 * double random3 = Math.random() * 9.0 + 1.0;      // [1.0, 10.0)
 * 
 * 注意：从 Java 7 开始，推荐使用 java.util.concurrent.ThreadLocalRandom 或 java.util.Random 类生成随机数
 * 
 * 
 * ==============================================================================
 * 六、Math 类方法的重载
 * ==============================================================================
 * 
 * Math 类的很多方法都有多个重载版本，支持不同的参数类型：
 * 
 * - abs() 方法：abs(int)、abs(long)、abs(float)、abs(double)
 * - max() 方法：max(int, int)、max(long, long)、max(float, float)、max(double, double)
 * - min() 方法：min(int, int)、min(long, long)、min(float, float)、min(double, double)
 * - round() 方法：round(float) 返回 int、round(double) 返回 long
 * - ceil()、floor()：参数为 double，返回值也为 double
 * 
 * 
 * ==============================================================================
 * 七、Java 8+ 新增方法
 * ==============================================================================
 * 
 * Java 8 为 Math 类新增了多个实用方法：
 * 
 * 1. 精确算术运算（溢出时抛出异常）：
 *    - addExact(int x, int y)：精确加法
 *    - subtractExact(int x, int y)：精确减法
 *    - multiplyExact(int x, int y)：精确乘法
 *    - incrementExact(int x)：精确自增
 *    - decrementExact(int x)：精确自减
 *    - negateExact(int x)：精确取反
 *    - toIntExact(long value)：long 转 int，溢出时抛出异常
 * 
 * 2. 其他新方法：
 *    - floorDiv(int x, int y)：向下取整的除法
 *    - floorMod(int x, int y)：向下取整的取模
 *    - nextAfter(double start, double direction)：返回 start 向 direction 方向的下一个浮点数
 *    - nextUp(double d)：返回 d 向正无穷方向的下一个浮点数
 *    - nextDown(double d)：返回 d 向负无穷方向的下一个浮点数
 *    - ulp(double d)：返回 d 的最后一位的单位值（Unit in the Last Place）
 *    - log1p(double x)：返回 ln(x + 1)
 *    - expm1(double x)：返回 e^x - 1
 *    - copySign(double magnitude, double sign)：返回具有 sign 符号和 magnitude 绝对值的值
 *    - getExponent(double d)：返回 d 的无偏指数
 *    - fma(double a, double b, double c)：融合乘加运算（a * b + c）
 * 
 * 
 * ==============================================================================
 * 八、Math 与 StrictMath 的区别
 * ==============================================================================
 * 
 * | 特性 | Math | StrictMath |
 * | ---- | ---- | ---- |
 * | 性能 | 更高（允许平台优化） | 略低（保证一致性） |
 * | 结果一致性 | 可能因平台而异 | 所有平台结果相同 |
 * | 底层实现 | 部分使用 CPU 指令 | 使用软件算法 |
 * | 使用场景 | 一般场景 | 需要精确复现实验结果的场景 |
 * 
 * 对于大多数应用，使用 Math 类即可。只有在需要跨平台结果完全一致时，才使用 StrictMath。
 * 
 * 
 * ==============================================================================
 * 九、常见数学计算场景
 * ==============================================================================
 * 
 * 1. 计算圆的面积：double area = Math.PI * radius * radius;
 * 2. 计算圆的周长：double circumference = 2 * Math.PI * radius;
 * 3. 计算两点间距离：double distance = Math.sqrt(Math.pow(x2-x1, 2) + Math.pow(y2-y1, 2));
 * 4. 计算复利：double amount = principal * Math.pow(1 + rate, years);
 * 5. 角度转弧度：double radians = Math.toDegrees(45);
 * 6. 弧度转角度：double degrees = Math.toRadians(Math.PI / 4);
 */
public class SectionNight02 {
    public static void main(String[] args) {
        // ========== 示例1：Math 类的常量 ==========
        System.out.println("===== Math 类的常量 =====");
        System.out.println("Math.PI = " + Math.PI);
        System.out.println("Math.E = " + Math.E);
        
        // ========== 示例2：Math 类的方法调用（static） ==========
        System.out.println("\n===== Math 类的方法调用 =====");
        
        // 直接通过类名调用，无需创建 Math 对象
        System.out.println("Math.abs(-10) = " + Math.abs(-10));
        System.out.println("Math.max(5, 8) = " + Math.max(5, 8));
        System.out.println("Math.sqrt(16) = " + Math.sqrt(16));
        System.out.println("Math.pow(2, 10) = " + Math.pow(2, 10));
        
        // ========== 示例3：Math.random() 生成指定范围的随机数 ==========
        System.out.println("\n===== 随机数生成 =====");
        
        // 生成 [0, 100) 的随机整数
        int random1 = (int)(Math.random() * 100);
        System.out.println("生成 [0, 100) 的随机整数：" + random1);
        
        // 生成 [50, 100] 的随机整数
        int random2 = (int)(Math.random() * 51) + 50;
        System.out.println("生成 [50, 100] 的随机整数：" + random2);
        
        // ========== 示例4：常见数学计算场景 ==========
        System.out.println("\n===== 常见数学计算场景 =====");
        
        // 场景1：计算圆的面积
        double radius = 5.0;
        double circleArea = Math.PI * radius * radius;
        System.out.println("半径为 " + radius + " 的圆面积：" + circleArea);
        
        // 场景2：计算圆的周长
        double circumference = 2 * Math.PI * radius;
        System.out.println("半径为 " + radius + " 的圆周长：" + circumference);
        
        // 场景3：计算两点间距离
        double x1 = 0, y1 = 0, x2 = 3, y2 = 4;
        double distance = Math.sqrt(Math.pow(x2-x1, 2) + Math.pow(y2-y1, 2));
        System.out.println("点(0,0) 到点(3,4) 的距离：" + distance);
        
        // 场景4：角度与弧度转换
        double degrees = 45.0;
        double radians = Math.toRadians(degrees);
        System.out.println(degrees + "度 = " + radians + "弧度");
        System.out.println(Math.PI / 4 + "弧度 = " + Math.toDegrees(Math.PI / 4) + "度");
    }
}
