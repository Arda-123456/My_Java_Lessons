# PostgreSQL 示例代码总结

## 📚 目录结构

```
PostgreSQL_Example/
├── PG_Instance.java       # 实例级操作（连接、元数据、MySQL 对比）
├── PG_Database.java       # 库级操作（pg_database 查询、CREATE/DROP）
├── PG_Table.java          # 表级操作（SERIAL 自增、COMMENT ON、information_schema）
└── PG_Data.java           # 数据级操作（RETURNING、UPSERT、CRUD）
```

---

## 一、PostgreSQL vs MySQL 核心差异

| 特性 | MySQL | PostgreSQL |
|------|-------|-----------|
| 驱动类 | `com.mysql.cj.jdbc.Driver` | `org.postgresql.Driver` |
| URL 前缀 | `jdbc:mysql://` | `jdbc:postgresql://` |
| 默认端口 | 3306 | 5432 |
| **连接必须指定库** | 可以不指定 | **必须指定**（默认 `postgres`） |
| 自增主键 | `AUTO_INCREMENT` | `SERIAL` 或 `GENERATED ALWAYS AS IDENTITY` |
| 字符串拼接 | `CONCAT()` | `\|\|` |
| 查看数据库 | `SHOW DATABASES` | `SELECT datname FROM pg_database` |
| 查看表 | `SHOW TABLES` | 查 `information_schema.tables` |
| 查看表结构 | `DESCRIBE table` | 查 `information_schema.columns` |
| 切换数据库 | `USE database` | **不支持**（连接时指定） |
| 获取自增 ID | `getGeneratedKeys()` | `RETURNING id` 子句 |

---

## 二、连接配置

| 配置项 | 值 |
|--------|-----|
| 驱动类 | `org.postgresql.Driver` |
| 驱动 JAR | `lib/postgresql-42.7.3.jar` |
| URL 格式 | `jdbc:postgresql://host:port/database`（必须指定库） |
| 连接方法 | `PG_Instance.getConnection()` |

---

## 三、PG_Instance.java（实例级）

| 功能 | 说明 |
|------|------|
| 建立连接 | URL 必须指定数据库（默认 `postgres`） |
| 服务器元数据 | `DatabaseMetaData` 获取产品信息 |
| 连接状态 | `isClosed()` / `isValid()` |
| 服务器能力 | 事务、批处理、存储过程、外键支持 |
| MySQL vs PG 对比表 | 输出核心差异对照 |

---

## 四、PG_Database.java（库级）

PostgreSQL **不支持** `IF NOT EXISTS` / `IF EXISTS`，需要手动检查存在性：

```java
// PostgreSQL：先查询 pg_database 判断是否存在
String checkSQL = "SELECT 1 FROM pg_database WHERE datname = ?";
PreparedStatement checkStmt = conn.prepareStatement(checkSQL);
checkStmt.setString(1, "pg_demo");
boolean exists = checkStmt.executeQuery().next();

// 不存在才创建
if (!exists) {
    Statement stmt = conn.createStatement();
    stmt.executeUpdate("CREATE DATABASE pg_demo");
}
```

| 功能 | PostgreSQL 写法 | MySQL 写法 |
|------|---------------|-----------|
| 列出数据库 | `SELECT datname FROM pg_database` | `SHOW DATABASES` |
| 创建数据库 | `CREATE DATABASE pg_demo`（需先检查） | `CREATE DATABASE IF NOT EXISTS` |
| 删除数据库 | `DROP DATABASE pg_demo`（需先检查） | `DROP DATABASE IF EXISTS` |

> ⚠️ PostgreSQL 的 `CREATE/DROP DATABASE` 不能在事务块中执行。

---

## 五、PG_Table.java（表级）

PostgreSQL 特有语法：

```sql
-- SERIAL 自增主键（底层 = SEQUENCE + DEFAULT）
CREATE TABLE students (
    id   SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL
);

-- COMMENT ON 添加注释（MySQL 用 CREATE TABLE 内的 COMMENT）
COMMENT ON TABLE students IS '学生信息表';
COMMENT ON COLUMN students.name IS '学生姓名';

-- 查看表结构（PostgreSQL 没有 DESCRIBE，需查 information_schema）
SELECT column_name, data_type, is_nullable, column_default
FROM information_schema.columns
WHERE table_schema = 'public' AND table_name = 'students'
ORDER BY ordinal_position;
```

---

## 六、PG_Data.java（数据级）

PostgreSQL 的 `RETURNING` 子句是最大亮点：

```java
// PostgreSQL：INSERT ... RETURNING id → 直接获取自增 ID
String insertSQL = "INSERT INTO students (name, age) VALUES (?, ?) RETURNING id";
PreparedStatement pstmt = conn.prepareStatement(insertSQL);
pstmt.setString(1, "张三");
pstmt.setInt(2, 20);
ResultSet rs = pstmt.executeQuery();    // 注意：用 executeQuery 而非 executeUpdate！
rs.next();
int newId = rs.getInt("id");    // 直接拿到新插入的 ID
```

| 特性 | PostgreSQL 写法 | MySQL 写法 |
|------|---------------|-----------|
| 获取自增 ID | `INSERT ... RETURNING id` → `executeQuery()` | `getGeneratedKeys()` |
| UPSERT | `INSERT ... ON CONFLICT (col) DO UPDATE SET ...` | `INSERT ... ON DUPLICATE KEY UPDATE ...` |
| 默认事务 | 默认开启（每条语句自动 COMMIT） | 同 |

---

## 七、编译运行命令

```bash
# 编译
cd d:\project\java_project\src
javac -encoding UTF-8 -cp ..\lib\postgresql-42.7.3.jar My_Java_Lessons.Section14\PostgreSQL_Example\*.java

# 运行（依次执行）
java "-Dfile.encoding=UTF-8" -cp "..\lib\postgresql-42.7.3.jar;." My_Java_Lessons.Section14.PostgreSQL_Example.PG_Instance
java "-Dfile.encoding=UTF-8" -cp "..\lib\postgresql-42.7.3.jar;." My_Java_Lessons.Section14.PostgreSQL_Example.PG_Database
java "-Dfile.encoding=UTF-8" -cp "..\lib\postgresql-42.7.3.jar;." My_Java_Lessons.Section14.PostgreSQL_Example.PG_Table
java "-Dfile.encoding=UTF-8" -cp "..\lib\postgresql-42.7.3.jar;." My_Java_Lessons.Section14.PostgreSQL_Example.PG_Data
```

---

**📝 最后更新**：2026-06-02
**✏️ 作者**：教学示例
**📚 适用**：PostgreSQL 数据库 JDBC 操作示例，含与 MySQL 的语法对比
