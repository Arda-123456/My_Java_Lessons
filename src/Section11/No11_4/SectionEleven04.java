package Section11.No11_4;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class SectionEleven04 {
    /**
     * 11.4 常用面板
     *
     * 在 Swing 中，面板（Panel）是一种中间容器，用于将多个组件组合在一起，形成更复杂的布局结构。
     * 面板不能独立显示，必须添加到顶层容器（如 JFrame）中。Swing 提供了多种面板，其中最常用的是
     * JPanel 和 JScrollPane。
     *
     *
     * ==============================================================================
     * 11.4.1 JPanel 面板
     * ==============================================================================
     *
     * JPanel 是最常用的中间容器，它是一个轻量级容器，可以包含其他组件，也可以嵌套使用。
     * JPanel 默认使用 FlowLayout 布局管理器，可以通过构造方法或 setLayout() 方法指定其他布局。
     *
     * 常用构造方法：
     * | 构造方法                       | 功能描述                               |
     * |-------------------------------|----------------------------------------|
     * | JPanel()                      | 创建一个默认 FlowLayout 的面板         |
     * | JPanel(LayoutManager layout)  | 创建一个指定布局管理器的面板           |
     *
     * 常用方法：
     * | 方法名                                | 功能描述                       |
     * |---------------------------------------|--------------------------------|
     * | add(Component comp)                   | 向面板中添加组件               |
     * | setLayout(LayoutManager manager)      | 设置面板的布局管理器           |
     * | setBackground(Color bg)               | 设置面板的背景颜色             |
     * | setBorder(Border border)              | 设置面板的边框                 |
     *
     * JPanel 的特点：
     * - 默认使用 FlowLayout 布局
     * - 可以嵌套使用（面板中可以再放面板）
     * - 可以设置边框（如 TitledBorder、EmptyBorder 等）
     * - 可以设置背景颜色和透明度
     *
     *
     * ==============================================================================
     * 11.4.2 JScrollPane 滚动面板
     * ==============================================================================
     *
     * JScrollPane 为组件提供滚动功能，当组件的内容超出可视区域时，可以通过滚动条来查看全部内容。
     * JScrollPane 常用于包裹 JTextArea、JList、JTable 等组件。
     *
     * 常用构造方法：
     * | 构造方法                       | 功能描述                                   |
     * |-------------------------------|--------------------------------------------|
     * | JScrollPane()                 | 创建一个空的滚动面板                       |
     * | JScrollPane(Component view)   | 创建一个包含指定组件的滚动面板             |
     *
     * 常用方法：
     * | 方法名                                              | 功能描述                   |
     * |-----------------------------------------------------|----------------------------|
     * | setHorizontalScrollBarPolicy(int policy)            | 设置水平滚动条策略         |
     * | setVerticalScrollBarPolicy(int policy)              | 设置垂直滚动条策略         |
     *
     * 滚动条策略常量：
     * | 常量                                    | 功能描述                   |
     * |-----------------------------------------|----------------------------|
     * | HORIZONTAL_SCROLLBAR_ALWAYS             | 水平滚动条始终显示         |
     * | HORIZONTAL_SCROLLBAR_AS_NEEDED          | 水平滚动条需要时显示（默认）|
     * | HORIZONTAL_SCROLLBAR_NEVER              | 水平滚动条从不显示         |
     * | VERTICAL_SCROLLBAR_ALWAYS               | 垂直滚动条始终显示         |
     * | VERTICAL_SCROLLBAR_AS_NEEDED            | 垂直滚动条需要时显示（默认）|
     * | VERTICAL_SCROLLBAR_NEVER                | 垂直滚动条从不显示         |
     */

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            demoMultiplePanels();
            demoNestedPanels();
            demoScrollPane();
            demoScrollBarPolicies();
        });
    }

    static void demoMultiplePanels() {
        JFrame frame = new JFrame("JPanel 示例 - 多个面板");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new GridLayout(1, 3, 10, 10));

        JPanel redPanel = new JPanel();
        redPanel.setBackground(Color.RED);
        redPanel.add(new JLabel("红色面板"));

        JPanel greenPanel = new JPanel();
        greenPanel.setBackground(Color.GREEN);
        greenPanel.add(new JLabel("绿色面板"));

        JPanel bluePanel = new JPanel();
        bluePanel.setBackground(Color.BLUE);
        bluePanel.add(new JLabel("蓝色面板"));

        frame.add(redPanel);
        frame.add(greenPanel);
        frame.add(bluePanel);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    static void demoNestedPanels() {
        JFrame frame = new JFrame("JPanel 示例 - 嵌套面板");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);

        JPanel outerPanel = new JPanel(new BorderLayout());
        outerPanel.setBorder(new TitledBorder("外部面板 (BorderLayout)"));

        JPanel northPanel = new JPanel();
        northPanel.setBackground(Color.LIGHT_GRAY);
        northPanel.add(new JLabel("北部面板"));
        outerPanel.add(northPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new FlowLayout());
        centerPanel.setBackground(Color.YELLOW);
        centerPanel.setBorder(new TitledBorder("中部面板 (FlowLayout)"));
        centerPanel.add(new JButton("按钮1"));
        centerPanel.add(new JButton("按钮2"));
        centerPanel.add(new JButton("按钮3"));
        outerPanel.add(centerPanel, BorderLayout.CENTER);

        JPanel southPanel = new JPanel();
        southPanel.setBackground(Color.LIGHT_GRAY);
        southPanel.add(new JLabel("南部面板"));
        outerPanel.add(southPanel, BorderLayout.SOUTH);

        frame.add(outerPanel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    static void demoScrollPane() {
        JFrame frame = new JFrame("JScrollPane 示例 - 滚动面板");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);

        JTextArea textArea = new JTextArea();
        for (int i = 1; i <= 50; i++) {
            textArea.append("第 " + i + " 行：这是一段很长的文本内容，用于演示 JScrollPane 的滚动功能。\n");
        }
        textArea.setLineWrap(true);

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBorder(new TitledBorder("带滚动条的文本区域"));

        frame.add(scrollPane);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    static void demoScrollBarPolicies() {
        JFrame frame = new JFrame("JScrollPane 示例 - 滚动条策略");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new GridLayout(2, 2, 5, 5));

        String longText = "这是一段较长的文本内容，用于测试不同的滚动条策略设置。".repeat(5);

        JScrollPane alwaysPane = new JScrollPane(new JTextArea(longText));
        alwaysPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);
        alwaysPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        alwaysPane.setBorder(new TitledBorder("ALWAYS"));

        JScrollPane asNeededPane = new JScrollPane(new JTextArea(longText));
        asNeededPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        asNeededPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        asNeededPane.setBorder(new TitledBorder("AS_NEEDED"));

        JScrollPane neverPane = new JScrollPane(new JTextArea(longText));
        neverPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        neverPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        neverPane.setBorder(new TitledBorder("NEVER"));

        JPanel infoPanel = new JPanel();
        infoPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.add(new JLabel("滚动条策略说明："));
        infoPanel.add(new JLabel("ALWAYS - 始终显示"));
        infoPanel.add(new JLabel("AS_NEEDED - 需要时显示"));
        infoPanel.add(new JLabel("NEVER - 从不显示"));

        frame.add(alwaysPane);
        frame.add(asNeededPane);
        frame.add(neverPane);
        frame.add(infoPanel);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
