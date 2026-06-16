package Section11.No11_1;

import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;

public class SectionEleven01 {
    /**
     * 11.1 Swing概述
     * <p>
     * Swing主要用来开发GUI（Graphical User Interface）程序，即图形用户界面，它是应用程序提供给用户操作的图形界面，包括窗口、菜单按钮、工具
     * 栏、列表框、滚动条等图形界面元素，比如经常使用的微信、QQ、浏览器等都是GUI程序。java中针对GUI设计提供了丰富的类库，这些类分别位于java.awt
     * 和javax.swing包中，简称为AWT和Swing。其中AWT是Abstract Window Toolkit的缩写，是抽象窗口工具包，提供了一组用于创建GUI的类和接口。它
     * 是Java平台独立的窗口系统、图形和用户界面组件的工具包，其组件种类有限，无法实现目前复杂的GUI设计所需的所有功能，于是Swing应运而生。Swing是
     * AWT组件的增强版本，提供了更丰富的组件和更好的跨平台支持。Swing组件都是基于Java的，不依赖于操作系统的本地GUI组件，因此在不同平台上
     * 的外观和感觉都是一致的。Swing还提供了更灵活的布局管理器、更丰富的组件和更好的可访问性支持。
     * <p>
     * 一句话总结：
     * Swing是Java Foundation Classes(JFC)的一部分，用于构建图形用户界面(GUI)。Swing是在AWT(Abstract Window Toolkit)基础上
     * 发展而来的，提供了更丰富、更灵活的GUI组件。
     * <p>
     * 线程问题
     * <p>
     * Swing组件必须在事件调度线程(Event Dispatch ThreadEchoServer, 简称EDT)上创建和更新，否则可能导致线程安全问题，如界面闪烁、组件显示异常、
     * 数据不一致等不可预测的行为。因此，在Swing程序中，所有创建和更新Swing组件的代码都应该在事件调度线程上执行。
     * <p>
     * 可以使用SwingUtilities类的方法将代码放到EDT上执行：
     * <p>
     * 方法一：invokeLater()（最常用，异步执行，不阻塞当前线程）
     * SwingUtilities.invokeLater(new Runnable() {
     *     public void run() {
     *         // 创建和更新Swing组件的代码
     *     }
     * });
     * 或使用Lambda表达式简化：
     * SwingUtilities.invokeLater(() -> {
     *     // 创建和更新Swing组件的代码
     * });
     * 或使用方法引用（当构造方法中包含GUI创建代码时）：
     * SwingUtilities.invokeLater(class_name::new);
     * <p>
     * 方法二：invokeAndWait()（同步执行，阻塞当前线程直到EDT执行完毕）
     * SwingUtilities.invokeAndWait(() -> {
     *     // 创建和更新Swing组件的代码
     * });
     * 注意：invokeAndWait() 不能在EDT内部调用，否则会死锁！
     *
     * <p>
     * ==============================================================================
     * 11.1.1 Swing特点
     * ==============================================================================
     * <p>
     * 原来的AWT组件来自java.awt包，当含有AWT组件的Java应用程序在不同的平台上执行时，每个平台的GUI组件显示效果都可能有所不同。但是在不同平台上
     * 运行使用Swing开发的应用程序时，就可以统一GUI组件的显示风格，因为Swing组件允许开发人员在跨平台时指定统一的外观和风格。
     * Swing组件是完全由Java编写的，不依赖于操作系统的本地GUI组件，因此在不同平台上外观和感觉都是一致的。由于Java是不依赖于操作系统的跨平台语言，
     * 因此Swing组件可以运行在任何支持Java的平台上，基于这些特性，通常将Swing组件称为"轻量级组件"。相反，依赖于本地平台的组件被称为"重量级组件"，
     * 如AWT组件。
     * <p>
     * Swing具有以下重要特点：
     * <p>
     * 1. Swing是Java Foundation Classes(JFC)的一部分，是AWT的扩展
     * - JFC包含了Swing、Accessibility API、Java 2D、Drag and Drop等功能
     * - Swing继承了AWT的事件模型和布局管理器
     * <p>
     * 2. Swing组件是轻量级组件(lightweight)，不依赖本地平台
     * - 轻量级组件完全由Java绘制，不依赖操作系统的本地GUI组件
     * - AWT组件是重量级组件(heavyweight)，依赖本地平台的GUI组件
     * - 轻量级组件在不同平台上外观一致，而重量级组件在不同平台上外观不同
     * <p>
     * 3. Swing采用MVC设计模式
     * - Model(模型)：负责管理数据和状态
     * - View(视图)：负责展示数据
     * - Controller(控制器)：负责处理用户交互
     * - MVC模式使Swing组件的数据、展示和逻辑分离，便于维护和扩展
     * <p>
     * 4. Swing支持可插拔外观(Pluggable Look and Feel)
     * - 可以在运行时切换应用程序的外观风格
     * - 支持多种外观：Metal(默认)、Nimbus、Windows、Motif等
     * - 使用UIManager.setLookAndFeel()方法切换外观
     * <p>
     * 5. Swing组件都以"J"开头
     * - 例如：JButton、JLabel、JFrame、JPanel等
     * - 这是为了与AWT组件区分(如Button、Label、Frame、Panel)
     * <p>
     * <p>
     * ==============================================================================
     * 11.1.2 Swing包
     * ==============================================================================
     * <p>
     * 为了有效了解Swing组件，需要了解Swing包的层次结构和继承关系。其中比较重要的类是Component类（java.awt.Component 组件类），Container
     * 类（java.awt.Container 容器类），JComponent类（javax.swing.JComponent 组件类，所有Swing组件的父类）层次架构与继承关系如下：
     * <p>
     * java.lang.Object
     * |
     * +-- java.awt.Component
     * |
     * +-- java.awt.Container
     * |
     * +-- java.awt.Window
     * |     |
     * |     +-- java.awt.Frame
     * |     |     |
     * |     |     +-- javax.swing.JFrame
     * |     |
     * |     +-- java.awt.Dialog
     * |           |
     * |           +-- javax.swing.JDialog
     * |
     * +-- java.awt.Panel
     * |
     * +-- java.awt.Applet
     * |
     * +-- javax.swing.JApplet
     * |
     * +-- javax.swing.JPanel
     * <p>
     * javax.swing.JComponent (所有非顶层Swing组件的父类)
     * |
     * +-- javax.swing.JPanel
     * +-- javax.swing.JLabel
     * +-- javax.swing.JButton
     * +-- javax.swing.JTextField
     * +-- javax.swing.JTextArea
     * +-- javax.swing.JRadioButton
     * +-- javax.swing.JCheckBox
     * +-- javax.swing.JComboBox
     * +-- javax.swing.JList
     * +-- javax.swing.JTable
     * +-- javax.swing.JTree
     * +-- javax.swing.JFileChooser
     * +-- javax.swing.JMenuBar
     * +-- javax.swing.JMenu
     * +-- javax.swing.JMenuItem
     * +-- javax.swing.JPopupMenu
     * +-- javax.swing.JScrollPane
     * +-- javax.swing.JTabbedPane
     * +-- javax.swing.JToolBar
     * +-- javax.swing.JSplitPane
     * <p>
     * Swing相关的包主要有以下几个：
     * <p>
     * | 包名                  | 功能描述                                       |
     * |-----------------------|------------------------------------------------|
     * | javax.swing           | 核心组件包，包含所有Swing组件类                |
     * | javax.swing.event     | Swing事件包，包含Swing特有的事件和监听器       |
     * | java.awt              | AWT包，提供布局管理器和基本GUI功能             |
     * | java.awt.event        | AWT事件包，包含事件类和事件监听器接口          |
     * <p>
     * javax.swing包中的核心类：
     * - 顶层容器：JFrame、JDialog、JApplet、JWindow
     * - 中间容器：JPanel、JScrollPane、JTabbedPane、JToolBar、JSplitPane
     * - 基本组件：JLabel、JButton、JTextField、JTextArea、JRadioButton、JCheckBox
     * - 选择组件：JComboBox、JList、JTable、JTree、JFileChooser
     * - 菜单组件：JMenuBar、JMenu、JMenuItem、JPopupMenu
     * <p>
     * <p>
     * ==============================================================================
     * 11.1.3 常用Swing组件概述
     * ==============================================================================
     * <p>
     * Swing组件按照功能层次可以分为三类：
     * <p>
     * 1. 顶层容器(Top-Level Container)
     * 顶层容器是Swing GUI的根容器，每个Swing GUI程序至少需要一个顶层容器。
     * - JFrame：主窗口，最常用的顶层容器
     * - JDialog：对话框窗口
     * - JApplet：Java小程序(已过时)
     * - JWindow：无边框窗口
     * <p>
     * 2. 中间容器(Intermediate Container)
     * 中间容器用于组织和布局基本组件，不能独立显示，必须添加到顶层容器中。
     * - JPanel：面板，最常用的中间容器
     * - JScrollPane：滚动面板，为组件提供滚动功能
     * - JTabbedPane：选项卡面板
     * - JSplitPane：分割面板
     * - JToolBar：工具栏
     * <p>
     * 3. 基本组件(Atomic Component)
     * 基本组件是直接与用户交互的组件，必须添加到中间容器或顶层容器中。
     * - JLabel：标签，显示文本或图标
     * - JButton：按钮
     * - JTextField：单行文本框
     * - JTextArea：多行文本框
     * - JRadioButton：单选按钮
     * - JCheckBox：复选框
     * - JComboBox：下拉列表
     * - JList：列表
     * <p>
     * <p>
     * ==============================================================================
     * Swing组件层次结构
     * ==============================================================================
     * <p>
     * Component (java.awt)
     * |
     * Container (java.awt)
     * /           \
     * Window              Panel
     * /    \                |
     * Frame   Dialog      Applet
     * |       |            |
     * JFrame  JDialog     JApplet
     * \
     * JComponent (javax.swing)
     * /    |    \
     * JPanel  JLabel  JButton
     * ...
     * <p>
     * - 所有Swing组件都继承自java.awt.Component类
     * - 顶层容器(JFrame, JDialog, JApplet)继承自java.awt.Window或java.awt.Panel
     * - 非顶层Swing组件都继承自javax.swing.JComponent类
     * - JComponent类继承自java.awt.Container类
     * <p>
     * <p>
     * ==============================================================================
     * EDT(Event Dispatch ThreadEchoServer)事件分发线程
     * ==============================================================================
     * <p>
     * Swing是单线程的GUI框架，所有GUI操作都应该在事件分发线程(EDT)上执行。
     * - 初始的EDT由Swing自动创建
     * - 使用SwingUtilities.invokeLater()在EDT上执行代码
     * - 使用SwingUtilities.invokeAndWait()在EDT上同步执行代码
     * - 在EDT上不要执行耗时操作，否则会导致界面卡顿
     * - 耗时操作应该使用SwingWorker或单独的线程执行
     * <p>
     * 正确的Swing程序启动方式：
     * SwingUtilities.invokeLater(() -> {
     * // 创建和显示GUI
     * });
     */

    public static void main(String[] args) {
        // ========================================================================
        // 第一部分：输出Swing组件的继承链信息
        // 说明：通过控制台输出，展示各个Swing组件的类继承关系
        //       帮助理解"JComponent是所有非顶层Swing组件的父类"这个概念
        // ========================================================================
        System.out.println("===== Swing组件层次结构 =====");

        // JFrame的继承链：JFrame -> Frame -> Window -> Container -> Component -> Object
        // JFrame继承自java.awt.Frame，Frame继承自Window，Window继承自Container
        // Container继承自Component，Component是所有GUI组件的根类
        System.out.println("JFrame 继承链：");
        System.out.println("  JFrame -> Frame -> Window -> Container -> Component -> Object");

        // JPanel的继承链：JPanel -> JComponent -> Container -> Component -> Object
        // JPanel继承自JComponent，而不是直接继承自Container
        System.out.println("JPanel 继承链：");
        System.out.println("  JPanel -> JComponent -> Container -> Component -> Object");

        // JButton的继承链：JButton -> AbstractButton -> JComponent -> Container -> Component -> Object
        // JButton继承自AbstractButton（抽象按钮类），AbstractButton再继承自JComponent
        System.out.println("JButton 继承链：");
        System.out.println("  JButton -> AbstractButton -> JComponent -> Container -> Component -> Object");

        // JLabel的继承链：JLabel -> JComponent -> Container -> Component -> Object
        // JLabel直接继承自JComponent
        System.out.println("JLabel 继承链：");
        System.out.println("  JLabel -> JComponent -> Container -> Component -> Object");

        // ========================================================================
        // 第二部分：获取并输出系统中可用的外观(Look and Feel)
        // 说明：演示Swing支持的多种外观风格，体现"可插拔外观"特点
        //       不同外观会让程序界面看起来完全不同
        // ========================================================================
        System.out.println("\n===== 可用外观(Look and Feel) =====");

        // UIManager.getInstalledLookAndFeels() 获取当前系统中所有已安装的外观信息
        // 返回一个 LookAndFeelInfo 数组，每个元素包含一个外观的名称和类名
        UIManager.LookAndFeelInfo[] lookAndFeels = UIManager.getInstalledLookAndFeels();

        // 遍历所有外观，输出名称和对应的类名
        for (UIManager.LookAndFeelInfo laf : lookAndFeels) {
            System.out.println("  名称：" + laf.getName());           // 输出外观名称（如 "Nimbus"、"Windows"）
            System.out.println("    类名：" + laf.getClassName());    // 输出外观类的完整类名
        }

        // 获取并输出当前正在使用的外观
        // UIManager.getLookAndFeel() 返回当前活动的LookAndFeel对象
        System.out.println("\n当前外观：" + UIManager.getLookAndFeel().getName());                // 获取当前外观名称
        System.out.println("当前外观类名：" + UIManager.getLookAndFeel().getClass().getName());    // 获取当前外观类名

        // ========================================================================
        // 第三部分：创建并显示一个简单的JFrame窗口
        // 说明：演示Swing程序的标准写法
        //       必须在SwingUtilities.invokeLater()中创建GUI，确保在EDT线程上执行
        // ========================================================================
        System.out.println("\n===== 简单JFrame窗口示例 =====");

        // SwingUtilities.invokeLater() 的作用：
        // 将后面的代码提交给"事件分发线程(EDT)"执行
        // 为什么必须这样做？因为Swing是单线程GUI框架，所有界面操作必须在同一个线程上执行
        // 如果不这样做，界面可能会出现显示异常、闪烁甚至崩溃
        SwingUtilities.invokeLater(() -> {                           // 在EDT上执行

            // 第一步：创建JFrame窗口对象
            // 参数 "Swing概述 - 第一个Swing窗口" 是窗口标题栏显示的文字
            JFrame frame = new JFrame("Swing概述 - 第一个Swing窗口");       // 创建JFrame窗口

            // 第二步：设置窗口大小
            // 参数 400 表示宽度为400像素，300 表示高度为300像素
            frame.setSize(400, 300);                             // 设置窗口大小

            // 第三步：设置窗口在屏幕上的位置
            // setLocationRelativeTo(null) 表示窗口相对于屏幕居中显示
            // 参数为 null 表示相对于整个屏幕，而不是相对于某个组件
            frame.setLocationRelativeTo(null);                                // 设置窗口位置

            // 第四步：设置窗口关闭按钮的行为
            // JFrame.EXIT_ON_CLOSE 表示：点击关闭按钮时，整个程序退出
            // 其他可选值：
            //   HIDE_ON_CLOSE：隐藏窗口（默认值）
            //   DISPOSE_ON_CLOSE：关闭窗口并释放资源
            //   DO_NOTHING_ON_CLOSE：不执行任何操作
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);             // 设置关闭操作

            // 第五步：创建一个JLabel标签组件
            // 参数 "Hello, Swing!" 是标签显示的文字
            // 参数 SwingConstants.CENTER 表示文字在标签内居中显示
            JLabel label = new JLabel("Hello, Swing!", SwingConstants.CENTER);      // 创建JLabel标签

            // 第六步：设置标签的字体
            // new Font("微软雅黑", Font.PLAIN, 24) 表示：
            //   第一个参数 "微软雅黑"：字体名称
            //   第二个参数 Font.PLAIN：字体样式（PLAIN=普通，BOLD=粗体，ITALIC=斜体）
            //   第三个参数 24：字体大小（24号字）
            label.setFont(new Font("微软雅黑", Font.PLAIN, 24));     // 设置字体

            // 第七步：将标签添加到窗口中
            // 注意：实际上是添加到窗口的"内容面板"上，但frame.add()会自动处理
            frame.add(label);                                                 // 添加标签到窗口

            // 第八步：显示窗口
            // 窗口创建后默认是隐藏的，必须调用 setVisible(true) 用户才能看到
            frame.setVisible(true);                                           // 设置窗口可见

            // 以下是在控制台输出窗口的各种属性信息
            System.out.println("JFrame 已在EDT上创建并显示");                    // 输出创建和显示信息
            System.out.println("窗口标题：" + frame.getTitle());                // 输出窗口标题
            System.out.println("窗口大小：" + frame.getWidth() + " x " + frame.getHeight());       // 输出窗口大小
            System.out.println("内容面板类型：" + frame.getContentPane().getClass().getName());     // 输出内容面板类型
        });

        // ========================================================================
        // 第四部分：输出Swing相关包和关键类
        // 说明：整理展示Swing框架中常用的包、容器、组件、事件监听器
        //       帮助初学者建立对Swing整体结构的认识
        // ========================================================================
        System.out.println("\n===== Swing相关包和关键类 =====");

        // javax.swing 包中的顶层容器（可以独立显示的窗口）
        System.out.println("javax.swing 包中的顶层容器：");
        System.out.println("  JFrame - 主窗口");
        System.out.println("  JDialog - 对话框");
        System.out.println("  JWindow - 无边框窗口");
        System.out.println("  JApplet - 小程序(已过时)");

        // javax.swing 包中的中间容器（用于组织和布局组件，不能独立显示）
        System.out.println("javax.swing 包中的中间容器：");
        System.out.println("  JPanel - 面板");
        System.out.println("  JScrollPane - 滚动面板");
        System.out.println("  JSplitPane - 分割面板");
        System.out.println("  JTabbedPane - 选项卡面板");
        System.out.println("  JToolBar - 工具栏");

        // javax.swing 包中的基本组件（直接与用户交互的控件）
        System.out.println("javax.swing 包中的基本组件：");
        System.out.println("  JLabel - 标签");
        System.out.println("  JButton - 按钮");
        System.out.println("  JTextField - 单行文本框");
        System.out.println("  JTextArea - 多行文本框");
        System.out.println("  JRadioButton - 单选按钮");
        System.out.println("  JCheckBox - 复选框");
        System.out.println("  JComboBox - 下拉列表");
        System.out.println("  JList - 列表");

        // javax.swing.event 包中的事件监听器接口（处理Swing特有的事件）
        System.out.println("javax.swing.event 包中的事件接口：");
        System.out.println("  DocumentListener - 文档事件监听器");
        System.out.println("  ListSelectionListener - 列表选择事件监听器");
        System.out.println("  ChangeListener - 状态变化事件监听器");
        System.out.println("  TableModelListener - 表格模型事件监听器");

        // java.awt 包中的布局管理器（控制组件在容器中的排列方式）
        System.out.println("java.awt 包中的布局管理器：");
        System.out.println("  FlowLayout - 流布局");
        System.out.println("  BorderLayout - 边界布局");
        System.out.println("  GridLayout - 网格布局");
        System.out.println("  CardLayout - 卡片布局");
        System.out.println("  GridBagLayout - 网格袋布局");

        // java.awt.event 包中的事件监听器接口（处理用户交互事件）
        System.out.println("java.awt.event 包中的事件监听器：");
        System.out.println("  ActionListener - 动作事件监听器");
        System.out.println("  MouseListener - 鼠标事件监听器");
        System.out.println("  KeyListener - 键盘事件监听器");
        System.out.println("  WindowListener - 窗口事件监听器");
    }
}
