# Section 11.8 知识点总结 - 列表组件

## 📚 目录结构

```
My_Java_Lessons.Section11/No11_8/
├── SectionEleven08.java    # 11.8 列表组件综合演示
├── JComboBoxTest.java      # JComboBox 下拉列表框示例
└── JListTest.java          # JList 列表框示例（含 JScrollPane）
```

---

## 一、列表组件的概念

**教材原话**：
> Swing 中列表组件用于向用户提供一组可选择的选项，主要包括下拉列表框（JComboBox）和列表框（JList）。JComboBox 以折叠方式显示选项，用户点击后展开选择；JList 则直接在界面上显示多个选项，用户可以从中选择一个或多个。

---

## 二、JComboBox 下拉列表框

### 2.1 概述

**教材原话**：
> JComboBox 是下拉列表框组件，它将所有选项折叠起来，只显示当前选中的选项，用户点击下拉箭头后可以展开所有选项进行选择。JComboBox 占用空间小，适合选项较多但界面空间有限的场景。

### 2.2 构造方法

| 构造方法 | 说明 |
|---------|------|
| `JComboBox()` | 创建一个空的 JComboBox |
| `JComboBox(ComboBoxModel<E> aModel)` | 使用 ComboBoxModel 创建 JComboBox |
| `JComboBox(E[] items)` | 使用数组创建 JComboBox |
| `JComboBox(Vector<E> items)` | 使用 Vector 创建 JComboBox |

### 2.3 常用方法

| 方法 | 说明 |
|------|------|
| `getSelectedItem()` | 获取当前选中的项 |
| `getSelectedIndex()` | 获取当前选中项的索引 |
| `addItem(E item)` | 添加一个选项 |
| `removeItem(Object item)` | 移除指定选项 |
| `removeItemAt(int index)` | 移除指定索引处的选项 |
| `removeAllItems()` | 移除所有选项 |
| `setEditable(boolean aFlag)` | 设置是否可编辑 |
| `getItemCount()` | 获取选项数量 |
| `getItemAt(int index)` | 获取指定索引处的选项 |
| `setSelectedIndex(int index)` | 设置选中项的索引 |
| `setSelectedItem(Object item)` | 设置选中项 |
| `addItemListener(ItemListener l)` | 添加项监听器 |
| `addActionListener(ActionListener l)` | 添加动作监听器 |
| `setMaximumRowCount(int count)` | 设置下拉列表最多显示的行数 |

### 2.4 代码示例

```java
String[] cities = {"北京", "上海", "广州", "深圳"};
JComboBox<String> comboBox = new JComboBox<>(cities);

comboBox.addActionListener(e -> {
    String selected = (String) comboBox.getSelectedItem();
    System.out.println("选中了：" + selected);
});

comboBox.addItemListener(e -> {
    if (e.getStateChange() == ItemEvent.SELECTED) {
        System.out.println("选项变为：" + e.getItem());
    }
});
```

### 2.5 可编辑的 JComboBox

```java
JComboBox<String> comboBox = new JComboBox<>();
comboBox.addItem("Java");
comboBox.addItem("Python");
comboBox.addItem("C++");
comboBox.setEditable(true);
```

> ⚠️ **注意**：当 JComboBox 设置为可编辑时，用户可以在输入框中输入自定义内容，此时 `getSelectedItem()` 返回的可能是用户输入的文本，而非列表中的选项。

---

## 三、JList 列表框

### 3.1 概述

**教材原话**：
> JList 是列表框组件，它直接在界面上显示多个选项，用户可以从中选择一个或多个。JList 本身不支持滚动，当选项较多时需要配合 JScrollPane 使用。

### 3.2 构造方法

| 构造方法 | 说明 |
|---------|------|
| `JList()` | 创建一个空的 JList |
| `JList(E[] listData)` | 使用数组创建 JList |
| `JList(Vector<E> listData)` | 使用 Vector 创建 JList |
| `JList(ListModel<E> dataModel)` | 使用 ListModel 创建 JList |

### 3.3 选择模式

| 选择模式 | 常量 | 说明 |
|---------|------|------|
| 单选 | `ListSelectionModel.SINGLE_SELECTION` | 只能选择一个选项 |
| 单区间选 | `ListSelectionModel.SINGLE_INTERVAL_SELECTION` | 可选择一个连续区间 |
| 多区间选 | `ListSelectionModel.MULTIPLE_INTERVAL_SELECTION` | 可选择多个不连续区间（默认） |

### 3.4 常用方法

| 方法 | 说明 |
|------|------|
| `getSelectedValue()` | 获取当前选中的值（单选模式） |
| `getSelectedValuesList()` | 获取所有选中值的列表 |
| `getSelectedIndex()` | 获取当前选中项的索引 |
| `getSelectedIndices()` | 获取所有选中项的索引数组 |
| `setSelectionMode(int selectionMode)` | 设置选择模式 |
| `setVisibleRowCount(int visibleRowCount)` | 设置可见行数 |
| `setListData(E[] listData)` | 使用数组设置列表数据 |
| `setListData(Vector<E> listData)` | 使用 Vector 设置列表数据 |
| `setModel(ListModel<E> model)` | 设置数据模型 |
| `addListSelectionListener(ListSelectionListener l)` | 添加列表选择监听器 |
| `setFixedCellWidth(int width)` | 设置固定单元格宽度 |
| `setFixedCellHeight(int height)` | 设置固定单元格高度 |

### 3.5 代码示例

```java
String[] items = {"苹果", "香蕉", "橘子", "葡萄", "西瓜"};
JList<String> list = new JList<>(items);
list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
list.setVisibleRowCount(4);

JScrollPane scrollPane = new JScrollPane(list);

list.addListSelectionListener(e -> {
    if (!e.getValueIsAdjusting()) {
        String selected = list.getSelectedValue();
        System.out.println("选中了：" + selected);
    }
});
```

> ⚠️ **注意**：JList 不支持滚动，必须将其放入 JScrollPane 中才能在选项较多时滚动查看。`addListSelectionListener` 会触发两次事件（按下和释放），通常使用 `getValueIsAdjusting()` 过滤。

---

## 四、DefaultListModel 动态数据模型

### 4.1 概述

JList 使用数组或 Vector 构造后，数据是固定的，无法动态增删。若需要动态修改列表数据，应使用 DefaultListModel。

### 4.2 常用方法

| 方法 | 说明 |
|------|------|
| `addElement(E element)` | 在列表末尾添加元素 |
| `add(int index, E element)` | 在指定位置插入元素 |
| `remove(int index)` | 移除指定位置的元素 |
| `removeElement(Object obj)` | 移除指定元素 |
| `removeAllElements()` | 移除所有元素 |
| `get(int index)` | 获取指定位置的元素 |
| `set(int index, E element)` | 替换指定位置的元素 |
| `size()` | 获取元素数量 |
| `indexOf(Object elem)` | 获取元素的索引 |
| `contains(Object elem)` | 判断是否包含指定元素 |

### 4.3 代码示例

```java
DefaultListModel<String> model = new DefaultListModel<>();
model.addElement("选项1");
model.addElement("选项2");
model.addElement("选项3");

JList<String> list = new JList<>(model);

model.addElement("选项4");
model.remove(0);
```

---

## 五、JComboBox vs JList 对比

| 对比项 | JComboBox | JList |
|--------|-----------|-------|
| 显示方式 | 折叠显示，点击展开 | 直接显示所有选项 |
| 占用空间 | 小（只占一行） | 大（显示多行） |
| 多选支持 | ❌ 不支持，只能单选 | ✅ 支持（单选/区间选/多选） |
| 可编辑 | ✅ 可设置可编辑 | ❌ 不可编辑 |
| 滚动支持 | 自带滚动 | 需配合 JScrollPane |
| 动态数据 | 直接 addItem/removeItem | 需使用 DefaultListModel |
| 适用场景 | 选项多、空间有限、单选 | 需要多选、选项需直观展示 |
| 事件监听 | ItemListener / ActionListener | ListSelectionListener |

---

## 六、知识点关系图

```
列表组件
├─→ JComboBox（下拉列表框）
│      ├─→ 构造方法：空 / ComboBoxModel / Object[] / Vector
│      ├─→ 常用方法：getSelectedItem / addItem / setEditable
│      ├─→ 事件监听：ItemListener / ActionListener
│      └─→ 特点：折叠显示 / 占空间小 / 单选 / 可编辑
│
└─→ JList（列表框）
       ├─→ 构造方法：空 / ListModel / Object[] / Vector
       ├─→ 选择模式：SINGLE / SINGLE_INTERVAL / MULTIPLE_INTERVAL
       ├─→ 常用方法：getSelectedValue / setSelectionMode
       ├─→ DefaultListModel（动态数据模型）
       │      ├─→ addElement / remove
       │      └─→ 动态增删列表项
       ├─→ JScrollPane（滚动支持）
       ├─→ 事件监听：ListSelectionListener
       └─→ 特点：直接显示 / 支持多选 / 需滚动面板
```

---

## 七、重点总结

### 7.1 必须掌握的知识点

| 知识点 | 重要程度 | 考试频率 | 实际应用 |
|--------|---------|---------|---------|
| JComboBox 构造方法与常用方法 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| JList 构造方法与选择模式 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| DefaultListModel 动态数据操作 | ⭐⭐⭐⭐ | 中 | 高 |
| JComboBox vs JList 区别 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| JList 配合 JScrollPane | ⭐⭐⭐⭐ | 中 | 高 |
| 列表事件监听 | ⭐⭐⭐⭐ | 中 | 高 |

### 7.2 常见面试题

1. **JComboBox 和 JList 的区别是什么？**
2. **JList 如何实现动态增删选项？**
3. **JList 的三种选择模式分别是什么？**
4. **JList 为什么需要 JScrollPane？**
5. **JComboBox 设置为可编辑后有什么效果？**
6. **DefaultListModel 的作用是什么？**

### 7.3 易错点提醒

1. ❌ 忘记将 JList 放入 JScrollPane，导致选项过多时无法滚动
2. ❌ 在 ListSelectionListener 中未使用 `getValueIsAdjusting()` 过滤重复事件
3. ❌ 使用数组构造 JList 后尝试动态增删数据（应使用 DefaultListModel）
4. ❌ 混淆 JComboBox 的 ItemListener 和 ActionListener 触发时机
5. ❌ 在多选模式下使用 `getSelectedValue()` 而非 `getSelectedValuesList()`

---

## 八、学习建议

### 8.1 学习顺序

1. **先学习 JComboBox** → 简单的下拉选择
2. **学习 JList** → 更复杂的列表选择
3. **学习选择模式** → 理解单选与多选
4. **学习 DefaultListModel** → 动态数据操作
5. **对比 JComboBox 与 JList** → 理解各自适用场景

### 8.2 实践建议

1. ✅ 创建一个 JComboBox，练习添加、移除、获取选中项
2. ✅ 创建一个 JList，分别设置三种选择模式，观察行为差异
3. ✅ 使用 DefaultListModel 实现列表的动态增删
4. ✅ 将 JList 放入 JScrollPane，对比有无滚动面板的效果

### 8.3 调试技巧

1. 使用 `getSelectedItem()` / `getSelectedValue()` 在控制台输出选中项
2. 使用 `getItemCount()` / `size()` 检查选项数量
3. 使用 `getSelectedIndex()` 检查选中项的索引位置

---

## 九、扩展阅读

### 9.1 相关知识点

- **Swing 常用窗体**（11.1）
- **常用布局管理器**（11.2）
- **按钮组件**（11.7）
- **事件监听器**（11.9）
- **JScrollPane 滚动面板**

### 9.2 推荐资源

- 《Java 核心技术》卷Ⅱ：Swing 列表组件
- Oracle 官方文档：[JComboBox](https://docs.oracle.com/en/java/javase/25/docs/api/java.desktop/javax/swing/JComboBox.html)
- Oracle 官方文档：[JList](https://docs.oracle.com/en/java/javase/25/docs/api/java.desktop/javax/swing/JList.html)
- Oracle 官方文档：[DefaultListModel](https://docs.oracle.com/en/java/javase/25/docs/api/java.desktop/javax/swing/DefaultListModel.html)

---

## 十、代码清单

示例代码位置：
```
d:\project\java_project\src\My_Java_Lessons.Section11\No11_8\SectionEleven08.java
d:\project\java_project\src\My_Java_Lessons.Section11\No11_8\JComboBoxTest.java
d:\project\java_project\src\My_Java_Lessons.Section11\No11_8\JListTest.java
```

运行示例：
```bash
# 编译
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_8/SectionEleven08.java

# 运行
java -cp out/production/java_project My_Java_Lessons.Section11.No11_8.SectionEleven08

# 编译运行 JComboBoxTest
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_8/JComboBoxTest.java
java -cp out/production/java_project My_Java_Lessons.Section11.No11_8.JComboBoxTest

# 编译运行 JListTest
javac -d out/production/java_project src/My_Java_Lessons.Section11/No11_8/JListTest.java
java -cp out/production/java_project My_Java_Lessons.Section11.No11_8.JListTest
```

---

**📝 最后更新**：2026-05-31
**✏️ 作者**：教学示例
**📚 适用**：Java 初学者，第 11 章第 8 节学习总结
