# JSON 全量详解

> 本手册从基础语法到底层原理、从 Java 主流库到 RFC 标准，全面覆盖 JSON 生态。
> JSON（JavaScript Object Notation）是现代 API 和前后端数据交换的事实标准。

---

## 1. 基础语法

### 完整示例

```json
{
  "bookstore": {
    "name": "知行书店",
    "established": 2020,
    "online": true,
    "books": [
      {
        "title": "Java核心技术",
        "author": ["Cay S. Horstmann"],
        "price": { "currency": "CNY", "value": 169.00 },
        "inStock": true,
        "tags": ["编程", "Java", "入门"]
      },
      {
        "title": "高性能MySQL",
        "author": ["Silvia Botros", "Jeremy Tinley"],
        "price": { "currency": "CNY", "value": 128.00 },
        "inStock": false,
        "tags": ["数据库"]
      }
    ],
    "manager": null
  }
}
```

### 六种数据类型

| 类型 | 语法 | Java 对应 | 注意事项 |
|------|------|----------|---------|
| **字符串** | `"hello"` | String | 必须用双引号，不能用单引号 |
| **数字** | `42`, `3.14`, `-7` | Integer / Long / Double | 无引号，无 NaN / Infinity |
| **布尔** | `true`, `false` | Boolean | 全小写，无引号 |
| **空值** | `null` | null | 全小写，无引号 |
| **数组** | `[1, "a", true]` | List / Array | 可混合类型（不推荐） |
| **对象** | `{"key": "val"}` | Map / POJO | 键必须是字符串 |

### 铁律

| 规则 | 正确 | 错误 |
|------|------|------|
| 键名必须用双引号 | `"name": "Tom"` | `name: "Tom"` |
| 字符串必须用双引号 | `"hello"` | `'hello'` |
| 不能有注释 | — | `// 注释` 或 `/* */` |
| 不能有尾逗号 | `{"a": 1}` | `{"a": 1,}` |
| 不能用 undefined | `"x": null` | `"x": undefined` |

---

## 2. JSON 语法深度解析

### 2.1 Unicode 转义详解

JSON 字符串中的任意字符都可以用 `\uXXXX` 形式表示，其中 XXXX 是 4 位十六进制数。

```json
{
  "chinese": "\u4f60\u597d",
  "emoji": "\ud83d\ude00",
  "copyright": "\u00a9"
}
```

**BMP 与代理对**：

- **BMP（基本多文种平面）**：码点 U+0000 ~ U+FFFF，可直接用 `\uXXXX` 表示。
- **补充平面**：码点 U+10000 及以上（如大部分 Emoji），需使用 **UTF-16 代理对**，即两个 `\uXXXX`。

| 字符 | 码点 | UTF-16 代理对 | JSON 表示 |
|------|------|-------------|----------|
| 你好 | U+4F60, U+597D | — | `\u4f60\u597d` |
| 😀 | U+1F600 | D83D + DE00 | `\ud83d\ude00` |
| 𝄞 | U+1D11E | D834 + DD1E | `\ud834\udd1e` |

⚠ Java 中处理代理对：

```java
// 正确：直接使用字符
String emoji = "😀";

// 正确：使用码点
String emoji2 = new String(Character.toChars(0x1F600));

// ❌ 错误：手动拼接代理对
String wrong = "\uD83D\uDE00"; // 编译器会自动合并，但逻辑不清晰

// ⭐ 推荐：Jackson 自动处理代理对
ObjectMapper mapper = new ObjectMapper();
String json = mapper.writeValueAsString(Map.of("emoji", "😀"));
// → {"emoji":"😀"}  （Jackson 默认输出非转义形式）
```

### 2.2 控制字符转义

JSON 字符串中必须转义的控制字符：

| 转义序列 | 含义 | Unicode | 说明 |
|---------|------|---------|------|
| `\"` | 双引号 | U+0022 | 字符串内出现双引号必须转义 |
| `\\` | 反斜杠 | U+005C | 反斜杠本身必须转义 |
| `\/` | 斜杠 | U+002F | 可选转义（⭐ 推荐在 `</script>` 场景转义） |
| `\b` | 退格 | U+0008 | |
| `\f` | 换页 | U+000C | |
| `\n` | 换行 | U+000A | |
| `\r` | 回车 | U+000D | |
| `\t` | 制表符 | U+0009 | |
| `\uXXXX` | 任意字符 | — | 4位十六进制 |

⚠ 不可见的控制字符（U+0000 ~ U+001F）**必须**转义，否则 JSON 无效。

```java
// Jackson 自动处理转义
ObjectMapper mapper = new ObjectMapper();
String json = mapper.writeValueAsString("Hello\nWorld\t\"quoted\"");
// → "Hello\nWorld\t\"quoted\""

// ⭐ 在 HTML 中嵌入 JSON 时，务必转义 / 防止 </script> 注入
mapper.configure(JsonGenerator.Feature.ESCAPE_FORWARD_SLASHES, true);
// → "<\/script>" 防止 XSS
```

### 2.3 数字精度问题

JSON 数字没有类型标注，所有数字在规范层面是"任意精度"，但实际解析时受限于语言/库的实现。

**浮点数精度丢失**：

```java
// ❌ 经典精度问题
double d = 0.1 + 0.2;
System.out.println(d);  // 0.30000000000000004

ObjectMapper mapper = new ObjectMapper();
String json = mapper.writeValueAsString(Map.of("price", 0.1 + 0.2));
// → {"price":0.30000000000000004}

// ⭐ 正确做法：使用 BigDecimal
BigDecimal price = new BigDecimal("0.1").add(new BigDecimal("0.2"));
String json2 = mapper.writeValueAsString(Map.of("price", price));
// → {"price":0.3}
```

**大数处理**：

```java
// ❌ Long 超过 JS 安全整数范围（2^53 = 9007199254740992）
Long id = 9007199254740993L;  // 超过安全范围
String json = mapper.writeValueAsString(Map.of("id", id));
// JS 中解析后：id = 9007199254740992（精度丢失！）

// ⭐ 解决方案1：用字符串传输大数
public class Order {
    @JsonSerialize(using = ToStringSerializer.class)
    private Long orderId;  // 序列化为字符串 "9007199254740993"
}

// ⭐ 解决方案2：使用 BigDecimal
public class Order {
    private BigDecimal orderId;
}

// ⭐ 解决方案3：Jackson 全局配置
mapper.enable(DeserializationFeature.USE_BIG_INTEGER_FOR_INTS);
mapper.enable(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS);
```

**数字精度对比表**：

| 场景 | 问题 | 解决方案 |
|------|------|---------|
| 金额计算 | double 精度丢失 | ⭐ BigDecimal |
| 订单ID（>2^53） | JS 精度丢失 | ⭐ `@JsonSerialize(using = ToStringSerializer.class)` |
| 科学计数法 | `1e+30` 解析差异 | 用 BigDecimal 接收 |
| 前端展示 | 浮点尾巴 `0.30000000000000004` | 后端格式化或用 BigDecimal |

### 2.4 字符串编码（UTF-8 BOM 问题）

JSON 规范（RFC 8259）要求 JSON 文本必须使用 UTF-8 编码。

⚠ **BOM（Byte Order Mark）问题**：

```java
// ❌ 带 BOM 的 JSON 文件会导致解析失败
// BOM: EF BB BF（UTF-8 BOM 的三个字节）
// java.io.IOException: Invalid UTF-8 middle byte

// ⭐ 解决方案：手动去除 BOM
public static String removeBOM(String content) {
    if (content.charAt(0) == '\uFEFF') {
        return content.substring(1);
    }
    return content;
}

// 或使用 Apache Commons IO
// String json = BOMInputStream.builder().setFile(file).get().getString();
```

⚠ **编码不一致问题**：

```java
// ⭐ 推荐：显式指定 UTF-8
ObjectMapper mapper = new ObjectMapper();

// 读取时指定编码
String json = Files.readString(Path.of("data.json"), StandardCharsets.UTF_8);
User user = mapper.readValue(json, User.class);

// 写入时指定编码
mapper.writeValue(new File("data.json"), user);  // Jackson 默认 UTF-8

// ❌ 不要依赖平台默认编码
// new InputStreamReader(new FileInputStream("data.json"))  // 可能用 GBK
```

---

## 3. JSON 解析原理

### 3.1 词法分析（Lexical Analysis）

JSON 解析的第一步是将字符流分解为 **Token（词法单元）**：

| Token 类型 | 示例 | 说明 |
|-----------|------|------|
| LBRACE | `{` | 对象开始 |
| RBRACE | `}` | 对象结束 |
| LBRACKET | `[` | 数组开始 |
| RBRACKET | `]` | 数组结束 |
| COLON | `:` | 键值分隔 |
| COMMA | `,` | 元素分隔 |
| STRING | `"hello"` | 字符串字面量 |
| NUMBER | `42`, `3.14` | 数字字面量 |
| TRUE | `true` | 布尔真 |
| FALSE | `false` | 布尔假 |
| NULL | `null` | 空值 |

```java
// 简化的词法分析器示意
public class JsonLexer {
    private final String input;
    private int pos = 0;

    public Token nextToken() {
        skipWhitespace();
        if (pos >= input.length()) return Token.EOF;

        char ch = input.charAt(pos);
        return switch (ch) {
            case '{' -> { pos++; yield Token.LBRACE; }
            case '}' -> { pos++; yield Token.RBRACE; }
            case '[' -> { pos++; yield Token.LBRACKET; }
            case ']' -> { pos++; yield Token.RBRACKET; }
            case ':' -> { pos++; yield Token.COLON; }
            case ',' -> { pos++; yield Token.COMMA; }
            case '"' -> readString();
            case 't' -> readTrue();
            case 'f' -> readFalse();
            case 'n' -> readNull();
            default  -> {
                if (ch == '-' || Character.isDigit(ch)) yield readNumber();
                else throw new JsonException("Unexpected: " + ch);
            }
        };
    }

    private Token readString() {
        pos++; // skip opening "
        StringBuilder sb = new StringBuilder();
        while (input.charAt(pos) != '"') {
            if (input.charAt(pos) == '\\') {
                pos++; // skip \
                sb.append(unescape(input.charAt(pos)));
            } else {
                sb.append(input.charAt(pos));
            }
            pos++;
        }
        pos++; // skip closing "
        return Token.string(sb.toString());
    }
}
```

### 3.2 递归下降解析器原理

递归下降是 JSON 解析最常用的方法——为每个语法规则编写一个方法，方法之间递归调用：

```
JSON     → Object | Array
Object   → '{' (String ':' Value (',' String ':' Value)*)? '}'
Array    → '[' (Value (',' Value)*)? ']'
Value    → String | Number | Boolean | Null | Object | Array
```

```java
// 简化的递归下降解析器
public class JsonParser {
    private final JsonLexer lexer;
    private Token current;

    public Object parse() {
        current = lexer.nextToken();
        return parseValue();
    }

    private Object parseValue() {
        return switch (current.type()) {
            case LBRACE   -> parseObject();
            case LBRACKET -> parseArray();
            case STRING   -> { String s = current.stringValue(); advance(); yield s; }
            case NUMBER   -> { double n = current.numberValue(); advance(); yield n; }
            case TRUE     -> { advance(); yield true; }
            case FALSE    -> { advance(); yield false; }
            case NULL     -> { advance(); yield null; }
            default       -> throw new JsonException("Unexpected token: " + current);
        };
    }

    private Map<String, Object> parseObject() {
        Map<String, Object> map = new LinkedHashMap<>();
        advance(); // skip {
        if (current.type() != TokenType.RBRACE) {
            String key = current.stringValue(); advance(); // key
            advance(); // skip :
            Object value = parseValue();
            map.put(key, value);
            while (current.type() == TokenType.COMMA) {
                advance(); // skip ,
                key = current.stringValue(); advance();
                advance(); // skip :
                value = parseValue();
                map.put(key, value);
            }
        }
        advance(); // skip }
        return map;
    }

    private List<Object> parseArray() {
        List<Object> list = new ArrayList<>();
        advance(); // skip [
        if (current.type() != TokenType.RBRACKET) {
            list.add(parseValue());
            while (current.type() == TokenType.COMMA) {
                advance(); // skip ,
                list.add(parseValue());
            }
        }
        advance(); // skip ]
        return list;
    }

    private void advance() { current = lexer.nextToken(); }
}
```

### 3.3 JSON 解析状态机简述

JSON 解析也可用有限状态机描述，核心状态如下：

```
                    ┌─────────────────────────────┐
                    │                             │
                    ▼                             │
  ┌──────┐  {   ┌──────────┐  key  ┌─────────┐  │
  │ START│─────►│ IN_OBJECT│──────►│ GOT_KEY │  │
  └──────┘      └──────────┘       └─────────┘  │
      │              │                  │         │
      │  [           │ }                │ :       │
      ▼              ▼                  ▼         │
  ┌──────────┐   ┌──────┐       ┌──────────┐    │
  │IN_ARRAY  │   │ DONE │       │GOT_COLON │    │
  └──────────┘   └──────┘       └──────────┘    │
      │                              │            │
      │ ,                            │ value      │
      ▼                              ▼            │
  ┌──────────┐                 ┌──────────┐      │
  │NEXT_ELEM │                 │GOT_VALUE │──────┘
  └──────────┘                 └──────────┘  (comma → next key)
```

| 状态 | 输入 | 动作 | 下一状态 |
|------|------|------|---------|
| START | `{` | 创建新对象 | IN_OBJECT |
| START | `[` | 创建新数组 | IN_ARRAY |
| IN_OBJECT | `"` | 读取键名 | GOT_KEY |
| GOT_KEY | `:` | — | GOT_COLON |
| GOT_COLON | value | 存入键值对 | GOT_VALUE |
| GOT_VALUE | `,` | — | IN_OBJECT |
| GOT_VALUE | `}` | 结束对象 | (弹出) |

> 实际实现中，Jackson 使用的是基于递归下降 + 状态标记的混合方式，兼顾性能和可读性。

---

## 4. 数据结构模式

### 扁平对象

```json
{
  "id": 1,
  "name": "张三",
  "email": "zhangsan@example.com",
  "active": true
}
```

### 嵌套对象

```json
{
  "user": {
    "profile": {
      "name": "张三",
      "address": {
        "city": "北京",
        "zipCode": "100000"
      }
    }
  }
}
```

### 对象数组（API 最常见）

```json
{
  "total": 2,
  "page": 1,
  "data": [
    { "id": 1, "title": "Java核心技术" },
    { "id": 2, "title": "高性能MySQL" }
  ]
}
```

### 分页响应（Spring Boot 标准格式）

```json
{
  "content": [ ... ],
  "pageable": {
    "pageNumber": 0,
    "pageSize": 20,
    "sort": { "sorted": true, "unsorted": false }
  },
  "totalElements": 100,
  "totalPages": 5,
  "last": false,
  "first": true
}
```

---

## 5. JSON 设计最佳实践

### 命名规范

| 风格 | 示例 | 使用场景 |
|------|------|---------|
| **camelCase** | `firstName`, `createTime` | Java/JS 后端，**最常用** |
| snake_case | `first_name`, `create_time` | Python/数据库字段 |
| kebab-case | `first-name` | URL / HTTP Header |

> Java 项目中推荐 **camelCase**（与 Java 字段名一致，Jackson 默认映射）。

### 常见设计模式

```json
// ✅ 用布尔值而非字符串
"active": true                    // 好
"active": "yes"                   // 差

// ✅ 用 ISO 8601 日期格式
"createdAt": "2026-06-02T14:30:00+08:00"

// ✅ 用数组而非逗号分隔字符串
"tags": ["Java", "Spring"]        // 好
"tags": "Java,Spring"             // 差

// ✅ 错误响应标准格式
{
  "error": {
    "code": "USER_NOT_FOUND",
    "message": "用户不存在",
    "details": { "userId": 999 }
  }
}

// ✅ 空值处理：省略字段 或 用 null
// 方案1: 省略（减少体积）
{ "name": "张三" }
// 方案2: 显式 null（明确语义）
{ "name": "张三", "email": null }
```

---

## 6. Java JSON 处理

### 三大库对比

| | Jackson | Gson | fastjson2 |
|--|---------|------|-----------|
| Maven 坐标 | `jackson-databind` | `gson` | `fastjson2` |
| Spring Boot | **内置** | 需额外引入 | 需额外引入 |
| 性能 | 高 | 中 | 最高 |
| 注解支持 | `@JsonProperty` 等 | `@SerializedName` | `@JSONField` |
| 推荐度 | ⭐⭐⭐⭐⭐ | ⭐⭐⭐ | ⭐⭐⭐⭐ |

### Jackson 基础用法

```java
ObjectMapper mapper = new ObjectMapper();

// ===== 序列化：Java 对象 → JSON =====
User user = new User("张三", 25, true);
String json = mapper.writeValueAsString(user);
// → {"name":"张三","age":25,"active":true}

// 美化输出
mapper.writerWithDefaultPrettyPrinter().writeValueAsString(user);

// 写入文件
mapper.writeValue(new File("user.json"), user);

// ===== 反序列化：JSON → Java 对象 =====
User parsed = mapper.readValue(json, User.class);

// 从文件读取
User fromFile = mapper.readValue(new File("user.json"), User.class);

// ===== 集合类型 =====
List<User> users = mapper.readValue(json,
    new TypeReference<List<User>>() {});

// ===== Map 类型 =====
Map<String, Object> map = mapper.readValue(json,
    new TypeReference<Map<String, Object>>() {});
```

### Jackson 注解

```java
public class User {

    @JsonProperty("user_name")          // 自定义 JSON 字段名
    private String userName;

    @JsonIgnore                         // 序列化时忽略此字段
    private String password;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;   // 日期格式化

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;                    // 只读（反序列化时忽略）

    @JsonInclude(JsonInclude.Include.NON_NULL)  // null 值不输出
    private String email;
}
```

### Jackson 常用配置

```java
ObjectMapper mapper = new ObjectMapper();

// 忽略未知字段（API 返回了多余的字段时不报错）
mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

// null 字段不序列化
mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);

// 日期格式
mapper.registerModule(new JavaTimeModule());  // 支持 java.time
mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

// 美化输出
mapper.enable(SerializationFeature.INDENT_OUTPUT);
```

### 树模型（不需要 POJO 时）

```java
ObjectMapper mapper = new ObjectMapper();

// 读取为树
JsonNode root = mapper.readTree(jsonString);
String name = root.get("name").asText();
int age = root.path("age").asInt(0);           // 带默认值
JsonNode books = root.get("books");
for (JsonNode book : books) {
    System.out.println(book.get("title").asText());
}

// 构建树
ObjectNode node = mapper.createObjectNode();
node.put("name", "张三");
node.put("age", 25);
node.putArray("tags").add("Java").add("Spring");
String json = mapper.writeValueAsString(node);
```

### Spring Boot 中的 JSON

```java
// @RestController 自动用 Jackson 序列化返回值
@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return userService.findById(id);  // 自动 → JSON
    }

    @PostMapping
    public User createUser(@RequestBody User user) {  // 自动 JSON → 对象
        return userService.save(user);
    }
}

// 配置日期格式（application.yml）
// spring:
//   jackson:
//     date-format: yyyy-MM-dd HH:mm:ss
//     time-zone: Asia/Shanghai
```

---

## 7. Jackson 深度用法

### 7.1 自定义序列化器（JsonSerializer）

当内置序列化逻辑无法满足需求时，可自定义序列化器：

```java
// 自定义金额序列化器：输出分为单位，格式 "¥169.00"
public class MoneySerializer extends JsonSerializer<BigDecimal> {
    @Override
    public void serialize(BigDecimal value, JsonGenerator gen, SerializerProvider provider)
            throws IOException {
        String formatted = "¥" + value.setScale(2, RoundingMode.HALF_UP).toString();
        gen.writeString(formatted);
    }
}

// 使用方式1：注解在字段上
public class Product {
    @JsonSerialize(using = MoneySerializer.class)
    private BigDecimal price;
}

// 使用方式2：注解在类上
@JsonSerialize(using = UserSerializer.class)
public class User { ... }

// 使用方式3：程序化注册
SimpleModule module = new SimpleModule();
module.addSerializer(BigDecimal.class, new MoneySerializer());
ObjectMapper mapper = new ObjectMapper();
mapper.registerModule(module);
```

### 7.2 自定义反序列化器（JsonDeserializer）

```java
// 自定义日期反序列化器：支持多种日期格式
public class FlexibleDateDeserializer extends JsonDeserializer<LocalDate> {
    private static final DateTimeFormatter[] FORMATS = {
        DateTimeFormatter.ofPattern("yyyy-MM-dd"),
        DateTimeFormatter.ofPattern("yyyy/MM/dd"),
        DateTimeFormatter.ofPattern("yyyyMMdd")
    };

    @Override
    public LocalDate deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
        String text = p.getText().trim();
        for (DateTimeFormatter fmt : FORMATS) {
            try {
                return LocalDate.parse(text, fmt);
            } catch (DateTimeParseException ignored) {}
        }
        throw new IllegalArgumentException("无法解析日期: " + text);
    }
}

// 使用
public class Event {
    @JsonDeserialize(using = FlexibleDateDeserializer.class)
    private LocalDate eventDate;
}
```

### 7.3 Mixin 注解

⭐ 当你**无法修改源类**（如第三方库的类）时，用 Mixin 注入 Jackson 注解：

```java
// 第三方类，无法修改
public class ThirdPartyUser {
    private String user_name;  // 不符合 Jackson 默认命名
    private String secret;     // 需要忽略
    // getter/setter...
}

// Mixin 类：只声明注解，不改变原类
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public abstract class ThirdPartyUserMixin {
    @JsonProperty("userName")
    private String user_name;

    @JsonIgnore
    private String secret;
}

// 注册 Mixin
ObjectMapper mapper = new ObjectMapper();
mapper.addMixIn(ThirdPartyUser.class, ThirdPartyUserMixin.class);

// 效果：user_name → "userName"，secret 被忽略
String json = mapper.writeValueAsString(new ThirdPartyUser("张三", "pwd123"));
// → {"userName":"张三"}
```

### 7.4 多态反序列化（@JsonTypeInfo + @JsonSubTypes）

当 JSON 需要根据某个字段决定反序列化为哪个子类时：

```java
// 基类
@JsonTypeInfo(
    use = JsonTypeInfo.Id.NAME,
    include = JsonTypeInfo.As.PROPERTY,
    property = "type"          // 用 "type" 字段区分子类型
)
@JsonSubTypes({
    @JsonSubTypes.Type(value = Dog.class, name = "dog"),
    @JsonSubTypes.Type(value = Cat.class, name = "cat"),
    @JsonSubTypes.Type(value = Bird.class, name = "bird")
})
public abstract class Animal {
    public String name;
}

public class Dog extends Animal {
    public String breed;
}

public class Cat extends Animal {
    public boolean indoor;
}

public class Bird extends Animal {
    public boolean canFly;
}

// ===== 序列化 =====
Animal animal = new Dog();
animal.name = "旺财";
((Dog) animal).breed = "柴犬";
String json = mapper.writeValueAsString(animal);
// → {"type":"dog","name":"旺财","breed":"柴犬"}

// ===== 反序列化 =====
Animal parsed = mapper.readValue(json, Animal.class);
// parsed 实际类型是 Dog

// ⭐ 集合中的多态
List<Animal> animals = mapper.readValue(jsonArray,
    new TypeReference<List<Animal>>() {});
// 每个元素自动反序列化为正确的子类型
```

⚠ 多态反序列化的 `include` 选项：

| 策略 | JSON 示例 | 说明 |
|------|----------|------|
| `As.PROPERTY` | `{"type":"dog","name":"旺财"}` | ⭐ 最常用，type 作为同级属性 |
| `As.WRAPPER_OBJECT` | `{"dog":{"name":"旺财"}}` | 类型名作为包装对象键 |
| `As.WRAPPER_ARRAY` | `["dog",{"name":"旺财"}]` | 类型名作为数组第一个元素 |
| `As.EXTERNAL_PROPERTY` | `{"petType":"dog","pet":{...}}` | type 在外部对象中 |

### 7.5 @JsonView 视图控制

⭐ 同一个对象在不同接口返回不同字段（如列表视图 vs 详情视图）：

```java
// 定义视图类
public class Views {
    public static class Public {}       // 公开视图
    public static class Internal extends Public {}  // 内部视图（继承公开）
}

public class User {
    @JsonView(Views.Public.class)
    private Long id;

    @JsonView(Views.Public.class)
    private String name;

    @JsonView(Views.Internal.class)
    private String email;        // 仅内部视图可见

    @JsonView(Views.Internal.class)
    private String phone;        // 仅内部视图可见
}

// ===== 使用方式1：Controller 注解 =====
@RestController
public class UserController {

    @GetMapping("/public/{id}")
    @JsonView(Views.Public.class)
    public User getPublicUser(@PathVariable Long id) {
        return userService.findById(id);
        // → {"id":1,"name":"张三"}
    }

    @GetMapping("/internal/{id}")
    @JsonView(Views.Internal.class)
    public User getInternalUser(@PathVariable Long id) {
        return userService.findById(id);
        // → {"id":1,"name":"张三","email":"zhangsan@example.com","phone":"13800138000"}
    }
}

// ===== 使用方式2：ObjectMapper 程序化 =====
ObjectMapper mapper = new ObjectMapper();
String publicJson = mapper.writerWithView(Views.Public.class)
    .writeValueAsString(user);
String internalJson = mapper.writerWithView(Views.Internal.class)
    .writeValueAsString(user);
```

### 7.6 @JsonCreator 自定义构造

⭐ 当 POJO 没有无参构造器，或需要自定义反序列化构造逻辑时：

```java
public class Point {
    private final int x;
    private final int y;

    // 方式1：@JsonCreator 标注构造器
    @JsonCreator
    public Point(
        @JsonProperty("x") int x,
        @JsonProperty("y") int y
    ) {
        this.x = x;
        this.y = y;
    }

    // 方式2：@JsonCreator 标注工厂方法
    @JsonCreator
    public static Point of(@JsonProperty("x") int x, @JsonProperty("y") int y) {
        return new Point(x, y);
    }

    // 方式3：委托模式（整个 JSON 对象传入）
    @JsonCreator
    public static Point fromJson(Map<String, Object> props) {
        int x = ((Number) props.get("x")).intValue();
        int y = ((Number) props.get("y")).intValue();
        return new Point(x, y);
    }
}
```

⚠ 不可变对象（如 Java 14+ record）天然支持 Jackson，无需 @JsonCreator：

```java
public record UserRecord(Long id, String name, String email) {}
// Jackson 自动识别 record 的规范构造器
```

### 7.7 ObjectMapper 线程安全说明

⭐ **ObjectMapper 是线程安全的**（序列化/反序列化操作），但**配置操作不是线程安全的**。

```java
// ⭐ 正确：在应用启动时配置一次，之后只读使用
public class JsonConfig {
    public static final ObjectMapper MAPPER = new ObjectMapper()
        .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
        .registerModule(new JavaTimeModule())
        .setSerializationInclusion(JsonInclude.Include.NON_NULL);
}

// 多线程安全使用
String json = JsonConfig.MAPPER.writeValueAsString(user);  // ✅ 安全
User user = JsonConfig.MAPPER.readValue(json, User.class);  // ✅ 安全

// ❌ 错误：在运行时修改配置
JsonConfig.MAPPER.configure(SerializationFeature.INDENT_OUTPUT, true);  // 非线程安全！

// ⭐ 如果需要不同配置，创建不同的 ObjectMapper 实例
public class JsonConfig {
    public static final ObjectMapper PRETTY_MAPPER = new ObjectMapper()
        .enable(SerializationFeature.INDENT_OUTPUT);

    public static final ObjectMapper COMPACT_MAPPER = new ObjectMapper()
        .disable(SerializationFeature.INDENT_OUTPUT);
}
```

### 7.8 流式 API（JsonGenerator / JsonParser）

⭐ 用于**极致性能**和**大文件处理**场景，直接操作底层 Token 流：

**JsonGenerator（序列化）**：

```java
// 手动构建 JSON
StringWriter sw = new StringWriter();
JsonGenerator gen = new JsonFactory().createGenerator(sw);

gen.writeStartObject();             // {
gen.writeStringField("name", "张三");  // "name":"张三"
gen.writeNumberField("age", 25);     // "age":25
gen.writeFieldName("tags");          // "tags":
gen.writeStartArray();               // [
gen.writeString("Java");             // "Java"
gen.writeString("Spring");           // "Spring"
gen.writeEndArray();                 // ]
gen.writeEndObject();                // }
gen.close();

String json = sw.toString();
// → {"name":"张三","age":25,"tags":["Java","Spring"]}
```

**JsonParser（反序列化）**：

```java
// 手动解析 JSON
JsonParser parser = new JsonFactory().createParser(json);

while (parser.nextToken() != null) {
    JsonToken token = parser.currentToken();

    if (token == JsonToken.FIELD_NAME) {
        String fieldName = parser.getCurrentName();
        parser.nextToken(); // 移动到值

        switch (fieldName) {
            case "name" -> System.out.println("Name: " + parser.getText());
            case "age"  -> System.out.println("Age: " + parser.getIntValue());
        }
    }
}
parser.close();
```

**性能对比**：

| API 方式 | 内存占用 | 速度 | 易用性 | 适用场景 |
|---------|---------|------|--------|---------|
| ObjectMapper（数据绑定） | 高 | 中 | ⭐⭐⭐⭐⭐ | 常规业务 |
| 树模型（JsonNode） | 中 | 中 | ⭐⭐⭐⭐ | 动态结构 |
| 流式 API | 极低 | 极快 | ⭐⭐ | 大文件、极致性能 |

---

## 8. Gson 详解

### 8.1 GsonBuilder 常用配置

```java
// 基础创建
Gson gson = new Gson();

// ⭐ 推荐通过 GsonBuilder 配置
Gson gson = new GsonBuilder()
    .setPrettyPrinting()                              // 美化输出
    .serializeNulls()                                  // 序列化 null 值（默认忽略）
    .disableHtmlEscaping()                             // 禁用 HTML 转义（= & 不转义）
    .setDateFormat("yyyy-MM-dd HH:mm:ss")             // 日期格式
    .setFieldNamingStrategy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)  // snake_case
    .excludeFieldsWithModifiers(Modifier.TRANSIENT)    // 排除 transient 字段
    .setLenient()                                      // 宽松解析
    .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())  // 注册自定义适配器
    .create();
```

### 8.2 基础用法

```java
Gson gson = new Gson();

// 序列化
User user = new User("张三", 25);
String json = gson.toJson(user);
// → {"name":"张三","age":25}

// 反序列化
User parsed = gson.fromJson(json, User.class);

// 集合类型（需要 TypeToken）
List<User> users = gson.fromJson(jsonArray, new TypeToken<List<User>>() {}.getType());

// Map 类型
Map<String, Object> map = gson.fromJson(json, new TypeToken<Map<String, Object>>() {}.getType());

// ⭐ Gson 的 TypeToken 与 Jackson 的 TypeReference 对比
// Jackson: new TypeReference<List<User>>() {}
// Gson:    new TypeToken<List<User>>() {}.getType()
```

### 8.3 @SerializedName 注解

```java
public class User {
    @SerializedName("user_name")          // 自定义 JSON 字段名
    private String userName;

    @SerializedName(value = "email", alternate = {"mail", "e-mail"})
    // alternate: 反序列化时多个字段名都能映射到该属性
    private String email;

    @SerializedName("is_active")
    private boolean active;
}

// 反序列化时以下 JSON 都能正确映射
// {"user_name":"张三","email":"a@b.com","is_active":true}
// {"user_name":"张三","mail":"a@b.com","is_active":true}    // alternate 生效
// {"user_name":"张三","e-mail":"a@b.com","is_active":true}  // alternate 生效
```

### 8.4 TypeAdapter 与 JsonSerializer/JsonDeserializer

Gson 提供两种自定义序列化机制：

| 机制 | 特点 | 适用场景 |
|------|------|---------|
| **TypeAdapter** | 流式读写，性能高 | ⭐ 推荐，高性能场景 |
| **JsonSerializer/JsonDeserializer** | 基于 JsonElement 树模型，易写 | 简单转换 |

**TypeAdapter（⭐ 推荐）**：

```java
// 自定义 LocalDate 的 TypeAdapter
public class LocalDateAdapter extends TypeAdapter<LocalDate> {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Override
    public void write(JsonWriter out, LocalDate value) throws IOException {
        out.value(value != null ? value.format(FMT) : null);
    }

    @Override
    public LocalDate read(JsonReader in) throws IOException {
        String text = in.nextString();
        return text != null ? LocalDate.parse(text, FMT) : null;
    }
}

// 注册
Gson gson = new GsonBuilder()
    .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
    .create();
```

**JsonSerializer / JsonDeserializer**：

```java
// 自定义 BigDecimal 序列化器
public class MoneySerializer implements JsonSerializer<BigDecimal> {
    @Override
    public JsonElement serialize(BigDecimal src, Type type, JsonSerializationContext ctx) {
        return new JsonPrimitive("¥" + src.setScale(2, RoundingMode.HALF_UP));
    }
}

// 自定义 BigDecimal 反序列化器
public class MoneyDeserializer implements JsonDeserializer<BigDecimal> {
    @Override
    public BigDecimal deserialize(JsonElement json, Type type, JsonDeserializationContext ctx)
            throws JsonParseException {
        String text = json.getAsString().replace("¥", "");
        return new BigDecimal(text);
    }
}

// 注册
Gson gson = new GsonBuilder()
    .registerTypeAdapter(BigDecimal.class, new MoneySerializer())
    .registerTypeAdapter(BigDecimal.class, new MoneyDeserializer())
    .create();
```

### 8.5 Gson 流式 API（JsonReader / JsonWriter）

```java
// JsonWriter：手动构建 JSON
StringWriter sw = new StringWriter();
JsonWriter writer = new JsonWriter(sw);
writer.setIndent("  ");  // 美化

writer.beginObject();              // {
writer.name("name").value("张三");  // "name":"张三"
writer.name("age").value(25);      // "age":25
writer.name("tags");               // "tags":
writer.beginArray();               // [
writer.value("Java");              // "Java"
writer.value("Spring");            // "Spring"
writer.endArray();                 // ]
writer.endObject();                // }
writer.close();

// JsonReader：手动解析 JSON
StringReader sr = new StringReader(json);
JsonReader reader = new JsonReader(sr);

reader.beginObject();
while (reader.hasNext()) {
    String name = reader.nextName();
    switch (name) {
        case "name" -> System.out.println(reader.nextString());
        case "age"  -> System.out.println(reader.nextInt());
        case "tags" -> {
            reader.beginArray();
            while (reader.hasNext()) {
                System.out.println("  tag: " + reader.nextString());
            }
            reader.endArray();
        }
        default -> reader.skipValue();  // 跳过未知字段
    }
}
reader.endObject();
reader.close();
```

---

## 9. fastjson2 详解

### 9.1 基础用法

```java
// Maven: com.alibaba.fastjson2:fastjson2

// 序列化
User user = new User("张三", 25);
String json = JSON.toJSONString(user);
// → {"name":"张三","age":25}

// 美化输出
String pretty = JSON.toJSONString(user, JSONWriter.Feature.PrettyFormat);

// 反序列化
User parsed = JSON.parseObject(json, User.class);

// 集合类型
List<User> users = JSON.parseArray(jsonArray, User.class);

// Map 类型
Map<String, Object> map = JSON.parseObject(json);

// ⭐ fastjson2 的 parseObject 返回 JSONObject（继承 Map）
JSONObject obj = JSON.parseObject(json);
String name = obj.getString("name");
int age = obj.getIntValue("age");  // 原始类型，无 null
Integer age2 = obj.getInteger("age");  // 包装类型，可能 null
```

### 9.2 @JSONField 注解

```java
public class User {

    @JSONField(name = "user_name")          // 自定义 JSON 字段名
    private String userName;

    @JSONField(serialize = false)           // 序列化时忽略
    private String password;

    @JSONField(deserialize = false)         // 反序列化时忽略
    private String remark;

    @JSONField(format = "yyyy-MM-dd HH:mm:ss")  // 日期格式
    private LocalDateTime createTime;

    @JSONField(ordinal = 1)                 // 字段顺序
    private Long id;

    @JSONField(defaultValue = "0")          // 默认值
    private Integer status;

    @JSONField(alternateNames = {"mail", "e-mail"})  // 别名（反序列化）
    private String email;
}
```

### 9.3 JSONPath 查询

⭐ fastjson2 内置 JSONPath 支持，无需额外依赖：

```java
String json = """
    {
      "store": {
        "book": [
          {"title": "Java核心技术", "price": 169},
          {"title": "高性能MySQL", "price": 128},
          {"title": "Effective Java", "price": 89}
        ],
        "location": "北京"
      }
    }
    """;

// 基本查询
String location = (String) JSONPath.extract(json, "$.store.location");
// → "北京"

// 数组元素
String firstTitle = (String) JSONPath.extract(json, "$.store.book[0].title");
// → "Java核心技术"

// 条件过滤
List<Object> cheapBooks = (List<Object>) JSONPath.extract(json,
    "$.store.book[?(@.price < 100)]");
// → [{"title":"Effective Java","price":89}]

// 提取所有标题
List<Object> titles = (List<Object>) JSONPath.extract(json,
    "$.store.book[*].title");
// → ["Java核心技术","高性能MySQL","Effective Java"]

// 常用 JSONPath 语法
// $           根节点
// .           子节点
// []          数组索引
// *           通配符
// ?()         过滤器
// @           当前节点（在过滤器中）
// ..          递归下降
```

### 9.4 特性配置

```java
// 序列化特性（JSONWriter.Feature）
String json = JSON.toJSONString(user,
    JSONWriter.Feature.PrettyFormat,           // 美化输出
    JSONWriter.Feature.WriteNulls,             // 输出 null 值
    JSONWriter.Feature.WriteBooleanAsNumber,   // boolean → 0/1
    JSONWriter.Feature.WriteBigDecimalAsString, // BigDecimal → 字符串
    JSONWriter.Feature.WriteLongAsString,      // Long → 字符串（防 JS 精度丢失）
    JSONWriter.Feature.SnakeCaseCaseInsensitive  // snake_case 输出
);

// 反序列化特性（JSONReader.Feature）
User user = JSON.parseObject(json, User.class,
    JSONReader.Feature.SupportSmartMatch,      // 智能匹配字段名（大小写不敏感）
    JSONReader.Feature.SupportAutoType,        // 支持自动类型
    JSONReader.Feature.FieldBased              // 基于字段（而非 getter/setter）
);

// ⭐ 全局配置
// 通过 JSON.config() 或创建 JSONWriter/JSONReader 时指定
```

---

## 10. JSON-B (Jakarta JSON Binding) 简介

JSON-B 是 Jakarta EE 的标准 JSON 绑定规范（JSR 367 / JSR 367），类似于 JPA 之于 ORM。

```java
// Maven: jakarta.json.bind:jakarta.json.bind-api
// 实现: org.eclipse:yasson (参考实现)

// 创建 Jsonb 实例
Jsonb jsonb = JsonbBuilder.create();

// 序列化
User user = new User("张三", 25);
String json = jsonb.toJson(user);

// 反序列化
User parsed = jsonb.fromJson(json, User.class);

// 集合类型
List<User> users = jsonb.fromJson(jsonArray, new ArrayList<User>(){}.getClass().getGenericSuperclass());

// ⭐ 自定义配置
JsonbConfig config = new JsonbConfig()
    .withFormatting(true)                                    // 美化
    .withNullValues(true)                                    // 序列化 null
    .withDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA)    // 日期格式
    .withPropertyNamingStrategy(PropertyNamingStrategy.LOWER_CASE_WITH_UNDERSCORES)  // snake_case
    .withSerializers(new CustomSerializer())                 // 自定义序列化器
    .withDeserializers(new CustomDeserializer());            // 自定义反序列化器

Jsonb jsonb = JsonbBuilder.create(config);
```

**JSON-B 注解**：

```java
public class User {
    @JsonbProperty("user_name")       // 自定义字段名
    private String userName;

    @JsonbTransient                   // 忽略
    private String password;

    @JsonbDateFormat("yyyy-MM-dd")
    private LocalDate birthDate;

    @JsonbNumberFormat("#0.00")
    private BigDecimal balance;

    @JsonbNillable                    // 该字段为 null 时也输出
    private String email;

    @JsonbPropertyOrder({"id", "name", "email"})  // 字段顺序
    private Long id;
}
```

> ⚠ JSON-B 在 Spring Boot 中不常用（Spring 默认用 Jackson），但在 Jakarta EE / MicroProfile 项目中是标准选择。

---

## 11. JSON Pointer（RFC 6901）

JSON Pointer 是一种用字符串定位 JSON 文档中特定值的标准语法。

### 语法规则

| 表达式 | 含义 | 示例值 |
|--------|------|--------|
| `""` | 整个文档 | `{...}` |
| `/foo` | 对象的 foo 键 | `foo` 的值 |
| `/foo/0` | foo 数组的第 0 个元素 | 第一个元素 |
| `/foo/bar` | 嵌套路径 | `foo.bar` 的值 |
| `/a/b` | 多级嵌套 | `a → b` |
| `/-` | 数组末尾（仅用于 Patch） | — |

**特殊字符转义**：

| 原字符 | 转义 | 说明 |
|--------|------|------|
| `~` | `~0` | 波浪号转义 |
| `/` | `~1` | 斜杠转义（避免与路径分隔符混淆） |

### Java 实现

```java
// Jakarta JSON Processing (jakarta.json)
// Maven: jakarta.json:jakarta.json-api + org.glassfish:jakarta.json

import jakarta.json.Json;
import jakarta.json.JsonPointer;
import jakarta.json.JsonStructure;
import jakarta.json.JsonValue;

String jsonStr = """
    {
      "store": {
        "book": [
          {"title": "Java核心技术", "price": 169},
          {"title": "高性能MySQL", "price": 128}
        ],
        "location": "北京"
      }
    }
    """;

JsonStructure json = Json.createReader(new StringReader(jsonStr)).read();

// 查询值
JsonPointer pointer = Json.createPointer("/store/location");
JsonValue value = pointer.getValue(json);
// → "北京"

// 查询数组元素
JsonPointer book0 = Json.createPointer("/store/book/0/title");
JsonValue title = book0.getValue(json);
// → "Java核心技术"

// ⭐ Jackson 也支持 JSON Pointer
ObjectMapper mapper = new ObjectMapper();
JsonNode root = mapper.readTree(jsonStr);
JsonNode node = root.at("/store/book/0/title");
// → "Java核心技术"

// 不存在的路径
JsonNode missing = root.at("/store/nonexistent");
// → MissingNode (不是 null！)
boolean exists = !missing.isMissingNode();
```

---

## 12. JSON Patch（RFC 6902）

JSON Patch 定义了对 JSON 文档进行原子修改的操作格式。

### 六种操作

| 操作 | op 值 | 必需字段 | 说明 |
|------|-------|---------|------|
| **添加** | `add` | path, value | 添加或替换值 |
| **删除** | `remove` | path | 删除指定路径的值 |
| **替换** | `replace` | path, value | 替换指定路径的值 |
| **移动** | `move` | from, path | 从 from 移到 path |
| **复制** | `copy` | from, path | 从 from 复制到 path |
| **测试** | `test` | path, value | 验证 path 的值是否等于 value |

### 示例

```json
// 原始文档
{
  "name": "张三",
  "age": 25,
  "tags": ["Java", "Spring"]
}

// Patch 操作
[
  { "op": "replace", "path": "/age", "value": 26 },
  { "op": "add", "path": "/email", "value": "zhangsan@example.com" },
  { "op": "add", "path": "/tags/-", "value": "MySQL" },
  { "op": "remove", "path": "/tags/0" },
  { "op": "test", "path": "/name", "value": "张三" }
]

// 结果
{
  "name": "张三",
  "age": 26,
  "tags": ["Spring", "MySQL"],
  "email": "zhangsan@example.com"
}
```

### Java 实现

```java
// 使用 zjsonpatch 库
// Maven: com.flipkart.zjsonpatch:zjsonpatch

import com.flipkart.zjsonpatch.JsonDiff;
import com.flipkart.zjsonpatch.JsonPatch;

ObjectMapper mapper = new ObjectMapper();

JsonNode source = mapper.readTree(originalJson);
JsonNode target = mapper.readTree(targetJson);

// 生成 Patch（diff）
JsonNode patch = JsonDiff.asJson(source, target);
System.out.println(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(patch));

// 应用 Patch
JsonNode result = JsonPatch.apply(patch, source);

// ⭐ 在 REST API 中使用 JSON Patch
// Spring Boot 示例
@PatchMapping(path = "/users/{id}", consumes = "application/json-patch+json")
public ResponseEntity<User> patchUser(
        @PathVariable Long id,
        @RequestBody List<Map<String, Object>> patchOperations) {

    User user = userService.findById(id);
    JsonNode source = mapper.valueToTree(user);
    JsonNode patchNode = mapper.valueToTree(patchOperations);
    JsonNode patched = JsonPatch.apply(patchNode, source);
    User updated = mapper.treeToValue(patched, User.class);
    return ResponseEntity.ok(userService.save(updated));
}
```

---

## 13. JSON Merge Patch（RFC 7396）

JSON Merge Patch 比 JSON Patch 更简单——直接用目标结构描述合并结果。

### 规则

| Merge Patch 中的值 | 效果 |
|-------------------|------|
| 非 null 值 | 替换或添加目标中的对应字段 |
| null 值 | 删除目标中的对应字段 |

### 示例

```json
// 原始文档
{
  "name": "张三",
  "age": 25,
  "email": "old@example.com",
  "tags": ["Java"]
}

// Merge Patch
{
  "age": 26,
  "email": null,
  "phone": "13800138000"
}

// 结果
{
  "name": "张三",
  "age": 26,
  "tags": ["Java"],
  "phone": "13800138000"
}
// age 被替换，email 被删除，phone 被添加
```

### Java 实现

```java
// Jakarta JSON Processing 内置支持
import jakarta.json.Json;
import jakarta.json.JsonMergePatch;
import jakarta.json.JsonValue;

JsonValue source = Json.createReader(new StringReader(originalJson)).read();
JsonValue patch = Json.createReader(new StringReader(mergePatchJson)).read();

// 应用 Merge Patch
JsonMergePatch mergePatch = Json.createMergePatch(patch);
JsonValue result = mergePatch.apply(source);

// 生成 Merge Patch（diff）
JsonMergePatch diff = Json.createMergeDiff(source, result);
JsonValue diffValue = diff.toJsonValue();

// ⭐ Spring Boot 示例
@PatchMapping(path = "/users/{id}", consumes = "application/merge-patch+json")
public ResponseEntity<User> mergePatchUser(
        @PathVariable Long id,
        @RequestBody String mergePatchJson) {

    User user = userService.findById(id);
    JsonValue source = Json.createReader(new StringReader(
        mapper.writeValueAsString(user))).read();
    JsonValue patch = Json.createReader(new StringReader(mergePatchJson)).read();

    JsonMergePatch mergePatch = Json.createMergePatch(patch);
    JsonValue result = mergePatch.apply(source);

    User updated = mapper.readValue(result.toString(), User.class);
    return ResponseEntity.ok(userService.save(updated));
}
```

### JSON Patch vs JSON Merge Patch 对比

| | JSON Patch (RFC 6902) | JSON Merge Patch (RFC 7396) |
|--|----------------------|---------------------------|
| 格式 | 操作数组 | 简化的目标结构 |
| 复杂度 | 较高 | 简单 |
| 数组操作 | 精确（按索引） | ⚠ 只能整体替换，不能按元素合并 |
| null 语义 | 不含 null | null = 删除字段 |
| 原子性 | 操作按顺序执行 | 一次性合并 |
| 适用场景 | 复杂修改、数组操作 | 简单字段更新 |

---

## 14. JSON5 简介与差异

JSON5 是 JSON 的超集，旨在让 JSON 更适合人类编写（如配置文件）。

### JSON5 扩展特性

| 特性 | JSON | JSON5 |
|------|------|-------|
| 对象键引号 | 必须双引号 | 可省略（标识符时） |
| 字符串引号 | 只能双引号 | 单引号或双引号 |
| 尾逗号 | 不允许 | ✅ 允许 |
| 注释 | 不允许 | ✅ 单行 `//` 和多行 `/* */` |
| 多行字符串 | 不允许 | ✅ 反斜杠续行 |
| 数字格式 | 有限制 | ✅ 十六进制 `0xFF`、前导/尾随小数点 `.5`、正号 `+5`、科学计数法 `1e2` |
| NaN/Infinity | 不允许 | ✅ `NaN`, `Infinity`, `-Infinity` |

### 示例

```json5
{
  // 这是注释
  name: '张三',           // 键可省略引号，值可用单引号
  age: 25,
  hobbies: [
    'Java',
    'Spring',             // 尾逗号 OK
  ],
  description: '这是一段\
很长的文字',               // 多行字符串
  score: .95,             // 前导小数点
  hex: 0xFF,              // 十六进制
  invalid: NaN,           // NaN
  infinity: Infinity,     // Infinity
}
```

⚠ **JSON5 不适合 API 数据交换**，仅适合配置文件。生产环境 API 仍应使用标准 JSON。

```java
// Java 中解析 JSON5
// Maven: com.github.javadev:json5-java (或使用 Node.js 的 json5 包)

// ⭐ 实际项目中，配置文件推荐用 YAML 而非 JSON5
// YAML 同样支持注释、多行字符串，且生态更成熟
```

---

## 15. YAML 与 JSON 的关系

### YAML 是 JSON 的超集

⭐ 任何合法的 JSON 文档都是合法的 YAML 文档（YAML 1.2 规范）。

```yaml
# 以下是合法的 YAML，同时也是合法的 JSON
name: 张三
age: 25
tags:
  - Java
  - Spring
```

```json
// 等价的 JSON
{"name":"张三","age":25,"tags":["Java","Spring"]}
```

### YAML 额外能力

| 特性 | JSON | YAML |
|------|------|------|
| 注释 | ❌ | ✅ `# 注释` |
| 多行字符串 | ❌ | ✅ `|` 和 `>` |
| 锚点与引用 | ❌ | ✅ `&anchor` / `*alias` |
| 显式类型标签 | ❌ | ✅ `!!int`、`!!float` 等 |
| 文档分隔 | ❌ | ✅ `---` |
| 引用其他节点 | ❌ | ✅ 合并键 `<<:` |

### Java 中 YAML 与 JSON 互转

```java
// 使用 Jackson 的 YAML 模块
// Maven: com.fasterxml.jackson.dataformat:jackson-dataformat-yaml

ObjectMapper yamlMapper = new ObjectMapper(new YAMLFactory());
ObjectMapper jsonMapper = new ObjectMapper();

// YAML → Java 对象
Config config = yamlMapper.readValue(yamlFile, Config.class);

// Java 对象 → YAML
String yaml = yamlMapper.writeValueAsString(config);

// YAML → JSON（互转）
Object pojo = yamlMapper.readValue(yamlString, Object.class);
String json = jsonMapper.writeValueAsString(pojo);

// JSON → YAML
Object pojo = jsonMapper.readValue(jsonString, Object.class);
String yaml = yamlMapper.writeValueAsString(pojo);
```

---

## 16. Protocol Buffers / MessagePack 等二进制格式对比

### 格式对比

| | JSON | Protocol Buffers | MessagePack | CBOR | Avro |
|--|------|-----------------|-------------|------|------|
| 类型 | 文本 | 二进制 | 二进制 | 二进制 | 二进制 |
| 可读性 | ⭐⭐⭐⭐⭐ | ❌ | ❌ | ❌ | ❌ |
| 体积 | 大 | 小 | 中 | 中 | 小 |
| 解析速度 | 中 | 极快 | 快 | 快 | 极快 |
| Schema | 可选 | 必须（.proto） | 不需要 | 不需要 | 必须（.avsc） |
| 前后兼容 | 好 | 好 | — | — | 好 |
| 语言支持 | 全部 | 全部 | 全部 | 全部 | 全部 |
| 典型场景 | REST API | gRPC、微服务内部 | 缓存、MQ | IoT、CoAP | 大数据、Kafka |

### Java 中使用 MessagePack

```java
// Maven: org.msgpack:jackson-dataformat-msgpack

ObjectMapper msgpackMapper = new ObjectMapper(new MessagePackFactory());
ObjectMapper jsonMapper = new ObjectMapper();

// Java 对象 → MessagePack 字节
User user = new User("张三", 25);
byte[] msgpackBytes = msgpackMapper.writeValueAsBytes(user);

// MessagePack 字节 → Java 对象
User parsed = msgpackMapper.readValue(msgpackBytes, User.class);

// MessagePack ↔ JSON 互转
Object pojo = msgpackMapper.readValue(msgpackBytes, Object.class);
String json = jsonMapper.writeValueAsString(pojo);
```

### 选择建议

| 场景 | 推荐格式 |
|------|---------|
| 公开 API、前后端通信 | ⭐ JSON |
| 微服务内部通信（高性能） | Protocol Buffers / gRPC |
| Redis/MQ 缓存 | MessagePack（体积小、速度快） |
| IoT 设备通信 | CBOR |
| 大数据存储 | Avro |
| 需要人类可读的配置 | JSON / YAML |

---

## 17. 大文件 JSON 处理策略

### 17.1 问题分析

| 文件大小 | 策略 | 内存占用 |
|---------|------|---------|
| < 10MB | ObjectMapper 正常处理 | ~文件大小 × 3~5 |
| 10MB ~ 100MB | 流式解析 | ~常数级 |
| > 100MB | 流式 + 分片 | ~常数级 |

### 17.2 Jackson Streaming API 处理大文件

⭐ 核心思路：逐 Token 读取，只保留需要的对象在内存中。

```java
// 示例：从一个大 JSON 数组中逐个读取对象
// 文件格式: [{"id":1,...}, {"id":2,...}, ...]

public List<User> parseLargeUserArray(Path filePath) throws IOException {
    List<User> result = new ArrayList<>();
    try (JsonParser parser = new JsonFactory().createParser(filePath.toFile())) {
        // 期望 [
        if (parser.nextToken() != JsonToken.START_ARRAY) {
            throw new IllegalStateException("Expected array");
        }

        // 逐个读取对象
        while (parser.nextToken() != JsonToken.END_ARRAY) {
            // 使用 readValueAs 只反序列化当前对象
            User user = parser.readValueAs(User.class);
            result.add(user);

            // ⭐ 批量处理：每 1000 条处理一次并清空
            if (result.size() >= 1000) {
                processBatch(result);
                result.clear();
            }
        }
    }
    if (!result.isEmpty()) {
        processBatch(result);
    }
    return result;
}
```

### 17.3 分片处理

```java
// 将大文件拆分为小文件
public void splitLargeJson(Path input, Path outputDir, int batchSize) throws IOException {
    try (JsonParser parser = new JsonFactory().createParser(input.toFile())) {
        parser.nextToken(); // skip [

        int fileIndex = 0;
        int itemCount = 0;
        ObjectMapper mapper = new ObjectMapper();
        List<JsonNode> batch = new ArrayList<>();

        while (parser.nextToken() != JsonToken.END_ARRAY) {
            JsonNode node = parser.readValueAsTree();
            batch.add(node);
            itemCount++;

            if (batch.size() >= batchSize) {
                Path shard = outputDir.resolve("shard_" + fileIndex++ + ".json");
                mapper.writeValue(shard.toFile(), batch);
                batch.clear();
            }
        }

        if (!batch.isEmpty()) {
            Path shard = outputDir.resolve("shard_" + fileIndex + ".json");
            mapper.writeValue(shard.toFile(), batch);
        }
    }
}
```

### 17.4 大文件写入

```java
// 流式写入大 JSON 数组
public void writeLargeUserArray(Path filePath, Iterator<User> users) throws IOException {
    try (JsonGenerator gen = new JsonFactory().createGenerator(filePath.toFile())) {
        gen.writeStartArray();

        while (users.hasNext()) {
            User user = users.next();
            // 逐个序列化，不需要把所有对象放在内存中
            gen.writeObject(user);
        }

        gen.writeEndArray();
    }
}
```

⚠ 大文件处理注意事项：

```java
// ❌ 错误：一次性读取整个大文件
String hugeJson = Files.readString(Path.of("huge.json"));  // OOM!
List<User> all = mapper.readValue(hugeJson, new TypeReference<List<User>>() {});

// ⭐ 正确：流式处理
// 1. 用 JsonParser 逐 Token 读取
// 2. 批量处理 + 批量写入数据库
// 3. 及时释放内存

// ⭐ 如果 JSON 不是数组而是超大对象，按字段名过滤
try (JsonParser parser = new JsonFactory().createParser(file)) {
    while (parser.nextToken() != null) {
        if (parser.currentToken() == JsonToken.FIELD_NAME) {
            String fieldName = parser.getCurrentName();
            if ("importantField".equals(fieldName)) {
                parser.nextToken();
                ImportantData data = parser.readValueAs(ImportantData.class);
                // 只处理需要的字段
            } else {
                parser.nextToken();
                parser.skipChildren();  // 跳过不需要的字段
            }
        }
    }
}
```

---

## 18. JSON 安全

### 18.1 JSON 劫持

⚠ 早期浏览器 `<script>` 标签可以跨域加载 JSON，攻击者通过重写 Array 构造器窃取数据。

```javascript
// 攻击者在恶意页面中：
Array.prototype.constructor = function() {
    // 窃取 JSON 数据
    stealData(this);
};
<script src="https://victim.com/api/user/info"></script>
```

⭐ 防御措施：

```java
// 方案1：使 JSON 不是合法的 JS 表段（⭐ 推荐，现代 API 普遍采用）
// 在响应前加上 )]}',\n 前缀
@GetMapping("/api/user/info")
public String getUserInfo() {
    String json = mapper.writeValueAsString(user);
    return ")]}',\n" + json;  // 不是合法 JS，<script> 加载会报错
}

// 方案2：始终使用 POST 请求返回敏感 JSON（<script> 只能 GET）
@PostMapping("/api/user/info")
public User getUserInfo() { ... }

// 方案3：设置正确的 Content-Type
// Content-Type: application/json（不是 text/javascript）
```

### 18.2 JSON 注入

⚠ 如果 JSON 字符串中包含用户输入且未正确转义，可能导致 JSON 结构被篡改。

```java
// ❌ 危险：手动拼接 JSON
String json = "{\"name\":\"" + userName + "\",\"role\":\"user\"}";
// 如果 userName = '","role":"admin","x":"' → 注入成功！
// → {"name":"","role":"admin","x":"","role":"user"}

// ⭐ 安全：使用库来序列化
String json = mapper.writeValueAsString(Map.of(
    "name", userName,
    "role", "user"
));  // Jackson 自动转义特殊字符
```

### 18.3 XSS 与 JSON

⚠ JSON 响应被嵌入 HTML 页面时，`<script>` 标签可能被提前关闭。

```java
// ❌ 危险场景：JSON 中包含 </script>
String json = "{\"content\":\"</script><script>alert('xss')</script>\"}";
// 在 HTML 中：
// <script>var data = {"content":"</script><script>alert('xss')</script>"};</script>
// 浏览器会在第一个 </script> 处截断！

// ⭐ 防御1：转义斜杠
mapper.configure(JsonGenerator.Feature.ESCAPE_FORWARD_SLASHES, true);
// → {"content":"<\/script><script>alert('xss')<\/script>"}

// ⭐ 防御2：设置 Content-Type 为 application/json
response.setContentType("application/json");

// ⭐ 防御3：设置 X-Content-Type-Options: nosniff
response.setHeader("X-Content-Type-Options", "nosniff");

// ⭐ 防御4：使用 CSP 头
response.setHeader("Content-Security-Policy", "default-src 'self'");
```

### 18.4 反序列化安全

```java
// ❌ 危险：Jackson 的默认多态反序列化（enableDefaultTyping）
// 攻击者可利用已知漏洞类（如 CommonsCollections）执行任意代码
mapper.enableDefaultTyping();  // 绝对不要用！

// ⭐ 安全做法：
// 1. 使用 @JsonTypeInfo + @JsonSubTypes 显式声明允许的类型
// 2. 禁用 autoType
// 3. fastjson2 的 autoType 安全配置
// JSON.config(JSONReader.Feature.SafeMode);  // 只允许已知类型

// ⭐ Jackson 安全配置
mapper.configure(MapperFeature.BLOCK_UNSAFE_POLYMORPHIC_BASE_TYPES, true);
// 或使用白名单
PolymorphicTypeValidator ptv = BasicPolymorphicTypeValidator.builder()
    .allowIfBaseType(MyBaseClass.class)
    .build();
ObjectMapper mapper = new ObjectMapper();
mapper.activateDefaultTyping(ptv, ObjectMapper.DefaultTyping.NON_FINAL);
```

---

## 19. 常见陷阱与调试

### 19.1 重复键处理

⚠ JSON 规范不禁止重复键，但行为未定义。不同库处理方式不同：

```java
String json = "{\"name\":\"张三\",\"name\":\"李四\"}";

// Jackson：后值覆盖前值
ObjectMapper mapper = new ObjectMapper();
Map<String, Object> map = mapper.readValue(json, Map.class);
System.out.println(map.get("name"));  // → "李四"

// Gson：也是后值覆盖
Gson gson = new Gson();
Map<String, Object> map2 = gson.fromJson(json, Map.class);
System.out.println(map2.get("name"));  // → "李四"

// ⭐ 检测重复键（Jackson）
mapper.enable(JsonParser.Feature.STRICT_DUPLICATE_DETECTION);
// 遇到重复键会抛出 JsonParseException
```

### 19.2 编码问题

```java
// ❌ 常见错误：GBK 编码的 JSON 文件用 UTF-8 读取
// java.io.CharConversionException: Invalid UTF-8 middle byte

// ⭐ 解决方案：始终显式指定 UTF-8
String json = Files.readString(Path.of("data.json"), StandardCharsets.UTF_8);

// 如果文件确实是 GBK 编码
String jsonGbk = Files.readString(Path.of("data.json"), Charset.forName("GBK"));
// 先转为 UTF-8 再处理
```

### 19.3 日期格式混乱

```java
// ❌ 常见问题：前后端日期格式不一致
// 后端输出: "2026-06-02T14:30:00" (LocalDateTime)
// 前端期望: "2026-06-02 14:30:00" 或时间戳 1748849400000

// ⭐ 统一方案1：全局配置 ISO 8601 格式
ObjectMapper mapper = new ObjectMapper();
mapper.registerModule(new JavaTimeModule());
mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
// → "2026-06-02T14:30:00"

// ⭐ 统一方案2：自定义格式
@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai")
private LocalDateTime createTime;
// → "2026-06-02 14:30:00"

// ⭐ 统一方案3：Spring Boot 全局配置
// application.yml:
// spring:
//   jackson:
//     date-format: yyyy-MM-dd HH:mm:ss
//     time-zone: Asia/Shanghai

// ⚠ 时区陷阱
LocalDateTime ldt = LocalDateTime.now();           // 无时区
ZonedDateTime zdt = ZonedDateTime.now();           // 有时区
Instant instant = Instant.now();                    // UTC
// 序列化时务必明确时区
```

### 19.4 循环引用

```java
// ❌ 循环引用导致无限递归 → StackOverflowError
public class Department {
    private String name;
    private List<Employee> employees;  // → Employee → Department → ...
}

public class Employee {
    private String name;
    private Department department;     // → Department → Employee → ...
}

// ⭐ 解决方案1：@JsonIgnore 打断循环
public class Employee {
    private String name;
    @JsonIgnore
    private Department department;
}

// ⭐ 解决方案2：@JsonManagedReference / @JsonBackReference
public class Department {
    @JsonManagedReference
    private List<Employee> employees;  // 正常序列化
}

public class Employee {
    @JsonBackReference
    private Department department;     // 反序列化时填充，序列化时忽略
}

// ⭐ 解决方案3：@JsonIdentityInfo（双向都输出，用 id 引用）
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class Department {
    private Long id;
    private String name;
    private List<Employee> employees;
}

@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class Employee {
    private Long id;
    private String name;
    private Department department;
}
// 第一次出现完整对象，后续只输出 id：{"id":1,"name":"技术部"}
```

### 19.5 null vs 缺失字段

⚠ JSON 中 `null` 和字段缺失在语义上不同，但 Java 中可能混淆：

```java
// JSON 1: 字段为 null
{"name": "张三", "email": null}

// JSON 2: 字段缺失
{"name": "张三"}

// Java 中默认行为
public class User {
    private String name;
    private String email;
}
// 两种情况 email 都是 null！无法区分。

// ⭐ 区分方案1：使用 Optional（不推荐用于字段，但可用于 DTO）
public class UserDTO {
    private String name;
    private Optional<String> email;  // Optional.empty() = 缺失，Optional.of(null) 不应出现
}

// ⭐ 区分方案2：使用 JsonNode 的 has() 方法
JsonNode node = mapper.readTree(json);
if (node.has("email")) {
    // 字段存在（可能为 null）
    if (!node.get("email").isNull()) {
        String email = node.get("email").asText();
    }
} else {
    // 字段缺失
}

// ⭐ 区分方案3：自定义 setter 标记
public class User {
    private String name;
    private String email;
    private boolean emailSet = false;  // 标记字段是否被设置

    public void setEmail(String email) {
        this.email = email;
        this.emailSet = true;
    }
}

// ⭐ 区分方案4：Jackson 的 Nulls 配置
// 反序列化时遇到 null 不调用 setter
mapper.configOverride(String.class)
    .setSetterInfo(JsonSetter.Value.forValueNulls(Nulls.SKIP));
```

---

## 20. 性能优化

### 20.1 ObjectMapper 对象池

```java
// ❌ 错误：每次请求创建新的 ObjectMapper（开销大）
public String toJson(Object obj) {
    ObjectMapper mapper = new ObjectMapper();  // 每次创建 ~几毫秒
    return mapper.writeValueAsString(obj);
}

// ⭐ 正确：复用 ObjectMapper（线程安全）
public class JsonUtils {
    private static final ObjectMapper MAPPER = new ObjectMapper()
        .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
        .registerModule(new JavaTimeModule());

    public static String toJson(Object obj) {
        return MAPPER.writeValueAsString(obj);
    }

    public static <T> T fromJson(String json, Class<T> type) {
        return MAPPER.readValue(json, type);
    }
}
```

### 20.2 预编译 TypeReference

```java
// ❌ 每次 new TypeReference 都创建匿名类实例
List<User> users = mapper.readValue(json, new TypeReference<List<User>>() {});
// new TypeReference<>() 会触发类加载 + 类型解析

// ⭐ 预编译为静态字段
public class TypeRefs {
    public static final TypeReference<List<User>> USER_LIST = new TypeReference<>() {};
    public static final TypeReference<Map<String, User>> USER_MAP = new TypeReference<>() {};
}

// 使用
List<User> users = mapper.readValue(json, TypeRefs.USER_LIST);
```

### 20.3 选择合适的库

| 场景 | 推荐库 | 原因 |
|------|--------|------|
| Spring Boot 项目 | ⭐ Jackson | 内置、生态完善 |
| Android 项目 | Gson | 体积小、Google 官方 |
| 高性能场景 | fastjson2 | 性能最优 |
| 大文件处理 | Jackson Streaming | 流式 API 成熟 |
| 简单场景 | Jackson / Gson | 都可以 |

### 20.4 其他优化技巧

```java
// ⭐ 1. 关闭不需要的特性
ObjectMapper mapper = new ObjectMapper();
mapper.disable(SerializationFeature.INDENT_OUTPUT);     // 关闭美化
mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);  // 按需
mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);  // 忽略未知

// ⭐ 2. 使用字节流而非字符串（避免编码转换开销）
// 写入
mapper.writeValue(outputStream, user);       // 比 writeValueAsString 快

// 读取
User user = mapper.readValue(inputStream, User.class);  // 比 readValue(String) 快

// ⭐ 3. 使用 JsonGenerator/JsonParser 替代 ObjectMapper（极致性能）
// 见第 7.8 节

// ⭐ 4. 缓存序列化结果（对不变对象）
// 如果同一个对象需要多次序列化，缓存 JSON 字符串
private final Map<User, String> jsonCache = new ConcurrentHashMap<>();

// ⭐ 5. 选择合适的 JSON 字段策略
mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);     // 减少 JSON 体积
mapper.setSerializationInclusion(JsonInclude.Include.NON_EMPTY);    // 更激进（空集合也不输出）
```

---

## 21. 更多实战示例

### 21.1 嵌套泛型反序列化

```java
// 通用 API 响应类
public class ApiResponse<T> {
    private int code;
    private String message;
    private T data;
    // getter/setter...
}

// 嵌套泛型：ApiResponse<List<User>>
String json = """
    {
      "code": 200,
      "message": "success",
      "data": [
        {"name": "张三", "age": 25},
        {"name": "李四", "age": 30}
      ]
    }
    """;

// ⭐ Jackson 方式
ObjectMapper mapper = new ObjectMapper();
ApiResponse<List<User>> response = mapper.readValue(json,
    new TypeReference<ApiResponse<List<User>>>() {});

// ⭐ fastjson2 方式
Type type = new TypeReference<ApiResponse<List<User>>>() {}.getType();
ApiResponse<List<User>> response = JSON.parseObject(json, type);

// ⭐ Gson 方式
Type type = new TypeToken<ApiResponse<List<User>>>() {}.getType();
ApiResponse<List<User>> response = gson.fromJson(json, type);

// ⭐ 动态泛型（运行时确定类型）
public <T> ApiResponse<T> parseResponse(String json, Class<T> dataType) {
    JavaType javaType = mapper.getTypeFactory()
        .constructParametricType(ApiResponse.class, dataType);
    return mapper.readValue(json, javaType);
}

// 使用
ApiResponse<User> resp = parseResponse(json, User.class);
ApiResponse<List<User>> resp2 = parseResponse(json,
    mapper.getTypeFactory().constructCollectionType(List.class, User.class));
```

### 21.2 动态 JSON 处理

```java
// 场景：JSON 结构不固定，字段名是动态的

// ⭐ 方案1：用 Map 接收
Map<String, Object> dynamic = mapper.readValue(json, Map.class);

// ⭐ 方案2：用 JsonNode 树模型（推荐）
JsonNode root = mapper.readTree(json);

// 遍历所有字段
Iterator<Map.Entry<String, JsonNode>> fields = root.fields();
while (fields.hasNext()) {
    Map.Entry<String, JsonNode> field = fields.next();
    String key = field.getKey();
    JsonNode value = field.getValue();

    if (value.isTextual()) {
        System.out.println(key + " = " + value.asText());
    } else if (value.isInt()) {
        System.out.println(key + " = " + value.asInt());
    } else if (value.isArray()) {
        for (JsonNode item : value) {
            System.out.println(key + "[] = " + item);
        }
    }
}

// ⭐ 方案3：用 JsonNode 深度路径查询
JsonNode node = root.at("/data/items/0/name");  // JSON Pointer

// ⭐ 方案4：动态构建 JSON
ObjectNode root = mapper.createObjectNode();
root.put("timestamp", System.currentTimeMillis());
ArrayNode items = root.putArray("items");
for (Item item : itemList) {
    ObjectNode itemNode = items.addObject();
    itemNode.put("id", item.getId());
    itemNode.put("name", item.getName());
}
```

### 21.3 条件序列化

```java
// 场景：根据条件决定是否序列化某个字段

// ⭐ 方案1：@JsonInclude（基于值过滤）
public class User {
    @JsonInclude(JsonInclude.Include.NON_NULL)          // null 不输出
    private String email;

    @JsonInclude(JsonInclude.Include.NON_EMPTY)         // null/空字符串/空集合不输出
    private List<String> tags;

    @JsonInclude(JsonInclude.Include.CUSTOM, valueFilter = ZeroFilter.class)
    private Integer score;                               // 0 不输出
}

public class ZeroFilter {
    @Override
    public boolean equals(Object obj) {
        return obj instanceof Integer && (int) obj == 0;
    }
}

// ⭐ 方案2：自定义 StdSerializer（完全控制）
public class UserSerializer extends StdSerializer<User> {
    public UserSerializer() { super(User.class); }

    @Override
    public void serialize(User user, JsonGenerator gen, SerializerProvider provider)
            throws IOException {
        gen.writeStartObject();
        gen.writeStringField("name", user.getName());

        // 条件输出
        if (user.getAge() > 0) {
            gen.writeNumberField("age", user.getAge());
        }
        if (user.getEmail() != null && !user.getEmail().isEmpty()) {
            gen.writeStringField("email", user.getEmail());
        }

        gen.writeEndObject();
    }
}

// ⭐ 方案3：@JsonView（按视图过滤，见 7.5 节）

// ⭐ 方案4：全局配置
ObjectMapper mapper = new ObjectMapper();
mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);  // 全局 null 不输出

// ⭐ 方案5：Gson 的 ExclusionStrategy
Gson gson = new GsonBuilder()
    .addSerializationExclusionStrategy(new ExclusionStrategy() {
        @Override
        public boolean shouldSkipField(FieldAttributes f) {
            try {
                Object value = f.get(obj);
                return value == null || (value instanceof Number && ((Number) value).doubleValue() == 0);
            } catch (IllegalAccessException e) {
                return false;
            }
        }
        @Override
        public boolean shouldSkipClass(Class<?> clazz) { return false; }
    })
    .create();
```

---

## 22. JSON 验证与格式化

### 在线工具

- **JSONLint** — jsonlint.com（验证 + 格式化）
- **JSON Editor Online** — jsoneditoronline.org（可视化编辑）

### 命令行

```bash
# Python（几乎所有系统都有）
cat data.json | python -m json.tool

# Node.js
echo '{"a":1}' | npx json

# jq（Linux/Mac 推荐）
cat data.json | jq .
cat data.json | jq '.books[] | .title'
```

### IDEA 内置

- 粘贴 JSON 到 `.json` 文件 → 自动格式化
- `Ctrl+Alt+L`（Windows）/ `Cmd+Opt+L`（Mac）格式化 JSON
- `Edit → Paste Special → Paste as Java Class`（从 JSON 生成 Java 类）

---

## 23. JSON Schema（数据验证）

类似 XML 的 XSD，JSON Schema 定义 JSON 数据的合法结构。

```json
{
  "$schema": "https://json-schema.org/draft/2020-12/schema",
  "type": "object",
  "required": ["name", "age"],
  "properties": {
    "name": { "type": "string", "minLength": 1 },
    "age": { "type": "integer", "minimum": 0, "maximum": 150 },
    "email": { "type": "string", "format": "email" },
    "tags": {
      "type": "array",
      "items": { "type": "string" }
    }
  }
}
```

**Java 验证**（Spring Boot 用 Bean Validation，无需手动校验 JSON Schema）：

```java
// Spring Boot 中用 @Valid + Bean Validation 注解
public class UserDTO {
    @NotBlank
    private String name;

    @Min(0) @Max(150)
    private int age;

    @Email
    private String email;
}
```

**使用 JSON Schema 库验证**：

```java
// Maven: com.networknt:json-schema-validator

import com.networknt.schema.JsonSchema;
import com.networknt.schema.JsonSchemaFactory;
import com.networknt.schema.SpecVersion;
import com.networknt.schema.ValidationMessage;

JsonSchemaFactory factory = JsonSchemaFactory.getInstance(SpecVersion.VersionFlag.V202012);
JsonSchema schema = factory.getSchema(schemaInputStream);

JsonNode data = mapper.readTree(dataInputStream);
Set<ValidationMessage> errors = schema.validate(data);

for (ValidationMessage error : errors) {
    System.out.println(error.getPath() + ": " + error.getMessage());
}
```

---

## 24. JSON vs XML 速查对比

| | JSON | XML |
|--|------|-----|
| 语法 | `{}` `[]` 键值对 | `<tag>` 标签 |
| 文件大小 | 小 | 大（标签冗余） |
| 数据类型 | 原生 number/boolean/null | 全部文本 |
| 数组 | `[1, 2, 3]` | `<item>1</item><item>2</item>` |
| 注释 | 不支持 | `<!-- -->` |
| 命名空间 | 不支持 | `xmlns:xxx` |
| Schema | JSON Schema | DTD / XSD |
| 主要场景 | REST API、前后端 | 配置、SOAP、文档 |
| Java 解析 | Jackson / Gson（第三方） | DOM / StAX / SAX（内置） |
| 浏览器展示 | 需插件 | 原生支持 |

**选择建议**：
- API 数据交换 → **JSON**（体积小、解析快、前后端一致）
- 配置文件 → **XML** 或 **YAML**（YAML 是 JSON 的超集，更可读）
- 企业系统集成（SOAP） → **XML**

---

## 25. 常见 JSON 格式

### REST API 成功响应

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 1,
    "name": "张三"
  }
}
```

### REST API 错误响应

```json
{
  "code": 404,
  "message": "用户不存在",
  "errors": [
    { "field": "userId", "reason": "NOT_FOUND" }
  ]
}
```

### Spring Boot 默认错误格式

```json
{
  "timestamp": "2026-06-02T06:30:00.000+00:00",
  "status": 404,
  "error": "Not Found",
  "path": "/api/users/999"
}
```

### JWT Token（JSON Web Token）

```
eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ6aGFuZ3NhbiIsInJvbGUiOiJhZG1pbiJ9.xxx
```
三段 Base64 编码的 JSON：`Header.Payload.Signature`

---

## 附录：Maven 依赖速查

```xml
<!-- Jackson（Spring Boot 已内置，无需额外引入） -->
<dependency>
    <groupId>com.fasterxml.jackson.core</groupId>
    <artifactId>jackson-databind</artifactId>
    <version>2.17.0</version>
</dependency>
<!-- Jackson java.time 支持 -->
<dependency>
    <groupId>com.fasterxml.jackson.datatype</groupId>
    <artifactId>jackson-datatype-jsr310</artifactId>
    <version>2.17.0</version>
</dependency>
<!-- Jackson YAML 支持 -->
<dependency>
    <groupId>com.fasterxml.jackson.dataformat</groupId>
    <artifactId>jackson-dataformat-yaml</artifactId>
    <version>2.17.0</version>
</dependency>

<!-- Gson -->
<dependency>
    <groupId>com.google.code.gson</groupId>
    <artifactId>gson</artifactId>
    <version>2.10.1</version>
</dependency>

<!-- fastjson2 -->
<dependency>
    <groupId>com.alibaba.fastjson2</groupId>
    <artifactId>fastjson2</artifactId>
    <version>2.0.47</version>
</dependency>

<!-- JSON-B (Jakarta JSON Binding) -->
<dependency>
    <groupId>jakarta.json.bind</groupId>
    <artifactId>jakarta.json.bind-api</artifactId>
    <version>3.0.0</version>
</dependency>
<dependency>
    <groupId>org.eclipse</groupId>
    <artifactId>yasson</artifactId>
    <version>3.0.3</version>
</dependency>

<!-- Jakarta JSON Processing (JSON Pointer / Patch / Merge Patch) -->
<dependency>
    <groupId>jakarta.json</groupId>
    <artifactId>jakarta.json-api</artifactId>
    <version>2.1.3</version>
</dependency>
<dependency>
    <groupId>org.glassfish</groupId>
    <artifactId>jakarta.json</artifactId>
    <version>2.0.1</version>
</dependency>

<!-- JSON Patch -->
<dependency>
    <groupId>com.flipkart.zjsonpatch</groupId>
    <artifactId>zjsonpatch</artifactId>
    <version>0.4.16</version>
</dependency>

<!-- JSON Schema Validator -->
<dependency>
    <groupId>com.networknt</groupId>
    <artifactId>json-schema-validator</artifactId>
    <version>1.4.0</version>
</dependency>

<!-- MessagePack -->
<dependency>
    <groupId>org.msgpack</groupId>
    <artifactId>jackson-dataformat-msgpack</artifactId>
    <version>0.9.8</version>
</dependency>
```
