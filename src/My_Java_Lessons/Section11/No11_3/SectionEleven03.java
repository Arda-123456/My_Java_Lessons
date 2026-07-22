package My_Java_Lessons.Section11.No11_3;

import javax.swing.*;
import java.awt.*;

public class SectionEleven03 {
    /**
     * 11.3 常用布局管理器
     *
     * 在Swing中，每个组件在容器中都有一个具体的位置和大小，而在容器中摆放各种组件时很难判断其具体位置和大小。使用布局管理器比程序员直接在容器中控制
     * Swing组件的位置和大小要方便得多。可以更加轻松有效地处理整个窗体的布局从而创建美观的GUI界面。Swing提供的布局管理器有FlowLayout（流式布局
     * 管理器）、BorderLayout（边界布局管理器）、GridLayout（网格布局管理器）、GridBagLayout（网格布局管理器）和SpringLayout（弹簧布局管
     * 理器）。这些布局管理器都继承自LayoutManager接口，位于java.awt包中，LayoutManager接口定义了布局管理器必须实现的方法。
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
     * | FlowLayout()                              | 创建居中对齐、默认间距(5像素)的流布局 |
     * | FlowLayout(int align)                     | 创建指定对齐方式、默认间距(5像素)的流布局 |
     * | FlowLayout(int align, int hgap, int vgap) | 创建指定对齐方式和间距的流布局，其中align为对 |
     * |                                           | 齐方式，hgap和vgap分别为水平和垂直间距。 |
     *
     * FlowLayout对齐常量（align）：
     * | 常量名      | 值 | 功能描述        |
     * |-----------|----|----------------|
     * | LEFT      | 0  | 左对齐          |
     * | CENTER    | 1  | 居中对齐（默认） |
     * | RIGHT     | 2  | 右对齐          |
     * | LEADING   | 3  | 与容器起始边对齐 |
     * | TRAILING  | 4  | 与容器结束边对齐 |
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
     * 创建完窗体后，在默认不指定窗体布局的情况下，Swing组件的布局模式是边界布局BorderLayout：
     * BorderLayout将容器分为5个区域：北(NORTH)、南(SOUTH)、东(EAST)、西(WEST)、中(CENTER)。
     * BorderLayout是JFrame的默认布局管理器。
     *
     * BorderLayout构造方法：
     * | 构造方法                                    | 功能描述                                            |
     * |---------------------------------------------|----------------------------------------------------|
     * | BorderLayout()                              | 创建默认间距的边界布局                              |
     * | BorderLayout(int hgap, int vgap)            | 创建指定间距的边界布局，其中hgap和vgap分别为水平和垂直间距。 |
     *
     * BorderLayout区域常量：
     * | 常量名  | 功能描述                     |
     * |---------|------------------------------|
     * | NORTH   | 北边(上方)，占据整行宽度     |
     * | SOUTH   | 南边(下方)，占据整行宽度     |
     * | EAST    | 东边(右侧)，占据剩余高度     |
     * | WEST    | 西边(左侧)，占据剩余高度     |
     * | CENTER  | 中间，占据剩余所有空间       |
     * 语法：
     * BorderLayout.NORTH
     * BorderLayout.SOUTH
     * BorderLayout.EAST
     * BorderLayout.WEST
     * BorderLayout.CENTER
     *
     * BorderLayout特点：
     * - 每个区域只能放置一个组件
     * - 如果向同一区域添加多个组件，后添加的会覆盖先添加的
     * - NORTH和SOUTH区域会占据整行宽度，高度为组件首选高度
     * - EAST和WEST区域占据剩余高度，宽度为组件首选宽度
     * - CENTER区域占据剩余的所有空间
     * - 不指定区域时默认添加到CENTER
     *
     * 使用add()方法向容器中添加组件时，可以同时指定组件的位置和大小。语法如下：
     * public Container add(Component comp, Object constraints)  //其中comp为组件对象，constraints为位置和大小约束
     *
     * add()方法有多个重载形式，常用的有：
     * - add(Component comp)
     * - add(Component comp, Object constraints)
     * - add(String name, Component comp)
     *
     *
     * ==============================================================================
     * 11.3.3 GridLayout网格布局管理器
     * ==============================================================================
     *
     * GridLayout将容器分为规则的网格，每个单元格大小相等，组件按行或列从网格的左上角开始，从左到右、从上到下的顺序添加到网格中。具体来说，如果指定
     * 了行数和列数，则组件会按行优先顺序添加；如果只指定了行数或列数，则组件会按行或列顺序添加。网格的个数由网格的行数和列数决定，比如3行2列的网格可
     * 以创建6个大小相等的单元格，容纳6个大小相等的组件。
     *
     * 网格布局管理器主要有以下常用的构造方法：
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
        // ========================================================================
        // 示例 1：FlowLayout流布局管理器演示
        // 说明：演示三种对齐方式（左对齐、居中对齐、右对齐）
        //       FlowLayout的特点：组件从左到右排列，一行排满后自动换行
        // ========================================================================
        System.out.println("===== 示例1：FlowLayout流布局 =====");

        // 使用SwingUtilities.invokeLater()确保在事件分发线程(EDT)上创建和显示GUI
        // 这是Swing开发的标准做法，避免界面显示异常
        SwingUtilities.invokeLater(() -> {
            // 第一步：创建窗口，标题为"FlowLayout演示"
            JFrame flowFrame = new JFrame("FlowLayout演示");

            // 第二步：设置窗口关闭行为，DISPOSE_ON_CLOSE表示关闭窗口时释放资源
            flowFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            // 第三步：设置窗口大小（400x300像素）
            flowFrame.setSize(400, 300);

            // 第四步：让窗口在屏幕中央显示
            // setLocationRelativeTo(null)表示相对于屏幕居中
            flowFrame.setLocationRelativeTo(null);

            // 第五步：创建一个主面板，使用BorderLayout布局
            // 为什么要用BorderLayout？因为我们需要把三个不同对齐方式的面板分别放在上、中、下三个位置
            JPanel mainPanel = new JPanel();
            mainPanel.setLayout(new BorderLayout());

            // --- 创建左对齐面板 ---
            // new FlowLayout(FlowLayout.LEFT, 10, 5) 表示：
            //   第一个参数 FlowLayout.LEFT：左对齐
            //   第二个参数 10：组件之间的水平间距为10像素
            //   第三个参数 5：组件之间的垂直间距为5像素
            JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
            // setBorder() 设置面板边框，createTitledBorder() 创建一个带标题的边框
            // 这样面板上方会显示"左对齐(LEFT)"的文字，方便区分
            leftPanel.setBorder(BorderFactory.createTitledBorder("左对齐(LEFT)"));
            // 添加5个按钮到左对齐面板
            leftPanel.add(new JButton("按钮1"));
            leftPanel.add(new JButton("按钮2"));
            leftPanel.add(new JButton("按钮3"));
            leftPanel.add(new JButton("按钮4"));
            leftPanel.add(new JButton("按钮5"));

            // --- 创建居中对齐面板 ---
            // FlowLayout.CENTER 是默认对齐方式
            JPanel centerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
            centerPanel.setBorder(BorderFactory.createTitledBorder("居中对齐(CENTER)"));
            centerPanel.add(new JButton("按钮1"));
            centerPanel.add(new JButton("按钮2"));
            centerPanel.add(new JButton("按钮3"));
            centerPanel.add(new JButton("按钮4"));
            centerPanel.add(new JButton("按钮5"));

            // --- 创建右对齐面板 ---
            JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
            rightPanel.setBorder(BorderFactory.createTitledBorder("右对齐(RIGHT)"));
            rightPanel.add(new JButton("按钮1"));
            rightPanel.add(new JButton("按钮2"));
            rightPanel.add(new JButton("按钮3"));
            rightPanel.add(new JButton("按钮4"));
            rightPanel.add(new JButton("按钮5"));

            // 第六步：将三个面板添加到主面板的不同区域
            // BorderLayout.NORTH = 上方区域，CENTER = 中间区域，SOUTH = 下方区域
            mainPanel.add(leftPanel, BorderLayout.NORTH);
            mainPanel.add(centerPanel, BorderLayout.CENTER);
            mainPanel.add(rightPanel, BorderLayout.SOUTH);

            // 第七步：将主面板添加到窗口中
            flowFrame.add(mainPanel);

            // 第八步：显示窗口
            flowFrame.setVisible(true);

            // ===== 在控制台输出FlowLayout的对齐常量值 =====
            System.out.println("FlowLayout对齐常量：");
            System.out.println("  LEFT = " + FlowLayout.LEFT);       // 0
            System.out.println("  CENTER = " + FlowLayout.CENTER);   // 1
            System.out.println("  RIGHT = " + FlowLayout.RIGHT);     // 2
            System.out.println("  LEADING = " + FlowLayout.LEADING); // 3
            System.out.println("  TRAILING = " + FlowLayout.TRAILING); // 4
        });

        // ========================================================================
        // 示例 2：BorderLayout边界布局管理器演示
        // 说明：演示BorderLayout的5个区域（北、南、东、西、中）
        //       BorderLayout是JFrame的默认布局管理器
        // ========================================================================
        System.out.println("\n===== 示例2：BorderLayout边界布局 =====");

        SwingUtilities.invokeLater(() -> {
            // 创建窗口
            JFrame borderFrame = new JFrame("BorderLayout演示");
            borderFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            borderFrame.setSize(400, 300);

            // 手动计算窗口位置，使其在屏幕中央偏右下50像素的位置
            // 这是为了演示如何手动设置窗口位置（对比示例1的setLocationRelativeTo）
            Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize(); // 获取屏幕尺寸
            borderFrame.setLocation(
                (screenSize.width - 400) / 2 + 50,   // X坐标：屏幕中央 + 50像素
                (screenSize.height - 300) / 2 + 50   // Y坐标：屏幕中央 + 50像素
            );

            // 向窗口的5个区域分别添加一个按钮
            // 注意：JFrame默认就是BorderLayout，所以不需要显式调用setLayout()
            // 第一个参数是要添加的组件，第二个参数是区域常量
            borderFrame.add(new JButton("北(NORTH)"), BorderLayout.NORTH);    // 上方区域
            borderFrame.add(new JButton("南(SOUTH)"), BorderLayout.SOUTH);    // 下方区域
            borderFrame.add(new JButton("东(EAST)"), BorderLayout.EAST);      // 右侧区域
            borderFrame.add(new JButton("西(WEST)"), BorderLayout.WEST);      // 左侧区域
            borderFrame.add(new JButton("中(CENTER)"), BorderLayout.CENTER);  // 中间区域（默认区域）

            // 显示窗口
            borderFrame.setVisible(true);

            // 在控制台输出BorderLayout的区域常量值
            System.out.println("BorderLayout区域常量：");
            System.out.println("  NORTH = " + BorderLayout.NORTH);   // "North"
            System.out.println("  SOUTH = " + BorderLayout.SOUTH);   // "South"
            System.out.println("  EAST = " + BorderLayout.EAST);     // "East"
            System.out.println("  WEST = " + BorderLayout.WEST);     // "West"
            System.out.println("  CENTER = " + BorderLayout.CENTER); // "Center"

            // 获取窗口的布局管理器对象，查看其间距设置
            // getContentPane().getLayout() 获取内容面板的布局管理器
            // (BorderLayout) 是类型转换，因为默认布局就是BorderLayout
            BorderLayout layout = (BorderLayout) borderFrame.getContentPane().getLayout();
            System.out.println("BorderLayout水平间距：" + layout.getHgap()); // 默认0
            System.out.println("BorderLayout垂直间距：" + layout.getVgap()); // 默认0
        });

        // ========================================================================
        // 示例 3：GridLayout网格布局管理器演示
        // 说明：演示GridLayout如何将容器划分为等大的网格
        //       常用于计算器键盘、按钮矩阵等场景
        // ========================================================================
        System.out.println("\n===== 示例3：GridLayout网格布局 =====");

        SwingUtilities.invokeLater(() -> {
            // 创建窗口
            JFrame gridFrame = new JFrame("GridLayout演示");
            gridFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            gridFrame.setSize(400, 300);

            // 手动设置窗口位置（屏幕中央偏右下100像素）
            Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
            gridFrame.setLocation(
                (screenSize.width - 400) / 2 + 100,
                (screenSize.height - 300) / 2 + 100
            );

            // 设置窗口的布局管理器为GridLayout
            // new GridLayout(3, 3, 5, 5) 表示：
            //   第一个参数 3：3行
            //   第二个参数 3：3列
            //   第三个参数 5：组件之间的水平间距为5像素
            //   第四个参数 5：组件之间的垂直间距为5像素
            // 这样会创建一个3x3=9个等大单元格的网格
            gridFrame.setLayout(new GridLayout(3, 3, 5, 5));

            // 使用循环添加9个按钮
            // 按钮会按照从左到右、从上到下的顺序依次填入网格
            // 第1行：按钮1、按钮2、按钮3
            // 第2行：按钮4、按钮5、按钮6
            // 第3行：按钮7、按钮8、按钮9
            for (int i = 1; i <= 9; i++) {
                gridFrame.add(new JButton("按钮" + i));
            }

            // 显示窗口
            gridFrame.setVisible(true);

            // 在控制台输出说明信息
            System.out.println("GridLayout 3x3网格已创建");
            System.out.println("每个按钮占据等大的单元格");
            System.out.println("水平间距：5，垂直间距：5");
        });

        // ========================================================================
        // 示例 4：布局切换演示
        // 说明：演示如何在运行时动态切换容器的布局管理器
        //       重点展示切换布局后需要调用 revalidate() 和 repaint() 方法
        // ========================================================================
        System.out.println("\n===== 示例4：布局切换演示 =====");

        SwingUtilities.invokeLater(() -> {
            // 创建窗口
            JFrame switchFrame = new JFrame("布局切换演示");
            switchFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // 关闭窗口时退出程序
            switchFrame.setSize(400, 300);
            switchFrame.setLocationRelativeTo(null); // 屏幕居中

            // 创建一个内容面板，用于展示不同布局的效果
            // 注意：此时没有设置布局管理器，默认使用FlowLayout
            JPanel contentPanel = new JPanel();

            // 创建6个按钮，存入数组，方便在不同布局之间复用
            JButton[] buttons = new JButton[6];
            for (int i = 0; i < buttons.length; i++) {
                buttons[i] = new JButton("按钮" + (i + 1));
                contentPanel.add(buttons[i]); // 初始时添加到内容面板
            }

            // 创建一个控制面板，用于放置三个切换按钮
            // 使用FlowLayout布局，让三个切换按钮水平排列
            JPanel controlPanel = new JPanel();
            controlPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));

            // 创建三个切换按钮
            JButton btnFlow = new JButton("FlowLayout");
            JButton btnBorder = new JButton("BorderLayout");
            JButton btnGrid = new JButton("GridLayout");

            // 为"FlowLayout"按钮添加点击事件
            btnFlow.addActionListener(e -> {
                // 第一步：将内容面板的布局管理器切换为FlowLayout
                // new FlowLayout(FlowLayout.CENTER, 10, 5) 表示居中对齐，水平间距10，垂直间距5
                contentPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));

                // 第二步：清空内容面板中的所有组件
                // removeAll() 会移除之前添加的所有按钮
                contentPanel.removeAll();

                // 第三步：重新添加6个按钮
                // 因为布局已经切换为FlowLayout，按钮会按从左到右的顺序排列
                for (JButton btn : buttons) {
                    contentPanel.add(btn);
                }

                // 第四步：刷新界面
                // revalidate()：通知布局管理器重新计算组件的位置和大小
                // repaint()：重新绘制界面，使变化可见
                // 这两个方法必须同时调用，否则界面可能不会更新
                contentPanel.revalidate();
                contentPanel.repaint();

                System.out.println("已切换为FlowLayout");
            });

            // 为"BorderLayout"按钮添加点击事件
            btnBorder.addActionListener(e -> {
                // 将布局切换为BorderLayout，水平间距5，垂直间距5
                contentPanel.setLayout(new BorderLayout(5, 5));
                contentPanel.removeAll();

                // BorderLayout有5个区域，我们只用5个按钮
                // 每个按钮放在不同的区域
                contentPanel.add(buttons[0], BorderLayout.NORTH);  // 上方
                contentPanel.add(buttons[1], BorderLayout.SOUTH);  // 下方
                contentPanel.add(buttons[2], BorderLayout.EAST);   // 右侧
                contentPanel.add(buttons[3], BorderLayout.WEST);   // 左侧
                contentPanel.add(buttons[4], BorderLayout.CENTER); // 中间

                // 刷新界面
                contentPanel.revalidate();
                contentPanel.repaint();

                System.out.println("已切换为BorderLayout");
            });

            // 为"GridLayout"按钮添加点击事件
            btnGrid.addActionListener(e -> {
                // 将布局切换为GridLayout，2行3列，间距5
                // 6个按钮刚好填满2x3=6个单元格
                contentPanel.setLayout(new GridLayout(2, 3, 5, 5));
                contentPanel.removeAll();

                // 重新添加所有按钮
                for (JButton btn : buttons) {
                    contentPanel.add(btn);
                }

                // 刷新界面
                contentPanel.revalidate();
                contentPanel.repaint();

                System.out.println("已切换为GridLayout");
            });

            // 将三个切换按钮添加到控制面板中
            controlPanel.add(btnFlow);
            controlPanel.add(btnBorder);
            controlPanel.add(btnGrid);

            // 将控制面板添加到窗口的上方区域（NORTH）
            switchFrame.add(controlPanel, BorderLayout.NORTH);

            // 将内容面板添加到窗口的中间区域（CENTER）
            switchFrame.add(contentPanel, BorderLayout.CENTER);

            // 显示窗口
            switchFrame.setVisible(true);

            // 在控制台输出说明信息
            System.out.println("布局切换窗口已创建");
            System.out.println("点击按钮可切换不同的布局管理器");
            System.out.println("注意：切换布局后需要调用revalidate()和repaint()");
        });
    }
}
