package My_Java_Lessons.Section7.No7_4.Example04;

/**
 * 狗类：继承自动物抽象类
 * <p>
 * 【专业知识点】
 * 1. 子类只能继承一个抽象类（单继承）
 * 2. 子类必须实现父类的所有抽象方法，除非子类也是抽象类
 * 3. 子类可以重写父类的非抽象方法
 */
public class Dog extends Animal {
    private String breed;  // 狗的品种

    /**
     * 构造方法
     * 【重点】第一行必须调用父类构造方法（super）
     */
    public Dog(String name, int age, String color, String breed) {
        super(name, age, color);  // 调用父类构造方法
        this.breed = breed;
        System.out.println("【构造方法】创建了一只狗：" + name + "，品种：" + breed);
    }

    /**
     * 【必须】实现父类的抽象方法
     * 每种狗的叫声不同，所以必须由子类自己实现
     */
    @Override
    public void makeSound() {
        System.out.println(name + " 汪汪汪！");
    }

    /**
     * 【必须】实现父类的抽象方法
     */
    @Override
    public void move() {
        System.out.println(name + " 用四条腿奔跑");
    }

    /**
     * 【可选】重写父类的非抽象方法
     * 狗有特殊的睡觉行为
     */
    @Override
    public void sleep() {
        System.out.println(name + " 蜷缩在狗窝里睡觉...");
    }

    /**
     * 狗的特有方法
     */
    public void guardHouse() {
        System.out.println(name + " 正在看家护院");
    }

    public String getBreed() {
        return breed;
    }
}
