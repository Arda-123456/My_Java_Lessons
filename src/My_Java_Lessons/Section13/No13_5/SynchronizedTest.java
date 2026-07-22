package My_Java_Lessons.Section13.No13_5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 线程同步演示 —— 火车票售票系统（使用synchronized同步代码块保护）
 *
 * 本类是 ThreadSafeTest 的修复版本，演示了如何使用 synchronized 同步代码块解决线程安全问题：
 * - 同样创建5个线程（模拟5个售票窗口），共享同一个实例
 * - 共享资源 num=10（模拟10张火车票）
 * - 使用 synchronized(this) 代码块保护"判断票数+售票"这段临界区代码
 *
 * 与 ThreadSafeTest 的对比：
 * - ThreadSafeTest（无同步）：多个窗口可能同时售出同一张票，票数出现负数
 * - SynchronizedTest（有同步）：每个窗口依次售票，票数严格递减，不会出现负数或重复
 *
 * synchronized 同步代码块原理：
 * - synchronized(this) 以当前对象作为锁对象
 * - 同一时刻只有一个线程能进入 synchronized 代码块（获得锁的线程执行，其他线程等待）
 * - 线程进入代码块时获取锁，执行完毕或抛出异常时自动释放锁
 * - 保证了"判断 num>0"和"执行 num--"两个操作的原子性
 */
public class SynchronizedTest implements Runnable {
    int num = 10;    // 共享资源：总票数

    // 售票记录（用于最终总结验证）
    // Collections.synchronizedList 保证多线程添加时的线程安全
    static List<String> soldTickets = Collections.synchronizedList(new ArrayList<>());

    @Override
    public void run() {
        while (true) {
            // synchronized 同步代码块：
            // this 作为锁对象 → 5个线程共享同一个 SynchronizedTest 实例
            // → 它们竞争同一把锁 → 同一时刻只有一个线程能进入代码块
            synchronized (this) {
                if (num > 0) {
                    try {
                        // sleep()在synchronized块内不会释放锁！
                        // 即使线程休眠，其他线程也无法进入此代码块，必须等待锁释放
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    // 由于整个代码块被synchronized保护，num--不会被其他线程打断
                    // "判断num>0"和"执行num--"成为了一个不可分割的原子操作
                    String record = String.format("  [%-10s] 售出票号: %3d （剩余: %3d）",
                            Thread.currentThread().getName(), num, num - 1);
                    System.out.println(record);
                    soldTickets.add(record);
                    num--;
                } else {
                    // 票已售完，退出循环
                    System.out.println("  [" + Thread.currentThread().getName() + "] 票已售完，窗口关闭");
                    break;
                }
            }
            // 线程离开synchronized代码块后自动释放锁，其他等待的线程可以获取锁进入
        }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║  线程同步演示 —— synchronized 同步代码块          ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.println("  总票数: 10张 | 窗口数: 5个 | synchronized(this) 保护");
        System.out.println("─────────────────────────────────────────────────");

        // 创建共享的Runnable实例（5个线程将共享这个实例的num变量和this锁）
        SynchronizedTest synchronizedTest = new SynchronizedTest();

        // 创建5个线程，模拟5个售票窗口（构造方法第二个参数设置线程名称）
        Thread thread1 = new Thread(synchronizedTest, "Window 1");
        Thread thread2 = new Thread(synchronizedTest, "Window 2");
        Thread thread3 = new Thread(synchronizedTest, "Window 3");
        Thread thread4 = new Thread(synchronizedTest, "Window 4");
        Thread thread5 = new Thread(synchronizedTest, "Window 5");

        // 启动5个窗口线程
        thread1.start();
        thread2.start();
        thread3.start();
        thread4.start();
        thread5.start();

        // 等待所有窗口线程执行完毕
        thread1.join();
        thread2.join();
        thread3.join();
        thread4.join();
        thread5.join();

        // 打印结果总结
        System.out.println("─────────────────────────────────────────────────");
        System.out.println("  售票总结:");
        System.out.println("  - 总售票数: " + soldTickets.size() + " 张");
        System.out.println("  - 最终剩余: " + synchronizedTest.num + " 张");
        System.out.println("  ✓ 每张票只售出一次（无重复）");
        System.out.println("  ✓ 票号严格递减（无负数）");
        System.out.println("  → 这就是 synchronized 同步保护的效果");
    }
}
