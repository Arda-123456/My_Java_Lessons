package My_Java_Lessons.Section11.No11_9;

import javax.swing.*;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 * 虚拟键盘示例
 * 模拟真实 QWERTY 键盘布局，支持两种输入方式：
 * 1. 鼠标点击屏幕上的虚拟按钮
 * 2. 物理键盘直接输入
 * 按下的按键会高亮为蓝色并在文本框中显示输入内容。
 *
 * <p>键盘布局共 5 行：
 * <pre>
 * Row 1 (数字行):  ` 1 2 3 4 5 6 7 8 9 0 - = [Backspace]
 * Row 2 (QWERTY): [Tab] Q W E R T Y U I O P [ ] \
 * Row 3 (ASDF):    [Caps] A S D F G H J K L ; ' [Enter]
 * Row 4 (ZXCV):    [Shift] Z X C V B N M , . / [Shift]
 * Row 5 (功能键):   [Ctrl] [Win] [Alt] [   Space   ] [Alt] [Win] [Menu] [Ctrl]
 * </pre>
 *
 * <p>每行采用阶梯偏移模拟真实键盘的错位排列，键帽底部有阴影边框显示立体效果。
 */
public class KeyBoard_Example extends JFrame {

    // ==================== 颜色常量 ====================

    /** 高亮颜色：按键按下时的蓝色 */
    private final Color highlightColor = new Color(60, 140, 230);
    /** 键帽表面颜色：白色微灰 */
    private final Color keyFace = new Color(250, 250, 250);
    /** 键帽在前景色：深灰色文字 */
    private final Color keyForeground = new Color(30, 30, 30);
    /** 键帽边框颜色：浅灰 */
    private final Color keyBorder = new Color(180, 180, 185);
    /** 键帽底部阴影颜色：模拟立体键帽 */
    private final Color keyShadow = new Color(160, 160, 165);
    /** 键盘面板背景颜色：深灰 */
    private final Color panelBg = new Color(220, 222, 226);

    // ==================== 尺寸常量 ====================

    /** 按键统一高度（像素） */
    private static final int KEY_H = 38;
    /** 普通字母键宽度（像素） */
    private static final int KEY_W = 48;
    /** 按键之间的间距（像素） */
    private static final int GAP = 5;

    // ==================== 组件引用 ====================

    /** 输入文本框，显示用户输入的内容 */
    private JTextField textField;
    /** 上一次高亮的按钮，用于取消高亮恢复原色 */
    private JButton lastHighlighted;

    /**
     * 构造函数：创建虚拟键盘窗口，初始化所有 UI 组件和事件监听。
     */
    public KeyBoard_Example() {
        // ---------- 窗口基本设置 ----------
        setTitle("虚拟键盘 — QWERTY 布局");
        setSize(920, 430);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        Container container = getContentPane();
        container.setLayout(new BorderLayout(0, 0));

        // ---------- 顶部输入面板 ----------
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 8));
        topPanel.setBackground(panelBg);

        JLabel titleLabel = new JLabel("输入：");
        titleLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));

        textField = new JTextField();
        textField.setColumns(45);
        textField.setFont(new Font("微软雅黑", Font.PLAIN, 18));

        topPanel.add(titleLabel);
        topPanel.add(textField);

        JButton clearBtn = new JButton("清除");
        clearBtn.setFont(new Font("微软雅黑", Font.PLAIN, 12));
        clearBtn.setFocusPainted(false);
        clearBtn.addActionListener(e -> {
            textField.setText("");
            // 清除后归还焦点给文本框，确保键盘可继续输入
            textField.requestFocusInWindow();
        });
        topPanel.add(clearBtn);

        container.add(topPanel, BorderLayout.NORTH);

        // ---------- 键盘主体面板 ----------
        JPanel keyboardPanel = new JPanel();
        keyboardPanel.setLayout(new BoxLayout(keyboardPanel, BoxLayout.Y_AXIS));
        keyboardPanel.setBackground(panelBg);
        keyboardPanel.setBorder(BorderFactory.createEmptyBorder(8, 12, 12, 12));

        // 第 1 行：数字与符号行，无左偏移
        keyboardPanel.add(createRow(keyboardPanel, 0,
                "`", "1", "2", "3", "4", "5", "6", "7", "8", "9", "0", "-", "=", "Backspace"));
        keyboardPanel.add(Box.createVerticalStrut(GAP));

        // 第 2 行：QWERTY 行，左偏移 22px
        keyboardPanel.add(createRow(keyboardPanel, 22,
                "Tab", "Q", "W", "E", "R", "T", "Y", "U", "I", "O", "P", "[", "]", "\\"));
        keyboardPanel.add(Box.createVerticalStrut(GAP));

        // 第 3 行：ASDF 行，左偏移 35px
        keyboardPanel.add(createRow(keyboardPanel, 35,
                "Caps", "A", "S", "D", "F", "G", "H", "J", "K", "L", ";", "'", "Enter"));
        keyboardPanel.add(Box.createVerticalStrut(GAP));

        // 第 4 行：ZXCV 行，左偏移 57px
        keyboardPanel.add(createRow(keyboardPanel, 57,
                "Shift", "Z", "X", "C", "V", "B", "N", "M", ",", ".", "/", "Shift"));
        keyboardPanel.add(Box.createVerticalStrut(GAP));

        // 第 5 行：底部功能键行（Ctrl / Win / Alt / Space 等）
        keyboardPanel.add(createBottomRow());

        container.add(keyboardPanel, BorderLayout.CENTER);

        // ---------- 物理键盘监听：按键时同步高亮虚拟按钮 ----------
        textField.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (c != KeyEvent.CHAR_UNDEFINED) {
                    highlightButtonByChar(keyboardPanel, c);
                }
            }
            @Override
            public void keyPressed(KeyEvent e) {}
            @Override
            public void keyReleased(KeyEvent e) {}
        });

        setVisible(true);
        // 启动后默认焦点在文本框
        textField.requestFocusInWindow();
    }

    /**
     * 创建一行键盘按钮，使用水平 BoxLayout 排列，通过左侧空白撑出偏移。
     *
     * @param leftPad 左侧偏移像素，模拟真实键盘各行之间的阶梯错位效果
     * @param labels  该行中每个按键的标签文本（变长参数）
     * @return 包装好的行面板
     */
    private JPanel createRow(JPanel keyboardPanel, int leftPad, String... labels) {
        JPanel row = new JPanel();
        row.setLayout(new BoxLayout(row, BoxLayout.X_AXIS));
        row.setBackground(panelBg);

        row.add(Box.createHorizontalStrut(leftPad));

        for (int i = 0; i < labels.length; i++) {
            JButton btn = createKeyButton(labels[i]);
            row.add(btn);
            if (i < labels.length - 1) {
                row.add(Box.createHorizontalStrut(GAP));
            }
        }

        row.add(Box.createHorizontalGlue());
        return row;
    }

    /**
     * 创建底部功能键行，包含 Ctrl、Win、Alt、Space 及右边的镜像键。
     * 模拟真实键盘左右对称的功能键布局。
     *
     * @return 底部行面板
     */
    private JPanel createBottomRow() {
        JPanel row = new JPanel();
        row.setLayout(new BoxLayout(row, BoxLayout.X_AXIS));
        row.setBackground(panelBg);

        row.add(createKeyButton("Ctrl"));
        row.add(Box.createHorizontalStrut(GAP));
        row.add(createKeyButton("Win"));
        row.add(Box.createHorizontalStrut(GAP));
        row.add(createKeyButton("Alt"));
        row.add(Box.createHorizontalStrut(GAP));

        JButton space = createKeyButton("Space");
        space.setMinimumSize(new Dimension(260, KEY_H));
        space.setMaximumSize(new Dimension(260, KEY_H));
        space.setPreferredSize(new Dimension(260, KEY_H));
        row.add(space);
        row.add(Box.createHorizontalStrut(GAP));

        row.add(createKeyButton("Alt"));
        row.add(Box.createHorizontalStrut(GAP));
        row.add(createKeyButton("Win"));
        row.add(Box.createHorizontalStrut(GAP));
        row.add(createKeyButton("Menu"));
        row.add(Box.createHorizontalStrut(GAP));
        row.add(createKeyButton("Ctrl"));

        row.add(Box.createHorizontalGlue());
        return row;
    }

    /**
     * 创建单个键盘按钮，设置样式、尺寸、事件监听和悬停效果。
     *
     * <p>按钮宽度根据标签类型动态分配：
     * <ul>
     *   <li>Shift: 108px</li>
     *   <li>Enter: 90px</li>
     *   <li>Backspace / Caps: 82px</li>
     *   <li>Tab: 70px</li>
     *   <li>修饰键(Ctrl/Win/Alt/Menu): 60px</li>
     *   <li>普通字母键: 48px</li>
     * </ul>
     *
     * @param label 按键标签文本
     * @return 配置好的 JButton 按钮
     */
    private JButton createKeyButton(String label) {
        JButton btn = new JButton(label);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        // 根据键类型分配宽度（模拟真实键盘各键比例）
        int w;
        switch (label) {
            case "Backspace": w = 82;  break;
            case "Tab":       w = 70;  break;
            case "\\":        w = 58;  break;
            case "Caps":      w = 82;  break;
            case "Enter":     w = 90;  break;
            case "Shift":     w = 108; break;
            case "Ctrl":
            case "Win":
            case "Alt":
            case "Menu":      w = 60;  break;
            case "Space":     w = 260; break;
            default:          w = KEY_W; break;
        }

        btn.setPreferredSize(new Dimension(w, KEY_H));
        btn.setMinimumSize(new Dimension(w, KEY_H));
        btn.setMaximumSize(new Dimension(w, KEY_H));

        // 按钮颜色
        btn.setBackground(keyFace);
        btn.setForeground(keyForeground);
        btn.setOpaque(true);

        // 去除焦点框（键盘按钮不需要焦点指示）
        btn.setFocusPainted(false);

        // 【关键修复】禁止按钮获取焦点，防止点击后焦点从文本框转移导致键盘输入丢失
        btn.setFocusable(false);

        // 内边距：上方 2px，下方 4px（底部留空使阴影更明显）
        btn.setMargin(new Insets(2, 2, 4, 2));

        // 复合边框：外层底部 3px 阴影 + 内层 1px 细线，模拟机械键帽立体感
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 3, 0, keyShadow),
                BorderFactory.createLineBorder(keyBorder, 1)
        ));

        // 点击事件：处理输入 + 高亮当前按钮
        btn.addActionListener(e -> {
            handleButtonClick(label);
            highlightButton(btn);
        });

        // 鼠标悬停效果：移入变浅蓝，移出恢复原色
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                if (btn != lastHighlighted) {
                    btn.setBackground(new Color(232, 240, 254));
                }
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                if (btn != lastHighlighted) {
                    btn.setBackground(keyFace);
                }
            }
        });

        return btn;
    }

    /**
     * 处理按钮点击后的文本输入逻辑。
     * 普通按键直接追加字符，特殊键做对应处理（Space→空格，Backspace→退格等）。
     * Ctrl/Win/Alt/Shift/Caps/Menu 等修饰键不产生字符输出。
     *
     * @param label 被点击按键的标签
     */
    private void handleButtonClick(String label) {
        switch (label) {
            case "Space":
                textField.setText(textField.getText() + " ");
                break;
            case "Backspace":
                String t = textField.getText();
                if (!t.isEmpty())
                    textField.setText(t.substring(0, t.length() - 1));
                break;
            case "Tab":
                textField.setText(textField.getText() + "\t");
                break;
            case "Enter":
                textField.setText(textField.getText() + "\n");
                break;
            case "Caps":
            case "Shift":
            case "Ctrl":
            case "Win":
            case "Alt":
            case "Menu":
                break;
            default:
                textField.setText(textField.getText() + label);
                break;
        }

        // 【关键修复】每次操作后确保焦点回到文本框，物理键盘可继续输入
        textField.requestFocusInWindow();
    }

    /**
     * 高亮指定按钮，同时取消上一次高亮的按钮。
     * 高亮时背景变为蓝色、文字变为白色。取消高亮时恢复背景和前景色。
     *
     * @param btn 要高亮的按钮
     */
    private void highlightButton(JButton btn) {
        // 【关键修复】取消上一次高亮时，同时恢复前景色，防止白字+白底导致文字消失
        if (lastHighlighted != null && lastHighlighted != btn) {
            lastHighlighted.setBackground(keyFace);
            lastHighlighted.setForeground(keyForeground);
        }
        // 设置当前按钮为蓝色高亮 + 白色文字
        btn.setBackground(highlightColor);
        btn.setForeground(Color.WHITE);
        lastHighlighted = btn;
    }

    /**
     * 根据物理键盘输入的字符，在虚拟键盘上找到对应按钮并高亮。
     *
     * @param container 查找的起始容器
     * @param c         物理键盘输入的字符
     */
    private void highlightButtonByChar(Container container, char c) {
        switch (c) {
            case ' ':  highlightButtonByLabel(container, "Space");     return;
            case '\b': highlightButtonByLabel(container, "Backspace");  return;
            case '\t': highlightButtonByLabel(container, "Tab");        return;
            case '\n': highlightButtonByLabel(container, "Enter");      return;
            default:   highlightButtonByLabel(container, String.valueOf(c));
        }
    }

    /**
     * 递归遍历容器结构，根据标签文本查找按钮并高亮。
     *
     * @param container 当前容器
     * @param label     要匹配的按钮标签
     */
    private void highlightButtonByLabel(Container container, String label) {
        for (Component comp : container.getComponents()) {
            if (comp instanceof JPanel) {
                highlightButtonByLabel((Container) comp, label);
            } else if (comp instanceof JButton) {
                JButton btn = (JButton) comp;
                if (btn.getText().equalsIgnoreCase(label)) {
                    highlightButton(btn);
                    return;
                }
            }
        }
    }

    /**
     * 程序入口。
     *
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(KeyBoard_Example::new);
    }
}