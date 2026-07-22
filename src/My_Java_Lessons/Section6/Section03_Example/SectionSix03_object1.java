package My_Java_Lessons.Section6.Section03_Example;

/**
 * 构造方法测试类
 * 用于测试 SectionSix03_class1 中的各种构造方法
 */
public class SectionSix03_object1 {
    /**
     * 程序入口方法
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        // ==========================================
        // 测试1：使用无参构造方法创建对象
        // ==========================================
        System.out.println("========== 测试无参构造方法 ==========");
        SectionSix03_class1 obj1 = new SectionSix03_class1();
        System.out.println("对象1的引用：" + obj1);

        // ==========================================
        // 测试2：使用char类型参数的有参构造方法创建对象
        // ==========================================
        System.out.println("\n========== 测试有参构造方法（char） ==========");
        SectionSix03_class1 obj2 = new SectionSix03_class1('i');
        System.out.println("对象2的引用：" + obj2);

        // ==========================================
        // 测试3：使用String类型参数的有参构造方法创建对象
        // ==========================================
        System.out.println("\n========== 测试有参构造方法（String） ==========");
        SectionSix03_class1 obj3 = new SectionSix03_class1("o");
        System.out.println("对象3的引用：" + obj3);

        // ==========================================
        // 总结：
        // ==========================================
        // 1. 使用 new 关键字 + 构造方法来创建对象
        // 2. 根据传入的参数类型不同，会自动调用对应的构造方法（构造方法重载）
        // 3. 每个对象都是独立的实例，有自己的内存空间
    }
}
