package My_Java_Lessons.Section7.No7_3.Example04;

/**
 * instanceof 关键字示例 - 子类
 * 
 * 【继承关系】
 * Example04_Son extends Example04_Father
 * 
 * 【说明】
 * - 子类继承父类的所有非私有属性和方法
 * - 子类可以有自己的特有属性和方法
 * - 子类对象可以向上转型为父类类型
 * - 父类引用指向子类对象时，可以向下转型为子类类型（需 instanceof 检查）
 */
public class Example04_Son extends Example04_Father implements Example_Interface {
    // 子类特有的属性
    int s_a;        // 整型变量 a
    double s_b;     // 双精度浮点型变量 b
    String s_str;   // 字符串变量 str

    /**
     * 子类特有方法一
     */
    void functionOne_Son() {
        System.out.println("Son - functionOne");
    }

    /**
     * 子类特有方法二
     */
    void functionTwo_Son() {
        System.out.println("Son - functionTwo");
    }

    /**
     * 实现接口中的方法
     */
    @Override
    public void interfaceMethod() {
        System.out.println("Son implements interfaceMethod");
    }
}
