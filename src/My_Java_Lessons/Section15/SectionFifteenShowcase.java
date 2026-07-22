package My_Java_Lessons.Section15;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

/**
 * 第15章 Java绘图 —— 四合一炫技动画展示
 * <p>
 * 将 15.1~15.4 四节内容合并为一个全功能动画演示窗口，综合展示：
 * <ul>
 *   <li>15.1 Graphics/Graphics2D 基础绘图、抗锯齿、渐变、旋转变换</li>
 *   <li>15.2 几何图形：线段、弧形、椭圆、矩形、多边形、GeneralPath</li>
 *   <li>15.3 Color 颜色模型、HSB 色相环、BasicStroke 画笔样式</li>
 *   <li>15.4 BufferedImage 图像处理、缩放、翻转</li>
 * </ul>
 * <p>
 * <b>炫技特性</b>：
 * <ul>
 *   <li>60fps 平滑动画（javax.swing.Timer）</li>
 *   <li>鼠标粒子轨迹（MouseMotionListener）</li>
 *   <li>HSB 动态色相环 + 旋转行星轨道</li>
 *   <li>渐变背景 + 浮动粒子系统</li>
 *   <li>选项卡切换四个展示场景</li>
 * </ul>
 *
 * @see SectionFifteen01
 * @see SectionFifteen02
 * @see SectionFifteen03
 * @see SectionFifteen04
 */
public class SectionFifteenShowcase extends JFrame {

    /** 动画帧计数器 */
    private int frame = 0;

    /** 鼠标粒子列表 */
    private final List<Particle> particles = new ArrayList<>();

    /** 背景浮动粒子 */
    private final List<Floater> floaters = new ArrayList<>();

    /** 动画定时器（60fps） */
    private final Timer timer;

    /** 离屏缓冲图像 */
    private final BufferedImage sampleImage;

    // ═══════════════════════════════════════════════════════════════════
    //  内部类：鼠标粒子
    // ═══════════════════════════════════════════════════════════════════

    /** 鼠标移动产生的粒子 */
    static class Particle {
        double x, y, vx, vy, life, maxLife, size;
        Color color;

        Particle(double x, double y) {
            this.x = x;
            this.y = y;
            this.vx = (Math.random() - 0.5) * 4;
            this.vy = (Math.random() - 0.5) * 4;
            this.maxLife = 30 + Math.random() * 30;
            this.life = maxLife;
            this.size = 3 + Math.random() * 6;
            this.color = Color.getHSBColor((float) Math.random(), 0.8f, 1.0f);
        }

        boolean update() {
            x += vx;
            y += vy;
            vy += 0.1;          // 重力
            life--;
            return life > 0;
        }
    }

    /** 背景浮动粒子 */
    static class Floater {
        double x, y, speed, size, phase;
        Color color;

        Floater(int w, int h) {
            x = Math.random() * w;
            y = Math.random() * h;
            speed = 0.2 + Math.random() * 0.5;
            size = 2 + Math.random() * 4;
            phase = Math.random() * Math.PI * 2;
            color = new Color(255, 255, 255, 15 + (int) (Math.random() * 25));
        }

        void update(int w, int h, int frame) {
            y -= speed;
            x += Math.sin(frame * 0.02 + phase) * 0.3;
            if (y < -10) { y = h + 10; x = Math.random() * w; }
        }
    }

    // ═══════════════════════════════════════════════════════════════════
    //  构造函数
    // ═══════════════════════════════════════════════════════════════════

    public SectionFifteenShowcase() {
        setTitle("第15章 Java绘图 —— 四合一炫技动画展示");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 初始化背景浮动粒子
        for (int i = 0; i < 60; i++) {
            floaters.add(new Floater(1100, 700));
        }

        // 生成示例图像（供第4个选项卡使用）
        sampleImage = createSampleImage(200, 150);

        // 创建选项卡面板
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("15.1 绘图基础", new Scene1Panel());
        tabs.addTab("15.2 几何图形", new Scene2Panel());
        tabs.addTab("15.3 颜色与画笔", new Scene3Panel());
        tabs.addTab("15.4 图像处理", new Scene4Panel());
        tabs.setFont(new Font("SansSerif", Font.BOLD, 14));
        add(tabs);

        setSize(1100, 720);
        setLocationRelativeTo(null);

        // 鼠标粒子监听
        MouseMotionAdapter mouseListener = new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                for (int i = 0; i < 3; i++) {
                    particles.add(new Particle(e.getX(), e.getY()));
                }
            }
        };
        tabs.addMouseMotionListener(mouseListener);
        for (Component c : tabs.getComponents()) {
            c.addMouseMotionListener(mouseListener);
        }

        // 60fps 动画定时器
        timer = new Timer(16, e -> {
            frame++;
            particles.removeIf(p -> !p.update());
            floaters.forEach(f -> f.update(getWidth(), getHeight(), frame));
            repaint();
        });
        timer.start();
    }

    // ═══════════════════════════════════════════════════════════════════
    //  通用绘制方法
    // ═══════════════════════════════════════════════════════════════════

    /** 绘制深色渐变背景 */
    void drawBackground(Graphics2D g2d, int w, int h) {
        GradientPaint bg = new GradientPaint(0, 0, new Color(15, 20, 40),
                w, h, new Color(35, 15, 50));
        g2d.setPaint(bg);
        g2d.fillRect(0, 0, w, h);

        // 绘制浮动粒子
        for (Floater f : floaters) {
            g2d.setColor(f.color);
            g2d.fillOval((int) f.x, (int) f.y, (int) f.size, (int) f.size);
        }
    }

    /** 绘制鼠标粒子 */
    void drawParticles(Graphics2D g2d) {
        for (Particle p : particles) {
            float alpha = (float) (p.life / p.maxLife);
            g2d.setColor(new Color(
                    p.color.getRed(), p.color.getGreen(), p.color.getBlue(),
                    (int) (alpha * 200)));
            int s = (int) (p.size * alpha);
            g2d.fillOval((int) p.x - s / 2, (int) p.y - s / 2, s, s);
        }
    }

    /** 绘制标题栏 */
    void drawTitle(Graphics2D g2d, String title, String subtitle, int w) {
        // 标题背景条
        g2d.setColor(new Color(0, 0, 0, 80));
        g2d.fillRect(0, 0, w, 55);

        // 标题文字
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2d.setFont(new Font("SansSerif", Font.BOLD, 22));
        g2d.setColor(Color.WHITE);
        g2d.drawString(title, 20, 30);

        g2d.setFont(new Font("SansSerif", Font.PLAIN, 13));
        g2d.setColor(new Color(180, 180, 200));
        g2d.drawString(subtitle, 20, 48);

        // FPS 显示
        g2d.setFont(new Font("Monospaced", Font.PLAIN, 11));
        g2d.setColor(new Color(100, 255, 100));
        g2d.drawString("Frame: " + frame, w - 120, 20);
    }

    // ═══════════════════════════════════════════════════════════════════
    //  场景1：15.1 绘图基础 —— Graphics / Graphics2D 动画
    // ═══════════════════════════════════════════════════════════════════

    /** 场景1：展示 Graphics 基础 + Graphics2D 高级特性（动画版） */
    class Scene1Panel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            int w = getWidth(), h = getHeight();

            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            drawBackground(g2d, w, h);
            drawTitle(g2d, "15.1  绘图基础  Graphics / Graphics2D",
                    "Graphics 基础绘图  |  Graphics2D 抗锯齿 + 渐变 + 旋转  |  移动鼠标查看粒子效果", w);

            // ─── 1. 旋转彩虹同心圆 ───
            int cx = 200, cy = h / 2 + 30;
            for (int i = 0; i < 8; i++) {
                float hue = ((frame * 0.5f + i * 45) % 360) / 360f;
                g2d.setColor(Color.getHSBColor(hue, 0.9f, 1.0f));
                g2d.setStroke(new BasicStroke(3f));
                int r = 160 - i * 18;
                double angle = Math.toRadians(frame * (i % 2 == 0 ? 1 : -1) * 0.5);
                int ox = cx + (int) (5 * Math.cos(angle + i));
                int oy = cy + (int) (5 * Math.sin(angle + i));
                g2d.drawOval(ox - r, oy - r, r * 2, r * 2);
            }
            g2d.setFont(new Font("SansSerif", Font.PLAIN, 12));
            g2d.setColor(new Color(200, 200, 220));
            g2d.drawString("drawOval() 旋转彩虹", cx - 60, cy + 185);

            // ─── 2. 渐变填充旋转矩形 ───
            int rx = 500, ry = h / 2 + 10;
            var saved = g2d.getTransform();
            g2d.rotate(Math.toRadians(frame * 0.8), rx, ry);
            GradientPaint gp = new GradientPaint(
                    rx - 80, ry - 50, Color.getHSBColor((frame * 0.3f % 360) / 360f, 0.8f, 1.0f),
                    rx + 80, ry + 50, Color.getHSBColor(((frame * 0.3f + 180) % 360) / 360f, 0.8f, 1.0f));
            g2d.setPaint(gp);
            g2d.fillRoundRect(rx - 80, ry - 50, 160, 100, 25, 25);
            g2d.setTransform(saved);
            g2d.setColor(new Color(200, 200, 220));
            g2d.drawString("GradientPaint + rotate()", rx - 70, ry + 100);

            // ─── 3. 脉冲半透明圆 ───
            int px = 780, py = h / 2 + 20;
            for (int i = 0; i < 5; i++) {
                double scale = 0.6 + 0.4 * Math.sin(frame * 0.05 + i * 1.2);
                int radius = (int) (80 * scale);
                int alpha = (int) (40 + 30 * Math.sin(frame * 0.03 + i));
                g2d.setColor(new Color(0, 180, 255, Math.max(10, alpha)));
                g2d.fillOval(px - radius + i * 25, py - radius, radius * 2, radius * 2);
            }
            g2d.setColor(new Color(200, 200, 220));
            g2d.drawString("Alpha 脉冲叠加", px - 30, py + 120);

            // ─── 4. 虚线旋转多边形 ───
            int dx = 980, dy = h / 2 + 20;
            saved = g2d.getTransform();
            g2d.rotate(Math.toRadians(-frame * 0.6), dx, dy);
            g2d.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND,
                    10f, new float[]{8f, 4f}, frame * 0.5f));  // 虚线动画偏移
            int[] polyX = new int[6], polyY = new int[6];
            for (int i = 0; i < 6; i++) {
                double a = Math.toRadians(i * 60);
                polyX[i] = dx + (int) (70 * Math.cos(a));
                polyY[i] = dy + (int) (70 * Math.sin(a));
            }
            g2d.setColor(new Color(255, 200, 50));
            g2d.drawPolygon(polyX, polyY, 6);
            g2d.setTransform(saved);
            g2d.setColor(new Color(200, 200, 220));
            g2d.drawString("BasicStroke 虚线动画", dx - 65, dy + 100);

            drawParticles(g2d);
        }
    }

    // ═══════════════════════════════════════════════════════════════════
    //  场景2：15.2 几何图形 —— 旋转形状画廊
    // ═══════════════════════════════════════════════════════════════════

    /** 场景2：展示各种几何图形的动画版 */
    class Scene2Panel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            int w = getWidth(), h = getHeight();

            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            drawBackground(g2d, w, h);
            drawTitle(g2d, "15.2  绘制几何图形  draw / fill 全系列",
                    "线段 | 弧形 | 椭圆 | 矩形 | 多边形 | GeneralPath 贝塞尔曲线", w);

            double t = frame * 0.02;  // 时间参数

            // ─── 1. 旋转线段星芒 ───
            int lx = 160, ly = h / 2 - 30;
            g2d.setStroke(new BasicStroke(2f));
            for (int i = 0; i < 16; i++) {
                double a = Math.toRadians(i * 22.5 + frame * 0.5);
                float hue = i / 16f;
                g2d.setColor(Color.getHSBColor(hue, 0.8f, 1.0f));
                int r1 = 50, r2 = 90 + (int) (15 * Math.sin(t + i));
                g2d.drawLine(
                        lx + (int) (r1 * Math.cos(a)), ly + (int) (r1 * Math.sin(a)),
                        lx + (int) (r2 * Math.cos(a)), ly + (int) (r2 * Math.sin(a)));
            }
            drawSceneLabel(g2d, "drawLine() 星芒", lx, ly + 130);

            // ─── 2. 动态弧/扇形 ───
            int ax = 380, ay = h / 2 - 30;
            float sweep = (float) ((frame * 2) % 360);
            g2d.setStroke(new BasicStroke(3f));
            for (int i = 0; i < 4; i++) {
                g2d.setColor(Color.getHSBColor(i * 0.25f, 0.7f, 0.9f));
                int r = 90 - i * 20;
                g2d.drawArc(ax - r, ay - r, r * 2, r * 2,
                        (int) (sweep + i * 30), 120 + i * 20);
            }
            // 扇形
            g2d.setColor(new Color(255, 180, 50, 120));
            g2d.fillArc(ax - 40, ay - 40, 80, 80, (int) sweep, 200);
            drawSceneLabel(g2d, "drawArc() / fillArc()", ax, ay + 130);

            // ─── 3. 轨道椭圆 ───
            int ex = 600, ey = h / 2 - 20;
            // 轨道
            g2d.setStroke(new BasicStroke(1f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER,
                    10f, new float[]{4f, 4f}, 0f));
            g2d.setColor(new Color(100, 100, 150));
            g2d.drawOval(ex - 100, ey - 50, 200, 100);
            // 行星
            g2d.setStroke(new BasicStroke(1f));
            for (int i = 0; i < 3; i++) {
                double a = t * (1 + i * 0.3) + i * 2.1;
                int planetX = ex + (int) (100 * Math.cos(a));
                int planetY = ey + (int) (50 * Math.sin(a));
                int size = 12 + i * 4;
                g2d.setColor(Color.getHSBColor(i * 0.33f, 0.8f, 1.0f));
                g2d.fillOval(planetX - size / 2, planetY - size / 2, size, size);
            }
            // 中心星
            g2d.setColor(new Color(255, 220, 50));
            g2d.fillOval(ex - 10, ey - 10, 20, 20);
            drawSceneLabel(g2d, "drawOval() 行星轨道", ex, ey + 120);

            // ─── 4. 旋转渐变矩形 ───
            int mx = 820, my = h / 2 - 20;
            saved = g2d.getTransform();
            for (int i = 0; i < 5; i++) {
                g2d.rotate(Math.toRadians(frame * 0.3 + i * 15), mx, my);
                g2d.setColor(new Color(
                        (int) (127 + 127 * Math.sin(t + i)),
                        80, (int) (127 + 127 * Math.cos(t + i)), 100));
                g2d.fillRoundRect(mx - 60, my - 35, 120, 70, 15, 15);
                g2d.setTransform(saved);
            }
            g2d.setColor(new Color(255, 255, 255, 200));
            g2d.setStroke(new BasicStroke(2f));
            g2d.drawRoundRect(mx - 60, my - 35, 120, 70, 15, 15);
            drawSceneLabel(g2d, "fillRoundRect() 旋转", mx, my + 120);

            // ─── 5. GeneralPath 贝塞尔曲线（波浪） ───
            int waveY = h - 100;
            GeneralPath wave = new GeneralPath();
            wave.moveTo(20, waveY);
            for (int x = 20; x < w - 20; x += 5) {
                double y = waveY + 30 * Math.sin(x * 0.02 + t * 2)
                        + 15 * Math.sin(x * 0.04 + t * 3);
                wave.lineTo(x, y);
            }
            g2d.setStroke(new BasicStroke(3f));
            GradientPaint waveGrad = new GradientPaint(0, waveY - 30,
                    Color.CYAN, w, waveY + 30, Color.MAGENTA);
            g2d.setPaint(waveGrad);
            g2d.draw(wave);
            g2d.setFont(new Font("SansSerif", Font.PLAIN, 11));
            g2d.setColor(new Color(180, 180, 200));
            g2d.drawString("GeneralPath 贝塞尔波浪", 25, waveY - 45);

            drawParticles(g2d);
        }

        private AffineTransform saved = new AffineTransform();

        private void drawSceneLabel(Graphics2D g2d, String text, int x, int y) {
            g2d.setFont(new Font("SansSerif", Font.PLAIN, 12));
            g2d.setColor(new Color(200, 200, 220));
            FontMetrics fm = g2d.getFontMetrics();
            g2d.drawString(text, x - fm.stringWidth(text) / 2, y);
        }
    }

    // ═══════════════════════════════════════════════════════════════════
    //  场景3：15.3 颜色与画笔 —— 动态色相环 + 画笔展示
    // ═══════════════════════════════════════════════════════════════════

    /** 场景3：颜色和画笔的动画版 */
    class Scene3Panel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            int w = getWidth(), h = getHeight();

            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                    RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            drawBackground(g2d, w, h);
            drawTitle(g2d, "15.3  颜色与画笔  Color / BasicStroke",
                    "HSB 色相环  |  Alpha 透明度  |  BasicStroke 画笔样式  |  brighter/darker", w);

            // ─── 1. 旋转 HSB 色相环 ───
            int cx = 200, cy = h / 2 + 10;
            int outerR = 150, innerR = 80;
            for (int deg = 0; deg < 360; deg += 2) {
                float hue = ((deg + frame * 0.5f) % 360) / 360f;
                g2d.setColor(Color.getHSBColor(hue, 1.0f, 1.0f));
                double a1 = Math.toRadians(deg);
                double a2 = Math.toRadians(deg + 3);
                int x1 = cx + (int) (innerR * Math.cos(a1));
                int y1 = cy - (int) (innerR * Math.sin(a1));
                int x2 = cx + (int) (outerR * Math.cos(a2));
                int y2 = cy - (int) (outerR * Math.sin(a2));
                g2d.drawLine(x1, y1, x2, y2);
                g2d.drawLine(x1 + 1, y1, x2 + 1, y2);  // 加粗
            }
            // 中心显示当前色相
            float currentHue = (frame * 0.5f % 360) / 360f;
            g2d.setColor(Color.getHSBColor(currentHue, 1.0f, 1.0f));
            g2d.fillOval(cx - 30, cy - 30, 60, 60);
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Monospaced", Font.BOLD, 12));
            g2d.drawString(String.format("H=%.0f", currentHue * 360), cx - 18, cy + 4);
            drawSceneLabel(g2d, "HSB 旋转色相环", cx, cy + outerR + 25);

            // ─── 2. Alpha 透明度渐变条 ───
            int barX = 420, barY = 100, barW = 500, barH = 35;
            for (int x = 0; x < barW; x++) {
                int alpha = (int) (255.0 * x / barW);
                g2d.setColor(new Color(0, 150, 255, alpha));
                g2d.fillRect(barX + x, barY, 1, barH);
            }
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Monospaced", Font.PLAIN, 11));
            g2d.drawString("alpha=0 (透明)", barX, barY + barH + 18);
            g2d.drawString("alpha=255 (不透明)", barX + barW - 140, barY + barH + 18);

            // ─── 3. RGB 渐变三角 ───
            int triY = 190;
            g2d.setFont(new Font("SansSerif", Font.BOLD, 13));
            g2d.setColor(Color.WHITE);
            g2d.drawString("RGB 三原色叠加：", barX, triY);
            triY += 15;
            int triSize = 100;
            // 红色圆
            g2d.setColor(new Color(255, 0, 0, 140));
            g2d.fillOval(barX + 30, triY, triSize, triSize);
            // 绿色圆
            g2d.setColor(new Color(0, 255, 0, 140));
            g2d.fillOval(barX + 80, triY, triSize, triSize);
            // 蓝色圆
            g2d.setColor(new Color(0, 0, 255, 140));
            g2d.fillOval(barX + 55, triY + 45, triSize, triSize);
            g2d.setFont(new Font("Monospaced", Font.PLAIN, 10));
            g2d.setColor(new Color(255, 100, 100));
            g2d.drawString("R", barX + 20, triY + 50);
            g2d.setColor(new Color(100, 255, 100));
            g2d.drawString("G", barX + 175, triY + 50);
            g2d.setColor(new Color(100, 100, 255));
            g2d.drawString("B", barX + 95, triY + triSize + 55);

            // ─── 4. brighter/darker 梯度 ───
            int gradY = 370;
            g2d.setFont(new Font("SansSerif", Font.BOLD, 13));
            g2d.setColor(Color.WHITE);
            g2d.drawString("brighter() / darker() 梯度：", barX, gradY);
            gradY += 20;
            Color base = new Color(80, 140, 220);
            for (int i = -4; i <= 4; i++) {
                Color c = base;
                for (int j = 0; j < Math.abs(i); j++) {
                    c = i < 0 ? c.darker() : c.brighter();
                }
                g2d.setColor(c);
                g2d.fillRoundRect(barX + (i + 4) * 55, gradY, 50, 30, 8, 8);
            }
            g2d.setColor(new Color(180, 180, 200));
            g2d.setFont(new Font("Monospaced", Font.PLAIN, 10));
            g2d.drawString("darker ←", barX, gradY + 48);
            g2d.drawString("→ brighter", barX + 400, gradY + 48);

            // ─── 5. BasicStroke 画笔样式展示 ───
            int strokeY = h - 180;
            g2d.setFont(new Font("SansSerif", Font.BOLD, 13));
            g2d.setColor(Color.WHITE);
            g2d.drawString("BasicStroke 画笔样式：", 30, strokeY);
            strokeY += 20;

            float[] widths = {1f, 3f, 6f, 10f};
            for (int i = 0; i < widths.length; i++) {
                g2d.setStroke(new BasicStroke(widths[i]));
                g2d.setColor(Color.getHSBColor(i * 0.15f, 0.7f, 1.0f));
                int y = strokeY + i * 25;
                g2d.drawLine(30, y, 400, y);
                g2d.setFont(new Font("Monospaced", Font.PLAIN, 10));
                g2d.setColor(new Color(180, 180, 200));
                g2d.drawString("width=" + widths[i], 410, y + 4);
            }

            // 虚线动画
            strokeY += widths.length * 25 + 10;
            g2d.setStroke(new BasicStroke(3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND,
                    10f, new float[]{12f, 6f, 3f, 6f}, frame * 0.5f));
            g2d.setColor(new Color(255, 200, 50));
            g2d.drawLine(30, strokeY, 400, strokeY);
            g2d.setColor(new Color(180, 180, 200));
            g2d.setFont(new Font("Monospaced", Font.PLAIN, 10));
            g2d.drawString("dash 动画偏移", 410, strokeY + 4);

            // 端点样式对比
            strokeY += 25;
            String[] capLabels = {"CAP_BUTT", "CAP_ROUND", "CAP_SQUARE"};
            int[] capValues = {BasicStroke.CAP_BUTT, BasicStroke.CAP_ROUND, BasicStroke.CAP_SQUARE};
            Color[] capColors = {new Color(255, 80, 80), new Color(80, 255, 80), new Color(80, 80, 255)};
            for (int i = 0; i < 3; i++) {
                g2d.setStroke(new BasicStroke(14f, capValues[i], BasicStroke.JOIN_MITER));
                g2d.setColor(capColors[i]);
                int y = strokeY + i * 25;
                g2d.drawLine(500, y, 800, y);
                // 端点参考线
                g2d.setStroke(new BasicStroke(1f));
                g2d.setColor(new Color(100, 100, 100));
                g2d.drawLine(500, y - 12, 500, y + 12);
                g2d.drawLine(800, y - 12, 800, y + 12);
                g2d.setFont(new Font("Monospaced", Font.PLAIN, 10));
                g2d.setColor(new Color(180, 180, 200));
                g2d.drawString(capLabels[i], 810, y + 4);
            }

            drawParticles(g2d);
        }

        private void drawSceneLabel(Graphics2D g2d, String text, int x, int y) {
            g2d.setFont(new Font("SansSerif", Font.PLAIN, 12));
            g2d.setColor(new Color(200, 200, 220));
            FontMetrics fm = g2d.getFontMetrics();
            g2d.drawString(text, x - fm.stringWidth(text) / 2, y);
        }
    }

    // ═══════════════════════════════════════════════════════════════════
    //  场景4：15.4 图像处理 —— 动画版图像操作
    // ═══════════════════════════════════════════════════════════════════

    /** 场景4：图像处理的动画版 */
    class Scene4Panel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            int w = getWidth(), h = getHeight();

            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                    RenderingHints.VALUE_INTERPOLATION_BICUBIC);

            drawBackground(g2d, w, h);
            drawTitle(g2d, "15.4  图像处理  drawImage / 缩放 / 变换",
                    "BufferedImage  |  drawImage() 缩放  |  旋转变换  |  AlphaComposite 半透明", w);

            double t = frame * 0.02;

            // ─── 1. 原图 ───
            int imgX = 60, imgY = 100;
            g2d.drawImage(sampleImage, imgX, imgY, this);
            g2d.setFont(new Font("SansSerif", Font.PLAIN, 12));
            g2d.setColor(new Color(200, 200, 220));
            g2d.drawString("原图 200x150", imgX, imgY + 170);

            // ─── 2. 缩放对比 ───
            int sx = 320, sy = 100;
            g2d.drawImage(sampleImage, sx, sy, 100, 75, this);
            g2d.setColor(new Color(200, 200, 220));
            g2d.drawString("50% 缩小", sx, sy + 90);

            g2d.drawImage(sampleImage, sx + 140, sy - 25, 250, 188, this);
            g2d.setColor(new Color(200, 200, 220));
            g2d.drawString("125% BICUBIC 放大", sx + 140, sy + 180);

            // ─── 3. 旋转图像 ───
            int rx = 830, ry = h / 2;
            var saved = g2d.getTransform();
            g2d.rotate(t, rx, ry);
            g2d.drawImage(sampleImage, rx - 100, ry - 75, 200, 150, this);
            g2d.setTransform(saved);
            g2d.setColor(new Color(200, 200, 220));
            g2d.drawString("rotate() 旋转", rx - 40, ry + 120);

            // ─── 4. 翻转 ───
            int fx = 150, fy = h - 200;
            // 原图
            g2d.drawImage(sampleImage, fx, fy, 120, 90, this);
            // 水平翻转
            saved = g2d.getTransform();
            g2d.scale(-1, 1);
            g2d.drawImage(sampleImage, -(fx + 270 + 120), fy, 120, 90, this);
            g2d.setTransform(saved);
            // 垂直翻转
            saved = g2d.getTransform();
            g2d.scale(1, -1);
            g2d.drawImage(sampleImage, fx + 300, -(fy + 90), 120, 90, this);
            g2d.setTransform(saved);
            g2d.setColor(new Color(200, 200, 220));
            g2d.setFont(new Font("Monospaced", Font.PLAIN, 10));
            g2d.drawString("原图", fx + 40, fy + 105);
            g2d.drawString("scale(-1,1)", fx + 155, fy + 105);
            g2d.drawString("scale(1,-1)", fx + 310, fy + 105);

            // ─── 5. AlphaComposite 半透明叠加 ───
            int ox = 600, oy = h - 220;
            float alpha = (float) (0.3 + 0.4 * Math.sin(t));
            g2d.drawImage(sampleImage, ox, oy, 150, 113, this);
            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));
            g2d.drawImage(sampleImage, ox + 40, oy + 30, 150, 113, this);
            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f));
            g2d.setColor(new Color(200, 200, 220));
            g2d.setFont(new Font("SansSerif", Font.PLAIN, 12));
            g2d.drawString(String.format("AlphaComposite (%.2f)", alpha), ox, oy + 160);

            // ─── 6. getScaledInstance 对比 ───
            int gi = 830, gy = h - 180;
            g2d.setFont(new Font("SansSerif", Font.BOLD, 12));
            g2d.setColor(Color.WHITE);
            g2d.drawString("getScaledInstance:", gi, gy);
            gy += 15;
            Image fast = sampleImage.getScaledInstance(80, 60, Image.SCALE_FAST);
            Image smooth = sampleImage.getScaledInstance(80, 60, Image.SCALE_SMOOTH);
            g2d.drawImage(fast, gi, gy, this);
            g2d.drawImage(smooth, gi + 100, gy, this);
            g2d.setFont(new Font("Monospaced", Font.PLAIN, 9));
            g2d.setColor(new Color(180, 180, 200));
            g2d.drawString("SCALE_FAST", gi, gy + 75);
            g2d.drawString("SCALE_SMOOTH", gi + 100, gy + 75);

            drawParticles(g2d);
        }
    }

    // ═══════════════════════════════════════════════════════════════════
    //  工具方法
    // ═══════════════════════════════════════════════════════════════════

    /** 生成示例图像 */
    static BufferedImage createSampleImage(int width, int height) {
        BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = img.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        GradientPaint bg = new GradientPaint(
                0, 0, new Color(20, 50, 100),
                width, height, new Color(100, 30, 80));
        g2d.setPaint(bg);
        g2d.fillRoundRect(0, 0, width, height, 20, 20);

        // 装饰
        g2d.setColor(new Color(255, 255, 255, 20));
        g2d.fillOval(-15, -15, 80, 80);
        g2d.fillOval(width - 60, height - 60, 80, 80);

        // 星星
        g2d.setColor(new Color(255, 220, 50));
        int cx = width / 2, cy = height / 2;
        int[] sx = new int[10], sy = new int[10];
        for (int i = 0; i < 10; i++) {
            double a = Math.toRadians(i * 36 - 90);
            int r = (i % 2 == 0) ? 40 : 18;
            sx[i] = cx + (int) (r * Math.cos(a));
            sy[i] = cy + (int) (r * Math.sin(a));
        }
        g2d.fillPolygon(sx, sy, 10);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("SansSerif", Font.BOLD, 14));
        FontMetrics fm = g2d.getFontMetrics();
        String title = "Java 2D";
        g2d.drawString(title, (width - fm.stringWidth(title)) / 2, height - 12);

        g2d.dispose();
        return img;
    }

    // ═══════════════════════════════════════════════════════════════════
    //  main 方法
    // ═══════════════════════════════════════════════════════════════════

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║     第15章  Java绘图 —— 四合一炫技动画展示                 ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println("  包含四个动画场景（选项卡切换）：");
        System.out.printf("    [Tab 1]  %-15s %s%n", "15.1 绘图基础", "Graphics/Graphics2D 动画");
        System.out.printf("    [Tab 2]  %-15s %s%n", "15.2 几何图形", "旋转星芒/行星轨道/贝塞尔波浪");
        System.out.printf("    [Tab 3]  %-15s %s%n", "15.3 颜色画笔", "旋转色相环/RGB叠加/虚线动画");
        System.out.printf("    [Tab 4]  %-15s %s%n", "15.4 图像处理", "缩放/旋转/翻转/半透明叠加");
        System.out.println("──────────────────────────────────────────────────────────────");
        System.out.println("  特效：60fps 动画 | 鼠标粒子轨迹 | HSB 色相环 | 浮动粒子背景");

        SwingUtilities.invokeLater(() -> {
            new SectionFifteenShowcase().setVisible(true);
        });
    }
}
