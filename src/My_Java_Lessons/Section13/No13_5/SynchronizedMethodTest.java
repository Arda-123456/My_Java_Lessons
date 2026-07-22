package My_Java_Lessons.Section13.No13_5;

/**
 * 同步方法演示 —— 银行账户取款（使用 synchronized 方法）
 *
 * 本类演示了 synchronized 修饰方法的用法，与 SynchronizedTest 中的同步代码块形成对比：
 * - 同步代码块：synchronized(this) { ... }  锁定指定代码段
 * - 同步方法：synchronized void method()     锁定整个方法体
 *
 * 同步方法的锁对象：
 * - 实例方法（非static）：锁对象是 this（当前对象）
 * - 静态方法（static）：锁对象是 类对象（如 SynchronizedMethodTest.class）
 *
 * 同步方法 vs 同步代码块：
 * | 对比项     | 同步方法                          | 同步代码块                        |
 * |-----------|----------------------------------|----------------------------------|
 * | 锁的范围   | 整个方法体                        | 仅代码块内的代码                  |
 * | 锁对象     | 实例方法→this，静态方法→类对象     | 可以是任意对象                    |
 * | 性能       | 锁粒度大，可能影响并发性能         | 锁粒度小，只锁定必要代码          |
 * | 使用场景   | 方法体较短，大部分代码都需要同步   | 方法体较长，只有少部分代码需要同步 |
 *
 * 场景说明：
 * 模拟多人在ATM机上同时从同一个银行账户取款，验证同步方法能否保证余额不为负数。
 */
public class SynchronizedMethodTest implements Runnable {
    private int balance = 500;    // 账户余额（共享资源）

    /**
     * 同步方法：使用 synchronized 修饰
     *
     * 等价于将整个方法体包裹在 synchronized(this) { ... } 中：
     * public void withdraw(int amount) {
     *     synchronized (this) {
     *         // 方法体内容
     *     }
     * }
     *
     * 当某个线程进入此方法时，会获取当前对象的锁，其他线程必须等待锁释放后才能进入。
     * 这保证了"检查余额"和"扣款"两个操作的原子性。
     */
    public synchronized void withdraw(int amount) {
        String threadName = Thread.currentThread().getName();

        // 模拟银行系统处理延迟（如数据库查询）
        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {
            System.out.println(threadName + " 被中断");
            return;
        }

        if (balance >= amount) {
            balance -= amount;
            System.out.println(threadName + " 取款 " + amount + " 元，剩余余额：" + balance + " 元");
        } else {
            System.out.println(threadName + " 取款失败！余额不足（当前余额：" + balance + "，请求：" + amount + "）");
        }
    }

    @Override
    public void run() {
        // 每个线程尝试取款200元
        withdraw(200);
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("===== 同步方法演示：银行账户取款 =====\n");
        System.out.println("账户初始余额：500 元，3人各取200元\n");

        SynchronizedMethodTest account = new SynchronizedMethodTest();

        // 3个人同时从同一个账户取款（每人取200元，总共600元 > 余额500元）
        Thread t1 = new Thread(account, "张三");
        Thread t2 = new Thread(account, "李四");
        Thread t3 = new Thread(account, "王五");

        t1.start();
        t2.start();
        t3.start();

        // 等待所有取款线程完成
        t1.join();
        t2.join();
        t3.join();

        System.out.println("\n===== 取款结束 =====");
        System.out.println("最终余额：" + account.balance + " 元");
        System.out.println("（由于synchronized保护，余额不会出现负数）");
    }
}
