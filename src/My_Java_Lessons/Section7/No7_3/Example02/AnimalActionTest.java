package My_Java_Lessons.Section7.No7_3.Example02;

/**
 * 向上转型测试类
 * 
 * 【测试目标】
 * 1. 演示向上转型的基本用法：父类引用指向子类对象
 * 2. 展示多态性：通过父类引用调用被子类重写的方法
 * 3. 通过数组形式展示向上转型在实际开发中的应用
 * 
 * 【向上转型的语法】
 * 父类类型 引用名 = new 子类类名();
 * 例如：Animal dog = new Dog();
 * 
 * 【多态的体现】
 * - 同一个 speak() 方法，不同的动物对象调用时执行不同的实现
 * - 编译时看父类类型，运行时看实际对象类型
 */
public class AnimalActionTest {
    public static void main(String[] args) {
        System.out.println("===== 向上转型示例 =====");
        
        // 向上转型：将子类对象赋值给父类引用
        // 编译时类型是 Animal，运行时类型分别是 Dog、Cat、Bird
        Animal dog = new Dog();
        Animal cat = new Cat();
        Animal bird = new Bird();

        System.out.println("\n----- 通过父类引用调用方法 -----");
        System.out.println("注意：虽然引用类型是 Animal，但实际调用的是子类重写的方法");
        dog.speak();   // 实际调用 Dog 类的 speak() 方法
        cat.speak();   // 实际调用 Cat 类的 speak() 方法
        bird.speak();  // 实际调用 Bird 类的 speak() 方法

        System.out.println("\n===== 数组的形式展示向上转型（多态） =====");
        System.out.println("数组类型为 Animal[]，可以存储 Animal 及其所有子类的对象");
        
        // 创建动物数组，包含父类和子类对象
        Animal[] animals = {new Animal(), new Dog(), new Cat(), new Bird()};
        
        // 遍历数组，调用每个对象的 speak() 方法
        // 体现了"一种定义，多种实现"的多态特性
        for (Animal a : animals) {
            a.speak();  // 实际调用各自子类的方法（动态绑定）
        }
        
        System.out.println("\n【总结】");
        System.out.println("1. 向上转型是自动的，不需要强制转换");
        System.out.println("2. 向上转型后可以调用父类定义的方法");
        System.out.println("3. 如果子类重写了方法，实际执行的是子类的方法");
        System.out.println("4. 向上转型不能访问子类特有的方法和属性");
    }
}
