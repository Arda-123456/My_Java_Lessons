package My_Java_Lessons.Section7.No7_4.Example04;

/**
 * 接口：可飞行的
 * <p>
 * 【专业知识点】
 * 一个类可以实现多个接口，这是实现"多重继承"效果的方式
 * 这个接口定义了飞行的行为规范
 */
public interface Flyable {
    // 静态常量
    int MAX_ALTITUDE = 1000;  // 最大飞行高度（米）
    String FLYING_METHOD = "振翅飞行";  // 飞行方式

    // 抽象方法
    void fly();  // 飞行行为

    /**
     * 默认方法
     */
    default void land() {
        System.out.println("正在降落...");
    }

    /**
     * 静态方法
     */
    static void showFlyingMethod() {
        System.out.println("飞行方式：" + FLYING_METHOD);
    }
}
