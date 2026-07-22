package My_Java_Lessons.Section7.No7_3.Example02;

/**
 * 鸟类 - Animal 的子类
 * 
 * 【方法重写（Override）】
 * - 子类重写父类的 speak() 方法，实现自己的叫声
 * - 方法签名必须与父类完全相同
 * - 访问修饰符不能比父类更严格
 */
public class Bird extends Animal {
    /**
     * 重写父类的 speak() 方法
     * 体现多态性：通过父类引用调用时，实际执行的是 Bird 类的方法
     */
    @Override
    void speak() {
        System.out.println("I am a Bird and I say Chirp!");
    }

    /**
     * 构造方法
     * 初始化 creature 属性为"Bird"
     */
    Bird() {
        this.creature = "Bird";
    }
}
