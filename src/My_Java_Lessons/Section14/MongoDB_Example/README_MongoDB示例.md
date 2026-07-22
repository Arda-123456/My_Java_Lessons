# MongoDB 示例代码总结

## 📚 目录结构

```
MongoDB_Example/
├── MongoDB_Instance.java      # 实例级操作（连接、ping、服务器信息）
├── MongoDB_Database.java      # 库级操作（自动创建、列举、删除数据库）
├── MongoDB_Collection.java    # 集合级操作（创建集合、索引管理）
└── MongoDB_Data.java          # 数据级操作（CRUD + Filters 条件查询）
```

---

## 一、MongoDB 与关系型数据库的核心区别

**MongoDB 不使用 JDBC！** 它有自己的 Java 驱动（`mongodb-driver-sync`），API 风格完全不同。

| 概念 | 关系型（MySQL/PG） | MongoDB |
|------|-------------------|---------|
| 数据单位 | 行（Row） | 文档（Document） |
| 数据容器 | 表（Table） | 集合（Collection） |
| Schema | 固定（建表时定义） | 灵活（每条文档可以不同） |
| 查询语言 | SQL | MQL（JSON 风格 Filters） |
| 主键 | 自定义（id） | `_id`（自动生成 ObjectId） |
| 连接方式 | JDBC (`jdbc:mysql://`) | MongoClient (`mongodb://user:pass@`) |
| Java 驱动 | mysql-connector-j | mongodb-driver-sync + bson |

---

## 二、连接配置

| 配置项 | 值 |
|--------|-----|
| 连接字符串 | `mongodb://user:password@host:port/?authSource=admin` |
| 驱动 JAR | `mongodb-driver-sync-5.1.0.jar` + `mongodb-driver-core` + `bson` |
| 客户端类 | `com.mongodb.client.MongoClient`（非 JDBC Connection） |
| 创建方法 | `MongoClients.create(connectionString)` |

```java
// MongoDB 连接方式（对比 JDBC）
MongoClient client = MongoClients.create(
    "mongodb://mongodb:password@43.139.248.201:27017/?authSource=admin"
);
MongoDatabase db = client.getDatabase("test_db");
```

---

## 三、MongoDB_Instance.java（实例级）

| 功能 | API | 说明 |
|------|-----|------|
| 连接测试 | `adminDb.runCommand(new Document("ping", 1))` | 返回 `{"ok": 1.0}` |
| 版本信息 | `adminDb.runCommand(new Document("buildInfo", 1))` | MongoDB 版本、Git 版本 |
| 服务器状态 | `adminDb.runCommand(new Document("serverStatus", 1))` | 连接数、运行时间 |
| 列出数据库 | `client.listDatabaseNames()` | 遍历所有数据库名 |

> ⚠️ `uptime` 字段在不同 MongoDB 版本中类型不同（Double 或 Long），统一用 `Number` 接口处理。

---

## 四、MongoDB_Database.java（库级）

MongoDB 数据库的核心特点：**没有 CREATE DATABASE 命令，首次写入时自动创建**。

| 功能 | API | 说明 |
|------|-----|------|
| 获取数据库 | `client.getDatabase("name")` | 只是获取引用，不创建 |
| 自动创建 | 首次插入文档时触发 | 无需手动创建 |
| 列举数据库 | `client.listDatabaseNames()` | 返回所有数据库名 |
| 删除数据库 | `db.drop()` | 删除整个数据库（慎用！） |

```java
// MongoDB 创建数据库的方式（首次写入自动创建）
MongoDatabase db = client.getDatabase("mongo_demo");
db.getCollection("temp").insertOne(new Document("init", true));  // 此时才真正创建
```

---

## 五、MongoDB_Collection.java（集合级）

集合（Collection）≈ 关系型数据库的表（Table）。

| 功能 | API | 说明 |
|------|-----|------|
| 自动创建 | 插入文档时自动创建 | 无需手动 |
| 显式创建 | `db.createCollection("name")` | 可指定选项 |
| 列举集合 | `db.listCollectionNames()` | 返回所有集合名 |
| 创建索引 | `collection.createIndex(new Document("field", 1))` | 1=升序, -1=降序 |
| 查看索引 | `collection.listIndexes()` | 含默认 `_id_` 索引 |
| 删除集合 | `collection.drop()` | 删除集合及其数据 |

---

## 六、MongoDB_Data.java（数据级）

MongoDB 的 CRUD 使用完全不同的 API：

| 操作 | MongoDB API | 对比 SQL |
|------|------------|---------|
| **C** 插入单条 | `collection.insertOne(document)` | `INSERT INTO ...` |
| **C** 插入多条 | `collection.insertMany(documents)` | 多条 INSERT |
| **R** 查询全部 | `collection.find()` | `SELECT * FROM ...` |
| **R** 条件查询 | `collection.find(Filters.gt("age", 20))` | `WHERE age > 20` |
| **R** 组合条件 | `Filters.and(Filters.gte(...), Filters.eq(...))` | `WHERE ... AND ...` |
| **U** 更新单条 | `collection.updateOne(filter, Updates.set(...))` | `UPDATE ... SET ...` |
| **U** 更新多条 | `collection.updateMany(filter, updates)` | `UPDATE ... WHERE ...` |
| **D** 删除单条 | `collection.deleteOne(filter)` | `DELETE FROM ... WHERE ...` |
| **D** 删除多条 | `collection.deleteMany(filter)` | `DELETE FROM ... WHERE ...` |

### Filters 常用条件构建器

| 方法 | 含义 | SQL 等价 |
|------|------|---------|
| `Filters.eq("field", value)` | 等于 | `field = value` |
| `Filters.gt("field", value)` | 大于 | `field > value` |
| `Filters.gte("field", value)` | 大于等于 | `field >= value` |
| `Filters.lt("field", value)` | 小于 | `field < value` |
| `Filters.lte("field", value)` | 小于等于 | `field <= value` |
| `Filters.ne("field", value)` | 不等于 | `field != value` |
| `Filters.and(f1, f2)` | 逻辑与 | `AND` |
| `Filters.or(f1, f2)` | 逻辑或 | `OR` |

### 文档（Document）格式

```java
// MongoDB 的文档 = Java 中的 Document 对象（类似 Map）
Document student = new Document("name", "张三")
    .append("age", 20)
    .append("email", "zhangsan@test.com")
    .append("courses", Arrays.asList("Java", "MySQL"));  // 数组字段

collection.insertOne(student);
```

---

## 七、编译运行命令

```bash
# 编译（需要 5 个 JAR）
cd d:\project\java_project\src
javac -encoding UTF-8 -cp "..\lib\mongodb-driver-sync-5.1.0.jar;..\lib\mongodb-driver-core-5.1.0.jar;..\lib\bson-5.1.0.jar;..\lib\slf4j-api-2.0.13.jar" My_Java_Lessons.Section14\MongoDB_Example\*.java

# 运行（依次执行，注意 slf4j-nop 也要加入）
java "-Dfile.encoding=UTF-8" -cp "..\lib\mongodb-driver-sync-5.1.0.jar;..\lib\mongodb-driver-core-5.1.0.jar;..\lib\bson-5.1.0.jar;..\lib\slf4j-api-2.0.13.jar;..\lib\slf4j-nop-2.0.13.jar;." My_Java_Lessons.Section14.MongoDB_Example.MongoDB_Instance
java "-Dfile.encoding=UTF-8" -cp "..\lib\mongodb-driver-sync-5.1.0.jar;..\lib\mongodb-driver-core-5.1.0.jar;..\lib\bson-5.1.0.jar;..\lib\slf4j-api-2.0.13.jar;..\lib\slf4j-nop-2.0.13.jar;." My_Java_Lessons.Section14.MongoDB_Example.MongoDB_Database
java "-Dfile.encoding=UTF-8" -cp "..\lib\mongodb-driver-sync-5.1.0.jar;..\lib\mongodb-driver-core-5.1.0.jar;..\lib\bson-5.1.0.jar;..\lib\slf4j-api-2.0.13.jar;..\lib\slf4j-nop-2.0.13.jar;." My_Java_Lessons.Section14.MongoDB_Example.MongoDB_Collection
java "-Dfile.encoding=UTF-8" -cp "..\lib\mongodb-driver-sync-5.1.0.jar;..\lib\mongodb-driver-core-5.1.0.jar;..\lib\bson-5.1.0.jar;..\lib\slf4j-api-2.0.13.jar;..\lib\slf4j-nop-2.0.13.jar;." My_Java_Lessons.Section14.MongoDB_Example.MongoDB_Data
```

---

## 八、MongoDB vs JDBC 概念映射速查

| JDBC 概念 | MongoDB 对应 |
|-----------|-------------|
| `Connection` | `MongoClient` |
| `Database` | `MongoDatabase` |
| `Table` | `Collection` |
| `Row` | `Document` |
| `Column` | `Field` |
| `WHERE clause` | `Filters` |
| `SET clause` | `Updates` |
| `INSERT` | `insertOne()` / `insertMany()` |
| `SELECT` | `find()` |
| `UPDATE` | `updateOne()` / `updateMany()` |
| `DELETE` | `deleteOne()` / `deleteMany()` |

---

**📝 最后更新**：2026-06-02
**✏️ 作者**：教学示例
**📚 适用**：MongoDB 文档型数据库操作示例，含与关系型数据库的概念对比
