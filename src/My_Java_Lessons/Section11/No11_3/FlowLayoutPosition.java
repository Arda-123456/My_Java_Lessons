package My_Java_Lessons.Section11.No11_3;

import javax.swing.*;
import java.awt.*;

/**
 * FlowLayout 布局管理器示例
 * 演示如何使用 FlowLayout 实现流式布局，组件按添加顺序从左到右排列，
 * 当一行放不下时自动换行，并支持对齐方式设置。
 */
public class FlowLayoutPosition extends JFrame {
    /**
     * 构造函数：初始化窗口及布局
     */
    public FlowLayoutPosition() {
        // 设置窗口标题
        setTitle("FlowLayout Position Example");

        // 获取内容面板容器
        Container container = getContentPane();
        // 设置流式布局：居中对齐，水平和垂直间距均为 10 像素
        container.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        // 添加 10 个按钮到容器中
        for (int i = 1; i <= 10; i++)
            container.add(new JButton("Button " + i));

        // 设置窗口大小
        setSize(400, 300);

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
        SwingUtilities.invokeLater(FlowLayoutPosition::new);
    }
}
