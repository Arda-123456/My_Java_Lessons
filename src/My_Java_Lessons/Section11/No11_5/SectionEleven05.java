package My_Java_Lessons.Section11.No11_5;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class SectionEleven05 {
    /**
     * 11.5 JLabel 标签组件与图标
     * <p>
     * 在Swing中显示文本或提示信息的方式是使用标签JLabel，它支持文本字符串和图标。在应用程序界面中，一个简短的文本标签可以使用户知道这些组件的目的，
     * 所以在Swing中是比较常用的组件。本节将讲解Swing标签的用法、如何创建标签、如何在标签上放置文本和图标。
     * <p>
     * JLabel 是 Swing 中最基础的组件之一，用于在界面上显示文本或图标。JLabel 是一个不可交互的组件，用户无法直接对其进行编辑操作，它主要用于显示
     * 提示信息、标题或图标。
     * <p>
     * <p>
     * ==============================================================================
     * 11.5.1 JLabel 标签组件
     * ==============================================================================
     * <p>
     * 标签由JLabel类定义，它的父类是JComponent类。
     * JLabel 用于显示文本或图标，是不可交互的组件。它可以显示单行只读文本，也可以显示图标，还可以同时显示文本和图标。JLabel 本身并不能产生任何类
     * 型的事件，只是简单地显示文本和图片，但是可以使用标签的特性指定标签上的文本的对齐方式、图标的位置等。
     *
     * JLabel 类提供了多个构造方法，可以创建不同类型的标签常用构造方法如下：
     *
     * | 构造方法                                             | 功能描述                           |
     * |-----------------------------------------------------|------------------------------------|
     * | JLabel()                                            | 创建一个空的标签                   |
     * | JLabel(String text)                                 | 创建一个显示文本的标签             |
     * | JLabel(Icon icon)                                   | 创建一个显示图标的标签             |
     * | JLabel(String text, Icon icon, int horizontalAlignment) | 创建一个显示文本和图标的标签  |
     * <p>
     * 常用方法：
     * | 方法名                                | 功能描述                       |
     * |---------------------------------------|--------------------------------|
     * | setText(String text)                  | 设置标签显示的文本             |
     * | getText()                             | 获取标签显示的文本             |
     * | setIcon(Icon icon)                    | 设置标签显示的图标             |
     * | setHorizontalAlignment(int alignment) | 设置水平对齐方式               |
     * | setVerticalAlignment(int alignment)   | 设置垂直对齐方式               |
     * <p>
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
     * <p>
     * <p>
     * ==============================================================================
     * 11.5.2 图标的使用
     * ==============================================================================
     * <p>
     * Swing 中的图标通过 Icon 接口和 ImageIcon 类来实现。图标放置在标签、按钮等组件上，用于描述组件的用途。图标可以用Java支持的图片文件类型进
     * 行创建，本节对图标的使用进行介绍。
     *
     * Swing 可以利用javax.swing.Icon接口和javax.swing.ImageIcon类来实现图标。其中javax.swing.ImageIcon类可以根据现有的图片来加载图片
     * 文件或URL，并提供了一些方法来操作图标。ImageIcon类继承自Icon接口，因此可以作为JLabel、JButton等组件的图标使用。同时Java支持多种图片格
     * 式。
     * <p>
     * Icon 接口：
     * Icon 是一个接口，定义了图标的三个基本属性：宽度、高度和绘制方法。
     * 任何实现了 Icon 接口的类都可以作为图标使用。
     * <p>
     * ImageIcon 类：
     * ImageIcon 是 Icon 接口的最常用实现类，它可以从图片文件或 URL 创建图标。
     * <p>
     * 创建图标的方式：
     * | 方式                              | 示例                                          |
     * |-----------------------------------|-----------------------------------------------|
     * | 从文件创建                        | new ImageIcon("image.png")                    |
     * | 从 URL 创建                       | new ImageIcon(new URL("http://..."))          |
     * | 从字节数组创建                    | new ImageIcon(byteArray)                      |
     * | 自定义实现 Icon 接口              | 实现 paintIcon()、getIconWidth()、getIconHeight() |
     * <p>
     * 在 JLabel 和 JButton 中使用图标：
     * - JLabel：通过构造方法或 setIcon() 方法设置图标
     * - JButton：同样支持通过构造方法或 setIcon() 方法设置图标
     * - 可以同时设置文本和图标，并通过 setHorizontalTextPosition() 设置文本相对于图标的位置
     */

    public static void main(String[] args) {
        // 在事件分发线程(EDT)上执行所有GUI操作
        // 这是Swing开发的标准做法，避免界面显示异常
        SwingUtilities.invokeLater(() -> {
            demoLabelText();          // 示例1：文本标签演示
            demoLabelAlignment();     // 示例2：对齐方式演示
            demoLabelIcon();          // 示例3：图标标签演示
            demoLabelTextAndIcon();   // 示例4：文本与图标组合演示
        });
    }

    /**
     * 示例 1：文本标签演示
     * 说明：演示如何创建不同类型的文本标签
     *       包括普通标签、带字体的标签、带颜色的标签
     */
    static void demoLabelText() {
        // 第一步：创建窗口
        JFrame frame = new JFrame("JLabel 示例 - 文本标签");

        // 第二步：设置窗口关闭行为（关闭时释放资源）
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // 第三步：设置窗口大小
        frame.setSize(400, 300);

        // 第四步：创建一个面板，用于放置标签
        // 使用 GridLayout 网格布局，3行1列，水平和垂直间距都是10像素
        // 这样三个标签会从上到下排列，每个占据相同的高度
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 1, 10, 10));

        // 设置面板的边框为空边框（留白）
        // new EmptyBorder(20, 20, 20, 20) 表示：上、右、下、左各留20像素空白
        // 这样标签不会紧贴窗口边缘，看起来更美观
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 第五步：创建第一个标签（普通文本标签）
        // 参数 "这是一个普通文本标签" 是标签显示的文字
        // 使用默认字体、默认颜色（黑色）、默认对齐方式（居中）
        JLabel label1 = new JLabel("这是一个普通文本标签");

        // 第六步：创建第二个标签（带自定义字体）
        // 先创建标签，然后通过 setFont() 方法设置字体
        // new Font("微软雅黑", Font.BOLD, 18) 表示：
        //   第一个参数 "微软雅黑"：字体名称
        //   第二个参数 Font.BOLD：粗体（其他可选：Font.PLAIN=普通，Font.ITALIC=斜体）
        //   第三个参数 18：字号大小（18号字）
        JLabel label2 = new JLabel("这是带字体的标签");
        label2.setFont(new Font("微软雅黑", Font.BOLD, 18));

        // 第七步：创建第三个标签（带颜色和字体）
        // setForeground(Color.BLUE) 设置文字颜色为蓝色
        // 可以同时设置字体和颜色，实现更丰富的显示效果
        JLabel label3 = new JLabel("这是带颜色的标签");
        label3.setForeground(Color.BLUE);                              // 设置文字颜色为蓝色
        label3.setFont(new Font("微软雅黑", Font.PLAIN, 16));          // 设置字体为16号普通字体

        // 第八步：将三个标签添加到面板中
        panel.add(label1);
        panel.add(label2);
        panel.add(label3);

        // 第九步：将面板添加到窗口中
        frame.add(panel);

        // 第十步：窗口居中显示
        frame.setLocationRelativeTo(null);

        // 第十一步：显示窗口
        frame.setVisible(true);
    }

    /**
     * 示例 2：对齐方式演示
     * 说明：演示 JLabel 的五种水平对齐方式
     *       每个标签都有灰色边框，方便看清文本在标签内的位置
     */
    static void demoLabelAlignment() {
        // 创建窗口
        JFrame frame = new JFrame("JLabel 示例 - 对齐方式");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);

        // 创建一个面板，使用 GridLayout 网格布局，5行1列，间距5像素
        // 这样五个标签会从上到下排列，每个占据相同的高度
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 5, 5));

        // 设置面板边框，四周各留10像素空白
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // --- 创建左对齐标签 ---
        // 第一个参数 "LEFT 左对齐" 是标签显示的文字
        // 第二个参数 SwingConstants.LEFT 表示文本在标签内左对齐
        JLabel leftLabel = new JLabel("LEFT 左对齐", SwingConstants.LEFT);

        // 设置标签边框为灰色线条
        // 这样可以看到标签的实际范围，方便观察文本的对齐效果
        leftLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        // --- 创建居中对齐标签 ---
        // SwingConstants.CENTER 是默认对齐方式，即使不指定也会居中
        JLabel centerLabel = new JLabel("CENTER 居中", SwingConstants.CENTER);
        centerLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        // --- 创建右对齐标签 ---
        JLabel rightLabel = new JLabel("RIGHT 右对齐", SwingConstants.RIGHT);
        rightLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        // --- 创建 LEADING 对齐标签 ---
        // LEADING 表示与容器的起始边对齐
        // 对于从左到右的语言（如中文、英文），LEADING = LEFT
        // 对于从右到左的语言（如阿拉伯语），LEADING = RIGHT
        JLabel leadingLabel = new JLabel("LEADING 起始边对齐", SwingConstants.LEADING);
        leadingLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        // --- 创建 TRAILING 对齐标签 ---
        // TRAILING 表示与容器的结束边对齐
        // 对于从左到右的语言，TRAILING = RIGHT
        // 对于从右到左的语言，TRAILING = LEFT
        JLabel trailingLabel = new JLabel("TRAILING 结束边对齐", SwingConstants.TRAILING);
        trailingLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        // 将五个标签添加到面板中
        panel.add(leftLabel);
        panel.add(centerLabel);
        panel.add(rightLabel);
        panel.add(leadingLabel);
        panel.add(trailingLabel);

        // 将面板添加到窗口中
        frame.add(panel);

        // 窗口居中显示
        frame.setLocationRelativeTo(null);

        // 显示窗口
        frame.setVisible(true);
    }

    /**
     * 示例 3：图标标签演示
     * 说明：演示如何在 JLabel 中显示图标
     *       使用自定义的 Icon 实现（彩色圆形），不依赖外部图片文件
     */
    static void demoLabelIcon() {
        // 创建窗口
        JFrame frame = new JFrame("JLabel 示例 - 图标标签");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);

        // 创建一个面板，使用 FlowLayout 流式布局
        // new FlowLayout(FlowLayout.CENTER, 20, 20) 表示：
        //   居中对齐，组件之间的水平间距20像素，垂直间距20像素
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));

        // --- 创建三个不同大小和颜色的图标 ---
        // createColorIcon() 是自定义方法，用于创建彩色圆形图标
        // 第一个参数 Color.RED：图标颜色
        // 第二个参数 32：图标宽度（像素）
        // 第三个参数 32：图标高度（像素）
        Icon redIcon = createColorIcon(Color.RED, 32, 32);    // 红色圆形，32x32像素
        Icon greenIcon = createColorIcon(Color.GREEN, 48, 48); // 绿色圆形，48x48像素
        Icon blueIcon = createColorIcon(Color.BLUE, 64, 64);   // 蓝色圆形，64x64像素

        // --- 创建带图标的标签 ---
        // 通过构造方法直接传入 Icon 对象创建带图标的标签
        JLabel redLabel = new JLabel(redIcon);

        // 设置标签边框为带标题的边框
        // createTitledBorder("红色图标 32x32") 会在标签周围显示一个边框，边框上方显示标题文字
        redLabel.setBorder(new TitledBorder("红色图标 32x32"));

        // 创建绿色图标标签
        JLabel greenLabel = new JLabel(greenIcon);
        greenLabel.setBorder(new TitledBorder("绿色图标 48x48"));

        // 创建蓝色图标标签
        JLabel blueLabel = new JLabel(blueIcon);
        blueLabel.setBorder(new TitledBorder("蓝色图标 64x64"));

        // 将三个标签添加到面板中
        panel.add(redLabel);
        panel.add(greenLabel);
        panel.add(blueLabel);

        // 将面板添加到窗口中
        frame.add(panel);

        // 窗口居中显示
        frame.setLocationRelativeTo(null);

        // 显示窗口
        frame.setVisible(true);
    }

    /**
     * 示例 4：文本与图标组合演示
     * 说明：演示如何在 JLabel 中同时显示文本和图标
     *       以及如何设置文本相对于图标的位置
     */
    static void demoLabelTextAndIcon() {
        // 创建窗口
        JFrame frame = new JFrame("JLabel 示例 - 文本与图标");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);

        // 创建一个面板，使用 GridLayout 网格布局，3行1列，间距10像素
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 1, 10, 10));

        // 设置面板边框，四周各留20像素空白
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 创建一个橙色圆形图标，24x24像素
        // 这个图标将在三个标签中复用
        Icon icon = createColorIcon(Color.ORANGE, 24, 24);

        // --- 创建第一个标签：图标在左（默认）---
        // 构造方法参数说明：
        //   第一个参数 "图标在左（默认）"：标签显示的文本
        //   第二个参数 icon：标签显示的图标
        //   第三个参数 SwingConstants.LEFT：文本和图标整体在标签内左对齐
        // 默认情况下，图标在左边，文本在右边
        JLabel label1 = new JLabel("图标在左（默认）", icon, SwingConstants.LEFT);

        // --- 创建第二个标签：图标在右 ---
        // 第一步：创建标签，图标和文本的排列与第一个标签相同
        JLabel label2 = new JLabel("图标在右", icon, SwingConstants.LEFT);

        // 第二步：设置文本相对于图标的位置
        // setHorizontalTextPosition(SwingConstants.LEFT) 表示：文本在图标的左边
        // 这样图标会显示在右边，文本显示在左边
        label2.setHorizontalTextPosition(SwingConstants.LEFT);

        // --- 创建第三个标签：图标在下 ---
        // 第一步：创建标签，文本和图标整体居中对齐
        JLabel label3 = new JLabel("图标在下", icon, SwingConstants.CENTER);

        // 第二步：设置文本相对于图标的垂直位置
        // setVerticalTextPosition(SwingConstants.BOTTOM) 表示：文本在图标的下方
        // 这样图标会显示在上方，文本显示在下方
        label3.setVerticalTextPosition(SwingConstants.BOTTOM);

        // 将三个标签添加到面板中
        panel.add(label1);
        panel.add(label2);
        panel.add(label3);

        // 将面板添加到窗口中
        frame.add(panel);

        // 窗口居中显示
        frame.setLocationRelativeTo(null);

        // 显示窗口
        frame.setVisible(true);
    }

    /**
     * 辅助方法：创建彩色圆形图标
     * 说明：通过实现 Icon 接口来自定义图标
     *       这个方法创建的是一个实心圆形图标，颜色、大小可自定义
     *
     * @param color  图标的颜色
     * @param width  图标的宽度（像素）
     * @param height 图标的高度（像素）
     * @return 返回一个 Icon 对象，可以在 JLabel、JButton 等组件中使用
     */
    static Icon createColorIcon(Color color, int width, int height) {
        // 返回一个匿名内部类，实现了 Icon 接口
        // 匿名内部类：不需要单独创建一个类文件，直接在需要使用的地方定义
        return new Icon() {
            /**
             * 绘制图标的方法
             * 当组件需要显示图标时，Swing 会自动调用这个方法
             *
             * @param c 使用该图标的组件（这里是 JLabel）
             * @param g 绘图对象，用于绘制图形
             * @param x 图标左上角的 x 坐标
             * @param y 图标左上角的 y 坐标
             */
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                // 第一步：设置绘图颜色
                // g.setColor(color) 设置画笔颜色为传入的 color 参数
                g.setColor(color);

                // 第二步：绘制实心圆形
                // g.fillOval(x, y, width, height) 绘制一个实心椭圆
                //   x, y：椭圆左上角的坐标
                //   width, height：椭圆的宽度和高度
                // 当宽度和高度相等时，绘制出来就是一个正圆形
                g.fillOval(x, y, width, height);
            }

            /**
             * 获取图标宽度的方法
             * Swing 会调用这个方法来了解图标的尺寸，以便为图标预留空间
             *
             * @return 返回图标的宽度（像素）
             */
            @Override
            public int getIconWidth() {
                return width;
            }

            /**
             * 获取图标高度的方法
             *
             * @return 返回图标的高度（像素）
             */
            @Override
            public int getIconHeight() {
                return height;
            }
        };
    }
}
