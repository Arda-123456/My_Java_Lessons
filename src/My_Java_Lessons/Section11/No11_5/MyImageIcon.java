package My_Java_Lessons.Section11.No11_5;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

/**
 * ImageIcon 图像图标示例
 * 演示如何在 JLabel 中加载并显示图像，使用 ImageIcon 和 getResource 方法
 * 加载与类同目录下的图片资源。
 */
public class MyImageIcon extends JFrame {
    public MyImageIcon() {
        // 获取内容面板容器
        Container container = getContentPane();

        // 创建一个居中对齐的标签，显示文本
        JLabel jLabel = new JLabel("This is a JFrame Window.", JLabel.CENTER);

        // 获取与当前类同目录下的 icon.png 图片资源 URL
        URL url = MyImageIcon.class.getResource("icon.png");
        // 使用 URL 创建 ImageIcon 图标对象
        Icon icon = new ImageIcon(url);
        // 将图标设置到标签上
        jLabel.setIcon(icon);

        // 设置标签内内容水平居中对齐
        jLabel.setHorizontalAlignment(SwingConstants.CENTER);
        // 设置标签为不透明，使其背景色可见
        jLabel.setOpaque(true);

        // 将标签添加到主容器中
        container.add(jLabel);

        // 设置窗口标题
        setTitle("My ImageIcon");
        // 设置窗口大小（根据图片实际尺寸调整为合适大小）
        setSize(800, 600);
        // 设置窗口居中显示
        setLocationRelativeTo(null);
        // 显示窗口
        setVisible(true);
        // 设置窗口关闭时退出程序
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * 程序入口
     * 使用 SwingUtilities.invokeLater 确保 GUI 创建和更新在事件分发线程(EDT)中执行
     *
     * @param args 命令行参数
     */
    static void main(String[] args) {
        SwingUtilities.invokeLater(MyImageIcon::new);
    }
}
