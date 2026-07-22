package My_Java_Lessons.Section14.No14_3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * JDBC CRUD 增删改查完整演示
 *
 * 本类在 test 库的 crud_demo 表上演示完整的数据库操作四步曲：
 *   C - Create（INSERT 插入）
 *   R - Read  （SELECT 查询）
 *   U - Update（UPDATE 修改）
 *   D - Delete（DELETE 删除）
 *
 * 同时演示了 Statement 与 PreparedStatement 的使用场景：
 *   - DDL（建表/删表）用 Statement（无需参数）
 *   - DML（增删改查）用 PreparedStatement（参数化，防 SQL 注入）
 *
 * 原教材代码中常见的 Bug 总结（已在本文件中修复）：
 *   1. rs.getString() 在 rs.next() 之前调用 → 游标在首行之前，抛异常
 *   2. Statement 类型变量赋值 PreparedStatement → 无法调用 setString()
 *   3. "UPDATE INTO ... VALUES" → SQL 语法错误，正确写法是 "UPDATE ... SET ... WHERE"
 *   4. "SELECT FROM" → 缺少列名，正确写法是 "SELECT * FROM" 或列出列名
 *   5. 第二个 while(rs.next()) 仍用旧 ResultSet → 需先 executeQuery() 获取新的 rs
 *   6. catch (Exception e) → 应使用 ClassNotFoundException / SQLException 具体类型
 *   7. 缺少 Class.forName() → 驱动未加载
 *   8. 连接未关闭 → MySQL 驱动的非守护线程阻止 JVM 退出
 */
public class Renewal {

    /**
     * 获取数据库连接
     *
     * @return Connection 已建立的数据库连接
     * @throws ClassNotFoundException 驱动类未找到
     * @throws SQLException           连接失败
     */
    public Connection getConnection() throws ClassNotFoundException, SQLException {
        // 第1步：加载驱动（JDBC 4.0+ 可省略，但保留以明确意图）
        Class.forName("com.mysql.cj.jdbc.Driver");
        // 第2步：建立连接（直接指定 test 库）
        return DriverManager.getConnection(
                "jdbc:mysql://43.139.248.201:13306/test",
                "root",
                "Xatf6naxDiLdSsAb"
        );
    }

    /**
     * 打印表格标题
     */
    private static void printTableHeader() {
        System.out.println("  ┌────────┬────────────────┬────────────────┐");
        System.out.printf("  │ %-6s │ %-14s │ %-14s │%n", "ID", "名称", "描述");
        System.out.println("  ├────────┼────────────────┼────────────────┤");
    }

    /**
     * 打印表格底边
     */
    private static void printTableFooter() {
        System.out.println("  └────────┴────────────────┴────────────────┘");
    }

    /**
     * 打印一行数据
     */
    private static void printTableRow(int id, String name, String desc) {
        System.out.printf("  │ %-6d │ %-14s │ %-14s │%n", id, name, desc);
    }

    public static void main(String[] args) {
        Renewal renewal = new Renewal();

        // try-with-resources：自动关闭 Connection，防止 JVM 无法退出
        try (Connection conn = renewal.getConnection()) {

            System.out.println("╔══════════════════════════════════════════════╗");
            System.out.println("║  JDBC CRUD 增删改查完整演示                    ║");
            System.out.println("║  目标：test.crud_demo                         ║");
            System.out.println("╚══════════════════════════════════════════════╝");
            System.out.println();

            // ═══════════════════════════════════════════════
            //  准备阶段：创建演示表（DDL 用 Statement）
            // ═══════════════════════════════════════════════
            System.out.println("── 准备：创建 crud_demo 表 ──");

            // DDL 不需要参数，用 Statement 即可
            try (Statement stmt = conn.createStatement()) {
                // 先删除旧表（如果存在），确保每次运行结果一致
                stmt.executeUpdate("DROP TABLE IF EXISTS crud_demo");

                // 建表：id 自增主键 + name + description
                stmt.executeUpdate(
                        "CREATE TABLE crud_demo ("
                                + "  id          INT AUTO_INCREMENT PRIMARY KEY,"
                                + "  name        VARCHAR(50) NOT NULL,"
                                + "  description VARCHAR(100)"
                                + ")"
                );
                System.out.println("  ✓ 表 crud_demo 创建成功");
            } catch (SQLException e) {
                System.out.println("  ✗ 建表失败");
                e.printStackTrace();
                return;
            }
            System.out.println();

            // ═══════════════════════════════════════════════
            //  C - CREATE：INSERT 插入数据
            // ═══════════════════════════════════════════════
            System.out.println("── Phase 1: INSERT 插入（PreparedStatement）──");

            // ⚠️ 使用 PreparedStatement + ? 占位符，防止 SQL 注入
            //    原教材 Bug：将 PreparedStatement 赋值给 Statement 变量 → 无法调用 setString()
            String insertSql = "INSERT INTO crud_demo (name, description) VALUES (?, ?)";
            try (PreparedStatement pst = conn.prepareStatement(insertSql)) {
                // 插入第1条
                pst.setString(1, "Java");
                pst.setString(2, "面向对象编程语言");
                pst.executeUpdate();

                // 插入第2条
                pst.setString(1, "MySQL");
                pst.setString(2, "关系型数据库");
                pst.executeUpdate();

                // 插入第3条
                pst.setString(1, "JDBC");
                pst.setString(2, "Java数据库连接API");
                pst.executeUpdate();

                System.out.println("  ✓ 成功插入 3 条记录");
            } catch (SQLException e) {
                System.out.println("  ✗ 插入失败");
                e.printStackTrace();
            }
            System.out.println();

            // ═══════════════════════════════════════════════
            //  R - READ：SELECT 查询数据
            // ═══════════════════════════════════════════════
            System.out.println("── Phase 2: SELECT 查询 ──");

            // 查询全部数据
            String selectSql = "SELECT * FROM crud_demo ORDER BY id";
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(selectSql)) {

                printTableHeader();
                int count = 0;
                // ⚠️ 必须调用 rs.next() 将游标移到第一行后才能读取数据
                //    原教材 Bug：在 rs.next() 之前就调用了 rs.getString() → 抛异常
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    String desc = rs.getString("description");
                    printTableRow(id, name, desc);
                    count++;
                }
                printTableFooter();
                System.out.printf("  共 %d 条记录%n", count);
            } catch (SQLException e) {
                System.out.println("  ✗ 查询失败");
                e.printStackTrace();
            }
            System.out.println();

            // ═══════════════════════════════════════════════
            //  U - UPDATE：UPDATE 修改数据
            // ═══════════════════════════════════════════════
            System.out.println("── Phase 3: UPDATE 修改 ──");

            // ⚠️ UPDATE 语法是 "UPDATE 表 SET 列=值 WHERE 条件"
            //    原教材 Bug："UPDATE INTO ... VALUES" → 这是 INSERT 语法，UPDATE 不存在 INTO
            String updateSql = "UPDATE crud_demo SET description = ? WHERE name = ?";
            try (PreparedStatement pst = conn.prepareStatement(updateSql)) {
                pst.setString(1, "跨平台数据库连接标准");    // 新 description
                pst.setString(2, "JDBC");                     // WHERE 条件
                int affectedRows = pst.executeUpdate();       // executeUpdate 返回受影响行数
                System.out.printf("  ✓ 修改成功，影响 %d 行%n", affectedRows);
            } catch (SQLException e) {
                System.out.println("  ✗ 修改失败");
                e.printStackTrace();
            }

            // 查询验证修改结果
            // ⚠️ 原教材 Bug：用旧的 ResultSet 遍历，没有重新 executeQuery()
            //    正确做法：创建新的 Statement + ResultSet 来执行新查询
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(selectSql)) {

                printTableHeader();
                while (rs.next()) {
                    printTableRow(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("description")
                    );
                }
                printTableFooter();
                System.out.println("  ↑ JDBC 的 description 已被更新");
            } catch (SQLException e) {
                System.out.println("  ✗ 验证查询失败");
                e.printStackTrace();
            }
            System.out.println();

            // ═══════════════════════════════════════════════
            //  D - DELETE：DELETE 删除数据
            // ═══════════════════════════════════════════════
            System.out.println("── Phase 4: DELETE 删除 ──");

            String deleteSql = "DELETE FROM crud_demo WHERE name = ?";
            try (PreparedStatement pst = conn.prepareStatement(deleteSql)) {
                pst.setString(1, "MySQL");                    // 删除 name='MySQL' 的行
                int affectedRows = pst.executeUpdate();
                System.out.printf("  ✓ 删除成功，影响 %d 行%n", affectedRows);
            } catch (SQLException e) {
                System.out.println("  ✗ 删除失败");
                e.printStackTrace();
            }

            // 查询验证删除结果
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(selectSql)) {

                printTableHeader();
                int remaining = 0;
                while (rs.next()) {
                    printTableRow(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("description")
                    );
                    remaining++;
                }
                printTableFooter();
                System.out.printf("  剩余 %d 条记录（MySQL 已被删除）%n", remaining);
            } catch (SQLException e) {
                System.out.println("  ✗ 验证查询失败");
                e.printStackTrace();
            }
            System.out.println();

            // ═══════════════════════════════════════════════
            //  收尾：清理演示表
            // ═══════════════════════════════════════════════
            System.out.println("── 收尾：删除 crud_demo 表 ──");
            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate("DROP TABLE IF EXISTS crud_demo");
                System.out.println("  ✓ 表已清理");
            } catch (SQLException e) {
                System.out.println("  ✗ 清理失败");
                e.printStackTrace();
            }

            // ═══════════════════════════════════════════════
            //  总结：CRUD 操作速查
            // ═══════════════════════════════════════════════
            System.out.println();
            System.out.println("══════════════════════════════════════════════");
            System.out.println("  JDBC CRUD 速查：");
            System.out.println("  ┌──────────┬─────────────────────────────────┐");
            System.out.println("  │ 操作     │ 关键方法                        │");
            System.out.println("  ├──────────┼─────────────────────────────────┤");
            System.out.println("  │ INSERT   │ pst.executeUpdate()             │");
            System.out.println("  │ SELECT   │ stmt.executeQuery() → ResultSet │");
            System.out.println("  │ UPDATE   │ pst.executeUpdate() → 受影响行数│");
            System.out.println("  │ DELETE   │ pst.executeUpdate() → 受影响行数│");
            System.out.println("  └──────────┴─────────────────────────────────┘");
            System.out.println("  ⚠️ executeUpdate() 用于 INSERT/UPDATE/DELETE（无返回结果集）");
            System.out.println("  ⚠️ executeQuery()  仅用于 SELECT（返回 ResultSet）");
            System.out.println("══════════════════════════════════════════════");

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL 驱动未找到！请将 mysql-connector-j-8.x.jar 添加到 classpath");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("数据库操作失败！");
            e.printStackTrace();
        }
        // try-with-resources 自动关闭 Connection，JVM 正常退出
    }
}
