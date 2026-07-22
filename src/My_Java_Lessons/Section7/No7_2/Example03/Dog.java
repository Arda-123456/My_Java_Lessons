package My_Java_Lessons.Section7.No7_2.Example03;

/**
 * Dog 类 - 演示 getClass() 方法
 * 
 * getClass() 方法的作用：
 * - 返回对象的运行时类（Class 对象）
 * - 可以获取类的各种信息（类名、父类、方法、字段等）
 * 
 * ⚠️ 注意：getClass() 是 Object 类的 final 方法，不能被重写
 * 原因：JVM 需要保证 getClass() 始终返回真实的运行时类
 */
public class Dog {
    String name;   // 名字
    String color;  // 颜色
    
    /**
     * 构造方法
     * @param name 狗的名字
     * @param color 狗的颜色
     */
    public Dog(String name, String color) {
        this.name = name;
        this.color = color;
    }
    
    // 下面的代码展示了 getClass() 不能被重写
    // public final Class<?> getClass() {
    //     return Class.class;  // 注释掉！编译错误：不能重写 final 方法
    // }
    
    /**
     * 主方法 - 演示 getClass() 的各种用法
     * 
     * @throws ClassNotFoundException Class.forName() 可能抛出的异常
     */
    public static void main(String[] args) throws ClassNotFoundException {
        System.out.println("=== 演示 getClass() 方法 ===\n");
        
        // 创建 Dog 对象
        Dog dog = new Dog("小白", "white");
        
        System.out.println("【获取 Class 对象的三种方式】\n");
        
        // 方式 1：调用对象的 getClass() 方法（运行时确定）
        Class<?> clazz1 = dog.getClass();
        System.out.println("方式 1：调用 getClass() 方法");
        System.out.println("  clazz1 = " + clazz1);
        System.out.println();
        
        // 方式 2：使用 .class 语法（编译时确定，推荐）
        Class<?> clazz2 = Dog.class;
        System.out.println("方式 2：使用 .class 语法");
        System.out.println("  clazz2 = " + clazz2);
        System.out.println();
        
        // 方式 3：使用 Class.forName() 方法（运行时确定，可能抛异常）
        Class<?> clazz3 = Class.forName("My_Java_Lessons.Section7.No7_2.Example03.Dog");
        System.out.println("方式 3：使用 Class.forName() 方法");
        System.out.println("  clazz3 = " + clazz3);
        System.out.println();
        
        // 验证三个 Class 对象是否相同
        System.out.println("【验证 Class 对象是否相同】");
        System.out.println("  clazz1 == clazz2: " + (clazz1 == clazz2));  // true
        System.out.println("  clazz1 == clazz3: " + (clazz1 == clazz3));  // true
        System.out.println("  clazz2 == clazz3: " + (clazz2 == clazz3));  // true
        System.out.println("结论：同一个类只有一个 Class 对象（单例）\n");
        
        // 获取类的详细信息
        System.out.println("【获取类的详细信息】");
        System.out.println("  完整类名（getName）: " + clazz1.getName());
        System.out.println("  简单类名（getSimpleName）: " + clazz1.getSimpleName());
        System.out.println("  包名（getPackage）: " + clazz1.getPackage());
        System.out.println("  父类（getSuperclass）: " + clazz1.getSuperclass());
        System.out.println("  是否是接口（isInterface）: " + clazz1.isInterface());
        System.out.println("  是否是数组（isArray）: " + clazz1.isArray());
        System.out.println();
        
        // 对比不同对象的 Class
        System.out.println("【对比不同对象的 Class】");
        Dog dog2 = new Dog("小黑", "black");
        System.out.println("  dog 和 dog2 的 Class 相同吗？" + (dog.getClass() == dog2.getClass()));  // true
        System.out.println("  结论：同一个类的所有对象，getClass() 返回相同的 Class 对象\n");
        
        // 实际应用：类型判断
        System.out.println("【实际应用：类型判断】");
        Object obj = new Dog("小黄", "yellow");
        if (obj.getClass() == Dog.class) {
            System.out.println("  obj 是 Dog 类型的对象");
        }
        System.out.println();
        
        // 与 instanceof 对比
        System.out.println("【getClass() vs instanceof】");
        System.out.println("  obj instanceof Dog: " + (obj instanceof Dog));  // true
        System.out.println("  obj.getClass() == Dog.class: " + (obj.getClass() == Dog.class));  // true
        System.out.println("区别：");
        System.out.println("  - instanceof 会考虑继承关系（子类也返回 true）");
        System.out.println("  - getClass() 严格比较（只返回 true 当且仅当是同一个类）");
    }
}
