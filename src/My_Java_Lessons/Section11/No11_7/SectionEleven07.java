package My_Java_Lessons.Section11.No11_7;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * 11.7 按钮组件 (Button Components)
 * <p>
 * 按钮在Swing中是比较常用的组件，用于触发动作事件。Swing 提供了多种按钮组件，包括：
 * - JButton：普通按钮，用于触发动作事件
 * - JRadioButton：单选按钮，用于在一组按钮中选择一个选项
 * - JCheckBox：复选框，用于选择或取消选择某个选项
 * - JComboBox：下拉列表，用于从预定义的选项中选择一个值
 * - JSpinner：旋转按钮，用于增加或减少一个值
 * - JToggleButton：切换按钮，用于在两个状态之间切换
 * 这些按钮都是 javax.swing.AbstractButton 的子类，因此它们都继承了 AbstractButton 类中的常用方法。
 * <p>
 * <p>
 * ==============================================================================
 * 11.7.1 JButton 按钮组件
 * ==============================================================================
 * <p>
 * Swing 中的按钮由JButton 对象表示。
 * JButton 是 Swing 中最常用的按钮组件，用于触发动作事件。
 * <p>
 * 构造方法：
 * - JButton()：创建一个无文本和图标的按钮
 * - JButton(String text)：创建一个带文本的按钮
 * - JButton(Icon icon)：创建一个带图标的按钮
 * - JButton(String text, Icon icon)：创建一个带文本和图标的按钮
 * <p>
 * 常用方法：
 * | 方法名                                   |   返回值    | 功能描述                       |
 * |-----------------------------------------|-----------|--------------------------------|
 * | void setText(String text)               | void      | 设置按钮上的文本               |
 * | String getText()                        | String    | 获取按钮上的文本               |
 * | void setEnabled(boolean b)              | void      | 设置按钮是否可用               |
 * | void setMnemonic(int mnemonic)          | void      | 设置快捷键（Alt+按键）         |
 * | void addActionListener(ActionListener)  | void      | 添加动作事件监听器             |
 * | void setToolTipText(String text)        | void      | 设置鼠标悬停提示文本           |
 * | Icon getIcon()                          | Icon      | 获取按钮上的图标               |
 * | void setIcon(Icon icon)                 | void      | 设置按钮上的图标               |
 * <p>
 * <p>
 * ==============================================================================
 * 11.7.2 JRadioButton 单选按钮组件
 * ==============================================================================
 * <p>
 * 在默认情况下，单选按钮JRadioButton 显示一个圆形图标，并且通常在该图标旁显示说明性文字。而在默认程序中，一般将多个单选按钮放在按钮组中，使这些单选
 * 按钮实现某种功能，当用户选中某个单选按钮后，按钮组中其他按钮将自动取消。单选按钮是Swing组件种JRadioButton 类的对象（实例）。该类是
 * JToggleButton 的子类，而JToggleButton 又是 AbstractButton 的子类。因此，JRadioButton 继承了 AbstractButton 类中的常用方法。
 * <p>
 * 1.单选按钮
 * JRadioButton 是单选按钮组件，在同一组中只能选择一个选项。
 * JRadioButton 类中的构造方法创建单选按钮对象。JRadioButton 类的常用构造方法主要有以下几种形式：
 * <p>
 * 构造方法：
 * - JRadioButton()：创建一个无文本和图标的单选按钮
 * - JRadioButton(String text)：创建一个带文本的单选按钮
 * - JRadioButton(String text, boolean selected)：创建一个带文本并指定选中状态的单选按钮
 * - JRadioButton(Icon icon)：创建一个带图标的单选按钮
 * - JRadioButton(Icon icon, boolean selected)：创建一个带图标并指定选中状态的单选按钮
 * - JRadioButton(String text, Icon icon, boolean selected)：创建带文本、图标和选中状态的单选按钮
 * <p>
 * 重要：JRadioButton 必须配合 ButtonGroup 使用才能实现单选效果。
 * ButtonGroup 本身不是可视化组件，它只负责管理一组 JRadioButton 的选中状态。
 * <p>
 * 使用JRadioButton 类的构造方法创建一个文本为"选项A"的单选按钮，代码如下：
 * JRadioButton radioButton = new JRadioButton("选项A");
 * <p>
 * ButtonGroup 的常用方法：
 * | 方法名                          | 返回值 | 功能描述                               |
 * |---------------------------------|--------|----------------------------------------|
 * | void add(AbstractButton b)      | void   | 将按钮添加到组中                       |
 * | void remove(AbstractButton b)   | void   | 从组中移除按钮                         |
 * | int getButtonCount()            | int    | 获取组中按钮的数量                     |
 * | void clearSelection()           | void   | 清除组中所有按钮的选中状态             |
 * <p>
 * JRadioButton 常用方法：
 * | 方法名                          | 返回值    | 功能描述                       |
 * |---------------------------------|-----------|--------------------------------|
 * | void setSelected(boolean b)     | void      | 设置按钮的选中状态             |
 * | boolean isSelected()            | boolean   | 判断按钮是否被选中             |
 * | String getText()                | String    | 获取按钮上的文本               |
 * | void setText(String text)       | void      | 设置按钮上的文本               |
 * <p>
 * 2.按钮组
 * 在Swing中存在一个ButtonGroup类，该类可以将多个单选按钮绑定在一起，实现"选项有很多，但只能选中一个"的效果。实例化ButtonGroup对象之后可以使用
 * add()方法将多个单选按钮添加到按钮组中，即可实现单选效果。例如，在应用程序窗体中定义一个单选按钮组，代码如下：
 * JRadioButton radioButton1 = new JRadioButton("选项1");
 * JRadioButton radioButton2 = new JRadioButton("选项2");
 * JRadioButton radioButton3 = new JRadioButton("选项3");
 * ButtonGroup buttonGroup = new ButtonGroup();
 * buttonGroup.add(radioButton1);
 * buttonGroup.add(radioButton2);
 * buttonGroup.add(radioButton3);
 * 或：
 * ButtonGroup buttonGroup = new ButtonGroup();
 * buttonGroup.add(radioButton1);
 * buttonGroup.add(radioButton2);
 * buttonGroup.add(radioButton3);
 * <p>
 * <p>
 * ==============================================================================
 * 11.7.3 JCheckBox 复选框组件
 * ==============================================================================
 * <p>
 * 复选框JCheckBox在Swing组件中的使用也非常广泛，它具有一个方块图标，外加一段描述性文字。与单选按钮唯一不同的是，复选框可以进行多选操作，每一个复选
 * 框都提供"选中"和"未选中"两种状态。复选框用JCheckBox 类的对象表示，它同样继承于AbstractButton 类，因此也继承了AbstractButton 类中的常用方
 * 法，复选框的组件属性也来源于AbstractButton 类。
 * <p>
 * JCheckBox 是复选框组件，可以同时选中多个选项。
 * <p>
 * 构造方法：
 * - JCheckBox()：创建一个无文本和图标的复选框
 * - JCheckBox(String text)：创建一个带文本的复选框
 * - JCheckBox(String text, boolean selected)：创建一个带文本并指定选中状态的复选框
 * - JCheckBox(Icon icon)：创建一个带图标的复选框
 * - JCheckBox(String text, Icon icon, boolean selected)：创建带文本、图标和选中状态的复选框
 * <p>
 * 常用方法：
 * | 方法名                          | 返回值    | 功能描述                       |
 * |---------------------------------|-----------|--------------------------------|
 * | void setSelected(boolean b)     | void      | 设置复选框的选中状态           |
 * | boolean isSelected()            | boolean   | 判断复选框是否被选中           |
 * | String getText()                | String    | 获取复选框上的文本             |
 * | void setText(String text)       | void      | 设置复选框上的文本             |
 * <p>
 * JCheckBox 与 JRadioButton 的区别：
 * - JRadioButton 配合 ButtonGroup 只能单选，JCheckBox 可以多选
 * - JRadioButton 通常用于互斥选项（如性别），JCheckBox 用于非互斥选项（如爱好）
 */
public class SectionEleven07 {

    public static void main(String[] args) {
        // 在事件分发线程(EDT)上执行所有GUI操作
        // 这是Swing开发的标准做法，避免界面显示异常
        SwingUtilities.invokeLater(() -> {
            demoJButton();        // 示例1：JButton按钮演示
            demoJRadioButton();   // 示例2：JRadioButton单选按钮演示
            demoJCheckBox();      // 示例3：JCheckBox复选框演示
            demoCombinedForm();   // 示例4：综合表单演示
        });
    }

    /**
     * 示例 1：JButton 按钮演示
     * 说明：演示 JButton 的多种创建方式和常用方法
     *       包括普通按钮、带图标按钮、setText设置文本、禁用按钮、快捷键按钮
     */
    private static void demoJButton() {
        // 第一步：创建窗口
        JFrame frame = new JFrame("JButton 按钮组件示例");

        // 第二步：设置窗口关闭行为（关闭时释放资源）
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // 第三步：设置窗口大小
        frame.setSize(400, 300);

        // 第四步：设置布局管理器为 FlowLayout（流式布局）
        // 组件会按照添加顺序从左到右排列，一行排满后自动换行
        frame.setLayout(new FlowLayout());

        // --- 创建五种不同配置的按钮 ---

        // 第一个按钮：普通按钮
        // 参数 "普通按钮" 是按钮上显示的文字
        JButton btn1 = new JButton("普通按钮");

        // 第二个按钮：带图标的按钮
        // UIManager.getIcon("Tree.leafIcon") 从系统主题中获取一个树叶图标
        // 这样按钮上会同时显示文字和图标
        JButton btn2 = new JButton("带图标按钮", UIManager.getIcon("Tree.leafIcon"));

        // 第三个按钮：先创建空按钮，再用 setText() 设置文本
        // 演示了分步设置按钮属性的方式
        JButton btn3 = new JButton();
        btn3.setText("用setText设置文本");

        // 第四个按钮：禁用状态的按钮
        // setEnabled(false) 将按钮设为不可点击状态
        // 禁用的按钮会显示为灰色，用户无法点击
        JButton btn4 = new JButton("禁用按钮");
        btn4.setEnabled(false);

        // 第五个按钮：带快捷键和提示文本的按钮
        // setMnemonic('A') 设置快捷键为 Alt+A
        // 用户按下 Alt+A 组合键时，相当于点击了这个按钮
        // 按钮文本中的 (A) 只是提示用户快捷键是什么，实际快捷键由 setMnemonic 设置
        JButton btn5 = new JButton("快捷键按钮(A)");
        btn5.setMnemonic('A');

        // setToolTipText() 设置鼠标悬停提示文本
        // 当鼠标指针停留在这个按钮上时，会显示一个黄色的小提示框
        btn5.setToolTipText("按 Alt+A 可触发此按钮");

        // --- 为按钮添加事件监听器 ---

        // 为第一个按钮添加点击事件监听器
        // 使用匿名内部类的方式实现 ActionListener 接口
        btn1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // 当按钮被点击时，弹出一个消息对话框
                // JOptionPane.showMessageDialog() 用于显示简单的消息提示框
                // 第一个参数 frame：父窗口（对话框会显示在父窗口上方）
                // 第二个参数：对话框显示的消息内容
                JOptionPane.showMessageDialog(frame, "你点击了: " + btn1.getText());
            }
        });

        // 为第五个按钮（快捷键按钮）添加点击事件监听器
        btn5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // 当按钮被点击时（无论是鼠标点击还是按 Alt+A），都会弹出提示框
                JOptionPane.showMessageDialog(frame, "快捷键按钮被触发！");
            }
        });

        // --- 将按钮添加到窗口中 ---
        frame.add(btn1);
        frame.add(btn2);
        frame.add(btn3);
        frame.add(btn4);
        frame.add(btn5);

        // 窗口居中显示
        frame.setLocationRelativeTo(null);

        // 显示窗口
        frame.setVisible(true);
    }

    /**
     * 示例 2：JRadioButton 单选按钮演示
     * 说明：演示 JRadioButton 的使用方式
     *       重点演示 ButtonGroup 如何实现单选效果
     */
    private static void demoJRadioButton() {
        // 创建窗口
        JFrame frame = new JFrame("JRadioButton 单选按钮示例");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);

        // 设置流式布局
        frame.setLayout(new FlowLayout());

        // --- 创建三个单选按钮 ---
        // 第一个参数 "男" 是按钮上显示的文字
        // 第二个参数 true 表示这个按钮默认被选中
        // 其他按钮没有传第二个参数，默认不选中
        JRadioButton maleBtn = new JRadioButton("男", true);
        JRadioButton femaleBtn = new JRadioButton("女");
        JRadioButton otherBtn = new JRadioButton("其他");

        // --- 创建按钮组 ---
        // ButtonGroup 是一个非可视化组件，它不会显示在界面上
        // 它的作用是管理一组 JRadioButton 的选中状态
        // 当组内某个按钮被选中时，其他按钮会自动取消选中
        ButtonGroup genderGroup = new ButtonGroup();

        // 将三个单选按钮添加到按钮组中
        // 注意：添加到 ButtonGroup 只是逻辑上的分组，不会将按钮添加到界面上
        // 按钮仍然需要通过 frame.add() 添加到窗口中才能显示
        genderGroup.add(maleBtn);
        genderGroup.add(femaleBtn);
        genderGroup.add(otherBtn);

        // --- 创建确认按钮 ---
        JButton confirmBtn = new JButton("确认选择");

        // 为确认按钮添加点击事件监听器
        confirmBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // 遍历所有单选按钮，判断哪个被选中
                String selected = "未选择";  // 默认值

                // isSelected() 方法返回按钮的选中状态
                // true 表示选中，false 表示未选中
                if (maleBtn.isSelected()) selected = maleBtn.getText();
                if (femaleBtn.isSelected()) selected = femaleBtn.getText();
                if (otherBtn.isSelected()) selected = otherBtn.getText();

                // 弹出消息对话框，显示选中的选项
                JOptionPane.showMessageDialog(frame, "你选择的性别是: " + selected);
            }
        });

        // --- 创建重置按钮 ---
        JButton resetBtn = new JButton("重置");

        // 为重置按钮添加点击事件监听器
        resetBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // clearSelection() 方法清除组中所有按钮的选中状态
                // 调用后，所有单选按钮都会变成未选中状态
                genderGroup.clearSelection();
            }
        });

        // --- 将组件添加到窗口中 ---
        frame.add(new JLabel("请选择性别:"));
        frame.add(maleBtn);
        frame.add(femaleBtn);
        frame.add(otherBtn);
        frame.add(confirmBtn);
        frame.add(resetBtn);

        // 窗口居中显示
        frame.setLocationRelativeTo(null);

        // 显示窗口
        frame.setVisible(true);
    }

    /**
     * 示例 3：JCheckBox 复选框演示
     * 说明：演示 JCheckBox 的使用方式
     *       复选框与单选按钮的区别：可以多选，不需要 ButtonGroup
     */
    private static void demoJCheckBox() {
        // 创建窗口
        JFrame frame = new JFrame("JCheckBox 复选框示例");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);

        // 设置流式布局
        frame.setLayout(new FlowLayout());

        // --- 创建五个复选框 ---
        // 第一个参数是复选框上显示的文字
        // 第二个参数（可选）表示默认选中状态
        JCheckBox readingBox = new JCheckBox("阅读", true);   // 默认选中
        JCheckBox musicBox = new JCheckBox("音乐");           // 默认不选中
        JCheckBox sportsBox = new JCheckBox("运动", true);    // 默认选中
        JCheckBox travelBox = new JCheckBox("旅行");          // 默认不选中
        JCheckBox codingBox = new JCheckBox("编程");          // 默认不选中

        // --- 创建确认按钮 ---
        JButton confirmBtn = new JButton("确认爱好");

        // 为确认按钮添加点击事件监听器
        confirmBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // 使用 StringBuilder 拼接所有选中的爱好
                // StringBuilder 比 String 拼接更高效（尤其是多次拼接时）
                StringBuilder hobbies = new StringBuilder("你的爱好: ");

                // 检查每个复选框的选中状态
                // 如果选中，则将其文字追加到结果中
                if (readingBox.isSelected()) hobbies.append(readingBox.getText()).append(" ");
                if (musicBox.isSelected()) hobbies.append(musicBox.getText()).append(" ");
                if (sportsBox.isSelected()) hobbies.append(sportsBox.getText()).append(" ");
                if (travelBox.isSelected()) hobbies.append(travelBox.getText()).append(" ");
                if (codingBox.isSelected()) hobbies.append(codingBox.getText()).append(" ");

                // 判断是否一个都没选
                // 如果 hobbies 的长度等于初始前缀 "你的爱好: " 的长度
                // 说明没有追加任何内容，即一个都没选
                if (hobbies.length() == "你的爱好: ".length()) {
                    hobbies.append("无");
                }

                // 弹出消息对话框，显示选中的爱好
                JOptionPane.showMessageDialog(frame, hobbies.toString());
            }
        });

        // --- 将组件添加到窗口中 ---
        frame.add(new JLabel("请选择爱好:"));
        frame.add(readingBox);
        frame.add(musicBox);
        frame.add(sportsBox);
        frame.add(travelBox);
        frame.add(codingBox);
        frame.add(confirmBtn);

        // 窗口居中显示
        frame.setLocationRelativeTo(null);

        // 显示窗口
        frame.setVisible(true);
    }

    /**
     * 示例 4：综合表单演示
     * 说明：演示如何将文本框、单选按钮、复选框组合成一个完整的表单
     *       包括姓名输入、性别选择、爱好选择、提交和重置功能
     */
    private static void demoCombinedForm() {
        // 创建窗口
        JFrame frame = new JFrame("综合表单示例");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);

        // 设置流式布局，左对齐
        // FlowLayout.LEFT 表示组件从左边界开始排列
        frame.setLayout(new FlowLayout(FlowLayout.LEFT));

        // --- 创建姓名输入区域 ---
        JLabel nameLabel = new JLabel("姓名:");
        JTextField nameField = new JTextField(10);  // 10列宽度的文本框

        // --- 创建性别选择区域 ---
        JLabel genderLabel = new JLabel("性别:");
        JRadioButton maleBtn = new JRadioButton("男", true);
        JRadioButton femaleBtn = new JRadioButton("女");

        // 创建按钮组，实现单选效果
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleBtn);
        genderGroup.add(femaleBtn);

        // --- 创建爱好选择区域 ---
        JLabel hobbyLabel = new JLabel("爱好:");
        JCheckBox readingBox = new JCheckBox("阅读");
        JCheckBox codingBox = new JCheckBox("编程");
        JCheckBox sportsBox = new JCheckBox("运动");

        // --- 创建提交按钮 ---
        JButton submitBtn = new JButton("提交");

        // 为提交按钮添加点击事件监听器
        submitBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // 第一步：获取姓名
                String name = nameField.getText();

                // 第二步：获取性别
                // 使用三元运算符判断哪个单选按钮被选中
                String gender = maleBtn.isSelected() ? "男" : "女";

                // 第三步：获取爱好
                StringBuilder hobbies = new StringBuilder();
                if (readingBox.isSelected()) hobbies.append("阅读 ");
                if (codingBox.isSelected()) hobbies.append("编程 ");
                if (sportsBox.isSelected()) hobbies.append("运动 ");

                // 第四步：拼接完整信息
                // 使用三元运算符判断是否有爱好
                String info = "姓名: " + name + "\n性别: " + gender + "\n爱好: " + (hobbies.length() > 0 ? hobbies.toString() : "无");

                // 第五步：弹出消息对话框显示信息
                // \n 表示换行
                JOptionPane.showMessageDialog(frame, info);
            }
        });

        // --- 创建重置按钮 ---
        JButton resetBtn = new JButton("重置");

        // 为重置按钮添加点击事件监听器
        resetBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // 清空姓名文本框
                nameField.setText("");

                // 清除性别单选按钮的选中状态
                genderGroup.clearSelection();

                // 取消所有爱好的选中状态
                readingBox.setSelected(false);
                codingBox.setSelected(false);
                sportsBox.setSelected(false);
            }
        });

        // --- 将所有组件添加到窗口中 ---
        // 按照从左到右、从上到下的顺序添加
        frame.add(nameLabel);
        frame.add(nameField);
        frame.add(genderLabel);
        frame.add(maleBtn);
        frame.add(femaleBtn);
        frame.add(hobbyLabel);
        frame.add(readingBox);
        frame.add(codingBox);
        frame.add(sportsBox);
        frame.add(submitBtn);
        frame.add(resetBtn);

        // 窗口居中显示
        frame.setLocationRelativeTo(null);

        // 显示窗口
        frame.setVisible(true);
    }
}
