package My_Java_Lessons.Section11.No11_9;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * 11.9 事件监听器 (Event Listeners)
 * <p>
 * 在前文中为我们一直在讲解组件，这些组件本身并不具备任何功能。例如，在窗体中定义一个按钮，当用户单击该按钮时，虽然按钮可以凹凸显示，但在窗体中并没有
 * 实现任何功能。这时，需要为按钮添加事件监听器来处理用户交互。
 * 事件监听器的作用是在用户交互时，对事件进行处理，设置窗体要实现的功能。
 * <p>
 * <p>
 * ==============================================================================
 * 11.9.1 动作事件监听器
 * ==============================================================================
 * <p>
 * 动作事件ActionEvent 监听器是Swing 中最常用的事件监听器，用于处理动作事件。许多动作事件都会使用它监听，例如按钮点击、菜单选择、文本框回车等。
 * ActionListener 接口是 Swing 中最常用的事件监听器，用于处理动作事件。
 * <p>
 * ActionListener 接口方法：
 * - void actionPerformed(ActionEvent e)：当动作事件发生时被调用
 * <p>
 * ActionEvent 常用方法：
 * | 方法名                          | 返回值    | 功能描述                               |
 * |---------------------------------|-----------|----------------------------------------|
 * | String getActionCommand()       | String    | 获取与事件关联的命令字符串             |
 * | Object getSource()              | Object    | 获取事件源对象                         |
 * | int getModifiers()              | int       | 获取事件发生时的修饰键状态             |
 * | long getWhen()                  | long      | 获取事件发生的时间戳                   |
 * <p>
 * 动作事件的常见事件源：
 * - 按钮点击（JButton）
 * - 菜单选择（JMenuItem）
 * - 文本框回车（JTextField）
 * - 单选按钮/复选框状态改变
 * <p>
 * | 事件名称    | 事件源                                                     | 监听接口                  | 添加或删除相应类型监听器的方法                         |
 * |-------------|------------------------------------------------------------|---------------------------|--------------------------------------------------------|
 * | ActionEvent | 按钮点击（JButton）、菜单选择（JMenuItem）、文本框回车（JTextField） | ActionListener            | addActionListener()、removeActionListener()            |
 * <p>
 * <p>
 * ==============================================================================
 * 11.9.2 键盘事件
 * ==============================================================================
 * <p>
 * 当向文本框输入文本内容时，将触发键盘事件。KeyEvent类负责捕获键盘事件，可以通过为组件添加实现了KeyListener接口的事件监听器类来处理组件触发的键盘
 * 事件。
 * KeyListener 接口有三个抽象方法，分别对应键盘事件的三个不同阶段：键被键入（按下并释放键）、键被按下（手指按下键但不松开）、键被释放（手指从按下的
 * 键上松开）。KeyListener 接口的具体定义类如下：
 * <p>
 * public interface KeyListener extends EventListener {
 *     void keyTyped(KeyEvent e);
 *     void keyPressed(KeyEvent e);
 *     void keyReleased(KeyEvent e);
 * }
 * <p>
 * KeyListener 接口的三个方法：
 * | 方法名                                              | 功能描述                       |
 * |-----------------------------------------------------|--------------------------------|
 * | void keyTyped(KeyEvent e)                           | 当键被键入（按下并释放）时调用 |
 * | void keyPressed(KeyEvent e)                         | 当键被按下时调用               |
 * | void keyReleased(KeyEvent e)                        | 当键被释放时调用               |
 * <p>
 * KeyEvent 常用方法：
 * | 方法名                          | 返回值    | 功能描述                               |
 * |---------------------------------|-----------|----------------------------------------|
 * | int getKeyCode()                | int       | 获取按键的键码                         |
 * | char getKeyChar()               | char      | 获取按键对应的字符                     |
 * | String getKeyText(int keyCode)  | String    | 获取键码对应的文本描述                 |
 * | boolean isShiftDown()           | boolean   | 判断 Shift 键是否被按下               |
 * | boolean isControlDown()         | boolean   | 判断 Ctrl 键是否被按下                |
 * | boolean isAltDown()             | boolean   | 判断 Alt 键是否被按下                 |
 * <p>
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
 * <p>
 * <p>
 * ==============================================================================
 * 11.9.3 鼠标事件
 * ==============================================================================
 * <p>
 * 所有鼠标事件都能应用鼠标事件监听器 MouseListener 和鼠标移动事件监听器 MouseMotionListener。MouseEvent 类负责捕获鼠标事件，可以通过为组
 * 件添加实现了 MouseListener 接口的监听器类来处理鼠标事件。MouseEvent 类负责捕获鼠标事件，该类继承自 AWTEvent 类。MouseEvent 类中定义了鼠
 * 标事件的常量和方法。
 * <p>
 * MouseListener 接口用于监听鼠标事件，MouseMotionListener 接口用于监听鼠标移动事件。
 * <p>
 * MouseListener 接口的五个方法：
 * | 方法名                                      | 功能描述                       |
 * |---------------------------------------------|--------------------------------|
 * | void mouseClicked(MouseEvent e)             | 当鼠标点击（按下并释放）时调用 |
 * | void mousePressed(MouseEvent e)             | 当鼠标按下时调用               |
 * | void mouseReleased(MouseEvent e)            | 当鼠标释放时调用               |
 * | void mouseEntered(MouseEvent e)             | 当鼠标进入组件区域时调用       |
 * | void mouseExited(MouseEvent e)              | 当鼠标离开组件区域时调用       |
 * <p>
 * 代码如下：
 * public class MouseEventExample extends JFrame {
 *     public void mouseEntered(MouseEvent e);
 *     public void mousePressed(MouseEvent e);
 *     public void mouseReleased(MouseEvent e);
 *     public void mouseEntered(MouseEvent e);
 *     public void mouseExited(MouseEvent e);
 * }
 * <p>
 * MouseMotionListener 接口的两个方法：
 * | 方法名                                      | 功能描述                       |
 * |---------------------------------------------|--------------------------------|
 * | void mouseDragged(MouseEvent e)             | 当鼠标拖动时调用               |
 * | void mouseMoved(MouseEvent e)               | 当鼠标移动时调用               |
 * <p>
 * MouseEvent 常用方法：
 * | 方法名                          | 返回值    | 功能描述                               |
 * |---------------------------------|-----------|----------------------------------------|
 * | int getX()                      | int       | 获取鼠标相对于事件源的X坐标           |
 * | int getY()                      | int       | 获取鼠标相对于事件源的Y坐标           |
 * | int getButton()                 | int       | 获取鼠标按键（BUTTON1/BUTTON2/BUTTON3）|
 * | int getClickCount()             | int       | 获取鼠标点击次数                       |
 * | Object getSource()              | Object    | 获取事件源对象                         |
 * | Point getPoint()                | Point     | 获取鼠标相对于事件源的坐标点          |
 * <p>
 * MouseEvent 按钮常量：
 * | 静态常量 | 常量值 | 代表的鼠标按钮 |
 * |---------|--------|----------------|
 * | BUTTON1 | 1      | 左键           |
 * | BUTTON2 | 2      | 中键           |
 * | BUTTON3 | 3      | 右键           |
 * <p>
 * <p>
 * ==============================================================================
 * 11.9.4 窗体事件
 * ==============================================================================
 * <p>
 * 需要捕获与窗体有关的事件时，（如捕获窗体被打开、窗体将要关闭、已经被关闭等事件），可以通过实现了 WindowListener 接口的类来监听窗体事件。
 * WindowListener 接口用于监听窗体事件。
 * <p>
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
 * <p>
 * 代码如下：
 * public class WindowEventExample extends JFrame {
 *     public void windowOpened(WindowEvent e);
 *     public void windowClosing(WindowEvent e);
 *     public void windowClosed(WindowEvent e);
 *     public void windowIconified(WindowEvent e);
 *     public void windowDeiconified(WindowEvent e);
 *     public void windowActivated(WindowEvent e);
 *     public void windowDeactivated(WindowEvent e);
 * }
 * <p>
 * WindowAdapter 适配器类：
 * WindowAdapter 是 WindowListener 接口的适配器类，它实现了 WindowListener 接口的所有方法（方法体为空）。
 * 使用 WindowAdapter 可以只重写需要的方法，而不必实现所有七个方法，从而简化代码。
 * <p>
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
        // 在事件分发线程(EDT)上执行所有GUI操作
        // 这是Swing开发的标准做法，避免界面显示异常
        SwingUtilities.invokeLater(() -> {
            demoActionListener();     // 示例1：动作事件监听器演示
            demoKeyListener();        // 示例2：键盘事件监听器演示
            demoMouseListener();      // 示例3：鼠标事件监听器演示
            demoWindowListener();     // 示例4：窗体事件监听器演示
        });
    }

    /**
     * 示例 1：动作事件监听器演示
     * 说明：演示 ActionListener 的用法
     *       包括按钮点击事件和文本框回车事件
     */
    private static void demoActionListener() {
        // 创建窗口
        JFrame frame = new JFrame("ActionListener 动作事件示例");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new FlowLayout());

        // 创建显示点击次数的标签
        JLabel countLabel = new JLabel("点击次数: 0");

        // 使用 int 数组存储计数器
        // 为什么不用普通 int 变量？因为 Lambda/匿名内部类中捕获局部变量要求变量是 final 或 effectively final
        // 使用数组可以绕过这个限制，实现计数器自增（数组引用本身是 final 的，但数组内容可修改）
        int[] count = {0};

        // --- 创建"点击我"按钮 ---
        JButton clickBtn = new JButton("点击我");

        // 为按钮添加动作事件监听器（匿名内部类方式）
        clickBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // 计数器自增
                count[0]++;

                // 更新标签显示的点击次数
                countLabel.setText("点击次数: " + count[0]);

                // 在控制台输出事件信息
                // getSource() 返回事件源对象（这里是 JButton）
                System.out.println("事件源: " + e.getSource().getClass().getSimpleName());

                // getActionCommand() 返回与事件关联的命令字符串
                // 对于 JButton，默认返回按钮上的文本
                System.out.println("动作命令: " + e.getActionCommand());
            }
        });

        // --- 创建"重置"按钮 ---
        JButton resetBtn = new JButton("重置");

        // 使用 Lambda 表达式添加监听器（更简洁的写法）
        resetBtn.addActionListener(e -> {
            // 重置计数器为 0
            count[0] = 0;

            // 更新标签显示
            countLabel.setText("点击次数: " + count[0]);
        });

        // --- 创建文本框（演示回车事件）---
        // new JTextField(15) 创建一个 15 列宽度的文本框
        JTextField inputField = new JTextField(15);

        // 为文本框添加动作事件监听器
        // 当用户在文本框中输入内容并按下回车键时，会触发此事件
        inputField.addActionListener(e -> {
            // 弹出消息对话框，显示用户输入的内容
            JOptionPane.showMessageDialog(frame, "文本框回车事件: " + inputField.getText());
        });

        // --- 将组件添加到窗口中 ---
        frame.add(clickBtn);
        frame.add(resetBtn);
        frame.add(countLabel);
        frame.add(new JLabel("输入文本后按回车:"));
        frame.add(inputField);

        // 窗口居中显示
        frame.setLocationRelativeTo(null);

        // 显示窗口
        frame.setVisible(true);
    }

    /**
     * 示例 2：键盘事件监听器演示
     * 说明：演示 KeyListener 的三个方法
     *       包括 keyTyped、keyPressed、keyReleased 的区别
     *       以及如何使用方向键控制图形移动
     */
    private static void demoKeyListener() {
        // 创建窗口
        JFrame frame = new JFrame("KeyListener 键盘事件示例");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new BorderLayout());

        // --- 创建信息显示区域 ---
        // 创建一个多行文本框，用于显示键盘事件信息
        JTextArea infoArea = new JTextArea();

        // 设置为不可编辑（用户无法手动修改内容）
        infoArea.setEditable(false);

        // 设置等宽字体，方便对齐显示信息
        infoArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        // --- 创建绘图面板 ---
        // 创建一个面板，用于显示红点并接收键盘事件
        JPanel drawPanel = new JPanel();

        // 设置面板可以获取焦点
        // 注意：容器（如 JPanel）默认不能获取焦点，必须设为 true 才能接收键盘事件
        drawPanel.setFocusable(true);

        // 设置面板背景为白色
        drawPanel.setBackground(Color.WHITE);

        // 使用 int 数组存储红点的位置
        // 初始位置在面板中间（约 200, 150）
        int[] posX = {200};
        int[] posY = {150};

        // --- 为面板添加键盘事件监听器 ---
        drawPanel.addKeyListener(new KeyListener() {
            /**
             * keyTyped：当键被键入时调用（按下并释放产生字符的键）
             * 注意：功能键（如方向键、Shift、Ctrl）不会触发此方法
             */
            @Override
            public void keyTyped(KeyEvent e) {
                // getKeyChar() 返回按键对应的字符
                // 例如：按 'a' 返回 'a'，按 'A' 返回 'A'
                infoArea.setText("keyTyped - 字符: '" + e.getKeyChar() + "'\n" + infoArea.getText());
            }

            /**
             * keyPressed：当键被按下时调用（手指按下键，无论是否松开）
             * 所有按键（包括功能键）都会触发此方法
             */
            @Override
            public void keyPressed(KeyEvent e) {
                // 拼接键盘信息字符串
                StringBuilder sb = new StringBuilder();

                // getKeyCode() 返回按键的键码（整数）
                sb.append("keyPressed - 键码: ").append(e.getKeyCode());

                // KeyEvent.getKeyText() 将键码转换为可读的文本描述
                // 例如：VK_UP -> "Up"，VK_A -> "A"
                sb.append(", 键名: ").append(KeyEvent.getKeyText(e.getKeyCode()));

                // 获取按键对应的字符（功能键返回空字符）
                sb.append(", 字符: '").append(e.getKeyChar()).append("'");

                // 检查修饰键状态
                if (e.isShiftDown()) sb.append(" [Shift]");    // Shift 键是否按下
                if (e.isControlDown()) sb.append(" [Ctrl]");   // Ctrl 键是否按下
                if (e.isAltDown()) sb.append(" [Alt]");        // Alt 键是否按下

                // 更新信息显示区域（新信息显示在最上方）
                infoArea.setText(sb.toString() + "\n" + infoArea.getText());

                // --- 处理方向键移动红点 ---
                int step = 10;  // 每次移动 10 像素

                // 上方向键：y 坐标减小（不能超过 0）
                if (e.getKeyCode() == KeyEvent.VK_UP) posY[0] = Math.max(0, posY[0] - step);

                // 下方向键：y 坐标增大（不能超过面板高度 - 10）
                if (e.getKeyCode() == KeyEvent.VK_DOWN) posY[0] = Math.min(drawPanel.getHeight() - 10, posY[0] + step);

                // 左方向键：x 坐标减小（不能超过 0）
                if (e.getKeyCode() == KeyEvent.VK_LEFT) posX[0] = Math.max(0, posX[0] - step);

                // 右方向键：x 坐标增大（不能超过面板宽度 - 10）
                if (e.getKeyCode() == KeyEvent.VK_RIGHT) posX[0] = Math.min(drawPanel.getWidth() - 10, posX[0] + step);

                // 请求重新绘制面板
                // repaint() 会触发 paintComponent() 方法，用新坐标绘制红点
                drawPanel.repaint();
            }

            /**
             * keyReleased：当键被释放时调用（手指从按下的键上松开）
             */
            @Override
            public void keyReleased(KeyEvent e) {
                // 显示释放的键名
                infoArea.setText("keyReleased - 键名: " + KeyEvent.getKeyText(e.getKeyCode()) + "\n" + infoArea.getText());
            }
        });

        // --- 创建自定义绘图组件 ---
        // addNotify() 确保组件已添加到容器并完成初始化
        drawPanel.addNotify();

        // 创建一个匿名 JComponent 子类，用于绘制红点
        drawPanel.add(new JComponent() {
            @Override
            protected void paintComponent(Graphics g) {
                // 调用父类方法，清空面板背景
                super.paintComponent(g);

                // 设置绘图颜色为红色
                g.setColor(Color.RED);

                // 绘制实心圆形（红点）
                // fillOval(x, y, width, height)：在指定位置绘制椭圆
                // 当 width == height 时，绘制出来是正圆形
                g.fillOval(posX[0], posY[0], 10, 10);
            }
        });

        // --- 创建提示标签 ---
        JLabel hintLabel = new JLabel("点击下方区域后使用方向键移动红点，按其他键查看键盘信息");

        // --- 将组件添加到窗口中 ---
        // 提示标签放在北边（上方）
        frame.add(hintLabel, BorderLayout.NORTH);

        // 信息显示区域放在东边（右侧），并包裹在滚动面板中
        frame.add(new JScrollPane(infoArea), BorderLayout.EAST);

        // 绘图面板放在中间
        frame.add(drawPanel, BorderLayout.CENTER);

        // 窗口居中显示
        frame.setLocationRelativeTo(null);

        // 显示窗口
        frame.setVisible(true);

        // 请求绘图面板获取焦点
        // 使用 SwingUtilities.invokeLater 确保在 EDT 上执行
        // requestFocusInWindow() 让面板获得键盘焦点，才能接收键盘事件
        SwingUtilities.invokeLater(drawPanel::requestFocusInWindow);
    }

    /**
     * 示例 3：鼠标事件监听器演示
     * 说明：演示 MouseListener 和 MouseMotionListener 的用法
     *       包括鼠标点击、按下、松开、进入、离开、拖动、移动等事件
     */
    private static void demoMouseListener() {
        // 创建窗口
        JFrame frame = new JFrame("MouseListener 鼠标事件示例");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new BorderLayout());

        // --- 创建状态栏标签 ---
        // 用于实时显示鼠标位置
        JLabel statusLabel = new JLabel("鼠标位置: (0, 0) | 在面板内操作鼠标");

        // 设置标签四周留白 5 像素
        statusLabel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        // --- 创建鼠标操作面板 ---
        JPanel mousePanel = new JPanel();

        // 设置面板背景为浅灰色
        mousePanel.setBackground(Color.LIGHT_GRAY);

        // --- 创建信息显示区域 ---
        JTextArea infoArea = new JTextArea(8, 30);
        infoArea.setEditable(false);
        infoArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

        // --- 为面板添加鼠标监听器 ---
        mousePanel.addMouseListener(new MouseListener() {
            /**
             * mouseClicked：当鼠标点击时调用（按下并释放在同一位置）
             */
            @Override
            public void mouseClicked(MouseEvent e) {
                // 获取鼠标按键名称（左键/中键/右键）
                String buttonName = getButtonName(e.getButton());

                // getClickCount() 返回点击次数（1=单击，2=双击，3=三击）
                infoArea.setText("mouseClicked - " + buttonName + " 点击次数: " + e.getClickCount() + " 位置: (" + e.getX() + ", " + e.getY() + ")\n" + infoArea.getText());
            }

            /**
             * mousePressed：当鼠标按下时调用（手指按下，未松开）
             */
            @Override
            public void mousePressed(MouseEvent e) {
                String buttonName = getButtonName(e.getButton());
                infoArea.setText("mousePressed - " + buttonName + " 位置: (" + e.getX() + ", " + e.getY() + ")\n" + infoArea.getText());
            }

            /**
             * mouseReleased：当鼠标松开时调用（手指从按下的键上松开）
             */
            @Override
            public void mouseReleased(MouseEvent e) {
                String buttonName = getButtonName(e.getButton());
                infoArea.setText("mouseReleased - " + buttonName + " 位置: (" + e.getX() + ", " + e.getY() + ")\n" + infoArea.getText());
            }

            /**
             * mouseEntered：当鼠标进入组件区域时调用
             */
            @Override
            public void mouseEntered(MouseEvent e) {
                infoArea.setText("mouseEntered - 鼠标进入面板\n" + infoArea.getText());
            }

            /**
             * mouseExited：当鼠标离开组件区域时调用
             */
            @Override
            public void mouseExited(MouseEvent e) {
                infoArea.setText("mouseExited - 鼠标离开面板\n" + infoArea.getText());
            }
        });

        // --- 为面板添加鼠标移动监听器 ---
        mousePanel.addMouseMotionListener(new MouseMotionListener() {
            /**
             * mouseDragged：当鼠标拖动时调用（按下按钮并移动）
             */
            @Override
            public void mouseDragged(MouseEvent e) {
                // 更新状态栏，显示拖动位置
                statusLabel.setText("鼠标拖动: (" + e.getX() + ", " + e.getY() + ")");
            }

            /**
             * mouseMoved：当鼠标移动时调用（不按下任何按钮）
             */
            @Override
            public void mouseMoved(MouseEvent e) {
                // 更新状态栏，显示鼠标位置
                statusLabel.setText("鼠标位置: (" + e.getX() + ", " + e.getY() + ")");
            }
        });

        // --- 将组件添加到窗口中 ---
        // 状态栏放在北边（上方）
        frame.add(statusLabel, BorderLayout.NORTH);

        // 鼠标操作面板放在中间
        frame.add(mousePanel, BorderLayout.CENTER);

        // 信息显示区域放在南边（下方），并包裹在滚动面板中
        frame.add(new JScrollPane(infoArea), BorderLayout.SOUTH);

        // 窗口居中显示
        frame.setLocationRelativeTo(null);

        // 显示窗口
        frame.setVisible(true);
    }

    /**
     * 辅助方法：将鼠标按键值转换为名称
     * @param button 鼠标按键值（MouseEvent.BUTTON1/BUTTON2/BUTTON3）
     * @return 按钮名称（左键/中键/右键/未知）
     */
    private static String getButtonName(int button) {
        switch (button) {
            case MouseEvent.BUTTON1: return "左键";
            case MouseEvent.BUTTON2: return "中键";
            case MouseEvent.BUTTON3: return "右键";
            default: return "未知键(" + button + ")";
        }
    }

    /**
     * 示例 4：窗体事件监听器演示
     * 说明：演示 WindowAdapter 的用法
     *       包括窗体打开、关闭、最小化、恢复、激活、失活等生命周期事件
     */
    private static void demoWindowListener() {
        // 创建窗口
        JFrame frame = new JFrame("WindowListener 窗体事件示例");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new BorderLayout());

        // --- 创建信息显示区域 ---
        JTextArea infoArea = new JTextArea();
        infoArea.setEditable(false);
        infoArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        // --- 为窗体添加窗体事件监听器 ---
        // 使用 WindowAdapter 而不是 WindowListener
        // WindowAdapter 是适配器类，实现了 WindowListener 的所有方法（方法体为空）
        // 这样我们只需重写需要的方法，而不必实现所有 7 个方法
        frame.addWindowListener(new WindowAdapter() {
            /**
             * windowOpened：窗体首次打开并显示时调用（只调用一次）
             */
            @Override
            public void windowOpened(WindowEvent e) {
                infoArea.append("windowOpened - 窗体已打开\n");
            }

            /**
             * windowClosing：用户点击关闭按钮时调用（窗体正在关闭过程中）
             * 这是最常见的窗体事件，通常在这里执行保存数据、确认退出等操作
             */
            @Override
            public void windowClosing(WindowEvent e) {
                infoArea.append("windowClosing - 窗体正在关闭\n");
                System.out.println("窗体正在关闭...");
            }

            /**
             * windowClosed：窗体完全关闭后调用（setDefaultCloseOperation 执行完毕后）
             */
            @Override
            public void windowClosed(WindowEvent e) {
                System.out.println("窗体已关闭");
            }

            /**
             * windowIconified：窗体最小化时调用
             */
            @Override
            public void windowIconified(WindowEvent e) {
                infoArea.append("windowIconified - 窗体已最小化\n");
            }

            /**
             * windowDeiconified：窗体从最小化恢复到正常状态时调用
             */
            @Override
            public void windowDeiconified(WindowEvent e) {
                infoArea.append("windowDeiconified - 窗体已恢复\n");
            }

            /**
             * windowActivated：窗体被激活时调用（获得焦点，成为当前活动窗口）
             */
            @Override
            public void windowActivated(WindowEvent e) {
                infoArea.append("windowActivated - 窗体已激活\n");
            }

            /**
             * windowDeactivated：窗体失去激活时调用（失去焦点，不再是当前活动窗口）
             */
            @Override
            public void windowDeactivated(WindowEvent e) {
                infoArea.append("windowDeactivated - 窗体失去激活\n");
            }
        });

        // --- 创建提示标签 ---
        JLabel hintLabel = new JLabel("尝试最小化、切换窗口来观察窗体事件");
        hintLabel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        // --- 将组件添加到窗口中 ---
        frame.add(hintLabel, BorderLayout.NORTH);
        frame.add(new JScrollPane(infoArea), BorderLayout.CENTER);

        // 窗口居中显示
        frame.setLocationRelativeTo(null);

        // 显示窗口
        frame.setVisible(true);
    }
}
