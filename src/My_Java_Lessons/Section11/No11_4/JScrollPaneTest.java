package My_Java_Lessons.Section11.No11_4;

import javax.swing.*;
import java.awt.*;

/**
 * JScrollPane 滚动面板示例
 * 演示如何将组件（如 JTextArea）放入 JScrollPane 中，
 * 当内容超出可视区域时自动显示水平和垂直滚动条。
 */
public class JScrollPaneTest extends JFrame {
    /**
     * 构造函数：初始化窗口及滚动面板
     */
    public JScrollPaneTest() {
        // 获取内容面板容器
        Container container = getContentPane();

        // 创建一个多行文本区域，初始大小为 200 行、500 列
        JTextArea textArea = new JTextArea(200, 500);

        // 将文本区域放入滚动面板中，超出可视区域时自动显示滚动条
        JScrollPane scrollPane = new JScrollPane(textArea);

        // 将滚动面板添加到主容器中
        container.add(scrollPane);

        // 设置窗口标题
        setTitle("JScrollPane Test");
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
    static void main(String[] args) {
        SwingUtilities.invokeLater(JScrollPaneTest::new);
    }
}
