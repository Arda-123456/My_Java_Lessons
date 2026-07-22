package My_Java_Lessons.Section13.No13_4;

public class SectionThirteen04 {
    /**
     * 13.4 操作线程的方法
     *
     * 操作线程有很多方法，这些方法都包含在 ThreadEchoServer 类中。这些方法可以使线程从某一种状态过渡到另一种状态，也可以使线程在某一种状态下进行某些操作。本
     * 节将讲解如何对线程执行休眠、加入、中断、等待和超时等待等操作。
     *
     *
     * ==============================================================================
     * 13.4.1 线程的休眠
     * ==============================================================================
     *
     * 能控制线程行为的方法之一就是调用sleep()方法，sleep()方法可以使得当前线程休眠一段指定的时间，线程休眠的时间以毫秒为单位。
     * sleep()方法的使用方法如下：
     *
     * public static void sleep(long millis) throws InterruptedException
     *
     * 其中，millis参数表示线程休眠的时间，单位为毫秒。sleep()方法会抛出InterruptedException异常，因此需要用try-catch捕获或在方法签名中
     * 声明throws InterruptedException。
     *
     * 使用示例：
     * try {
     *     ThreadEchoServer.sleep(1000);    // 让当前线程休眠1000毫秒，即1秒
     * } catch (InterruptedException e) {
     *     e.printStackTrace();
     * }
     *
     * 上述代码中，ThreadEchoServer.sleep(1000)会让当前线程休眠1000毫秒（1秒）。如果线程在休眠过程中被中断（即其他线程调用了该线程的interrupt()方法），
     * 那么线程会抛出InterruptedException异常，所以将sleep()方法放在try-catch块中。
     *
     * 注意：虽然使用了sleep()方法的线程会在指定时间后醒来，但并不能保证它醒来之后就会立即进入运行状态，只能保证它进入就绪状态（RUNNABLE）。
     * 线程醒来后还需要等待CPU时间片才能进入运行状态。
     *
     * 重要特性：sleep()方法在休眠期间不会释放已持有的锁。如果线程在synchronized方法或代码块中调用sleep()，其他线程仍然无法获取该锁。
     *
     *
     * ==============================================================================
     * 13.4.2 线程的加入
     * ==============================================================================
     *
     * 假设当前程序为多线程程序，并且存在一个线程T1，现在需要插入一个线程T2，并使得线程T2在线程T1之前执行完毕，即线程T1需要等待线程T2执行完毕
     * 之后才能继续执行。此时可以使用Thread类中的join()方法来实现。这就好比T1正在看电视，此时突然T2上门收物业管理费，T1需要支付完物业管理费并等
     * 待T2离开之后才能继续看电视。
     *
     * 当某个线程使用join()方法加入到另外一个线程时，调用join()方法的线程（即当前线程）会等待被join()的目标线程执行完毕之后才会继续执行。
     *
     * join()方法的常用重载形式：
     * - join()          等待该线程终止
     * - join(long millis)  等待该线程终止，最多等待指定毫秒数
     *
     *
     * ==============================================================================
     * 13.4.3 线程的中断
     * ==============================================================================
     *
     * 以往会使用stop()方法来中断线程，但stop()方法会强制线程终止，可能会导致线程正在处理的重要事务未完成，或者线程正在访问的重要数据未保存。因此，
     * 不推荐使用stop()方法来中断线程，JDK也已经废弃了stop()方法（JDK 1.2起@Deprecated，JDK 18起@Deprecated(forRemoval=true)）。
     *
     * 现在提倡两种中断线程的方式：
     *
     * 方式一：volatile boolean 标志位（适用于循环任务）
     * 在run()方法中使用while循环，循环条件为一个volatile boolean标记，当需要中断时设置标记为false。
     *
     * volatile关键字说明：
     * - volatile保证变量的可见性，即一个线程修改了volatile变量的值，其他线程能立即看到最新的值
     * - 不使用volatile时，线程可能读取到CPU缓存中的旧值，导致无法检测到标志位的变化
     * - volatile不保证原子性，对于复合操作（如 i++）仍需使用synchronized或AtomicInteger
     *
     * 方式二：ThreadEchoServer.interrupt() 中断机制（适用于阻塞中的线程）
     * - 调用 thread.interrupt() 会设置线程的中断标志位
     * - 如果线程正在 sleep()、wait() 或 join() 中阻塞，会抛出 InterruptedException
     * - 在 catch 块中处理中断逻辑（如终止循环、清理资源等）
     *
     *
     * ==============================================================================
     * 13.4.4 线程的等待和超时等待
     * ==============================================================================
     *
     * 线程的等待和超时等待可以通过wait()方法和sleep()方法来实现。wait()方法和sleep()方法都可以使得线程进入阻塞状态，但两者的使用场景不同。
     * wait()方法通常用于线程同步（线程间通信），而sleep()方法通常用于线程定时休眠。
     *
     * wait()方法与sleep()方法的区别：
     * | 对比项       | wait()                              | sleep()                      |
     * |-------------|-------------------------------------|------------------------------|
     * | 所属类       | Object类                            | Thread类                      |
     * | 是否释放锁   | ✅ 释放当前持有的锁                   | ❌ 不释放锁                    |
     * | 调用前提     | 必须在synchronized上下文中调用       | 可以在任意位置调用              |
     * | 唤醒方式     | notify()/notifyAll() 或超时          | 时间到期或 interrupt()        |
     * | 使用场景     | 线程间通信/协作                      | 线程定时休眠                  |
     *
     * wait()方法的使用方法如下：
     * public final void wait() throws InterruptedException
     *
     * 注意：wait()方法必须在synchronized方法或synchronized代码块中调用，因为wait()会释放当前持有的锁。
     * 如果不在synchronized上下文中调用wait()，会抛出IllegalMonitorStateException异常。
     *
     * sleep()方法的使用方法如下：
     * public static void sleep(long millis) throws InterruptedException
     *
     * 其中，millis参数表示线程休眠的时间，单位为毫秒。sleep()方法会抛出InterruptedException异常，因此需要用try-catch捕获或在方法签名中
     * 声明throws InterruptedException。
     */

    public static void main(String[] args) throws InterruptedException {
        // ======================================================================
        // 示例1：sleep() —— 倒计时
        // 说明：sleep()是静态方法，作用于当前正在执行的线程
        // ======================================================================
        System.out.println("===== 示例1：sleep() 倒计时 =====");
        for (int i = 3; i >= 1; i--) {
            System.out.println("倒计时：" + i);
            Thread.sleep(200);    // 每次休眠200毫秒（演示用，实际可设更长）
        }
        System.out.println("倒计时结束！\n");

        // ======================================================================
        // 示例2：join() —— 等待子线程执行完毕
        // 说明：t.join() 使调用者（主线程）等待线程 t 执行完毕
        // ======================================================================
        System.out.println("===== 示例2：join() 线程加入 =====");

        Thread worker = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println("  [Worker线程] 任务进度 " + i + "/3");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    return;    // 被中断时直接退出
                }
            }
            System.out.println("  [Worker线程] 任务完成！");
        }, "Worker线程");

        System.out.println("主线程：启动Worker线程...");
        worker.start();

        System.out.println("主线程：调用 worker.join()，等待Worker完成...");
        worker.join();    // 主线程在此阻塞，直到 worker 线程执行完毕

        System.out.println("主线程：Worker已完成，主线程继续执行\n");

        // ======================================================================
        // 示例3：interrupt() —— 中断阻塞中的线程
        // 说明：interrupt()不会强制终止线程，而是设置中断标志位。
        //       如果线程正在sleep()/wait()/join()中，会抛出InterruptedException。
        // ======================================================================
        System.out.println("===== 示例3：interrupt() 中断线程 =====");

        Thread sleeper = new Thread(() -> {
            try {
                System.out.println("  [Sleeper线程] 开始休眠5秒...");
                Thread.sleep(5000);    // 休眠5秒，但会被提前中断
                System.out.println("  [Sleeper线程] 自然醒来（不会执行到这里）");
            } catch (InterruptedException e) {
                // 线程在sleep()中被中断，进入此catch块
                System.out.println("  [Sleeper线程] 被中断！消息：" + e.getMessage());
            }
        }, "Sleeper线程");

        sleeper.start();
        Thread.sleep(200);    // 等待Sleeper线程进入sleep状态

        System.out.println("主线程：调用 sleeper.interrupt() 中断Sleeper线程");
        sleeper.interrupt();    // 中断Sleeper线程，使其从sleep()中抛出异常
        sleeper.join();         // 等待Sleeper线程处理完中断逻辑

        // ======================================================================
        // 示例4：volatile boolean 标志位 —— 优雅中断循环任务
        // 说明：通过标志位控制while循环的退出，是最常用的中断方式
        // ======================================================================
        System.out.println("\n===== 示例4：volatile boolean 标志位中断 =====");

        // CounterThread 是一个可中断的计数线程（定义在下方）
        CounterThread counter = new CounterThread("Counter线程");
        counter.start();

        Thread.sleep(350);    // 让Counter线程运行一段时间

        System.out.println("主线程：设置 running = false，请求Counter线程停止");
        counter.setRunning(false);    // 设置标志位为false，通知线程退出循环
        counter.join();               // 等待Counter线程执行完毕
    }
}

/**
 * 可中断的计数线程
 * 使用 volatile boolean 标志位控制线程退出
 */
class CounterThread extends Thread {
    // volatile 保证多线程间的可见性：
    // 当一个线程修改了 running 的值，其他线程能立即看到最新值
    private volatile boolean running = true;

    public CounterThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        int count = 0;
        while (running) {    // 循环条件为 volatile 变量，外部可随时修改为 false
            count++;
            System.out.println("  [" + getName() + "] 计数：" + count);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                break;    // 被中断时也退出循环
            }
        }
        System.out.println("  [" + getName() + "] 线程终止，最终计数：" + count);
    }

    public void setRunning(boolean running) {
        this.running = running;
    }
}
