# XML 全量详解

> 本手册覆盖 XML 的全部核心知识体系，从基础语法到高级特性，从解析处理到安全防护，配合丰富的 Java 代码示例，作为深度参考。

---

## 1. 基础语法

### 1.1 文档结构

```xml
<?xml version="1.0" encoding="UTF-8"?>          <!-- 1. XML 声明 -->
<!DOCTYPE bookstore SYSTEM "bookstore.dtd">      <!-- 2. DTD 引用（可选） -->
<bookstore>                                      <!-- 3. 根元素（有且仅一个） -->
    <book category="编程" isbn="978-xxx">        <!-- 4. 子元素 + 属性 -->
        <title>Java核心技术</title>
        <price currency="CNY">169.00</price>
    </book>
</bookstore>
```

### 1.2 铁律

| 规则 | 正确 | 错误 |
|------|------|------|
| 有且仅一个根元素 | `<root>...</root>` | `<a>...</a><b>...</b>` |
| 标签必须闭合 | `<br/>` 或 `<p>...</p>` | `<br>` |
| 标签嵌套正确 | `<a><b/></a>` | `<a><b></a></b>` |
| 属性必须加引号 | `id="1"` | `id=1` |
| 区分大小写 | `<Book>` ≠ `<book>` | — |

### 1.3 特殊字符转义

| 字符 | 转义 | 说明 |
|------|------|------|
| `<` | `&lt;` | 小于号 |
| `>` | `&gt;` | 大于号 |
| `&` | `&amp;` | 和号 |
| `"` | `&quot;` | 双引号 |
| `'` | `&apos;` | 单引号 |

### 1.4 CDATA 区段（不转义原始内容）

```xml
<description><![CDATA[
    这里可以写 < > & 等原始字符，不需要转义。
    常用于嵌入代码片段、SQL 等。
]]></description>
```

> ⚠ CDATA 不能嵌套，内容中不能出现 `]]>`。CDATA 不是绕过校验的手段，解析器仍会检查 CDATA 的结束标记。

---

## 2. XML 语法深度解析

### 2.1 XML 声明详解

XML 声明是可选的，但如果出现，必须是文档的第一行第一列。

```xml
<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
```

| 属性 | 必填 | 说明 |
|------|------|------|
| `version` | 是 | XML 版本，目前只有 `1.0` 和 `1.1`（极少用 1.1） |
| `encoding` | 否 | 文档编码，默认 `UTF-8`。常见值：`UTF-8`、`GBK`、`ISO-8859-1` |
| `standalone` | 否 | `yes` = 文档不依赖外部 DTD；`no` = 依赖外部 DTD（默认） |

⭐ **推荐**：始终写 XML 声明，显式指定 `encoding="UTF-8"`。

⚠ `standalone="yes"` 不意味着文档没有内部 DTD，只是不依赖外部 DTD。

```java
// Java 中检测 XML 声明信息
DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
Document doc = factory.newDocumentBuilder().parse(new File("data.xml"));
System.out.println("XML Version: " + doc.getXmlVersion());      // 1.0
System.out.println("Encoding: " + doc.getXmlEncoding());         // UTF-8
System.out.println("Standalone: " + doc.getXmlStandalone());     // true/false
```

### 2.2 处理指令（Processing Instruction, PI）

处理指令用于向应用程序传递指令，不属于 XML 文档的数据内容。

```xml
<?xml-stylesheet type="text/xsl" href="transform.xsl"?>
<?target-app instruction-content ?>
```

| 部分 | 说明 |
|------|------|
| `target-app` | 指令目标应用程序的名称，不能以 `xml`（含大小写）开头 |
| `instruction-content` | 传递给应用程序的指令内容 |

常见 PI：

| PI | 用途 |
|----|------|
| `<?xml-stylesheet?>` | 关联 XSLT 样式表 |
| `<?xml version="1.0"?>` | XML 声明（特殊 PI） |

```java
// DOM 中处理 PI
ProcessingInstruction pi = (ProcessingInstruction) doc.getFirstChild();
System.out.println("Target: " + pi.getTarget());       // xml-stylesheet
System.out.println("Data: " + pi.getData());            // type="text/xsl" href="transform.xsl"
```

### 2.3 注释规则

```xml
<!-- 这是注释 -->
<!-- 
    多行注释
    也不能包含 --
-->
```

❌ **注释的禁忌**：

| 禁忌 | 错误示例 | 原因 |
|------|---------|------|
| 不能包含 `--` | `<!-- A--B -->` | 解析器会混淆为注释结束 |
| 不能以 `--->` 结尾 | `<!-- A --->` | 最后的 `--` 在 `>` 前不合法 |
| 不能放在标签内部 | `<book <!-- 注释 --> id="1">` | 破坏标签结构 |
| 不能放在 XML 声明之前 | `<!-- --> <?xml ...?>` | XML 声明必须是第一个内容 |

### 2.4 空白处理（xml:space）

XML 解析器对空白（空格、制表符、换行）的处理是应用程序的职责。`xml:space` 属性提示应用程序保留空白。

```xml
<code xml:space="preserve">
    这里的  缩进  和换行
    必须保留
</code>
<normal xml:space="default">
    空白可由应用程序自行处理
</normal>
```

| 值 | 含义 |
|----|------|
| `preserve` | 保留所有空白 |
| `default` | 应用程序默认处理（可能去除） |

```java
// DOM 中检测 xml:space
Element code = (Element) doc.getElementsByTagName("code").item(0);
String space = code.getAttribute("xml:space"); // "preserve"
```

### 2.5 语言标识（xml:lang）

标识元素内容的自然语言，用于国际化、搜索引擎、语音合成等。

```xml
<book xml:lang="zh-CN">
    <title xml:lang="en">Java Core</title>
    <title xml:lang="zh-CN">Java核心技术</title>
</book>
```

| 格式 | 示例 | 说明 |
|------|------|------|
| `语言代码` | `en`、`zh` | ISO 639 |
| `语言-国家` | `en-US`、`zh-CN` | ISO 639 + ISO 3166 |

### 2.6 Base64 嵌入二进制数据

XML 本身是文本格式，嵌入二进制数据需要 Base64 编码：

```xml
<attachment>
    <filename>logo.png</filename>
    <content-type>image/png</content-type>
    <data encoding="base64">iVBORw0KGgoAAAANSUhEUgAA...</data>
</attachment>
```

```java
import java.util.Base64;
import java.nio.file.*;

// 编码：二进制 → Base64 字符串
byte[] imageBytes = Files.readAllBytes(Paths.get("logo.png"));
String base64 = Base64.getEncoder().encodeToString(imageBytes);
System.out.println("Base64 length: " + base64.length());

// 解码：Base64 字符串 → 二进制
byte[] decoded = Base64.getDecoder().decode(base64);
Files.write(Paths.get("output.png"), decoded);
```

⭐ **推荐**：大文件不要嵌入 XML，使用引用（href）更高效。

---

## 3. 元素 vs 属性 —— 如何选择

同一个信息有两种表达方式：

```xml
<!-- 方式A: 用属性 -->
<book category="编程" isbn="978-xxx" lang="zh-CN"/>

<!-- 方式B: 用子元素 -->
<book>
    <category>编程</category>
    <isbn>978-xxx</isbn>
    <lang>zh-CN</lang>
</book>
```

**工程惯例**：

| 用属性 | 用子元素 |
|--------|---------|
| 标识/元数据（id, isbn, type） | 实际数据内容 |
| 不会重复的值 | 可能出现多次的值（如多个 author） |
| 短的修饰信息 | 长的文本内容 |

> 属性不能包含多个值（如多个作者），也不能嵌套。数据内容优先用子元素。

| 对比维度 | 属性 | 子元素 |
|---------|------|--------|
| 多值 | ❌ 不支持 | ✅ 可重复 |
| 嵌套结构 | ❌ 不支持 | ✅ 可嵌套 |
| 数据类型 | 无（都是字符串） | 可通过 XSD 定义类型 |
| 顺序 | 无序 | 有序 |
| 可读性 | 简洁 | 清晰 |
| XPath 访问 | `@attr` | `child` |

---

## 4. DTD —— 文档类型定义

### 4.1 DTD 基础

DTD 定义 XML 的合法结构，类似数据库 Schema。

```dtd
<!ELEMENT bookstore (book+)>                     <!-- book 出现 1 次或多次 -->
<!ELEMENT book (title, author+, publisher, year, price, description?)>
                                                 <!-- author+ = 至少1个, description? = 可选 -->
<!ATTLIST book
    category CDATA #REQUIRED                     <!-- 必填属性 -->
    isbn     CDATA #REQUIRED
    lang     CDATA "zh-CN"                       <!-- 有默认值 -->
>
<!ELEMENT title       (#PCDATA)>                 <!-- 纯文本内容 -->
<!ELEMENT price       (#PCDATA)>
<!ATTLIST price currency CDATA "CNY">            <!-- 属性默认值 -->
```

**DTD 量词**：

| 符号 | 含义 | 示例 |
|------|------|------|
| （无） | 恰好一次 | `title` |
| `?` | 零或一次 | `description?` |
| `+` | 一次或多次 | `author+` |
| `*` | 零或多次 | `note*` |

**属性约束**：`#REQUIRED`（必填）、`#IMPLIED`（可选无默认）、`"默认值"`

### 4.2 内部 DTD 与外部 DTD

**内部 DTD**（直接嵌入 XML 文档）：

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE bookstore [
    <!ELEMENT bookstore (book+)>
    <!ELEMENT book (title, price)>
    <!ATTLIST book isbn CDATA #REQUIRED>
    <!ELEMENT title (#PCDATA)>
    <!ELEMENT price (#PCDATA)>
]>
<bookstore>
    <book isbn="978-xxx">
        <title>Java核心技术</title>
        <price>169.00</price>
    </book>
</bookstore>
```

**外部 DTD**（独立文件引用）：

```xml
<!-- 引用外部 DTD（SYSTEM = 私有，PUBLIC = 公开标准） -->
<!DOCTYPE bookstore SYSTEM "bookstore.dtd">
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN"
    "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
```

| 类型 | 语法 | 说明 |
|------|------|------|
| SYSTEM | `<!DOCTYPE 根元素 SYSTEM "file.dtd">` | 私有 DTD，本地或 URL |
| PUBLIC | `<!DOCTYPE 根元素 PUBLIC "FPI" "url">` | 公开 DTD，FPI = Formal Public Identifier |

**FPI 格式**：`"注册//组织//标签//语言"`，如 `"-//W3C//DTD XHTML 1.0 Transitional//EN"`

### 4.3 实体定义

#### 通用实体（General Entity）

在 XML 文档内容中引用，用 `&实体名;`。

```dtd
<!-- 内部通用实体 -->
<!ENTITY copyright "Copyright 2024 Example Inc.">
<!ENTITY logo SYSTEM "logo.png">  <!-- 外部实体 ⚠ XXE 风险 -->

<!-- 使用 -->
<!-- <footer>&copyright;</footer> -->
```

#### 参数实体（Parameter Entity）

仅在 DTD 内部引用，用 `%实体名;`。参数实体只能在外部 DTD 中定义和使用。

```dtd
<!-- 定义参数实体 -->
<!ENTITY % common.attrs "id CDATA #REQUIRED version CDATA #IMPLIED">

<!-- 引用参数实体 -->
<!ATTLIST book %common.attrs;>
<!ATTLIST author %common.attrs;>
```

⭐ **参数实体的典型用途**：复用属性定义、模块化 DTD。

#### 字符实体

预定义的 5 个字符实体（即特殊字符转义）：

| 实体 | 字符 |
|------|------|
| `&lt;` | < |
| `&gt;` | > |
| `&amp;` | & |
| `&quot;` | " |
| `&apos;` | ' |

数字字符引用：

```xml
<!-- 十进制 -->
&#60;   <!-- < -->
&#169;  <!-- © -->
<!-- 十六进制 -->
&#x3C;  <!-- < -->
&#xA9;  <!-- © -->
```

### 4.4 条件节（INCLUDE / IGNORE）

在外部 DTD 中，可以有条件地包含或忽略声明块：

```dtd
<!-- 调试版本包含额外元素 -->
<![
    <!ELEMENT debug (#PCDATA)>
]>

<!-- 生产版本忽略 -->
<![
    <!ELEMENT debug (#PCDATA)>
]>
```

⭐ **实用技巧**：通过参数实体控制条件节：

```dtd
<!-- 在外部 DTD 中 -->
<!ENTITY % debug "IGNORE">
<![%debug;[
    <!ELEMENT debug (#PCDATA)>
]]>

<!-- 需要调试时改为 <!ENTITY % debug "INCLUDE"> -->
```

### 4.5 DTD 的局限性

| 局限 | 说明 |
|------|------|
| 无数据类型 | 所有内容都是字符串（CDATA / PCDATA） |
| 不支持命名空间 | 无法区分同名元素 |
| 有限的约束 | 无法表达"price > 0"这类业务规则 |
| 语法不统一 | DTD 本身不是 XML 格式 |
| 无扩展性 | 难以在已有 DTD 上派生新类型 |
| 外部实体风险 | 容易遭受 XXE 攻击 |

> ⭐ 新项目推荐使用 XSD 替代 DTD。

---

## 5. XSD —— XML Schema（DTD 的现代替代）

### 5.1 XSD 基础

XSD 比 DTD 更强大：支持数据类型、命名空间、继承。

```xml
<xsd:schema xmlns:xsd="http://www.w3.org/2001/XMLSchema">
    <xsd:element name="book">
        <xsd:complexType>
            <xsd:sequence>
                <xsd:element name="title" type="xsd:string"/>
                <xsd:element name="price" type="xsd:decimal"/>
                <xsd:element name="year" type="xsd:positiveInteger"/>
            </xsd:sequence>
            <xsd:attribute name="isbn" type="xsd:string" use="required"/>
        </xsd:complexType>
    </xsd:element>
</xsd:schema>
```

**XSD 常用数据类型**：`xsd:string`、`xsd:int`、`xsd:decimal`、`xsd:boolean`、`xsd:date`、`xsd:positiveInteger`

### 5.2 simpleType 详解

simpleType 用于创建自定义简单类型（只能用于元素文本内容或属性值，不能包含子元素）。

```xml
<!-- 限制字符串长度 -->
<xsd:simpleType name="ISBNType">
    <xsd:restriction base="xsd:string">
        <xsd:pattern value="\d{3}-\d{1,5}-\d{3,5}-\d{1}"/>
    </xsd:restriction>
</xsd:simpleType>

<!-- 枚举类型 -->
<xsd:simpleType name="CategoryType">
    <xsd:restriction base="xsd:string">
        <xsd:enumeration value="编程"/>
        <xsd:enumeration value="文学"/>
        <xsd:enumeration value="科学"/>
    </xsd:restriction>
</xsd:simpleType>

<!-- 数值范围 -->
<xsd:simpleType name="PriceType">
    <xsd:restriction base="xsd:decimal">
        <xsd:minInclusive value="0.01"/>
        <xsd:maxInclusive value="9999.99"/>
        <xsd:fractionDigits value="2"/>
    </xsd:restriction>
</xsd:simpleType>
```

### 5.3 complexType 详解

complexType 可以包含子元素和属性。

```xml
<!-- 简单内容（文本 + 属性） -->
<xsd:complexType name="PriceType">
    <xsd:simpleContent>
        <xsd:extension base="xsd:decimal">
            <xsd:attribute name="currency" type="xsd:string" default="CNY"/>
        </xsd:extension>
    </xsd:simpleContent>
</xsd:complexType>

<!-- 复杂内容（子元素 + 属性） -->
<xsd:complexType name="BookType">
    <xsd:sequence>
        <xsd:element name="title" type="xsd:string"/>
        <xsd:element name="author" type="xsd:string" maxOccurs="unbounded"/>
        <xsd:element name="price" type="PriceType"/>
    </xsd:sequence>
    <xsd:attribute name="isbn" type="ISBNType" use="required"/>
    <xsd:attribute name="category" type="CategoryType"/>
</xsd:complexType>
```

| 类型 | 内容模型 | 典型场景 |
|------|---------|---------|
| simpleContent | 文本 + 属性 | `<price currency="CNY">169.00</price>` |
| complexContent | 子元素 + 属性 | `<book isbn="..."><title>...</title></book>` |
| 空内容 | 仅属性 | `<cache enabled="true"/>` |

### 5.4 facet 约束

facet（刻面）用于对 simpleType 施加约束：

| facet | 作用 | 示例 |
|-------|------|------|
| `length` | 精确长度 | `<xsd:length value="10"/>` |
| `minLength` | 最小长度 | `<xsd:minLength value="1"/>` |
| `maxLength` | 最大长度 | `<xsd:maxLength value="100"/>` |
| `pattern` | 正则约束 | `<xsd:pattern value="[A-Z]{2}\d{4}"/>` |
| `minInclusive` | 最小值（含） | `<xsd:minInclusive value="0"/>` |
| `maxInclusive` | 最大值（含） | `<xsd:maxInclusive value="100"/>` |
| `minExclusive` | 最小值（不含） | `<xsd:minExclusive value="0"/>` |
| `maxExclusive` | 最大值（不含） | `<xsd:maxExclusive value="100"/>` |
| `enumeration` | 枚举值 | `<xsd:enumeration value="A"/>` |
| `whiteSpace` | 空白处理 | `preserve` / `replace` / `collapse` |
| `totalDigits` | 总位数 | `<xsd:totalDigits value="8"/>` |
| `fractionDigits` | 小数位数 | `<xsd:fractionDigits value="2"/>` |

```xml
<!-- whiteSpace 三种模式 -->
<!-- preserve: 保留所有空白 -->
<!-- replace: 将制表符、换行替换为空格 -->
<!-- collapse: 替换后合并连续空格，去除首尾空格 -->
<xsd:simpleType name="CollapsedString">
    <xsd:restriction base="xsd:string">
        <xsd:whiteSpace value="collapse"/>
    </xsd:restriction>
</xsd:simpleType>
```

### 5.5 派生类型

#### restriction（约束派生）

在基类型基础上增加约束，收窄取值范围：

```xml
<xsd:simpleType name="AgeType">
    <xsd:restriction base="xsd:int">
        <xsd:minInclusive value="0"/>
        <xsd:maxInclusive value="150"/>
    </xsd:restriction>
</xsd:simpleType>
```

#### extension（扩展派生）

在基类型基础上增加元素或属性（仅用于 complexType）：

```xml
<xsd:complexType name="InternationalBookType">
    <xsd:complexContent>
        <xsd:extension base="BookType">
            <xsd:sequence>
                <xsd:element name="translator" type="xsd:string" minOccurs="0"/>
                <xsd:element name="originalLanguage" type="xsd:string"/>
            </xsd:sequence>
        </xsd:extension>
    </xsd:complexContent>
</xsd:complexType>
```

#### list（列表类型）

将简单类型变为空格分隔的列表：

```xml
<xsd:simpleType name="IntList">
    <xsd:list itemType="xsd:int"/>
</xsd:simpleType>
<!-- XML 中：<scores>90 85 92 78</scores> -->
```

#### union（联合类型）

允许多种类型中的任意一种：

```xml
<xsd:simpleType name="SizeType">
    <xsd:union memberTypes="xsd:int SizeStringType"/>
</xsd:simpleType>
<xsd:simpleType name="SizeStringType">
    <xsd:restriction base="xsd:string">
        <xsd:enumeration value="S"/>
        <xsd:enumeration value="M"/>
        <xsd:enumeration value="L"/>
        <xsd:enumeration value="XL"/>
    </xsd:restriction>
</xsd:simpleType>
<!-- XML 中：<size>42</size> 或 <size>L</size> 都合法 -->
```

### 5.6 属性组（attributeGroup）

复用属性定义：

```xml
<xsd:attributeGroup name="CommonAttrs">
    <xsd:attribute name="id" type="xsd:ID" use="required"/>
    <xsd:attribute name="version" type="xsd:string"/>
    <xsd:attribute name="created" type="xsd:dateTime"/>
</xsd:attributeGroup>

<!-- 引用 -->
<xsd:complexType name="BookType">
    <xsd:sequence>
        <xsd:element name="title" type="xsd:string"/>
    </xsd:sequence>
    <xsd:attributeGroup ref="CommonAttrs"/>
</xsd:complexType>
```

### 5.7 模型组（sequence / choice / all）

| 模型组 | 含义 | 子元素顺序 | 出现次数 |
|--------|------|-----------|---------|
| `sequence` | 有序序列 | 必须按声明顺序 | 各自的 minOccurs/maxOccurs |
| `choice` | 选其一 | 只能出现其中一个 | 可通过 maxOccurs 选多个 |
| `all` | 任意顺序 | 每个最多出现一次 | minOccurs=0 或 1 |

```xml
<!-- sequence：严格顺序 -->
<xsd:sequence>
    <xsd:element name="firstName" type="xsd:string"/>
    <xsd:element name="lastName" type="xsd:string"/>
</xsd:sequence>

<!-- choice：多选一 -->
<xsd:choice>
    <xsd:element name="email" type="xsd:string"/>
    <xsd:element name="phone" type="xsd:string"/>
</xsd:choice>

<!-- all：任意顺序，每个最多一次 -->
<xsd:all>
    <xsd:element name="firstName" type="xsd:string"/>
    <xsd:element name="lastName" type="xsd:string"/>
    <xsd:element name="middleName" type="xsd:string" minOccurs="0"/>
</xsd:all>
```

⚠ `all` 组的限制：只能出现在内容模型的顶层，子元素的 `maxOccurs` 只能为 1。

### 5.8 唯一性约束（unique / key / keyref）

```xml
<xsd:element name="bookstore" type="BookstoreType">
    <!-- unique: 值唯一，可为空 -->
    <xsd:unique name="UniqueISBN">
        <xsd:selector xpath="book"/>
        <xsd:field xpath="@isbn"/>
    </xsd:unique>

    <!-- key: 值唯一且不能为空 -->
    <xsd:key name="BookKey">
        <xsd:selector xpath="book"/>
        <xsd:field xpath="@isbn"/>
    </xsd:key>

    <!-- keyref: 引用某个 key，类似外键 -->
    <xsd:keyref name="BookRef" refer="BookKey">
        <xsd:selector xpath="order/item"/>
        <xsd:field xpath="@bookIsbn"/>
    </xsd:keyref>
</xsd:element>
```

| 约束 | 唯一 | 可空 | 类比 |
|------|------|------|------|
| `unique` | ✅ | ✅ | UNIQUE 约束 |
| `key` | ✅ | ❌ | PRIMARY KEY |
| `keyref` | 引用 key | — | FOREIGN KEY |

### 5.9 替换组（substitutionGroup）

允许一个元素替换另一个元素：

```xml
<xsd:element name="comment" type="xsd:string"/>
<xsd:element name="editorComment" type="xsd:string" substitutionGroup="comment"/>
<xsd:element name="reviewComment" type="xsd:string" substitutionGroup="comment"/>

<!-- 使用时，<comment>、<editorComment>、<reviewComment> 都可以出现在 comment 的位置 -->
```

### 5.10 注解（annotation）

```xml
<xsd:element name="price" type="xsd:decimal">
    <xsd:annotation>
        <xsd:documentation xml:lang="zh-CN">
            图书定价，单位为人民币元，精确到分。
        </xsd:documentation>
        <xsd:appinfo>
            <ui:widget>NumberInput</ui:widget>
            <ui:precision>2</ui:precision>
        </xsd:appinfo>
    </xsd:annotation>
</xsd:element>
```

| 子元素 | 用途 |
|--------|------|
| `documentation` | 面向人类的文档说明 |
| `appinfo` | 面向机器的应用信息（如代码生成器、UI 框架） |

---

## 6. 命名空间

### 6.1 基础

解决不同来源的同名标签冲突（类似 Java 的包名）。

```xml
<beans xmlns="http://www.springframework.org/schema/beans"
       xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
       xmlns:context="http://www.springframework.org/schema/context"
       xsi:schemaLocation="
           http://www.springframework.org/schema/beans
           http://www.springframework.org/schema/beans/spring-beans.xsd
           http://www.springframework.org/schema/context
           http://www.springframework.org/schema/context/spring-context.xsd">

    <!-- 默认命名空间的标签 -->
    <bean id="ds" class="com.example.DataSource"/>
    <!-- context 命名空间的标签 -->
    <context:component-scan base-package="com.example"/>
</beans>
```

> Spring XML 配置中的 `xmlns:xxx` 就是命名空间声明。现代 Spring Boot 用注解替代了这些 XML。

### 6.2 命名空间详解

| 概念 | 语法 | 说明 |
|------|------|------|
| 默认命名空间 | `xmlns="URI"` | 无前缀的元素属于此命名空间 |
| 前缀命名空间 | `xmlns:prefix="URI"` | `prefix:element` 属于此命名空间 |
| URI | 任意 URI | 不需要可访问，只是标识符 |
| `xml` 前缀 | 预定义 | `xml:lang`、`xml:space` 等 |
| `xmlns` 前缀 | 预定义 | 用于声明命名空间本身 |

⚠ **常见陷阱**：

1. **默认命名空间不适用于属性**：无前缀的属性不属于任何命名空间
2. **子元素继承默认命名空间**：除非子元素重新声明
3. **URI 不需要指向真实资源**：只是唯一标识符

```xml
<!-- 属性命名空间示例 -->
<book xmlns:bk="http://example.com/book">
    <bk:title bk:lang="en">Java</bk:title>
    <!-- bk:lang 属于 bk 命名空间 -->
    <!-- 如果写 lang="en"，则 lang 不属于任何命名空间 -->
</book>
```

---

## 7. XPath 深度

### 7.1 XPath 速查

| 表达式 | 含义 |
|--------|------|
| `/bookstore/book` | 根下直接子元素 book |
| `//book` | 文档中所有 book（任意深度） |
| `//book[1]` | 第一个 book |
| `//book[@category='编程']` | 属性匹配 |
| `//book[price > 100]` | 子元素条件 |
| `//book[count(author) > 1]` | 聚合条件 |
| `//title/text()` | title 的文本内容 |
| `count(//book)` | 计数 |
| `sum(//book/price)` | 求和 |
| `//book/title \| //book/author` | 联合查询 |

```java
XPath xpath = XPathFactory.newInstance().newXPath();
String count = xpath.evaluate("count(//book)", doc);
NodeList nodes = (NodeList) xpath.evaluate(
    "//book[@category='编程']", doc, XPathConstants.NODESET);
```

### 7.2 完整函数库

#### 字符串函数

| 函数 | 说明 | 示例 |
|------|------|------|
| `string(obj)` | 转为字符串 | `string(123)` → `"123"` |
| `concat(s1, s2, ...)` | 拼接字符串 | `concat('A','B')` → `"AB"` |
| `contains(s1, s2)` | s1 是否包含 s2 | `contains('Hello','ell')` → `true` |
| `starts-with(s1, s2)` | s1 是否以 s2 开头 | `starts-with('Hello','H')` → `true` |
| `substring(s, start, len)` | 截取子串（1-based） | `substring('Hello',2,3)` → `"ell"` |
| `substring-before(s1, s2)` | s2 之前的部分 | `substring-before('A-B','-')` → `"A"` |
| `substring-after(s1, s2)` | s2 之后的部分 | `substring-after('A-B','-')` → `"B"` |
| `string-length(s)` | 字符串长度 | `string-length('Hello')` → `5` |
| `normalize-space(s)` | 去除首尾空白，合并中间空白 | `normalize-space(' a  b ')` → `"a b"` |
| `translate(s, from, to)` | 字符替换 | `translate('abc','abc','ABC')` → `"ABC"` |

#### 数值函数

| 函数 | 说明 | 示例 |
|------|------|------|
| `number(obj)` | 转为数值 | `number('123')` → `123` |
| `sum(node-set)` | 求和 | `sum(//price)` |
| `floor(n)` | 向下取整 | `floor(3.7)` → `3` |
| `ceiling(n)` | 向上取整 | `ceiling(3.2)` → `4` |
| `round(n)` | 四舍五入 | `round(3.5)` → `4` |

#### 布尔函数

| 函数 | 说明 | 示例 |
|------|------|------|
| `boolean(obj)` | 转为布尔值 | `boolean(1)` → `true` |
| `not(bool)` | 取反 | `not(false())` → `true` |
| `true()` | 布尔真 | `true()` → `true` |
| `false()` | 布尔假 | `false()` → `false` |
| `lang(s)` | 当前节点语言是否匹配 | `lang('en')` |

#### 节点函数

| 函数 | 说明 | 示例 |
|------|------|------|
| `name(node?)` | 节点限定名 | `name(//book)` → `"book"` |
| `local-name(node?)` | 节点本地名 | `local-name(//bk:book)` → `"book"` |
| `namespace-uri(node?)` | 命名空间 URI | `namespace-uri(//bk:book)` |
| `count(node-set)` | 节点数 | `count(//book)` |
| `position()` | 当前位置 | `//book[position()=1]` |
| `last()` | 节点集大小 | `//book[position()=last()]` |
| `id(string)` | 按 ID 查找 | `id('b1')` |

### 7.3 轴（Axes）

XPath 轴定义了相对于当前节点的节点集方向，共 13 个轴：

| 轴 | 方向 | 说明 |
|----|------|------|
| `child` | 向下 | 直接子节点（默认轴） |
| `parent` | 向上 | 父节点（`..` 等价于 `parent::node()`） |
| `ancestor` | 向上 | 所有祖先节点（含根节点） |
| `ancestor-or-self` | 向上 | 所有祖先 + 自身 |
| `descendant` | 向下 | 所有后代节点 |
| `descendant-or-self` | 向下 | 所有后代 + 自身（`//` 等价于 `/descendant-or-self::node()/`） |
| `following` | 向后 | 文档中当前节点之后的所有节点（不含后代） |
| `following-sibling` | 向后 | 当前节点之后的所有兄弟节点 |
| `preceding` | 向前 | 文档中当前节点之前的所有节点（不含祖先） |
| `preceding-sibling` | 向前 | 当前节点之前的所有兄弟节点 |
| `self` | 自身 | 当前节点（`.` 等价于 `self::node()`） |
| `attribute` | 属性 | 当前节点的所有属性（`@attr` 等价于 `attribute::attr`） |
| `namespace` | 命名空间 | 当前节点的所有命名空间节点 |

```java
// Java 中使用轴
XPath xpath = XPathFactory.newInstance().newXPath();

// 查找所有祖先
NodeList ancestors = (NodeList) xpath.evaluate(
    "//title/ancestor::*", doc, XPathConstants.NODESET);

// 查找后续兄弟
NodeList followingSiblings = (NodeList) xpath.evaluate(
    "//title/following-sibling::*", doc, XPathConstants.NODESET);

// 查找前驱兄弟
NodeList precedingSiblings = (NodeList) xpath.evaluate(
    "//title/preceding-sibling::*", doc, XPathConstants.NODESET);
```

### 7.4 谓词详解

谓词用 `[]` 包裹，用于过滤节点集：

```xpath
// 位置谓词
//book[1]              → 第1个book（XPath位置从1开始）
//book[last()]         → 最后一个book
//book[position() < 3] → 前两个book

// 条件谓词
//book[@category='编程']           → 属性匹配
//book[price > 100]               → 子元素值条件
//book[author='Joshua Bloch']     → 子元素文本条件
//book[price > 100 and @category='编程']  → 组合条件

// 嵌套谓词
//book[author[contains(., 'Bloch')]]   → 嵌套条件

// 多谓词
//book[@category='编程'][1]       → 编程类中的第1个
//book[1][@category='编程']       → 第1个book如果是编程类
```

⚠ **谓词顺序很重要**：`//book[@category='编程'][1]` ≠ `//book[1][@category='编程']`。前者先过滤再取第一个，后者先取第一个再判断。

### 7.5 XPath 2.0/3.0 新特性简介

| 版本 | 新特性 |
|------|--------|
| XPath 2.0 | 序列（取代节点集）、for 表达式、if-then-else、类型系统、正则匹配 `matches()`、字符串拼接 `string-join()` |
| XPath 3.0 | 动态函数调用 `func()`、内联函数 `function($x){$x+1}`、map 类型、箭头操作符 `=>` |
| XPath 3.1 | array 类型、JSON 支持、lookup 操作符 `?key` |

```xpath
-- XPath 2.0 示例
for $b in //book
return $b/title/string()

if (//book[1]/price > 100) then 'expensive' else 'affordable'

matches(//isbn, '\d{3}-\d+-\d+-\d')

string-join(//author/name, ', ')
```

> ⚠ Java 内置的 `javax.xml.xpath` 仅支持 XPath 1.0。如需 2.0+，可使用 Saxon-HE 库。

---

## 8. XSLT 基础

XSLT（eXtensible Stylesheet Language Transformations）用于将 XML 转换为其他格式（HTML、XML、文本等）。

### 8.1 模板匹配

```xml
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <!-- 根模板：匹配文档根节点 -->
    <xsl:template match="/">
        <html>
            <body>
                <h1>图书列表</h1>
                <xsl:apply-templates select="//book"/>
            </body>
        </html>
    </xsl:template>

    <!-- 匹配 book 元素 -->
    <xsl:template match="book">
        <div>
            <h2><xsl:value-of select="title"/></h2>
            <p>价格: <xsl:value-of select="price"/></p>
        </div>
    </xsl:template>
</xsl:stylesheet>
```

### 8.2 xsl:value-of

提取节点值：

```xml
<xsl:value-of select="title"/>              <!-- 元素文本 -->
<xsl:value-of select="@isbn"/>              <!-- 属性值 -->
<xsl:value-of select="format-number(price, '#.00')"/>  <!-- 格式化数字 -->
```

### 8.3 xsl:for-each

遍历节点集：

```xml
<xsl:for-each select="//book">
    <tr>
        <td><xsl:value-of select="title"/></td>
        <td><xsl:value-of select="price"/></td>
    </tr>
</xsl:for-each>
```

### 8.4 xsl:if

条件判断（无 else 分支）：

```xml
<xsl:if test="price > 100">
    <span class="expensive">高价图书</span>
</xsl:if>
```

### 8.5 xsl:choose

多条件分支：

```xml
<xsl:choose>
    <xsl:when test="price > 200">昂贵</xsl:when>
    <xsl:when test="price > 100">中等</xsl:when>
    <xsl:otherwise>实惠</xsl:otherwise>
</xsl:choose>
```

### 8.6 xsl:sort

排序：

```xml
<xsl:for-each select="//book">
    <xsl:sort select="price" data-type="number" order="descending"/>
    <xsl:sort select="title" data-type="text" order="ascending"/>
    <p><xsl:value-of select="title"/> - <xsl:value-of select="price"/></p>
</xsl:for-each>
```

| 属性 | 说明 | 值 |
|------|------|-----|
| `select` | 排序键 | XPath 表达式 |
| `data-type` | 数据类型 | `text`（默认）/ `number` |
| `order` | 排序方向 | `ascending`（默认）/ `descending` |
| `case-order` | 大小写顺序 | `upper-first` / `lower-first` |

### 8.7 xsl:variable 与 xsl:param

```xml
<!-- 变量：赋值后不可变 -->
<xsl:variable name="discount" select="0.8"/>
<xsl:variable name="siteName">我的书店</xsl:variable>

<!-- 使用变量 -->
<p>折后价: <xsl:value-of select="price * $discount"/></p>

<!-- 参数：可从外部传入 -->
<xsl:param name="maxPrice" select="100"/>
<xsl:for-each select="//book[price &lt;= $maxPrice]">
    <xsl:value-of select="title"/>
</xsl:for-each>
```

### 8.8 xsl:include 与 xsl:import

```xml
<!-- include：平级引入，后定义覆盖先定义 -->
<xsl:include href="common-templates.xsl"/>

<!-- import：低优先级引入，当前样式表覆盖导入的 -->
<xsl:import href="base-styles.xsl"/>
```

| 指令 | 优先级 | 用途 |
|------|--------|------|
| `xsl:include` | 同级 | 模块化拆分 |
| `xsl:import` | 低优先级 | 覆盖基础模板 |

### 8.9 输出控制

```xml
<xsl:output method="html" encoding="UTF-8" indent="yes"
            doctype-public="-//W3C//DTD HTML 4.01//EN"
            doctype-system="http://www.w3.org/TR/html4/strict.dtd"/>
```

| method | 说明 |
|--------|------|
| `xml` | 输出 XML |
| `html` | 输出 HTML（如 `<br>` 不需要闭合） |
| `text` | 输出纯文本 |

### 8.10 Java 中执行 XSLT

```java
import javax.xml.transform.*;

// 执行 XSLT 转换
TransformerFactory tf = TransformerFactory.newInstance();
Transformer transformer = tf.newTransformer(new StreamSource("transform.xsl"));

// 传入参数
transformer.setParameter("maxPrice", 100);

transformer.transform(
    new StreamSource("data.xml"),
    new StreamResult(new File("output.html"))
);
```

---

## 9. SAX 解析详解

SAX（Simple API for XML）是事件驱动的推模式解析器，内存占用极低，适合大文件只读场景。

### 9.1 ContentHandler 接口

```java
import org.xml.sax.*;
import org.xml.sax.helpers.DefaultHandler;

public class BookHandler extends DefaultHandler {
    private StringBuilder currentText = new StringBuilder();
    private String currentElement;

    @Override
    public void startDocument() throws SAXException {
        System.out.println("文档开始");
    }

    @Override
    public void endDocument() throws SAXException {
        System.out.println("文档结束");
    }

    @Override
    public void startElement(String uri, String localName, String qName,
                             Attributes attributes) throws SAXException {
        currentElement = qName;
        currentText.setLength(0);
        // 读取属性
        for (int i = 0; i < attributes.getLength(); i++) {
            System.out.printf("  属性: %s=%s%n",
                attributes.getQName(i), attributes.getValue(i));
        }
    }

    @Override
    public void endElement(String uri, String localName, String qName)
            throws SAXException {
        if ("title".equals(qName)) {
            System.out.println("书名: " + currentText.toString().trim());
        } else if ("price".equals(qName)) {
            System.out.println("价格: " + currentText.toString().trim());
        }
        currentElement = null;
    }

    @Override
    public void characters(char[] ch, int start, int length) throws SAXException {
        // ⚠ characters 可能被多次调用！必须追加而非覆盖
        currentText.append(ch, start, length);
    }
}
```

⚠ **SAX 的 characters() 可能被多次调用**：解析器可能在文本中遇到实体引用、CDATA 边界等时分段回调，必须用 StringBuilder 追加。

### 9.2 ErrorHandler

```java
public class MyErrorHandler implements ErrorHandler {
    @Override
    public void warning(SAXParseException e) throws SAXException {
        System.err.println("警告: " + e.getMessage() + " (行:" + e.getLineNumber() + ")");
    }

    @Override
    public void error(SAXParseException e) throws SAXException {
        System.err.println("错误: " + e.getMessage() + " (行:" + e.getLineNumber() + ")");
    }

    @Override
    public void fatalError(SAXParseException e) throws SAXException {
        System.err.println("致命错误: " + e.getMessage());
        throw e;
    }
}
```

### 9.3 DTDHandler

处理 DTD 中未解析实体和符号声明的回调：

```java
public class MyDTDHandler implements DTDHandler {
    @Override
    public void notationDecl(String name, String publicId, String systemId) {
        System.out.println("符号声明: " + name);
    }

    @Override
    public void unparsedEntityDecl(String name, String publicId,
                                    String systemId, String notationName) {
        System.out.println("未解析实体: " + name + " -> " + systemId);
    }
}
```

### 9.4 SAX 过滤器

XMLFilter 可以在解析链中插入过滤逻辑：

```java
import org.xml.sax.*;
import org.xml.sax.helpers.XMLFilterImpl;

public class NamespaceFilter extends XMLFilterImpl {
    private String targetNamespace;

    public NamespaceFilter(String namespace) {
        this.targetNamespace = namespace;
    }

    @Override
    public void startElement(String uri, String localName, String qName,
                             Attributes atts) throws SAXException {
        // 将所有元素映射到目标命名空间
        super.startElement(targetNamespace, localName, qName, atts);
    }
}
```

### 9.5 SAX 完整示例

```java
import javax.xml.parsers.*;
import org.xml.sax.*;

public class SAXParserDemo {
    public static void main(String[] args) throws Exception {
        SAXParserFactory factory = SAXParserFactory.newInstance();
        factory.setNamespaceAware(true);

        // XXE 防护
        factory.setFeature("http://xml.org/sax/features/external-general-entities", false);
        factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);

        SAXParser parser = factory.newSAXParser();
        XMLReader reader = parser.getXMLReader();

        // 设置处理器
        reader.setContentHandler(new BookHandler());
        reader.setErrorHandler(new MyErrorHandler());

        // 可选：添加过滤器
        XMLFilter filter = new NamespaceFilter("http://example.com");
        filter.setParent(reader);
        filter.setContentHandler(new BookHandler());

        // 解析
        reader.parse(new InputSource(new FileInputStream("books.xml")));
    }
}
```

---

## 10. DOM 深度

### 10.1 DOM 解析基础

```java
DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
// XXE 防护（必须！）
factory.setFeature("http://xml.org/sax/features/external-general-entities", false);
factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);

Document doc = factory.newDocumentBuilder().parse(new File("data.xml"));
NodeList books = doc.getElementsByTagName("book");
Element book = (Element) books.item(0);
String title = book.getElementsByTagName("title").item(0).getTextContent();
String isbn = book.getAttribute("isbn");
```

### 10.2 Node 类型体系

DOM 中一切皆 Node，不同节点类型有不同子类：

| 节点类型 | short 值 | 接口 | 说明 |
|---------|---------|------|------|
| `ELEMENT_NODE` | 1 | Element | 元素节点 |
| `ATTRIBUTE_NODE` | 2 | Attr | 属性节点 |
| `TEXT_NODE` | 3 | Text | 文本节点 |
| `CDATA_SECTION_NODE` | 4 | CDATASection | CDATA 区段 |
| `ENTITY_REFERENCE_NODE` | 5 | EntityReference | 实体引用 |
| `PROCESSING_INSTRUCTION_NODE` | 7 | ProcessingInstruction | 处理指令 |
| `COMMENT_NODE` | 8 | Comment | 注释 |
| `DOCUMENT_NODE` | 9 | Document | 文档根节点 |
| `DOCUMENT_TYPE_NODE` | 10 | DocumentType | DTD 声明 |
| `DOCUMENT_FRAGMENT_NODE` | 11 | DocumentFragment | 文档片段 |

```java
// 遍历节点类型
Node node = doc.getDocumentElement();
switch (node.getNodeType()) {
    case Node.ELEMENT_NODE:
        System.out.println("元素: " + node.getNodeName());
        break;
    case Node.TEXT_NODE:
        System.out.println("文本: " + node.getTextContent());
        break;
    case Node.ATTRIBUTE_NODE:
        System.out.println("属性: " + node.getNodeName() + "=" + node.getNodeValue());
        break;
}
```

### 10.3 Document 操作

```java
Document doc = DocumentBuilderFactory.newInstance()
    .newDocumentBuilder().newDocument();

// 创建元素
Element root = doc.createElement("bookstore");
doc.appendChild(root);

// 创建带命名空间的元素
Element book = doc.createElementNS("http://example.com", "bk:book");

// 创建文本节点
Text titleText = doc.createTextNode("Java核心技术");

// 创建 CDATA
CDATASection cdata = doc.createCDATASection("if (a < b && c > d) {}");

// 创建注释
Comment comment = doc.createComment("这是一条注释");

// 创建处理指令
ProcessingInstruction pi = doc.createProcessingInstruction(
    "xml-stylesheet", "type=\"text/xsl\" href=\"style.xsl\"");

// 创建文档片段（轻量级容器，插入时子节点代替片段本身）
DocumentFragment fragment = doc.createDocumentFragment();
fragment.appendChild(doc.createElement("item"));
fragment.appendChild(doc.createElement("item"));
root.appendChild(fragment); // fragment 的子节点直接挂到 root 下
```

### 10.4 Element 操作

```java
Element book = doc.createElement("book");

// 属性操作
book.setAttribute("isbn", "978-xxx");               // 设置属性
book.setAttributeNS("http://example.com", "bk:lang", "zh-CN"); // 带命名空间
String isbn = book.getAttribute("isbn");             // 获取属性
book.removeAttribute("isbn");                        // 删除属性
boolean hasAttr = book.hasAttribute("isbn");         // 判断属性存在

// 子元素操作
Element title = doc.createElement("title");
title.setTextContent("Java核心技术");
book.appendChild(title);                             // 追加子节点
book.insertBefore(title, book.getFirstChild());      // 在第一个子节点前插入

// 查找
NodeList titles = book.getElementsByTagName("title");            // 按标签名
NodeList nsTitles = book.getElementsByTagNameNS("http://example.com", "title"); // 带命名空间
```

### 10.5 Attr 操作

```java
// 获取属性节点（而非值）
Attr isbnAttr = book.getAttributeNode("isbn");
System.out.println("Name: " + isbnAttr.getName());     // isbn
System.out.println("Value: " + isbnAttr.getValue());   // 978-xxx
System.out.println("Owner: " + isbnAttr.getOwnerElement().getTagName()); // book

// 属性节点不属于元素的子节点！
// book.getChildNodes() 不包含属性节点
// 需要通过 book.getAttributes() 获取
NamedNodeMap attrs = book.getAttributes();
for (int i = 0; i < attrs.getLength(); i++) {
    Attr attr = (Attr) attrs.item(i);
    System.out.println(attr.getName() + "=" + attr.getValue());
}
```

### 10.6 遍历（TreeWalker / NodeIterator）

DOM Level 2 Traversal 提供了更灵活的遍历方式：

```java
import org.w3c.dom.traversal.*;

DocumentTraversal traversal = (DocumentTraversal) doc;

// NodeIterator：向前遍历
NodeIterator iterator = traversal.createNodeIterator(
    doc.getDocumentElement(),
    NodeFilter.SHOW_ELEMENT,     // 只显示元素节点
    null,                         // 无自定义过滤器
    false
);

Node node;
while ((node = iterator.nextNode()) != null) {
    System.out.println("元素: " + ((Element) node).getTagName());
}

// TreeWalker：可双向遍历，可跳过子树
TreeWalker walker = traversal.createTreeWalker(
    doc.getDocumentElement(),
    NodeFilter.SHOW_ELEMENT,
    new NodeFilter() {
        @Override
        public short acceptNode(Node n) {
            // 跳过 debug 元素
            if ("debug".equals(((Element) n).getTagName())) {
                return NodeFilter.FILTER_REJECT; // 拒绝且不遍历子节点
            }
            return NodeFilter.FILTER_ACCEPT;
        }
    },
    false
);

// TreeWalker 可以导航
Node current = walker.getCurrentNode();
Node firstChild = walker.firstChild();
Node nextSibling = walker.nextSibling();
Node parent = walker.parentNode();
```

| 特性 | NodeIterator | TreeWalker |
|------|-------------|------------|
| 遍历方向 | 只能向前 | 双向 |
| 导航 | `nextNode()`, `previousNode()` | `firstChild()`, `nextSibling()`, `parentNode()` 等 |
| 跳过子树 | 不支持（FILTER_SKIP 仍遍历子节点） | 支持（FILTER_REJECT 不遍历子节点） |

### 10.7 DOM Level 3 特性

```java
// DOM Level 3 增加的功能

// 1. 文档编码和版本信息
doc.setXmlVersion("1.1");
doc.setXmlStandalone(true);

// 2. 节点文本比较
boolean isSame = node.isSameNode(otherNode);   // 是否同一个对象
boolean isEqual = node.isEqualNode(otherNode); // 是否相等（深度比较）

// 3. 节点查找
String baseURI = node.getBaseURI();            // 基础 URI
boolean hasChild = node.hasChildNodes();        // 是否有子节点

// 4. DOMConfiguration（文档规范化）
DOMConfiguration config = doc.getDomConfig();
config.setParameter("canonical-form", true);
doc.normalizeDocument();  // 规范化文档
```

### 10.8 DOM 写出

```java
Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
Element root = doc.createElement("config");
doc.appendChild(root);
Element db = doc.createElement("database");
db.setTextContent("localhost");
root.appendChild(db);

Transformer t = TransformerFactory.newInstance().newTransformer();
t.setOutputProperty(OutputKeys.INDENT, "yes");
t.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
t.transform(new DOMSource(doc), new StreamResult(new File("output.xml")));
```

---

## 11. StAX 深度

### 11.1 StAX 流式读取（游标模型）

```java
XMLStreamReader reader = XMLInputFactory.newInstance()
    .createXMLStreamReader(new FileInputStream("data.xml"));
while (reader.hasNext()) {
    int event = reader.next();
    if (event == XMLStreamConstants.START_ELEMENT) {
        String name = reader.getLocalName();
        if ("title".equals(name)) {
            String attr = reader.getAttributeValue(null, "lang"); // ⚠ 在 getElementText 之前
            String text = reader.getElementText();
        }
    }
}
reader.close();
```

### 11.2 事件模型（XMLEventReader）

XMLEventReader 提供面向对象的迭代方式，每个事件是一个对象：

```java
import javax.xml.stream.*;
import javax.xml.stream.events.*;

XMLEventReader eventReader = XMLInputFactory.newInstance()
    .createXMLEventReader(new FileInputStream("data.xml"));

while (eventReader.hasNext()) {
    XMLEvent event = eventReader.nextEvent();

    if (event.isStartDocument()) {
        System.out.println("文档开始");
    } else if (event.isStartElement()) {
        StartElement start = event.asStartElement();
        System.out.println("开始元素: " + start.getName());

        // 读取属性
        Iterator<Attribute> attrs = start.getAttributes();
        while (attrs.hasNext()) {
            Attribute attr = attrs.next();
            System.out.println("  属性: " + attr.getName() + "=" + attr.getValue());
        }

        // 读取命名空间
        Iterator<Namespace> ns = start.getNamespaces();
        while (ns.hasNext()) {
            Namespace n = ns.next();
            System.out.println("  命名空间: " + n.getPrefix() + "=" + n.getNamespaceURI());
        }
    } else if (event.isEndElement()) {
        EndElement end = event.asEndElement();
        System.out.println("结束元素: " + end.getName());
    } else if (event.isCharacters()) {
        Characters chars = event.asCharacters();
        if (!chars.isWhiteSpace()) {
            System.out.println("文本: " + chars.getData());
        }
    } else if (event.getEventType() == XMLStreamConstants.PROCESSING_INSTRUCTION) {
        ProcessingInstruction pi = (ProcessingInstruction) event;
        System.out.println("PI: " + pi.getTarget() + " -> " + pi.getData());
    }
}
eventReader.close();
```

### 11.3 游标模型 vs 事件模型对比

| 特性 | XMLStreamReader（游标） | XMLEventReader（事件） |
|------|------------------------|----------------------|
| API 风格 | 过程式，int 事件类型 | 面向对象，XMLEvent 对象 |
| 内存占用 | 更低 | 略高（创建事件对象） |
| 信息访问 | 通过方法调用 | 通过事件对象属性 |
| 可缓存 | 否，只能向前 | 是，可 peek / 放回 |
| 适用场景 | 高性能、简单处理 | 需要事件对象、可缓存 |

⭐ **推荐**：大多数场景用游标模型（XMLStreamReader），需要事件对象或可缓存时用事件模型。

### 11.4 XMLStreamWriter 详解

```java
import javax.xml.stream.*;

XMLStreamWriter w = XMLOutputFactory.newInstance()
    .createXMLStreamWriter(new FileOutputStream("output.xml"), "UTF-8");

// XML 声明
w.writeStartDocument("UTF-8", "1.0");

// 带命名空间的元素
w.writeStartElement("bk", "bookstore", "http://example.com");
w.writeNamespace("bk", "http://example.com");
w.writeNamespace("xsi", "http://www.w3.org/2001/XMLSchema-instance");

// 元素 + 属性
w.writeStartElement("bk", "book", "http://example.com");
w.writeAttribute("isbn", "978-xxx");
w.writeAttribute("bk", "http://example.com", "lang", "zh-CN");

// 文本内容
w.writeStartElement("title");
w.writeCharacters("Java核心技术");  // 自动转义特殊字符
w.writeEndElement();

// CDATA
w.writeStartElement("code");
w.writeCData("if (a < b && c > d) {}");
w.writeEndElement();

// 注释
w.writeComment("这是一条注释");

// 处理指令
w.writeProcessingInstruction("xml-stylesheet", "type=\"text/xsl\" href=\"style.xsl\"");

// 空元素
w.writeEmptyElement("cache");
w.writeAttribute("enabled", "true");

// 结束
w.writeEndElement();  // book
w.writeEndElement();  // bookstore
w.writeEndDocument();
w.close();
```

⚠ **XMLStreamWriter 常见陷阱**：
- `writeCharacters()` 会自动转义 `<`、`&` 等字符
- `writeCData()` 不会转义，内容不能包含 `]]>`
- 必须保证 `writeStartElement` 和 `writeEndElement` 配对

### 11.5 XMLEventWriter

```java
import javax.xml.stream.*;
import javax.xml.stream.events.*;

XMLEventFactory eventFactory = XMLEventFactory.newInstance();
XMLEventWriter eventWriter = XMLOutputFactory.newInstance()
    .createXMLEventWriter(new FileOutputStream("output.xml"), "UTF-8");

// 使用事件工厂创建事件
XMLEvent startDoc = eventFactory.createStartDocument("UTF-8", "1.0");
XMLEvent startRoot = eventFactory.createStartElement(
    new QName("bookstore"), null, null);
XMLEvent title = eventFactory.createStartElement(
    new QName("title"), null, null);
XMLEvent titleText = eventFactory.createCharacters("Java核心技术");
XMLEvent endTitle = eventFactory.createEndElement(
    new QName("title"), null);
XMLEvent endRoot = eventFactory.createEndElement(
    new QName("bookstore"), null);
XMLEvent endDoc = eventFactory.createEndDocument();

// 写入事件
eventWriter.add(startDoc);
eventWriter.add(startRoot);
eventWriter.add(title);
eventWriter.add(titleText);
eventWriter.add(endTitle);
eventWriter.add(endRoot);
eventWriter.add(endDoc);
eventWriter.close();
```

### 11.6 StAX 过滤器

```java
import javax.xml.stream.*;

// 创建只接受特定元素的过滤器
XMLInputFactory factory = XMLInputFactory.newInstance();
XMLStreamReader reader = factory.createXMLStreamReader(new FileInputStream("data.xml"));

// 使用 StreamFilter
XMLStreamReader filtered = factory.createFilteredReader(reader, new StreamFilter() {
    @Override
    public boolean accept(XMLStreamReader reader) {
        // 只保留 START_ELEMENT 和 END_ELEMENT 事件
        return reader.isStartElement() || reader.isEndElement();
    }
});

while (filtered.hasNext()) {
    int event = filtered.next();
    if (event == XMLStreamConstants.START_ELEMENT) {
        System.out.println("元素: " + filtered.getLocalName());
    }
}
filtered.close();
```

---

## 12. JAXB 详解

JAXB（Java Architecture for XML Binding）将 Java 对象与 XML 互相转换。

### 12.1 基础注解

```java
import jakarta.xml.bind.annotation.*;  // Jakarta EE 9+
// import javax.xml.bind.annotation.*;  // Java 8 (JDK 内置)

@XmlRootElement(name = "book", namespace = "http://example.com")
@XmlType(propOrder = {"title", "authors", "price", "year"})
@XmlAccessorType(XmlAccessType.FIELD)
public class Book {

    @XmlAttribute(name = "isbn", required = true)
    private String isbn;

    @XmlElement(name = "title", namespace = "http://example.com")
    private String title;

    @XmlElement(name = "author")
    @XmlElementWrapper(name = "authors")  // 列表包装元素
    private List<String> authors = new ArrayList<>();

    @XmlElement(name = "price")
    private BigDecimal price;

    @XmlElement(name = "year")
    private int year;

    @XmlAttribute(name = "category")
    private Category category;

    @XmlTransient  // 忽略此字段
    private String internalNote;

    // 必须有无参构造器
    public Book() {}

    // getter/setter 省略...
}
```

### 12.2 核心注解详解

| 注解 | 作用 | 常用属性 |
|------|------|---------|
| `@XmlRootElement` | 指定根元素 | `name`, `namespace` |
| `@XmlElement` | 映射子元素 | `name`, `namespace`, `required`, `defaultValue`, `nillable` |
| `@XmlAttribute` | 映射属性 | `name`, `required` |
| `@XmlType` | 控制类型映射 | `name`, `propOrder`, `factoryClass`, `factoryMethod` |
| `@XmlEnum` | 枚举映射 | `value`（基类型） |
| `@XmlEnumValue` | 枚举值映射 | `value` |
| `@XmlElementWrapper` | 列表包装元素 | `name`, `namespace`, `nillable` |
| `@XmlTransient` | 忽略字段 | — |
| `@XmlAccessorType` | 控制字段/属性映射方式 | `value`（FIELD / PROPERTY / NONE / PUBLIC_MEMBER） |
| `@XmlAccessorOrder` | 字段排序 | `value`（ALPHABETICAL / UNDEFINED） |
| `@XmlValue` | 映射元素的文本内容 | — |
| `@XmlJavaTypeAdapter` | 自定义适配器 | `value`（适配器类） |

### 12.3 @XmlEnum 枚举映射

```java
@XmlEnum
public enum Category {
    @XmlEnumValue("编程") PROGRAMMING,
    @XmlEnumValue("文学") LITERATURE,
    @XmlEnumValue("科学") SCIENCE
}
// XML 中：<category>编程</category>
// Java 中：Category.PROGRAMMING
```

### 12.4 @XmlJavaTypeAdapter 自定义适配器

当 JAXB 不支持某种类型（如 `Map`、`LocalDate`）时，需要自定义适配器：

```java
import jakarta.xml.bind.annotation.adapters.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

// 自定义适配器：LocalDate <-> String
public class LocalDateAdapter extends XmlAdapter<String, LocalDate> {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ISO_LOCAL_DATE;

    @Override
    public LocalDate unmarshal(String v) {
        return v != null ? LocalDate.parse(v, FMT) : null;
    }

    @Override
    public String marshal(LocalDate v) {
        return v != null ? v.format(FMT) : null;
    }
}

// 使用
@XmlJavaTypeAdapter(LocalDateAdapter.class)
@XmlElement(name = "publishDate")
private LocalDate publishDate;
```

**Map 适配器示例**：

```java
// Map 不能直接映射，需要适配为可序列化结构
public class MapAdapter extends XmlAdapter<MapAdapter.MapEntryList, Map<String, String>> {

    public static class MapEntryList {
        @XmlElement(name = "entry")
        public List<MapEntry> entries = new ArrayList<>();
    }

    public static class MapEntry {
        @XmlAttribute public String key;
        @XmlAttribute public String value;
        public MapEntry() {}
        public MapEntry(String key, String value) {
            this.key = key;
            this.value = value;
        }
    }

    @Override
    public MapEntryList marshal(Map<String, String> map) {
        MapEntryList list = new MapEntryList();
        for (Map.Entry<String, String> e : map.entrySet()) {
            list.entries.add(new MapEntry(e.getKey(), e.getValue()));
        }
        return list;
    }

    @Override
    public Map<String, String> unmarshal(MapEntryList list) {
        Map<String, String> map = new LinkedHashMap<>();
        for (MapEntry e : list.entries) {
            map.put(e.key, e.value);
        }
        return map;
    }
}
```

### 12.5 Marshaller / Unmarshaller

```java
import jakarta.xml.bind.*;

// 创建 JAXB 上下文
JAXBContext context = JAXBContext.newInstance(Book.class);

// ===== 序列化：Java 对象 → XML =====
Marshaller marshaller = context.createMarshaller();
marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);       // 格式化
marshaller.setProperty(Marshaller.JAXB_ENCODING, "UTF-8");           // 编码
marshaller.setProperty(Marshaller.JAXB_FRAGMENT, false);             // 是否省略 XML 声明
marshaller.setProperty(Marshaller.JAXB_SCHEMA_LOCATION,              // 指定 schema 位置
    "http://example.com schema.xsd");

Book book = new Book();
book.setIsbn("978-xxx");
book.setTitle("Java核心技术");
book.setPrice(new BigDecimal("169.00"));

// 输出到文件
marshaller.marshal(book, new File("book.xml"));
// 输出到字符串
StringWriter sw = new StringWriter();
marshaller.marshal(book, sw);
String xml = sw.toString();

// ===== 反序列化：XML → Java 对象 =====
Unmarshaller unmarshaller = context.createUnmarshaller();

// 可选：启用 schema 验证
SchemaFactory sf = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
Schema schema = sf.newSchema(new File("schema.xsd"));
unmarshaller.setSchema(schema);

Book parsed = (Book) unmarshaller.unmarshal(new File("book.xml"));
System.out.println(parsed.getTitle());  // Java核心技术
```

### 12.6 JAXB 与 Spring Boot 集成

```java
// Spring Boot 中使用 JAXB

// 1. 添加依赖（Spring Boot 3.x / Jakarta EE 9+）
// <dependency>
//     <groupId>jakarta.xml.bind</groupId>
//     <artifactId>jakarta.xml.bind-api</artifactId>
// </dependency>
// <dependency>
//     <groupId>org.glassfish.jaxb</groupId>
//     <artifactId>jaxb-runtime</artifactId>
// </dependency>

// 2. 配置 RestTemplate 支持 XML
@Configuration
public class XmlConfig {
    @Bean
    public RestTemplate restTemplate() {
        RestTemplate rt = new RestTemplate();
        List<HttpMessageConverter<?>> converters = rt.getMessageConverters();
        converters.add(new Jaxb2RootElementHttpMessageConverter());
        return rt;
    }
}

// 3. Controller 中使用
@RestController
@RequestMapping("/api/books")
public class BookController {

    @PostMapping(consumes = MediaType.APPLICATION_XML_VALUE,
                 produces = MediaType.APPLICATION_XML_VALUE)
    public Book createBook(@RequestBody Book book) {
        // Spring 自动将 XML 请求体反序列化为 Book 对象
        book.setYear(LocalDate.now().getYear());
        return book;  // 自动序列化为 XML 响应
    }

    @GetMapping(value = "/{isbn}", produces = MediaType.APPLICATION_XML_VALUE)
    public Book getBook(@PathVariable String isbn) {
        Book book = bookService.findByIsbn(isbn);
        return book;
    }
}

// 4. 使用 WebServiceTemplate（SOAP 客户端）
@Configuration
public class SoapClientConfig {
    @Bean
    public Jaxb2Marshaller marshaller() {
        Jaxb2Marshaller m = new Jaxb2Marshaller();
        m.setPackagesToScan("com.example.dto");
        m.setSchema(new ClassPathResource("schema.xsd"));
        return m;
    }

    @Bean
    public WebServiceTemplate webServiceTemplate(Jaxb2Marshaller marshaller) {
        WebServiceTemplate wst = new WebServiceTemplate();
        wst.setMarshaller(marshaller);
        wst.setUnmarshaller(marshaller);
        return wst;
    }
}
```

---

## 13. XML 数字签名与加密简介

### 13.1 XML 数字签名

XML Signature（W3C 标准）为 XML 数据提供完整性、身份认证和不可抵赖性。

**三种签名类型**：

| 类型 | 说明 | 签名对象 |
|------|------|---------|
| Enveloping | 签名包含被签数据 | 签名是容器 |
| Enveloped | 签名嵌入被签数据 | 签名在被签文档内 |
| Detached | 签名与数据分离 | 独立文档 |

**签名结构**：

```xml
<Signature xmlns="http://www.w3.org/2000/09/xmldsig#">
    <SignedInfo>
        <CanonicalizationMethod Algorithm="http://www.w3.org/2001/10/xml-exc-c14n#"/>
        <SignatureMethod Algorithm="http://www.w3.org/2001/04/xmldsig-more#rsa-sha256"/>
        <Reference URI="#data">
            <Transforms>
                <Transform Algorithm="http://www.w3.org/2001/10/xml-exc-c14n#"/>
            </Transforms>
            <DigestMethod Algorithm="http://www.w3.org/2001/04/xmlenc#sha256"/>
            <DigestValue>...</DigestValue>
        </Reference>
    </SignedInfo>
    <SignatureValue>...</SignatureValue>
    <KeyInfo>
        <X509Data>
            <X509Certificate>...</X509Certificate>
        </X509Data>
    </KeyInfo>
</Signature>
```

```java
import javax.xml.crypto.dsig.*;
import javax.xml.crypto.dsig.dom.*;
import javax.xml.crypto.dsig.keyinfo.*;
import javax.xml.crypto.dsig.spec.*;
import java.security.*;

// XML 数字签名示例
public class XmlSigner {
    public static void sign(Document doc, PrivateKey privateKey, X509Certificate cert)
            throws Exception {
        // 创建签名工厂
        XMLSignatureFactory fac = XMLSignatureFactory.getInstance("DOM");

        // 定义引用
        Reference ref = fac.newReference(
            "",
            fac.newDigestMethod(DigestMethod.SHA256, null),
            Collections.singletonList(
                fac.newTransform(Transform.ENVELOPED,
                    (TransformSpec) null)),
            null, null);

        // 创建 SignedInfo
        SignedInfo si = fac.newSignedInfo(
            fac.newCanonicalizationMethod(
                CanonicalizationMethod.EXCLUSIVE,
                (C14NMethodParameterSpec) null),
            fac.newSignatureMethod(
                "http://www.w3.org/2001/04/xmldsig-more#rsa-sha256", null),
            Collections.singletonList(ref));

        // 创建 KeyInfo
        KeyInfoFactory kif = fac.getKeyInfoFactory();
        X509Data x509d = kif.newX509Data(Collections.singletonList(cert));
        KeyInfo ki = kif.newKeyInfo(Collections.singletonList(x509d));

        // 签名
        DOMSignContext signContext = new DOMSignContext(privateKey, doc.getDocumentElement());
        XMLSignature signature = fac.newXMLSignature(si, ki);
        signature.sign(signContext);
    }
}
```

### 13.2 XML 加密

XML Encryption（W3C 标准）对 XML 数据进行加密，支持部分加密。

```xml
<EncryptedData xmlns="http://www.w3.org/2001/04/xmlenc#"
               Type="http://www.w3.org/2001/04/xmlenc#Element">
    <EncryptionMethod Algorithm="http://www.w3.org/2001/04/xmlenc#aes256-cbc"/>
    <KeyInfo xmlns="http://www.w3.org/2000/09/xmldsig#">
        <EncryptedKey xmlns="http://www.w3.org/2001/04/xmlenc#">
            <EncryptionMethod Algorithm="http://www.w3.org/2001/04/xmlenc#rsa-oaep-mgf1p"/>
            <KeyInfo>
                <KeyName>my-key</KeyName>
            </KeyInfo>
            <CipherValue>...</CipherValue>
        </EncryptedKey>
    </KeyInfo>
    <CipherValue>...</CipherValue>
</EncryptedData>
```

---

## 14. XSL-FO 简介

XSL-FO（XSL Formatting Objects）是用于格式化输出的 XML 词汇表，主要用于生成 PDF 等印刷品。

```xml
<?xml version="1.0" encoding="UTF-8"?>
<fo:root xmlns:fo="http://www.w3.org/1999/XSL/Format">
    <fo:layout-master-set>
        <fo:simple-page-master master-name="A4">
            <fo:region-body margin="2cm"/>
            <fo:region-before extent="3cm"/>
            <fo:region-after extent="1.5cm"/>
        </fo:simple-page-master>
    </fo:layout-master-set>

    <fo:page-sequence master-reference="A4">
        <fo:flow flow-name="xsl-region-body">
            <fo:block font-size="24pt" font-weight="bold" text-align="center">
                图书目录
            </fo:block>
            <fo:block font-size="12pt" space-before="1em">
                Java核心技术 - ¥169.00
            </fo:block>
            <fo:table>
                <fo:table-body>
                    <fo:table-row>
                        <fo:table-cell><fo:block>书名</fo:block></fo:table-cell>
                        <fo:table-cell><fo:block>价格</fo:block></fo:table-cell>
                    </fo:table-row>
                </fo:table-body>
            </fo:table>
        </fo:flow>
    </fo:page-sequence>
</fo:root>
```

| 常用处理器 | 说明 |
|-----------|------|
| Apache FOP | 开源，Java 实现 |
| Antenna House | 商业，功能最全 |
| RenderX XEP | 商业，高质量输出 |

⭐ **典型流程**：XML → XSLT → XSL-FO → FOP → PDF

---

## 15. SVG 简介与基本结构

SVG（Scalable Vector Graphics）是基于 XML 的矢量图形格式。

```xml
<?xml version="1.0" encoding="UTF-8"?>
<svg xmlns="http://www.w3.org/2000/svg"
     width="400" height="300" viewBox="0 0 400 300">
    <!-- 矩形 -->
    <rect x="10" y="10" width="200" height="100"
          fill="#4A90D9" stroke="#333" stroke-width="2" rx="10"/>

    <!-- 圆形 -->
    <circle cx="300" cy="60" r="50" fill="#E74C3C" opacity="0.8"/>

    <!-- 椭圆 -->
    <ellipse cx="100" cy="200" rx="80" ry="40" fill="#2ECC71"/>

    <!-- 线段 -->
    <line x1="0" y1="250" x2="400" y2="250" stroke="#999" stroke-width="1"/>

    <!-- 多边形 -->
    <polygon points="300,150 350,250 250,250" fill="#F39C12"/>

    <!-- 文本 -->
    <text x="20" y="140" font-family="Arial" font-size="16" fill="#333">
        Hello SVG
    </text>

    <!-- 路径 -->
    <path d="M 50 250 C 100 200, 200 300, 250 250"
          fill="none" stroke="#9B59B6" stroke-width="3"/>

    <!-- 分组 + 变换 -->
    <g transform="translate(200, 150) rotate(45)">
        <rect width="40" height="40" fill="#1ABC9C"/>
    </g>
</svg>
```

### Java 中生成 SVG

```java
import java.io.*;

public class SvgGenerator {
    public static void main(String[] args) throws Exception {
        try (PrintWriter w = new PrintWriter(new FileWriter("chart.svg"))) {
            w.println("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
            w.println("<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"500\" height=\"300\">");

            // 柱状图
            String[] labels = {"Java", "Python", "Go", "Rust"};
            int[] values = {90, 75, 60, 45};
            int barWidth = 80;
            int gap = 20;
            int maxVal = 100;

            for (int i = 0; i < labels.length; i++) {
                int x = 50 + i * (barWidth + gap);
                int barHeight = (int) (values[i] * 2.0);
                int y = 250 - barHeight;

                w.printf("<rect x=\"%d\" y=\"%d\" width=\"%d\" height=\"%d\" fill=\"#4A90D9\"/>%n",
                    x, y, barWidth, barHeight);
                w.printf("<text x=\"%d\" y=\"270\" font-size=\"12\" text-anchor=\"middle\">%s</text>%n",
                    x + barWidth / 2, labels[i]);
                w.printf("<text x=\"%d\" y=\"%d\" font-size=\"12\" text-anchor=\"middle\">%d</text>%n",
                    x + barWidth / 2, y - 5, values[i]);
            }

            w.println("</svg>");
        }
    }
}
```

---

## 16. SOAP 消息格式详解

SOAP（Simple Object Access Protocol）是基于 XML 的消息协议，用于 Web 服务通信。

### 16.1 SOAP 消息结构

```xml
<?xml version="1.0" encoding="UTF-8"?>
<soap:Envelope xmlns:soap="http://www.w3.org/2003/05/soap-envelope"
               xmlns:m="http://example.com/bookservice">
    <!-- SOAP Header（可选）：元数据、安全、事务等 -->
    <soap:Header>
        <m:AuthHeader>
            <m:Username>admin</m:Username>
            <m:Token>abc123</m:Token>
        </m:AuthHeader>
    </soap:Header>

    <!-- SOAP Body（必需）：消息内容 -->
    <soap:Body>
        <m:GetBookRequest>
            <m:isbn>978-xxx</m:isbn>
        </m:GetBookRequest>
    </soap:Body>

    <!-- SOAP Fault（仅在错误时出现） -->
    <!--
    <soap:Body>
        <soap:Fault>
            <soap:Code>
                <soap:Value>soap:Sender</soap:Value>
                <soap:Subcode>
                    <soap:Value>m:InvalidIsbn</soap:Value>
                </soap:Subcode>
            </soap:Code>
            <soap:Reason>
                <soap:Text xml:lang="zh-CN">ISBN 格式无效</soap:Text>
            </soap:Reason>
            <soap:Detail>
                <m:ValidationError>ISBN 必须为 13 位数字</m:ValidationError>
            </soap:Detail>
        </soap:Fault>
    </soap:Body>
    -->
</soap:Envelope>
```

### 16.2 SOAP 版本对比

| 特性 | SOAP 1.1 | SOAP 1.2 |
|------|----------|----------|
| 命名空间 | `http://schemas.xmlsoap.org/soap/envelope/` | `http://www.w3.org/2003/05/soap-envelope` |
| Content-Type | `text/xml` | `application/soap+xml` |
| Fault 结构 | `faultcode` / `faultstring` / `detail` | `Code` / `Reason` / `Detail`（更结构化） |
| HTTP 状态码 | 错误也返回 500 | 可返回 400/500 等不同状态码 |

### 16.3 Java SOAP 客户端示例

```java
import javax.xml.soap.*;
import jakarta.xml.ws.*;  // JAX-WS

// 方式1：使用 SAAJ API（低级别）
public class SoapClient {
    public static void callSoapService() throws Exception {
        // 创建连接
        SOAPConnectionFactory factory = SOAPConnectionFactory.newInstance();
        SOAPConnection connection = factory.createConnection();

        // 创建消息
        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage message = messageFactory.createMessage();

        SOAPPart soapPart = message.getSOAPPart();
        SOAPEnvelope envelope = soapPart.getEnvelope();
        SOAPBody body = envelope.getBody();

        // 构建请求体
        QName bodyName = new QName("http://example.com", "GetBookRequest", "m");
        SOAPBodyElement bodyElement = body.addBodyElement(bodyName);
        bodyElement.addChildElement("isbn").addTextNode("978-xxx");

        // 发送请求
        String endpoint = "http://example.com/bookservice";
        SOAPMessage response = connection.call(message, endpoint);

        // 解析响应
        SOAPBody respBody = response.getSOAPBody();
        if (respBody.hasFault()) {
            SOAPFault fault = respBody.getFault();
            System.err.println("SOAP Fault: " + fault.getFaultString());
        } else {
            String title = respBody.getElementsByTagName("title").item(0).getTextContent();
            System.out.println("书名: " + title);
        }

        connection.close();
    }
}

// 方式2：使用 JAX-WS（高级别，推荐）
// 需要先用 wsimport 生成客户端代码：
// wsimport -p com.example.client http://example.com/bookservice?wsdl
```

---

## 17. WSDL 结构详解

WSDL（Web Services Description Language）描述 SOAP Web 服务的接口。

### 17.1 WSDL 文档结构

```xml
<?xml version="1.0" encoding="UTF-8"?>
<definitions xmlns="http://schemas.xmlsoap.org/wsdl/"
             xmlns:soap="http://schemas.xmlsoap.org/wsdl/soap/"
             xmlns:tns="http://example.com/bookservice"
             xmlns:xsd="http://www.w3.org/2001/XMLSchema"
             targetNamespace="http://example.com/bookservice">

    <!-- 1. Types：数据类型定义 -->
    <types>
        <xsd:schema targetNamespace="http://example.com/bookservice">
            <xsd:element name="GetBookRequest">
                <xsd:complexType>
                    <xsd:sequence>
                        <xsd:element name="isbn" type="xsd:string"/>
                    </xsd:sequence>
                </xsd:complexType>
            </xsd:element>
            <xsd:element name="GetBookResponse">
                <xsd:complexType>
                    <xsd:sequence>
                        <xsd:element name="title" type="xsd:string"/>
                        <xsd:element name="price" type="xsd:decimal"/>
                    </xsd:sequence>
                </xsd:complexType>
            </xsd:element>
        </xsd:schema>
    </types>

    <!-- 2. Message：请求/响应消息 -->
    <message name="GetBookInput">
        <part name="parameters" element="tns:GetBookRequest"/>
    </message>
    <message name="GetBookOutput">
        <part name="parameters" element="tns:GetBookResponse"/>
    </message>

    <!-- 3. PortType：操作接口 -->
    <portType name="BookServicePortType">
        <operation name="GetBook">
            <input message="tns:GetBookInput"/>
            <output message="tns:GetBookOutput"/>
        </operation>
    </portType>

    <!-- 4. Binding：协议绑定 -->
    <binding name="BookServiceBinding" type="tns:BookServicePortType">
        <soap:binding style="document"
                      transport="http://schemas.xmlsoap.org/soap/http"/>
        <operation name="GetBook">
            <soap:operation soapAction="http://example.com/GetBook"/>
            <input>
                <soap:body use="literal"/>
            </input>
            <output>
                <soap:body use="literal"/>
            </output>
        </operation>
    </binding>

    <!-- 5. Service：服务端点 -->
    <service name="BookService">
        <port name="BookServicePort" binding="tns:BookServiceBinding">
            <soap:address location="http://example.com/bookservice"/>
        </port>
    </service>
</definitions>
```

### 17.2 WSDL 五大元素

| 元素 | 作用 | 类比 |
|------|------|------|
| `types` | 定义数据类型（通常用 XSD） | Java 类定义 |
| `message` | 定义请求/响应消息 | 方法参数和返回值 |
| `portType` | 定义操作接口 | Java 接口 |
| `binding` | 绑定协议和传输方式 | 实现细节 |
| `service` | 定义服务访问地址 | 部署地址 |

### 17.3 WSDL 1.1 vs WSDL 2.0

| 特性 | WSDL 1.1 | WSDL 2.0 |
|------|----------|----------|
| 核心元素 | 5 个 | 4 个（去掉了 message） |
| 接口定义 | `portType` | `interface` |
| 操作风格 | RPC / Document | 仅 Document |
| HTTP 绑定 | 有限 | 完整支持 REST |
| 命名空间 | `http://schemas.xmlsoap.org/wsdl/` | `http://www.w3.org/ns/wsdl` |

---

## 18. XML 与数据库

### 18.1 XML DB

原生 XML 数据库（Native XML Database）直接存储和查询 XML 文档。

| 类型 | 代表 | 特点 |
|------|------|------|
| 原生 XML DB | eXist-db, BaseX, MarkLogic | 以 XML 为核心，支持 XPath/XQuery |
| 关系型 DB 的 XML 支持 | Oracle, SQL Server, PostgreSQL | XML 列类型，SQL/XML 函数 |

**PostgreSQL XML 支持**：

```sql
-- 创建含 XML 列的表
CREATE TABLE books (
    id SERIAL PRIMARY KEY,
    data XML
);

-- 插入 XML 数据
INSERT INTO books (data) VALUES (
    '<book isbn="978-xxx"><title>Java核心技术</title><price>169.00</price></book>'
);

-- XPath 查询
SELECT xpath('/book/title/text()', data) AS title FROM books;
SELECT * FROM books WHERE xpath_exists('/book[@isbn="978-xxx"]', data);

-- XMLTable：将 XML 转为关系表
SELECT t.title, t.price
FROM books,
     XMLTABLE('/book' PASSING data
         COLUMNS title TEXT PATH 'title',
                 price DECIMAL PATH 'price') AS t;
```

### 18.2 XQuery 简介

XQuery 是 XML 的查询语言，功能远超 XPath。

```xquery
-- FLWOR 表达式（For, Let, Where, Order by, Return）

-- 查询价格大于100的图书，按价格降序排列
for $book in doc("books.xml")//book
where $book/price > 100
order by $book/price descending
return
    <result>
        <title>{data($book/title)}</title>
        <price>{data($book/price)}</price>
    </result>

-- let 绑定变量
let $avg := avg(doc("books.xml")//book/price)
return <average>{$avg}</average>

-- 分组统计
for $cat in distinct-values(doc("books.xml")//book/@category)
let $count := count(doc("books.xml")//book[@category = $cat])
return
    <category name="{$cat}">
        <count>{$count}</count>
    </category>
```

| XQuery 特性 | 说明 |
|-------------|------|
| FLWOR | 核心查询表达式 |
| 函数 | 内置函数 + 自定义函数 |
| 模块 | 可导入外部模块 |
| 类型系统 | 基于XSD类型 |
| 更新 | XQuery Update Facility 扩展 |

---

## 19. XML 性能优化

### 19.1 解析器选择策略

| 场景 | 推荐解析器 | 原因 |
|------|-----------|------|
| 小文件 + 需要修改 | DOM | 整树加载，随机访问，可修改 |
| 小文件 + 只读查询 | DOM + XPath | 快速定位节点 |
| 大文件 + 只读 | StAX ⭐ | 拉模式，内存可控 |
| 大文件 + 只读 + 简单逻辑 | SAX | 推模式，最低内存 |
| 对象映射 | JAXB | 自动转换，开发效率高 |

### 19.2 大文件处理

```java
// 方案1：StAX 分段处理大文件
public class LargeXmlProcessor {
    public void processLargeFile(String filePath) throws Exception {
        XMLStreamReader reader = XMLInputFactory.newInstance()
            .createXMLStreamReader(new FileInputStream(filePath));

        while (reader.hasNext()) {
            int event = reader.next();
            if (event == XMLStreamConstants.START_ELEMENT
                    && "book".equals(reader.getLocalName())) {
                // 逐条处理，不加载整棵树
                processBook(reader);
            }
        }
        reader.close();
    }

    private void processBook(XMLStreamReader reader) throws Exception {
        String isbn = reader.getAttributeValue(null, "isbn");
        while (reader.hasNext()) {
            int event = reader.next();
            if (event == XMLStreamConstants.START_ELEMENT) {
                String name = reader.getLocalName();
                if ("title".equals(name)) {
                    String title = reader.getElementText();
                    // 处理逻辑...
                }
            }
            if (event == XMLStreamConstants.END_ELEMENT
                    && "book".equals(reader.getLocalName())) {
                break;  // 一条记录处理完毕
            }
        }
    }
}

// 方案2：StAX + JAXB 组合（大文件中的每个片段用 JAXB 反序列化）
public class StaxJaxbProcessor {
    public void process(String filePath) throws Exception {
        XMLStreamReader reader = XMLInputFactory.newInstance()
            .createXMLStreamReader(new FileInputStream(filePath));
        JAXBContext context = JAXBContext.newInstance(Book.class);
        Unmarshaller unmarshaller = context.createUnmarshaller();

        while (reader.hasNext()) {
            int event = reader.next();
            if (event == XMLStreamConstants.START_ELEMENT
                    && "book".equals(reader.getLocalName())) {
                // 只对单个 book 元素使用 JAXB
                Book book = unmarshaller.unmarshal(reader, Book.class).getValue();
                processBook(book);
            }
        }
        reader.close();
    }
}
```

### 19.3 内存管理

```java
// 1. 及时关闭资源
try (InputStream is = new FileInputStream("data.xml")) {
    XMLStreamReader reader = XMLInputFactory.newInstance()
        .createXMLStreamReader(is);
    // ... 处理
    reader.close();  // ⚡ 必须关闭
}

// 2. DOM 处理大文件时及时释放
// ❌ 错误：将所有节点存入 List
List<Element> allBooks = new ArrayList<>();
NodeList books = doc.getElementsByTagName("book");
for (int i = 0; i < books.getLength(); i++) {
    allBooks.add((Element) books.item(i));  // 持有引用，GC 无法回收
}

// ⭐ 正确：处理完立即释放
for (int i = 0; i < books.getLength(); i++) {
    Element book = (Element) books.item(i);
    processBook(book);  // 处理
    // 不保留引用
}

// 3. 使用 SAX/StAX 替代 DOM 处理大文件
// SAX 内存占用：O(1)（仅当前事件）
// StAX 内存占用：O(1)（仅当前事件）
// DOM 内存占用：O(n)（整棵树）

// 4. 设置解析器特性减少内存
DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
factory.setFeature("http://apache.org/xml/features/nonvalidating/load-dtd-grammar", false);
factory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
```

---

## 20. XML 常见陷阱

### 20.1 编码问题

```java
// ❌ 错误：未指定编码
InputStream is = new FileInputStream("data.xml");  // 可能用平台默认编码

// ⭐ 正确：显式指定编码
Reader reader = new InputStreamReader(new FileInputStream("data.xml"), StandardCharsets.UTF_8);
// 或让解析器自动检测（推荐）
InputStream is = new FileInputStream("data.xml");  // 解析器读取 XML 声明中的 encoding

// ⚠ BOM 问题：UTF-8 BOM 可能导致解析失败
// 解决：使用 BOMInputStream
import org.apache.commons.io.input.BOMInputStream;
InputStream is = new BOMInputStream(new FileInputStream("data.xml"));
```

| 陷阱 | 原因 | 解决 |
|------|------|------|
| 乱码 | 文件实际编码与声明不一致 | 确保编码一致 |
| BOM 导致解析失败 | UTF-8 BOM 被当作内容 | 使用 BOMInputStream 或编辑器去除 BOM |
| 平台默认编码 | 不同系统默认编码不同 | 始终显式指定 UTF-8 |

### 20.2 命名空间陷阱

```java
// ❌ 错误：未启用命名空间感知
DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
// factory.setNamespaceAware(true);  // 忘记设置！
Document doc = factory.newDocumentBuilder().parse(file);
// getLocalName() 返回空字符串，getNamespaceURI() 返回 null

// ⭐ 正确
factory.setNamespaceAware(true);

// ❌ 错误：用 getElementsByTagName 查找命名空间元素
NodeList nodes = doc.getElementsByTagName("bk:book");  // 不可靠

// ⭐ 正确：使用带命名空间的版本
NodeList nodes = doc.getElementsByTagNameNS("http://example.com", "book");
```

| 陷阱 | 说明 |
|------|------|
| 未启用命名空间 | `setNamespaceAware(true)` 必须手动设置 |
| 混淆 qName 和 localName | `qName` = `prefix:localName`，`localName` 不含前缀 |
| 默认命名空间与属性 | 无前缀属性不属于默认命名空间 |
| XPath 命名空间 | XPath 必须注册命名空间前缀才能查询 |

```java
// XPath 命名空间解析
XPath xpath = XPathFactory.newInstance().newXPath();
xpath.setNamespaceContext(new NamespaceContext() {
    @Override
    public String getNamespaceURI(String prefix) {
        switch (prefix) {
            case "bk": return "http://example.com";
            case "xsi": return "http://www.w3.org/2001/XMLSchema-instance";
            default: return "";
        }
    }
    @Override
    public String getPrefix(String namespaceURI) { return null; }
    @Override
    public Iterator<String> getPrefixes(String namespaceURI) { return null; }
});

NodeList nodes = (NodeList) xpath.evaluate(
    "//bk:book[@bk:category='编程']", doc, XPathConstants.NODESET);
```

### 20.3 空白节点

DOM 解析器会将标签间的换行和缩进当作 Text 节点：

```xml
<bookstore>
    <book>...</book>
</bookstore>
```

上面这段 XML 在 DOM 中，`bookstore` 有 3 个子节点：Text(换行+缩进)、Element(book)、Text(换行)。

```java
// ❌ 错误：直接取第一个子节点
Node firstChild = bookstore.getFirstChild();  // 可能是空白 Text 节点！

// ⭐ 正确方式1：过滤空白节点
Element firstBook = (Element) bookstore.getElementsByTagName("book").item(0);

// ⭐ 正确方式2：遍历时过滤
NodeList children = bookstore.getChildNodes();
for (int i = 0; i < children.getLength(); i++) {
    Node child = children.item(i);
    if (child.getNodeType() == Node.ELEMENT_NODE) {
        // 只处理元素节点
    }
}

// ⭐ 正确方式3：StAX 中过滤
if (event == XMLStreamConstants.CHARACTERS) {
    if (!reader.isWhiteSpace()) {
        // 只处理非空白文本
    }
}
```

### 20.4 实体扩展攻击（Billion Laughs）

```xml
<!-- ❌ 经典的 Billion Laughs 攻击 -->
<?xml version="1.0"?>
<!DOCTYPE lolz [
    <!ENTITY lol "lol">
    <!ENTITY lol2 "&lol;&lol;&lol;&lol;&lol;&lol;&lol;&lol;&lol;&lol;">
    <!ENTITY lol3 "&lol2;&lol2;&lol2;&lol2;&lol2;&lol2;&lol2;&lol2;&lol2;&lol2;">
    <!ENTITY lol4 "&lol3;&lol3;&lol3;&lol3;&lol3;&lol3;&lol3;&lol3;&lol3;&lol3;">
    <!ENTITY lol5 "&lol4;&lol4;&lol4;&lol4;&lol4;&lol4;&lol4;&lol4;&lol4;&lol4;">
    <!ENTITY lol6 "&lol5;&lol5;&lol5;&lol5;&lol5;&lol5;&lol5;&lol5;&lol5;&lol5;">
    <!ENTITY lol7 "&lol6;&lol6;&lol6;&lol6;&lol6;&lol6;&lol6;&lol6;&lol6;&lol6;">
    <!ENTITY lol8 "&lol7;&lol7;&lol7;&lol7;&lol7;&lol7;&lol7;&lol7;&lol7;&lol7;">
    <!ENTITY lol9 "&lol8;&lol8;&lol8;&lol8;&lol8;&lol8;&lol8;&lol8;&lol8;&lol8;">
]>
<lolz>&lol9;</lolz>
<!-- lol9 展开后约 10 亿个 "lol"，消耗数 GB 内存 -->
```

**防护措施**：

```java
// 1. 禁用 DTD（最严格）
factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);

// 2. 禁用外部实体
factory.setFeature("http://xml.org/sax/features/external-general-entities", false);
factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);

// 3. 限制实体扩展数量
factory.setFeature("http://apache.org/xml/features/limit-general-entities", 100);

// 4. StAX 防护
inputFactory.setProperty(XMLInputFactory.IS_SUPPORTING_EXTERNAL_ENTITIES, false);
inputFactory.setProperty(XMLInputFactory.SUPPORT_DTD, false);

// 5. 限制 XML 文件大小
// 在应用层检查文件大小，拒绝过大的文件
```

---

## 21. 更多实战示例

### 21.1 Spring XML 配置解析

```java
import org.w3c.dom.*;
import javax.xml.parsers.*;
import javax.xml.xpath.*;

public class SpringConfigParser {
    public static void main(String[] args) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(true);
        // XXE 防护
        factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);

        Document doc = factory.newDocumentBuilder()
            .parse(new File("applicationContext.xml"));

        XPath xpath = XPathFactory.newInstance().newXPath();

        // 设置命名空间
        xpath.setNamespaceContext(new NamespaceContext() {
            @Override
            public String getNamespaceURI(String prefix) {
                switch (prefix) {
                    case "beans": return "http://www.springframework.org/schema/beans";
                    case "context": return "http://www.springframework.org/schema/context";
                    default: return "";
                }
            }
            @Override
            public String getPrefix(String ns) { return null; }
            @Override
            public Iterator<String> getPrefixes(String ns) { return null; }
        });

        // 查询所有 bean 的 id 和 class
        NodeList beans = (NodeList) xpath.evaluate(
            "//beans:bean", doc, XPathConstants.NODESET);
        for (int i = 0; i < beans.getLength(); i++) {
            Element bean = (Element) beans.item(i);
            String id = bean.getAttribute("id");
            String className = bean.getAttribute("class");
            System.out.printf("Bean: id=%s, class=%s%n", id, className);

            // 查询 bean 的 property
            NodeList props = bean.getElementsByTagNameNS(
                "http://www.springframework.org/schema/beans", "property");
            for (int j = 0; j < props.getLength(); j++) {
                Element prop = (Element) props.item(j);
                System.out.printf("  Property: name=%s, value=%s%n",
                    prop.getAttribute("name"), prop.getAttribute("value"));
            }
        }

        // 查询 component-scan
        NodeList scans = (NodeList) xpath.evaluate(
            "//context:component-scan", doc, XPathConstants.NODESET);
        for (int i = 0; i < scans.getLength(); i++) {
            Element scan = (Element) scans.item(i);
            System.out.println("Component Scan: " + scan.getAttribute("base-package"));
        }
    }
}
```

### 21.2 Maven POM 解析

```java
import org.w3c.dom.*;
import javax.xml.parsers.*;
import javax.xml.xpath.*;

public class PomParser {
    public static void main(String[] args) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);

        Document doc = factory.newDocumentBuilder().parse(new File("pom.xml"));
        XPath xpath = XPathFactory.newInstance().newXPath();

        // 基本信息
        String groupId = xpath.evaluate("/project/groupId", doc);
        String artifactId = xpath.evaluate("/project/artifactId", doc);
        String version = xpath.evaluate("/project/version", doc);
        System.out.printf("Project: %s:%s:%s%n", groupId, artifactId, version);

        // 依赖列表
        NodeList deps = (NodeList) xpath.evaluate(
            "/project/dependencies/dependency", doc, XPathConstants.NODESET);
        for (int i = 0; i < deps.getLength(); i++) {
            Element dep = (Element) deps.item(i);
            String dGroupId = getText(dep, "groupId");
            String dArtifactId = getText(dep, "artifactId");
            String dVersion = getText(dep, "version");
            String scope = getText(dep, "scope");
            System.out.printf("  Dependency: %s:%s:%s (scope=%s)%n",
                dGroupId, dArtifactId, dVersion, scope != null ? scope : "compile");
        }

        // 属性
        NodeList props = (NodeList) xpath.evaluate(
            "/project/properties/*", doc, XPathConstants.NODESET);
        for (int i = 0; i < props.getLength(); i++) {
            Element prop = (Element) props.item(i);
            System.out.printf("  Property: %s=%s%n", prop.getTagName(), prop.getTextContent());
        }
    }

    private static String getText(Element parent, String tagName) {
        NodeList nodes = parent.getElementsByTagName(tagName);
        return nodes.getLength() > 0 ? nodes.item(0).getTextContent() : null;
    }
}
```

### 21.3 SVG 生成

```java
import java.io.*;
import java.util.*;

public class SvgChartGenerator {
    public static void main(String[] args) throws Exception {
        Map<String, Double> data = new LinkedHashMap<>();
        data.put("Java", 35.0);
        data.put("Python", 28.0);
        data.put("Go", 15.0);
        data.put("Rust", 12.0);
        data.put("Other", 10.0);

        generatePieChart(data, "pie.svg");
        generateBarChart(data, "bar.svg");
    }

    static void generatePieChart(Map<String, Double> data, String filename) throws Exception {
        try (PrintWriter w = new PrintWriter(new FileWriter(filename))) {
            w.println("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
            w.println("<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"400\" height=\"400\" viewBox=\"0 0 400 400\">");

            double cx = 200, cy = 200, r = 150;
            double startAngle = 0;
            String[] colors = {"#4A90D9", "#E74C3C", "#2ECC71", "#F39C12", "#9B59B6"};

            int i = 0;
            for (Map.Entry<String, Double> entry : data.entrySet()) {
                double angle = entry.getValue() / 100.0 * 360;
                double endAngle = startAngle + angle;

                double x1 = cx + r * Math.cos(Math.toRadians(startAngle - 90));
                double y1 = cy + r * Math.sin(Math.toRadians(startAngle - 90));
                double x2 = cx + r * Math.cos(Math.toRadians(endAngle - 90));
                double y2 = cy + r * Math.sin(Math.toRadians(endAngle - 90));
                int largeArc = angle > 180 ? 1 : 0;

                w.printf("<path d=\"M %f %f A %f %f 0 %d 1 %f %f L %f %f Z\" fill=\"%s\"/>%n",
                    cx, cy, r, r, largeArc, x2, y2, cx, cy, colors[i % colors.length]);

                // 标签
                double midAngle = Math.toRadians((startAngle + endAngle) / 2 - 90);
                double lx = cx + (r * 0.6) * Math.cos(midAngle);
                double ly = cy + (r * 0.6) * Math.sin(midAngle);
                w.printf("<text x=\"%f\" y=\"%f\" text-anchor=\"middle\" font-size=\"12\" fill=\"white\">%s</text>%n",
                    lx, ly, entry.getKey());

                startAngle = endAngle;
                i++;
            }

            w.println("</svg>");
        }
    }

    static void generateBarChart(Map<String, Double> data, String filename) throws Exception {
        try (PrintWriter w = new PrintWriter(new FileWriter(filename))) {
            w.println("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
            w.println("<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"500\" height=\"300\">");

            String[] colors = {"#4A90D9", "#E74C3C", "#2ECC71", "#F39C12", "#9B59B6"};
            int barWidth = 60, gap = 20, startX = 50, baseY = 250;
            int i = 0;

            // Y 轴
            w.println("<line x1=\"40\" y1=\"50\" x2=\"40\" y2=\"250\" stroke=\"#333\" stroke-width=\"1\"/>");
            w.println("<line x1=\"40\" y1=\"250\" x2=\"450\" y2=\"250\" stroke=\"#333\" stroke-width=\"1\"/>");

            for (Map.Entry<String, Double> entry : data.entrySet()) {
                int x = startX + i * (barWidth + gap);
                int barHeight = (int) (entry.getValue() * 5);
                int y = baseY - barHeight;

                w.printf("<rect x=\"%d\" y=\"%d\" width=\"%d\" height=\"%d\" fill=\"%s\" rx=\"3\"/>%n",
                    x, y, barWidth, barHeight, colors[i % colors.length]);
                w.printf("<text x=\"%d\" y=\"%d\" font-size=\"11\" text-anchor=\"middle\">%s</text>%n",
                    x + barWidth / 2, baseY + 15, entry.getKey());
                w.printf("<text x=\"%d\" y=\"%d\" font-size=\"10\" text-anchor=\"middle\">%.0f%%</text>%n",
                    x + barWidth / 2, y - 5, entry.getValue());

                i++;
            }

            w.println("</svg>");
        }
    }
}
```

### 21.4 SOAP 客户端

```java
import javax.xml.namespace.QName;
import jakarta.xml.ws.Service;
import java.net.URL;

// JAX-WS SOAP 客户端（推荐方式）
public class BookServiceClient {
    public static void main(String[] args) throws Exception {
        // 1. 从 WSDL 创建 Service
        URL wsdlUrl = new URL("http://example.com/bookservice?wsdl");
        QName serviceName = new QName("http://example.com/", "BookService");
        Service service = Service.create(wsdlUrl, serviceName);

        // 2. 获取 Port（接口代理）
        QName portName = new QName("http://example.com/", "BookServicePort");
        BookServicePortType port = service.getPort(portName, BookServicePortType.class);

        // 3. 调用操作
        GetBookRequest request = new GetBookRequest();
        request.setIsbn("978-xxx");
        GetBookResponse response = port.getBook(request);

        System.out.println("书名: " + response.getTitle());
        System.out.println("价格: " + response.getPrice());
    }
}

// 如果没有生成客户端代码，可以使用 Dispatch API
public class DispatchClient {
    public static void main(String[] args) throws Exception {
        URL wsdlUrl = new URL("http://example.com/bookservice?wsdl");
        QName serviceName = new QName("http://example.com/", "BookService");
        Service service = Service.create(wsdlUrl, serviceName);

        QName portName = new QName("http://example.com/", "BookServicePort");
        Dispatch<Source> dispatch = service.createDispatch(
            portName, Source.class, Service.Mode.PAYLOAD);

        // 构建请求 XML
        String requestXml =
            "<ns2:GetBookRequest xmlns:ns2=\"http://example.com/\">" +
            "  <ns2:isbn>978-xxx</ns2:isbn>" +
            "</ns2:GetBookRequest>";

        Source response = dispatch.invoke(
            new StreamSource(new StringReader(requestXml)));

        // 解析响应
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(true);
        Document doc = factory.newDocumentBuilder().parse(
            new InputSource(new StringReader(sourceToString(response))));
        String title = doc.getElementsByTagNameNS("http://example.com/", "title")
            .item(0).getTextContent();
        System.out.println("书名: " + title);
    }

    private static String sourceToString(Source source) throws Exception {
        Transformer transformer = TransformerFactory.newInstance().newTransformer();
        StringWriter writer = new StringWriter();
        transformer.transform(source, new StreamResult(writer));
        return writer.toString();
    }
}
```

---

## 22. XXE 安全 —— 必须配置

**所有 XML 解析器初始化时都应加防护**：

```java
// 策略1: 最严格（不需要 DTD 时）⭐
factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);

// 策略2: 允许 DTD 但禁用外部实体（有 DTD 验证需求时）
factory.setFeature("http://xml.org/sax/features/external-general-entities", false);
factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);

// StAX
inputFactory.setProperty(XMLInputFactory.IS_SUPPORTING_EXTERNAL_ENTITIES, false);
inputFactory.setProperty(XMLInputFactory.SUPPORT_DTD, false);
```

> OWASP Top 10 安全风险。攻击者可通过 `<!ENTITY xxe SYSTEM "file:///etc/passwd">` 读取服务器文件。

### 完整的 XXE 防护工具方法

```java
public class XmlSecurity {
    /**
     * 为 DocumentBuilderFactory 配置 XXE 防护
     */
    public static DocumentBuilderFactory secureDocumentBuilderFactory() throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        // 如果需要 DTD，改用以下配置：
        // factory.setFeature("http://xml.org/sax/features/external-general-entities", false);
        // factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
        // factory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
        // factory.setFeature("http://apache.org/xml/features/validation/schema", false);
        factory.setXIncludeAware(false);
        factory.setExpandEntityReferences(false);
        return factory;
    }

    /**
     * 为 XMLInputFactory 配置 XXE 防护
     */
    public static XMLInputFactory secureXMLInputFactory() {
        XMLInputFactory factory = XMLInputFactory.newInstance();
        factory.setProperty(XMLInputFactory.IS_SUPPORTING_EXTERNAL_ENTITIES, false);
        factory.setProperty(XMLInputFactory.SUPPORT_DTD, false);
        factory.setProperty(XMLInputFactory.IS_REPLACING_ENTITY_REFERENCES, false);
        return factory;
    }

    /**
     * 为 SAXParserFactory 配置 XXE 防护
     */
    public static SAXParserFactory secureSAXParserFactory() throws Exception {
        SAXParserFactory factory = SAXParserFactory.newInstance();
        factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        factory.setFeature("http://xml.org/sax/features/external-general-entities", false);
        factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
        factory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
        factory.setXIncludeAware(false);
        return factory;
    }
}
```

---

## 附：常见 XML 文件

| 文件 | 场景 |
|------|------|
| `pom.xml` | Maven 构建配置 |
| `build.gradle` | Gradle（非 XML，但类似定位） |
| `web.xml` | Servlet 配置（Java EE） |
| `applicationContext.xml` | 早期 Spring Bean 配置 |
| `mybatis-config.xml` | MyBatis 框架配置 |
| `*.xsd` / `*.wsdl` | Web Service 描述 |
| `logback.xml` | 日志配置 |
| `*.xhtml` / `*.svg` | 文档 / 矢量图 |
| `*.xsl` / `*.xslt` | XSLT 样式表 |
| `*.fo` | XSL-FO 格式化对象 |
| `*.wsdl` | SOAP Web Service 描述 |
| `*.rng` | RELAX NG 模式（XSD 替代方案） |

---

## 附：解析方式总览

| 解析方式 | 模型 | 内存 | 修改 | 适合 | Java API |
|---------|------|------|------|------|----------|
| DOM | 树 | O(n) | ✅ | 小文件、需修改 | `javax.xml.parsers` |
| SAX | 事件推 | O(1) | ❌ | 大文件只读 | `org.xml.sax` |
| StAX | 拉迭代 | O(1) | ❌ | 大文件只读 ⭐ | `javax.xml.stream` |
| JAXB | 对象映射 | O(n) | ✅ | 对象序列化 | `jakarta.xml.bind` |
| XPath | 查询 | O(n) | ❌ | 快速定位 | `javax.xml.xpath` |
| XSLT | 转换 | O(n) | ❌ | 格式转换 | `javax.xml.transform` |
