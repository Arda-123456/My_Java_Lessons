package My_Java_Lessons.Section9.No9_5;

/**
 * 常量定义方式对比：接口常量 vs 枚举常量
 * 
 * 本示例演示了 Java 中两种常量定义方式的区别和用法：
 * 1. 接口定义常量（传统方式）
 * 2. 枚举定义常量（推荐方式）
 */

// ==============================================================================
// 方式一：使用接口定义常量（传统方式，不推荐）
// ==============================================================================
// 接口中的字段默认就是 public static final，可以省略修饰符
interface Constants_I {
    int Constants_A = 1;
    int Constants_B = 12;
}

public class ConstantsTest {

    // ==============================================================================
    // 方式二：使用枚举定义常量（推荐方式）
    // ==============================================================================
    enum Constants_E {
        Constants_A, Constants_B
    }

    /**
     * 使用接口常量（int 类型）作为 switch 条件
     * 
     * 参数 c 是 int 类型，接收接口中定义的 int 常量。
     * switch 语句可以对 int 类型进行分支判断。
     * 
     * ⚠️ 缺点：无法限制传入的值必须在常量范围内，任何 int 值都能通过编译。
     */
    public static void doit_1(int c) {  //定义一个方法，参数值为int型
        switch (c) {
            case Constants_I.Constants_A:
                System.out.println("Constants.A");
                break;
            case Constants_I.Constants_B:
                System.out.println("Constants.B");
                break;
            default:
                System.out.println("Unknown value: " + c);
                break;
        }
    }

    /**
     * 使用枚举常量作为 switch 条件
     * 
     * 参数 c 是 Constants_E 枚举类型，只能接收该枚举中定义的常量。
     * switch 语句可以直接对枚举类型进行分支判断。
     * 
     * ✅ 优点：编译器会强制检查类型，传入非枚举值会报编译错误。
     */
    public static void doit_2(Constants_E c) {  // 定义一个方法，参数值为 Constants_E 枚举型
        switch (c) {
            // 枚举 switch 的 case 标签不需要加枚举类名前缀
            case Constants_A:
                System.out.println("Constants.A: " + Constants_E.Constants_A);
                break;
            case Constants_B:
                System.out.println("Constants.B: " + Constants_E.Constants_B);
                break;
        }
    }

    public static void main(String[] args) {
        // ========================================================================
        // 示例1：接口常量演示
        // ========================================================================
        System.out.println("===== 接口常量演示 =====");
        System.out.println("接口常量 Constants_I.Constants_A = " + Constants_I.Constants_A);
        System.out.println("接口常量 Constants_I.Constants_B = " + Constants_I.Constants_B);
        
        // ========================================================================
        // 示例2：枚举常量演示
        // ========================================================================
        System.out.println("\n===== 枚举常量演示 =====");
        System.out.println("枚举常量 Constants_E.Constants_A = " + Constants_E.Constants_A);
        System.out.println("枚举常量 Constants_E.Constants_B = " + Constants_E.Constants_B);
        
        // 枚举的常用方法
        System.out.println("\n===== 枚举常用方法 =====");
        System.out.println("Constants_A.name() = " + Constants_E.Constants_A.name());
        System.out.println("Constants_A.ordinal() = " + Constants_E.Constants_A.ordinal());
        System.out.println("Constants_B.name() = " + Constants_E.Constants_B.name());
        System.out.println("Constants_B.ordinal() = " + Constants_E.Constants_B.ordinal());
        
        // 遍历所有枚举常量
        System.out.println("\n===== 遍历所有枚举常量 =====");
        for (Constants_E c : Constants_E.values()) {
            System.out.println(c.name() + " (ordinal: " + c.ordinal() + ")");
        }
        
        // 根据名称获取枚举常量
        System.out.println("\n===== valueOf 演示 =====");
        Constants_E fromName = Constants_E.valueOf("Constants_A");
        System.out.println("valueOf(\"Constants_A\") = " + fromName);
        
        // ========================================================================
        // 示例3：doit_1 方法演示（接口常量）
        // ========================================================================
        System.out.println("\n===== doit_1 方法（接口常量） =====");
        ConstantsTest.doit_1(Constants_I.Constants_A);
        ConstantsTest.doit_1(Constants_I.Constants_B);
        ConstantsTest.doit_1(999); // 传入不在常量范围内的值，会进入 default 分支
        
        // ========================================================================
        // 示例4：doit_2 方法演示（枚举常量）
        // ========================================================================
        System.out.println("\n===== doit_2 方法（枚举常量） =====");
        ConstantsTest.doit_2(Constants_E.Constants_A);
        ConstantsTest.doit_2(Constants_E.Constants_B);
        
        // ConstantsTest.doit_2(999); // 编译错误！无法将 int 转换为枚举类型
        
        // ========================================================================
        // 示例5：接口常量 vs 枚举常量对比
        // ========================================================================
        System.out.println("\n===== 接口常量 vs 枚举常量对比 =====");
        System.out.println("接口常量缺点：");
        System.out.println("  1. 无法限制传入值的范围，任何 int 都能传入");
        System.out.println("  2. 没有类型安全，编译时无法检查合法性");
        System.out.println("  3. 常量之间没有关联，容易被误用");
        System.out.println("\n枚举常量优点：");
        System.out.println("  1. 类型安全，编译时强制检查");
        System.out.println("  2. 自带 name()、ordinal()、values() 等方法");
        System.out.println("  3. 可以定义字段、方法，功能更强大");
        System.out.println("  4. switch 语句可以直接使用，无需加前缀");
    }
}
