package My_Java_Lessons.Section7.No7_3.Example04;

/**
 * instanceof 关键字示例 - 父类
 * 
 * 【教材原话】
 * 当在程序中执行向下转型操作时，如果父类对象不是子类对象的实例，就会发生 ClassCastException 异常，所以在执行向下转型之前需要使用 instanceof 关键字
 * 判断父类对象是否为子类的实例。instanceof 关键字还可以判断某个类是否实现了某个接口。
 * <p>
 * instanceof 关键字的语法如下：
 * MyObject instanceof ExampleClass
 * MyObject：要判断的对象
 * ExampleClass：要判断的类
 * <p>
 * 【说明】
 * - 返回 true：对象是指定类或其子类的实例
 * - 返回 false：对象不是指定类或其子类的实例，或者对象为 null
 */
public class Example04_Father {
    // 父类的属性
    int f_a;        // 整型变量 a
    double f_b;     // 双精度浮点型变量 b
    String f_str;   // 字符串变量 str

    /**
     * 父类方法一
     */
    void functionOne_Father() {
        System.out.println("Father - functionOne");
    }

    /**
     * 父类方法二
     */
    void functionTwo_Father() {
        System.out.println("Father - functionTwo");
    }
}
