package My_Java_Lessons.Section11.No11_6;

import javax.swing.*;
import java.awt.*;

/**
 * JTextField 测试 - Lambda 表达式版本
 * 演示如何使用 Lambda 表达式简化事件监听器的写法，
 * 实现文本框回车事件和按钮点击事件的处理。
 */
public class JTextFileTest_Lambda extends JFrame {
    /*
     * 使用 Lambda 表达式为按钮添加点击事件监听器（Java 8+ 写法）
     *
     * 方式一：完整写法
     * button.addActionListener((ActionEvent e) -> {
     *     textField.setText("");
     * });
     *
     * 方式二：省略参数类型
     * button.addActionListener((e) -> {
     *     textField.setText("");
     * });
     *
     * 方式三：最简洁写法
     * button.addActionListener(e -> textField.setText(""));
     */

    /**
     * 构造函数：初始化窗口及组件
     */
    public JTextFileTest_Lambda() {
        // 获取内容面板容器
        Container container = getContentPane();
        // 设置流式布局
        container.setLayout(new FlowLayout());

        // 创建文本框，初始文本为 "ABCDE"
        JTextField textField = new JTextField("ABCDE");
        // 设置文本框列数为 20
        textField.setColumns(20);
        // 设置字体为宋体，粗体，20 号字
        textField.setFont(new Font("宋体", Font.BOLD, 20));

        // 创建按钮，文本为 "clear"
        JButton button = new JButton("clear");

        // 使用 Lambda 表达式为文本框添加回车事件监听器
        // 按下回车键时，将文本框内容设置为 "keyboard which"
        textField.addActionListener(e -> textField.setText("keyboard which"));

        // 使用 Lambda 表达式为按钮添加点击事件监听器
        // 点击按钮时，清空文本框内容
        button.addActionListener(e -> textField.setText(""));

        // 将文本框和按钮添加到容器中
        container.add(textField);
        container.add(button);

        // 设置窗口位置和大小：x=300, y=300, 宽=300, 高=200
        setBounds(300, 300, 300, 200);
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
        SwingUtilities.invokeLater(JTextFileTest_Lambda::new);
    }
}
