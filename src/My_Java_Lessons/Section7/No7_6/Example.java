package My_Java_Lessons.Section7.No7_6;

/**
 * 内部类示例类
 * 包含：普通类、抽象类、外部类、成员内部类
 */

// ========== 普通类示例 ==========

/**
 * 普通类 A
 * 用于演示基本的类结构
 */
class No7_6_1A {
    int a;
    String name;

    /**
     * 构造方法
     * @param a 整型参数
     * @param name 字符串参数
     */
    No7_6_1A(int a, String name) {
        this.a = a;
        this.name = name;
    }

    /**
     * 显示方法
     */
    void display() {
        System.out.println("a = " + a + ", name = " + name);
    }
}

/**
 * 普通类 B
 * 与 No7_6_1A 结构相同，用于对比演示
 */
class No7_6_1B {
    int a;
    String name;

    No7_6_1B(int a, String name) {
        this.a = a;
        this.name = name;
    }

    void display() {
        System.out.println("a = " + a + ", name = " + name);
    }
}

// ========== 抽象类示例 ==========

/**
 * 抽象类
 * 包含抽象方法，必须由子类实现
 */
abstract class No7_6_2 {
    /**
     * 抽象方法 display()
     * 没有方法体，由子类实现
     */
    abstract void display();
}

// ========== 外部类示例 ==========

/**
 * 外部类 Example
 * 包含成员变量、构造方法、成员方法和成员内部类
 */
public class Example {
    // 成员变量
    int a;           // 整型变量
    String name;     // 字符串变量
    
    /**
     * 构造方法
     * @param a 整型参数
     * @param name 字符串参数
     */
    Example(int a, String name) {
        this.a = a;
        this.name = name;
    }
    
    // ========== 成员内部类 1 ==========
    
    /**
     * 成员内部类 E_I_1
     * 非静态内部类，可以访问外部类的所有成员
     */
    class E_I_1 {
        int e1;
        String NameForE1;
        
        /**
         * 构造方法
         * @param e1 整型参数
         * @param NameForE1 字符串参数
         */
        E_I_1(int e1, String NameForE1) {
            this.e1 = e1;
            this.NameForE1 = NameForE1;
        }
        
        /**
         * 显示方法
         */
        void display() {
            System.out.println("e1 = " + e1 + ", NameForE1 = " + NameForE1);
        }
    }
    
    // ========== 成员内部类 2 ==========
    
    /**
     * 成员内部类 E_I_2
     * 与 E_I_1 结构相同，用于演示多个内部类
     */
    class E_I_2 {
        int e2;
        String NameForE2;
        
        E_I_2(int e2, String NameForE2) {
            this.e2 = e2;
            this.NameForE2 = NameForE2;
        }
        
        void display() {
            System.out.println("e2 = " + e2 + ", NameForE2 = " + NameForE2);
        }
    }
    
    /**
     * 外部类的显示方法
     */
    void display() {
        System.out.println("a = " + a + ", name = " + name);
    }
    
    /**
     * 创建内部类实例的方法
     */
    public void createInnerInstances() {
        // 创建内部类 E_I_1 的实例
        E_I_1 inner1 = new E_I_1(100, "内部类 1");
        inner1.display();
        
        // 创建内部类 E_I_2 的实例
        E_I_2 inner2 = new E_I_2(200, "内部类 2");
        inner2.display();
    }
}

// ========== 测试类 ==========

/**
 * 测试类 1：测试普通类
 */
class TestRunning7_6_1 {
    public static void main(String[] args) {
        System.out.println("===== 测试普通类 =====");
        
        No7_6_1A obj1 = new No7_6_1A(10, "No7_6_1A");
        No7_6_1B obj2 = new No7_6_1B(20, "No7_6_1B");
        
        System.out.print("对象 1: ");
        obj1.display();
        
        System.out.print("对象 2: ");
        obj2.display();
        
        System.out.println();
    }
}

/**
 * 测试类 2：测试匿名内部类（实现抽象类）
 */
class TestRunning7_6_2 {
    public static void main(String[] args) {
        System.out.println("===== 测试匿名内部类（实现抽象类）=====");
        
        // 使用匿名内部类实现抽象类 No7_6_2
        No7_6_2 obj = new No7_6_2() {
            @Override
            void display() {
                System.out.println("匿名内部类实现抽象类：No7_6_2");
            }
        };
        
        System.out.print("调用 display(): ");
        obj.display();
        
        System.out.println();
    }
}

/**
 * 测试类 3：测试外部类和成员内部类
 */
class TestRunning7_6_3 {
    public static void main(String[] args) {
        System.out.println("===== 测试外部类和成员内部类 =====");
        
        // 创建外部类实例
        Example outer = new Example(10, "外部类");
        
        // 调用外部类的方法
        System.out.print("外部类：");
        outer.display();
        
        // 创建成员内部类实例（需要外部类实例）
        // 语法：外部类。内部类 内部类实例 = 外部类实例.new 内部类 ();
        Example.E_I_1 inner1 = outer.new E_I_1(100, "内部类 1");
        Example.E_I_2 inner2 = outer.new E_I_2(200, "内部类 2");
        
        System.out.print("内部类 1: ");
        inner1.display();
        
        System.out.print("内部类 2: ");
        inner2.display();
        
        // 使用外部类的方法创建内部类实例
        System.out.println("\n通过外部类方法创建内部类：");
        outer.createInnerInstances();
        
        System.out.println();
    }
}

/**
 * 测试类 4：综合演示匿名内部类的多种用法
 */
class TestRunning7_6_4 {
    public static void main(String[] args) {
        System.out.println("===== 匿名内部类综合演示 =====\n");
        
        // 1. 实现接口
        System.out.println("1. 实现 Runnable 接口：");
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                System.out.println("   匿名内部类：Runnable 接口的 run() 方法");
            }
        };
        runnable.run();
        
        // 2. 继承抽象类
        System.out.println("\n2. 继承 ThreadEchoServer 类：");
        Thread thread = new Thread() {
            @Override
            public void run() {
                System.out.println("   匿名内部类：ThreadEchoServer 类的 run() 方法");
            }
        };
        thread.run();
        
        // 3. 作为方法参数
        System.out.println("\n3. 作为方法参数传递：");
        useRunnable(new Runnable() {
            @Override
            public void run() {
                System.out.println("   匿名内部类作为方法参数");
            }
        });
        
        // 4. 访问外部变量（final 或 effectively final）
        System.out.println("\n4. 访问外部变量：");
        String message = "Hello, Anonymous Inner Class!";
        Runnable runnable2 = new Runnable() {
            @Override
            public void run() {
                System.out.println("   访问外部变量：" + message);
            }
        };
        runnable2.run();
        
        System.out.println("\n【匿名内部类的特点】");
        System.out.println("1. 没有类名，一次性使用");
        System.out.println("2. 不能有访问修饰符");
        System.out.println("3. 不能有构造方法");
        System.out.println("4. 不能有静态成员（Java 8 前）");
        System.out.println("5. 不能有抽象方法");
        System.out.println("6. 必须实现所有抽象方法");
        System.out.println("7. 访问的外部变量必须是 final 或 effectively final");
        
        System.out.println("\n【匿名内部类的应用场景】");
        System.out.println("1. GUI 事件处理（按钮点击、窗口关闭等）");
        System.out.println("2. 线程创建（Runnable、ThreadEchoServer）");
        System.out.println("3. 回调函数实现");
        System.out.println("4. 集合排序（Comparator）");
        System.out.println("5. 函数式编程（Java 8 前）");
    }
    
    /**
     * 使用 Runnable 参数的方法
     * @param r Runnable 对象
     */
    static void useRunnable(Runnable r) {
        r.run();
    }
}
