package My_Java_Lessons.Section7.No7_4.Example01;

/**
 * 抽象类的子类 - Son01
 * 
 * 【说明】
 * - 继承抽象类 SectionSeven_Father
 * - 必须实现父类的所有抽象方法（除非自己也是抽象类）
 * - 实现 method1() 方法
 */
public class SectionSeven_E1_Son01 extends SectionSevenE1_Father {
    /**
     * 实现父类的抽象方法 method1
     */
    @Override
    public void method1() {
        System.out.println("Son01 - 实现 method1：方式 1");
    }
}
