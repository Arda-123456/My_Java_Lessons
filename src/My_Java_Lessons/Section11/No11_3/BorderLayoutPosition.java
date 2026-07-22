package My_Java_Lessons.Section11.No11_3;

import javax.swing.*;
import java.awt.*;

/**
 * BorderLayout 布局管理器示例
 * 演示如何使用 BorderLayout 将容器划分为东、南、西、北、中五个区域，
 * 每个区域最多只能放置一个组件。
 */
public class BorderLayoutPosition extends JFrame {
    /**
     * 构造函数：初始化窗口及布局
     */
    public BorderLayoutPosition() {
        // 设置窗口标题
        setTitle("BorderLayout Position");
        // 设置窗口大小
        setSize(600, 400);

        // 获取内容面板容器
        Container container = getContentPane();

        // 设置 BorderLayout 布局管理器
        setLayout(new BorderLayout());

        // 创建五个方位的按钮
        JButton centerBtn = new JButton("Center"),
                eastBtn = new JButton("East"),
                westBtn = new JButton("West"),
                northBtn = new JButton("North"),
                southBtn = new JButton("South");

        // 将按钮添加到对应的布局区域
        container.add(centerBtn, BorderLayout.CENTER);
        container.add(eastBtn, BorderLayout.EAST);
        container.add(westBtn, BorderLayout.WEST);
        container.add(northBtn, BorderLayout.NORTH);
        container.add(southBtn, BorderLayout.SOUTH);

        // 设置窗口关闭时退出程序
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // 显示窗口
        setVisible(true);
    }

    /**
     * 程序入口
     * 使用 SwingUtilities.invokeLater 确保 GUI 创建和更新在事件分发线程(EDT)中执行
     *
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(BorderLayoutPosition::new);
    }
}
