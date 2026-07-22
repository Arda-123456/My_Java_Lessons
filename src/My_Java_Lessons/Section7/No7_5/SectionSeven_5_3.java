package My_Java_Lessons.Section7.No7_5;

/**
 * final 关键字
 * 
 * 【教材原话】
 * final 的含义是"最后的，最终的"，换言之，被 final 修饰的类、方法、变量都不能被继承、重写、修改。
 * 
 * 1. final 类
 * 被 final 修饰的类不能被继承。语法如下：
 * final class 类名 {
 * }
 * 
 * 2. final 方法
 * 被 final 修饰的方法不能被重写。语法如下：
 * class 类名 {
 *     final void 方法名 () {
 *     }
 * }
 * 
 * 3. final 变量
 * 被 final 修饰的变量不能被修改。语法如下：
 * final 数据类型 变量名 = 值;
 * 
 * 【补充知识点】
 * 
 * 1. final 类的特点
 *    - 不能被继承（没有子类）
 *    - 类中的所有方法默认都是 final 的
 *    - 使用场景：安全性要求高的类，如 String、Math
 * 
 * 2. final 方法的特点
 *    - 不能被子类重写
 *    - 可以被继承和使用
 *    - 使用场景：不希望被修改的核心方法
 * 
 * 3. final 变量的特点
 *    - 基本类型：值不能改变（常量）
 *    - 引用类型：引用不能改变，但对象内容可以改变
 *    - 必须在声明时或构造方法中初始化
 *    - 使用场景：常量、配置参数
 * 
 * 4. final 与 static 结合
 *    - static final：静态常量
 *    - 属于类，不属于实例
 *    - 命名规范：全部大写，下划线分隔
 * 
 * 5. 空白 final（Blank Final）
 *    - 声明时不初始化
 *    - 必须在构造方法中初始化
 *    - 可以实现"每个对象有自己的常量"
 * 
 * 6. final 参数
 *    - 方法参数使用 final 修饰
 *    - 参数在方法体内不能被修改
 * 
 * 【示例代码】
 * 见下方演示类
 */
public final class SectionSeven_5_3 {  // final 类：不能被继承
    
    // ========== final 变量示例 ==========
    
    /**
     * final 基本类型变量
     * 值不能改变
     */
    final int a = 10;  // final 变量
    
    /**
     * final 引用类型变量
     * 引用不能改变，但对象内容可以改变
     */
    final String s = "this is a final string";  // final 变量
    
    /**
     * static final：静态常量
     * 属于类，所有实例共享
     */
    static final double PI = 3.14159;
    static final String APP_NAME = "MyApplication";
    
    /**
     * 空白 final：声明时不初始化
     * 必须在构造方法中初始化
     */
    final int blankFinal;
    
    /**
     * 构造方法：初始化空白 final
     * @param value 初始值
     */
    public SectionSeven_5_3(int value) {
        this.blankFinal = value;  // 在构造方法中初始化 final 变量
        System.out.println("构造方法：初始化 blankFinal = " + blankFinal);
    }
    
    // ========== final 方法示例 ==========
    
    /**
     * final 方法
     * 不能被子类重写，但可以被继承和使用
     */
    final void display() {  // final 方法
        System.out.println("this is a final int: " + a + ", " + s);
    }
    
    /**
     * final 方法示例 2
     * 使用场景：核心算法、安全相关方法
     */
    final void coreAlgorithm() {
        System.out.println("核心算法：不能被重写");
    }
    
    // ========== 普通方法示例 ==========
    
    /**
     * 普通方法：可以修改 final 变量的引用吗？
     * 答案：不能修改 final 变量的值，但可以修改对象的内容
     */
    public void testFinalVariable() {
        // a = 20;  // ❌ 编译错误：final 变量不能修改
        // s = "new string";  // ❌ 编译错误：final 变量不能修改
        
        // 但是 String 的内容本身就不能修改（String 是不可变类）
        System.out.println("final 变量 a = " + a);
        System.out.println("final 变量 s = " + s);
        System.out.println("final 变量 PI = " + PI);
        System.out.println("final 变量 APP_NAME = " + APP_NAME);
    }
    
    /**
     * final 参数示例
     * 参数在方法体内不能被修改
     */
    public void finalParameterMethod(final int x) {
        // x = 100;  // ❌ 编译错误：final 参数不能修改
        System.out.println("final 参数 x = " + x);
    }
    
    /**
     * 演示 final 数组
     * final 数组的引用不能改变，但数组内容可以改变
     */
    public void testFinalArray() {
        final int[] numbers = {1, 2, 3};
        
        // numbers = new int[]{4, 5, 6};  // ❌ 编译错误：final 数组引用不能改变
        
        // ✅ 可以修改数组元素
        numbers[0] = 100;
        numbers[1] = 200;
        numbers[2] = 300;
        
        System.out.println("final 数组内容：");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
    
    /**
     * main 方法：运行测试
     */
    public static void main(String[] args) {
        System.out.println("===== final 关键字演示 =====\n");
        
        // 创建对象（调用构造方法）
        SectionSeven_5_3 obj = new SectionSeven_5_3(99);
        
        // 测试 final 变量
        System.out.println("\n【测试 final 变量】");
        obj.testFinalVariable();
        
        // 调用 final 方法
        System.out.println("\n【调用 final 方法】");
        obj.display();
        obj.coreAlgorithm();
        
        // 测试 final 参数
        System.out.println("\n【测试 final 参数】");
        obj.finalParameterMethod(50);
        
        // 测试 final 数组
        System.out.println("\n【测试 final 数组】");
        obj.testFinalArray();
        
        System.out.println("\n===== final 关键字总结 =====");
        System.out.println("1. final 类：");
        System.out.println("   - 不能被继承");
        System.out.println("   - 示例：String、Math");
        System.out.println("2. final 方法：");
        System.out.println("   - 不能被重写");
        System.out.println("   - 可以被子类继承和使用");
        System.out.println("3. final 变量：");
        System.out.println("   - 基本类型：值不能改变（常量）");
        System.out.println("   - 引用类型：引用不能改变，对象内容可以改变");
        System.out.println("   - 必须在声明时或构造方法中初始化");
        System.out.println("4. static final：");
        System.out.println("   - 静态常量，属于类");
        System.out.println("   - 命名：全部大写，下划线分隔");
        System.out.println("5. 空白 final：");
        System.out.println("   - 声明时不初始化");
        System.out.println("   - 必须在构造方法中初始化");
        System.out.println("   - 每个对象可以有自己的值");
        System.out.println("6. final 参数：");
        System.out.println("   - 方法体内不能修改");
        System.out.println("7. final 数组：");
        System.out.println("   - 数组引用不能改变");
        System.out.println("   - 数组元素可以改变");
        
        System.out.println("\n【使用建议】");
        System.out.println("✅ 常量使用 final 修饰");
        System.out.println("✅ 不希望被重写的方法使用 final");
        System.out.println("✅ 安全性要求高的类使用 final");
        System.out.println("❌ 不要滥用 final，影响代码灵活性");
    }
}

/**
 * 测试类：验证 final 类不能被继承
 * 
 * 【错误示例】
 * 下面的代码会编译错误，因为 SectionSeven_5_3 是 final 类
 */
/*
class SubClass extends SectionSeven_5_3 {  // ❌ 编译错误：不能继承 final 类
    // 无法重写 final 方法
    // void display() { }  // ❌ 编译错误：不能重写 final 方法
}
*/
