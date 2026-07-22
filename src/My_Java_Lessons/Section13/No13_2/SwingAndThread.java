package My_Java_Lessons.Section13.No13_2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.net.URL;

/**
 * Swing与线程结合示例 —— 滚动标签动画
 *
 * 本类演示了如何在Swing中使用后台线程实现动画效果：
 * - 创建一个JFrame窗口，窗口中有一个JLabel标签
 * - 标签上显示图标和文字
 * - 后台线程每10毫秒更新标签的x坐标，实现标签从左到右滚动的动画效果
 * - 当标签滚动到窗口右边界时，重置到左侧，形成循环滚动
 *
 * 重要说明：
 * - Swing是单线程的，GUI组件的创建和更新应在事件派发线程(EDT)中执行
 * - SwingUtilities.invokeLater() 将GUI创建任务提交给EDT执行
 * - 本示例中后台线程直接操作GUI组件（简化写法），生产环境建议使用 SwingUtilities.invokeLater()
 *   或 javax.swing.Timer 来更新GUI
 */
public class SwingAndThread extends JFrame {
    private JLabel label = new JLabel("Hello world !");
    private Thread thread;

    // volatile 保证多线程间的可见性：
    // EDT线程和后台线程都会访问x，volatile确保一个线程的修改对另一个线程立即可见
    private volatile int x = 10;

    private Container container = getContentPane();

    /**
     * 滚动动画任务（实现Runnable接口）
     * 作为后台线程运行，不断更新标签的x坐标实现滚动效果
     */
    class Roll implements Runnable {
        @Override
        public void run() {
            while (x <= 500) {
                // 更新标签位置和大小（setBounds: x坐标, y坐标, 宽度, 高度）
                label.setBounds(x, 10, 200, 50);
                try {
                    Thread.sleep(10);    // 休眠10毫秒，控制动画速度
                } catch (InterruptedException e) {
                    // 线程被中断时退出循环（窗口关闭时会中断此线程）
                    System.out.println("滚动线程被中断，停止动画");
                    return;
                }
                x++;
                if (x >= 500)
                    x = 10;    // 到达右边界后重置到左侧，形成循环滚动
            }
        }
    }

    public SwingAndThread() {
        setBounds(300, 200, 500, 100);
        container.setLayout(null);    // 使用绝对布局（手动设置组件位置和大小）

        // ---- 加载并缩放图标 ----
        try {
            URL url = SwingAndThread.class.getResource("Icon.jpg");
            if (url != null) {
                ImageIcon originalIcon = new ImageIcon(url);

                // ⚠️ 图标大小兼容修复：
                // 原始图标可能很大（如1920x1080），直接显示会超出标签和窗口范围。
                // 使用 Image.getScaledInstance() 将图标缩放到标签的显示尺寸。
                // SMOOTH: 使用平滑缩放算法，画质较好（适合照片类图标）
                // 其他选项: SCALE_FAST（快速但粗糙）、SCALE_REPLICATE（像素复制）
                Image originalImage = originalIcon.getImage();
                Image scaledImage = originalImage.getScaledInstance(
                        40,     // 目标宽度（像素）
                        40,     // 目标高度（像素）
                        Image.SCALE_SMOOTH    // 平滑缩放算法
                );
                label.setIcon(new ImageIcon(scaledImage));
                System.out.println("图标加载成功，原始尺寸: "
                        + originalIcon.getIconWidth() + "x" + originalIcon.getIconHeight()
                        + "，缩放至: 40x40");
            } else {
                System.out.println("未找到图标文件 Icon.jpg，标签将只显示文字");
            }
        } catch (Exception e) {
            System.out.println("图标加载异常：" + e.getMessage());
            // 不再 return —— 即使没有图标，窗口仍正常显示（只显示文字标签）
        }

        // ---- 设置标签初始位置 ----
        label.setBounds(10, 10, 200, 50);

        // ---- 创建并启动滚动动画线程 ----
        thread = new Thread(new Roll(), "滚动动画线程");
        thread.start();

        // ---- 将标签添加到窗口并显示 ----
        container.add(label);
        setVisible(true);

        // ---- 窗口关闭时停止后台线程 ----
        // 默认 EXIT_ON_CLOSE 会退出JVM，但后台线程可能阻止JVM完全退出。
        // 添加窗口监听器，在窗口关闭时中断后台线程，确保程序完全退出。
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                thread.interrupt();    // 中断后台线程，使sleep()抛出InterruptedException
            }
        });
    }

    // 修复：原代码缺少 public 修饰符，JVM要求main方法必须是 public static void
    public static void main(String[] args) {
        // SwingUtilities.invokeLater() 将GUI创建任务提交给事件派发线程(EDT)执行
        // EDT（Event Dispatch ThreadEchoServer）是Swing专门用于处理GUI事件的线程
        // 所有Swing组件的创建和修改都应在EDT中执行，避免线程安全问题
        SwingUtilities.invokeLater(() -> {
            new SwingAndThread();
        });
    }
}
