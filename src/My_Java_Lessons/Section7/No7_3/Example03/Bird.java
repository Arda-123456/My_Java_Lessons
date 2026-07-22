package My_Java_Lessons.Section7.No7_3.Example03;

/**
 * 鸟类 - Animal 的子类
 * 
 * 【特有方法】
 * - fly(): 鸟特有的行为，需要通过向下转型才能访问
 */
public class Bird extends Animal {
    /**
     * 重写父类的 speak() 方法
     */
    @Override
    void speak() {
        System.out.println("I am a bird and I say chirp");
    }

    /**
     * 鸟的特有方法：飞翔
     * 只有通过向下转型为 Bird 类型后才能调用此方法
     */
    void fly() {
        System.out.println("I can fly");
    }
}
