package My_Java_Lessons.Section11.No11_4;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class SectionEleven04 {
    /**
     * 11.4 常用面板
     * <p>
     * 在 Swing 中，面板（Panel）是一种中间容器，用于将多个组件组合在一起，形成更复杂的布局结构。
     * 面板不能独立显示，必须添加到顶层容器（如 JFrame）中。Swing 提供了多种面板，其中最常用的是
     * JPanel 和 JScrollPane。
     * <p>
     * <p>
     * ==============================================================================
     * 11.4.1 JPanel 面板
     * ==============================================================================
     * <p>
     * JPanel 是最常用的中间容器，继承自 java.awt.Container，它是一个轻量级容器，可以包含其他组件，也可以嵌套使用，但不能独立显示，必须依赖于
     * 顶层容器（如 JFrame、JDialog、JApplet（已过时）、JWindow）。
     * JPanel 默认使用 FlowLayout 布局管理器，可以通过构造方法或 setLayout() 方法指定其他布局。
     * <p>
     * 常用构造方法：
     * | 构造方法                       | 功能描述                               |
     * |-------------------------------|----------------------------------------|
     * | JPanel()                      | 创建一个默认 FlowLayout 的面板         |
     * | JPanel(LayoutManager layout)  | 创建一个指定布局管理器的面板           |
     * <p>
     * 常用方法：
     * | 方法名                                | 功能描述                       |
     * |---------------------------------------|--------------------------------|
     * | add(Component comp)                   | 向面板中添加组件               |
     * | setLayout(LayoutManager manager)      | 设置面板的布局管理器           |
     * | setBackground(Color bg)               | 设置面板的背景颜色             |
     * | setBorder(Border border)              | 设置面板的边框                 |
     * <p>
     * JPanel 的特点：
     * - 默认使用 FlowLayout 布局
     * - 可以嵌套使用（面板中可以再放面板）
     * - 可以设置边框（如 TitledBorder、EmptyBorder 等）
     * - 可以设置背景颜色和透明度
     * <p>
     * <p>
     * ==============================================================================
     * 11.4.2 JScrollPane 滚动面板
     * ==============================================================================
     * <p>
     * JScrollPane 为组件提供滚动功能，当组件的内容超出可视区域时，可以通过滚动条来查看全部内容。
     * JScrollPane 常用于包裹 JTextArea、JList、JTable 等组件。
     * <p>
     * 常用构造方法：
     * | 构造方法                       | 功能描述                                   |
     * |-------------------------------|--------------------------------------------|
     * | JScrollPane()                 | 创建一个空的滚动面板                       |
     * | JScrollPane(Component view)   | 创建一个包含指定组件的滚动面板             |
     * <p>
     * 常用方法：
     * | 方法名                                              | 功能描述                   |
     * |-----------------------------------------------------|----------------------------|
     * | setHorizontalScrollBarPolicy(int policy)            | 设置水平滚动条策略         |
     * | setVerticalScrollBarPolicy(int policy)              | 设置垂直滚动条策略         |
     * <p>
     * 滚动条策略常量：
     * | 常量                                    | 功能描述                   |
     * |-----------------------------------------|----------------------------|
     * | HORIZONTAL_SCROLLBAR_ALWAYS             | 水平滚动条始终显示         |
     * | HORIZONTAL_SCROLLBAR_AS_NEEDED          | 水平滚动条需要时显示（默认）|
     * | HORIZONTAL_SCROLLBAR_NEVER              | 水平滚动条从不显示         |
     * | VERTICAL_SCROLLBAR_ALWAYS               | 垂直滚动条始终显示         |
     * | VERTICAL_SCROLLBAR_AS_NEEDED            | 垂直滚动条需要时显示（默认）|
     * | VERTICAL_SCROLLBAR_NEVER                | 垂直滚动条从不显示         |
     *
     *
     * ==============================================================================
     * 补充知识点：常用边框类型
     * ==============================================================================
     *
     * Swing 提供了多种边框类型，用于美化面板外观：
     *
     * | 边框类型            | 功能描述                                   |
     * |---------------------|--------------------------------------------|
     * | TitledBorder        | 带标题的边框，常用于分组显示               |
     * | EmptyBorder         | 空边框，只留空白，不显示边框线             |
     * | LineBorder          | 线条边框，显示简单的线条                   |
     * | EtchedBorder        | 蚀刻边框，有立体感的凹陷或凸起效果         |
     * | BevelBorder         | 斜面边框，有凸起或凹陷的斜面效果           |
     * | CompoundBorder      | 复合边框，可以组合两个边框                 |
     *
     * 示例：
     * panel.setBorder(BorderFactory.createTitledBorder("标题"));
     * panel.setBorder(new EmptyBorder(10, 10, 10, 10)); // 上右下左留白
     */

    public static void main(String[] args) {
        // 在事件分发线程(EDT)上执行所有GUI操作
        // 这是Swing开发的标准做法，避免界面显示异常
        SwingUtilities.invokeLater(() -> {
            demoMultiplePanels();     // 示例1：演示多个彩色面板
            demoNestedPanels();       // 示例2：演示面板嵌套使用
            demoScrollPane();         // 示例3：演示滚动面板
            demoScrollBarPolicies();  // 示例4：演示滚动条策略
        });
    }

    /**
     * 示例 1：多个面板演示
     * 说明：演示如何创建多个不同颜色背景的面板
     *       使用 GridLayout 布局将窗口分为 1 行 3 列，每个格子放一个面板
     */
    static void demoMultiplePanels() {
        // 第一步：创建窗口，标题为"JPanel 示例 - 多个面板"
        JFrame frame = new JFrame("JPanel 示例 - 多个面板");

        // 第二步：设置窗口关闭行为，DISPOSE_ON_CLOSE 表示关闭时释放资源
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // 第三步：设置窗口大小（400x300像素）
        frame.setSize(400, 300);

        // 第四步：设置窗口的布局管理器为 GridLayout（网格布局）
        // new GridLayout(1, 3, 10, 10) 表示：
        //   第一个参数 1：1行
        //   第二个参数 3：3列
        //   第三个参数 10：组件之间的水平间距为10像素
        //   第四个参数 10：组件之间的垂直间距为10像素
        // 这样窗口会被分为3个等大的格子，水平排列
        frame.setLayout(new GridLayout(1, 3, 10, 10));

        // --- 创建红色面板 ---
        // 第一步：创建一个 JPanel 对象
        // JPanel 默认使用 FlowLayout 布局，所以组件会居中显示
        JPanel redPanel = new JPanel();

        // 第二步：设置面板的背景颜色为红色
        // setBackground() 方法接受一个 Color 对象
        redPanel.setBackground(Color.RED);

        // 第三步：向面板中添加一个标签组件
        // new JLabel("红色面板") 创建一个显示"红色面板"文字的标签
        redPanel.add(new JLabel("红色面板"));

        // --- 创建绿色面板 ---
        // 同样的步骤创建绿色面板
        JPanel greenPanel = new JPanel();
        greenPanel.setBackground(Color.GREEN);
        greenPanel.add(new JLabel("绿色面板"));

        // --- 创建蓝色面板 ---
        // 同样的步骤创建蓝色面板
        JPanel bluePanel = new JPanel();
        bluePanel.setBackground(Color.BLUE);
        bluePanel.add(new JLabel("蓝色面板"));

        // 第五步：将三个面板依次添加到窗口中
        // 因为窗口使用的是 GridLayout 布局，三个面板会自动按从左到右的顺序排列
        frame.add(redPanel);   // 左边格子
        frame.add(greenPanel); // 中间格子
        frame.add(bluePanel);  // 右边格子

        // 第六步：让窗口在屏幕中央显示
        frame.setLocationRelativeTo(null);

        // 第七步：显示窗口
        frame.setVisible(true);
    }

    /**
     * 示例 2：嵌套面板演示
     * 说明：演示面板的嵌套使用（面板中再放面板）
     *       这是实际开发中最常用的布局方式：外层用 BorderLayout 划分大区域，
     *       每个区域内部再用不同的布局管理器放置子组件
     */
    static void demoNestedPanels() {
        // 创建窗口
        JFrame frame = new JFrame("JPanel 示例 - 嵌套面板");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);

        // --- 创建外部面板（最外层容器）---
        // 创建一个使用 BorderLayout 布局的面板
        // BorderLayout 将面板分为5个区域：上、下、左、右、中
        JPanel outerPanel = new JPanel(new BorderLayout());

        // 设置外部面板的边框为 TitledBorder（带标题的边框）
        // 这样面板周围会有一个边框，边框上方显示"外部面板 (BorderLayout)"的文字
        // TitledBorder 常用于将一组相关的组件框在一起，方便用户理解
        outerPanel.setBorder(new TitledBorder("外部面板 (BorderLayout)"));

        // --- 创建北部面板（上方区域）---
        JPanel northPanel = new JPanel(); // 默认使用 FlowLayout
        northPanel.setBackground(Color.LIGHT_GRAY); // 设置背景色为浅灰色
        northPanel.add(new JLabel("北部面板")); // 添加一个标签

        // 将北部面板添加到外部面板的 NORTH 区域（上方）
        outerPanel.add(northPanel, BorderLayout.NORTH);

        // --- 创建中部面板（中间区域）---
        // 创建一个使用 FlowLayout 布局的面板
        JPanel centerPanel = new JPanel(new FlowLayout());
        centerPanel.setBackground(Color.YELLOW); // 设置背景色为黄色

        // 设置中部面板的边框为带标题的边框
        centerPanel.setBorder(new TitledBorder("中部面板 (FlowLayout)"));

        // 在中部面板中添加3个按钮
        // 因为使用的是 FlowLayout，按钮会从左到右排列
        centerPanel.add(new JButton("按钮1"));
        centerPanel.add(new JButton("按钮2"));
        centerPanel.add(new JButton("按钮3"));

        // 将中部面板添加到外部面板的 CENTER 区域（中间）
        outerPanel.add(centerPanel, BorderLayout.CENTER);

        // --- 创建南部面板（下方区域）---
        JPanel southPanel = new JPanel();
        southPanel.setBackground(Color.LIGHT_GRAY);
        southPanel.add(new JLabel("南部面板"));

        // 将南部面板添加到外部面板的 SOUTH 区域（下方）
        outerPanel.add(southPanel, BorderLayout.SOUTH);

        // 将外部面板添加到窗口中
        frame.add(outerPanel);

        // 窗口居中显示
        frame.setLocationRelativeTo(null);

        // 显示窗口
        frame.setVisible(true);
    }

    /**
     * 示例 3：滚动面板演示
     * 说明：演示 JScrollPane 的用法
     *       当 JTextArea 中的文本内容超出可视区域时，JScrollPane 会自动显示滚动条
     */
    static void demoScrollPane() {
        // 创建窗口
        JFrame frame = new JFrame("JScrollPane 示例 - 滚动面板");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);

        // --- 创建文本区域 ---
        // JTextArea 是一个多行文本输入/显示组件
        JTextArea textArea = new JTextArea();

        // 使用循环向文本区域添加50行文本
        // append() 方法在文本末尾追加内容
        // "\n" 表示换行符
        for (int i = 1; i <= 50; i++) {
            textArea.append("第 " + i + " 行：这是一段很长的文本内容，用于演示 JScrollPane 的滚动功能。\n");
        }

        // 设置文本区域的自动换行功能
        // setLineWrap(true) 表示当一行文字太长时，自动换到下一行显示
        // 如果不设置这个，文本会一直向右延伸，只能通过水平滚动条查看
        textArea.setLineWrap(true);

        // --- 创建滚动面板 ---
        // 将文本区域包裹在 JScrollPane 中
        // new JScrollPane(textArea) 表示：创建一个滚动面板，并将 textArea 作为其内容
        // 当 textArea 的内容超出可视区域时，JScrollPane 会自动显示滚动条
        JScrollPane scrollPane = new JScrollPane(textArea);

        // 设置滚动面板的边框为带标题的边框
        scrollPane.setBorder(new TitledBorder("带滚动条的文本区域"));

        // 将滚动面板添加到窗口中
        // JFrame 默认使用 BorderLayout，不指定区域时默认添加到 CENTER
        frame.add(scrollPane);

        // 窗口居中显示
        frame.setLocationRelativeTo(null);

        // 显示窗口
        frame.setVisible(true);
    }

    /**
     * 示例 4：滚动条策略演示
     * 说明：演示 JScrollPane 的三种滚动条策略
     *       ALWAYS：始终显示滚动条
     *       AS_NEEDED：需要时才显示滚动条（默认）
     *       NEVER：从不显示滚动条
     */
    static void demoScrollBarPolicies() {
        // 创建窗口
        JFrame frame = new JFrame("JScrollPane 示例 - 滚动条策略");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);

        // 设置窗口的布局为 GridLayout，2行2列，间距5像素
        // 这样窗口会被分为4个等大的格子
        frame.setLayout(new GridLayout(2, 2, 5, 5));

        // 创建一段较长的测试文本
        // String.repeat(5) 表示将字符串重复5次，相当于写了5遍相同的文字
        String longText = "这是一段较长的文本内容，用于测试不同的滚动条策略设置。".repeat(5);

        // --- 第一个滚动面板：ALWAYS 策略 ---
        // 创建一个包含文本区域的滚动面板
        JScrollPane alwaysPane = new JScrollPane(new JTextArea(longText));

        // 设置水平滚动条策略为 ALWAYS（始终显示）
        // 即使内容没有超出可视区域，水平滚动条也会一直显示
        alwaysPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);

        // 设置垂直滚动条策略为 ALWAYS（始终显示）
        alwaysPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        // 设置边框，显示"ALWAYS"标题
        alwaysPane.setBorder(new TitledBorder("ALWAYS"));

        // --- 第二个滚动面板：AS_NEEDED 策略 ---
        // AS_NEEDED 是默认策略，表示只有当内容超出可视区域时才显示滚动条
        JScrollPane asNeededPane = new JScrollPane(new JTextArea(longText));
        asNeededPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        asNeededPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        asNeededPane.setBorder(new TitledBorder("AS_NEEDED"));

        // --- 第三个滚动面板：NEVER 策略 ---
        // NEVER 表示从不显示滚动条，即使内容超出可视区域也不显示
        // 这意味着超出的内容将无法查看
        JScrollPane neverPane = new JScrollPane(new JTextArea(longText));
        neverPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        neverPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        neverPane.setBorder(new TitledBorder("NEVER"));

        // --- 第四个面板：信息面板 ---
        // 创建一个用于显示说明信息的面板
        JPanel infoPanel = new JPanel();

        // 设置 EmptyBorder（空边框）
        // new EmptyBorder(10, 10, 10, 10) 表示：上、右、下、左各留10像素的空白
        // EmptyBorder 不显示边框线，只是留出空白，让内容不会紧贴边缘
        infoPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // 设置布局为 BoxLayout，沿 Y 轴（垂直方向）排列组件
        // BoxLayout.Y_AXIS 表示组件从上到下垂直排列
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));

        // 添加4个标签，每个标签占一行
        infoPanel.add(new JLabel("滚动条策略说明："));
        infoPanel.add(new JLabel("ALWAYS - 始终显示"));
        infoPanel.add(new JLabel("AS_NEEDED - 需要时显示"));
        infoPanel.add(new JLabel("NEVER - 从不显示"));

        // 将四个面板依次添加到窗口中
        // 因为窗口使用的是 GridLayout(2,2)，四个面板会按从左到右、从上到下的顺序排列
        // 第一行：alwaysPane（左上）、asNeededPane（右上）
        // 第二行：neverPane（左下）、infoPanel（右下）
        frame.add(alwaysPane);
        frame.add(asNeededPane);
        frame.add(neverPane);
        frame.add(infoPanel);

        // 窗口居中显示
        frame.setLocationRelativeTo(null);

        // 显示窗口
        frame.setVisible(true);
    }
}
