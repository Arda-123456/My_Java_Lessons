package Section11.No11_8;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.List;

/**
 * 11.8 列表组件 (List Components)
 *
 *
 * ==============================================================================
 * 11.8.1 JComboBox 下拉列表框组件
 * ==============================================================================
 *
 * JComboBox 是下拉列表框组件，用户可以从下拉列表中选择一个或多个选项。
 *
 * 构造方法：
 * - JComboBox()：创建一个空的下拉列表框
 * - JComboBox(Object[] items)：创建一个包含指定数组元素的下拉列表框
 * - JComboBox(Vector items)：创建一个包含指定 Vector 元素的下拉列表框
 *
 * 常用方法：
 * | 方法名                                      | 返回值    | 功能描述                           |
 * |---------------------------------------------|-----------|------------------------------------|
 * | Object getSelectedItem()                    | Object    | 获取当前选中的项目                 |
 * | int getSelectedIndex()                      | int       | 获取当前选中项目的索引             |
 * | void addItem(Object item)                   | void      | 添加一个项目到列表末尾             |
 * | void removeItem(Object item)                | void      | 移除指定的项目                     |
 * | void setEditable(boolean aFlag)             | void      | 设置下拉列表框是否可编辑           |
 * | int getItemCount()                          | int       | 获取列表中的项目数量               |
 * | void addItemListener(ItemListener)          | void      | 添加选项事件监听器                 |
 * | void insertItemAt(Object item, int index)   | void      | 在指定索引处插入项目               |
 * | void removeItemAt(int index)                | void      | 移除指定索引处的项目               |
 * | void removeAllItems()                       | void      | 移除所有项目                       |
 *
 *
 * ==============================================================================
 * 11.8.2 JList 列表框组件
 * ==============================================================================
 *
 * JList 是列表框组件，用户可以从列表中选择一个或多个选项。
 * 与 JComboBox 不同，JList 直接在界面上显示所有选项，而不是以下拉方式显示。
 *
 * 构造方法：
 * - JList()：创建一个空的列表框
 * - JList(Object[] listData)：创建一个包含指定数组元素的列表框
 * - JList(ListModel model)：创建一个包含指定数据模型的列表框
 *
 * 选择模式（通过 ListSelectionModel 设置）：
 * - ListSelectionModel.SINGLE_SELECTION：单选模式，只能选择一个选项
 * - ListSelectionModel.SINGLE_INTERVAL_SELECTION：连续多选模式，可以选择一段连续的选项
 * - ListSelectionModel.MULTIPLE_INTERVAL_SELECTION：任意多选模式，可以选择任意多个选项（默认）
 *
 * 常用方法：
 * | 方法名                                              | 返回值       | 功能描述                           |
 * |-----------------------------------------------------|--------------|------------------------------------|
 * | Object getSelectedValue()                           | Object       | 获取当前选中的第一个值             |
 * | List<?> getSelectedValuesList()                     | List<?>      | 获取所有选中的值列表               |
 * | void setSelectionMode(int selectionMode)            | void         | 设置选择模式                       |
 * | void setVisibleRowCount(int visibleRowCount)        | void         | 设置可见行数                       |
 * | void setListData(Object[] listData)                 | void         | 设置列表数据                       |
 * | void setSelectionBackground(Color color)            | void         | 设置选中项的背景色                 |
 * | void setSelectionForeground(Color color)            | void         | 设置选中项的前景色                 |
 * | int getSelectedIndex()                              | int          | 获取当前选中项的索引               |
 * | int[] getSelectedIndices()                          | int[]        | 获取所有选中项的索引               |
 * | void addListSelectionListener(ListSelectionListener)| void         | 添加列表选择事件监听器             |
 *
 * JComboBox 与 JList 的区别：
 * | 特性       | JComboBox              | JList                          |
 * |-----------|------------------------|--------------------------------|
 * | 显示方式   | 下拉展开               | 直接显示在界面上               |
 * | 占用空间   | 小（收起时只占一行）   | 大（需要足够空间显示选项）     |
 * | 多选支持   | 不支持                 | 支持                           |
 * | 可编辑     | 支持                   | 不支持                         |
 * | 适用场景   | 选项多、空间有限       | 选项少、需要多选或直接展示     |
 */
public class SectionEleven08 {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            demoJComboBox();
            demoEditableJComboBox();
            demoJListSingleSelection();
            demoJListMultipleSelection();
        });
    }

    private static void demoJComboBox() {
        JFrame frame = new JFrame("JComboBox 下拉列表示例");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new FlowLayout());

        String[] cities = {"北京", "上海", "广州", "深圳", "杭州", "成都"};
        JComboBox<String> cityCombo = new JComboBox<>(cities);
        cityCombo.setSelectedIndex(0);

        JButton confirmBtn = new JButton("确认城市");
        confirmBtn.addActionListener(e -> {
            String selected = (String) cityCombo.getSelectedItem();
            int index = cityCombo.getSelectedIndex();
            JOptionPane.showMessageDialog(frame, "你选择了: " + selected + " (索引: " + index + ")");
        });

        cityCombo.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    System.out.println("选中了: " + e.getItem());
                }
            }
        });

        frame.add(new JLabel("请选择城市:"));
        frame.add(cityCombo);
        frame.add(confirmBtn);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static void demoEditableJComboBox() {
        JFrame frame = new JFrame("可编辑 JComboBox 示例");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new FlowLayout());

        String[] colors = {"红色", "绿色", "蓝色", "黄色"};
        JComboBox<String> colorCombo = new JComboBox<>(colors);
        colorCombo.setEditable(true);

        JButton addItemBtn = new JButton("添加选项");
        addItemBtn.addActionListener(e -> {
            String input = (String) colorCombo.getSelectedItem();
            if (input != null && !input.isEmpty()) {
                boolean exists = false;
                for (int i = 0; i < colorCombo.getItemCount(); i++) {
                    if (colorCombo.getItemAt(i).equals(input)) {
                        exists = true;
                        break;
                    }
                }
                if (!exists) {
                    colorCombo.addItem(input);
                    JOptionPane.showMessageDialog(frame, "已添加: " + input);
                } else {
                    JOptionPane.showMessageDialog(frame, "选项已存在: " + input);
                }
            }
        });

        JButton removeItemBtn = new JButton("删除当前选项");
        removeItemBtn.addActionListener(e -> {
            int index = colorCombo.getSelectedIndex();
            if (index >= 0) {
                String removed = colorCombo.getItemAt(index);
                colorCombo.removeItemAt(index);
                JOptionPane.showMessageDialog(frame, "已删除: " + removed);
            }
        });

        JButton countBtn = new JButton("选项数量");
        countBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "当前选项数量: " + colorCombo.getItemCount());
        });

        frame.add(new JLabel("选择或输入颜色:"));
        frame.add(colorCombo);
        frame.add(addItemBtn);
        frame.add(removeItemBtn);
        frame.add(countBtn);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static void demoJListSingleSelection() {
        JFrame frame = new JFrame("JList 单选模式示例");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new FlowLayout());

        String[] fruits = {"苹果", "香蕉", "橙子", "葡萄", "西瓜", "芒果", "草莓", "蓝莓"};
        JList<String> fruitList = new JList<>(fruits);
        fruitList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        fruitList.setVisibleRowCount(5);

        fruitList.setSelectionBackground(new Color(100, 149, 237));
        fruitList.setSelectionForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(fruitList);
        scrollPane.setPreferredSize(new Dimension(150, 120));

        JButton confirmBtn = new JButton("确认选择");
        confirmBtn.addActionListener(e -> {
            String selected = fruitList.getSelectedValue();
            if (selected != null) {
                int index = fruitList.getSelectedIndex();
                JOptionPane.showMessageDialog(frame, "你选择了: " + selected + " (索引: " + index + ")");
            } else {
                JOptionPane.showMessageDialog(frame, "请先选择一个水果！");
            }
        });

        frame.add(new JLabel("请选择一个水果:"));
        frame.add(scrollPane);
        frame.add(confirmBtn);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static void demoJListMultipleSelection() {
        JFrame frame = new JFrame("JList 多选模式示例");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new FlowLayout());

        DefaultListModel<String> listModel = new DefaultListModel<>();
        listModel.addElement("Java");
        listModel.addElement("Python");
        listModel.addElement("C++");
        listModel.addElement("JavaScript");
        listModel.addElement("Go");
        listModel.addElement("Rust");
        listModel.addElement("Swift");
        listModel.addElement("Kotlin");

        JList<String> langList = new JList<>(listModel);
        langList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        langList.setVisibleRowCount(6);

        JScrollPane scrollPane = new JScrollPane(langList);
        scrollPane.setPreferredSize(new Dimension(150, 140));

        JButton confirmBtn = new JButton("确认选择");
        confirmBtn.addActionListener(e -> {
            List<String> selected = langList.getSelectedValuesList();
            if (!selected.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "你选择了: " + String.join(", ", selected));
            } else {
                JOptionPane.showMessageDialog(frame, "请先选择编程语言！");
            }
        });

        JButton addBtn = new JButton("添加语言");
        addBtn.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(frame, "请输入编程语言名称:");
            if (input != null && !input.isEmpty()) {
                listModel.addElement(input);
            }
        });

        JButton removeBtn = new JButton("删除选中");
        removeBtn.addActionListener(e -> {
            int[] indices = langList.getSelectedIndices();
            for (int i = indices.length - 1; i >= 0; i--) {
                listModel.remove(indices[i]);
            }
        });

        frame.add(new JLabel("请选择编程语言(按住Ctrl多选):"));
        frame.add(scrollPane);
        frame.add(confirmBtn);
        frame.add(addBtn);
        frame.add(removeBtn);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
