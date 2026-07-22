package My_Java_Lessons.Section7.No7_3.Example04;

/**
 * instanceof 关键字测试类
 * 
 * 【测试目标】
 * 1. 演示 instanceof 关键字的基本用法
 * 2. 展示 instanceof 返回 true 和 false 的情况
 * 3. 演示 instanceof 与 null 的处理
 * 4. 展示 instanceof 在向下转型中的应用
 * 5. 演示不使用 instanceof 进行向下转型的后果
 * 
 * 【instanceof 关键字】
 * - 用于判断对象是否是某个类的实例
 * - 语法：对象引用 instanceof 类名
 * - 返回布尔值：true 或 false
 * 
 * 【重要规则】
 * - 对象是指定类的实例 → true
 * - 对象是指定类的子类的实例 → true（继承关系）
 * - 对象不是指定类的实例 → false
 * - 对象为 null → false（不会抛出异常）
 */
public class Example04_Test {
    public static void main(String[] args) {
        System.out.println("===== 第一部分：对象的创建和转型 =====\n");
        
        // 1. 创建父类对象
        System.out.println("--- 1. 创建父类对象 ---");
        Example04_Father father = new Example04_Father();
        father.functionOne_Father();  // 调用父类方法
        father.functionTwo_Father();  // 调用父类方法
        System.out.println();

        // 2. 创建子类对象
        System.out.println("--- 2. 创建子类对象 ---");
        Example04_Son son = new Example04_Son();
        son.functionOne_Son();    // 调用子类特有方法
        son.functionTwo_Son();    // 调用子类特有方法
        son.functionOne_Father(); // 调用继承自父类的方法
        son.functionTwo_Father(); // 调用继承自父类的方法
        System.out.println();

        // 3. 向上转型（Upcasting）- 自动完成
        System.out.println("--- 3. 向上转型（Upcasting）---");
        System.out.println("说明：子类对象赋值给父类引用，自动完成，无需强制转换");
        Example04_Father son_up = new Example04_Son();  // 向上转型，自动完成，无需强制转换
        System.out.println("代码：Example04_Father son_up = new Example04_Son();");
        System.out.println("编译时类型：Example04_Father");
        System.out.println("运行时类型：Example04_Son");
        son_up.functionOne_Father();  // 可以调用父类方法
        son_up.functionTwo_Father();  // 可以调用父类方法
        // son_up.functionOne_Son();  // ❌ 编译错误：不能调用子类特有方法
        System.out.println();

        // 4. 向下转型（Downcasting）- 强制转换
        System.out.println("--- 4. 向下转型（Downcasting）---");
        System.out.println("说明：父类引用转换为子类类型，需要强制转换");
        System.out.println("代码：Example04_Son son_down = (Example04_Son) son_up;");
        Example04_Son son_down = (Example04_Son) son_up;  // 向下转型，需要强制转换（这里的 son_up 是 Example04_Father 类型，实际指向的是 Example04_Son 对象）
        son_down.functionOne_Son();   // 可以调用子类特有方法
        son_down.functionTwo_Son();   // 可以调用子类特有方法
        son_down.functionOne_Father(); // 可以调用父类方法
        son_down.functionTwo_Father(); // 可以调用父类方法
        System.out.println();

        System.out.println("===== 第二部分：instanceof 关键字的应用 =====\n");
        
        // 场景 1：基本的 instanceof 使用（返回 true）
        System.out.println("--- 场景 1：instanceof 返回 true ---");
        System.out.println("说明：父类引用实际指向子类对象，instanceof 返回 true");
        Example04_Father father_up1 = new Example04_Son();
        System.out.println("代码：Example04_Father father_up1 = new Example04_Son();");
        System.out.println("判断：father_up1 instanceof Example04_Son");
        if (father_up1 instanceof Example04_Son) {
            System.out.println("结果：✓ true（father_up1 是 Example04_Son 的实例）");
        }
        System.out.println();

        // 场景 2：instanceof 返回 false 的情况
        System.out.println("--- 场景 2：instanceof 返回 false ---");
        System.out.println("说明：父类引用实际指向父类对象，不是子类实例");
        Example04_Father father_up2 = new Example04_Father();
        System.out.println("代码：Example04_Father father_up2 = new Example04_Father();");
        System.out.println("判断：father_up2 instanceof Example04_Son");
        if (father_up2 instanceof Example04_Son) {
            System.out.println("结果：father_up2 是 Example04_Son 的实例");
        } else {
            System.out.println("结果：✗ false（father_up2 不是 Example04_Son 的实例）");
        }
        System.out.println();

        // 场景 3：instanceof 与 null 的处理
        System.out.println("--- 场景 3：instanceof 与 null ---");
        System.out.println("说明：null 对象的 instanceof 检查返回 false，不会抛出异常");
        Example04_Father nullRef = null;
        System.out.println("代码：Example04_Father nullRef = null;");
        System.out.println("判断：nullRef instanceof Example04_Son");
        if (nullRef instanceof Example04_Son) {
            System.out.println("结果：nullRef 是 Example04_Son 的实例");
        } else {
            System.out.println("结果：✗ false（nullRef 为 null，instanceof 返回 false）");
        }
        System.out.println();

        // 场景 4：使用 instanceof 保护向下转型（安全做法）
        System.out.println("--- 场景 4：使用 instanceof 保护向下转型 ---");
        System.out.println("说明：向下转型前使用 instanceof 检查，确保安全");
        Example04_Father father_up4 = new Example04_Son();
        System.out.println("代码：Example04_Father father_up4 = new Example04_Son();");
        System.out.println("检查：if (father_up4 instanceof Example04_Son)");
        if (father_up4 instanceof Example04_Son) {
            Example04_Son son_down_cast = (Example04_Son) father_up4;  // 安全的向下转型
            System.out.println("结果：✓ 向下转型成功，可以调用子类特有方法");
            son_down_cast.functionOne_Son();
            son_down_cast.functionTwo_Son();
        } else {
            System.out.println("结果：father_up4 不是 Example04_Son 的实例，不能转换");
        }
        System.out.println();

        // 场景 5：不使用 instanceof 进行向下转型（危险做法）
        System.out.println("--- 场景 5：不使用 instanceof 直接向下转型（会抛出异常）---");
        System.out.println("说明：不使用 instanceof 检查，直接强制转换可能抛出 ClassCastException");
        try {
            Example04_Father father_up5 = new Example04_Father();
            System.out.println("代码：Example04_Father father_up5 = new Example04_Father();");
            System.out.println("操作：Example04_Son son = (Example04_Son) father_up5;");
            System.out.println("尝试：将父类对象强制转换为子类类型...");
            Example04_Son son_down_cast = (Example04_Son) father_up5;  // ClassCastException!
            son_down_cast.functionOne_Son();
        } catch (ClassCastException e) {
            System.out.println("结果：✗ 发生类型转换异常！");
            System.out.println("异常类型：ClassCastException");
            System.out.println("错误信息：" + e.getMessage());
            System.out.println("原因：father_up5 实际是 Father 对象，不能转换为 Son");
        }
        System.out.println();

        // 场景 6：instanceof 与继承关系
        System.out.println("--- 场景 6：instanceof 与继承关系 ---");
        System.out.println("说明：子类对象也是父类的实例（继承关系）");
        Example04_Son actualSon = new Example04_Son();
        System.out.println("代码：Example04_Son actualSon = new Example04_Son();");
        System.out.println("判断 1：actualSon instanceof Example04_Son");
        if (actualSon instanceof Example04_Son) {
            System.out.println("结果：✓ true（actualSon 是 Example04_Son 的实例）");
        }
        System.out.println("判断 2：actualSon instanceof Example04_Father");
        if (actualSon instanceof Example04_Father) {
            System.out.println("结果：✓ true（子类对象也是父类的实例）");
        }
        System.out.println();

        // 场景 7：instanceof 与多层继承
        System.out.println("--- 场景 7：instanceof 与多层继承 ---");
        System.out.println("说明：instanceof 会检查所有祖先类（继承的传递性）");
        System.out.println("继承关系：Example04_Father → Example04_Son → Example_GrandSon\n");
        
        Example_GrandSon gs = new Example_GrandSon();
        System.out.println("创建对象：Example_GrandSon gs = new Example_GrandSon();");
        System.out.println("\n【检查 1】gs instanceof Example_GrandSon");
        System.out.println("  结果：" + (gs instanceof Example_GrandSon));
        System.out.println("  说明：✓ gs 是 Example_GrandSon 的实例（本身）");
        
        System.out.println("\n【检查 2】gs instanceof Example04_Son");
        System.out.println("  结果：" + (gs instanceof Example04_Son));
        System.out.println("  说明：✓ gs 是 Example04_Son 的实例（直接父类，继承关系）");
        
        System.out.println("\n【检查 3】gs instanceof Example04_Father");
        System.out.println("  结果：" + (gs instanceof Example04_Father));
        System.out.println("  说明：✓ gs 是 Example04_Father 的实例（祖父类，继承的传递性）");
        
        System.out.println("\n【结论】孙子类对象 instanceof 所有祖先类都返回 true");
        System.out.println();

        // 场景 8：instanceof 与接口
        System.out.println("--- 场景 8：instanceof 与接口 ---");
        System.out.println("说明：实现接口的类的对象，instanceof 该接口返回 true");
        System.out.println("接口关系：Example04_Son implements Example_Interface\n");
        
        Example04_Son interfaceSon = new Example04_Son();
        System.out.println("创建对象：Example04_Son interfaceSon = new Example04_Son();");
        System.out.println("接口实现：Example04_Son implements Example_Interface");
        
        System.out.println("\n【检查】interfaceSon instanceof Example_Interface");
        if (interfaceSon instanceof Example_Interface) {
            System.out.println("  结果：✓ true");
            System.out.println("  说明：interfaceSon 实现了 Example_Interface 接口");
            System.out.println("  应用：可以调用接口方法");
            System.out.println("  调用：interfaceSon.interfaceMethod()");
            interfaceSon.interfaceMethod();
        } else {
            System.out.println("  结果：✗ false");
            System.out.println("  说明：interfaceSon 没有实现 Example_Interface 接口");
        }
        
        System.out.println("\n【接口的多态性】");
        System.out.println("  接口类型引用可以指向任何实现该接口的对象：");
        System.out.println("  Example_Interface ref = new Example04_Son();");
        Example_Interface ref = new Example04_Son();
        System.out.println("  ref.interfaceMethod():");
        ref.interfaceMethod();
        System.out.println();

        System.out.println("===== 总结 =====");
        System.out.println("\n【instanceof 关键字的核心要点】");
        System.out.println("1. instanceof 用于判断对象是否是某个类的实例");
        System.out.println("2. instanceof 检查的是对象的运行时实际类型（而非声明类型）");
        System.out.println("3. 如果对象是指定类或其子类的实例，返回 true");
        System.out.println("4. 如果对象不是指定类的实例或为 null，返回 false");
        System.out.println("5. 向下转型前应该使用 instanceof 检查，避免 ClassCastException");
        System.out.println("6. 子类对象也是父类的实例（继承关系）");
        
        System.out.println("\n【多层继承中的 instanceof】");
        System.out.println("7. 孙子类对象 instanceof 祖父类 → true（继承的传递性）");
        System.out.println("8. instanceof 会检查所有祖先类（父类、祖父类、曾祖父类...）");
        System.out.println("9. 继承关系是\"是一个（is-a）\"的关系");
        
        System.out.println("\n【instanceof 与接口】");
        System.out.println("10. 实现接口的类的对象 instanceof 接口 → true");
        System.out.println("11. 一个类可以实现多个接口，instanceof 对每个接口都有效");
        System.out.println("12. 接口类型的引用可以指向任何实现该接口的对象（多态性）");
        
        System.out.println("\n【重要区别】");
        System.out.println("• 继承（extends）：单继承，\"是一个（is-a）\"的关系");
        System.out.println("• 实现（implements）：多实现，\"能做什么（can-do）\"的关系");
        System.out.println("• instanceof：检查对象的实际类型，包括所有祖先类和实现的接口");
    }
}
