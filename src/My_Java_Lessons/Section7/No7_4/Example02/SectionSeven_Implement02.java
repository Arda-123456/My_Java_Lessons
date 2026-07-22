package My_Java_Lessons.Section7.No7_4.Example02;

/**
 * 实现类 02 - 实现子接口
 * 
 * 【说明】
 * - 实现 ISectionSeven_son 子接口
 * - 必须实现所有方法（父接口的 3 个 + 新增的 2 个 = 5 个）
 * - 不继承任何父类
 */
public class SectionSeven_Implement02 implements ISectionSeven_son {
    /**
     * 实现接口的 method1 方法（继承自父接口）
     */
    @Override
    public void method1() {
        System.out.println("SectionSeven_Implement02 - method1");
    }

    /**
     * 实现接口的 method2 方法（继承自父接口）
     */
    @Override
    public void method2() {
        System.out.println("SectionSeven_Implement02 - method2");
    }

    /**
     * 实现接口的 method3 方法（继承自父接口）
     */
    @Override
    public void method3() {
        System.out.println("SectionSeven_Implement02 - method3");
    }

    /**
     * 实现接口的 method4 方法（子接口新增）
     */
    @Override
    public void method4() {
        System.out.println("SectionSeven_Implement02 - method4（子接口新增）");
    }

    /**
     * 实现接口的 method5 方法（子接口新增）
     */
    @Override
    public void method5() {
        System.out.println("SectionSeven_Implement02 - method5（子接口新增）");
    }
}
