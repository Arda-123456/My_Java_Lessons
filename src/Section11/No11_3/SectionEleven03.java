package Section11.No11_3;

import javax.swing.*;
import java.awt.*;

public class SectionEleven03 {
    /**
     * 11.3 常用布局管理器
     *
     * 布局管理器(Layout Manager)负责管理容器中组件的大小和位置。使用布局管理器可以使GUI界面在不同平台
     * 和不同窗口大小下都能正确显示。Swing提供了多种布局管理器，每种布局管理器都有不同的排列策略。
     *
     *
     * ==============================================================================
     * 11.3.1 FlowLayout流布局管理器
     * ==============================================================================
     *
     * FlowLayout是最简单的布局管理器，组件按照从左到右的顺序排列，一行排满后自动换行。FlowLayout是
     * JPanel的默认布局管理器。
     *
     * FlowLayout构造方法：
     * | 构造方法                                  | 功能描述                             |
     * |-------------------------------------------|--------------------------------------|
     * | FlowLayout()                              | 创建居中对齐、默认间距的流布局       |
     * | FlowLayout(int align)                     | 创建指定对齐方式、默认间距的流布局   |
     * | FlowLayout(int align, int hgap, int vgap) | 创建指定对齐方式和间距的流布局       |
     *
     * FlowLayout对齐常量：
     * | 常量名    | 值 | 功能描述       |
     * |-----------|----|----------------|
     * | LEFT      | 0  | 左对齐         |
     * | CENTER    | 1  | 居中对齐(默认) |
     * | RIGHT     | 2  | 右对齐         |
     * | LEADING   | 3  | 与容器起始边对齐|
     * | TRAILING  | 4  | 与容器结束边对齐|
     *
     * FlowLayout特点：
     * - 组件按添加顺序从左到右排列
     * - 一行排满后自动换到下一行
     * - 组件保持自身首选大小
     * - 默认居中对齐，水平和垂直间距为5像素
     *
     *
     * ==============================================================================
     * 11.3.2 BorderLayout边界布局管理器
     * ==============================================================================
     *
     * BorderLayout将容器分为5个区域：北(NORTH)、南(SOUTH)、东(EAST)、西(WEST)、中(CENTER)。
     * BorderLayout是JFrame的默认布局管理器。
     *
     * BorderLayout构造方法：
     * | 构造方法                                  | 功能描述                         |
     * |-------------------------------------------|----------------------------------|
     * | BorderLayout()                            | 创建默认间距的边界布局           |
     * | BorderLayout(int hgap, int vgap)          | 创建指定间距的边界布局           |
     *
     * BorderLayout区域常量：
     * | 常量名  | 功能描述                     |
     * |---------|------------------------------|
     * | NORTH   | 北边(上方)，占据整行宽度     |
     * | SOUTH   | 南边(下方)，占据整行宽度     |
     * | EAST    | 东边(右侧)，占据剩余高度     |
     * | WEST    | 西边(左侧)，占据剩余高度     |
     * | CENTER  | 中间，占据剩余所有空间       |
     *
     * BorderLayout特点：
     * - 每个区域只能放置一个组件
     * - 如果向同一区域添加多个组件，后添加的会覆盖先添加的
     * - NORTH和SOUTH区域会占据整行宽度，高度为组件首选高度
     * - EAST和WEST区域占据剩余高度，宽度为组件首选宽度
     * - CENTER区域占据剩余的所有空间
     * - 不指定区域时默认添加到CENTER
     *
     *
     * ==============================================================================
     * 11.3.3 GridLayout网格布局管理器
     * ==============================================================================
     *
     * GridLayout将容器分为规则的网格，每个单元格大小相等，组件按从左到右、从上到下的顺序添加到网格中。
     *
     * GridLayout构造方法：
     * | 构造方法                                          | 功能描述                     |
     * |---------------------------------------------------|------------------------------|
     * | GridLayout()                                      | 创建单行单列的网格布局       |
     * | GridLayout(int rows, int cols)                    | 创建指定行列的网格布局       |
     * | GridLayout(int rows, int cols, int hgap, int vgap)| 创建指定行列和间距的网格布局 |
     *
     * GridLayout特点：
     * - 所有单元格大小相等
     * - 组件按从左到右、从上到下的顺序添加
     * - 组件会被拉伸以填满整个单元格
     * - 如果rows或cols为0，则该维度会根据组件数量自动计算
     * - 默认间距为0
     *
     *
     * ==============================================================================
     * 补充知识点：三种布局管理器对比
     * ==============================================================================
     *
     * | 特性         | FlowLayout        | BorderLayout      | GridLayout        |
     * |-------------|-------------------|-------------------|-------------------|
     * | 默认容器     | JPanel            | JFrame            | -                 |
     * | 排列方式     | 从左到右流式排列  | 东南西北中5个区域 | 规则网格          |
     * | 组件大小     | 保持首选大小      | 根据区域拉伸      | 所有单元格等大    |
     * | 换行/换行    | 自动换行          | 不换行            | 按网格排列        |
     * | 适用场景     | 按钮组、简单表单  | 整体框架布局      | 计算器键盘、表格  |
     *
     *
     * ==============================================================================
     * 补充知识点：布局管理器使用建议
     * ==============================================================================
     *
     * 1. 复杂界面应该使用嵌套布局：外层使用BorderLayout，内层使用FlowLayout或GridLayout
     * 2. 不要过度依赖单一布局管理器，合理组合使用效果更好
     * 3. 如果需要精确控制组件位置和大小，可以使用绝对布局(setLayout(null) + setBounds())
     *    但不推荐，因为无法适应不同分辨率和窗口大小
     * 4. 其他常用布局管理器：
     *    - CardLayout：卡片布局，同一时间只显示一个组件
     *    - GridBagLayout：最灵活的布局管理器，可以精确控制每个组件的大小和位置
     *    - BoxLayout：箱式布局，沿水平或垂直方向排列组件
     */

    public static void main(String[] args) {
        System.out.println("===== 示例1：FlowLayout流布局 =====");

        SwingUtilities.invokeLater(() -> {
            JFrame flowFrame = new JFrame("FlowLayout演示");
            flowFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            flowFrame.setSize(400, 300);
            flowFrame.setLocationRelativeTo(null);

            JPanel mainPanel = new JPanel();
            mainPanel.setLayout(new BorderLayout());

            JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
            leftPanel.setBorder(BorderFactory.createTitledBorder("左对齐(LEFT)"));
            leftPanel.add(new JButton("按钮1"));
            leftPanel.add(new JButton("按钮2"));
            leftPanel.add(new JButton("按钮3"));
            leftPanel.add(new JButton("按钮4"));
            leftPanel.add(new JButton("按钮5"));

            JPanel centerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
            centerPanel.setBorder(BorderFactory.createTitledBorder("居中对齐(CENTER)"));
            centerPanel.add(new JButton("按钮1"));
            centerPanel.add(new JButton("按钮2"));
            centerPanel.add(new JButton("按钮3"));
            centerPanel.add(new JButton("按钮4"));
            centerPanel.add(new JButton("按钮5"));

            JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
            rightPanel.setBorder(BorderFactory.createTitledBorder("右对齐(RIGHT)"));
            rightPanel.add(new JButton("按钮1"));
            rightPanel.add(new JButton("按钮2"));
            rightPanel.add(new JButton("按钮3"));
            rightPanel.add(new JButton("按钮4"));
            rightPanel.add(new JButton("按钮5"));

            mainPanel.add(leftPanel, BorderLayout.NORTH);
            mainPanel.add(centerPanel, BorderLayout.CENTER);
            mainPanel.add(rightPanel, BorderLayout.SOUTH);

            flowFrame.add(mainPanel);
            flowFrame.setVisible(true);

            System.out.println("FlowLayout对齐常量：");
            System.out.println("  LEFT = " + FlowLayout.LEFT);
            System.out.println("  CENTER = " + FlowLayout.CENTER);
            System.out.println("  RIGHT = " + FlowLayout.RIGHT);
            System.out.println("  LEADING = " + FlowLayout.LEADING);
            System.out.println("  TRAILING = " + FlowLayout.TRAILING);
        });

        System.out.println("\n===== 示例2：BorderLayout边界布局 =====");

        SwingUtilities.invokeLater(() -> {
            JFrame borderFrame = new JFrame("BorderLayout演示");
            borderFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            borderFrame.setSize(400, 300);

            Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
            borderFrame.setLocation(
                (screenSize.width - 400) / 2 + 50,
                (screenSize.height - 300) / 2 + 50
            );

            borderFrame.add(new JButton("北(NORTH)"), BorderLayout.NORTH);
            borderFrame.add(new JButton("南(SOUTH)"), BorderLayout.SOUTH);
            borderFrame.add(new JButton("东(EAST)"), BorderLayout.EAST);
            borderFrame.add(new JButton("西(WEST)"), BorderLayout.WEST);
            borderFrame.add(new JButton("中(CENTER)"), BorderLayout.CENTER);

            borderFrame.setVisible(true);

            System.out.println("BorderLayout区域常量：");
            System.out.println("  NORTH = " + BorderLayout.NORTH);
            System.out.println("  SOUTH = " + BorderLayout.SOUTH);
            System.out.println("  EAST = " + BorderLayout.EAST);
            System.out.println("  WEST = " + BorderLayout.WEST);
            System.out.println("  CENTER = " + BorderLayout.CENTER);

            BorderLayout layout = (BorderLayout) borderFrame.getContentPane().getLayout();
            System.out.println("BorderLayout水平间距：" + layout.getHgap());
            System.out.println("BorderLayout垂直间距：" + layout.getVgap());
        });

        System.out.println("\n===== 示例3：GridLayout网格布局 =====");

        SwingUtilities.invokeLater(() -> {
            JFrame gridFrame = new JFrame("GridLayout演示");
            gridFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            gridFrame.setSize(400, 300);

            Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
            gridFrame.setLocation(
                (screenSize.width - 400) / 2 + 100,
                (screenSize.height - 300) / 2 + 100
            );

            gridFrame.setLayout(new GridLayout(3, 3, 5, 5));

            for (int i = 1; i <= 9; i++) {
                gridFrame.add(new JButton("按钮" + i));
            }

            gridFrame.setVisible(true);

            System.out.println("GridLayout 3x3网格已创建");
            System.out.println("每个按钮占据等大的单元格");
            System.out.println("水平间距：5，垂直间距：5");
        });

        System.out.println("\n===== 示例4：布局切换演示 =====");

        SwingUtilities.invokeLater(() -> {
            JFrame switchFrame = new JFrame("布局切换演示");
            switchFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            switchFrame.setSize(400, 300);
            switchFrame.setLocationRelativeTo(null);

            JPanel contentPanel = new JPanel();
            JButton[] buttons = new JButton[6];
            for (int i = 0; i < buttons.length; i++) {
                buttons[i] = new JButton("按钮" + (i + 1));
                contentPanel.add(buttons[i]);
            }

            JPanel controlPanel = new JPanel();
            controlPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));

            JButton btnFlow = new JButton("FlowLayout");
            JButton btnBorder = new JButton("BorderLayout");
            JButton btnGrid = new JButton("GridLayout");

            btnFlow.addActionListener(e -> {
                contentPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));
                contentPanel.removeAll();
                for (JButton btn : buttons) {
                    contentPanel.add(btn);
                }
                contentPanel.revalidate();
                contentPanel.repaint();
                System.out.println("已切换为FlowLayout");
            });

            btnBorder.addActionListener(e -> {
                contentPanel.setLayout(new BorderLayout(5, 5));
                contentPanel.removeAll();
                contentPanel.add(buttons[0], BorderLayout.NORTH);
                contentPanel.add(buttons[1], BorderLayout.SOUTH);
                contentPanel.add(buttons[2], BorderLayout.EAST);
                contentPanel.add(buttons[3], BorderLayout.WEST);
                contentPanel.add(buttons[4], BorderLayout.CENTER);
                contentPanel.revalidate();
                contentPanel.repaint();
                System.out.println("已切换为BorderLayout");
            });

            btnGrid.addActionListener(e -> {
                contentPanel.setLayout(new GridLayout(2, 3, 5, 5));
                contentPanel.removeAll();
                for (JButton btn : buttons) {
                    contentPanel.add(btn);
                }
                contentPanel.revalidate();
                contentPanel.repaint();
                System.out.println("已切换为GridLayout");
            });

            controlPanel.add(btnFlow);
            controlPanel.add(btnBorder);
            controlPanel.add(btnGrid);

            switchFrame.add(controlPanel, BorderLayout.NORTH);
            switchFrame.add(contentPanel, BorderLayout.CENTER);

            switchFrame.setVisible(true);

            System.out.println("布局切换窗口已创建");
            System.out.println("点击按钮可切换不同的布局管理器");
            System.out.println("注意：切换布局后需要调用revalidate()和repaint()");
        });
    }
}
