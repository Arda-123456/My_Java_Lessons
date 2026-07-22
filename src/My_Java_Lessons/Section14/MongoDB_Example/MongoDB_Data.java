package My_Java_Lessons.Section14.MongoDB_Example;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.InsertManyResult;
import com.mongodb.client.result.UpdateResult;
import org.bson.Document;
import org.bson.conversions.Bson;

import java.util.Arrays;
import java.util.List;

/**
 * MongoDB 数据级操作 —— CRUD 增删改查完整演示
 *
 * MongoDB 与 MySQL 的 CRUD 对比：
 *   ┌──────────────┬─────────────────────────┬──────────────────────────────┐
 *   │ 操作          │ MySQL (SQL)             │ MongoDB (Java Driver)        │
 *   ├──────────────┼─────────────────────────┼──────────────────────────────┤
 *   │ 插入一条      │ INSERT INTO ... VALUES  │ collection.insertOne(doc)    │
 *   │ 插入多条      │ INSERT INTO ... VALUES  │ collection.insertMany(docs)  │
 *   │ 查询          │ SELECT * WHERE ...      │ collection.find(filter)      │
 *   │ 修改          │ UPDATE SET ... WHERE    │ collection.updateOne(filter) │
 *   │ 删除          │ DELETE WHERE ...        │ collection.deleteOne(filter) │
 *   └──────────────┴─────────────────────────┴──────────────────────────────┘
 *
 * MongoDB 的查询条件用 Filters 构建（类型安全的 JSON 风格），
 * 比字符串拼接 SQL 更安全，天然防注入。
 */
public class MongoDB_Data {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║  MongoDB 数据级操作演示 (CRUD)                ║");
        System.out.println("╚══════════════════════════════════════════════╝");

        try (MongoClient client = MongoDB_Instance.createClient()) {
            MongoDatabase db = client.getDatabase("mongo_test");
            // 获取集合（如果不存在，首次插入时自动创建）
            MongoCollection<Document> students = db.getCollection("students");
            students.drop();    // 先清理

            // ═══════════════════════════════════════════════
            //  C - CREATE: 插入文档
            // ═══════════════════════════════════════════════
            System.out.println();
            System.out.println("── C: insertOne / insertMany ──");

            // 插入单条：Document 就是 BSON 文档（类似 JSON 对象）
            Document doc1 = new Document("name", "张三")
                    .append("age", 20)
                    .append("email", "zhangsan@test.com")
                    .append("courses", Arrays.asList("Java", "MySQL"));    // 可以存数组！
            students.insertOne(doc1);
            System.out.println("  ✓ insertOne: 张三");

            // 插入多条：一次性插入一个 List
            List<Document> docs = Arrays.asList(
                    new Document("name", "李四").append("age", 22).append("email", "lisi@test.com"),
                    new Document("name", "王五").append("age", 19).append("email", "wangwu@test.com"),
                    new Document("name", "赵六").append("age", 21).append("email", "zhaoliu@test.com")
                            .append("hobby", "编程")    // 每条文档字段可以不同！
            );
            InsertManyResult result = students.insertMany(docs);
            System.out.printf("  ✓ insertMany: %d 条%n", result.getInsertedIds().size());
            System.out.println();

            // ═══════════════════════════════════════════════
            //  R - READ: 查询文档
            // ═══════════════════════════════════════════════
            System.out.println("── R: find (查询) ──");

            // 全表查询：find() 不带参数 = SELECT *
            System.out.println("  [全表查询]");
            for (Document doc : students.find()) {
                System.out.printf("    %s%n", formatDoc(doc));
            }

            // 条件查询：Filters 构建查询条件
            System.out.println();
            System.out.println("  [条件查询: age > 20]");
            // Filters.gt = greater than（>）
            // 等价 SQL: SELECT * WHERE age > 20
            Bson filter = Filters.gt("age", 20);
            for (Document doc : students.find(filter)) {
                System.out.printf("    %s%n", formatDoc(doc));
            }

            // 复合条件：Filters.and / Filters.or
            System.out.println();
            System.out.println("  [复合条件: age >= 20 AND name = '张三']");
            Bson complexFilter = Filters.and(
                    Filters.gte("age", 20),
                    Filters.eq("name", "张三")
            );
            for (Document doc : students.find(complexFilter)) {
                System.out.printf("    %s%n", formatDoc(doc));
            }

            // 统计数量
            System.out.println();
            System.out.printf("  [总数]: %d 条文档%n", students.countDocuments());
            System.out.println();

            // ═══════════════════════════════════════════════
            //  U - UPDATE: 修改文档
            // ═══════════════════════════════════════════════
            System.out.println("── U: updateOne / updateMany ──");

            // updateOne：修改匹配的第一条
            // Updates.set("age", 25) 等价于 SQL 的 SET age = 25
            UpdateResult updateResult = students.updateOne(
                    Filters.eq("name", "张三"),          // WHERE name = '张三'
                    Updates.set("age", 25)               // SET age = 25
            );
            System.out.printf("  ✓ 修改张三年龄→25 (匹配 %d, 修改 %d)%n",
                    updateResult.getMatchedCount(), updateResult.getModifiedCount());

            // updateMany：修改所有匹配的记录
            // 给所有 age < 21 的人添加一个 "status": "young" 字段
            UpdateResult multiResult = students.updateMany(
                    Filters.lt("age", 21),
                    Updates.set("status", "young")
            );
            System.out.printf("  ✓ age<21 的添加 status=young (修改 %d 条)%n",
                    multiResult.getModifiedCount());
            System.out.println();

            // ═══════════════════════════════════════════════
            //  D - DELETE: 删除文档
            // ═══════════════════════════════════════════════
            System.out.println("── D: deleteOne / deleteMany ──");

            // deleteOne：删除匹配的第一条
            DeleteResult delResult = students.deleteOne(Filters.eq("name", "赵六"));
            System.out.printf("  ✓ 删除赵六 (删除 %d 条)%n", delResult.getDeletedCount());

            // 验证最终结果
            System.out.println();
            System.out.println("  [最终数据]");
            for (Document doc : students.find()) {
                System.out.printf("    %s%n", formatDoc(doc));
            }
            System.out.printf("  剩余 %d 条文档%n", students.countDocuments());

            // 清理
            db.drop();

            System.out.println();
            System.out.println("══════════════════════════════════════════════");
            System.out.println("  💡 MongoDB CRUD 要点：");
            System.out.println("  • insertOne/insertMany 插入文档");
            System.out.println("  • find(filter) 查询，用 Filters 构建条件");
            System.out.println("  • updateOne/updateMany 修改，用 Updates 构建更新");
            System.out.println("  • deleteOne/deleteMany 删除");
            System.out.println("  • Filters 类型安全，天然防注入（无需 PreparedStatement）");
            System.out.println("══════════════════════════════════════════════");
        }
    }

    /**
     * 格式化文档为简洁字符串（用于打印）
     */
    private static String formatDoc(Document doc) {
        StringBuilder sb = new StringBuilder("{ ");
        for (String key : doc.keySet()) {
            if (!key.equals("_id")) {    // 跳过自动生成的 _id
                sb.append(key).append(": ").append(doc.get(key)).append(", ");
            }
        }
        if (sb.length() > 2) sb.setLength(sb.length() - 2);
        sb.append(" }");
        return sb.toString();
    }
}
