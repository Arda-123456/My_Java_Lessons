package My_Java_Lessons.Section14.MongoDB_Example;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

/**
 * MongoDB 实例级操作 —— 连接服务器、获取服务器信息
 *
 * MongoDB 与关系型数据库的核心区别：
 *   ┌──────────────┬───────────────────┬───────────────────┐
 *   │ 概念          │ 关系型 (MySQL)    │ MongoDB           │
 *   ├──────────────┼───────────────────┼───────────────────┤
 *   │ 数据单位      │ 行 (Row)          │ 文档 (Document)   │
 *   │ 数据容器      │ 表 (Table)        │ 集合 (Collection) │
 *   │ 数据库        │ Database          │ Database          │
 *   │ Schema        │ 固定（建表时定义）│ 灵活（每条可不同）│
 *   │ 查询语言      │ SQL               │ MQL (JSON 风格)   │
 *   │ 主键          │ 自定义 (id)       │ _id (自动生成)    │
 *   └──────────────┴───────────────────┴───────────────────┘
 *
 * MongoDB 不使用 JDBC！它有自己的 Java 驱动（mongodb-driver-sync）。
 * 连接方式也完全不同：使用连接字符串（类似 URI）。
 *
 * 连接信息：
 *   地址：43.139.248.201:27017
 *   用户：mongodb
 *   驱动：lib/mongodb-driver-sync-5.1.0.jar + bson + mongodb-driver-core
 */
public class MongoDB_Instance {

    // ── 连接字符串 ──
    // 格式：mongodb://username:password@host:port/authDatabase
    // authSource=admin 表示认证数据库为 admin
    private static final String CONNECTION_STRING =
            "mongodb://mongodb:PdYry5NXn5zP8zdt@43.139.248.201:27017/?authSource=admin";

    /**
     * 创建 MongoDB 客户端连接
     *
     * @return MongoClient 客户端对象（使用完需 close）
     */
    public static MongoClient createClient() {
        // MongoClients.create() 创建连接（内部自动管理连接池）
        return MongoClients.create(CONNECTION_STRING);
    }

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║  MongoDB 实例级操作演示                       ║");
        System.out.println("╚══════════════════════════════════════════════╝");

        // try-with-resources：MongoClient 用完自动关闭
        try (MongoClient client = createClient()) {

            // ── 1. Ping 测试 ──
            // MongoDB 的 admin 库中有 runCommand 方法可以执行各种管理命令
            System.out.println();
            System.out.println("── 1. 连接测试 (ping) ──");

            MongoDatabase adminDb = client.getDatabase("admin");
            Document pingResult = adminDb.runCommand(new Document("ping", 1));
            System.out.printf("  ✓ Ping 成功: %s%n", pingResult.toJson());

            // ── 2. 服务器版本信息 ──
            System.out.println();
            System.out.println("── 2. 服务器信息 ──");

            Document buildInfo = adminDb.runCommand(new Document("buildInfo", 1));
            System.out.printf("  MongoDB 版本:  %s%n", buildInfo.getString("version"));
            System.out.printf("  Git 版本:      %s%n", buildInfo.getString("gitVersion"));
            System.out.printf("  系统架构:      %s%n", buildInfo.get("sysInfo"));

            // ── 3. 服务器状态 ──
            System.out.println();
            System.out.println("── 3. 服务器状态 (serverStatus) ──");

            Document status = adminDb.runCommand(new Document("serverStatus", 1));
            Document connections = (Document) status.get("connections");
            if (connections != null) {
                System.out.printf("  当前连接数:    %d%n", connections.getInteger("current"));
                System.out.printf("  可用连接数:    %d%n", connections.getInteger("available"));
            }
            // uptime 字段在不同 MongoDB 版本中类型不同（Double 或 Long）
            // 统一用 Number 接口处理，兼容两种类型
            Object uptimeRaw = status.get("uptime");
            long uptimeSeconds = ((Number) uptimeRaw).longValue();
            System.out.printf("  运行时间(秒):  %d%n", uptimeSeconds);

            // ── 4. 列出所有数据库 ──
            System.out.println();
            System.out.println("── 4. 列出所有数据库 ──");
            for (String dbName : client.listDatabaseNames()) {
                System.out.printf("  • %s%n", dbName);
            }

            System.out.println();
            System.out.println("══════════════════════════════════════════════");
            System.out.println("  💡 MongoDB 与 JDBC 的核心区别：");
            System.out.println("  • 不使用 JDBC，用自己的 MongoClient API");
            System.out.println("  • 连接字符串类似 URI：mongodb://user:pass@host:port/");
            System.out.println("  • 数据格式是 BSON（类似 JSON），不是行列结构");
            System.out.println("  • 没有固定 Schema，每条文档的字段可以不同");
            System.out.println("══════════════════════════════════════════════");
        }
    }
}
