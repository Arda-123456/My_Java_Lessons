package Section11.No11_9;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * 11.9 事件监听器 (Event Listeners)
 *
 *
 * ==============================================================================
 * 11.9.1 动作事件监听器
 * ==============================================================================
 *
 * ActionListener 接口是 Swing 中最常用的事件监听器，用于处理动作事件。
 *
 * ActionListener 接口方法：
 * - void actionPerformed(ActionEvent e)：当动作事件发生时被调用
 *
 * ActionEvent 常用方法：
 * | 方法名                          | 返回值    | 功能描述                               |
 * |---------------------------------|-----------|----------------------------------------|
 * | String getActionCommand()       | String    | 获取与事件关联的命令字符串             |
 * | Object getSource()              | Object    | 获取事件源对象                         |
 * | int getModifiers()              | int       | 获取事件发生时的修饰键状态             |
 * | long getWhen()                  | long      | 获取事件发生的时间戳                   |
 *
 * 动作事件的常见事件源：
 * - 按钮点击（JButton）
 * - 菜单选择（JMenuItem）
 * - 文本框回车（JTextField）
 * - 单选按钮/复选框状态改变
 *
 *
 * ==============================================================================
 * 11.9.2 键盘事件
 * ==============================================================================
 *
 * KeyListener 接口用于监听键盘事件。
 *
 * KeyListener 接口的三个方法：
 * | 方法名                                              | 功能描述                       |
 * |-----------------------------------------------------|--------------------------------|
 * | void keyTyped(KeyEvent e)                           | 当键被键入（按下并释放）时调用 |
 * | void keyPressed(KeyEvent e)                         | 当键被按下时调用               |
 * | void keyReleased(KeyEvent e)                        | 当键被释放时调用               |
 *
 * KeyEvent 常用方法：
 * | 方法名                          | 返回值    | 功能描述                               |
 * |---------------------------------|-----------|----------------------------------------|
 * | int getKeyCode()                | int       | 获取按键的键码                         |
 * | char getKeyChar()               | char      | 获取按键对应的字符                     |
 * | String getKeyText(int keyCode)  | String    | 获取键码对应的文本描述                 |
 * | boolean isShiftDown()           | boolean   | 判断 Shift 键是否被按下               |
 * | boolean isControlDown()         | boolean   | 判断 Ctrl 键是否被按下                |
 * | boolean isAltDown()             | boolean   | 判断 Alt 键是否被按下                 |
 *
 * KeyEvent 常量（常用键码）：
 * | 常量名        | 对应按键     |
 * |--------------|-------------|
 * | VK_ENTER     | 回车键       |
 * | VK_ESCAPE    | Esc键        |
 * | VK_A         | A键          |
 * | VK_UP        | 上方向键     |
 * | VK_DOWN      | 下方向键     |
 * | VK_LEFT      | 左方向键     |
 * | VK_RIGHT     | 右方向键     |
 * | VK_SPACE     | 空格键       |
 *
 *
 * ==============================================================================
 * 11.9.3 鼠标事件
 * ==============================================================================
 *
 * MouseListener 接口用于监听鼠标事件，MouseMotionListener 接口用于监听鼠标移动事件。
 *
 * MouseListener 接口的五个方法：
 * | 方法名                                      | 功能描述                       |
 * |---------------------------------------------|--------------------------------|
 * | void mouseClicked(MouseEvent e)             | 当鼠标点击（按下并释放）时调用 |
 * | void mousePressed(MouseEvent e)             | 当鼠标按下时调用               |
 * | void mouseReleased(MouseEvent e)            | 当鼠标释放时调用               |
 * | void mouseEntered(MouseEvent e)             | 当鼠标进入组件区域时调用       |
 * | void mouseExited(MouseEvent e)              | 当鼠标离开组件区域时调用       |
 *
 * MouseMotionListener 接口的两个方法：
 * | 方法名                                      | 功能描述                       |
 * |---------------------------------------------|--------------------------------|
 * | void mouseDragged(MouseEvent e)             | 当鼠标拖动时调用               |
 * | void mouseMoved(MouseEvent e)               | 当鼠标移动时调用               |
 *
 * MouseEvent 常用方法：
 * | 方法名                          | 返回值    | 功能描述                               |
 * |---------------------------------|-----------|----------------------------------------|
 * | int getX()                      | int       | 获取鼠标相对于事件源的X坐标           |
 * | int getY()                      | int       | 获取鼠标相对于事件源的Y坐标           |
 * | int getButton()                 | int       | 获取鼠标按键（BUTTON1/BUTTON2/BUTTON3）|
 * | int getClickCount()             | int       | 获取鼠标点击次数                       |
 * | Object getSource()              | Object    | 获取事件源对象                         |
 * | Point getPoint()                | Point     | 获取鼠标相对于事件源的坐标点          |
 *
 * MouseEvent 按钮常量：
 * - BUTTON1：左键
 * - BUTTON2：中键
 * - BUTTON3：右键
 *
 *
 * ==============================================================================
 * 11.9.4 窗体事件
 * ==============================================================================
 *
 * WindowListener 接口用于监听窗体事件。
 *
 * WindowListener 接口的七个方法：
 * | 方法名                                          | 功能描述                       |
 * |-------------------------------------------------|--------------------------------|
 * | void windowOpened(WindowEvent e)                | 窗体首次打开时调用             |
 * | void windowClosing(WindowEvent e)               | 窗体正在关闭时调用             |
 * | void windowClosed(WindowEvent e)                | 窗体关闭后调用                 |
 * | void windowIconified(WindowEvent e)             | 窗体最小化时调用               |
 * | void windowDeiconified(WindowEvent e)           | 窗体从最小化恢复时调用         |
 * | void windowActivated(WindowEvent e)             | 窗体被激活时调用               |
 * | void windowDeactivated(WindowEvent e)           | 窗体失去激活时调用             |
 *
 * WindowAdapter 适配器类：
 * WindowAdapter 是 WindowListener 接口的适配器类，它实现了 WindowListener 接口的所有方法（方法体为空）。
 * 使用 WindowAdapter 可以只重写需要的方法，而不必实现所有七个方法，从而简化代码。
 *
 * 示例：
 * frame.addWindowListener(new WindowAdapter() {
 *     @Override
 *     public void windowClosing(WindowEvent e) {
 *         // 只处理窗体关闭事件
 *     }
 * });
 */
public class SectionEleven09 {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            demoActionListener();
            demoKeyListener();
            demoMouseListener();
            demoWindowListener();
        });
    }

    private static void demoActionListener() {
        JFrame frame = new JFrame("ActionListener 动作事件示例");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new FlowLayout());

        JLabel countLabel = new JLabel("点击次数: 0");
        int[] count = {0};

        JButton clickBtn = new JButton("点击我");
        clickBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                count[0]++;
                countLabel.setText("点击次数: " + count[0]);
                System.out.println("事件源: " + e.getSource().getClass().getSimpleName());
                System.out.println("动作命令: " + e.getActionCommand());
            }
        });

        JButton resetBtn = new JButton("重置");
        resetBtn.addActionListener(e -> {
            count[0] = 0;
            countLabel.setText("点击次数: " + count[0]);
        });

        JTextField inputField = new JTextField(15);
        inputField.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "文本框回车事件: " + inputField.getText());
        });

        frame.add(clickBtn);
        frame.add(resetBtn);
        frame.add(countLabel);
        frame.add(new JLabel("输入文本后按回车:"));
        frame.add(inputField);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static void demoKeyListener() {
        JFrame frame = new JFrame("KeyListener 键盘事件示例");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new BorderLayout());

        JTextArea infoArea = new JTextArea();
        infoArea.setEditable(false);
        infoArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JPanel drawPanel = new JPanel();
        drawPanel.setFocusable(true);
        drawPanel.setBackground(Color.WHITE);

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
                sb.append(", 字符: '").append(e.getKeyChar()).append("'");
                if (e.isShiftDown()) sb.append(" [Shift]");
                if (e.isControlDown()) sb.append(" [Ctrl]");
                if (e.isAltDown()) sb.append(" [Alt]");
                infoArea.setText(sb.toString() + "\n" + infoArea.getText());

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
                g.setColor(Color.RED);
                g.fillOval(posX[0], posY[0], 10, 10);
            }
        });

        JLabel hintLabel = new JLabel("点击下方区域后使用方向键移动红点，按其他键查看键盘信息");

        frame.add(hintLabel, BorderLayout.NORTH);
        frame.add(new JScrollPane(infoArea), BorderLayout.EAST);
        frame.add(drawPanel, BorderLayout.CENTER);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        SwingUtilities.invokeLater(drawPanel::requestFocusInWindow);
    }

    private static void demoMouseListener() {
        JFrame frame = new JFrame("MouseListener 鼠标事件示例");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new BorderLayout());

        JLabel statusLabel = new JLabel("鼠标位置: (0, 0) | 在面板内操作鼠标");
        statusLabel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        JPanel mousePanel = new JPanel();
        mousePanel.setBackground(Color.LIGHT_GRAY);

        JTextArea infoArea = new JTextArea(8, 30);
        infoArea.setEditable(false);
        infoArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

        mousePanel.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                String buttonName = getButtonName(e.getButton());
                infoArea.setText("mouseClicked - " + buttonName + " 点击次数: " + e.getClickCount() + " 位置: (" + e.getX() + ", " + e.getY() + ")\n" + infoArea.getText());
            }

            @Override
            public void mousePressed(MouseEvent e) {
                String buttonName = getButtonName(e.getButton());
                infoArea.setText("mousePressed - " + buttonName + " 位置: (" + e.getX() + ", " + e.getY() + ")\n" + infoArea.getText());
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                String buttonName = getButtonName(e.getButton());
                infoArea.setText("mouseReleased - " + buttonName + " 位置: (" + e.getX() + ", " + e.getY() + ")\n" + infoArea.getText());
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

        frame.add(statusLabel, BorderLayout.NORTH);
        frame.add(mousePanel, BorderLayout.CENTER);
        frame.add(new JScrollPane(infoArea), BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static String getButtonName(int button) {
        switch (button) {
            case MouseEvent.BUTTON1: return "左键";
            case MouseEvent.BUTTON2: return "中键";
            case MouseEvent.BUTTON3: return "右键";
            default: return "未知键(" + button + ")";
        }
    }

    private static void demoWindowListener() {
        JFrame frame = new JFrame("WindowListener 窗体事件示例");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new BorderLayout());

        JTextArea infoArea = new JTextArea();
        infoArea.setEditable(false);
        infoArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                infoArea.append("windowOpened - 窗体已打开\n");
            }

            @Override
            public void windowClosing(WindowEvent e) {
                infoArea.append("windowClosing - 窗体正在关闭\n");
                System.out.println("窗体正在关闭...");
            }

            @Override
            public void windowClosed(WindowEvent e) {
                System.out.println("窗体已关闭");
            }

            @Override
            public void windowIconified(WindowEvent e) {
                infoArea.append("windowIconified - 窗体已最小化\n");
            }

            @Override
            public void windowDeiconified(WindowEvent e) {
                infoArea.append("windowDeiconified - 窗体已恢复\n");
            }

            @Override
            public void windowActivated(WindowEvent e) {
                infoArea.append("windowActivated - 窗体已激活\n");
            }

            @Override
            public void windowDeactivated(WindowEvent e) {
                infoArea.append("windowDeactivated - 窗体失去激活\n");
            }
        });

        JLabel hintLabel = new JLabel("尝试最小化、切换窗口来观察窗体事件");
        hintLabel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        frame.add(hintLabel, BorderLayout.NORTH);
        frame.add(new JScrollPane(infoArea), BorderLayout.CENTER);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
