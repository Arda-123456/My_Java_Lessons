# MySQL 示例代码总结

## 📚 目录结构

```
MySQL_Example/
├── MySQL_Instance.java      # 实例级操作（连接、元数据、能力检查）
├── MySQL_Database.java      # 库级操作（SHOW/CREATE/DROP DATABASE）
├── MySQL_Table.java         # 表级操作（CREATE/SHOW/DESCRIBE/ALTER/DROP TABLE）
└── MySQL_Data.java          # 数据级操作（INSERT/SELECT/UPDATE/DELETE + 事务）
```

---

## 一、操作层级说明

MySQL 的管理可以按四个层级由上至下操作：

```
实例（Instance）= 一台运行中的 MySQL 服务器
  └── 库（Database）= 服务器上的数据库
        └── 表（Table）= 库中的数据表
              └── 数据（Data）= 表中的行记录
```

---

## 二、连接配置

| 配置项 | 值 |
|--------|-----|
| 驱动类 | `com.mysql.cj.jdbc.Driver` |
| 驱动 JAR | `lib/mysql-connector-j-8.4.0.jar` |
| URL 格式 | `jdbc:mysql://host:port/database` |
| 连接方法 | 各文件中的 `getConnection()` 静态方法 |

> `MySQL_Instance.java` 提供公共 `getConnection()` 方法，其他三个文件通过 `MySQL_Instance.getConnection()` 复用。

---

## 三、MySQL_Instance.java（实例级）

演示内容：

| 功能 | 方法/接口 | 说明 |
|------|----------|------|
| 建立连接 | `DriverManager.getConnection()` | JDBC 六步法前两步 |
| 服务器元数据 | `DatabaseMetaData` | 获取产品名、版本、驱动信息 |
| 连接状态测试 | `isClosed()` / `isValid(5)` | 检查连接是否存活 |
| 服务器能力 | `supportsTransactions()` 等 | 检查事务、批处理、存储过程支持 |
| SQL 类型信息 | `getTypeInfo()` → ResultSet | 列出数据库支持的数据类型 |

---

## 四、MySQL_Database.java（库级）

演示内容：

| 功能 | SQL 语句 | 说明 |
|------|---------|------|
| 列出所有数据库 | `SHOW DATABASES` | 区分系统库 vs 用户库 |
| 创建数据库 | `CREATE DATABASE IF NOT EXISTS jdbc_demo` | 防重复创建 |
| 验证创建 | 查询结果集中查找目标库 | 确认字符集 |
| 删除数据库 | `DROP DATABASE IF EXISTS jdbc_demo` | 防报错删除 |

> ⚠️ `IF NOT EXISTS` / `IF EXISTS` 是 MySQL 特有的语法，PostgreSQL 不支持。

---

## 五、MySQL_Table.java（表级）

演示内容：

| 功能 | SQL 语句 | 说明 |
|------|---------|------|
| 创建表 | `CREATE TABLE IF NOT EXISTS students (...)` | `AUTO_INCREMENT` 自增主键 |
| 列出所有表 | `SHOW TABLES` | 需先 `USE database` |
| 查看表结构 | `DESCRIBE students` | MySQL 特有的快捷命令 |
| 添加列 | `ALTER TABLE ... ADD COLUMN phone VARCHAR(20) AFTER email` | 指定位置添加 |
| 删除列 | `ALTER TABLE ... DROP COLUMN phone` | 删除指定列 |
| 删除表 | `DROP TABLE IF EXISTS students` | 安全删除 |

---

## 六、MySQL_Data.java（数据级）

演示完整的 CRUD 操作：

| 操作 | SQL | JDBC 方法 | 亮点 |
|------|-----|----------|------|
| **C** 插入 | `INSERT INTO ... VALUES (?, ?, ?)` | `executeUpdate()` | 单条 + 批量（addBatch） |
| **R** 查询 | `SELECT * FROM ...` | `executeQuery()` | 全表 + 条件 + 聚合统计 |
| **U** 更新 | `UPDATE ... SET ? WHERE ?` | `executeUpdate()` | 返回影响行数 |
| **D** 删除 | `DELETE FROM ... WHERE ?` | `executeUpdate()` | 返回影响行数 |
| **事务** | `setAutoCommit(false)` | `commit()` / `rollback()` | 转账场景演示 |

---

## 七、编译运行命令

```bash
# 编译
cd d:\project\java_project\src
javac -encoding UTF-8 -cp ..\lib\mysql-connector-j-8.4.0.jar My_Java_Lessons.Section14\MySQL_Example\*.java

# 运行（依次执行）
java "-Dfile.encoding=UTF-8" -cp "..\lib\mysql-connector-j-8.4.0.jar;." My_Java_Lessons.Section14.MySQL_Example.MySQL_Instance
java "-Dfile.encoding=UTF-8" -cp "..\lib\mysql-connector-j-8.4.0.jar;." My_Java_Lessons.Section14.MySQL_Example.MySQL_Database
java "-Dfile.encoding=UTF-8" -cp "..\lib\mysql-connector-j-8.4.0.jar;." My_Java_Lessons.Section14.MySQL_Example.MySQL_Table
java "-Dfile.encoding=UTF-8" -cp "..\lib\mysql-connector-j-8.4.0.jar;." My_Java_Lessons.Section14.MySQL_Example.MySQL_Data
```

---

## 八、MySQL 特有的便利语法

| 语法 | 说明 | PostgreSQL 对比 |
|------|------|----------------|
| `SHOW DATABASES` | 列出所有数据库 | `SELECT datname FROM pg_database` |
| `SHOW TABLES` | 列出当前库的表 | 查 `information_schema.tables` |
| `DESCRIBE table` | 查看表结构 | 查 `information_schema.columns` |
| `USE database` | 切换当前数据库 | 不支持，连接时指定 |
| `IF NOT EXISTS` | 条件创建 | 部分支持 |
| `AUTO_INCREMENT` | 自增主键 | `SERIAL` 类型 |

---

**📝 最后更新**：2026-06-02
**✏️ 作者**：教学示例
**📚 适用**：MySQL 数据库 JDBC 操作四层示例代码说明
