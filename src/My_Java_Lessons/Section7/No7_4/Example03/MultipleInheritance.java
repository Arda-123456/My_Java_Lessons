package My_Java_Lessons.Section7.No7_4.Example03;

/**
 * 多重继承
 * Java 不支持多重继承，即一个类不能继承多个类。但使用接口可以实现多重继承的效果。因为一个类可以同时实现多个接口，这样可以将所有需要实现的接口放在
 * implements 关键字后面，并使用英文逗号","分隔。但这可能会在一个类中产生庞大的代码量，因为实现一个接口时需要实现接口中的所有抽象方法。
 * Java 支持多实现，即一个类可以实现多个接口。
 * <p>
 * 本类演示：一个类同时实现两个接口（ISectionSeven_Father 和 ISectionSeven_Mother）
 * 这是 Java 实现"多重继承"效果的标准方式
 */
public class MultipleInheritance implements ISectionSeven_Father, ISectionSeven_Mother {
    // 实现 ISectionSeven_Father 接口中的 FatherMethod_1 方法
    @Override
    public void FatherMethod_1() {
        System.out.println("FatherMethod_ReWrite");
    }

    // 实现 ISectionSeven_Father 接口中的 FatherMethod_2 方法
    @Override
    public void FatherMethod_2() {
        System.out.println("FatherMethod_ReWrite_2");
    }

    // 实现 ISectionSeven_Mother 接口中的 MotherMethod_1 方法
    @Override
    public void MotherMethod_1() {
        System.out.println("MotherMethod_ReWrite_1");
    }

    // 实现 ISectionSeven_Mother 接口中的 MotherMethod_2 方法
    @Override
    public void MotherMethod_2() {
        System.out.println("MotherMethod_ReWrite_2");
    }
}
