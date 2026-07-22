package My_Java_Lessons.Section7.No7_4.Example02;

/**
 * 接口测试类 - 演示既继承父类又实现接口
 * 
 * 【测试目标】
 * 1. 演示只实现接口的类（Implement01）
 * 2. 演示实现子接口的类（Implement02）
 * 3. 演示既继承父类又实现接口的类（Extends_And_Implement，核心示例）
 * 
 * 【核心知识点】
 * - Java 支持单继承（一个父类）
 * - Java 支持多实现（多个接口）
 * - 可以同时继承父类和实现接口
 * - 继承的方法和实现的方法可以共存
 * - 可以访问继承的父类属性
 */
public class SectionSeven_Test {
    public static void main(String[] args) {
        System.out.println("===== 既继承父类又实现接口示例 =====\n");
        
        // 示例 1：只实现基础接口
        System.out.println("--- 示例 1：只实现基础接口（ISectionSeven） ---");
        System.out.println("说明：只实现接口，不继承父类");
        System.out.println("类定义：class SectionSeven_Implement01 implements ISectionSeven");
        
        SectionSeven_Implement01 implement01 = new SectionSeven_Implement01();
        System.out.println("调用实现的接口方法：");
        System.out.println("  implement01.method1():");
        implement01.method1();
        System.out.println("  implement01.method2():");
        implement01.method2();
        System.out.println("  implement01.method3():");
        implement01.method3();
        System.out.println();

        // 示例 2：实现子接口
        System.out.println("--- 示例 2：实现子接口（ISectionSeven_son） ---");
        System.out.println("说明：实现子接口，必须实现父接口和新增的所有方法（共 5 个）");
        System.out.println("类定义：class SectionSeven_Implement02 implements ISectionSeven_son");
        
        SectionSeven_Implement02 implement02 = new SectionSeven_Implement02();
        System.out.println("调用实现的接口方法：");
        System.out.println("  【继承自父接口】");
        System.out.println("    implement02.method1():");
        implement02.method1();
        System.out.println("    implement02.method2():");
        implement02.method2();
        System.out.println("    implement02.method3():");
        implement02.method3();
        
        System.out.println("  【子接口新增】");
        System.out.println("    implement02.method4():");
        implement02.method4();
        System.out.println("    implement02.method5():");
        implement02.method5();
        System.out.println();

        // 示例 3：既继承父类又实现接口（核心示例）
        System.out.println("--- 示例 3：既继承父类又实现接口（核心示例） ---");
        System.out.println("说明：同时继承父类和实现接口，并且有自己的特有属性");
        System.out.println("类定义：class SectionSevenE2_Extends_And_Implement extends SectionSevenE2_Father implements ISectionSeven");
        System.out.println();
        
        SectionSevenE2_Extends_And_Implement implement03 = new SectionSevenE2_Extends_And_Implement();
        
        System.out.println("【调用实现的接口方法】：");
        System.out.println("  implement03.method1():");
        implement03.method1();
        System.out.println("  implement03.method2():");
        implement03.method2();
        System.out.println("  implement03.method3():");
        implement03.method3();
        
        System.out.println("\n【调用继承并重写的父类方法】：");
        System.out.println("  implement03.MethodExtends1():");
        implement03.MethodExtends1();
        System.out.println("  implement03.MethodExtends2():");
        implement03.MethodExtends2();
        
        System.out.println("\n【调用子类自己的特有方法】：");
        System.out.println("  implement03.myOwnMethod1():");
        implement03.myOwnMethod1();
        
        System.out.println("\n【访问继承的父类属性】：");
        System.out.println("  implement03.fatherX = " + implement03.fatherX);
        System.out.println("  implement03.fatherY = " + implement03.fatherY);
        System.out.println("  implement03.fatherName = \"" + implement03.fatherName + "\"");
        
        System.out.println("\n【访问子类的特有属性】：");
        System.out.println("  implement03.sonX = " + implement03.sonX);
        System.out.println("  implement03.sonY = " + implement03.sonY);
        System.out.println("  implement03.sonName = \"" + implement03.sonName + "\"");

        System.out.println("\n【使用专门的方法访问父类属性】：");
        implement03.printFatherAttributes();

        System.out.println("\n【使用专门的方法访问子类属性】：");
        implement03.printSonAttributes();

        System.out.println("\n【使用专门的方法访问所有属性】：");
        implement03.printAllAttributes();
        
        System.out.println("\n【属性来源分析】");
        System.out.println("  父类属性（fatherX=10, fatherY=20, fatherName=\"Father\"）：");
        System.out.println("    - 来源：extends SectionSevenE2_Father（继承）");
        System.out.println("    - 特点：直接访问，无需实现");
        System.out.println("  子类属性（sonX=100, sonY=200, sonName=\"Son\"）：");
        System.out.println("    - 来源：SectionSevenE2_Extends_And_Implement 自己定义");
        System.out.println("    - 特点：子类独有，父类和接口都不能访问");
        System.out.println("  接口方法（method1-3）：");
        System.out.println("    - 来源：implements ISectionSeven（实现）");
        System.out.println("    - 特点：必须提供实现，否则编译错误");
        
        System.out.println("\n===== 总结 =====");
        System.out.println("1. Java 支持单继承（一个父类）");
        System.out.println("2. Java 支持多实现（多个接口）");
        System.out.println("3. 可以同时继承父类和实现接口");
        System.out.println("4. 继承的方法和实现的方法可以共存");
        System.out.println("5. 可以访问继承的父类属性（fatherX, fatherY, fatherName）");
        System.out.println("6. 可以重写父类方法，也可以添加自己的特有方法");
        System.out.println("7. 子类可以有自己的特有属性（sonX, sonY, sonName）");
        System.out.println("8. 属性来源：父类继承 + 子类自己定义");
        System.out.println("9. 方法来源：接口实现 + 父类继承/重写 + 子类特有");
    }
}
