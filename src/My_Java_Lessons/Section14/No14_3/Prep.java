package My_Java_Lessons.Section14.No14_3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * PreparedStatement 动态参数化查询 —— 数据库安全侦察视角
 *
 * 本类模拟渗透测试 / SQL 注入后的信息收集阶段（Reconnaissance），
 * 使用 PreparedStatement 的参数化查询动态探测数据库结构。
 *
 * 侦察流程（由浅入深）：
 *   Phase 1 - 数据库枚举：SCHEMATA → 发现所有数据库
 *   Phase 2 - 表结构枚举：COLUMNS  → 发现指定库的所有表和列
 *   Phase 3 - 敏感字段探测：COLUMNS → 搜索含 password/email/secret 等关键字的列
 *
 * PreparedStatement vs Statement：
 *   - PreparedStatement 使用 ? 占位符，参数由驱动安全转义，防止 SQL 注入
 *   - 本示例演示：同样的侦察目标，用参数化方式实现动态查询
 *   - ⚠️ 实际渗透中攻击者使用字符串拼接（Statement），防御者用 PreparedStatement
 *
 * ⚠️ 安全提示：本代码仅用于学习 JDBC 和安全防御，未经授权对他人系统进行渗透测试是违法行为。
 */
public class Prep {

    /**
     * 获取数据库连接
     *
     * @return Connection 已建立的数据库连接
     * @throws ClassNotFoundException 驱动类未找到
     * @throws SQLException           连接失败
     */
    public Connection getConnection() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        // 不指定具体数据库，便于跨库侦察
        return DriverManager.getConnection(
                "jdbc:mysql://43.139.248.201:13306/",
                "root",
                "Xatf6naxDiLdSsAb"
        );
    }

    /**
     * Phase 2：枚举指定数据库的所有表及其列信息
     *
     * 使用 PreparedStatement 动态传入数据库名参数（? 占位符），
     * 攻击者在获取数据库列表后，会对每个库逐一执行此查询以摸清数据结构。
     *
     * @param conn       数据库连接
     * @param schemaName 目标数据库名（动态参数）
     */
    private static void enumerateColumns(Connection conn, String schemaName) throws SQLException {
        // PreparedStatement 的 ? 占位符：参数由驱动安全转义
        // SQL: SELECT TABLE_NAME, COLUMN_NAME, DATA_TYPE, COLUMN_KEY
        //      FROM information_schema.COLUMNS
        //      WHERE TABLE_SCHEMA = ? ORDER BY TABLE_NAME, ORDINAL_POSITION
        String sql = "SELECT TABLE_NAME, COLUMN_NAME, DATA_TYPE, COLUMN_KEY "
                + "FROM information_schema.COLUMNS "
                + "WHERE TABLE_SCHEMA = ? "
                + "ORDER BY TABLE_NAME, ORDINAL_POSITION";

        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            // 设置参数：第1个 ? 替换为目标数据库名
            pst.setString(1, schemaName);

            try (ResultSet rs = pst.executeQuery()) {
                String currentTable = "";
                while (rs.next()) {
                    String tableName = rs.getString("TABLE_NAME");
                    String columnName = rs.getString("COLUMN_NAME");
                    String dataType = rs.getString("DATA_TYPE");
                    String columnKey = rs.getString("COLUMN_KEY");    // PRI=主键, UNI=唯一索引, MUL=索引

                    // 新表开始时分隔显示
                    if (!tableName.equals(currentTable)) {
                        if (!currentTable.isEmpty()) {
                            System.out.println("  │");
                        }
                        currentTable = tableName;
                        // 主键标记 *PRI，唯一索引标记 UNI
                        String keyMark = columnKey.equals("PRI") ? " [PK]" :
                                columnKey.equals("UNI") ? " [UNI]" : "";
                        System.out.printf("  ├─ 表: %s%n", tableName);
                        System.out.printf("  │   %-25s %-15s %s%n", columnName, dataType, keyMark);
                    } else {
                        String keyMark = columnKey.equals("PRI") ? " [PK]" :
                                columnKey.equals("UNI") ? " [UNI]" : "";
                        System.out.printf("  │   %-25s %-15s %s%n", columnName, dataType, keyMark);
                    }
                }
            }
        }
    }

    /**
     * Phase 3：敏感字段探测 —— 搜索可能包含敏感数据的列
     *
     * 使用 PreparedStatement 动态传入关键字参数，搜索列名中包含
     * password / pass / secret / key / token / email / credit 等敏感词的列。
     * 这是渗透测试中最关键的侦察步骤 —— 定位高价值目标。
     *
     * @param conn    数据库连接
     * @param keyword 搜索关键字（动态参数，用 LIKE ? 模糊匹配）
     */
    private static void huntSensitiveColumns(Connection conn, String keyword) throws SQLException {
        // LIKE ? 模糊匹配：驱动会自动拼接 %keyword% 并转义
        String sql = "SELECT TABLE_SCHEMA, TABLE_NAME, COLUMN_NAME, DATA_TYPE "
                + "FROM information_schema.COLUMNS "
                + "WHERE COLUMN_NAME LIKE ? "
                + "AND TABLE_SCHEMA NOT IN ('information_schema', 'mysql', 'performance_schema', 'sys') "
                + "ORDER BY TABLE_SCHEMA, TABLE_NAME";

        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            // 拼接 LIKE 模式：%keyword%
            pst.setString(1, "%" + keyword + "%");

            try (ResultSet rs = pst.executeQuery()) {
                int count = 0;
                while (rs.next()) {
                    String schema = rs.getString("TABLE_SCHEMA");
                    String table = rs.getString("TABLE_NAME");
                    String column = rs.getString("COLUMN_NAME");
                    String type = rs.getString("DATA_TYPE");
                    System.out.printf("    [!] %s.%s.%-20s (%s)%n", schema, table, column, type);
                    count++;
                }
                if (count == 0) {
                    System.out.println("    (未发现匹配列)");
                }
            }
        }
    }

    public static void main(String[] args) {
        Prep prep = new Prep();

        try (Connection conn = prep.getConnection()) {

            // ═══════════════════════════════════════════════════════
            //  Phase 1：数据库枚举（Reconnaissance - 摸底）
            // ═══════════════════════════════════════════════════════
            //  攻击者第一步：了解目标服务器上有哪些数据库
            System.out.println("╔══════════════════════════════════════════════════╗");
            System.out.println("║  Phase 1: 数据库枚举 (SCHEMATA)                  ║");
            System.out.println("╠══════════════════════════════════════════════════╣");
            System.out.printf("║  %-20s %-12s %-10s        ║%n",
                    "数据库名", "字符集", "排序规则");
            System.out.println("╠──────────────────────────────────────────────────╣");

            // PreparedStatement 参数化查询（此处无需参数，但保持统一风格）
            String sql1 = "SELECT SCHEMA_NAME, DEFAULT_CHARACTER_SET_NAME, DEFAULT_COLLATION_NAME "
                    + "FROM information_schema.SCHEMATA ORDER BY SCHEMA_NAME";
            try (PreparedStatement pst = conn.prepareStatement(sql1);
                 ResultSet rs = pst.executeQuery()) {

                int dbCount = 0;
                while (rs.next()) {
                    String name = rs.getString("SCHEMA_NAME");
                    String charset = rs.getString("DEFAULT_CHARACTER_SET_NAME");
                    String collation = rs.getString("DEFAULT_COLLATION_NAME");
                    // 标记系统库（攻击者通常跳过系统库，聚焦用户库）
                    boolean isSystem = name.equals("information_schema") || name.equals("mysql")
                            || name.equals("performance_schema") || name.equals("sys");
                    String mark = isSystem ? " [系统库]" : " ★ 用户库";
                    System.out.printf("║  %-18s %-12s %-10s %s  ║%n",
                            name, charset, collation, mark);
                    dbCount++;
                }
                System.out.println("╚══════════════════════════════════════════════════╝");
                System.out.printf("  共 %d 个数据库（含系统库）%n%n", dbCount);
            }

            // ═══════════════════════════════════════════════════════
            //  Phase 2：表结构枚举（深入侦察 - 摸清数据结构）
            // ═══════════════════════════════════════════════════════
            //  对 test 库执行列枚举，了解表和字段结构
            System.out.println("╔══════════════════════════════════════════════════╗");
            System.out.println("║  Phase 2: 表结构枚举 (COLUMNS) - 目标: test 库   ║");
            System.out.println("╠══════════════════════════════════════════════════╣");

            enumerateColumns(conn, "test");

            System.out.println("╚══════════════════════════════════════════════════╝");
            System.out.println();

            // ═══════════════════════════════════════════════════════
            //  Phase 3：敏感字段探测（高价值目标定位）
            // ═══════════════════════════════════════════════════════
            //  搜索可能包含敏感数据的列（密码、邮箱、密钥等）
            System.out.println("╔══════════════════════════════════════════════════╗");
            System.out.println("║  Phase 3: 敏感字段探测 (LIKE 模糊搜索)           ║");
            System.out.println("╠══════════════════════════════════════════════════╣");

            // 逐一搜索常见敏感关键字
            String[] sensitiveKeywords = {"pass", "secret", "key", "token", "email", "credit", "phone"};
            for (String keyword : sensitiveKeywords) {
                System.out.printf("  🔍 搜索列名含 \"%s\":%n", keyword);
                huntSensitiveColumns(conn, keyword);
            }

            System.out.println("╚══════════════════════════════════════════════════╝");
            System.out.println();

            // ═══════════════════════════════════════════════════════
            //  总结：安全防御建议
            // ═══════════════════════════════════════════════════════
            System.out.println("══════════════════════════════════════════════════");
            System.out.println("  ⚠️ 安全防御建议：");
            System.out.println("  1. 最小权限原则：应用账户不要授予 information_schema 的访问权限");
            System.out.println("  2. 使用 PreparedStatement 防止 SQL 注入（参数化查询）");
            System.out.println("  3. 敏感字段加密存储（如密码使用 bcrypt，不要明文）");
            System.out.println("  4. 数据库账户权限隔离，避免一个账户访问所有库");
            System.out.println("══════════════════════════════════════════════════");

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL 驱动未找到！请将 mysql-connector-j-8.x.jar 添加到 classpath");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("数据库操作失败！");
            e.printStackTrace();
        }
        // try-with-resources 会自动关闭 Connection，无需手动 finally
    }
}
