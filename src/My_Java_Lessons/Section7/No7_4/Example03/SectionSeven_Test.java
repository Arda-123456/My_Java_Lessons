package My_Java_Lessons.Section7.No7_4.Example03;

/**
 * 测试类
 * 用于测试和演示多重继承（多实现）与单继承的区别
 */
public class SectionSeven_Test {
    public static void main(String[] args) {
        // 打印标题
        System.out.println("========================================");
        System.out.println("     Java 多重继承与单继承 演示示例");
        System.out.println("========================================\n");

        // ==================== 示例 1：单继承 ====================
        System.out.println("【示例 1】单继承方式（extends）");
        System.out.println("类：MultipleImplement extends MultipleInheritance");
        System.out.println("说明：一个类只能继承一个父类，但可以通过继承间接实现多个接口");
        System.out.println("----------------------------------------");

        MultipleImplement multipleImplement = new MultipleImplement();
        System.out.print("调用 FatherMethod_1(): ");
        multipleImplement.FatherMethod_1();
        System.out.print("调用 FatherMethod_2(): ");
        multipleImplement.FatherMethod_2();
        System.out.print("调用 MotherMethod_1(): ");
        multipleImplement.MotherMethod_1();
        System.out.print("调用 MotherMethod_2(): ");
        multipleImplement.MotherMethod_2();

        System.out.println("\n✅ 特点：子类重写了父类的方法，输出自定义内容\n");

        // ==================== 示例 2：多实现 ====================
        System.out.println("【示例 2】多实现方式（implements）");
        System.out.println("类：MultipleInheritance implements ISectionSeven_Father, ISectionSeven_Mother");
        System.out.println("说明：一个类可以直接实现多个接口，实现 Java 的'多重继承'效果");
        System.out.println("----------------------------------------");

        MultipleInheritance multipleInheritance = new MultipleInheritance();
        System.out.print("调用 FatherMethod_1(): ");
        multipleInheritance.FatherMethod_1();
        System.out.print("调用 FatherMethod_2(): ");
        multipleInheritance.FatherMethod_2();
        System.out.print("调用 MotherMethod_1(): ");
        multipleInheritance.MotherMethod_1();
        System.out.print("调用 MotherMethod_2(): ");
        multipleInheritance.MotherMethod_2();

        System.out.println("\n✅ 特点：直接实现接口中的所有方法\n");

        // ==================== 总结 ====================
        System.out.println("========================================");
        System.out.println("【知识点总结】");
        System.out.println("========================================");
        System.out.println("1. Java 不支持多重继承（一个类不能继承多个类）");
        System.out.println("2. Java 支持多实现（一个类可以实现多个接口）");
        System.out.println("3. 使用接口可以实现多重继承的效果");
        System.out.println("4. 单继承：使用 extends 关键字，只能继承一个父类");
        System.out.println("5. 多实现：使用 implements 关键字，可以实现多个接口");
        System.out.println("========================================");
    }
}
