package My_Java_Lessons.Section20;

import javax.tools.*;
import java.io.*;
import java.lang.annotation.*;
import java.lang.reflect.*;
import java.net.URI;
import java.util.*;

/**
 * 第20章 脚本、编译器与注解
 *
 * 本章涵盖三部分内容：
 *   20.1 脚本机制（JSR 223 / ScriptEngine）
 *   20.2 编译器 API（JavaCompiler —— 在 Java 程序中编译 Java 代码）
 *   20.3 注解（Annotation）—— 定义、使用、反射读取
 *
 * 注意：
 *   - JDK 15 移除了 Nashorn JavaScript 引擎，JDK 26 无内置脚本引擎
 *   - 如需 JavaScript 支持，可引入 GraalJS（org.graalvm.js:js-scriptengine）
 *   - JavaCompiler API 需要完整 JDK（不能仅用 JRE）
 *
 * 参考资料：
 *   - corejava-bookcode/v2ch08（原书第12版 script + compiler 示例）
 *   - https://docs.oracle.com/en/java/javase/21/docs/api/java.compiler/javax/tools/JavaCompiler.html
 *
 * @author Auto-generated
 * @version JDK 26
 */
public class SectionTwenty01 {

    public static void main(String[] args) throws Exception {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║           第20章 脚本、编译器与注解                       ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println();

        demoScriptEngine();
        demoJavaCompiler();
        demoAnnotations();

        printSummary();
    }

    // =========================================================================
    // 20.1 脚本机制（JSR 223 / ScriptEngine）
    // =========================================================================

    /**
     * JSR 223 定义了 javax.script 包，提供在 Java 中执行脚本语言的能力。
     *
     * 核心 API：
     *   - ScriptEngineManager: 管理所有可用的脚本引擎
     *   - ScriptEngine: 执行脚本代码
     *   - Bindings: Java 与脚本之间的变量共享
     *   - Invocable: 调用脚本中的函数
     *
     * 历史变迁：
     *   - JDK 6-7: 内置 Rhino (JavaScript)
     *   - JDK 8-14: 内置 Nashorn (JavaScript)
     *   - JDK 15+: Nashorn 被移除（JEP 372），无内置脚本引擎
     *   - 如需 JavaScript: 引入 GraalJS 或 Nashorn 独立包
     */
    static void demoScriptEngine() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  20.1 脚本机制（JSR 223 / ScriptEngine）");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        // --- 1. 检查可用的脚本引擎 ---
        javax.script.ScriptEngineManager manager = new javax.script.ScriptEngineManager();
        List<javax.script.ScriptEngineFactory> factories = manager.getEngineFactories();

        System.out.println("  当前 JDK 可用的脚本引擎:");
        if (factories.isEmpty()) {
            System.out.println("    （无内置脚本引擎 —— JDK 15+ 已移除 Nashorn）");
            System.out.println();
            System.out.println("  如需 JavaScript 支持，添加 Maven 依赖:");
            System.out.println("    <dependency>");
            System.out.println("      <groupId>org.graalvm.js</groupId>");
            System.out.println("      <artifactId>js-scriptengine</artifactId>");
            System.out.println("      <version>24.x.x</version>");
            System.out.println("    </dependency>");
        } else {
            for (javax.script.ScriptEngineFactory factory : factories) {
                System.out.printf("    引擎名: %s, 语言: %s (%s)%n",
                        factory.getEngineName(),
                        factory.getLanguageName(),
                        factory.getLanguageVersion());
                System.out.printf("    MIME类型: %s%n", factory.getMimeTypes());
            }
        }
        System.out.println();

        // --- 2. 展示 API 用法（概念演示）---
        System.out.println("  ScriptEngine API 用法（概念演示）:");
        System.out.println("    // 获取引擎");
        System.out.println("    ScriptEngineManager manager = new ScriptEngineManager();");
        System.out.println("    ScriptEngine engine = manager.getEngineByName(\"javascript\");");
        System.out.println();
        System.out.println("    // 执行脚本");
        System.out.println("    engine.eval(\"var x = 10; var y = 20;\");");
        System.out.println("    Object result = engine.eval(\"x + y\");  // → 30");
        System.out.println();
        System.out.println("    // Java ↔ 脚本共享变量");
        System.out.println("    engine.put(\"name\", \"张三\");");
        System.out.println("    engine.eval(\"var greeting = 'Hello, ' + name\");");
        System.out.println("    System.out.println(engine.get(\"greeting\"));  // → Hello, 张三");
        System.out.println();
        System.out.println("    // 调用脚本函数（需要 Invocable 接口）");
        System.out.println("    engine.eval(\"function add(a, b) { return a + b; }\");");
        System.out.println("    Invocable inv = (Invocable) engine;");
        System.out.println("    Object sum = inv.invokeFunction(\"add\", 3, 5);  // → 8");
        System.out.println();
    }

    // =========================================================================
    // 20.2 编译器 API（JavaCompiler）
    // =========================================================================

    /**
     * javax.tools.JavaCompiler 允许在 Java 程序中动态编译 Java 源代码。
     *
     * 使用场景：
     *   - 动态代码生成（如模板引擎、代码生成器）
     *   - 在线判题系统（OJ）
     *   - 热加载类（编译 + 自定义 ClassLoader）
     *
     * 核心步骤：
     *   1. ToolProvider.getSystemJavaCompiler() 获取编译器
     *   2. 准备源代码（可以是文件，也可以是内存中的字符串）
     *   3. 调用 compiler.getTask().call() 编译
     *   4. 通过 ClassLoader 加载编译后的类
     */
    static void demoJavaCompiler() throws Exception {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  20.2 编译器 API（JavaCompiler）");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        // --- 1. 检查编译器是否可用 ---
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null) {
            System.out.println("  错误: JavaCompiler 不可用（需要完整 JDK，不能仅用 JRE）");
            return;
        }
        System.out.println("  JavaCompiler 可用 ✓");
        System.out.println();

        // --- 2. 在内存中编译一段 Java 代码 ---
        System.out.println("  演示: 在内存中动态编译并执行 Java 代码");
        System.out.println();

        String className = "DynamicHello";
        String sourceCode = """
                public class DynamicHello {
                    public static String greet(String name) {
                        return "Hello from dynamically compiled class! Name: " + name;
                    }
                    public static int factorial(int n) {
                        return n <= 1 ? 1 : n * factorial(n - 1);
                    }
                }
                """;

        System.out.println("  源代码:");
        for (String line : sourceCode.lines().toList()) {
            System.out.println("    " + line);
        }
        System.out.println();

        // 创建内存中的 Java 源文件对象
        JavaFileObject sourceFile = new SimpleJavaFileObject(
                URI.create("string:///" + className + ".java"),
                JavaFileObject.Kind.SOURCE) {
            @Override
            public CharSequence getCharContent(boolean ignoreEncodingErrors) {
                return sourceCode;
            }
        };

        // 编译
        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        JavaCompiler.CompilationTask task = compiler.getTask(
                null, null, diagnostics, null, null, List.of(sourceFile));

        boolean success = task.call();
        System.out.printf("  编译结果: %s%n", success ? "成功 ✓" : "失败 ✗");

        if (!success) {
            for (Diagnostic<? extends JavaFileObject> d : diagnostics.getDiagnostics()) {
                System.out.printf("    错误: %s (行 %d)%n", d.getMessage(null), d.getLineNumber());
            }
            return;
        }

        // --- 3. 加载并执行编译后的类 ---
        // 使用当前目录的 ClassLoader
        try (var classLoader = new java.net.URLClassLoader(
                new java.net.URL[]{new java.io.File(".").toURI().toURL()})) {
            Class<?> clazz = classLoader.loadClass(className);
            Method greetMethod = clazz.getMethod("greet", String.class);
            Method factorialMethod = clazz.getMethod("factorial", int.class);

            String greetResult = (String) greetMethod.invoke(null, "World");
            int factResult = (int) factorialMethod.invoke(null, 5);

            System.out.printf("  调用 greet(\"World\"):  %s%n", greetResult);
            System.out.printf("  调用 factorial(5):     %d%n", factResult);
        } catch (ClassNotFoundException e) {
            System.out.println("  注: 动态类加载需要输出到 classpath 目录，此处演示概念");
            System.out.println("  实际使用时需配置自定义 ClassLoader（ByteArrayClassLoader）");
        }

        // 清理可能生成的 .class 文件
        new File(className + ".class").delete();
        System.out.println();

        // --- 4. 错误诊断示例 ---
        System.out.println("  演示: 编译错误诊断");
        String badCode = "public class BadCode { int x = \"hello\"; }";  // 类型错误
        JavaFileObject badSource = new SimpleJavaFileObject(
                URI.create("string:///BadCode.java"),
                JavaFileObject.Kind.SOURCE) {
            @Override
            public CharSequence getCharContent(boolean ignoreEncodingErrors) {
                return badCode;
            }
        };

        DiagnosticCollector<JavaFileObject> badDiag = new DiagnosticCollector<>();
        JavaCompiler.CompilationTask badTask = compiler.getTask(
                null, null, badDiag, null, null, List.of(badSource));
        badTask.call();

        for (Diagnostic<? extends JavaFileObject> d : badDiag.getDiagnostics()) {
            System.out.printf("    行 %d: %s%n", d.getLineNumber(), d.getMessage(null));
        }
        System.out.println();
    }

    // =========================================================================
    // 20.3 注解（Annotation）
    // =========================================================================

    // ----- 自定义注解定义 -----

    /**
     * 自定义注解: @MyAnnotation
     *
     * 元注解说明：
     *   @Retention(RetentionPolicy.RUNTIME)  —— 运行时保留，可通过反射读取
     *   @Target(ElementType.TYPE)            —— 只能标注在类/接口上
     *   @Documented                          —— 会出现在 Javadoc 中
     */
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.TYPE)
    @Documented
    @interface MyAnnotation {
        String value() default "默认值";
        int priority() default 0;
        String[] tags() default {};
    }

    /**
     * 自定义注解: @MethodInfo
     * 用于标注方法信息，演示 METHOD 级别的注解。
     */
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.METHOD)
    @interface MethodInfo {
        String author() default "unknown";
        String date() default "";
        String description() default "";
        boolean deprecated() default false;
    }

    /**
     * 自定义注解: @FieldInfo
     * 用于标注字段，演示 FIELD 级别的注解。
     */
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.FIELD)
    @interface FieldInfo {
        String column() default "";
        boolean nullable() default true;
        int maxLength() default 255;
    }

    // ----- 使用注解的示例类 -----

    @MyAnnotation(value = "示例服务类", priority = 1, tags = {"service", "demo"})
    static class SampleService {
        @FieldInfo(column = "user_name", nullable = false, maxLength = 50)
        private String userName;

        @FieldInfo(column = "email", nullable = true, maxLength = 100)
        private String email;

        @MethodInfo(author = "张三", date = "2026-01-15", description = "处理用户请求")
        public String process(String request) {
            return "处理: " + request;
        }

        @MethodInfo(author = "李四", date = "2026-02-20", description = "已废弃的方法", deprecated = true)
        @Deprecated
        public void oldMethod() {
            // 旧方法，不推荐使用
        }
    }

    /**
     * 注解演示：
     *   1. 定义自定义注解（使用元注解 @Retention, @Target 等）
     *   2. 在类、方法、字段上应用注解
     *   3. 通过反射 API 读取注解信息
     *
     * 注解 vs 接口：
     *   注解不定义行为，只是附加元数据。
     *   处理器（如框架、编译器插件）负责解释注解并执行相应逻辑。
     */
    static void demoAnnotations() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  20.3 注解（Annotation）");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        Class<?> clazz = SampleService.class;

        // --- 1. 读取类级别注解 ---
        System.out.println("  1. 类级别注解 (@MyAnnotation):");
        if (clazz.isAnnotationPresent(MyAnnotation.class)) {
            MyAnnotation ann = clazz.getAnnotation(MyAnnotation.class);
            System.out.printf("    value:    %s%n", ann.value());
            System.out.printf("    priority: %d%n", ann.priority());
            System.out.printf("    tags:     %s%n", Arrays.toString(ann.tags()));
        }
        System.out.println();

        // --- 2. 读取方法级别注解 ---
        System.out.println("  2. 方法级别注解 (@MethodInfo):");
        for (Method method : clazz.getDeclaredMethods()) {
            if (method.isAnnotationPresent(MethodInfo.class)) {
                MethodInfo info = method.getAnnotation(MethodInfo.class);
                System.out.printf("    方法: %-15s 作者: %-5s 日期: %s  废弃: %s%n",
                        method.getName() + "()", info.author(), info.date(),
                        info.deprecated() ? "是" : "否");
                System.out.printf("      描述: %s%n", info.description());

                // 检查是否同时有 @Deprecated
                if (method.isAnnotationPresent(Deprecated.class)) {
                    System.out.println("      ⚠ 该方法已标记 @Deprecated");
                }
            }
        }
        System.out.println();

        // --- 3. 读取字段级别注解 ---
        System.out.println("  3. 字段级别注解 (@FieldInfo):");
        for (Field field : clazz.getDeclaredFields()) {
            if (field.isAnnotationPresent(FieldInfo.class)) {
                FieldInfo info = field.getAnnotation(FieldInfo.class);
                System.out.printf("    字段: %-12s 列名: %-12s 可空: %-5s 最大长度: %d%n",
                        field.getName(), info.column(),
                        info.nullable() ? "是" : "否", info.maxLength());
            }
        }
        System.out.println();

        // --- 4. 标准注解一览 ---
        System.out.println("  4. Java 标准注解一览:");
        System.out.println("    编译器注解:");
        System.out.println("      @Override       —— 强制检查方法覆写");
        System.out.println("      @Deprecated     —— 标记已过时的 API");
        System.out.println("      @SuppressWarnings —— 抑制编译器警告");
        System.out.println("      @SafeVarargs    —— 抑制堆污染警告（JDK 7+）");
        System.out.println();
        System.out.println("    元注解（用于定义注解的注解）:");
        System.out.println("      @Retention      —— 注解的生命周期（SOURCE/CLASS/RUNTIME）");
        System.out.println("      @Target         —— 注解可以标注的位置（TYPE/METHOD/FIELD等）");
        System.out.println("      @Documented     —— 注解出现在 Javadoc 中");
        System.out.println("      @Inherited      —— 子类继承父类的注解");
        System.out.println("      @Repeatable     —— 允许同一位置重复使用（JDK 8+）");
        System.out.println();

        // --- 5. RetentionPolicy 对比 ---
        System.out.println("  5. RetentionPolicy 对比:");
        System.out.println("    SOURCE   —— 仅存在于源码，编译后丢弃（如 @Override）");
        System.out.println("    CLASS    —— 存在于 .class 文件，运行时不可见（默认值）");
        System.out.println("    RUNTIME  —— 运行时可通过反射读取（框架注解常用）");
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
        System.out.println("  │ 1. JSR 223 提供脚本引擎 API，JDK 15+ 无内置引擎             │");
        System.out.println("  │ 2. JavaCompiler 可在程序中编译 Java 代码（需要 JDK）        │");
        System.out.println("  │ 3. 注解是附加在代码上的元数据，不影响程序逻辑               │");
        System.out.println("  │ 4. @Retention(RUNTIME) 的注解可通过反射 API 读取            │");
        System.out.println("  │ 5. 元注解（@Retention/@Target）用于定义注解的行为            │");
        System.out.println("  │ 6. 注解处理器在编译期工作（AbstractProcessor）               │");
        System.out.println("  └─────────────────────────────────────────────────────────────┘");
        System.out.println();
        System.out.println("  实用建议:");
        System.out.println("    • 注解是 Spring 等框架的核心机制，务必理解（详见 summary）");
        System.out.println("    • 自定义注解 + 反射 可以实现简单的 ORM 映射");
        System.out.println("    • JavaCompiler 在 OJ 系统和动态代码生成中常用");
        System.out.println();
    }
}
