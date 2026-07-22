package My_Java_Lessons.Section11.No11_7;

import javax.swing.*;
import java.awt.*;

/**
 * JRadioButton 单选按钮测试
 * 演示如何使用 JRadioButton 创建单选按钮组，
 * 实现多选一的交互效果。
 */
public class RadioButtonTest extends JFrame {
    public RadioButtonTest() {
        // 设置窗口标题
        setTitle("JRadioButton 单选按钮测试");
        // 设置窗口位置和大小
        setBounds(100, 100, 300, 200);
        // 设置窗口关闭时退出程序
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // 设置窗口居中显示
        setLocationRelativeTo(null);
        // 使用空布局，支持绝对定位
        setLayout(null);

        // 创建单选按钮 A，设置为默认选中状态
        JRadioButton OptionA_Button = getJRadioButton();

        // 创建单选按钮 B
        JRadioButton OptionB_Button = getRadioButton();

        // 创建按钮组，实现单选效果（同一组中只能选中一个）
        ButtonGroup group = new ButtonGroup();
        group.add(OptionA_Button);
        group.add(OptionB_Button);

        // 将单选按钮添加到内容面板容器
        Container container = getContentPane();
        container.add(OptionA_Button);
        container.add(OptionB_Button);

        // 显示窗口
        setVisible(true);
    }

    private JRadioButton getRadioButton() {
        JRadioButton OptionB_Button = new JRadioButton("Option B");
        OptionB_Button.setFont(new Font("微软雅黑", Font.BOLD, 14));
        // 设置按钮位置：x=20, y=60, 宽=150, 高=30
        OptionB_Button.setBounds(20, 60, 150, 30);
        // 添加点击事件监听器
        OptionB_Button.addActionListener(e -> {
            if (OptionB_Button.isSelected()) {
                JOptionPane.showMessageDialog(RadioButtonTest.this,
                        "Option B selected: " + OptionB_Button.getText(),
                        "Selection",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });
        return OptionB_Button;
    }

    private JRadioButton getJRadioButton() {
        JRadioButton OptionA_Button = new JRadioButton("Option A");
        OptionA_Button.setSelected(true);
        // 设置字体：微软雅黑，粗体，14 号字
        OptionA_Button.setFont(new Font("微软雅黑", Font.BOLD, 14));
        // 设置按钮位置和大小：x=20, y=20, 宽=150, 高=30
        OptionA_Button.setBounds(20, 20, 150, 30);
        // 添加点击事件监听器
        OptionA_Button.addActionListener(e -> {
            if (OptionA_Button.isSelected()) {
                JOptionPane.showMessageDialog(RadioButtonTest.this,
                        "Option A selected: " + OptionA_Button.getText(),
                        "Selection",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });
        return OptionA_Button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(RadioButtonTest::new);
    }
}
