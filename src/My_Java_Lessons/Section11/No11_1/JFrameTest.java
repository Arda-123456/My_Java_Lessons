package My_Java_Lessons.Section11.No11_1;

import java.awt.*;                      // 导入 awt 包（Container、Color 等类）
import javax.swing.*;                   // 导入 swing 包（JFrame、JLabel 等类）

/**
 * JFrame 示例：继承 JFrame 创建自定义窗口
 * <p>
 * 本例演示了两种创建 JFrame 窗口的方式：
 * 1. 继承 JFrame 类，在子类中定义创建窗口的方法
 * 2. 在方法内部创建 JFrame 对象（本例采用此方式）
 * <p>
 * 注意：虽然本类继承了 JFrame，但 CreateJFrame 方法内部又 new 了一个 JFrame 对象，
 * 这意味着本类本身并没有作为窗口使用，而是通过新创建的 JFrame 对象来展示。
 * 更常见的做法是直接使用 this（即继承的 JFrame 本身）来设置窗口属性。
 */
public class JFrameTest extends JFrame {                                // 继承 JFrame，使本类具有窗口的能力

    /**
     * 创建一个 JFrame 窗口
     * @param title 窗口标题
     */
    public void CreateJFrame(String title) {
        // 第1步：创建 JFrame 对象，并指定窗口标题
        JFrame frame = new JFrame(title);

        // 第2步：获取窗口的内容面板（Content Pane）
        // JFrame 本身不能直接添加组件，组件必须添加到 Content Pane 上
        // frame.add(comp) 实际上等价于 frame.getContentPane().add(comp)
        Container container = frame.getContentPane();

        // 第3步：创建一个文本标签，显示在窗口中央
        JLabel label = new JLabel("Hello,This is JFrame!");

        // 设置标签文字水平居中对齐
        // JLabel 的对齐常量：LEFT / CENTER / RIGHT / LEADING / TRAILING
        label.setHorizontalAlignment(JLabel.CENTER);

        // 第4步：将标签添加到内容面板中
        // 由于 Content Pane 默认使用 BorderLayout，不指定位置则添加到 CENTER 区域
        container.add(label);

        // 设置内容面板背景色为白色
        container.setBackground(Color.WHITE);

        // 第5步：设置窗口可见（必须在所有设置完成后调用，否则窗口不会显示）
        // JFrame 默认是隐藏的，必须调用 setVisible(true) 才能显示
        frame.setVisible(true);

        // 第6步：设置窗口大小（宽度 1024 像素，高度 768 像素）
        frame.setSize(1024, 768);

        // 第7步：设置窗口关闭操作
        // EXIT_ON_CLOSE：关闭窗口时退出整个程序（System.exit(0)）
        // 其他选项：HIDE_ON_CLOSE（隐藏）、DISPOSE_ON_CLOSE（释放资源）、DO_NOTHING_ON_CLOSE（不操作）
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    }

    /**
     * 程序入口
     * <p>
     * 使用 SwingUtilities.invokeLater() 确保在事件分发线程（EDT）上创建 GUI。
     * Swing 是单线程的 GUI 框架，所有 GUI 操作都应该在 EDT 上执行，
     * 否则可能出现界面闪烁、组件显示异常等线程安全问题。
     */
    static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // 创建 JFrameTest 对象，并调用 CreateJFrame 方法创建窗口
            new JFrameTest().CreateJFrame("JFrame Test");
        });
    }

}
