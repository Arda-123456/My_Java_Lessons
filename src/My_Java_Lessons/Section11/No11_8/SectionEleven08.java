package My_Java_Lessons.Section11.No11_8;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.List;

/**
 * 11.8 列表组件 (List Components)
 * <p>
 * Swing 提供了两种列表组件，分别为下拉列表框JComboBox和列表框JList。下拉列表框与列表框都是带有一系列列表项的组件，用户可以从这些列表项中选择一个
 * 或多个选项。列表框较下拉列表框更直观，它将所有的列表项罗列在列表框中。但下拉列表框较列表框更便捷、美观、更节省空间，它将列表项隐藏起来，当用户选用其
 * 中的列表项时才会显示出来。适用于列表项较多的情况。
 * <p>
 * <p>
 * ==============================================================================
 * 11.8.1 JComboBox 下拉列表框组件
 * ==============================================================================
 * <p>
 * 初始使用Swing中的下拉列表框时，会感觉到Swing中的下拉列表框与Windows操作系统中的下拉列表框有一些相似，实质上两者并不完全相同，因为Swing中的下拉
 * 列表框不仅可以供用户从中选择列表项，也提供编辑列表项的功能。
 * 下拉列表框是一个条状的显示区，它具有下拉功能，在下拉列表框的右方有一个倒三角的按钮，当用户单击该按钮时，下拉列表框中的列表项将会以列表形式显示出来。
 * Swing中的下拉列表框使用JComboBox类的对象（实例）来表示，它是javax.swing.JComponent类的子类。
 * <p>
 * JComboBox 是下拉列表框组件，用户可以从下拉列表中选择一个或多个选项。
 * <p>
 * 构造方法：
 * - public JComboBox()：创建一个空的下拉列表框，具有一个默认的数据模型 ComboBoxModel模型
 * - public JComboBox(ComboBoxModel dataModel)：创建一个JComboBox类的对象，下拉列表中的数据使用ComboBoxModel模型来管理，
 *   ComboBoxModel是一个接口，用于管理组合框中的数据模型，它具有选择项的概念。
 * - public JComboBox(Object[] items)：创建一个包含指定数组元素的下拉列表框JComboBox类的对象，数组元素将作为下拉列表框的初始内容
 * - public JComboBox(Vector items)：创建一个包含指定 Vector 元素的下拉列表框JComboBox类的对象，Vector元素将作为下拉列表框的初始内容。
 *   Vector是一个动态数组，可以动态添加或删除元素。
 * <p>
 * 动态数组与静态数组的共同点：
 * 使用整数索引访问元素，索引从0开始。
 * <p>
 * 动态数组与静态数组的区别：
 * | 动态数组 | 长度可变，运行时可以添加或删除元素 |
 * | 静态数组 | 长度固定，运行时不能添加或删除元素 |
 * <p>
 * 常用方法：
 * | 方法名                                       |   返回值    | 功能描述                           |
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
 * <p>
 * <p>
 * ==============================================================================
 * 11.8.2 JList 列表框组件
 * ==============================================================================
 * <p>
 * 列表框JList与下拉列表框的区别不仅表现在外观上，当激活下拉列表框时，还会出现下拉列表框中的内容；但列表框只是在窗体上占据固定的大小，如果需要列表框
 * 具有滚动效果，可以把列表框放入滚动面板中。用户在选择列表框中的某一列表项时，按住<Shift>键并点击列表框中的另一列表项，可以实现多选。也可以按住
 * <Ctrl>键并点击列表框中的另一列表项，可以实现多选。
 * <p>
 * JList 是列表框组件，用户可以从列表中选择一个或多个选项。
 * 与 JComboBox 不同，JList 直接在界面上显示所有选项，而不是以下拉方式显示。
 * <p>
 * 构造方法：
 * - JList()：创建一个空的列表框
 * - JList(Object[] listData)：创建一个包含指定数组元素的列表框
 * - JList(Vector listData)：创建一个包含指定 Vector 元素的列表框
 * - JList(ListModel dataModel)：创建一个包含指定数据模型的列表框
 * <p>
 * 当使用数组作为构造方法的参数时，需要创建列表项的数组，然后再利用构造方法初始化列表框。例如，使用数组作为初始化列表框的参数代码如下：
 * String[] items = {"Item 1", "Item 2", "Item 3"};
 * JList<String> list = new JList<>(items);
 * <p>
 * 当使用 Vector 作为构造方法的参数时，需要创建列表项的 Vector，然后再利用构造方法初始化列表框。例如，使用 Vector 作为初始化列表框的参数代码如下：
 * Vector<String> items = new Vector<>();
 * JList<String> list = new JList<>(items);
 * items.add("Item 1");
 * items.add("Item 2");
 * items.add("Item 3");
 * <p>
 * 选择模式（通过 ListSelectionModel 设置）：
 * - ListSelectionModel.SINGLE_SELECTION：单选模式，只能选择一个选项
 * - ListSelectionModel.SINGLE_INTERVAL_SELECTION：连续多选模式，可以选择一段连续的选项
 * - ListSelectionModel.MULTIPLE_INTERVAL_SELECTION：任意多选模式，可以选择任意多个选项（默认）
 * <p>
 * 常用方法：
 * | 方法名                                               | 返回值       | 功能描述                           |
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
 * <p>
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
        // 在事件分发线程(EDT)上执行所有GUI操作
        // 这是Swing开发的标准做法，避免界面显示异常
        SwingUtilities.invokeLater(() -> {
            demoJComboBox();                // 示例1：基本下拉列表框演示
            demoEditableJComboBox();        // 示例2：可编辑下拉列表框演示
            demoJListSingleSelection();     // 示例3：JList单选模式演示
            demoJListMultipleSelection();   // 示例4：JList多选模式演示
        });
    }

    /**
     * 示例 1：基本下拉列表框演示
     * 说明：演示 JComboBox 的基本用法
     *       包括创建下拉列表、设置默认选项、获取选中项
     */
    private static void demoJComboBox() {
        // 第一步：创建窗口
        JFrame frame = new JFrame("JComboBox 下拉列表示例");

        // 第二步：设置窗口关闭行为（关闭时释放资源）
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // 第三步：设置窗口大小
        frame.setSize(400, 300);

        // 第四步：设置布局管理器为 FlowLayout（流式布局）
        frame.setLayout(new FlowLayout());

        // --- 创建下拉列表框 ---
        // 第一步：定义一个字符串数组，包含所有城市选项
        // 数组中的每个元素都会成为下拉列表中的一个选项
        String[] cities = {"北京", "上海", "广州", "深圳", "杭州", "成都"};

        // 第二步：使用数组创建 JComboBox
        // 构造方法参数：数组中的每个元素会自动成为下拉列表的选项
        // <String> 表示这个下拉列表只接受字符串类型的选项（泛型）
        JComboBox<String> cityCombo = new JComboBox<>(cities);

        // 第三步：设置默认选中项
        // setSelectedIndex(0) 表示默认选中第一个选项（索引从0开始）
        // 这里默认选中 "北京"
        cityCombo.setSelectedIndex(0);

        // --- 创建确认按钮 ---
        JButton confirmBtn = new JButton("确认城市");

        // 为确认按钮添加点击事件监听器
        confirmBtn.addActionListener(e -> {
            // 获取当前选中的选项
            // getSelectedItem() 返回 Object 类型，需要强制转换为 String
            String selected = (String) cityCombo.getSelectedItem();

            // 获取当前选中项的索引
            // getSelectedIndex() 返回 int 类型，表示选项在列表中的位置（从0开始）
            int index = cityCombo.getSelectedIndex();

            // 弹出消息对话框，显示选中的城市和索引
            JOptionPane.showMessageDialog(frame, "你选择了: " + selected + " (索引: " + index + ")");
        });

        // --- 为下拉列表添加选项变化事件监听器 ---
        // 当用户选择不同选项时，会触发 ItemEvent 事件
        cityCombo.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                // getStateChange() 返回事件状态：SELECTED（选中）或 DESELECTED（取消选中）
                // 我们只关心选中的事件，不关心取消选中的事件
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    // getItem() 返回被选中的选项内容
                    // 这里在控制台输出，方便调试
                    System.out.println("选中了: " + e.getItem());
                }
            }
        });

        // --- 将组件添加到窗口中 ---
        frame.add(new JLabel("请选择城市:"));
        frame.add(cityCombo);
        frame.add(confirmBtn);

        // 窗口居中显示
        frame.setLocationRelativeTo(null);

        // 显示窗口
        frame.setVisible(true);
    }

    /**
     * 示例 2：可编辑下拉列表框演示
     * 说明：演示 JComboBox 的可编辑功能和动态添加/删除选项
     *       用户可以输入新内容并添加到列表中
     */
    private static void demoEditableJComboBox() {
        // 创建窗口
        JFrame frame = new JFrame("可编辑 JComboBox 示例");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new FlowLayout());

        // --- 创建可编辑的下拉列表框 ---
        String[] colors = {"红色", "绿色", "蓝色", "黄色"};
        JComboBox<String> colorCombo = new JComboBox<>(colors);

        // 设置下拉列表框为可编辑模式
        // setEditable(true) 后，用户可以在下拉列表框的文本输入区直接输入内容
        // 输入的内容不在列表选项中时，也可以作为选中值获取
        colorCombo.setEditable(true);

        // --- 创建"添加选项"按钮 ---
        JButton addItemBtn = new JButton("添加选项");

        // 为"添加选项"按钮添加点击事件监听器
        addItemBtn.addActionListener(e -> {
            // 获取当前输入框中的内容
            // 当 setEditable(true) 时，getSelectedItem() 返回输入框中的文本
            String input = (String) colorCombo.getSelectedItem();

            // 检查输入是否为空
            if (input != null && !input.isEmpty()) {
                // 检查选项是否已存在
                boolean exists = false;

                // 遍历所有选项，检查是否已经存在相同的选项
                for (int i = 0; i < colorCombo.getItemCount(); i++) {
                    // getItemAt(i) 获取索引 i 处的选项
                    // equals() 比较两个字符串是否相等
                    if (colorCombo.getItemAt(i).equals(input)) {
                        exists = true;
                        break;  // 找到相同选项，跳出循环
                    }
                }

                // 如果选项不存在，则添加到列表中
                if (!exists) {
                    // addItem() 将新选项添加到列表末尾
                    colorCombo.addItem(input);

                    // 弹出提示框，告知用户添加成功
                    JOptionPane.showMessageDialog(frame, "已添加: " + input);
                } else {
                    // 如果选项已存在，弹出提示框告知用户
                    JOptionPane.showMessageDialog(frame, "选项已存在: " + input);
                }
            }
        });

        // --- 创建"删除当前选项"按钮 ---
        JButton removeItemBtn = new JButton("删除当前选项");

        // 为"删除当前选项"按钮添加点击事件监听器
        removeItemBtn.addActionListener(e -> {
            // 获取当前选中项的索引
            int index = colorCombo.getSelectedIndex();

            // 检查是否有选中项（索引 >= 0 表示有选中项）
            if (index >= 0) {
                // 获取要删除的选项内容
                String removed = colorCombo.getItemAt(index);

                // 删除指定索引处的选项
                // removeItemAt() 删除后会返回 void
                colorCombo.removeItemAt(index);

                // 弹出提示框，告知用户删除成功
                JOptionPane.showMessageDialog(frame, "已删除: " + removed);
            }
        });

        // --- 创建"选项数量"按钮 ---
        JButton countBtn = new JButton("选项数量");

        // 为"选项数量"按钮添加点击事件监听器
        countBtn.addActionListener(e -> {
            // getItemCount() 返回下拉列表中的选项总数
            JOptionPane.showMessageDialog(frame, "当前选项数量: " + colorCombo.getItemCount());
        });

        // --- 将组件添加到窗口中 ---
        frame.add(new JLabel("选择或输入颜色:"));
        frame.add(colorCombo);
        frame.add(addItemBtn);
        frame.add(removeItemBtn);
        frame.add(countBtn);

        // 窗口居中显示
        frame.setLocationRelativeTo(null);

        // 显示窗口
        frame.setVisible(true);
    }

    /**
     * 示例 3：JList 单选模式演示
     * 说明：演示 JList 的单选模式
     *       包括设置选择模式、自定义选中颜色、添加滚动面板
     */
    private static void demoJListSingleSelection() {
        // 创建窗口
        JFrame frame = new JFrame("JList 单选模式示例");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new FlowLayout());

        // --- 创建列表框 ---
        // 第一步：定义一个字符串数组，包含所有水果选项
        String[] fruits = {"苹果", "香蕉", "橙子", "葡萄", "西瓜", "芒果", "草莓", "蓝莓"};

        // 第二步：使用数组创建 JList
        // <String> 表示这个列表框只接受字符串类型的选项（泛型）
        JList<String> fruitList = new JList<>(fruits);

        // 第三步：设置选择模式为单选
        // ListSelectionModel.SINGLE_SELECTION 表示一次只能选择一个选项
        // 当用户点击其他选项时，之前选中的选项会自动取消
        fruitList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // 第四步：设置可见行数
        // setVisibleRowCount(5) 表示列表框在界面上显示 5 行的高度
        // 超出 5 行的选项需要通过滚动条查看
        fruitList.setVisibleRowCount(5);

        // 第五步：自定义选中项的颜色
        // setSelectionBackground() 设置选中项的背景颜色
        // new Color(100, 149, 237) 是一个蓝色（矢车菊蓝）
        fruitList.setSelectionBackground(new Color(100, 149, 237));

        // setSelectionForeground() 设置选中项的文字颜色
        // Color.WHITE 表示白色文字
        fruitList.setSelectionForeground(Color.WHITE);

        // --- 将列表框放入滚动面板中 ---
        // JScrollPane 会在内容超出可视区域时自动显示滚动条
        // 这样用户可以通过滚动条查看所有选项
        JScrollPane scrollPane = new JScrollPane(fruitList);

        // 设置滚动面板的首选大小
        // new Dimension(150, 120) 表示宽度 150 像素，高度 120 像素
        scrollPane.setPreferredSize(new Dimension(150, 120));

        // --- 创建确认按钮 ---
        JButton confirmBtn = new JButton("确认选择");

        // 为确认按钮添加点击事件监听器
        confirmBtn.addActionListener(e -> {
            // 获取当前选中的选项
            // getSelectedValue() 返回选中的第一个值（单选模式下只有一个）
            // 如果没有选中任何选项，返回 null
            String selected = fruitList.getSelectedValue();

            // 检查是否有选中项
            if (selected != null) {
                // 获取选中项的索引
                int index = fruitList.getSelectedIndex();

                // 弹出消息对话框，显示选中的水果和索引
                JOptionPane.showMessageDialog(frame, "你选择了: " + selected + " (索引: " + index + ")");
            } else {
                // 如果没有选中任何选项，提示用户先选择
                JOptionPane.showMessageDialog(frame, "请先选择一个水果！");
            }
        });

        // --- 将组件添加到窗口中 ---
        frame.add(new JLabel("请选择一个水果:"));
        frame.add(scrollPane);
        frame.add(confirmBtn);

        // 窗口居中显示
        frame.setLocationRelativeTo(null);

        // 显示窗口
        frame.setVisible(true);
    }

    /**
     * 示例 4：JList 多选模式演示
     * 说明：演示 JList 的多选模式和动态数据管理
     *       包括使用 DefaultListModel 动态添加/删除选项
     */
    private static void demoJListMultipleSelection() {
        // 创建窗口
        JFrame frame = new JFrame("JList 多选模式示例");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new FlowLayout());

        // --- 使用 DefaultListModel 创建动态数据模型 ---
        // DefaultListModel 是一个可动态增删的数据模型
        // 与直接使用数组不同，使用 DefaultListModel 可以在运行时动态添加或删除选项
        DefaultListModel<String> listModel = new DefaultListModel<>();

        // 向数据模型中添加选项
        // addElement() 方法将元素添加到列表末尾
        listModel.addElement("Java");
        listModel.addElement("Python");
        listModel.addElement("C++");
        listModel.addElement("JavaScript");
        listModel.addElement("Go");
        listModel.addElement("Rust");
        listModel.addElement("Swift");
        listModel.addElement("Kotlin");

        // --- 创建列表框 ---
        // 使用 DefaultListModel 作为数据源创建 JList
        // 这样列表框的选项会随着 listModel 的变化而自动更新
        JList<String> langList = new JList<>(listModel);

        // 设置选择模式为任意多选
        // ListSelectionModel.MULTIPLE_INTERVAL_SELECTION 表示可以选择任意多个选项
        // 用户可以通过以下方式进行多选：
        //   - 按住 Ctrl 键并点击：选择不连续的多个选项
        //   - 按住 Shift 键并点击：选择一个范围内的所有选项
        langList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);

        // 设置可见行数为 6 行
        langList.setVisibleRowCount(6);

        // --- 将列表框放入滚动面板中 ---
        JScrollPane scrollPane = new JScrollPane(langList);
        scrollPane.setPreferredSize(new Dimension(150, 140));

        // --- 创建"确认选择"按钮 ---
        JButton confirmBtn = new JButton("确认选择");

        // 为"确认选择"按钮添加点击事件监听器
        confirmBtn.addActionListener(e -> {
            // 获取所有选中的选项
            // getSelectedValuesList() 返回一个 List<String>，包含所有选中的选项
            List<String> selected = langList.getSelectedValuesList();

            // 检查是否有选中项
            if (!selected.isEmpty()) {
                // String.join() 将所有选中的选项用逗号和空格连接成一个字符串
                // 例如：["Java", "Python", "Go"] -> "Java, Python, Go"
                JOptionPane.showMessageDialog(frame, "你选择了: " + String.join(", ", selected));
            } else {
                // 如果没有选中任何选项，提示用户先选择
                JOptionPane.showMessageDialog(frame, "请先选择编程语言！");
            }
        });

        // --- 创建"添加语言"按钮 ---
        JButton addBtn = new JButton("添加语言");

        // 为"添加语言"按钮添加点击事件监听器
        addBtn.addActionListener(e -> {
            // 弹出一个输入对话框，让用户输入新的编程语言名称
            // JOptionPane.showInputDialog() 返回用户输入的文本
            // 如果用户点击"取消"或关闭对话框，返回 null
            String input = JOptionPane.showInputDialog(frame, "请输入编程语言名称:");

            // 检查用户输入是否有效（不为 null 且不为空字符串）
            if (input != null && !input.isEmpty()) {
                // 将新选项添加到数据模型中
                // 由于使用了 DefaultListModel，列表框会自动更新显示新选项
                listModel.addElement(input);
            }
        });

        // --- 创建"删除选中"按钮 ---
        JButton removeBtn = new JButton("删除选中");

        // 为"删除选中"按钮添加点击事件监听器
        removeBtn.addActionListener(e -> {
            // 获取所有选中项的索引
            // getSelectedIndices() 返回一个 int[] 数组，包含所有选中项的索引
            int[] indices = langList.getSelectedIndices();

            // 从后往前删除选中的选项
            // 为什么从后往前删除？因为删除前面的元素后，后面元素的索引会发生变化
            // 如果从前往后删除，会导致索引错乱，删除错误的元素
            for (int i = indices.length - 1; i >= 0; i--) {
                // 从数据模型中删除指定索引处的元素
                listModel.remove(indices[i]);
            }
        });

        // --- 将组件添加到窗口中 ---
        frame.add(new JLabel("请选择编程语言(按住Ctrl多选):"));
        frame.add(scrollPane);
        frame.add(confirmBtn);
        frame.add(addBtn);
        frame.add(removeBtn);

        // 窗口居中显示
        frame.setLocationRelativeTo(null);

        // 显示窗口
        frame.setVisible(true);
    }
}
