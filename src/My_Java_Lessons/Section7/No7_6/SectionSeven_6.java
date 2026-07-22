package My_Java_Lessons.Section7.No7_6;

/**
 * 内部类
 *
 * 【教材原话】
 * 在 Java 中，内部类是指定义在另一个类之内的类。内部类可以访问外部类的成员，包括私有成员。内部类可以分为静态内部类和非静态内部类两大类。静态内部类与外
 * 部类的实例无关，而实例内部类与外部类的实例密切相关。
 *
 * 成员内部类
 * 除成员变量、方法和构造器、代码块可作为类的成员外，成员内部类也可作为类的成员。（静态内部类、实例内部类、局部内部类、接口、枚举）成员内部类的语法如
 * 下：
 * class OuterClass {   // 外部类
 *     class InnerClass {   // 内部类
 *     }
 * }
 *
 * 匿名内部类
 * 匿名内部类的特点是只需要使用一次，也就是说，匿名内部类不能被重复使用，即创建匿名内部类的实例后，这个匿名内部类立即消失。匿名类的所有实现代码都需要
 * 在大括号之间进行编写，最常用的创建匿名内部类的方式是创建某个接口对象或抽象类的对象，语法如下：
 * new 接口名() {
 *     // 实现代码
 * }
 * 或
 * new 父类名() {
 *     // 实现代码
 * }
 *
 * 使用匿名内部类时，需要注意以下几点：
 * 1. 匿名内部类不能有访问修饰符（public、private、protected、default），因为匿名内部类是隐式的，编译器会自动生成一个类，这个类不能有访问修饰
 * 符。
 * 2. 匿名内部类不能有构造方法（constructor），因为匿名内部类是隐式的，编译器会自动生成一个类，这个类不能有构造方法。
 * 3. 匿名内部类不能有静态成员（静态变量、静态方法、静态代码块），因为匿名内部类是实例级别的，与具体实例绑定。
 *    【补充说明】Java 8 开始，可以有 static final 常量
 * 4. 匿名内部类不能有实例初始化块（instance initializer block），因为匿名内部类是隐式的，编译器会自动生成一个类，这个类不能有实例初始化块。
 * 5. 匿名内部类不能有抽象方法（abstract method），因为匿名内部类必须立即实现所有抽象方法，否则无法创建实例。
 *
 * 【内部类的分类】
 * 1. 成员内部类（Member Inner Class）
 *    - 静态内部类（Static Inner Class）：使用 static 修饰
 *    - 非静态内部类（Non-static Inner Class）：不使用 static 修饰
 * 2. 局部内部类（Local Inner Class）：定义在方法中
 * 3. 匿名内部类（Anonymous Inner Class）：没有名字的内部类
 *
 * 【内部类的优点】
 * 1. 可以访问外部类的私有成员
 * 2. 实现事件驱动编程（如 Swing、Android 开发）
 * 3. 代码组织更清晰，将相关类组织在一起
 * 4. 提供回调机制的实现方式
 *
 * 【示例代码】
 * 见下方演示类
 */
public class SectionSeven_6 {
    
    // ========== 外部类的成员变量 ==========
    private String outerField = "外部类字段";
    
    // ========== 成员内部类示例 ==========
    
    /**
     * 非静态成员内部类
     * 可以访问外部类的所有成员（包括私有）
     */
    class MemberInnerClass {
        void accessOuter() {
            // ✅ 可以访问外部类的私有字段
            System.out.println("访问外部类：" + outerField);
        }
    }
    
    /**
     * 静态成员内部类
     * 只能访问外部类的静态成员
     */
    static class StaticInnerClass {
        void display() {
            System.out.println("静态内部类");
            // ❌ 不能直接访问外部类的实例字段
            // System.out.println(outerField);
        }
    }
    
    /**
     * 演示方法：创建内部类实例
     */
    public void demonstrateInnerClasses() {
        // 创建非静态内部类实例（需要外部类实例）
        MemberInnerClass memberInner = new MemberInnerClass();
        memberInner.accessOuter();
        
        // 创建静态内部类实例（不需要外部类实例）
        StaticInnerClass staticInner = new StaticInnerClass();
        staticInner.display();
        
        // 创建局部内部类（在方法内定义）
        class LocalInnerClass {
            void display() {
                System.out.println("局部内部类");
            }
        }
        LocalInnerClass localInner = new LocalInnerClass();
        localInner.display();
        
        // 创建匿名内部类（实现接口）
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                System.out.println("匿名内部类：实现 Runnable 接口");
            }
        };
        runnable.run();
        
        // 创建匿名内部类（继承抽象类）
        Thread thread = new Thread() {
            @Override
            public void run() {
                System.out.println("匿名内部类：继承 ThreadEchoServer 类");
            }
        };
        thread.run();
    }
    
    /**
     * main 方法：运行测试
     */
    public static void main(String[] args) {
        System.out.println("===== 内部类演示 =====\n");
        
        SectionSeven_6 outer = new SectionSeven_6();
        outer.demonstrateInnerClasses();
        
        System.out.println("\n===== 内部类总结 =====");
        System.out.println("1. 成员内部类：");
        System.out.println("   - 非静态：需要外部类实例，可访问所有成员");
        System.out.println("   - 静态：不需要外部类实例，只能访问静态成员");
        System.out.println("2. 局部内部类：");
        System.out.println("   - 定义在方法中，作用域限于方法");
        System.out.println("3. 匿名内部类：");
        System.out.println("   - 没有类名，一次性使用");
        System.out.println("   - 常用于实现接口或继承抽象类");
        System.out.println("   - 不能有访问修饰符、构造方法、静态成员等");
        System.out.println("4. 内部类的优点：");
        System.out.println("   - 访问外部类私有成员");
        System.out.println("   - 代码组织清晰");
        System.out.println("   - 实现回调和事件处理");
    }
}
