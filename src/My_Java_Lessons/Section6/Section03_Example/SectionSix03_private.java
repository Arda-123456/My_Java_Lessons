package My_Java_Lessons.Section6.Section03_Example;

/**
 * ==========================================
 * 单例模式示例 - 私有构造方法的应用
 * ==========================================
 * <p>
 * 什么是单例模式？
 * - 就像一个班级只能有一个班长
 * - 整个程序中，这个类只能创建一个对象
 * - 每次获取到的都是同一个对象
 * <p>
 * 怎么实现单例模式？
 * 1. 把构造方法设为 private（私有），别人就不能随便 new 了
 * 2. 在类内部自己创建一个对象
 * 3. 提供一个公共的静态方法，让别人获取这个对象
 */
public class SectionSix03_private {

    /**
     * ==========================================
     * 第一步：定义一个静态变量来保存唯一的对象
     * ==========================================
     * - private：只有本类内部才能访问
     * - static：属于类，不属于某个对象
     * - 初始值是 null，表示还没创建对象
     */
    private static SectionSix03_private instance;               //静态变量，用于保存唯一的单例对象实例 （初始值为null）

    /**
     * ==========================================
     * 第二步：把构造方法设为私有
     * ==========================================
     * - private：外部无法用 new 创建对象
     * - 只有本类内部才能调用这个构造方法
     */
    private SectionSix03_private() {                            //私有构造方法，不允许外部直接创建对象（new）
        System.out.println("【单例对象被创建了！】（这个消息只会打印一次）");
    }

    /**
     * ==========================================
     * 第三步：提供一个公共的静态方法获取对象
     * ==========================================
     * - public：谁都可以调用
     * - static：不用创建对象就能直接用类名调用
     * <p>
     * 工作原理：
     * 1. 第一次调用时：对象还没创建（instance == null），就创建一个
     * 2. 以后再调用时：对象已经创建好了，直接返回已有的对象
     *
     * @return 唯一的单例对象
     */
    public static SectionSix03_private getInstance() {          //静态公开方法，用于获取单例对象
        // 如果对象还没创建，就创建一个
        if (instance == null) {
            System.out.println("发现对象还没创建，现在创建一个...");
            instance = new SectionSix03_private();              //在此处（静态公开方法内部）创建单例对象实例
        } else {
            System.out.println("对象已经存在了，直接返回已有的对象");
        }

        // 返回对象
        return instance;
    }

    /**
     * ==========================================
     * 一个普通的成员方法
     * ==========================================
     */
    public void showMessage() {                                 //公开方法，用于显示单例对象的消息
        System.out.println("你好！我是单例对象的方法！");
    }

    /**
     * ==========================================
     * 程序入口：测试单例模式
     * ==========================================
     */
    public static void main(String[] args) {
        System.out.println("========== 测试1：尝试直接用 new 创建对象 ==========");             //new创建对象方式
        System.out.println("注意：下面这行代码如果取消注释，编译会报错！");
        System.out.println("因为构造方法是私有的，外部不能直接访问！");
        //SectionSix03_private obj = new SectionSix03_private();                             //编译错误！注释掉！

        System.out.println("\n========== 测试2：用反射尝试访问私有构造方法 ==========");          //反射机制方式
        System.out.println("反射就像\"后门\"，可以强行访问私有的东西...");
        try {
            // 1. 获取构造方法对象
            java.lang.reflect.Constructor<SectionSix03_private> constructor =
                    SectionSix03_private.class.getDeclaredConstructor();

            // 2. 尝试直接创建对象（会失败，因为是私有的）
            System.out.println("尝试直接调用私有构造方法...");
            SectionSix03_private obj = constructor.newInstance();
            obj.showMessage();
        } catch (Exception e) {
            System.out.println("❌ 捕获到异常了！");
            System.out.println("异常类型：" + e.getClass().getSimpleName());
            System.out.println("异常原因：" + e.getMessage());
            System.out.println("结论：私有构造方法不是随便就能访问的！");
        }

        System.out.println("\n========== 测试3：正确方式 - 通过静态方法获取对象 ==========");   //常规使用方法：通过静态方法获取单例对象

        // 第一次获取对象
        System.out.println("\n--- 第一次调用 getInstance() ---");    //第一次调用时，对象还不存在，会创建一个新对象
        SectionSix03_private obj1 = SectionSix03_private.getInstance();
        obj1.showMessage();

        // 第二次获取对象
        System.out.println("\n--- 第二次调用 getInstance() ---");    //第二次调用时，对象已经存在，会返回已有的对象
        SectionSix03_private obj2 = SectionSix03_private.getInstance();
        obj2.showMessage();

        // 验证两个引用是否指向同一个对象
        System.out.println("\n========== 验证：两个对象是不是同一个？ ==========");
        System.out.println("obj1 的内存地址：" + obj1);
        System.out.println("obj2 的内存地址：" + obj2);
        System.out.println("obj1 == obj2 吗？ " + (obj1 == obj2));     //验证两个引用是否指向同一个对象
        System.out.println("答案：是的！它们是同一个对象，这就是单例模式！");

        System.out.println("\n========== 总结 ==========");
        System.out.println("1. 私有构造方法 = 外部不能随便 new 对象");
        System.out.println("2. 单例模式 = 整个程序只有一个对象");
        System.out.println("3. 通过静态方法 getInstance() 来获取这个唯一的对象");
    }
}
