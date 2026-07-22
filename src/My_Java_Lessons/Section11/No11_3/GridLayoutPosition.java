package My_Java_Lessons.Section11.No11_3;

import javax.swing.*;
import java.awt.*;

/**
 * GridLayout 布局管理器示例
 * 演示如何使用 GridLayout 将容器划分为固定行列的网格，
 * 每个网格大小相同，组件按添加顺序从左到右、从上到下填充。
 */
public class GridLayoutPosition extends JFrame {
    /**
     * 构造函数：初始化窗口及布局
     */
    public GridLayoutPosition() {
        // 获取内容面板容器
        Container container = getContentPane();

        // 设置网格布局：7行3列，水平和垂直间距均为5像素
        setLayout(new GridLayout(7, 3, 5, 5));

        // 添加21个按钮到容器中，按网格顺序排列
        for (int i = 0; i <= 20; i++) {
            container.add(new JButton("Button " + i));
        }

        // 设置窗口大小
        setSize(500, 300);
        // 设置窗口标题
        setTitle("GridLayout Position");
        // 显示窗口
        setVisible(true);
        // 设置窗口关闭时退出程序
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /**
     * 程序入口
     * 使用 SwingUtilities.invokeLater 确保 GUI 创建和更新在事件分发线程(EDT)中执行
     *
     * @param args 命令行参数
     */
    static void main(String[] args) {
        SwingUtilities.invokeLater(GridLayoutPosition::new);
    }
}
