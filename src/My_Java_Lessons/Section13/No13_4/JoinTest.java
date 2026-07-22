package My_Java_Lessons.Section13.No13_4;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * join()方法演示 —— 双进度条
 *
 * 本类演示了Thread.join()方法的使用：
 * - 创建两个进度条（progressBar_1 和 progressBar_2），分别由线程 t1 和 t2 驱动
 * - t1 在进度达到20时调用 t2.join()，等待 t2 执行完毕后再继续
 * - 这演示了"线程加入"的概念：调用者线程（t1）会阻塞，直到目标线程（t2）终止
 *
 * join()方法说明：
 * - t2.join()：调用者（当前线程）等待t2线程执行完毕后才会继续执行
 * - join()使当前线程进入WAITING状态，直到目标线程TERMINATED
 * - join(long millis)：最多等待指定毫秒数
 */
public class JoinTest extends JFrame {
    private static final long serialVersionUID = 1L;
    private Thread t1, t2;

    final JProgressBar progressBar_1 = new JProgressBar();
    final JProgressBar progressBar_2 = new JProgressBar();

    public JoinTest() {
        super();
        setTitle("Join 线程加入演示");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 120);

        // 设置进度条范围（Bug修复：原代码未设置范围，count超过100后溢出）
        progressBar_1.setMinimum(0);
        progressBar_1.setMaximum(100);
        progressBar_2.setMinimum(0);
        progressBar_2.setMaximum(100);

        progressBar_1.setStringPainted(true);
        progressBar_2.setStringPainted(true);

        // 使用BorderLayout将两个进度条分别放在窗口上方和下方
        getContentPane().add(progressBar_1, BorderLayout.NORTH);
        getContentPane().add(progressBar_2, BorderLayout.SOUTH);

        // ---- 创建线程 t2（先创建，但不立即启动） ----
        // t2 驱动 progressBar_2，从0到20后自动结束
        t2 = new Thread(new Runnable() {
            int count = 0;

            @Override
            public void run() {
                System.out.println("[t2] 线程启动");
                while (true) {
                    count++;
                    progressBar_2.setValue(count);
                    try {
                        Thread.sleep(50);    // 每50毫秒更新一次
                    } catch (InterruptedException e) {
                        System.out.println("[t2] 被中断");
                        break;
                    }
                    if (count >= 100) {
                        System.out.println("[t2] 进度达到100，线程结束");
                        break;    // t2 运行到 count=100 后结束
                    }
                }
            }
        }, "t2进度线程");

        // ---- 创建线程 t1 ----
        // t1 驱动 progressBar_1，当 count 达到20时调用 t2.join() 等待t2结束
        t1 = new Thread(new Runnable() {
            int count = 0;

            @Override
            public void run() {
                System.out.println("[t1] 线程启动");
                while (true) {
                    count++;
                    progressBar_1.setValue(count);
                    try {
                        Thread.sleep(50);    // 每50毫秒更新一次
                        if (count == 20) {
                            // ⚠️ 关键：t1在此调用t2.join()
                            // t1线程会阻塞（进入WAITING状态），直到t2执行完毕
                            System.out.println("[t1] 进度达到20，调用 t2.join() 等待t2完成...");

                            // Bug修复：原代码 t2 从未调用 start()，t2线程根本没启动
                            // 如果t2未启动就调用join()，join()会立即返回（因为线程不是alive状态）
                            // 修复：在构造方法末尾启动t2（见下方 t2.start()）
                            t2.join();
                            System.out.println("[t1] t2已完成，t1继续执行");
                        }
                    } catch (InterruptedException e) {
                        System.out.println("[t1] 被中断");
                        break;
                    }
                    if (count >= 100) {
                        System.out.println("[t1] 进度达到100，线程结束");
                        break;    // t1 运行到 count=100 后结束
                    }
                }
            }
        }, "t1进度线程");

        // ---- 启动两个线程 ----
        // 先启动t2，确保t1调用t2.join()时t2已经在运行
        // Bug修复：原代码缺少 t2.start()，t2线程从未启动
        t2.start();
        t1.start();

        setVisible(true);

        // 窗口关闭时中断所有后台线程
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                if (t1 != null && t1.isAlive()) t1.interrupt();
                if (t2 != null && t2.isAlive()) t2.interrupt();
            }
        });
    }

    // Bug修复：原代码 main 方法缺少 public 修饰符，且方法体为空
    // JVM要求入口方法必须是 public static void main(String[] args)
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new JoinTest());
    }
}
