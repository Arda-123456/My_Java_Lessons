package My_Java_Lessons.Section11.No11_6;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * JTextField 测试 - 匿名内部类版本
 * 演示如何使用传统匿名内部类方式为组件添加事件监听器，
 * 实现文本框回车事件和按钮点击事件的处理。
 */
public class JTextFileTest extends JFrame {
    /**
     * 构造函数：初始化窗口及组件
     */
    public JTextFileTest() {
        // 获取内容面板容器
        Container container = getContentPane();
        // 设置流式布局
        container.setLayout(new FlowLayout());

        // 创建文本框，初始文本为 "ABCDE"
        JTextField textField = new JTextField("ABCDE");
        // 设置文本框列数为 20
        textField.setColumns(20);
        // 设置字体为宋体，普通样式，20 号字
        textField.setFont(new Font("宋体", Font.PLAIN, 20));

        // 创建按钮，文本为 "点击清空内容"
        JButton button = new JButton("点击清空内容");

        // 使用匿名内部类为文本框添加回车事件监听器
        textField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // 按下回车键时，将文本框内容设置为 "回车触发事件"
                textField.setText("回车触发事件");
            }
        });

        // 使用匿名内部类为按钮添加点击事件监听器
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // 点击按钮时，清空文本框内容
                textField.setText("");
            }
        });

        // 将文本框和按钮添加到容器中
        container.add(textField);
        container.add(button);

        // 设置窗口标题
        setTitle("JTextField Test");
        // 设置窗口位置和大小：x=100, y=100, 宽=300, 高=200
        setBounds(100, 100, 300, 200);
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
    public static void main(String[] args) {
        SwingUtilities.invokeLater(JTextFileTest::new);
    }
}
