package My_Java_Lessons.Section7.No7_4.Example03;

/**
 * 多重实现
 * Java 不支持多重继承，即一个类不能继承多个类。
 * Java 支持多实现，即一个类可以实现多个接口。
 * <p>
 * 本类演示：Java 的单继承特性
 * - 一个类只能继承一个父类（extends MultipleInheritance）
 * - 通过继承父类，间接获得了父类实现的两个接口的所有方法
 * - 子类可以选择重写父类的方法，也可以直接使用父类的实现
 * <p>
 * 对比 MultipleInheritance 类：
 * - MultipleInheritance: 直接实现两个接口（多实现）
 * - MultipleImplement: 只继承一个父类（单继承）
 */
public class MultipleImplement extends MultipleInheritance {
    // 重写父类的 FatherMethod_1 方法，展示继承后的方法重写
    @Override
    public void FatherMethod_1() {
        System.out.println("FatherMethod_1");
    }

    // 重写父类的 FatherMethod_2 方法
    @Override
    public void FatherMethod_2() {
        System.out.println("FatherMethod_2");
    }

    // 重写父类的 MotherMethod_1 方法
    @Override
    public void MotherMethod_1() {
        System.out.println("MotherMethod_1");
    }

    // 重写父类的 MotherMethod_2 方法
    @Override
    public void MotherMethod_2() {
        System.out.println("MotherMethod_2");
    }
}
