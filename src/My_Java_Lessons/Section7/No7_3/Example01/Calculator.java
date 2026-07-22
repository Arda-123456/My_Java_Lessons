package My_Java_Lessons.Section7.No7_3.Example01;

/**
 * --类的多态--
 * 在Java中，多态的含义是"一种定义，多种实现"，例如，运算符"+"作用于两个整形变量的目的是求和，作用于两个字符型/字符串型量的目的是将其连接在一起。
 * 类的多态性可以从两个方面体现：一是方法的重载，二是类的上下转型。
 * <p>
 * 【方法重载（Overload）示例类】
 * 
 * 【方法重载的定义】
 * 方法的重载就是在同一个类中允许多个同名方法，只要这些方法的参数个数或参数类型不同即可。
 * 
 * 【方法重载的起源】
 * 构造方法的名称由类名决定。如果以不同的方式创建某个类的对象，那么就需要使用多个形参不同的构造方法来完成。为了让这些方法名相同但形参不同的构造方法同
 * 时存在，必须用到"方法的重载"。虽然方法的重载起源于构造方法，但是它也可以应用到其他方法中。
 * 
 * 【方法重载的关键要素】
 * - 同一类中
 * - 相同方法名
 * - 不同参数列表（类型、数量或顺序）
 * 
 * 【重要概念区分】
 * 1. 方法重载（Overload）：在同一个类中，方法名相同但参数列表不同（参数类型、个数或顺序不同）
 *    - 与返回值类型无关
 *    - 与访问修饰符无关
 * 2. 方法重写（Override）：子类重新定义父类中的方法，方法签名完全相同
 * 
 * 【变量作用域说明】
 * - 局部变量：仅在方法内有效，用于临时计算，不会影响其他方法调用
 * - 成员变量：在整个对象生命周期内有效，用于维护对象状态
 * - 在方法重载场景中，使用局部变量更合适，因为每次方法调用都应独立处理
 */
public class Calculator {
    
    /**
     * 整数加法 - 重载方法1
     * @param x 第一个整数
     * @param y 第二个整数
     */
    public void add(int x, int y) {
        int result = x + y;  // 使用局部变量，避免状态污染
        System.out.println("整数加法: " + x + " + " + y + " = " + result);
    }

    /**
     * 整数减法 - 重载方法1
     * @param x 被减数
     * @param y 减数
     */
    public void minus(int x, int y) {
        int result = x - y;
        System.out.println("整数减法: " + x + " - " + y + " = " + result);
    }

    /**
     * 整数乘法 - 重载方法1
     * @param x 第一个整数
     * @param y 第二个整数
     */
    public void multiply(int x, int y) {
        int result = x * y;
        System.out.println("整数乘法: " + x + " * " + y + " = " + result);
    }

    /**
     * 整数除法 - 重载方法1
     * @param x 被除数
     * @param y 除数
     */
    public void division(int x, int y) {
        if (y != 0) {
            int result = x / y;
            System.out.println("整数除法: " + x + " / " + y + " = " + result);
        } else {
            System.out.println("错误：除数不能为0");
        }
    }

    /**
     * 浮点数加法 - 重载方法2（参数类型不同）
     * @param x 第一个浮点数
     * @param y 第二个浮点数
     */
    public void add(double x, double y) {
        double result = x + y;  // 使用局部变量，避免状态污染
        System.out.println("浮点数加法: " + x + " + " + y + " = " + result);
    }

    /**
     * 浮点数减法 - 重载方法2（参数类型不同）
     * @param x 被减数
     * @param y 减数
     */
    public void minus(double x, double y) {
        double result = x - y;
        System.out.println("浮点数减法: " + x + " - " + y + " = " + result);
    }

    /**
     * 浮点数乘法 - 重载方法2（参数类型不同）
     * @param x 第一个浮点数
     * @param y 第二个浮点数
     */
    public void multiply(double x, double y) {
        double result = x * y;
        System.out.println("浮点数乘法: " + x + " * " + y + " = " + result);
    }

    /**
     * 浮点数除法 - 重载方法2（参数类型不同）
     * @param x 被除数
     * @param y 除数
     */
    public void division(double x, double y) {
        if (y != 0) {
            double result = x / y;
            System.out.println("浮点数除法: " + x + " / " + y + " = " + result);
        } else {
            System.out.println("错误：除数不能为0");
        }
    }

    /**
     * 字符串拼接 - 重载方法3（参数类型不同）
     * @param x 第一个字符串
     * @param y 第二个字符串
     * @return 拼接后的字符串
     */
    public String add(String x, String y) {
        String result = x + y;
        System.out.println("字符串拼接: \"" + x + "\" + \"" + y + "\" = \"" + result + "\"");
        return result;
    }

    /**
     * 三数相加 - 重载方法4（参数个数不同）
     * @param x 第一个整数
     * @param y 第二个整数
     * @param z 第三个整数
     */
    public void add(int x, int y, int z) {
        int result = x + y + z;
        System.out.println("三数相加: " + x + " + " + y + " + " + z + " = " + result);
    }

    /**
     * 三数相减 - 重载方法4（参数个数不同）
     * @param x 第一个整数
     * @param y 第二个整数
     * @param z 第三个整数
     */
    public void minus(int x, int y, int z) {
        int result = x - y - z;
        System.out.println("三数相减: " + x + " - " + y + " - " + z + " = " + result);
    }

    /**
     * 三数相乘 - 重载方法4（参数个数不同）
     * @param x 第一个整数
     * @param y 第二个整数
     * @param z 第三个整数
     */
    public void multiply(int x, int y, int z) {
        int result = x * y * z;
        System.out.println("三数相乘: " + x + " * " + y + " * " + z + " = " + result);
    }

    /**
     * 三数相除 - 重载方法4（参数个数不同）
     * @param x 第一个整数
     * @param y 第二个整数
     * @param z 第三个整数
     */
    public void division(int x, int y, int z) {
        if (y != 0 && z != 0) {
            int result = x / y / z;
            System.out.println("三数相除: " + x + " / " + y + " / " + z + " = " + result);
        } else {
            System.out.println("错误：除数不能为0");
        }
    }
}
