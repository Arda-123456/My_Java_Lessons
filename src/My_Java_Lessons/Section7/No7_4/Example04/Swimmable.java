package My_Java_Lessons.Section7.No7_4.Example04;

/**
 * 接口：可游泳的
 * <p>
 * 【专业知识点】
 * 接口是对"行为"的抽象，表示"能做什么"（can-do）的关系
 * 接口定义了一种能力或行为规范，不关心实现该接口的类是什么
 * <p>
 * 使用场景：
 * 1. 当需要为不相关的类提供共同的行为时
 * 2. 当一个类需要多种行为能力时（可以实现多个接口）
 * 3. 需要定义常量供多个类使用时
 * 4. 需要实现回调机制时
 */
public interface Swimmable {
    // 【重点】接口中的成员变量只能是 public static final（静态常量）
    // 即使不写修饰符，也默认是 public static final
    String SWIMMING_STYLE = "自由泳";  // 游泳方式
    double MAX_DEPTH = 10.0;           // 最大游泳深度（米）

    /**
     * 【重点】接口中的方法默认是 public abstract（公共抽象方法）
     * 即使不写修饰符，也默认是 public abstract
     */
    void swim();  // 游泳行为

    /**
     * 默认方法（Java 8+ 特性）
     * 【补充】Java 8 开始，接口可以有默认方法
     */
    default void breatheInWater() {
        System.out.println("在水中呼吸...");
    }

    /**
     * 静态方法（Java 8+ 特性）
     * 【补充】Java 8 开始，接口可以有静态方法
     */
    static void showSwimmingStyle() {
        System.out.println("游泳方式：" + SWIMMING_STYLE);
    }
}
