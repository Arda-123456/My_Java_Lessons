package My_Java_Lessons.Section14.PostgreSQL_Example;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * PostgreSQL 表级操作 —— 创建/删除/查看表结构
 *
 * PostgreSQL 与 MySQL 的表操作差异：
 *   • 自增主键：MySQL 用 AUTO_INCREMENT，PG 用 SERIAL（或 GENERATED ALWAYS AS IDENTITY）
 *   • 查看结构：MySQL 用 DESCRIBE，PG 用 information_schema.columns
 *   • 列出表：  MySQL 用 SHOW TABLES，PG 查 information_schema.tables
 *   • 表注释：  MySQL 用 COMMENT，PG 用 COMMENT ON TABLE（单独语句）
 */
public class PG_Table {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║  PostgreSQL 表级操作演示                      ║");
        System.out.println("╚══════════════════════════════════════════════╝");

        try (Connection conn = PG_Instance.getConnection();
             Statement stmt = conn.createStatement()) {

            // ── 1. 列出 public 模式下的所有表 ──
            System.out.println();
            System.out.println("── 1. 列出 public 模式的所有表 ──");

            ResultSet rs = stmt.executeQuery(
                    "SELECT table_name FROM information_schema.tables "
                            + "WHERE table_schema = 'public' ORDER BY table_name"
            );
            int count = 0;
            while (rs.next()) {
                System.out.printf("  • %s%n", rs.getString("table_name"));
                count++;
            }
            System.out.printf("  共 %d 张表%n", count);
            rs.close();

            // ── 2. 建表（PostgreSQL 风格）──
            System.out.println();
            System.out.println("── 2. 建表: students ──");

            stmt.executeUpdate("DROP TABLE IF EXISTS students");
            // SERIAL = 自增整数（PG 特有，等价于 MySQL 的 AUTO_INCREMENT）
            // PostgreSQL 10+ 推荐用：id INT GENERATED ALWAYS AS IDENTITY
            stmt.executeUpdate(
                    "CREATE TABLE students ("
                            + "  id    SERIAL PRIMARY KEY,"
                            + "  name  VARCHAR(50) NOT NULL,"
                            + "  age   INT DEFAULT 18,"
                            + "  email VARCHAR(100) UNIQUE,"
                            + "  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP"
                            + ")"
            );
            // 添加表注释（PG 用单独的 COMMENT ON 语句）
            stmt.executeUpdate("COMMENT ON TABLE students IS '学生信息表'");
            System.out.println("  ✓ students 表创建成功");

            // ── 3. 查看表结构（information_schema.columns）──
            System.out.println();
            System.out.println("── 3. 查看 students 表结构 ──");

            rs = stmt.executeQuery(
                    "SELECT column_name, data_type, is_nullable, column_default "
                            + "FROM information_schema.columns "
                            + "WHERE table_name = 'students' "
                            + "ORDER BY ordinal_position"
            );
            System.out.printf("  %-14s %-15s %-6s %-20s%n", "列名", "类型", "可空", "默认值");
            System.out.println("  ──────────────────────────────────────────────────────────────");
            while (rs.next()) {
                String def = rs.getString("column_default");
                System.out.printf("  %-14s %-15s %-6s %-20s%n",
                        rs.getString("column_name"),
                        rs.getString("data_type"),
                        rs.getString("is_nullable"),
                        def != null ? def : "NULL");
            }
            rs.close();

            // ── 4. 修改表结构 ──
            System.out.println();
            System.out.println("── 4. ALTER TABLE: 添加 phone 列 ──");
            stmt.executeUpdate("ALTER TABLE students ADD COLUMN phone VARCHAR(20)");
            System.out.println("  ✓ phone 列已添加");

            System.out.println("── 5. ALTER TABLE: 删除 phone 列 ──");
            stmt.executeUpdate("ALTER TABLE students DROP COLUMN phone");
            System.out.println("  ✓ phone 列已删除");

            // ── 5. 删表 ──
            System.out.println();
            System.out.println("── 6. 删表: students ──");
            stmt.executeUpdate("DROP TABLE IF EXISTS students");
            System.out.println("  ✓ students 表已删除");

            System.out.println();
            System.out.println("══════════════════════════════════════════════");
            System.out.println("  💡 PostgreSQL 表操作要点：");
            System.out.println("  • SERIAL = 自增主键（底层是 SEQUENCE + DEFAULT）");
            System.out.println("  • 查看结构用 information_schema.columns（无 DESCRIBE）");
            System.out.println("  • 表/列注释通过 COMMENT ON 单独设置");
            System.out.println("  • IF EXISTS / IF NOT EXISTS 支持表操作");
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
