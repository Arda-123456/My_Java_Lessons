package My_Java_Lessons.Section7.No7_3.Example01;

/**
 * --类的多态--
 * 在Java中，多态的含义是"一种定义，多种实现"，例如，运算符"+"作用于两个整形变量的目的是求和，作用于两个字符型/字符串型量的目的是将其连接在一起。
 * 类的多态性可以以从两个方面体现：一是方法的重载，二是类的上下转型。
 * <p>
 * 【方法重载测试类】
 * 
 * 【测试目标】
 * 1. 验证方法重载机制：根据参数类型自动选择对应的方法
 * 2. 展示不同类型的重载方法调用
 * 3. 说明局部变量在方法重载中的优势
 */
public class CalculateTest {
    public static void main(String[] args) {
        System.out.println("=== 方法重载（Overload）演示 ===");
        System.out.println("方法重载是指在同一个类中，方法名相同但参数列表不同的多个方法");
        System.out.println("JVM会根据传入的参数类型和数量自动选择对应的方法\n");

        Calculator calculator = new Calculator();

        System.out.println("【整数运算重载方法】");
        calculator.add(1, 2);           // 调用 add(int, int)
        calculator.minus(10, 5);        // 调用 minus(int, int)
        calculator.multiply(2, 3);      // 调用 multiply(int, int)
        calculator.division(10, 5);     // 调用 division(int, int)

        System.out.println("\n【浮点数运算重载方法】");
        calculator.add(1.5, 2.5);       // 调用 add(double, double)
        calculator.minus(10.5, 5.5);    // 调用 minus(double, double)
        calculator.multiply(2.5, 3.5);  // 调用 multiply(double, double)
        calculator.division(10.5, 5.5); // 调用 division(double, double)

        System.out.println("\n【字符串拼接重载方法】");
        String result = calculator.add("Hello", "World"); // 调用 add(String, String)
        System.out.println("返回结果: " + result);

        System.out.println("\n【参数个数不同的重载方法】");
        calculator.add(1, 2, 3);          // 调用 add(int, int, int)
        calculator.minus(10, 5, 2);       // 调用 minus(int, int, int)
        calculator.multiply(2, 3, 4);     // 调用 multiply(int, int, int)
        calculator.division(10, 5, 2);    // 调用 division(int, int, int)

        System.out.println("\n=== 变量作用域说明 ===");
        System.out.println("注意：每个方法都使用局部变量，互不影响");
        System.out.println("这确保了方法调用的独立性和可预测性");
        System.out.println("如果使用成员变量，可能会出现状态污染问题");
    }
}
