# Section 14.2 知识点总结 - JDBC 常用的类和接口

## 📚 目录结构

```
No14_2/
└── SectionFourteen02.java     # JDBC 常用类和接口（注释详解）
```

---

## 一、JDBC 核心接口调用链

**教材原话**：
> Java 提供了丰富的类和接口用于数据库编程，这些接口和类都位于 java.sql 包中。

JDBC 的五个核心接口形成一条调用链：

```
DriverManager.getConnection()  →  Connection
    conn.createStatement()      →  Statement
    conn.prepareStatement(sql)  →  PreparedStatement
        stmt.executeQuery(sql)  →  ResultSet
```

各接口核心职责：

| 接口 | 职责 | 类比 |
|------|------|------|
| DriverManager | 管理驱动，获取连接 | 电话交换机 |
| Connection | 代表数据库连接 | 电话线路 |
| Statement | 执行静态 SQL | 发送消息 |
| PreparedStatement | 执行预编译 SQL（推荐） | 带模板的消息 |
| ResultSet | 存储查询结果 | 收到的回信 |

---

## 二、DriverManager 类

### 2.1 核心功能

**教材原话**：
> DriverManager 类是 JDBC 的管理层，用来管理数据库中的驱动程序。在使用 Java 操作数据库之前，需要通过 DriverManager 获取数据库连接。

### 2.2 常用方法

| 方法名 | 返回值 | 描述 |
|--------|--------|------|
| `getConnection(url, user, pass)` | Connection | 获取数据库连接 |
| `getConnection(url)` | Connection | URL 中包含用户名密码 |
| `setLoginTimeout(int seconds)` | void | 设置连接超时时间 |

### 2.3 代码示例

```java
// 方式 1：URL + 用户名 + 密码（最常用）
Connection conn = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/testdb",
    "root",
    "password"
);

// 方式 2：URL 中包含用户名密码
Connection conn = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/testdb?user=root&password=xxx"
);
```

---

## 三、Connection 接口

### 3.1 核心功能

**教材原话**：
> Connection 接口代表 Java 程序与指定数据库的连接。通过该接口可以获取 Statement、PreparedStatement 和 CallableStatement 对象，从而执行 SQL 语句。

### 3.2 常用方法

| 方法名 | 返回值 | 描述 |
|--------|--------|------|
| `createStatement()` | Statement | 创建静态 SQL 执行器 |
| `prepareStatement(sql)` | PreparedStatement | 创建预编译 SQL 执行器（**推荐**） |
| `close()` | void | 关闭连接，释放资源 |
| `isClosed()` | boolean | 判断连接是否已关闭 |
| `setAutoCommit(false)` | void | 关闭自动提交（开启手动事务） |
| `commit()` | void | 手动提交事务 |
| `rollback()` | void | 回滚事务 |
| `getMetaData()` | DatabaseMetaData | 获取数据库元数据 |
| `isValid(timeout)` | boolean | 测试连接是否存活 |

> ⚠️ **Connection 必须关闭**：MySQL 驱动创建非守护线程（心跳/连接池），不关闭会导致 JVM 无法退出。

---

## 四、Statement 接口

### 4.1 核心功能

**教材原话**：
> Statement 接口用于执行静态 SQL 语句并返回结果。适用于 SQL 语句固定不变的场景（不包含用户输入的动态参数）。

### 4.2 常用方法

| 方法名 | 返回值 | 描述 |
|--------|--------|------|
| `executeQuery(sql)` | ResultSet | 执行查询（SELECT），返回结果集 |
| `executeUpdate(sql)` | int | 执行更新（INSERT/UPDATE/DELETE），返回受影响行数 |
| `execute(sql)` | boolean | 执行任意 SQL |
| `addBatch(sql)` | void | 添加 SQL 到批处理 |
| `executeBatch()` | int[] | 执行批处理 |
| `getGeneratedKeys()` | ResultSet | 获取自动生成的主键值 |

### 4.3 代码示例

```java
Statement stmt = conn.createStatement();

// 查询
ResultSet rs = stmt.executeQuery("SELECT * FROM students");

// 更新（返回受影响行数）
int rows = stmt.executeUpdate("DELETE FROM students WHERE age < 18");

// ⚠️ 如果 SQL 包含用户输入，有 SQL 注入风险！
// 应使用 PreparedStatement
```

---

## 五、PreparedStatement 接口（⭐重点）

### 5.1 核心功能

**教材原话**：
> PreparedStatement 是 Statement 的子接口，用于执行预编译 SQL 语句。

### 5.2 Statement vs PreparedStatement 对比

| 对比项 | Statement | PreparedStatement |
|--------|-----------|-------------------|
| SQL 编译 | 每次执行都编译 | 只编译一次，可多次执行 |
| SQL 注入 | 有注入风险 ❌ | 参数化查询，防注入 ✅ |
| 参数设置 | 字符串拼接 | `setXXX()` 方法 |
| 性能 | 多次执行性能差 | 批量操作性能更好 |
| 适用场景 | DDL（CREATE/DROP） | DML（INSERT/UPDATE/DELETE） |
| **推荐度** | **不推荐** ❌ | **推荐** ✅ |

### 5.3 使用方法

```java
// SQL 中用 ? 作为参数占位符
String sql = "SELECT * FROM students WHERE age > ? AND name = ?";
PreparedStatement pstmt = conn.prepareStatement(sql);

// 通过 setXXX(索引, 值) 设置参数（索引从 1 开始）
pstmt.setInt(1, 18);           // 第 1 个 ? = 18
pstmt.setString(2, "张三");    // 第 2 个 ? = "张三"

// 执行（不需要传 SQL 参数，创建时已指定）
ResultSet rs = pstmt.executeQuery();
```

### 5.4 常用 setXXX() 方法

| 方法名 | 描述 |
|--------|------|
| `setInt(int index, int value)` | 设置 int 类型参数 |
| `setString(int index, String value)` | 设置 String 类型参数 |
| `setDouble(int index, double value)` | 设置 double 类型参数 |
| `setBoolean(int index, boolean value)` | 设置 boolean 类型参数 |
| `setDate(int index, Date value)` | 设置 java.sql.Date 类型参数 |
| `setObject(int index, Object value)` | 设置任意类型参数 |
| `setNull(int index, int sqlType)` | 设置 NULL 值 |

### 5.5 SQL 注入原理

```
── Statement 拼接（危险）──
用户输入：name = "admin' OR '1'='1"
拼接 SQL：SELECT * FROM users WHERE name = 'admin' OR '1'='1'
结果：查出所有记录！

── PreparedStatement 参数化（安全）──
用户输入：name = "admin' OR '1'='1"
参数 SQL：SELECT * FROM users WHERE name = ?
设置参数：pstmt.setString(1, "admin' OR '1'='1")
结果：只查 name 为 "admin' OR '1'='1" 的记录（被当作字符串值）
```

---

## 六、ResultSet 接口

### 6.1 核心功能

**教材原话**：
> ResultSet 接口用于表示数据库查询的结果集，类似一个临时表。ResultSet 对象内部维护一个游标（cursor），初始位置在第一行之前。

### 6.2 游标移动方法

| 方法名 | 返回值 | 描述 |
|--------|--------|------|
| `next()` | boolean | 移动到下一行（**最常用**） |
| `previous()` | boolean | 移动到上一行（需可滚动结果集） |
| `absolute(row)` | boolean | 移动到指定行 |
| `getRow()` | int | 获取当前行号 |

### 6.3 数据获取方法

| 方法名 | 描述 |
|--------|------|
| `getString("name")` / `getString(1)` | 获取字符串 |
| `getInt("age")` / `getInt(2)` | 获取整数 |
| `getDouble("score")` | 获取浮点数 |
| `getBoolean("active")` | 获取布尔值 |
| `getDate("birthday")` | 获取日期 |
| `getObject("col")` | 获取任意类型 |

> ⚠️ **列索引从 1 开始**（不是 0！），这是 JDBC 的设计惯例，与数组不同。

### 6.4 标准遍历模式

```java
ResultSet rs = stmt.executeQuery("SELECT id, name, age FROM students");
while (rs.next()) {                    // 游标从第一行之前 → 逐行移动
    int id = rs.getInt("id");          // 按列名获取
    String name = rs.getString(2);     // 按索引获取（第 2 列）
    int age = rs.getInt("age");
    System.out.println(id + " " + name + " " + age);
}
```

---

## 七、知识点关系图

```
JDBC 常用类和接口
│
├─→ DriverManager（管理层）
│      └─→ getConnection() → Connection
│
├─→ Connection（连接层）
│      ├─→ createStatement() → Statement（不推荐）
│      ├─→ prepareStatement(sql) → PreparedStatement（推荐）
│      ├─→ setAutoCommit(false) / commit() / rollback()（事务）
│      └─→ close()（必须调用！）
│
├─→ Statement / PreparedStatement（执行层）
│      ├─→ executeQuery(sql) → ResultSet（查询）
│      ├─→ executeUpdate(sql) → int（增删改）
│      ├─→ addBatch() + executeBatch()（批处理）
│      └─→ setXXX(index, value)（PreparedStatement 设置参数）
│
└─→ ResultSet（结果层）
       ├─→ next()（移动游标）
       └─→ getXXX("列名") / getXXX(索引)（获取数据）
```

---

## 八、重点总结

### 8.1 必须掌握的知识点

| 知识点 | 重要程度 | 实际应用 | 优先级 |
|--------|---------|---------|--------|
| PreparedStatement 参数化查询 | ⭐⭐⭐⭐⭐ | 高 | P0 |
| ResultSet 遍历（next + getXXX） | ⭐⭐⭐⭐⭐ | 高 | P0 |
| Connection 连接与关闭 | ⭐⭐⭐⭐⭐ | 高 | P0 |
| Statement vs PreparedStatement | ⭐⭐⭐⭐ | 高 | P1 |
| SQL 注入原理与防护 | ⭐⭐⭐⭐⭐ | 高 | P0 |
| 批处理（addBatch/executeBatch） | ⭐⭐⭐⭐ | 高 | P1 |

### 8.2 常见面试题

1. **Statement 和 PreparedStatement 有什么区别？**
2. **什么是 SQL 注入？如何防止？**
3. **ResultSet 的游标初始位置在哪里？列索引从几开始？**
4. **executeQuery() 和 executeUpdate() 有什么区别？**
5. **PreparedStatement 的 setXXX() 方法中，参数索引从几开始？**

### 8.3 易错点提醒

1. ❌ 使用 Statement 拼接用户输入 → SQL 注入风险
2. ❌ ResultSet 未调用 `next()` 就直接取值 → `SQLException`
3. ❌ 列索引写成 0（JDBC 从 1 开始） → `SQLException`
4. ❌ `setInt(0, 18)` → PreparedStatement 参数索引也从 **1** 开始
5. ❌ Connection 不关闭 → JVM 无法退出 / 连接泄漏

---

## 九、学习建议

### 9.1 学习顺序

1. **理解五个核心接口的调用关系** → 谁创建谁
2. **重点掌握 PreparedStatement** → ? 占位符 + setXXX()
3. **掌握 ResultSet 遍历** → while(rs.next()) 模式
4. **理解 SQL 注入原理** → 为什么必须用 PreparedStatement

---

**📝 最后更新**：2026-06-02
**✏️ 作者**：教学示例
**📚 适用**：Java 初学者，第 14 章第 2 节 JDBC 常用类和接口学习总结
