package My_Java_Lessons.Section7.No7_4.Example04;

/**
 * 鸭子类：继承自动物抽象类，同时实现多个接口
 * <p>
 * 【专业知识点】
 * 1. 一个类只能继承一个抽象类（单继承）
 * 2. 一个类可以实现多个接口（多实现）
 * 3. 这展示了 Java 的灵活性：通过继承获得本质特征，通过接口获得额外能力
 * <p>
 * 关系说明：
 * - extends Animal: 鸭子"是什么"（是一种动物）
 * - implements Swimmable, Flyable: 鸭子"能做什么"（能游泳、能飞行）
 */
public class Duck extends Animal implements Swimmable, Flyable {
    private String wingColor;  // 翅膀颜色

    public Duck(String name, int age, String color, String wingColor) {
        super(name, age, color);
        this.wingColor = wingColor;
        System.out.println("【构造方法】创建了一只鸭子：" + name + "，翅膀颜色：" + wingColor);
    }

    // ========== 实现 Animal 抽象类的方法 ==========
    @Override
    public void makeSound() {
        System.out.println(name + " 嘎嘎嘎！");
    }

    @Override
    public void move() {
        System.out.println(name + " 摇摆着走路");
    }

    // ========== 实现 Swimmable 接口的方法 ==========
    @Override
    public void swim() {
        System.out.println(name + " 在水中用蹼游泳，游泳方式：" + SWIMMING_STYLE);
        // 调用接口的默认方法
        breatheInWater();
    }

    // ========== 实现 Flyable 接口的方法 ==========
    @Override
    public void fly() {
        System.out.println(name + " 振翅高飞，飞行高度可达 " + MAX_ALTITUDE + " 米");
    }

    // ========== 重写接口默认方法（可选）==========
    @Override
    public void land() {
        System.out.println(name + " 优雅地降落在水面上");
    }

    /**
     * 鸭子的特有方法
     */
    public void showWingColor() {
        System.out.println(name + " 的翅膀颜色是：" + wingColor);
    }
}
