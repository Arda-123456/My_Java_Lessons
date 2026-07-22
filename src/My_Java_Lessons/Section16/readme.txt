第十六章 XML
16.1XML概述
16.2XML文档的结构
16.3解析XML文档
16.4验证XML文档
16.4.1文档类型定义
16.4.2XML Schema
16.4.3一个实践示例
16.5使用XPath来定位信息
16.6使用命名空间
16.7流机制解析器
16.7.1使用SAX解析器
16.7.2使用StAX解析器
16.8生成XML文档
16.8.1不带命名空间的文档
16.8.2带命名空间的文档
16.8.3写出文档
16.8.4使用StAX写出XML文档
16.8.5示例：生成SVG文件
16.9XSL转换
16.10难点解答
16.10.1DOM、SAX、StAX三种解析方式如何选择？
DOM将整个XML文档加载到内存中构建为树结构，适合小型XML文档的随机访问和修改，但对大文件内存消耗大。SAX是事件驱动的推模式解析，逐行读取不占内存，
适合大文件的只读解析，但不支持随机访问和修改。StAX是拉模式解析，结合了DOM和SAX的优点，由程序控制解析节奏，既可节省内存又支持按需读取，是实际
开发中最推荐的解析方式。
16.10.2XPath的作用是什么？
XPath是一种在XML文档中定位节点的查询语言，类似于SQL之于数据库。通过XPath表达式可以快速定位到指定的元素、属性或文本节点，避免手动遍历DOM树。
在Java中使用XPathFactory创建XPath对象，调用evaluate()方法执行查询。
16.10.3什么是XXE攻击？如何防护？
XXE（XML External Entity）是OWASP Top 10安全风险。攻击者在XML中嵌入<!ENTITY xxe SYSTEM "file:///etc/passwd">等声明，解析器默认会加载外部实体，导致服务器
文件被读取或发起内网请求。防护方法：不需要DTD时用disallow-doctype-decl完全禁止DOCTYPE；需要DTD时禁用external-general-entities和external-parameter-
entities，允许DTD验证但阻止外部实体加载。
16.10.4JSON与XML如何选择？
REST API和前后端数据交换优先选JSON：体积更小（无标签冗余）、原生支持number/boolean/null数据类型、JavaScript原生支持。XML适合配置文件（Maven pom.xml、
logback.xml）、企业集成（SOAP/WSDL）和需要DTD/XSD强验证的场景。现代Web开发中JSON是数据交换的事实标准，XML更多用于遗留系统和企业级集成。
16.11小结及补充
本章涵盖XML的完整处理流程：DOM树解析、XPath查询、DTD/XSD验证、StAX/SAX流式解析、DOM/StAX生成文档。同时补充了JSON格式，作为现代API数据交换
的标准。详细知识见Section16_summary.md，XML和JSON的语法速查分别见XML_QuickReference.md和JSON_QuickReference.md。
