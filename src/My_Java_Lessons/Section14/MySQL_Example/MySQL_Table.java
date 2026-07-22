package My_Java_Lessons.Section14.MySQL_Example;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * MySQL 表级操作 —— 创建/删除/查看表结构
 *
 * 表（Table）= 数据库中的二维数据结构，由行（记录）和列（字段）组成。
 * 表级操作管理表的结构（DDL），不涉及表中存储的数据。
 *
 * 本类演示：
 *   1. CREATE TABLE — 建表（含主键、自增、默认值、注释）
 *   2. SHOW TABLES  — 列出所有表
 *   3. DESCRIBE     — 查看表结构（列名、类型、约束）
 *   4. ALTER TABLE  — 修改表结构（添加/删除列）
 *   5. DROP TABLE   — 删除表
 *
 * ⚠️ 注意：JDBC 中执行 DDL 不需要 commit（DDL 自动提交）
 */
public class MySQL_Table {

    // 连接到 test 库（表操作需要指定具体数据库）
    private static final String URL = "jdbc:mysql://43.139.248.201:13306/test";

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║  MySQL 表级操作演示                           ║");
        System.out.println("║  目标数据库：test                              ║");
        System.out.println("╚══════════════════════════════════════════════╝");

        try (Connection conn = MySQL_Instance.getConnection();
             Statement stmt = conn.createStatement()) {

            // 先切到 test 库
            stmt.execute("USE test");

            // ──────────────────────────────────────────────
            //  1. CREATE TABLE — 创建学生表
            // ──────────────────────────────────────────────
            System.out.println();
            System.out.println("── 1. 建表: students ──");

            // DROP IF EXISTS 确保干净开始
            stmt.executeUpdate("DROP TABLE IF EXISTS students");

            // CREATE TABLE 详解：
            //   id        — 自增主键（每插入一条自动+1）
            //   name      — 姓名，NOT NULL 不允许为空
            //   age       — 年龄，DEFAULT 18 默认值
            //   email     — 邮箱，UNIQUE 唯一约束
            //   created_at— 创建时间，默认当前时间
            //   COMMENT   — 表注释（方便后续理解表用途）
            stmt.executeUpdate(
                    "CREATE TABLE students ("
                            + "  id         INT AUTO_INCREMENT PRIMARY KEY COMMENT '学号',"
                            + "  name       VARCHAR(50) NOT NULL COMMENT '姓名',"
                            + "  age        INT DEFAULT 18 COMMENT '年龄',"
                            + "  email      VARCHAR(100) UNIQUE COMMENT '邮箱',"
                            + "  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'"
                            + ") COMMENT '学生信息表'"
            );
            System.out.println("  ✓ students 表创建成功");

            // ──────────────────────────────────────────────
            //  2. SHOW TABLES — 列出当前库的所有表
            // ──────────────────────────────────────────────
            System.out.println();
            System.out.println("── 2. 列出 test 库的所有表 ──");

            ResultSet rs = stmt.executeQuery("SHOW TABLES");
            System.out.println("  ──────────────────────────────");
            int tableCount = 0;
            while (rs.next()) {
                System.out.printf("  • %s%n", rs.getString(1));
                tableCount++;
            }
            System.out.printf("  共 %d 张表%n", tableCount);
            rs.close();

            // ──────────────────────────────────────────────
            //  3. DESCRIBE — 查看表结构
            // ──────────────────────────────────────────────
            System.out.println();
            System.out.println("── 3. 查看 students 表结构 ──");

            rs = stmt.executeQuery("DESCRIBE students");
            System.out.printf("  %-12s %-15s %-6s %-8s %-10s%n",
                    "列名", "类型", "可空", "键", "默认值");
            System.out.println("  ────────────────────────────────────────────────────────");
            while (rs.next()) {
                System.out.printf("  %-12s %-15s %-6s %-8s %-10s%n",
                        rs.getString("Field"),        // 列名
                        rs.getString("Type"),         // 类型
                        rs.getString("Null"),         // YES/NO
                        rs.getString("Key"),          // PRI/UNI/MUL/空
                        rs.getString("Default"));     // 默认值
            }
            rs.close();

            // ──────────────────────────────────────────────
            //  4. ALTER TABLE — 修改表结构
            // ──────────────────────────────────────────────
            System.out.println();
            System.out.println("── 4. ALTER TABLE: 添加 phone 列 ──");

            // ADD COLUMN：在表中新增一列
            stmt.executeUpdate(
                    "ALTER TABLE students ADD COLUMN phone VARCHAR(20) COMMENT '手机号' AFTER email"
            );
            System.out.println("  ✓ phone 列已添加到 email 之后");

            System.out.println();
            System.out.println("── 5. ALTER TABLE: 删除 phone 列 ──");

            // DROP COLUMN：从表中删除一列（⚠️ 不可逆，该列数据全部丢失）
            stmt.executeUpdate("ALTER TABLE students DROP COLUMN phone");
            System.out.println("  ✓ phone 列已删除");

            // ──────────────────────────────────────────────
            //  5. DROP TABLE — 删除表
            // ──────────────────────────────────────────────
            //  ⚠️ DROP TABLE 会永久删除表结构和所有数据！
            System.out.println();
            System.out.println("── 6. 删表: students ──");

            stmt.executeUpdate("DROP TABLE IF EXISTS students");
            System.out.println("  ✓ students 表已删除");

            System.out.println();
            System.out.println("══════════════════════════════════════════════");
            System.out.println("  💡 表级操作要点：");
            System.out.println("  • DDL（CREATE/ALTER/DROP）在 MySQL 中自动提交，无法回滚");
            System.out.println("  • ALTER TABLE ADD/DROP 修改结构需谨慎，可能丢失数据");
            System.out.println("  • 建表时加 COMMENT 是好习惯，方便团队协作");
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
