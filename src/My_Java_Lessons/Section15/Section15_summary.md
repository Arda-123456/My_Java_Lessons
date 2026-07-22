# My_Java_Lessons.Section15 Java绘图 - 知识总结

## 📖 章节概述

本章主要介绍 Java 中的绘图编程，包括绘图基础（Graphics / Graphics2D / Canvas）、绘制几何图形、设置颜色与画笔、图像处理。通过本章的学习，你将掌握如何使用 Java 的 AWT/Swing 绘图 API 在组件上绘制各种图形、设置颜色和线条样式、加载和处理图像。此外，本章在结尾引出 JavaFX 技术，展示 Java 图形编程的现代化演进方向。

---

## ⚠️ Java 绘图编程重要规范

> **在开始学习绘图编程之前，必须先了解以下核心规范。** 违反这些规范是绘图编程中最常见也最难以排查的 Bug 来源。

### 1. Swing 绘图必须重写 paintComponent() 方法

在 Swing 中，自定义绘图必须通过重写 `JPanel`（或 `JComponent`）的 `paintComponent(Graphics g)` 方法实现，**不能重写 `paint()` 方法**（会覆盖子组件的绘制）。

```java
// ✅ 正确做法：重写 paintComponent()
class MyPanel extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);  // ⚠️ 必须先调用父类方法清除背景
        g.drawLine(10, 10, 200, 100);
    }
}

// ❌ 错误做法：重写 paint()（会覆盖子组件）
class MyPanel extends JPanel {
    @Override
    public void paint(Graphics g) {
        g.drawLine(10, 10, 200, 100);  // 子组件不会被绘制！
    }
}
```

### 2. 必须调用 super.paintComponent(g)

`super.paintComponent(g)` 负责清除组件的旧画面（背景），如果省略，会出现**画面残留**（重影）问题。

```java
// ✅ 正确：先调用 super 清除背景
protected void paintComponent(Graphics g) {
    super.paintComponent(g);   // 清除旧画面
    g.drawOval(10, 10, 50, 50); // 绘制新画面
}

// ❌ 错误：不调用 super → 移动窗口时出现残影
protected void paintComponent(Graphics g) {
    g.drawOval(10, 10, 50, 50); // 旧画面未清除，出现重影！
}
```

### 3. Graphics 对象不能手动创建

Graphics 对象由 JVM 自动创建并传入 `paintComponent()` 方法，开发者**不能** `new Graphics()`。如需在组件外绘制图像，使用 `BufferedImage.createGraphics()`。

```java
// ✅ 正确：使用 JVM 传入的 Graphics
protected void paintComponent(Graphics g) {
    g.drawLine(0, 0, 100, 100);  // 使用 JVM 创建的 g
}

// ✅ 正确：使用 BufferedImage 离屏绘制
BufferedImage img = new BufferedImage(200, 200, BufferedImage.TYPE_INT_ARGB);
Graphics2D g2d = img.createGraphics();
g2d.drawLine(0, 0, 100, 100);
g2d.dispose();  // ⚠️ BufferedImage 的 Graphics 必须手动 dispose

// ❌ 错误：不能 new Graphics()
Graphics g = new Graphics();  // 编译错误！Graphics 是抽象类
```

### 4. 刷新画面使用 repaint()

程序不能直接调用 `paintComponent()`，必须通过 `repaint()` 方法通知 JVM 安排重绘。

```java
// ✅ 正确：调用 repaint() 请求重绘
button.addActionListener(e -> {
    count++;
    myPanel.repaint();  // 通知 JVM 重新调用 paintComponent()
});

// ❌ 错误：直接调用 paintComponent()
button.addActionListener(e -> {
    myPanel.paintComponent(g);  // 不允许直接调用！
});
```

### 5. BufferedImage 的 Graphics 必须 dispose

从 `BufferedImage.createGraphics()` 获取的 Graphics2D 对象使用完毕后必须调用 `dispose()` 释放资源，否则可能导致内存泄漏。

```java
BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
Graphics2D g2d = img.createGraphics();
// ... 绘制操作 ...
g2d.dispose();  // ⚠️ 必须释放
```

---

## 📚 章节结构

```
第十五章 Java绘图
├── 15.1 Java绘图基础
│   ├── 15.1.1 Graphics 绘图类
│   ├── 15.1.2 Graphics2D 绘图类
│   └── 15.1.3 Canvas 绘图类
├── 15.2 绘制几何图形
│   ├── 线段（drawLine）
│   ├── 弧形（drawArc / fillArc）
│   ├── 圆和椭圆（drawOval / fillOval）
│   ├── 矩形和圆角矩形（drawRect / drawRoundRect）
│   └── 多边形和多边线（drawPolygon / drawPolyline）
├── 15.3 设置颜色与画笔
│   ├── 15.3.1 设置颜色（Color 类 / RGB / HSB）
│   └── 15.3.2 设置画笔（BasicStroke 类）
├── 15.4 图像处理
│   ├── 15.4.1 绘制图像（drawImage）
│   └── 15.4.2 图像缩放（getScaledInstance / RenderingHints）
├── 15.5 难点解答
│   ├── 15.5.1 大部分方法需要重写
│   └── 15.5.2 AWT 与 Swing 组件的区别
└── 15.6 小结及补充
```

---

## 15.1 Java 绘图基础

### 📌 核心概念

**教材原话**：
> Java 提供了丰富的绘图功能，可以在各种组件上绘制图形、文字和图像。Java 的绘图功能主要通过 java.awt 包中的 Graphics 类和 Graphics2D 类来实现。

### 🔑 知识点

1. **三大绘图类**

| 类 | 包 | 说明 | 推荐度 |
|---|---|------|--------|
| `Graphics` | java.awt | 基础绘图类，提供线段/矩形/椭圆/文字等基本绘图方法 | 基础（必须了解） |
| `Graphics2D` | java.awt | Graphics 的子类，提供抗锯齿/渐变/旋转/Shape 等高级功能 | 推荐 |
| `Canvas` | java.awt | AWT 绘图组件，通过重写 paint() 方法绘图 | 了解即可 |

2. **绘图方法的调用时机**

JVM 在以下情况自动调用绘图方法：
- 组件首次显示时
- 窗口被遮挡后重新显示时
- 窗口大小改变时
- 调用 `repaint()` 方法时

3. **Swing vs AWT 绘图方法对比**

| 对比项 | Swing (JPanel) | AWT (Canvas) |
|--------|---------------|--------------|
| 重写方法 | `paintComponent(Graphics g)` | `paint(Graphics g)` |
| 双缓冲 | 默认开启 | 需手动实现 |
| 组件类型 | 轻量级 | 重量级 |
| 调用 super | 必须 `super.paintComponent(g)` | 可选 |

4. **Graphics2D 的获取方式**

```java
// Graphics2D 是 Graphics 的子类，通过强制转型获取
Graphics2D g2d = (Graphics2D) g;
```

### 📝 示例代码
```
SectionFifteen01.java        # 15.1 绘图基础（Graphics / Graphics2D / Canvas 全面演示）
SectionFifteenShowcase.java  # 四合一炫技动画（15.1~15.4 综合展示，60fps 动画 + 粒子特效）
```

---

## 15.2 绘制几何图形

### 📌 核心概念

**教材原话**：
> 使用 Graphics 类可以绘制各种基本几何图形，包括线段、弧形、圆、椭圆、矩形、圆角矩形、多边形等。每种图形都有 draw（空心轮廓）和 fill（实心填充）两个版本。

### 🔑 知识点

1. **Graphics 绘图方法速查表**

| 方法 | 说明 | 空心 | 实心 |
|------|------|------|------|
| 线段 | `drawLine(x1, y1, x2, y2)` | drawLine | —— |
| 弧形 | `drawArc(x, y, w, h, startAngle, arcAngle)` | drawArc | fillArc |
| 圆/椭圆 | `drawOval(x, y, w, h)` | drawOval | fillOval |
| 矩形 | `drawRect(x, y, w, h)` | drawRect | fillRect |
| 圆角矩形 | `drawRoundRect(x, y, w, h, arcW, arcH)` | drawRoundRect | fillRoundRect |
| 多边形 | `drawPolygon(xPoints, yPoints, nPoints)` | drawPolygon | fillPolygon |
| 多边线 | `drawPolyline(xPoints, yPoints, nPoints)` | drawPolyline | —— |

2. **Graphics2D Shape 对象**

Graphics2D 引入了 `Shape` 接口，用面向对象的方式描述图形：

| Shape 实现类 | 说明 |
|-------------|------|
| `Line2D.Double(x1, y1, x2, y2)` | 线段 |
| `Rectangle2D.Double(x, y, w, h)` | 矩形 |
| `RoundRectangle2D.Double(x, y, w, h, arcW, arcH)` | 圆角矩形 |
| `Ellipse2D.Double(x, y, w, h)` | 椭圆 |
| `Arc2D.Double(x, y, w, h, start, extent, type)` | 弧形（OPEN/CHORD/PIE） |
| `GeneralPath` | 自定义路径（支持贝塞尔曲线） |

3. **关键参数说明**

| 参数 | 说明 |
|------|------|
| `(x, y)` | 图形外接矩形**左上角**坐标 |
| `startAngle` | 弧形起始角度（0° = 3点钟方向，逆时针为正） |
| `arcAngle` | 弧度角度（正 = 逆时针，负 = 顺时针） |
| `arcWidth/arcHeight` | 圆角矩形的圆角大小（越大越圆） |

### 📝 示例代码
```
SectionFifteen02.java     # 15.2 绘制几何图形（draw/fill 全系列 + Graphics2D Shape）
```

---

## 15.3 设置颜色与画笔

### 📌 核心概念

**教材原话**：
> 在绘图时，可以设置绘制的颜色和画笔样式。Color 类用于设置颜色，BasicStroke 类用于设置画笔的宽度、虚线模式等。

### 🔑 知识点

1. **Color 类**

**预定义常量**（13 种）：

| 常量 | RGB | 常量 | RGB |
|------|-----|------|-----|
| `Color.BLACK` | (0,0,0) | `Color.WHITE` | (255,255,255) |
| `Color.RED` | (255,0,0) | `Color.GREEN` | (0,255,0) |
| `Color.BLUE` | (0,0,255) | `Color.YELLOW` | (255,255,0) |
| `Color.CYAN` | (0,255,255) | `Color.MAGENTA` | (255,0,255) |
| `Color.ORANGE` | (255,200,0) | `Color.PINK` | (255,175,175) |
| `Color.GRAY` | (128,128,128) | `Color.LIGHT_GRAY` | (192,192,192) |
| `Color.DARK_GRAY` | (64,64,64) | | |

**构造方法**：

| 方式 | 代码 | 说明 |
|------|------|------|
| RGB 整数 | `new Color(255, 128, 0)` | r/g/b 各取 0~255 |
| RGB + Alpha | `new Color(255, 128, 0, 128)` | 带透明度（0=全透明，255=不透明） |
| 十六进制 | `new Color(0xFF8000)` | 0xRRGGBB 格式 |
| 浮点数 | `new Color(1.0f, 0.5f, 0.0f)` | r/g/b 各取 0.0f~1.0f |
| HSB 模型 | `Color.getHSBColor(h, s, b)` | h=色相, s=饱和度, b=亮度（各 0~1） |

**常用方法**：

| 方法 | 说明 |
|------|------|
| `brighter()` | 返回更亮的颜色 |
| `darker()` | 返回更暗的颜色 |
| `getRed()/getGreen()/getBlue()` | 获取 RGB 分量 |
| `getAlpha()` | 获取透明度 |

2. **BasicStroke 类**

**构造方法**：

| 构造方法 | 说明 |
|---------|------|
| `BasicStroke(width)` | 指定线宽 |
| `BasicStroke(width, cap, join)` | 指定线宽、端点、拐角 |
| `BasicStroke(width, cap, join, miter, dash, phase)` | 完整参数（含虚线） |

**端点样式（cap）**：

| 常量 | 说明 |
|------|------|
| `CAP_BUTT` | 平直端点（默认） |
| `CAP_ROUND` | 圆头端点 |
| `CAP_SQUARE` | 方块端点（延伸半线宽） |

**拐角样式（join）**：

| 常量 | 说明 |
|------|------|
| `JOIN_MITER` | 尖角（默认） |
| `JOIN_ROUND` | 圆角 |
| `JOIN_BEVEL` | 斜角 |

**虚线参数**：

```java
// dash 数组定义虚实交替模式：{实线长度, 空白长度, 实线长度, ...}
float[] dash = {10f, 5f, 3f, 5f};  // 10px实线 → 5px空白 → 3px实线 → 5px空白
new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND, 10f, dash, 0f);
```

### 📝 示例代码
```
SectionFifteen03.java     # 15.3 设置颜色与画笔（Color / BasicStroke 全面演示）
```

---

## 15.4 图像处理

### 📌 核心概念

**教材原话**：
> 除了绘制基本图形外，Java 还提供了处理图像的功能。可以使用 drawImage() 方法在组件上绘制图像，也可以通过缩放等方法对图像进行处理。

### 🔑 知识点

1. **图像加载方式**

| 方式 | 代码 | 返回类型 |
|------|------|---------|
| ImageIcon | `new ImageIcon("path.png").getImage()` | Image |
| Toolkit | `Toolkit.getDefaultToolkit().getImage("path.png")` | Image |
| ImageIO | `ImageIO.read(new File("path.png"))` | BufferedImage |

2. **drawImage() 方法**

| 方法签名 | 说明 |
|---------|------|
| `drawImage(img, x, y, observer)` | 原始尺寸绘制 |
| `drawImage(img, x, y, w, h, observer)` | 指定尺寸（自动缩放） |
| `drawImage(img, dx1,dy1,dx2,dy2, sx1,sy1,sx2,sy2, observer)` | 裁剪源区域绘制 |

3. **图像缩放**

| 方式 | 代码 | 说明 |
|------|------|------|
| 绘制时缩放 | `drawImage(img, x, y, w, h, this)` | 不改变原图 |
| 创建缩放副本 | `img.getScaledInstance(w, h, hints)` | 返回新 Image |
| 高质量插值 | `setRenderingHint(KEY_INTERPOLATION, VALUE_INTERPOLATION_BICUBIC)` | Graphics2D 方式 |

**getScaledInstance 算法**：

| 常量 | 说明 |
|------|------|
| `SCALE_DEFAULT` | 默认算法 |
| `SCALE_FAST` | 快速（速度优先） |
| `SCALE_SMOOTH` | 平滑（质量优先，推荐） |
| `SCALE_AREA_AVERAGING` | 区域平均（适合缩小） |

4. **图像变换**

| 操作 | 代码 |
|------|------|
| 水平翻转 | `g2d.scale(-1, 1)` |
| 垂直翻转 | `g2d.scale(1, -1)` |
| 旋转 | `g2d.rotate(Math.toRadians(angle), cx, cy)` |
| 半透明叠加 | `g2d.setComposite(AlphaComposite.getInstance(SRC_OVER, 0.5f))` |

### 📝 示例代码
```
SectionFifteen04.java     # 15.4 图像处理（绘制图像 / 缩放 / 翻转）
```

---

## ⭐ 四合一炫技动画展示

### 📌 概述

`SectionFifteenShowcase.java` 是本章的综合炫技演示，将 15.1~15.4 四节内容合并为一个全功能动画窗口，通过 **JTabbedPane 选项卡** 切换四个展示场景。

### 🔑 炫技特性

| 特性 | 技术实现 | 对应章节 |
|--------|----------|----------|
| 60fps 平滑动画 | `javax.swing.Timer`（16ms 间隔） | 15.1 |
| 鼠标粒子轨迹 | `MouseMotionListener` + Particle 类 | 15.1 |
| 背景浮动粒子 | 60 个 Floater 对象 + sin 波动 | 15.1 |
| 旋转彩虹同心圆 | HSB 色相 + drawOval 动画 | 15.1/15.3 |
| 渐变旋转矩形 | `GradientPaint` + `rotate()` | 15.1 |
| 旋转线段星芒 | 16 条彩色线段 + 旋转角度 | 15.2 |
| 行星轨道 | drawOval 轨道 + 三角函数行星 | 15.2 |
| GeneralPath 波浪 | 贝塞尔曲线波浪 + 渐变描边 | 15.2 |
| HSB 旋转色相环 | 360° 色相环动态旋转 | 15.3 |
| BasicStroke 动画 | 虚线 dash 偏移 + 端点对比 | 15.3 |
| 图像旋转/翻转 | `rotate()` + `scale(-1,1)/(1,-1)` | 15.4 |
| AlphaComposite | 半透明叠加动画 | 15.4 |

### 📝 运行方法

```bash
java -cp out My_Java_Lessons.Section15.SectionFifteenShowcase
```

> **提示**：移动鼠标可产生彩色粒子轨迹效果，点击选项卡切换不同场景。

---

## 15.5 难点解答

### 15.5.1 大部分方法需要重写

**教材原话**：
> AWT 画图功能最常用的类是 Graphics 类，而绘制组件的 Graphics 对象是由 Java 虚拟机创建的，这就导致开发者想要在组件中绘图只能通过重写 paint() 方法实现。不止 paint() 方法，update() 方法、repaint() 方法都只能通过重写更改逻辑。

**解释**：

| 方法 | 所属类 | 说明 |
|------|--------|------|
| `paint(Graphics g)` | AWT Component | 绘制组件外观（AWT 重写此方法） |
| `paintComponent(Graphics g)` | Swing JComponent | 绘制组件内容（Swing 重写此方法） |
| `update(Graphics g)` | AWT Component | 先清除背景再调用 paint() |
| `repaint()` | Component | 请求重绘（内部调用 update → paint） |

**调用链**：
```
repaint() → update(g) → paint(g)
               ↓
         Swing: paintComponent(g) → paintBorder(g) → paintChildren(g)
```

### 15.5.2 AWT 与 Swing 组件的区别

**教材原话**：
> AWT 与 Swing 都是 Java JDK中自带的图像开发框架，Swing 实际上是在 AWT 的基础上扩展出来的，所以 Swing 比 AWT 更实用、兼容性更强，但 AWT 比 Swing 更细致，更贴近底层。AWT 的绘图功能是 Swing 所不具备的，开发者可用使用 AWT 的绘图功能让 Swing 程序界面变得更加丰富多彩。

**对比表**：

| 对比项 | AWT | Swing |
|--------|-----|-------|
| 包 | `java.awt` | `javax.swing` |
| 组件类型 | 重量级（依赖操作系统） | 轻量级（纯 Java 实现） |
| 跨平台 | 外观随平台变化 | 统一外观（可换 Look&Feel） |
| 组件前缀 | 无前缀（Button, Frame） | J 前缀（JButton, JFrame） |
| 绘图方法 | `paint(Graphics g)` | `paintComponent(Graphics g)` |
| 双缓冲 | 需手动实现 | 默认开启 |
| 推荐度 | 了解原理 | 实际开发使用 |

---

## 15.6 小结及补充

### BufferedImage 离屏绘制

`BufferedImage` 是 Java 图像处理的核心类，支持在内存中创建和操作图像：

```java
// 创建 BufferedImage（TYPE_INT_ARGB 支持透明通道）
BufferedImage img = new BufferedImage(200, 200, BufferedImage.TYPE_INT_ARGB);
Graphics2D g2d = img.createGraphics();

// 开启抗锯齿
g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
        RenderingHints.VALUE_ANTIALIAS_ON);

// 绘制内容...
g2d.setColor(Color.RED);
g2d.fillOval(10, 10, 180, 180);

g2d.dispose();  // ⚠️ 必须释放

// 将 BufferedImage 绘制到屏幕上
protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    g.drawImage(img, 0, 0, this);
}
```

### Font 字体设置

```java
// Font(name, style, size)
Font font = new Font("Serif", Font.BOLD | Font.ITALIC, 20);
g2d.setFont(font);

// 常用字体族：
// "Serif"       —— 衬线体（如 Times New Roman）
// "SansSerif"   —— 无衬线体（如 Arial）
// "Monospaced"  —— 等宽体（如 Courier）
// "Dialog"      —— 对话框字体
```

### RenderingHints 渲染提示

```java
// 抗锯齿（线条边缘平滑）
g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
        RenderingHints.VALUE_ANTIALIAS_ON);

// 高质量插值（图像缩放平滑）
g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
        RenderingHints.VALUE_INTERPOLATION_BICUBIC);

// 文字抗锯齿
g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
        RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
```

---

## 📊 知识点关系图

```
第十五章 Java绘图
│
├── 绘图基础（15.1）
│   ├── Graphics —— 基础绘图类（drawLine/drawRect/drawOval/drawString）
│   ├── Graphics2D —— 高级绘图（抗锯齿/渐变/旋转/Shape 接口）
│   └── Canvas —— AWT 绘图组件（paint 方法，了解即可）
│
├── 绘制几何图形（15.2）
│   ├── draw*() 系列 —— 空心轮廓图形
│   ├── fill*() 系列 —— 实心填充图形
│   ├── Graphics2D Shape —— Line2D/Ellipse2D/Arc2D/GeneralPath
│   └── 核心参数 —— (x,y) 外接矩形左上角，角度 0°=3 点钟方向
│
├── 颜色与画笔（15.3）
│   ├── Color 类 —— 13 种预定义常量 / RGB / HSB / Alpha 透明度
│   ├── brighter()/darker() —— 自动调整明暗
│   └── BasicStroke —— 线宽 / 端点(cap) / 拐角(join) / 虚线(dash)
│
├── 图像处理（15.4）
│   ├── drawImage() —— 原始绘制 / 缩放绘制 / 裁剪绘制
│   ├── getScaledInstance() —— 创建缩放副本（FAST/SMOOTH/AREA_AVERAGING）
│   ├── BufferedImage —— 内存图像（离屏绘制/像素操作）
│   └── 变换 —— 翻转(scale) / 旋转(rotate) / 半透明(AlphaComposite)
│
├── 难点解答（15.5）
│   ├── paint()/paintComponent()/update()/repaint() 调用链
│   └── AWT vs Swing 组件对比
│
└── 小结及补充（15.6）
    ├── BufferedImage 离屏绘制
    ├── Font 字体设置
    ├── RenderingHints 渲染提示
    └── → JavaFX（从 AWT/Swing 到现代图形框架）
```

---

## 🎯 重点总结

### 重要程度表格

| 知识点 | 重要程度 | 实际应用 | 优先级 |
|--------|---------|---------|--------|
| paintComponent() 重写 | ⭐⭐⭐⭐⭐ | 高 | P0 |
| super.paintComponent(g) | ⭐⭐⭐⭐⭐ | 高 | P0 |
| Graphics 基本绘图方法 | ⭐⭐⭐⭐⭐ | 高 | P0 |
| Graphics2D 抗锯齿 | ⭐⭐⭐⭐⭐ | 高 | P0 |
| Color 颜色设置 | ⭐⭐⭐⭐⭐ | 高 | P0 |
| BasicStroke 画笔样式 | ⭐⭐⭐⭐ | 高 | P1 |
| Graphics2D Shape 对象 | ⭐⭐⭐⭐ | 中 | P1 |
| drawImage() 图像绘制 | ⭐⭐⭐⭐ | 中 | P1 |
| 图像缩放与变换 | ⭐⭐⭐ | 中 | P2 |
| BufferedImage 离屏绘制 | ⭐⭐⭐ | 中 | P2 |
| AWT vs Swing 区别 | ⭐⭐⭐ | 中 | P2 |
| Canvas 绘图 | ⭐⭐ | 低 | P3 |

### 常见面试题

1. **Swing 中自定义绘图应该重写哪个方法？为什么不能重写 paint()？**
2. **super.paintComponent(g) 的作用是什么？不调用会怎样？**
3. **Graphics 和 Graphics2D 有什么区别？如何获取 Graphics2D？**
4. **Graphics 对象能否手动 new？如何获取 Graphics 对象？**
5. **如何刷新 Swing 组件的画面？能直接调用 paintComponent() 吗？**
6. **drawXxx() 和 fillXxx() 有什么区别？**
7. **Color 类支持哪些构造方式？Alpha 通道是什么？**
8. **BasicStroke 的 cap 和 join 参数分别控制什么？**
9. **如何设置虚线？dash 数组的含义是什么？**
10. **如何绘制图像？drawImage() 的 observer 参数是什么？**
11. **图像缩放有哪些方式？SCALE_SMOOTH 和 SCALE_FAST 有什么区别？**
12. **BufferedImage 的 Graphics 需要手动 dispose 吗？为什么？**
13. **AWT 和 Swing 的主要区别是什么？**

### 易错点提醒

1. ❌ 重写 `paint()` 而非 `paintComponent()` → 子组件不显示
2. ❌ 不调用 `super.paintComponent(g)` → 画面残留（重影）
3. ❌ 直接调用 `paintComponent()` → 应调用 `repaint()`
4. ❌ `drawOval(x, y, w, h)` 的 (x,y) 是圆心 → 实际是外接矩形**左上角**
5. ❌ `drawArc` 的起始角度 0° 在 12 点钟方向 → 实际在 **3 点钟方向**
6. ❌ 列索引从 0 开始 → `drawString(str, x, y)` 的 y 是**基线**，不是文字顶部
7. ❌ `new Color(256, 0, 0)` → RGB 范围 0~255，超出抛 `IllegalArgumentException`
8. ❌ BasicStroke 虚线 dash 数组传 null → 实线（不是报错）
9. ❌ 忘记调用 `g2d.dispose()` → BufferedImage 的 Graphics 资源泄漏
10. ❌ 设置半透明后未恢复 Composite → 后续所有绘制都半透明
11. ❌ 旋转变换后未恢复 Transform → 后续图形全部旋转
12. ❌ 使用 Canvas + paint() 在 Swing 窗口中 → 推荐改用 JPanel + paintComponent()

---

## 📖 学习建议

### 学习顺序

1. **先阅读绘图编程重要规范** → 掌握 paintComponent / super 调用 / repaint 机制
2. **学习绘图基础** → 理解 Graphics / Graphics2D / Canvas 的区别
3. **学习几何图形** → 掌握 draw/fill 系列方法和 Shape 对象
4. **学习颜色与画笔** → 掌握 Color 构造和 BasicStroke 参数
5. **学习图像处理** → 掌握 drawImage / 缩放 / 变换
6. **阅读难点解答** → 理解 paint 调用链和 AWT vs Swing

### 实践建议

1. ✅ 运行 SectionFifteen01.java 观察三种绘图类的效果差异
2. ✅ 运行 SectionFifteen02.java 对比 draw/fill 系列和 Shape 对象
3. ✅ 运行 SectionFifteen03.java 观察颜色模型和画笔样式的视觉效果
4. ✅ 运行 SectionFifteen04.java 学习图像绘制和缩放操作
5. ✅ 运行 SectionFifteenShowcase.java 查看四合一炫技动画，综合感受所有绘图效果
6. ✅ 尝试修改参数（颜色值、线宽、弧角等）观察变化

---

## 🚀 从 AWT/Swing 到 JavaFX：Java 图形编程的演进

### AWT/Swing 的局限性

通过本章的学习，你应该已经体会到 **AWT/Swing 绘图编程的特点和不足**：

| 局限性 | 具体表现 |
|--------|---------|
| **手动绘图** | 每帧画面都要在 paintComponent() 中手动绘制，无声明式 UI |
| **无硬件加速** | AWT/Swing 基于 CPU 渲染，无 GPU 加速 |
| **外观陈旧** | Swing 的默认外观（Metal L&F）与现代 UI 差距大 |
| **动画复杂** | 需要手动用 Timer + repaint() 实现动画循环 |
| **无 CSS 样式** | 不能像 Web 那样用 CSS 快速美化界面 |
| **响应式困难** | 缩放/适配不同分辨率需要大量手动计算 |

### JavaFX —— Java 图形编程的现代化选择

**JavaFX** 是 Oracle 推出的新一代 Java 图形框架，逐步替代 AWT/Swing：

| AWT/Swing 痛点 | JavaFX 解决方案 | 核心技术 |
|---------------|---------------|---------|
| 手动绘图 | FXML 声明式 UI + CSS 样式 | XML + CSS |
| 无硬件加速 | Prism 渲染引擎（GPU 加速） | 硬件加速 |
| 外观陈旧 | Modena 现代主题 + CSS 可定制 | CSS 3 |
| 动画复杂 | Timeline / Transition API | 声明式动画 |
| 无数据绑定 | Property 属性绑定（类似 MVVM） | JavaFX Properties |
| 仅桌面 | 支持桌面 + Web（via WebView） | 多平台 |

### 技术演进路线

```
AWT（Java 1.0，1996年）
  ↓  解决跨平台外观 → Swing（Java 1.2，1998年）
  ↓  解决现代化需求 → JavaFX（2008年，JDK 11 后独立模块）
  ↓  解决移动端     → Android UI / Compose Multiplatform
```

**学习路径建议**：

```
Java 基础绘图（本章）→ 理解 GUI 原理 → 学习 JavaFX → 学习现代 UI 框架
         ↑                                    ↑
         你现在在这里                    现代 Java 桌面应用标准
```

### 一个直观的代码对比

**Swing 绘制一个按钮**（本章写法）：

```java
JButton button = new JButton("按钮");
button.setFont(new Font("SansSerif", Font.BOLD, 16));
button.setBackground(Color.BLUE);
button.setForeground(Color.WHITE);
button.setBorder(new LineBorder(Color.DARK_GRAY, 2));
panel.add(button);  // 手动添加到面板
```

**JavaFX 创建同一个按钮**（学完 JavaFX 后的写法）：

```java
Button button = new Button("按钮");
button.setStyle("-fx-font-size: 16px; -fx-background-color: blue; -fx-text-fill: white;");
root.getChildren().add(button);  // 一行 CSS 搞定样式
```

### 下一步学习建议

1. **先巩固 Java 基础** → 完成本书所有章节
2. **理解 GUI 原理** → 本章学到的事件模型、布局管理、绘图原理在所有框架中通用
3. **学习 JavaFX** → 现代 Java 桌面应用开发标准
4. **学习 CSS 基础** → JavaFX 使用 CSS 定制界面样式
5. **学习 Scene Builder** → JavaFX 的可视化界面设计工具

---

## 📚 扩展阅读

### 相关知识点

- **Java2D API**：java.awt.geom、java.awt.image 包的高级图形处理
- **JavaFX**：现代 Java 图形框架（javafx.scene 包）
- **SwingWorker**：在后台线程执行耗时任务并更新 GUI
- **BufferStrategy**：高性能双缓冲绘图（游戏开发）
- **Java Image I/O**：javax.imageio 包的图像读写和格式转换

### 推荐资源

- 《Java 核心技术》第 7 章：Swing 用户界面
- Oracle 官方教程：2D Graphics
- JavaFX 官方文档：openjfx.io
- 《Java Swing Hacks》：Swing 高级技巧

---

## 📁 代码清单

所有示例代码位置：
```
d:\project\java_project\src\My_Java_Lessons.Section15\
```

代码结构：
```
My_Java_Lessons.Section15/
├── SectionFifteen01.java        # 15.1 绘图基础（Graphics/Graphics2D/Canvas）
├── SectionFifteen02.java        # 15.2 绘制几何图形（draw/fill 全系列 + Shape 对象）
├── SectionFifteen03.java        # 15.3 设置颜色与画笔（Color/BasicStroke）
├── SectionFifteen04.java        # 15.4 图像处理（drawImage/缩放/翻转）
├── SectionFifteenShowcase.java  # ⭐ 四合一炫技动画（60fps/粒子/色相环/行星轨道）
├── Section15_summary.md         # 知识总结（本文件）
└── readme.txt                   # 章节大纲
```

运行示例：
```bash
# 编译
javac -encoding UTF-8 -d out src/My_Java_Lessons.Section15/*.java

# 运行各节示例
java -cp out My_Java_Lessons.Section15.SectionFifteen01        # 15.1 绘图基础
java -cp out My_Java_Lessons.Section15.SectionFifteen02        # 15.2 绘制几何图形
java -cp out My_Java_Lessons.Section15.SectionFifteen03        # 15.3 设置颜色与画笔
java -cp out My_Java_Lessons.Section15.SectionFifteen04        # 15.4 图像处理
java -cp out My_Java_Lessons.Section15.SectionFifteenShowcase  # ⭐ 四合一炫技动画
```

---

**📝 最后更新**：2026-06-02
**✏️ 作者**：教学示例
**📚 适用**：Java 初学者，第十五章 Java 绘图完整总结
**🎓 目标**：掌握 Java AWT/Swing 绘图编程基础，理解绘图原理和核心 API，为后续学习 JavaFX 打下基础
