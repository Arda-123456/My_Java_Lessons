package My_Java_Lessons.Section13.No13_5;

/**
 * 线程安全演示 —— 火车票售票系统（无同步保护）
 *
 * 本类演示了多线程操作共享资源时，没有线程同步保护会出现的问题：
 * - 创建5个线程（模拟5个售票窗口），共享同一个ThreadSafeTest实例
 * - 共享资源 num=10（模拟10张火车票）
 * - 每个线程循环检查 num>0，如果大于0则售出一张票（num--）
 *
 * 预期问题（线程不安全）：
 * - 多个线程可能同时通过 if(num>0) 的判断，然后都执行 num--
 * - 导致"重复售票"（同一张票卖给多个窗口）或"票数为负数"
 * - 例如：num=1 时，5个线程同时判断 num>0 为true，5个线程都执行 num--，票数变为-4
 *
 * 解决方案：使用 synchronized 关键字保护共享代码（见 SynchronizedTest.java）
 */
public class ThreadSafeTest implements Runnable {
    int num = 10;    // 共享资源：总票数（5个线程同时操作此变量）

    @Override
    public void run() {
        while (true) {
            if (num > 0) {
                try {
                    // 模拟售票过程中的短暂延迟（如数据库查询、网络请求等）
                    // 这个sleep()会放大线程安全问题：
                    // 线程A判断num>0后休眠，线程B也判断num>0后休眠...
                    // 多个线程都"认为"还有票，醒来后都执行num--
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                // num-- 是"先使用当前值再减1"（后减运算符）
                // 所以打印的是减之前的值，num本身减1
                // 注意：num-- 不是原子操作（读取→计算→写回，三步可能被其他线程打断）
                System.out.printf("  [%-10s] 售出票号: %3d （剩余: %3d）%n",
                        Thread.currentThread().getName(), num, num - 1);
                num--;
            }
            // 当num<=0时，线程不会退出循环，而是继续空转（while(true)）
            // 实际开发中应在此处添加break退出循环
        }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║    线程安全演示 —— 无同步保护（反面教材）           ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.println("  总票数: 10张 | 窗口数: 5个 | 无 synchronized 保护");
        System.out.println("─────────────────────────────────────────────────");

        // 创建共享的Runnable实例（5个线程将共享这个实例的num变量）
        ThreadSafeTest threadSafeTest = new ThreadSafeTest();

        // 创建5个线程，模拟5个售票窗口
        Thread thread1 = new Thread(threadSafeTest, "Window 1");
        Thread thread2 = new Thread(threadSafeTest, "Window 2");
        Thread thread3 = new Thread(threadSafeTest, "Window 3");
        Thread thread4 = new Thread(threadSafeTest, "Window 4");
        Thread thread5 = new Thread(threadSafeTest, "Window 5");

        // 启动5个窗口线程，它们将并发执行run()方法，竞争访问共享的num
        thread1.start();
        thread2.start();
        thread3.start();
        thread4.start();
        thread5.start();

        // 等待足够时间让售票完成（10张票 × 100ms/张 + 缓冲时间）
        Thread.sleep(2000);

        // 打印结果总结
        System.out.println("─────────────────────────────────────────────────");
        System.out.println("  最终剩余票数: " + threadSafeTest.num);
        System.out.println("  ⚠ 观察上方输出：");
        System.out.println("    - 是否出现了负数票号？");
        System.out.println("    - 是否有多个窗口售出同一张票（票号重复）？");
        System.out.println("  → 这就是\"线程不安全\"的典型表现");
        System.out.println("  → 解决方案：使用 synchronized（见 SynchronizedTest.java）");

        System.exit(0);    // 终止JVM（因为 while(true) 线程不会自动退出）
    }
}
