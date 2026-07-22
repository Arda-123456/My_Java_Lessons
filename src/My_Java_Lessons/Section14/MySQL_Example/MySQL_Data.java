package My_Java_Lessons.Section14.MySQL_Example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * MySQL 数据级操作 —— CRUD 增删改查完整演示
 *
 * 数据操作（DML）= 对表中存储的数据进行增删改查。
 * 这是日常开发中最常用的操作类型。
 *
 * 本类演示：
 *   C - INSERT   插入数据
 *   R - SELECT   查询数据（含条件查询、聚合函数）
 *   U - UPDATE   修改数据
 *   D - DELETE   删除数据
 *   T - 事务管理（commit / rollback）
 *
 * ⚠️ DML 操作默认自动提交，如需批量操作或保证一致性，应手动管理事务
 */
public class MySQL_Data {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║  MySQL 数据级操作演示 (CRUD)                  ║");
        System.out.println("║  目标：test.students                          ║");
        System.out.println("╚══════════════════════════════════════════════╝");

        try (Connection conn = MySQL_Instance.getConnection()) {
            // 建表准备环境
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("USE test");
                stmt.executeUpdate("DROP TABLE IF EXISTS students");
                stmt.executeUpdate(
                        "CREATE TABLE students ("
                                + "  id    INT AUTO_INCREMENT PRIMARY KEY,"
                                + "  name  VARCHAR(50) NOT NULL,"
                                + "  age   INT DEFAULT 18,"
                                + "  email VARCHAR(100)"
                                + ")"
                );
            }
            System.out.println("  ✓ 环境准备完成");
            System.out.println();

            // ═══════════════════════════════════════════════
            //  C - CREATE: INSERT 插入
            // ═══════════════════════════════════════════════
            System.out.println("── C: INSERT 插入 ──");

            // PreparedStatement 防 SQL 注入（? 占位符由驱动安全转义）
            String insertSql = "INSERT INTO students (name, age, email) VALUES (?, ?, ?)";
            try (PreparedStatement pst = conn.prepareStatement(insertSql)) {
                // 逐条插入（复用同一个 PreparedStatement，只改参数）
                pst.setString(1, "张三");  pst.setInt(2, 20); pst.setString(3, "zhangsan@test.com");
                pst.executeUpdate();

                pst.setString(1, "李四");  pst.setInt(2, 22); pst.setString(3, "lisi@test.com");
                pst.executeUpdate();

                pst.setString(1, "王五");  pst.setInt(2, 19); pst.setString(3, "wangwu@test.com");
                pst.executeUpdate();

                System.out.println("  ✓ 插入 3 条记录");
            }

            // 批量插入演示（addBatch + executeBatch，效率更高）
            try (PreparedStatement pst = conn.prepareStatement(insertSql)) {
                pst.setString(1, "赵六"); pst.setInt(2, 21); pst.setString(3, "zhaoliu@test.com");
                pst.addBatch();    // 加入批处理队列

                pst.setString(1, "孙七"); pst.setInt(2, 23); pst.setString(3, "sunqi@test.com");
                pst.addBatch();

                int[] results = pst.executeBatch();    // 一次性发送所有 SQL
                System.out.printf("  ✓ 批量插入 %d 条记录%n", results.length);
            }
            System.out.println();

            // ═══════════════════════════════════════════════
            //  R - READ: SELECT 查询
            // ═══════════════════════════════════════════════
            System.out.println("── R: SELECT 查询 ──");

            // 全表查询
            System.out.println("  [全表查询]");
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT * FROM students ORDER BY id")) {

                System.out.printf("  %-4s %-8s %-4s %-20s%n", "ID", "姓名", "年龄", "邮箱");
                System.out.println("  ────────────────────────────────────────────────");
                while (rs.next()) {
                    System.out.printf("  %-4d %-8s %-4d %-20s%n",
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getInt("age"),
                            rs.getString("email"));
                }
            }

            // 条件查询（PreparedStatement 动态参数）
            System.out.println();
            System.out.println("  [条件查询: age > 20]");
            String selectByAge = "SELECT * FROM students WHERE age > ? ORDER BY age";
            try (PreparedStatement pst = conn.prepareStatement(selectByAge)) {
                pst.setInt(1, 20);
                try (ResultSet rs = pst.executeQuery()) {
                    while (rs.next()) {
                        System.out.printf("    %s, %d岁%n", rs.getString("name"), rs.getInt("age"));
                    }
                }
            }

            // 聚合查询（COUNT/AVG/MAX/MIN）
            System.out.println();
            System.out.println("  [聚合统计]");
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(
                         "SELECT COUNT(*) cnt, AVG(age) avg_age, MAX(age) max_age, MIN(age) min_age "
                                 + "FROM students")) {
                if (rs.next()) {
                    System.out.printf("    总人数: %d, 平均年龄: %.1f, 最大: %d, 最小: %d%n",
                            rs.getInt("cnt"),
                            rs.getDouble("avg_age"),
                            rs.getInt("max_age"),
                            rs.getInt("min_age"));
                }
            }
            System.out.println();

            // ═══════════════════════════════════════════════
            //  U - UPDATE: 修改数据
            // ═══════════════════════════════════════════════
            System.out.println("── U: UPDATE 修改 ──");

            String updateSql = "UPDATE students SET age = ?, email = ? WHERE name = ?";
            try (PreparedStatement pst = conn.prepareStatement(updateSql)) {
                pst.setInt(1, 25);                          // 新年龄
                pst.setString(2, "zhangsan_new@test.com");  // 新邮箱
                pst.setString(3, "张三");                    // WHERE 条件
                int affected = pst.executeUpdate();
                System.out.printf("  ✓ 修改张三: 年龄→25, 邮箱→zhangsan_new@test.com (影响 %d 行)%n", affected);
            }
            System.out.println();

            // ═══════════════════════════════════════════════
            //  D - DELETE: 删除数据
            // ═══════════════════════════════════════════════
            System.out.println("── D: DELETE 删除 ──");

            String deleteSql = "DELETE FROM students WHERE name = ?";
            try (PreparedStatement pst = conn.prepareStatement(deleteSql)) {
                pst.setString(1, "孙七");
                int affected = pst.executeUpdate();
                System.out.printf("  ✓ 删除孙七 (影响 %d 行)%n", affected);
            }

            // 验证最终结果
            System.out.println();
            System.out.println("  [最终数据]");
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT * FROM students ORDER BY id")) {
                System.out.printf("  %-4s %-8s %-4s %-25s%n", "ID", "姓名", "年龄", "邮箱");
                System.out.println("  ──────────────────────────────────────────────────────");
                int remaining = 0;
                while (rs.next()) {
                    System.out.printf("  %-4d %-8s %-4d %-25s%n",
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getInt("age"),
                            rs.getString("email"));
                    remaining++;
                }
                System.out.printf("  剩余 %d 条记录%n", remaining);
            }
            System.out.println();

            // ═══════════════════════════════════════════════
            //  事务管理演示（Transaction）
            // ═══════════════════════════════════════════════
            System.out.println("── 事务管理演示 ──");

            // setAutoCommit(false)：关闭自动提交，手动控制事务
            conn.setAutoCommit(false);
            try {
                try (PreparedStatement pst = conn.prepareStatement(
                        "UPDATE students SET age = age + 1 WHERE name = ?")) {
                    pst.setString(1, "李四");
                    pst.executeUpdate();
                }
                // 模拟：如果这里出错，下面的 commit 不会执行，数据自动回滚
                conn.commit();    // 手动提交：所有操作一起生效
                System.out.println("  ✓ 事务提交: 李四年龄+1");
            } catch (SQLException e) {
                conn.rollback();    // 出错时回滚：撤销所有操作
                System.out.println("  ✗ 事务回滚: " + e.getMessage());
            } finally {
                conn.setAutoCommit(true);    // 恢复自动提交
            }

            // 清理
            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate("DROP TABLE IF EXISTS students");
            }

            System.out.println();
            System.out.println("══════════════════════════════════════════════");
            System.out.println("  💡 数据操作要点：");
            System.out.println("  • INSERT/UPDATE/DELETE 用 executeUpdate()");
            System.out.println("  • SELECT 用 executeQuery()，返回 ResultSet");
            System.out.println("  • 批量操作用 addBatch() + executeBatch()");
            System.out.println("  • 关键业务用 setAutoCommit(false) + commit/rollback");
            System.out.println("  • ⚠️ UPDATE/DELETE 必须加 WHERE 条件！否则影响全表");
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
