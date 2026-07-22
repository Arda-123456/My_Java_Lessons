# My_Java_Lessons.Section21 模块系统 - 知识总结

## 📖 章节概述

模块系统（JPMS）是 Java 9 引入的重大架构变化，是 Java 平台自泛型以来最重要的语言特性。它通过显式声明依赖和包可见性，解决了 JAR 地狱、缺乏封装和 JRE 臃肿三大问题。

---

## 核心知识

### 1. 模块的动机

| 问题 | 说明 |
|------|------|
| JAR 地狱 | classpath 扁平，同类只能加载一个版本 |
| 缺乏封装 | public 类对所有人可见 |
| JRE 臃肿 | 即使只用 List，也需完整 JRE |
| 安全性差 | `sun.misc.Unsafe` 等内部 API 被随意使用 |

### 2. module-info.java 语法

```java
module com.example.myapp {
    requires java.base;                        // 隐式依赖
    requires java.sql;                         // 显式依赖
    requires transitive javafx.controls;       // 传递依赖
    exports com.example.api;                   // 导出包
    opens com.example.model to com.google.gson; // 开放反射
    provides SPI with Impl;                    // 提供服务
    uses SPI;                                  // 使用服务
}
```

### 3. 关键概念

| 概念 | 说明 |
|------|------|
| `requires` | 声明模块依赖 |
| `exports` | 控制包的可见性 |
| `opens` | 允许反射访问（框架需要） |
| `transitive` | 传递依赖 |
| `provides/uses` | 服务声明（增强 ServiceLoader） |

### 4. 模块类型

| 类型 | 说明 |
|------|------|
| 命名模块 | 有 module-info.java 的模块 |
| 自动模块 | 普通 JAR 放 --module-path，自动成为模块 |
| 未命名模块 | classpath 上的代码，可读所有命名模块 |

### 5. jlink —— 创建精简 JRE

```bash
jlink --module-path $JAVA_HOME/jmods;mods \
      --add-modules java.base,java.sql,myapp \
      --output custom-jre \
      --strip-debug --compress 2 --no-header-files
```

---

## 示例代码

| 文件 | 说明 |
|------|------|
| [SectionTwentyOne01.java](./SectionTwentyOne01.java) | 综合演示：Module API 检查模块信息、ModuleLayer、ModuleDescriptor |

**运行命令**：
```bash
javac -encoding UTF-8 -d out src/My_Java_Lessons.Section21/SectionTwentyOne01.java
java -cp out My_Java_Lessons.Section21.SectionTwentyOne01
```

---

## 实用建议

- 新项目建议使用模块系统（尤其是库项目）
- 旧项目可以先用自动模块逐步迁移
- Spring Boot 3+ 已全面支持模块系统
- `jlink` 可以大幅减小部署体积
