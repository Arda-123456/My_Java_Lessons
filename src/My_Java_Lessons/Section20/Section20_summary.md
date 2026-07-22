# My_Java_Lessons.Section20 脚本、编译器与注解 - 知识总结

## 📖 章节概述

本章涵盖三部分内容：

| 小节 | 内容 | 实用程度 |
|------|------|---------|
| 20.1 | JSR 223 脚本引擎 | ⭐ 日常很少使用，了解即可 |
| 20.2 | JavaCompiler 动态编译 API | ⭐⭐ OJ系统、代码生成场景 |
| 20.3 | 注解（Annotation） | ⭐⭐⭐⭐⭐ **Spring 等框架的核心，务必精通** |

---

## 一、JSR 223 脚本引擎详解

### 1.1 概述与历史变迁

JSR 223（`javax.script` 包）定义了在 Java 中执行脚本语言的标准 API。

| JDK 版本 | 内置引擎 | 说明 |
|----------|---------|------|
| JDK 6-7 | **Rhino** (JavaScript) | Mozilla 的 JS 引擎，速度较慢 |
| JDK 8-14 | **Nashorn** (JavaScript) | 全新实现，支持 ES5.1，性能更好 |
| JDK 15+ | **无** | Nashorn 被移除（JEP 372） |
| 替代方案 | **GraalJS** | GraalVM 的高性能 JS 引擎，需额外引入 |

> ⚠ JDK 15+ 没有内置脚本引擎。如需 JavaScript 支持，必须引入 GraalJS 依赖。

### 1.2 核心 API

```java
javax.script.ScriptEngineManager manager = new javax.script.ScriptEngineManager();

// 获取脚本引擎
ScriptEngine engine = manager.getEngineByName("javascript");  // 按名称
ScriptEngine engine2 = manager.getEngineByExtension("js");    // 按扩展名
ScriptEngine engine3 = manager.getEngineByMimeType("application/javascript"); // 按 MIME

// 查看所有可用引擎
List<ScriptEngineFactory> factories = manager.getEngineFactories();
for (ScriptEngineFactory f : factories) {
    System.out.println(f.getEngineName() + " - " + f.getLanguageName());
}
```

### 1.3 执行脚本

```java
ScriptEngine engine = manager.getEngineByName("javascript");

// 基本执行
Object result = engine.eval("1 + 2");              // → 3
Object result2 = engine.eval("'Hello' + ' World'"); // → "Hello World"

// 多行脚本
engine.eval("""
    var x = 10;
    var y = 20;
    var sum = x + y;
""");
Object sum = engine.get("sum");  // → 30

// 从文件执行
engine.eval(new FileReader("script.js"));
```

### 1.4 变量绑定（Bindings）

Java 与脚本之间通过 `Bindings` 共享变量：

```java
// 方式1: 直接 put/get（使用引擎默认作用域）
engine.put("name", "张三");
engine.put("age", 25);
engine.eval("var greeting = 'Hello, ' + name + ', age=' + age");
String greeting = (String) engine.get("greeting");  // "Hello, 张三, age=25"

// 方式2: 使用 Bindings 对象（更灵活）
Bindings bindings = engine.createBindings();
bindings.put("count", 100);
engine.eval("count = count * 2", bindings);
int newCount = (int) bindings.get("count");  // 200

// 方式3: ScriptContext 多作用域
ScriptContext context = new SimpleScriptContext();
Bindings engineScope = context.getBindings(ScriptContext.ENGINE_SCOPE);
Bindings globalScope = context.getBindings(ScriptContext.GLOBAL_SCOPE);
engineScope.put("local", "引擎作用域");
globalScope.put("global", "全局作用域");
engine.eval("print(local + global)", context);
```

**作用域说明**：

| 作用域 | 常量 | 生命周期 | 优先级 |
|--------|------|---------|--------|
| ENGINE_SCOPE | `ScriptContext.ENGINE_SCOPE` | 单次执行 | 高（覆盖全局） |
| GLOBAL_SCOPE | `ScriptContext.GLOBAL_SCOPE` | 引擎生命周期 | 低 |

### 1.5 调用脚本函数（Invocable）

```java
// 定义脚本函数
engine.eval("""
    function add(a, b) {
        return a + b;
    }
    function greet(name) {
        return 'Hello, ' + name;
    }
""");

// 调用顶层函数
Invocable inv = (Invocable) engine;
Object sum = inv.invokeFunction("add", 3, 5);       // → 8
Object msg = inv.invokeFunction("greet", "张三");     // → "Hello, 张三"

// 调用脚本对象的方法
engine.eval("""
    var calculator = {
        multiply: function(a, b) { return a * b; }
    };
""");
Object result = inv.invokeMethod(engine.get("calculator"), "multiply", 4, 5); // → 20
```

### 1.6 编译脚本（Compilable）

对于需要重复执行的脚本，编译后执行性能更好：

```java
// 编译脚本（只编译一次）
Compilable compilable = (Compilable) engine;
CompiledScript compiled = compilable.compile("x + y");

// 多次执行（绑定不同变量）
Bindings b1 = engine.createBindings();
b1.put("x", 10); b1.put("y", 20);
Object r1 = compiled.eval(b1);  // → 30

Bindings b2 = engine.createBindings();
b2.put("x", 100); b2.put("y", 200);
Object r2 = compiled.eval(b2);  // → 300
```

### 1.7 Java ↔ 脚本对象互操作

```java
// Java 对象传入脚本
List<String> names = new ArrayList<>(List.of("张三", "李四"));
engine.put("names", names);
engine.eval("""
    for (var i = 0; i < names.size(); i++) {
        print(names.get(i));
    }
    names.add('王五');  // 脚本修改 Java 对象
""");
System.out.println(names);  // [张三, 李四, 王五] ← 被脚本修改了

// 脚本返回 Java 可操作的对象
engine.eval("var obj = { name: 'test', value: 42 }");
Object obj = engine.get("obj");  // JS 对象 → Java 中的 ScriptObjectMirror
```

### 1.8 GraalJS 集成

JDK 15+ 如需 JavaScript 支持，添加 Maven 依赖：

```xml
<dependency>
    <groupId>org.graalvm.js</groupId>
    <artifactId>js-scriptengine</artifactId>
    <version>24.1.0</version>
</dependency>
<!-- GraalJS 还需要以下依赖 -->
<dependency>
    <groupId>org.graalvm.js</groupId>
    <artifactId>js</artifactId>
    <version>24.1.0</version>
</dependency>
```

```java
// 使用方式与 Nashorn 完全一致（JSR 223 标准 API）
ScriptEngine graalEngine = new ScriptEngineManager()
    .getEngineByName("graal.js");

// GraalJS 独有配置
Bindings bindings = graalEngine.getBindings(ScriptContext.ENGINE_SCOPE);
bindings.put("polyglot.js.allowAllAccess", true);   // 允许访问 Java 类
bindings.put("polyglot.js.ecmascriptVersion", "2022"); // 指定 ES 版本

graalEngine.eval("var list = Java.type('java.util.ArrayList');");
```

> ⭐ GraalJS 支持 ES2022+，性能远超 Nashorn，是生产环境的推荐选择。

---

## 二、JavaCompiler 动态编译 API 详解

### 2.1 概述

`javax.tools.JavaCompiler` 允许在 Java 程序中动态编译 Java 源代码。

**使用场景**：
- 在线判题系统（OJ）
- 代码生成器（模板引擎）
- 动态规则引擎
- 热加载类（编译 + 自定义 ClassLoader）

> ⚠ JavaCompiler 需要完整 JDK 环境，不能仅用 JRE。可通过 `ToolProvider.getSystemJavaCompiler()` 检查是否可用。

### 2.2 基本编译流程

```java
// 1. 获取编译器
JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();

// 2. 编译文件
int result = compiler.run(null, null, null, "src/MyClass.java");
// 参数: stdin, stdout, stderr, 源文件路径...
// 返回 0 表示成功

// 3. 使用 DiagnosticCollector 收集诊断信息
DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
StandardJavaFileManager fileManager = compiler.getStandardFileManager(diagnostics, null, null);

Iterable<? extends JavaFileObject> compilationUnits =
    fileManager.getJavaFileObjectsFromFiles(List.of(new File("src/MyClass.java")));

JavaCompiler.CompilationTask task = compiler.getTask(
    null,           // Writer for additional output (null = System.err)
    fileManager,    // JavaFileManager
    diagnostics,    // DiagnosticListener
    null,           // 编译选项 (如 List.of("-Xlint:unchecked"))
    null,           // 要处理的注解类名
    compilationUnits // 要编译的源文件
);

boolean success = task.call();

// 输出编译错误/警告
for (Diagnostic<? extends JavaFileObject> d : diagnostics.getDiagnostics()) {
    System.out.printf("行 %d, 列 %d: %s%n",
        d.getLineNumber(), d.getColumnNumber(), d.getMessage(null));
}
```

### 2.3 内存中编译（不写文件）

这是最实用的功能——直接编译字符串代码，无需写文件：

```java
// 自定义 JavaFileObject —— 从字符串读取源码
class StringJavaFileObject extends SimpleJavaFileObject {
    private final String code;

    protected StringJavaFileObject(String className, String code) {
        super(URI.create("string:///" + className.replace('.', '/') + ".java"),
              Kind.SOURCE);
        this.code = code;
    }

    @Override
    public CharSequence getCharContent(boolean ignoreEncodingErrors) {
        return code;
    }
}

// 自定义 JavaFileObject —— 编译输出到内存（字节数组）
class ByteArrayJavaFileObject extends SimpleJavaFileObject {
    private final String className;
    private byte[] bytecode;

    protected ByteArrayJavaFileObject(String className) {
        super(URI.create("byte:///" + className.replace('.', '/') + ".class"),
              Kind.CLASS);
        this.className = className;
    }

    @Override
    public OutputStream openOutputStream() {
        return new ByteArrayOutputStream() {
            @Override
            public void close() {
                bytecode = this.toByteArray();
            }
        };
    }

    public byte[] getBytecode() { return bytecode; }
    public String getClassName() { return className; }
}

// 自定义 JavaFileManager —— 使用内存文件对象
class MemoryFileManager extends ForwardingJavaFileManager<JavaFileManager> {
    private final Map<String, ByteArrayJavaFileObject> classFiles = new HashMap<>();

    protected MemoryFileManager(JavaFileManager fileManager) {
        super(fileManager);
    }

    @Override
    public JavaFileObject getJavaFileForOutput(Location location,
            String className, JavaFileObject.Kind kind, FileObject sibling) {
        ByteArrayJavaFileObject fileObject = new ByteArrayJavaFileObject(className);
        classFiles.put(className, fileObject);
        return fileObject;
    }

    public Map<String, ByteArrayJavaFileObject> getClassFiles() {
        return classFiles;
    }
}
```

### 2.4 完整示例：内存编译 + 动态加载

```java
public class DynamicCompiler {

    // 自定义 ClassLoader —— 从内存加载类
    static class MemoryClassLoader extends ClassLoader {
        private final Map<String, byte[]> classBytes;

        public MemoryClassLoader(Map<String, byte[]> classBytes) {
            this.classBytes = classBytes;
        }

        @Override
        protected Class<?> findClass(String name) throws ClassNotFoundException {
            byte[] bytes = classBytes.get(name);
            if (bytes == null) throw new ClassNotFoundException(name);
            return defineClass(name, bytes, 0, bytes.length);
        }
    }

    public static Class<?> compileAndLoad(String className, String sourceCode)
            throws Exception {
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null) {
            throw new RuntimeException("需要完整 JDK 环境");
        }

        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        MemoryFileManager fileManager =
            new MemoryFileManager(compiler.getStandardFileManager(diagnostics, null, null));

        // 准备源文件
        JavaFileObject sourceFile = new StringJavaFileObject(className, sourceCode);

        // 编译
        JavaCompiler.CompilationTask task = compiler.getTask(
            null, fileManager, diagnostics, null, null, List.of(sourceFile));

        boolean success = task.call();
        if (!success) {
            for (Diagnostic<? extends JavaFileObject> d : diagnostics.getDiagnostics()) {
                System.err.printf("编译错误 行%d: %s%n",
                    d.getLineNumber(), d.getMessage(null));
            }
            throw new RuntimeException("编译失败");
        }

        // 从内存加载类
        Map<String, byte[]> classBytes = new HashMap<>();
        fileManager.getClassFiles().forEach((name, obj) ->
            classBytes.put(name, obj.getBytecode()));

        MemoryClassLoader loader = new MemoryClassLoader(classBytes);
        return loader.loadClass(className);
    }

    // 使用示例
    public static void main(String[] args) throws Exception {
        String code = """
            public class DynamicHello implements java.util.function.Function<String, String> {
                @Override
                public String apply(String name) {
                    return "Hello, " + name + "! Generated at " + java.time.LocalDateTime.now();
                }
            }
            """;

        Class<?> clazz = compileAndLoad("DynamicHello", code);
        java.util.function.Function<String, String> func =
            (java.util.function.Function<String, String>) clazz.getDeclaredConstructor().newInstance();
        System.out.println(func.apply("World"));
    }
}
```

### 2.5 编译选项配置

```java
List<String> options = List.of(
    "-Xlint:unchecked",                          // 未检查警告
    "-Xlint:deprecation",                        // 过时 API 警告
    "-source", "21",                             // 源码版本
    "-target", "21",                             // 目标版本
    "-classpath", System.getProperty("java.class.path"),  // 类路径
    "-parameters"                                // 保留方法参数名
);

JavaCompiler.CompilationTask task = compiler.getTask(
    null, fileManager, diagnostics, options, null, compilationUnits);
```

### 2.6 编译诊断信息详解

```java
for (Diagnostic<? extends JavaFileObject> d : diagnostics.getDiagnostics()) {
    System.out.println("Kind:     " + d.getKind());          // ERROR, WARNING, NOTE, MANDATORY_WARNING
    System.out.println("Source:   " + d.getSource().getName()); // 源文件名
    System.out.println("Line:     " + d.getLineNumber());    // 行号
    System.out.println("Column:   " + d.getColumnNumber());  // 列号
    System.out.println("Position: " + d.getPosition());      // 绝对位置
    System.out.println("Message:  " + d.getMessage(null));   // 消息（Locale）
    System.out.println("Code:     " + d.getCode());          // 诊断代码
}
```

| Diagnostic.Kind | 含义 |
|----------------|------|
| `ERROR` | 编译错误，编译失败 |
| `WARNING` | 警告 |
| `MANDATORY_WARNING` | 强制警告（如 -Xlint） |
| `NOTE` | 信息性消息 |
| `OTHER` | 其他 |

---

## 三、注解（Annotation）核心原理 ⭐⭐⭐⭐⭐

### 3.1 什么是注解？

**注解 = 附加在代码上的元数据标签，本身不影响程序逻辑。**

```java
@Override                           // JDK 内置注解
public String toString() { ... }

@MyAnnotation(value = "示例")        // 自定义注解
public class MyClass { ... }
```

**注解的本质**：
- 编译后，注解信息存储在 `.class` 文件的属性区
- 运行时（如果 `@Retention(RUNTIME)`），可通过反射 API 读取
- 注解本身是接口：`@interface MyAnnotation` 编译后生成 `MyAnnotation extends java.lang.annotation.Annotation`

### 3.2 JDK 内置注解详解

#### 编译器注解

| 注解 | 作用 | `@Retention` | `@Target` |
|------|------|-------------|-----------|
| `@Override` | 强制检查方法覆写 | SOURCE | METHOD |
| `@Deprecated` | 标记已过时的 API | RUNTIME | 多种 |
| `@SuppressWarnings` | 抑制编译器警告 | SOURCE | 多种 |
| `@SafeVarargs` | 抑制堆污染警告 | SOURCE | CONSTRUCTOR + METHOD |
| `@FunctionalInterface` | 标记函数式接口 | RUNTIME | TYPE |

```java
// @Override —— 编译器检查是否正确覆写父类/接口方法
@Override
public String toString() { return "..."; }  // ✅ 正确覆写

@Override
public String tostring() { return "..."; }  // ❌ 编译错误：拼写错误

// @Deprecated —— 标记过时 API，编译时产生警告
@Deprecated(since = "2.0", forRemoval = true)  // JDK 9+ 增强
public void oldMethod() { ... }

// @SuppressWarnings —— 抑制指定类型的警告
@SuppressWarnings("unchecked")     // 抑制泛型未检查警告
@SuppressWarnings({"deprecation", "rawtypes"})  // 多种警告
public void legacyCode() {
    oldMethod();  // 不再产生 deprecation 警告
}

// @SafeVarargs —— 抑制可变参数的堆污染警告
@SafeVarargs
public static <T> List<T> asList(T... elements) {
    return List.of(elements);
}

// @FunctionalInterface —— 标记函数式接口（仅一个抽象方法）
@FunctionalInterface
public interface StringProcessor {
    String process(String input);
    // 可以有 default 方法和 static 方法，不影响函数式接口
    default String processDefault(String s) { return s; }
}
```

**常用 @SuppressWarnings 值**：

| 值 | 抑制的警告 |
|----|----------|
| `"unchecked"` | 泛型未检查 |
| `"deprecation"` | 使用过时 API |
| `"rawtypes"` | 原始类型 |
| `"unused"` | 未使用的代码 |
| `"null"` | 空指针分析 |
| `"all"` | 所有警告 |

### 3.3 自定义注解语法

```java
@Retention(RetentionPolicy.RUNTIME)   // 元注解：生命周期
@Target({ElementType.TYPE, ElementType.METHOD})  // 元注解：可标注位置
@Documented                           // 元注解：出现在 Javadoc 中
public @interface MyAnnotation {
    // 注解元素（类似接口方法）
    String value() default "默认值";   // 必须有 default 值
    int priority() default 0;
    String[] tags() default {};
}
```

**使用注解**：
```java
@MyAnnotation(value = "用户服务", priority = 1, tags = {"service", "user"})
public class UserService { ... }

// 只有 value 一个元素时，可省略名称
@MyAnnotation("简单标记")
public class SimpleClass { ... }
```

**注解元素的限制**：
- 类型只能是：基本类型、String、Class、枚举、注解、以上类型的数组
- ❌ 不能用 `Object`、`List`、`Map` 等复杂类型
- 默认值必须是编译期常量
- 元素名 `value` 在只有一个元素时可省略

```java
// ✅ 合法的元素类型
@interface ValidAnnotation {
    int count() default 0;                    // 基本类型
    String name() default "";                 // String
    Class<?> type() default Object.class;     // Class
    RetentionPolicy policy() default RUNTIME;  // 枚举
    MyAnnotation ref() default @MyAnnotation; // 注解
    String[] tags() default {};               // 数组
}

// ❌ 非法的元素类型
@interface InvalidAnnotation {
    Object obj();          // ❌ 编译错误
    List<String> list();   // ❌ 编译错误
    Integer num();         // ❌ 编译错误（不能用包装类）
}
```

### 3.4 五大元注解详解

| 元注解 | 作用 | 常用值 |
|--------|------|--------|
| `@Retention` | 注解生命周期 | `SOURCE` / `CLASS` / `RUNTIME` |
| `@Target` | 可标注位置 | `TYPE` / `METHOD` / `FIELD` / `PARAMETER` / `CONSTRUCTOR` 等 |
| `@Documented` | 是否出现在 Javadoc | 无参数，标记即可 |
| `@Inherited` | 子类是否继承父类注解 | 无参数，仅对 `@Target(TYPE)` 有效 |
| `@Repeatable` | 是否可重复标注 | 需指定容器注解类 |

#### RetentionPolicy 深入理解

```mermaid
graph LR
    A["源代码 (.java)"] -->|编译| B["字节码 (.class)"]
    B -->|加载| C["运行时 JVM"]

    A -->|"SOURCE 级别<br/>编译时丢弃"| S["@Override<br/>@SuppressWarnings"]
    B -->|"CLASS 级别<br/>运行时不可见（默认值）<br/>Lombok 字节码操作"| CL["Lombok @Data 等"]
    C -->|"RUNTIME 级别<br/>反射可读取"| R["Spring / JPA / MyBatis<br/>框架注解"]
```

**选择建议**：
- `SOURCE`：仅给编译器或注解处理器看的（如 `@Override`）
- `CLASS`：需要字节码操作工具处理的（如 Lombok 的 `@Data`）
- `RUNTIME`：需要运行时反射读取的（几乎所有框架注解）

#### @Target 常用值

```java
@Target({
    ElementType.TYPE,           // 类、接口、枚举、注解
    ElementType.FIELD,          // 字段
    ElementType.METHOD,         // 方法
    ElementType.PARAMETER,      // 方法参数
    ElementType.CONSTRUCTOR,    // 构造器
    ElementType.LOCAL_VARIABLE, // 局部变量
    ElementType.ANNOTATION_TYPE,// 注解类型（用于元注解）
    ElementType.PACKAGE,        // 包（package-info.java）
    ElementType.TYPE_PARAMETER, // 类型参数（泛型，JDK 8+）
    ElementType.TYPE_USE        // 类型使用（任何类型引用处，JDK 8+）
})
```

#### @Inherited 的局限性

```java
@Inherited
@Retention(RUNTIME)
@Target(ElementType.TYPE)
@interface MyInherited {}

@MyInherited
class Parent {}
class Child extends Parent {}

// ✅ 类继承：Child.class.getAnnotation(MyInherited.class) 不为 null

// ❌ 接口继承：不生效
@MyInherited
interface Animal {}
interface Dog extends Animal {}
// Dog.class.getAnnotation(MyInherited.class) → null

// ❌ 方法覆写：不生效
// ❌ 字段继承：不生效
```

> ⚠ `@Inherited` 只对**类继承**有效，接口、方法、字段均不生效。Spring 通过 `AnnotationUtils.findAnnotation()` 自己实现了更强大的元注解查找。

### 3.5 类型注解（TYPE_USE）详解（JDK 8+）

`ElementType.TYPE_USE` 和 `TYPE_PARAMETER` 是 JDK 8 新增的，允许注解出现在任何使用类型的地方：

```java
// TYPE_PARAMETER: 标注泛型类型参数声明
class Box<@Validated T> {
    // TYPE_USE: 标注类型使用的任何位置
    private @NonNull T value;                          // 字段类型
    public @NonNull T getValue() { return value; }     // 返回类型
    public void setValue(@NonNull T value) { ... }     // 参数类型
    public List<@NonNull String> getNames() { ... }    // 泛型参数类型
}

// 更多 TYPE_USE 位置
@NonNull String text = "hello";                        // 局部变量类型
List<@NonNull String> names = new ArrayList<>();       // 泛型参数
void process(@NonNull String[] args) { ... }           // 数组元素类型
void cast(Object obj) {
    String s = (@NonNull String) obj;                  // 强制转换类型
}
```

**TYPE_PARAMETER vs TYPE_USE**：

| ElementType | 标注位置 | 示例 |
|-------------|---------|------|
| `TYPE_PARAMETER` | 泛型参数声明 | `class Box<@Valid T>` |
| `TYPE_USE` | 任何使用类型的地方 | `@NonNull String s` |

> ⚠ `TYPE_USE` 注解需要配合 **Checker Framework** 等工具才能在编译期实际检查。Java 编译器本身不检查 `@NonNull` 等语义。

### 3.6 反射读取注解

```java
// 核心 API
Class<?> clazz = UserService.class;

// 1. 类级注解
if (clazz.isAnnotationPresent(MyAnnotation.class)) {
    MyAnnotation ann = clazz.getAnnotation(MyAnnotation.class);
    System.out.println(ann.value());      // "用户服务"
    System.out.println(ann.priority());   // 1
}

// 2. 方法级注解
for (Method method : clazz.getDeclaredMethods()) {
    MethodInfo info = method.getAnnotation(MethodInfo.class);
    if (info != null) {
        System.out.println(method.getName() + " by " + info.author());
    }
}

// 3. 字段级注解
for (Field field : clazz.getDeclaredFields()) {
    if (field.isAnnotationPresent(Column.class)) {
        Column col = field.getAnnotation(Column.class);
        System.out.println(field.getName() + " → " + col.name());
    }
}

// 4. 获取所有注解（包括继承的）
Annotation[] all = clazz.getAnnotations();

// 5. 获取注解的注解（元注解解析）
Annotation[] metaAnnotations = MyAnnotation.class.getAnnotations();
```

**关键方法对比**：

| 方法 | 说明 |
|------|------|
| `isAnnotationPresent(Class)` | 判断是否有某注解 |
| `getAnnotation(Class)` | 获取指定注解（包括继承的） |
| `getAnnotations()` | 获取所有注解 |
| `getDeclaredAnnotation(Class)` | 获取直接声明的注解（不含继承） |
| `getAnnotationsByType(Class)` | 获取重复注解数组（JDK 8+） |

**反射读取 TYPE_USE 注解**：

```java
// 读取泛型参数上的注解
Field field = Box.class.getDeclaredField("value");
AnnotatedType annotatedType = field.getAnnotatedType();
Annotation[] typeAnnotations = annotatedType.getAnnotations();

// 读取方法返回类型上的注解
Method method = Box.class.getMethod("getValue");
AnnotatedType returnType = method.getAnnotatedReturnType();
Annotation[] returnAnnotations = returnType.getAnnotations();

// 读取泛型参数的注解（如 List<@NonNull String>）
ParameterizedType genericType = (ParameterizedType) method.getGenericReturnType();
AnnotatedParameterizedType annotatedGenericType =
    (AnnotatedParameterizedType) method.getAnnotatedReturnType();
AnnotatedType[] typeArgs = annotatedGenericType.getAnnotatedActualTypeArguments();
```

---

## 四、注解处理时机

### 4.1 编译期处理（Annotation Processor）

#### 基本原理

注解处理器（APT, Annotation Processing Tool，JSR 269）在编译期扫描注解并生成代码或校验。

```java
@SupportedAnnotationTypes("com.example.MyAnnotation")
@SupportedSourceVersion(SourceVersion.RELEASE_21)
public class MyProcessor extends AbstractProcessor {
    @Override
    public boolean process(Set<? extends TypeElement> annotations,
                           RoundEnvironment roundEnv) {
        // 编译期自动生成代码、校验注解使用
        return true;  // true = 已处理，不需要后续处理器处理
    }
}
```

#### 完整 APT 开发流程

**1. 项目结构**（APT 需要单独的 Maven 模块）：

```
my-annotation-processor/
├── pom.xml
└── src/main/
    ├── java/com/example/
    │   ├── annotation/
    │   │   └── Builder.java          // 自定义注解
    │   └── processor/
    │       └── BuilderProcessor.java  // 注解处理器
    └── resources/
        └── META-INF/services/
            └── javax.annotation.processing.Processor  // 注册处理器
```

**2. 定义注解**：

```java
@Retention(SOURCE)          // SOURCE 即可，编译期处理
@Target(ElementType.TYPE)
public @interface Builder {
    String builderMethodName() default "builder";
}
```

**3. 实现处理器**：

```java
@SupportedAnnotationTypes("com.example.annotation.Builder")
@SupportedSourceVersion(SourceVersion.RELEASE_21)
public class BuilderProcessor extends AbstractProcessing {

    private Filer filer;       // 用于生成源文件
    private Messager messager; // 用于报告编译消息
    private Elements elements; // 用于操作 Element
    private Types types;       // 用于类型操作

    @Override
    public synchronized void init(ProcessingEnvironment env) {
        super.init(env);
        filer = env.getFiler();
        messager = env.getMessager();
        elements = env.getElementUtils();
        types = env.getTypeUtils();
    }

    @Override
    public boolean process(Set<? extends TypeElement> annotations,
                           RoundEnvironment roundEnv) {
        // 遍历所有被 @Builder 标注的元素
        for (TypeElement annotation : annotations) {
            for (Element element : roundEnv.getElementsAnnotatedWith(annotation)) {
                if (element.getKind() != ElementKind.CLASS) {
                    messager.printMessage(Diagnostic.Kind.ERROR,
                        "@Builder 只能标注在类上", element);
                    continue;
                }
                generateBuilderClass((TypeElement) element);
            }
        }
        return true;
    }

    private void generateBuilderClass(TypeElement classElement) {
        String className = classElement.getSimpleName().toString();
        String packageName = elements.getPackageOf(classElement).toString();
        String builderClassName = className + "Builder";

        // 收集所有字段
        List<VariableElement> fields = classElement.getEnclosedElements().stream()
            .filter(e -> e.getKind() == ElementKind.FIELD)
            .map(e -> (VariableElement) e)
            .toList();

        // 生成 Builder 类源码
        StringBuilder sb = new StringBuilder();
        sb.append("package ").append(packageName).append(";\n\n");
        sb.append("public class ").append(builderClassName).append(" {\n");
        for (VariableElement field : fields) {
            sb.append("  private ").append(field.asType()).append(" ")
              .append(field.getSimpleName()).append(";\n");
        }
        for (VariableElement field : fields) {
            String name = field.getSimpleName().toString();
            String type = field.asType().toString();
            sb.append("  public ").append(builderClassName)
              .append(" ").append(name).append("(").append(type).append(" ").append(name).append(") {\n")
              .append("    this.").append(name).append(" = ").append(name).append(";\n")
              .append("    return this;\n  }\n");
        }
        sb.append("  public ").append(className).append(" build() {\n")
          .append("    return new ").append(className).append("(");
        sb.append(String.join(", ",
            fields.stream().map(f -> f.getSimpleName().toString()).toList()));
        sb.append(");\n  }\n}\n");

        // 写入文件
        try {
            JavaFileObject sourceFile = filer.createSourceFile(
                packageName + "." + builderClassName, classElement);
            try (Writer writer = sourceFile.openWriter()) {
                writer.write(sb.toString());
            }
        } catch (IOException e) {
            messager.printMessage(Diagnostic.Kind.ERROR,
                "生成 Builder 失败: " + e.getMessage(), classElement);
        }
    }
}
```

**4. 注册处理器**（`META-INF/services/javax.annotation.processing.Processor`）：

```
com.example.processor.BuilderProcessor
```

> ⭐ Maven 项目中推荐使用 `@AutoService(Processor.class)`（Google AutoService）自动生成注册文件。

**5. 处理轮次（Round）**：

```java
@Override
public boolean process(Set<? extends TypeElement> annotations,
                       RoundEnvironment roundEnv) {
    // roundEnv.processingOver() → 是否是最后一轮
    // roundEnv.getRootElements() → 本轮参与编译的所有元素

    if (roundEnv.processingOver()) {
        // 最后一轮，做收尾工作
        return true;
    }

    // 正常处理
    // ...
    return true;
}
```

> ⚠ APT 可能执行多轮。第一轮生成的代码可能包含新的注解，触发第二轮处理。

#### APT 核心 API 速查

| API | 作用 |
|-----|------|
| `Filer` | 创建新的源文件/类文件/资源文件 |
| `Messager` | 报告错误/警告/通知 |
| `Elements` | 操作程序元素（包、类、方法等） |
| `Types` | 类型系统操作（判断类型关系等） |
| `RoundEnvironment` | 当前处理轮次的信息 |

**Element 类型体系**：

| ElementKind | 对应 Java 结构 | 示例 |
|-------------|---------------|------|
| `PACKAGE` | 包 | `com.example` |
| `CLASS` | 类 | `class User` |
| `INTERFACE` | 接口 | `interface Runnable` |
| `ENUM` | 枚举 | `enum Color` |
| `METHOD` | 方法 | `void run()` |
| `FIELD` | 字段 | `int age` |
| `PARAMETER` | 参数 | `(String name)` |
| `CONSTRUCTOR` | 构造器 | `User()` |

#### 编译期处理的应用

| 框架 | 原理 | 生成物 |
|------|------|--------|
| **Lombok** | APT + 字节码修改 | getter/setter/equals/hashCode/构造器 |
| **MapStruct** | APT 生成 Java 代码 | 接口实现类（对象映射代码） |
| **Dagger** | APT 生成 Java 代码 | 依赖注入代码 |
| **AutoValue** | APT 生成 Java 代码 | 不可变值类 |
| **QueryDSL** | APT 生成 Java 代码 | Q 类型查询类 |
| **MyBatis-Plus** | APT 生成 Java 代码 | Mapper 实现类 |

### 4.2 Lombok 原理详解

Lombok 的实现比较特殊，它**不仅仅是 APT**，还使用了**字节码修改**：

```
源代码 (.java)
    │
    ├── 1. APT 阶段: Lombok 的 AnnotationProcessor 注册为处理器
    │         但它不生成新文件，而是修改 AST（抽象语法树）
    │
    ├── 2. 编译器解析 AST 时，Lombok 通过 hack 方式介入
    │         在 AST 中注入 getter/setter/构造器等方法节点
    │
    └── 3. 编译器根据修改后的 AST 生成 .class 字节码
              → .class 文件中包含了 Lombok 生成的方法
```

> ⚠ Lombok 使用了编译器内部 API（`com.sun.tools.javac.*`），不是标准 APT 用法。这也是 Lombok 有时与新版 JDK 不兼容的原因。

**Lombok 常用注解**：

| 注解 | 生成内容 |
|------|---------|
| `@Getter` / `@Setter` | getter / setter 方法 |
| `@ToString` | `toString()` 方法 |
| `@EqualsAndHashCode` | `equals()` + `hashCode()` |
| `@NoArgsConstructor` | 无参构造器 |
| `@AllArgsConstructor` | 全参构造器 |
| `@RequiredArgsConstructor` | final 字段构造器 |
| `@Data` | `@Getter + @Setter + @ToString + @EqualsAndHashCode + @RequiredArgsConstructor` |
| `@Builder` | Builder 模式 |
| `@Slf4j` | `private static final Logger log = LoggerFactory.getLogger(X.class)` |
| `@Value` | 不可变类（`@Data` + final 字段） |

### 4.3 运行期处理（反射）

```java
// 运行期读取注解并执行逻辑
// Spring、MyBatis、JUnit 都用这个机制
public class AnnotationProcessor {
    public static void process(Object obj) {
        Class<?> clazz = obj.getClass();

        // 扫描字段，注入依赖
        for (Field field : clazz.getDeclaredFields()) {
            if (field.isAnnotationPresent(Autowired.class)) {
                field.setAccessible(true);
                Object dependency = createDependency(field.getType());
                field.set(obj, dependency);
            }
        }
    }
}
```

**运行期处理的应用**：
- **Spring**：IoC 容器启动时扫描注解，注册 Bean，注入依赖
- **MyBatis**：`@Select`, `@Insert` 等映射 SQL
- **JUnit 5**：`@Test`, `@BeforeEach` 驱动测试执行
- **Hibernate/JPA**：`@Entity`, `@Column` 映射 ORM

### 4.4 编译期 vs 运行期处理对比

| 对比项 | 编译期（APT） | 运行期（反射） |
|--------|-------------|-------------|
| 时机 | 编译时 | 程序运行时 |
| 性能 | 无运行时开销 | 反射有性能开销 |
| 安全 | 编译期发现错误 | 运行时才报错 |
| 能力 | 生成代码、校验 | 读取元数据、动态处理 |
| 调试 | 生成的代码可查看 | 运行时行为难追踪 |
| 代表 | Lombok、MapStruct | Spring、MyBatis |

---

## 五、Spring 注解体系详解 ⭐⭐⭐⭐⭐

### 5.1 Spring 注解的工作原理

```
你的代码 + Spring 注解
         │
         ▼
  Spring IoC 容器启动
         │
         ├── @ComponentScan ──▶ 扫描指定包下所有类
         │                           │
         │                           ▼
         │                    找出带 @Component 的类
         │                    （含 @Service/@Repository/@Controller）
         │                           │
         │                           ▼
         │                    实例化为 Bean，存入容器
         │                           │
         ├── @Autowired ──────▶ 扫描每个 Bean 的字段/构造器
         │                           │
         │                           ▼
         │                    从容器中找对应类型的 Bean 注入
         │                           │
         ├── @Configuration ──▶ 处理 @Bean 方法
         │                    注册方法返回值为 Bean
         │                           │
         └── 其他注解 ────────▶ @Transactional / @Cacheable / @Async 等
                              由各自的 BeanPostProcessor 处理
```

**核心公式：Spring = 自定义注解 + 反射 + IoC 容器 + AOP 代理**

### 5.2 IoC 容器注解

#### @Component 家族 —— Bean 注册

| 注解 | 语义 | 典型使用位置 |
|------|------|-------------|
| `@Component` | 通用组件 | 任何 Spring 管理的类 |
| `@Service` | 业务服务层 | Service 类 |
| `@Repository` | 数据访问层 | DAO/Mapper 类 |
| `@Controller` | Web 控制器 | Spring MVC Controller |
| `@RestController` | REST 控制器 | `@Controller` + `@ResponseBody` |

```java
// 这四个注解本质上都是 @Component 的"派生注解"
// Spring 对它们一视同仁，只是语义上区分层次

@Service                          // 等同于 @Component("userService")
public class UserService { ... }

@Repository("userDao")            // 指定 Bean 名称
public class UserDao { ... }

@RestController                   // @Controller + @ResponseBody
@RequestMapping("/api/users")     // 类级 URL 前缀
public class UserController { ... }
```

**派生注解的原理**：
```java
// @Service 的源码 —— 注意 @Component 元注解
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Component                        // ← 关键！告诉 Spring 这是组件
public @interface Service {
    @AliasFor(annotation = Component.class)
    String value() default "";    // Bean 名称
}
```

> **注意**：Java 标准反射的 `@Inherited` 只对类继承生效，不会让注解"传递"到注解上。
> Spring 自己实现了元注解解析（`AnnotationUtils.findAnnotation()`），所以能识别 `@Service` 上的 `@Component`。

#### @Autowired —— 依赖注入

```java
@Service
public class OrderService {

    // 方式1: 字段注入（简单但不推荐）
    @Autowired
    private UserService userService;

    // 方式2: 构造器注入（推荐！）
    private final PaymentService paymentService;

    @Autowired                          // 如果只有一个构造器，可省略
    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    // 方式3: Setter 注入
    private NotificationService notifyService;

    @Autowired(required = false)        // 非必需依赖
    public void setNotifyService(NotificationService notifyService) {
        this.notifyService = notifyService;
    }
}
```

**注入方式对比**：

| 方式 | 优点 | 缺点 | 推荐度 |
|------|------|------|--------|
| 构造器注入 | 不可变、必需依赖明确、易测试 | 参数多时冗长 | ⭐⭐⭐⭐⭐ |
| 字段注入 | 代码简洁 | 不可测、隐藏依赖 | ⭐⭐ |
| Setter 注入 | 可选依赖灵活 | 对象状态不完整 | ⭐⭐⭐ |

#### @Qualifier —— 按名称选择 Bean

```java
// 当同一接口有多个实现时
@Service
public class UserService {

    @Autowired
    @Qualifier("mysqlUserDao")     // 指定 Bean 名称
    private UserDao userDao;
}

@Repository("mysqlUserDao")
public class MysqlUserDao implements UserDao { ... }

@Repository("postgresUserDao")
public class PostgresUserDao implements UserDao { ... }
```

#### @Value —— 注入配置值

```java
@Service
public class AppService {

    @Value("${app.name}")                          // 从配置文件读取
    private String appName;

    @Value("${app.maxRetry:3}")                    // 带默认值
    private int maxRetry;

    @Value("#{systemProperties['user.name']}")     // SpEL 表达式
    private String userName;

    @Value("classpath:config.properties")          // 注入资源
    private Resource configResource;
}
```

#### @Configuration + @Bean —— Java 配置类

```java
@Configuration                                     // 标记为配置类
@PropertySource("classpath:application.properties")
public class AppConfig {

    @Bean                                          // 方法返回值注册为 Bean
    public DataSource dataSource() {
        HikariDataSource ds = new HikariDataSource();
        ds.setJdbcUrl(env.getProperty("db.url"));
        return ds;
    }

    @Bean
    @Scope("prototype")                            // 每次请求创建新实例
    public UserDTO userDTO() {
        return new UserDTO();
    }
}
```

### 5.3 Web MVC 注解

#### 请求映射

```java
@RestController
@RequestMapping("/api/users")          // 类级：所有方法的 URL 前缀
public class UserController {

    @GetMapping                         // GET /api/users
    public List<User> list() { ... }

    @PostMapping                        // POST /api/users
    public User create(@RequestBody User user) { ... }

    @GetMapping("/{id}")                // GET /api/users/123
    public User getById(@PathVariable Long id) { ... }

    @PutMapping("/{id}")                // PUT /api/users/123
    public User update(@PathVariable Long id,
                       @RequestBody User user) { ... }

    @DeleteMapping("/{id}")             // DELETE /api/users/123
    public void delete(@PathVariable Long id) { ... }
}
```

#### 参数绑定

```java
@GetMapping("/search")
public Page<User> search(
    @RequestParam String keyword,              // 查询参数 ?keyword=xxx
    @RequestParam(defaultValue = "0") int page, // 带默认值
    @RequestParam(required = false) String sort, // 可选参数
    @RequestHeader("Authorization") String token, // 请求头
    @CookieValue("JSESSIONID") String sessionId   // Cookie
) { ... }

@PostMapping("/upload")
public String upload(
    @RequestParam("file") MultipartFile file    // 文件上传
) { ... }
```

#### 响应处理

```java
@RestController    // 等同于 @Controller + @ResponseBody
public class ApiController {

    @ResponseBody                      // 返回值直接写入 HTTP 响应体
    @GetMapping("/data")
    public Map<String, Object> getData() {
        return Map.of("status", "ok", "data", List.of(1, 2, 3));
    }
    // JSON 输出: {"status":"ok","data":[1,2,3]}
}
```

#### 请求体验证

```java
@PostMapping
public User create(@Valid @RequestBody UserCreateDTO dto) {
    // @Valid 触发 Bean Validation
    // 验证失败会抛出 MethodArgumentNotValidException
    return userService.create(dto);
}

// DTO 中的验证注解
public class UserCreateDTO {
    @NotBlank(message = "用户名不能为空")
    @Size(min = 2, max = 20)
    private String username;

    @Email(message = "邮箱格式不正确")
    private String email;

    @Min(value = 18, message = "年龄必须 ≥ 18")
    private int age;
}
```

### 5.4 AOP 与事务注解

#### @Transactional —— 声明式事务

```java
@Service
public class OrderService {

    @Transactional                                  // 默认：REQUIRED 传播级别
    public void createOrder(Order order) {
        orderDao.insert(order);                     // 操作1
        inventoryService.deduct(order.getItems());  // 操作2
        paymentService.charge(order.getTotal());    // 操作3
        // 任何一个操作失败 → 全部回滚
    }

    @Transactional(
        propagation = Propagation.REQUIRES_NEW,     // 新事务
        isolation = Isolation.READ_COMMITTED,       // 隔离级别
        rollbackFor = Exception.class,              // 所有异常都回滚
        timeout = 30                                // 超时30秒
    )
    public void batchProcess() { ... }

    @Transactional(readOnly = true)                 // 只读事务（优化查询性能）
    public List<Order> getOrders() { ... }
}
```

#### AOP 注解（面向切面编程）

```java
@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* com.example.service.*.*(..))")
    public void before(JoinPoint joinPoint) {
        System.out.println("方法开始: " + joinPoint.getSignature());
    }

    @AfterReturning(pointcut = "@annotation(Log)", returning = "result")
    public void afterReturn(Object result) {
        System.out.println("返回值: " + result);
    }

    @Around("@annotation(Timed)")
    public Object around(ProceedingJoinPoint pjp) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = pjp.proceed();              // 执行原方法
        long elapsed = System.currentTimeMillis() - start;
        System.out.println("耗时: " + elapsed + "ms");
        return result;
    }
}
```

### 5.5 Spring Boot 特有注解

#### 启动与自动配置

```java
@SpringBootApplication               // 一个顶三个：
// = @Configuration                  ← 配置类
// + @EnableAutoConfiguration        ← 启用自动配置（根据 classpath 推断）
// + @ComponentScan                  ← 扫描当前包及子包

public class MyApplication {
    public static void main(String[] args) {
        SpringApplication.run(MyApplication.class, args);
    }
}
```

#### 条件注解 —— 按需加载

```java
@Bean
@ConditionalOnClass(DataSource.class)          // classpath 有 DataSource 才生效
@ConditionalOnProperty(name = "db.enabled", havingValue = "true")  // 配置项为 true 才生效
@ConditionalOnMissingBean                      // 容器中没有该 Bean 才创建
public DataSource dataSource() { ... }
```

| 条件注解 | 何时生效 |
|---------|---------|
| `@ConditionalOnClass` | classpath 存在指定类 |
| `@ConditionalOnMissingClass` | classpath 不存在指定类 |
| `@ConditionalOnBean` | 容器中存在指定 Bean |
| `@ConditionalOnMissingBean` | 容器中不存在指定 Bean |
| `@ConditionalOnProperty` | 配置属性满足条件 |
| `@ConditionalOnWebApplication` | 是 Web 应用时 |

> **这就是 Spring Boot "约定优于配置" 的秘密** —— 自动配置类用条件注解决定是否生效。

#### 常用配置注解

```java
@ConfigurationProperties(prefix = "app")  // 批量绑定配置
public class AppProperties {
    private String name;
    private int maxRetry;
    private Duration timeout;
}

@EnableScheduling              // 启用定时任务
@EnableAsync                   // 启用异步执行
@EnableCaching                 // 启用缓存
```

---

## 六、注解的进阶概念

### 6.1 @Repeatable 可重复注解（JDK 8+）

```java
// 定义可重复注解
@Repeatable(Roles.class)              // 指定容器注解
@Retention(RUNTIME)
@Target(ElementType.TYPE)
@interface Role {
    String value();
}

@Retention(RUNTIME)
@Target(ElementType.TYPE)
@interface Roles {
    Role[] value();                   // 容器注解必须是数组
}

// 使用
@Role("admin")
@Role("editor")                       // 可以重复使用
public class User { ... }

// 读取
Role[] roles = User.class.getAnnotationsByType(Role.class);
```

### 6.2 组合注解（Composition）

这是 **Spring 的核心设计模式**：

```java
// 组合注解 = 将多个注解的能力组合到一个注解中

// @RestController 的源码
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Controller                          // 能力1: 注册为 Spring MVC 控制器
@ResponseBody                        // 能力2: 返回值写入响应体
public @interface RestController {
    String value() default "";
}

// @SpringBootApplication 的源码
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Configuration                       // 能力1: 配置类
@EnableAutoConfiguration             // 能力2: 自动配置
@ComponentScan(...)                  // 能力3: 组件扫描
public @interface SpringBootApplication { ... }

// @GetMapping 的源码
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@RequestMapping(method = RequestMethod.GET)  // 预设 HTTP 方法
public @interface GetMapping {
    String value() default "";
}
```

**组合注解的好处**：
- 减少重复（不用每次写 `@Controller + @ResponseBody`）
- 语义清晰（`@RestController` 比两个注解更直观）
- 统一修改（改一处，所有使用处都生效）

### 6.3 Spring 元注解解析原理

Java 标准反射**无法**识别组合注解中的元注解，Spring 自己实现了：

```java
// Java 标准反射 —— 找不到 @Component
@RestController
public class MyController {}
MyController.class.getAnnotation(Component.class);  // → null ❌

// Spring AnnotationUtils —— 能找到
AnnotationUtils.findAnnotation(MyController.class, Component.class);  // → ✅

// Spring AnnotatedElementUtils —— 更强大，支持 @AliasFor
AnnotatedElementUtils.findMergedAnnotation(MyController.class, Component.class);
```

**Spring 元注解解析流程**：

```
@RestController
    ├── @Controller
    │       └── @Component     ← Spring 递归查找，找到这个
    └── @ResponseBody

Spring 发现 @RestController → 递归查找元注解 → 找到 @Component → 注册为 Bean
```

### 6.4 @AliasFor 注解别名

Spring 特有注解，允许注解元素之间建立别名关系：

```java
// 自定义组合注解
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Service
public @interface MyService {
    @AliasFor(annotation = Service.class, attribute = "value")
    String name() default "";       // name ↔ Service.value 互为别名
}

// 使用时 name 等同于 Service 的 value
@MyService(name = "userService")
public class UserService { ... }
// 等同于 @Service("userService")
```

### 6.5 注解 vs 其他机制对比

| 机制 | 时机 | 能力 | 典型用途 |
|------|------|------|---------|
| **注解 + 反射** | 运行时 | 读取元数据，动态处理 | Spring、JPA、JUnit |
| **注解处理器** | 编译时 | 生成代码、校验 | Lombok、MapStruct |
| **接口** | 运行时 | 定义行为契约 | Comparable、Serializable |
| **继承** | 编译时 | 代码复用、多态 | 父类→子类 |
| **配置文件** | 启动时 | 外部化配置 | application.yml |

### 6.6 从 Java 注解到 Spring 的思维桥梁

```
Java 层面（你在本课学到的）         Spring 层面（后续要学的）
─────────────────────────          ─────────────────────────
@interface 定义注解        ──▶     Spring 定义 @Component、@Service 等
@Retention(RUNTIME)        ──▶     Spring 运行时扫描所有注解
反射读取注解               ──▶     Spring BeanPostProcessor 读取注解
Class.isAnnotationPresent  ──▶     Spring AnnotationUtils 工具类
new + 手动注入             ──▶     IoC 容器 + @Autowired 自动注入
无 AOP                     ──▶     @Transactional 等通过 AOP 代理实现
```

**学 Spring 前你需要确认理解的**：
1. ✅ 如何定义自定义注解（`@interface`）
2. ✅ 元注解的作用（`@Retention`, `@Target`）
3. ✅ 反射读取注解（`isAnnotationPresent`, `getAnnotation`）
4. ✅ 注解不产生逻辑，需要处理器解释它
5. ✅ `RUNTIME` 级别的注解才能被框架在运行时使用

理解了这 5 点，Spring 的注解驱动开发对你来说就是 **"在更大的框架里重复这些模式"**。

---

## 七、Bean Validation 注解体系

### 7.1 概述

Bean Validation（JSR 380，即 Hibernate Validator 的标准接口）通过注解声明数据校验规则。

**Maven 依赖**（Spring Boot Starter Web 已包含）：
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-validation</artifactId>
</dependency>
```

### 7.2 常用验证注解

#### 空值检查

| 注解 | 适用类型 | 说明 |
|------|---------|------|
| `@Null` | 所有 | 必须为 null |
| `@NotNull` | 所有 | 不能为 null |
| `@NotBlank` | String | 不能为 null 且 trim 后长度 > 0 |
| `@NotEmpty` | String/Collection/Map/Array | 不能为 null 且长度/大小 > 0 |

```java
// ⚠ @NotNull vs @NotBlank vs @NotEmpty 的区别
@NotNull   private String a;  // null ❌, "" ✅, " " ✅, "abc" ✅
@NotBlank  private String b;  // null ❌, "" ❌, " " ❌, "abc" ✅
@NotEmpty  private String c;  // null ❌, "" ❌, " " ✅, "abc" ✅
```

> ⭐ **字符串字段推荐用 `@NotBlank`**，它是最严格的非空检查。

#### 数值检查

| 注解 | 适用类型 | 说明 |
|------|---------|------|
| `@Min(value)` | 数字 | ≥ value |
| `@Max(value)` | 数字 | ≤ value |
| `@Positive` | 数字 | > 0 |
| `@PositiveOrZero` | 数字 | ≥ 0 |
| `@Negative` | 数字 | < 0 |
| `@NegativeOrZero` | 数字 | ≤ 0 |
| `@DecimalMin(value)` | 数字/BigDecimal | ≥ value（可指定 inclusive） |
| `@DecimalMax(value)` | 数字/BigDecimal | ≤ value |

#### 长度与大小

| 注解 | 适用类型 | 说明 |
|------|---------|------|
| `@Size(min, max)` | String/Collection/Map/Array | 长度/大小范围 |
| `@Length(min, max)` | String | 字符串长度（Hibernate 扩展） |

#### 日期检查

| 注解 | 适用类型 | 说明 |
|------|---------|------|
| `@Past` | Date/LocalDate | 必须是过去的时间 |
| `@PastOrPresent` | Date/LocalDate | 过去或现在 |
| `@Future` | Date/LocalDate | 必须是未来的时间 |
| `@FutureOrPresent` | Date/LocalDate | 未来或现在 |

#### 格式检查

| 注解 | 适用类型 | 说明 |
|------|---------|------|
| `@Email` | String | 邮箱格式 |
| `@Pattern(regexp)` | String | 正则匹配 |
| `@CreditCardNumber` | String | 信用卡号（Luhn 算法） |

#### 布尔检查

| 注解 | 适用类型 | 说明 |
|------|---------|------|
| `@AssertTrue` | boolean | 必须为 true |
| `@AssertFalse` | boolean | 必须为 false |

### 7.3 完整 DTO 示例

```java
public class UserCreateDTO {

    @NotBlank(message = "用户名不能为空")
    @Size(min = 2, max = 20, message = "用户名长度 2-20 个字符")
    @Pattern(regexp = "^[a-zA-Z0-9_]+$", message = "用户名只能包含字母、数字和下划线")
    private String username;

    @NotBlank(message = "密码不能为空")
    @Size(min = 8, max = 32, message = "密码长度 8-32 个字符")
    private String password;

    @NotBlank(message = "邮箱不能为空")
    @Email(message = "邮箱格式不正确")
    private String email;

    @NotNull(message = "年龄不能为空")
    @Min(value = 18, message = "年龄必须 ≥ 18")
    @Max(value = 120, message = "年龄必须 ≤ 120")
    private Integer age;

    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    private String phone;

    @Past(message = "生日必须是过去的日期")
    private LocalDate birthday;

    @NotEmpty(message = "角色列表不能为空")
    private List<@NotBlank String> roles;
}
```

### 7.4 级联验证（@Valid）

```java
public class OrderDTO {
    @NotNull
    @Valid                              // 级联验证：验证 address 对象内部的注解
    private AddressDTO address;

    @NotEmpty
    @Valid                              // 级联验证：验证列表中每个元素
    private List<@Valid OrderItemDTO> items;
}

public class AddressDTO {
    @NotBlank
    private String province;

    @NotBlank
    private String city;

    @NotBlank
    @Size(max = 6)
    private String zipCode;
}
```

### 7.5 自定义验证注解

```java
// 1. 定义注解
@Target({FIELD, PARAMETER})
@Retention(RUNTIME)
@Constraint(validatedBy = PhoneValidator.class)  // 指定验证器
@Documented
public @interface Phone {
    String message() default "手机号格式不正确";   // 必须有 message
    Class<?>[] groups() default {};               // 必须有 groups
    Class<? extends Payload>[] payload() default {}; // 必须有 payload
}

// 2. 实现验证器
public class PhoneValidator implements ConstraintValidator<Phone, String> {

    private static final Pattern PATTERN =
        Pattern.compile("^1[3-9]\\d{9}$");

    @Override
    public void initialize(Phone annotation) {
        // 可读取注解属性进行初始化
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) return true;  // null 交给 @NotBlank 处理
        return PATTERN.matcher(value).matches();
    }
}

// 3. 使用
public class UserDTO {
    @Phone
    private String phone;
}
```

> ⭐ 自定义验证注解必须包含 `message`、`groups`、`payload` 三个属性，这是 Bean Validation 规范要求。

### 7.6 分组验证

```java
// 定义验证分组
public interface Create {}
public interface Update {}

public class UserDTO {
    @Null(groups = Create.class)        // 创建时 id 必须为空
    @NotNull(groups = Update.class)     // 更新时 id 不能为空
    private Long id;

    @NotBlank(groups = {Create.class, Update.class})  // 两种场景都验证
    private String username;
}

// Controller 中使用
@PostMapping
public User create(@Validated(Create.class) @RequestBody UserDTO dto) { ... }

@PutMapping
public User update(@Validated(Update.class) @RequestBody UserDTO dto) { ... }
```

---

## 八、MyBatis / JPA 中的注解（补充）

### MyBatis 注解

```java
@Mapper
public interface UserMapper {
    @Select("SELECT * FROM users WHERE id = #{id}")
    User findById(@Param("id") Long id);

    @Insert("INSERT INTO users(name, email) VALUES(#{name}, #{email})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);

    @Update("UPDATE users SET name=#{name}, email=#{email} WHERE id=#{id}")
    int update(User user);

    @Delete("DELETE FROM users WHERE id = #{id}")
    int delete(@Param("id") Long id);

    @Select("SELECT * FROM users WHERE name LIKE CONCAT('%', #{keyword}, '%')")
    List<User> search(@Param("keyword") String keyword);

    // 一对多关联
    @Select("SELECT * FROM users WHERE id = #{id}")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "name", column = "name"),
        @Result(property = "orders", column = "id",
                many = @Many(select = "com.example.OrderMapper.findByUserId"))
    })
    User findWithOrders(@Param("id") Long id);
}
```

### JPA 注解

```java
@Entity
@Table(name = "users", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"email"})
})
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_name", nullable = false, length = 50)
    private String userName;

    @Column(unique = true, length = 100)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private UserStatus status;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Order> orders;

    @ManyToMany
    @JoinTable(name = "user_role",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "role_id"))
    private Set<Role> roles;

    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;
}
```

> 这些和 Spring 一样，都是 **`@Retention(RUNTIME)` + 反射读取** 的模式。

---

## 九、注解设计最佳实践

### 9.1 注解设计原则

| 原则 | 说明 | 示例 |
|------|------|------|
| 单一职责 | 一个注解只做一件事 | ✅ `@NotNull` ❌ `@NotNullAndNotEmpty` |
| 语义清晰 | 名字即文档 | ✅ `@Transactional` ❌ `@Tx` |
| 合理默认值 | 减少使用者的配置 | `@RequestMapping` 默认所有 HTTP 方法 |
| 最小 `@Target` | 限制可标注位置，防止误用 | `@Override` 只能标 METHOD |
| 最短 `@Retention` | 能用 SOURCE 就不用 RUNTIME | `@Override` 用 SOURCE |

### 9.2 自定义注解实战：简易 ORM 映射

```java
// 1. 定义注解
@Retention(RUNTIME)
@Target(ElementType.TYPE)
public @interface Table {
    String name() default "";
}

@Retention(RUNTIME)
@Target(ElementType.FIELD)
public @interface Column {
    String name() default "";
    String type() default "VARCHAR(255)";
    boolean nullable() default true;
}

@Retention(RUNTIME)
@Target(ElementType.FIELD)
public @interface Id {
    boolean autoIncrement() default true;
}

// 2. 使用注解
@Table(name = "t_user")
public class User {
    @Id
    @Column(name = "id", type = "BIGINT")
    private Long id;

    @Column(name = "user_name", type = "VARCHAR(50)", nullable = false)
    private String userName;

    @Column(name = "age", type = "INT")
    private int age;
}

// 3. 注解处理器 —— 生成 DDL
public class OrmDdlGenerator {
    public static String generateCreateTable(Class<?> clazz) {
        Table table = clazz.getAnnotation(Table.class);
        String tableName = table != null && !table.name().isEmpty()
            ? table.name() : clazz.getSimpleName().toLowerCase();

        StringBuilder sql = new StringBuilder();
        sql.append("CREATE TABLE ").append(tableName).append(" (\n");

        List<String> columns = new ArrayList<>();
        for (Field field : clazz.getDeclaredFields()) {
            Column col = field.getAnnotation(Column.class);
            Id id = field.getAnnotation(Id.class);

            String colName = col != null && !col.name().isEmpty()
                ? col.name() : field.getName();
            String colType = col != null ? col.type() : "VARCHAR(255)";
            boolean nullable = col == null || col.nullable();

            StringBuilder colDef = new StringBuilder("  ");
            colDef.append(colName).append(" ").append(colType);
            if (id != null) colDef.append(" PRIMARY KEY");
            if (id != null && id.autoIncrement()) colDef.append(" AUTO_INCREMENT");
            if (!nullable) colDef.append(" NOT NULL");
            columns.add(colDef.toString());
        }

        sql.append(String.join(",\n", columns));
        sql.append("\n);");
        return sql.toString();
    }
}

// 输出:
// CREATE TABLE t_user (
//   id BIGINT PRIMARY KEY AUTO_INCREMENT,
//   user_name VARCHAR(50) NOT NULL,
//   age INT
// );
```

### 9.3 注解与反射的性能问题

反射读取注解有一定性能开销，以下是优化建议：

```java
// ❌ 每次请求都反射读取
public void process(Object obj) {
    for (Field field : obj.getClass().getDeclaredFields()) {
        if (field.isAnnotationPresent(MyAnnotation.class)) { ... }
    }
}

// ✅ 缓存注解信息（启动时扫描一次，运行时直接查缓存）
private static final Map<Class<?>, List<FieldInfo>> CACHE = new ConcurrentHashMap<>();

public void process(Object obj) {
    List<FieldInfo> fields = CACHE.computeIfAbsent(
        obj.getClass(),
        clazz -> Arrays.stream(clazz.getDeclaredFields())
            .filter(f -> f.isAnnotationPresent(MyAnnotation.class))
            .map(f -> new FieldInfo(f, f.getAnnotation(MyAnnotation.class)))
            .toList()
    );
    // 使用缓存的 fields 信息
}
```

> ⭐ Spring 的 `AnnotationUtils` 内部也使用了缓存机制，避免重复解析注解。

---

## 示例代码

| 文件 | 说明 |
|------|------|
| [SectionTwenty01.java](./SectionTwenty01.java) | 综合演示：脚本引擎、动态编译、自定义注解 + 反射读取 |

**运行命令**：
```bash
javac -encoding UTF-8 -d out src/My_Java_Lessons.Section20/SectionTwenty01.java
java -cp out My_Java_Lessons.Section20.SectionTwenty01
```

---

## 实用建议

- **注解是 Spring / MyBatis / JUnit 等框架的核心机制**，务必理解原理
- 学完本节后，重点理解 "注解本身不做事，框架负责解释和执行"
- `@Retention(RUNTIME)` 是框架注解的标配 —— 因为需要反射读取
- 组合注解（元注解）是 Spring 的设计精髓，后续会反复见到
- 学 Spring 时，遇到不认识的注解，先想 "它标注在哪？什么生命周期？框架怎么读取它？"
- 自定义注解时，`@Target` 尽量精确，`@Retention` 尽量最短
- Bean Validation 注解是后端参数校验的标准方案，比手写 if-else 更优雅
- APT 是高级话题，日常开发不需要自己写，但理解原理有助于排查 Lombok/MapStruct 问题
