package My_Java_Lessons.Section7.No7_4.Example01;

/**
 * 抽象类的抽象子类 - Son03
 * 
 * 【说明】
 * - 继承抽象类 SectionSeven_Father
 * - 自己也是抽象类，可以选择不实现父类的抽象方法
 * - 可以添加新的抽象方法
 * 
 * 【抽象类的继承特点】
 * - 抽象子类可以不实现父类的抽象方法
 * - 抽象子类可以定义新的抽象方法
 * - 最终的普通子类必须实现所有抽象方法
 */
public abstract class SectionSeven_E1_Son03 extends SectionSevenE1_Father {
    /**
     * 新增的抽象方法 method3
     * 该方法必须由 Son03 的非抽象子类实现
     */
    public abstract void method3();
}
