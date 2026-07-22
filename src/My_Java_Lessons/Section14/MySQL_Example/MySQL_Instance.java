package My_Java_Lessons.Section14.MySQL_Example;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * MySQL 实例级操作 —— 连接服务器、获取服务器信息
 *
 * 实例（Instance）= 一台正在运行的 MySQL 服务器进程。
 * 实例级操作不针对任何具体的数据库或表，而是与服务器本身交互。
 *
 * 本类演示：
 *   1. 建立/关闭连接
 *   2. 获取服务器版本、主机名、端口等信息（DatabaseMetaData）
 *   3. 测试连接是否存活
 *   4. 查看服务器运行时变量
 *
 * 连接信息：
 *   地址：43.139.248.201:13306
 *   用户：root
 *   驱动：lib/mysql-connector-j-8.4.0.jar
 */
public class MySQL_Instance {

    // ── 连接参数（集中管理，方便修改） ──
    private static final String URL = "jdbc:mysql://43.139.248.201:13306/";
    private static final String USER = "root";
    private static final String PASSWORD = "Xatf6naxDiLdSsAb";

    /**
     * 获取数据库连接
     *
     * @return Connection 已建立的连接对象
     * @throws ClassNotFoundException 驱动未找到
     * @throws SQLException           连接失败
     */
    public static Connection getConnection() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");    // 加载驱动
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║  MySQL 实例级操作演示                         ║");
        System.out.println("╚══════════════════════════════════════════════╝");

        // try-with-resources：Connection 使用完毕自动关闭
        try (Connection conn = getConnection()) {

            // ──────────────────────────────────────────────
            //  1. 获取服务器元数据（DatabaseMetaData）
            // ──────────────────────────────────────────────
            // DatabaseMetaData 是 JDBC 提供的"数据库说明书"接口
            // 可以获取服务器版本、支持的 SQL 语法、限制等
            DatabaseMetaData meta = conn.getMetaData();

            System.out.println();
            System.out.println("── 1. 服务器基本信息 ──");
            System.out.printf("  数据库产品:    %s%n", meta.getDatabaseProductName());
            System.out.printf("  数据库版本:    %s%n", meta.getDatabaseProductVersion());
            System.out.printf("  JDBC 驱动:     %s%n", meta.getDriverName());
            System.out.printf("  驱动版本:      %s%n", meta.getDriverVersion());
            System.out.printf("  JDBC URL:      %s%n", meta.getURL());
            System.out.printf("  当前用户:      %s%n", meta.getUserName());
            System.out.printf("  是否只读:      %s%n", meta.isReadOnly() ? "是" : "否");

            // ──────────────────────────────────────────────
            //  2. 测试连接存活（isClosed / isValid）
            // ──────────────────────────────────────────────
            System.out.println();
            System.out.println("── 2. 连接状态测试 ──");

            // isClosed()：检查连接是否已被程序关闭
            System.out.printf("  isClosed():    %s%n", conn.isClosed() ? "已关闭" : "存活中");

            // isValid(timeout)：发送一个轻量级查询测试连接是否真正可用
            // 参数是超时秒数，超时返回 false
            boolean alive = conn.isValid(5);    // 5秒超时
            System.out.printf("  isValid(5s):   %s%n", alive ? "连接正常" : "连接异常");

            // ──────────────────────────────────────────────
            //  3. 服务器能力检查
            // ──────────────────────────────────────────────
            System.out.println();
            System.out.println("── 3. 服务器能力检查 ──");
            System.out.printf("  支持事务:          %s%n", meta.supportsTransactions() ? "是" : "否");
            System.out.printf("  支持批量更新:      %s%n", meta.supportsBatchUpdates() ? "是" : "否");
            System.out.printf("  支持存储过程:      %s%n", meta.supportsStoredProcedures() ? "是" : "否");
            System.out.printf("  支持外键:          %s%n", meta.supportsIntegrityEnhancementFacility() ? "是" : "否");
            System.out.printf("  最大连接数:        %d%n", meta.getMaxConnections());
            System.out.printf("  最大列数/表:       %d%n", meta.getMaxColumnsInTable());

            // ──────────────────────────────────────────────
            //  4. 获取 SQL 类型映射（了解数据库支持哪些数据类型）
            // ──────────────────────────────────────────────
            System.out.println();
            System.out.println("── 4. 部分 SQL 数据类型 ──");
            System.out.printf("  %-15s %-10s%n", "类型名", "精度");
            System.out.println("  ─────────────────────────");
            try (ResultSet types = meta.getTypeInfo()) {
                int count = 0;
                while (types.next() && count < 8) {
                    System.out.printf("  %-15s %-10d%n",
                            types.getString("TYPE_NAME"),
                            types.getInt("PRECISION"));
                    count++;
                }
                if (count >= 8) System.out.println("  ... (更多类型省略)");
            }

            System.out.println();
            System.out.println("══════════════════════════════════════════════");
            System.out.println("  💡 实例级操作不涉及具体数据库内容，");
            System.out.println("     主要用于运维监控、连接管理和能力探测。");
            System.out.println("══════════════════════════════════════════════");

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL 驱动未找到！请将 mysql-connector-j-8.x.jar 添加到 classpath");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("数据库操作失败！");
            e.printStackTrace();
        }
    }
}
