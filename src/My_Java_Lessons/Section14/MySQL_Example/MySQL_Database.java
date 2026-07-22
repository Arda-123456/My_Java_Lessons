package My_Java_Lessons.Section14.MySQL_Example;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * MySQL 库级操作 —— 创建/删除/列举数据库
 *
 * 数据库（Database/Schema）= MySQL 服务器中的一个命名空间，
 * 其中包含若干张表。一个服务器可以有多个数据库。
 *
 * 本类演示：
 *   1. SHOW DATABASES — 列举所有数据库
 *   2. CREATE DATABASE — 创建新数据库
 *   3. DROP DATABASE   — 删除数据库（⚠️ 不可逆！）
 *   4. USE DATABASE    — 切换当前数据库（JDBC 中通过 URL 指定）
 *
 * 对应 SQL：
 *   SHOW DATABASES;
 *   CREATE DATABASE [IF NOT EXISTS] db_name CHARACTER SET utf8mb4;
 *   DROP DATABASE [IF EXISTS] db_name;
 */
public class MySQL_Database {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║  MySQL 库级操作演示                           ║");
        System.out.println("╚══════════════════════════════════════════════╝");

        // 连接到服务器（不指定具体数据库）
        try (Connection conn = MySQL_Instance.getConnection();
             Statement stmt = conn.createStatement()) {

            // ──────────────────────────────────────────────
            //  1. SHOW DATABASES — 列出所有数据库
            // ──────────────────────────────────────────────
            System.out.println();
            System.out.println("── 1. 列出所有数据库 ──");

            ResultSet rs = stmt.executeQuery("SHOW DATABASES");
            System.out.printf("  %-25s %-12s%n", "数据库名", "说明");
            System.out.println("  ──────────────────────────────────────");
            while (rs.next()) {
                String name = rs.getString(1);
                // 标记系统库
                boolean isSystem = name.equals("information_schema") || name.equals("mysql")
                        || name.equals("performance_schema") || name.equals("sys");
                System.out.printf("  %-25s %s%n", name, isSystem ? "[系统库]" : "用户库");
            }
            rs.close();

            // ──────────────────────────────────────────────
            //  2. CREATE DATABASE — 创建演示数据库
            // ──────────────────────────────────────────────
            System.out.println();
            System.out.println("── 2. 创建数据库: jdbc_demo ──");

            // IF NOT EXISTS：如果已存在则不报错（幂等操作）
            // CHARACTER SET utf8mb4：推荐使用 utf8mb4（支持 emoji 等4字节字符）
            stmt.executeUpdate(
                    "CREATE DATABASE IF NOT EXISTS jdbc_demo "
                            + "CHARACTER SET utf8mb4 "
                            + "COLLATE utf8mb4_unicode_ci"
            );
            System.out.println("  ✓ jdbc_demo 创建成功");

            // ──────────────────────────────────────────────
            //  3. 验证创建结果
            // ──────────────────────────────────────────────
            System.out.println();
            System.out.println("── 3. 验证: jdbc_demo 是否存在 ──");

            rs = stmt.executeQuery(
                    "SELECT SCHEMA_NAME, DEFAULT_CHARACTER_SET_NAME "
                            + "FROM information_schema.SCHEMATA "
                            + "WHERE SCHEMA_NAME = 'jdbc_demo'"
            );
            if (rs.next()) {
                System.out.printf("  ✓ 找到: %s (字符集: %s)%n",
                        rs.getString("SCHEMA_NAME"),
                        rs.getString("DEFAULT_CHARACTER_SET_NAME"));
            }
            rs.close();

            // ──────────────────────────────────────────────
            //  4. DROP DATABASE — 删除演示数据库
            // ──────────────────────────────────────────────
            //  ⚠️ DROP DATABASE 是危险操作！会永久删除库中所有表和数据！
            //  生产环境中切勿随意执行，务必先备份、先确认
            System.out.println();
            System.out.println("── 4. 删除数据库: jdbc_demo ──");

            // IF EXISTS：如果不存在则不报错（幂等操作）
            stmt.executeUpdate("DROP DATABASE IF EXISTS jdbc_demo");
            System.out.println("  ✓ jdbc_demo 已删除");

            // ──────────────────────────────────────────────
            //  5. 验证删除结果
            // ──────────────────────────────────────────────
            System.out.println();
            System.out.println("── 5. 验证删除结果 ──");

            rs = stmt.executeQuery(
                    "SELECT COUNT(*) AS cnt FROM information_schema.SCHEMATA "
                            + "WHERE SCHEMA_NAME = 'jdbc_demo'"
            );
            if (rs.next()) {
                int count = rs.getInt("cnt");
                System.out.printf("  %s (查找结果: %d 条)%n",
                        count == 0 ? "✓ 已确认删除" : "✗ 仍然存在", count);
            }
            rs.close();

            System.out.println();
            System.out.println("══════════════════════════════════════════════");
            System.out.println("  💡 库级操作要点：");
            System.out.println("  • CREATE/DROP 加 IF NOT EXISTS / IF EXISTS 防止报错");
            System.out.println("  • 字符集推荐 utf8mb4（MySQL 8.0+ 默认）");
            System.out.println("  • DROP DATABASE 不可逆，生产环境慎用！");
            System.out.println("══════════════════════════════════════════════");

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL 驱动未找到！");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("数据库操作失败！");
            e.printStackTrace();
        }
    }
}
