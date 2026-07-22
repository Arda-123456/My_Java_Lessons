package My_Java_Lessons.Section7.No7_2;

/**
 * extends 关键字 - 类的继承
 * 
 * 在 Java 中，让一个类继承另一个类需要使用 extends 关键字，语法如下：
 * ChildClass extends ParentsClass
 * 
 * 继承的基本概念：
 * - 子类可以继承父类的属性和方法
 * - 子类可以在继承的基础上扩展新的功能
 * - 子类可以重写父类的方法以改变其行为
 * 
 * 注意事项：
 * 1. Java 只支持单继承，一个类只能有一个直接父类
 * 2. 子类可以访问父类的 public 和 protected 成员
 * 3. 子类不能访问父类的 private 成员
 * 4. 构造方法不能被继承
 * 
 * @author 教学示例
 * @version 1.0
 */
public class Example01 extends SectionSeven_father {
    
    // 继承自父类的属性：result (int 类型)
    // 继承自父类的方法：add()、minus()、multiply()、division()
    
    /**
     * 结果属性，用于存储计算结果（double 类型）
     * 
     * 思考：父类中已有 result 属性，为什么还需要重新定义？
     * 
     * 原因：
     * 1. 父类的 result 是 int 类型，只能存储整数
     * 2. 科学计算涉及浮点数运算（如平方根、三角函数等）
     * 3. 需要更高精度的结果存储
     * 
     * 注意：这是属性隐藏（Shadowing），不是重写
     * - 子类定义同名属性会隐藏父类的同名属性
     * - 访问子类对象时使用子类的属性
     * - 访问父类对象时使用父类的属性
     */
    double result;

    // ========================================
    // 科学计算方法扩展
    // 以下是父类不具备的科学计算功能
    // ========================================

    /**
     * 幂方法 - 计算一个数的指数
     * 公式：base^exponent
     * 
     * @param base     底数
     * @param exponent 指数
     * @return 计算结果
     * 
     * 示例：power(2, 3) = 8.0
     */
    public double power(double base, double exponent) {
        result = Math.pow(base, exponent);
        return result;
    }

    /**
     * 平方根方法 - 计算一个数的平方根
     * 公式：√a
     * 
     * @param a 输入的数（必须 >= 0）
     * @return 平方根结果
     * 
     * 示例：sqrt(16) = 4.0
     */
    public double sqrt(double a) {
        result = Math.sqrt(a);
        return result;
    }

    /**
     * 对数方法 - 计算一个数的自然对数（以 e 为底）
     * 公式：ln(a) = loge(a)
     * 
     * @param a 输入的数（必须 > 0）
     * @return 对数结果
     * 
     * 示例：ln(e) ≈ 1.0
     */
    public double log(double a) {
        result = Math.log(a);
        return result;
    }

    /**
     * 自然对数方法 - 计算一个数的自然对数
     * 与 log 方法相同，都是计算以 e 为底的对数
     * 
     * @param a 输入的数（必须 > 0）
     * @return 自然对数结果
     * 
     * 示例：ln(e) ≈ 1.0
     */
    public double ln(double a) {
        result = Math.log(a);
        return result;
    }

    /**
     * 指数方法 - 计算 e 的指数次幂
     * 公式：e^a
     * 
     * @param a 指数
     * @return 指数函数结果
     * 
     * 示例：exp(1) ≈ 2.718
     */
    public double exp(double a) {
        result = Math.exp(a);
        return result;
    }

    /**
     * 正弦方法 - 计算一个角度的正弦值
     * 公式：sin(θ)
     * 
     * @param a 输入的角度（弧度制）
     * @return 正弦值（范围：-1 到 1）
     * 
     * 示例：sin(π/2) = 1.0
     */
    public double sin(double a) {
        result = Math.sin(a);
        return result;
    }

    /**
     * 余弦方法 - 计算一个角度的余弦值
     * 公式：cos(θ)
     * 
     * @param a 输入的角度（弧度制）
     * @return 余弦值（范围：-1 到 1）
     * 
     * 示例：cos(0) = 1.0
     */
    public double cos(double a) {
        result = Math.cos(a);
        return result;
    }

    /**
     * 正切方法 - 计算一个角度的正切值
     * 公式：tan(θ) = sin(θ) / cos(θ)
     * 
     * @param a 输入的角度（弧度制）
     * @return 正切值
     * 
     * 示例：tan(π/4) = 1.0
     */
    public double tan(double a) {
        result = Math.tan(a);
        return result;
    }
}
