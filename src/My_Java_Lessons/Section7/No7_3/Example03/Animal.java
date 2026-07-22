package My_Java_Lessons.Section7.No7_3.Example03;

/**
 * 向下转型（Down casting）
 * 
 * 【教材原话】
 * 通过向上转型可以推理出向下转型是将较抽象的类转为较具体的类。这样的转型通常会出现问题。例如：不能说所有的四边形都是平行四边形，也不能说所有的鸟都是
 * 鸽子，因为这些说法不合乎逻辑。
 * 
 * 【向下转型的概念】
 * - 向下转型：将父类引用转换为子类类型，格式：子类类型 引用名 = (子类类型) 父类引用;
 * - 必须使用强制类型转换符
 * - 有风险，可能导致 ClassCastException
 * 
 * 【向下转型的条件】
 * - 只有当父类引用实际指向子类对象时，向下转型才安全
 * - 使用 instanceof 关键字进行类型检查
 * 
 * 【向下转型的目的】
 * - 访问子类特有的方法和属性
 * - 需要同时使用父类方法和子类方法时
 */
public class Animal {
    protected String creature;

    /**
     * 动物的叫声方法
     * 子类可以重写此方法
     */
    void speak() {
        System.out.println("The animal speaks");
    }

    /**
     * 动物的动作
     * 子类可以重写此方法
     */
    void move() {
        System.out.println("The animal moves");
    }
}
