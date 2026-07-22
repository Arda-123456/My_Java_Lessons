package My_Java_Lessons.Section7.No7_3.Example03;

/**
 * 向下转型（Downcasting）测试类
 * 
 * 【测试目标】
 *   1. 演示向下转型的基本用法
 *   2. 展示 instanceof 关键字的作用
 *   3. 演示向下转型失败的情况
 *   4. 展示数组中的向下转型应用
 * 
 * 【向下转型的语法】
 *   子类类型 引用名 = (子类类型) 父类引用;
 *   例如：Dog dog = (Dog) animal;
 * 
 * 【重要提示】
 *   • 向下转型必须使用强制类型转换符（()）
 *   • 向下转型前应该使用 instanceof 检查类型是否兼容
 *   • 错误的向下转型会抛出 ClassCastException 异常
 * 
 * 【易混淆点 1：向上转型 vs 向下转型】
 *   向上转型：子类对象赋值给父类引用（自动，安全）
 *     例：Animal animal = new Dog();
 *   
 *   向下转型：父类引用转换为子类类型（强制，有风险）
 *     例：Dog dog = (Dog) animal;
 * 
 * 【易混淆点 2：直接创建对象 vs 向下转型】
 *   //直接创建对象（不是向下转型）：
 *     Dog dog = new Dog();
 *   
 *   //真正的向下转型：
 *     Animal a = new Dog();
 *     Dog d = (Dog) a;
 * 
 * 【易混淆点 3：编译时类型 vs 运行时类型】
 *   //向上转型示例：
 *     Animal animal1 = new Cat();
 *     - 编译时类型：Animal（看声明）
 *     - 运行时类型：Cat（看实际对象）
 *   
 *   //向下转型示例：
 *     Cat cat1 = (Cat) animal1;
 *     - 编译时类型：Cat
 *     - 运行时类型：Cat
 */
public class AnimalActionTest {
    public static void main(String[] args) {
        System.out.println("===== 向下转型示例 =====\n");

        // 场景 1：先向上转型，再向下转型（安全）
        System.out.println("--- 场景 1：安全的向下转型 ---");
        System.out.println("说明：先向上转型，再向下转型，这是最安全的向下转型方式\n");
        
        // 步骤 1：向上转型（自动，无需强制转换）
        Animal animal1 = new Cat();  // 向上转型：用 Animal 类型的引用指向 Cat 对象
        System.out.println("【步骤 1】向上转型（自动完成）：");
        System.out.println("  代码：Animal animal1 = new Cat();");
        System.out.println("  编译时类型：Animal，运行时类型：Cat");
        System.out.println("  调用方法：");
        animal1.speak();             // 虽然引用类型是 Animal，但实际调用 Cat 类的 speak() 方法
        
        // 步骤 2：向下转型（强制，需要类型转换符）
        System.out.println("\n【步骤 2】向下转型（强制转换）：");
        System.out.println("  代码：Cat cat1 = (Cat) animal1;");
        Cat cat1 = (Cat) animal1;    // 向下转型：将 Animal 类型的引用强制转换为 Cat 类型
        System.out.println("  编译时类型：Cat，运行时类型：Cat");
        System.out.println("  调用子类特有方法：");
        cat1.catchMouse();           // 访问子类特有方法（只能通过向下转型后的引用来调用）

        System.out.println();

        // 场景 2：使用 instanceof 运算符进行安全检查
        System.out.println("===== 使用 instanceof 运算符进行安全检查 =====");
        System.out.println("说明：instanceof 用于判断对象是否是某个类的实例，向下转型前应该使用 instanceof 检查\n");
        
        // 测试 1：Animal 对象不是 Dog 类型
        Animal animal2 = new Animal();  // animal2 实际指向 Animal 对象，不是 Dog 对象
        System.out.println("【测试 1】判断 Animal 对象是否是 Dog 类型：");
        System.out.println("  代码：Animal animal2 = new Animal();");
        System.out.println("  animal2 instanceof Dog 的结果：false");
        if (animal2 instanceof Dog) {
            Dog dog2 = (Dog) animal2;
            dog2.speak();
            System.out.println("animal2 可以转换为 Dog");
        } else {
            System.out.println("  ✓ animal2 不是 Dog 类型，不能转换（避免了 ClassCastException）");
        }

        // 测试 2：Animal 对象不是 Cat 类型
        System.out.println("\n【测试 2】判断 Animal 对象是否是 Cat 类型：");
        System.out.println("  animal2 instanceof Cat 的结果：false");
        if (animal2 instanceof Cat) {
            Cat cat2 = (Cat) animal2;
            cat2.catchMouse();
            System.out.println("animal2 可以转换为 Cat");
        } else {
            System.out.println("  ✓ animal2 不是 Cat 类型，不能转换（避免了 ClassCastException）");
        }

        System.out.println();

        // 场景 3：错误的向下转型（会抛出异常）
        System.out.println("===== 错误的向下转型（演示 ClassCastException） =====");
        System.out.println("说明：将 Bird 对象强制转换为 Dog 类型，这是不允许的\n");
        try {
            Animal animal3 = new Bird();  // animal3 实际指向 Bird 对象
            System.out.println("【错误操作】尝试将 Bird 对象转换为 Dog 类型：");
            System.out.println("  代码：Animal animal3 = new Bird();");
            System.out.println("  代码：Dog dog3 = (Dog) animal3;");
            System.out.println("  问题：animal3 实际是 Bird 对象，不是 Dog 对象");
            Dog dog3 = (Dog) animal3;     // ClassCastException! Bird 不能转换为 Dog
            dog3.speak();
        } catch (ClassCastException e) {
            System.out.println("\n  ✗ 发生类型转换异常！");
            System.out.println("  异常类型：ClassCastException");
            System.out.println("  错误信息：" + e.getMessage());
            System.out.println("  原因：Bird 和 Dog 是不同的类，不能互相转换");
        }

        System.out.println();

        // 场景 4：数组中的向下转型（实际应用）
        System.out.println("===== 数组中的向下转型（实际应用） =====");
        System.out.println("说明：在实际开发中，经常需要处理包含不同类型对象的数组\n");
        
        Animal[] animals = {new Animal(), new Cat(), new Dog(), new Bird()};
        System.out.println("创建 Animal 数组：Animal[] animals = {new Animal(), new Cat(), new Dog(), new Bird()};");
        System.out.println("数组类型：Animal[]（父类类型）");
        System.out.println("实际对象：Animal, Cat, Dog, Bird（父类和子类对象混合）");
        
        // 遍历数组，对每个对象进行向下转型
        System.out.println("\n遍历数组并处理：");
        for (int i = 0; i < animals.length; i++) {
            System.out.println("\n【处理第 " + (i + 1) + " 个动物】");
            System.out.println("  调用父类方法：animals[" + i + "].speak()");
            animals[i].speak();  // 调用父类定义的方法（多态性）
            
            // 根据实际类型进行向下转型，访问特有方法
            if (animals[i] instanceof Dog) {
                System.out.println("  类型检查：animals[" + i + "] instanceof Dog → true");
                System.out.println("  向下转型：Dog dog4 = (Dog) animals[" + i + "];");
                Dog dog4 = (Dog) animals[i];
                System.out.println("  调用子类特有方法：dog4.harvest()");
                dog4.harvest();  // 访问子类特有方法
            } else if (animals[i] instanceof Cat) {
                System.out.println("  类型检查：animals[" + i + "] instanceof Cat → true");
                System.out.println("  向下转型：Cat cat4 = (Cat) animals[" + i + "];");
                Cat cat4 = (Cat) animals[i];
                System.out.println("  调用子类特有方法：cat4.catchMouse()");
                cat4.catchMouse();  // 访问子类特有方法
            } else if (animals[i] instanceof Bird) {
                System.out.println("  类型检查：animals[" + i + "] instanceof Bird → true");
                System.out.println("  向下转型：Bird bird4 = (Bird) animals[" + i + "];");
                Bird bird4 = (Bird) animals[i];
                System.out.println("  调用子类特有方法：bird4.fly()");
                bird4.fly();  // 访问子类特有方法
            } else {
                System.out.println("  类型检查：基础 Animal 类型，无需转型");
            }
        }
        
        // 补充：创建基础 Animal 对象，演示父类方法
        System.out.println("\n===== 补充：创建基础 Animal 对象 =====");
        System.out.println("说明：不是所有 Animal 对象都需要向下转型，基础 Animal 对象只能调用父类方法\n");
        Animal animal = new Animal();
        System.out.println("创建对象：Animal animal = new Animal();");
        System.out.println("调用父类方法：");
        System.out.println("  animal.speak():");
        animal.speak();
        System.out.println("  animal.move():");
        animal.move();
        System.out.println("注意：animal 不能调用子类特有方法（如 catchMouse、harvest、fly 等）");

        System.out.println("\n【===== 总结 =====】");
        System.out.println("1. 向下转型是强制的，需要使用 (子类类型) 转换符");
        System.out.println("2. 向下转型前应该使用 instanceof 检查类型（避免 ClassCastException）");
        System.out.println("3. 只有父类引用实际指向子类对象时，向下转型才安全");
        System.out.println("4. 向下转型的目的是访问子类特有的方法和属性");
        System.out.println("5. 错误的向下转型会抛出 ClassCastException");
        System.out.println("\n【关键区别】");
        System.out.println("• 向上转型：自动完成，安全，不能访问子类特有方法");
        System.out.println("• 向下转型：强制完成，有风险，可以访问子类特有方法");
        System.out.println("\n【最佳实践】");
        System.out.println("• 先向上转型，再向下转型（最安全）");
        System.out.println("• 向下转型前务必使用 instanceof 检查");
        System.out.println("• 理解编译时类型和运行时类型的区别");
    }
}
