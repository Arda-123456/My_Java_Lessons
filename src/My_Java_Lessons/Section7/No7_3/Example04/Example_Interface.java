package My_Java_Lessons.Section7.No7_3.Example04;

/**
 * instanceof 关键字示例 - 接口
 * 
 * 【接口的概念】
 * - 接口是一种特殊的抽象类型
 * - 定义了一组行为规范（方法声明）
 * - 类可以实现接口，承诺提供接口中定义的方法
 * 
 * 【接口与抽象类的区别】
 * - 接口：定义"能做什么"（能力），支持多实现
 * - 抽象类：定义"是什么"（本质），只支持单继承
 * 
 * 【instanceof 与接口的关系】
 * - 如果类实现了接口，那么该类的对象 instanceof 接口 → true
 * - 一个类可以实现多个接口，instanceof 对每个接口都有效
 * - 接口类型的引用可以指向任何实现该接口的对象（多态性）
 * 
 * 【示例用法】
 * Example04_Son implements Example_Interface
 * Example04_Son son = new Example04_Son();
 * son instanceof Example_Interface  // true
 */
public interface Example_Interface {
    /**
     * 接口方法
     * 实现该接口的类必须提供此方法的实现
     */
    void interfaceMethod();
}
