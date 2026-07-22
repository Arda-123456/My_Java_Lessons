package My_Java_Lessons.Section7.No7_4.Example04;

/**
 * 区分抽象类与接口
 * <p>
 * 抽象类和接口都包含可以由子类继承实现的成员，但抽象类是对根源的抽象，而接口是对行为（动作）的抽象，抽象类和接口的区别主要有以下几点：
 * 1. 子类只能继承一个抽象类，但可以实现任意多个接口。
 * 2. 接口中的方法都是抽象方法，抽象类可以包含抽象方法和非抽象方法。
 * 3. 抽象类中的成员变量可以是各种类型，而接口中的成员变量只能是静态常量。（默认是 public static final）
 * 4. 抽象类中可以有静态方法和静态代码块等，而接口中不可以。
 * 5. 接口没有构造方法，而抽象类可以有构造方法。
 * 综上所述，抽象类和接口在 Java 中都有其独特的用途和优势，选择使用哪种方式取决于具体的需求和设计考虑。
 * <p>
 * 【开发者视角】
 * 本示例通过动物体系完整展示抽象类与接口的区别和使用场景
 * <p>
 * 核心概念：
 * - 抽象类 (Animal)：对"根源"的抽象，解决"是什么"（is-a）的问题
 * - 接口 (Swimmable, Flyable)：对"行为"的抽象，解决"能做什么"（can-do）的问题
 * <p>
 * 示例说明：
 * - Dog: 只继承抽象类（单继承）
 * - Duck: 继承抽象类 + 实现两个接口（单继承 + 多实现）
 * - Fish: 继承抽象类 + 实现一个接口（按需实现）
 */
public class SectionSeven_Test {
    public static void main(String[] args) {
        // 打印标题
        System.out.println("========================================");
        System.out.println("   抽象类与接口的区别 - 专业示例演示");
        System.out.println("========================================\n");

        // ==================== 示例 1：抽象类的使用 ====================
        System.out.println("【示例 1】抽象类 Animal 的使用");
        System.out.println("说明：Dog 继承 Animal，获得动物的基本特征和行为");
        System.out.println("----------------------------------------");

        Dog dog = new Dog("旺财", 3, "黄色", "金毛");
        dog.getInfo();           // 使用父类的非抽象方法
        dog.makeSound();         // 实现父类的抽象方法
        dog.move();              // 实现父类的抽象方法
        dog.sleep();             // 重写父类的非抽象方法
        dog.guardHouse();        // 使用自己的特有方法
        dog.eat("骨头");          // 使用父类的非抽象方法

        System.out.println();

        // ==================== 示例 2：抽象类 + 多接口 ====================
        System.out.println("【示例 2】抽象类 + 多接口（Duck）");
        System.out.println("说明：Duck 继承 Animal，同时实现 Swimmable 和 Flyable 接口");
        System.out.println("体现了：单继承 + 多实现的组合使用");
        System.out.println("----------------------------------------");

        Duck duck = new Duck("大白", 2, "白色", "灰色");
        duck.getInfo();          // 来自动物类
        duck.makeSound();        // 来自动物类
        duck.move();             // 来自动物类
        duck.swim();             // 来自 Swimmable 接口
        duck.fly();              // 来自 Flyable 接口
        duck.land();             // 重写接口的默认方法
        duck.showWingColor();    // 自己的特有方法

        System.out.println();

        // ==================== 示例 3：抽象类 + 单接口 ====================
        System.out.println("【示例 3】抽象类 + 单接口（Fish）");
        System.out.println("说明：Fish 继承 Animal，实现 Swimmable 接口");
        System.out.println("体现了：不是所有动物都会飞，接口按需实现");
        System.out.println("----------------------------------------");

        Fish fish = new Fish("小金", 1, "金色", "淡水鱼");
        fish.getInfo();          // 来自动物类
        fish.makeSound();        // 来自动物类
        fish.move();             // 来自动物类
        fish.swim();             // 来自 Swimmable 接口
        fish.showFishType();     // 自己的特有方法

        System.out.println();

        // ==================== 示例 4：静态方法演示 ====================
        System.out.println("【示例 4】静态方法和静态常量");
        System.out.println("----------------------------------------");

        Animal.showAnimalCount();           // 抽象类的静态方法
        Swimmable.showSwimmingStyle();      // 接口的静态方法
        Flyable.showFlyingMethod();         // 接口的静态方法

        System.out.println("接口常量 - 最大飞行高度：" + Flyable.MAX_ALTITUDE + "米");
        System.out.println("接口常量 - 游泳方式：" + Swimmable.SWIMMING_STYLE);

        System.out.println();

        // ==================== 示例 5：多态演示 ====================
        System.out.println("【示例 5】多态的使用（专业开发常用）");
        System.out.println("说明：使用父类或接口类型引用子类对象");
        System.out.println("----------------------------------------");

        // 抽象类多态：父类引用指向子类对象
        Animal animal1 = new Dog("小黑", 2, "黑色", "拉布拉多");
        Animal animal2 = new Duck("大白", 1, "白色", "白色");
        Animal animal3 = new Fish("小红", 1, "红色", "海水鱼");

        System.out.println("\n使用抽象类类型调用方法：");
        animal1.makeSound();  // 实际调用 Dog 的 makeSound
        animal2.makeSound();  // 实际调用 Duck 的 makeSound
        animal3.makeSound();  // 实际调用 Fish 的 makeSound

        // 接口多态：接口引用指向实现类对象
        System.out.println("\n使用接口类型调用方法：");
        Swimmable swimmer1 = new Duck("游泳健将 1 号", 2, "花色", "彩色");
        Swimmable swimmer2 = new Fish("游泳健将 2 号", 1, "银色", "淡水鱼");

        swimmer1.swim();  // 实际调用 Duck 的 swim
        swimmer2.swim();  // 实际调用 Fish 的 swim

        // Flyable 接口多态
        System.out.println();
        Flyable flyer = new Duck("飞行健将", 3, "白色", "灰色");
        flyer.fly();      // 实际调用 Duck 的 fly
        flyer.land();     // 实际调用 Duck 的 land

        System.out.println();

        // ==================== 知识点总结 ====================
        System.out.println("========================================");
        System.out.println("【抽象类与接口的核心区别 - 专业总结】");
        System.out.println("========================================");
        System.out.println("1️⃣  继承限制：");
        System.out.println("   - 抽象类：单继承（一个类只能继承一个抽象类）");
        System.out.println("   - 接口：多实现（一个类可以实现多个接口）");
        System.out.println();
        System.out.println("2️⃣  设计目的：");
        System.out.println("   - 抽象类：对'根源'抽象，表示'是什么'（is-a）");
        System.out.println("   - 接口：对'行为'抽象，表示'能做什么'（can-do）");
        System.out.println();
        System.out.println("3️⃣  成员变量：");
        System.out.println("   - 抽象类：可以是各种类型（private、protected、public 等）");
        System.out.println("   - 接口：只能是 public static final（静态常量）");
        System.out.println();
        System.out.println("4️⃣  方法类型：");
        System.out.println("   - 抽象类：可以有抽象方法、非抽象方法、静态方法");
        System.out.println("   - 接口：Java 8+ 支持抽象方法、默认方法、静态方法");
        System.out.println();
        System.out.println("5️⃣  构造方法：");
        System.out.println("   - 抽象类：可以有构造方法（供子类调用）");
        System.out.println("   - 接口：没有构造方法");
        System.out.println();
        System.out.println("6️⃣  静态代码块：");
        System.out.println("   - 抽象类：可以有静态代码块");
        System.out.println("   - 接口：不可以有静态代码块");
        System.out.println();
        System.out.println("💡 开发建议：");
        System.out.println("   - 优先使用接口，因为它更灵活（支持多实现）");
        System.out.println("   - 当需要共享代码或状态时，使用抽象类");
        System.out.println("   - 实际项目中，常常组合使用抽象类和接口");
        System.out.println("========================================");
    }
}
