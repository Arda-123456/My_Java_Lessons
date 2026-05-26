package Section11.No11_5;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class SectionEleven05 {
    /**
     * 11.5 JLabel 标签组件与图标
     *
     * JLabel 是 Swing 中最基础的组件之一，用于在界面上显示文本或图标。JLabel 是一个不可交互的
     * 组件，用户无法直接对其进行编辑操作，它主要用于显示提示信息、标题或图标。
     *
     *
     * ==============================================================================
     * 11.5.1 JLabel 标签组件
     * ==============================================================================
     *
     * JLabel 用于显示文本或图标，是不可交互的组件。它可以显示单行只读文本，也可以显示图标，
     * 还可以同时显示文本和图标。
     *
     * 常用构造方法：
     * | 构造方法                                            | 功能描述                           |
     * |-----------------------------------------------------|------------------------------------|
     * | JLabel()                                            | 创建一个空的标签                   |
     * | JLabel(String text)                                 | 创建一个显示文本的标签             |
     * | JLabel(Icon icon)                                   | 创建一个显示图标的标签             |
     * | JLabel(String text, Icon icon, int horizontalAlignment) | 创建一个显示文本和图标的标签  |
     *
     * 常用方法：
     * | 方法名                                | 功能描述                       |
     * |---------------------------------------|--------------------------------|
     * | setText(String text)                  | 设置标签显示的文本             |
     * | getText()                             | 获取标签显示的文本             |
     * | setIcon(Icon icon)                    | 设置标签显示的图标             |
     * | setHorizontalAlignment(int alignment) | 设置水平对齐方式               |
     * | setVerticalAlignment(int alignment)   | 设置垂直对齐方式               |
     *
     * 对齐常量：
     * | 常量       | 方向   | 说明           |
     * |-----------|--------|----------------|
     * | LEFT      | 水平   | 左对齐         |
     * | CENTER    | 水平   | 居中对齐       |
     * | RIGHT     | 水平   | 右对齐         |
     * | LEADING   | 水平   | 与起始边对齐   |
     * | TRAILING  | 水平   | 与结束边对齐   |
     * | TOP       | 垂直   | 顶部对齐       |
     * | BOTTOM    | 垂直   | 底部对齐       |
     *
     *
     * ==============================================================================
     * 11.5.2 图标的使用
     * ==============================================================================
     *
     * Swing 中的图标通过 Icon 接口和 ImageIcon 类来实现。
     *
     * Icon 接口：
     * Icon 是一个接口，定义了图标的三个基本属性：宽度、高度和绘制方法。
     * 任何实现了 Icon 接口的类都可以作为图标使用。
     *
     * ImageIcon 类：
     * ImageIcon 是 Icon 接口的最常用实现类，它可以从图片文件或 URL 创建图标。
     *
     * 创建图标的方式：
     * | 方式                              | 示例                                          |
     * |-----------------------------------|-----------------------------------------------|
     * | 从文件创建                        | new ImageIcon("image.png")                    |
     * | 从 URL 创建                       | new ImageIcon(new URL("http://..."))          |
     * | 从字节数组创建                    | new ImageIcon(byteArray)                      |
     * | 自定义实现 Icon 接口              | 实现 paintIcon()、getIconWidth()、getIconHeight() |
     *
     * 在 JLabel 和 JButton 中使用图标：
     * - JLabel：通过构造方法或 setIcon() 方法设置图标
     * - JButton：同样支持通过构造方法或 setIcon() 方法设置图标
     * - 可以同时设置文本和图标，并通过 setHorizontalTextPosition() 设置文本相对于图标的位置
     */

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            demoLabelText();
            demoLabelAlignment();
            demoLabelIcon();
            demoLabelTextAndIcon();
        });
    }

    static void demoLabelText() {
        JFrame frame = new JFrame("JLabel 示例 - 文本标签");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel label1 = new JLabel("这是一个普通文本标签");
        JLabel label2 = new JLabel("这是带字体的标签");
        label2.setFont(new Font("微软雅黑", Font.BOLD, 18));
        JLabel label3 = new JLabel("这是带颜色的标签");
        label3.setForeground(Color.BLUE);
        label3.setFont(new Font("微软雅黑", Font.PLAIN, 16));

        panel.add(label1);
        panel.add(label2);
        panel.add(label3);

        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    static void demoLabelAlignment() {
        JFrame frame = new JFrame("JLabel 示例 - 对齐方式");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel leftLabel = new JLabel("LEFT 左对齐", SwingConstants.LEFT);
        leftLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        JLabel centerLabel = new JLabel("CENTER 居中", SwingConstants.CENTER);
        centerLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        JLabel rightLabel = new JLabel("RIGHT 右对齐", SwingConstants.RIGHT);
        rightLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        JLabel leadingLabel = new JLabel("LEADING 起始边对齐", SwingConstants.LEADING);
        leadingLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        JLabel trailingLabel = new JLabel("TRAILING 结束边对齐", SwingConstants.TRAILING);
        trailingLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        panel.add(leftLabel);
        panel.add(centerLabel);
        panel.add(rightLabel);
        panel.add(leadingLabel);
        panel.add(trailingLabel);

        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    static void demoLabelIcon() {
        JFrame frame = new JFrame("JLabel 示例 - 图标标签");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);

        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));

        Icon redIcon = createColorIcon(Color.RED, 32, 32);
        Icon greenIcon = createColorIcon(Color.GREEN, 48, 48);
        Icon blueIcon = createColorIcon(Color.BLUE, 64, 64);

        JLabel redLabel = new JLabel(redIcon);
        redLabel.setBorder(new TitledBorder("红色图标 32x32"));
        JLabel greenLabel = new JLabel(greenIcon);
        greenLabel.setBorder(new TitledBorder("绿色图标 48x48"));
        JLabel blueLabel = new JLabel(blueIcon);
        blueLabel.setBorder(new TitledBorder("蓝色图标 64x64"));

        panel.add(redLabel);
        panel.add(greenLabel);
        panel.add(blueLabel);

        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    static void demoLabelTextAndIcon() {
        JFrame frame = new JFrame("JLabel 示例 - 文本与图标");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        Icon icon = createColorIcon(Color.ORANGE, 24, 24);

        JLabel label1 = new JLabel("图标在左（默认）", icon, SwingConstants.LEFT);
        JLabel label2 = new JLabel("图标在右", icon, SwingConstants.LEFT);
        label2.setHorizontalTextPosition(SwingConstants.LEFT);
        JLabel label3 = new JLabel("图标在下", icon, SwingConstants.CENTER);
        label3.setVerticalTextPosition(SwingConstants.BOTTOM);

        panel.add(label1);
        panel.add(label2);
        panel.add(label3);

        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    static Icon createColorIcon(Color color, int width, int height) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                g.setColor(color);
                g.fillOval(x, y, width, height);
            }

            @Override
            public int getIconWidth() {
                return width;
            }

            @Override
            public int getIconHeight() {
                return height;
            }
        };
    }
}
