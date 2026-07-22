package My_Java_Lessons.Section11.No11_4;

import javax.swing.*;
import java.awt.*;

/**
 * JPanel 面板嵌套布局示例
 * 演示如何在 JFrame 中使用多个 JPanel 面板，并为每个面板设置不同的布局管理器，
 * 实现复杂的嵌套布局效果。
 */
public class JPanelTest extends JFrame {
    /**
     * 构造函数：初始化窗口及嵌套面板布局
     */
    public JPanelTest() {
        // 获取内容面板容器
        Container container = getContentPane();
        // 设置主容器布局为 2 行 1 列的网格布局，间距为 10 像素
        container.setLayout(new GridLayout(2, 1, 10, 10));

        // 创建四个子面板，分别使用不同的布局管理器
        JPanel panel1 = new JPanel(new GridLayout(1, 1, 10, 10));  // 网格布局
        JPanel panel2 = new JPanel(new BorderLayout());             // 边界布局
        JPanel panel3 = new JPanel(new FlowLayout());               // 流式布局
        JPanel panel4 = new JPanel(new GridLayout(2, 1, 10, 10));   // 网格布局

        // 为每个面板设置带标题的边框，便于区分
        panel1.setBorder(BorderFactory.createTitledBorder("Panel 1"));
        panel2.setBorder(BorderFactory.createTitledBorder("Panel 2"));
        panel3.setBorder(BorderFactory.createTitledBorder("Panel 3"));
        panel4.setBorder(BorderFactory.createTitledBorder("Panel 4"));

        // 向 Panel 1 添加 3 个按钮
        panel1.add(new JButton("Button 1"));
        panel1.add(new JButton("Button 2"));
        panel1.add(new JButton("Button 3"));

        // 向 Panel 2 的五个方位各添加一个按钮
        panel2.add(new JButton("Button 2"), BorderLayout.CENTER);
        panel2.add(new JButton("Button 1"), BorderLayout.NORTH);
        panel2.add(new JButton("Button 3"), BorderLayout.SOUTH);
        panel2.add(new JButton("Button 4"), BorderLayout.EAST);
        panel2.add(new JButton("Button 5"), BorderLayout.WEST);

        // 向 Panel 3 添加 9 个按钮，按流式布局排列
        for (int i = 1; i <= 9; i++)
            panel3.add(new JButton("Button " + i));

        // 向 Panel 4 添加 3 个按钮
        panel4.add(new JButton("Button 1"));
        panel4.add(new JButton("Button 2"));
        panel4.add(new JButton("Button 3"));

        // 将四个子面板添加到主容器中
        container.add(panel1);
        container.add(panel2);
        container.add(panel3);
        container.add(panel4);

        // 设置窗口标题
        setTitle("JPanel Test");
        // 设置窗口大小
        setSize(1024, 768);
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
    public static void main(String[] args) {
        SwingUtilities.invokeLater(JPanelTest::new);
    }
}
