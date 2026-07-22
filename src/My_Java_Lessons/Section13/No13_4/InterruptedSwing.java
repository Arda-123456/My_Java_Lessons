package My_Java_Lessons.Section13.No13_4;

import javax.swing.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * interrupt()中断线程演示 —— 进度条动画
 *
 * 本类演示了使用interrupt()方法中断一个正在sleep()的线程：
 * - 创建一个带进度条的JFrame窗口
 * - 后台线程每100毫秒更新一次进度条值
 * - 当进度达到50时，线程自我中断（调用自身的interrupt()方法）
 * - 由于线程正在sleep()中，interrupt()会抛出InterruptedException
 * - 在catch块中break退出循环，线程自然结束
 *
 * 关键点：
 * - 本示例中线程是"自我中断"（在run()中调用thread.interrupt()）
 * - 实际开发中，通常是由另一个线程调用目标线程的interrupt()方法
 * - 无论哪种方式，正在sleep()的线程都会收到InterruptedException
 */
public class InterruptedSwing extends JFrame {
    private Thread thread;

    public InterruptedSwing() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);

        // ---- 创建进度条 ----
        final JProgressBar progressBar = new JProgressBar();

        // Bug修复：原代码未设置进度条范围，count超过100后进度条显示溢出
        // 修复：设置最小值0、最大值100，进度条显示范围明确
        progressBar.setMinimum(0);
        progressBar.setMaximum(100);

        progressBar.setStringPainted(true);    // 在进度条上显示百分比文字
        getContentPane().add(progressBar);

        // ---- 创建后台线程，模拟进度更新 ----
        thread = new Thread(new Runnable() {
            int count = 0;    // 进度计数器

            @Override
            public void run() {
                while (true) {
                    count++;
                    // 更新进度条值（count超过maximum后，进度条保持满格显示）
                    progressBar.setValue(Math.min(count, progressBar.getMaximum()));

                    try {
                        // 当进度达到50时，线程自我中断
                        // 注意：实际开发中通常由外部线程中断，这里是为了演示
                        if (count == 50) {
                            System.out.println("进度达到50，请求自我中断...");
                            thread.interrupt();    // 设置中断标志位
                        }

                        // sleep(100) 使线程进入TIMED_WAITING状态
                        // 如果中断标志已设置，sleep()会立即抛出InterruptedException
                        Thread.sleep(100);

                    } catch (InterruptedException e) {
                        // 线程在sleep()中被中断，进入此catch块
                        System.out.println("线程被中断！当前进度：" + count);
                        break;    // 退出循环，线程自然结束
                    }
                }
                System.out.println("进度线程已结束，最终进度：" + count);
            }
        }, "进度线程");

        thread.start();    // 启动进度线程
        setVisible(true);  // 显示窗口

        // 窗口关闭时中断后台线程
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                if (thread != null && thread.isAlive()) {
                    thread.interrupt();
                }
            }
        });
    }

    public static void main(String[] args) {
        // SwingUtilities.invokeLater() 确保GUI在事件派发线程(EDT)中创建
        SwingUtilities.invokeLater(() -> new InterruptedSwing());
    }
}
