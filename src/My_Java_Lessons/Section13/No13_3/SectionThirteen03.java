package My_Java_Lessons.Section13.No13_3;

public class SectionThirteen03 {
    /**
     * 13.3 线程的生命周期
     *
     * 线程具有生命周期，从创建到终止会经历多种状态。教材中描述了五种状态：出生状态、就绪状态、运行状态、阻塞状态（包括暂停、等待和超时等待）和
     * 死亡状态。
     *
     *
     * ==============================================================================
     * Java ThreadEchoServer.State 枚举（6种状态）
     * ==============================================================================
     *
     * 注意：教材描述的是经典的"五状态模型"，而Java的Thread.State枚举实际定义了6种状态，这是更精确的划分：
     *
     * | ThreadEchoServer.State 枚举值 | 含义                 | 对应教材术语 |
     * |--------------------|----------------------|-------------|
     * | NEW                | 线程已创建但尚未启动    | 出生状态     |
     * | RUNNABLE           | 线程正在运行或等待CPU调度 | 就绪+运行   |
     * | BLOCKED            | 线程等待获取监视器锁    | 阻塞状态     |
     * | WAITING            | 线程无限期等待          | 等待状态     |
     * | TIMED_WAITING      | 线程限时等待            | 超时等待状态 |
     * | TERMINATED         | 线程已执行完毕          | 死亡状态     |
     *
     * 说明：教材将"就绪"和"运行"分为两个状态，Java将其合并为RUNNABLE（因为Java无法区分线程是在运行还是在等待CPU时间片）。
     * 同时，Java将阻塞细分为BLOCKED、WAITING、TIMED_WAITING三种，更加精确。
     *
     *
     * ==============================================================================
     * 状态转换说明
     * ==============================================================================
     *
     * - 调用 start() 方法：NEW → RUNNABLE
     * - 获取到CPU时间片：RUNNABLE → 正在执行
     * - 调用 sleep(millis)：RUNNABLE → TIMED_WAITING（到时间后自动恢复）
     * - 调用 wait()：RUNNABLE → WAITING（需要被 notify()/notifyAll() 唤醒）
     * - 调用 join()：当前线程 → WAITING（等待目标线程终止）
     * - 调用 yield()：RUNNABLE → RUNNABLE（让出CPU，但仍处于RUNNABLE）
     * - 等待 synchronized 锁：RUNNABLE → BLOCKED（获取到锁后恢复）
     * - run() 方法执行完毕：→ TERMINATED
     *
     *
     * ==============================================================================
     * ⚠️ 关于 stop() 方法的废弃警告
     * ==============================================================================
     *
     * 教材中提到"当线程调用stop()方法时，线程进入死亡状态"。
     *
     * ⚠️ stop()方法自JDK 1.2起就被标记为@Deprecated，JDK 18起标记为@Deprecated(forRemoval=true)。
     * 原因：stop()会强制终止线程并释放其持有的所有监视器锁，可能导致数据不一致或对象状态损坏。
     * 不应在任何新代码中使用stop()方法。
     *
     * 替代方案：
     * - 使用 volatile boolean 标志位控制线程退出（教材13.4.3有涉及）
     * - 使用 ThreadEchoServer.interrupt() 中断机制
     */

    public static void main(String[] args) throws InterruptedException {
        // ======================================================================
        // 示例：观察线程生命周期各状态（ThreadEchoServer.State枚举的6种状态）
        // ======================================================================
        System.out.println("===== 线程生命周期状态演示 =====\n");

        // 用于演示 WAITING 状态的锁对象
        final Object lock = new Object();

        Thread demo = new Thread(() -> {
            try {
                // 在 run() 中先休眠，让主线程能观察到 TIMED_WAITING 状态
                Thread.sleep(500);

                // 然后进入 WAITING 状态（在 synchronized 块中调用 wait()）
                synchronized (lock) {
                    lock.wait();    // wait() 必须在 synchronized 上下文中调用
                }
            } catch (InterruptedException e) {
                System.out.println("线程被中断：" + e.getMessage());
            }
        }, "Demo线程");

        // 1. NEW 状态：线程已创建但尚未调用 start()
        System.out.println("1. start()前 → " + demo.getState());        // NEW

        // 2. 启动线程
        demo.start();

        // 3. RUNNABLE 状态：线程已启动，正在执行或等待CPU时间片
        // 这里可能观察到 RUNNABLE 或 TIMED_WAITING（取决于执行速度）
        Thread.sleep(10);    // 短暂等待，确保线程已进入 run()
        System.out.println("2. start()后 → " + demo.getState());        // RUNNABLE 或 TIMED_WAITING

        // 4. TIMED_WAITING 状态：线程正在 sleep(500) 中
        Thread.sleep(50);    // 等待线程进入 sleep
        System.out.println("3. sleep()中 → " + demo.getState());        // TIMED_WAITING

        // 5. WAITING 状态：等待 sleep 结束后进入 wait()
        Thread.sleep(600);   // 等待 sleep(500) 结束，线程进入 wait()
        System.out.println("4. wait()中  → " + demo.getState());        // WAITING

        // 6. 唤醒线程，让其执行完毕
        synchronized (lock) {
            lock.notify();   // 唤醒正在 wait() 的线程
        }

        // 7. TERMINATED 状态：线程执行完毕
        demo.join();         // 等待 demo 线程执行完毕
        System.out.println("5. 执行完毕后 → " + demo.getState());       // TERMINATED

        // 总结
        System.out.println("\n===== 生命周期总结 =====");
        System.out.println("NEW → RUNNABLE → TIMED_WAITING → WAITING → TERMINATED");
        System.out.println("（BLOCKED 状态在等待 synchronized 锁时出现，此处未演示）");
    }
}
