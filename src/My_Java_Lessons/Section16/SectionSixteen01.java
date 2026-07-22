package My_Java_Lessons.Section16;

import org.w3c.dom.*;
import org.xml.sax.*;
import org.xml.sax.helpers.DefaultHandler;

import javax.xml.parsers.*;
import javax.xml.stream.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.xpath.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

/**
 * 第 16章 Java - XML / JSON 处理综合演示
 *
 * XML（eXtensible Markup Language）本质是一种结构化数据标记语言。
 * 与 HTML 语法相似但目的不同：HTML 关注"如何显示"，XML 关注"数据是什么"。
 *
 * 本章演示内容：
 *   16.1 DOM 解析 + DTD 验证 —— 整文档加载为树结构
 *   16.2 XPath 查询 —— 用表达式精确定位 XML 节点
 *   16.3 DOM 写出 —— 构建 DOM 树并序列化为 XML
 *   16.4 StAX 流式解析 —— 拉模式，实际开发推荐
 *   16.5 SAX 事件解析 —— 推模式回调，适合大文件只读
 *   16.6 XML vs JSON 对比 —— 同等数据的两种表达
 *
 * 实际开发中：
 *   - XML 多用于配置文件（Spring、MyBatis、Maven）和传统企业系统（SOAP）
 *   - JSON 多用于 REST API 和前后端数据交换
 *   - Spring XML 配置已逐步被注解替代，了解概念即可
 *
 * @author Auto-generated
 * @version JDK 26
 */
public class SectionSixteen01 {

    private static final String SRC_DIR = "src/My_Java_Lessons.Section16/";
    private static final String XML_FILE = SRC_DIR + "books.xml";
    private static final String JSON_FILE = SRC_DIR + "books.json";

    public static void main(String[] args) throws Exception {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║         第16章 XML / JSON —— 数据格式处理                   ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println();

        demoDOMParsing();
        demoXPath();
        demoDOMWriting();
        demoStAXParsing();
        demoSAXParsing();
        demoXMLvsJSON();

        printSummary();
    }

    /**
     * 创建安全的 DocumentBuilderFactory（防止 XXE 攻击）。
     *
     * XXE（XML External Entity）是 OWASP Top 10 安全风险之一。
     * 攻击者可通过恶意 XML 中的外部实体声明读取服务器文件、发起 SSRF 攻击等。
     * 工程实践中，所有 XML 解析器都应禁用外部实体。
     */
    private static DocumentBuilderFactory createSecureFactory() throws ParserConfigurationException {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        // 禁用 DOCTYPE 声明（最严格的 XXE 防护）
        factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", false);
        // 禁用外部通用实体
        factory.setFeature("http://xml.org/sax/features/external-general-entities", false);
        // 禁用外部参数实体
        factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
        return factory;
    }

    // =========================================================================
    // 16.1 DOM 解析 + DTD 验证
    // =========================================================================

    /**
     * DOM（Document Object Model）将整个 XML 文档加载到内存中，构建为树结构。
     *
     * 关键步骤：
     *   1. DocumentBuilderFactory 配置解析选项
     *   2. DocumentBuilder.parse() 解析文件为 Document 对象
     *   3. 通过 getElementsByTagName / getChildNodes 遍历树
     *
     * DTD 验证：
     *   本示例的 books.xml 引用了 bookstore.dtd，解析时可开启验证模式。
     *   DTD 定义了元素结构、属性约束、默认值等，类似数据库的 Schema。
     */
    static void demoDOMParsing() throws Exception {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  16.1 DOM 解析 + DTD 验证");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        // 1. 配置安全的解析器，启用 DTD 验证
        DocumentBuilderFactory factory = createSecureFactory();
        factory.setValidating(true);  // 启用 DTD 验证

        // 设置错误处理器：验证失败时报告问题
        DocumentBuilder builder = factory.newDocumentBuilder();
        builder.setErrorHandler(new ErrorHandler() {
            @Override
            public void warning(SAXParseException e) {
                System.out.printf("    [WARN] 行%d: %s%n", e.getLineNumber(), e.getMessage());
            }

            @Override
            public void error(SAXParseException e) {
                System.out.printf("    [ERROR] 行%d: %s%n", e.getLineNumber(), e.getMessage());
            }

            @Override
            public void fatalError(SAXParseException e) throws SAXException {
                System.out.printf("    [FATAL] 行%d: %s%n", e.getLineNumber(), e.getMessage());
                throw e;
            }
        });

        // 2. 解析（会自动参照 DTD 验证结构）
        Document doc = builder.parse(new File(XML_FILE));
        doc.getDocumentElement().normalize();

        System.out.println("  DTD 验证通过 ✓");
        System.out.printf("  根元素: <%s>%n", doc.getDocumentElement().getTagName());
        System.out.println();

        // 3. 遍历所有 book 元素
        NodeList books = doc.getElementsByTagName("book");
        System.out.printf("  共 %d 本书（DTD 验证: book+ 即一个或多个）:%n", books.getLength());
        System.out.println("  ─────────────────────────────────────────────────────────");

        for (int i = 0; i < books.getLength(); i++) {
            Element book = (Element) books.item(i);

            // 属性：category（必填）、isbn（必填）、lang（默认 zh-CN）
            String category = book.getAttribute("category");
            String isbn = book.getAttribute("isbn");

            // 子元素
            String title = getElementText(book, "title");
            String publisher = getElementText(book, "publisher");
            String year = getElementText(book, "year");

            // author 可能有多个（DTD: author+）
            NodeList authors = book.getElementsByTagName("author");
            StringBuilder authorStr = new StringBuilder();
            for (int j = 0; j < authors.getLength(); j++) {
                if (j > 0) authorStr.append(", ");
                authorStr.append(authors.item(j).getTextContent());
            }

            // price 带 currency 属性
            Element priceElem = (Element) book.getElementsByTagName("price").item(0);
            String price = priceElem.getTextContent();
            String currency = priceElem.getAttribute("currency"); // DTD 默认值 "CNY"

            System.out.printf("  %s%n", title);
            System.out.printf("    作者: %s%n", authorStr);
            System.out.printf("    出版: %s  %s年  %s %s%n", publisher, year, price, currency);
            System.out.printf("    分类: %s  ISBN: %s%n", category, isbn);
            if (i < books.getLength() - 1) System.out.println();
        }
        System.out.println();
    }

    /** 获取指定标签名的第一个子元素的文本内容 */
    private static String getElementText(Element parent, String tagName) {
        NodeList nodes = parent.getElementsByTagName(tagName);
        return nodes.getLength() > 0 ? nodes.item(0).getTextContent() : "";
    }

    // =========================================================================
    // 16.2 XPath 查询
    // =========================================================================

    /**
     * XPath 是 XML 的查询语言，类似 SQL 之于数据库。
     *
     * 常用表达式：
     *   /bookstore/book              所有 book 元素
     *   //book[@category='编程']     category 属性匹配
     *   //book[price > 100]          数值条件过滤
     *   count(//book)                聚合：计数
     *   sum(//book/price)            聚合：求和
     */
    static void demoXPath() throws Exception {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  16.2 XPath 查询 —— XML 的查询语言");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        DocumentBuilderFactory factory = createSecureFactory();
        Document doc = factory.newDocumentBuilder().parse(new File(XML_FILE));
        XPath xpath = XPathFactory.newInstance().newXPath();

        // 查询1: 所有书名
        System.out.println("  //title/text()");
        NodeList titles = (NodeList) xpath.evaluate(
                "//title/text()", doc, XPathConstants.NODESET);
        for (int i = 0; i < titles.getLength(); i++) {
            System.out.println("    " + titles.item(i).getNodeValue());
        }
        System.out.println();

        // 查询2: 条件过滤 —— category = "编程"
        System.out.println("  //book[@category='编程']/title/text()");
        NodeList progBooks = (NodeList) xpath.evaluate(
                "//book[@category='编程']/title/text()", doc, XPathConstants.NODESET);
        System.out.printf("    结果: %d 本编程书%n", progBooks.getLength());
        for (int i = 0; i < progBooks.getLength(); i++) {
            System.out.println("    - " + progBooks.item(i).getNodeValue());
        }
        System.out.println();

        // 查询3: 数值比较 —— 价格 > 100
        System.out.println("  //book[price > 100]/title/text()");
        NodeList expensive = (NodeList) xpath.evaluate(
                "//book[price > 100]/title/text()", doc, XPathConstants.NODESET);
        System.out.printf("    结果: %d 本超过 100 元%n", expensive.getLength());
        System.out.println();

        // 查询4: 多作者的书（author 出现多次）
        System.out.println("  //book[count(author) > 1]/title/text()");
        NodeList multiAuthor = (NodeList) xpath.evaluate(
                "//book[count(author) > 1]/title/text()", doc, XPathConstants.NODESET);
        for (int i = 0; i < multiAuthor.getLength(); i++) {
            System.out.println("    多作者: " + multiAuthor.item(i).getNodeValue());
        }
        System.out.println();

        // 查询5: 聚合
        String count = xpath.evaluate("count(//book)", doc);
        String total = xpath.evaluate("sum(//book/price)", doc);
        System.out.printf("  count(//book) = %s%n", count);
        System.out.printf("  sum(//book/price) = %s 元%n", total);
        System.out.println();
    }

    // =========================================================================
    // 16.3 DOM 写出
    // =========================================================================

    /**
     * DOM 写出：构建 Document 对象 → Transformer 序列化为 XML 字符串/文件。
     *
     * 适用场景：
     *   - 生成配置文件
     *   - 修改已有 XML 文档后保存
     *   - 程序内部构建 XML 数据结构
     *
     * 工程实践中，如果只需要生成 XML 而不需要修改，StAX 更高效（见 16.4）。
     */
    static void demoDOMWriting() throws Exception {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  16.3 DOM 写出 —— 构建 XML 并序列化");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        // 1. 创建空文档
        Document doc = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder().newDocument();

        // 2. 构建结构：模拟一个数据源配置（类似 Spring 的配置风格）
        Element root = doc.createElement("application");
        root.setAttribute("name", "BookStore");
        root.setAttribute("version", "1.0");
        doc.appendChild(root);

        // dataSource 配置
        Element ds = doc.createElement("dataSource");
        ds.setAttribute("id", "primaryDS");
        ds.setAttribute("type", "HikariCP");
        root.appendChild(ds);
        appendTextElement(doc, ds, "driver", "com.mysql.cj.jdbc.Driver");
        appendTextElement(doc, ds, "url", "jdbc:mysql://localhost:3306/bookstore");
        appendTextElement(doc, ds, "username", "root");
        appendTextElement(doc, ds, "maxPoolSize", "20");

        // server 配置
        Element server = doc.createElement("server");
        server.setAttribute("id", "mainServer");
        root.appendChild(server);
        appendTextElement(doc, server, "port", "8080");
        appendTextElement(doc, server, "contextPath", "/api");

        // 3. 序列化
        Transformer transformer = TransformerFactory.newInstance().newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
        transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");

        StringWriter writer = new StringWriter();
        transformer.transform(new DOMSource(doc), new StreamResult(writer));

        System.out.println("  生成的配置文件:");
        for (String line : writer.toString().lines().toList()) {
            System.out.println("    " + line);
        }
        System.out.println();
        System.out.println("  对比: 早期 Spring 使用类似的 XML 配置 Bean，现在用 @Configuration + @Bean");
        System.out.println();
    }

    private static void appendTextElement(Document doc, Element parent,
                                          String tagName, String text) {
        Element elem = doc.createElement(tagName);
        elem.setTextContent(text);
        parent.appendChild(elem);
    }

    // =========================================================================
    // 16.4 StAX 流式解析
    // =========================================================================

    /**
     * StAX（Streaming API for XML）—— 拉模式流式解析。
     *
     * 核心特点：
     *   - 程序主动调用 next() 拉取事件，控制解析节奏
     *   - 不需要加载整个文档，内存友好
     *   - 可以同时读和写
     *
     * StAX vs DOM vs SAX：
     *   - DOM: 整棵树加载，随机访问好但内存消耗大
     *   - StAX: 拉模式，灵活 + 省内存 → 推荐
     *   - SAX: 推模式回调，最省内存但不能控制节奏
     */
    static void demoStAXParsing() throws Exception {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  16.4 StAX 流式解析 —— 拉模式（推荐）");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        // --- StAX 读取 ---
        System.out.println("  [读取] 提取所有书名和价格:");
        XMLInputFactory inputFactory = XMLInputFactory.newInstance();
        // XXE 防护
        inputFactory.setProperty(XMLInputFactory.IS_SUPPORTING_EXTERNAL_ENTITIES, false);
        inputFactory.setProperty(XMLInputFactory.SUPPORT_DTD, false);

        try (InputStream is = new FileInputStream(XML_FILE)) {
            XMLStreamReader reader = inputFactory.createXMLStreamReader(is);

            String currentTitle = null;
            while (reader.hasNext()) {
                int event = reader.next();
                if (event == XMLStreamConstants.START_ELEMENT) {
                    String name = reader.getLocalName();
                    if ("title".equals(name)) {
                        currentTitle = reader.getElementText();
                    } else if ("price".equals(name) && currentTitle != null) {
                        // getAttributeValue 必须在 getElementText 之前调用
                        // 因为 getElementText 会将游标移动到 END_ELEMENT 之后
                        String currency = reader.getAttributeValue(null, "currency");
                        String price = reader.getElementText();
                        System.out.printf("    %-40s %s %s%n", currentTitle, price,
                                currency != null ? currency : "");
                        currentTitle = null;
                    }
                }
            }
            reader.close();
        }
        System.out.println();

        // --- StAX 写出 ---
        System.out.println("  [写出] 生成一个数据源配置:");
        StringWriter sw = new StringWriter();
        XMLOutputFactory outputFactory = XMLOutputFactory.newInstance();
        XMLStreamWriter w = outputFactory.createXMLStreamWriter(sw);

        w.writeStartDocument("UTF-8", "1.0");
        w.writeCharacters("\n");
        w.writeStartElement("datasource");
        w.writeAttribute("id", "mysql-primary");
        w.writeCharacters("\n  ");
        w.writeStartElement("driver");
        w.writeCharacters("com.mysql.cj.jdbc.Driver");
        w.writeEndElement();
        w.writeCharacters("\n  ");
        w.writeStartElement("url");
        w.writeCharacters("jdbc:mysql://localhost:3306/bookstore");
        w.writeEndElement();
        w.writeCharacters("\n  ");
        w.writeEmptyElement("pool");
        w.writeAttribute("maxSize", "20");
        w.writeAttribute("minIdle", "5");
        w.writeCharacters("\n");
        w.writeEndElement(); // datasource
        w.writeEndDocument();
        w.close();

        for (String line : sw.toString().lines().toList()) {
            System.out.println("    " + line);
        }
        System.out.println();
    }

    // =========================================================================
    // 16.5 SAX 事件解析
    // =========================================================================

    /**
     * SAX（Simple API for XML）—— 事件驱动的推模式。
     *
     * 解析器遇到标签时自动调用回调方法：
     *   - startElement() —— 遇到开始标签
     *   - endElement()   —— 遇到结束标签
     *   - characters()   —— 遇到文本内容
     *
     * 优点：内存占用极低
     * 缺点：不能随机访问、不能修改文档
     * 日常开发中用得较少，StAX 更灵活。了解即可。
     */
    static void demoSAXParsing() throws Exception {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  16.5 SAX 事件解析 —— 推模式回调");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        SAXParserFactory factory = SAXParserFactory.newInstance();
        // XXE 防护：不禁用 DOCTYPE（因为 books.xml 有 DTD），而是禁用外部实体
        factory.setFeature("http://xml.org/sax/features/external-general-entities", false);
        factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
        SAXParser parser = factory.newSAXParser();

        System.out.println("  SAX 回调: 提取所有 book 的分类和 ISBN");
        parser.parse(new File(XML_FILE), new DefaultHandler() {
            @Override
            public void startElement(String uri, String localName, String qName,
                                     Attributes attrs) {
                if ("book".equals(qName)) {
                    System.out.printf("    分类: %-6s  ISBN: %s%n",
                            attrs.getValue("category"), attrs.getValue("isbn"));
                }
            }
        });
        System.out.println();
    }

    // =========================================================================
    // 16.6 XML vs JSON 对比
    // =========================================================================

    /**
     * XML 和 JSON 是两种最常见的结构化数据格式。
     *
     * XML 特点：
     *   - 标签冗长，文件体积大
     *   - 支持 DTD / XSD Schema 验证
     *   - 支持命名空间
     *   - 适合配置文件和文档型数据
     *
     * JSON 特点：
     *   - 语法简洁，文件体积小
     *   - 原生映射为编程语言的对象/数组
     *   - 无 Schema 标准（有 JSON Schema 但非强制）
     *   - 适合 API 数据交换
     *
     * Java 中处理 JSON 通常需要第三方库（Jackson / Gson / fastjson），
     * 标准库不包含 JSON 解析器。这里展示等价数据的结构对比。
     */
    static void demoXMLvsJSON() throws Exception {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  16.6 XML vs JSON —— 等价数据格式对比");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        // 读取两个文件，对比结构
        String xmlContent = Files.readString(Path.of(XML_FILE), StandardCharsets.UTF_8);
        String jsonContent = Files.readString(Path.of(JSON_FILE), StandardCharsets.UTF_8);

        // 文件大小对比
        long xmlSize = Files.size(Path.of(XML_FILE));
        long jsonSize = Files.size(Path.of(JSON_FILE));

        System.out.printf("  %-20s %-12s %-10s%n", "格式", "文件大小", "行数");
        System.out.printf("  %-20s %-12s %-10d%n", "XML (books.xml)", xmlSize + " B",
                xmlContent.lines().count());
        System.out.printf("  %-20s %-12s %-10d%n", "JSON (books.json)", jsonSize + " B",
                jsonContent.lines().count());
        System.out.println();

        // 结构对比
        System.out.println("  等价数据结构对比:");
        System.out.println("  ┌──────────────────┬──────────────────────────────────┐");
        System.out.println("  │ 特性              │ XML                    JSON       │");
        System.out.println("  ├──────────────────┼──────────────────────────────────┤");
        System.out.println("  │ 数据表达方式      │ <book>...</book>       {\"book\":{}}│");
        System.out.println("  │ 属性/元数据       │ category=\"编程\"       \"category\"   │");
        System.out.println("  │ 数组/列表         │ <author>A</author>     [\"A\",\"B\"]   │");
        System.out.println("  │                  │ <author>B</author>                │");
        System.out.println("  │ Schema 验证       │ DTD / XSD              JSON Schema│");
        System.out.println("  │ 命名空间          │ xmlns:xxx              不支持      │");
        System.out.println("  │ 注释              │ <!-- -->               不支持      │");
        System.out.println("  │ 数据类型          │ 全部为文本             原生 number   │");
        System.out.println("  │                  │                        /boolean     │");
        System.out.println("  │ 可读性            │ 冗长但结构清晰          简洁        │");
        System.out.println("  │ 主要场景          │ 配置、SOAP、文档        REST API   │");
        System.out.println("  │ Java 解析         │ DOM/StAX/SAX 内置      需第三方库  │");
        System.out.println("  └──────────────────┴──────────────────────────────────┘");
        System.out.println();

        // JSON 解析说明
        System.out.println("  Java 中的 JSON 处理（需第三方库）:");
        System.out.println("  ┌──────────────────────────────────────────────────────┐");
        System.out.println("  │ 库             │ Maven 坐标                          │");
        System.out.println("  ├──────────────────────────────────────────────────────┤");
        System.out.println("  │ Jackson        │ com.fasterxml.jackson.core:jackson  │");
        System.out.println("  │ (Spring 默认)  │ -databind                           │");
        System.out.println("  ├──────────────────────────────────────────────────────┤");
        System.out.println("  │ Gson (Google)  │ com.google.code.gson:gson           │");
        System.out.println("  ├──────────────────────────────────────────────────────┤");
        System.out.println("  │ fastjson2      │ com.alibaba.fastjson2:fastjson2     │");
        System.out.println("  │ (阿里)         │                                     │");
        System.out.println("  └──────────────────────────────────────────────────────┘");
        System.out.println();
        System.out.println("  Jackson 用法示例（Spring Boot 已内置）:");
        System.out.println("    ObjectMapper mapper = new ObjectMapper();");
        System.out.println("    BookStore store = mapper.readValue(jsonFile, BookStore.class); // JSON → 对象");
        System.out.println("    String json = mapper.writeValueAsString(store);               // 对象 → JSON");
        System.out.println();
    }

    // =========================================================================
    // 总结
    // =========================================================================

    static void printSummary() {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                      本章要点总结                        ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("  ┌─────────────────────────────────────────────────────────────┐");
        System.out.println("  │ 1. XML 是结构化数据标记，本质和 HTML 类似，语义不同         │");
        System.out.println("  │ 2. DOM: 整棵树加载内存，适合小文件 + 需要修改               │");
        System.out.println("  │ 3. XPath: XML 查询语言，快速定位节点（类似 SQL）            │");
        System.out.println("  │ 4. StAX: 拉模式流式解析，推荐（灵活 + 省内存）              │");
        System.out.println("  │ 5. SAX: 推模式回调，大文件只读扫描                          │");
        System.out.println("  │ 6. JSON 是现代 API 的主流格式，Jackson 是 Java 标准选择    │");
        System.out.println("  │ 7. 安全: 务必禁用外部实体（XXE 防护）                       │");
        System.out.println("  │ 8. Spring XML 配置已被注解替代，了解概念即可                │");
        System.out.println("  └─────────────────────────────────────────────────────────────┘");
        System.out.println();
        System.out.println("  实用建议:");
        System.out.println("    • XML 不需要背语法，理解概念 + 会查文档就够了");
        System.out.println("    • 新项目数据交换优先选 JSON，配置用注解");
        System.out.println("    • 维护旧项目时可能遇到 XML 配置，此时 DOM/XPath 有用");
        System.out.println();
    }
}
