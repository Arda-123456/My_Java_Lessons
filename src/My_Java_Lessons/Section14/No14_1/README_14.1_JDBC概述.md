# Section 14.1 知识点总结 - JDBC 概述

## 📚 目录结构

```
No14_1/
└── SectionFourteen01.java     # JDBC 概述（六步法讲解）
```

---

## 一、JDBC 的概念

**教材原话**：
> JDBC 全称 Java Database Connectivity（Java 数据库连接），是 Java 语言中用于连接数据库并执行 SQL 语句的标准 API。通过 JDBC，可以使用相同的 API 访问不同的关系型数据库（MySQL、Oracle、SQL Server 等），无需为每种数据库编写不同的代码。

### 1.1 JDBC 的作用

| 作用 | 说明 |
|------|------|
| 统一 API | 用相同的 Java 代码访问不同数据库（MySQL、Oracle、PG） |
| 驱动隔离 | 数据库差异由厂商驱动处理，应用代码不感知 |
| SQL 执行 | 在 Java 程序中执行 SQL 语句并获取结果 |

### 1.2 JDBC 的架构

```
Java 应用程序
    ↓ 调用 JDBC API（java.sql.* 接口）
JDBC DriverManager
    ↓ 加载对应数据库驱动
数据库厂商驱动（JAR 包，需手动下载）
    ↓ 转换为数据库原生协议
数据库服务器（MySQL / PostgreSQL / Oracle ...）
```

> ⚠️ **关键理解**：JDK 只提供 JDBC **API**（接口定义），**不包含**任何数据库驱动实现。必须手动下载驱动 JAR 并添加到 classpath。

---

## 二、JDBC 操作数据库六步法

### 2.1 标准流程

| 步骤 | 操作 | 代码示例 |
|------|------|----------|
| 第 1 步 | 加载驱动 | `Class.forName("com.mysql.cj.jdbc.Driver")` |
| 第 2 步 | 创建连接 | `DriverManager.getConnection(url, user, pass)` |
| 第 3 步 | 创建 Statement | `conn.prepareStatement(sql)` |
| 第 4 步 | 执行 SQL | `pstmt.executeQuery()` 或 `pstmt.executeUpdate()` |
| 第 5 步 | 处理结果 | `while(rs.next()) { rs.getString("name"); }` |
| 第 6 步 | 关闭资源 | try-with-resources 自动关闭 |

### 2.2 完整代码模板

```java
// 第 1 步：加载驱动（JDBC 4.0+ 可省略）
Class.forName("com.mysql.cj.jdbc.Driver");

// 第 2 步：创建连接
String url = "jdbc:mysql://localhost:3306/testdb?useSSL=false&serverTimezone=UTC";
Connection conn = DriverManager.getConnection(url, "root", "password");

// 第 3 步：创建 PreparedStatement（推荐，防 SQL 注入）
String sql = "SELECT id, name, age FROM students WHERE age > ?";
PreparedStatement pstmt = conn.prepareStatement(sql);
pstmt.setInt(1, 18);

// 第 4 步：执行 SQL
ResultSet rs = pstmt.executeQuery();

// 第 5 步：处理结果
while (rs.next()) {
    int id = rs.getInt("id");
    String name = rs.getString("name");
    int age = rs.getInt("age");
    System.out.println(id + " " + name + " " + age);
}

// 第 6 步：关闭资源（推荐 try-with-resources 自动关闭）
rs.close();
pstmt.close();
conn.close();
```

### 2.3 JDBC 4.0+ 自动驱动加载

从 JDBC 4.0（JDK 6+）开始，只要 classpath 中存在驱动 JAR（包含 `META-INF/services/java.sql.Driver` 文件），`DriverManager` 会自动发现并加载驱动，`Class.forName()` 步骤可省略。

> 教材中仍保留 `Class.forName()` 写法，因为：
> 1. 明确指定驱动类名，代码意图更清晰
> 2. 兼容旧版本 JDBC 环境
> 3. 教学场景更易于理解加载机制

---

## 三、JDBC URL 格式

### 3.1 常用数据库 URL 对照表

| 数据库 | URL 格式 | 默认端口 |
|--------|---------|---------|
| MySQL | `jdbc:mysql://host:3306/database?参数` | 3306 |
| PostgreSQL | `jdbc:postgresql://host:5432/database` | 5432 |
| Oracle | `jdbc:oracle:thin:@host:1521:SID` | 1521 |
| SQL Server | `jdbc:sqlserver://host:1433;databaseName=db` | 1433 |
| H2（内存） | `jdbc:h2:mem:testdb` | — |

### 3.2 MySQL URL 常用参数

| 参数 | 说明 | 示例值 |
|------|------|--------|
| `useSSL` | 是否使用 SSL 加密 | `false`（本地开发） |
| `serverTimezone` | 时区设置 | `UTC` 或 `Asia/Shanghai` |
| `characterEncoding` | 字符编码 | `utf8` 或 `utf8mb4` |

---

## 四、常用数据库驱动

| 数据库 | 驱动类名 | JAR 包 |
|--------|---------|--------|
| MySQL 8.x | `com.mysql.cj.jdbc.Driver` | mysql-connector-j-8.x.jar |
| PostgreSQL | `org.postgresql.Driver` | postgresql-42.x.jar |
| Oracle 19c+ | `oracle.jdbc.OracleDriver` | ojdbc11.jar |
| SQL Server | `com.microsoft.sqlserver.jdbc.SQLServerDriver` | mssql-jdbc-12.x.jar |
| H2 | `org.h2.Driver` | h2-2.x.jar |

---

## 五、知识点关系图

```
JDBC 概述
├─→ JDBC 的概念
│      ├─→ Java Database Connectivity
│      ├─→ 统一 API 访问不同数据库
│      └─→ JDK 提供 API，厂商提供驱动
│
├─→ 六步法
│      ├─→ 第 1 步：加载驱动（Class.forName）
│      ├─→ 第 2 步：创建连接（DriverManager.getConnection）
│      ├─→ 第 3 步：创建 Statement（prepareStatement）
│      ├─→ 第 4 步：执行 SQL（executeQuery / executeUpdate）
│      ├─→ 第 5 步：处理结果（ResultSet.next + getXXX）
│      └─→ 第 6 步：关闭资源（try-with-resources）
│
└─→ URL 格式
       ├─→ jdbc:mysql://host:port/database
       ├─→ jdbc:postgresql://host:port/database
       └─→ 常用 URL 参数（useSSL、serverTimezone）
```

---

## 六、重点总结

### 6.1 必须掌握的知识点

| 知识点 | 重要程度 | 实际应用 | 优先级 |
|--------|---------|---------|--------|
| JDBC 六步法 | ⭐⭐⭐⭐⭐ | 高 | P0 |
| JDBC URL 格式 | ⭐⭐⭐⭐ | 高 | P1 |
| 驱动类名（MySQL/PG） | ⭐⭐⭐⭐ | 高 | P1 |
| JDBC 4.0+ 自动加载 | ⭐⭐⭐ | 中 | P2 |

### 6.2 常见面试题

1. **什么是 JDBC？它的作用是什么？**
2. **JDBC 操作数据库的步骤有哪些？**
3. **JDBC URL 的格式是什么？MySQL 的 URL 怎么写？**
4. **`Class.forName()` 在 JDBC 4.0+ 中是否可以省略？为什么？**
5. **JDBC 驱动是由 JDK 提供的吗？**

### 6.3 易错点提醒

1. ❌ classpath 中没有驱动 JAR → `ClassNotFoundException`
2. ❌ URL 格式写错（漏掉 `jdbc:` 前缀、端口错误）
3. ❌ 忘记关闭资源 → 连接泄漏、JVM 无法退出
4. ❌ 混淆 `executeQuery()`（查询）和 `executeUpdate()`（增删改）

---

## 七、学习建议

### 7.1 学习顺序

1. **理解 JDBC 的概念** → 为什么需要 JDBC，它解决了什么问题
2. **掌握六步法** → 每一步做什么、用什么类/方法
3. **记住 URL 格式** → 至少掌握 MySQL 和 PostgreSQL 的 URL
4. **动手实践** → 运行 SectionFourteen01.java 观察输出

---

**📝 最后更新**：2026-06-02
**✏️ 作者**：教学示例
**📚 适用**：Java 初学者，第 14 章第 1 节 JDBC 概述学习总结
