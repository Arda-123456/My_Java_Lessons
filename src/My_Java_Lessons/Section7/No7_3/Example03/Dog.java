package My_Java_Lessons.Section7.No7_3.Example03;

/**
 * 狗类 - Animal 的子类
 * 
 * 【特有方法】
 * - harvest(): 狗特有的行为，需要通过向下转型才能访问
 */
public class Dog extends Animal {
    /**
     * 重写父类的 speak() 方法
     */
    @Override
    void speak() {
        System.out.println("I am a dog and I say woof");
    }

    /**
     * 狗的特有方法：捕猎
     * 只有通过向下转型为 Dog 类型后才能调用此方法
     */
    void harvest() {
        System.out.println("I can harvest");
    }
}
