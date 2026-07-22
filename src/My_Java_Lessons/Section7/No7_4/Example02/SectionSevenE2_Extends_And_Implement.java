package My_Java_Lessons.Section7.No7_4.Example02;

/**
 * 实现类 03 - 既继承父类又实现接口（核心示例）
 * 
 * 【类名说明】
 * SectionSevenE2_Extends_And_Implement
 * - Extends: 表示继承（extends SectionSevenE2_Father）
 * - And: 和
 * - Implement: 表示实现（implements ISectionSeven）
 * - 类名直观展示了"既继承又实现"的特性
 * 
 * 【演示目标】
 * 展示 Java 类可以同时继承父类和实现接口的特性
 * 
 * 【继承关系】
 * - extends SectionSevenE2_Father  - 继承父类的属性和方法
 * - implements ISectionSeven        - 实现接口的方法
 * 
 * 【核心知识点】
 * 1. Java 支持单继承（一个父类）
 * 2. Java 支持多实现（多个接口）
 * 3. 可以同时继承父类和实现接口
 * 4. 继承的方法和实现的方法可以共存
 * 5. 可以访问继承的父类属性
 * 6. 子类可以有自己的特有属性
 */
public class SectionSevenE2_Extends_And_Implement extends SectionSevenE2_Father implements ISectionSeven {
    // 子类特有的属性（既不是继承的，也不是接口的）
    public int sonX = 100;        // 子类特有属性 sonX
    public int sonY = 200;        // 子类特有属性 sonY
    public String sonName = "Son"; // 子类特有属性 sonName

    /**
     * 实现接口的 method1 方法
     * 注意：这是实现接口的方法，不是重写父类方法
     */
    @Override
    public void method1() {
        System.out.println("SectionSevenE2_Extends_And_Implement - 实现接口的 method1");
    }

    /**
     * 实现接口的 method2 方法
     * 注意：这是实现接口的方法，不是重写父类方法
     */
    @Override
    public void method2() {
        System.out.println("SectionSevenE2_Extends_And_Implement - 实现接口的 method2");
    }

    /**
     * 实现接口的 method3 方法
     */
    @Override
    public void method3() {
        System.out.println("SectionSevenE2_Extends_And_Implement - 实现接口的 method3");
    }

    /**
     * 重写父类的 MethodExtends1 方法
     * 使用 @Override 注解明确表示这是重写父类方法
     */
    @Override
    public void MethodExtends1() {
        System.out.println("SectionSevenE2_Extends_And_Implement - 重写父类的 MethodExtends1");
        // 可以调用父类的方法
        super.MethodExtends1();
    }

    /**
     * 重写父类的 MethodExtends2 方法
     * 使用 @Override 注解明确表示这是重写父类方法
     */
    @Override
    public void MethodExtends2() {
        System.out.println("SectionSevenE2_Extends_And_Implement - 重写父类的 MethodExtends2");
        // 可以调用父类的方法
        super.MethodExtends2();
    }

    /**
     * 子类自己的特有方法
     * 既不是实现接口，也不是重写父类，是子类独有的方法
     */
    public void myOwnMethod1() {
        System.out.println("SectionSevenE2_Extends_And_Implement - 自己的特有方法 myOwnMethod1");
    }

    /**
     * 访问子类特有属性的方法
     * 展示子类可以有自己的属性
     */
    public void printSonAttributes() {
        System.out.println("【子类特有属性】");
        System.out.println("  sonX = " + sonX);
        System.out.println("  sonY = " + sonY);
        System.out.println("  sonName = \"" + sonName + "\"");
    }

    /**
     * 访问所有属性（继承的 + 自己的）
     * 完整展示既继承父类又实现接口的特性
     */
    public void printAllAttributes() {
        System.out.println("【继承的父类属性】");
        System.out.println("  fatherX = " + fatherX);
        System.out.println("  fatherY = " + fatherY);
        System.out.println("  fatherName = \"" + fatherName + "\"");
        
        System.out.println("\n【子类特有属性】");
        System.out.println("  sonX = " + sonX);
        System.out.println("  sonY = " + sonY);
        System.out.println("  sonName = \"" + sonName + "\"");
        
        System.out.println("\n【说明】");
        System.out.println("  - 父类属性（fatherX, fatherY, fatherName）是从 SectionSevenE2_Father 继承的");
        System.out.println("  - 子类属性（sonX, sonY, sonName）是 SectionSevenE2_Extends_And_Implement 自己的");
        System.out.println("  - 接口 ISectionSeven 不能有属性（接口中只能有常量）");
    }
}
