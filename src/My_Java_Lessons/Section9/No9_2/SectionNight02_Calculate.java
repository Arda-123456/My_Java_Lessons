package My_Java_Lessons.Section9.No9_2;

/**
 * Math 类常用数学运算方法演示
 * 
 * 常用数学运算方法
 * <p>
 * Math类中的数学方法较多，如求绝对值、求平方根、求幂、求三角函数、指数、对数、取整、求随机数等。详见下表
 * | 类别 | 方法名         | 功能描述                   |
 * | 取最大值 | Math.max(x, y) | 求x和y中的最大值       |
 * | 取最小值 | Math.min(x, y) | 求x和y中的最小值       |
 * | 取绝对值 | Math.abs(x)    | 求x的绝对值              |
 * | 求平方根 | Math.sqrt(x)   | 求x的平方根              |
 * | 求幂    | Math.pow(x, y) | 求x的y次幂             |
 * | 求三角函数| Math.sin(x)    | 求x的正弦值            |
 * |         | Math.cos(x)    | 求x的余弦值            |
 * |         | Math.tan(x)    | 求x的正切值            |
 * | 求指数    | Math.exp(x)    | 求e的x次幂             |
 * | 求对数    | Math.log(x)    | 求x的自然对数          |
 * | 求以10为底的对数| Math.log10(x)  | 求x的以10为底的对数    |
 * | 取整      | Math.ceil(x)   | 求大于或等于x的最小整数|
 * | 取整      | Math.floor(x)  | 求小于或等于x的最大整数|
 * | 取整      | Math.round(x)  | 求x的四舍五入值            |
 */
public class SectionNight02_Calculate {
    public static void main(String[] args) {
        int num1 = 123;
        double num2 = -123.45;
        
        // ========== 1. 取最值方法 ==========
        
        // Math.max(x, y)：返回 x 和 y 中的较大值
        // 支持 int、long、float、double 四种类型
        System.out.println("===== 取最值方法 =====");
        System.out.println("Max: " + Math.max(num1, num2));
        
        // Math.min(x, y)：返回 x 和 y 中的较小值
        // 支持 int、long、float、double 四种类型
        System.out.println("Min: " + Math.min(num1, num2));
        
        // ========== 2. 绝对值方法 ==========
        
        // Math.abs(x)：返回 x 的绝对值
        // 支持 int、long、float、double 四种类型
        // 注意：对于 Integer.MIN_VALUE 和 Long.MIN_VALUE，abs() 返回原值（因为超出正数范围）
        System.out.println("\n===== 绝对值方法 =====");
        System.out.println("Absolute: " + Math.abs(num2));
        
        // 特殊示例：Integer.MIN_VALUE 的绝对值
        System.out.println("Integer.MIN_VALUE 的绝对值：" + Math.abs(Integer.MIN_VALUE));
        System.out.println("（注意：结果仍为负数，因为 Integer.MAX_VALUE + 1 = Integer.MIN_VALUE）");
        
        // ========== 3. 平方根方法 ==========
        
        // Math.sqrt(x)：返回 x 的正平方根
        // 参数必须 >= 0，如果 x < 0，返回 NaN
        // 如果 x = 0，返回 0.0
        // 如果 x = +∞，返回 +∞
        // 如果 x = NaN，返回 NaN
        System.out.println("\n===== 平方根方法 =====");
        System.out.println("Square Root: " + Math.sqrt(num1));
        System.out.println("sqrt(0): " + Math.sqrt(0));
        System.out.println("sqrt(2): " + Math.sqrt(2));
        System.out.println("sqrt(-1): " + Math.sqrt(-1) + "（NaN，负数无实数平方根）");
        
        // ========== 4. 幂函数方法 ==========
        
        // Math.pow(x, y)：返回 x 的 y 次幂（x^y）
        // 返回值为 double 类型
        // 特殊情况：
        // - 如果 y = 0，返回 1.0
        // - 如果 y = 1，返回 x
        // - 如果 x = 0 且 y > 0，返回 0.0
        // - 如果 x < 0 且 y 不是整数，返回 NaN
        System.out.println("\n===== 幂函数方法 =====");
        System.out.println("Power: " + Math.pow(num1, 2));
        System.out.println("2^10 = " + Math.pow(2, 10));
        System.out.println("10^0 = " + Math.pow(10, 0));
        System.out.println("5^0.5 = " + Math.pow(5, 0.5) + "（等同于 sqrt(5)）");
        
        // ========== 5. 三角函数方法 ==========
        
        // Math.sin(x)：返回 x 的正弦值，x 为弧度
        // Math.cos(x)：返回 x 的余弦值，x 为弧度
        // Math.tan(x)：返回 x 的正切值，x 为弧度
        // 注意：参数 x 必须是弧度，不是角度！需要使用 Math.toRadians() 转换
        System.out.println("\n===== 三角函数方法 =====");
        double angle = 45.0;
        double radians = Math.toRadians(angle);
        
        System.out.println(angle + "度的正弦值：" + Math.sin(radians));
        System.out.println(angle + "度的余弦值：" + Math.cos(radians));
        System.out.println(angle + "度的正切值：" + Math.tan(radians));
        
        // 反三角函数
        System.out.println("\n===== 反三角函数方法 =====");
        System.out.println("asin(0.5) = " + Math.toDegrees(Math.asin(0.5)) + "度");
        System.out.println("acos(0.5) = " + Math.toDegrees(Math.acos(0.5)) + "度");
        System.out.println("atan(1) = " + Math.toDegrees(Math.atan(1)) + "度");
        
        // ========== 6. 指数函数方法 ==========
        
        // Math.exp(x)：返回 e 的 x 次幂（e^x），其中 e ≈ 2.71828
        // 如果 x = 0，返回 1.0
        // 如果 x = +∞，返回 +∞
        // 如果 x = -∞，返回 0.0
        // 如果 x = NaN，返回 NaN
        System.out.println("\n===== 指数函数方法 =====");
        System.out.println("Exponential: " + Math.exp(num1));
        System.out.println("e^0 = " + Math.exp(0));
        System.out.println("e^1 = " + Math.exp(1));
        System.out.println("e^2 = " + Math.exp(2));
        
        // ========== 7. 对数函数方法 ==========
        
        // Math.log(x)：返回 x 的自然对数（以 e 为底）
        // 如果 x <= 0，返回 NaN
        // 如果 x = +∞，返回 +∞
        // 如果 x = 0，返回 -∞
        System.out.println("\n===== 对数函数方法 =====");
        System.out.println("Logarithm: " + Math.log(num1));
        System.out.println("ln(e) = " + Math.log(Math.E));
        System.out.println("ln(1) = " + Math.log(1));
        
        // Math.log10(x)：返回 x 的以 10 为底的对数
        System.out.println("\n===== 以10为底的对数方法 =====");
        System.out.println("log10(100) = " + Math.log10(100));
        System.out.println("log10(1000) = " + Math.log10(1000));
        System.out.println("log10(1) = " + Math.log10(1));
        
        // Math.log1p(x)：返回 ln(x + 1)，对于小值 x 精度更高
        System.out.println("log1p(0.001) = " + Math.log1p(0.001));
        
        // ========== 8. 取整函数方法 ==========
        
        // Math.ceil(x)：向上取整，返回大于或等于 x 的最小整数（返回 double 类型）
        System.out.println("\n===== 取整函数方法 =====");
        System.out.println("Ceiling: " + Math.ceil(num2));
        
        // Math.floor(x)：向下取整，返回小于或等于 x 的最大整数（返回 double 类型）
        System.out.println("Floor: " + Math.floor(num2));
        
        // Math.round(x)：四舍五入
        // round(float) 返回 int，round(double) 返回 long
        // 实现原理：(long)Math.floor(x + 0.5)
        System.out.println("Rounding: " + Math.round(num2));
        
        // 更多取整示例
        System.out.println("\n===== 取整函数对比 =====");
        double testNum = 3.7;
        System.out.println("原始值：" + testNum);
        System.out.println("ceil(3.7) = " + Math.ceil(testNum) + "（向上取整）");
        System.out.println("floor(3.7) = " + Math.floor(testNum) + "（向下取整）");
        System.out.println("round(3.7) = " + Math.round(testNum) + "（四舍五入）");
        System.out.println("rint(3.7) = " + Math.rint(testNum) + "（最接近的整数）");
        
        double testNum2 = -3.7;
        System.out.println("\n原始值：" + testNum2);
        System.out.println("ceil(-3.7) = " + Math.ceil(testNum2) + "（向上取整）");
        System.out.println("floor(-3.7) = " + Math.floor(testNum2) + "（向下取整）");
        System.out.println("round(-3.7) = " + Math.round(testNum2) + "（四舍五入）");
        System.out.println("rint(-3.7) = " + Math.rint(testNum2) + "（最接近的整数）");
        
        // ========== 9. 随机数方法 ==========
        
        // Math.random()：返回 [0.0, 1.0) 范围内的随机 double 值
        System.out.println("\n===== 随机数方法 =====");
        System.out.println("random() = " + Math.random());
        System.out.println("random() = " + Math.random());
        System.out.println("random() = " + Math.random());
        
        // 生成指定范围的随机整数
        int min = 10;
        int max = 50;
        int randomInt = (int)(Math.random() * (max - min + 1)) + min;
        System.out.println("[" + min + ", " + max + "] 范围的随机整数：" + randomInt);
    }
}
