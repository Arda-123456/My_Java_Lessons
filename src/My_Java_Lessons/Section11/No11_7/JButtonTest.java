package My_Java_Lessons.Section11.No11_7;

import javax.swing.*;
import java.awt.*;
import java.util.Objects;

/**
 * 按钮样式测试
 * 演示如何创建不同样式的按钮，包括禁用状态、背景色、边框、图标等效果。
 * 注意：需使用跨平台外观（Metal）才能使按钮背景色等样式生效，
 * Windows 原生外观会忽略这些自定义设置。
 */
public class JButtonTest extends JFrame {
    public JButtonTest() {
        // 获取图标资源，并缩放到 50x50 像素（仅按钮5使用）
        ImageIcon originalIcon = new ImageIcon(Objects.requireNonNull(getClass().getResource("icon.png")));
        ImageIcon scaledIcon = new ImageIcon(originalIcon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH));

        // 设置窗口标题
        setTitle("CheckBox Test 创建不同样式的按钮");
        // 设置窗口位置和大小
        setBounds(100, 100, 500, 300);
        // 设置窗口关闭时退出程序
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // 设置网格布局：3行2列，水平和垂直间距均为5像素
        setLayout(new GridLayout(3, 2, 5, 5));

        // 获取内容面板容器
        Container c = getContentPane();

        // 创建6个按钮数组
        JButton[] btn = new JButton[6];

        for (int i = 0; i < btn.length; i++) {
            btn[i] = new JButton("Button " + (i + 1));
            // 为每个按钮设置支持中文的字体：微软雅黑，普通样式，12号字
            btn[i].setFont(new Font("微软雅黑", Font.PLAIN, 12));
            // 确保按钮内容区域填充，使背景色生效
            btn[i].setContentAreaFilled(true);
            // 确保前景色（文字）可见
            btn[i].setForeground(Color.BLACK);
            c.add(btn[i]);
        }

        // 按钮1：设置禁用状态，不可点击
        btn[0].setText("Button 1,disabled 不可用");
        btn[0].setEnabled(false);

        // 按钮2：设置绿色背景
        btn[1].setText("Button 2,BG Green 绿色背景");
        btn[1].setBackground(Color.GREEN);
        btn[1].setForeground(Color.BLACK);

        // 按钮3：移除边框
        btn[2].setText("Button 3,no border 无边框");
        btn[2].setBorderPainted(false);

        // 按钮4：设置红色边框
        btn[3].setText("Button 4,red border 红色边框");
        btn[3].setBorder(BorderFactory.createLineBorder(Color.RED, 2));

        // 按钮5：设置图片图标（仅这一个按钮需要图标）
        btn[4].setText("Button 5,icon button 图标按钮");
        btn[4].setIcon(scaledIcon);
        // 设置图标在文字上方
        btn[4].setHorizontalTextPosition(SwingConstants.CENTER);
        btn[4].setVerticalTextPosition(SwingConstants.BOTTOM);
        // 设置图标与文字的间距
        btn[4].setIconTextGap(5);

        // 按钮6：可点击状态，添加点击事件
        btn[5].setText("Button 6,enabled click 可点击");
        btn[5].addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Clicked");
        });

        // 显示窗口
        setVisible(true);
    }

    public static void main(String[] args) {
        // 设置跨平台外观（Metal LookAndFeel），确保按钮背景色等自定义样式生效
        // Windows 原生外观会忽略 setBackground() 等设置
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(JButtonTest::new);
    }
}
