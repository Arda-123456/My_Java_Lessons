package Section21;

import java.lang.module.*;
import java.lang.reflect.*;
import java.util.*;
import java.util.stream.*;

/**
 * 第21章 模块系统（Java Platform Module System, JPMS）
 *
 * 模块系统是 Java 9 (JEP 261) 引入的重大架构变化，是 Java 平台自泛型以来
 * 最重要的语言特性。本章涵盖：
 *
 *   21.1 模块概念与动机
 *   21.2 module-info.java 语法（requires / exports / opens / provides / uses）
 *   21.3 使用反射 API 检查模块（Module / ModuleDescriptor / ModuleLayer）
 *   21.4 自动模块（Automatic Module）
 *   21.5 未命名模块（Unnamed Module）
 *   21.6 限定导出与开放包（qualified exports / opens）
 *   21.7 服务（provides / uses）—— ServiceLoader 的模块增强
 *   21.8 jlink 与 jmod 工具
 *
 * 注意：
 *   - 本章为控制台演示，通过反射 API 探索运行时模块信息
 *   - 创建真正的模块项目需要 module-info.java + 特定目录结构
 *   - 本文件本身位于未命名模块（classpath）中
 *
 * 参考资料：
 *   - JEP 261: https://openjdk.org/jeps/261
 *   - corejava-bookcode（原书第12版 serviceLoader 示例）
 *
 * @author Auto-generated
 * @version JDK 26
 */
public class SectionTwentyOne01 {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║       第21章 模块系统（JPMS, JDK 9+）                    ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println();

        demoModuleConcept();
        demoModuleAPI();
        demoModuleLayer();
        demoModuleDescriptor();
        demoAutomaticAndUnnamed();
        demoServiceLoader();
        demoJlinkAndJmod();

        printSummary();
    }

    // =========================================================================
    // 21.1 模块概念与动机
    // =========================================================================

    /**
     * 为什么需要模块系统？
     *
     * 在 JDK 9 之前，Java 存在以下问题：
     *   1. JAR 地狱：类路径（classpath）是扁平的，同一个类只能加载一个版本
     *   2. 缺乏封装：public 类对所有人可见，无法限制访问范围
     *   3. JRE 臃肿：即使只用到 java.util.List，也需要完整的 JRE
     *   4. 安全性差：内部 API（如 sun.misc.Unsafe）被随意使用
     *
     * 模块系统通过以下方式解决：
     *   - 显式声明依赖（requires）
     *   - 控制包可见性（exports）
     *   - 强封装（非导出包的 public 类不可被外部访问）
     *   - jlink 裁剪 JRE
     */
    static void demoModuleConcept() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  21.1 模块概念与动机");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        System.out.println("  模块系统的核心概念:");
        System.out.println("  ┌──────────────────────────────────────────────────────────┐");
        System.out.println("  │  模块 = 一组包 + module-info.java（模块描述文件）        │");
        System.out.println("  │                                                          │");
        System.out.println("  │  requires  → 声明依赖其他模块                            │");
        System.out.println("  │  exports   → 声明对外可见的包                            │");
        System.out.println("  │  opens     → 允许反射访问的包（框架需要）                │");
        System.out.println("  │  provides  → 提供服务实现                                │");
        System.out.println("  │  uses      → 声明使用某个服务接口                        │");
        System.out.println("  │  transitive→ 传递依赖（依赖者不需要再声明）              │");
        System.out.println("  └──────────────────────────────────────────────────────────┘");
        System.out.println();

        System.out.println("  module-info.java 示例:");
        System.out.println("  ┌──────────────────────────────────────────────────────────┐");
        System.out.println("  │  module com.example.myapp {                              │");
        System.out.println("  │      requires java.base;           // 隐式依赖           │");
        System.out.println("  │      requires java.sql;            // 显式依赖           │");
        System.out.println("  │      requires transitive javafx.controls;  // 传递依赖   │");
        System.out.println("  │      exports com.example.api;      // 导出包             │");
        System.out.println("  │      opens com.example.model to com.google.gson;  // 开放│");
        System.out.println("  │      provides SPI with Impl;       // 提供服务           │");
        System.out.println("  │      uses SPI;                     // 使用服务           │");
        System.out.println("  │  }                                                       │");
        System.out.println("  └──────────────────────────────────────────────────────────┘");
        System.out.println();
    }

    // =========================================================================
    // 21.2 Module API —— 运行时检查模块
    // =========================================================================

    /**
     * JDK 9 引入了 java.lang.Module 类，可以在运行时获取模块信息。
     *
     * 关键方法：
     *   - Class.getModule()           —— 获取类所在的模块
     *   - Module.getName()            —— 模块名称
     *   - Module.isNamed()            —— 是否为命名模块
     *   - Module.getDescriptor()      —— 模块描述符
     *   - Module.canRead(other)       —— 是否能读取其他模块
     *   - Module.isExported(pkg)      —— 包是否已导出
     *   - Module.isOpen(pkg, other)   —— 包是否对指定模块开放
     */
    static void demoModuleAPI() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  21.2 Module API —— 运行时检查模块");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        // --- 1. 检查当前类所在模块 ---
        Module currentModule = SectionTwentyOne01.class.getModule();
        System.out.println("  当前类所在模块:");
        String moduleName = currentModule.getName();
        System.out.printf("    名称:   %s%n", moduleName == null || moduleName.isEmpty() ? "（未命名模块）" : moduleName);
        System.out.printf("    是否命名: %s%n", currentModule.isNamed());
        System.out.println();

        // --- 2. 检查核心类的模块 ---
        Class<?>[] sampleClasses = {
            String.class,             // java.base
            java.sql.Connection.class,  // java.sql
            java.util.List.class,     // java.base
            javax.swing.JFrame.class, // java.desktop
        };

        System.out.println("  常见类所在的模块:");
        System.out.printf("    %-35s %-20s%n", "类名", "所属模块");
        System.out.println("    " + "-".repeat(58));
        for (Class<?> clazz : sampleClasses) {
            Module mod = clazz.getModule();
            System.out.printf("    %-35s %s%n", clazz.getName(), mod.getName());
        }
        System.out.println();

        // --- 3. java.base 模块信息 ---
        Module baseModule = String.class.getModule();
        System.out.println("  java.base 模块:");
        System.out.printf("    名称:   %s%n", baseModule.getName());
        System.out.printf("    是否命名: %s%n", baseModule.isNamed());
        ModuleDescriptor desc = baseModule.getDescriptor();
        if (desc != null) {
            System.out.printf("    导出的包数量: %d%n", desc.exports().size());
            System.out.printf("    依赖的模块数: %d%n", desc.requires().size());
        }
        System.out.println();
    }

    // =========================================================================
    // 21.3 ModuleLayer —— 模块层
    // =========================================================================

    /**
     * ModuleLayer 是模块的容器，提供模块之间的隔离和层级关系。
     *
     * JDK 中有两种内置的 ModuleLayer：
     *   - Boot Layer: 启动时创建，包含所有平台模块 + 应用模块
     *   - Empty Layer: 空层，用于创建自定义层
     *
     * 应用场景：
     *   - 同一个应用中加载不同版本的库（通过不同的 ModuleLayer）
     *   - 微服务架构中的模块隔离
     */
    static void demoModuleLayer() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  21.3 ModuleLayer —— 模块层");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        ModuleLayer bootLayer = ModuleLayer.boot();
        System.out.println("  Boot Layer（启动层）信息:");
        List<Module> modules = bootLayer.modules().stream()
                .sorted(Comparator.comparing(Module::getName))
                .toList();
        System.out.printf("    模块总数: %d%n", modules.size());
        System.out.println();

        // 显示前 20 个模块
        System.out.println("    已加载的模块（前 20 个）:");
        for (int i = 0; i < Math.min(20, modules.size()); i++) {
            Module m = modules.get(i);
            System.out.printf("      %-25s", m.getName());
            if (i % 3 == 2 || i == Math.min(20, modules.size()) - 1) {
                System.out.println();
            }
        }
        System.out.println();

        // 检查模块关系
        System.out.println("  模块依赖检查:");
        Module sqlModule = bootLayer.findModule("java.sql").orElse(null);
        Module baseModule = bootLayer.findModule("java.base").orElse(null);
        if (sqlModule != null && baseModule != null) {
            System.out.printf("    java.sql canRead java.base: %s%n", sqlModule.canRead(baseModule));
            System.out.printf("    java.base canRead java.sql: %s%n", baseModule.canRead(sqlModule));
        }
        System.out.println();
    }

    // =========================================================================
    // 21.4 ModuleDescriptor —— 模块描述符详解
    // =========================================================================

    /**
     * ModuleDescriptor 包含模块的完整元数据：
     *   - 模块名称和版本
     *   - requires（依赖列表）
     *   - exports（导出包列表）
     *   - opens（开放包列表）
     *   - provides（服务提供列表）
     *   - uses（服务使用列表）
     */
    static void demoModuleDescriptor() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  21.4 ModuleDescriptor —— 模块描述符详解");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        ModuleDescriptor desc = String.class.getModule().getDescriptor();
        if (desc == null) return;

        System.out.printf("  模块: %s%n", desc.name());
        System.out.printf("  是否开放: %s%n", desc.isOpen());
        System.out.printf("  是否自动: %s%n", desc.isAutomatic());
        System.out.println();

        // --- requires ---
        System.out.println("  requires（依赖）:");
        for (ModuleDescriptor.Requires req : desc.requires()) {
            String modifiers = req.modifiers().stream()
                    .map(m -> m.toString().toLowerCase())
                    .collect(Collectors.joining(" "));
            System.out.printf("    %-12s %s%n",
                    modifiers.isEmpty() ? "(default)" : modifiers,
                    req.name());
        }
        System.out.println();

        // --- exports（只显示前 15 个）---
        System.out.println("  exports（导出的包，前 15 个）:");
        var exports = desc.exports().stream()
                .sorted(Comparator.comparing(ModuleDescriptor.Exports::source))
                .toList();
        for (int i = 0; i < Math.min(15, exports.size()); i++) {
            ModuleDescriptor.Exports exp = exports.get(i);
            System.out.printf("    %s%s%n", exp.source(),
                    exp.targets().isEmpty() ? "" : " to " + exp.targets());
        }
        if (exports.size() > 15) {
            System.out.printf("    ... 还有 %d 个%n", exports.size() - 15);
        }
        System.out.println();
    }

    // =========================================================================
    // 21.5 自动模块与未命名模块
    // =========================================================================

    /**
     * 自动模块（Automatic Module）：
     *   - 普通 JAR 放到模块路径（--module-path）时自动成为自动模块
     *   - 模块名默认为 JAR 文件名（去掉版本号），或由 MANIFEST.MF 的
     *     Automatic-Module-Name 属性指定
     *   - 自动导出和开放所有包
     *   - 可以读取未命名模块中的类
     *
     * 未命名模块（Unnamed Module）：
     *   - classpath 上的所有类都属于未命名模块
     *   - 模块名为空字符串
     *   - 可以读取所有命名模块的导出包
     *   - 但不能被命名模块依赖（单向可见）
     *
     * 兼容性桥梁：自动模块 + 未命名模块 = 平滑迁移路径
     */
    static void demoAutomaticAndUnnamed() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  21.5 自动模块与未命名模块");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        // 当前类在未命名模块中
        Module unnamed = SectionTwentyOne01.class.getModule();
        System.out.println("  未命名模块特征:");
        String unnamedName = unnamed.getName();
        System.out.printf("    当前类模块名: \"%s\"%n", unnamedName == null ? "" : unnamedName);
        System.out.printf("    isNamed():    %s%n", unnamed.isNamed());
        System.out.println("    说明: classpath 上的所有代码都在未命名模块中");
        System.out.println();

        System.out.println("  模块迁移策略:");
        System.out.println("  ┌──────────────────────────────────────────────────────────┐");
        System.out.println("  │  阶段1: 将所有 JAR 放 --module-path → 成为自动模块       │");
        System.out.println("  │  阶段2: 逐个 JAR 添加 module-info.java → 成为命名模块    │");
        System.out.println("  │  阶段3: 应用代码也迁移到命名模块                         │");
        System.out.println("  │                                                          │");
        System.out.println("  │  自动模块的优势:                                          │");
        System.out.println("  │    - 无需修改 JAR 即可放入模块路径                        │");
        System.out.println("  │    - 自动导出所有包                                      │");
        System.out.println("  │    - 可以读取未命名模块（双向兼容）                       │");
        System.out.println("  └──────────────────────────────────────────────────────────┘");
        System.out.println();
    }

    // =========================================================================
    // 21.6 服务（provides / uses）—— ServiceLoader 增强
    // =========================================================================

    /**
     * 模块系统增强了 ServiceLoader 机制：
     *   - 在 module-info.java 中用 provides/uses 声明服务
     *   - 编译器和运行时可以检查服务提供者的完整性
     *   - jlink 可以自动包含所有声明的服务提供者
     *
     * 与传统 META-INF/services 方式的区别：
     *   - 传统方式: 运行时发现，编译器不检查
     *   - 模块方式: 编译时验证，jlink 自动打包
     *
     * 示例 module-info.java:
     *   module com.example.app {
     *       uses com.example.api.PaymentService;
     *       provides com.example.api.PaymentService
     *           with com.example.impl.AliPayService,
     *                com.example.impl.WeChatPayService;
     *   }
     */
    static void demoServiceLoader() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  21.6 服务（provides / uses）—— ServiceLoader 增强");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        System.out.println("  ServiceLoader 工作机制:");
        System.out.println();
        System.out.println("  传统方式（classpath）:");
        System.out.println("    1. 定义接口: PaymentService");
        System.out.println("    2. 实现类: AliPayService, WeChatPayService");
        System.out.println("    3. 创建 META-INF/services/com.example.PaymentService 文件");
        System.out.println("    4. 文件内容写入实现类的全限定名（每行一个）");
        System.out.println("    5. ServiceLoader.load(PaymentService.class) 加载所有实现");
        System.out.println();
        System.out.println("  模块方式（JPMS）:");
        System.out.println("    module provider.module {");
        System.out.println("        requires consumer.module;");
        System.out.println("        provides PaymentService with AliPayService;");
        System.out.println("    }");
        System.out.println("    module consumer.module {");
        System.out.println("        exports com.example.api;  // 导出接口包");
        System.out.println("        uses PaymentService;");
        System.out.println("    }");
        System.out.println();
        System.out.println("  模块方式的优势:");
        System.out.println("    ✓ 编译器验证 provides/uses 匹配");
        System.out.println("    ✓ jlink 自动包含所有服务提供者");
        System.out.println("    ✓ 模块封装性更强（实现类不需要导出）");
        System.out.println();
    }

    // =========================================================================
    // 21.7 jlink 与 jmod 工具
    // =========================================================================

    /**
     * jlink: JDK 9+ 提供的工具，用于创建自定义 JRE。
     *   - 只包含应用所需的模块，大幅减小运行时体积
     *   - 可以交叉编译（如在 Linux 上创建 Windows JRE）
     *
     * jmod: 创建和操作 .jmod 文件（模块归档）。
     *   - .jmod 比 .jar 支持更多类型的内容（如 native 库、配置）
     *   - 用于 jlink 的输入
     *
     * 典型工作流：
     *   1. 编译模块代码 → .class 文件
     *   2. 用 jmod create 打包为 .jmod
     *   3. 用 jlink 创建自定义 JRE（只含需要的模块）
     */
    static void demoJlinkAndJmod() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  21.7 jlink 与 jmod 工具");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        // 显示当前 JDK 中的模块数量
        long platformModules = ModuleLayer.boot().modules().stream()
                .filter(m -> m.getName().startsWith("java.") || m.getName().startsWith("jdk."))
                .count();

        System.out.println("  当前 JDK 平台模块数量: " + platformModules);
        System.out.println("  （jlink 可以只选择需要的模块，创建精简 JRE）");
        System.out.println();

        System.out.println("  jlink 使用示例:");
        System.out.println("  ┌──────────────────────────────────────────────────────────┐");
        System.out.println("  │  # 查看应用需要哪些模块                                  │");
        System.out.println("  │  jdeps --module-path mods -R --multi-release 26 app.jar  │");
        System.out.println("  │                                                          │");
        System.out.println("  │  # 创建自定义 JRE                                        │");
        System.out.println("  │  jlink --module-path $JAVA_HOME/jmods;mods \\            │");
        System.out.println("  │        --add-modules java.base,java.sql,myapp \\          │");
        System.out.println("  │        --output custom-jre \\                             │");
        System.out.println("  │        --strip-debug --compress 2 --no-header-files      │");
        System.out.println("  │                                                          │");
        System.out.println("  │  # 运行应用                                              │");
        System.out.println("  │  custom-jre/bin/java -m myapp/com.example.Main           │");
        System.out.println("  └──────────────────────────────────────────────────────────┘");
        System.out.println();

        System.out.println("  jmod 使用示例:");
        System.out.println("  ┌──────────────────────────────────────────────────────────┐");
        System.out.println("  │  # 创建 .jmod 文件                                       │");
        System.out.println("  │  jmod create --class-path target/classes myapp.jmod      │");
        System.out.println("  │                                                          │");
        System.out.println("  │  # 查看 .jmod 内容                                       │");
        System.out.println("  │  jmod describe myapp.jmod                                │");
        System.out.println("  │                                                          │");
        System.out.println("  │  # 列出 .jmod 中的类                                     │");
        System.out.println("  │  jmod list myapp.jmod                                    │");
        System.out.println("  └──────────────────────────────────────────────────────────┘");
        System.out.println();
    }

    // =========================================================================
    // 总结
    // =========================================================================

    static void printSummary() {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                      本章要点总结                        ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("  ┌─────────────────────────────────────────────────────────────┐");
        System.out.println("  │ 1. 模块是 Java 9 引入的架构特性，解决封装和依赖管理问题     │");
        System.out.println("  │ 2. module-info.java 是模块描述文件，声明 requires/exports   │");
        System.out.println("  │ 3. 强封装：非导出包的 public 类外部不可访问                  │");
        System.out.println("  │ 4. 自动模块让旧 JAR 可以平滑迁移到模块系统                   │");
        System.out.println("  │ 5. 未命名模块 = classpath 上的代码，可读所有命名模块         │");
        System.out.println("  │ 6. jlink 创建精简 JRE，减少部署体积                         │");
        System.out.println("  └─────────────────────────────────────────────────────────────┘");
        System.out.println();
        System.out.println("  实用建议:");
        System.out.println("    • 新项目建议使用模块系统（尤其是库项目）");
        System.out.println("    • 旧项目可以先用自动模块逐步迁移");
        System.out.println("    • Spring Boot 3+ 已全面支持模块系统");
        System.out.println();
    }
}
