package My_Java_Lessons.Section11.No11_9;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * 简单事件处理示例
 * 演示两种为按钮添加事件监听器的方式：
 * 1. Lambda 表达式（当前使用）
 * 2. 内部类实现 ActionListener 接口（备选方案）
 */
public class SimpleEvent extends JFrame {
    private final JButton button = new JButton("Click Me");

    public SimpleEvent() {
        // 设置窗口标题
        setTitle("简单事件处理");
        // 设置窗口大小
        setSize(300, 200);
        // 设置窗口关闭时退出程序
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // 设置窗口居中显示
        setLocationRelativeTo(null);
        // 使用空布局，支持绝对定位
        setLayout(null);

        // 获取内容面板容器
        Container container = getContentPane();

        // 将按钮添加到容器中
        container.add(button);
        // 设置按钮位置和大小：x=100, y=50, 宽=100, 高=30
        button.setBounds(100, 50, 100, 30);

        // 使用 Lambda 表达式为按钮添加点击事件监听器（简洁写法）
        button.addActionListener(e -> JOptionPane.showMessageDialog(this, "Clicked!"));

        // 显示窗口
        setVisible(true);
    }

    /**
     * 内部类：实现 ActionListener 接口的事件监听器（传统写法）
     * 备选方案，功能与 Lambda 表达式完全相同
     * 使用方式：将上面 Lambda 的 addActionListener 替换为：
     * button.addActionListener(new JButtonActionListener());
     */
    class JButtonActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JOptionPane.showMessageDialog(SimpleEvent.this, "Clicked!");
        }
    }

    /**
     * 程序入口
     * 使用 SwingUtilities.invokeLater 确保 GUI 创建和更新在事件分发线程(EDT)中执行
     *
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(SimpleEvent::new);
    }
}