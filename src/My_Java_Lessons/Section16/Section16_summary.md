# My_Java_Lessons.Section16 XML 与 JSON - 知识总结

## 📖 章节概述

XML 和 JSON 是两种最常见的结构化数据格式。XML 历史悠久，JSON 是现代 API 的主流。

| | XML | JSON |
|--|-----|------|
| 全称 | eXtensible Markup Language | JavaScript Object Notation |
| 目的 | 描述数据结构 | 描述数据结构 |
| 语法风格 | 标签 `<book>...</book>` | 键值对 `{"book": {}}` |
| 主要场景 | 配置文件、SOAP、文档 | REST API、前后端交互 |
| 文件大小 | 较大（标签冗余） | 较小 |
| Schema 验证 | DTD / XSD（成熟） | JSON Schema（较新） |

---

## 核心知识

### 1. XML 基础语法

```xml
<?xml version="1.0" encoding="UTF-8"?>       <!-- 声明 -->
<bookstore>                                    <!-- 根元素（必须有且只有一个） -->
    <book category="编程" isbn="978-xxx">      <!-- 元素 + 属性 -->
        <title>Java核心技术</title>             <!-- 子元素 -->
        <price>169.00</price>
    </book>
</bookstore>
```

**关键规则**：
- 有且只有一个根元素
- 标签必须正确闭合（`<tag>` ... `</tag>` 或 `<tag/>`）
- 属性值必须用引号包裹
- 标签名区分大小写
- 特殊字符需转义：`&amp;` `&lt;` `&gt;` `&quot;` `&apos;`

### 2. Java 处理 XML 的四种方式

```mermaid
graph TB
    A[XML 文件] --> B{选择解析方式}
    B -->|"小文件 + 需修改"| C[DOM]
    B -->|"快速定位节点"| D[XPath]
    B -->|"大文件 / 流式"| E[StAX]
    B -->|"大文件只读扫描"| F[SAX]

    C --> C1["整个文档加载为树<br/>随机访问、可修改<br/>内存消耗大"]
    D --> D1["XML 的查询语言<br/>类似 SQL 之于数据库"]
    E --> E1["拉模式，程序控制节奏<br/>省内存 + 灵活<br/>⭐ 推荐方式"]
    F --> F1["推模式，回调驱动<br/>最省内存<br/>不能随机访问"]
```

### 3. DOM 解析 —— 树结构

```java
// 解析
DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
Document doc = factory.newDocumentBuilder().parse(new File("data.xml"));

// 遍历
NodeList books = doc.getElementsByTagName("book");
for (int i = 0; i < books.getLength(); i++) {
    Element book = (Element) books.item(i);
    String title = book.getElementsByTagName("title").item(0).getTextContent();
    String isbn = book.getAttribute("isbn");
}
```

### 4. XPath —— XML 的 SQL

| 表达式 | 含义 |
|--------|------|
| `/bookstore/book` | 所有 book 元素 |
| `//book[@category='编程']` | category 为"编程"的 book |
| `//title/text()` | 所有 title 的文本内容 |
| `//book[price > 100]` | price > 100 的 book |
| `count(//book)` | book 总数 |
| `sum(//book/price)` | 价格总和 |

```java
XPath xpath = XPathFactory.newInstance().newXPath();
String count = xpath.evaluate("count(//book)", doc);
NodeList nodes = (NodeList) xpath.evaluate("//book[@category='编程']", doc, XPathConstants.NODESET);
```

### 5. StAX —— 流式解析（推荐）

```java
// 读取
XMLStreamReader reader = XMLInputFactory.newInstance()
    .createXMLStreamReader(new FileInputStream("data.xml"));
while (reader.hasNext()) {
    int event = reader.next();
    if (event == XMLStreamConstants.START_ELEMENT) {
        if ("title".equals(reader.getLocalName())) {
            System.out.println(reader.getElementText());
        }
    }
}

// 写出
XMLStreamWriter writer = XMLOutputFactory.newInstance()
    .createXMLStreamWriter(outputStream);
writer.writeStartDocument("UTF-8", "1.0");
writer.writeStartElement("root");
writer.writeAttribute("name", "value");
writer.writeEndElement();
writer.writeEndDocument();
```

### 6. 安全 —— XXE 防护

**XXE（XML External Entity）攻击**是 XML 解析中最常见的安全问题：

```xml
<!-- 恶意 XML：读取服务器文件 -->
<!DOCTYPE foo [
  <!ENTITY xxe SYSTEM "file:///etc/passwd">
]>
<data>&xxe;</data>
```

**XXE 防护策略**：

```java
// 策略1: 最严格 —— 完全禁用 DOCTYPE（适合不需要 DTD 的场景）
factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);

// 策略2: 允许 DTD 但禁用外部实体（适合本示例 books.xml 这类有 DTD 的文件）
factory.setFeature("http://xml.org/sax/features/external-general-entities", false);
factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);

// StAX
inputFactory.setProperty(XMLInputFactory.IS_SUPPORTING_EXTERNAL_ENTITIES, false);
inputFactory.setProperty(XMLInputFactory.SUPPORT_DTD, false);
```

> 工程实践中，**所有 XML 解析器都应在初始化时配置 XXE 防护**。
> OWASP 将 XXE 列为 Top 10 安全风险之一。

### 7. JSON —— 现代数据交换标准

JSON 源自 JavaScript，但已成为语言无关的数据格式标准。

**基础语法**：
```json
{
  "bookstore": {
    "book": [
      {
        "category": "编程",
        "isbn": "978-7-111-69785-3",
        "title": "Java核心技术 卷I",
        "author": ["Cay S. Horstmann"],
        "price": { "currency": "CNY", "value": 169.00 }
      }
    ]
  }
}
```

**JSON 数据类型**：

| 类型 | 示例 | 对应 Java |
|------|------|----------|
| 字符串 | `"hello"` | String |
| 数字 | `42`, `3.14` | Integer / Double |
| 布尔 | `true`, `false` | Boolean |
| 空值 | `null` | null |
| 数组 | `[1, 2, 3]` | List / Array |
| 对象 | `{"key": "val"}` | Map / POJO |

**Java 中的 JSON 处理**（标准库不包含 JSON 解析器，需第三方库）：

| 库 | Maven 坐标 | 特点 |
|----|---------|------|
| **Jackson** | `com.fasterxml.jackson.core:jackson-databind` | Spring Boot 默认，功能最全 |
| **Gson** | `com.google.code.gson:gson` | Google 出品，轻量 |
| **fastjson2** | `com.alibaba.fastjson2:fastjson2` | 阿里出品，高性能 |

```java
// Jackson 用法（Spring Boot 已内置）
ObjectMapper mapper = new ObjectMapper();
BookStore store = mapper.readValue(jsonFile, BookStore.class);  // JSON → 对象
String json = mapper.writeValueAsString(store);                  // 对象 → JSON
```

### 8. XML vs JSON —— 等价数据对比

同样的书店目录数据，两种格式的结构差异：

| 特性 | XML | JSON |
|------|-----|------|
| 数据表达 | `<book>...</book>` | `{"book": {}}` |
| 属性/元数据 | `category="编程"` | `"category": "编程"` |
| 数组/列表 | 重复元素 `<author>A</author><author>B</author>` | 原生数组 `["A", "B"]` |
| 嵌套对象 | 子元素 | 嵌套 `{}` |
| 注释 | `<!-- -->` | 不支持（设计哲学：数据就是数据） |
| 数据类型 | 全部为文本 | 原生 number / boolean / null |
| 命名空间 | `xmlns:xxx` | 不支持 |

**选择建议**：
- **新项目 API / 数据交换** → JSON（体积小、解析快、前后端一致）
- **配置文件 / 企业系统集成** → XML（Schema 验证、命名空间、成熟生态）
- **文档型数据**（如 Office Open XML、SVG）→ XML（天然适合树状文档）

---

## 关于 Spring XML 配置

早期 Spring 大量使用 XML 配置（`applicationContext.xml`），例如：

```xml
<!-- 早期的 Spring XML 配置方式（已逐步淘汰） -->
<bean id="userService" class="com.example.UserService">
    <property name="userDao" ref="userDao"/>
</bean>
<bean id="userDao" class="com.example.UserDao"/>
```

**现代 Spring（Boot）已全面转向注解 + JavaConfig**：

```java
// 现代方式 —— 注解驱动，无需 XML
@Service
public class UserService {
    @Autowired
    private UserDao userDao;
}
```

**结论**：Spring XML 配置的语法不需要背，遇到旧项目看文档即可。新项目统一用注解方式（详见 My_Java_Lessons.Section20 注解章节）。

---

## 示例代码

| 文件 | 说明 |
|------|------|
| [SectionSixteen01.java](./SectionSixteen01.java) | 综合演示：DOM+DTD、XPath、DOM写出、StAX、SAX、XML vs JSON 对比 |
| [books.xml](./books.xml) | 示例 XML（含 DTD 验证、多作者、属性默认值） |
| [bookstore.dtd](./bookstore.dtd) | DTD 文件（定义元素结构、属性约束） |
| [books.json](./books.json) | 等价 JSON 数据（用于格式对比） |
| [XML_QuickReference.md](./XML_QuickReference.md) | **XML 速查手册**（语法、DTD/XSD、XPath、Java 处理、XXE 安全） |
| [JSON_QuickReference.md](./JSON_QuickReference.md) | **JSON 速查手册**（语法、Jackson 用法、Spring Boot 集成、API 设计） |

**运行命令**：
```bash
javac -encoding UTF-8 -d out src/My_Java_Lessons.Section16/SectionSixteen01.java
java -cp out My_Java_Lessons.Section16.SectionSixteen01
```

---

## 实用建议

- **XML 不需要背语法**，理解概念 + 会查文档就够了
- **JSON 是现代 Java 开发的必备技能**，Jackson 是标准选择（Spring Boot 内置）
- Spring XML 配置已逐步被注解替代，遇到旧项目查文档即可
- 做 XML 数据交换（SOAP、RSS）时，**StAX 是首选**
- 务必配置 **XXE 安全防护**（禁用外部实体）
- 日常开发中接触 XML 最多的场景：`pom.xml`、`build.gradle`、MyBatis Mapper
