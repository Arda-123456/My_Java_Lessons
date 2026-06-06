package Section14.No14_2;

import java.sql.*;

/**
 * 14.2 JDBC 中常用的类和接口
 *
 * Java 提供了丰富的类和接口用于数据库编程，这些接口和类都位于 java.sql 包中。
 * 本节介绍 JDBC 中最常用的五个核心接口：DriverManager、Connection、Statement、PreparedStatement、ResultSet。
 *
 * JDBC 核心接口的关系：
 * DriverManager → Connection → Statement / PreparedStatement → ResultSet
 * （管理驱动）     （数据库连接）   （执行SQL语句）                 （查询结果）
 */
public class SectionFourteen02 {
    /**
     * ==============================================================================
     * 14.2.1 DriverManager 类
     * ==============================================================================
     *
     * DriverManager 类是 JDBC 的管理层，用来管理数据库中的驱动程序。
     * 在使用 Java 操作数据库之前，需要通过 DriverManager 获取数据库连接。
     *
     * 传统写法（教材）：使用 Class.forName() 手动加载驱动
     * try {
     *     Class.forName("com.mysql.cj.jdbc.Driver");
     * } catch (ClassNotFoundException e) {
     *     e.printStackTrace();
     * }
     *
     * ⚠️ 现代写法（JDBC 4.0+ / JDK 6+）：驱动自动加载，无需手动 Class.forName()
     * 只要 classpath 中有 JDBC 驱动 JAR 包，DriverManager 会自动发现并加载驱动。
     *
     * 常用数据库驱动类名：
     * | 数据库      | 驱动类名                                  | JAR 包示例                        |
     * |------------|------------------------------------------|----------------------------------|
     * | MySQL 8.x  | com.mysql.cj.jdbc.Driver                 | mysql-connector-j-8.x.jar        |
     * | Oracle 19c+| oracle.jdbc.OracleDriver                  | ojdbc11.jar                      |
     * | SQL Server | com.microsoft.sqlserver.jdbc.SQLServerDriver| mssql-jdbc-12.x.jar             |
     * | H2         | org.h2.Driver                             | h2-2.x.jar                       |
     *
     * 常用 JDBC URL 格式：
     * | 数据库      | URL 格式                                              |
     * |------------|------------------------------------------------------|
     * | MySQL      | jdbc:mysql://host:3306/db?useSSL=false&serverTimezone=UTC |
     * | Oracle     | jdbc:oracle:thin:@host:1521:SID                       |
     * | SQL Server | jdbc:sqlserver://host:1433;databaseName=db            |
     * | H2（内存）  | jdbc:h2:mem:testdb                                    |
     *
     * DriverManager 常用方法：
     * | 方法名 | 返回值 | 描述 |
     * |--------|--------|------|
     * | getConnection(String url, String user, String password) | Connection | 获取数据库连接 |
     * | getConnection(String url) | Connection | 获取数据库连接（URL 中包含用户名密码） |
     * | registerDriver(Driver driver) | void | 注册驱动（通常不需要手动调用） |
     * | setLoginTimeout(int seconds) | void | 设置连接超时时间 |
     *
     *
     * ==============================================================================
     * 14.2.2 Connection 接口
     * ==============================================================================
     *
     * Connection 接口代表 Java 程序与指定数据库的连接。通过该接口可以获取 Statement、
     * PreparedStatement 和 CallableStatement 对象，从而执行 SQL 语句。
     *
     * Connection 常用方法（已去重，仅保留常用方法）：
     * | 方法名 | 返回值 | 描述 |
     * |--------|--------|------|
     * | createStatement() | Statement | 创建 Statement 对象（执行静态 SQL） |
     * | prepareStatement(String sql) | PreparedStatement | 创建预编译 Statement 对象（推荐） |
     * | prepareCall(String sql) | CallableStatement | 创建调用存储过程的 Statement 对象 |
     * | close() | void | 关闭连接，释放资源 |
     * | isClosed() | boolean | 判断连接是否已关闭 |
     * | setAutoCommit(boolean autoCommit) | void | 设置是否自动提交事务（默认 true） |
     * | getAutoCommit() | boolean | 获取是否自动提交 |
     * | commit() | void | 手动提交事务 |
     * | rollback() | void | 回滚事务 |
     * | getMetaData() | DatabaseMetaData | 获取数据库元数据信息 |
     * | isValid(int timeout) | boolean | 判断连接是否有效（超时秒数） |
     * | setReadOnly(boolean readOnly) | void | 设置连接是否只读 |
     * | setTransactionIsolation(int level) | void | 设置事务隔离级别 |
     *
     * 代码示例：
     * // 创建数据库连接
     * String url = "jdbc:mysql://localhost:3306/testdb?useSSL=false&serverTimezone=UTC";
     * Connection conn = DriverManager.getConnection(url, "root", "password");
     *
     *
     * ==============================================================================
     * 14.2.3 Statement 接口
     * ==============================================================================
     *
     * Statement 接口用于执行静态 SQL 语句并返回结果。
     * 适用于 SQL 语句固定不变的场景（不包含用户输入的动态参数）。
     *
     * ⚠️ 如果 SQL 中包含用户输入的参数，应使用 PreparedStatement（防 SQL 注入）。
     *
     * Statement 常用方法（已去重）：
     * | 方法名 | 返回值 | 描述 |
     * |--------|--------|------|
     * | executeQuery(String sql) | ResultSet | 执行查询语句（SELECT），返回结果集 |
     * | executeUpdate(String sql) | int | 执行更新语句（INSERT/UPDATE/DELETE），返回受影响行数 |
     * | execute(String sql) | boolean | 执行任意 SQL 语句（不常用） |
     * | close() | void | 关闭 Statement 对象 |
     * | getResultSet() | ResultSet | 获取执行结果的结果集 |
     * | getUpdateCount() | int | 获取更新操作影响的行数 |
     * | addBatch(String sql) | void | 添加 SQL 到批处理 |
     * | executeBatch() | int[] | 执行批处理，返回每条语句的影响行数 |
     * | clearBatch() | void | 清除批处理中的 SQL |
     * | setQueryTimeout(int seconds) | void | 设置查询超时时间 |
     * | getGeneratedKeys() | ResultSet | 获取自动生成的主键值 |
     *
     * 代码示例：
     * Statement stmt = conn.createStatement();
     * ResultSet rs = stmt.executeQuery("SELECT * FROM students");
     * int rows = stmt.executeUpdate("DELETE FROM students WHERE age < 18");
     *
     *
     * ==============================================================================
     * 14.2.4 PreparedStatement 接口
     * ==============================================================================
     *
     * PreparedStatement 是 Statement 的子接口，用于执行预编译 SQL 语句。
     * 预编译的优势：
     * 1. 防 SQL 注入：参数通过 setXXX() 方法设置，不会被拼接到 SQL 字符串中
     * 2. 提高性能：SQL 语句只编译一次，可以多次执行（只需更换参数）
     * 3. 代码可读性好：SQL 和参数分离，结构清晰
     *
     * SQL 语句中使用 ? 作为参数占位符：
     * String sql = "SELECT * FROM students WHERE age > ? AND name = ?";
     * PreparedStatement pstmt = conn.prepareStatement(sql);
     * pstmt.setInt(1, 18);        // 第1个 ? 设置为 18
     * pstmt.setString(2, "张三"); // 第2个 ? 设置为 "张三"
     *
     * PreparedStatement 特有方法（继承自 Statement 的方法不再列出）：
     * | 方法名 | 描述 |
     * |--------|------|
     * | setInt(int parameterIndex, int x) | 设置 int 类型参数 |
     * | setString(int parameterIndex, String x) | 设置 String 类型参数 |
     * | setLong(int parameterIndex, long x) | 设置 long 类型参数 |
     * | setDouble(int parameterIndex, double x) | 设置 double 类型参数 |
     * | setBoolean(int parameterIndex, boolean x) | 设置 boolean 类型参数 |
     * | setDate(int parameterIndex, Date x) | 设置 java.sql.Date 类型参数 |
     * | setTimestamp(int parameterIndex, Timestamp x) | 设置时间戳参数 |
     * | setObject(int parameterIndex, Object x) | 设置任意类型参数 |
     * | setNull(int parameterIndex, int sqlType) | 设置 NULL 值 |
     * | clearParameters() | 清除所有已设置的参数 |
     * | executeQuery() | 执行预编译的查询（无需传 SQL 参数） |
     * | executeUpdate() | 执行预编译的更新（无需传 SQL 参数） |
     *
     * Statement vs PreparedStatement 对比：
     * | 对比项 | Statement | PreparedStatement |
     * |--------|-----------|-------------------|
     * | SQL 编译 | 每次执行都编译 | 只编译一次，可多次执行 |
     * | SQL 注入 | 有注入风险 | 参数化查询，防注入 |
     * | 参数设置 | 字符串拼接 | setXXX() 方法 |
     * | 性能 | 多次执行性能差 | 批量操作性能更好 |
     * | **推荐** | **不推荐** ❌ | **推荐** ✅ |
     *
     *
     * ==============================================================================
     * 14.2.5 ResultSet 接口
     * ==============================================================================
     *
     * ResultSet 接口用于表示数据库查询的结果集，类似一个临时表。
     * ResultSet 对象内部维护一个游标（cursor），初始位置在第一行之前。
     * 通过调用 next() 方法将游标移动到下一行，再通过 getXXX() 方法获取列值。
     *
     * ResultSet 常用方法：
     *
     * 游标移动方法：
     * | 方法名 | 返回值 | 描述 |
     * |--------|--------|------|
     * | next() | boolean | 移动到下一行，返回是否有数据 |
     * | previous() | boolean | 移动到上一行（需要可滚动结果集） |
     * | absolute(int row) | boolean | 移动到指定行（需要可滚动结果集） |
     * | isFirst() | boolean | 判断是否是第一行 |
     * | isLast() | boolean | 判断是否是最后一行 |
     * | getRow() | int | 获取当前行号 |
     *
     * 数据获取方法（按列名或列索引）：
     * | 方法名 | 描述 |
     * |--------|------|
     * | getString(int columnIndex) / getString(String columnLabel) | 获取字符串 |
     * | getInt(int columnIndex) / getInt(String columnLabel) | 获取整数 |
     * | getLong(int columnIndex) / getLong(String columnLabel) | 获取长整数 |
     * | getDouble(int columnIndex) / getDouble(String columnLabel) | 获取浮点数 |
     * | getBoolean(int columnIndex) / getBoolean(String columnLabel) | 获取布尔值 |
     * | getDate(int columnIndex) / getDate(String columnLabel) | 获取日期 |
     * | getTimestamp(int columnIndex) / getTimestamp(String columnLabel) | 获取时间戳 |
     * | getObject(int columnIndex) / getObject(String columnLabel) | 获取任意类型 |
     * | getMetaData() | 获取结果集元数据（列名、列数、列类型等） |
     *
     * ⚠️ 列索引从 1 开始（不是 0！），这是 JDBC 的设计惯例。
     *
     * 代码示例：
     * ResultSet rs = stmt.executeQuery("SELECT id, name, age FROM students");
     * while (rs.next()) {
     *     int id = rs.getInt("id");           // 按列名获取
     *     String name = rs.getString(2);       // 按索引获取（第2列）
     *     int age = rs.getInt("age");
     *     System.out.println(id + " " + name + " " + age);
     * }
     */

    public static void main(String[] args) {
        System.out.println("===== 14.2 JDBC 常用类和接口 =====\n");

        // 演示 JDBC 核心接口的关系和使用方式
        System.out.println("JDBC 核心接口调用链：");
        System.out.println("  DriverManager.getConnection()  →  Connection");
        System.out.println("      conn.createStatement()      →  Statement");
        System.out.println("      conn.prepareStatement(sql)  →  PreparedStatement");
        System.out.println("          stmt.executeQuery(sql)  →  ResultSet");
        System.out.println();

        // 打印各接口的核心职责
        System.out.println("各接口核心职责：");
        System.out.println("  DriverManager  - 管理数据库驱动，获取 Connection");
        System.out.println("  Connection     - 代表数据库连接，创建 Statement");
        System.out.println("  Statement      - 执行静态 SQL（不推荐，有注入风险）");
        System.out.println("  PreparedStatement - 执行预编译 SQL（推荐，防注入）");
        System.out.println("  ResultSet      - 存储查询结果，遍历数据行");
        System.out.println();

        System.out.println("Statement vs PreparedStatement：");
        System.out.println("  Statement:          \"SELECT * FROM users WHERE name = '\" + name + \"'\"");
        System.out.println("                      ↑ 字符串拼接，有 SQL 注入风险");
        System.out.println("  PreparedStatement:  \"SELECT * FROM users WHERE name = ?\"");
        System.out.println("                      ↑ 参数占位符，通过 setString() 设置，防注入");
    }
}
