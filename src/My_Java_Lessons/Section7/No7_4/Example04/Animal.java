package My_Java_Lessons.Section7.No7_4.Example04;

/**
 * 抽象类：动物
 * <p>
 * 【专业知识点】
 * 抽象类是对"根源"的抽象，表示"是什么"（is-a）的关系
 * Animal 是一个抽象类，它定义了动物的基本特征和行为
 * <p>
 * 使用场景：
 * 1. 当多个类有共同的本质特征和状态时，使用抽象类
 * 2. 需要包含非抽象方法（有具体实现的方法）时
 * 3. 需要定义构造方法来初始化成员变量时
 * 4. 需要包含非 public、非 static、非 final 的成员变量时
 */
public abstract class Animal {
    // 成员变量可以是各种类型（私有、保护、公有等）
    protected String name;        // 动物名称
    protected int age;            // 动物年龄
    protected String color;       // 动物颜色

    // 静态变量
    protected static int animalCount = 0;  // 动物总数

    /**
     * 构造方法
     * 【重点】抽象类可以有构造方法，用于子类调用初始化成员变量
     * 构造方法不能使用 abstract 修饰
     */
    public Animal(String name, int age, String color) {
        this.name = name;
        this.age = age;
        this.color = color;
        animalCount++;  // 每创建一个动物对象，总数加 1
        System.out.println("【构造方法】创建了一个动物：" + name);
    }

    /**
     * 抽象方法：没有方法体，由子类实现
     * 【重点】抽象类可以包含抽象方法
     */
    public abstract void makeSound();  // 发出声音（每种动物叫声不同）

    public abstract void move();       // 移动方式（每种动物移动方式不同）

    /**
     * 非抽象方法：有具体实现，子类可以直接使用或重写
     * 【重点】这是抽象类与接口的重要区别
     */
    public void sleep() {
        System.out.println(name + " 正在睡觉...");
    }

    public void eat(String food) {
        System.out.println(name + " 正在吃 " + food);
    }

    /**
     * 普通方法：获取动物信息
     */
    public void getInfo() {
        System.out.println("动物信息 - 名称：" + name + ", 年龄：" + age + ", 颜色：" + color);
    }

    /**
     * 【重点】静态方法
     * 抽象类可以有静态方法，接口在 Java 8 之前不可以
     */
    public static void showAnimalCount() {
        System.out.println("当前动物总数：" + animalCount);
    }

    /**
     * 【重点】静态代码块
     * 抽象类可以有静态代码块，接口不可以
     */
    static {
        System.out.println("【静态代码块】Animal 类已加载到内存");
    }
}
