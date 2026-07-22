package My_Java_Lessons.Section14.No14_3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * 数据库连接工具类
 * <p>
 * 本类封装了连接远程 MySQL 数据库的逻辑，演示了 JDBC 连接数据库的前两步：
 * 1. 加载并注册 JDBC 驱动程序（Class.forName）
 * 2. 创建数据库连接（DriverManager.getConnection）
 * <p>
 * 运行前提：
 * - classpath 中必须包含 mysql-connector-j-8.x.jar（JDK 不内置任何数据库驱动）
 * - IDEA 中需在 Project Structure → Libraries 添加该 JAR
 * - 命令行编译运行：
 * javac -cp ../lib/mysql-connector-j-8.4.0.jar Conn.java
 * java  -cp .;../lib/mysql-connector-j-8.4.0.jar My_Java_Lessons.Section14.No14_3.Conn
 * <p>
 * ⚠️ JDBC 4.0+（JDK 6+）已支持自动加载驱动，Class.forName() 步骤可省略。
 * 但教材中保留了此写法以保持代码意图清晰。
 */
public class Conn {
    private Connection con;    // 数据库连接对象

    /**
     * 获取数据库连接
     * <p>
     * 执行流程：
     * 1. Class.forName() 加载驱动类 → 驱动自动注册到 DriverManager
     * 2. DriverManager.getConnection() 建立到 MySQL 服务器的 TCP 连接
     *
     * @return Connection 数据库连接对象，连接失败时返回 null
     */
    public Connection getConnection() {
        // 第1步：加载并注册 MySQL JDBC 驱动
        // JDBC 4.0+ 可省略此步骤（SPI 机制自动发现 classpath 中的驱动 JAR）
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded successfully!");
        } catch (ClassNotFoundException e) {
            // 驱动类找不到 → 说明 classpath 中没有 MySQL 驱动 JAR
            System.out.println("MySQL 驱动未找到！请将 mysql-connector-j-8.x.jar 添加到 classpath");
            e.printStackTrace();
        }

        // 第2步：通过 DriverManager 创建数据库连接
        // URL 格式：jdbc:mysql://host:port/database
        try {
            con = DriverManager.getConnection(
                    "jdbc:mysql://43.139.248.201:13306/test",
                    "root",
                    "Xatf6naxDiLdSsAb"
            );
            System.out.println("Connection established successfully!");
        } catch (SQLException e) {
            // 连接失败的可能原因：
            // - 数据库服务器未启动或不可达
            // - URL / 用户名 / 密码错误
            // - 防火墙阻止了端口访问
            System.out.println("数据库连接失败！请检查 URL、用户名和密码");
            e.printStackTrace();
        }
        return con;
    }

    /**
     * 关闭数据库连接
     * <p>
     * ⚠️ 必须在使用完毕后关闭连接，否则：
     * - MySQL 驱动内部创建的非守护线程（心跳、连接池等）会阻止 JVM 退出
     * - 数据库服务端连接数被耗尽，导致后续连接失败
     */
    public void closeConnection() {
        if (con != null) {
            try {
                con.close();
                System.out.println("Connection closed.");
            } catch (SQLException e) {
                System.out.println("关闭连接时发生异常");
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        Conn conn = new Conn();
        Connection connection = conn.getConnection();

        try {
            if (connection != null) {
                System.out.println("数据库连接成功，可以开始执行 SQL 操作");
                // TODO: 在此处执行 SQL 查询或更新操作
            } else {
                System.out.println("数据库连接失败，请检查驱动和连接配置");
            }
        } finally {
            // 无论成功还是异常，都必须在 finally 中关闭连接
            // 这是防止连接泄漏和程序无法退出的关键步骤
            conn.closeConnection();
        }
    }
}
