package My_Java_Lessons.Section7.No7_4.Example01;

/**
 * 抽象类测试类
 * 
 * 【测试目标】
 * 1. 演示抽象类不能直接实例化
 * 2. 演示子类实现抽象方法
 * 3. 演示匿名内部类实现抽象类
 * 4. 演示抽象子类的匿名实现
 * 
 * 【抽象类的核心知识点】
 * - 抽象类不能创建对象：new SectionSeven_Father() ❌
 * - 抽象类引用可以指向子类对象：Father f = new Son() ✅
 * - 抽象方法必须由子类实现
 * - 可以使用匿名内部类快速实现抽象类
 */
public class SectionSeven_Text {
    public static void main(String[] args) {
        System.out.println("===== 抽象类示例演示 =====\n");
        
        // 示例 1：使用匿名内部类实现抽象类
        System.out.println("--- 示例 1：匿名内部类实现抽象类 ---");
        System.out.println("说明：抽象类不能直接实例化，但可以通过匿名内部类快速实现");
        System.out.println("代码：SectionSeven_Father father = new SectionSeven_Father() { ... };");
        
        SectionSevenE1_Father father = new SectionSevenE1_Father() {    //
            @Override
            public void method1() {
                System.out.println("匿名内部类 - 实现 method1");
            }
        };
        
        System.out.println("调用方法：");
        System.out.println("  father.method1():");
        father.method1();
        System.out.println("  father.method2():");
        father.method2();
        System.out.println();

        // 示例 2：普通子类实现抽象方法
        System.out.println("--- 示例 2：普通子类实现抽象方法 ---");
        System.out.println("说明：Son01 和 Son02 都实现了 method1，但实现方式不同（多态性）");
        
        SectionSeven_E1_Son01 son01 = new SectionSeven_E1_Son01();
        System.out.println("创建 Son01 对象：");
        System.out.println("  son01.method1():");
        son01.method1();
        
        SectionSeven_E1_Son02 son02 = new SectionSeven_E1_Son02();
        System.out.println("\n创建 Son02 对象：");
        System.out.println("  son02.method1():");
        son02.method1();
        System.out.println();

        // 示例 3：抽象子类的匿名实现
        System.out.println("--- 示例 3：抽象子类的匿名实现 ---");
        System.out.println("说明：Son03 是抽象类，可以不实现父类的抽象方法，但使用时必须实现所有抽象方法");
        System.out.println("代码：SectionSeven_Son03 son03 = new SectionSeven_Son03() { ... };");
        
        SectionSeven_E1_Son03 son03 = new SectionSeven_E1_Son03() {
            @Override
            public void method1() {
                System.out.println("Son03 匿名类 - 实现 method1");
            }

            @Override
            public void method3() {
                System.out.println("Son03 匿名类 - 实现 method3");
            }
        };
        
        System.out.println("调用方法：");
        System.out.println("  son03.method1():");
        son03.method1();
        System.out.println("  son03.method3():");
        son03.method3();
        System.out.println();

        // 总结
        System.out.println("===== 总结 =====");
        System.out.println("1. 抽象类不能直接实例化（不能创建对象）");
        System.out.println("2. 抽象类可以有抽象方法和具体方法");
        System.out.println("3. 子类必须实现所有抽象方法（除非子类也是抽象类）");
        System.out.println("4. 抽象类的引用可以指向任何子类的对象（多态性）");
        System.out.println("5. 可以使用匿名内部类快速实现抽象类");
        System.out.println("6. 抽象子类可以不实现父类的抽象方法，也可以添加新的抽象方法");
    }
}
