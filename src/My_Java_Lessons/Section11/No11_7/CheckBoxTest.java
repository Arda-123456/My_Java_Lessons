package My_Java_Lessons.Section11.No11_7;

import javax.swing.*;
import java.awt.*;

/**
 * JCheckBox 复选框测试
 * 演示如何使用 JCheckBox 创建复选框组件，
 * 实现多选功能，并通过按钮打印各复选框的选中状态。
 */
public class CheckBoxTest extends JFrame {
    public CheckBoxTest() {
        // 获取内容面板容器
        Container c = getContentPane();
        // 设置流式布局，组件按添加顺序从左到右排列
        c.setLayout(new FlowLayout());

        // 设置窗口位置和大小：x=300, y=300, 宽=400, 高=400
        setBounds(300, 300, 400, 400);
        // 设置窗口关闭时退出程序
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // 设置窗口标题
        setTitle("CheckBox Test");

        // 创建三个复选框
        JCheckBox c1 = new JCheckBox("Check Box 1");
        JCheckBox c2 = new JCheckBox("Check Box 2");
        JCheckBox c3 = new JCheckBox("Check Box 3");

        // 将复选框添加到容器中
        c.add(c1);
        c.add(c2);
        c.add(c3);

        // 创建按钮，用于打印复选框状态
        JButton b = new JButton("Click Me to print");
        // 添加点击事件监听器
        b.addActionListener(e -> {
            // 打印每个复选框的文本和选中状态（true/false）
            System.out.println(c1.getText() + " Check Box 1: " + c1.isSelected());
            System.out.println(c2.getText() + " Check Box 2: " + c2.isSelected());
            System.out.println(c3.getText() + " Check Box 3: " + c3.isSelected());
        });

        // 将按钮添加到容器中
        c.add(b);

        // 显示窗口
        setVisible(true);
    }

    /**
     * 程序入口
     * 使用 SwingUtilities.invokeLater 确保 GUI 创建和更新在事件分发线程(EDT)中执行
     *
     * @param args 命令行参数
     */
    static void main(String[] args) {
        SwingUtilities.invokeLater(CheckBoxTest::new);
    }
}
