package Section14.No14_3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * 查询 information_schema 系统数据库示例
 *
 * information_schema 是 MySQL 的"数据字典"，存储了所有数据库、表、列等元数据。
 * 本类演示了 JDBC 完整的查询流程：
 *   1. 加载驱动 → 2. 建立连接 → 3. 创建 Statement → 4. 执行查询
 *   5. 遍历 ResultSet → 6. 关闭资源（finally 中逐一关闭）
 *
 * 查询内容：
 *   - SCHEMATA 表：列出服务器上所有数据库
 *   - TABLES  表：列出 test 数据库中的所有表
 */
public class Gradation {

    /**
     * 获取数据库连接
     *
     * @return Connection 已建立的数据库连接
     * @throws ClassNotFoundException 驱动类未找到
     * @throws SQLException           连接失败（URL/密码错误、网络不通等）
     */
    public Connection getConnection() throws ClassNotFoundException, SQLException {
        // 第1步：加载 MySQL JDBC 驱动（JDBC 4.0+ 可省略）
        Class.forName("com.mysql.cj.jdbc.Driver");
        // 第2步：通过 DriverManager 建立连接
        // information_schema 是系统库，无需指定具体数据库也可查询
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://43.139.248.201:13306/",
                "root",
                "Xatf6naxDiLdSsAb"
        );
        return con;
    }

    public static void main(String[] args) {
        Gradation gradation = new Gradation();
        Connection con = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            con = gradation.getConnection();
            stmt = con.createStatement();

            // ═══════════════════════════════════════════════
            //  查询 1：列出所有数据库（SCHEMATA 表）
            // ═══════════════════════════════════════════════
            System.out.println("╔══════════════════════════════════════════════╗");
            System.out.println("║   MySQL 数据库列表（information_schema）        ║");
            System.out.println("╠══════════════════════════════════════════════╣");
            System.out.printf("║ %-20s %-10s %-8s  ║%n",
                    "数据库名", "字符集", "排序规则");
            System.out.println("╠──────────────────────────────────────────────╣");

            rs = stmt.executeQuery(
                    "SELECT SCHEMA_NAME, DEFAULT_CHARACTER_SET_NAME, DEFAULT_COLLATION_NAME "
                            + "FROM information_schema.SCHEMATA "
                            + "ORDER BY SCHEMA_NAME"
            );

            int dbCount = 0;
            while (rs.next()) {
                String schemaName = rs.getString("SCHEMA_NAME");
                String charset = rs.getString("DEFAULT_CHARACTER_SET_NAME");
                String collation = rs.getString("DEFAULT_COLLATION_NAME");
                System.out.printf("║ %-20s %-12s %-8s     ║%n",
                        schemaName, charset, collation);
                dbCount++;
            }

            System.out.println("╚══════════════════════════════════════════════╝");
            System.out.printf("  共 %d 个数据库%n%n", dbCount);

            // 关闭第一个查询的 ResultSet，复用 Statement
            rs.close();

            // ═══════════════════════════════════════════════
            //  查询 2：列出 test 库中的所有表（TABLES 表）
            // ═══════════════════════════════════════════════
            System.out.println("╔══════════════════════════════════════════════╗");
            System.out.println("║   test 数据库表列表                             ║");
            System.out.println("╠══════════════════════════════════════════════╣");
            System.out.printf("║ %-20s %-10s %-8s     ║%n",
                    "表名", "存储引擎", "行数(估)");
            System.out.println("╠──────────────────────────────────────────────╣");

            rs = stmt.executeQuery(
                    "SELECT TABLE_NAME, ENGINE, TABLE_ROWS "
                            + "FROM information_schema.TABLES "
                            + "WHERE TABLE_SCHEMA = 'test' "
                            + "ORDER BY TABLE_NAME"
            );

            int tableCount = 0;
            while (rs.next()) {
                String tableName = rs.getString("TABLE_NAME");
                String engine = rs.getString("ENGINE");
                long rows = rs.getLong("TABLE_ROWS");    // 估算行数（非精确值）
                System.out.printf("║ %-20s %-10s %-8d     ║%n",
                        tableName, engine, rows);
                tableCount++;
            }

            if (tableCount == 0) {
                System.out.println("║ （test 库中暂无用户表）                      ║");
            }

            System.out.println("╚══════════════════════════════════════════════╝");
            System.out.printf("  共 %d 张表%n", tableCount);

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL 驱动未找到！请将 mysql-connector-j-8.x.jar 添加到 classpath");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("数据库操作失败！");
            e.printStackTrace();
        } finally {
            // ⚠️ 资源关闭顺序：ResultSet → Statement → Connection（后开先关）
            if (rs != null) {
                try { rs.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
            if (stmt != null) {
                try { stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
            if (con != null) {
                try { con.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }
}
