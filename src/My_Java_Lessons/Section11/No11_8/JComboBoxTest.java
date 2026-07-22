package My_Java_Lessons.Section11.No11_8;

import javax.swing.*;
import java.awt.*;

/**
 * JComboBox 下拉列表框测试
 * 演示如何使用 JComboBox 创建下拉列表，
 * 并获取用户选择的项。
 */
public class JComboBoxTest extends JFrame {
    public JComboBoxTest() {
        // 设置窗口标题
        setTitle("JComboBox 下拉列表框测试");
        // 设置窗口位置和大小
        setBounds(300, 300, 350, 200);
        // 设置窗口关闭时退出程序
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // 使用空布局，支持绝对定位
        setLayout(null);

        // 创建下拉列表框
        JComboBox<String> comboBox = new JComboBox<>();
        // 设置下拉框位置和大小：x=20, y=20, 宽=100, 高=25
        comboBox.setBounds(20, 20, 100, 25);
        // 添加下拉列表项
        comboBox.addItem("Item 1");
        comboBox.addItem("Item 2");
        comboBox.addItem("Item 3");
        comboBox.addItem("Item 4");
        comboBox.addItem("Item 5");
        // 设置默认选中第一项
        comboBox.setSelectedIndex(0);

        // 将下拉框添加到容器中
        getContentPane().add(comboBox);

        // 创建结果标签，用于显示用户选择
        JLabel result_label = new JLabel(" ");
        // 设置标签位置和大小
        result_label.setBounds(20, 60, 300, 30);
        // 设置标签字体：微软雅黑，普通样式，14 号字
        result_label.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        // 将标签添加到容器中
        getContentPane().add(result_label);

        // 创建确定按钮
        JButton button = new JButton("确定");
        // 设置按钮位置和大小
        button.setBounds(140, 20, 80, 25);
        // 设置按钮字体
        button.setFont(new Font("微软雅黑", Font.PLAIN, 12));
        // 添加点击事件监听器：获取下拉框选中项并显示在标签上
        button.addActionListener(e -> {
            result_label.setText("Your selection is: " + comboBox.getSelectedItem());
        });

        // 将按钮添加到容器中
        getContentPane().add(button);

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
        SwingUtilities.invokeLater(JComboBoxTest::new);
    }
}