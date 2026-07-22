package My_Java_Lessons.Section7.No7_3.Example03;

/**
 * 猫类 - Animal 的子类
 * 
 * 【特有方法】
 * - catchMouse(): 猫特有的行为，需要通过向下转型才能访问
 */
public class Cat extends Animal {
    /**
     * 重写父类的 speak() 方法
     */
    @Override
    void speak() {
        System.out.println("I am a cat and I say meow");
    }

    /**
     * 猫的特有方法：抓老鼠
     * 只有通过向下转型为 Cat 类型后才能调用此方法
     */
    void catchMouse() {
        System.out.println("I can catch mouse");
    }
}
