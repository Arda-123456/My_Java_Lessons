package My_Java_Lessons.Section14.PostgreSQL_Example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * PostgreSQL 数据级操作 —— CRUD 增删改查完整演示
 *
 * PostgreSQL 与 MySQL 的 CRUD 差异：
 *   • INSERT 返回自增 ID：MySQL 用 getGeneratedKeys()，PG 用 RETURNING id
 *   • 字符串拼接：MySQL 用 CONCAT()，PG 用 ||
 *   • 分页：MySQL 用 LIMIT/OFFSET（两者都支持）
 *   • UPSERT：MySQL 用 ON DUPLICATE KEY UPDATE，PG 用 ON CONFLICT DO UPDATE
 */
public class PG_Data {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║  PostgreSQL 数据级操作演示 (CRUD)             ║");
        System.out.println("╚══════════════════════════════════════════════╝");

        try (Connection conn = PG_Instance.getConnection()) {
            // 建表
            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate("DROP TABLE IF EXISTS students");
                stmt.executeUpdate(
                        "CREATE TABLE students ("
                                + "  id    SERIAL PRIMARY KEY,"
                                + "  name  VARCHAR(50) NOT NULL,"
                                + "  age   INT DEFAULT 18,"
                                + "  email VARCHAR(100)"
                                + ")"
                );
            }
            System.out.println("  ✓ 环境准备完成");
            System.out.println();

            // ── INSERT ──
            System.out.println("── C: INSERT 插入 ──");
            // PG 特性：RETURNING 可以直接获取插入后的自增 ID
            String insertSql = "INSERT INTO students (name, age, email) VALUES (?, ?, ?) RETURNING id";
            try (PreparedStatement pst = conn.prepareStatement(insertSql)) {
                String[][] data = {
                        {"张三", "20", "zhangsan@test.com"},
                        {"李四", "22", "lisi@test.com"},
                        {"王五", "19", "wangwu@test.com"}
                };
                for (String[] row : data) {
                    pst.setString(1, row[0]);
                    pst.setInt(2, Integer.parseInt(row[1]));
                    pst.setString(3, row[2]);
                    ResultSet rs = pst.executeQuery();    // 注意：用 executeQuery 而非 executeUpdate
                    if (rs.next()) {
                        System.out.printf("  ✓ 插入 %s, 自动生成 id=%d%n", row[0], rs.getInt("id"));
                    }
                    rs.close();
                }
            }
            System.out.println();

            // ── SELECT ──
            System.out.println("── R: SELECT 查询 ──");
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT * FROM students ORDER BY id")) {
                System.out.printf("  %-4s %-8s %-4s %-20s%n", "ID", "姓名", "年龄", "邮箱");
                System.out.println("  ────────────────────────────────────────────────");
                while (rs.next()) {
                    System.out.printf("  %-4d %-8s %-4d %-20s%n",
                            rs.getInt("id"), rs.getString("name"),
                            rs.getInt("age"), rs.getString("email"));
                }
            }
            System.out.println();

            // ── UPDATE ──
            System.out.println("── U: UPDATE 修改 ──");
            try (PreparedStatement pst = conn.prepareStatement(
                    "UPDATE students SET age = ? WHERE name = ?")) {
                pst.setInt(1, 25);
                pst.setString(2, "张三");
                int affected = pst.executeUpdate();
                System.out.printf("  ✓ 张三年龄→25 (影响 %d 行)%n", affected);
            }
            System.out.println();

            // ── DELETE ──
            System.out.println("── D: DELETE 删除 ──");
            try (PreparedStatement pst = conn.prepareStatement(
                    "DELETE FROM students WHERE name = ?")) {
                pst.setString(1, "王五");
                int affected = pst.executeUpdate();
                System.out.printf("  ✓ 删除王五 (影响 %d 行)%n", affected);
            }

            // 验证
            System.out.println();
            System.out.println("  [最终数据]");
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT * FROM students ORDER BY id")) {
                while (rs.next()) {
                    System.out.printf("    %d. %s, %d岁, %s%n",
                            rs.getInt("id"), rs.getString("name"),
                            rs.getInt("age"), rs.getString("email"));
                }
            }

            // 清理
            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate("DROP TABLE IF EXISTS students");
            }

            System.out.println();
            System.out.println("══════════════════════════════════════════════");
            System.out.println("  💡 PostgreSQL CRUD 与 MySQL 的差异：");
            System.out.println("  • RETURNING 子句可直接获取插入/更新后的值（无需 getGeneratedKeys）");
            System.out.println("  • UPSERT 语法：INSERT ... ON CONFLICT (col) DO UPDATE SET ...");
            System.out.println("  • 事务默认需手动 COMMIT（JDBC 中 setAutoCommit 控制）");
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
