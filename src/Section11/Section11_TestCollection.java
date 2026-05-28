package Section11;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.MatteBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class Section11_TestCollection {

    private static final Color BG = new Color(245, 247, 250);
    private static final Color CARD_BG = Color.WHITE;
    private static final Color ACCENT = new Color(63, 81, 181);
    private static final Color ACCENT_LIGHT = new Color(237, 242, 255);
    private static final Color SECTION_BG = new Color(63, 81, 181);
    private static final Color SECTION_FG = Color.WHITE;
    private static final Color LABEL_FG = new Color(55, 55, 55);
    private static final Color HINT_FG = new Color(140, 140, 140);
    private static final Font TITLE_FONT = new Font("微软雅黑", Font.BOLD, 15);
    private static final Font SECTION_FONT = new Font("微软雅黑", Font.BOLD, 13);
    private static final Font BODY_FONT = new Font("微软雅黑", Font.PLAIN, 13);
    private static final Font HINT_FONT = new Font("微软雅黑", Font.PLAIN, 12);
    private static final int PAD = 12;
    private static final int GAP = 10;

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> {
            JFrame mainFrame = new JFrame("Section11 Swing 组件测试集合");
            mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            mainFrame.setSize(960, 680);
            mainFrame.setMinimumSize(new Dimension(800, 560));
            mainFrame.setLocationRelativeTo(null);

            JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.LEFT);
            tabbedPane.setFont(BODY_FONT);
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

    private static JPanel rootPanel() {
        JPanel p = new JPanel(new BorderLayout(GAP, GAP));
        p.setBackground(BG);
        p.setBorder(new EmptyBorder(PAD, PAD, PAD, PAD));
        return p;
    }

    private static JPanel cardPanel(String title) {
        JPanel p = new JPanel(new BorderLayout(GAP, GAP));
        p.setBackground(CARD_BG);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 1, new Color(220, 220, 225)),
                new EmptyBorder(PAD, PAD, PAD, PAD)));
        JLabel lbl = new JLabel(title);
        lbl.setFont(SECTION_FONT);
        lbl.setForeground(ACCENT);
        lbl.setBorder(new MatteBorder(0, 0, 2, 0, ACCENT));
        p.add(lbl, BorderLayout.NORTH);
        return p;
    }

    private static JLabel sectionTitle(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(SECTION_FONT);
        lbl.setForeground(ACCENT);
        lbl.setBorder(new MatteBorder(0, 0, 2, 0, ACCENT));
        return lbl;
    }

    private static JLabel bodyLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(BODY_FONT);
        lbl.setForeground(LABEL_FG);
        return lbl;
    }

    private static JLabel hintLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(HINT_FONT);
        lbl.setForeground(HINT_FG);
        return lbl;
    }

    private static JButton styledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(BODY_FONT);
        btn.setFocusPainted(false);
        return btn;
    }

    private static void styleTextArea(JTextArea ta) {
        ta.setFont(new Font("Monospaced", Font.PLAIN, 12));
        ta.setBackground(new Color(250, 250, 252));
        ta.setMargin(new Insets(6, 6, 6, 6));
    }

    private static JPanel wrapWithCard(JComponent content, String title) {
        JPanel card = cardPanel(title);
        card.add(content, BorderLayout.CENTER);
        return card;
    }

    private static JScrollPane scrollWrap(JComponent c) {
        JScrollPane sp = new JScrollPane(c);
        sp.setBorder(BorderFactory.createEmptyBorder());
        return sp;
    }

    // ======================== 11.1 Swing 概述 ========================

    private static JPanel createTab11_1() {
        JPanel root = rootPanel();

        JPanel topCard = cardPanel("Swing 组件层次结构");
        JPanel hierarchyPanel = new JPanel(new GridLayout(4, 1, 4, 4));
        hierarchyPanel.setBackground(CARD_BG);
        hierarchyPanel.add(bodyLabel("JFrame  →  Frame → Window → Container → Component → Object"));
        hierarchyPanel.add(bodyLabel("JPanel  →  JComponent → Container → Component → Object"));
        hierarchyPanel.add(bodyLabel("JButton →  AbstractButton → JComponent → Container → Component → Object"));
        hierarchyPanel.add(bodyLabel("JLabel  →  JComponent → Container → Component → Object"));
        topCard.add(hierarchyPanel, BorderLayout.CENTER);

        JPanel lafCard = cardPanel("可用外观 (Look and Feel)");
        JPanel lafPanel = new JPanel();
        lafPanel.setLayout(new BoxLayout(lafPanel, BoxLayout.Y_AXIS));
        lafPanel.setBackground(CARD_BG);
        UIManager.LookAndFeelInfo[] lookAndFeels = UIManager.getInstalledLookAndFeels();
        for (UIManager.LookAndFeelInfo laf : lookAndFeels) {
            lafPanel.add(bodyLabel("● " + laf.getName()));
        }
        lafPanel.add(Box.createVerticalStrut(6));
        JLabel curLaf = bodyLabel("当前外观：" + UIManager.getLookAndFeel().getName());
        curLaf.setFont(new Font("微软雅黑", Font.BOLD, 13));
        curLaf.setForeground(ACCENT);
        lafPanel.add(curLaf);
        lafCard.add(lafPanel, BorderLayout.CENTER);

        JPanel classCard = cardPanel("Swing 组件分类");
        classCard.setLayout(new BorderLayout(GAP, GAP));
        JPanel grid = new JPanel(new GridLayout(2, 2, GAP, GAP));
        grid.setBackground(CARD_BG);

        String[][] categories = {
                {"顶层容器", "JFrame · JDialog · JWindow · JApplet"},
                {"中间容器", "JPanel · JScrollPane · JSplitPane · JTabbedPane · JToolBar"},
                {"基本组件", "JLabel · JButton · JTextField · JTextArea · JRadioButton · JCheckBox"},
                {"选择组件", "JComboBox · JList · JTable · JTree · JFileChooser"}
        };
        Color[] accents = {new Color(231, 76, 60), new Color(46, 204, 113), new Color(52, 152, 219), new Color(155, 89, 182)};
        for (int i = 0; i < categories.length; i++) {
            JPanel cat = new JPanel(new BorderLayout(6, 4));
            cat.setBackground(CARD_BG);
            JLabel catTitle = new JLabel(categories[i][0]);
            catTitle.setFont(SECTION_FONT);
            catTitle.setForeground(accents[i]);
            catTitle.setBorder(new MatteBorder(0, 3, 0, 0, accents[i]));
            catTitle.setBorder(BorderFactory.createCompoundBorder(
                    new MatteBorder(0, 3, 0, 0, accents[i]),
                    new EmptyBorder(0, 8, 0, 0)));
            JLabel catBody = new JLabel("<html>" + categories[i][1].replace(" · ", "<br>") + "</html>");
            catBody.setFont(HINT_FONT);
            catBody.setForeground(LABEL_FG);
            cat.add(catTitle, BorderLayout.NORTH);
            cat.add(catBody, BorderLayout.CENTER);
            grid.add(cat);
        }
        classCard.add(grid, BorderLayout.CENTER);

        JPanel center = new JPanel(new BorderLayout(GAP, GAP));
        center.setBackground(BG);
        center.add(topCard, BorderLayout.NORTH);
        center.add(lafCard, BorderLayout.CENTER);

        root.add(center, BorderLayout.NORTH);
        root.add(classCard, BorderLayout.CENTER);

        return root;
    }

    // ======================== 11.2 常用窗体 ========================

    private static JPanel createTab11_2() {
        JPanel root = rootPanel();

        JPanel btnCard = cardPanel("窗体操作");
        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, GAP, 6));
        btnRow.setBackground(CARD_BG);

        JButton btnBasic = styledButton("基本 JFrame");
        JButton btnCenter = styledButton("居中 JFrame");
        JButton btnContent = styledButton("Content Pane");
        JButton btnModal = styledButton("模态对话框");
        JButton btnNonModal = styledButton("非模态对话框");

        btnBasic.addActionListener(e -> {
            JFrame f = new JFrame("基本 JFrame 窗口");
            f.setSize(400, 300);
            f.setLocation(100, 100);
            f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            JLabel l = new JLabel("这是一个基本的 JFrame 窗口", SwingConstants.CENTER);
            l.setFont(BODY_FONT);
            f.add(l);
            f.setVisible(true);
        });

        btnCenter.addActionListener(e -> {
            JFrame f = new JFrame("居中 JFrame");
            f.setSize(400, 300);
            f.setLocationRelativeTo(null);
            f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            JLabel l = new JLabel("窗口已居中显示", SwingConstants.CENTER);
            l.setFont(BODY_FONT);
            f.add(l);
            f.setVisible(true);
        });

        btnContent.addActionListener(e -> {
            JFrame f = new JFrame("Content Pane 操作");
            f.setSize(400, 300);
            f.setLocationRelativeTo(null);
            f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            f.getContentPane().setBackground(Color.LIGHT_GRAY);
            JPanel inner = new JPanel();
            inner.setBackground(Color.WHITE);
            inner.add(bodyLabel("JPanel 中的标签"));
            inner.add(styledButton("按钮"));
            f.add(inner, BorderLayout.CENTER);
            f.add(bodyLabel("Content Pane 南边标签"), BorderLayout.SOUTH);
            f.setVisible(true);
        });

        btnModal.addActionListener(e -> {
            JDialog d = new JDialog((JFrame) SwingUtilities.getWindowAncestor(root), "模态对话框", true);
            d.setSize(300, 200);
            d.setLocationRelativeTo(root);
            d.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            d.add(bodyLabel("这是一个模态对话框"), BorderLayout.CENTER);
            JButton close = styledButton("关闭");
            close.addActionListener(ev -> d.dispose());
            d.add(close, BorderLayout.SOUTH);
            d.setVisible(true);
        });

        btnNonModal.addActionListener(e -> {
            JDialog d = new JDialog((JFrame) SwingUtilities.getWindowAncestor(root), "非模态对话框", false);
            d.setSize(300, 200);
            d.setLocationRelativeTo(root);
            d.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            d.add(bodyLabel("这是一个非模态对话框"), BorderLayout.CENTER);
            JButton close = styledButton("关闭");
            close.addActionListener(ev -> d.dispose());
            d.add(close, BorderLayout.SOUTH);
            d.setVisible(true);
        });

        btnRow.add(btnBasic);
        btnRow.add(btnCenter);
        btnRow.add(btnContent);
        btnRow.add(btnModal);
        btnRow.add(btnNonModal);
        btnCard.add(btnRow, BorderLayout.CENTER);

        JPanel constCard = cardPanel("关闭操作常量");
        JPanel constGrid = new JPanel(new GridLayout(2, 2, GAP, GAP));
        constGrid.setBackground(CARD_BG);

        String[][] constants = {
                {"EXIT_ON_CLOSE = " + JFrame.EXIT_ON_CLOSE, "关闭窗口时退出程序"},
                {"HIDE_ON_CLOSE = " + JFrame.HIDE_ON_CLOSE, "关闭窗口时隐藏窗口（默认）"},
                {"DISPOSE_ON_CLOSE = " + JFrame.DISPOSE_ON_CLOSE, "关闭窗口时释放资源"},
                {"DO_NOTHING_ON_CLOSE = " + JFrame.DO_NOTHING_ON_CLOSE, "关闭窗口时不执行任何操作"}
        };
        Color[] constColors = {new Color(231, 76, 60), new Color(243, 156, 18), new Color(46, 204, 113), new Color(149, 165, 166)};
        for (int i = 0; i < constants.length; i++) {
            JPanel item = new JPanel(new BorderLayout(4, 2));
            item.setBackground(CARD_BG);
            item.setBorder(BorderFactory.createCompoundBorder(
                    new MatteBorder(0, 3, 0, 0, constColors[i]),
                    new EmptyBorder(4, 8, 4, 4)));
            JLabel name = new JLabel(constants[i][0]);
            name.setFont(new Font("Monospaced", Font.BOLD, 12));
            name.setForeground(constColors[i]);
            item.add(name, BorderLayout.NORTH);
            item.add(hintLabel(constants[i][1]), BorderLayout.CENTER);
            constGrid.add(item);
        }
        constCard.add(constGrid, BorderLayout.CENTER);

        JPanel modalityCard = cardPanel("对话框模态类型");
        JPanel modalityPanel = new JPanel(new GridLayout(2, 2, GAP, GAP));
        modalityPanel.setBackground(CARD_BG);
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
            JLabel name = new JLabel(m[0]);
            name.setFont(new Font("Monospaced", Font.BOLD, 12));
            name.setForeground(ACCENT);
            item.add(name, BorderLayout.NORTH);
            item.add(hintLabel(m[1]), BorderLayout.CENTER);
            modalityPanel.add(item);
        }
        modalityCard.add(modalityPanel, BorderLayout.CENTER);

        root.add(btnCard, BorderLayout.NORTH);
        JPanel center = new JPanel(new GridLayout(1, 2, GAP, GAP));
        center.setBackground(BG);
        center.add(constCard);
        center.add(modalityCard);
        root.add(center, BorderLayout.CENTER);

        return root;
    }

    // ======================== 11.3 布局管理器 ========================

    private static JPanel createTab11_3() {
        JPanel root = rootPanel();

        JPanel switchCard = cardPanel("布局切换演示");
        JPanel switchContent = new JPanel(new BorderLayout(GAP, GAP));
        switchContent.setBackground(CARD_BG);

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.CENTER, GAP, 4));
        btnRow.setBackground(CARD_BG);
        JButton btnFlow = styledButton("FlowLayout");
        JButton btnBorder = styledButton("BorderLayout");
        JButton btnGrid = styledButton("GridLayout");

        JPanel demoPanel = new JPanel();
        demoPanel.setBackground(CARD_BG);
        demoPanel.setBorder(new LineBorder(new Color(220, 220, 225)));
        JButton[] buttons = new JButton[6];
        for (int i = 0; i < buttons.length; i++) {
            buttons[i] = styledButton("按钮" + (i + 1));
            demoPanel.add(buttons[i]);
        }

        JLabel layoutHint = hintLabel("点击上方按钮切换布局方式");

        btnFlow.addActionListener(e -> {
            demoPanel.setLayout(new FlowLayout(FlowLayout.CENTER, GAP, GAP));
            demoPanel.removeAll();
            for (JButton b : buttons) demoPanel.add(b);
            demoPanel.revalidate();
            demoPanel.repaint();
            layoutHint.setText("当前：FlowLayout — 从左到右流式排列，组件保持首选大小");
        });

        btnBorder.addActionListener(e -> {
            demoPanel.setLayout(new BorderLayout(GAP, GAP));
            demoPanel.removeAll();
            demoPanel.add(buttons[0], BorderLayout.NORTH);
            demoPanel.add(buttons[1], BorderLayout.SOUTH);
            demoPanel.add(buttons[2], BorderLayout.EAST);
            demoPanel.add(buttons[3], BorderLayout.WEST);
            demoPanel.add(buttons[4], BorderLayout.CENTER);
            demoPanel.revalidate();
            demoPanel.repaint();
            layoutHint.setText("当前：BorderLayout — 东南西北中5区域，组件根据区域拉伸");
        });

        btnGrid.addActionListener(e -> {
            demoPanel.setLayout(new GridLayout(2, 3, GAP, GAP));
            demoPanel.removeAll();
            for (JButton b : buttons) demoPanel.add(b);
            demoPanel.revalidate();
            demoPanel.repaint();
            layoutHint.setText("当前：GridLayout — 2×3规则网格，所有单元格等大");
        });

        btnRow.add(btnFlow);
        btnRow.add(btnBorder);
        btnRow.add(btnGrid);
        switchContent.add(btnRow, BorderLayout.NORTH);
        switchContent.add(demoPanel, BorderLayout.CENTER);
        switchContent.add(layoutHint, BorderLayout.SOUTH);
        switchCard.add(switchContent, BorderLayout.CENTER);

        JPanel compareCard = cardPanel("三种布局对比");
        JPanel compareGrid = new JPanel(new GridLayout(1, 3, GAP, GAP));
        compareGrid.setBackground(CARD_BG);

        String[][] layouts = {
                {"FlowLayout", "默认容器: JPanel", "从左到右流式排列", "组件保持首选大小", "适用: 按钮组、简单表单"},
                {"BorderLayout", "默认容器: JFrame", "东南西北中5区域", "组件根据区域拉伸", "适用: 整体框架布局"},
                {"GridLayout", "默认容器: 无", "规则网格排列", "所有单元格等大", "适用: 计算器键盘、表格"}
        };
        Color[] layoutColors = {new Color(46, 204, 113), new Color(52, 152, 219), new Color(155, 89, 182)};
        for (int i = 0; i < layouts.length; i++) {
            JPanel item = new JPanel();
            item.setLayout(new BoxLayout(item, BoxLayout.Y_AXIS));
            item.setBackground(CARD_BG);
            item.setBorder(BorderFactory.createCompoundBorder(
                    new MatteBorder(0, 3, 0, 0, layoutColors[i]),
                    new EmptyBorder(6, 10, 6, 6)));
            JLabel name = new JLabel(layouts[i][0]);
            name.setFont(SECTION_FONT);
            name.setForeground(layoutColors[i]);
            item.add(name);
            item.add(Box.createVerticalStrut(4));
            for (int j = 1; j < layouts[i].length; j++) {
                item.add(hintLabel(layouts[i][j]));
            }
            compareGrid.add(item);
        }
        compareCard.add(compareGrid, BorderLayout.CENTER);

        root.add(switchCard, BorderLayout.CENTER);
        root.add(compareCard, BorderLayout.SOUTH);

        return root;
    }

    // ======================== 11.4 常用面板 ========================

    private static JPanel createTab11_4() {
        JPanel root = rootPanel();

        JPanel colorCard = cardPanel("JPanel 多面板");
        JPanel colorGrid = new JPanel(new GridLayout(1, 3, GAP, GAP));
        colorGrid.setBackground(CARD_BG);

        Color[] panelColors = {new Color(231, 76, 60), new Color(46, 204, 113), new Color(52, 152, 219)};
        String[] panelNames = {"红色面板", "绿色面板", "蓝色面板"};
        for (int i = 0; i < 3; i++) {
            JPanel p = new JPanel();
            p.setBackground(panelColors[i]);
            JLabel l = new JLabel(panelNames[i]);
            l.setFont(BODY_FONT);
            l.setForeground(Color.WHITE);
            p.add(l);
            p.setPreferredSize(new Dimension(0, 50));
            colorGrid.add(p);
        }
        colorCard.add(colorGrid, BorderLayout.CENTER);

        JPanel nestedCard = cardPanel("嵌套面板 (BorderLayout + FlowLayout)");
        JPanel nested = new JPanel(new BorderLayout(GAP, GAP));
        nested.setBackground(CARD_BG);

        JPanel north = new JPanel(new FlowLayout(FlowLayout.CENTER));
        north.setBackground(new Color(236, 240, 241));
        north.add(bodyLabel("北部面板"));
        nested.add(north, BorderLayout.NORTH);

        JPanel center = new JPanel(new FlowLayout(FlowLayout.CENTER, GAP, GAP));
        center.setBackground(new Color(255, 248, 225));
        center.add(styledButton("按钮1"));
        center.add(styledButton("按钮2"));
        center.add(styledButton("按钮3"));
        nested.add(center, BorderLayout.CENTER);

        JPanel south = new JPanel(new FlowLayout(FlowLayout.CENTER));
        south.setBackground(new Color(236, 240, 241));
        south.add(bodyLabel("南部面板"));
        nested.add(south, BorderLayout.SOUTH);

        nestedCard.add(nested, BorderLayout.CENTER);

        JPanel scrollCard = cardPanel("JScrollPane 滚动面板");
        JPanel scrollContent = new JPanel(new BorderLayout(GAP, GAP));
        scrollContent.setBackground(CARD_BG);

        JTextArea ta = new JTextArea(5, 30);
        styleTextArea(ta);
        ta.setLineWrap(true);
        for (int i = 1; i <= 30; i++) {
            ta.append("第 " + i + " 行：演示 JScrollPane 的滚动功能。\n");
        }
        scrollContent.add(scrollWrap(ta), BorderLayout.CENTER);

        JPanel policyPanel = new JPanel(new GridLayout(3, 2, GAP, 4));
        policyPanel.setBackground(CARD_BG);
        String[] policies = {
                "HORIZONTAL_SCROLLBAR_ALWAYS", "始终显示水平滚动条",
                "HORIZONTAL_SCROLLBAR_AS_NEEDED", "需要时显示水平滚动条（默认）",
                "VERTICAL_SCROLLBAR_NEVER", "从不显示垂直滚动条"
        };
        for (int i = 0; i < policies.length; i += 2) {
            JLabel name = new JLabel(policies[i]);
            name.setFont(new Font("Monospaced", Font.PLAIN, 11));
            name.setForeground(ACCENT);
            policyPanel.add(name);
            policyPanel.add(hintLabel(policies[i + 1]));
        }
        scrollContent.add(policyPanel, BorderLayout.SOUTH);
        scrollCard.add(scrollContent, BorderLayout.CENTER);

        root.add(colorCard, BorderLayout.NORTH);
        JPanel mid = new JPanel(new GridLayout(1, 2, GAP, GAP));
        mid.setBackground(BG);
        mid.add(nestedCard);
        mid.add(scrollCard);
        root.add(mid, BorderLayout.CENTER);

        return root;
    }

    // ======================== 11.5 标签与图标 ========================

    private static JPanel createTab11_5() {
        JPanel root = rootPanel();

        JPanel textCard = cardPanel("JLabel 文本标签");
        JPanel textGrid = new JPanel(new GridLayout(3, 1, 8, 8));
        textGrid.setBackground(CARD_BG);
        JLabel l1 = bodyLabel("这是一个普通文本标签");
        JLabel l2 = new JLabel("这是带字体的标签");
        l2.setFont(new Font("微软雅黑", Font.BOLD, 18));
        l2.setForeground(ACCENT);
        JLabel l3 = new JLabel("这是带颜色的标签");
        l3.setForeground(new Color(231, 76, 60));
        l3.setFont(new Font("微软雅黑", Font.PLAIN, 16));
        textGrid.add(l1);
        textGrid.add(l2);
        textGrid.add(l3);
        textCard.add(textGrid, BorderLayout.CENTER);

        JPanel alignCard = cardPanel("JLabel 对齐方式");
        JPanel alignGrid = new JPanel(new GridLayout(5, 1, 4, 4));
        alignGrid.setBackground(CARD_BG);
        int[] aligns = {SwingConstants.LEFT, SwingConstants.CENTER, SwingConstants.RIGHT, SwingConstants.LEADING, SwingConstants.TRAILING};
        String[] alignNames = {"LEFT 左对齐", "CENTER 居中", "RIGHT 右对齐", "LEADING 起始边", "TRAILING 结束边"};
        for (int i = 0; i < aligns.length; i++) {
            JLabel al = new JLabel(alignNames[i], aligns[i]);
            al.setFont(BODY_FONT);
            al.setBorder(BorderFactory.createCompoundBorder(
                    new MatteBorder(1, 0, 0, 0, new Color(220, 220, 225)),
                    new EmptyBorder(4, 6, 4, 6)));
            alignGrid.add(al);
        }
        alignCard.add(alignGrid, BorderLayout.CENTER);

        JPanel iconCard = cardPanel("JLabel 图标标签");
        JPanel iconRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 24, 16));
        iconRow.setBackground(CARD_BG);
        Color[] iconColors = {new Color(231, 76, 60), new Color(46, 204, 113), new Color(52, 152, 219)};
        int[] iconSizes = {32, 48, 64};
        for (int i = 0; i < 3; i++) {
            JLabel il = new JLabel(createColorIcon(iconColors[i], iconSizes[i], iconSizes[i]));
            il.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(new Color(220, 220, 225)),
                    new EmptyBorder(8, 8, 8, 8)));
            iconRow.add(il);
        }
        iconCard.add(iconRow, BorderLayout.CENTER);

        JPanel textIconCard = cardPanel("JLabel 文本与图标组合");
        JPanel tiGrid = new JPanel(new GridLayout(3, 1, 8, 8));
        tiGrid.setBackground(CARD_BG);
        Icon icon = createColorIcon(new Color(243, 156, 18), 20, 20);
        JLabel ti1 = new JLabel("图标在左（默认）", icon, SwingConstants.LEFT);
        ti1.setFont(BODY_FONT);
        JLabel ti2 = new JLabel("图标在右", icon, SwingConstants.LEFT);
        ti2.setFont(BODY_FONT);
        ti2.setHorizontalTextPosition(SwingConstants.LEFT);
        JLabel ti3 = new JLabel("图标在下", icon, SwingConstants.CENTER);
        ti3.setFont(BODY_FONT);
        ti3.setVerticalTextPosition(SwingConstants.BOTTOM);
        tiGrid.add(ti1);
        tiGrid.add(ti2);
        tiGrid.add(ti3);
        textIconCard.add(tiGrid, BorderLayout.CENTER);

        JPanel left = new JPanel(new BorderLayout(GAP, GAP));
        left.setBackground(BG);
        left.add(textCard, BorderLayout.NORTH);
        left.add(alignCard, BorderLayout.CENTER);

        JPanel right = new JPanel(new BorderLayout(GAP, GAP));
        right.setBackground(BG);
        right.add(iconCard, BorderLayout.NORTH);
        right.add(textIconCard, BorderLayout.CENTER);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, left, right);
        split.setDividerLocation(440);
        split.setBackground(BG);
        split.setBorder(null);

        root.add(split, BorderLayout.CENTER);
        return root;
    }

    private static Icon createColorIcon(Color color, int width, int height) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(color);
                g2.fillOval(x, y, width, height);
                g2.dispose();
            }

            @Override
            public int getIconWidth() { return width; }

            @Override
            public int getIconHeight() { return height; }
        };
    }

    // ======================== 11.6 文本组件 ========================

    private static JPanel createTab11_6() {
        JPanel root = rootPanel();

        JPanel tfCard = cardPanel("JTextField 文本框");
        JPanel tfGrid = new JPanel(new GridBagLayout());
        tfGrid.setBackground(CARD_BG);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(4, 6, 4, 6);

        JTextField f1 = new JTextField();
        JTextField f2 = new JTextField("默认文本");
        JTextField f3 = new JTextField(20);
        JTextField f4 = new JTextField("不可编辑的文本框");
        f4.setEditable(false);
        f4.setBackground(new Color(245, 245, 245));

        String[] tfLabels = {"空文本框：", "带默认文本：", "指定列数：", "不可编辑："};
        JTextField[] tfFields = {f1, f2, f3, f4};
        for (int i = 0; i < 4; i++) {
            gbc.gridx = 0;
            gbc.gridy = i;
            gbc.weightx = 0;
            tfGrid.add(bodyLabel(tfLabels[i]), gbc);
            gbc.gridx = 1;
            gbc.weightx = 1;
            tfGrid.add(tfFields[i], gbc);
        }
        tfCard.add(tfGrid, BorderLayout.CENTER);

        JPanel pwCard = cardPanel("JPasswordField 密码框");
        JPanel pwGrid = new JPanel(new GridBagLayout());
        pwGrid.setBackground(CARD_BG);

        JPasswordField pw1 = new JPasswordField();
        JPasswordField pw2 = new JPasswordField();
        pw2.setEchoChar('*');
        JPasswordField pw3 = new JPasswordField();
        pw3.setEchoChar('\0');

        String[] pwLabels = {"默认回显（圆点）：", "自定义回显（*）：", "无回显字符："};
        JPasswordField[] pwFields = {pw1, pw2, pw3};
        for (int i = 0; i < 3; i++) {
            gbc.gridx = 0;
            gbc.gridy = i;
            gbc.weightx = 0;
            pwGrid.add(bodyLabel(pwLabels[i]), gbc);
            gbc.gridx = 1;
            gbc.weightx = 1;
            pwGrid.add(pwFields[i], gbc);
        }
        pwCard.add(pwGrid, BorderLayout.CENTER);

        JPanel topRow = new JPanel(new GridLayout(1, 2, GAP, GAP));
        topRow.setBackground(BG);
        topRow.add(tfCard);
        topRow.add(pwCard);

        JPanel taCard = cardPanel("JTextArea 文本域");
        JPanel taGrid = new JPanel(new GridLayout(1, 2, GAP, GAP));
        taGrid.setBackground(CARD_BG);

        JTextArea ta1 = new JTextArea("不自动换行的文本域：这是一段较长的文本内容，用于演示 JTextArea 的换行设置。", 3, 20);
        styleTextArea(ta1);
        JScrollPane sp1 = scrollWrap(ta1);
        sp1.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 225)),
                "不自动换行", TitledBorder.LEFT, TitledBorder.TOP, HINT_FONT, HINT_FG));

        JTextArea ta2 = new JTextArea("自动换行的文本域：这是一段较长的文本内容，用于演示 JTextArea 的换行设置。开启 setLineWrap 后会在边界处换行。", 3, 20);
        styleTextArea(ta2);
        ta2.setLineWrap(true);
        ta2.setWrapStyleWord(true);
        JScrollPane sp2 = scrollWrap(ta2);
        sp2.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 225)),
                "自动换行（单词边界）", TitledBorder.LEFT, TitledBorder.TOP, HINT_FONT, HINT_FG));

        taGrid.add(sp1);
        taGrid.add(sp2);
        taCard.add(taGrid, BorderLayout.CENTER);

        JPanel formCard = cardPanel("综合示例 — 简单表单");
        JPanel formContent = new JPanel(new BorderLayout(GAP, GAP));
        formContent.setBackground(CARD_BG);

        JPanel inputRow = new JPanel(new GridBagLayout());
        inputRow.setBackground(CARD_BG);
        JTextField nameField = new JTextField(16);
        JPasswordField formPw = new JPasswordField(16);
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0; inputRow.add(bodyLabel("用户名："), gbc);
        gbc.gridx = 1; gbc.weightx = 1; inputRow.add(nameField, gbc);
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0; inputRow.add(bodyLabel("密  码："), gbc);
        gbc.gridx = 1; gbc.weightx = 1; inputRow.add(formPw, gbc);

        JTextArea bioArea = new JTextArea(2, 20);
        styleTextArea(bioArea);
        bioArea.setLineWrap(true);
        bioArea.setWrapStyleWord(true);

        JButton submitBtn = styledButton("提 交");
        submitBtn.addActionListener(e -> {
            String name = nameField.getText();
            char[] pw = formPw.getPassword();
            String bio = bioArea.getText();
            JOptionPane.showMessageDialog(root,
                    "用户名：" + name + "\n密码长度：" + pw.length + "\n个人简介：" + bio);
            java.util.Arrays.fill(pw, '\0');
        });

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnRow.setBackground(CARD_BG);
        btnRow.add(submitBtn);

        formContent.add(inputRow, BorderLayout.NORTH);
        formContent.add(scrollWrap(bioArea), BorderLayout.CENTER);
        formContent.add(btnRow, BorderLayout.SOUTH);
        formCard.add(formContent, BorderLayout.CENTER);

        root.add(topRow, BorderLayout.NORTH);
        root.add(taCard, BorderLayout.CENTER);
        root.add(formCard, BorderLayout.SOUTH);

        return root;
    }

    // ======================== 11.7 按钮组件 ========================

    private static JPanel createTab11_7() {
        JPanel root = rootPanel();

        JPanel btnCard = cardPanel("JButton 按钮");
        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, GAP, 6));
        btnRow.setBackground(CARD_BG);
        JButton b1 = styledButton("普通按钮");
        JButton b2 = styledButton("带图标按钮");
        b2.setIcon(UIManager.getIcon("Tree.leafIcon"));
        JButton b3 = styledButton("禁用按钮");
        b3.setEnabled(false);
        JButton b4 = styledButton("快捷键(A)");
        b4.setMnemonic('A');
        b4.setToolTipText("按 Alt+A 可触发此按钮");

        b1.addActionListener(e -> JOptionPane.showMessageDialog(root, "你点击了: " + b1.getText()));
        b4.addActionListener(e -> JOptionPane.showMessageDialog(root, "快捷键按钮被触发！"));

        btnRow.add(b1);
        btnRow.add(b2);
        btnRow.add(b3);
        btnRow.add(b4);
        btnCard.add(btnRow, BorderLayout.CENTER);

        JPanel radioCard = cardPanel("JRadioButton 单选按钮");
        JPanel radioContent = new JPanel(new BorderLayout(GAP, GAP));
        radioContent.setBackground(CARD_BG);

        JRadioButton maleBtn = new JRadioButton("男", true);
        JRadioButton femaleBtn = new JRadioButton("女");
        JRadioButton otherBtn = new JRadioButton("其他");
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleBtn);
        genderGroup.add(femaleBtn);
        genderGroup.add(otherBtn);

        JPanel radioRow = new JPanel(new FlowLayout(FlowLayout.LEFT, GAP, 4));
        radioRow.setBackground(CARD_BG);
        radioRow.add(bodyLabel("请选择性别:"));
        radioRow.add(maleBtn);
        radioRow.add(femaleBtn);
        radioRow.add(otherBtn);

        JButton confirmGender = styledButton("确认选择");
        confirmGender.addActionListener(e -> {
            String s = "未选择";
            if (maleBtn.isSelected()) s = maleBtn.getText();
            if (femaleBtn.isSelected()) s = femaleBtn.getText();
            if (otherBtn.isSelected()) s = otherBtn.getText();
            JOptionPane.showMessageDialog(root, "你选择的性别是: " + s);
        });
        JButton resetGender = styledButton("重置");
        resetGender.addActionListener(e -> genderGroup.clearSelection());

        JPanel radioBtnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, GAP, 4));
        radioBtnRow.setBackground(CARD_BG);
        radioBtnRow.add(confirmGender);
        radioBtnRow.add(resetGender);

        radioContent.add(radioRow, BorderLayout.NORTH);
        radioContent.add(radioBtnRow, BorderLayout.CENTER);
        radioCard.add(radioContent, BorderLayout.CENTER);

        JPanel checkCard = cardPanel("JCheckBox 复选框");
        JPanel checkContent = new JPanel(new BorderLayout(GAP, GAP));
        checkContent.setBackground(CARD_BG);

        JCheckBox readingBox = new JCheckBox("阅读", true);
        JCheckBox musicBox = new JCheckBox("音乐");
        JCheckBox sportsBox = new JCheckBox("运动", true);
        JCheckBox travelBox = new JCheckBox("旅行");
        JCheckBox codingBox = new JCheckBox("编程");

        JPanel checkRow = new JPanel(new FlowLayout(FlowLayout.LEFT, GAP, 4));
        checkRow.setBackground(CARD_BG);
        checkRow.add(bodyLabel("请选择爱好:"));
        checkRow.add(readingBox);
        checkRow.add(musicBox);
        checkRow.add(sportsBox);
        checkRow.add(travelBox);
        checkRow.add(codingBox);

        JButton confirmHobby = styledButton("确认爱好");
        confirmHobby.addActionListener(e -> {
            StringBuilder h = new StringBuilder("你的爱好: ");
            if (readingBox.isSelected()) h.append("阅读 ");
            if (musicBox.isSelected()) h.append("音乐 ");
            if (sportsBox.isSelected()) h.append("运动 ");
            if (travelBox.isSelected()) h.append("旅行 ");
            if (codingBox.isSelected()) h.append("编程 ");
            if (h.length() == "你的爱好: ".length()) h.append("无");
            JOptionPane.showMessageDialog(root, h.toString());
        });
        JPanel checkBtnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, GAP, 4));
        checkBtnRow.setBackground(CARD_BG);
        checkBtnRow.add(confirmHobby);

        checkContent.add(checkRow, BorderLayout.NORTH);
        checkContent.add(checkBtnRow, BorderLayout.CENTER);
        checkCard.add(checkContent, BorderLayout.CENTER);

        JPanel formCard = cardPanel("综合表单");
        JPanel formContent = new JPanel(new GridBagLayout());
        formContent.setBackground(CARD_BG);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(4, 6, 4, 6);

        JTextField nameField = new JTextField(10);
        JRadioButton fmBtn = new JRadioButton("男", true);
        JRadioButton ffBtn = new JRadioButton("女");
        ButtonGroup fg = new ButtonGroup();
        fg.add(fmBtn);
        fg.add(ffBtn);
        JCheckBox fRead = new JCheckBox("阅读");
        JCheckBox fCode = new JCheckBox("编程");
        JCheckBox fSport = new JCheckBox("运动");

        gbc.gridx = 0; gbc.gridy = 0; formContent.add(bodyLabel("姓名:"), gbc);
        gbc.gridx = 1; formContent.add(nameField, gbc);
        gbc.gridx = 0; gbc.gridy = 1; formContent.add(bodyLabel("性别:"), gbc);
        gbc.gridx = 1;
        JPanel genderRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        genderRow.setBackground(CARD_BG);
        genderRow.add(fmBtn);
        genderRow.add(ffBtn);
        formContent.add(genderRow, gbc);
        gbc.gridx = 0; gbc.gridy = 2; formContent.add(bodyLabel("爱好:"), gbc);
        gbc.gridx = 1;
        JPanel hobbyRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        hobbyRow.setBackground(CARD_BG);
        hobbyRow.add(fRead);
        hobbyRow.add(fCode);
        hobbyRow.add(fSport);
        formContent.add(hobbyRow, gbc);

        JButton submitBtn = styledButton("提交");
        submitBtn.addActionListener(e -> {
            String name = nameField.getText();
            String gender = fmBtn.isSelected() ? "男" : "女";
            StringBuilder hobbies = new StringBuilder();
            if (fRead.isSelected()) hobbies.append("阅读 ");
            if (fCode.isSelected()) hobbies.append("编程 ");
            if (fSport.isSelected()) hobbies.append("运动 ");
            JOptionPane.showMessageDialog(root,
                    "姓名: " + name + "\n性别: " + gender + "\n爱好: " + (hobbies.length() > 0 ? hobbies : "无"));
        });
        JButton resetBtn = styledButton("重置");
        resetBtn.addActionListener(e -> {
            nameField.setText("");
            fg.clearSelection();
            fRead.setSelected(false);
            fCode.setSelected(false);
            fSport.setSelected(false);
        });

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        JPanel formBtnRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, GAP, 4));
        formBtnRow.setBackground(CARD_BG);
        formBtnRow.add(submitBtn);
        formBtnRow.add(resetBtn);
        formContent.add(formBtnRow, gbc);
        formCard.add(formContent, BorderLayout.CENTER);

        root.add(btnCard, BorderLayout.NORTH);
        JPanel mid = new JPanel(new GridLayout(1, 2, GAP, GAP));
        mid.setBackground(BG);
        mid.add(radioCard);
        mid.add(checkCard);
        root.add(mid, BorderLayout.CENTER);
        root.add(formCard, BorderLayout.SOUTH);

        return root;
    }

    // ======================== 11.8 列表组件 ========================

    private static JPanel createTab11_8() {
        JPanel root = rootPanel();

        JPanel comboCard = cardPanel("JComboBox 下拉列表");
        JPanel comboContent = new JPanel(new GridBagLayout());
        comboContent.setBackground(CARD_BG);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(4, 6, 4, 6);

        String[] cities = {"北京", "上海", "广州", "深圳", "杭州", "成都"};
        JComboBox<String> cityCombo = new JComboBox<>(cities);
        cityCombo.setSelectedIndex(0);
        cityCombo.setFont(BODY_FONT);

        JButton confirmCity = styledButton("确认城市");
        confirmCity.addActionListener(e -> {
            String s = (String) cityCombo.getSelectedItem();
            JOptionPane.showMessageDialog(root, "你选择了: " + s + " (索引: " + cityCombo.getSelectedIndex() + ")");
        });
        cityCombo.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) System.out.println("选中了: " + e.getItem());
        });

        gbc.gridx = 0; gbc.gridy = 0; comboContent.add(bodyLabel("请选择城市:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1; comboContent.add(cityCombo, gbc);
        gbc.gridx = 2; gbc.weightx = 0; comboContent.add(confirmCity, gbc);

        String[] colors = {"红色", "绿色", "蓝色", "黄色"};
        JComboBox<String> colorCombo = new JComboBox<>(colors);
        colorCombo.setEditable(true);
        colorCombo.setFont(BODY_FONT);

        JButton addBtn = styledButton("添加");
        JButton rmBtn = styledButton("删除");
        JButton cntBtn = styledButton("数量");

        addBtn.addActionListener(e -> {
            String input = (String) colorCombo.getSelectedItem();
            if (input != null && !input.isEmpty()) {
                boolean exists = false;
                for (int i = 0; i < colorCombo.getItemCount(); i++) {
                    if (colorCombo.getItemAt(i).equals(input)) { exists = true; break; }
                }
                if (!exists) {
                    colorCombo.addItem(input);
                    JOptionPane.showMessageDialog(root, "已添加: " + input);
                } else {
                    JOptionPane.showMessageDialog(root, "选项已存在: " + input);
                }
            }
        });
        rmBtn.addActionListener(e -> {
            int idx = colorCombo.getSelectedIndex();
            if (idx >= 0) {
                String rm = colorCombo.getItemAt(idx);
                colorCombo.removeItemAt(idx);
                JOptionPane.showMessageDialog(root, "已删除: " + rm);
            }
        });
        cntBtn.addActionListener(e -> JOptionPane.showMessageDialog(root, "当前选项数量: " + colorCombo.getItemCount()));

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0; comboContent.add(bodyLabel("选择/输入颜色:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1; comboContent.add(colorCombo, gbc);
        gbc.gridx = 2; gbc.weightx = 0;
        JPanel editBtnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        editBtnRow.setBackground(CARD_BG);
        editBtnRow.add(addBtn);
        editBtnRow.add(rmBtn);
        editBtnRow.add(cntBtn);
        comboContent.add(editBtnRow, gbc);
        comboCard.add(comboContent, BorderLayout.CENTER);

        JPanel listCard = cardPanel("JList 列表");
        JPanel listGrid = new JPanel(new GridLayout(1, 2, GAP, GAP));
        listGrid.setBackground(CARD_BG);

        String[] fruits = {"苹果", "香蕉", "橙子", "葡萄", "西瓜", "芒果", "草莓", "蓝莓"};
        JList<String> fruitList = new JList<>(fruits);
        fruitList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        fruitList.setVisibleRowCount(5);
        fruitList.setSelectionBackground(new Color(63, 81, 181));
        fruitList.setSelectionForeground(Color.WHITE);
        fruitList.setFont(BODY_FONT);
        JScrollPane fruitScroll = scrollWrap(fruitList);
        fruitScroll.setPreferredSize(new Dimension(160, 130));

        JButton confirmFruit = styledButton("确认选择");
        confirmFruit.addActionListener(e -> {
            String s = fruitList.getSelectedValue();
            if (s != null) JOptionPane.showMessageDialog(root, "你选择了: " + s + " (索引: " + fruitList.getSelectedIndex() + ")");
            else JOptionPane.showMessageDialog(root, "请先选择一个水果！");
        });

        JPanel singlePanel = new JPanel(new BorderLayout(GAP, GAP));
        singlePanel.setBackground(CARD_BG);
        singlePanel.add(sectionTitle("单选模式"), BorderLayout.NORTH);
        singlePanel.add(fruitScroll, BorderLayout.CENTER);
        singlePanel.add(confirmFruit, BorderLayout.SOUTH);

        DefaultListModel<String> listModel = new DefaultListModel<>();
        String[] langs = {"Java", "Python", "C++", "JavaScript", "Go", "Rust", "Swift", "Kotlin"};
        for (String l : langs) listModel.addElement(l);

        JList<String> langList = new JList<>(listModel);
        langList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        langList.setVisibleRowCount(6);
        langList.setFont(BODY_FONT);
        JScrollPane langScroll = scrollWrap(langList);
        langScroll.setPreferredSize(new Dimension(160, 130));

        JButton confirmLang = styledButton("确认");
        JButton addLang = styledButton("添加");
        JButton rmLang = styledButton("删除");

        confirmLang.addActionListener(e -> {
            List<String> sel = langList.getSelectedValuesList();
            if (!sel.isEmpty()) JOptionPane.showMessageDialog(root, "你选择了: " + String.join(", ", sel));
            else JOptionPane.showMessageDialog(root, "请先选择编程语言！");
        });
        addLang.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(root, "请输入编程语言名称:");
            if (input != null && !input.isEmpty()) listModel.addElement(input);
        });
        rmLang.addActionListener(e -> {
            int[] idx = langList.getSelectedIndices();
            for (int i = idx.length - 1; i >= 0; i--) listModel.remove(idx[i]);
        });

        JPanel multiBtnRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 4, 0));
        multiBtnRow.setBackground(CARD_BG);
        multiBtnRow.add(confirmLang);
        multiBtnRow.add(addLang);
        multiBtnRow.add(rmLang);

        JPanel multiPanel = new JPanel(new BorderLayout(GAP, GAP));
        multiPanel.setBackground(CARD_BG);
        multiPanel.add(sectionTitle("多选模式 (Ctrl多选)"), BorderLayout.NORTH);
        multiPanel.add(langScroll, BorderLayout.CENTER);
        multiPanel.add(multiBtnRow, BorderLayout.SOUTH);

        listGrid.add(singlePanel);
        listGrid.add(multiPanel);
        listCard.add(listGrid, BorderLayout.CENTER);

        root.add(comboCard, BorderLayout.NORTH);
        root.add(listCard, BorderLayout.CENTER);

        return root;
    }

    // ======================== 11.9 事件监听器 ========================

    private static JPanel createTab11_9() {
        JPanel root = rootPanel();

        JTabbedPane eventTab = new JTabbedPane();
        eventTab.setFont(BODY_FONT);
        eventTab.addTab("ActionListener", createActionTab());
        eventTab.addTab("KeyListener", createKeyTab());
        eventTab.addTab("MouseListener", createMouseTab());
        eventTab.addTab("WindowListener", createWindowTab());

        root.add(eventTab, BorderLayout.CENTER);
        return root;
    }

    private static JPanel createActionTab() {
        JPanel root = rootPanel();

        JPanel clickCard = cardPanel("按钮点击计数");
        JPanel clickContent = new JPanel(new FlowLayout(FlowLayout.LEFT, GAP, 8));
        clickContent.setBackground(CARD_BG);

        JLabel countLabel = new JLabel("点击次数: 0");
        countLabel.setFont(new Font("微软雅黑", Font.BOLD, 16));
        countLabel.setForeground(ACCENT);
        int[] count = {0};

        JButton clickBtn = styledButton("点击我");
        clickBtn.addActionListener(e -> {
            count[0]++;
            countLabel.setText("点击次数: " + count[0]);
        });
        JButton resetBtn = styledButton("重置");
        resetBtn.addActionListener(e -> {
            count[0] = 0;
            countLabel.setText("点击次数: " + count[0]);
        });

        clickContent.add(clickBtn);
        clickContent.add(resetBtn);
        clickContent.add(Box.createHorizontalStrut(20));
        clickContent.add(countLabel);
        clickCard.add(clickContent, BorderLayout.CENTER);

        JPanel enterCard = cardPanel("文本框回车事件");
        JPanel enterContent = new JPanel(new FlowLayout(FlowLayout.LEFT, GAP, 8));
        enterContent.setBackground(CARD_BG);

        JTextField inputField = new JTextField(20);
        inputField.setFont(BODY_FONT);
        inputField.addActionListener(e -> JOptionPane.showMessageDialog(root, "文本框回车事件: " + inputField.getText()));

        enterContent.add(bodyLabel("输入文本后按回车:"));
        enterContent.add(inputField);
        enterCard.add(enterContent, BorderLayout.CENTER);

        root.add(clickCard, BorderLayout.NORTH);
        root.add(enterCard, BorderLayout.CENTER);

        return root;
    }

    private static JPanel createKeyTab() {
        JPanel root = rootPanel();

        JLabel hint = hintLabel("点击下方白色区域后，使用方向键移动红点，按其他键查看键盘信息");
        hint.setBorder(new EmptyBorder(4, 0, 4, 0));

        JTextArea infoArea = new JTextArea();
        infoArea.setEditable(false);
        styleTextArea(infoArea);

        JPanel drawPanel = new JPanel();
        drawPanel.setFocusable(true);
        drawPanel.setBackground(Color.WHITE);
        drawPanel.setBorder(new LineBorder(new Color(200, 200, 205)));

        int[] posX = {200};
        int[] posY = {150};

        drawPanel.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {
                infoArea.setText("keyTyped - 字符: '" + e.getKeyChar() + "'\n" + infoArea.getText());
            }

            @Override
            public void keyPressed(KeyEvent e) {
                StringBuilder sb = new StringBuilder();
                sb.append("keyPressed - 键码: ").append(e.getKeyCode());
                sb.append(", 键名: ").append(KeyEvent.getKeyText(e.getKeyCode()));
                if (e.isShiftDown()) sb.append(" [Shift]");
                if (e.isControlDown()) sb.append(" [Ctrl]");
                if (e.isAltDown()) sb.append(" [Alt]");
                infoArea.setText(sb + "\n" + infoArea.getText());

                int step = 10;
                if (e.getKeyCode() == KeyEvent.VK_UP) posY[0] = Math.max(0, posY[0] - step);
                if (e.getKeyCode() == KeyEvent.VK_DOWN) posY[0] = Math.min(drawPanel.getHeight() - 10, posY[0] + step);
                if (e.getKeyCode() == KeyEvent.VK_LEFT) posX[0] = Math.max(0, posX[0] - step);
                if (e.getKeyCode() == KeyEvent.VK_RIGHT) posX[0] = Math.min(drawPanel.getWidth() - 10, posX[0] + step);
                drawPanel.repaint();
            }

            @Override
            public void keyReleased(KeyEvent e) {
                infoArea.setText("keyReleased - 键名: " + KeyEvent.getKeyText(e.getKeyCode()) + "\n" + infoArea.getText());
            }
        });

        drawPanel.addNotify();
        drawPanel.add(new JComponent() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(231, 76, 60));
                g2.fillOval(posX[0], posY[0], 14, 14);
                g2.dispose();
            }
        });

        root.add(hint, BorderLayout.NORTH);
        root.add(scrollWrap(infoArea), BorderLayout.EAST);
        root.add(drawPanel, BorderLayout.CENTER);

        SwingUtilities.invokeLater(drawPanel::requestFocusInWindow);
        return root;
    }

    private static JPanel createMouseTab() {
        JPanel root = rootPanel();

        JLabel statusLabel = new JLabel("鼠标位置: (0, 0)");
        statusLabel.setFont(BODY_FONT);
        statusLabel.setForeground(ACCENT);
        statusLabel.setBorder(new EmptyBorder(4, 0, 4, 0));

        JPanel mousePanel = new JPanel();
        mousePanel.setBackground(new Color(245, 247, 250));
        mousePanel.setBorder(new LineBorder(new Color(200, 200, 205)));

        JTextArea infoArea = new JTextArea(6, 30);
        infoArea.setEditable(false);
        styleTextArea(infoArea);

        mousePanel.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                infoArea.setText("mouseClicked - " + getButtonName(e.getButton()) + " 次数: " + e.getClickCount() + " 位置: (" + e.getX() + ", " + e.getY() + ")\n" + infoArea.getText());
            }
            @Override
            public void mousePressed(MouseEvent e) {
                infoArea.setText("mousePressed - " + getButtonName(e.getButton()) + " 位置: (" + e.getX() + ", " + e.getY() + ")\n" + infoArea.getText());
            }
            @Override
            public void mouseReleased(MouseEvent e) {
                infoArea.setText("mouseReleased - " + getButtonName(e.getButton()) + " 位置: (" + e.getX() + ", " + e.getY() + ")\n" + infoArea.getText());
            }
            @Override
            public void mouseEntered(MouseEvent e) {
                infoArea.setText("mouseEntered - 鼠标进入面板\n" + infoArea.getText());
            }
            @Override
            public void mouseExited(MouseEvent e) {
                infoArea.setText("mouseExited - 鼠标离开面板\n" + infoArea.getText());
            }
        });

        mousePanel.addMouseMotionListener(new MouseMotionListener() {
            @Override
            public void mouseDragged(MouseEvent e) {
                statusLabel.setText("鼠标拖动: (" + e.getX() + ", " + e.getY() + ")");
            }
            @Override
            public void mouseMoved(MouseEvent e) {
                statusLabel.setText("鼠标位置: (" + e.getX() + ", " + e.getY() + ")");
            }
        });

        root.add(statusLabel, BorderLayout.NORTH);
        root.add(mousePanel, BorderLayout.CENTER);
        root.add(scrollWrap(infoArea), BorderLayout.SOUTH);

        return root;
    }

    private static String getButtonName(int button) {
        switch (button) {
            case MouseEvent.BUTTON1: return "左键";
            case MouseEvent.BUTTON2: return "中键";
            case MouseEvent.BUTTON3: return "右键";
            default: return "未知键(" + button + ")";
        }
    }

    private static JPanel createWindowTab() {
        JPanel root = rootPanel();

        JTextArea infoArea = new JTextArea();
        infoArea.setEditable(false);
        styleTextArea(infoArea);

        JButton openBtn = styledButton("打开新窗口观察窗体事件");
        openBtn.addActionListener(e -> {
            JFrame ef = new JFrame("WindowListener 窗体事件示例");
            ef.setSize(400, 300);
            ef.setLocationRelativeTo(root);
            ef.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            JTextArea eventInfo = new JTextArea();
            eventInfo.setEditable(false);
            styleTextArea(eventInfo);

            ef.addWindowListener(new WindowAdapter() {
                @Override
                public void windowOpened(WindowEvent ev) {
                    eventInfo.append("windowOpened - 窗体已打开\n");
                    infoArea.append("windowOpened - 窗体已打开\n");
                }
                @Override
                public void windowClosing(WindowEvent ev) {
                    eventInfo.append("windowClosing - 窗体正在关闭\n");
                    infoArea.append("windowClosing - 窗体正在关闭\n");
                }
                @Override
                public void windowClosed(WindowEvent ev) {
                    infoArea.append("windowClosed - 窗体已关闭\n");
                }
                @Override
                public void windowIconified(WindowEvent ev) {
                    eventInfo.append("windowIconified - 窗体已最小化\n");
                    infoArea.append("windowIconified - 窗体已最小化\n");
                }
                @Override
                public void windowDeiconified(WindowEvent ev) {
                    eventInfo.append("windowDeiconified - 窗体已恢复\n");
                    infoArea.append("windowDeiconified - 窗体已恢复\n");
                }
                @Override
                public void windowActivated(WindowEvent ev) {
                    eventInfo.append("windowActivated - 窗体已激活\n");
                    infoArea.append("windowActivated - 窗体已激活\n");
                }
                @Override
                public void windowDeactivated(WindowEvent ev) {
                    eventInfo.append("windowDeactivated - 窗体失去激活\n");
                    infoArea.append("windowDeactivated - 窗体失去激活\n");
                }
            });

            JLabel hint = hintLabel("尝试最小化、切换窗口来观察窗体事件");
            hint.setBorder(new EmptyBorder(6, 6, 6, 6));
            ef.add(hint, BorderLayout.NORTH);
            ef.add(scrollWrap(eventInfo), BorderLayout.CENTER);
            ef.setVisible(true);
        });

        JPanel topRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topRow.setBackground(BG);
        topRow.add(openBtn);

        root.add(topRow, BorderLayout.NORTH);
        root.add(scrollWrap(infoArea), BorderLayout.CENTER);

        return root;
    }
}
