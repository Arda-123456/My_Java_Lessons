package My_Java_Lessons.Section7.No7_4.Example02;

/**
 * 实现类 01 - 只实现基础接口
 * 
 * 【说明】
 * - 实现 ISectionSeven 接口
 * - 必须实现接口中的所有方法（3 个）
 * - 不继承任何父类
 */
public class SectionSeven_Implement01 implements ISectionSeven {
    int a = 0;
    int b = 0;
    String c = "son";

    /**
     * 实现接口的 method1 方法
     */
    @Override
    public void method1() {
        System.out.println("SectionSeven_Implement01 - method1");
    }

    /**
     * 实现接口的 method2 方法
     */
    @Override
    public void method2() {
        System.out.println("SectionSeven_Implement01 - method2");
    }

    /**
     * 实现接口的 method3 方法
     */
    @Override
    public void method3() {
        System.out.println("SectionSeven_Implement01 - method3");
    }
}
