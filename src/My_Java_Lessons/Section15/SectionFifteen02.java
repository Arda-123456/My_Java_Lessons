package My_Java_Lessons.Section15;

import java.awt.*;
import javax.swing.*;

/**
 * 15.2 绘制几何图形
 * <p>
 * 本节演示 Java 中绘制各种几何图形的方法，包括：
 * <ul>
 *   <li>线段（drawLine）</li>
 *   <li>弧形（drawArc / fillArc）</li>
 *   <li>圆和椭圆（drawOval / fillOval）</li>
 *   <li>矩形和圆角矩形（drawRect / fillRect / drawRoundRect / fillRoundRect）</li>
 *   <li>多边形和多边线（drawPolygon / fillPolygon / drawPolyline）</li>
 * </ul>
 * <p>
 * <b>核心要点</b>：
 * <ul>
 *   <li>{@code draw*()} 方法绘制空心（轮廓）图形</li>
 *   <li>{@code fill*()} 方法绘制实心（填充）图形</li>
 *   <li>所有图形的位置由外接矩形（bounding rectangle）的左上角坐标 (x, y) 决定</li>
 *   <li>Graphics2D 提供了更精确的 Shape 接口（如 {@link java.awt.geom.Line2D}、{@link java.awt.geom.Ellipse2D} 等）</li>
 * </ul>
 * <p>
 * <b>教材对应</b>：15.2 绘制几何图形
 */
public class SectionFifteen02 extends JFrame {

    /**
     * 构造函数 —— 搭建窗口
     */
    public SectionFifteen02() {
        setTitle("15.2 绘制几何图形 —— draw/fill 全系列方法演示");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(1, 2, 10, 10));

        add(new ShapePanel());           // 左侧：Graphics 基本图形
        add(new Shape2DPanel());         // 右侧：Graphics2D Shape 对象

        setSize(1050, 600);
        setLocationRelativeTo(null);
    }

    // ═══════════════════════════════════════════════════════════════════
    //  左侧面板：Graphics 基本图形方法
    // ═══════════════════════════════════════════════════════════════════

    /**
     * 使用 Graphics 基本方法绘制各种几何图形
     * <p>
     * <b>Graphics 绘图方法速查</b>：
     * <pre>
     *   ┌────────────────────┬─────────────────────────────┐
     *   │ 方法               │ 说明                        │
     *   ├────────────────────┼─────────────────────────────┤
     *   │ drawLine           │ 线段                        │
     *   │ drawArc / fillArc  │ 弧形 / 扇形                │
     *   │ drawOval / fillOval│ 椭圆（圆=等宽等高椭圆）    │
     *   │ drawRect / fillRect│ 矩形                        │
     *   │ drawRoundRect      │ 圆角矩形                    │
     *   │ drawPolygon        │ 多边形（自动闭合）          │
     *   │ drawPolyline       │ 多边线（不闭合）            │
     *   └────────────────────┴─────────────────────────────┘
     * </pre>
     */
    static class ShapePanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;

            // 开启抗锯齿
            g2d.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            // ─── 标题 ───
            g2d.setFont(new Font("SansSerif", Font.BOLD, 14));
            g2d.setColor(new Color(50, 50, 50));
            g2d.drawString("Graphics 基本图形方法", 10, 20);

            int y = 35;  // 当前绘制 y 坐标（逐行下移）

            // ═══ 1. 线段 drawLine(x1, y1, x2, y2) ═══
            y += 18;
            g2d.setColor(Color.BLUE);
            g2d.setStroke(new BasicStroke(2f));
            g2d.drawLine(15, y, 220, y);                 // 水平线
            g2d.drawLine(230, y - 8, 230, y + 20);       // 垂直线
            g2d.drawLine(250, y - 8, 310, y + 20);       // 斜线
            drawLabel(g2d, "drawLine()", 340, y + 8);

            // ═══ 2. 弧形 drawArc(x, y, w, h, startAngle, arcAngle) ═══
            y += 40;
            g2d.setColor(new Color(200, 50, 50));
            g2d.setStroke(new BasicStroke(2f));
            // drawArc 参数：
            //   x, y, w, h —— 外接矩形
            //   startAngle —— 起始角度（0°=3点钟方向，逆时针为正）
            //   arcAngle   —— 弧度（正=逆时针，负=顺时针）
            g2d.drawArc(15, y, 90, 55, 0, 180);          // 上半弧（0°到180°）
            g2d.drawArc(115, y, 90, 55, 0, 360);         // 完整椭圆弧
            g2d.drawArc(220, y, 70, 55, 30, 240);        // 任意弧段
            drawLabel(g2d, "drawArc()", 340, y + 35);

            // ═══ 3. 实心弧形（扇形）fillArc ═══
            y += 70;
            g2d.setColor(new Color(255, 150, 50, 180));
            g2d.fillArc(15, y, 80, 80, 0, 270);          // 270° 扇形（饼图效果）
            g2d.setColor(new Color(100, 200, 100, 180));
            g2d.fillArc(110, y, 80, 80, 45, 180);        // 180° 半圆扇形
            drawLabel(g2d, "fillArc()", 340, y + 45);

            // ═══ 4. 圆 drawOval / fillOval ═══
            // 圆形 = 宽高相等的椭圆
            y += 95;
            g2d.setColor(Color.CYAN.darker());
            g2d.setStroke(new BasicStroke(2f));
            g2d.drawOval(15, y, 60, 60);                 // 空心圆
            g2d.setColor(new Color(0, 200, 200, 80));
            g2d.fillOval(85, y, 60, 60);                 // 实心圆

            // ═══ 5. 椭圆 drawOval / fillOval ═══
            g2d.setColor(Color.MAGENTA);
            g2d.drawOval(160, y + 8, 95, 45);            // 空心椭圆
            g2d.setColor(new Color(200, 0, 200, 80));
            g2d.fillOval(270, y + 8, 95, 45);            // 实心椭圆
            drawLabel(g2d, "drawOval/fillOval", 340, y + 35);

            // ═══ 6. 矩形 drawRect / fillRect ═══
            y += 80;
            g2d.setColor(new Color(50, 50, 200));
            g2d.setStroke(new BasicStroke(2f));
            g2d.drawRect(15, y, 100, 50);                // 空心矩形
            g2d.setColor(new Color(50, 50, 200, 60));
            g2d.fillRect(130, y, 100, 50);               // 实心矩形
            drawLabel(g2d, "drawRect/fillRect", 340, y + 30);

            // ═══ 7. 圆角矩形 drawRoundRect / fillRoundRect ═══
            y += 65;
            g2d.setColor(new Color(200, 100, 0));
            g2d.setStroke(new BasicStroke(2f));
            g2d.drawRoundRect(15, y, 120, 50, 18, 18);   // 小圆角
            g2d.setColor(new Color(200, 100, 0, 60));
            g2d.fillRoundRect(150, y, 120, 50, 45, 45);  // 大圆角（胶囊形）
            drawLabel(g2d, "drawRoundRect()", 340, y + 30);

            // ═══ 8. 多边形 drawPolygon / fillPolygon ═══
            // 多边形由 xPoints[] 和 yPoints[] 数组定义顶点，自动闭合
            y += 70;
            int[] starX = {40, 48, 70, 52, 60, 40, 20, 28, 10, 32};
            int[] starY = {y, y + 14, y + 14, y + 26, y + 45,
                    y + 32, y + 45, y + 26, y + 14, y + 14};
            g2d.setColor(new Color(220, 50, 50));
            g2d.drawPolygon(starX, starY, starX.length);  // 空心五角星

            int[] triX = {180, 225, 270};
            int[] triY = {y + 50, y, y + 50};
            g2d.setColor(new Color(50, 150, 50, 100));
            g2d.fillPolygon(triX, triY, triX.length);     // 实心三角形
            drawLabel(g2d, "drawPolygon/fillPolygon", 340, y + 30);

            // ═══ 9. 多边线 drawPolyline ═══
            y += 65;
            int[] polyX = {10, 50, 90, 130, 170, 210};
            int[] polyY = {y + 30, y, y + 30, y, y + 30, y};
            g2d.setColor(new Color(100, 50, 200));
            g2d.setStroke(new BasicStroke(3f));
            g2d.drawPolyline(polyX, polyY, polyX.length); // 折线（不闭合）
            drawLabel(g2d, "drawPolyline()", 340, y + 20);
        }

        /**
         * 绘制标签文字的辅助方法
         */
        private void drawLabel(Graphics2D g2d, String text, int x, int y) {
            g2d.setFont(new Font("Monospaced", Font.PLAIN, 11));
            g2d.setColor(Color.GRAY);
            g2d.drawString(text, x, y);
        }
    }

    // ═══════════════════════════════════════════════════════════════════
    //  右侧面板：Graphics2D Shape 对象绘制
    // ═══════════════════════════════════════════════════════════════════

    /**
     * 使用 Graphics2D 的 Shape 对象绘制几何图形
     * <p>
     * Graphics2D 引入了 {@link Shape} 接口，可以用面向对象的方式描述图形：
     * <pre>
     *   java.awt.geom 包中的常用 Shape 实现类：
     *   ├── Line2D.Double(x1, y1, x2, y2)        —— 线段
     *   ├── Rectangle2D.Double(x, y, w, h)       —— 矩形
     *   ├── RoundRectangle2D.Double(x,y,w,h,aw,ah) —— 圆角矩形
     *   ├── Ellipse2D.Double(x, y, w, h)         —— 椭圆
     *   ├── Arc2D.Double(x,y,w,h,start,extent,type) —— 弧形
     *   └── GeneralPath                          —— 自定义路径
     * </pre>
     * <p>
     * <b>优势</b>：Shape 对象封装了图形的几何数据，可以复用、变换、检测包含关系等。
     */
    static class Shape2DPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;

            g2d.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            // ─── 标题 ───
            g2d.setFont(new Font("SansSerif", Font.BOLD, 14));
            g2d.setColor(new Color(50, 50, 50));
            g2d.drawString("Graphics2D Shape 对象绘图", 10, 20);

            // ═══ 1. Line2D 线段 ═══
            java.awt.geom.Line2D line = new java.awt.geom.Line2D.Double(10, 40, 200, 40);
            g2d.setColor(Color.BLUE);
            g2d.setStroke(new BasicStroke(3f));
            g2d.draw(line);

            // ═══ 2. Rectangle2D 矩形 ═══
            java.awt.geom.Rectangle2D rect =
                    new java.awt.geom.Rectangle2D.Double(10, 55, 150, 60);
            g2d.setColor(new Color(220, 50, 50));
            g2d.setStroke(new BasicStroke(2f));
            g2d.draw(rect);
            // 半透明填充
            g2d.setColor(new Color(220, 50, 50, 40));
            g2d.fill(rect);

            // ═══ 3. RoundRectangle2D 圆角矩形 ═══
            java.awt.geom.RoundRectangle2D roundRect =
                    new java.awt.geom.RoundRectangle2D.Double(
                            10, 130, 180, 50, 25, 25);
            g2d.setColor(new Color(50, 150, 50));
            g2d.draw(roundRect);

            // ═══ 4. Ellipse2D 椭圆 ═══
            java.awt.geom.Ellipse2D ellipse =
                    new java.awt.geom.Ellipse2D.Double(10, 195, 160, 70);
            GradientPaint gp = new GradientPaint(
                    10, 195, new Color(0, 150, 255),
                    170, 265, new Color(150, 0, 255));
            g2d.setPaint(gp);
            g2d.fill(ellipse);
            g2d.setColor(new Color(0, 100, 200));
            g2d.setStroke(new BasicStroke(2f));
            g2d.draw(ellipse);

            // ═══ 5. Arc2D 弧形 ═══
            // Arc2D 的 type 参数：
            //   Arc2D.OPEN   —— 开放弧（默认）
            //   Arc2D.CHORD  —— 弦弧（用直线连接弧的两端）
            //   Arc2D.PIE    —— 扇形（用直线连接弧的两端到圆心）
            java.awt.geom.Arc2D arcOpen =
                    new java.awt.geom.Arc2D.Double(210, 40, 100, 60, 0, 270, java.awt.geom.Arc2D.OPEN);
            java.awt.geom.Arc2D arcChord =
                    new java.awt.geom.Arc2D.Double(320, 40, 100, 60, 0, 270, java.awt.geom.Arc2D.CHORD);
            java.awt.geom.Arc2D arcPie =
                    new java.awt.geom.Arc2D.Double(210, 115, 100, 60, 30, 240, java.awt.geom.Arc2D.PIE);

            g2d.setColor(new Color(200, 100, 0));
            g2d.setStroke(new BasicStroke(2f));
            g2d.draw(arcOpen);
            g2d.setColor(new Color(200, 100, 0, 50));
            g2d.fill(arcChord);
            g2d.setColor(new Color(200, 100, 0));
            g2d.draw(arcChord);
            g2d.setColor(new Color(255, 150, 50, 120));
            g2d.fill(arcPie);
            g2d.setColor(new Color(200, 100, 0));
            g2d.draw(arcPie);

            // 标注
            g2d.setFont(new Font("SansSerif", Font.PLAIN, 10));
            g2d.setColor(Color.GRAY);
            g2d.drawString("OPEN", 240, 108);
            g2d.drawString("CHORD", 350, 108);
            g2d.drawString("PIE", 245, 183);

            // ═══ 6. GeneralPath 自定义路径 ═══
            // GeneralPath 可以组合直线和曲线构建任意形状
            java.awt.geom.GeneralPath path = new java.awt.geom.GeneralPath();
            path.moveTo(210, 200);              // 移动到起点
            path.lineTo(280, 200);              // 直线到 (280, 200)
            path.quadTo(330, 240, 280, 280);   // 二次贝塞尔曲线
            path.lineTo(210, 280);              // 直线
            path.curveTo(180, 260, 180, 220, 210, 200); // 三次贝塞尔曲线（闭合）
            path.closePath();                   // 闭合路径

            GradientPaint pathGradient = new GradientPaint(
                    210, 200, new Color(0, 200, 150),
                    330, 280, new Color(0, 100, 200));
            g2d.setPaint(pathGradient);
            g2d.fill(path);
            g2d.setColor(new Color(0, 120, 150));
            g2d.setStroke(new BasicStroke(2f));
            g2d.draw(path);

            // ═══ 7. 坐标轴参考线 ═══
            g2d.setStroke(new BasicStroke(1f, BasicStroke.CAP_BUTT,
                    BasicStroke.JOIN_MITER, 10f, new float[]{4f, 4f}, 0f));
            g2d.setColor(new Color(200, 200, 200));
            for (int x = 0; x < getWidth(); x += 50) {
                g2d.drawLine(x, 0, x, getHeight());
            }
            for (int iy = 0; iy < getHeight(); iy += 50) {
                g2d.drawLine(0, iy, getWidth(), iy);
            }

            // ─── 底部说明 ───
            g2d.setFont(new Font("SansSerif", Font.PLAIN, 11));
            g2d.setColor(Color.GRAY);
            g2d.drawString("Graphics2D Shape: Line2D / Rectangle2D / Ellipse2D / Arc2D / GeneralPath",
                    10, getHeight() - 10);
        }
    }

    // ═══════════════════════════════════════════════════════════════════
    //  main 方法
    // ═══════════════════════════════════════════════════════════════════

    /**
     * 主方法
     *
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        // 控制台输出
        System.out.println("╔════════════════════════════════════════════════╗");
        System.out.println("║     15.2  绘制几何图形                          ║");
        System.out.println("╚════════════════════════════════════════════════╝");
        System.out.println("  Graphics 基本方法：");
        System.out.printf("    %-25s %s%n", "drawLine()",          "线段");
        System.out.printf("    %-25s %s%n", "drawArc()/fillArc()", "弧形/扇形");
        System.out.printf("    %-25s %s%n", "drawOval()/fillOval()","椭圆/圆");
        System.out.printf("    %-25s %s%n", "drawRect()/fillRect()","矩形");
        System.out.printf("    %-25s %s%n", "drawRoundRect()",     "圆角矩形");
        System.out.printf("    %-25s %s%n", "drawPolygon()",       "多边形（闭合）");
        System.out.printf("    %-25s %s%n", "drawPolyline()",      "多边线（不闭合）");
        System.out.println("──────────────────────────────────────────────────");
        System.out.println("  Graphics2D Shape 对象：");
        System.out.printf("    %-30s %s%n", "Line2D.Double()",       "线段对象");
        System.out.printf("    %-30s %s%n", "Rectangle2D.Double()",  "矩形对象");
        System.out.printf("    %-30s %s%n", "Ellipse2D.Double()",    "椭圆对象");
        System.out.printf("    %-30s %s%n", "Arc2D.Double()",        "弧形对象（OPEN/CHORD/PIE）");
        System.out.printf("    %-30s %s%n", "GeneralPath",           "自定义路径（贝塞尔曲线）");
        System.out.println("──────────────────────────────────────────────────");

        SwingUtilities.invokeLater(() -> {
            new SectionFifteen02().setVisible(true);
        });
    }
}
