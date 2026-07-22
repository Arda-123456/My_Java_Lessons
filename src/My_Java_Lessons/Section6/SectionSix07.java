package My_Java_Lessons.Section6;

public class SectionSix07 {                                     //static 关键字 静态变量、静态方法、静态代码块
    /**
     * static 静态修饰符概述
     *<p>
     * 静态变量、静态常量、静态方法和静态代码块又被称作类的静态成员。
     *<p>
     * 常见使用场景：
     * - 数据共享：多个实例共享同一份数据
     * - 工具方法：无需创建对象即可调用的通用方法
     * - 常量定义：定义全局不变的常量值
     * - 资源初始化：类加载时一次性初始化静态资源
     *<p>
     * static 可以修饰：变量、常量、方法、代码块
     * 静态成员的生命周期贯穿整个程序运行期
     */

    // ==================== 一、静态变量（类变量） ====================

    /**
     * 静态变量（类变量）
     * 使用场景：
     * - 多个对象/类之间需要共享同一份数据
     * - 统计类实例的创建数量
     * - 缓存常用数据，避免重复创建
     * - 配置信息的全局存储
     * 声明语法：static 数据类型 变量名 [ = 初始值 ];
     * 调用语法：类名.静态变量名
     * <p>
     * 特点：
     * 1. 所有对象共享同一个静态变量
     * 2. 类加载时初始化，优先于对象创建
     * 3. 存储在方法区（元空间），而非堆内存
     */
    static int staticCount = 0;            // 静态变量 - 计数器
    int instanceCount = 0;                 // 实例变量 - 用于对比

    // ==================== 二、静态常量 ====================

    /**
     * 静态常量
     * 使用场景：
     * - 定义数学常数（如 π、e）
     * - 定义配置参数（如最大容量、默认值）
     * - 定义状态码、错误码
     * - 定义固定的字符串常量（如应用名称、路径）
     * 声明语法：final static 数据类型 常量名 = 值;
     * 调用语法：类名.常量名
     * <p>
     * 特点：
     * 1. 必须在声明时初始化
     * 2. 一旦赋值不能修改
     * 3. 通常全大写命名，多个单词用下划线分隔
     */
    final static double PI = 3.1415926;
    final static String APP_NAME = "Java学习程序";
    final static int MAX_SIZE = 100;

    // ==================== 三、静态方法（类方法） ====================

    /**
     * 静态方法（类方法）
     * 使用场景：
     * - 工具类方法（如 Math、Arrays、Collections 中的方法）
     * - 工厂方法（用于创建对象实例）
     * - 只操作静态变量的方法
     * - 通用的计算/转换方法（如字符串处理、日期格式化）
     * 声明语法：static 返回值类型 方法名([参数列表]) { ... }
     * 调用语法：类名.静态方法名([参数]);
     * <p>
     * 特点：
     * 1. 无需创建对象即可调用
     * 2. 静态方法中不能直接访问实例变量和实例方法
     * 3. 静态方法中不能使用 this 关键字
     * 4. 可以访问静态变量和其他静态方法
     */
    static void incrementStaticCount() {                        // 静态方法 - 增加静态计数器
        staticCount++;                                          // 可以访问静态变量
        // instanceCount++;                                     // 错误！不能访问实例变量
    }

    static int add(int a, int b) {                              // 静态方法 - 加法
        return a + b;
    }

    static void printStaticInfo() {                             // 静态方法 - 打印静态信息
        System.out.println("静态变量 staticCount = " + staticCount);
        System.out.println("静态常量 PI = " + PI);
        System.out.println("静态常量 APP_NAME = " + APP_NAME);
    }

    // ==================== 四、静态代码块 ====================

    /**
     * 静态代码块
     * 使用场景：
     * - 初始化复杂的静态变量（需要多行代码才能完成初始化）
     * - 加载配置文件或资源
     * - 注册驱动程序（如 JDBC 驱动）
     * - 预计算或预加载数据
     * 声明语法：
     * static {
     *     // 执行语句
     * }
     *
     * 特点：
     * 1. 类加载时自动执行，且只执行一次
     * 2. 优先于构造方法执行
     * 3. 通常用于初始化静态资源
     */
    static { // 静态代码块 - 初始化静态变量
        System.out.println("=== 静态代码块执行 ===");
        staticCount = 100;                                      // 初始化静态变量
        System.out.println("静态代码块初始化 staticCount = " + staticCount);
    }

    // ==================== 实例方法（用于对比） ====================

    void incrementInstanceCount() {                             // 实例方法 - 增加实例计数器
        instanceCount++;                                        // 实例方法可以访问实例变量
        staticCount++;                                          // 实例方法可以访问静态变量
    }

    // ==================== 主方法 - 演示使用 ====================

    public static void main(String[] args) {
        System.out.println("=== 静态变量演示 ===");
        System.out.println("初始 staticCount = " + staticCount);

        // 调用静态方法
        incrementStaticCount();                                 // 调用静态方法 - 增加静态计数器
        incrementStaticCount();                                 // 调用静态方法 - 增加静态计数器
        System.out.println("调用两次 incrementStaticCount 后 = " + staticCount);

        System.out.println("\n=== 创建对象，对比静态变量和实例变量 ===");

        SectionSix07 obj1 = new SectionSix07();                 // 创建对象1
        obj1.incrementInstanceCount();                          // 调用实例方法 - 增加实例计数器
        System.out.println("obj1.instanceCount = " + obj1.instanceCount);   // 输出实例计数器
        System.out.println("obj1.staticCount = " + obj1.staticCount);       // 可以通过对象访问静态变量（不推荐）

        SectionSix07 obj2 = new SectionSix07(); // 创建对象2
        obj2.incrementInstanceCount();                          // 调用实例方法 - 增加实例计数器
        obj2.incrementInstanceCount();                          // 调用实例方法 - 增加实例计数器
        System.out.println("obj2.instanceCount = " + obj2.instanceCount);
        System.out.println("obj2.staticCount = " + obj2.staticCount);   // 静态变量是共享的

        System.out.println("\n=== 通过类名访问静态成员（推荐方式） ===");
        System.out.println("SectionSix07.staticCount = " + SectionSix07.staticCount);
        System.out.println("SectionSix07.PI = " + SectionSix07.PI);
        System.out.println("SectionSix07.add(10, 20) = " + SectionSix07.add(10, 20));

        System.out.println("\n=== 调用静态方法打印信息 ===");
        printStaticInfo();                                      // 调用静态方法 - 打印静态信息
    }
}
