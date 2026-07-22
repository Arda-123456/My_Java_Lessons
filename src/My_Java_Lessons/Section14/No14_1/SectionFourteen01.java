package My_Java_Lessons.Section14.No14_1;

/**
 * 14.1 JDBC 概述
 *
 * JDBC 全称 Java Database Connectivity（Java 数据库连接），是 Java 语言中用于连接数据库并执行 SQL 语句的标准 API。
 * 通过 JDBC，可以使用相同的 API 访问不同的关系型数据库（MySQL、Oracle、SQL Server 等），无需为每种数据库编写不同的代码。
 *
 * 注意：JDBC 本身并不能直接访问数据库，必须依赖于数据库厂商提供的 JDBC 驱动程序（Driver）。
 *
 * ==============================================================================
 * JDBC 操作数据库的主要步骤（六步法）
 * ==============================================================================
 *
 * 1. 加载并注册 JDBC 驱动程序
 *    → Class.forName("com.mysql.cj.jdbc.Driver")
 *    → 注意：JDBC 4.0+（JDK 6+）已支持自动加载驱动，此步骤可省略
 *
 * 2. 创建数据库连接（Connection）
 *    → DriverManager.getConnection(url, username, password)
 *
 * 3. 创建 Statement 或 PreparedStatement 对象
 *    → conn.createStatement()          // 执行静态 SQL
 *    → conn.prepareStatement(sql)      // 执行预编译 SQL（推荐，防 SQL 注入）
 *
 * 4. 执行 SQL 语句
 *    → stmt.executeQuery(sql)          // 查询，返回 ResultSet
 *    → stmt.executeUpdate(sql)         // 增删改，返回受影响行数
 *
 * 5. 处理结果（ResultSet）
 *    → while(rs.next()) { rs.getString("name"); }
 *
 * 6. 关闭资源（按打开的逆序关闭：ResultSet → Statement → Connection）
 *    → 推荐使用 try-with-resources 自动关闭
 *
 * ==============================================================================
 * JDBC URL 格式
 * ==============================================================================
 *
 * | 数据库     | URL 格式                                                    |
 * |-----------|------------------------------------------------------------|
 * | MySQL     | jdbc:mysql://host:port/database?参数                        |
 * | Oracle    | jdbc:oracle:thin:@host:port:SID                            |
 * | SQLServer | jdbc:sqlserver://host:port;databaseName=db                 |
 * | H2        | jdbc:h2:mem:testdb（内存数据库，适合学习和测试）              |
 *
 * 常用 URL 参数（MySQL）：
 * - useSSL=false          不使用 SSL 加密（本地开发时常用）
 * - serverTimezone=UTC    设置时区
 * - characterEncoding=utf8 设置字符编码
 *
 * ==============================================================================
 * ⚠️ JDBC 4.0+ 自动驱动加载（JDK 6+）
 * ==============================================================================
 *
 * 从 JDBC 4.0 开始（对应 JDK 6），不再需要手动调用 Class.forName() 加载驱动。
 * 只要 classpath 中存在包含 META-INF/services/java.sql.Driver 文件的 JAR 包，
 * DriverManager 会自动发现并加载驱动。
 *
 * 但教材中仍然使用 Class.forName() 的写法，这是因为：
 * 1. 明确指定驱动类名，代码意图更清晰
 * 2. 兼容旧版本 JDBC 环境
 * 3. 部分教学环境可能未使用 JDBC 4.0+
 */
public class SectionFourteen01 {

    public static void main(String[] args) {
        System.out.println("===== 14.1 JDBC 概述 =====\n");

        // ======================================================================
        // 示例：JDBC 操作数据库的标准流程（六步法）
        // 说明：以下代码展示了完整的 JDBC 操作流程
        //       由于需要实际的数据库环境，此处以注释形式展示代码结构
        //       可运行的完整示例见 SectionFourteen03.java
        // ======================================================================
        System.out.println("JDBC 操作数据库的标准流程（六步法）：\n");

        /*
         * ---- 第1步：加载并注册 JDBC 驱动程序 ----
         * Class.forName("com.mysql.cj.jdbc.Driver");
         * // JDBC 4.0+ 可省略此步骤（自动加载）
         *
         * ---- 第2步：创建数据库连接 ----
         * String url = "jdbc:mysql://localhost:3306/testdb?useSSL=false&serverTimezone=UTC";
         * String user = "root";
         * String password = "your_password";
         * Connection conn = DriverManager.getConnection(url, user, password);
         *
         * ---- 第3步：创建 PreparedStatement 对象（推荐，防 SQL 注入） ----
         * String sql = "SELECT id, name, age FROM students WHERE age > ?";
         * PreparedStatement pstmt = conn.prepareStatement(sql);
         * pstmt.setInt(1, 18);    // 设置第一个参数为 18
         *
         * ---- 第4步：执行 SQL 语句 ----
         * ResultSet rs = pstmt.executeQuery();    // 查询返回结果集
         *
         * ---- 第5步：处理结果 ----
         * while (rs.next()) {
         *     int id = rs.getInt("id");
         *     String name = rs.getString("name");
         *     int age = rs.getInt("age");
         *     System.out.println("学号:" + id + " 姓名:" + name + " 年龄:" + age);
         * }
         *
         * ---- 第6步：关闭资源（按打开的逆序） ----
         * rs.close();
         * pstmt.close();
         * conn.close();
         *
         * ⚠️ 推荐使用 try-with-resources 自动关闭（见 SectionFourteen03.java）
         */

        // 打印 JDBC 六步法总结
        System.out.println("  第1步：加载并注册 JDBC 驱动程序");
        System.out.println("    → Class.forName(\"com.mysql.cj.jdbc.Driver\")");
        System.out.println("    → JDBC 4.0+ 可省略（自动加载）\n");

        System.out.println("  第2步：创建数据库连接（Connection）");
        System.out.println("    → DriverManager.getConnection(url, user, password)\n");

        System.out.println("  第3步：创建 Statement / PreparedStatement 对象");
        System.out.println("    → conn.createStatement()         // 静态 SQL");
        System.out.println("    → conn.prepareStatement(sql)     // 预编译 SQL（推荐）\n");

        System.out.println("  第4步：执行 SQL 语句");
        System.out.println("    → executeQuery(sql)    // 查询 → ResultSet");
        System.out.println("    → executeUpdate(sql)   // 增删改 → 受影响行数\n");

        System.out.println("  第5步：处理结果（ResultSet）");
        System.out.println("    → while(rs.next()) { rs.getString(\"name\"); }\n");

        System.out.println("  第6步：关闭资源（逆序：ResultSet → Statement → Connection）");
        System.out.println("    → 推荐使用 try-with-resources 自动关闭\n");

        System.out.println("  ⚠️ 完整可运行示例见 SectionFourteen03.java");
    }
}
