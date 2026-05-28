package Section11.No11_2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SectionEleven02 {
    /**
     * 11.2 常用窗体
     *
     * Swing中的窗体是GUI程序的基础，所有可视组件都需要放置在窗体中才能显示。Swing提供了多种窗体类型，
     * 其中最常用的是JFrame和JDialog。
     *
     *
     * ==============================================================================
     * 11.2.1 JFrame窗体
     * ==============================================================================
     *
     * JFrame窗体是一个容器，它是Swing程序中各个组件的载体，可以将JFrame看作是承载这些Swing组件的容器。在开发应用程序时，可以通过继承
     * javax.swing.JFrame类来创建一个自定义窗体。在这个窗体中添加组件，同时为组件设置事件。由于该窗体继承了JFrame类，所以它拥有"最大化""最小化"
     * "关闭"等按钮。下面将详细讲解JFrame窗体在java应用程序中的使用。
     *
     * JFrame是Swing中最常用的顶层容器，用于创建应用程序的主窗口。JFrame继承自java.awt.Frame类，
     * 是一个带有标题栏和边框的顶层窗口。
     *
     * JFrame常用构造方法：
     * | 构造方法                     | 功能描述                                     |
     * |------------------------------|----------------------------------------------|
     * | JFrame()                     | 创建一个初始不可见，无标题的窗口             |
     * | JFrame(String title)         | 创建一个初始不可见但有指定具体标题的窗口     |
     *
     * 创建一个窗体对象 代码如下：
     * JFrame frame = new JFrame();                     // 创建一个初始不可见，无标题的窗口
     * Container container = frame.getContentPane();    // 获取内容面板
     *
     * 添加、显示、删除一个按钮组件 代码如下：
     * JButton button = new JButton("Click Me");    // 创建一个按钮组件
     * container.add(button);                       // 添加按钮组件
     * 或
     * container.add(new JButton("Click Me"));
     *
     * button.setVisible(true);                     // 设置按钮可见
     * container.remove(button);                    // 删除按钮组件
     * 或
     * container.remove(new JButton("Click Me"));
     *
     * JFrame常用方法：
     * | 方法名                                           | 功能描述                           |
     * |--------------------------------------------------|------------------------------------|
     * | void setSize(int width, int height)              | 设置窗口大小                       |
     * | void setLocation(int x, int y)                   | 设置窗口位置                       |
     * | void setBounds(int x, int y, int w, int h)       | 同时设置位置和大小                 |
     * | void setVisible(boolean b)                       | 设置窗口是否可见                   |
     * | void setDefaultCloseOperation(int operation)     | 设置窗口关闭操作                   |
     * | void setTitle(String title)                      | 设置窗口标题                       |
     * | Container getContentPane()                       | 获取内容面板                       |
     * | void add(Component comp)                         | 添加组件到内容面板                 |
     * | void setLayout(LayoutManager manager)            | 设置布局管理器                     |
     * | void setResizable(boolean resizable)             | 设置窗口是否可调整大小             |
     * | void setLocationRelativeTo(Component c)          | 设置窗口相对于指定组件的位置       |
     *
     * setDefaultCloseOperation（JFrame窗体关闭的常用方式）的4个常量：
     * | 常量名                          | 值  | 功能描述                                 |
     * |---------------------------------|-----|------------------------------------------|
     * | EXIT_ON_CLOSE                   | 3   | 关闭窗口时退出程序                       |
     * | HIDE_ON_CLOSE (默认值)          | 1   | 关闭窗口时隐藏窗口                       |
     * | DISPOSE_ON_CLOSE                | 2   | 关闭窗口时释放窗口资源                   |
     * | DO_NOTHING_ON_CLOSE             | 0   | 关闭窗口时不执行任何操作                 |
     *
     * 注意事项：
     * - JFrame默认使用BorderLayout布局管理器
     * - JFrame默认大小为0x0，必须调用setSize()设置大小
     * - JFrame默认不可见，必须调用setVisible(true)才能显示
     * - JFrame默认关闭操作为HIDE_ON_CLOSE
     * - 向JFrame添加组件实际上是添加到JFrame的内容面板(Content Pane)上
     * - 应该在EDT上创建和操作Swing组件
     *
     *
     * ==============================================================================
     * 11.2.2 JDialog对话框窗体
     * ==============================================================================
     *
     * JDialog是Swing中的对话框窗口，用于显示临时窗口或与用户交互。JDialog继承自java.awt.Dialog类。
     *
     * 模态对话框(modal)和非模态对话框(modalless)：
     * - 模态对话框：打开后，用户必须先处理对话框才能回到父窗口，即对话框会阻塞父窗口
     * - 非模态对话框：打开后，用户可以在对话框和父窗口之间自由切换
     *
     * JDialog常用构造方法：
     * | 构造方法                                                        | 功能描述                               |
     * |-----------------------------------------------------------------|----------------------------------------|
     * | JDialog()                                                       | 创建无标题无所有者的对话框             |
     * | JDialog(Frame owner)                                            | 创建指定所有者的非模态对话框           |
     * | JDialog(Frame owner, boolean modal)                             | 创建指定所有者和模态的对话框           |
     * | JDialog(Frame owner, String title)                              | 创建指定所有者和标题的对话框           |
     * | JDialog(Frame owner, String title, boolean modal)               | 创建指定所有者、标题和模态的对话框     |
     *
     * JDialog常用方法：
     * | 方法名                                                | 功能描述                       |
     * |-------------------------------------------------------|--------------------------------|
     * | void setModal(boolean modal)                          | 设置是否为模态对话框           |
     * | void setModalityType(ModalityType type)               | 设置模态类型                   |
     * | boolean isModal()                                     | 判断是否为模态对话框           |
     *
     * ModalityType枚举值：
     * | 枚举值              | 功能描述                                   |
     * |---------------------|--------------------------------------------|
     * | MODELESS            | 非模态，不阻塞任何窗口                     |
     * | DOCUMENT_MODAL      | 文档模态，阻塞同一文档中的所有窗口         |
     * | APPLICATION_MODAL   | 应用程序模态，阻塞同一应用中的所有窗口     |
     * | TOOLKIT_MODAL       | 工具箱模态，阻塞同一工具箱中的所有窗口     |
     *
     *
     * ==============================================================================
     * 补充知识点：JFrame的Content Pane
     * ==============================================================================
     *
     * JFrame的Content Pane(内容面板)是JFrame中用于放置其他组件的容器。
     * - JFrame本身是一个顶层容器，不直接添加组件
     * - 组件应该添加到Content Pane上
     * - 获取Content Pane：Container contentPane = frame.getContentPane();
     * - 直接使用frame.add(comp)等同于frame.getContentPane().add(comp)
     * - Content Pane默认使用BorderLayout布局管理器
     * - 可以通过frame.setContentPane(container)替换Content Pane
     *
     *
     * ==============================================================================
     * 补充知识点：窗口居中显示
     * ==============================================================================
     *
     * 方法一：使用setLocationRelativeTo(null)
     *   frame.setLocationRelativeTo(null);
     *   - 传入null表示相对于屏幕居中
     *
     * 方法二：手动计算位置
     *   Toolkit toolkit = Toolkit.getDefaultToolkit();
     *   Dimension screenSize = toolkit.getScreenSize();
     *   int x = (screenSize.width - frame.getWidth()) / 2;
     *   int y = (screenSize.height - frame.getHeight()) / 2;
     *   frame.setLocation(x, y);
     *
     * 方法三：使用setBounds居中
     *   Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
     *   frame.setBounds((screenSize.width - 400) / 2, (screenSize.height - 300) / 2, 400, 300);
     *
     *
     * ==============================================================================
     * 补充知识点：JOptionPane快捷对话框（常用）
     * ==============================================================================
     *
     * JOptionPane提供了快速创建标准对话框的静态方法，无需手动创建JDialog：
     *
     * 1. showMessageDialog() - 消息提示对话框
     *    JOptionPane.showMessageDialog(parent, "操作成功！", "提示", JOptionPane.INFORMATION_MESSAGE);
     *
     * 2. showConfirmDialog() - 确认对话框
     *    int result = JOptionPane.showConfirmDialog(parent, "确定要删除吗？", "确认", JOptionPane.YES_NO_OPTION);
     *
     * 3. showInputDialog() - 输入对话框
     *    String input = JOptionPane.showInputDialog(parent, "请输入姓名：");
     *
     * 4. showOptionDialog() - 自定义选项对话框
     *    Object[] options = {"确定", "取消", "帮助"};
     *    int result = JOptionPane.showOptionDialog(parent, "请选择操作：", "选项",
     *        JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
     */

    public static void main(String[] args) {
        // ========================================================================
        // 示例 1：基本JFrame创建
        // 说明：演示如何创建一个最简单的窗口
        // ========================================================================
        System.out.println("===== 示例1：基本JFrame创建 =====");

        // SwingUtilities.invokeLater() 的作用：
        // Swing是单线程GUI框架，所有界面操作必须在"事件分发线程(EDT)"上执行
        // 这行代码就是告诉系统："请在专门负责GUI的线程上执行后面的代码"
        // 如果不这样做，界面可能会出现显示异常或卡顿
        SwingUtilities.invokeLater(() -> {
            // 第一步：创建窗口对象，并设置窗口标题栏显示的文字
            JFrame frame1 = new JFrame("基本JFrame窗口");

            // 第二步：设置窗口的大小（宽度400像素，高度300像素）
            frame1.setSize(400, 300);

            // 第三步：设置窗口在屏幕上的位置（距离屏幕左边100像素，距离屏幕上边100像素）
            frame1.setLocation(100, 100);

            // 第四步：设置点击窗口右上角关闭按钮时的行为
            // JFrame.EXIT_ON_CLOSE 表示：关闭窗口时，整个程序也一起退出
            frame1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            // 第五步：创建一个标签组件（相当于一个显示文字的控件）
            // SwingConstants.CENTER 表示让标签内的文字居中显示
            JLabel label = new JLabel("这是一个基本的JFrame窗口", SwingConstants.CENTER);

            // 第六步：将标签添加到窗口中
            // 注意：实际上是添加到窗口的"内容面板"上，但frame.add()会自动处理
            frame1.add(label);

            // 第七步：让窗口显示出来
            // 窗口创建后默认是隐藏的，必须调用这个方法用户才能看到窗口
            frame1.setVisible(true);

            // ===== 以下是在控制台输出窗口的各种属性信息 =====
            System.out.println("窗口标题：" + frame1.getTitle());
            System.out.println("窗口位置：(" + frame1.getX() + ", " + frame1.getY() + ")");
            System.out.println("窗口大小：" + frame1.getWidth() + " x " + frame1.getHeight());
            System.out.println("默认关闭操作：" + frame1.getDefaultCloseOperation());
            System.out.println("是否可调整大小：" + frame1.isResizable());
        });

        // ========================================================================
        // 示例 2：JFrame居中显示
        // 说明：演示如何让窗口自动显示在屏幕正中央
        // ========================================================================
        System.out.println("\n===== 示例2：JFrame居中显示 =====");

        SwingUtilities.invokeLater(() -> {
            // 创建窗口并设置标题
            JFrame frame2 = new JFrame("居中显示的JFrame");

            // 设置窗口大小
            frame2.setSize(400, 300);

            // 让窗口相对于屏幕居中显示
            // 参数为 null 表示相对于整个屏幕居中，而不是相对于某个组件
            // 这个方法会自动计算窗口应该放在哪个位置才能居中
            frame2.setLocationRelativeTo(null);

            // 设置关闭行为：关闭窗口时释放资源，但不退出整个程序
            // 适用于有多个窗口的程序，关闭一个窗口不影响其他窗口
            frame2.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            // 获取当前屏幕的分辨率（宽度和高度）
            // Toolkit.getDefaultToolkit() 获取系统工具包
            // getScreenSize() 获取屏幕尺寸
            Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
            System.out.println("屏幕分辨率：" + screenSize.width + " x " + screenSize.height);
            System.out.println("窗口居中位置：(" + frame2.getX() + ", " + frame2.getY() + ")");

            // 创建标签并添加到窗口
            JLabel label = new JLabel("窗口已居中显示", SwingConstants.CENTER);
            frame2.add(label);

            // 显示窗口
            frame2.setVisible(true);
        });

        // ========================================================================
        // 示例 3：JFrame内容面板操作
        // 说明：演示JFrame的内容面板(Content Pane)的使用
        //       JFrame内部有一个"内容面板"，所有组件都是添加在这个面板上的
        // ========================================================================
        System.out.println("\n===== 示例3：JFrame内容面板操作 =====");

        SwingUtilities.invokeLater(() -> {
            // 创建窗口
            JFrame frame3 = new JFrame("Content Pane操作");
            frame3.setSize(400, 300);
            frame3.setLocationRelativeTo(null); // 居中显示
            frame3.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            // 获取窗口的内容面板
            // 内容面板是一个容器，可以设置背景色、布局等
            Container contentPane = frame3.getContentPane();
            System.out.println("Content Pane类型：" + contentPane.getClass().getName());
            System.out.println("Content Pane布局：" + contentPane.getLayout().getClass().getName());

            // 设置内容面板的背景颜色为浅灰色
            // 注意：如果直接在内容面板上添加组件，背景色可能被组件遮挡
            contentPane.setBackground(Color.LIGHT_GRAY);

            // 创建一个JPanel（面板组件）
            // JPanel也是一个容器，可以用来组织和排列其他组件
            JPanel panel = new JPanel();
            panel.setBackground(Color.WHITE); // 设置面板背景色为白色

            // 在面板中添加一个标签和一个按钮
            panel.add(new JLabel("这是JPanel中的标签"));
            panel.add(new JButton("按钮"));

            // 将JPanel添加到内容面板的"中间区域"(BorderLayout.CENTER)
            // JFrame默认使用BorderLayout布局，分为5个区域：上、下、左、右、中
            frame3.add(panel, BorderLayout.CENTER);

            // 在内容面板的"南边区域"(BorderLayout.SOUTH)添加一个标签
            // 这个标签会显示在窗口底部
            JLabel southLabel = new JLabel("这是Content Pane南边的标签", SwingConstants.CENTER);
            frame3.add(southLabel, BorderLayout.SOUTH);

            // 显示窗口
            frame3.setVisible(true);
        });

        // ========================================================================
        // 示例 4：JDialog对话框（模态与非模态）
        // 说明：演示两种对话框的区别
        //       模态对话框：打开后，必须先关闭它才能操作后面的父窗口
        //       非模态对话框：打开后，父窗口和对话框可以同时操作
        // ========================================================================
        System.out.println("\n===== 示例4：JDialog对话框 =====");

        SwingUtilities.invokeLater(() -> {
            // 创建一个父窗口
            JFrame parentFrame = new JFrame("JDialog父窗口");
            parentFrame.setSize(400, 300);
            parentFrame.setLocationRelativeTo(null);
            parentFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            // 创建一个面板，用来放置两个按钮
            JPanel panel = new JPanel();

            // 创建第一个按钮：打开模态对话框
            JButton btnModal = new JButton("打开模态对话框");

            // 创建第二个按钮：打开非模态对话框
            JButton btnNonModal = new JButton("打开非模态对话框");

            // 为第一个按钮添加点击事件
            // addActionListener() 的意思是：当用户点击这个按钮时，执行后面的代码
            btnModal.addActionListener(e -> {
                // 创建一个模态对话框
                // 参数说明：
                //   parentFrame：对话框的父窗口
                //   "模态对话框"：对话框标题栏显示的文字
                //   true：表示这是一个模态对话框（true=模态，false=非模态）
                JDialog modalDialog = new JDialog(parentFrame, "模态对话框", true);
                modalDialog.setSize(300, 200); // 设置对话框大小
                modalDialog.setLocationRelativeTo(parentFrame); // 相对于父窗口居中
                modalDialog.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // 关闭时释放资源

                // 在对话框中间添加一个标签
                JLabel label = new JLabel("这是一个模态对话框", SwingConstants.CENTER);
                modalDialog.add(label, BorderLayout.CENTER);

                // 在对话框底部添加一个关闭按钮
                JButton btnClose = new JButton("关闭");
                // 点击关闭按钮时，调用 dispose() 方法关闭对话框
                // dispose() 的作用是：关闭对话框并释放其占用的系统资源
                btnClose.addActionListener(ev -> modalDialog.dispose());
                modalDialog.add(btnClose, BorderLayout.SOUTH);

                // 显示对话框
                // 对于模态对话框，这行代码会"阻塞"，直到对话框关闭才会继续执行后面的代码
                modalDialog.setVisible(true);

                // 这行代码只有在对话框关闭后才会执行
                System.out.println("模态对话框已关闭");
            });

            // 为第二个按钮添加点击事件（非模态对话框）
            btnNonModal.addActionListener(e -> {
                // 创建一个非模态对话框
                // 注意第三个参数是 false，表示非模态
                JDialog nonModalDialog = new JDialog(parentFrame, "非模态对话框", false);
                nonModalDialog.setSize(300, 200);
                nonModalDialog.setLocationRelativeTo(parentFrame);
                nonModalDialog.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

                JLabel label = new JLabel("这是一个非模态对话框", SwingConstants.CENTER);
                nonModalDialog.add(label, BorderLayout.CENTER);

                JButton btnClose = new JButton("关闭");
                btnClose.addActionListener(ev -> nonModalDialog.dispose());
                nonModalDialog.add(btnClose, BorderLayout.SOUTH);

                // 显示非模态对话框
                // 对于非模态对话框，这行代码不会阻塞，后面的代码会立即执行
                nonModalDialog.setVisible(true);

                // 这行代码会立即执行，不会等待对话框关闭
                System.out.println("非模态对话框已打开");
            });

            // 将两个按钮添加到面板中
            panel.add(btnModal);
            panel.add(btnNonModal);

            // 将面板添加到父窗口中
            parentFrame.add(panel);

            // 显示父窗口
            parentFrame.setVisible(true);

            // 在控制台输出关闭操作的常量值
            System.out.println("setDefaultCloseOperation常量说明：");
            System.out.println("  EXIT_ON_CLOSE = " + JFrame.EXIT_ON_CLOSE);
            System.out.println("  HIDE_ON_CLOSE = " + JFrame.HIDE_ON_CLOSE);
            System.out.println("  DISPOSE_ON_CLOSE = " + JFrame.DISPOSE_ON_CLOSE);
            System.out.println("  DO_NOTHING_ON_CLOSE = " + JFrame.DO_NOTHING_ON_CLOSE);

            // 输出模态类型的枚举值
            System.out.println("\nModalityType枚举值：");
            for (Dialog.ModalityType type : Dialog.ModalityType.values()) {
                System.out.println("  " + type.name() + " = " + type.ordinal());
            }
        });

        // ========================================================================
        // 示例 5：JOptionPane快捷对话框
        // 说明：演示使用JOptionPane快速创建标准对话框
        //       这是实际开发中最常用的对话框创建方式，比JDialog简单得多
        // ========================================================================
        System.out.println("\n===== 示例5：JOptionPane快捷对话框 =====");

        SwingUtilities.invokeLater(() -> {
            // 创建一个父窗口
            JFrame frame = new JFrame("JOptionPane演示");
            frame.setSize(400, 300);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            // 创建一个面板，使用GridLayout布局（网格布局）
            // new GridLayout(4, 1, 10, 10) 表示：4行1列，水平间距10像素，垂直间距10像素
            // 这样按钮会自动排列成4行1列，按钮之间有10像素的间距
            JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));

            // --- 按钮1：消息提示对话框 ---
            // 用途：显示一条信息，用户只能点"确定"关闭
            JButton btnMessage = new JButton("消息对话框");
            btnMessage.addActionListener(e -> {
                // showMessageDialog() 的参数说明：
                //   第1个参数：父窗口（对话框会显示在父窗口上方）
                //   第2个参数：要显示的消息内容
                //   第3个参数：对话框标题
                //   第4个参数：图标类型（INFORMATION_MESSAGE=信息图标）
                JOptionPane.showMessageDialog(frame,
                        "操作成功！", "提示",
                        JOptionPane.INFORMATION_MESSAGE);
            });
            panel.add(btnMessage);

            // --- 按钮2：确认对话框 ---
            // 用途：让用户选择"是"或"否"，程序可以根据选择执行不同逻辑
            JButton btnConfirm = new JButton("确认对话框");
            btnConfirm.addActionListener(e -> {
                // showConfirmDialog() 的参数说明：
                //   第1个参数：父窗口
                //   第2个参数：提示消息
                //   第3个参数：对话框标题
                //   第4个参数：按钮选项（YES_NO_OPTION=显示"是"和"否"按钮）
                // 返回值：用户点击的按钮（YES_OPTION=是，NO_OPTION=否，CANCEL_OPTION=取消）
                int result = JOptionPane.showConfirmDialog(frame,
                        "确定要删除吗？", "确认",
                        JOptionPane.YES_NO_OPTION);

                // 根据用户的选择执行不同的操作
                if (result == JOptionPane.YES_OPTION) {
                    System.out.println("用户选择了：是");
                } else {
                    System.out.println("用户选择了：否");
                }
            });
            panel.add(btnConfirm);

            // --- 按钮3：输入对话框 ---
            // 用途：让用户输入一段文字，程序可以获取用户输入的内容
            JButton btnInput = new JButton("输入对话框");
            btnInput.addActionListener(e -> {
                // showInputDialog() 的参数说明：
                //   第1个参数：父窗口
                //   第2个参数：提示用户输入的文字
                // 返回值：用户输入的字符串（如果用户点"取消"则返回null）
                String input = JOptionPane.showInputDialog(frame,
                        "请输入姓名：");
                System.out.println("用户输入：" + input);
            });
            panel.add(btnInput);

            // --- 按钮4：自定义选项对话框 ---
            // 用途：自定义按钮的文本和数量，给用户更多选择
            JButton btnOption = new JButton("选项对话框");
            btnOption.addActionListener(e -> {
                // 定义按钮数组，这里定义3个按钮
                Object[] options = {"确定", "取消", "帮助"};

                // showOptionDialog() 的参数说明：
                //   第1个参数：父窗口
                //   第2个参数：提示消息
                //   第3个参数：对话框标题
                //   第4个参数：选项类型（DEFAULT_OPTION=自定义选项）
                //   第5个参数：图标类型（QUESTION_MESSAGE=问号图标）
                //   第6个参数：自定义图标（null表示使用默认图标）
                //   第7个参数：按钮数组（自定义的按钮文本）
                //   第8个参数：默认选中的按钮（options[0]="确定"）
                // 返回值：用户点击的按钮在数组中的索引（0=确定，1=取消，2=帮助）
                int result = JOptionPane.showOptionDialog(frame,
                        "请选择操作：", "选项",
                        JOptionPane.DEFAULT_OPTION,
                        JOptionPane.QUESTION_MESSAGE,
                        null, options, options[0]);
                System.out.println("用户选择索引：" + result);
            });
            panel.add(btnOption);

            // 将面板添加到窗口中
            frame.add(panel);

            // 显示窗口
            frame.setVisible(true);
        });
    }
}
