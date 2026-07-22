package My_Java_Lessons.Section7.No7_4.Example02;

/**
 * 子接口 - 继承 ISectionSeven 接口
 * 
 * 【说明】
 * - 子接口会继承父接口的所有方法
 * - 可以添加新的方法
 * - 实现子接口的类必须实现所有方法（包括父接口和新增的）
 */
public interface ISectionSeven_son extends ISectionSeven {
    // 以下方法已从父接口继承，不需要重新声明
    // void method1();
    // void method2();
    // void method3();
    
    // 新增的方法
    void method4();  // 子接口新增方法 4
    void method5();  // 子接口新增方法 5
}
