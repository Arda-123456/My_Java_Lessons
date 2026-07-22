package My_Java_Lessons.Section15;

import java.awt.*;
import java.awt.image.BufferedImage;
import javax.swing.*;

/**
 * 15.4 图像处理
 * <p>
 * 本节演示 Java 中绘制和处理图像的方法：
 * <ul>
 *   <li><b>15.4.1 绘制图像</b>：使用 {@link Graphics#drawImage} 绘制图像</li>
 *   <li><b>15.4.2 图像缩放</b>：使用 drawImage 的重载方法实现缩放</li>
 * </ul>
 * <p>
 * <b>核心类</b>：
 * <ul>
 *   <li>{@link Image} —— AWT 图像抽象类</li>
 *   <li>{@link BufferedImage} —— 可直接操作的图像类（支持像素级读写）</li>
 *   <li>{@link ImageIcon} —— Swing 图标组件，可加载图片文件</li>
 *   <li>{@link Toolkit} —— 系统工具类，可加载图片文件</li>
 * </ul>
 * <p>
 * <b>注意</b>：本示例使用程序生成的 BufferedImage 演示，无需外部图片文件。
 * 如需加载外部图片，可使用以下方式：
 * <pre>
 *   // 方式1：ImageIcon（推荐，Swing）
 *   ImageIcon icon = new ImageIcon("path/to/image.png");
 *   Image img = icon.getImage();
 *
 *   // 方式2：Toolkit
 *   Image img = Toolkit.getDefaultToolkit().getImage("path/to/image.png");
 *
 *   // 方式3：ImageIO（支持 BufferedImage）
 *   BufferedImage img = ImageIO.read(new File("path/to/image.png"));
 * </pre>
 * <p>
 * <b>教材对应</b>：15.4.1 绘制图像 / 15.4.2 图像缩放
 */
public class SectionFifteen04 extends JFrame {

    /**
     * 构造函数
     */
    public SectionFifteen04() {
        setTitle("15.4 图像处理 —— 绘制图像与缩放");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(1, 2, 10, 10));

        add(new DrawImagePanel());       // 左侧：绘制图像
        add(new ScaleImagePanel());      // 右侧：图像缩放

        setSize(1050, 550);
        setLocationRelativeTo(null);
    }

    // ═══════════════════════════════════════════════════════════════════
    //  工具方法：生成示例图像
    // ═══════════════════════════════════════════════════════════════════

    /**
     * 程序生成一幅示例图像（BufferedImage）
     * <p>
     * {@link BufferedImage} 是 Java 中最重要的图像类，特点：
     * <ul>
     *   <li>继承自 {@link Image}，可用于所有需要 Image 的地方</li>
     *   <li>可以直接读写像素：{@code getRGB(x, y)} / {@code setRGB(x, y, rgb)}</li>
     *   <li>可以获取 {@link Graphics2D} 对象进行绘制</li>
     *   <li>常用图像类型：
     *     <ul>
     *       <li>{@code TYPE_INT_RGB} —— 24位 RGB（无透明通道）</li>
     *       <li>{@code TYPE_INT_ARGB} —— 32位 ARGB（含透明通道）</li>
     *     </ul>
     *   </li>
     * </ul>
     *
     * @param width  图像宽度
     * @param height 图像高度
     * @return 生成的 BufferedImage 对象
     */
    static BufferedImage createSampleImage(int width, int height) {
        // 创建 BufferedImage：TYPE_INT_ARGB 支持透明通道
        BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = img.createGraphics();  // 获取 Graphics2D 用于绘制

        // 开启抗锯齿
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // 绘制背景渐变
        GradientPaint bg = new GradientPaint(
                0, 0, new Color(30, 60, 120),
                width, height, new Color(80, 30, 100));
        g2d.setPaint(bg);
        g2d.fillRect(0, 0, width, height);

        // 绘制装饰圆
        g2d.setColor(new Color(255, 255, 255, 30));
        g2d.fillOval(-20, -20, 120, 120);
        g2d.fillOval(width - 80, height - 80, 120, 120);

        // 绘制星星图案
        g2d.setColor(new Color(255, 220, 50));
        int cx = width / 2, cy = height / 2;
        int[] starX = new int[10];
        int[] starY = new int[10];
        for (int i = 0; i < 10; i++) {
            double angle = Math.toRadians(i * 36 - 90);
            int r = (i % 2 == 0) ? 50 : 22;            // 交替半径（外圈/内圈）
            starX[i] = cx + (int) (r * Math.cos(angle));
            starY[i] = cy + (int) (r * Math.sin(angle));
        }
        g2d.fillPolygon(starX, starY, 10);

        // 绘制标题文字
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("SansSerif", Font.BOLD, 16));
        FontMetrics fm = g2d.getFontMetrics();
        String title = "Sample Image";
        g2d.drawString(title, (width - fm.stringWidth(title)) / 2, height - 15);

        g2d.dispose();  // ⚠️ 释放 Graphics2D 资源（对 BufferedImage 的 Graphics 必须手动 dispose）
        return img;
    }

    // ═══════════════════════════════════════════════════════════════════
    //  15.4.1 绘制图像
    // ═══════════════════════════════════════════════════════════════════

    /**
     * 绘制图像演示面板
     * <p>
     * <b>Graphics.drawImage() 方法</b>：
     * <pre>
     *   // 基本绘制（在指定位置绘制图像）
     *   drawImage(Image img, int x, int y, ImageObserver observer)
     *
     *   // 指定尺寸绘制（自动缩放）
     *   drawImage(Image img, int x, int y, int width, int height, ImageObserver observer)
     *
     *   // 指定源区域裁剪绘制
     *   drawImage(Image img, int dx1, int dy1, int dx2, int dy2,
     *                          int sx1, int sy1, int sx2, int sy2, ImageObserver observer)
     * </pre>
     * <p>
     * <b>ImageObserver</b>：图像加载监听器。在 JPanel 中绘图时传 {@code this} 即可。
     * JPanel 实现了 ImageObserver 接口，能在图像加载完成时自动重绘。
     */
    static class DrawImagePanel extends JPanel {

        /** 示例图像 */
        private final BufferedImage sampleImage = createSampleImage(180, 140);

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            // ─── 标题 ───
            g2d.setFont(new Font("SansSerif", Font.BOLD, 13));
            g2d.setColor(Color.DARK_GRAY);
            g2d.drawString("15.4.1 绘制图像 drawImage()", 10, 18);

            int y = 30;

            // ═══ 1. 原始尺寸绘制 ═══
            g2d.setFont(new Font("SansSerif", Font.PLAIN, 10));
            g2d.setColor(Color.GRAY);
            g2d.drawString("原始尺寸 (180x140)：", 10, y);
            y += 8;
            // drawImage(img, x, y, observer)
            // observer 传 this（JPanel 实现了 ImageObserver 接口）
            g2d.drawImage(sampleImage, 10, y, this);

            // ═══ 2. 指定尺寸绘制（自动缩放） ═══
            y += 150;
            g2d.setColor(Color.GRAY);
            g2d.drawString("指定尺寸 (90x70 缩小)：", 200, 38);
            // drawImage(img, x, y, width, height, observer)
            g2d.drawImage(sampleImage, 200, y, 90, 70, this);

            g2d.drawString("指定尺寸 (250x80 拉伸)：", 200, 125);
            g2d.drawImage(sampleImage, 200, y + 85, 250, 80, this);

            // ═══ 3. 多次绘制同一图像（图案效果） ═══
            y += 180;
            g2d.setColor(Color.GRAY);
            g2d.drawString("平铺绘制（图案效果）：", 10, y);
            y += 8;
            int tileW = 80, tileH = 60;
            for (int row = 0; row < 2; row++) {
                for (int col = 0; col < 5; col++) {
                    g2d.drawImage(sampleImage,
                            10 + col * (tileW + 5),
                            y + row * (tileH + 5),
                            tileW, tileH, this);
                }
            }

            // ═══ 4. 半透明叠加 ═══
            y += 140;
            g2d.setColor(Color.GRAY);
            g2d.drawString("半透明叠加效果：", 10, y);
            y += 8;
            // 先绘制原图
            g2d.drawImage(sampleImage, 10, y, 120, 90, this);
            // 设置半透明合成模式
            g2d.setComposite(AlphaComposite.getInstance(
                    AlphaComposite.SRC_OVER, 0.5f));      // 50% 透明度
            g2d.drawImage(sampleImage, 50, y + 20, 120, 90, this);
            // 恢复正常合成模式（⚠️ 必须恢复，否则后续绘制都是半透明的）
            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f));
        }
    }

    // ═══════════════════════════════════════════════════════════════════
    //  15.4.2 图像缩放
    // ═══════════════════════════════════════════════════════════════════

    /**
     * 图像缩放演示面板
     * <p>
     * 图像缩放有两种方式：
     * <ul>
     *   <li><b>绘制时缩放</b>：{@code drawImage(img, x, y, w, h, observer)}  —— 不改变原图</li>
     *   <li><b>创建缩放副本</b>：{@code img.getScaledInstance(w, h, hints)}  —— 返回新的 Image 对象</li>
     * </ul>
     * <p>
     * <b>getScaledInstance 缩放算法</b>：
     * <pre>
     *   Image.SCALE_DEFAULT  —— 默认算法（速度优先）
     *   Image.SCALE_FAST     —— 快速缩放（速度最快，质量最低）
     *   Image.SCALE_SMOOTH   —— 平滑缩放（质量最高，速度较慢）
     *   Image.SCALE_REPLICATE —— 像素复制（最近邻算法）
     *   Image.SCALE_AREA_AVERAGING —— 区域平均（适合缩小图像）
     * </pre>
     * <p>
     * <b>RenderingHints 插值算法</b>（配合 drawImage 使用，质量更好）：
     * <pre>
     *   VALUE_INTERPOLATION_NEAREST_NEIGHBOR —— 最近邻（快但粗糙）
     *   VALUE_INTERPOLATION_BILINEAR         —— 双线性（平衡）
     *   VALUE_INTERPOLATION_BICUBIC          —— 双三次（质量最好）
     * </pre>
     */
    static class ScaleImagePanel extends JPanel {

        /** 示例图像 */
        private final BufferedImage sampleImage = createSampleImage(160, 120);

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            // ─── 标题 ───
            g2d.setFont(new Font("SansSerif", Font.BOLD, 13));
            g2d.setColor(Color.DARK_GRAY);
            g2d.drawString("15.4.2 图像缩放", 10, 18);

            int y = 30;

            // ═══ 1. 原图 ═══
            g2d.setFont(new Font("Monospaced", Font.PLAIN, 10));
            g2d.setColor(Color.GRAY);
            g2d.drawString("原图 160x120", 10, y);
            g2d.drawImage(sampleImage, 10, y + 5, this);
            y += 130;

            // ═══ 2. drawImage 绘制时缩放 ═══
            g2d.setColor(Color.GRAY);
            g2d.drawString("drawImage 缩放：", 10, y);
            y += 8;

            // 缩小：80x60（50%）
            g2d.drawImage(sampleImage, 10, y, 80, 60, this);
            g2d.setColor(Color.GRAY);
            g2d.drawString("50% (80x60)", 10, y + 70);

            // 放大：320x240（200%）
            // 使用高质量插值算法
            g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                    RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            g2d.drawImage(sampleImage, 100, y - 5, 200, 150, this);
            g2d.setColor(Color.GRAY);
            g2d.drawString("BICUBIC 200%", 100, y + 155);

            // ═══ 3. getScaledInstance 缩放 ═══
            y += 175;
            g2d.setFont(new Font("SansSerif", Font.PLAIN, 11));
            g2d.setColor(Color.DARK_GRAY);
            g2d.drawString("getScaledInstance() 对比：", 10, y);
            y += 10;

            int scaledW = 100, scaledH = 75;

            // SCALE_FAST（快速但粗糙）
            Image fastImg = sampleImage.getScaledInstance(
                    scaledW, scaledH, Image.SCALE_FAST);
            g2d.drawImage(fastImg, 10, y, this);
            g2d.setFont(new Font("Monospaced", Font.PLAIN, 9));
            g2d.setColor(Color.GRAY);
            g2d.drawString("SCALE_FAST", 10, y + 85);

            // SCALE_SMOOTH（平滑高质量）
            Image smoothImg = sampleImage.getScaledInstance(
                    scaledW, scaledH, Image.SCALE_SMOOTH);
            g2d.drawImage(smoothImg, 120, y, this);
            g2d.setColor(Color.GRAY);
            g2d.drawString("SCALE_SMOOTH", 120, y + 85);

            // SCALE_AREA_AVERAGING（区域平均，适合缩小）
            Image areaImg = sampleImage.getScaledInstance(
                    scaledW, scaledH, Image.SCALE_AREA_AVERAGING);
            g2d.drawImage(areaImg, 230, y, this);
            g2d.setColor(Color.GRAY);
            g2d.drawString("AREA_AVERAGING", 230, y + 85);

            // ═══ 4. 水平/垂直翻转 ═══
            y += 100;
            g2d.setFont(new Font("SansSerif", Font.PLAIN, 11));
            g2d.setColor(Color.DARK_GRAY);
            g2d.drawString("图像翻转（利用坐标变换）：", 10, y);
            y += 10;

            int flipW = 90, flipH = 68;

            // 原图
            g2d.drawImage(sampleImage, 10, y, flipW, flipH, this);
            g2d.setFont(new Font("Monospaced", Font.PLAIN, 9));
            g2d.setColor(Color.GRAY);
            g2d.drawString("原图", 30, y + 78);

            // 水平翻转：保存变换 → 水平缩放(-1, 1) → 绘制 → 恢复
            var saved = g2d.getTransform();
            g2d.scale(-1, 1);                                // X 轴翻转
            g2d.drawImage(sampleImage, -(120 + flipW), y, flipW, flipH, this);
            g2d.setTransform(saved);
            g2d.setColor(Color.GRAY);
            g2d.drawString("水平翻转", 125, y + 78);

            // 垂直翻转
            saved = g2d.getTransform();
            g2d.scale(1, -1);                                // Y 轴翻转
            g2d.drawImage(sampleImage, 230, -(y + flipH), flipW, flipH, this);
            g2d.setTransform(saved);
            g2d.setColor(Color.GRAY);
            g2d.drawString("垂直翻转", 245, y + 78);

            // 180° 旋转（水平+垂直翻转）
            saved = g2d.getTransform();
            g2d.scale(-1, -1);
            g2d.drawImage(sampleImage, -(340 + flipW), -(y + flipH), flipW, flipH, this);
            g2d.setTransform(saved);
            g2d.setColor(Color.GRAY);
            g2d.drawString("180° 旋转", 345, y + 78);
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
        System.out.println("║     15.4  图像处理                              ║");
        System.out.println("╚════════════════════════════════════════════════╝");
        System.out.println("  绘制图像 drawImage()：");
        System.out.printf("    %-40s %s%n", "drawImage(img, x, y, observer)", "原始尺寸绘制");
        System.out.printf("    %-40s %s%n", "drawImage(img, x, y, w, h, observer)", "指定尺寸（自动缩放）");
        System.out.printf("    %-40s %s%n", "AlphaComposite.SRC_OVER + alpha", "半透明叠加绘制");
        System.out.println("──────────────────────────────────────────────────");
        System.out.println("  图像缩放：");
        System.out.printf("    %-40s %s%n", "getScaledInstance(w,h,SCALE_FAST)", "快速缩放");
        System.out.printf("    %-40s %s%n", "getScaledInstance(w,h,SCALE_SMOOTH)", "平滑缩放（推荐）");
        System.out.printf("    %-40s %s%n", "VALUE_INTERPOLATION_BICUBIC", "高质量插值（Graphics2D）");
        System.out.println("──────────────────────────────────────────────────");
        System.out.println("  图像翻转：");
        System.out.printf("    %-40s %s%n", "g2d.scale(-1, 1)", "水平翻转");
        System.out.printf("    %-40s %s%n", "g2d.scale(1, -1)", "垂直翻转");
        System.out.println("──────────────────────────────────────────────────");

        SwingUtilities.invokeLater(() -> {
            new SectionFifteen04().setVisible(true);
        });
    }
}
