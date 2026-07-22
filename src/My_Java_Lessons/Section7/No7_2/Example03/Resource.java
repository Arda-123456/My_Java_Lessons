package My_Java_Lessons.Section7.No7_2.Example03;

/**
 * Resource 类 - 演示 finalize() 方法
 * 
 * ⚠️ 注意：finalize() 方法在 Java 9+ 中已弃用
 * 这里仅用于教学演示，实际开发中不要使用！
 * 
 * 替代方案：
 * 1. 使用 try-with-resources 自动关闭资源
 * 2. 实现 AutoCloseable 接口
 * 3. 使用 Cleaner API（Java 9+）
 */
public class Resource {
    
    String resourceName;  // 资源名称
    
    /**
     * 构造方法 - 初始化资源
     * @param name 资源名称
     */
    public Resource(String name) {
        this.resourceName = name;
        System.out.println("资源 [" + resourceName + "] 已创建");
    }
    
    /**
     * 重写 finalize 方法
     * 
     * @SuppressWarnings("removal") 用于抑制弃用警告
     */
    @SuppressWarnings("removal")
    @Override
    protected void finalize() throws Throwable {
        System.out.println("⚠️ 资源 [" + resourceName + "] 正在被回收...");
        super.finalize();
    }
    
    /**
     * 主方法 - 演示 finalize 的调用
     * 
     * @throws InterruptedException 线程睡眠可能抛出的异常
     */
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== 第一部分：演示 finalize() 方法（已弃用） ===\n");
        
        // 1. 创建 Resource 对象
        Resource r = new Resource("数据库连接");
        
        System.out.println("\n对象已创建，正在使用资源...\n");
        
        // 2. 让对象变为可回收状态（断开引用）
        r = null;
        
        System.out.println("引用已断开 (r = null)\n");
        
        // 3. 建议 JVM 进行垃圾回收
        System.out.println("调用 System.gc() 建议垃圾回收...\n");
        System.gc();
        
        // 4. 等待一段时间，让垃圾回收器工作
        Thread.sleep(2000);
        
        System.out.println("\nfinalize() 演示结束\n");
        System.out.println("注意：finalize() 不一定立即执行，也不保证一定会执行！\n");
        
        // ========================================
        // 演示现代资源管理方式
        // ========================================
        System.out.println("\n");
        demoAllModernApproaches();
    }
    
    // ========================================
    // 现代 Java 资源管理的替代方案
    // ========================================
    
    /**
     * 方案 1：实现 AutoCloseable 接口 + try-with-resources
     * 
     * 这是最常用的资源管理方式（推荐）
     */
    static class AutoCloseResource implements AutoCloseable {
        private String name;
        
        public AutoCloseResource(String name) {
            this.name = name;
            System.out.println("【AutoCloseable】资源 [" + name + "] 已创建");
        }
        
        public void use() {
            System.out.println("【AutoCloseable】正在使用资源 [" + name + "]");
        }
        
        /**
         * 实现 close 方法，自动释放资源
         */
        @Override
        public void close() {
            System.out.println("【AutoCloseable】资源 [" + name + "] 已关闭（自动调用 close）");
        }
    }
    
    /**
     * 演示 try-with-resources 的使用
     */
    public static void demoAutoCloseable() {
        System.out.println("\n=== 演示 AutoCloseable + try-with-resources ===");
        
        // try-with-resources：自动调用 close() 方法
        try (AutoCloseResource resource = new AutoCloseResource("文件流")) {
            resource.use();
            System.out.println("try 块中使用资源");
        } catch (Exception e) {
            e.printStackTrace();
        }
        // 出了 try 块，自动调用 close()
        
        System.out.println("try 块结束，资源已自动关闭\n");
    }
    
    /**
     * 方案 2：实现 AutoCloseable 接口（手动关闭）
     * 
     * 传统的 try-finally 方式（不推荐，代码冗长）
     */
    static class ManualCloseResource implements AutoCloseable {
        private String name;
        private boolean closed = false;
        
        public ManualCloseResource(String name) {
            this.name = name;
            System.out.println("【手动关闭】资源 [" + name + "] 已创建");
        }
        
        public void use() {
            if (closed) {
                System.out.println("【手动关闭】错误：资源已关闭，无法使用");
                return;
            }
            System.out.println("【手动关闭】正在使用资源 [" + name + "]");
        }
        
        @Override
        public void close() {
            if (!closed) {
                closed = true;
                System.out.println("【手动关闭】资源 [" + name + "] 已关闭");
            }
        }
    }
    
    /**
     * 演示传统的 try-finally 关闭方式
     */
    public static void demoTraditionalClose() {
        System.out.println("\n=== 演示传统的 try-finally 关闭方式 ===");
        
        ManualCloseResource resource = null;
        try {
            resource = new ManualCloseResource("数据库连接");
            resource.use();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 必须在 finally 中手动关闭
            if (resource != null) {
                resource.close();
            }
        }
        
        System.out.println("finally 块中手动关闭资源\n");
    }
    
    /**
     * 方案 3：使用 Cleaner API（Java 9+）
     * 
     * 这是 finalize() 的现代替代方案
     * 更可控、更可靠的清理机制
     */
    static class CleanerResource {
        private static final java.lang.ref.Cleaner CLEANER = java.lang.ref.Cleaner.create();
        private static final java.lang.ref.Cleaner.Cleanable CLEANABLE = 
            CLEANER.register(new Object(), () -> {
                System.out.println("【Cleaner】资源正在被清理...");
            });
        
        private String name;
        
        public CleanerResource(String name) {
            this.name = name;
            System.out.println("【Cleaner】资源 [" + name + "] 已创建");
        }
        
        public void use() {
            System.out.println("【Cleaner】正在使用资源 [" + name + "]");
        }
        
        /**
         * 手动清理资源
         */
        public void cleanup() {
            CLEANABLE.clean();
            System.out.println("【Cleaner】手动清理完成");
        }
    }
    
    /**
     * 演示 Cleaner API 的使用
     */
    public static void demoCleaner() {
        System.out.println("\n=== 演示 Cleaner API（Java 9+） ===");
        
        CleanerResource resource = new CleanerResource("网络套接字");
        resource.use();
        
        // 手动清理（推荐做法）
        resource.cleanup();
        
        // 或者等待垃圾回收时自动清理
        // 但不保证立即执行
        
        System.out.println("Cleaner 资源清理完成\n");
    }
    
    /**
     * 综合演示：三种现代资源管理方式的对比
     */
    public static void demoAllModernApproaches() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("现代资源管理方式对比");
        System.out.println("=".repeat(50));
        
        System.out.println("\n【1】try-with-resources（最推荐）");
        System.out.println("优点：代码简洁，自动关闭，异常安全");
        System.out.println("适用：文件流、数据库连接、网络套接字等");
        demoAutoCloseable();
        
        System.out.println("\n【2】try-finally 手动关闭（不推荐）");
        System.out.println("优点：兼容老版本 Java");
        System.out.println("缺点：代码冗长，容易忘记关闭");
        demoTraditionalClose();
        
        System.out.println("\n【3】Cleaner API（Java 9+，特殊场景）");
        System.out.println("优点：比 finalize() 更可靠，可控制");
        System.out.println("缺点：代码复杂，一般用于库开发");
        demoCleaner();
        
        System.out.println("\n" + "=".repeat(50));
        System.out.println("总结：优先使用 try-with-resources！");
        System.out.println("=".repeat(50));
    }
}
