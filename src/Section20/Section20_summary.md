# Section20 脚本、编译器与注解 - 知识总结

## 📖 章节概述

本章涵盖三部分内容：JSR 223 脚本引擎、JavaCompiler 动态编译 API、以及 Java 注解（Annotation）机制。其中注解是 Spring 等现代框架的核心，务必重点掌握。

---

## 核心知识

### 1. 脚本机制（JSR 223）

> **JDK 15+ 已移除 Nashorn JavaScript 引擎**，JDK 26 无内置脚本引擎。

```java
ScriptEngineManager manager = new ScriptEngineManager();
ScriptEngine engine = manager.getEngineByName("javascript");
// JDK 26: engine 为 null（需引入 GraalJS 等外部引擎）

// 如需 JavaScript 支持，添加 Maven 依赖:
// <dependency>
//     <groupId>org.graalvm.js</groupId>
//     <artifactId>js-scriptengine</artifactId>
// </dependency>
```

### 2. JavaCompiler API

在 Java 程序中动态编译 Java 源代码，需要完整 JDK（不能仅用 JRE）。

```java
JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
// 编译 → 加载 → 反射调用
// 典型应用：在线判题系统（OJ）、动态代码生成
```

### 3. 注解（Annotation）⭐ 重点

**注解 = 附加在代码上的元数据，不影响程序逻辑。**

#### 自定义注解
```java
@Retention(RetentionPolicy.RUNTIME)  // 运行时可通过反射读取
@Target(ElementType.METHOD)          // 只能标注在方法上
@interface MyAnnotation {
    String value() default "默认值";
    int priority() default 0;
}
```

#### 通过反射读取注解
```java
Method method = clazz.getMethod("myMethod");
if (method.isAnnotationPresent(MyAnnotation.class)) {
    MyAnnotation ann = method.getAnnotation(MyAnnotation.class);
    System.out.println(ann.value());
}
```

#### RetentionPolicy 对比

| 策略 | 生命周期 | 典型用途 |
|------|----------|----------|
| `SOURCE` | 仅源码，编译后丢弃 | `@Override` |
| `CLASS` | .class 文件，运行时不可见 | 默认值 |
| `RUNTIME` | 运行时可反射读取 | 框架注解 |

#### 元注解一览

| 元注解 | 作用 |
|--------|------|
| `@Retention` | 注解生命周期 |
| `@Target` | 可标注的位置（TYPE/METHOD/FIELD 等） |
| `@Documented` | 出现在 Javadoc 中 |
| `@Inherited` | 子类继承父类注解 |
| `@Repeatable` | 允许重复使用（JDK 8+） |

---

## 示例代码

| 文件 | 说明 |
|------|------|
| [SectionTwenty01.java](./SectionTwenty01.java) | 综合演示：脚本引擎检查、动态编译、自定义注解+反射 |

**运行命令**：
```bash
javac -encoding UTF-8 -d out src/Section20/SectionTwenty01.java
java -cp out Section20.SectionTwenty01
```

---

## 实用建议

- **注解是 Spring 等框架的核心机制**，务必理解
- 自定义注解 + 反射可以实现简单的 ORM 映射
- JavaCompiler 在 OJ 系统和动态代码生成中常用
- 脚本引擎在日常 Java 开发中很少使用
