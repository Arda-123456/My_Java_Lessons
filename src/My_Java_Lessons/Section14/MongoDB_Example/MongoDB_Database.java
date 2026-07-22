package My_Java_Lessons.Section14.MongoDB_Example;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

/**
 * MongoDB 库级操作 —— 创建/删除/列举数据库
 *
 * MongoDB 与 MySQL 的库操作差异：
 *   ┌──────────────┬─────────────────────────┬──────────────────────────────┐
 *   │ 操作          │ MySQL                   │ MongoDB                      │
 *   ├──────────────┼─────────────────────────┼──────────────────────────────┤
 *   │ 创建库        │ CREATE DATABASE name    │ 自动创建（首次写入时）        │
 *   │ 删除库        │ DROP DATABASE name      │ db.dropDatabase()            │
 *   │ 列出库        │ SHOW DATABASES          │ client.listDatabaseNames()   │
 *   │ 切换库        │ USE name                │ client.getDatabase("name")   │
 *   └──────────────┴─────────────────────────┴──────────────────────────────┘
 *
 * ⚠️ MongoDB 特点：数据库在第一次插入数据时才真正创建！
 *    getDatabase() 只是获取引用，不会立即创建。
 */
public class MongoDB_Database {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║  MongoDB 库级操作演示                         ║");
        System.out.println("╚══════════════════════════════════════════════╝");

        try (MongoClient client = MongoDB_Instance.createClient()) {

            // ── 1. 列出所有数据库 ──
            System.out.println();
            System.out.println("── 1. 列出所有数据库 ──");

            for (String name : client.listDatabaseNames()) {
                // 标记系统库
                boolean isSystem = name.equals("admin") || name.equals("local")
                        || name.equals("config");
                System.out.printf("  %-20s %s%n", name, isSystem ? "[系统库]" : "用户库");
            }

            // ── 2. "创建"数据库 ──
            // MongoDB 没有 CREATE DATABASE 命令！
            // 数据库在第一次写入文档时自动创建
            System.out.println();
            System.out.println("── 2. 创建数据库: mongo_demo ──");

            MongoDatabase demoDb = client.getDatabase("mongo_demo");
            // 写入一个临时文档来触发数据库创建
            demoDb.getCollection("_init").insertOne(new Document("init", true));
            System.out.println("  ✓ mongo_demo 创建成功（通过首次写入触发）");

            // 验证创建结果
            System.out.println();
            System.out.println("── 3. 验证创建结果 ──");
            boolean found = false;
            for (String name : client.listDatabaseNames()) {
                if ("mongo_demo".equals(name)) {
                    found = true;
                    break;
                }
            }
            System.out.printf("  %s%n", found ? "✓ mongo_demo 存在于列表中" : "✗ 未找到 mongo_demo");

            // ── 3. 删除数据库 ──
            System.out.println();
            System.out.println("── 4. 删除数据库: mongo_demo ──");

            demoDb.drop();    // dropDatabase() — 删除整个数据库及其所有集合
            System.out.println("  ✓ mongo_demo 已删除");

            // 验证删除结果
            found = false;
            for (String name : client.listDatabaseNames()) {
                if ("mongo_demo".equals(name)) {
                    found = true;
                    break;
                }
            }
            System.out.printf("  %s%n", !found ? "✓ 已确认删除" : "✗ 仍然存在");

            System.out.println();
            System.out.println("══════════════════════════════════════════════");
            System.out.println("  💡 MongoDB 库操作要点：");
            System.out.println("  • 没有 CREATE DATABASE — 首次写入时自动创建");
            System.out.println("  • getDatabase() 只是获取引用，不创建数据库");
            System.out.println("  • db.drop() 删除整个数据库（不可逆！）");
            System.out.println("  • 空数据库（无任何集合）不会出现在列表中");
            System.out.println("══════════════════════════════════════════════");
        }
    }
}
