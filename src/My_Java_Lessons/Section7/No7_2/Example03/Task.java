package My_Java_Lessons.Section7.No7_2.Example03;

/**
 * Task 类 - 演示带超时的 wait() 方法
 * 
 * wait(long timeout) 方法的作用：
 * - 让当前线程等待，但最多等待指定的毫秒数
 * - 如果在超时前被 notify() 唤醒，则立即继续执行
 * - 如果超时后仍未被唤醒，也会自动继续执行
 * 
 * 应用场景：
 * - 避免无限期等待
 * - 设置等待超时时间
 * - 实现定时任务
 */
public class Task {
    private boolean completed = false;  // 任务完成标志
    
    /**
     * 等待任务完成（带超时）
     * 
     * @param timeout 等待的超时时间（毫秒）
     * @return 如果任务完成返回 true，超时返回 false
     */
    public synchronized boolean waitForCompletion(long timeout) {
        System.out.println("开始等待任务完成，最多等待 " + timeout + " 毫秒...");
        
        long startTime = System.currentTimeMillis();
        
        // 循环检查任务是否完成
        while (!completed) {
            try {
                // 带超时的等待
                // 如果在 timeout 毫秒内没有被唤醒，会自动醒来
                wait(timeout);
                
                // 计算已经等待的时间
                long elapsed = System.currentTimeMillis() - startTime;
                
                if (!completed) {
                    System.out.println("⏰ 等待超时！已等待 " + elapsed + " 毫秒，任务仍未完成");
                    return false;  // 超时返回 false
                } else {
                    System.out.println("✅ 任务在 " + elapsed + " 毫秒后完成");
                    return true;
                }
                
            } catch (InterruptedException e) {
                System.out.println("⚠️ 等待过程被中断");
                e.printStackTrace();
                return false;
            }
        }
        
        return true;  // 任务已完成
    }
    
    /**
     * 完成任务并通知等待的线程
     */
    public synchronized void complete() {
        this.completed = true;
        System.out.println("🎉 任务已完成，通知所有等待的线程");
        notifyAll();  // 唤醒所有等待的线程
    }
    
    /**
     * 获取任务状态
     * @return 任务是否完成
     */
    public synchronized boolean isCompleted() {
        return completed;
    }
    
    /**
     * 主方法 - 演示带超时的 wait 方法
     */
    public static void main(String[] args) throws InterruptedException {
        System.out.println("╔═════════════════════════════════════════════════════════╗");
        System.out.println("║     演示 wait(long timeout) 方法 - 带超时的等待             ║");
        System.out.println("╚═════════════════════════════════════════════════════════╝\n");
        
        // ========== 场景 1：任务在超时前完成 ==========
        System.out.println("【场景 1】任务在超时前完成");
        System.out.println("────────────────────────────────────");
        Task task1 = new Task();
        
        // 创建等待线程
        Thread waiter1 = new Thread(() -> {
            boolean result = task1.waitForCompletion(3000);  // 等待 3 秒
            System.out.println("等待结果：" + (result ? "成功" : "失败") + "\n");
        }, "等待者 1");
        
        // 创建完成任务的线程（2 秒后完成）
        Thread completer1 = new Thread(() -> {
            try {
                Thread.sleep(2000);  // 模拟任务执行
                task1.complete();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "完成者 1");
        
        // 启动线程
        waiter1.start();
        completer1.start();
        
        // 等待线程完成
        waiter1.join();
        completer1.join();
        
        Thread.sleep(1000);  // 暂停一下
        
        // ========== 场景 2：任务超时未完成 ==========
        System.out.println("\n【场景 2】任务超时未完成");
        System.out.println("────────────────────────────────────");
        Task task2 = new Task();
        
        Thread waiter2 = new Thread(() -> {
            boolean result = task2.waitForCompletion(2000);  // 等待 2 秒
            System.out.println("等待结果：" + (result ? "成功" : "失败") + "\n");
        }, "等待者 2");
        
        // 不启动完成者线程，让任务永远不完成
        // ThreadEchoServer completer2 = new ThreadEchoServer(...)  // 不创建这个线程
        
        waiter2.start();
        waiter2.join();  // 等待超时
        
        Thread.sleep(1000);
        
        // ========== 场景 3：wait() vs wait(timeout) 对比 ==========
        System.out.println("\n【场景 3】wait() vs wait(timeout) 对比");
        System.out.println("────────────────────────────────────");
        System.out.println("wait() 方法：");
        System.out.println("  - 无限期等待，直到被 notify() 唤醒");
        System.out.println("  - 如果一直没有被唤醒，会永远等下去");
        System.out.println("  - 风险：可能导致程序卡死");
        System.out.println();
        System.out.println("wait(timeout) 方法：");
        System.out.println("  - 有限期等待，最多等待指定的毫秒数");
        System.out.println("  - 即使没有被 notify()，超时后也会自动醒来");
        System.out.println("  - 优点：避免无限期等待，更安全");
        System.out.println();
        
        // ========== 场景 4：实际应用示例 ==========
        System.out.println("\n【场景 4】实际应用示例");
        System.out.println("────────────────────────────────────");
        System.out.println("1. 网络请求超时：");
        System.out.println("   等待服务器响应，最多等待 30 秒");
        System.out.println();
        System.out.println("2. 数据库连接池：");
        System.out.println("   等待可用连接，最多等待 5 秒");
        System.out.println();
        System.out.println("3. 消息队列：");
        System.out.println("   等待新消息，最多等待 10 秒");
        System.out.println();
        System.out.println("4. 线程池任务：");
        System.out.println("   等待任务执行完成，最多等待 60 秒");
        System.out.println();
        
        System.out.println("╔═════════════════════════════════════════════════════════╗");
        System.out.println("║                    总结                                  ║");
        System.out.println("╚═════════════════════════════════════════════════════════╝");
        System.out.println("✅ wait(timeout) 比 wait() 更安全");
        System.out.println("✅ 可以防止程序因为无限等待而卡死");
        System.out.println("✅ 实际开发中应该优先使用带超时的版本");
    }
}
