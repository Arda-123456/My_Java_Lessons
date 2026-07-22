package My_Java_Lessons.Section6;

public class SectionSix08 {         //类的主方法
    /**
     * 类的主方法：
     * 主方法是类的入口点（程序执行的入口），它指定了程序从何处开始，提供对程序流向的控制。Java虚拟机（JVM）通过主方法来启动程序执行
     * <p>
     * 主方法的标准语法如下：
     * public static void main(String[] args) {
     *          ......//方法体
     * }
     * <p>
     * 主方法的特性说明：
     * 1. public：必须是公有的，JVM需要从外部访问
     * 2. static：必须是静态的，无需创建对象即可调用
     * 3. void：没有返回值
     * 4. main：方法名固定为 main，JVM识别的入口
     * 5. String[] args：必须有字符串数组参数，用于接收命令行参数
     * <p>
     * 主方法中调用其他方法的方式：
     * - 可以直接调用其他静态方法
     * - 也可以通过创建对象来调用实例方法
     * <p>
     * 命令行参数说明：
     * - args[0]~args[n] 分别代表程序的第一个到第n+1个参数
     * - 可以使用 args.length 获取参数的个数
     */

    // 静态方法示例
    static void staticMethod() {
        System.out.println("这是一个静态方法，可以直接在main中调用");
    }

    // 实例方法示例
    void instanceMethod() {
        System.out.println("这是一个实例方法，需要通过对象调用");
    }

    //主方法演示
    public static void main(String[] args) {
        System.out.println("=== 主方法演示 ===");
        System.out.println("命令行参数个数: " + args.length);
        
        if (args.length > 0) {
            System.out.println("\n参数列表:");
            for (int i = 0; i < args.length; i++) {
                System.out.println((i + 1) + ". " + args[i]);
            }
        } else {
            System.out.println("\n未传入任何命令行参数");
        }
        
        // 演示调用其他方法
        System.out.println("\n=== 调用其他方法演示 ===");
        staticMethod();                                         // 调用静态方法
        
        SectionSix08 obj = new SectionSix08();
        obj.instanceMethod();                                   // 通过对象调用实例方法
    }
    

}
