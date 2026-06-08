package Section14.PostgreSQL_Example;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * PostgreSQL 实例级操作 —— 连接服务器、获取服务器信息
 *
 * 与 MySQL 的对比：
 *   ┌──────────────┬───────────────────────┬───────────────────────┐
 *   │ 特性          │ MySQL                 │ PostgreSQL            │
 *   ├──────────────┼───────────────────────┼───────────────────────┤
 *   │ 驱动类        │ com.mysql.cj.jdbc.    │ org.postgresql.Driver │
 *   │              │ Driver                │                       │
 *   │ URL 前缀      │ jdbc:mysql://         │ jdbc:postgresql://    │
 *   │ 默认端口      │ 3306                  │ 5432                  │
 *   │ 自增主键      │ AUTO_INCREMENT        │ SERIAL / GENERATED    │
 *   │ 字符串拼接    │ CONCAT()              │ ||                    │
 *   └──────────────┴───────────────────────┴───────────────────────┘
 *
 * 连接信息：
 *   地址：43.139.248.201:35432
 *   用户：postgres
 *   驱动：lib/postgresql-42.7.3.jar
 */
public class PG_Instance {

    // ── 连接参数 ──
    // PostgreSQL 的 JDBC URL 格式：jdbc:postgresql://host:port/database
    // 注意：PostgreSQL 连接必须指定一个数据库（默认是 postgres）
    private static final String URL = "jdbc:postgresql://43.139.248.201:35432/postgres";
    private static final String USER = "postgres";
    private static final String PASSWORD = "daSfFRbpxbSDXGJf";

    /**
     * 获取数据库连接
     *
     * @return Connection 已建立的连接对象
     * @throws ClassNotFoundException 驱动未找到
     * @throws SQLException           连接失败
     */
    public static Connection getConnection() throws ClassNotFoundException, SQLException {
        Class.forName("org.postgresql.Driver");    // 加载 PostgreSQL 驱动
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║  PostgreSQL 实例级操作演示                    ║");
        System.out.println("╚══════════════════════════════════════════════╝");

        try (Connection conn = getConnection()) {

            // ── 1. 服务器元数据 ──
            DatabaseMetaData meta = conn.getMetaData();

            System.out.println();
            System.out.println("── 1. 服务器基本信息 ──");
            System.out.printf("  数据库产品:    %s%n", meta.getDatabaseProductName());
            System.out.printf("  数据库版本:    %s%n", meta.getDatabaseProductVersion());
            System.out.printf("  JDBC 驱动:     %s%n", meta.getDriverName());
            System.out.printf("  驱动版本:      %s%n", meta.getDriverVersion());
            System.out.printf("  JDBC URL:      %s%n", meta.getURL());
            System.out.printf("  当前用户:      %s%n", meta.getUserName());

            // ── 2. 连接状态 ──
            System.out.println();
            System.out.println("── 2. 连接状态测试 ──");
            System.out.printf("  isClosed():    %s%n", conn.isClosed() ? "已关闭" : "存活中");
            System.out.printf("  isValid(5s):   %s%n", conn.isValid(5) ? "连接正常" : "连接异常");

            // ── 3. 服务器能力 ──
            System.out.println();
            System.out.println("── 3. 服务器能力 ──");
            System.out.printf("  支持事务:      %s%n", meta.supportsTransactions() ? "是" : "否");
            System.out.printf("  支持批量更新:  %s%n", meta.supportsBatchUpdates() ? "是" : "否");
            System.out.printf("  支持存储过程:  %s%n", meta.supportsStoredProcedures() ? "是" : "否");
            System.out.printf("  支持外键:      %s%n", meta.supportsIntegrityEnhancementFacility() ? "是" : "否");
            System.out.printf("  SQL 标准:      %s%n", meta.getSQLKeywords());

            System.out.println();
            System.out.println("══════════════════════════════════════════════");
            System.out.println("  💡 PostgreSQL 与 MySQL 的主要区别：");
            System.out.println("  • PostgreSQL 连接必须指定数据库名");
            System.out.println("  • 自增主键用 SERIAL 或 GENERATED ALWAYS AS IDENTITY");
            System.out.println("  • 字符串拼接用 || 而非 CONCAT()");
            System.out.println("  • 不支持 SHOW 命令，查询元数据用 SQL");
            System.out.println("══════════════════════════════════════════════");

        } catch (ClassNotFoundException e) {
            System.out.println("PostgreSQL 驱动未找到！");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("数据库操作失败！");
            e.printStackTrace();
        }
    }
}
