package Section11.No11_7;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * 11.7 按钮组件 (Button Components)
 *
 *
 * ==============================================================================
 * 11.7.1 JButton 按钮组件
 * ==============================================================================
 *
 * JButton 是 Swing 中最常用的按钮组件，用于触发动作事件。
 *
 * 构造方法：
 * - JButton()：创建一个无文本和图标的按钮
 * - JButton(String text)：创建一个带文本的按钮
 * - JButton(Icon icon)：创建一个带图标的按钮
 * - JButton(String text, Icon icon)：创建一个带文本和图标的按钮
 *
 * 常用方法：
 * | 方法名                                  | 返回值    | 功能描述                       |
 * |-----------------------------------------|-----------|--------------------------------|
 * | void setText(String text)               | void      | 设置按钮上的文本               |
 * | String getText()                        | String    | 获取按钮上的文本               |
 * | void setEnabled(boolean b)              | void      | 设置按钮是否可用               |
 * | void setMnemonic(int mnemonic)          | void      | 设置快捷键（Alt+按键）         |
 * | void addActionListener(ActionListener)  | void      | 添加动作事件监听器             |
 * | void setToolTipText(String text)        | void      | 设置鼠标悬停提示文本           |
 * | Icon getIcon()                          | Icon      | 获取按钮上的图标               |
 * | void setIcon(Icon icon)                 | void      | 设置按钮上的图标               |
 *
 *
 * ==============================================================================
 * 11.7.2 JRadioButton 单选按钮组件
 * ==============================================================================
 *
 * JRadioButton 是单选按钮组件，在同一组中只能选择一个选项。
 *
 * 构造方法：
 * - JRadioButton()：创建一个无文本和图标的单选按钮
 * - JRadioButton(String text)：创建一个带文本的单选按钮
 * - JRadioButton(String text, boolean selected)：创建一个带文本并指定选中状态的单选按钮
 * - JRadioButton(Icon icon)：创建一个带图标的单选按钮
 * - JRadioButton(String text, Icon icon, boolean selected)：创建带文本、图标和选中状态的单选按钮
 *
 * 重要：JRadioButton 必须配合 ButtonGroup 使用才能实现单选效果。
 * ButtonGroup 本身不是可视化组件，它只负责管理一组 JRadioButton 的选中状态。
 *
 * ButtonGroup 的常用方法：
 * | 方法名                          | 返回值 | 功能描述                               |
 * |---------------------------------|--------|----------------------------------------|
 * | void add(AbstractButton b)      | void   | 将按钮添加到组中                       |
 * | void remove(AbstractButton b)   | void   | 从组中移除按钮                         |
 * | int getButtonCount()            | int    | 获取组中按钮的数量                     |
 * | void clearSelection()           | void   | 清除组中所有按钮的选中状态             |
 *
 * JRadioButton 常用方法：
 * | 方法名                          | 返回值    | 功能描述                       |
 * |---------------------------------|-----------|--------------------------------|
 * | void setSelected(boolean b)     | void      | 设置按钮的选中状态             |
 * | boolean isSelected()            | boolean   | 判断按钮是否被选中             |
 * | String getText()                | String    | 获取按钮上的文本               |
 * | void setText(String text)       | void      | 设置按钮上的文本               |
 *
 *
 * ==============================================================================
 * 11.7.3 JCheckBox 复选框组件
 * ==============================================================================
 *
 * JCheckBox 是复选框组件，可以同时选中多个选项。
 *
 * 构造方法：
 * - JCheckBox()：创建一个无文本和图标的复选框
 * - JCheckBox(String text)：创建一个带文本的复选框
 * - JCheckBox(String text, boolean selected)：创建一个带文本并指定选中状态的复选框
 * - JCheckBox(Icon icon)：创建一个带图标的复选框
 * - JCheckBox(String text, Icon icon, boolean selected)：创建带文本、图标和选中状态的复选框
 *
 * 常用方法：
 * | 方法名                          | 返回值    | 功能描述                       |
 * |---------------------------------|-----------|--------------------------------|
 * | void setSelected(boolean b)     | void      | 设置复选框的选中状态           |
 * | boolean isSelected()            | boolean   | 判断复选框是否被选中           |
 * | String getText()                | String    | 获取复选框上的文本             |
 * | void setText(String text)       | void      | 设置复选框上的文本             |
 *
 * JCheckBox 与 JRadioButton 的区别：
 * - JRadioButton 配合 ButtonGroup 只能单选，JCheckBox 可以多选
 * - JRadioButton 通常用于互斥选项（如性别），JCheckBox 用于非互斥选项（如爱好）
 */
public class SectionEleven07 {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            demoJButton();
            demoJRadioButton();
            demoJCheckBox();
            demoCombinedForm();
        });
    }

    private static void demoJButton() {
        JFrame frame = new JFrame("JButton 按钮组件示例");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new FlowLayout());

        JButton btn1 = new JButton("普通按钮");
        JButton btn2 = new JButton("带图标按钮", UIManager.getIcon("Tree.leafIcon"));
        JButton btn3 = new JButton();
        btn3.setText("用setText设置文本");
        JButton btn4 = new JButton("禁用按钮");
        btn4.setEnabled(false);
        JButton btn5 = new JButton("快捷键按钮(A)");
        btn5.setMnemonic('A');
        btn5.setToolTipText("按 Alt+A 可触发此按钮");

        btn1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(frame, "你点击了: " + btn1.getText());
            }
        });

        btn5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(frame, "快捷键按钮被触发！");
            }
        });

        frame.add(btn1);
        frame.add(btn2);
        frame.add(btn3);
        frame.add(btn4);
        frame.add(btn5);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static void demoJRadioButton() {
        JFrame frame = new JFrame("JRadioButton 单选按钮示例");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new FlowLayout());

        JRadioButton maleBtn = new JRadioButton("男", true);
        JRadioButton femaleBtn = new JRadioButton("女");
        JRadioButton otherBtn = new JRadioButton("其他");

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleBtn);
        genderGroup.add(femaleBtn);
        genderGroup.add(otherBtn);

        JButton confirmBtn = new JButton("确认选择");
        confirmBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selected = "未选择";
                if (maleBtn.isSelected()) selected = maleBtn.getText();
                if (femaleBtn.isSelected()) selected = femaleBtn.getText();
                if (otherBtn.isSelected()) selected = otherBtn.getText();
                JOptionPane.showMessageDialog(frame, "你选择的性别是: " + selected);
            }
        });

        JButton resetBtn = new JButton("重置");
        resetBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                genderGroup.clearSelection();
            }
        });

        frame.add(new JLabel("请选择性别:"));
        frame.add(maleBtn);
        frame.add(femaleBtn);
        frame.add(otherBtn);
        frame.add(confirmBtn);
        frame.add(resetBtn);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static void demoJCheckBox() {
        JFrame frame = new JFrame("JCheckBox 复选框示例");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new FlowLayout());

        JCheckBox readingBox = new JCheckBox("阅读", true);
        JCheckBox musicBox = new JCheckBox("音乐");
        JCheckBox sportsBox = new JCheckBox("运动", true);
        JCheckBox travelBox = new JCheckBox("旅行");
        JCheckBox codingBox = new JCheckBox("编程");

        JButton confirmBtn = new JButton("确认爱好");
        confirmBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                StringBuilder hobbies = new StringBuilder("你的爱好: ");
                if (readingBox.isSelected()) hobbies.append(readingBox.getText()).append(" ");
                if (musicBox.isSelected()) hobbies.append(musicBox.getText()).append(" ");
                if (sportsBox.isSelected()) hobbies.append(sportsBox.getText()).append(" ");
                if (travelBox.isSelected()) hobbies.append(travelBox.getText()).append(" ");
                if (codingBox.isSelected()) hobbies.append(codingBox.getText()).append(" ");
                if (hobbies.length() == "你的爱好: ".length()) {
                    hobbies.append("无");
                }
                JOptionPane.showMessageDialog(frame, hobbies.toString());
            }
        });

        frame.add(new JLabel("请选择爱好:"));
        frame.add(readingBox);
        frame.add(musicBox);
        frame.add(sportsBox);
        frame.add(travelBox);
        frame.add(codingBox);
        frame.add(confirmBtn);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static void demoCombinedForm() {
        JFrame frame = new JFrame("综合表单示例");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new FlowLayout(FlowLayout.LEFT));

        JLabel nameLabel = new JLabel("姓名:");
        JTextField nameField = new JTextField(10);

        JLabel genderLabel = new JLabel("性别:");
        JRadioButton maleBtn = new JRadioButton("男", true);
        JRadioButton femaleBtn = new JRadioButton("女");
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleBtn);
        genderGroup.add(femaleBtn);

        JLabel hobbyLabel = new JLabel("爱好:");
        JCheckBox readingBox = new JCheckBox("阅读");
        JCheckBox codingBox = new JCheckBox("编程");
        JCheckBox sportsBox = new JCheckBox("运动");

        JButton submitBtn = new JButton("提交");
        submitBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                String gender = maleBtn.isSelected() ? "男" : "女";
                StringBuilder hobbies = new StringBuilder();
                if (readingBox.isSelected()) hobbies.append("阅读 ");
                if (codingBox.isSelected()) hobbies.append("编程 ");
                if (sportsBox.isSelected()) hobbies.append("运动 ");
                String info = "姓名: " + name + "\n性别: " + gender + "\n爱好: " + (hobbies.length() > 0 ? hobbies.toString() : "无");
                JOptionPane.showMessageDialog(frame, info);
            }
        });

        JButton resetBtn = new JButton("重置");
        resetBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                nameField.setText("");
                genderGroup.clearSelection();
                readingBox.setSelected(false);
                codingBox.setSelected(false);
                sportsBox.setSelected(false);
            }
        });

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

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
