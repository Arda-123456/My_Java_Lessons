package Section11.No11_6;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class SectionEleven06 {
    /**
     * 11.6 文本组件
     *
     * Swing 提供了多种文本组件，用于接收用户输入或显示文本信息。常用的文本组件包括
     * JTextField（单行文本框）、JPasswordField（密码框）和 JTextArea（多行文本域）。
     *
     *
     * ==============================================================================
     * 11.6.1 JTextField 文本框组件
     * ==============================================================================
     *
     * JTextField 是一个轻量级组件，用于接收单行文本输入。它是最常用的文本输入组件。
     *
     * 常用构造方法：
     * | 构造方法                    | 功能描述                             |
     * |-----------------------------|--------------------------------------|
     * | JTextField()                | 创建一个默认的文本框                 |
     * | JTextField(String text)     | 创建一个显示指定文本的文本框         |
     * | JTextField(int columns)     | 创建一个指定列数的文本框             |
     *
     * 常用方法：
     * | 方法名                                | 功能描述                       |
     * |---------------------------------------|--------------------------------|
     * | getText()                             | 获取文本框中的文本             |
     * | setText(String text)                  | 设置文本框中的文本             |
     * | setColumns(int columns)               | 设置文本框的列数（宽度）       |
     * | setEditable(boolean b)                | 设置文本框是否可编辑           |
     * | setHorizontalAlignment(int alignment) | 设置文本的水平对齐方式         |
     *
     *
     * ==============================================================================
     * 11.6.2 JPasswordField 密码框组件
     * ==============================================================================
     *
     * JPasswordField 是 JTextField 的子类，专门用于密码输入。输入的字符会被替换为回显字符
     * （默认为圆点），以防止密码被旁人看到。
     *
     * 常用方法：
     * | 方法名                       | 功能描述                                   |
     * |------------------------------|--------------------------------------------|
     * | setEchoChar(char c)          | 设置回显字符                               |
     * | getPassword()                | 获取密码，返回 char[] 而非 String          |
     *
     * 安全注意事项：
     * getPassword() 返回 char[] 而非 String，这是出于安全考虑：
     * - String 对象在 Java 中是不可变的，创建后会一直存在于内存中直到垃圾回收
     * - char[] 可以在使用后立即清零（将数组元素设为 0），减少密码在内存中的驻留时间
     * - 因此，使用完 char[] 后应尽快将其清零
     *
     *
     * ==============================================================================
     * 11.6.3 JTextArea 文本域组件
     * ==============================================================================
     *
     * JTextArea 是一个多行文本输入组件，可以接收或显示多行文本。JTextArea 默认不自动换行，
     * 需要通过 setLineWrap() 方法设置。
     *
     * 常用构造方法：
     * | 构造方法                           | 功能描述                           |
     * |------------------------------------|------------------------------------|
     * | JTextArea()                        | 创建一个默认的文本域               |
     * | JTextArea(String text)             | 创建一个显示指定文本的文本域       |
     * | JTextArea(int rows, int columns)   | 创建一个指定行数和列数的文本域     |
     *
     * 常用方法：
     * | 方法名                       | 功能描述                                   |
     * |------------------------------|--------------------------------------------|
     * | getText()                    | 获取文本域中的文本                         |
     * | setText(String text)         | 设置文本域中的文本                         |
     * | setLineWrap(boolean wrap)    | 设置是否自动换行                           |
     * | setWrapStyleWord(boolean word)| 设置是否在单词边界处换行（需先开启换行）|
     * | append(String str)           | 在文本末尾追加文本                         |
     * | setRows(int rows)            | 设置文本域的行数                           |
     * | setColumns(int columns)      | 设置文本域的列数                           |
     */

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            demoTextField();
            demoPasswordField();
            demoTextArea();
            demoForm();
        });
    }

    static void demoTextField() {
        JFrame frame = new JFrame("JTextField 示例 - 文本框");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField field1 = new JTextField();
        JTextField field2 = new JTextField("默认文本");
        JTextField field3 = new JTextField(20);
        JTextField field4 = new JTextField("不可编辑的文本框");
        field4.setEditable(false);

        panel.add(new JLabel("空文本框："));
        panel.add(field1);
        panel.add(new JLabel("带默认文本："));
        panel.add(field2);
        panel.add(new JLabel("指定列数："));
        panel.add(field3);
        panel.add(new JLabel("不可编辑："));
        panel.add(field4);

        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    static void demoPasswordField() {
        JFrame frame = new JFrame("JPasswordField 示例 - 密码框");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPasswordField passwordField1 = new JPasswordField();
        JPasswordField passwordField2 = new JPasswordField();
        passwordField2.setEchoChar('*');
        JPasswordField passwordField3 = new JPasswordField();
        passwordField3.setEchoChar('\0');

        panel.add(new JLabel("默认回显（圆点）："));
        panel.add(passwordField1);
        panel.add(new JLabel("自定义回显（*）："));
        panel.add(passwordField2);
        panel.add(new JLabel("无回显字符："));
        panel.add(passwordField3);

        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    static void demoTextArea() {
        JFrame frame = new JFrame("JTextArea 示例 - 文本域");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextArea textArea1 = new JTextArea("不自动换行的文本域：这是一段较长的文本内容，用于演示 JTextArea 的换行设置。", 3, 20);
        textArea1.setBorder(new TitledBorder("不自动换行"));
        JScrollPane scrollPane1 = new JScrollPane(textArea1);

        JTextArea textArea2 = new JTextArea("自动换行的文本域：这是一段较长的文本内容，用于演示 JTextArea 的换行设置。开启 setLineWrap 后会在边界处换行。", 3, 20);
        textArea2.setLineWrap(true);
        textArea2.setWrapStyleWord(true);
        textArea2.setBorder(new TitledBorder("自动换行（单词边界）"));
        JScrollPane scrollPane2 = new JScrollPane(textArea2);

        panel.add(scrollPane1);
        panel.add(scrollPane2);

        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    static void demoForm() {
        JFrame frame = new JFrame("综合示例 - 简单表单");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(3, 2, 10, 10));

        JTextField nameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        inputPanel.add(new JLabel("用户名："));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("密  码："));
        inputPanel.add(passwordField);

        JTextArea bioArea = new JTextArea(3, 20);
        bioArea.setLineWrap(true);
        bioArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(bioArea);
        scrollPane.setBorder(new TitledBorder("个人简介"));

        JButton submitButton = new JButton("提交");
        submitButton.addActionListener(e -> {
            String name = nameField.getText();
            char[] password = passwordField.getPassword();
            String bio = bioArea.getText();
            System.out.println("用户名：" + name);
            System.out.println("密码长度：" + password.length);
            System.out.println("个人简介：" + bio);
            java.util.Arrays.fill(password, '\0');
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(submitButton);

        mainPanel.add(inputPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        frame.add(mainPanel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
