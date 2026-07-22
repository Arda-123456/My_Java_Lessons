package My_Java_Lessons.Section11;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.MatteBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

/**
 * My_Java_Lessons.Section11 Swing 组件测试集合
 * <p>
 * 本类将第 11 章所有 Swing 组件示例整合到一个窗口中，
 * 使用 JTabbedPane（选项卡面板）按小节分类展示。
 * 每个选项卡对应一个小节的内容，用户可以在同一个窗口中浏览和操作所有组件。
 * <p>
 * 选项卡列表：
 * - 11.1 概述：Swing 组件层次结构、外观、组件分类
 * - 11.2 窗体：JFrame 和 JDialog 的创建与操作
 * - 11.3 布局：FlowLayout、BorderLayout、GridLayout 的切换演示
 * - 11.4 面板：JPanel 多面板、嵌套面板、JScrollPane 滚动面板
 * - 11.5 标签：JLabel 文本标签、对齐方式、图标、文本与图标组合
 * - 11.6 文本：JTextField、JPasswordField、JTextArea、综合表单
 * - 11.7 按钮：JButton、JRadioButton、JCheckBox、综合表单
 * - 11.8 列表：JComboBox 下拉列表、JList 单选/多选列表
 * - 11.9 事件：ActionListener、KeyListener、MouseListener、WindowListener
 * <p>
 * 设计风格：
 * - 使用卡片式布局（cardPanel），每个功能区域有标题和边框
 * - 统一的颜色方案（ACCENT 蓝紫色主题）和字体
 * - 辅助方法封装了常用的 UI 组件创建逻辑，减少重复代码
 */
public class Section11_TestCollection {

    // ======================== 颜色常量 ========================

    // 页面背景色（浅灰蓝色）
    private static final Color BG = new Color(245, 247, 250);
    // 卡片背景色（白色）
    private static final Color CARD_BG = Color.WHITE;
    // 主题强调色（蓝紫色），用于标题、按钮等
    private static final Color ACCENT = new Color(63, 81, 181);
    // 强调色的浅色版本，用于背景高亮
    private static final Color ACCENT_LIGHT = new Color(237, 242, 255);
    // 章节标题背景色
    private static final Color SECTION_BG = new Color(63, 81, 181);
    // 章节标题前景色（白色文字）
    private static final Color SECTION_FG = Color.WHITE;
    // 正文标签前景色（深灰色）
    private static final Color LABEL_FG = new Color(55, 55, 55);
    // 提示文字前景色（浅灰色）
    private static final Color HINT_FG = new Color(140, 140, 140);

    // ======================== 字体常量 ========================

    // 大标题字体（微软雅黑，粗体，15号）
    private static final Font TITLE_FONT = new Font("微软雅黑", Font.BOLD, 15);
    // 章节标题字体（微软雅黑，粗体，13号）
    private static final Font SECTION_FONT = new Font("微软雅黑", Font.BOLD, 13);
    // 正文字体（微软雅黑，常规，13号）
    private static final Font BODY_FONT = new Font("微软雅黑", Font.PLAIN, 13);
    // 提示文字字体（微软雅黑，常规，12号）
    private static final Font HINT_FONT = new Font("微软雅黑", Font.PLAIN, 12);

    // ======================== 间距常量 ========================

    // 内边距（像素），用于面板四周留白
    private static final int PAD = 12;
    // 组件间距（像素），用于组件之间的间隔
    private static final int GAP = 10;

    public static void main(String[] args) {
        // 尝试设置 Nimbus 外观
        // Nimbus 是 Java 6 Update 10 引入的现代外观，比默认的 Metal 外观更美观
        // 如果系统不支持 Nimbus，则回退到默认外观
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {
            // 忽略外观设置异常，使用默认外观
        }

        // 在事件分发线程(EDT)上创建和显示 GUI
        SwingUtilities.invokeLater(() -> {
            // 创建主窗口
            JFrame mainFrame = new JFrame("My_Java_Lessons.Section11 Swing 组件测试集合");
            mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);    // 关闭窗口时退出程序
            mainFrame.setSize(960, 680);                                 // 设置窗口大小
            mainFrame.setMinimumSize(new Dimension(800, 560));          // 设置最小窗口大小
            mainFrame.setLocationRelativeTo(null);                       // 窗口居中显示

            // 创建选项卡面板，选项卡放在左侧
            JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.LEFT);
            tabbedPane.setFont(BODY_FONT);

            // 为每个小节添加一个选项卡
            tabbedPane.addTab(" 11.1 概述 ", createTab11_1());
            tabbedPane.addTab(" 11.2 窗体 ", createTab11_2());
            tabbedPane.addTab(" 11.3 布局 ", createTab11_3());
            tabbedPane.addTab(" 11.4 面板 ", createTab11_4());
            tabbedPane.addTab(" 11.5 标签 ", createTab11_5());
            tabbedPane.addTab(" 11.6 文本 ", createTab11_6());
            tabbedPane.addTab(" 11.7 按钮 ", createTab11_7());
            tabbedPane.addTab(" 11.8 列表 ", createTab11_8());
            tabbedPane.addTab(" 11.9 事件 ", createTab11_9());

            mainFrame.add(tabbedPane);
            mainFrame.setVisible(true);
        });
    }

    // ======================== UI 辅助方法 ========================

    /**
     * 创建根面板（页面最外层容器）
     * 使用 BorderLayout 布局，背景色为 BG，四周留白 PAD 像素
     */
    private static JPanel rootPanel() {
        // 创建一个 JPanel，使用 BorderLayout（边界布局：东南西北中）
        // GAP 参数表示组件之间的水平和垂直间距
        JPanel p = new JPanel(new BorderLayout(GAP, GAP));
        p.setBackground(BG);                                                    // 设置背景色为浅灰蓝色
        p.setBorder(new EmptyBorder(PAD, PAD, PAD, PAD));                       // 设置四周内边距为 12 像素
        return p;
    }

    /**
     * 创建卡片面板（带标题的功能区域）
     * 卡片有白色背景、底部和右侧阴影边框，顶部有蓝色标题和下划线
     * @param title 卡片标题
     */
    private static JPanel cardPanel(String title) {
        // 创建卡片面板，使用 BorderLayout（边界布局）
        JPanel p = new JPanel(new BorderLayout(GAP, GAP));
        p.setBackground(CARD_BG);                                               // 卡片背景为白色

        // 设置复合边框：外层是浅灰色阴影线（底部和右侧），内层是 12 像素内边距
        // createCompoundBorder 将两个边框叠加在一起
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 1, new Color(220, 220, 225)),   // 底部和右侧的浅灰色阴影线
                new EmptyBorder(PAD, PAD, PAD, PAD)));                                    // 四周内边距

        // 创建卡片标题标签
        JLabel lbl = new JLabel(title);
        lbl.setFont(SECTION_FONT);                                              // 粗体 13 号字
        lbl.setForeground(ACCENT);                                              // 蓝紫色文字
        lbl.setBorder(new MatteBorder(0, 0, 2, 0, ACCENT));                    // 底部 2 像素蓝色下划线

        // 将标题放在卡片顶部（BorderLayout.NORTH）
        p.add(lbl, BorderLayout.NORTH);
        return p;
    }

    /** 创建章节标题标签（蓝色粗体，带底部下划线） */
    private static JLabel sectionTitle(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(SECTION_FONT);
        lbl.setForeground(ACCENT);
        lbl.setBorder(new MatteBorder(0, 0, 2, 0, ACCENT));
        return lbl;
    }

    /** 创建正文标签（深灰色，常规字体） */
    private static JLabel bodyLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(BODY_FONT);                                                 // 微软雅黑 常规 13号
        lbl.setForeground(LABEL_FG);                                            // 深灰色文字（#373737）
        return lbl;
    }

    /** 创建提示标签（浅灰色，小字体） */
    private static JLabel hintLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(HINT_FONT);                                                 // 微软雅黑 常规 12号
        lbl.setForeground(HINT_FG);                                             // 浅灰色文字（#8C8C8C）
        return lbl;
    }

    /** 创建统一样式的按钮（去除焦点框） */
    private static JButton styledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(BODY_FONT);                                                 // 微软雅黑 常规 13号
        btn.setFocusPainted(false);                                             // 去除点击时的焦点虚线框
        return btn;
    }

    /** 为文本域设置统一样式（等宽字体、浅色背景、内边距） */
    private static void styleTextArea(JTextArea ta) {
        ta.setFont(new Font("Monospaced", Font.PLAIN, 12));                     // 等宽字体，适合显示代码和日志
        ta.setBackground(new Color(250, 250, 252));                              // 浅色背景，与白色卡片区分
        ta.setMargin(new Insets(6, 6, 6, 6));                                   // 文本域内边距（上左下右各6像素）
    }

    /** 将组件包装到卡片面板中（带标题） */
    private static JPanel wrapWithCard(JComponent content, String title) {
        JPanel card = cardPanel(title);                                          // 先创建带标题的卡片
        card.add(content, BorderLayout.CENTER);                                  // 将内容放到卡片中间区域
        return card;
    }

    /** 将组件包装到滚动面板中（无边框） */
    private static JScrollPane scrollWrap(JComponent c) {
        JScrollPane sp = new JScrollPane(c);                                     // 创建滚动面板，包裹指定组件
        sp.setBorder(BorderFactory.createEmptyBorder());                         // 无边框，避免与卡片边框冲突
        return sp;
    }

    // ======================== 11.1 Swing 概述 ========================

    /**
     * 创建 11.1 概述选项卡
     * 包含：组件层次结构、可用外观、组件分类
     */
    private static JPanel createTab11_1() {
        JPanel root = rootPanel();                                               // 创建根面板（浅灰蓝背景 + 内边距）

        // ---- 卡片1：Swing 组件层次结构 ----
        // 展示常用 Swing 组件的继承链，帮助理解组件之间的关系
        JPanel topCard = cardPanel("Swing 组件层次结构");
        JPanel hierarchyPanel = new JPanel(new GridLayout(4, 1, 4, 4));          // 4行1列的网格，行间距4像素
        hierarchyPanel.setBackground(CARD_BG);
        hierarchyPanel.add(bodyLabel("JFrame  →  Frame → Window → Container → Component → Object"));
        hierarchyPanel.add(bodyLabel("JPanel  →  JComponent → Container → Component → Object"));
        hierarchyPanel.add(bodyLabel("JButton →  AbstractButton → JComponent → Container → Component → Object"));
        hierarchyPanel.add(bodyLabel("JLabel  →  JComponent → Container → Component → Object"));
        topCard.add(hierarchyPanel, BorderLayout.CENTER);

        // ---- 卡片2：可用外观 (Look and Feel) ----
        // 遍历系统已安装的所有外观，并显示当前使用的外观
        JPanel lafCard = cardPanel("可用外观 (Look and Feel)");
        JPanel lafPanel = new JPanel();
        lafPanel.setLayout(new BoxLayout(lafPanel, BoxLayout.Y_AXIS));           // 垂直排列（从上到下）
        lafPanel.setBackground(CARD_BG);
        UIManager.LookAndFeelInfo[] lookAndFeels = UIManager.getInstalledLookAndFeels();   // 获取所有已安装外观
        for (UIManager.LookAndFeelInfo laf : lookAndFeels) {
            lafPanel.add(bodyLabel("● " + laf.getName()));                       // 用圆点标记每个外观名称
        }
        lafPanel.add(Box.createVerticalStrut(6));                                // 添加 6 像素的垂直间距
        JLabel curLaf = bodyLabel("当前外观：" + UIManager.getLookAndFeel().getName());
        curLaf.setFont(new Font("微软雅黑", Font.BOLD, 13));                     // 当前外观用粗体突出显示
        curLaf.setForeground(ACCENT);
        lafPanel.add(curLaf);
        lafCard.add(lafPanel, BorderLayout.CENTER);

        // ---- 卡片3：Swing 组件分类 ----
        // 将组件分为4类：顶层容器、中间容器、基本组件、选择组件
        // 每类用不同的颜色标识，左侧有彩色竖线
        JPanel classCard = cardPanel("Swing 组件分类");
        classCard.setLayout(new BorderLayout(GAP, GAP));
        JPanel grid = new JPanel(new GridLayout(2, 2, GAP, GAP));                // 2行2列网格，展示4个分类
        grid.setBackground(CARD_BG);

        String[][] categories = {
                {"顶层容器", "JFrame · JDialog · JWindow · JApplet"},
                {"中间容器", "JPanel · JScrollPane · JSplitPane · JTabbedPane · JToolBar"},
                {"基本组件", "JLabel · JButton · JTextField · JTextArea · JRadioButton · JCheckBox"},
                {"选择组件", "JComboBox · JList · JTable · JTree · JFileChooser"}
        };
        // 4种不同的强调色，用于区分不同分类
        Color[] accents = {new Color(231, 76, 60), new Color(46, 204, 113), new Color(52, 152, 219), new Color(155, 89, 182)};
        for (int i = 0; i < categories.length; i++) {
            JPanel cat = new JPanel(new BorderLayout(6, 4));
            cat.setBackground(CARD_BG);
            // 分类标题，左侧有 3 像素彩色竖线
            JLabel catTitle = new JLabel(categories[i][0]);
            catTitle.setFont(SECTION_FONT);
            catTitle.setForeground(accents[i]);                                  // 标题颜色与竖线颜色一致
            catTitle.setBorder(new MatteBorder(0, 3, 0, 0, accents[i]));
            catTitle.setBorder(BorderFactory.createCompoundBorder(
                    new MatteBorder(0, 3, 0, 0, accents[i]),                     // 左侧 3 像素彩色竖线
                    new EmptyBorder(0, 8, 0, 0)));                               // 竖线与文字之间 8 像素间距
            // 分类内容，用 HTML 换行显示组件列表
            JLabel catBody = new JLabel("<html>" + categories[i][1].replace(" · ", "<br>") + "</html>");
            catBody.setFont(HINT_FONT);
            catBody.setForeground(LABEL_FG);
            cat.add(catTitle, BorderLayout.NORTH);
            cat.add(catBody, BorderLayout.CENTER);
            grid.add(cat);
        }
        classCard.add(grid, BorderLayout.CENTER);

        // 将卡片1和卡片2放在上半部分，卡片3放在下半部分
        JPanel center = new JPanel(new BorderLayout(GAP, GAP));
        center.setBackground(BG);
        center.add(topCard, BorderLayout.NORTH);
        center.add(lafCard, BorderLayout.CENTER);

        root.add(center, BorderLayout.NORTH);
        root.add(classCard, BorderLayout.CENTER);

        return root;
    }

    // ======================== 11.2 常用窗体 ========================

    /**
     * 创建 11.2 窗体选项卡
     * 包含：窗体操作按钮（基本JFrame、居中、Content Pane、模态/非模态对话框）
     *       关闭操作常量说明、对话框模态类型说明
     */
    private static JPanel createTab11_2() {
        // 创建根面板（浅灰蓝背景 + 四周12像素内边距）
        JPanel root = rootPanel();

        // ---- 卡片1：窗体操作 ----
        // 本卡片包含5个按钮，分别演示 JFrame 和 JDialog 的常见操作
        JPanel btnCard = cardPanel("窗体操作");
        // 使用 FlowLayout（流式布局），左对齐，组件间距 GAP，上下间距 6 像素
        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, GAP, 6));
        btnRow.setBackground(CARD_BG);

        // 创建5个统一样式的按钮
        JButton btnBasic = styledButton("基本 JFrame");       // 演示最基本的 JFrame 创建
        JButton btnCenter = styledButton("居中 JFrame");      // 演示窗口居中显示
        JButton btnContent = styledButton("Content Pane");    // 演示内容面板操作
        JButton btnModal = styledButton("模态对话框");         // 演示模态对话框（阻塞父窗口）
        JButton btnNonModal = styledButton("非模态对话框");    // 演示非模态对话框（不阻塞父窗口）

        // ---- 按钮1事件：创建基本 JFrame ----
        // 演示最简单的窗口创建流程：设置大小 → 设置位置 → 设置关闭行为 → 添加内容 → 显示
        btnBasic.addActionListener(e -> {
            JFrame f = new JFrame("基本 JFrame 窗口");         // 创建新窗口，标题为"基本 JFrame 窗口"
            f.setSize(400, 300);                                // 设置窗口宽400、高300像素
            f.setLocation(100, 100);                            // 设置窗口位置（屏幕左上角偏移100,100）
            f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // 关闭时释放窗口资源（不退出整个程序）
            JLabel l = new JLabel("这是一个基本的 JFrame 窗口", SwingConstants.CENTER); // 居中对齐的标签
            l.setFont(BODY_FONT);
            f.add(l);                                           // 将标签添加到窗口中
            f.setVisible(true);                                 // 设置窗口可见（必须调用，否则窗口不显示）
        });

        // ---- 按钮2事件：创建居中 JFrame ----
        // 与按钮1的区别：使用 setLocationRelativeTo(null) 让窗口在屏幕居中
        btnCenter.addActionListener(e -> {
            JFrame f = new JFrame("居中 JFrame");
            f.setSize(400, 300);
            f.setLocationRelativeTo(null);                      // 传入 null 表示相对于屏幕居中
            f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            JLabel l = new JLabel("窗口已居中显示", SwingConstants.CENTER);
            l.setFont(BODY_FONT);
            f.add(l);
            f.setVisible(true);
        });

        // ---- 按钮3事件：Content Pane 操作 ----
        // 演示 JFrame 的内容面板（Content Pane）操作
        // JFrame 本身不能直接添加组件，组件实际添加到 Content Pane 中
        btnContent.addActionListener(e -> {
            JFrame f = new JFrame("Content Pane 操作");
            f.setSize(400, 300);
            f.setLocationRelativeTo(null);
            f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            f.getContentPane().setBackground(Color.LIGHT_GRAY); // 直接设置 Content Pane 背景色
            JPanel inner = new JPanel();                        // 创建内层面板
            inner.setBackground(Color.WHITE);                   // 内层面板白色背景
            inner.add(bodyLabel("JPanel 中的标签"));             // 面板中添加标签
            inner.add(styledButton("按钮"));                     // 面板中添加按钮
            f.add(inner, BorderLayout.CENTER);                  // 内层面板放在中央区域
            f.add(bodyLabel("Content Pane 南边标签"), BorderLayout.SOUTH); // 南边放一个标签
            f.setVisible(true);
        });

        // ---- 按钮4事件：创建模态对话框 ----
        // 模态对话框：打开后阻塞父窗口，必须关闭对话框才能操作父窗口
        // JDialog 构造函数第3个参数 true 表示模态
        btnModal.addActionListener(e -> {
            // SwingUtilities.getWindowAncestor(root) 获取 root 所在的顶层 JFrame，作为对话框的父窗口
            JDialog d = new JDialog((JFrame) SwingUtilities.getWindowAncestor(root), "模态对话框", true);
            d.setSize(300, 200);
            d.setLocationRelativeTo(root);                      // 相对于当前选项卡居中
            d.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            d.add(bodyLabel("这是一个模态对话框"), BorderLayout.CENTER);
            JButton close = styledButton("关闭");
            close.addActionListener(ev -> d.dispose());         // 点击关闭按钮时销毁对话框
            d.add(close, BorderLayout.SOUTH);
            d.setVisible(true);                                 // 显示模态对话框，此行会阻塞直到对话框关闭
        });

        // ---- 按钮5事件：创建非模态对话框 ----
        // 非模态对话框：打开后不阻塞父窗口，可以同时操作两个窗口
        // JDialog 构造函数第3个参数 false 表示非模态
        btnNonModal.addActionListener(e -> {
            JDialog d = new JDialog((JFrame) SwingUtilities.getWindowAncestor(root), "非模态对话框", false);
            d.setSize(300, 200);
            d.setLocationRelativeTo(root);
            d.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            d.add(bodyLabel("这是一个非模态对话框"), BorderLayout.CENTER);
            JButton close = styledButton("关闭");
            close.addActionListener(ev -> d.dispose());
            d.add(close, BorderLayout.SOUTH);
            d.setVisible(true);                                 // 非模态对话框，此行不会阻塞
        });

        // 将5个按钮依次添加到按钮行中
        btnRow.add(btnBasic);
        btnRow.add(btnCenter);
        btnRow.add(btnContent);
        btnRow.add(btnModal);
        btnRow.add(btnNonModal);
        btnCard.add(btnRow, BorderLayout.CENTER);               // 按钮行放在卡片中央区域

        // ---- 卡片2：关闭操作常量 ----
        // 展示 JFrame 的4种关闭行为常量及其含义
        JPanel constCard = cardPanel("关闭操作常量");
        // 使用 2×2 网格布局，展示4个常量
        JPanel constGrid = new JPanel(new GridLayout(2, 2, GAP, GAP));
        constGrid.setBackground(CARD_BG);

        // 4种关闭常量：常量值 + 说明
        String[][] constants = {
                {"EXIT_ON_CLOSE = " + JFrame.EXIT_ON_CLOSE, "关闭窗口时退出程序"},
                {"HIDE_ON_CLOSE = " + JFrame.HIDE_ON_CLOSE, "关闭窗口时隐藏窗口（默认）"},
                {"DISPOSE_ON_CLOSE = " + JFrame.DISPOSE_ON_CLOSE, "关闭窗口时释放资源"},
                {"DO_NOTHING_ON_CLOSE = " + JFrame.DO_NOTHING_ON_CLOSE, "关闭窗口时不执行任何操作"}
        };
        // 4种不同颜色，用于区分不同常量的严重程度
        Color[] constColors = {new Color(231, 76, 60), new Color(243, 156, 18), new Color(46, 204, 113), new Color(149, 165, 166)};
        for (int i = 0; i < constants.length; i++) {
            JPanel item = new JPanel(new BorderLayout(4, 2));  // 每个常量项用 BorderLayout，上方名称、下方说明
            item.setBackground(CARD_BG);
            // 复合边框：左侧3像素彩色竖线 + 四周内边距
            item.setBorder(BorderFactory.createCompoundBorder(
                    new MatteBorder(0, 3, 0, 0, constColors[i]),
                    new EmptyBorder(4, 8, 4, 4)));
            JLabel name = new JLabel(constants[i][0]);          // 常量名称（等宽字体，彩色）
            name.setFont(new Font("Monospaced", Font.BOLD, 12));
            name.setForeground(constColors[i]);                 // 名称颜色与左侧竖线一致
            item.add(name, BorderLayout.NORTH);                 // 名称在上方
            item.add(hintLabel(constants[i][1]), BorderLayout.CENTER); // 说明在下方
            constGrid.add(item);
        }
        constCard.add(constGrid, BorderLayout.CENTER);

        // ---- 卡片3：对话框模态类型 ----
        // 展示 Dialog.ModalityType 的4种模态类型
        JPanel modalityCard = cardPanel("对话框模态类型");
        // 使用 2×2 网格布局，展示4种模态类型
        JPanel modalityPanel = new JPanel(new GridLayout(2, 2, GAP, GAP));
        modalityPanel.setBackground(CARD_BG);
        // 4种模态类型：类型名称 + 说明
        String[][] modals = {
                {"MODELESS", "非模态，不阻塞任何窗口"},
                {"DOCUMENT_MODAL", "文档模态，阻塞同一文档中的所有窗口"},
                {"APPLICATION_MODAL", "应用程序模态，阻塞同一应用中的所有窗口"},
                {"TOOLKIT_MODAL", "工具箱模态，阻塞同一工具箱中的所有窗口"}
        };
        for (String[] m : modals) {
            JPanel item = new JPanel(new BorderLayout(4, 2));
            item.setBackground(CARD_BG);
            item.setBorder(new EmptyBorder(4, 8, 4, 4));
            JLabel name = new JLabel(m[0]);                     // 模态类型名称（等宽字体，蓝紫色）
            name.setFont(new Font("Monospaced", Font.BOLD, 12));
            name.setForeground(ACCENT);                         // 统一使用蓝紫色
            item.add(name, BorderLayout.NORTH);
            item.add(hintLabel(m[1]), BorderLayout.CENTER);     // 说明文字（浅灰色小字）
            modalityPanel.add(item);
        }
        modalityCard.add(modalityPanel, BorderLayout.CENTER);

        // ---- 整体布局组装 ----
        // 卡片1放在上方（NORTH），卡片2和卡片3并排放中间（CENTER）
        root.add(btnCard, BorderLayout.NORTH);
        // 使用 GridLayout(1,2) 让卡片2和卡片3左右并排，等宽显示
        JPanel center = new JPanel(new GridLayout(1, 2, GAP, GAP));
        center.setBackground(BG);
        center.add(constCard);
        center.add(modalityCard);
        root.add(center, BorderLayout.CENTER);

        return root;
    }

    // ======================== 11.3 布局管理器 ========================

    /**
     * 创建 11.3 布局选项卡
     * 包含：布局切换演示（FlowLayout/BorderLayout/GridLayout 动态切换）
     *       三种布局对比表
     */
    private static JPanel createTab11_3() {
        // 创建根面板（浅灰蓝背景 + 四周12像素内边距）
        JPanel root = rootPanel();

        // ---- 卡片1：布局切换演示 ----
        // 本卡片演示三种布局管理器的动态切换效果
        // 点击按钮后，演示面板会切换到对应的布局，并重新排列按钮
        JPanel switchCard = cardPanel("布局切换演示");
        // switchContent 作为卡片内部容器，包含按钮行、演示面板和提示标签
        JPanel switchContent = new JPanel(new BorderLayout(GAP, GAP));
        switchContent.setBackground(CARD_BG);

        // 按钮行：3个按钮分别切换到3种布局
        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.CENTER, GAP, 4));
        btnRow.setBackground(CARD_BG);
        JButton btnFlow = styledButton("FlowLayout");           // 流式布局按钮
        JButton btnBorder = styledButton("BorderLayout");       // 边界布局按钮
        JButton btnGrid = styledButton("GridLayout");           // 网格布局按钮

        // 演示面板：用于展示不同布局效果的容器
        // 初始时使用默认的 FlowLayout
        JPanel demoPanel = new JPanel();
        demoPanel.setBackground(CARD_BG);
        demoPanel.setBorder(new LineBorder(new Color(220, 220, 225))); // 浅灰色边框，圈出演示区域
        // 创建6个按钮，用于在不同布局中展示排列效果
        JButton[] buttons = new JButton[6];
        for (int i = 0; i < buttons.length; i++) {
            buttons[i] = styledButton("按钮" + (i + 1));
            demoPanel.add(buttons[i]);                          // 将按钮添加到演示面板
        }

        // 提示标签：显示当前布局名称和说明
        JLabel layoutHint = hintLabel("点击上方按钮切换布局方式");

        // ---- FlowLayout 切换事件 ----
        // FlowLayout：从左到右流式排列，组件保持首选大小，一行放不下自动换行
        btnFlow.addActionListener(e -> {
            demoPanel.setLayout(new FlowLayout(FlowLayout.CENTER, GAP, GAP)); // 居中对齐，水平和垂直间距均为 GAP
            demoPanel.removeAll();                              // 先移除所有组件（避免重复添加）
            for (JButton b : buttons) demoPanel.add(b);        // 重新添加所有按钮
            demoPanel.revalidate();                             // 重新计算布局（必须调用，否则布局不会更新）
            demoPanel.repaint();                                // 重绘面板（确保视觉更新）
            layoutHint.setText("当前：FlowLayout — 从左到右流式排列，组件保持首选大小");
        });

        // ---- BorderLayout 切换事件 ----
        // BorderLayout：将容器分为东、南、西、北、中5个区域
        // 每个区域只能放一个组件，组件会根据区域自动拉伸
        btnBorder.addActionListener(e -> {
            demoPanel.setLayout(new BorderLayout(GAP, GAP));    // 东南西北中5区域布局
            demoPanel.removeAll();
            // 将6个按钮分配到5个区域（按钮5和6都放在中间区域不合适，这里只放5个）
            demoPanel.add(buttons[0], BorderLayout.NORTH);      // 北部（上方）
            demoPanel.add(buttons[1], BorderLayout.SOUTH);      // 南部（下方）
            demoPanel.add(buttons[2], BorderLayout.EAST);       // 东部（右侧）
            demoPanel.add(buttons[3], BorderLayout.WEST);       // 西部（左侧）
            demoPanel.add(buttons[4], BorderLayout.CENTER);     // 中部（占据剩余空间，会拉伸）
            demoPanel.revalidate();
            demoPanel.repaint();
            layoutHint.setText("当前：BorderLayout — 东南西北中5区域，组件根据区域拉伸");
        });

        // ---- GridLayout 切换事件 ----
        // GridLayout：将容器分为规则的网格，所有单元格大小相等
        btnGrid.addActionListener(e -> {
            demoPanel.setLayout(new GridLayout(2, 3, GAP, GAP)); // 2行3列的网格，间距 GAP
            demoPanel.removeAll();
            for (JButton b : buttons) demoPanel.add(b);        // 6个按钮刚好填满2×3网格
            demoPanel.revalidate();
            demoPanel.repaint();
            layoutHint.setText("当前：GridLayout — 2×3规则网格，所有单元格等大");
        });

        // 组装卡片1：按钮行在上方，演示面板在中间，提示标签在下方
        btnRow.add(btnFlow);
        btnRow.add(btnBorder);
        btnRow.add(btnGrid);
        switchContent.add(btnRow, BorderLayout.NORTH);          // 按钮行放在上方
        switchContent.add(demoPanel, BorderLayout.CENTER);      // 演示面板放在中间
        switchContent.add(layoutHint, BorderLayout.SOUTH);      // 提示标签放在下方
        switchCard.add(switchContent, BorderLayout.CENTER);

        // ---- 卡片2：三种布局对比 ----
        // 用表格形式对比三种布局的特点
        JPanel compareCard = cardPanel("三种布局对比");
        // 使用 1×3 网格，3列并排展示3种布局
        JPanel compareGrid = new JPanel(new GridLayout(1, 3, GAP, GAP));
        compareGrid.setBackground(CARD_BG);

        // 三种布局的对比数据：名称、默认容器、排列方式、组件大小、适用场景
        String[][] layouts = {
                {"FlowLayout", "默认容器: JPanel", "从左到右流式排列", "组件保持首选大小", "适用: 按钮组、简单表单"},
                {"BorderLayout", "默认容器: JFrame", "东南西北中5区域", "组件根据区域拉伸", "适用: 整体框架布局"},
                {"GridLayout", "默认容器: 无", "规则网格排列", "所有单元格等大", "适用: 计算器键盘、表格"}
        };
        // 3种不同颜色，用于区分3种布局
        Color[] layoutColors = {new Color(46, 204, 113), new Color(52, 152, 219), new Color(155, 89, 182)};
        for (int i = 0; i < layouts.length; i++) {
            JPanel item = new JPanel();
            item.setLayout(new BoxLayout(item, BoxLayout.Y_AXIS)); // 垂直排列（从上到下）
            item.setBackground(CARD_BG);
            // 复合边框：左侧3像素彩色竖线 + 四周内边距
            item.setBorder(BorderFactory.createCompoundBorder(
                    new MatteBorder(0, 3, 0, 0, layoutColors[i]),
                    new EmptyBorder(6, 10, 6, 6)));
            JLabel name = new JLabel(layouts[i][0]);            // 布局名称（粗体，彩色）
            name.setFont(SECTION_FONT);
            name.setForeground(layoutColors[i]);                // 名称颜色与左侧竖线一致
            item.add(name);
            item.add(Box.createVerticalStrut(4));               // 名称与详情之间4像素间距
            for (int j = 1; j < layouts[i].length; j++) {
                item.add(hintLabel(layouts[i][j]));             // 逐行添加详情（浅灰色小字）
            }
            compareGrid.add(item);
        }
        compareCard.add(compareGrid, BorderLayout.CENTER);

        // ---- 整体布局组装 ----
        // 卡片1放在中间（CENTER，占据主要空间），卡片2放在底部（SOUTH）
        root.add(switchCard, BorderLayout.CENTER);
        root.add(compareCard, BorderLayout.SOUTH);

        return root;
    }

    // ======================== 11.4 常用面板 ========================

    /**
     * 创建 11.4 面板选项卡
     * 包含：JPanel 多面板演示、嵌套面板（BorderLayout + FlowLayout）、
     *       JScrollPane 滚动面板演示及滚动条策略说明
     */
    private static JPanel createTab11_4() {
        // 创建根面板（浅灰蓝背景 + 四周12像素内边距）
        JPanel root = rootPanel();

        // ---- 卡片1：JPanel 多面板 ----
        // 演示 JPanel 的基本用法：3个不同颜色的面板并排显示
        // 每个面板有独立的背景色和标签，体现面板作为容器的隔离性
        JPanel colorCard = cardPanel("JPanel 多面板");
        // 使用 1×3 网格布局，3个面板水平并排
        JPanel colorGrid = new JPanel(new GridLayout(1, 3, GAP, GAP));
        colorGrid.setBackground(CARD_BG);

        // 3种面板颜色：红、绿、蓝
        Color[] panelColors = {new Color(231, 76, 60), new Color(46, 204, 113), new Color(52, 152, 219)};
        // 3个面板的名称
        String[] panelNames = {"红色面板", "绿色面板", "蓝色面板"};
        for (int i = 0; i < 3; i++) {
            JPanel p = new JPanel();                            // 创建面板（默认 FlowLayout）
            p.setBackground(panelColors[i]);                    // 设置面板背景色
            JLabel l = new JLabel(panelNames[i]);               // 创建面板中的标签
            l.setFont(BODY_FONT);
            l.setForeground(Color.WHITE);                       // 白色文字，在彩色背景上更清晰
            p.add(l);                                           // 将标签添加到面板中
            p.setPreferredSize(new Dimension(0, 50));           // 设置首选高度50像素（宽度由网格布局自动拉伸）
            colorGrid.add(p);
        }
        colorCard.add(colorGrid, BorderLayout.CENTER);

        // ---- 卡片2：嵌套面板 (BorderLayout + FlowLayout) ----
        // 演示面板的嵌套使用：外层用 BorderLayout 分区，内层用 FlowLayout 排列
        // 实际开发中经常组合使用多种布局来实现复杂界面
        JPanel nestedCard = cardPanel("嵌套面板 (BorderLayout + FlowLayout)");
        // 外层面板使用 BorderLayout，分为北、中、南三个区域
        JPanel nested = new JPanel(new BorderLayout(GAP, GAP));
        nested.setBackground(CARD_BG);

        // 北部面板：浅灰色背景，包含一个标签
        JPanel north = new JPanel(new FlowLayout(FlowLayout.CENTER));
        north.setBackground(new Color(236, 240, 241));          // 浅灰色背景
        north.add(bodyLabel("北部面板"));
        nested.add(north, BorderLayout.NORTH);                  // 放在外层面板的北部

        // 中部面板：浅黄色背景，包含3个按钮
        // 使用 FlowLayout 让按钮从左到右排列
        JPanel center = new JPanel(new FlowLayout(FlowLayout.CENTER, GAP, GAP));
        center.setBackground(new Color(255, 248, 225));         // 浅黄色背景
        center.add(styledButton("按钮1"));
        center.add(styledButton("按钮2"));
        center.add(styledButton("按钮3"));
        nested.add(center, BorderLayout.CENTER);                // 放在外层面板的中部（占据主要空间）

        // 南部面板：浅灰色背景，包含一个标签
        JPanel south = new JPanel(new FlowLayout(FlowLayout.CENTER));
        south.setBackground(new Color(236, 240, 241));
        south.add(bodyLabel("南部面板"));
        nested.add(south, BorderLayout.SOUTH);                  // 放在外层面板的南部

        nestedCard.add(nested, BorderLayout.CENTER);

        // ---- 卡片3：JScrollPane 滚动面板 ----
        // 演示 JScrollPane 的用法：当内容超出可视区域时，自动显示滚动条
        JPanel scrollCard = cardPanel("JScrollPane 滚动面板");
        JPanel scrollContent = new JPanel(new BorderLayout(GAP, GAP));
        scrollContent.setBackground(CARD_BG);

        // 创建文本域，并填充30行内容
        JTextArea ta = new JTextArea(5, 30);                    // 5行30列的文本域（首选大小）
        styleTextArea(ta);                                      // 应用统一样式（等宽字体、浅色背景、内边距）
        ta.setLineWrap(true);                                   // 开启自动换行（文本到边界时自动换到下一行）
        for (int i = 1; i <= 30; i++) {
            ta.append("第 " + i + " 行：演示 JScrollPane 的滚动功能。\n"); // 逐行追加文本
        }
        // 用 scrollWrap 将文本域包装到滚动面板中（无边框）
        scrollContent.add(scrollWrap(ta), BorderLayout.CENTER);

        // 滚动条策略说明面板：展示3种常用的滚动条显示策略
        JPanel policyPanel = new JPanel(new GridLayout(3, 2, GAP, 4)); // 3行2列：左列常量名，右列说明
        policyPanel.setBackground(CARD_BG);
        String[] policies = {
                "HORIZONTAL_SCROLLBAR_ALWAYS", "始终显示水平滚动条",
                "HORIZONTAL_SCROLLBAR_AS_NEEDED", "需要时显示水平滚动条（默认）",
                "VERTICAL_SCROLLBAR_NEVER", "从不显示垂直滚动条"
        };
        for (int i = 0; i < policies.length; i += 2) {
            JLabel name = new JLabel(policies[i]);              // 常量名称（等宽字体，蓝紫色）
            name.setFont(new Font("Monospaced", Font.PLAIN, 11));
            name.setForeground(ACCENT);
            policyPanel.add(name);                              // 左列：常量名
            policyPanel.add(hintLabel(policies[i + 1]));        // 右列：说明
        }
        scrollContent.add(policyPanel, BorderLayout.SOUTH);     // 策略说明放在滚动面板下方
        scrollCard.add(scrollContent, BorderLayout.CENTER);

        // ---- 整体布局组装 ----
        // 卡片1放在顶部（NORTH），卡片2和卡片3并排放中间（CENTER）
        root.add(colorCard, BorderLayout.NORTH);
        // 使用 GridLayout(1,2) 让卡片2和卡片3左右并排，等宽显示
        JPanel mid = new JPanel(new GridLayout(1, 2, GAP, GAP));
        mid.setBackground(BG);
        mid.add(nestedCard);
        mid.add(scrollCard);
        root.add(mid, BorderLayout.CENTER);

        return root;
    }

    // ======================== 11.5 标签与图标 ========================

    /**
     * 创建 11.5 标签选项卡
     * 包含：JLabel 文本标签（普通/带字体/带颜色）、对齐方式（5种）、
     *       图标标签（自定义 Icon 接口实现）、文本与图标组合
     * 使用 JSplitPane 左右分栏展示
     */
    private static JPanel createTab11_5() {
        // 创建根面板，使用 BorderLayout 作为整体布局
        JPanel root = rootPanel();

        // ---- 卡片1：JLabel 文本标签 ----
        // 演示 JLabel 的三种常见用法：普通文本、自定义字体、自定义颜色
        JPanel textCard = cardPanel("JLabel 文本标签");
        // 使用 GridLayout(3行1列) 让三个标签垂直等距排列
        JPanel textGrid = new JPanel(new GridLayout(3, 1, 8, 8));
        textGrid.setBackground(CARD_BG);
        // 第1个标签：使用 bodyLabel 工具方法创建普通文本标签
        JLabel l1 = bodyLabel("这是一个普通文本标签");
        // 第2个标签：手动创建，设置微软雅黑加粗18号字体 + 主题强调色
        JLabel l2 = new JLabel("这是带字体的标签");
        l2.setFont(new Font("微软雅黑", Font.BOLD, 18)); // 加粗18号字体
        l2.setForeground(ACCENT);                         // 设置为主题强调色（蓝紫色）
        // 第3个标签：手动创建，设置微软雅黑普通16号字体 + 红色
        JLabel l3 = new JLabel("这是带颜色的标签");
        l3.setForeground(new Color(231, 76, 60));         // 自定义红色
        l3.setFont(new Font("微软雅黑", Font.PLAIN, 16)); // 普通16号字体
        // 将三个标签依次添加到网格中
        textGrid.add(l1);
        textGrid.add(l2);
        textGrid.add(l3);
        // 将标签网格放到卡片的中间区域
        textCard.add(textGrid, BorderLayout.CENTER);

        // ---- 卡片2：JLabel 对齐方式 ----
        // 演示 JLabel 的5种水平对齐方式
        JPanel alignCard = cardPanel("JLabel 对齐方式");
        // 使用 GridLayout(5行1列) 让5个对齐标签垂直排列
        JPanel alignGrid = new JPanel(new GridLayout(5, 1, 4, 4));
        alignGrid.setBackground(CARD_BG);
        // 5种对齐常量：LEFT/CENTER/RIGHT/LEADING/TRAILING
        int[] aligns = {SwingConstants.LEFT, SwingConstants.CENTER, SwingConstants.RIGHT, SwingConstants.LEADING, SwingConstants.TRAILING};
        // 对齐常量对应的中文名称
        String[] alignNames = {"LEFT 左对齐", "CENTER 居中", "RIGHT 右对齐", "LEADING 起始边", "TRAILING 结束边"};
        for (int i = 0; i < aligns.length; i++) {
            // 创建标签时同时指定文本和对齐方式
            JLabel al = new JLabel(alignNames[i], aligns[i]);
            al.setFont(BODY_FONT);
            // 组合边框：上方细线分隔 + 四周内边距，让每行标签之间有视觉分隔
            al.setBorder(BorderFactory.createCompoundBorder(
                    new MatteBorder(1, 0, 0, 0, new Color(220, 220, 225)), // 上方1像素灰色细线
                    new EmptyBorder(4, 6, 4, 6)));                          // 上下左右内边距
            alignGrid.add(al);
        }
        alignCard.add(alignGrid, BorderLayout.CENTER);

        // ---- 卡片3：JLabel 图标标签 ----
        // 演示 JLabel 显示自定义 Icon 图标（通过实现 Icon 接口绘制彩色圆形）
        JPanel iconCard = cardPanel("JLabel 图标标签");
        // 使用 FlowLayout 居中排列，水平间距24、垂直间距16
        JPanel iconRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 24, 16));
        iconRow.setBackground(CARD_BG);
        // 三种图标颜色：红、绿、蓝
        Color[] iconColors = {new Color(231, 76, 60), new Color(46, 204, 113), new Color(52, 152, 219)};
        // 三种图标尺寸：32、48、64 像素（从小到大）
        int[] iconSizes = {32, 48, 64};
        for (int i = 0; i < 3; i++) {
            // 调用 createColorIcon 方法创建指定颜色和尺寸的圆形图标
            JLabel il = new JLabel(createColorIcon(iconColors[i], iconSizes[i], iconSizes[i]));
            // 组合边框：线框 + 内边距，让图标有边框和留白
            il.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(new Color(220, 220, 225)), // 灰色线框
                    new EmptyBorder(8, 8, 8, 8)));            // 四周8像素内边距
            iconRow.add(il);
        }
        iconCard.add(iconRow, BorderLayout.CENTER);

        // ---- 卡片4：JLabel 文本与图标组合 ----
        // 演示 JLabel 同时显示文本和图标，以及控制图标相对文本的位置
        JPanel textIconCard = cardPanel("JLabel 文本与图标组合");
        // 使用 GridLayout(3行1列) 让三个组合标签垂直排列
        JPanel tiGrid = new JPanel(new GridLayout(3, 1, 8, 8));
        tiGrid.setBackground(CARD_BG);
        // 创建一个橙色20x20的圆形图标，三个标签共用同一个图标对象
        Icon icon = createColorIcon(new Color(243, 156, 18), 20, 20);
        // 第1个：图标在文本左侧（这是默认位置）
        JLabel ti1 = new JLabel("图标在左（默认）", icon, SwingConstants.LEFT);
        ti1.setFont(BODY_FONT);
        // 第2个：通过 setHorizontalTextPosition 将文本放到图标左侧，效果是图标在右
        JLabel ti2 = new JLabel("图标在右", icon, SwingConstants.LEFT);
        ti2.setFont(BODY_FONT);
        ti2.setHorizontalTextPosition(SwingConstants.LEFT); // 文本在左 → 图标自然在右
        // 第3个：通过 setVerticalTextPosition 将文本放到图标上方，效果是图标在下
        JLabel ti3 = new JLabel("图标在下", icon, SwingConstants.CENTER);
        ti3.setFont(BODY_FONT);
        ti3.setVerticalTextPosition(SwingConstants.BOTTOM); // 文本在下 → 图标自然在上... 实际是文本在图标下方
        tiGrid.add(ti1);
        tiGrid.add(ti2);
        tiGrid.add(ti3);
        textIconCard.add(tiGrid, BorderLayout.CENTER);

        // ---- 整体布局组装 ----
        // 使用 JSplitPane 左右分栏：左侧放卡片1+卡片2，右侧放卡片3+卡片4
        // 左侧面板：卡片1（文本标签）在北，卡片2（对齐方式）在中
        JPanel left = new JPanel(new BorderLayout(GAP, GAP));
        left.setBackground(BG);
        left.add(textCard, BorderLayout.NORTH);   // 文本标签卡片放上方
        left.add(alignCard, BorderLayout.CENTER);  // 对齐方式卡片放中间（自动拉伸）

        // 右侧面板：卡片3（图标标签）在北，卡片4（文本+图标组合）在中
        JPanel right = new JPanel(new BorderLayout(GAP, GAP));
        right.setBackground(BG);
        right.add(iconCard, BorderLayout.NORTH);       // 图标标签卡片放上方
        right.add(textIconCard, BorderLayout.CENTER);   // 文本+图标组合卡片放中间

        // 创建水平分割面板，左右各放一个面板，中间有可拖拽的分隔条
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, left, right);
        split.setDividerLocation(440); // 分隔条初始位置在440像素处
        split.setBackground(BG);
        split.setBorder(null);         // 去掉默认边框，更美观

        root.add(split, BorderLayout.CENTER);
        return root;
    }

    /**
     * 创建自定义颜色圆形图标
     * 实现 Icon 接口，使用 Graphics2D 绘制带抗锯齿的圆形
     * @param color  图标颜色
     * @param width  图标宽度
     * @param height 图标高度
     */
    // 辅助方法：创建一个指定颜色的圆形图标
    // Icon 接口是 Swing 中用于表示小图标的接口，可以用于 JLabel、JButton 等组件的图标
    // 通过匿名内部类实现 Icon 接口，自定义绘制逻辑
    // 参数：color - 圆形颜色，width/height - 图标尺寸
    private static Icon createColorIcon(Color color, int width, int height) {
        // 使用匿名内部类实现 Icon 接口（需要实现3个方法）
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                // paintIcon：在指定位置绘制图标
                // 参数 c 是拥有该图标的组件，g 是绘图上下文，x/y 是绘制起点坐标
                Graphics2D g2 = (Graphics2D) g.create(); // 创建 Graphics 副本，避免影响原始绘图上下文
                // 开启抗锯齿，使圆形边缘更平滑（否则会出现锯齿）
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(color);                    // 设置填充颜色
                g2.fillOval(x, y, width, height);      // 绘制实心椭圆（宽高相等时为正圆）
                g2.dispose();                          // 释放图形资源，避免内存泄漏
            }

            @Override
            public int getIconWidth() { return width; }   // 返回图标宽度

            @Override
            public int getIconHeight() { return height; } // 返回图标高度
        };
    }

    // ======================== 11.6 文本组件 ========================

    /**
     * 创建 11.6 文本选项卡
     * 包含：JTextField 文本框（空/默认文本/指定列数/不可编辑）、
     *       JPasswordField 密码框（默认回显/自定义回显/无回显）、
     *       JTextArea 文本域（自动换行 vs 不自动换行）、
     *       综合表单（用户名+密码+个人简介）
     */
    private static JPanel createTab11_6() {
        // 创建根面板，使用 BorderLayout 作为整体布局
        JPanel root = rootPanel();

        // ---- 卡片1：JTextField 文本框 ----
        // 演示 JTextField 的4种常见用法：空文本框、带默认文本、指定列数、不可编辑
        JPanel tfCard = cardPanel("JTextField 文本框");
        // 使用 GridBagLayout 实现标签+文本框的两列布局（左标签右输入框）
        JPanel tfGrid = new JPanel(new GridBagLayout());
        tfGrid.setBackground(CARD_BG);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL; // 组件水平填充可用空间
        gbc.insets = new Insets(4, 6, 4, 6);     // 上下左右内边距

        // 4种文本框示例
        JTextField f1 = new JTextField();                   // 空文本框，无默认内容
        JTextField f2 = new JTextField("默认文本");          // 带默认文本的文本框
        JTextField f3 = new JTextField(20);                 // 指定列数为20（影响首选宽度）
        JTextField f4 = new JTextField("不可编辑的文本框");  // 不可编辑的文本框
        f4.setEditable(false);                              // 设置为不可编辑（用户无法修改内容）
        f4.setBackground(new Color(245, 245, 245));         // 灰色背景暗示不可编辑状态

        // 标签和文本框配对，用循环添加到网格中
        String[] tfLabels = {"空文本框：", "带默认文本：", "指定列数：", "不可编辑："};
        JTextField[] tfFields = {f1, f2, f3, f4};
        for (int i = 0; i < 4; i++) {
            gbc.gridx = 0;          // 第0列：标签
            gbc.gridy = i;          // 第i行
            gbc.weightx = 0;        // 标签列不参与额外空间分配
            tfGrid.add(bodyLabel(tfLabels[i]), gbc);
            gbc.gridx = 1;          // 第1列：文本框
            gbc.weightx = 1;        // 文本框列占满剩余水平空间
            tfGrid.add(tfFields[i], gbc);
        }
        tfCard.add(tfGrid, BorderLayout.CENTER);

        // ---- 卡片2：JPasswordField 密码框 ----
        // 演示密码框的3种回显模式：默认圆点、自定义字符、无回显
        JPanel pwCard = cardPanel("JPasswordField 密码框");
        // 同样使用 GridBagLayout 实现标签+密码框的两列布局
        JPanel pwGrid = new JPanel(new GridBagLayout());
        pwGrid.setBackground(CARD_BG);

        // 3种密码框示例
        JPasswordField pw1 = new JPasswordField();   // 默认回显：用圆点●遮盖输入
        JPasswordField pw2 = new JPasswordField();
        pw2.setEchoChar('*');                         // 自定义回显字符为星号*
        JPasswordField pw3 = new JPasswordField();
        pw3.setEchoChar('\0');                        // 设为空字符，即不回显（输入直接可见）

        // 标签和密码框配对
        String[] pwLabels = {"默认回显（圆点）：", "自定义回显（*）：", "无回显字符："};
        JPasswordField[] pwFields = {pw1, pw2, pw3};
        for (int i = 0; i < 3; i++) {
            gbc.gridx = 0;          // 第0列：标签
            gbc.gridy = i;          // 第i行
            gbc.weightx = 0;        // 标签列不拉伸
            pwGrid.add(bodyLabel(pwLabels[i]), gbc);
            gbc.gridx = 1;          // 第1列：密码框
            gbc.weightx = 1;        // 密码框列占满剩余空间
            pwGrid.add(pwFields[i], gbc);
        }
        pwCard.add(pwGrid, BorderLayout.CENTER);

        // 将文本框卡片和密码框卡片左右并排放在顶部
        JPanel topRow = new JPanel(new GridLayout(1, 2, GAP, GAP));
        topRow.setBackground(BG);
        topRow.add(tfCard);   // 左侧：文本框卡片
        topRow.add(pwCard);   // 右侧：密码框卡片

        // ---- 卡片3：JTextArea 文本域 ----
        // 演示 JTextArea 的换行设置：不自动换行 vs 自动换行（单词边界）
        JPanel taCard = cardPanel("JTextArea 文本域");
        // 使用 GridLayout(1行2列) 让两个文本域左右并排
        JPanel taGrid = new JPanel(new GridLayout(1, 2, GAP, GAP));
        taGrid.setBackground(CARD_BG);

        // 左侧：不自动换行的文本域
        JTextArea ta1 = new JTextArea("不自动换行的文本域：这是一段较长的文本内容，用于演示 JTextArea 的换行设置。", 3, 20);
        styleTextArea(ta1);   // 应用统一样式（等宽字体、浅色背景等）
        JScrollPane sp1 = scrollWrap(ta1); // 将文本域包装到滚动面板中
        // 给滚动面板添加带标题的边框，标明这是"不自动换行"模式
        sp1.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 225)),
                "不自动换行", TitledBorder.LEFT, TitledBorder.TOP, HINT_FONT, HINT_FG));

        // 右侧：自动换行的文本域
        JTextArea ta2 = new JTextArea("自动换行的文本域：这是一段较长的文本内容，用于演示 JTextArea 的换行设置。开启 setLineWrap 后会在边界处换行。", 3, 20);
        styleTextArea(ta2);
        ta2.setLineWrap(true);       // 开启自动换行：文本到达边界时自动换到下一行
        ta2.setWrapStyleWord(true);  // 在单词边界处换行（不会把一个单词从中间断开）
        JScrollPane sp2 = scrollWrap(ta2);
        sp2.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 225)),
                "自动换行（单词边界）", TitledBorder.LEFT, TitledBorder.TOP, HINT_FONT, HINT_FG));

        taGrid.add(sp1);  // 左侧：不自动换行
        taGrid.add(sp2);  // 右侧：自动换行
        taCard.add(taGrid, BorderLayout.CENTER);

        // ---- 卡片4：综合示例 — 简单表单 ----
        // 将 JTextField、JPasswordField、JTextArea 组合成一个完整表单
        JPanel formCard = cardPanel("综合示例 — 简单表单");
        JPanel formContent = new JPanel(new BorderLayout(GAP, GAP));
        formContent.setBackground(CARD_BG);

        // 表单输入区：用户名和密码，使用 GridBagLayout 两列布局
        JPanel inputRow = new JPanel(new GridBagLayout());
        inputRow.setBackground(CARD_BG);
        JTextField nameField = new JTextField(16);      // 用户名输入框，16列宽
        JPasswordField formPw = new JPasswordField(16); // 密码输入框，16列宽
        // 第0行：用户名标签 + 输入框
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0; inputRow.add(bodyLabel("用户名："), gbc);
        gbc.gridx = 1; gbc.weightx = 1; inputRow.add(nameField, gbc);
        // 第1行：密码标签 + 密码框
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0; inputRow.add(bodyLabel("密  码："), gbc);
        gbc.gridx = 1; gbc.weightx = 1; inputRow.add(formPw, gbc);

        // 个人简介文本域：2行20列，开启自动换行和单词边界换行
        JTextArea bioArea = new JTextArea(2, 20);
        styleTextArea(bioArea);
        bioArea.setLineWrap(true);       // 自动换行
        bioArea.setWrapStyleWord(true);  // 单词边界换行

        // 提交按钮：点击后读取所有输入并弹窗显示
        JButton submitBtn = styledButton("提 交");
        submitBtn.addActionListener(e -> {
            String name = nameField.getText();         // 获取用户名文本
            char[] pw = formPw.getPassword();          // 获取密码字符数组（安全做法，而非字符串）
            String bio = bioArea.getText();            // 获取个人简介文本
            JOptionPane.showMessageDialog(root,
                    "用户名：" + name + "\n密码长度：" + pw.length + "\n个人简介：" + bio);
            java.util.Arrays.fill(pw, '\0');           // 用完后立即清零密码数组，防止内存中残留敏感信息
        });

        // 按钮行：右对齐放置提交按钮
        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnRow.setBackground(CARD_BG);
        btnRow.add(submitBtn);

        // 组装表单：输入区在北，简介在中，按钮在南
        formContent.add(inputRow, BorderLayout.NORTH);        // 用户名+密码
        formContent.add(scrollWrap(bioArea), BorderLayout.CENTER); // 个人简介（带滚动）
        formContent.add(btnRow, BorderLayout.SOUTH);          // 提交按钮
        formCard.add(formContent, BorderLayout.CENTER);

        // ---- 整体布局组装 ----
        // 顶部：文本框+密码框并排，中部：文本域，底部：综合表单
        root.add(topRow, BorderLayout.NORTH);    // 文本框和密码框卡片
        root.add(taCard, BorderLayout.CENTER);   // 文本域卡片（占据主要空间）
        root.add(formCard, BorderLayout.SOUTH);  // 综合表单卡片

        return root;
    }

    // ======================== 11.7 按钮组件 ========================

    /**
     * 创建 11.7 按钮选项卡
     * 包含：JButton 按钮（普通/带图标/禁用/快捷键）、
     *       JRadioButton 单选按钮（性别选择 + ButtonGroup）、
     *       JCheckBox 复选框（爱好多选）、
     *       综合表单（姓名+性别+爱好）
     */
    private static JPanel createTab11_7() {
        // 创建根面板，使用 BorderLayout 作为整体布局
        JPanel root = rootPanel();

        // ---- 卡片1：JButton 按钮 ----
        // 演示 JButton 的4种常见用法：普通按钮、带图标、禁用、快捷键
        JPanel btnCard = cardPanel("JButton 按钮");
        // 使用 FlowLayout 左对齐排列按钮，水平间距GAP、垂直间距6
        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, GAP, 6));
        btnRow.setBackground(CARD_BG);
        JButton b1 = styledButton("普通按钮");                        // 普通可点击按钮
        JButton b2 = styledButton("带图标按钮");
        b2.setIcon(UIManager.getIcon("Tree.leafIcon"));               // 使用系统内置的树叶图标
        JButton b3 = styledButton("禁用按钮");
        b3.setEnabled(false);                                         // 禁用按钮，变灰且不可点击
        JButton b4 = styledButton("快捷键(A)");
        b4.setMnemonic('A');                                          // 设置快捷键 Alt+A，按下可触发按钮
        b4.setToolTipText("按 Alt+A 可触发此按钮");                    // 鼠标悬停时显示提示文字

        // 为普通按钮和快捷键按钮添加点击事件监听器
        b1.addActionListener(e -> JOptionPane.showMessageDialog(root, "你点击了: " + b1.getText()));
        b4.addActionListener(e -> JOptionPane.showMessageDialog(root, "快捷键按钮被触发！"));

        // 将4个按钮依次添加到按钮行中
        btnRow.add(b1);
        btnRow.add(b2);
        btnRow.add(b3);
        btnRow.add(b4);
        btnCard.add(btnRow, BorderLayout.CENTER);

        // ---- 卡片2：JRadioButton 单选按钮 ----
        // 演示单选按钮的用法：同一组内只能选中一个，使用 ButtonGroup 分组
        JPanel radioCard = cardPanel("JRadioButton 单选按钮");
        JPanel radioContent = new JPanel(new BorderLayout(GAP, GAP));
        radioContent.setBackground(CARD_BG);

        // 创建3个单选按钮，"男"默认选中（第二个参数true表示默认选中）
        JRadioButton maleBtn = new JRadioButton("男", true);
        JRadioButton femaleBtn = new JRadioButton("女");
        JRadioButton otherBtn = new JRadioButton("其他");
        // ButtonGroup 确保同一组内的单选按钮互斥（只能选一个）
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleBtn);
        genderGroup.add(femaleBtn);
        genderGroup.add(otherBtn);

        // 单选按钮行：标签 + 3个单选按钮
        JPanel radioRow = new JPanel(new FlowLayout(FlowLayout.LEFT, GAP, 4));
        radioRow.setBackground(CARD_BG);
        radioRow.add(bodyLabel("请选择性别:"));
        radioRow.add(maleBtn);
        radioRow.add(femaleBtn);
        radioRow.add(otherBtn);

        // "确认选择"按钮：遍历所有单选按钮，判断哪个被选中
        JButton confirmGender = styledButton("确认选择");
        confirmGender.addActionListener(e -> {
            String s = "未选择";
            if (maleBtn.isSelected()) s = maleBtn.getText();     // 判断"男"是否被选中
            if (femaleBtn.isSelected()) s = femaleBtn.getText(); // 判断"女"是否被选中
            if (otherBtn.isSelected()) s = otherBtn.getText();   // 判断"其他"是否被选中
            JOptionPane.showMessageDialog(root, "你选择的性别是: " + s);
        });
        // "重置"按钮：清除所有选择
        JButton resetGender = styledButton("重置");
        resetGender.addActionListener(e -> genderGroup.clearSelection()); // 清除组内所有选中状态

        // 操作按钮行
        JPanel radioBtnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, GAP, 4));
        radioBtnRow.setBackground(CARD_BG);
        radioBtnRow.add(confirmGender);
        radioBtnRow.add(resetGender);

        // 组装单选卡片：选项在北，按钮在中
        radioContent.add(radioRow, BorderLayout.NORTH);
        radioContent.add(radioBtnRow, BorderLayout.CENTER);
        radioCard.add(radioContent, BorderLayout.CENTER);

        // ---- 卡片3：JCheckBox 复选框 ----
        // 演示复选框的用法：可以同时选中多个，互不影响
        JPanel checkCard = cardPanel("JCheckBox 复选框");
        JPanel checkContent = new JPanel(new BorderLayout(GAP, GAP));
        checkContent.setBackground(CARD_BG);

        // 创建5个爱好复选框，"阅读"和"运动"默认选中
        JCheckBox readingBox = new JCheckBox("阅读", true);   // true表示默认选中
        JCheckBox musicBox = new JCheckBox("音乐");
        JCheckBox sportsBox = new JCheckBox("运动", true);     // true表示默认选中
        JCheckBox travelBox = new JCheckBox("旅行");
        JCheckBox codingBox = new JCheckBox("编程");

        // 复选框行：标签 + 5个复选框
        JPanel checkRow = new JPanel(new FlowLayout(FlowLayout.LEFT, GAP, 4));
        checkRow.setBackground(CARD_BG);
        checkRow.add(bodyLabel("请选择爱好:"));
        checkRow.add(readingBox);
        checkRow.add(musicBox);
        checkRow.add(sportsBox);
        checkRow.add(travelBox);
        checkRow.add(codingBox);

        // "确认爱好"按钮：遍历所有复选框，拼接选中的爱好
        JButton confirmHobby = styledButton("确认爱好");
        confirmHobby.addActionListener(e -> {
            StringBuilder h = new StringBuilder("你的爱好: ");
            if (readingBox.isSelected()) h.append("阅读 ");    // 判断"阅读"是否被选中
            if (musicBox.isSelected()) h.append("音乐 ");
            if (sportsBox.isSelected()) h.append("运动 ");
            if (travelBox.isSelected()) h.append("旅行 ");
            if (codingBox.isSelected()) h.append("编程 ");
            // 如果没有任何爱好被选中，显示"无"
            if (h.length() == "你的爱好: ".length()) h.append("无");
            JOptionPane.showMessageDialog(root, h.toString());
        });
        // 操作按钮行
        JPanel checkBtnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, GAP, 4));
        checkBtnRow.setBackground(CARD_BG);
        checkBtnRow.add(confirmHobby);

        // 组装复选卡片：选项在北，按钮在中
        checkContent.add(checkRow, BorderLayout.NORTH);
        checkContent.add(checkBtnRow, BorderLayout.CENTER);
        checkCard.add(checkContent, BorderLayout.CENTER);

        // ---- 卡片4：综合表单 ----
        // 将 JTextField、JRadioButton、JCheckBox 组合成一个完整表单
        JPanel formCard = cardPanel("综合表单");
        // 使用 GridBagLayout 实现标签+组件的两列表单布局
        JPanel formContent = new JPanel(new GridBagLayout());
        formContent.setBackground(CARD_BG);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL; // 组件水平填充可用空间
        gbc.insets = new Insets(4, 6, 4, 6);     // 上下左右内边距

        // 表单组件：姓名输入框、性别单选、爱好复选
        JTextField nameField = new JTextField(10);              // 姓名文本框，10列宽
        JRadioButton fmBtn = new JRadioButton("男", true);      // "男"默认选中
        JRadioButton ffBtn = new JRadioButton("女");
        ButtonGroup fg = new ButtonGroup();                     // 性别单选按钮组
        fg.add(fmBtn);
        fg.add(ffBtn);
        JCheckBox fRead = new JCheckBox("阅读");                // 爱好复选框
        JCheckBox fCode = new JCheckBox("编程");
        JCheckBox fSport = new JCheckBox("运动");

        // 第0行：姓名标签 + 文本框
        gbc.gridx = 0; gbc.gridy = 0; formContent.add(bodyLabel("姓名:"), gbc);
        gbc.gridx = 1; formContent.add(nameField, gbc);
        // 第1行：性别标签 + 单选按钮行
        gbc.gridx = 0; gbc.gridy = 1; formContent.add(bodyLabel("性别:"), gbc);
        gbc.gridx = 1;
        // 将两个单选按钮放在一个 FlowLayout 面板中，作为 GridBagLayout 的一个单元格
        JPanel genderRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        genderRow.setBackground(CARD_BG);
        genderRow.add(fmBtn);
        genderRow.add(ffBtn);
        formContent.add(genderRow, gbc);
        // 第2行：爱好标签 + 复选框行
        gbc.gridx = 0; gbc.gridy = 2; formContent.add(bodyLabel("爱好:"), gbc);
        gbc.gridx = 1;
        // 将三个复选框放在一个 FlowLayout 面板中，作为 GridBagLayout 的一个单元格
        JPanel hobbyRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        hobbyRow.setBackground(CARD_BG);
        hobbyRow.add(fRead);
        hobbyRow.add(fCode);
        hobbyRow.add(fSport);
        formContent.add(hobbyRow, gbc);

        // "提交"按钮：读取所有表单数据并弹窗显示
        JButton submitBtn = styledButton("提交");
        submitBtn.addActionListener(e -> {
            String name = nameField.getText();                              // 获取姓名
            String gender = fmBtn.isSelected() ? "男" : "女";               // 三目运算判断性别
            StringBuilder hobbies = new StringBuilder();
            if (fRead.isSelected()) hobbies.append("阅读 ");                // 拼接选中的爱好
            if (fCode.isSelected()) hobbies.append("编程 ");
            if (fSport.isSelected()) hobbies.append("运动 ");
            JOptionPane.showMessageDialog(root,
                    "姓名: " + name + "\n性别: " + gender + "\n爱好: " + (hobbies.length() > 0 ? hobbies : "无"));
        });
        // "重置"按钮：清空所有表单输入
        JButton resetBtn = styledButton("重置");
        resetBtn.addActionListener(e -> {
            nameField.setText("");              // 清空姓名文本框
            fg.clearSelection();                // 清除性别单选选中状态
            fRead.setSelected(false);           // 取消"阅读"选中
            fCode.setSelected(false);           // 取消"编程"选中
            fSport.setSelected(false);          // 取消"运动"选中
        });

        // 第3行：提交和重置按钮，横跨两列（gridwidth=2）
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        JPanel formBtnRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, GAP, 4));
        formBtnRow.setBackground(CARD_BG);
        formBtnRow.add(submitBtn);
        formBtnRow.add(resetBtn);
        formContent.add(formBtnRow, gbc);
        formCard.add(formContent, BorderLayout.CENTER);

        // ---- 整体布局组装 ----
        // 顶部：按钮卡片，中部：单选+复选左右并排，底部：综合表单
        root.add(btnCard, BorderLayout.NORTH);  // JButton 卡片
        // 用 GridLayout(1行2列) 让单选卡片和复选卡片左右并排
        JPanel mid = new JPanel(new GridLayout(1, 2, GAP, GAP));
        mid.setBackground(BG);
        mid.add(radioCard);                     // 左侧：单选按钮卡片
        mid.add(checkCard);                     // 右侧：复选框卡片
        root.add(mid, BorderLayout.CENTER);
        root.add(formCard, BorderLayout.SOUTH); // 综合表单卡片

        return root;
    }

    // ======================== 11.8 列表组件 ========================

    /**
     * 创建 11.8 列表选项卡
     * 包含：JComboBox 下拉列表（基本选择 + 可编辑/添加/删除）、
     *       JList 列表（单选模式 + 多选模式 + DefaultListModel 动态增删）
     */
    private static JPanel createTab11_8() {
        // 创建根面板，使用 BorderLayout，浅灰蓝背景 + 内边距
        JPanel root = rootPanel();

        // ---- 卡片1：JComboBox 下拉列表 ----
        // 展示 JComboBox 的基本用法：选择城市、确认选择、监听选项变化
        // 以及可编辑下拉框的增删查功能
        JPanel comboCard = cardPanel("JComboBox 下拉列表");
        // 使用 GridBagLayout 实现灵活的表格布局（标签 + 下拉框 + 按钮三列）
        JPanel comboContent = new JPanel(new GridBagLayout());
        comboContent.setBackground(CARD_BG);
        // GridBagConstraints 用于控制每个组件在 GridBagLayout 中的位置和大小
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL; // 组件水平拉伸填满单元格
        gbc.insets = new Insets(4, 6, 4, 6);      // 组件四周间距：上4、左6、下4、右6

        // --- 城市选择下拉框 ---
        // 准备下拉框的选项数据
        String[] cities = {"北京", "上海", "广州", "深圳", "杭州", "成都"};
        // 创建下拉框，传入选项数组
        JComboBox<String> cityCombo = new JComboBox<>(cities);
        cityCombo.setSelectedIndex(0); // 默认选中第0项（北京）
        cityCombo.setFont(BODY_FONT);  // 设置统一样式字体

        // "确认城市"按钮：点击后弹出对话框显示选择结果
        JButton confirmCity = styledButton("确认城市");
        confirmCity.addActionListener(e -> {
            // getSelectedItem() 获取当前选中的项（返回 Object，需强转为 String）
            String s = (String) cityCombo.getSelectedItem();
            // getSelectedIndex() 获取选中项的索引（从0开始）
            JOptionPane.showMessageDialog(root, "你选择了: " + s + " (索引: " + cityCombo.getSelectedIndex() + ")");
        });
        // addItemListener 监听选项变化事件（选中/取消选中都会触发）
        cityCombo.addItemListener(e -> {
            // 只在选项被"选中"时打印，避免取消选中时也输出
            if (e.getStateChange() == ItemEvent.SELECTED) System.out.println("选中了: " + e.getItem());
        });

        // 将"城市标签"放在第0行第0列
        gbc.gridx = 0; gbc.gridy = 0; comboContent.add(bodyLabel("请选择城市:"), gbc);
        // 将"城市下拉框"放在第0行第1列，weightx=1 表示该列占据多余的水平空间
        gbc.gridx = 1; gbc.weightx = 1; comboContent.add(cityCombo, gbc);
        // 将"确认按钮"放在第0行第2列，weightx=0 表示不额外占用空间
        gbc.gridx = 2; gbc.weightx = 0; comboContent.add(confirmCity, gbc);

        // --- 可编辑颜色下拉框 ---
        // 准备颜色选项数据
        String[] colors = {"红色", "绿色", "蓝色", "黄色"};
        // setEditable(true) 允许用户在下拉框中自由输入文本（不仅限于已有选项）
        JComboBox<String> colorCombo = new JComboBox<>(colors);
        colorCombo.setEditable(true);
        colorCombo.setFont(BODY_FONT);

        // 三个操作按钮：添加、删除、查看数量
        JButton addBtn = styledButton("添加");
        JButton rmBtn = styledButton("删除");
        JButton cntBtn = styledButton("数量");

        // "添加"按钮：将用户输入的文本作为新选项添加到下拉框
        addBtn.addActionListener(e -> {
            // 获取用户在可编辑下拉框中输入或选择的文本
            String input = (String) colorCombo.getSelectedItem();
            if (input != null && !input.isEmpty()) {
                // 遍历已有选项，检查是否已存在相同项（避免重复添加）
                boolean exists = false;
                for (int i = 0; i < colorCombo.getItemCount(); i++) {
                    if (colorCombo.getItemAt(i).equals(input)) { exists = true; break; }
                }
                if (!exists) {
                    // addItem() 向下拉框末尾添加新选项
                    colorCombo.addItem(input);
                    JOptionPane.showMessageDialog(root, "已添加: " + input);
                } else {
                    JOptionPane.showMessageDialog(root, "选项已存在: " + input);
                }
            }
        });
        // "删除"按钮：删除当前选中的选项
        rmBtn.addActionListener(e -> {
            // getSelectedIndex() 返回选中项的索引，-1 表示没有选中
            int idx = colorCombo.getSelectedIndex();
            if (idx >= 0) {
                String rm = colorCombo.getItemAt(idx);
                // removeItemAt() 根据索引删除选项
                colorCombo.removeItemAt(idx);
                JOptionPane.showMessageDialog(root, "已删除: " + rm);
            }
        });
        // "数量"按钮：显示当前下拉框中的选项总数
        cntBtn.addActionListener(e -> JOptionPane.showMessageDialog(root, "当前选项数量: " + colorCombo.getItemCount()));

        // 将"颜色标签"放在第1行第0列
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0; comboContent.add(bodyLabel("选择/输入颜色:"), gbc);
        // 将"颜色下拉框"放在第1行第1列
        gbc.gridx = 1; gbc.weightx = 1; comboContent.add(colorCombo, gbc);
        // 将三个按钮放在第1行第2列，用 FlowLayout 水平排列
        gbc.gridx = 2; gbc.weightx = 0;
        JPanel editBtnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0)); // 左对齐，水平间距4像素
        editBtnRow.setBackground(CARD_BG);
        editBtnRow.add(addBtn);
        editBtnRow.add(rmBtn);
        editBtnRow.add(cntBtn);
        comboContent.add(editBtnRow, gbc);
        // 将整个下拉框内容区域放入卡片中心
        comboCard.add(comboContent, BorderLayout.CENTER);

        // ---- 卡片2：JList 列表 ----
        // 展示 JList 的单选和多选两种模式
        JPanel listCard = cardPanel("JList 列表");
        // 使用 1行2列 的网格布局，左右分别展示单选和多选
        JPanel listGrid = new JPanel(new GridLayout(1, 2, GAP, GAP));
        listGrid.setBackground(CARD_BG);

        // --- 单选模式 ---
        // 准备水果列表数据
        String[] fruits = {"苹果", "香蕉", "橙子", "葡萄", "西瓜", "芒果", "草莓", "蓝莓"};
        // 创建 JList，传入字符串数组作为列表数据
        JList<String> fruitList = new JList<>(fruits);
        // 设置为单选模式（一次只能选中一项）
        fruitList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        // setVisibleRowCount 设置列表可见的行数（超出部分需要滚动）
        fruitList.setVisibleRowCount(5);
        // 自定义选中项的背景色和前景色
        fruitList.setSelectionBackground(new Color(63, 81, 181)); // 选中背景：蓝紫色
        fruitList.setSelectionForeground(Color.WHITE);             // 选中前景：白色
        fruitList.setFont(BODY_FONT);
        // 将 JList 放入滚动面板，使其支持滚动浏览
        JScrollPane fruitScroll = scrollWrap(fruitList);
        // 设置滚动面板的推荐大小（宽160，高130像素）
        fruitScroll.setPreferredSize(new Dimension(160, 130));

        // "确认选择"按钮：获取当前选中的水果
        JButton confirmFruit = styledButton("确认选择");
        confirmFruit.addActionListener(e -> {
            // getSelectedValue() 返回选中的值（单选模式下只有一个）
            String s = fruitList.getSelectedValue();
            if (s != null) JOptionPane.showMessageDialog(root, "你选择了: " + s + " (索引: " + fruitList.getSelectedIndex() + ")");
            else JOptionPane.showMessageDialog(root, "请先选择一个水果！");
        });

        // 组装单选面板：标题在上，列表居中，按钮在下
        JPanel singlePanel = new JPanel(new BorderLayout(GAP, GAP));
        singlePanel.setBackground(CARD_BG);
        singlePanel.add(sectionTitle("单选模式"), BorderLayout.NORTH);
        singlePanel.add(fruitScroll, BorderLayout.CENTER);
        singlePanel.add(confirmFruit, BorderLayout.SOUTH);

        // --- 多选模式 ---
        // DefaultListModel 是 JList 的动态数据模型，支持增删操作
        // 与直接传数组不同，使用 Model 可以在运行时修改列表内容
        DefaultListModel<String> listModel = new DefaultListModel<>();
        String[] langs = {"Java", "Python", "C++", "JavaScript", "Go", "Rust", "Swift", "Kotlin"};
        // 逐个添加元素到数据模型
        for (String l : langs) listModel.addElement(l);

        // 创建 JList，传入 DefaultListModel 作为数据源
        JList<String> langList = new JList<>(listModel);
        // 设置为多选模式（按住 Ctrl 可多选，按住 Shift 可连续选择）
        langList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        langList.setVisibleRowCount(6); // 可见6行
        langList.setFont(BODY_FONT);
        JScrollPane langScroll = scrollWrap(langList);
        langScroll.setPreferredSize(new Dimension(160, 130));

        // 三个操作按钮：确认选择、添加语言、删除语言
        JButton confirmLang = styledButton("确认");
        JButton addLang = styledButton("添加");
        JButton rmLang = styledButton("删除");

        // "确认"按钮：获取所有选中的语言
        confirmLang.addActionListener(e -> {
            // getSelectedValuesList() 返回所有选中项的 List（多选模式下可能有多个）
            List<String> sel = langList.getSelectedValuesList();
            if (!sel.isEmpty()) JOptionPane.showMessageDialog(root, "你选择了: " + String.join(", ", sel));
            else JOptionPane.showMessageDialog(root, "请先选择编程语言！");
        });
        // "添加"按钮：弹出输入框，将用户输入添加到列表末尾
        addLang.addActionListener(e -> {
            // showInputDialog 弹出输入对话框，返回用户输入的字符串
            String input = JOptionPane.showInputDialog(root, "请输入编程语言名称:");
            if (input != null && !input.isEmpty()) listModel.addElement(input); // addElement 向模型末尾添加元素
        });
        // "删除"按钮：删除所有选中的语言
        rmLang.addActionListener(e -> {
            // getSelectedIndices() 返回所有选中项的索引数组
            int[] idx = langList.getSelectedIndices();
            // 从后往前删除！如果从前往后删，删除后索引会变化导致错位
            for (int i = idx.length - 1; i >= 0; i--) listModel.remove(idx[i]);
        });

        // 将三个按钮用 FlowLayout 水平排列
        JPanel multiBtnRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 4, 0)); // 居中对齐
        multiBtnRow.setBackground(CARD_BG);
        multiBtnRow.add(confirmLang);
        multiBtnRow.add(addLang);
        multiBtnRow.add(rmLang);

        // 组装多选面板：标题在上，列表居中，按钮在下
        JPanel multiPanel = new JPanel(new BorderLayout(GAP, GAP));
        multiPanel.setBackground(CARD_BG);
        multiPanel.add(sectionTitle("多选模式 (Ctrl多选)"), BorderLayout.NORTH);
        multiPanel.add(langScroll, BorderLayout.CENTER);
        multiPanel.add(multiBtnRow, BorderLayout.SOUTH);

        // 将单选面板和多选面板并排放置
        listGrid.add(singlePanel);
        listGrid.add(multiPanel);
        listCard.add(listGrid, BorderLayout.CENTER);

        // 将下拉框卡片放在上方，列表卡片放在中间
        root.add(comboCard, BorderLayout.NORTH);
        root.add(listCard, BorderLayout.CENTER);

        return root;
    }

    // ======================== 11.9 事件监听器 ========================

    /**
     * 创建 11.9 事件选项卡
     * 使用嵌套选项卡分为 4 个子页面：ActionListener、KeyListener、MouseListener、WindowListener
     */
    private static JPanel createTab11_9() {
        // 创建根面板，使用 BorderLayout，浅灰蓝背景 + 内边距
        JPanel root = rootPanel();

        // 创建嵌套的选项卡面板，将4种事件监听器分为4个子页面
        // 这样用户可以在同一个选项卡内切换不同的事件类型
        JTabbedPane eventTab = new JTabbedPane();
        eventTab.setFont(BODY_FONT); // 设置选项卡标签字体
        // 每个子页面由独立的方法创建，保持代码清晰
        eventTab.addTab("ActionListener", createActionTab()); // 动作事件：按钮点击、文本框回车
        eventTab.addTab("KeyListener", createKeyTab());       // 键盘事件：按键按下/释放/输入
        eventTab.addTab("MouseListener", createMouseTab());   // 鼠标事件：点击/按下/释放/进入/离开
        eventTab.addTab("WindowListener", createWindowTab()); // 窗体事件：打开/关闭/最小化/激活

        // 将嵌套选项卡面板放入根面板的中心区域
        root.add(eventTab, BorderLayout.CENTER);
        return root;
    }

    /** ActionListener 子页面：按钮点击计数 + 文本框回车事件 */
    private static JPanel createActionTab() {
        // 创建根面板
        JPanel root = rootPanel();

        // ---- 卡片1：按钮点击计数 ----
        // 演示 ActionListener 最常见的用法：监听按钮点击
        JPanel clickCard = cardPanel("按钮点击计数");
        // 使用 FlowLayout 左对齐排列组件，水平间距 GAP，垂直间距 8
        JPanel clickContent = new JPanel(new FlowLayout(FlowLayout.LEFT, GAP, 8));
        clickContent.setBackground(CARD_BG);

        // 用于显示点击次数的标签
        JLabel countLabel = new JLabel("点击次数: 0");
        countLabel.setFont(new Font("微软雅黑", Font.BOLD, 16)); // 大号粗体，突出显示
        countLabel.setForeground(ACCENT); // 蓝紫色主题色
        // 使用 int 数组而不是 int 变量，因为 lambda 表达式中只能使用 final 或 effectively final 的变量
        // 数组引用本身不变（是 final 的），但可以修改数组内的值
        int[] count = {0};

        // "点击我"按钮：每次点击计数+1
        JButton clickBtn = styledButton("点击我");
        clickBtn.addActionListener(e -> {
            count[0]++; // 计数器自增
            countLabel.setText("点击次数: " + count[0]); // 更新标签文字
        });
        // "重置"按钮：将计数器归零
        JButton resetBtn = styledButton("重置");
        resetBtn.addActionListener(e -> {
            count[0] = 0; // 计数器归零
            countLabel.setText("点击次数: " + count[0]); // 更新标签文字
        });

        // 按顺序添加组件：按钮 → 重置按钮 → 间距 → 计数标签
        clickContent.add(clickBtn);
        clickContent.add(resetBtn);
        clickContent.add(Box.createHorizontalStrut(20)); // 添加20像素的水平间距，分隔按钮和标签
        clickContent.add(countLabel);
        clickCard.add(clickContent, BorderLayout.CENTER);

        // ---- 卡片2：文本框回车事件 ----
        // 演示 ActionListener 在 JTextField 上的用法：按回车触发事件
        JPanel enterCard = cardPanel("文本框回车事件");
        JPanel enterContent = new JPanel(new FlowLayout(FlowLayout.LEFT, GAP, 8));
        enterContent.setBackground(CARD_BG);

        // 创建文本框，20列宽
        JTextField inputField = new JTextField(20);
        inputField.setFont(BODY_FONT);
        // JTextField 的 ActionListener 在用户按下回车键时触发
        // 这与按钮的 ActionListener 触发方式不同（按钮是点击触发）
        inputField.addActionListener(e -> JOptionPane.showMessageDialog(root, "文本框回车事件: " + inputField.getText()));

        enterContent.add(bodyLabel("输入文本后按回车:"));
        enterContent.add(inputField);
        enterCard.add(enterContent, BorderLayout.CENTER);

        // 将点击计数卡片放在上方，回车事件卡片放在中间
        root.add(clickCard, BorderLayout.NORTH);
        root.add(enterCard, BorderLayout.CENTER);

        return root;
    }

    /** KeyListener 子页面：方向键移动红点 + 键盘事件信息显示 */
    private static JPanel createKeyTab() {
        // 创建根面板
        JPanel root = rootPanel();

        // 顶部提示标签，告诉用户如何操作
        JLabel hint = hintLabel("点击下方白色区域后，使用方向键移动红点，按其他键查看键盘信息");
        hint.setBorder(new EmptyBorder(4, 0, 4, 0)); // 上下各4像素间距

        // 右侧信息区域：显示键盘事件的详细信息（键码、键名、修饰键等）
        JTextArea infoArea = new JTextArea();
        infoArea.setEditable(false); // 只读，不允许用户编辑
        styleTextArea(infoArea);     // 应用统一样式（等宽字体、浅色背景）

        // 中央绘图面板：用于显示可移动的红点
        // 这是一个普通 JPanel，通过 KeyListener 监听键盘事件
        JPanel drawPanel = new JPanel();
        drawPanel.setFocusable(true); // 必须设置为可获取焦点，否则无法接收键盘事件！
        drawPanel.setBackground(Color.WHITE); // 白色背景，方便看清红点
        drawPanel.setBorder(new LineBorder(new Color(200, 200, 205))); // 浅灰色边框

        // 红点的初始坐标（使用数组以便在匿名内部类中修改）
        int[] posX = {200}; // 初始 X 坐标
        int[] posY = {150}; // 初始 Y 坐标

        // 添加 KeyListener 监听器，需要实现3个方法：keyTyped、keyPressed、keyReleased
        drawPanel.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {
                // keyTyped：当按键输入产生字符时触发（只对可打印字符有效）
                // 例如按字母键、数字键会触发，但按方向键、Shift键不会触发
                // getKeyChar() 返回输入的字符
                infoArea.setText("keyTyped - 字符: '" + e.getKeyChar() + "'\n" + infoArea.getText());
            }

            @Override
            public void keyPressed(KeyEvent e) {
                // keyPressed：当按键被按下时触发（对所有键都有效，包括方向键、功能键等）
                StringBuilder sb = new StringBuilder();
                sb.append("keyPressed - 键码: ").append(e.getKeyCode());     // getKeyCode() 返回键码（整数）
                sb.append(", 键名: ").append(KeyEvent.getKeyText(e.getKeyCode())); // 将键码转为可读名称
                // 检测修饰键是否同时被按下
                if (e.isShiftDown()) sb.append(" [Shift]");   // Shift 键
                if (e.isControlDown()) sb.append(" [Ctrl]");  // Ctrl 键
                if (e.isAltDown()) sb.append(" [Alt]");       // Alt 键
                // 将信息插入到文本区域的最前面（最新的信息在最上面）
                infoArea.setText(sb + "\n" + infoArea.getText());

                // 根据方向键移动红点位置
                int step = 10; // 每次移动10像素
                // VK_UP/DOWN/LEFT/RIGHT 是方向键的虚拟键码常量
                // Math.max/min 确保红点不会移出面板边界
                if (e.getKeyCode() == KeyEvent.VK_UP) posY[0] = Math.max(0, posY[0] - step);       // 上移
                if (e.getKeyCode() == KeyEvent.VK_DOWN) posY[0] = Math.min(drawPanel.getHeight() - 10, posY[0] + step);   // 下移
                if (e.getKeyCode() == KeyEvent.VK_LEFT) posX[0] = Math.max(0, posX[0] - step);      // 左移
                if (e.getKeyCode() == KeyEvent.VK_RIGHT) posX[0] = Math.min(drawPanel.getWidth() - 10, posX[0] + step);   // 右移
                // 请求重绘面板，这会触发 paintComponent 方法重新绘制红点
                drawPanel.repaint();
            }

            @Override
            public void keyReleased(KeyEvent e) {
                // keyReleased：当按键被释放时触发
                infoArea.setText("keyReleased - 键名: " + KeyEvent.getKeyText(e.getKeyCode()) + "\n" + infoArea.getText());
            }
        });

        // addNotify() 确保面板已创建对等体（peer），这对于焦点获取和键盘事件很重要
        drawPanel.addNotify();
        // 在绘图面板上添加一个自定义 JComponent，用于绘制红点
        // 通过重写 paintComponent 方法实现自定义绘制
        drawPanel.add(new JComponent() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g); // 先调用父类方法，清除旧内容
                // 将 Graphics 转为 Graphics2D，以使用更多绘图功能
                Graphics2D g2 = (Graphics2D) g.create();
                // 开启抗锯齿，使圆形边缘更平滑
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(231, 76, 60)); // 红色
                g2.fillOval(posX[0], posY[0], 14, 14); // 绘制14x14像素的实心圆
                g2.dispose(); // 释放图形资源，避免内存泄漏
            }
        });

        // 组装布局：提示在北，信息区域在东，绘图面板居中
        root.add(hint, BorderLayout.NORTH);
        root.add(scrollWrap(infoArea), BorderLayout.EAST); // 信息区域放在右侧，带滚动
        root.add(drawPanel, BorderLayout.CENTER);          // 绘图面板占据剩余空间

        // 延迟请求焦点，确保面板已显示后再获取焦点
        SwingUtilities.invokeLater(drawPanel::requestFocusInWindow);
        return root;
    }

    /** MouseListener 子页面：鼠标点击/按下/释放/进入/离开 + 鼠标移动/拖动 */
    private static JPanel createMouseTab() {
        // 创建根面板
        JPanel root = rootPanel();

        // 顶部状态标签：实时显示鼠标位置或拖动状态
        JLabel statusLabel = new JLabel("鼠标位置: (0, 0)");
        statusLabel.setFont(BODY_FONT);
        statusLabel.setForeground(ACCENT); // 蓝紫色主题色
        statusLabel.setBorder(new EmptyBorder(4, 0, 4, 0)); // 上下各4像素间距

        // 中央鼠标操作区域：用户在此区域操作鼠标来触发事件
        JPanel mousePanel = new JPanel();
        mousePanel.setBackground(new Color(245, 247, 250)); // 浅灰蓝色背景
        mousePanel.setBorder(new LineBorder(new Color(200, 200, 205))); // 浅灰色边框

        // 底部信息区域：显示鼠标事件的详细信息
        JTextArea infoArea = new JTextArea(6, 30); // 6行30列的文本区域
        infoArea.setEditable(false); // 只读
        styleTextArea(infoArea);     // 应用统一样式

        // 添加 MouseListener 监听器，需要实现5个方法
        mousePanel.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // mouseClicked：鼠标点击完成时触发（按下+释放在同一位置）
                // getButton() 返回哪个鼠标键被点击（1=左键，2=中键，3=右键）
                // getClickCount() 返回连续点击次数（可用于判断双击）
                // getX()/getY() 返回鼠标相对于组件的坐标
                infoArea.setText("mouseClicked - " + getButtonName(e.getButton()) + " 次数: " + e.getClickCount() + " 位置: (" + e.getX() + ", " + e.getY() + ")\n" + infoArea.getText());
            }
            @Override
            public void mousePressed(MouseEvent e) {
                // mousePressed：鼠标键按下时触发（不管后续是否释放）
                infoArea.setText("mousePressed - " + getButtonName(e.getButton()) + " 位置: (" + e.getX() + ", " + e.getY() + ")\n" + infoArea.getText());
            }
            @Override
            public void mouseReleased(MouseEvent e) {
                // mouseReleased：鼠标键释放时触发
                infoArea.setText("mouseReleased - " + getButtonName(e.getButton()) + " 位置: (" + e.getX() + ", " + e.getY() + ")\n" + infoArea.getText());
            }
            @Override
            public void mouseEntered(MouseEvent e) {
                // mouseEntered：鼠标光标进入组件区域时触发
                infoArea.setText("mouseEntered - 鼠标进入面板\n" + infoArea.getText());
            }
            @Override
            public void mouseExited(MouseEvent e) {
                // mouseExited：鼠标光标离开组件区域时触发
                infoArea.setText("mouseExited - 鼠标离开面板\n" + infoArea.getText());
            }
        });

        // 添加 MouseMotionListener 监听器，需要实现2个方法
        // MouseListener 和 MouseMotionListener 是两个独立的接口
        // MouseMotionListener 专门处理鼠标移动和拖动事件
        mousePanel.addMouseMotionListener(new MouseMotionListener() {
            @Override
            public void mouseDragged(MouseEvent e) {
                // mouseDragged：鼠标按住键并移动时触发（拖动操作）
                statusLabel.setText("鼠标拖动: (" + e.getX() + ", " + e.getY() + ")");
            }
            @Override
            public void mouseMoved(MouseEvent e) {
                // mouseMoved：鼠标移动时触发（不需要按住键）
                statusLabel.setText("鼠标位置: (" + e.getX() + ", " + e.getY() + ")");
            }
        });

        // 组装布局：状态标签在北，鼠标操作区域居中，信息区域在南
        root.add(statusLabel, BorderLayout.NORTH);
        root.add(mousePanel, BorderLayout.CENTER);
        root.add(scrollWrap(infoArea), BorderLayout.SOUTH); // 信息区域带滚动

        return root;
    }

    // 辅助方法：将鼠标键编号转换为中文名称
    // MouseEvent.getButton() 返回的是整数常量，此方法将其转为可读的中文
    private static String getButtonName(int button) {
        switch (button) {
            case MouseEvent.BUTTON1: return "左键";   // BUTTON1 = 1，鼠标左键（最常用的键）
            case MouseEvent.BUTTON2: return "中键";   // BUTTON2 = 2，鼠标中键（通常用于滚动）
            case MouseEvent.BUTTON3: return "右键";   // BUTTON3 = 3，鼠标右键（通常用于弹出菜单）
            default: return "未知键(" + button + ")"; // 其他情况（如多键鼠标的额外按键）
        }
    }

    /** WindowListener 子页面：打开新窗口观察窗体生命周期事件 */
    private static JPanel createWindowTab() {
        // 创建根面板
        JPanel root = rootPanel();

        // 信息区域：显示窗体事件日志（在主窗口中显示）
        JTextArea infoArea = new JTextArea();
        infoArea.setEditable(false); // 只读
        styleTextArea(infoArea);     // 应用统一样式

        // "打开新窗口"按钮：点击后创建一个新的 JFrame 来观察窗体事件
        JButton openBtn = styledButton("打开新窗口观察窗体事件");
        openBtn.addActionListener(e -> {
            // 创建新的 JFrame 窗口
            JFrame ef = new JFrame("WindowListener 窗体事件示例");
            ef.setSize(400, 300);                        // 设置窗口大小
            ef.setLocationRelativeTo(root);              // 相对于主窗口居中
            ef.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // 关闭时仅释放该窗口资源，不影响主窗口

            // 新窗口内的信息区域，同时在新窗口和主窗口中显示事件日志
            JTextArea eventInfo = new JTextArea();
            eventInfo.setEditable(false);
            styleTextArea(eventInfo);

            // 使用 WindowAdapter 而非直接实现 WindowListener 接口
            // WindowAdapter 是 WindowListener 的适配器类，提供了所有方法的空实现
            // 这样我们只需重写关心的方法，而不必实现所有7个方法
            ef.addWindowListener(new WindowAdapter() {
                @Override
                public void windowOpened(WindowEvent ev) {
                    // windowOpened：窗口首次变为可见时触发（只触发一次）
                    eventInfo.append("windowOpened - 窗体已打开\n");
                    infoArea.append("windowOpened - 窗体已打开\n"); // 同时在主窗口中记录
                }
                @Override
                public void windowClosing(WindowEvent ev) {
                    // windowClosing：用户点击关闭按钮时触发（窗口还未关闭）
                    // 可以在这里做确认操作，如"确定要关闭吗？"
                    eventInfo.append("windowClosing - 窗体正在关闭\n");
                    infoArea.append("windowClosing - 窗体正在关闭\n");
                }
                @Override
                public void windowClosed(WindowEvent ev) {
                    // windowClosed：窗口已经关闭后触发（在 windowClosing 之后）
                    // 注意：此事件只在主窗口的日志中显示，因为新窗口已关闭
                    infoArea.append("windowClosed - 窗体已关闭\n");
                }
                @Override
                public void windowIconified(WindowEvent ev) {
                    // windowIconified：窗口被最小化时触发
                    eventInfo.append("windowIconified - 窗体已最小化\n");
                    infoArea.append("windowIconified - 窗体已最小化\n");
                }
                @Override
                public void windowDeiconified(WindowEvent ev) {
                    // windowDeiconified：窗口从最小化恢复时触发
                    eventInfo.append("windowDeiconified - 窗体已恢复\n");
                    infoArea.append("windowDeiconified - 窗体已恢复\n");
                }
                @Override
                public void windowActivated(WindowEvent ev) {
                    // windowActivated：窗口获得焦点（被激活）时触发
                    // 例如：点击窗口标题栏、从其他窗口切换过来
                    eventInfo.append("windowActivated - 窗体已激活\n");
                    infoArea.append("windowActivated - 窗体已激活\n");
                }
                @Override
                public void windowDeactivated(WindowEvent ev) {
                    // windowDeactivated：窗口失去焦点时触发
                    // 例如：点击了其他窗口
                    eventInfo.append("windowDeactivated - 窗体失去激活\n");
                    infoArea.append("windowDeactivated - 窗体失去激活\n");
                }
            });

            // 在新窗口顶部添加操作提示
            JLabel hint = hintLabel("尝试最小化、切换窗口来观察窗体事件");
            hint.setBorder(new EmptyBorder(6, 6, 6, 6));
            ef.add(hint, BorderLayout.NORTH);             // 提示放在新窗口顶部
            ef.add(scrollWrap(eventInfo), BorderLayout.CENTER); // 事件日志放在新窗口中心
            ef.setVisible(true);                          // 显示新窗口
        });

        // 将按钮放在顶部
        JPanel topRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topRow.setBackground(BG);
        topRow.add(openBtn);

        // 组装布局：按钮在北，事件日志居中
        root.add(topRow, BorderLayout.NORTH);
        root.add(scrollWrap(infoArea), BorderLayout.CENTER); // 主窗口的事件日志带滚动

        return root;
    }
}
