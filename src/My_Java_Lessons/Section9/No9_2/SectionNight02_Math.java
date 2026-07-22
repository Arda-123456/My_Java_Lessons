package My_Java_Lessons.Section9.No9_2;

/**
 * Math 类常量与基本方法演示
 * 
 * 本示例演示了 Math 类中的常量和基本方法，包括：
 * 1. 常量：PI（圆周率）、E（自然对数底数）
 * 2. 基本方法：abs()（求绝对值）
 */
public class SectionNight02_Math {
    static void main(String[] args) {
        // ========== 1. Math 类的常量 ==========
        
        // Math.PI：圆周率 π，约等于 3.141592653589793
        // 用于圆的面积、周长等计算
        double pi = Math.PI;
        
        // Math.E：自然对数的底数 e，约等于 2.718281828459045
        // 用于指数函数、对数函数等计算
        double e = Math.E;

        System.out.println("The value of pi is " + pi);
        System.out.println("The value of e is " + e);
        
        // ========== 2. 绝对值方法 ==========
        
        int num = 10;
        
        // Math.abs(x)：返回 x 的绝对值
        // 支持 int、long、float、double 四种类型
        // 注意：对于 Integer.MIN_VALUE 和 Long.MIN_VALUE，abs() 返回原值（因为超出正数范围）
        int abs_num = Math.abs(num);

        System.out.println("The absolute value of " + num + " is " + abs_num);
        
        // ========== 补充示例：不同类型的绝对值 ==========
        
        // int 类型的绝对值
        int negInt = -100;
        System.out.println("\n===== 不同类型的绝对值 =====");
        System.out.println("int 绝对值：" + Math.abs(negInt));
        
        // long 类型的绝对值
        long negLong = -12345678901234L;
        System.out.println("long 绝对值：" + Math.abs(negLong));
        
        // float 类型的绝对值
        float negFloat = -3.14f;
        System.out.println("float 绝对值：" + Math.abs(negFloat));
        
        // double 类型的绝对值
        double negDouble = -2.718281828;
        System.out.println("double 绝对值：" + Math.abs(negDouble));
        
        // ========== 补充示例：PI 和 E 的实际应用 ==========
        
        System.out.println("\n===== PI 和 E 的实际应用 =====");
        
        // 计算圆的面积
        double radius = 5.0;
        double circleArea = Math.PI * radius * radius;
        System.out.println("半径为 " + radius + " 的圆面积：" + circleArea);
        
        // 计算圆的周长
        double circumference = 2 * Math.PI * radius;
        System.out.println("半径为 " + radius + " 的圆周长：" + circumference);
        
        // 使用 e 计算指数增长
        double principal = 1000.0;
        double rate = 0.05;
        double time = 10.0;
        double amount = principal * Math.pow(Math.E, rate * time);
        System.out.println("本金 " + principal + "，年利率 " + rate * 100 + "%，" + time + " 年后（连续复利）：" + amount);
    }
}
