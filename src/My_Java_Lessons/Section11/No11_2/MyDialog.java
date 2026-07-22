package My_Java_Lessons.Section11.No11_2;

import javax.swing.*;
import java.awt.*;

/**
 * JDialog 对话框示例：自定义对话框与主窗口的交互
 * <p>
 * 本例包含两个类：
 * - MyDialog：自定义模态对话框，继承自 JDialog
 * - MyFrame：主窗口，继承自 JFrame，包含一个按钮用于打开对话框
 * <p>
 * 演示要点：
 * 1. JDialog 模态对话框的创建（模态 = 打开后必须先关闭对话框才能回到主窗口）
 * 2. JDialog 与 JFrame 的父子关系（对话框需要指定所属的主窗口）
 * 3. 绝对布局（setLayout(null)）与边界布局（BorderLayout）的混用
 */

/**
 * 自定义模态对话框
 * 继承 JDialog，创建一个带标题的模态对话框
 * 模态对话框打开后，用户必须先关闭对话框才能操作主窗口
 */
class MyDialog extends JDialog {

    /**
     * 构造方法：创建模态对话框
     * @param frame 对话框的父窗口（MyFrame 对象），用于确定对话框的所有者和位置
     */
    public  MyDialog(MyFrame frame) {
        // 调用父类 JDialog 的构造方法
        // 参数1：父窗口（frame）
        // 参数2：对话框标题（"My Dialog"）
        // 参数3：是否为模态（true = 模态对话框，阻塞父窗口）
        super(frame, "My Dialog", true);

        // 获取对话框的内容面板
        Container container = getContentPane();

        // 添加一个标签到对话框中央
        container.add(new JLabel("This is a dialog"), BorderLayout.CENTER);

        // 设置对话框的位置和大小
        // setBounds(x, y, width, height)
        // x=120, y=120：对话框左上角在屏幕上的位置
        // width=400, height=300：对话框的宽度和高度
        setBounds(120, 120, 400, 300);
    }
}

/**
 * 自定义主窗口
 * 继承 JFrame，包含一个按钮，点击后打开模态对话框
 */
class MyFrame extends JFrame {

    /**
     * 构造方法：创建主窗口
     */
    public MyFrame() {
        // 获取主窗口的内容面板
        Container container = getContentPane();

        // ⚠️ 设置布局为 null（绝对布局/空布局）
        // 使用 null 布局时，每个组件必须手动调用 setBounds() 指定位置和大小
        // 这种方式不推荐，因为无法适应不同分辨率和窗口大小
        container.setLayout(null);

        // 创建按钮
        JButton button = new JButton("Click Me to Open a Dialog");

        // 手动设置按钮的位置和大小（因为使用了 null 布局）
        // setBounds(x, y, width, height)
        // x=10, y=10：按钮左上角在容器中的位置
        // width=300, height=50：按钮的宽度和高度
        button.setBounds(10, 10, 300, 50);

        // 为按钮添加点击事件监听器
        // Lambda 表达式 e -> { ... } 等价于 ActionListener 匿名内部类
        button.addActionListener(e -> {
            // 创建模态对话框，传入 this（当前 MyFrame 对象）作为父窗口
            MyDialog dialog = new MyDialog(this);

            // 显示对话框（模态对话框会阻塞当前线程，直到对话框关闭）
            dialog.setVisible(true);
        });

        // ⚠️ 注意：这里同时使用了 null 布局和 BorderLayout.CENTER
        // 当布局为 null 时，BorderLayout.CENTER 约束不会生效
        // 组件的位置和大小完全由 setBounds() 决定
        container.add(button, BorderLayout.CENTER);

        // ⚠️ 注意：这里又添加了一个标签到 BorderLayout.CENTER
        // 由于 Content Pane 默认使用 BorderLayout，同一区域只能放一个组件
        // 后添加的标签会覆盖先添加的按钮！
        // 但因为设置了 null 布局，BorderLayout 约束不生效，所以按钮不会被覆盖
        container.add(new JLabel("This is a frame"), BorderLayout.CENTER);

        // 设置内容面板背景色为白色
        container.setBackground(Color.WHITE);

        // 设置主窗口大小（宽度 800 像素，高度 600 像素）
        setSize(800, 600);

        // 设置关闭操作：关闭窗口时退出程序
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 设置窗口可见（必须在所有设置完成后调用）
        setVisible(true);
    }

    /**
     * 程序入口
     * 使用 SwingUtilities.invokeLater() 确保在 EDT 上创建 GUI
     */
    static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // 创建 MyFrame 对象，构造方法中会自动设置窗口属性并显示
            new MyFrame();
        });
    }
}