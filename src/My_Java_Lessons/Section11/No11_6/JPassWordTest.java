package My_Java_Lessons.Section11.No11_6;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * JPasswordField 密码框测试
 * 演示如何使用 JPasswordField 创建密码输入框，
 * 模拟一个简单的用户登录界面。
 */
public class JPassWordTest extends JFrame {
    /**
     * 构造函数：初始化登录窗口
     */
    public JPassWordTest() {
        // 设置窗口标题
        setTitle("用户登录");
        // 设置窗口大小
        setSize(350, 200);
        // 设置窗口关闭时退出程序
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        // 设置窗口居中显示
        setLocationRelativeTo(null);

        // 获取内容面板容器
        Container container = getContentPane();
        // 设置网格布局：3行2列，水平间距10，垂直间距10
        container.setLayout(new GridLayout(3, 2, 10, 10));

        // 创建用户名标签和文本框
        JLabel userLabel = new JLabel("用户名：", JLabel.CENTER);
        JTextField userField = new JTextField();

        // 创建密码标签和密码框
        JLabel passLabel = new JLabel("密码：", JLabel.CENTER);
        JPasswordField passField = new JPasswordField();
        // 设置密码框显示的最大列数
        passField.setColumns(15);
        // 设置密码框的回显字符（默认是 *）
        passField.setEchoChar('*');

        // 创建登录按钮
        JButton loginButton = new JButton("登录");

        // 将组件添加到容器中
        container.add(userLabel);
        container.add(userField);
        container.add(passLabel);
        container.add(passField);
        container.add(new JLabel()); // 空标签占位
        container.add(loginButton);

        // 使用匿名内部类为登录按钮添加点击事件监听器
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // 获取用户名
                String username = userField.getText();
                // 获取密码（返回 char[] 数组，更安全）
                char[] password = passField.getPassword();
                String passwordString = new String(password);

                // 验证输入是否为空
                if (username.isEmpty() || passwordString.isEmpty()) {
                    JOptionPane.showMessageDialog(JPassWordTest.this,
                            "用户名和密码不能为空！",
                            "提示",
                            JOptionPane.WARNING_MESSAGE);
                } else {
                    // 模拟登录验证（示例：admin/123456）
                    if ("admin".equals(username) && "123456".equals(passwordString)) {
                        JOptionPane.showMessageDialog(JPassWordTest.this,
                                "登录成功！欢迎 " + username,
                                "成功",
                                JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(JPassWordTest.this,
                                "用户名或密码错误！",
                                "错误",
                                JOptionPane.ERROR_MESSAGE);
                    }
                }

                // 清空密码框
                passField.setText("");
            }
        });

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
        SwingUtilities.invokeLater(JPassWordTest::new);
    }
}
