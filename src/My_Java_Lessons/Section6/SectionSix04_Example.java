package My_Java_Lessons.Section6;

/**
 * ==========================================
 * 局部变量的作用域示例
 * ==========================================
 * <p>
 * 什么是局部变量的作用域？
 * - 作用域 = 变量可以被访问的范围
 * - 局部变量只在定义它的代码块 {} 内有效
 * - 出了这个代码块，变量就不存在了
 */
public class SectionSix04_Example {

    /**
     * 示例1：方法级别的局部变量
     *
     * @param name 方法参数（也是一种局部变量）
     */
    public void doString1(String name) {
        int id = 0;                                             //方法级别的局部变量，只在 doString1 方法内有效
        for (int i = 0; i < 10; i++) {                          //i 是 for 循环的循环变量，只在 for 循环内有效
            System.out.println(name + String.valueOf(i));
        }
    }

    /**
     * 示例2：多个 for 循环，各自的循环变量
     *
     * @param name 方法参数
     */
    public void doString2(String name) {
        int id = 0;                                             //方法级别的局部变量，只在 doString2 方法内有效
        for (int i = 0; i < 10; i++) {                          //i 是 for 循环的循环变量，只在 for 循环内有效
            System.out.println(name + String.valueOf(i));
        }
        for (int i = 0; i < 5; i++) {                           //i 是 for 循环的循环变量，只在 for 循环内有效
            System.out.println(name + String.valueOf(i));
        }
    }

    /**
     * 示例3：嵌套循环，多层作用域
     *
     * @param name 方法参数
     */
    public void doString3(String name) {
        int id = 0;                                             //方法级别的局部变量，只在 doString3 方法内有效
        for (int i = 0; i < 10; i++) {                          //i 是 for 循环的循环变量，只在当前 for 循环内有效
            for (int j = 0; j < 10; j++) {                      //j 是 for 循环的循环变量，只在当前 for 循环内有效
                System.out.println(name + String.valueOf(i) + String.valueOf(j));
            }
        }
    }

    /**
     * 程序入口：测试局部变量的作用域
     */
    public static void main(String[] args) {
        SectionSix04_Example demo = new SectionSix04_Example();
        demo.doString1("测试");
        demo.doString2("测试");
        demo.doString3("测试");
    }


    /**
     * 注意！在同一区域中不可以定义相同名称和类型的局部变量。
     * 示例：
     *    public void doString(String name) {
     *         int id = 0;
     *         for (int i = 0; i < 10; i++) {
     *             System.out.println(name + String.valueOf(i));
     *         }
     *         for (int i = 0; i < 5; i++) {
     *             int id = 1;                                                        //不合法的定义，在嵌套区域中重复定义局部变量id
     *             System.out.println(name + String.valueOf(id) + String.valueOf(id));
     *         }
     *     }
     *
     */
}
