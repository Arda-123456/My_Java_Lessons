package Section14.MongoDB_Example;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.util.Arrays;

/**
 * MongoDB 集合级操作 —— 创建/删除/列举集合（相当于关系型数据库的"表"）
 *
 * MongoDB 的集合（Collection）≈ MySQL 的表（Table），但有本质区别：
 *   ┌──────────────┬───────────────────┬───────────────────┐
 *   │ 特性          │ MySQL 表          │ MongoDB 集合       │
 *   ├──────────────┼───────────────────┼───────────────────┤
 *   │ Schema        │ 固定（建表时定义）│ 灵活（每条可不同）│
 *   │ 数据类型      │ 强类型            │ BSON 动态类型     │
 *   │ 主键          │ 自定义            │ _id（自动生成）   │
 *   │ 索引          │ CREATE INDEX      │ createIndex()     │
 *   │ 外键          │ FOREIGN KEY       │ 不支持（应用层处理）│
 *   └──────────────┴───────────────────┴───────────────────┘
 *
 * ⚠️ 集合也是首次写入时自动创建，无需显式 CREATE COLLECTION
 */
public class MongoDB_Collection {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║  MongoDB 集合级操作演示                       ║");
        System.out.println("╚══════════════════════════════════════════════╝");

        try (MongoClient client = MongoDB_Instance.createClient()) {
            // 获取测试数据库
            MongoDatabase db = client.getDatabase("mongo_test");

            // 先清理旧数据
            db.getCollection("students").drop();
            db.getCollection("courses").drop();

            // ── 1. 列出集合 ──
            System.out.println();
            System.out.println("── 1. 列出 mongo_test 库的所有集合 ──");
            System.out.println("  （初始状态：空）");
            for (String name : db.listCollectionNames()) {
                System.out.printf("  • %s%n", name);
            }

            // ── 2. "创建"集合 ──
            // 方式 A：通过插入数据自动创建（最常用）
            System.out.println();
            System.out.println("── 2. 创建集合: students（通过插入数据）──");

            MongoCollection<Document> students = db.getCollection("students");
            students.insertOne(new Document("name", "张三").append("age", 20));
            System.out.println("  ✓ students 集合创建成功（首次插入触发）");

            // 方式 B：显式创建集合（可指定选项如大小限制）
            System.out.println();
            System.out.println("── 3. 创建集合: courses（显式创建）──");

            db.createCollection("courses");    // 显式创建空集合
            System.out.println("  ✓ courses 集合创建成功");

            // ── 3. 验证集合列表 ──
            System.out.println();
            System.out.println("── 4. 验证: 列出所有集合 ──");
            for (String name : db.listCollectionNames()) {
                System.out.printf("  • %s%n", name);
            }

            // ── 4. 创建索引（相当于 MySQL 的 CREATE INDEX）──
            System.out.println();
            System.out.println("── 5. 创建索引: name 字段升序索引 ──");

            // 索引文档：{ name: 1 } 表示 name 字段升序索引
            // 1 = 升序，-1 = 降序
            Document indexKeys = new Document("name", 1);
            String indexName = students.createIndex(indexKeys);
            System.out.printf("  ✓ 索引创建成功: %s%n", indexName);

            // 查看集合的所有索引
            System.out.println();
            System.out.println("── 6. 查看 students 集合的索引 ──");
            for (Document idx : students.listIndexes()) {
                System.out.printf("  • %s → %s%n",
                        idx.getString("name"),
                        idx.get("key"));
            }

            // ── 5. 删除集合 ──
            System.out.println();
            System.out.println("── 7. 删除集合: students, courses ──");
            db.getCollection("students").drop();
            db.getCollection("courses").drop();
            System.out.println("  ✓ students 和 courses 已删除");

            // 清理数据库
            db.drop();

            System.out.println();
            System.out.println("══════════════════════════════════════════════");
            System.out.println("  💡 MongoDB 集合操作要点：");
            System.out.println("  • 集合 = 表，但 Schema 灵活（每条文档字段可不同）");
            System.out.println("  • 首次插入数据时自动创建，也可 createCollection() 显式创建");
            System.out.println("  • 每条文档自动有 _id 字段（ObjectId 类型，全局唯一）");
            System.out.println("  • 索引用 createIndex()，语法是 JSON 风格");
            System.out.println("══════════════════════════════════════════════");
        }
    }
}
