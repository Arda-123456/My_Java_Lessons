package My_Java_Lessons.Section15;

import java.awt.*;
import javax.swing.*;

/**
 * 15.1 Java 绘图基础
 * <p>
 * 本节介绍 Java 中三种绘图相关的类：
 * <ul>
 *   <li>{@link Graphics}    —— AWT 绘图类，提供基本的绘图方法（线段、矩形、椭圆、文字等）</li>
 *   <li>{@link Graphics2D} —— Graphics 的子类，提供更强大的绘图功能（抗锯齿、旋转、渐变填充等）</li>
 *   <li>{@link Canvas}     —— AWT 绘图组件，通过重写 paint() 方法进行绘图</li>
 * </ul>
 * <p>
 * <b>核心原理</b>：
 * Java 的绘图必须在组件的绘图方法中进行：
 * <ul>
 *   <li>Swing 组件（JPanel）：重写 {@code paintComponent(Graphics g)}</li>
 *   <li>AWT 组件（Canvas）：重写 {@code paint(Graphics g)}</li>
 * </ul>
 * Graphics 对象由 JVM 自动创建并传入，开发者不能手动 new Graphics()。
 * 如需刷新画面，调用 {@code repaint()} 方法通知 JVM 重新调用绘图方法。
 * <p>
 * <b>教材对应</b>：15.1.1 Graphics 绘图类 / 15.1.2 Graphics2D 绘图类 / 15.1.3 Canvas 绘图类
 *
 * @see Graphics
 * @see Graphics2D
 * @see Canvas
 */
public class SectionFifteen01 extends JFrame {

    /**
     * 构造函数 —— 搭建窗口并添加三个绘图演示面板
     */
    public SectionFifteen01() {
        setTitle("15.1 Java 绘图基础 —— Graphics / Graphics2D / Canvas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(1, 3, 10, 10));  // 1行3列，间距10px

        // 添加三个绘图面板
        add(new GraphicsBasicPanel());     // 15.1.1 Graphics 基础绘图
        add(new Graphics2DPanel());        // 15.1.2 Graphics2D 高级绘图
        add(new CanvasDrawingPanel());     // 15.1.3 Canvas 绘图组件

        setSize(1200, 500);
        setLocationRelativeTo(null);       // 窗口居中
    }

    // ═══════════════════════════════════════════════════════════════════
    //  15.1.1  Graphics 绘图类
    // ═══════════════════════════════════════════════════════════════════

    /**
     * Graphics 基础绘图演示面板
     * <p>
     * Graphics 是 Java 绘图的核心类，位于 java.awt 包。
     * 它提供了以下基本绘图方法：
     * <pre>
     *   drawLine(x1, y1, x2, y2)          —— 绘制线段
     *   drawRect(x, y, width, height)     —— 绘制矩形（空心）
     *   fillRect(x, y, width, height)     —— 绘制矩形（实心）
     *   drawOval(x, y, width, height)     —— 绘制椭圆（空心）
     *   fillOval(x, y, width, height)     —— 绘制椭圆（实心）
     *   drawString(str, x, y)             —— 绘制文字
     *   setColor(Color c)                 —— 设置绘图颜色
     *   setFont(Font f)                   —— 设置文字字体
     * </pre>
     * <p>
     * <b>重要</b>：在 Swing 中绘图必须重写 JPanel 的 paintComponent() 方法，
     * 而不是 paint() 方法。paint() 会覆盖子组件的绘制。
     */
    static class GraphicsBasicPanel extends JPanel {

        /**
         * 重写 paintComponent —— Swing 组件的核心绘图方法
         * <p>
         * JVM 在以下情况自动调用此方法：
         * <ul>
         *   <li>组件首次显示时</li>
         *   <li>窗口被遮挡后重新显示时</li>
         *   <li>调用 repaint() 方法时</li>
         * </ul>
         *
         * @param g Graphics 对象，由 JVM 自动创建并传入
         */
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);  // ⚠️ 必须先调用父类方法清除背景
            Graphics2D g2d = (Graphics2D) g;  // 转为 Graphics2D 以使用 setStroke

            // ─── 1. 绘制标题 ───
            g2d.setFont(new Font("SansSerif", Font.BOLD, 15));
            g2d.setColor(new Color(40, 40, 40));
            g2d.drawString("15.1.1  Graphics 基础绘图", 15, 25);

            // ─── 2. 绘制线段 drawLine(x1, y1, x2, y2) ───
            g2d.setColor(Color.BLUE);
            g2d.setStroke(new BasicStroke(2f));
            g2d.drawLine(15, 50, 300, 50);                 // 水平线
            g2d.drawLine(15, 65, 160, 120);                // 斜线

            // ─── 3. 绘制矩形 drawRect / fillRect ───
            g2d.setColor(Color.RED);
            g2d.drawRect(15, 140, 140, 70);                // 空心矩形
            g2d.setColor(new Color(255, 100, 100, 80));    // 半透明红色（alpha=80）
            g2d.fillRect(175, 140, 140, 70);               // 实心矩形

            // ─── 4. 绘制椭圆 drawOval / fillOval ───
            g2d.setColor(new Color(30, 160, 30));
            g2d.setStroke(new BasicStroke(2f));
            g2d.drawOval(15, 230, 140, 70);                // 空心椭圆
            g2d.setColor(new Color(100, 200, 100, 80));    // 半透明绿色
            g2d.fillOval(175, 230, 140, 70);               // 实心椭圆

            // ─── 5. 绘制圆形（宽高相等的椭圆） ───
            g2d.setColor(new Color(220, 140, 0));
            g2d.setStroke(new BasicStroke(2f));
            g2d.drawOval(15, 320, 70, 70);                 // 空心圆
            g2d.fillOval(100, 320, 70, 70);                // 实心圆

            // ─── 6. 绘制文字 drawString(str, x, y) ───
            // 注意：y 坐标是文字的基线（baseline），不是文字顶部
            g2d.setColor(Color.DARK_GRAY);
            g2d.setFont(new Font("Serif", Font.ITALIC, 18));
            g2d.drawString("Font: Serif Italic 18", 15, 420);

            g2d.setFont(new Font("Monospaced", Font.BOLD, 15));
            g2d.setColor(new Color(0, 100, 180));
            g2d.drawString("Monospaced Bold 15", 15, 450);
        }
    }

    // ═══════════════════════════════════════════════════════════════════
    //  15.1.2  Graphics2D 绘图类
    // ═══════════════════════════════════════════════════════════════════

    /**
     * Graphics2D 高级绘图演示面板
     * <p>
     * Graphics2D 是 Graphics 的子类，提供更强大的绘图功能：
     * <pre>
     *   setRenderingHints()     —— 设置渲染提示（如抗锯齿）
     *   setStroke(Stroke s)     —— 设置画笔样式（线宽、虚线等）
     *   setPaint(Paint p)       —— 设置填充方式（渐变色、纹理等）
     *   rotate(theta, x, y)     —— 旋转绘图坐标系
     *   draw(Shape s)           —— 绘制 Shape 对象
     *   fill(Shape s)           —— 填充 Shape 对象
     * </pre>
     * <p>
     * <b>获取方式</b>：将 paintComponent() 的参数强制转型为 Graphics2D：
     * <pre>
     *   Graphics2D g2d = (Graphics2D) g;
     * </pre>
     */
    static class Graphics2DPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            // ⚠️ 关键步骤：将 Graphics 转型为 Graphics2D
            Graphics2D g2d = (Graphics2D) g;

            // ─── 1. 标题 ───
            g2d.setFont(new Font("SansSerif", Font.BOLD, 15));
            g2d.setColor(new Color(40, 40, 40));
            g2d.drawString("15.1.2  Graphics2D 高级绘图", 15, 25);

            // ─── 2. 抗锯齿 RenderingHints ───
            // 对比：左边不开启抗锯齿，右边开启抗锯齿
            g2d.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_OFF);
            g2d.setColor(Color.BLUE);
            g2d.setStroke(new BasicStroke(2f));
            g2d.drawOval(15, 45, 100, 100);              // 锯齿明显

            g2d.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setColor(Color.BLUE);
            g2d.drawOval(140, 45, 100, 100);             // 边缘平滑
            // 标注
            g2d.setFont(new Font("SansSerif", Font.PLAIN, 11));
            g2d.setColor(Color.GRAY);
            g2d.drawString("无抗锯齿", 35, 158);
            g2d.drawString("开启抗锯齿", 155, 158);

            // ─── 3. 粗线条 BasicStroke ───
            g2d.setStroke(new BasicStroke(5f));
            g2d.setColor(new Color(220, 50, 50));
            g2d.drawLine(15, 180, 310, 180);             // 5px 粗线

            float[] dashPattern = {12f, 6f, 4f, 6f};
            g2d.setStroke(new BasicStroke(
                    3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND,
                    10f, dashPattern, 0f));
            g2d.setColor(new Color(50, 150, 50));
            g2d.drawLine(15, 205, 310, 205);             // 自定义虚线

            // ─── 4. 渐变填充 GradientPaint ───
            GradientPaint gradient = new GradientPaint(
                    15, 230, Color.CYAN,                  // 起点：青色
                    310, 300, Color.MAGENTA);              // 终点：品红
            g2d.setPaint(gradient);
            g2d.setStroke(new BasicStroke(1f));
            g2d.fillRoundRect(15, 230, 300, 70, 20, 20); // 渐变填充圆角矩形

            // ─── 5. 旋转变换 rotate ───
            var savedTransform = g2d.getTransform();
            g2d.rotate(Math.toRadians(12), 165, 370);    // 绕中心旋转 12°
            g2d.setColor(new Color(255, 165, 0, 150));   // 半透明橙色
            g2d.fillRoundRect(85, 340, 160, 55, 12, 12); // 旋转后的圆角矩形
            g2d.setTransform(savedTransform);             // 恢复变换状态

            // ─── 6. 绘制半透明叠加图形 ───
            g2d.setColor(new Color(0, 0, 255, 60));      // alpha=60 半透明蓝
            g2d.fillOval(30, 340, 120, 95);
            g2d.setColor(new Color(255, 0, 0, 60));      // alpha=60 半透明红
            g2d.fillOval(110, 340, 120, 95);
        }
    }

    // ═══════════════════════════════════════════════════════════════════
    //  15.1.3  Canvas 绘图类
    // ═══════════════════════════════════════════════════════════════════

    /**
     * AWT Canvas 绘图演示
     * <p>
     * Canvas 是 AWT 提供的绘图组件（不是 Swing 组件）。
     * <p>
     * <b>Canvas vs JPanel 对比</b>：
     * <pre>
     *   | 对比项     | Canvas (AWT)          | JPanel (Swing)          |
     *   |-----------|----------------------|-------------------------|
     *   | 所属框架   | AWT (java.awt)       | Swing (javax.swing)     |
     *   | 绘图方法   | paint(Graphics g)    | paintComponent(Graphics g) |
     *   | 双缓冲     | 需要手动实现          | 默认开启                |
     *   | 轻量级     | 重量级组件            | 轻量级组件              |
     *   | 推荐度     | 了解即可              | 推荐使用                |
     * </pre>
     * <p>
     * <b>注意</b>：Canvas 的绘图方法是 paint()，而 JPanel 的绘图方法是 paintComponent()。
     * 在现代 Swing 开发中，推荐使用 JPanel + paintComponent() 的方式。
     * Canvas 主要用于理解 AWT 绘图原理。
     */
    static class CanvasDrawingPanel extends Canvas {

        /**
         * 重写 paint —— AWT Canvas 的绘图方法
         * <p>
         * 与 Swing 的 paintComponent() 不同，Canvas 使用 paint() 方法。
         * Canvas 不需要调用 super.paint(g)（没有背景清除的问题）。
         *
         * @param g Graphics 对象，由 JVM 自动创建并传入
         */
        @Override
        public void paint(Graphics g) {
            // Canvas 没有 layout manager，需要设置背景色
            setBackground(new Color(245, 245, 245));

            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            // ─── 1. 标题 ───
            g2d.setFont(new Font("SansSerif", Font.BOLD, 14));
            g2d.setColor(new Color(50, 50, 50));
            g2d.drawString("15.1.3 Canvas 绘图 (AWT)", 10, 20);

            // ─── 2. 绘制彩色同心圆 ───
            Color[] colors = {
                    Color.RED, Color.ORANGE, Color.YELLOW,
                    Color.GREEN, Color.BLUE, Color.MAGENTA
            };
            int cx = 165, cy = 220;                      // 圆心坐标
            for (int i = 0; i < colors.length; i++) {
                int radius = 140 - i * 22;               // 递减半径
                g2d.setColor(colors[i]);
                g2d.setStroke(new BasicStroke(3f));
                // drawOval 参数是外接矩形左上角坐标和宽高
                g2d.drawOval(cx - radius, cy - radius,
                        radius * 2, radius * 2);
            }

            // ─── 3. 底部说明 ───
            g2d.setFont(new Font("SansSerif", Font.PLAIN, 11));
            g2d.setColor(Color.GRAY);
            g2d.drawString("Canvas: paint() 方法绘图", 15, 405);
            g2d.drawString("推荐改用 JPanel + paintComponent()", 15, 425);
        }
    }

    // ═══════════════════════════════════════════════════════════════════
    //  main 方法
    // ═══════════════════════════════════════════════════════════════════

    /**
     * 主方法 —— 在 EDT 线程中创建并显示窗口
     * <p>
     * Swing 的线程安全规范要求 GUI 创建在 EDT（事件分发线程）中执行。
     *
     * @param args 命令行参数
     * @see SwingUtilities#invokeLater(Runnable)
     */
    public static void main(String[] args) {
        // 控制台输出 —— 章节信息
        System.out.println("╔════════════════════════════════════════════════╗");
        System.out.println("║     15.1  Java 绘图基础                        ║");
        System.out.println("║     Graphics / Graphics2D / Canvas             ║");
        System.out.println("╚════════════════════════════════════════════════╝");
        System.out.printf("  %-20s %s%n", "Graphics:",    "AWT 基础绘图类");
        System.out.printf("  %-20s %s%n", "Graphics2D:",  "高级绘图（抗锯齿/渐变/旋转）");
        System.out.printf("  %-20s %s%n", "Canvas:",      "AWT 绘图组件（paint 方法）");
        System.out.printf("  %-20s %s%n", "JPanel:",      "Swing 绘图组件（paintComponent 方法）");
        System.out.println("──────────────────────────────────────────────────");
        System.out.println("  提示：请查看弹出的窗口，三个面板分别演示三种绘图方式");

        // 在 EDT 线程中创建 GUI（Swing 线程安全规范）
        SwingUtilities.invokeLater(() -> {
            SectionFifteen01 frame = new SectionFifteen01();
            frame.setVisible(true);
        });
    }
}
