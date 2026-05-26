# JDK 25 标准库使用指南

## 1. 核心模块

### java.base
**主要功能**：Java 平台的核心模块，包含所有其他模块依赖的基础类和接口。
**包含的主要包**：
- `java.lang`：包含基本语言类，如 `Object`、`String`、`Integer` 等
- `java.util`：包含工具类，如集合、日期时间、随机数等
- `java.io`：包含输入输出相关类
- `java.net`：包含网络相关类
- `java.nio`：包含新的输入输出 API
- `java.math`：包含数学运算相关类
- `java.security`：包含安全相关类
- `java.text`：包含文本处理相关类
- `java.time`：包含日期时间处理相关类

**使用示例**：
```java
// 使用 java.lang 包
String str = "Hello JDK 25";
int length = str.length();

// 使用 java.util 包
List<String> list = new ArrayList<>();
list.add("Java");

// 使用 java.time 包
LocalDate today = LocalDate.now();
```

### java.compiler
**主要功能**：提供 Java 编译器相关的 API。
**包含的主要包**：
- `javax.tools`：包含工具接口，如 `JavaCompiler` 等

**使用示例**：
```java
// 获取 Java 编译器
JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();

// 编译 Java 源文件
int result = compiler.run(null, null, null, "Test.java");
```

### java.datatransfer
**主要功能**：提供数据传输相关的 API，如剪贴板操作等。
**包含的主要包**：
- `java.awt.datatransfer`：包含数据传输相关类

**使用示例**：
```java
// 获取系统剪贴板
Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();

// 设置剪贴板内容
StringSelection selection = new StringSelection("Hello Clipboard");
clipboard.setContents(selection, null);
```

### java.desktop
**主要功能**：提供桌面应用程序相关的 API，如 AWT、Swing 等。
**包含的主要包**：
- `java.awt`：包含 AWT 相关类
- `javax.swing`：包含 Swing 相关类
- `java.awt.event`：包含 AWT 事件相关类
- `javax.swing.event`：包含 Swing 事件相关类

**使用示例**：
```java
// 创建一个简单的 Swing 窗口
JFrame frame = new JFrame("Hello JDK 25");
frame.setSize(400, 300);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

JLabel label = new JLabel("Hello, World!");
frame.add(label);

frame.setVisible(true);
```

### java.instrument
**主要功能**：提供 Java 虚拟机仪表化相关的 API，用于监控和修改 Java 应用程序。
**包含的主要包**：
- `java.lang.instrument`：包含仪表化相关类

**使用示例**：
```java
// 实现 ClassFileTransformer 接口
public class MyTransformer implements ClassFileTransformer {
    @Override
    public byte[] transform(ClassLoader loader, String className, Class<?> classBeingRedefined, ProtectionDomain protectionDomain, byte[] classfileBuffer) {
        // 实现类转换逻辑
        return classfileBuffer;
    }
}

// 在 premain 方法中注册转换器
public static void premain(String agentArgs, Instrumentation inst) {
    inst.addTransformer(new MyTransformer());
}
```

### java.logging
**主要功能**：提供 Java 日志相关的 API。
**包含的主要包**：
- `java.util.logging`：包含日志相关类

**使用示例**：
```java
// 获取日志记录器
Logger logger = Logger.getLogger(MyClass.class.getName());

// 记录不同级别的日志
logger.info("Info message");
logger.warning("Warning message");
logger.severe("Severe message");
```

### java.management
**主要功能**：提供 Java 管理相关的 API，如 JMX（Java Management Extensions）。
**包含的主要包**：
- `javax.management`：包含 JMX 相关类

**使用示例**：
```java
// 创建 MBean 服务器
MBeanServer mbs = ManagementFactory.getPlatformMBeanServer();

// 注册 MBean
ObjectName name = new ObjectName("com.example:type=Hello");
HelloMBean mbean = new Hello();
mbs.registerMBean(mbean, name);
```

### java.management.rmi
**主要功能**：提供通过 RMI 访问 Java 管理对象的 API。
**包含的主要包**：
- `javax.management.remote.rmi`：包含 RMI 相关的 JMX 类

**使用示例**：
```java
// 创建 RMI 连接器服务器
JMXServiceURL url = new JMXServiceURL("service:jmx:rmi:///jndi/rmi://localhost:9999/jmxrmi");
JMXConnectorServer cs = JMXConnectorServerFactory.newJMXConnectorServer(url, null, mbs);
cs.start();
```

### java.naming
**主要功能**：提供命名和目录服务相关的 API，如 JNDI（Java Naming and Directory Interface）。
**包含的主要包**：
- `javax.naming`：包含 JNDI 相关类
- `javax.naming.directory`：包含目录服务相关类
- `javax.naming.ldap`：包含 LDAP 相关类

**使用示例**：
```java
// 创建初始上下文
Hashtable<String, String> env = new Hashtable<>();
env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.ldap.LdapCtxFactory");
env.put(Context.PROVIDER_URL, "ldap://localhost:389");
Context ctx = new InitialDirContext(env);

// 查找对象
Object obj = ctx.lookup("cn=users,dc=example,dc=com");
```

### java.net.http
**主要功能**：提供 HTTP 客户端和服务器相关的 API，支持 HTTP/1.1、HTTP/2 和 HTTP/3 协议。
**包含的主要包**：
- `java.net.http`：包含 HTTP 相关类

**使用示例**：
```java
// 创建 HTTP 客户端
HttpClient client = HttpClient.newHttpClient();

// 创建 HTTP 请求
HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create("https://example.com"))
        .build();

// 发送请求并获取响应
HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
System.out.println(response.body());
```

### java.prefs
**主要功能**：提供首选项管理相关的 API，用于存储和检索应用程序的首选项。
**包含的主要包**：
- `java.util.prefs`：包含首选项相关类

**使用示例**：
```java
// 获取用户首选项根节点
Preferences prefs = Preferences.userRoot();

// 存储首选项
prefs.put("username", "admin");
prefs.putInt("timeout", 30);

// 检索首选项
String username = prefs.get("username", "default");
int timeout = prefs.getInt("timeout", 60);
```

### java.rmi
**主要功能**：提供 RMI（Remote Method Invocation）相关的 API，用于远程方法调用。
**包含的主要包**：
- `java.rmi`：包含 RMI 相关类
- `java.rmi.registry`：包含 RMI 注册表相关类
- `java.rmi.server`：包含 RMI 服务器相关类

**使用示例**：
```java
// 定义远程接口
public interface Hello extends Remote {
    String sayHello() throws RemoteException;
}

// 实现远程接口
public class HelloImpl extends UnicastRemoteObject implements Hello {
    public HelloImpl() throws RemoteException {}
    
    @Override
    public String sayHello() throws RemoteException {
        return "Hello, RMI!";
    }
}

// 启动 RMI 注册表并绑定远程对象
Registry registry = LocateRegistry.createRegistry(1099);
HelloImpl hello = new HelloImpl();
registry.bind("Hello", hello);
```

### java.scripting
**主要功能**：提供脚本执行相关的 API，如执行 JavaScript 等脚本语言。
**包含的主要包**：
- `javax.script`：包含脚本相关类

**使用示例**：
```java
// 获取脚本引擎管理器
ScriptEngineManager manager = new ScriptEngineManager();

// 获取 JavaScript 脚本引擎
ScriptEngine engine = manager.getEngineByName("JavaScript");

// 执行脚本
engine.eval("print('Hello, Scripting!')");
```

### java.security.jgss
**主要功能**：提供 GSS-API（Generic Security Services API）相关的 API，用于安全认证和加密。
**包含的主要包**：
- `javax.security.auth.kerberos`：包含 Kerberos 相关类
- `org.ietf.jgss`：包含 GSS-API 相关类

**使用示例**：
```java
// 创建 GSS 管理器
GSSManager manager = GSSManager.getInstance();

// 创建 GSS 名称
GSSName name = manager.createName("user@EXAMPLE.COM", GSSName.NT_USER_NAME);

// 创建 GSS 上下文
GSSContext context = manager.createContext(name, null, null, GSSContext.DEFAULT_LIFETIME);
```

### java.security.sasl
**主要功能**：提供 SASL（Simple Authentication and Security Layer）相关的 API，用于安全认证。
**包含的主要包**：
- `javax.security.sasl`：包含 SASL 相关类

**使用示例**：
```java
// 创建 SASL 客户端工厂
SaslClientFactory factory = Sasl.createSaslClient(
        new String[] {"PLAIN"},
        null,
        "smtp",
        "example.com",
        null,
        null);

// 创建 SASL 客户端
SaslClient client = factory.createSaslClient(
        new String[] {"PLAIN"},
        null,
        "smtp",
        "example.com",
        null,
        null);
```

### java.smartcardio
**主要功能**：提供智能卡相关的 API，用于与智能卡进行交互。
**包含的主要包**：
- `javax.smartcardio`：包含智能卡相关类

**使用示例**：
```java
// 获取终端工厂
TerminalFactory factory = TerminalFactory.getDefault();

// 获取所有终端
List<CardTerminal> terminals = factory.terminals().list();

// 连接到智能卡
CardTerminal terminal = terminals.get(0);
Card card = terminal.connect("*");

// 获取卡通道
CardChannel channel = card.getBasicChannel();
```

### java.sql
**主要功能**：提供 JDBC（Java Database Connectivity）相关的 API，用于与数据库进行交互。
**包含的主要包**：
- `java.sql`：包含 JDBC 相关类
- `javax.sql`：包含扩展 JDBC 相关类

**使用示例**：
```java
// 加载数据库驱动
Class.forName("com.mysql.cj.jdbc.Driver");

// 建立数据库连接
Connection conn = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/test",
        "username",
        "password");

// 创建 Statement 对象
Statement stmt = conn.createStatement();

// 执行 SQL 查询
ResultSet rs = stmt.executeQuery("SELECT * FROM users");

// 处理查询结果
while (rs.next()) {
    System.out.println(rs.getString("name"));
}
```

### java.sql.rowset
**主要功能**：提供 RowSet 相关的 API，用于处理数据库结果集。
**包含的主要包**：
- `javax.sql.rowset`：包含 RowSet 相关类

**使用示例**：
```java
// 创建 CachedRowSet
CachedRowSet crs = RowSetProvider.newFactory().createCachedRowSet();

// 设置数据源
crs.setUrl("jdbc:mysql://localhost:3306/test");
crs.setUsername("username");
crs.setPassword("password");

// 执行查询
crs.setCommand("SELECT * FROM users");
crs.execute();

// 处理结果集
while (crs.next()) {
    System.out.println(crs.getString("name"));
}
```

### java.transaction.xa
**主要功能**：提供 XA 事务相关的 API，用于分布式事务管理。
**包含的主要包**：
- `javax.transaction.xa`：包含 XA 事务相关类

**使用示例**：
```java
// 获取 XA 数据源
XADataSource ds = new com.mysql.cj.jdbc.MysqlXADataSource();
((com.mysql.cj.jdbc.MysqlXADataSource) ds).setUrl("jdbc:mysql://localhost:3306/test");
((com.mysql.cj.jdbc.MysqlXADataSource) ds).setUser("username");
((com.mysql.cj.jdbc.MysqlXADataSource) ds).setPassword("password");

// 获取 XA 连接
XAConnection xaConn = ds.getXAConnection();
Connection conn = xaConn.getConnection();
XAResource xar = xaConn.getXAResource();

// 开始事务
Xid xid = new MyXid(1, new byte[] {1}, new byte[] {1});
xar.start(xid, XAResource.TMNOFLAGS);
```

### java.xml
**主要功能**：提供 XML 处理相关的 API，如 DOM、SAX、StAX 等。
**包含的主要包**：
- `javax.xml`：包含 XML 相关类
- `org.w3c.dom`：包含 DOM 相关类
- `org.xml.sax`：包含 SAX 相关类
- `javax.xml.parsers`：包含 XML 解析器相关类
- `javax.xml.transform`：包含 XML 转换相关类
- `javax.xml.validation`：包含 XML 验证相关类
- `javax.xml.xpath`：包含 XPath 相关类

**使用示例**：
```java
// 创建 DOM 解析器
DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
DocumentBuilder builder = factory.newDocumentBuilder();

// 解析 XML 文件
Document doc = builder.parse(new File("example.xml"));

// 获取根元素
Element root = doc.getDocumentElement();

// 遍历子元素
NodeList nodes = root.getChildNodes();
for (int i = 0; i < nodes.getLength(); i++) {
    Node node = nodes.item(i);
    if (node.getNodeType() == Node.ELEMENT_NODE) {
        System.out.println(node.getNodeName() + ": " + node.getTextContent());
    }
}
```

### java.xml.crypto
**主要功能**：提供 XML 加密相关的 API，用于 XML 数字签名和加密。
**包含的主要包**：
- `javax.xml.crypto`：包含 XML 加密相关类
- `javax.xml.crypto.dsig`：包含 XML 数字签名相关类

**使用示例**：
```java
// 创建 XML 数字签名工厂
XMLSignatureFactory factory = XMLSignatureFactory.getInstance("DOM");

// 创建参考
Reference ref = factory.newReference(
        "#object",
        factory.newDigestMethod(DigestMethod.SHA1, null));

// 创建签名方法
SignatureMethod sm = factory.newSignatureMethod(SignatureMethod.RSA_SHA1, null);

// 创建签名信息
SignedInfo si = factory.newSignedInfo(sm, ref);

// 创建密钥对
KeyPairGenerator kpg = KeyPairGenerator.getInstance("RSA");
kpg.initialize(1024);
KeyPair kp = kpg.generateKeyPair();

// 创建 XML 签名
XMLSignature signature = factory.newXMLSignature(si, null);
```

## 2. JDK 特定模块

### jdk.accessibility
**主要功能**：提供辅助功能相关的 API，用于支持残障人士使用 Java 应用程序。
**包含的主要包**：
- `com.sun.java.accessibility.util`：包含辅助功能工具类

**使用示例**：
```java
// 启用辅助功能
Accessibility.addPropertyChangeListener(new PropertyChangeListener() {
    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        System.out.println("Accessibility property changed: " + evt.getPropertyName());
    }
});
```

### jdk.attach
**主要功能**：提供 JVM 附加相关的 API，用于将工具附加到运行中的 JVM。
**包含的主要包**：
- `com.sun.tools.attach`：包含 JVM 附加相关类

**使用示例**：
```java
// 列出所有运行中的 JVM
List<VirtualMachineDescriptor> vms = VirtualMachine.list();

// 附加到指定 JVM
VirtualMachine vm = VirtualMachine.attach(vms.get(0).id());

// 加载代理
vm.loadAgent("agent.jar");

// 分离
vm.detach();
```

### jdk.charsets
**主要功能**：提供额外的字符集支持。
**包含的主要包**：
- 各种字符集实现类

**使用示例**：
```java
// 使用额外的字符集
Charset charset = Charset.forName("GB18030");
byte[] bytes = "你好".getBytes(charset);
String str = new String(bytes, charset);
System.out.println(str);
```

### jdk.compiler
**主要功能**：提供 Java 编译器的实现，如 javac。
**包含的主要包**：
- `com.sun.tools.javac`：包含 javac 相关类

**使用示例**：
```java
// 使用 javac API 编译 Java 源文件
JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
int result = compiler.run(null, null, null, "Test.java");
System.out.println("Compilation result: " + result);
```

### jdk.crypto.cryptoki
**主要功能**：提供 PKCS#11 加密相关的 API，用于与硬件安全模块（HSM）交互。
**包含的主要包**：
- `sun.security.pkcs11`：包含 PKCS#11 相关类

**使用示例**：
```java
// 配置 PKCS#11 提供商
Provider provider = new sun.security.pkcs11.SunPKCS11("pkcs11.cfg");
Security.addProvider(provider);

// 使用 PKCS#11 提供商进行加密
Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding", provider);
```

### jdk.crypto.ec
**主要功能**：提供椭圆曲线加密相关的 API。
**包含的主要包**：
- `sun.security.ec`：包含椭圆曲线加密相关类

**使用示例**：
```java
// 使用椭圆曲线密钥对
KeyPairGenerator kpg = KeyPairGenerator.getInstance("EC");
kpg.initialize(new ECGenParameterSpec("secp256r1"));
KeyPair kp = kpg.generateKeyPair();

// 使用椭圆曲线进行签名
Signature signature = Signature.getInstance("SHA256withECDSA");
signature.initSign(kp.getPrivate());
signature.update("Hello".getBytes());
byte[] sig = signature.sign();
```

### jdk.crypto.mscapi
**主要功能**：提供 Microsoft Crypto API 相关的 API，用于与 Windows 加密服务交互。
**包含的主要包**：
- `sun.security.mscapi`：包含 MSCAPI 相关类

**使用示例**：
```java
// 使用 MSCAPI 提供商
Provider provider = Security.getProvider("SunMSCAPI");

// 使用 MSCAPI 进行加密
Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding", provider);
```

### jdk.dynalink
**主要功能**：提供动态链接相关的 API，用于动态语言支持。
**包含的主要包**：
- `jdk.dynalink`：包含动态链接相关类

**使用示例**：
```java
// 创建动态链接器
DynamicLinkerFactory factory = new DynamicLinkerFactory();
DynamicLinker linker = factory.createLinker();

// 创建可调用对象
Callable<Object> callable = linker.link("function() { return 'Hello, Dynalink!'; }");

// 调用函数
Object result = callable.call();
System.out.println(result);
```

### jdk.editpad
**主要功能**：提供编辑 pad 相关的 API，用于文本编辑。
**包含的主要包**：
- `com.sun.tools.editpad`：包含编辑 pad 相关类

**使用示例**：
```java
// 创建编辑 pad
EditPad pad = new EditPad();
pad.setText("Hello, EditPad!");
pad.setVisible(true);
```

### jdk.graal.compiler
**主要功能**：提供 Graal 编译器相关的 API，用于 Just-In-Time（JIT）编译。
**包含的主要包**：
- `org.graalvm.compiler`：包含 Graal 编译器相关类

**使用示例**：
```java
// 使用 Graal 编译器
GraalCompiler compiler = GraalCompiler.getInstance();
compiler.compile(method, options);
```

### jdk.hotspot.agent
**主要功能**：提供 HotSpot 虚拟机代理相关的 API，用于监控和调试 HotSpot 虚拟机。
**包含的主要包**：
- `sun.jvm.hotspot`：包含 HotSpot 虚拟机相关类

**使用示例**：
```java
// 附加到 HotSpot 虚拟机
VirtualMachine vm = VirtualMachine.attach("12345");

// 加载 HotSpot 代理
vm.loadAgentLibrary("sa-jdi");

// 分离
vm.detach();
```

### jdk.httpserver
**主要功能**：提供 HTTP 服务器相关的 API，用于创建简单的 HTTP 服务器。
**包含的主要包**：
- `com.sun.net.httpserver`：包含 HTTP 服务器相关类

**使用示例**：
```java
// 创建 HTTP 服务器
HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

// 创建上下文
server.createContext("/hello", new HttpHandler() {
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String response = "Hello, HTTP Server!";
        exchange.sendResponseHeaders(200, response.length());
        OutputStream os = exchange.getResponseBody();
        os.write(response.getBytes());
        os.close();
    }
});

// 启动服务器
server.start();
```

### jdk.incubator.vector
**主要功能**：提供向量 API（第十一次孵化），用于 SIMD（Single Instruction Multiple Data）操作。
**包含的主要包**：
- `jdk.incubator.vector`：包含向量 API 相关类

**使用示例**：
```java
// 使用向量 API
FloatVector v1 = FloatVector.fromArray(FloatVector.SPECIES_256, new float[] {1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f, 7.0f, 8.0f}, 0);
FloatVector v2 = FloatVector.fromArray(FloatVector.SPECIES_256, new float[] {8.0f, 7.0f, 6.0f, 5.0f, 4.0f, 3.0f, 2.0f, 1.0f}, 0);
FloatVector result = v1.add(v2);
System.out.println(result);
```

### jdk.internal.ed
**主要功能**：提供内部编辑相关的 API。
**包含的主要包**：
- 内部编辑相关类

### jdk.internal.jvmstat
**主要功能**：提供 JVM 统计相关的 API，用于监控 JVM 运行状态。
**包含的主要包**：
- `sun.jvmstat.monitor`：包含 JVM 统计相关类

**使用示例**：
```java
// 连接到 JVM 统计服务
MonitoredHost host = MonitoredHost.getMonitoredHost(new HostIdentifier("localhost"));

// 获取所有运行中的 JVM
Set<Integer> vms = host.activeVms();

// 监控 JVM 统计信息
for (int vmId : vms) {
    MonitoredVm vm = host.getMonitoredVm(new VmIdentifier(vmId));
    // 获取统计信息
    vm.detach();
}
```

### jdk.internal.le
**主要功能**：提供内部行编辑相关的 API。
**包含的主要包**：
- 内部行编辑相关类

### jdk.internal.md
**主要功能**：提供内部 markdown 处理相关的 API。
**包含的主要包**：
- 内部 markdown 处理相关类

### jdk.internal.opt
**主要功能**：提供内部选项处理相关的 API。
**包含的主要包**：
- 内部选项处理相关类

### jdk.internal.vm.ci
**主要功能**：提供内部 VM CI（Compiler Interface）相关的 API。
**包含的主要包**：
- `jdk.vm.ci`：包含 VM CI 相关类

### jdk.jartool
**主要功能**：提供 JAR 工具相关的 API，如 jar 命令。
**包含的主要包**：
- `com.sun.tools.jar`：包含 JAR 工具相关类

**使用示例**：
```java
// 使用 jar 工具创建 JAR 文件
JarTool jarTool = new JarTool();
jarTool.run(new String[] {"cf", "test.jar", "Test.class"});
```

### jdk.javadoc
**主要功能**：提供 Javadoc 工具相关的 API，用于生成 API 文档。
**包含的主要包**：
- `com.sun.tools.javadoc`：包含 Javadoc 工具相关类

**使用示例**：
```java
// 使用 Javadoc 工具生成文档
JavadocTool javadocTool = ToolProvider.getSystemDocumentationTool();
int result = javadocTool.run(null, null, null, "-d", "docs", "com.example");
System.out.println("Javadoc generation result: " + result);
```

### jdk.jcmd
**主要功能**：提供 jcmd 工具相关的 API，用于向 JVM 发送命令。
**包含的主要包**：
- `com.sun.tools.jcmd`：包含 jcmd 工具相关类

**使用示例**：
```java
// 使用 jcmd 工具发送命令
JCmd jcmd = new JCmd();
jcmd.run(new String[] {"12345", "GC.run"});
```

### jdk.jconsole
**主要功能**：提供 JConsole 工具相关的 API，用于监控 JVM 运行状态。
**包含的主要包**：
- `sun.tools.jconsole`：包含 JConsole 工具相关类

**使用示例**：
```java
// 启动 JConsole
JConsole.main(new String[] {"12345"});
```

### jdk.jdeps
**主要功能**：提供 jdeps 工具相关的 API，用于分析 Java 类的依赖关系。
**包含的主要包**：
- `com.sun.tools.jdeps`：包含 jdeps 工具相关类

**使用示例**：
```java
// 使用 jdeps 工具分析依赖
JDepsTool jdepsTool = new JDepsTool();
jdepsTool.run(new String[] {"-s", "Test.class"});
```

### jdk.jdi
**主要功能**：提供 JDI（Java Debug Interface）相关的 API，用于调试 Java 应用程序。
**包含的主要包**：
- `com.sun.jdi`：包含 JDI 相关类

**使用示例**：
```java
// 连接到调试目标
VirtualMachineManager vmm = Bootstrap.virtualMachineManager();
List<AttachingConnector> connectors = vmm.attachingConnectors();
AttachingConnector connector = connectors.get(0);
Map<String, Argument> args = connector.defaultArguments();
args.get("port").setValue("8000");
VirtualMachine vm = connector.attach(args);

// 获取调试事件集
EventSet eventSet = vm.eventQueue().remove();
```

### jdk.jdwp.agent
**主要功能**：提供 JDWP（Java Debug Wire Protocol）代理相关的 API，用于调试 Java 应用程序。
**包含的主要包**：
- `com.sun.tools.jdi`：包含 JDWP 代理相关类

### jdk.jfr
**主要功能**：提供 JFR（Java Flight Recorder）相关的 API，用于记录 Java 应用程序的运行时信息。
**包含的主要包**：
- `jdk.jfr`：包含 JFR 相关类

**使用示例**：
```java
// 启动 JFR 记录
Recording recording = new Recording();
recording.enable("jdk.GarbageCollection");
recording.start();

// 执行应用程序代码
// ...

// 停止并保存记录
recording.stop();
recording.dump(Paths.get("recording.jfr"));
```

### jdk.jlink
**主要功能**：提供 jlink 工具相关的 API，用于创建自定义的 Java 运行时映像。
**包含的主要包**：
- `jdk.tools.jlink`：包含 jlink 工具相关类

**使用示例**：
```java
// 使用 jlink 工具创建运行时映像
JLinkTool jlinkTool = new JLinkTool();
jlinkTool.run(new String[] {
    "--module-path", "modules",
    "--add-modules", "java.base,java.desktop",
    "--output", "jre"
});
```

### jdk.jpackage
**主要功能**：提供 jpackage 工具相关的 API，用于将 Java 应用程序打包为原生安装程序。
**包含的主要包**：
- `jdk.tools.jpackage`：包含 jpackage 工具相关类

**使用示例**：
```java
// 使用 jpackage 工具打包应用程序
JPackageTool jpackageTool = new JPackageTool();
jpackageTool.run(new String[] {
    "--input", "app",
    "--main-jar", "app.jar",
    "--name", "MyApp",
    "--type", "exe"
});
```

### jdk.jshell
**主要功能**：提供 JShell 工具相关的 API，用于交互式 Java 编程。
**包含的主要包**：
- `jdk.jshell`：包含 JShell 相关类

**使用示例**：
```java
// 创建 JShell 实例
JShell jshell = JShell.create();

// 执行代码
List<SnippetEvent> events = jshell.eval("int x = 10; System.out.println(x);");

// 关闭 JShell
jshell.close();
```

### jdk.jsobject
**主要功能**：提供 JavaScript 对象相关的 API，用于与 JavaScript 交互。
**包含的主要包**：
- `netscape.javascript`：包含 JavaScript 对象相关类

**使用示例**：
```java
// 获取 JavaScript 对象
JSObject jsObject = (JSObject) applet.getWindow();

// 调用 JavaScript 方法
jsObject.call("alert", new Object[] {"Hello, JavaScript!"});
```

### jdk.jstatd
**主要功能**：提供 jstatd 工具相关的 API，用于远程监控 JVM 运行状态。
**包含的主要包**：
- `sun.tools.jstatd`：包含 jstatd 工具相关类

**使用示例**：
```java
// 启动 jstatd 服务
JStatd.main(new String[] {});
```

### jdk.localedata
**主要功能**：提供本地化数据，用于支持不同地区的语言和文化。
**包含的主要包**：
- 各种本地化数据类

**使用示例**：
```java
// 使用本地化数据
Locale locale = new Locale("zh", "CN");
DateFormat df = DateFormat.getDateInstance(DateFormat.LONG, locale);
String date = df.format(new Date());
System.out.println(date);
```

### jdk.management
**主要功能**：提供 JDK 特定的管理相关的 API。
**包含的主要包**：
- `com.sun.management`：包含 JDK 特定的管理相关类

**使用示例**：
```java
// 获取 JVM 内存使用情况
MemoryMXBean memoryMXBean = ManagementFactory.getMemoryMXBean();
MemoryUsage heapMemoryUsage = memoryMXBean.getHeapMemoryUsage();
System.out.println("Heap memory used: " + heapMemoryUsage.getUsed());
```

### jdk.management.agent
**主要功能**：提供 JDK 管理代理相关的 API，用于远程管理 JVM。
**包含的主要包**：
- 管理代理相关类

### jdk.management.jfr
**主要功能**：提供 JFR 管理相关的 API，用于管理 JFR 记录。
**包含的主要包**：
- `com.sun.management`：包含 JFR 管理相关类

**使用示例**：
```java
// 获取 JFR 管理 Bean
FlightRecorderMXBean flightRecorderMXBean = ManagementFactory.getPlatformMXBean(FlightRecorderMXBean.class);

// 启动 JFR 记录
long recordingId = flightRecorderMXBean.newRecording();
flightRecorderMXBean.startRecording(recordingId);
```

### jdk.naming.dns
**主要功能**：提供 DNS 命名服务相关的 API，用于通过 DNS 解析名称。
**包含的主要包**：
- `com.sun.jndi.dns`：包含 DNS 命名服务相关类

**使用示例**：
```java
// 创建 DNS 初始上下文
Hashtable<String, String> env = new Hashtable<>();
env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.dns.DnsContextFactory");
env.put(Context.PROVIDER_URL, "dns://localhost");
Context ctx = new InitialDirContext(env);

// 查找 DNS 记录
Attributes attrs = ctx.getAttributes("example.com", new String[] {"A"});
```

### jdk.naming.rmi
**主要功能**：提供 RMI 命名服务相关的 API，用于通过 RMI 注册和查找对象。
**包含的主要包**：
- `com.sun.jndi.rmi.registry`：包含 RMI 命名服务相关类

**使用示例**：
```java
// 创建 RMI 初始上下文
Hashtable<String, String> env = new Hashtable<>();
env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.rmi.registry.RegistryContextFactory");
env.put(Context.PROVIDER_URL, "rmi://localhost:1099");
Context ctx = new InitialContext(env);

// 绑定对象
ctx.bind("Hello", new HelloImpl());
```

### jdk.net
**主要功能**：提供网络相关的扩展 API，如 TCP 选项、网络接口等。
**包含的主要包**：
- `jdk.net`：包含网络扩展相关类

**使用示例**：
```java
// 设置 TCP 选项
Socket socket = new Socket();
SocketOption<Integer> tcpNoDelay = StandardSocketOptions.TCP_NODELAY;
socket.setOption(tcpNoDelay, true);
```

### jdk.nio.mapmode
**主要功能**：提供内存映射模式相关的 API，用于扩展内存映射功能。
**包含的主要包**：
- `jdk.nio.mapmode`：包含内存映射模式相关类

**使用示例**：
```java
// 使用内存映射模式
FileChannel channel = new FileInputStream("file.txt").getChannel();
MappedByteBuffer buffer = channel.map(FileChannel.MapMode.READ_ONLY, 0, channel.size());
```

### jdk.sctp
**主要功能**：提供 SCTP（Stream Control Transmission Protocol）相关的 API，用于支持 SCTP 协议。
**包含的主要包**：
- `com.sun.nio.sctp`：包含 SCTP 相关类

**使用示例**：
```java
// 创建 SCTP 通道
SctpServerChannel serverChannel = SctpServerChannel.open();
serverChannel.bind(new InetSocketAddress(8080));

// 接受连接
SctpChannel channel = serverChannel.accept();
```

### jdk.security.auth
**主要功能**：提供安全认证相关的 API，如 Kerberos 认证等。
**包含的主要包**：
- `com.sun.security.auth`：包含安全认证相关类
- `com.sun.security.auth.module`：包含安全认证模块相关类

**使用示例**：
```java
// 使用 Kerberos 认证
LoginContext lc = new LoginContext("KerberosLogin", new CallbackHandler() {
    @Override
    public void handle(Callback[] callbacks) throws IOException, UnsupportedCallbackException {
        // 处理回调
    }
});
lc.login();
```

### jdk.security.jgss
**主要功能**：提供 GSS-API 相关的扩展 API，用于安全认证和加密。
**包含的主要包**：
- `com.sun.security.jgss`：包含 GSS-API 扩展相关类

**使用示例**：
```java
// 使用 GSS-API 扩展
GSSManager manager = GSSManager.getInstance();
GSSName name = manager.createName("user@EXAMPLE.COM", GSSName.NT_USER_NAME);
GSSContext context = manager.createContext(name, null, null, GSSContext.DEFAULT_LIFETIME);
```

### jdk.unsupported
**主要功能**：提供不支持的 API，用于向后兼容。
**包含的主要包**：
- `sun.misc`：包含不支持的类

**使用示例**：
```java
// 使用不支持的 API
Unsafe unsafe = Unsafe.getUnsafe();
long address = unsafe.allocateMemory(1024);
unsafe.putInt(address, 42);
int value = unsafe.getInt(address);
unsafe.freeMemory(address);
```

### jdk.unsupported.desktop
**主要功能**：提供桌面相关的不支持 API，用于向后兼容。
**包含的主要包**：
- 桌面相关的不支持类

### jdk.xml.dom
**主要功能**：提供 DOM 相关的扩展 API，用于 XML 处理。
**包含的主要包**：
- `org.w3c.dom`：包含 DOM 相关类

**使用示例**：
```java
// 使用 DOM 扩展 API
DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
DocumentBuilder builder = factory.newDocumentBuilder();
Document doc = builder.newDocument();
Element root = doc.createElement("root");
doc.appendChild(root);
```

### jdk.zipfs
**主要功能**：提供 ZIP 文件系统相关的 API，用于将 ZIP 文件作为文件系统访问。
**包含的主要包**：
- `jdk.nio.zipfs`：包含 ZIP 文件系统相关类

**使用示例**：
```java
// 打开 ZIP 文件系统
Path zipPath = Paths.get("archive.zip");
FileSystem fs = FileSystems.newFileSystem(zipPath, null);

// 访问 ZIP 文件中的文件
Path file = fs.getPath("file.txt");
String content = Files.readString(file);
System.out.println(content);

// 关闭文件系统
fs.close();
```

## 3. 工具和命令

### 编译工具
- **javac**：Java 编译器，用于将 Java 源文件编译为字节码文件。
  ```bash
  javac Test.java
  ```

- **javadoc**：Javadoc 工具，用于生成 API 文档。
  ```bash
  javadoc -d docs com.example
  ```

- **jar**：JAR 工具，用于创建和管理 JAR 文件。
  ```bash
  jar cf test.jar Test.class
  ```

### 运行工具
- **java**：Java 运行时，用于运行 Java 应用程序。
  ```bash
  java Test
  ```

- **javaw**：Java 运行时（无控制台），用于运行 GUI 应用程序。
  ```bash
  javaw Test
  ```

- **jshell**：交互式 Java 编程工具。
  ```bash
  jshell
  ```

### 监控和调试工具
- **jcmd**：JVM 命令工具，用于向 JVM 发送命令。
  ```bash
  jcmd 12345 GC.run
  ```

- **jconsole**：JVM 监控工具，用于图形化监控 JVM 运行状态。
  ```bash
  jconsole
  ```

- **jmap**：内存映射工具，用于生成堆转储文件。
  ```bash
  jmap -dump:format=b,file=heap.hprof 12345
  ```

- **jstack**：堆栈跟踪工具，用于生成线程堆栈信息。
  ```bash
  jstack 12345
  ```

- **jstat**：JVM 统计工具，用于监控 JVM 运行状态。
  ```bash
  jstat -gc 12345 1000 10
  ```

- **jfr**：Java Flight Recorder，用于记录 JVM 运行时信息。
  ```bash
  jfr start
  jfr stop --filename=recording.jfr
  ```

### 其他工具
- **keytool**：密钥和证书管理工具。
  ```bash
  keytool -genkey -alias mykey -keystore keystore.jks
  ```

- **jlink**：Java 链接工具，用于创建自定义的 Java 运行时映像。
  ```bash
  jlink --module-path modules --add-modules java.base,java.desktop --output jre
  ```

- **jpackage**：Java 打包工具，用于将 Java 应用程序打包为原生安装程序。
  ```bash
  jpackage --input app --main-jar app.jar --name MyApp --type exe
  ```

- **jwebserver**：简单的 HTTP 服务器，用于提供静态文件服务。
  ```bash
  jwebserver
  ```

## 4. 配置和环境变量

### 环境变量
- **JAVA_HOME**：指向 JDK 安装目录，用于定位 JDK 工具和库。
  ```bash
  set JAVA_HOME=C:\Users\24261\.jdks\openjdk-25
  ```

- **PATH**：包含 JDK 的 bin 目录，用于在命令行中直接使用 JDK 工具。
  ```bash
  set PATH=%JAVA_HOME%\bin;%PATH%
  ```

### 配置文件
- **jvm.cfg**：JVM 配置文件，用于指定 JVM 实现。
  位置：`%JAVA_HOME%\lib\jvm.cfg`

- **logging.properties**：日志配置文件，用于配置 Java 日志系统。
  位置：`%JAVA_HOME%\conf\logging.properties`

- **java.security**：安全配置文件，用于配置 Java 安全策略。
  位置：`%JAVA_HOME%\conf\security\java.security`

- **net.properties**：网络配置文件，用于配置网络相关参数。
  位置：`%JAVA_HOME%\conf\net.properties`

## 5. JDK 26 重要新特性（前瞻参考，保留以备后续升级）

> ⚠️ 说明：本项目当前以 **JDK 25 LTS** 为运行环境基准。下面列出的 JDK 26 新特性属于**前瞻参考内容**（JDK 26 为短期支持版本，2026 年 3 月发布），日常学习中**不要**在生产/学习代码里使用预览或孵化特性，避免引入对非 LTS 版本的依赖；待将来切换到下一个 LTS（Java 29）时再考虑启用。

### 5.1 语言特性

#### 5.1.1 原始类型模式匹配（第四次预览）
**JEP 530**：增强模式匹配，允许原始类型在所有模式上下文中使用，并扩展 `instanceof` 和 `switch` 以支持所有原始类型。

**使用示例**：
```java
// 使用 instanceof 匹配原始类型
public void testPrimitiveInstanceof(Object obj) {
    if (obj instanceof int i) {
        System.out.println("匹配到 int 类型，值：" + i);
    } else if (obj instanceof double d) {
        System.out.println("匹配到 double 类型，值：" + d);
    }
}

// 在 switch 中使用原始类型模式
public String getTypeDesc(Object obj) {
    return switch (obj) {
        case int i -> "整数：" + i;
        case long l -> "长整数：" + l;
        case double d -> "浮点数：" + d;
        case String s -> "字符串：" + s;
        default -> "未知类型";
    };
}
```

**注意事项**：此特性为预览特性，需使用 `--enable-preview` 参数编译和运行。

### 5.2 库 API 增强

#### 5.2.1 HTTP/3 支持
**JEP 517**：更新 HTTP Client API 以支持 HTTP/3 协议，使库和应用程序能够以最小的代码更改与 HTTP/3 服务器交互。

**使用示例**：
```java
// 创建支持 HTTP/3 的客户端
HttpClient client = HttpClient.newBuilder()
    .version(HttpClient.Version.HTTP_3)
    .build();

// 发送 HTTP/3 请求
HttpRequest request = HttpRequest.newBuilder()
    .uri(URI.create("https://http3-server.com"))
    .build();

HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
```

#### 5.2.2 惰性常量（第二次预览）
**JEP 526**：引入惰性常量 API，用于保存不可变数据的对象。惰性常量被 JVM 视为真正的常量，支持与声明为 final 的字段相同的性能优化。

**使用示例**：
```java
// 使用 Lazy 创建惰性常量
private static final Lazy<ExpensiveObject> CACHE = Lazy.of(() -> {
    return new ExpensiveObject();
});

// 访问惰性常量
public void useCache() {
    ExpensiveObject obj = CACHE.get();
    // 使用对象
}
```

**注意事项**：此特性为预览 API，需使用 `--enable-preview` 参数。

#### 5.2.3 结构化并发（第六次预览）
**JEP 525**：简化并发编程，引入结构化并发 API。将不同线程中运行的相关任务组视为单个工作单元，从而简化错误处理和取消，提高可靠性并增强可观察性。

**使用示例**：
```java
import java.util.concurrent.StructuredTaskScope;

public class StructuredConcurrencyDemo {
    public DashboardResponse getDashboardData(String userId) throws InterruptedException {
        try (var scope = new StructuredTaskScope.ShutdownOnFailure()) {
            Subtask<UserInfo> userTask = scope.fork(() -> fetchUserInfo(userId));
            Subtask<OrderInfo> orderTask = scope.fork(() -> fetchOrderInfo(userId));
            
            scope.join();
            scope.throwIfFailed();
            
            return new DashboardResponse(userTask.get(), orderTask.get());
        }
    }
    
    private UserInfo fetchUserInfo(String userId) throws InterruptedException {
        Thread.sleep(100);
        return new UserInfo(userId, "张三");
    }
    
    private OrderInfo fetchOrderInfo(String userId) throws InterruptedException {
        Thread.sleep(100);
        return new OrderInfo("ORD-001", 299.00);
    }
}
```

**注意事项**：此特性为预览 API，需使用 `--enable-preview` 参数。

#### 5.2.4 向量 API（第十一次孵化）
**JEP 529**：引入 API 来表达向量计算，在支持的 CPU 上运行时可靠地编译为最佳向量指令，从而实现优于等效标量计算的性能。

**使用示例**：
```java
import jdk.incubator.vector.*;

public class VectorAPIDemo {
    public static void vectorAdd(float[] a, float[] b, float[] result) {
        var species = FloatVector.SPECIES_256;
        int i = 0;
        
        for (; i < species.loopBound(a.length); i += species.length()) {
            var va = FloatVector.fromArray(species, a, i);
            var vb = FloatVector.fromArray(species, b, i);
            var vresult = va.add(vb);
            vresult.intoArray(result, i);
        }
        
        // 处理剩余元素
        for (; i < a.length; i++) {
            result[i] = a[i] + b[i];
        }
    }
}
```

**注意事项**：此特性为孵化 API，需使用 `--add-modules jdk.incubator.vector` 和 `--enable-preview` 参数。

#### 5.2.5 PEM 编码加密对象（第二次预览）
**JEP 524**：引入 API，用于将表示加密密钥、证书和证书吊销列表的对象编码为广泛使用的 PEM（Privacy-Enhanced Mail）传输格式，并从该格式解码回对象。

**使用示例**：
```java
import java.security.cert.X509Certificate;
import java.security.KeyPair;

// 编码证书为 PEM 格式
String pem = PEM.encode(cert);

// 从 PEM 解码证书
X509Certificate cert = PEM.decodeCertificate(pemString);

// 编码密钥对为 PEM 格式
String keyPEM = PEM.encode(keyPair);
```

**注意事项**：此特性为预览 API，需使用 `--enable-preview` 参数。

### 5.3 性能优化

#### 5.3.1 G1 GC 性能提升
**JEP 522**：通过减少应用程序线程和 GC 线程之间所需的同步量，提高使用 G1 垃圾收集器时的应用程序吞吐量。

**效果**：
- 减少同步开销
- 提高应用程序吞吐量
- 降低基础设施成本

#### 5.3.2 支持任意 GC 的 AOT 对象缓存
**JEP 516**：增强 AOT（Ahead-of-Time）缓存，允许以 GC 中立格式顺序加载缓存的预初始化 Java 对象到内存中，与包括 ZGC 在内的任何垃圾回收器协同工作。

**效果**：
- 加速 Java 应用程序启动时间
- 支持任何 GC，包括低延迟 ZGC
- 减少应用程序启动延迟

### 5.4 安全性增强

#### 5.4.1 准备使 final 真正意味着 final
**JEP 500**：对使用深度反射修改 final 字段的行为发出警告，并在必要时允许开发人员修改 final 字段，以避免当前警告和未来的限制。

**影响**：
- 提高应用程序安全性和可靠性
- 防止意外修改或篡改
- 执行 Java 的"完整性默认"原则

### 5.5 移除的特性

#### 5.5.1 移除 Applet API
**JEP 504**：移除 Applet API，因为 Applet 技术已经被现代 Web 技术淘汰。

**影响**：
- `java.applet` 包及相关类已被移除
- 使用 Applet 的应用程序需要迁移到现代技术

## 6. 总结

JDK 25 于 2025 年 9 月 16 日正式发布，是继 JDK 21 之后的下一代 **长期支持版本（LTS）**，提供数年的官方安全更新和补丁支持，是当前学习与生产环境推荐使用的稳定基线。本文档介绍了 JDK 25 各个标准模块的功能和使用方法；第 5 章则保留 JDK 26（短期支持版本）的部分前瞻特性，作为后续升级参考。

### 主要特点
1. **长期支持稳定性**：作为 LTS 版本，JDK 25 提供数年安全更新与官方补丁，是企业生产环境与学习项目的推荐基线
2. **语言现代化**：自 JDK 21 以来累积了 Records、Sealed Classes、Pattern Matching、Switch 表达式、Text Blocks 等成熟语言特性
3. **并发编程能力**：虚拟线程（JDK 21 转正）使高并发开发更简单，结构化并发 / 作用域值等持续在 JDK 25 中迭代
4. **性能优化**：G1、ZGC 等垃圾收集器持续优化，AOT 编译相关特性逐步增强应用启动速度
5. **丰富的 API**：覆盖了从基础类库到高级功能的各个方面
6. **强大的工具链**：提供 javac、jshell、jlink、jpackage、jfr、jcmd 等编译、运行、监控、调试工具

### 最佳实践
1. **首选 LTS 版本**：日常学习与生产环境优先使用 JDK 25 LTS，避免依赖非 LTS 的过渡版本
2. **使用模块化**：利用 JDK 的模块化特性，按需引入所需的模块，减少应用程序的体积
3. **谨慎使用预览/孵化特性**：preview 与 incubator 特性 API 不稳定，学习项目中应避免依赖（除非明确需要尝鲜）
4. **监控和调试**：使用 JDK 提供的监控和调试工具，及时发现和解决问题
5. **安全性**：关注 Java 安全更新，及时修复安全漏洞
6. **迁移规划**：注意已移除的特性（如 Applet API、Nashorn 等），及时替换旧代码

### 版本信息
- **发布日期**：2025 年 9 月 16 日
- **版本类型**：长期支持版本（LTS）
- **上一个 LTS 版本**：Java 21
- **下一个 LTS 版本**：Java 29（计划 2027 年发布）
- **完整版本号**：25+xx（以 OpenJDK 实际构建为准）

## 7. 参考资料

- [JDK 26 官方文档](https://docs.oracle.com/en/java/javase/26/)
- [JDK 26 发布说明](https://www.oracle.com/java/technologies/javase/26-relnote-issues.html)
- [OpenJDK 26 项目页面](https://openjdk.org/projects/jdk/26/)
- [Java SE 26 API 文档](https://docs.oracle.com/en/java/javase/26/docs/api/)
- [JEP 530: 原始类型模式匹配](https://openjdk.org/jeps/530)
- [JEP 517: HTTP/3 支持](https://openjdk.org/jeps/517)
- [JEP 525: 结构化并发](https://openjdk.org/jeps/525)
- [JEP 526: 惰性常量](https://openjdk.org/jeps/526)
- [JEP 529: 向量 API](https://openjdk.org/jeps/529)
- [JEP 524: PEM 编码加密对象](https://openjdk.org/jeps/524)
- [JEP 522: G1 GC 性能提升](https://openjdk.org/jeps/522)
- [JEP 516: AOT 对象缓存](https://openjdk.org/jeps/516)
- [JEP 500: 使 final 真正意味着 final](https://openjdk.org/jeps/500)
- [JEP 504: 移除 Applet API](https://openjdk.org/jeps/504)
