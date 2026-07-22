package My_Java_Lessons.Section6;

/**
 * ==========================================
 * 局部变量示例
 * ==========================================
 * <p>
 * 什么是局部变量？
 * - 在成员方法内部定义的变量叫做局部变量
 * - 作用范围：只在定义它的方法内部有效
 * - 生命周期：方法执行时创建，方法执行结束后销毁
 * <p>
 * 局部变量的特点：
 * 1. 必须先赋值或初始化才能使用，否则会编译报错
 * 2. 只在定义它的方法或代码块内有效
 * 3. 方法执行结束后，局部变量就会被销毁
 * <p>
 * 局部变量 vs 成员变量：
 * - 成员变量：在类中定义，所有方法都可以访问
 * - 局部变量：在方法中定义，只有该方法可以访问
 */
public class SectionSix04 {                 //类与对象 局部变量

    /**
     * ==========================================
     * 成员变量（在类中定义）
     * - 作用范围：整个类的所有方法都可以访问
     * - 生命周期：对象创建时存在，对象销毁时消失
     * - 如果没有赋值，会有默认值（引用类型默认是 null）
     */
    String count = "wx1106746067z";

    /**
     * ==========================================
     * 成员方法
     * 该方法展示了局部变量的使用
     *
     * @return 拼接后的字符串
     */
    String getInformation() {
        // 局部变量1：id（在方法内部定义）
        // 作用范围：只在 getInformation() 方法内有效
        // 必须先赋值才能使用（这里直接赋值为 1）
        int id = 1;

        // 局部变量2：name（在方法内部定义）
        String name = "王先生";

        // 可以同时访问成员变量和局部变量
        return count + id + name;
    }

    /**
     * 程序入口：测试局部变量
     */
    public static void main(String[] args) {
        System.out.println("========== 测试局部变量 ==========");

        // 创建对象
        SectionSix04 s = new SectionSix04();

        // 调用方法
        String result = s.getInformation();
        System.out.println("方法返回结果：" + result);

        System.out.println("\n========== 理解局部变量 ==========");
        System.out.println("注意：在 main 方法中，无法直接访问 id 和 name！");
        System.out.println("因为 id 和 name 是 getInformation() 方法的局部变量");
        System.out.println("它们只在 getInformation() 方法执行时存在！");
    }
}
