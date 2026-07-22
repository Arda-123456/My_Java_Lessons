# My_Java_Lessons.Section14 数据库编程（使用JDBC操作数据库）- 知识总结

## 📖 章节概述

本章主要介绍 Java 中的 JDBC（Java Database Connectivity）数据库编程，包括 JDBC 概述、常用类和接口、数据库的增删改查（CRUD）操作。通过本章的学习，你将掌握如何使用 JDBC 连接数据库、执行 SQL 语句、处理查询结果，并理解 Statement 与 PreparedStatement 的区别及 SQL 注入防护。此外，本章还扩展演示了 PostgreSQL 和 MongoDB 的操作方式，帮助建立多数据库视野。

---

## ⚠️ JDBC 编程重要规范

> **在开始学习 JDBC 之前，必须先了解以下核心规范。** 违反这些规范是 JDBC 编程中最常见也最难以排查的 Bug 来源。

### 1. 驱动管理：JDK 不包含任何数据库驱动

JDK 只提供 JDBC **API**（`java.sql.*` 包中的接口），**不包含**任何数据库厂商的驱动实现。必须手动下载驱动 JAR 并添加到 classpath。

```java
// ✅ 正确做法：手动下载驱动 JAR 并添加到 classpath
// 编译：javac -cp lib/mysql-connector-j-8.4.0.jar MyApp.java
// 运行：java  -cp .;lib/mysql-connector-j-8.4.0.jar MyApp

// ❌ 错误假设：以为 JDK 自带驱动
// 直接运行会抛出 ClassNotFoundException: com.mysql.cj.jdbc.Driver
```

**常用数据库驱动**：

| 数据库 | 驱动类名 | JAR 包 |
|--------|---------|--------|
| MySQL 8.x | `com.mysql.cj.jdbc.Driver` | mysql-connector-j-8.x.jar |
| PostgreSQL | `org.postgresql.Driver` | postgresql-42.x.jar |
| Oracle 19c+ | `oracle.jdbc.OracleDriver` | ojdbc11.jar |
| SQL Server | `com.microsoft.sqlserver.jdbc.SQLServerDriver` | mssql-jdbc-12.x.jar |

### 2. 资源关闭：必须显式关闭所有 JDBC 资源

JDBC 资源（Connection、Statement、ResultSet）不会自动释放，必须显式关闭。**MySQL 驱动会创建非守护线程（心跳/连接池），不关闭 Connection 会导致 JVM 无法退出。**

```java
// ✅ 推荐做法：try-with-resources 自动关闭（JDK 7+）
try (Connection conn = DriverManager.getConnection(url, user, pass);
     PreparedStatement pstmt = conn.prepareStatement(sql);
     ResultSet rs = pstmt.executeQuery()) {
    while (rs.next()) {
        System.out.println(rs.getString("name"));
    }
}  // 自动按逆序关闭：rs → pstmt → conn

// ❌ 错误做法：不关闭资源
Connection conn = DriverManager.getConnection(url, user, pass);
ResultSet rs = conn.createStatement().executeQuery(sql);
// ... 程序结束但连接未关闭 → JVM 无法退出！
```

**关闭顺序**：ResultSet → Statement → Connection（按打开的逆序）

### 3. SQL 注入防护：始终使用 PreparedStatement

```java
// ✅ 正确做法：PreparedStatement 参数化查询（防 SQL 注入）
String sql = "SELECT * FROM users WHERE name = ? AND age > ?";
PreparedStatement pstmt = conn.prepareStatement(sql);
pstmt.setString(1, userInput);  // 驱动自动转义特殊字符
pstmt.setInt(2, 18);
ResultSet rs = pstmt.executeQuery();

// ❌ 错误做法：Statement 字符串拼接（有 SQL 注入风险）
String sql = "SELECT * FROM users WHERE name = '" + userInput + "'";
// 如果 userInput = "admin' OR '1'='1"  → 绕过认证！
Statement stmt = conn.createStatement();
ResultSet rs = stmt.executeQuery(sql);
```

### 4. ResultSet 游标：必须先 next() 再取值

```java
// ✅ 正确做法：先移动游标，再获取数据
ResultSet rs = stmt.executeQuery("SELECT * FROM students");
while (rs.next()) {               // 先移动到下一行
    String name = rs.getString("name");  // 再获取数据
}

// ❌ 错误做法：不移动游标直接取值
ResultSet rs = stmt.executeQuery("SELECT * FROM students");
String name = rs.getString("name");  // 游标在第一行之前，抛异常！
```

**关键要点**：
- ResultSet 游标初始位置在**第一行之前**
- `next()` 移动到下一行并返回 `boolean`（是否还有数据）
- 列索引从 **1** 开始（不是 0！），这是 JDBC 的设计惯例

### 5. 事务管理：关键业务操作必须使用事务

```java
// ✅ 正确做法：手动事务管理（转账场景）
conn.setAutoCommit(false);    // 关闭自动提交
try {
    pstmt1.executeUpdate();   // 扣款
    pstmt2.executeUpdate();   // 入账
    conn.commit();            // 全部成功 → 提交
} catch (SQLException e) {
    conn.rollback();          // 任何一步失败 → 回滚
    throw e;
} finally {
    conn.setAutoCommit(true); // 恢复自动提交
}

// ❌ 错误做法：不管理事务（默认每条语句自动提交）
// 扣款成功但入账失败 → 钱凭空消失！
```

### 6. DDL 与 DML 的区分使用

| 类型 | 含义 | 用什么 | 方法 |
|------|------|--------|------|
| DDL | CREATE/ALTER/DROP（结构定义） | Statement | `execute()` 或 `executeUpdate()` |
| DML | INSERT/UPDATE/DELETE（数据操作） | PreparedStatement | `executeUpdate()` |
| DQL | SELECT（数据查询） | PreparedStatement | `executeQuery()` |

> **记忆口诀**："DDL 用 Statement，DML 用 PreparedStatement，SELECT 用 executeQuery"

---

## 📚 章节结构

```
第十四章 数据库编程（使用JDBC操作数据库）
├── 14.1 JDBC概述                              📄 README_14.1_JDBC概述.md
│   ├── JDBC 的定义与作用
│   ├── JDBC 操作数据库六步法
│   └── JDBC URL 格式
├── 14.2 JDBC常用的类和接口                     📄 README_14.2_JDBC常用类和接口.md
│   ├── 14.2.1 DriverManager类
│   ├── 14.2.2 Connection接口
│   ├── 14.2.3 Statement接口
│   ├── 14.2.4 PreparedStatement接口
│   └── 14.2.5 ResultSet接口
├── 14.3 数据库操作                              📄 README_14.3_数据库操作.md
│   ├── 14.3.1 数据库基础（SQL 语句：SELECT/INSERT/UPDATE/DELETE）
│   ├── 14.3.2 连接数据库（Conn.java）
│   ├── 14.3.3 数据查询 — Statement 静态查询（Gradation.java）
│   ├── 14.3.4 动态查询 — PreparedStatement 参数化查询（Prep.java）
│   └── 14.3.5 添加、修改、删除记录 — CRUD 完整演示（Renewal.java）
├── 14.4 难点解答
│   ├── 14.4.1 无法连接数据库
│   └── 14.4.2 SQL 语句的使用
├── 扩展：多数据库示例
│   ├── MySQL_Example（4 个文件）               📄 README_MySQL示例.md
│   ├── PostgreSQL_Example（4 个文件）          📄 README_PostgreSQL示例.md
│   └── MongoDB_Example（4 个文件）             📄 README_MongoDB示例.md
└── 14.5 小结及补充
```

> 💡 **子文件夹 README**：每个子文件夹均配有独立的 README 小结文档，包含该节的核心概念、代码导读、重点总结和常见面试题，方便按节复习。

---

## 14.1 JDBC 概述

### 📌 核心概念

**教材原话**：
> JDBC 全称 Java Database Connectivity（Java 数据库连接），是 Java 语言中用于连接数据库并执行 SQL 语句的标准 API。通过 JDBC，可以使用相同的 API 访问不同的关系型数据库，无需为每种数据库编写不同的代码。

### 🔑 知识点

1. **JDBC 的定义**

JDBC 是 Java 提供的数据库访问标准，它定义了一套接口（在 `java.sql` 包中），由数据库厂商提供具体实现（驱动程序）。

| 概念 | 说明 |
|------|------|
| JDBC API | JDK 提供的接口（`java.sql.*`），定义操作方法 |
| JDBC 驱动 | 数据库厂商提供的实现 JAR，必须手动下载 |
| 驱动程序 | 负责将 JDBC 调用转换为数据库原生协议 |

2. **JDBC 操作数据库六步法**

| 步骤 | 操作 | 代码示例 |
|------|------|----------|
| 第 1 步 | 加载驱动 | `Class.forName("com.mysql.cj.jdbc.Driver")` |
| 第 2 步 | 创建连接 | `DriverManager.getConnection(url, user, pass)` |
| 第 3 步 | 创建 Statement | `conn.prepareStatement(sql)` |
| 第 4 步 | 执行 SQL | `pstmt.executeQuery()` 或 `pstmt.executeUpdate()` |
| 第 5 步 | 处理结果 | `while(rs.next()) { rs.getString("name"); }` |
| 第 6 步 | 关闭资源 | try-with-resources 自动关闭 |

> ⚠️ JDBC 4.0+（JDK 6+）已支持自动加载驱动，第 1 步可省略。但教材保留了 `Class.forName()` 以保持代码意图清晰。

3. **JDBC URL 格式**

| 数据库 | URL 格式 |
|--------|---------|
| MySQL | `jdbc:mysql://host:3306/database?useSSL=false&serverTimezone=UTC` |
| PostgreSQL | `jdbc:postgresql://host:5432/database` |
| Oracle | `jdbc:oracle:thin:@host:1521:SID` |
| SQL Server | `jdbc:sqlserver://host:1433;databaseName=db` |
| H2（内存） | `jdbc:h2:mem:testdb` |

### 📝 示例代码与文档位置
```
No14_1/
├── SectionFourteen01.java     # JDBC 概述（六步法讲解）
└── README_14.1_JDBC概述.md   # 📄 本节小结
```

---

## 14.2 JDBC 常用的类和接口

### 📌 核心概念

**教材原话**：
> Java 提供了丰富的类和接口用于数据库编程，这些接口和类都位于 java.sql 包中。

### 🔑 知识点

1. **JDBC 核心接口调用链**

```
DriverManager.getConnection()  →  Connection
    conn.createStatement()      →  Statement
    conn.prepareStatement(sql)  →  PreparedStatement
        stmt.executeQuery(sql)  →  ResultSet
```

2. **DriverManager 类**

| 方法名 | 返回值 | 描述 |
|--------|--------|------|
| `getConnection(url, user, pass)` | Connection | 获取数据库连接 |
| `getConnection(url)` | Connection | URL 中包含用户名密码 |
| `setLoginTimeout(int seconds)` | void | 设置连接超时 |

3. **Connection 接口**

| 方法名 | 返回值 | 描述 |
|--------|--------|------|
| `createStatement()` | Statement | 创建静态 SQL 执行器 |
| `prepareStatement(sql)` | PreparedStatement | 创建预编译 SQL 执行器（推荐） |
| `close()` | void | 关闭连接，释放资源 |
| `isClosed()` | boolean | 判断连接是否已关闭 |
| `setAutoCommit(false)` | void | 关闭自动提交（事务管理） |
| `commit()` | void | 手动提交事务 |
| `rollback()` | void | 回滚事务 |
| `getMetaData()` | DatabaseMetaData | 获取数据库元数据 |
| `isValid(timeout)` | boolean | 测试连接是否存活 |

4. **Statement vs PreparedStatement 对比**

| 对比项 | Statement | PreparedStatement |
|--------|-----------|-------------------|
| SQL 编译 | 每次执行都编译 | 只编译一次，可多次执行 |
| SQL 注入 | 有注入风险 ❌ | 参数化查询，防注入 ✅ |
| 参数设置 | 字符串拼接 | `setXXX()` 方法 |
| 性能 | 多次执行性能差 | 批量操作性能更好 |
| 适用场景 | DDL（CREATE/DROP） | DML（INSERT/UPDATE/DELETE） |
| **推荐度** | **不推荐** ❌ | **推荐** ✅ |

5. **ResultSet 接口**

**游标移动方法**：

| 方法名 | 返回值 | 描述 |
|--------|--------|------|
| `next()` | boolean | 移动到下一行（最常用） |
| `previous()` | boolean | 移动到上一行 |
| `absolute(row)` | boolean | 移动到指定行 |
| `getRow()` | int | 获取当前行号 |

**数据获取方法**（按列名或列索引）：

| 方法名 | 描述 |
|--------|------|
| `getString("name")` / `getString(1)` | 获取字符串 |
| `getInt("age")` / `getInt(2)` | 获取整数 |
| `getDouble("score")` | 获取浮点数 |
| `getDate("birthday")` | 获取日期 |
| `getObject("col")` | 获取任意类型 |

> ⚠️ **列索引从 1 开始**（不是 0！），这是 JDBC 的设计惯例，与数组不同。

### 📝 示例代码与文档位置
```
No14_2/
├── SectionFourteen02.java           # JDBC 常用类和接口（注释详解）
└── README_14.2_JDBC常用类和接口.md  # 📄 本节小结
```

---

## 14.3 数据库操作

### 📌 核心概念

**教材原话**：
> 本节以 MySQL 数据库为例，介绍如何使用 JDBC 进行数据库的增删改查（CRUD）操作。

### 🔑 知识点

1. **SQL 语句速查**

| 操作 | SQL 语法 | JDBC 方法 |
|------|----------|----------|
| 查询 | `SELECT * FROM table WHERE ...` | `executeQuery()` → ResultSet |
| 插入 | `INSERT INTO table (col) VALUES (?)` | `executeUpdate()` → 影响行数 |
| 修改 | `UPDATE table SET col=? WHERE ...` | `executeUpdate()` → 影响行数 |
| 删除 | `DELETE FROM table WHERE ...` | `executeUpdate()` → 影响行数 |
| 建表 | `CREATE TABLE ...` | `execute()` 或 `executeUpdate()` |
| 删表 | `DROP TABLE ...` | `execute()` 或 `executeUpdate()` |

2. **CRUD 操作演示文件**

| 文件 | 功能 | 重点 |
|------|------|------|
| Conn.java | 连接数据库 | 六步法前两步，连接关闭 |
| Gradation.java | Statement 静态查询 | information_schema 侦察 |
| Prep.java | PreparedStatement 动态查询 | 参数化查询，敏感字段探测 |
| Renewal.java | CRUD 完整演示 | 增删改查 + 事务管理 |
| SectionFourteen03.java | 教材原始代码 | SQL 语法注释参考 |

3. **information_schema 系统库**

MySQL 的 `information_schema` 是元数据字典，存储了数据库的结构信息：

| 系统表 | 内容 | 用途 |
|--------|------|------|
| `SCHEMATA` | 所有数据库 | 枚举数据库 |
| `TABLES` | 所有表 | 枚举指定库的表 |
| `COLUMNS` | 所有列 | 查看表结构、敏感字段探测 |
| `SCHEMA_PRIVILEGES` | 权限信息 | 查看当前用户权限 |

### 📝 示例代码与文档位置
```
No14_3/
├── Conn.java                    # 14.3.2 连接数据库
├── Gradation.java               # 14.3.3 数据查询（Statement 静态查询）
├── Prep.java                    # 14.3.4 动态查询（PreparedStatement）
├── Renewal.java                 # 14.3.5 添加、修改、删除记录（CRUD）
├── SectionFourteen03.java       # 教材原始代码（SQL 语法参考）
└── README_14.3_数据库操作.md   # 📄 本节小结
```

---

## 14.4 难点解答

### 14.4.1 无法连接数据库

**教材原话**：
> 无法连接数据库的原因有很多，但通常都可以从以下几个方面检查。

**排查清单**：

| 序号 | 检查项 | 常见问题 |
|------|--------|---------|
| 1 | 驱动 JAR | classpath 中是否有对应数据库的驱动 JAR？ |
| 2 | 驱动类名 | `Class.forName()` 的类名是否正确？（如 `com.mysql.cj.jdbc.Driver`） |
| 3 | JDBC URL | URL 格式、IP、端口、数据库名是否正确？ |
| 4 | 账号密码 | 用户名密码是否正确？是否有远程连接权限？ |
| 5 | 网络连通 | 服务器是否可达？防火墙是否阻止了端口？ |
| 6 | 数据库状态 | MySQL/PostgreSQL 服务是否已启动？ |
| 7 | 数据库存在 | 目标数据库是否已创建？ |

**常见异常及原因**：

```
ClassNotFoundException: com.mysql.cj.jdbc.Driver
→ classpath 中没有 MySQL 驱动 JAR

SQLException: No suitable driver found for jdbc:mysql://...
→ 驱动未加载（Class.forName 失败或 JAR 缺失）

SQLException: Access denied for user 'root'@'...'
→ 用户名或密码错误

SQLException: Communications link failure
→ 网络不通、服务器未启动、防火墙阻止

SQLException: Unknown database 'xxx'
→ 数据库不存在
```

### 14.4.2 SQL 语句的使用

**教材原话**：
> SQL 语句是（关系型）数据库专用的查询语言。

**SQL 语句分类**：

| 分类 | 全称 | 包含语句 | 说明 |
|------|------|---------|------|
| DDL | Data Definition Language | CREATE, ALTER, DROP | 定义/修改数据库结构 |
| DML | Data Manipulation Language | INSERT, UPDATE, DELETE | 操作数据 |
| DQL | Data Query Language | SELECT | 查询数据 |
| DCL | Data Control Language | GRANT, REVOKE | 权限管理 |
| TCL | Transaction Control Language | COMMIT, ROLLBACK | 事务控制 |

**易错 SQL 语法**：

| 错误写法 | 正确写法 | 说明 |
|---------|---------|------|
| `UPDATE INTO table VALUES...` | `UPDATE table SET col=val WHERE...` | UPDATE 不用 INTO |
| `SELECT FROM table` | `SELECT * FROM table` | SELECT 后必须有列名 |
| `INSERT table VALUES...` | `INSERT INTO table VALUES...` | INSERT 必须有 INTO |
| `DELETE table WHERE...` | `DELETE FROM table WHERE...` | DELETE 必须有 FROM |

---

## 扩展：多数据库示例

本项目为三种数据库分别编写了完整示例，按操作层级拆分为独立文件：

### MySQL（关系型数据库代表）

| 文件 | 操作层级 | 内容 |
|------|---------|------|
| MySQL_Instance.java | 实例级 | 连接、DatabaseMetaData、能力检查、SQL 类型 |
| MySQL_Database.java | 库级 | SHOW/CREATE/DROP DATABASE |
| MySQL_Table.java | 表级 | CREATE/SHOW/DESCRIBE/ALTER/DROP TABLE |
| MySQL_Data.java | 数据级 | INSERT/SELECT/UPDATE/DELETE + 事务管理 |

### PostgreSQL（高级关系型数据库）

| 文件 | 操作层级 | 内容 |
|------|---------|------|
| PG_Instance.java | 实例级 | 连接（URL 必须指定数据库）、MySQL vs PG 对比 |
| PG_Database.java | 库级 | pg_database 查询、手动检查存在性 |
| PG_Table.java | 表级 | SERIAL 自增、COMMENT ON、information_schema |
| PG_Data.java | 数据级 | RETURNING 获取自增 ID、UPSERT |

### MongoDB（NoSQL 文档数据库）

| 文件 | 操作层级 | 内容 |
|------|---------|------|
| MongoDB_Instance.java | 实例级 | MongoClient 连接、ping、buildInfo、serverStatus |
| MongoDB_Database.java | 库级 | 自动创建、列举、删除数据库 |
| MongoDB_Collection.java | 集合级 | 创建集合、索引管理、列举/删除集合 |
| MongoDB_Data.java | 数据级 | insertOne/Many、find + Filters、update、delete |

### 三种数据库核心差异对比

| 特性 | MySQL | PostgreSQL | MongoDB |
|------|-------|-----------|---------|
| 类型 | 关系型 | 关系型（高级） | 文档型（NoSQL） |
| 连接方式 | JDBC | JDBC | MongoClient（非 JDBC） |
| URL 格式 | `jdbc:mysql://` | `jdbc:postgresql://` | `mongodb://user:pass@` |
| 自增主键 | `AUTO_INCREMENT` | `SERIAL` | `_id`（自动 ObjectId） |
| 查询语言 | SQL | SQL | MQL（JSON 风格 Filters） |
| Schema | 固定 | 固定 | 灵活（每条可不同） |
| 字符串拼接 | `CONCAT()` | `\|\|` | 不适用 |
| 获取自增 ID | `getGeneratedKeys()` | `RETURNING id` | `insertOne` 返回的 ID |

### 📝 示例代码与文档位置
```
My_Java_Lessons.Section14/
├── MySQL_Example/
│   ├── MySQL_Instance.java      # 实例操作
│   ├── MySQL_Database.java      # 库操作
│   ├── MySQL_Table.java         # 表操作
│   ├── MySQL_Data.java          # 数据操作（CRUD）
│   └── README_MySQL示例.md     # 📄 本节小结
├── PostgreSQL_Example/
│   ├── PG_Instance.java         # 实例操作
│   ├── PG_Database.java         # 库操作
│   ├── PG_Table.java            # 表操作
│   ├── PG_Data.java             # 数据操作（CRUD）
│   └── README_PostgreSQL示例.md # 📄 本节小结
└── MongoDB_Example/
    ├── MongoDB_Instance.java    # 实例操作
    ├── MongoDB_Database.java    # 库操作
    ├── MongoDB_Collection.java  # 集合操作
    ├── MongoDB_Data.java        # 数据操作（CRUD）
    └── README_MongoDB示例.md   # 📄 本节小结
```

---

## 14.5 小结及补充

### try-with-resources 与 JDBC 资源管理

JDBC 资源必须显式关闭。JDK 7 引入的 try-with-resources 语法可以自动关闭实现了 `AutoCloseable` 接口的资源：

```java
// ✅ try-with-resources（推荐）
try (Connection conn = DriverManager.getConnection(url, user, pass);
     Statement stmt = conn.createStatement();
     ResultSet rs = stmt.executeQuery(sql)) {
    // 使用资源...
}  // 自动关闭 rs → stmt → conn（逆序）

// ❌ 传统 try-catch-finally（冗长且容易遗漏）
Connection conn = null;
Statement stmt = null;
ResultSet rs = null;
try {
    conn = DriverManager.getConnection(url, user, pass);
    stmt = conn.createStatement();
    rs = stmt.executeQuery(sql);
} finally {
    if (rs != null) try { rs.close(); } catch (SQLException e) {}
    if (stmt != null) try { stmt.close(); } catch (SQLException e) {}
    if (conn != null) try { conn.close(); } catch (SQLException e) {}
}
```

### 批处理（Batch Processing）

当需要执行大量 INSERT/UPDATE 时，使用批处理可以显著提高性能：

```java
PreparedStatement pstmt = conn.prepareStatement(
    "INSERT INTO students (name, age) VALUES (?, ?)");
for (Student s : studentList) {
    pstmt.setString(1, s.getName());
    pstmt.setInt(2, s.getAge());
    pstmt.addBatch();           // 添加到批处理
}
int[] results = pstmt.executeBatch();  // 一次性执行所有
```

### DatabaseMetaData 元数据探测

`DatabaseMetaData` 是 JDBC 提供的"数据库说明书"接口，可以获取服务器信息而无需执行 SQL：

```java
DatabaseMetaData meta = conn.getMetaData();
meta.getDatabaseProductName();     // "MySQL"
meta.getDatabaseProductVersion();  // "9.0.1"
meta.getDriverName();              // "MySQL Connector/J"
meta.supportsTransactions();       // true
meta.getMaxConnections();          // 最大连接数
```

---

## 📊 知识点关系图

```
第十四章 数据库编程
│
├── JDBC 概述（14.1）
│   ├── JDBC 定义：Java 访问数据库的标准 API
│   ├── 六步法：加载驱动 → 创建连接 → 创建 Statement → 执行 SQL → 处理结果 → 关闭资源
│   └── URL 格式：jdbc:mysql://host:port/database
│
├── 常用类和接口（14.2）
│   ├── DriverManager → 管理驱动，获取 Connection
│   ├── Connection → 数据库连接，创建 Statement
│   ├── Statement → 执行静态 SQL（不推荐）
│   ├── PreparedStatement → 执行预编译 SQL（推荐，防注入）
│   └── ResultSet → 查询结果集，游标遍历
│
├── 数据库操作（14.3）
│   ├── SQL 基础：SELECT / INSERT / UPDATE / DELETE
│   ├── 连接数据库：Conn.java
│   ├── 静态查询：Gradation.java（Statement + information_schema）
│   ├── 动态查询：Prep.java（PreparedStatement 参数化）
│   └── CRUD 完整演示：Renewal.java（增删改查 + 事务）
│
├── 难点解答（14.4）
│   ├── 无法连接数据库（排查清单）
│   └── SQL 语句使用（分类 + 易错语法）
│
├── 扩展：多数据库
│   ├── MySQL（关系型代表）
│   ├── PostgreSQL（高级关系型）
│   └── MongoDB（NoSQL 文档型）
│
└── 小结及补充（14.5）
    ├── try-with-resources 资源管理
    ├── 批处理 Batch Processing
    ├── DatabaseMetaData 元数据
    └── → Spring 框架（从 JDBC 到企业级开发）
```

---

## 🎯 重点总结

### 重要程度表格

| 知识点 | 重要程度 | 实际应用 | 优先级 |
|--------|---------|---------|--------|
| JDBC 六步法 | ⭐⭐⭐⭐⭐ | 高 | P0 |
| Connection 连接与关闭 | ⭐⭐⭐⭐⭐ | 高 | P0 |
| PreparedStatement 参数化查询 | ⭐⭐⭐⭐⭐ | 高 | P0 |
| ResultSet 遍历（next + getXXX） | ⭐⭐⭐⭐⭐ | 高 | P0 |
| try-with-resources 资源管理 | ⭐⭐⭐⭐⭐ | 高 | P0 |
| SQL 注入原理与防护 | ⭐⭐⭐⭐⭐ | 高 | P0 |
| 事务管理（commit/rollback） | ⭐⭐⭐⭐ | 高 | P1 |
| 批处理（addBatch/executeBatch） | ⭐⭐⭐⭐ | 高 | P1 |
| Statement vs PreparedStatement | ⭐⭐⭐⭐ | 高 | P1 |
| JDBC URL 格式 | ⭐⭐⭐⭐ | 中 | P1 |
| DatabaseMetaData | ⭐⭐⭐ | 中 | P2 |
| information_schema 查询 | ⭐⭐⭐ | 中 | P2 |
| 多数据库差异（MySQL/PG/MongoDB） | ⭐⭐⭐ | 中 | P2 |

### 常见面试题

1. **JDBC 操作数据库的步骤有哪些？**
2. **Statement 和 PreparedStatement 有什么区别？为什么推荐 PreparedStatement？**
3. **什么是 SQL 注入？如何防止？**
4. **ResultSet 的游标初始位置在哪里？列索引从几开始？**
5. **如何正确关闭 JDBC 资源？try-with-resources 的优势是什么？**
6. **JDBC 中如何管理事务？setAutoCommit(false) 的作用是什么？**
7. **JDBC URL 的格式是什么？不同数据库的 URL 有什么区别？**
8. **Class.forName() 在 JDBC 4.0+ 中是否可以省略？为什么？**
9. **executeQuery() 和 executeUpdate() 有什么区别？**
10. **什么是批处理？addBatch() 和 executeBatch() 如何使用？**
11. **Connection 不关闭会导致什么问题？**
12. **DDL 和 DML 分别使用什么接口执行？**
13. **JDBC 驱动是由 JDK 提供的吗？**

### 易错点提醒

1. ❌ classpath 中没有驱动 JAR → `ClassNotFoundException`
2. ❌ ResultSet 未调用 `next()` 就直接取值 → `SQLException`
3. ❌ 列索引写成 0（JDBC 从 1 开始） → `SQLException`
4. ❌ Connection 未关闭 → JVM 无法退出 / 连接泄漏
5. ❌ 使用 Statement 拼接用户输入 → SQL 注入风险
6. ❌ `UPDATE` 写成 `UPDATE INTO` → SQL 语法错误
7. ❌ `SELECT FROM` 缺少列名 → SQL 语法错误
8. ❌ `DELETE` 不加 `WHERE` → 删除全表数据
9. ❌ `catch (Exception e)` 笼统捕获 → 应使用 `SQLException` / `ClassNotFoundException`
10. ❌ 事务中只提交不回滚 → 失败时数据不一致
11. ❌ DDL 操作使用 PreparedStatement → DDL 用 Statement 即可
12. ❌ 在第二个 `while(rs.next())` 中使用旧 ResultSet → 需重新 `executeQuery()`

---

## 📖 学习建议

### 学习顺序

1. **先阅读 JDBC 编程重要规范** → 掌握驱动管理、资源关闭、SQL 注入防护
2. **学习 JDBC 概述** → 理解六步法和 URL 格式
3. **学习常用接口** → 掌握 Connection、PreparedStatement、ResultSet
4. **学习数据库操作** → 从连接（Conn.java）到查询（Gradation/Prep）再到 CRUD（Renewal）
5. **学习难点解答** → 掌握连接失败排查和 SQL 语法
6. **扩展学习** → 对比 MySQL/PostgreSQL/MongoDB 的差异

### 实践建议

1. ✅ 先跑通 Conn.java 确认连接正常
2. ✅ 用 Gradation.java 练习 Statement 查询 information_schema
3. ✅ 用 Prep.java 练习 PreparedStatement 参数化查询
4. ✅ 用 Renewal.java 完整练习 CRUD + 事务管理
5. ✅ 运行多数据库示例，对比三种数据库的 API 差异

---

## 🚀 从 JDBC 到 Spring：企业级开发的演进

### JDBC 的痛点

通过本章的学习，你应该已经体会到**原生 JDBC 编程的繁琐**：

| 痛点 | 具体表现 |
|------|---------|
| **大量模板代码** | 每次操作都要写：加载驱动 → 获取连接 → 创建 Statement → 执行 → 关闭资源 |
| **手动资源管理** | 必须用 try-with-resources 或 finally 块关闭 Connection/Statement/ResultSet |
| **手动映射** | ResultSet 的列值要逐个 getXXX() 取出，再手动 set 到 Java 对象的字段 |
| **SQL 与代码耦合** | SQL 语句以字符串形式硬编码在 Java 代码中，修改 SQL 需要改 Java 代码并重新编译 |
| **无连接池** | 每次操作都创建新连接，性能差（生产环境需要连接池） |
| **事务管理繁琐** | 手动 setAutoCommit(false) / commit() / rollback() |
| **异常处理冗长** | 到处 catch SQLException，业务逻辑被淹没在模板代码中 |

### Spring 框架如何解决这些痛点

**Spring** 是 Java 企业级开发的事实标准框架，它通过一系列技术优雅地解决了 JDBC 的痛点：

| JDBC 痛点 | Spring 解决方案 | 核心技术 |
|-----------|---------------|---------|
| 大量模板代码 | `JdbcTemplate` 封装了模板代码 | 模板方法模式 |
| 手动资源管理 | Spring 自动管理 Connection 生命周期 | IoC 容器 + AOP |
| 手动映射 | `RowMapper` / JPA 自动映射 | ORM 框架 |
| SQL 与代码耦合 | MyBatis 的 XML 映射文件 / JPA 的 JPQL | 外部化配置 |
| 无连接池 | HikariCP 高性能连接池（Spring Boot 默认） | 连接池 |
| 事务管理繁琐 | `@Transactional` 一个注解搞定事务 | 声明式事务（AOP） |
| 异常处理冗长 | Spring 将 `SQLException` 转为运行时异常 | 异常转译 |

### Spring 技术栈演进路线

```
原生 JDBC（本章所学）
  ↓  解决模板代码 → Spring JdbcTemplate
  ↓  解决对象映射 → Spring + MyBatis / Spring Data JPA
  ↓  解决配置繁琐 → Spring Boot（约定优于配置）
  ↓  解决部署复杂 → Spring Cloud（微服务架构）
```

**学习路径建议**：

```
Java 基础（本书）→ Java 核心技术 → Spring Framework → Spring Boot → Spring Cloud
         ↑                                              ↑
         你现在在这里                              企业级开发标准
```

### 一个直观的代码对比

**原生 JDBC 查询**（本章写法，约 15 行）：

```java
List<Student> students = new ArrayList<>();
try (Connection conn = DriverManager.getConnection(url, user, pass);
     PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM students WHERE age > ?")) {
    pstmt.setInt(1, 18);
    try (ResultSet rs = pstmt.executeQuery()) {
        while (rs.next()) {
            Student s = new Student();
            s.setId(rs.getInt("id"));
            s.setName(rs.getString("name"));
            s.setAge(rs.getInt("age"));
            students.add(s);
        }
    }
} catch (SQLException e) {
    e.printStackTrace();
}
```

**Spring Boot + JPA 查询**（学完 Spring 后的写法，1 行）：

```java
List<Student> students = studentRepository.findByAgeGreaterThan(18);
```

> 这就是框架的力量 —— 把重复劳动交给框架，开发者只关注业务逻辑。

### 下一步学习建议

1. **先巩固 Java 基础** → 完成本书所有章节，扎实掌握核心语法
2. **学习 Java 核心技术** → 集合框架进阶、IO/NIO、多线程、反射、注解
3. **学习 Maven/Gradle** → 项目构建和依赖管理（不再手动下载 JAR）
4. **学习 Spring Framework** → IoC、AOP、事务管理
5. **学习 Spring Boot** → 快速搭建企业级应用
6. **学习 MyBatis / JPA** → ORM 框架，彻底告别手写 JDBC

---

## 📚 扩展阅读

### 相关知识点

- **连接池技术**：HikariCP、Druid（提升连接复用性能）
- **ORM 框架**：MyBatis、Hibernate / JPA（对象关系映射）
- **数据库迁移**：Flyway、Liquibase（数据库版本管理）
- **NoSQL 数据库**：Redis（缓存）、Elasticsearch（搜索）
- **Spring Data JPA**：Spring 的数据访问抽象层

### 推荐资源

- 《Java 核心技术》第 4 章：数据库连接
- Spring 官方文档：Spring Data JPA Reference
- MyBatis 官方文档：mybatis.org
- Oracle 官方文档：The Java Tutorials - JDBC Basics

---

## 📁 代码清单

所有示例代码位置：
```
d:\project\java_project\src\My_Java_Lessons.Section14\
```

代码结构：
```
My_Java_Lessons.Section14/
├── No14_1/
│   ├── SectionFourteen01.java          # JDBC 概述（六步法）
│   └── README_14.1_JDBC概述.md        # 📄 本节小结
├── No14_2/
│   ├── SectionFourteen02.java          # 常用类和接口（注释详解）
│   └── README_14.2_JDBC常用类和接口.md # 📄 本节小结
├── No14_3/
│   ├── Conn.java                       # 连接数据库（工具类）
│   ├── Gradation.java                  # 数据查询（Statement 静态查询）
│   ├── Prep.java                       # 动态查询（PreparedStatement）
│   ├── Renewal.java                    # CRUD 完整演示
│   ├── SectionFourteen03.java          # 教材原始代码
│   └── README_14.3_数据库操作.md      # 📄 本节小结
├── MySQL_Example/
│   ├── MySQL_Instance.java             # MySQL 实例操作
│   ├── MySQL_Database.java             # MySQL 库操作
│   ├── MySQL_Table.java                # MySQL 表操作
│   ├── MySQL_Data.java                 # MySQL 数据操作（CRUD）
│   └── README_MySQL示例.md            # 📄 本节小结
├── PostgreSQL_Example/
│   ├── PG_Instance.java                # PostgreSQL 实例操作
│   ├── PG_Database.java                # PostgreSQL 库操作
│   ├── PG_Table.java                   # PostgreSQL 表操作
│   ├── PG_Data.java                    # PostgreSQL 数据操作（CRUD）
│   └── README_PostgreSQL示例.md       # 📄 本节小结
├── MongoDB_Example/
│   ├── MongoDB_Instance.java           # MongoDB 实例操作
│   ├── MongoDB_Database.java           # MongoDB 库操作
│   ├── MongoDB_Collection.java         # MongoDB 集合操作
│   ├── MongoDB_Data.java               # MongoDB 数据操作（CRUD）
│   └── README_MongoDB示例.md          # 📄 本节小结
├── db_connection_info.txt              # 数据库连接信息备忘
├── Section14_summary.md                # 知识总结（本文件）
└── readme.txt                          # 章节大纲
```

驱动 JAR 位置：
```
d:\project\java_project\lib\
├── mysql-connector-j-8.4.0.jar     # MySQL 驱动
├── postgresql-42.7.3.jar            # PostgreSQL 驱动
├── mongodb-driver-sync-5.1.0.jar    # MongoDB 同步驱动
├── mongodb-driver-core-5.1.0.jar    # MongoDB 核心驱动
├── bson-5.1.0.jar                   # BSON 序列化库
├── slf4j-api-2.0.13.jar             # 日志门面
└── slf4j-nop-2.0.13.jar             # 空日志实现
```

运行示例：
```bash
# MySQL 示例
javac -cp lib/mysql-connector-j-8.4.0.jar src/My_Java_Lessons.Section14/MySQL_Example/*.java
java -cp src;lib/mysql-connector-j-8.4.0.jar My_Java_Lessons.Section14.MySQL_Example.MySQL_Instance

# PostgreSQL 示例
javac -cp lib/postgresql-42.7.3.jar src/My_Java_Lessons.Section14/PostgreSQL_Example/*.java
java -cp src;lib/postgresql-42.7.3.jar My_Java_Lessons.Section14.PostgreSQL_Example.PG_Instance

# MongoDB 示例
javac -cp "lib/mongodb-driver-sync-5.1.0.jar;lib/mongodb-driver-core-5.1.0.jar;lib/bson-5.1.0.jar;lib/slf4j-api-2.0.13.jar" src/My_Java_Lessons.Section14/MongoDB_Example/*.java
java -cp "src;lib/mongodb-driver-sync-5.1.0.jar;lib/mongodb-driver-core-5.1.0.jar;lib/bson-5.1.0.jar;lib/slf4j-api-2.0.13.jar;lib/slf4j-nop-2.0.13.jar" My_Java_Lessons.Section14.MongoDB_Example.MongoDB_Instance
```

---

**📝 最后更新**：2026-06-02
**✏️ 作者**：教学示例
**📚 适用**：Java 初学者，第十四章数据库编程（JDBC）完整总结
**🎓 目标**：掌握 JDBC 数据库编程基础，理解多数据库差异，为后续学习 Spring 框架打下基础
