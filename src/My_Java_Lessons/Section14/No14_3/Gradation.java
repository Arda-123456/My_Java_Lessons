package My_Java_Lessons.Section14.No14_3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Statement 静态查询 —— 数据库安全侦察视角（信息收集阶段）
 *
 * 本类模拟渗透测试 / SQL 注入后的信息收集阶段（Reconnaissance），
 * 使用 Statement 执行静态 SQL 对 information_schema 进行探测。
 *
 * 侦察流程（由浅入深）：
 *   Phase 1 - 指纹识别：获取 MySQL 版本号、当前用户、当前数据库
 *   Phase 2 - 数据库枚举：SCHEMATA → 发现所有数据库
 *   Phase 3 - 表枚举：TABLES → 发现目标库中的所有表
 *   Phase 4 - 权限探测：SCHEMA_PRIVILEGES → 查看当前用户拥有的权限
 *
 * Statement vs PreparedStatement（安全角度）：
 *   - Statement 直接拼接 SQL 字符串 → 攻击者利用此特性构造 SQL 注入
 *     例：WHERE id = ' + userInput + '  ← 如果 userInput 是 "1 OR 1=1" 就构成注入
 *   - PreparedStatement 使用 ? 占位符 → 驱动自动转义，从根本上防止注入
 *   - 参见 Prep.java 的参数化查询实现
 *
 * ⚠️ 安全提示：本代码仅用于学习 JDBC 和安全防御，未经授权对他人系统进行渗透测试是违法行为。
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
        // 第2步：建立连接（不指定具体库，便于跨库侦察）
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

            // ═══════════════════════════════════════════════════════
            //  Phase 1：指纹识别（Fingerprinting）
            // ═══════════════════════════════════════════════════════
            //  渗透第一步：了解目标的数据库版本、当前用户身份
            //  版本号决定可用的攻击手法（特定版本的漏洞利用）
            System.out.println("╔══════════════════════════════════════════════════╗");
            System.out.println("║  Phase 1: 指纹识别 (Fingerprinting)               ║");
            System.out.println("╠══════════════════════════════════════════════════╣");

            // VERSION() — 获取 MySQL 版本号
            rs = stmt.executeQuery("SELECT VERSION()");
            if (rs.next()) {
                System.out.printf("║  MySQL 版本:    %-35s     ║%n", rs.getString(1));
            }
            rs.close();

            // CURRENT_USER() — 当前连接的用户身份（含主机限制）
            rs = stmt.executeQuery("SELECT CURRENT_USER()");
            if (rs.next()) {
                System.out.printf("║  当前用户:      %-35s     ║%n", rs.getString(1));
            }
            rs.close();

            // DATABASE() — 当前默认数据库（未指定时为 NULL）
            rs = stmt.executeQuery("SELECT DATABASE()");
            if (rs.next()) {
                String db = rs.getString(1);
                System.out.printf("║  当前数据库:    %-35s     ║%n", db == null ? "(未指定)" : db);
            }
            rs.close();

            System.out.println("╚══════════════════════════════════════════════════╝");
            System.out.println();

            // ═══════════════════════════════════════════════════════
            //  Phase 2：数据库枚举（Database Enumeration）
            // ═══════════════════════════════════════════════════════
            //  查询 SCHEMATA 表：列出服务器上所有数据库
            //  攻击者借此了解目标的数据资产范围，聚焦用户库（跳过系统库）
            System.out.println("╔══════════════════════════════════════════════════╗");
            System.out.println("║  Phase 2: 数据库枚举 (information_schema.SCHEMATA) ║");
            System.out.println("╠══════════════════════════════════════════════════╣");
            System.out.printf("║  %-20s %-12s %-10s        ║%n",
                    "数据库名", "字符集", "排序规则");
            System.out.println("╠──────────────────────────────────────────────────╣");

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
                // 标记系统库 vs 用户库（攻击者聚焦用户库）
                boolean isSystem = schemaName.equals("information_schema") || schemaName.equals("mysql")
                        || schemaName.equals("performance_schema") || schemaName.equals("sys");
                String mark = isSystem ? "" : " ★";
                System.out.printf("║  %-18s %-12s %-10s %s      ║%n",
                        schemaName, charset, collation, mark);
                dbCount++;
            }

            System.out.println("╚══════════════════════════════════════════════════╝");
            System.out.printf("  共 %d 个数据库（★ = 用户库，重点关注目标）%n%n", dbCount);

            // 关闭 ResultSet，复用 Statement
            rs.close();

            // ═══════════════════════════════════════════════════════
            //  Phase 3：表枚举（Table Enumeration）
            // ═══════════════════════════════════════════════════════
            //  查询 TABLES 表：列出 test 库中的所有表
            //  攻击者在定位目标库后，会逐一枚举表名，寻找高价值表
            //  （如 users、accounts、orders、payments 等）
            System.out.println("╔══════════════════════════════════════════════════╗");
            System.out.println("║  Phase 3: 表枚举 (information_schema.TABLES)     ║");
            System.out.println("║  目标: test 数据库                               ║");
            System.out.println("╠══════════════════════════════════════════════════╣");
            System.out.printf("║  %-20s %-10s %-10s        ║%n",
                    "表名", "存储引擎", "行数(估)");
            System.out.println("╠──────────────────────────────────────────────────╣");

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
                System.out.printf("║  %-20s %-10s %-10d        ║%n",
                        tableName, engine, rows);
                tableCount++;
            }

            if (tableCount == 0) {
                System.out.println("║  （test 库中暂无用户表）                         ║");
            }

            System.out.println("╚══════════════════════════════════════════════════╝");
            System.out.printf("  共 %d 张表%n%n", tableCount);
            rs.close();

            // ═══════════════════════════════════════════════════════
            //  Phase 4：权限探测（Privilege Enumeration）
            // ═══════════════════════════════════════════════════════
            //  查询 SCHEMA_PRIVILEGES 表：查看当前用户对各库的权限
            //  攻击者借此判断自己是否能读写目标库、是否有 GRANT 权限提升其他账户
            System.out.println("╔══════════════════════════════════════════════════╗");
            System.out.println("║  Phase 4: 权限探测 (SCHEMA_PRIVILEGES)           ║");
            System.out.println("╠══════════════════════════════════════════════════╣");
            System.out.printf("║  %-25s %-10s %-6s         ║%n",
                    "用户", "数据库", "权限");
            System.out.println("╠──────────────────────────────────────────────────╣");

            rs = stmt.executeQuery(
                    "SELECT GRANTEE, TABLE_SCHEMA, PRIVILEGE_TYPE "
                            + "FROM information_schema.SCHEMA_PRIVILEGES "
                            + "ORDER BY GRANTEE, TABLE_SCHEMA"
            );

            int privCount = 0;
            while (rs.next()) {
                String grantee = rs.getString("GRANTEE");
                String schema = rs.getString("TABLE_SCHEMA");
                String privilege = rs.getString("PRIVILEGE_TYPE");
                System.out.printf("║  %-25s %-10s %-6s         ║%n",
                        grantee, schema, privilege);
                privCount++;
            }

            if (privCount == 0) {
                System.out.println("║  （无显式库级权限记录）                           ║");
            }

            System.out.println("╚══════════════════════════════════════════════════╝");
            System.out.printf("  共 %d 条权限记录%n", privCount);
            rs.close();

            // ═══════════════════════════════════════════════════════
            //  安全防御总结
            // ═══════════════════════════════════════════════════════
            System.out.println();
            System.out.println("══════════════════════════════════════════════════");
            System.out.println("  ⚠️ 从侦察结果看安全防御要点：");
            System.out.println("  1. root 账户拥有全部权限 → 应用应使用最小权限专用账户");
            System.out.println("  2. information_schema 可被任意用户查询 → 泄露数据库结构");
            System.out.println("  3. Statement 拼接 SQL 存在注入风险 → 必须改用 PreparedStatement");
            System.out.println("  4. 防御 SQL 注入最有效方式：PreparedStatement + 输入验证");
            System.out.println("══════════════════════════════════════════════════");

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
