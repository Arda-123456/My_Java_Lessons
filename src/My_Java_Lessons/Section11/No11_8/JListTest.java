package My_Java_Lessons.Section11.No11_8;

import javax.swing.*;
import java.awt.*;

/**
 * JList 列表框测试
 * 演示如何使用 JList 创建列表组件，
 * 搭配 JScrollPane 实现滚动功能，并获取用户选择的列表项。
 */
public class JListTest extends JFrame {
    public JListTest() {
        // 获取内容面板容器
        Container c = getContentPane();
        // 使用空布局，支持绝对定位
        c.setLayout(null);

        // 创建列表选项数据
        String[] options = {"Item 1", "Item 2", "Item 3", "Item 4", "Item 5"};
        // 创建列表组件，传入选项数据
        JList<String> jl = new JList<>(options);
        // 设置列表字体
        jl.setFont(new Font("微软雅黑", Font.PLAIN, 14));

        // 将列表放入滚动面板中，支持滚动浏览
        JScrollPane js = new JScrollPane(jl);
        // 设置滚动面板位置和大小：x=20, y=20, 宽=130, 高=150
        js.setBounds(20, 20, 130, 150);
        c.add(js);

        // 创建多行文本区域，用于显示选中的列表项
        JTextArea textArea = new JTextArea();
        // 设置文本区域字体
        textArea.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        // 设置文本区域不可编辑（仅用于显示）
        textArea.setEditable(false);
        // 将文本区域放入滚动面板中
        JScrollPane sp = new JScrollPane(textArea);
        // 设置文本区域滚动面板位置和大小
        sp.setBounds(170, 20, 180, 120);
        c.add(sp);

        // 创建选择按钮
        JButton button = new JButton("选择");
        // 设置按钮字体
        button.setFont(new Font("微软雅黑", Font.PLAIN, 12));
        // 设置按钮位置和大小
        button.setBounds(170, 150, 80, 30);
        // 添加点击事件监听器：将选中的列表项显示在文本区域中
        button.addActionListener(e -> {
            // 获取列表选中的值
            String selectedValue = jl.getSelectedValue();
            if (selectedValue != null) {
                textArea.setText("你选择了: " + selectedValue + "\n\n");
                // 遍历并显示所有选项及是否选中
                textArea.append("--- 所有选项 ---\n");
                for (int i = 0; i < options.length; i++) {
                    String mark = jl.isSelectedIndex(i) ? "  [" + options[i] + "] (selected)" : "  " + options[i];
                    textArea.append(mark + "\n");
                }
            } else {
                textArea.setText("请先选择一个列表项！");
            }
        });
        c.add(button);

        // 设置窗口标题
        setTitle("JList 列表框测试");
        // 设置窗口大小
        setSize(400, 250);
        // 设置窗口关闭时退出程序
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // 设置窗口居中显示
        setLocationRelativeTo(null);
        // 显示窗口
        setVisible(true);
    }

    /**
     * 程序入口
     * 使用 SwingUtilities.invokeLater 确保 GUI 创建和更新在事件分发线程(EDT)中执行
     *
     * @param args 命令行参数
     */
    static void main(String[] args) {
        SwingUtilities.invokeLater(JListTest::new);
    }
}