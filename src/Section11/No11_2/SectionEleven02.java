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
     * JFrame是Swing中最常用的顶层容器，用于创建应用程序的主窗口。JFrame继承自java.awt.Frame类，
     * 是一个带有标题栏和边框的顶层窗口。
     *
     * JFrame常用构造方法：
     * | 构造方法                  | 功能描述                     |
     * |---------------------------|------------------------------|
     * | JFrame()                  | 创建一个无标题的窗口         |
     * | JFrame(String title)      | 创建一个指定标题的窗口       |
     *
     * JFrame常用方法：
     * | 方法名                                    | 功能描述                           |
     * |-------------------------------------------|------------------------------------|
     * | void setSize(int width, int height)       | 设置窗口大小                       |
     * | void setLocation(int x, int y)            | 设置窗口位置                       |
     * | void setBounds(int x, int y, int w, int h)| 同时设置位置和大小                 |
     * | void setVisible(boolean b)                | 设置窗口是否可见                   |
     * | void setDefaultCloseOperation(int operation)| 设置窗口关闭操作                 |
     * | void setTitle(String title)               | 设置窗口标题                       |
     * | Container getContentPane()                | 获取内容面板                       |
     * | void add(Component comp)                  | 添加组件到内容面板                 |
     * | void setLayout(LayoutManager manager)     | 设置布局管理器                     |
     * | void setResizable(boolean resizable)      | 设置窗口是否可调整大小             |
     * | void setLocationRelativeTo(Component c)   | 设置窗口相对于指定组件的位置       |
     *
     * setDefaultCloseOperation的4个常量：
     * | 常量名                           | 功能描述                                   |
     * |----------------------------------|--------------------------------------------|
     * | EXIT_ON_CLOSE (值为3)            | 关闭窗口时退出程序                         |
     * | HIDE_ON_CLOSE (值为1，默认值)     | 关闭窗口时隐藏窗口                         |
     * | DISPOSE_ON_CLOSE (值为2)          | 关闭窗口时释放窗口资源                     |
     * | DO_NOTHING_ON_CLOSE (值为0)       | 关闭窗口时不执行任何操作                   |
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
     * | 构造方法                                      | 功能描述                         |
     * |-----------------------------------------------|----------------------------------|
     * | JDialog()                                     | 创建无标题无所有者的对话框       |
     * | JDialog(Frame owner)                          | 创建指定所有者的非模态对话框     |
     * | JDialog(Frame owner, boolean modal)           | 创建指定所有者和模态的对话框     |
     * | JDialog(Frame owner, String title)            | 创建指定所有者和标题的对话框     |
     * | JDialog(Frame owner, String title, boolean modal)| 创建指定所有者、标题和模态的对话框|
     *
     * JDialog常用方法：
     * | 方法名                            | 功能描述                       |
     * |-----------------------------------|--------------------------------|
     * | void setModal(boolean modal)      | 设置是否为模态对话框           |
     * | void setModalityType(ModalityType type)| 设置模态类型              |
     * | boolean isModal()                 | 判断是否为模态对话框           |
     *
     * ModalityType枚举值：
     * | 枚举值             | 功能描述                                   |
     * |--------------------|--------------------------------------------|
     * | MODELESS           | 非模态，不阻塞任何窗口                     |
     * | DOCUMENT_MODAL     | 文档模态，阻塞同一文档中的所有窗口         |
     * | APPLICATION_MODAL  | 应用程序模态，阻塞同一应用中的所有窗口     |
     * | TOOLKIT_MODAL      | 工具箱模态，阻塞同一工具箱中的所有窗口     |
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
     */

    public static void main(String[] args) {
        System.out.println("===== 示例1：基本JFrame创建 =====");

        SwingUtilities.invokeLater(() -> {
            JFrame frame1 = new JFrame("基本JFrame窗口");
            frame1.setSize(400, 300);
            frame1.setLocation(100, 100);
            frame1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JLabel label = new JLabel("这是一个基本的JFrame窗口", SwingConstants.CENTER);
            frame1.add(label);

            frame1.setVisible(true);

            System.out.println("窗口标题：" + frame1.getTitle());
            System.out.println("窗口位置：(" + frame1.getX() + ", " + frame1.getY() + ")");
            System.out.println("窗口大小：" + frame1.getWidth() + " x " + frame1.getHeight());
            System.out.println("默认关闭操作：" + frame1.getDefaultCloseOperation());
            System.out.println("是否可调整大小：" + frame1.isResizable());
        });

        System.out.println("\n===== 示例2：JFrame居中显示 =====");

        SwingUtilities.invokeLater(() -> {
            JFrame frame2 = new JFrame("居中显示的JFrame");
            frame2.setSize(400, 300);
            frame2.setLocationRelativeTo(null);
            frame2.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
            System.out.println("屏幕分辨率：" + screenSize.width + " x " + screenSize.height);
            System.out.println("窗口居中位置：(" + frame2.getX() + ", " + frame2.getY() + ")");

            JLabel label = new JLabel("窗口已居中显示", SwingConstants.CENTER);
            frame2.add(label);

            frame2.setVisible(true);
        });

        System.out.println("\n===== 示例3：JFrame内容面板操作 =====");

        SwingUtilities.invokeLater(() -> {
            JFrame frame3 = new JFrame("Content Pane操作");
            frame3.setSize(400, 300);
            frame3.setLocationRelativeTo(null);
            frame3.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            Container contentPane = frame3.getContentPane();
            System.out.println("Content Pane类型：" + contentPane.getClass().getName());
            System.out.println("Content Pane布局：" + contentPane.getLayout().getClass().getName());

            contentPane.setBackground(Color.LIGHT_GRAY);

            JPanel panel = new JPanel();
            panel.setBackground(Color.WHITE);
            panel.add(new JLabel("这是JPanel中的标签"));
            panel.add(new JButton("按钮"));

            frame3.add(panel, BorderLayout.CENTER);

            JLabel southLabel = new JLabel("这是Content Pane南边的标签", SwingConstants.CENTER);
            frame3.add(southLabel, BorderLayout.SOUTH);

            frame3.setVisible(true);
        });

        System.out.println("\n===== 示例4：JDialog对话框 =====");

        SwingUtilities.invokeLater(() -> {
            JFrame parentFrame = new JFrame("JDialog父窗口");
            parentFrame.setSize(400, 300);
            parentFrame.setLocationRelativeTo(null);
            parentFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JPanel panel = new JPanel();
            JButton btnModal = new JButton("打开模态对话框");
            JButton btnNonModal = new JButton("打开非模态对话框");

            btnModal.addActionListener(e -> {
                JDialog modalDialog = new JDialog(parentFrame, "模态对话框", true);
                modalDialog.setSize(300, 200);
                modalDialog.setLocationRelativeTo(parentFrame);
                modalDialog.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

                JLabel label = new JLabel("这是一个模态对话框", SwingConstants.CENTER);
                modalDialog.add(label, BorderLayout.CENTER);

                JButton btnClose = new JButton("关闭");
                btnClose.addActionListener(ev -> modalDialog.dispose());
                modalDialog.add(btnClose, BorderLayout.SOUTH);

                modalDialog.setVisible(true);
                System.out.println("模态对话框已关闭");
            });

            btnNonModal.addActionListener(e -> {
                JDialog nonModalDialog = new JDialog(parentFrame, "非模态对话框", false);
                nonModalDialog.setSize(300, 200);
                nonModalDialog.setLocationRelativeTo(parentFrame);
                nonModalDialog.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

                JLabel label = new JLabel("这是一个非模态对话框", SwingConstants.CENTER);
                nonModalDialog.add(label, BorderLayout.CENTER);

                JButton btnClose = new JButton("关闭");
                btnClose.addActionListener(ev -> nonModalDialog.dispose());
                nonModalDialog.add(btnClose, BorderLayout.SOUTH);

                nonModalDialog.setVisible(true);
                System.out.println("非模态对话框已打开");
            });

            panel.add(btnModal);
            panel.add(btnNonModal);
            parentFrame.add(panel);
            parentFrame.setVisible(true);

            System.out.println("setDefaultCloseOperation常量说明：");
            System.out.println("  EXIT_ON_CLOSE = " + JFrame.EXIT_ON_CLOSE);
            System.out.println("  HIDE_ON_CLOSE = " + JFrame.HIDE_ON_CLOSE);
            System.out.println("  DISPOSE_ON_CLOSE = " + JFrame.DISPOSE_ON_CLOSE);
            System.out.println("  DO_NOTHING_ON_CLOSE = " + JFrame.DO_NOTHING_ON_CLOSE);

            System.out.println("\nModalityType枚举值：");
            for (Dialog.ModalityType type : Dialog.ModalityType.values()) {
                System.out.println("  " + type.name() + " = " + type.ordinal());
            }
        });
    }
}
