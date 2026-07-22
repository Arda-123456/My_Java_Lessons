package My_Java_Lessons.Section7.No7_2;

/**
 * 方法的重写
 * 
 * 1. 重写的实现
 * 继承并不只是扩展父类的功能，还可以重写父类的方法。重写（还可以称之为覆盖）就是在子类中将父类的成员方法名保留，
 * 重新编写父类成员方法的实现内容，更改成员方法的存储权限，或是修改成员方法的返回值类型（重写父类成员方法的返回值类型
 * 是基于 JavaSE5.0 版本以上的编译器提供的新功能）。
 * 在继承中还有一种特殊的重写方式，子类与父类的成员方法返回值、方法名称、参数类型及个数完全相同，唯一不同的是方法实现内容，
 * 这种特殊的重写方式被称之为重构。
 * 
 * 2. 重写的方法
 * 重写的方法必须与父类的方法有相同的返回值类型、方法名称、参数类型及个数。
 * 
 * 3. super 关键字
 * 如果子类重写了父类的方法，就再也无法调用父类的方法了吗？如果想要在子类的方法中实现/调用父类的方法怎么办？
 * 为了解决这种需求，Java 提供了一个关键字：super。
 * super 关键字代表父类对象，使用方法与 this 关键字相同，只是 super 关键字代表的是父类对象，
 * 而 this 关键字代表的是当前类对象。
 * 
 * super 的使用方法如下：
 * - super.property / super.属性名;
 * - super.method / super.方法名 ();
 * 
 * @author 教学示例
 * @version 1.0
 */
public class Example02 extends SectionSeven_father {
    
    // 继承自父类的属性：result (int 类型)
    // 继承自父类的方法：add()、minus()、multiply()、division()
    
    // 注意：子类可以直接使用父类的 result 属性，无需重新定义

    // ========================================
    // 第一部分：方法重写示例
    // ========================================

    /**
     * 重写加法方法 - 实现累加功能
     * 父类方法：计算 x + y
     * 本方法重写：计算从 x 到 y 的累加和
     * 
     * @param x 起始值
     * @param y 结束值
     */
    @Override
    void add(int x, int y) {
        result = 0;
        if (x < y) {
            for (int i = x; i <= y; i++) {
                result += i;
            }
        } else {
            for (int i = y; i <= x; i++) {
                result += i;
            }
        }
        System.out.println(result);
    }

    /**
     * 重写减法方法 - 实现累减功能
     * 父类方法：计算 x - y
     * 本方法重写：从 x 开始依次累减到 y
     * 
     * @param x 被减数，起始值
     * @param y 减数，结束值
     */
    @Override
    void minus(int x, int y) {
        result = x;
        if (x < y) {
            for (int i = x + 1; i <= y; i++) {
                result -= i;
            }
        } else {
            for (int i = x - 1; i >= y; i--) {
                result -= i;
            }
        }
        System.out.println(result);
    }

    /**
     * 重写乘法方法 - 实现累乘功能
     * 父类方法：计算 x * y
     * 本方法重写：计算从 x 到 y 的累乘积
     * 
     * @param x 起始值
     * @param y 结束值
     */
    @Override
    void multiply(int x, int y) {
        result = 1;
        if (x < y) {
            for (int i = x; i <= y; i++) {
                result *= i;
            }
        } else {
            for (int i = x; i >= y; i--) {
                result *= i;
            }
        }
        System.out.println(result);
    }

    /**
     * 重写除法方法 - 实现因式分解和整除判断
     * 父类方法：计算 x / y
     * 本方法重写：计算商和余数，判断是否能整除
     * 
     * @param x 被除数
     * @param y 除数
     */
    @Override
    void division(int x, int y) {
        if (y == 0) {
            System.out.println("除数不能为 0！");
            return;
        }
        result = x / y;
        int remainder = x % y;
        System.out.println("商：" + result + ", 余数：" + remainder);
        if (remainder == 0) {
            System.out.println(x + " 能被 " + y + " 整除");
        } else {
            System.out.println(x + " 不能被 " + y + " 整除");
        }
    }


    // ========================================
    // 第二部分：独立 super 方法演示
    // 通过单独定义的方法演示 super 关键字的基本用法
    // ========================================

    /**
     * 调用父类的 result 属性
     * 演示：super.属性名
     * 
     * @return 父类的 result 值
     */
    int f_print() {
        System.out.println(super.result);
        return super.result;
    }

    /**
     * 调用父类的 add 方法
     * 演示：super.方法名 ()
     * 
     * @param x 参数 1
     * @param y 参数 2
     * @return 计算结果
     */
    int f_add(int x, int y) {
        super.add(x, y);
        return result;
    }

    /**
     * 调用父类的 minus 方法
     * 
     * @param x 参数 1
     * @param y 参数 2
     * @return 计算结果
     */
    int f_minus(int x, int y) {
        super.minus(x, y);
        return result;
    }

    /**
     * 调用父类的 multiply 方法
     * 
     * @param x 参数 1
     * @param y 参数 2
     * @return 计算结果
     */
    int f_multiply(int x, int y) {
        super.multiply(x, y);
        return result;
    }

    /**
     * 调用父类的 division 方法
     * 
     * @param x 参数 1
     * @param y 参数 2
     * @return 计算结果
     */
    int f_division(int x, int y) {
        super.division(x, y);
        return result;
    }

    // ========================================
    // 第三部分：嵌入式 super 用法演示
    // 在重写方法中直接调用父类方法，然后扩展功能
    // ========================================

    /**
     * 嵌入式 super 演示 - 加法
     * 先调用父类方法计算，然后添加额外说明
     * 
     * @param x 第一个整数
     * @param y 第二个整数
     */
    void addEmbedded(int x, int y) {
        // 先调用父类的简单加法
        super.add(x, y);
        // 然后扩展功能
        System.out.println("（父类普通加法结果：" + result + "）");
        System.out.println("如果需要累加功能，请使用 add 方法");
    }

    /**
     * 嵌入式 super 演示 - 乘法
     * 调用父类方法后显示详细计算过程
     * 
     * @param x 第一个整数
     * @param y 第二个整数
     */
    void multiplyEmbedded(int x, int y) {
        // 调用父类方法
        super.multiply(x, y);
        // 扩展显示
        System.out.println("计算过程：" + x + " × " + y + " = " + result);
    }

    /**
     * 嵌入式 super 演示 - 减法
     * 调用父类方法后添加说明
     * 
     * @param x 第一个整数
     * @param y 第二个整数
     */
    void minusEmbedded(int x, int y) {
        super.minus(x, y);
        System.out.println("（普通减法已完成）");
    }

    /**
     * 嵌入式 super 演示 - 除法
     * 演示带预处理（零检查）的 super 调用
     * 
     * @param x 被除数
     * @param y 除数
     */
    void divisionEmbedded(int x, int y) {
        if (y == 0) {
            System.out.println("错误：除数不能为 0");
            return;
        }
        super.division(x, y);
        System.out.println("（父类除法已执行，除数检查通过）");
    }
}