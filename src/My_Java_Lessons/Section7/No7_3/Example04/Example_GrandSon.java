package My_Java_Lessons.Section7.No7_3.Example04;

/**
 * instanceof 关键字示例 - 孙子类
 * 
 * 【继承关系】
 * Example04_Father (祖父类)
 *     ↑
 *     |
 * Example04_Son (父类)
 *     ↑
 *     |
 * Example_GrandSon (孙子类)
 * 
 * 【多层继承的特点】
 * - 孙子类继承父类的所有非私有属性和方法
 * - 孙子类间接继承祖父类的所有非私有属性和方法
 * - 孙子类对象可以向上转型为父类或祖父类类型
 * - instanceof 会检查所有祖先类（继承的传递性）
 * 
 * 【instanceof 在多层继承中的应用】
 * - 孙子类对象 instanceof 孙子类 → true（本身）
 * - 孙子类对象 instanceof 父类 → true（直接父类）
 * - 孙子类对象 instanceof 祖父类 → true（祖父类）
 */
public class Example_GrandSon extends Example04_Son {
    // 孙子类特有的属性
    int gs_a;        // 整型变量 a
    double gs_b;     // 双精度浮点型变量 b

    /**
     * 孙子类特有方法
     */
    void functionOne_GrandSon() {
        System.out.println("GrandSon - functionOne");
    }
}
