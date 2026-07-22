package My_Java_Lessons.Section14.PostgreSQL_Example;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * PostgreSQL 库级操作 —— 创建/删除/列举数据库
 *
 * PostgreSQL 与 MySQL 的库操作差异：
 *   • MySQL:  SHOW DATABASES;           → PG: SELECT datname FROM pg_database;
 *   • MySQL:  USE database;             → PG: 不支持运行时切换，需重新连接
 *   • MySQL:  CREATE DATABASE IF NOT EXISTS → PG: CREATE DATABASE 不支持 IF NOT EXISTS（需手动检查）
 *
 * ⚠️ PostgreSQL 中 CREATE/DROP DATABASE 不能在事务中执行（不能在已开启的事务块内执行）
 */
public class PG_Database {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║  PostgreSQL 库级操作演示                      ║");
        System.out.println("╚══════════════════════════════════════════════╝");

        try (Connection conn = PG_Instance.getConnection();
             Statement stmt = conn.createStatement()) {

            // ── 1. 列出所有数据库 ──
            // PostgreSQL 用 pg_database 系统表代替 SHOW DATABASES
            System.out.println();
            System.out.println("── 1. 列出所有数据库 (pg_database) ──");

            ResultSet rs = stmt.executeQuery(
                    "SELECT datname, pg_encoding_to_char(encoding) AS encoding, "
                            + "datcollate AS locale "
                            + "FROM pg_database ORDER BY datname"
            );
            System.out.printf("  %-20s %-12s %-15s%n", "数据库名", "编码", "区域");
            System.out.println("  ────────────────────────────────────────────────");
            while (rs.next()) {
                System.out.printf("  %-20s %-12s %-15s%n",
                        rs.getString("datname"),
                        rs.getString("encoding"),
                        rs.getString("locale"));
            }
            rs.close();

            // ── 2. 创建数据库 ──
            System.out.println();
            System.out.println("── 2. 创建数据库: pg_demo ──");

            // PostgreSQL 不支持 IF NOT EXISTS，先检查是否存在
            rs = stmt.executeQuery(
                    "SELECT 1 FROM pg_database WHERE datname = 'pg_demo'"
            );
            if (!rs.next()) {
                stmt.executeUpdate("CREATE DATABASE pg_demo ENCODING 'UTF8'");
                System.out.println("  ✓ pg_demo 创建成功");
            } else {
                System.out.println("  ⚠ pg_demo 已存在，跳过创建");
            }
            rs.close();

            // ── 3. 验证创建结果 ──
            System.out.println();
            System.out.println("── 3. 验证创建结果 ──");

            rs = stmt.executeQuery(
                    "SELECT datname FROM pg_database WHERE datname = 'pg_demo'"
            );
            if (rs.next()) {
                System.out.println("  ✓ pg_demo 存在于 pg_database 中");
            }
            rs.close();

            // ── 4. 删除数据库 ──
            //  ⚠️ DROP DATABASE 不可逆！且不能在事务中执行
            System.out.println();
            System.out.println("── 4. 删除数据库: pg_demo ──");

            // 同样先检查是否存在
            rs = stmt.executeQuery(
                    "SELECT 1 FROM pg_database WHERE datname = 'pg_demo'"
            );
            if (rs.next()) {
                stmt.executeUpdate("DROP DATABASE pg_demo");
                System.out.println("  ✓ pg_demo 已删除");
            } else {
                System.out.println("  ⚠ pg_demo 不存在，无需删除");
            }
            rs.close();

            System.out.println();
            System.out.println("══════════════════════════════════════════════");
            System.out.println("  💡 PostgreSQL 库操作要点：");
            System.out.println("  • 不支持 IF NOT EXISTS / IF EXISTS，需先查询再操作");
            System.out.println("  • CREATE/DROP DATABASE 不能在事务块内执行");
            System.out.println("  • 不能用 USE 切换数据库，需断开重连指定新库");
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
