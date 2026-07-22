package My_Java_Lessons.Section15;

import java.awt.*;
import javax.swing.*;

/**
 * 15.3 设置颜色与画笔
 * <p>
 * 本节演示 Java 绘图中如何设置颜色和画笔（线条样式）：
 * <ul>
 *   <li><b>15.3.1 设置颜色</b>：Color 类、RGB 颜色、HSB 颜色、预定义常量</li>
 *   <li><b>15.3.2 设置画笔</b>：BasicStroke 类、线宽、虚线模式、端点样式、拐角样式</li>
 * </ul>
 * <p>
 * <b>教材对应</b>：15.3.1 设置颜色 / 15.3.2 设置画笔
 *
 * @see Color
 * @see BasicStroke
 */
public class SectionFifteen03 extends JFrame {

    /**
     * 构造函数
     */
    public SectionFifteen03() {
        setTitle("15.3 设置颜色与画笔 —— Color / BasicStroke 全面演示");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(2, 2, 10, 10));

        add(new ColorConstantPanel());    // 左上：Color 预定义常量
        add(new ColorRGBPanel());         // 右上：RGB/HSB 自定义颜色
        add(new StrokeWidthPanel());      // 左下：画笔宽度与虚线
        add(new StrokeCapJoinPanel());    // 右下：端点与拐角样式

        setSize(1050, 750);
        setLocationRelativeTo(null);
    }

    // ═══════════════════════════════════════════════════════════════════
    //  15.3.1 设置颜色 —— Color 预定义常量
    // ═══════════════════════════════════════════════════════════════════

    /**
     * Color 预定义颜色常量演示
     * <p>
     * java.awt.Color 类提供了 13 种预定义颜色常量：
     * <pre>
     *   Color.BLACK     (0,0,0)       Color.WHITE     (255,255,255)
     *   Color.RED       (255,0,0)     Color.GREEN     (0,255,0)
     *   Color.BLUE      (0,0,255)     Color.YELLOW    (255,255,0)
     *   Color.CYAN      (0,255,255)   Color.MAGENTA   (255,0,255)
     *   Color.ORANGE    (255,200,0)   Color.PINK      (255,175,175)
     *   Color.GRAY      (128,128,128) Color.LIGHT_GRAY(192,192,192)
     *   Color.DARK_GRAY (64,64,64)
     * </pre>
     */
    static class ColorConstantPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            // ─── 标题 ───
            g2d.setFont(new Font("SansSerif", Font.BOLD, 13));
            g2d.setColor(Color.DARK_GRAY);
            g2d.drawString("15.3.1 Color 预定义颜色常量", 10, 18);

            // 所有预定义颜色常量及其 RGB 值
            Color[] colors = {
                    Color.BLACK, Color.DARK_GRAY, Color.GRAY, Color.LIGHT_GRAY, Color.WHITE,
                    Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW,
                    Color.CYAN, Color.MAGENTA, Color.ORANGE, Color.PINK
            };
            String[] names = {
                    "BLACK", "DARK_GRAY", "GRAY", "LIGHT_GRAY", "WHITE",
                    "RED", "GREEN", "BLUE", "YELLOW",
                    "CYAN", "MAGENTA", "ORANGE", "PINK"
            };

            int x = 10, y = 30;
            int rectW = 55, rectH = 30;
            g2d.setFont(new Font("Monospaced", Font.PLAIN, 9));

            for (int i = 0; i < colors.length; i++) {
                // 绘制色块
                g2d.setColor(colors[i]);
                g2d.fillRect(x, y, rectW, rectH);
                // 白色和浅色加边框
                if (colors[i].equals(Color.WHITE) || colors[i].equals(Color.LIGHT_GRAY)
                        || colors[i].equals(Color.YELLOW)) {
                    g2d.setColor(Color.GRAY);
                    g2d.drawRect(x, y, rectW, rectH);
                }
                // 标注颜色名称
                g2d.setColor(Color.DARK_GRAY);
                g2d.drawString(names[i], x + 2, y + rectH + 11);

                // 排列布局：每行5个
                x += rectW + 12;
                if ((i + 1) % 5 == 0) {
                    x = 10;
                    y += rectH + 22;
                }
            }

            // ─── 半透明颜色演示（Alpha 通道） ───
            y += 10;
            g2d.setFont(new Font("SansSerif", Font.BOLD, 11));
            g2d.setColor(Color.DARK_GRAY);
            g2d.drawString("Alpha 通道（透明度）：", 10, y);
            y += 15;

            // new Color(r, g, b, alpha)：alpha 取值 0~255（0=全透明，255=不透明）
            int[] alphas = {255, 200, 150, 100, 50};
            x = 10;
            g2d.setFont(new Font("Monospaced", Font.PLAIN, 9));
            for (int alpha : alphas) {
                g2d.setColor(new Color(0, 100, 255, alpha));
                g2d.fillRoundRect(x, y, 60, 35, 10, 10);
                g2d.setColor(Color.DARK_GRAY);
                g2d.drawString("a=" + alpha, x + 8, y + 48);
                x += 72;
            }
        }
    }

    // ═══════════════════════════════════════════════════════════════════
    //  15.3.1 设置颜色 —— RGB / HSB 自定义颜色
    // ═══════════════════════════════════════════════════════════════════

    /**
     * RGB 和 HSB 颜色模型演示
     * <p>
     * <b>RGB 颜色模型</b>：
     * <pre>
     *   new Color(r, g, b)        —— r/g/b 各取 0~255 的整数
     *   new Color(r, g, b, a)     —— 额外指定 alpha 透明度
     *   new Color(float r, float g, float b) —— r/g/b 各取 0.0f~1.0f 的浮点数
     *   new Color(int rgb)        —— 用一个整数表示 RGB（0xRRGGBB 格式）
     * </pre>
     * <p>
     * <b>HSB 颜色模型</b>（也称 HSV）：
     * <pre>
     *   Color.getHSBColor(h, s, b) —— h=色相(0~1) s=饱和度(0~1) b=亮度(0~1)
     * </pre>
     * <p>
     * <b>Color 类常用方法</b>：
     * <pre>
     *   getRed()   / getGreen() / getBlue()  —— 获取 RGB 分量
     *   getAlpha()                           —— 获取 Alpha 分量
     *   getRGB()                             —— 获取整数 RGB 值
     *   brighter()                           —— 返回更亮的颜色
     *   darker()                             —— 返回更暗的颜色
     * </pre>
     */
    static class ColorRGBPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            // ─── 标题 ───
            g2d.setFont(new Font("SansSerif", Font.BOLD, 13));
            g2d.setColor(Color.DARK_GRAY);
            g2d.drawString("15.3.1 RGB / HSB 颜色模型", 10, 18);

            int y = 30;

            // ═══ 1. RGB 渐变色条 ═══
            g2d.setFont(new Font("SansSerif", Font.PLAIN, 11));
            g2d.drawString("RGB 渐变（红色 → 蓝色）：", 10, y);
            y += 10;
            for (int i = 0; i <= 20; i++) {
                int r = 255 - (int) (255.0 * i / 20);    // R 从 255 递减到 0
                int b = (int) (255.0 * i / 20);           // B 从 0 递增到 255
                g2d.setColor(new Color(r, 50, b));
                g2d.fillRect(10 + i * 17, y, 17, 25);
            }

            // ═══ 2. 整数 RGB 构造方式 ═══
            y += 40;
            g2d.setFont(new Font("SansSerif", Font.PLAIN, 11));
            g2d.drawString("Color 构造方式对比：", 10, y);
            y += 15;

            // 方式1：new Color(r, g, b)
            g2d.setColor(new Color(255, 128, 0));
            g2d.fillRect(10, y, 60, 25);
            g2d.setColor(Color.DARK_GRAY);
            g2d.setFont(new Font("Monospaced", Font.PLAIN, 9));
            g2d.drawString("new Color(255,128,0)", 80, y + 17);

            // 方式2：new Color(0xRRGGBB)
            y += 30;
            g2d.setColor(new Color(0xFF8000));             // 十六进制 RGB
            g2d.fillRect(10, y, 60, 25);
            g2d.setColor(Color.DARK_GRAY);
            g2d.drawString("new Color(0xFF8000)", 80, y + 17);

            // 方式3：浮点数 Color(r, g, b)
            y += 30;
            g2d.setColor(new Color(1.0f, 0.5f, 0.0f));    // 浮点数 RGB
            g2d.fillRect(10, y, 60, 25);
            g2d.setColor(Color.DARK_GRAY);
            g2d.drawString("new Color(1.0f,0.5f,0.0f)", 80, y + 17);

            // ═══ 3. HSB 色相环 ═══
            y += 40;
            g2d.setFont(new Font("SansSerif", Font.PLAIN, 11));
            g2d.drawString("HSB 色相环（H 从 0 到 1）：", 10, y);
            y += 10;
            int cx = 180, cy_center = y + 80, radius = 70;
            for (int deg = 0; deg < 360; deg += 2) {
                float hue = deg / 360.0f;                  // 色相 H：0.0 ~ 1.0
                Color hsbColor = Color.getHSBColor(hue, 1.0f, 1.0f);
                g2d.setColor(hsbColor);
                double rad = Math.toRadians(deg);
                int x1 = cx + (int) (radius * Math.cos(rad));
                int y1 = cy_center - (int) (radius * Math.sin(rad));
                g2d.fillOval(x1 - 4, y1 - 4, 8, 8);
            }

            // ═══ 4. brighter() / darker() ═══
            y += 170;
            g2d.setFont(new Font("SansSerif", Font.PLAIN, 11));
            g2d.setColor(Color.DARK_GRAY);
            g2d.drawString("brighter() / darker()：", 10, y);
            y += 12;
            Color base = new Color(100, 150, 200);
            Color[] shades = {
                    base.darker().darker(),
                    base.darker(),
                    base,
                    base.brighter(),
                    base.brighter().brighter()
            };
            String[] labels = {"darker x2", "darker", "原始", "brighter", "brighter x2"};
            int x = 10;
            g2d.setFont(new Font("Monospaced", Font.PLAIN, 9));
            for (int i = 0; i < shades.length; i++) {
                g2d.setColor(shades[i]);
                g2d.fillRect(x, y, 55, 25);
                g2d.setColor(Color.DARK_GRAY);
                g2d.drawString(labels[i], x + 5, y + 37);
                x += 65;
            }
        }
    }

    // ═══════════════════════════════════════════════════════════════════
    //  15.3.2 设置画笔 —— 线宽与虚线
    // ═══════════════════════════════════════════════════════════════════

    /**
     * BasicStroke 画笔宽度和虚线模式演示
     * <p>
     * {@link BasicStroke} 类用于定义线条的样式：
     * <pre>
     *   new BasicStroke(width)                  —— 指定线宽（默认 1.0f）
     *   new BasicStroke(width, cap, join)        —— 指定线宽、端点、拐角
     *   new BasicStroke(width, cap, join, miter, dash, dash_phase)
     *       —— 完整参数：含虚线模式
     * </pre>
     * <p>
     * <b>虚线参数说明</b>：
     * <ul>
     *   <li>{@code dash}：float 数组，定义虚实交替的长度模式</li>
     *   <li>{@code dash_phase}：虚线模式的起始偏移量</li>
     * </ul>
     */
    static class StrokeWidthPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            // ─── 标题 ───
            g2d.setFont(new Font("SansSerif", Font.BOLD, 13));
            g2d.setColor(Color.DARK_GRAY);
            g2d.drawString("15.3.2 画笔宽度与虚线模式", 10, 18);

            int y = 35;

            // ═══ 1. 不同线宽 ═══
            g2d.setFont(new Font("Monospaced", Font.PLAIN, 10));
            float[] widths = {1f, 2f, 4f, 6f, 10f};
            for (float w : widths) {
                g2d.setStroke(new BasicStroke(w));
                g2d.setColor(new Color(50, 100, 200));
                g2d.drawLine(10, y, 300, y);
                g2d.setColor(Color.GRAY);
                g2d.drawString("width=" + w, 310, y + 4);
                y += 20;
            }

            // ═══ 2. 虚线模式 ═══
            y += 10;
            g2d.setFont(new Font("SansSerif", Font.PLAIN, 11));
            g2d.setColor(Color.DARK_GRAY);
            g2d.drawString("虚线模式（dash 数组）：", 10, y);
            y += 15;

            // 虚线样式1：等间隔 {10, 10}
            g2d.setStroke(new BasicStroke(2f,
                    BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER,
                    10f, new float[]{10f, 10f}, 0f));
            g2d.setColor(new Color(200, 50, 50));
            g2d.drawLine(10, y, 350, y);
            g2d.setColor(Color.GRAY);
            g2d.setFont(new Font("Monospaced", Font.PLAIN, 10));
            g2d.drawString("{10, 10}", 360, y + 4);

            // 虚线样式2：长短交替 {20, 5, 5, 5}
            y += 20;
            g2d.setStroke(new BasicStroke(2f,
                    BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER,
                    10f, new float[]{20f, 5f, 5f, 5f}, 0f));
            g2d.setColor(new Color(50, 150, 50));
            g2d.drawLine(10, y, 350, y);
            g2d.setColor(Color.GRAY);
            g2d.drawString("{20, 5, 5, 5}", 360, y + 4);

            // 虚线样式3：点线 {2, 8}
            y += 20;
            g2d.setStroke(new BasicStroke(3f,
                    BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND,
                    10f, new float[]{2f, 8f}, 0f));
            g2d.setColor(new Color(150, 50, 200));
            g2d.drawLine(10, y, 350, y);
            g2d.setColor(Color.GRAY);
            g2d.drawString("{2, 8} (点线)", 360, y + 4);

            // 虚线样式4：复杂模式
            y += 20;
            g2d.setStroke(new BasicStroke(2f,
                    BasicStroke.CAP_SQUARE, BasicStroke.JOIN_BEVEL,
                    10f, new float[]{15f, 5f, 3f, 5f, 3f, 5f}, 0f));
            g2d.setColor(new Color(200, 150, 0));
            g2d.drawLine(10, y, 350, y);
            g2d.setColor(Color.GRAY);
            g2d.drawString("{15,5,3,5,3,5}", 360, y + 4);
        }
    }

    // ═══════════════════════════════════════════════════════════════════
    //  15.3.2 设置画笔 —— 端点与拐角样式
    // ═══════════════════════════════════════════════════════════════════

    /**
     * BasicStroke 端点（cap）和拐角（join）样式演示
     * <p>
     * <b>端点样式（cap）</b>：
     * <pre>
     *   BasicStroke.CAP_BUTT   —— 平直端点（默认，线段在端点处截断）
     *   BasicStroke.CAP_ROUND  —— 圆形端点（端点处添加半圆）
     *   BasicStroke.CAP_SQUARE —— 方形端点（端点处延伸半个线宽的方块）
     * </pre>
     * <p>
     * <b>拐角样式（join）</b>：
     * <pre>
     *   BasicStroke.JOIN_MITER —— 尖角（默认，两条线延伸到交点）
     *   BasicStroke.JOIN_ROUND —— 圆角（拐角处画圆弧）
     *   BasicStroke.JOIN_BEVEL —— 斜角（拐角处截断为平面）
     * </pre>
     */
    static class StrokeCapJoinPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            // ─── 标题 ───
            g2d.setFont(new Font("SansSerif", Font.BOLD, 13));
            g2d.setColor(Color.DARK_GRAY);
            g2d.drawString("15.3.2 端点(cap)与拐角(join)样式", 10, 18);

            float lineWidth = 12f;  // 用粗线展示端点和拐角差异
            int y = 40;

            // ═══ 1. 端点样式 cap ═══
            g2d.setFont(new Font("SansSerif", Font.PLAIN, 11));
            g2d.setColor(Color.DARK_GRAY);
            g2d.drawString("端点样式（cap）：", 10, y);
            y += 15;

            int[][] caps = {
                    {BasicStroke.CAP_BUTT, BasicStroke.CAP_ROUND, BasicStroke.CAP_SQUARE}
            };
            String[] capNames = {"CAP_BUTT (平直)", "CAP_ROUND (圆头)", "CAP_SQUARE (方块)"};
            Color[] capColors = {new Color(200, 50, 50), new Color(50, 150, 50), new Color(50, 50, 200)};

            for (int i = 0; i < 3; i++) {
                g2d.setStroke(new BasicStroke(lineWidth, caps[0][i], BasicStroke.JOIN_MITER));
                g2d.setColor(capColors[i]);
                g2d.drawLine(30, y, 280, y);

                // 标注端点位置的参考线
                g2d.setStroke(new BasicStroke(1f));
                g2d.setColor(new Color(200, 200, 200));
                g2d.drawLine(30, y - 15, 30, y + 15);     // 左端点参考线
                g2d.drawLine(280, y - 15, 280, y + 15);   // 右端点参考线

                g2d.setFont(new Font("Monospaced", Font.PLAIN, 10));
                g2d.setColor(Color.GRAY);
                g2d.drawString(capNames[i], 295, y + 4);
                y += 35;
            }

            // ═══ 2. 拐角样式 join ═══
            y += 10;
            g2d.setFont(new Font("SansSerif", Font.PLAIN, 11));
            g2d.setColor(Color.DARK_GRAY);
            g2d.drawString("拐角样式（join）：", 10, y);
            y += 15;

            int[][] joins = {
                    {BasicStroke.JOIN_MITER, BasicStroke.JOIN_ROUND, BasicStroke.JOIN_BEVEL}
            };
            String[] joinNames = {"JOIN_MITER (尖角)", "JOIN_ROUND (圆角)", "JOIN_BEVEL (斜角)"};
            Color[] joinColors = {new Color(200, 100, 0), new Color(0, 150, 100), new Color(150, 50, 200)};

            for (int i = 0; i < 3; i++) {
                g2d.setStroke(new BasicStroke(lineWidth, BasicStroke.CAP_ROUND, joins[0][i]));
                g2d.setColor(joinColors[i]);

                // 绘制折线（V 形），展示拐角效果
                int[] xPoints = {40, 150, 260};
                int[] yPoints = {y, y + 40, y};
                g2d.drawPolyline(xPoints, yPoints, 3);

                g2d.setStroke(new BasicStroke(1f));
                g2d.setFont(new Font("Monospaced", Font.PLAIN, 10));
                g2d.setColor(Color.GRAY);
                g2d.drawString(joinNames[i], 280, y + 25);
                y += 65;
            }

            // ═══ 3. 综合演示：粗线 + 圆角 + 虚线 ═══
            y += 5;
            g2d.setFont(new Font("SansSerif", Font.PLAIN, 11));
            g2d.setColor(Color.DARK_GRAY);
            g2d.drawString("综合效果：", 10, y);
            y += 15;

            g2d.setStroke(new BasicStroke(6f,
                    BasicStroke.CAP_ROUND,
                    BasicStroke.JOIN_ROUND,
                    10f,
                    new float[]{15f, 8f},
                    0f));
            g2d.setColor(new Color(255, 80, 80));
            int[] starX = {50, 80, 110, 90, 100, 70, 40, 60};
            int[] starY = {y, y - 30, y, y + 15, y + 45, y + 25, y + 45, y + 15};
            g2d.drawPolyline(starX, starY, starX.length);

            g2d.setFont(new Font("Monospaced", Font.PLAIN, 10));
            g2d.setColor(Color.GRAY);
            g2d.drawString("round + round + dash", 150, y + 15);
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
        System.out.println("║     15.3  设置颜色与画笔                        ║");
        System.out.println("╚════════════════════════════════════════════════╝");
        System.out.println("  Color 颜色：");
        System.out.printf("    %-30s %s%n", "13 种预定义常量", "BLACK/RED/GREEN/BLUE...");
        System.out.printf("    %-30s %s%n", "new Color(r,g,b)", "RGB 整数 (0~255)");
        System.out.printf("    %-30s %s%n", "new Color(r,g,b,a)", "RGB + Alpha 透明度");
        System.out.printf("    %-30s %s%n", "Color.getHSBColor(h,s,b)", "HSB 色相/饱和度/亮度");
        System.out.printf("    %-30s %s%n", "brighter()/darker()", "自动调整明暗");
        System.out.println("──────────────────────────────────────────────────");
        System.out.println("  BasicStroke 画笔：");
        System.out.printf("    %-30s %s%n", "width (线宽)", "1f/2f/4f/10f...");
        System.out.printf("    %-30s %s%n", "cap (端点)", "BUTT/ROUND/SQUARE");
        System.out.printf("    %-30s %s%n", "join (拐角)", "MITER/ROUND/BEVEL");
        System.out.printf("    %-30s %s%n", "dash (虚线)", "float[] {实,空,实,空}");
        System.out.println("──────────────────────────────────────────────────");

        SwingUtilities.invokeLater(() -> {
            new SectionFifteen03().setVisible(true);
        });
    }
}
