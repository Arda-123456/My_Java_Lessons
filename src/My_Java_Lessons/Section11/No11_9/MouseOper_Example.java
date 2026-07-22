package My_Java_Lessons.Section11.No11_9;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * 鼠标事件示例
 * 演示如何使用 MouseAdapter 监听鼠标的各种操作，
 * 包括单击、按下、释放、移入、移出等事件。
 *
 * <p>支持的鼠标事件：
 * <ul>
 *   <li>mouseClicked  — 鼠标点击（按下+释放）</li>
 *   <li>mousePressed  — 鼠标按下</li>
 *   <li>mouseReleased — 鼠标释放</li>
 *   <li>mouseEntered  — 鼠标移入组件区域</li>
 *   <li>mouseExited   — 鼠标移出组件区域</li>
 * </ul>
 *
 * <p>鼠标按键判断：
 * <ul>
 *   <li>MouseEvent.BUTTON1 (1) — 左键</li>
 *   <li>MouseEvent.BUTTON2 (2) — 中键（滚轮按下）</li>
 *   <li>MouseEvent.BUTTON3 (3) — 右键</li>
 * </ul>
 */
public class MouseOper_Example extends JFrame {

    /**
     * 判断鼠标按键类型并打印到控制台。
     * MouseEvent.getButton() 返回值：
     * 1 = 左键，2 = 中键，3 = 右键
     *
     * @param e 鼠标事件对象
     */
    private void mouseOper(MouseEvent e) {
        int button = e.getButton();
        switch (button) {
            case MouseEvent.BUTTON1:
                System.out.println("左键点击 (Left Click)");
                break;
            case MouseEvent.BUTTON2:
                System.out.println("中键点击 (Middle Click)");
                break;
            case MouseEvent.BUTTON3:
                System.out.println("右键点击 (Right Click)");
                break;
            default:
                System.out.println("未知按键: " + button);
                break;
        }
    }

    /**
     * 构造函数：初始化窗口并添加鼠标事件监听。
     */
    public MouseOper_Example() {
        // 设置窗口标题
        setTitle("鼠标事件示例");
        // 设置窗口大小
        setSize(350, 200);
        // 设置窗口关闭时退出程序
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // 设置窗口居中显示
        setLocationRelativeTo(null);

        // 获取内容面板容器
        Container container = getContentPane();
        // 使用边界布局，标签居中放置
        container.setLayout(new BorderLayout());

        // 创建标签组件，初始文本居中
        JLabel label = new JLabel("请在此区域内操作鼠标", JLabel.CENTER);
        // 设置标签字体：微软雅黑，粗体，16 号字
        label.setFont(new Font("微软雅黑", Font.BOLD, 16));
        // 设置标签背景色，便于观察鼠标区域
        label.setBackground(new Color(230, 240, 255));
        // 必须设为不透明，背景色才会显示
        label.setOpaque(true);

        // 创建鼠标事件适配器，通过匿名内部类重写需要的事件方法
        label.addMouseListener(new MouseAdapter() {

            /**
             * 鼠标点击事件（按下后释放在同一点触发）
             */
            @Override
            public void mouseClicked(MouseEvent e) {
                // 更新标签文本，显示被点击
                label.setText("鼠标已点击 (Mouse Clicked)");

                // 调用方法判断按键类型
                mouseOper(e);

                // 打印连击次数（双击=2，三击=3...）
                int clickCount = e.getClickCount();
                System.out.println("连击次数: " + clickCount);
            }

            /**
             * 鼠标移入组件区域
             */
            @Override
            public void mouseEntered(MouseEvent e) {
                label.setText("鼠标已进入 (Mouse Entered)");
            }

            /**
             * 鼠标移出组件区域
             */
            @Override
            public void mouseExited(MouseEvent e) {
                label.setText("鼠标已离开 (Mouse Exited)");
            }

            /**
             * 鼠标按键按下时触发（不等待释放）
             */
            @Override
            public void mousePressed(MouseEvent e) {
                label.setText("鼠标已按下 (Mouse Pressed)");
            }

            /**
             * 鼠标按键释放时触发
             */
            @Override
            public void mouseReleased(MouseEvent e) {
                label.setText("鼠标已释放 (Mouse Released)");
            }
        });

        // 将标签添加到容器中央（铺满整个窗口，方便鼠标操作）
        container.add(label, BorderLayout.CENTER);

        // 显示窗口
        setVisible(true);
    }

    /**
     * 程序入口。
     * 使用 SwingUtilities.invokeLater 确保 GUI 创建在事件分发线程(EDT)中执行。
     *
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(MouseOper_Example::new);
    }
}