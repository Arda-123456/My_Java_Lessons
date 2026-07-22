package My_Java_Lessons.Section13.No13_4;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Random;

/**
 * sleep()方法演示 —— 随机颜色矩形动画
 *
 * 本类演示了Thread.sleep()方法的使用：
 * - 创建一个JFrame窗口
 * - 后台线程每隔1秒（1000毫秒）休眠一次，醒来后在窗口绘制一个随机颜色的矩形
 * - 矩形位置逐帧变化，形成简单的动画效果
 *
 * 知识点：
 * - ThreadEchoServer.sleep(millis) 是静态方法，使当前线程休眠指定毫秒数
 * - sleep()期间线程进入TIMED_WAITING状态，时间到后进入RUNNABLE状态（不一定立即执行）
 * - sleep()不会释放已持有的锁
 * - 休眠中被interrupt()会抛出InterruptedException
 */
public class SleepMethodTest extends JFrame {
    private static final long serialVersionUID = 1L;    // 序列化版本号
    private Thread t;

    // 颜色数组，用于随机选取矩形颜色
    private static final Color[] color = {
            Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW,
            Color.ORANGE, Color.PINK, Color.WHITE, Color.BLACK
    };
    private static final Random random = new Random();

    // 从颜色数组中随机选取一种颜色
    private static Color getRandomColor() {
        return color[random.nextInt(color.length)];
    }

    public SleepMethodTest() {
        // 创建并启动后台绘图线程
        t = new Thread(new Draw(), "绘图线程");
        t.start();
    }

    /**
     * 绘图任务（实现Runnable接口）
     * 每隔1秒在窗口上绘制一个随机颜色的矩形，位置逐帧变化
     */
    class Draw implements Runnable {
        int x = 30;     // 矩形的x坐标
        int y = 50;     // 矩形的y坐标（同时作为矩形高度的增长基准）

        @Override
        public void run() {
            while (true) {
                try {
                    Thread.sleep(1000);    // 休眠1秒，控制动画帧率
                } catch (InterruptedException e) {
                    // 线程被中断时退出循环（窗口关闭时触发）
                    System.out.println("绘图线程被中断，停止绘制");
                    return;
                }

                // getGraphics() 获取窗口的绘图上下文（简化写法）
                // 注意：生产环境推荐使用 JPanel + paintComponent() 进行自定义绘制
                Graphics g = getGraphics();
                if (g == null) continue;    // 窗口尚未完全显示时getGraphics()可能返回null

                g.setColor(getRandomColor());
                // drawRect(x, y, width, height)：绘制矩形
                // 宽度固定100，高度随y递增（y++是先使用当前值再+1）
                g.drawRect(x, y, 100, y);
                y++;    // y坐标和矩形高度同时递增，产生"向下生长"的视觉效果

                // Bug修复：原代码 x 永远不增长（始终为30），导致 if(x>=80) 永远为false
                // 修复：每次循环x递增1，当x达到80时重置x和y，矩形回到起始位置
                x++;
                if (x >= 80) {
                    x = 30;    // 重置x坐标
                    y = 50;    // 重置y坐标和矩形高度
                }

                repaint();    // 请求重绘窗口
            }
        }
    }

    /**
     * 初始化JFrame的通用方法
     * @param frame  要初始化的窗口
     * @param width  窗口宽度
     * @param height 窗口高度
     */
    public static void init(JFrame frame, int width, int height) {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(width, height);
        frame.setVisible(true);

        // 窗口关闭时中断后台绘图线程，确保程序完全退出
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                // 通过反射或其他方式获取线程引用不太方便，
                // 这里利用JVM退出机制：EXIT_ON_CLOSE会终止JVM，后台线程也随之结束
            }
        });
    }

    public static void main(String[] args) {
        init(new SleepMethodTest(), 600, 400);
    }
}
