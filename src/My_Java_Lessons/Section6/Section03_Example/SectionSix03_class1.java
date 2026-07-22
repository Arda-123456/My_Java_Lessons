package My_Java_Lessons.Section6.Section03_Example;

/**
 * 构造方法示例类
 * 展示无参构造方法和有参构造方法的使用
 */
public class SectionSix03_class1 {
    // ==========================================
    // 成员变量定义
    // ==========================================
    int a1;
    double b1;
    char c1;
    String d1;
    boolean e1;

    int a2;
    double b2;
    char c2;
    String d2;
    boolean e2;

    int a3 = 3;
    double b3 = 0.3;
    char c3 = 'c';
    String d3 = "CDE";
    boolean e3 = true;

    /**
     * ==========================================
     * 构造方法1：无参构造方法
     * ==========================================
     * 没有参数的构造方法
     * 用于创建对象并输出成员变量的默认值
     */
    public SectionSix03_class1() {
        System.out.println("【无参构造方法被调用】");
        System.out.println("成员变量默认值：" + a1 + " " + b1 + " " + c1 + " " + d1 + " " + e1);
    }

    /**
     * ==========================================
     * 构造方法2：有参构造方法（char类型参数）
     * ==========================================
     * 接收char类型参数，在构造方法内部初始化成员变量
     * @param inside 传入的char类型参数
     */
    public SectionSix03_class1(char inside) {
        System.out.println("【有参构造方法（参数类型：char）被调用】");
        a2 = 2;
        b2 = 0.2;
        c2 = 'b';
        d2 = "BCD";
        e2 = true;
        System.out.println("参数值: " + inside);
        System.out.println("成员变量值: " + a2 + " " + b2 + " " + c2 + " " + d2 + " " + e2);
    }

    /**
     * ==========================================
     * 构造方法3：有参构造方法（String类型参数）
     * ==========================================
     * 接收String类型参数，使用声明时已初始化的成员变量
     * @param outside 传入的String类型参数
     */
    public SectionSix03_class1(String outside) {
        System.out.println("【有参构造方法（参数类型：String）被调用】");
        System.out.println("参数值: " + outside);
        System.out.println("成员变量值: " + a3 + " " + b3 + " " + c3 + " " + d3 + " " + e3);
    }
}
