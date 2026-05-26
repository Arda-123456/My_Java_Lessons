package Section11.No11_1;

import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;

public class SectionEleven01 {
    /**
     * 11.1 Swing概述
     *
     * Swing是Java Foundation Classes(JFC)的一部分，用于构建图形用户界面(GUI)。Swing是在AWT(Abstract Window Toolkit)基础上
     * 发展而来的，提供了更丰富、更灵活的GUI组件。
     *
     *
     * ==============================================================================
     * 11.1.1 Swing特点
     * ==============================================================================
     *
     * Swing具有以下重要特点：
     *
     * 1. Swing是Java Foundation Classes(JFC)的一部分，是AWT的扩展
     *    - JFC包含了Swing、Accessibility API、Java 2D、Drag and Drop等功能
     *    - Swing继承了AWT的事件模型和布局管理器
     *
     * 2. Swing组件是轻量级组件(lightweight)，不依赖本地平台
     *    - 轻量级组件完全由Java绘制，不依赖操作系统的本地GUI组件
     *    - AWT组件是重量级组件(heavyweight)，依赖本地平台的GUI组件
     *    - 轻量级组件在不同平台上外观一致，而重量级组件在不同平台上外观不同
     *
     * 3. Swing采用MVC设计模式
     *    - Model(模型)：负责管理数据和状态
     *    - View(视图)：负责展示数据
     *    - Controller(控制器)：负责处理用户交互
     *    - MVC模式使Swing组件的数据、展示和逻辑分离，便于维护和扩展
     *
     * 4. Swing支持可插拔外观(Pluggable Look and Feel)
     *    - 可以在运行时切换应用程序的外观风格
     *    - 支持多种外观：Metal(默认)、Nimbus、Windows、Motif等
     *    - 使用UIManager.setLookAndFeel()方法切换外观
     *
     * 5. Swing组件都以"J"开头
     *    - 例如：JButton、JLabel、JFrame、JPanel等
     *    - 这是为了与AWT组件区分(如Button、Label、Frame、Panel)
     *
     *
     * ==============================================================================
     * 11.1.2 Swing包
     * ==============================================================================
     *
     * Swing相关的包主要有以下几个：
     *
     * | 包名                  | 功能描述                                       |
     * |-----------------------|------------------------------------------------|
     * | javax.swing           | 核心组件包，包含所有Swing组件类                |
     * | javax.swing.event     | Swing事件包，包含Swing特有的事件和监听器       |
     * | java.awt              | AWT包，提供布局管理器和基本GUI功能             |
     * | java.awt.event        | AWT事件包，包含事件类和事件监听器接口          |
     *
     * javax.swing包中的核心类：
     * - 顶层容器：JFrame、JDialog、JApplet、JWindow
     * - 中间容器：JPanel、JScrollPane、JTabbedPane、JToolBar、JSplitPane
     * - 基本组件：JLabel、JButton、JTextField、JTextArea、JRadioButton、JCheckBox
     * - 选择组件：JComboBox、JList、JTable、JTree、JFileChooser
     * - 菜单组件：JMenuBar、JMenu、JMenuItem、JPopupMenu
     *
     *
     * ==============================================================================
     * 11.1.3 常用Swing组件概述
     * ==============================================================================
     *
     * Swing组件按照功能层次可以分为三类：
     *
     * 1. 顶层容器(Top-Level Container)
     *    顶层容器是Swing GUI的根容器，每个Swing GUI程序至少需要一个顶层容器。
     *    - JFrame：主窗口，最常用的顶层容器
     *    - JDialog：对话框窗口
     *    - JApplet：Java小程序(已过时)
     *    - JWindow：无边框窗口
     *
     * 2. 中间容器(Intermediate Container)
     *    中间容器用于组织和布局基本组件，不能独立显示，必须添加到顶层容器中。
     *    - JPanel：面板，最常用的中间容器
     *    - JScrollPane：滚动面板，为组件提供滚动功能
     *    - JTabbedPane：选项卡面板
     *    - JSplitPane：分割面板
     *    - JToolBar：工具栏
     *
     * 3. 基本组件(Atomic Component)
     *    基本组件是直接与用户交互的组件，必须添加到中间容器或顶层容器中。
     *    - JLabel：标签，显示文本或图标
     *    - JButton：按钮
     *    - JTextField：单行文本框
     *    - JTextArea：多行文本框
     *    - JRadioButton：单选按钮
     *    - JCheckBox：复选框
     *    - JComboBox：下拉列表
     *    - JList：列表
     *
     *
     * ==============================================================================
     * 补充知识点：Swing组件层次结构
     * ==============================================================================
     *
     *                    Component (java.awt)
     *                        |
     *               Container (java.awt)
     *                  /           \
     *          Window              Panel
     *          /    \                |
     *      Frame   Dialog      Applet
     *        |       |            |
     *     JFrame  JDialog     JApplet
     *                               \
     *                            JComponent (javax.swing)
     *                           /    |    \
     *                     JPanel  JLabel  JButton
     *                                ...
     *
     * - 所有Swing组件都继承自java.awt.Component类
     * - 顶层容器(JFrame, JDialog, JApplet)继承自java.awt.Window或java.awt.Panel
     * - 非顶层Swing组件都继承自javax.swing.JComponent类
     * - JComponent类继承自java.awt.Container类
     *
     *
     * ==============================================================================
     * 补充知识点：EDT(Event Dispatch Thread)事件分发线程
     * ==============================================================================
     *
     * Swing是单线程的GUI框架，所有GUI操作都应该在事件分发线程(EDT)上执行。
     * - 初始的EDT由Swing自动创建
     * - 使用SwingUtilities.invokeLater()在EDT上执行代码
     * - 使用SwingUtilities.invokeAndWait()在EDT上同步执行代码
     * - 在EDT上不要执行耗时操作，否则会导致界面卡顿
     * - 耗时操作应该使用SwingWorker或单独的线程执行
     *
     * 正确的Swing程序启动方式：
     * SwingUtilities.invokeLater(() -> {
     *     // 创建和显示GUI
     * });
     */

    public static void main(String[] args) {
        System.out.println("===== Swing组件层次结构 =====");

        System.out.println("JFrame 继承链：");
        System.out.println("  JFrame -> Frame -> Window -> Container -> Component -> Object");
        System.out.println("JPanel 继承链：");
        System.out.println("  JPanel -> JComponent -> Container -> Component -> Object");
        System.out.println("JButton 继承链：");
        System.out.println("  JButton -> AbstractButton -> JComponent -> Container -> Component -> Object");
        System.out.println("JLabel 继承链：");
        System.out.println("  JLabel -> JComponent -> Container -> Component -> Object");

        System.out.println("\n===== 可用外观(Look and Feel) =====");

        UIManager.LookAndFeelInfo[] lookAndFeels = UIManager.getInstalledLookAndFeels();
        for (UIManager.LookAndFeelInfo laf : lookAndFeels) {
            System.out.println("  名称：" + laf.getName());
            System.out.println("    类名：" + laf.getClassName());
        }

        System.out.println("\n当前外观：" + UIManager.getLookAndFeel().getName());
        System.out.println("当前外观类名：" + UIManager.getLookAndFeel().getClass().getName());

        System.out.println("\n===== Swing相关包和关键类 =====");

        System.out.println("javax.swing 包中的顶层容器：");
        System.out.println("  JFrame - 主窗口");
        System.out.println("  JDialog - 对话框");
        System.out.println("  JWindow - 无边框窗口");
        System.out.println("  JApplet - 小程序(已过时)");

        System.out.println("javax.swing 包中的中间容器：");
        System.out.println("  JPanel - 面板");
        System.out.println("  JScrollPane - 滚动面板");
        System.out.println("  JSplitPane - 分割面板");
        System.out.println("  JTabbedPane - 选项卡面板");
        System.out.println("  JToolBar - 工具栏");

        System.out.println("javax.swing 包中的基本组件：");
        System.out.println("  JLabel - 标签");
        System.out.println("  JButton - 按钮");
        System.out.println("  JTextField - 单行文本框");
        System.out.println("  JTextArea - 多行文本框");
        System.out.println("  JRadioButton - 单选按钮");
        System.out.println("  JCheckBox - 复选框");
        System.out.println("  JComboBox - 下拉列表");
        System.out.println("  JList - 列表");

        System.out.println("javax.swing.event 包中的事件接口：");
        System.out.println("  DocumentListener - 文档事件监听器");
        System.out.println("  ListSelectionListener - 列表选择事件监听器");
        System.out.println("  ChangeListener - 状态变化事件监听器");
        System.out.println("  TableModelListener - 表格模型事件监听器");

        System.out.println("java.awt 包中的布局管理器：");
        System.out.println("  FlowLayout - 流布局");
        System.out.println("  BorderLayout - 边界布局");
        System.out.println("  GridLayout - 网格布局");
        System.out.println("  CardLayout - 卡片布局");
        System.out.println("  GridBagLayout - 网格袋布局");

        System.out.println("java.awt.event 包中的事件监听器：");
        System.out.println("  ActionListener - 动作事件监听器");
        System.out.println("  MouseListener - 鼠标事件监听器");
        System.out.println("  KeyListener - 键盘事件监听器");
        System.out.println("  WindowListener - 窗口事件监听器");

        System.out.println("\n===== 简单JFrame窗口示例 =====");

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Swing概述 - 第一个Swing窗口");
            frame.setSize(400, 300);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JLabel label = new JLabel("Hello, Swing!", SwingConstants.CENTER);
            label.setFont(new Font("微软雅黑", Font.PLAIN, 24));
            frame.add(label);

            frame.setVisible(true);
            System.out.println("JFrame 已在EDT上创建并显示");
            System.out.println("窗口标题：" + frame.getTitle());
            System.out.println("窗口大小：" + frame.getWidth() + " x " + frame.getHeight());
            System.out.println("内容面板类型：" + frame.getContentPane().getClass().getName());
        });
    }
}
