package My_Java_Lessons.Section11.No11_9;

import javax.swing.*;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

/**
 * 窗体事件示例
 * 演示如何使用 WindowListener 接口监听 JFrame 窗体的各种生命周期事件。
 *
 * <p>WindowListener 接口定义了 7 个事件方法：
 * <ul>
 *   <li>windowOpened       — 窗口首次打开时触发（仅一次）</li>
 *   <li>windowClosing      — 用户点击关闭按钮时触发（可在此处做关闭确认）</li>
 *   <li>windowClosed       — 窗口已关闭后触发（需配合 DISPOSE_ON_CLOSE）</li>
 *   <li>windowIconified    — 窗口最小化时触发</li>
 *   <li>windowDeiconified  — 窗口从最小化恢复时触发</li>
 *   <li>windowActivated    — 窗口获得焦点（成为活动窗口）时触发</li>
 *   <li>windowDeactivated  — 窗口失去焦点时触发</li>
 * </ul>
 *
 * <p>与 WindowAdapter 的区别：
 * <ul>
 *   <li>WindowListener — 接口，必须实现全部 7 个方法</li>
 *   <li>WindowAdapter  — 抽象类，只需重写需要的方法，更简洁</li>
 * </ul>
 */
public class WindowListener_Example extends JFrame {

    /**
     * 构造函数：初始化窗口并注册窗体事件监听器。
     */
    public WindowListener_Example() {
        // 调用父类 JFrame 的构造函数
        super();

        // 设置窗口标题
        setTitle("窗体事件监听示例");
        // 设置窗口大小
        setSize(400, 300);
        // 设置窗口居中显示
        setLocationRelativeTo(null);
        // 设置关闭操作为销毁窗口（触发 windowClosed 事件）
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // 注册自定义的窗体事件监听器
        addWindowListener(new MyWindowListener());

        // 显示窗口
        setVisible(true);
    }

    /**
     * 自定义窗体事件监听器（内部类）
     * 实现 WindowListener 接口，在控制台打印每个窗体事件的发生时机。
     *
     * <p>各事件触发顺序示例：
     * <pre>
     * 启动窗口:   windowOpened → windowActivated
     * 最小化:     windowIconified → windowDeactivated
     * 恢复:       windowDeiconified → windowActivated
     * 切换窗口:   windowDeactivated → windowActivated
     * 关闭窗口:   windowClosing → windowClosed
     * </pre>
     */
    private class MyWindowListener implements WindowListener {

        /**
         * 窗口首次打开时触发（仅触发一次）。
         */
        @Override
        public void windowOpened(WindowEvent e) {
            System.out.println("【打开】窗口已打开 (windowOpened)");
        }

        /**
         * 用户点击关闭按钮时触发。
         * 可在此处弹出确认对话框，询问用户是否真的要关闭。
         */
        @Override
        public void windowClosing(WindowEvent e) {
            System.out.println("【关闭中】窗口正在关闭 (windowClosing)");
        }

        /**
         * 窗口已关闭后触发。
         * 注意：只有当 setDefaultCloseOperation 设为 DISPOSE_ON_CLOSE 时才会触发此事件。
         * 如果设为 EXIT_ON_CLOSE，程序直接退出，不会触发此事件。
         */
        @Override
        public void windowClosed(WindowEvent e) {
            System.out.println("【已关闭】窗口已关闭 (windowClosed)");
        }

        /**
         * 窗口最小化（图标化）时触发。
         */
        @Override
        public void windowIconified(WindowEvent e) {
            System.out.println("【最小化】窗口已最小化 (windowIconified)");
        }

        /**
         * 窗口从最小化状态恢复时触发。
         */
        @Override
        public void windowDeiconified(WindowEvent e) {
            System.out.println("【恢复】窗口已恢复 (windowDeiconified)");
        }

        /**
         * 窗口获得焦点（成为活动窗口）时触发。
         * 例如：从其他窗口切回本窗口时触发。
         */
        @Override
        public void windowActivated(WindowEvent e) {
            System.out.println("【激活】窗口获得焦点 (windowActivated)");
        }

        /**
         * 窗口失去焦点时触发。
         * 例如：切换到其他窗口时触发。
         */
        @Override
        public void windowDeactivated(WindowEvent e) {
            System.out.println("【失焦】窗口失去焦点 (windowDeactivated)");
        }
    }

    /**
     * 程序入口。
     * 使用 SwingUtilities.invokeLater 确保 GUI 在事件分发线程(EDT)中创建。
     *
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(WindowListener_Example::new);
    }
}