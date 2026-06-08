# Section 14.3 知识点总结 - 数据库操作（CRUD）

## 📚 目录结构

```
No14_3/
├── Conn.java                    # 14.3.2 连接数据库（工具类）
├── Gradation.java               # 14.3.3 数据查询（Statement 静态查询）
├── Prep.java                    # 14.3.4 动态查询（PreparedStatement）
├── Renewal.java                 # 14.3.5 添加、修改、删除记录（CRUD 完整演示）
└── SectionFourteen03.java       # 教材原始代码（SQL 语法参考 + CRUD 模板）
```

---

## 一、数据库基础（SQL 语句）

**教材原话**：
> 数据库是持久化存储数据的仓库。SQL（Structured Query Language，结构化查询语言）是操作关系型数据库的标准语言。

### 1.1 SQL 语句分类

| 分类 | 全称 | 包含语句 | 说明 |
|------|------|---------|------|
| DDL | Data Definition Language | CREATE, ALTER, DROP | 定义/修改数据库结构 |
| DML | Data Manipulation Language | INSERT, UPDATE, DELETE | 操作数据 |
| DQL | Data Query Language | SELECT | 查询数据 |
| DCL | Data Control Language | GRANT, REVOKE | 权限管理 |
| TCL | Transaction Control Language | COMMIT, ROLLBACK | 事务控制 |

### 1.2 常用 SQL 速查

```sql
-- 创建数据库
CREATE DATABASE IF NOT EXISTS testdb;

-- 创建表
CREATE TABLE students (
    id    INT AUTO_INCREMENT PRIMARY KEY,
    name  VARCHAR(50) NOT NULL,
    age   INT,
    score DOUBLE
);

-- 查询（SELECT）
SELECT id, name, age FROM students WHERE age > 18;

-- 插入（INSERT）
INSERT INTO students (name, age, score) VALUES ('张三', 20, 85.5);

-- 修改（UPDATE）
UPDATE students SET score = 90.0 WHERE name = '张三';

-- 删除（DELETE）
DELETE FROM students WHERE id = 1;
```

### 1.3 易错 SQL 语法

| 错误写法 | 正确写法 | 说明 |
|---------|---------|------|
| `UPDATE INTO table VALUES...` | `UPDATE table SET col=val WHERE...` | UPDATE 不用 INTO |
| `SELECT FROM table` | `SELECT * FROM table` | SELECT 后必须有列名 |
| `INSERT table VALUES...` | `INSERT INTO table VALUES...` | INSERT 必须有 INTO |
| `DELETE table WHERE...` | `DELETE FROM table WHERE...` | DELETE 必须有 FROM |

---

## 二、连接数据库（Conn.java）

### 2.1 核心逻辑

Conn.java 封装了连接 MySQL 数据库的工具方法，演示了 JDBC 六步法的前两步。

```java
public Connection getConnection() {
    // 第 1 步：加载驱动
    Class.forName("com.mysql.cj.jdbc.Driver");
    // 第 2 步：创建连接
    con = DriverManager.getConnection(url, user, password);
    return con;
}

public void closeConnection() {
    // ⚠️ 必须关闭！否则 MySQL 驱动的非守护线程阻止 JVM 退出
    con.close();
}
```

### 2.2 关键要点

| 要点 | 说明 |
|------|------|
| 驱动必须存在 | classpath 中需有 mysql-connector-j-8.x.jar |
| URL 格式正确 | `jdbc:mysql://host:port/database` |
| 连接必须关闭 | 用 try-finally 或 try-with-resources |
| 异常分类捕获 | `ClassNotFoundException` + `SQLException` |

---

## 三、数据查询（Gradation.java + Prep.java）

### 3.1 Statement 静态查询（Gradation.java）

Gradation.java 使用 Statement 对 `information_schema` 系统库进行静态侦察：

| Phase | 操作 | 查询的系统表 |
|-------|------|-------------|
| Phase 1 | 指纹识别（版本/用户/数据库） | `SELECT VERSION(), CURRENT_USER()` |
| Phase 2 | 数据库枚举 | `information_schema.SCHEMATA` |
| Phase 3 | 表枚举 | `information_schema.TABLES` |
| Phase 4 | 权限探测 | `information_schema.SCHEMA_PRIVILEGES` |

### 3.2 PreparedStatement 动态查询（Prep.java）

Prep.java 使用 PreparedStatement 进行参数化动态查询：

| Phase | 操作 | 参数化方式 |
|-------|------|-----------|
| Phase 1 | 数据库枚举 | 无参数（固定查询） |
| Phase 2 | 表结构枚举 | `WHERE TABLE_SCHEMA = ?`（动态传入数据库名） |
| Phase 3 | 敏感字段探测 | `WHERE COLUMN_NAME LIKE ?`（搜索 pass/email/secret 等） |

### 3.3 Statement vs PreparedStatement 对比

| 对比项 | Statement（Gradation） | PreparedStatement（Prep） |
|--------|----------------------|--------------------------|
| SQL 构建 | 字符串直接拼接 | `?` 占位符 + `setXXX()` |
| 参数动态性 | 固定 SQL，不能动态传参 | 同一 SQL 可多次传不同参数 |
| SQL 注入 | 有注入风险 | 防注入 |
| 适用场景 | DDL、固定查询 | 动态条件查询、DML |

### 3.4 information_schema 系统表

| 系统表 | 内容 | 常用查询 |
|--------|------|---------|
| `SCHEMATA` | 所有数据库 | `SELECT SCHEMA_NAME FROM SCHEMATA` |
| `TABLES` | 所有表 | `SELECT TABLE_NAME FROM TABLES WHERE TABLE_SCHEMA = ?` |
| `COLUMNS` | 所有列 | `SELECT COLUMN_NAME, DATA_TYPE FROM COLUMNS WHERE ...` |
| `SCHEMA_PRIVILEGES` | 权限 | `SELECT PRIVILEGE_TYPE FROM SCHEMA_PRIVILEGES` |

---

## 四、CRUD 完整演示（Renewal.java）

### 4.1 文件功能

Renewal.java 在 `test` 库的 `crud_demo` 表上演示完整的增删改查：

| 操作 | SQL | JDBC 方法 | 说明 |
|------|-----|----------|------|
| **C** - Create | `INSERT INTO ... VALUES (?, ?, ?)` | `executeUpdate()` | 单条 + 批量插入 |
| **R** - Read | `SELECT * FROM ... WHERE ...` | `executeQuery()` | 全表 + 条件 + 聚合 |
| **U** - Update | `UPDATE ... SET ? WHERE ?` | `executeUpdate()` | 更新指定记录 |
| **D** - Delete | `DELETE FROM ... WHERE ?` | `executeUpdate()` | 删除指定记录 |

### 4.2 DDL vs DML 的使用区分

```java
// DDL（建表/删表）→ 用 Statement
Statement stmt = conn.createStatement();
stmt.executeUpdate("CREATE TABLE crud_demo (id INT PRIMARY KEY, ...)");

// DML（增删改查）→ 用 PreparedStatement
PreparedStatement pstmt = conn.prepareStatement("INSERT INTO crud_demo VALUES (?, ?, ?)");
pstmt.setInt(1, 1);
pstmt.setString(2, "张三");
pstmt.executeUpdate();
```

### 4.3 事务管理

```java
conn.setAutoCommit(false);    // 关闭自动提交
try {
    pstmt1.executeUpdate();   // 操作 1
    pstmt2.executeUpdate();   // 操作 2
    conn.commit();            // 全部成功 → 提交
} catch (SQLException e) {
    conn.rollback();          // 失败 → 回滚
}
```

### 4.4 原教材代码常见 Bug（已在 Renewal.java 中修复）

| 序号 | Bug | 原因 |
|------|-----|------|
| 1 | `rs.getString()` 在 `rs.next()` 之前 | 游标在第一行之前 |
| 2 | Statement 赋值 PreparedStatement | 无法调用 setString() |
| 3 | `UPDATE INTO ... VALUES` | SQL 语法错误 |
| 4 | `SELECT FROM` 缺列名 | SQL 语法错误 |
| 5 | 第二个 while 用旧 ResultSet | 需重新 executeQuery() |
| 6 | `catch (Exception e)` | 应用具体异常类型 |
| 7 | 缺少 Class.forName() | 驱动未加载 |
| 8 | 连接未关闭 | JVM 无法退出 |

---

## 五、知识点关系图

```
数据库操作（14.3）
│
├─→ SQL 基础
│      ├─→ SELECT / INSERT / UPDATE / DELETE
│      └─→ DDL / DML / DQL 分类
│
├─→ 连接数据库（Conn.java）
│      ├─→ 加载驱动 + 创建连接
│      └─→ 关闭连接（必须！）
│
├─→ 数据查询
│      ├─→ Statement 静态查询（Gradation.java）
│      │      └─→ information_schema 侦察
│      └─→ PreparedStatement 动态查询（Prep.java）
│             └─→ ? 占位符 + setXXX()
│
├─→ CRUD 完整演示（Renewal.java）
│      ├─→ C: INSERT（单条 + 批量）
│      ├─→ R: SELECT（全表 + 条件 + 聚合）
│      ├─→ U: UPDATE
│      ├─→ D: DELETE
│      └─→ 事务管理（commit / rollback）
│
└─→ 教材代码（SectionFourteen03.java）
       └─→ SQL 语法参考 + try-with-resources 模板
```

---

## 六、重点总结

### 6.1 必须掌握的知识点

| 知识点 | 重要程度 | 实际应用 | 优先级 |
|--------|---------|---------|--------|
| CRUD 四种操作 | ⭐⭐⭐⭐⭐ | 高 | P0 |
| PreparedStatement 参数化查询 | ⭐⭐⭐⭐⭐ | 高 | P0 |
| try-with-resources 资源管理 | ⭐⭐⭐⭐⭐ | 高 | P0 |
| 事务管理（commit/rollback） | ⭐⭐⭐⭐ | 高 | P1 |
| DDL 用 Statement / DML 用 PreparedStatement | ⭐⭐⭐⭐ | 高 | P1 |
| information_schema 查询 | ⭐⭐⭐ | 中 | P2 |

### 6.2 常见面试题

1. **JDBC 中如何执行 CRUD 操作？**
2. **executeQuery() 和 executeUpdate() 有什么区别？**
3. **什么是事务？JDBC 中如何管理事务？**
4. **DDL 和 DML 分别用什么接口执行？**
5. **什么是批处理？addBatch() 怎么用？**

### 6.3 易错点提醒

1. ❌ `UPDATE` 写成 `UPDATE INTO` → SQL 语法错误
2. ❌ `SELECT FROM` 缺列名 → SQL 语法错误
3. ❌ `DELETE` 不加 `WHERE` → 删除全表数据
4. ❌ 事务中只提交不回滚 → 失败时数据不一致
5. ❌ 第二个 while(rs.next()) 用旧 ResultSet → 需重新查询

---

**📝 最后更新**：2026-06-02
**✏️ 作者**：教学示例
**📚 适用**：Java 初学者，第 14 章第 3 节数据库操作（CRUD）学习总结
