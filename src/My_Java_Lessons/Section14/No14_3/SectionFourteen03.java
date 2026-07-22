package My_Java_Lessons.Section14.No14_3;

/**
 * 14.3 数据库操作
 *
 * 本节以 MySQL 数据库为例，介绍如何使用 JDBC 进行数据库的增删改查（CRUD）操作。
 *
 * ==============================================================================
 * 14.3.1 数据库基础（SQL 语句）
 * ==============================================================================
 *
 * 数据库是持久化存储数据的仓库。当前流行的数据库：
 * - 关系型数据库：MySQL、Oracle、SQL Server、PostgreSQL
 * - 非关系型数据库：MongoDB、Redis、Elasticsearch
 *
 * SQL（Structured Query Language，结构化查询语言）是操作关系型数据库的标准语言。
 *
 * 常用 SQL 语句速查：
 *
 * -- 创建数据库
 * CREATE DATABASE IF NOT EXISTS testdb;
 *
 * -- 创建表
 * CREATE TABLE students (
 *     id    INT AUTO_INCREMENT PRIMARY KEY,
 *     name  VARCHAR(50) NOT NULL,
 *     age   INT,
 *     score DOUBLE
 * );
 *
 * -- 查询（SELECT）
 * SELECT id, name, age, score FROM students WHERE age > 18;
 * SELECT * FROM students ORDER BY score DESC LIMIT 10;
 *
 * -- 插入（INSERT）
 * INSERT INTO students (name, age, score) VALUES ('张三', 20, 85.5);
 *
 * -- 修改（UPDATE）
 * UPDATE students SET score = 90.0 WHERE name = '张三';
 *
 * -- 删除（DELETE）
 * DELETE FROM students WHERE id = 1;
 *
 * ==============================================================================
 * 14.3.2 连接数据库
 * ==============================================================================
 *
 * 连接数据库的步骤：
 * 1. 加载驱动（JDBC 4.0+ 可省略）
 * 2. DriverManager.getConnection(url, user, password) 获取 Connection
 * 3. 使用完毕后关闭 Connection（推荐 try-with-resources）
 *
 * ==============================================================================
 * 14.3.3 数据查询（SELECT → executeQuery → ResultSet）
 * ==============================================================================
 *
 * 使用 Statement 或 PreparedStatement 执行 SELECT 语句，返回 ResultSet。
 * 通过 rs.next() 遍历结果集，rs.getXXX("列名") 获取列值。
 *
 * ==============================================================================
 * 14.3.4 动态查询（PreparedStatement 预编译 SQL）
 * ==============================================================================
 *
 * PreparedStatement 的优势：
 * 1. 防 SQL 注入：参数通过 ? 占位符 + setXXX() 设置，不拼接字符串
 * 2. 性能更好：SQL 只编译一次，多次执行只需更换参数
 * 3. 代码清晰：SQL 和参数分离
 *
 * SQL 注入示例：
 * -- 假设用户输入 name = "张三' OR '1'='1"
 * -- Statement 拼接：SELECT * FROM students WHERE name = '张三' OR '1'='1'
 * -- 结果：查出所有记录！（安全漏洞）
 * -- PreparedStatement 使用 ? 占位符，输入被当作参数值处理，不会改变 SQL 语义
 *
 * ==============================================================================
 * 14.3.5 数据更新（INSERT / UPDATE / DELETE → executeUpdate）
 * ==============================================================================
 *
 * executeUpdate() 返回受影响的行数（int）：
 * - INSERT：返回插入的行数
 * - UPDATE：返回更新的行数
 * - DELETE：返回删除的行数
 *
 * 批量操作：使用 addBatch() + executeBatch() 可以一次执行多条 SQL。
 *
 * ==============================================================================
 * ⚠️ 现代 Java 最佳实践：try-with-resources（JDK 7+）
 * ==============================================================================
 *
 * JDBC 资源（Connection、Statement、ResultSet）必须在使用后关闭，否则会导致：
 * - 数据库连接泄漏（连接数耗尽，后续请求无法连接）
 * - 内存泄漏（JVM 中残留未关闭的对象）
 *
 * 传统写法（手动关闭，容易遗漏）：
 * Connection conn = null;
 * Statement stmt = null;
 * ResultSet rs = null;
 * try {
 *     conn = DriverManager.getConnection(url, user, password);
 *     stmt = conn.createStatement();
 *     rs = stmt.executeQuery(sql);
 *     // ... 处理结果
 * } catch (SQLException e) {
 *     e.printStackTrace();
 * } finally {
 *     if (rs != null) rs.close();     // 也可能抛异常！
 *     if (stmt != null) stmt.close();
 *     if (conn != null) conn.close();
 * }
 *
 * 推荐写法（try-with-resources，JDK 7+，自动关闭所有资源）：
 * try (Connection conn = DriverManager.getConnection(url, user, password);
 *      Statement stmt = conn.createStatement();
 *      ResultSet rs = stmt.executeQuery(sql)) {
 *     // ... 处理结果
 * } catch (SQLException e) {
 *     e.printStackTrace();
 * }
 * // try 块结束时自动调用 close()，即使发生异常也会关闭
 */
public class SectionFourteen03 {

    // ======================================================================
    // 数据库连接配置（使用时替换为实际的数据库信息）
    // ======================================================================
    private static final String DB_URL = "jdbc:mysql://localhost:3306/testdb?useSSL=false&serverTimezone=UTC";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "your_password";

    public static void main(String[] args) {
        System.out.println("===== 14.3 数据库操作（CRUD）=====\n");

        // ======================================================================
        // 演示1：JDBC 完整 CRUD 操作流程（以注释形式展示代码结构）
        // 说明：以下代码需要实际的 MySQL 数据库才能运行
        //       此处展示标准的 try-with-resources 写法
        // ======================================================================
        System.out.println("── CRUD 操作代码模板（try-with-resources）──\n");

        /*
         * // ======================== 查询（SELECT）========================
         * // 使用 PreparedStatement + try-with-resources
         * String selectSQL = "SELECT id, name, age, score FROM students WHERE age > ?";
         * try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
         *      PreparedStatement pstmt = conn.prepareStatement(selectSQL)) {
         *
         *     pstmt.setInt(1, 18);    // 设置参数：age > 18
         *
         *     try (ResultSet rs = pstmt.executeQuery()) {
         *         while (rs.next()) {
         *             int id = rs.getInt("id");
         *             String name = rs.getString("name");
         *             int age = rs.getInt("age");
         *             double score = rs.getDouble("score");
         *             System.out.printf("学号:%d 姓名:%s 年龄:%d 成绩:%.1f%n", id, name, age, score);
         *         }
         *     }
         * } catch (SQLException e) {
         *     e.printStackTrace();
         * }
         *
         * // ======================== 插入（INSERT）========================
         * String insertSQL = "INSERT INTO students (name, age, score) VALUES (?, ?, ?)";
         * try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
         *      PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {
         *
         *     pstmt.setString(1, "张三");
         *     pstmt.setInt(2, 20);
         *     pstmt.setDouble(3, 85.5);
         *
         *     int rows = pstmt.executeUpdate();    // 返回受影响的行数
         *     System.out.println("插入成功，影响行数：" + rows);
         * } catch (SQLException e) {
         *     e.printStackTrace();
         * }
         *
         * // ======================== 修改（UPDATE）========================
         * String updateSQL = "UPDATE students SET score = ? WHERE name = ?";
         * try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
         *      PreparedStatement pstmt = conn.prepareStatement(updateSQL)) {
         *
         *     pstmt.setDouble(1, 90.0);
         *     pstmt.setString(2, "张三");
         *
         *     int rows = pstmt.executeUpdate();
         *     System.out.println("更新成功，影响行数：" + rows);
         * } catch (SQLException e) {
         *     e.printStackTrace();
         * }
         *
         * // ======================== 删除（DELETE）========================
         * String deleteSQL = "DELETE FROM students WHERE id = ?";
         * try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
         *      PreparedStatement pstmt = conn.prepareStatement(deleteSQL)) {
         *
         *     pstmt.setInt(1, 1);
         *
         *     int rows = pstmt.executeUpdate();
         *     System.out.println("删除成功，影响行数：" + rows);
         * } catch (SQLException e) {
         *     e.printStackTrace();
         * }
         *
         * // ======================== 事务管理（Transaction）========================
         * // 场景：转账操作，A 扣款和 B 入账必须同时成功或同时失败
         * try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
         *     conn.setAutoCommit(false);    // 关闭自动提交，开启手动事务
         *
         *     try (PreparedStatement debit = conn.prepareStatement(
         *              "UPDATE accounts SET balance = balance - ? WHERE name = ?");
         *          PreparedStatement credit = conn.prepareStatement(
         *              "UPDATE accounts SET balance = balance + ? WHERE name = ?")) {
         *
         *         // A 扣款 100 元
         *         debit.setDouble(1, 100.0);
         *         debit.setString(2, "A");
         *         debit.executeUpdate();
         *
         *         // B 入账 100 元
         *         credit.setDouble(1, 100.0);
         *         credit.setString(2, "B");
         *         credit.executeUpdate();
         *
         *         conn.commit();    // 全部成功，提交事务
         *         System.out.println("转账成功！");
         *
         *     } catch (SQLException e) {
         *         conn.rollback();    // 发生异常，回滚事务（撤销所有操作）
         *         System.out.println("转账失败，已回滚：" + e.getMessage());
         *     }
         * } catch (SQLException e) {
         *     e.printStackTrace();
         * }
         *
         * // ======================== 批量操作（Batch）========================
         * String batchSQL = "INSERT INTO students (name, age, score) VALUES (?, ?, ?)";
         * try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
         *      PreparedStatement pstmt = conn.prepareStatement(batchSQL)) {
         *
         *     // 批量添加多条记录
         *     String[][] data = {
         *         {"李四", "21", "88.0"},
         *         {"王五", "22", "92.5"},
         *         {"赵六", "20", "76.0"}
         *     };
         *     for (String[] row : data) {
         *         pstmt.setString(1, row[0]);
         *         pstmt.setInt(2, Integer.parseInt(row[1]));
         *         pstmt.setDouble(3, Double.parseDouble(row[2]));
         *         pstmt.addBatch();    // 添加到批处理
         *     }
         *
         *     int[] results = pstmt.executeBatch();    // 一次性执行所有 SQL
         *     System.out.println("批量插入成功，共 " + results.length + " 条");
         * } catch (SQLException e) {
         *     e.printStackTrace();
         * }
         */

        // ======================================================================
        // 打印 CRUD 操作总结
        // ======================================================================
        System.out.println("  SELECT（查询）：");
        System.out.println("    → pstmt.executeQuery() 返回 ResultSet");
        System.out.println("    → while(rs.next()) { rs.getString(\"name\"); }\n");

        System.out.println("  INSERT（插入）：");
        System.out.println("    → pstmt.executeUpdate() 返回受影响行数");
        System.out.println("    → pstmt.setString(1, \"张三\"); pstmt.setInt(2, 20);\n");

        System.out.println("  UPDATE（修改）：");
        System.out.println("    → pstmt.executeUpdate() 返回受影响行数");
        System.out.println("    → SET score = ? WHERE name = ?\n");

        System.out.println("  DELETE（删除）：");
        System.out.println("    → pstmt.executeUpdate() 返回受影响行数");
        System.out.println("    → WHERE id = ?\n");

        System.out.println("── 事务管理 ──");
        System.out.println("  conn.setAutoCommit(false)  → 开启手动事务");
        System.out.println("  conn.commit()              → 提交事务（全部成功）");
        System.out.println("  conn.rollback()            → 回滚事务（发生异常时撤销）\n");

        System.out.println("── 批量操作 ──");
        System.out.println("  pstmt.addBatch()           → 添加 SQL 到批处理");
        System.out.println("  pstmt.executeBatch()       → 一次性执行所有 SQL\n");

        System.out.println("── 资源关闭（推荐 try-with-resources）──");
        System.out.println("  try (Connection conn = ...; Statement stmt = ...; ResultSet rs = ...) {");
        System.out.println("      // try 块结束时自动关闭所有资源");
        System.out.println("  }");
    }
}
