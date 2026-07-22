package My_Java_Lessons.Section11.No11_6;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class SectionEleven06 {
    /**
     * 11.6 文本组件
     * <p>
     * 文本组件在实际项目开发中使用最为广泛，尤其是文本框与密码框组件，通过文本组件可以很轻松地处理单行文字、多行文字、口令字段等。本节将对文本组件的
     * 定义以及使用进行详细讲解。
     * <p>
     * Swing 提供了多种文本组件，用于接收用户输入或显示文本信息。常用的文本组件包括
     * JTextField（单行文本框）、JPasswordField（密码框）和 JTextArea（多行文本域）。
     * <p>
     * <p>
     * ==============================================================================
     * 11.6.1 JTextField 文本框组件
     * ==============================================================================
     * <p>
     * 文本框JTextField 用来显示或编辑一个单行文本，在Swing 中通过javax.swing.JTextField类对象创建，该类继承了javax.swing.JComponent
     * 类、javax.swing.text.JTextComponent 类和 javax.swing.text.BoxView 类。
     * <p>
     * JTextField 是一个轻量级组件，用于接收单行文本输入。它是最常用的文本输入组件。
     * <p>
     * 常用构造方法：
     * | 构造方法                    | 功能描述                             |
     * |-----------------------------|--------------------------------------|
     * | JTextField()                | 创建一个默认的文本框                 |
     * | JTextField(String text)     | 创建一个显示指定文本的文本框         |
     * | JTextField(int columns)     | 创建一个指定列数的文本框             |
     * <p>
     * 常用方法：
     * | 方法名                                | 功能描述                       |
     * |---------------------------------------|--------------------------------|
     * | getText()                             | 获取文本框中的文本             |
     * | setText(String text)                  | 设置文本框中的文本             |
     * | setColumns(int columns)               | 设置文本框的列数（宽度）       |
     * | setEditable(boolean b)                | 设置文本框是否可编辑           |
     * | setHorizontalAlignment(int alignment) | 设置文本的水平对齐方式         |
     * <p>
     * 创建JTextField 语法格式如下：
     * JTextField field = new JTextField();
     * <p>
     * 使用setText()方法设置文本框中的文本内容：
     * public void setText(String text);
     * field.setText(String text);或 field.setText("默认文本");
     * <p>
     * <p>
     * ==============================================================================
     * 11.6.2 JPasswordField 密码框组件
     * ==============================================================================
     * <p>
     * 密码框JPasswordField 与文本框的定义与用法基本相同，唯一不同的是密码框中的字符会被替换为回显字符，以防止密码被旁人看到。密码框对象是通过
     * javax.swing.JPasswordField 类对象创建，该类继承了 javax.swing.JTextField 类。JPasswordField 类的构造方法与JTextField 类的
     * 构造方法非常相似。
     * <p>
     * JPasswordField 是 JTextField 的子类，专门用于密码输入。输入的字符会被替换为回显字符
     * （默认为圆点），以防止密码被旁人看到。
     * <p>
     * 构造方法：
     * | 构造方法                    | 功能描述                             |
     * |-----------------------------|--------------------------------------|
     * | JPasswordField()            | 创建一个默认的密码框                 |
     * | JPasswordField(int columns) | 创建一个指定列数的密码框             |
     * | JPasswordField(String text) | 创建一个显示指定文本的密码框         |
     * | JPasswordField(String text, int columns) | 创建一个显示指定文本和列数的密码框 |
     * | JPasswordField(char echoChar, int columns) | 创建一个指定回显字符和列数的密码框 |
     * | JPasswordField(Document doc, String text, int columns) | 创建一个指定文档、文本和列数的密码框 |
     * <p>
     * 在JPasswordField 中，提供了一个 setEchoChar() 方法，用于设置回显字符。默认的回显字符是圆点（•），但可以通过此方法进行修改。
     * <p>
     * 常用方法：
     * | 方法名                       | 功能描述                                   |
     * |------------------------------|--------------------------------------------|
     * | setEchoChar(char c)          | 设置回显字符                               |
     * | getPassword()                | 获取密码，返回 char[] 而非 String          |
     * | getEchoChar()                | 获取回显字符                             |
     * <p>
     * 语法格式如下：
     * public void setEchoChar(char c);
     * <p>
     * 安全注意事项：
     * getPassword() 返回 char[] 而非 String，这是出于安全考虑：
     * - String 对象在 Java 中是不可变的，创建后会一直存在于内存中直到垃圾回收
     * - char[] 可以在使用后立即清零（将数组元素设为 0），减少密码在内存中的驻留时间
     * - 因此，使用完 char[] 后应尽快将其清零
     * <p>
     * <p>
     * ==============================================================================
     * 11.6.3 JTextArea 文本域组件
     * ==============================================================================
     * <p>
     * JTextArea 表示文本域组件（是一个多行文本输入组件），它可以在程序中接收或显示多行文本。JTextArea 默认不自动换行，
     * 需要通过 setLineWrap() 方法设置。
     * Swing 中任何一个文本区域都是 JTextArea 类型的对象，包括 JTextField 和 JPasswordField。
     * <p>
     * 常用构造方法：
     * | 构造方法                           | 功能描述                           |
     * |------------------------------------|------------------------------------|
     * | JTextArea()                        | 创建一个默认的文本域               |
     * | JTextArea(String text)             | 创建一个显示指定文本的文本域       |
     * | JTextArea(int rows, int columns)   | 创建一个指定行数和列数的文本域     |
     * | JTextArea(Document doc)            | 创建一个指定文档的文本域             |
     * | JTextArea(Document doc, String text, int rows, int columns) | 创建一个指定文档、文本、行数和列数的文本域 |
     * <p>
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
        // 在事件分发线程(EDT)上执行所有GUI操作
        // 这是Swing开发的标准做法，避免界面显示异常
        SwingUtilities.invokeLater(() -> {
            demoTextField();      // 示例1：文本框演示
            demoPasswordField();  // 示例2：密码框演示
            demoTextArea();       // 示例3：文本域演示
            demoForm();           // 示例4：综合表单演示
        });
    }

    /**
     * 示例 1：文本框演示
     * 说明：演示 JTextField 的四种常见用法
     * 包括空文本框、带默认文本、指定列数、不可编辑文本框
     */
    static void demoTextField() {
        // 第一步：创建窗口
        JFrame frame = new JFrame("JTextField 示例 - 文本框");

        // 第二步：设置窗口关闭行为（关闭时释放资源）
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // 第三步：设置窗口大小
        frame.setSize(400, 300);

        // 第四步：创建一个面板，用于放置标签和文本框
        // 使用 GridLayout 网格布局，4行2列，水平和垂直间距都是10像素
        // 这样会形成一个 4x2 的网格，每行有两个格子（左边放标签，右边放文本框）
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2, 10, 10));

        // 设置面板边框，四周各留20像素空白
        // 这样内容不会紧贴窗口边缘，看起来更美观
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // --- 创建四个不同配置的文本框 ---

        // 第一个文本框：空文本框（没有任何初始配置）
        // 用户可以在里面输入任何内容
        JTextField field1 = new JTextField();

        // 第二个文本框：带默认文本
        // 参数 "默认文本" 会显示在文本框中，用户可以修改
        JTextField field2 = new JTextField("默认文本");

        // 第三个文本框：指定列数
        // 参数 20 表示文本框的宽度约为20个字符的宽度
        // 注意：这只是首选宽度，实际宽度还受布局管理器影响
        JTextField field3 = new JTextField(20);

        // 第四个文本框：不可编辑的文本框
        // 先创建带文本的文本框，然后通过 setEditable(false) 设置为不可编辑
        // 不可编辑的文本框内容呈灰色显示，用户无法修改，但可以选择和复制
        JTextField field4 = new JTextField("不可编辑的文本框");
        field4.setEditable(false);  // 设置为不可编辑

        // --- 将标签和文本框交替添加到面板中 ---
        // 因为使用的是 4x2 网格布局，添加顺序是从左到右、从上到下
        // 所以每行会显示：标签 | 文本框

        // 第一行：空文本框
        panel.add(new JLabel("空文本框："));
        panel.add(field1);

        // 第二行：带默认文本的文本框
        panel.add(new JLabel("带默认文本："));
        panel.add(field2);

        // 第三行：指定列数的文本框
        panel.add(new JLabel("指定列数："));
        panel.add(field3);

        // 第四行：不可编辑的文本框
        panel.add(new JLabel("不可编辑："));
        panel.add(field4);

        // 第五步：将面板添加到窗口中
        frame.add(panel);

        // 第六步：窗口居中显示
        frame.setLocationRelativeTo(null);

        // 第七步：显示窗口
        frame.setVisible(true);
    }

    /**
     * 示例 2：密码框演示
     * 说明：演示 JPasswordField 的回显字符设置
     * 包括默认圆点回显、自定义回显字符（*）、无回显字符
     */
    static void demoPasswordField() {
        // 创建窗口
        JFrame frame = new JFrame("JPasswordField 示例 - 密码框");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);

        // 创建一个面板，使用 GridLayout 网格布局，3行2列，间距10像素
        // 这样会形成一个 3x2 的网格，每行显示：标签 | 密码框
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2, 10, 10));

        // 设置面板边框，四周各留20像素空白
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // --- 创建三个不同回显字符的密码框 ---

        // 第一个密码框：默认回显字符（圆点 •）
        // JPasswordField 默认会将输入的字符显示为圆点，以保护密码安全
        JPasswordField passwordField1 = new JPasswordField();

        // 第二个密码框：自定义回显字符（星号 *）
        // setEchoChar('*') 将回显字符设置为星号
        // 输入的任何字符都会显示为 *
        JPasswordField passwordField2 = new JPasswordField();
        passwordField2.setEchoChar('*');

        // 第三个密码框：无回显字符
        // setEchoChar('\0') 表示不显示任何回显字符
        // \0 是空字符（null character），设置为它后输入的字符完全不可见
        // 这看起来像是没有输入任何东西，但实际上内容已经存储在密码框中
        JPasswordField passwordField3 = new JPasswordField();
        passwordField3.setEchoChar('\0');

        // --- 将标签和密码框添加到面板中 ---
        // 第一行：默认回显
        panel.add(new JLabel("默认回显（圆点）："));
        panel.add(passwordField1);

        // 第二行：自定义回显（星号）
        panel.add(new JLabel("自定义回显（*）："));
        panel.add(passwordField2);

        // 第三行：无回显字符
        panel.add(new JLabel("无回显字符："));
        panel.add(passwordField3);

        // 将面板添加到窗口中
        frame.add(panel);

        // 窗口居中显示
        frame.setLocationRelativeTo(null);

        // 显示窗口
        frame.setVisible(true);
    }

    /**
     * 示例 3：文本域演示
     * 说明：演示 JTextArea 的自动换行功能
     * 对比不自动换行和自动换行两种模式的区别
     */
    static void demoTextArea() {
        // 创建窗口
        JFrame frame = new JFrame("JTextArea 示例 - 文本域");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);

        // 创建一个面板，使用 GridLayout 网格布局，2行1列，间距10像素
        // 这样会形成上下两个格子，每个格子放一个文本域
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2, 1, 10, 10));

        // 设置面板边框，四周各留10像素空白
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // --- 创建第一个文本域：不自动换行 ---
        // 构造方法参数说明：
        //   第一个参数：初始文本内容（一段较长的文字）
        //   第二个参数 3：首选行数为3行
        //   第三个参数 20：首选列数为20列
        // 默认情况下，JTextArea 不会自动换行，超出宽度的文本会延伸到右边
        // 用户可以通过水平滚动条查看超出的内容
        JTextArea textArea1 = new JTextArea("不自动换行的文本域：这是一段较长的文本内容，用于演示 JTextArea 的换行设置。", 3, 20);

        // 设置文本域的边框为带标题的边框
        // 这样文本域周围会有一个边框，边框上方显示"不自动换行"的文字
        textArea1.setBorder(new TitledBorder("不自动换行"));

        // 将文本域包裹在滚动面板中
        // JScrollPane 会在文本域内容超出可视区域时自动显示滚动条
        // 这样用户可以通过滚动条查看完整内容
        JScrollPane scrollPane1 = new JScrollPane(textArea1);

        // --- 创建第二个文本域：自动换行 ---
        // 同样创建一段较长的文本
        JTextArea textArea2 = new JTextArea("自动换行的文本域：这是一段较长的文本内容，用于演示 JTextArea 的换行设置。开启 setLineWrap 后会在边界处换行。", 3, 20);

        // 开启自动换行功能
        // setLineWrap(true) 表示：当文本内容到达文本域右边界时，自动换到下一行
        // 这样即使不设置滚动条，用户也能看到完整的文本内容
        textArea2.setLineWrap(true);

        // 开启单词边界换行
        // setWrapStyleWord(true) 表示：尽量在单词边界（空格、标点）处换行，而不是在单词中间截断
        // 例如："Hello World" 会在空格处换行，而不是在 "Hel" 和 "lo" 之间换行
        // 注意：必须先调用 setLineWrap(true) 开启换行，这个设置才会生效
        textArea2.setWrapStyleWord(true);

        // 设置文本域的边框为带标题的边框
        textArea2.setBorder(new TitledBorder("自动换行（单词边界）"));

        // 将文本域包裹在滚动面板中
        JScrollPane scrollPane2 = new JScrollPane(textArea2);

        // 将两个滚动面板添加到面板中
        panel.add(scrollPane1);
        panel.add(scrollPane2);

        // 将面板添加到窗口中
        frame.add(panel);

        // 窗口居中显示
        frame.setLocationRelativeTo(null);

        // 显示窗口
        frame.setVisible(true);
    }

    /**
     * 示例 4：综合表单演示
     * 说明：演示如何将文本框、密码框、文本域组合成一个完整的表单
     * 包括用户名输入、密码输入、个人简介输入、提交按钮
     */
    static void demoForm() {
        // 创建窗口
        JFrame frame = new JFrame("综合示例 - 简单表单");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);

        // --- 创建主面板 ---
        // 使用 BorderLayout 边界布局，将表单分为上、中、下三个区域
        // 水平间距10像素，垂直间距10像素
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));

        // 设置主面板边框，四周各留15像素空白
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // --- 创建输入面板（上方区域）---
        // 使用 GridLayout 网格布局，3行2列，间距10像素
        // 用于放置用户名和密码的标签和输入框
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(3, 2, 10, 10));

        // 创建用户名文本框
        JTextField nameField = new JTextField();

        // 创建密码框
        JPasswordField passwordField = new JPasswordField();

        // 将用户名标签和文本框添加到输入面板（第一行）
        inputPanel.add(new JLabel("用户名："));
        inputPanel.add(nameField);

        // 将密码标签和密码框添加到输入面板（第二行）
        inputPanel.add(new JLabel("密  码："));
        inputPanel.add(passwordField);

        // --- 创建个人简介文本域（中间区域）---
        // 创建一个 3行20列 的文本域
        JTextArea bioArea = new JTextArea(3, 20);

        // 开启自动换行和单词边界换行
        bioArea.setLineWrap(true);
        bioArea.setWrapStyleWord(true);

        // 将文本域包裹在滚动面板中
        // 当文本内容超出可视区域时，会自动显示滚动条
        JScrollPane scrollPane = new JScrollPane(bioArea);

        // 设置滚动面板的边框为带标题的边框
        scrollPane.setBorder(new TitledBorder("个人简介"));

        // --- 创建提交按钮（下方区域）---
        JButton submitButton = new JButton("提交");

        // 为按钮添加点击事件监听器
        // 当用户点击"提交"按钮时，执行 Lambda 表达式中的代码
        submitButton.addActionListener(e -> {
            // 第一步：获取用户名
            // getText() 方法返回文本框中的字符串内容
            String name = nameField.getText();

            // 第二步：获取密码
            // getPassword() 方法返回 char[] 字符数组，而不是 String
            // 这是出于安全考虑：char[] 可以在使用后立即清零，减少密码在内存中的驻留时间
            char[] password = passwordField.getPassword();

            // 第三步：获取个人简介
            String bio = bioArea.getText();

            // 第四步：在控制台输出表单内容
            System.out.println("用户名：" + name);
            System.out.println("密码长度：" + password.length);  // 只输出密码长度，不输出密码内容（安全）
            System.out.println("个人简介：" + bio);

            // 第五步：将密码数组清零
            // java.util.Arrays.fill(password, '\0') 将数组中的每个元素都设置为空字符 '\0'
            // 这样可以确保密码不会残留在内存中，防止被恶意程序读取
            java.util.Arrays.fill(password, '\0');
        });

        // 创建一个面板用于放置提交按钮
        // 这样按钮会居中显示在窗口底部
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(submitButton);

        // --- 将各个面板添加到主面板中 ---
        // 输入面板放在北边（上方）
        mainPanel.add(inputPanel, BorderLayout.NORTH);

        // 滚动面板（个人简介）放在中间
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // 按钮面板放在南边（下方）
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        // 将主面板添加到窗口中
        frame.add(mainPanel);

        // 窗口居中显示
        frame.setLocationRelativeTo(null);

        // 显示窗口
        frame.setVisible(true);
    }
}
