# Section 17.3 知识点总结 - 获取 Web 数据

## 📚 目录结构

```
No17_3/
├── SectionSeventeen03.java   # URI/URL 解析 + GET/POST 请求
├── URIConnection.java        # URI 解析独立演示
├── URLConnection.java        # URLConnection 独立演示
├── GetTest.java              # HTTP GET 请求独立演示
└── PostTest.java             # HTTP POST 请求独立演示
```

---

## 一、URL 和 URI

**教材原话**：
> URL 类表示统一资源定位符，URI 类表示统一资源标识符。URL 和 URLConnection 类封装了大量复杂的实现细节。

### 1.1 概念区分

| | URI | URL |
|--|-----|-----|
| 全称 | Uniform Resource Identifier | Uniform Resource Locator |
| 含义 | 资源的**标识符**（更广） | 资源的**定位符**（URI 的子集） |
| 能否打开连接 | 不一定 | 可以 `openConnection()` |
| 示例 | `mailto:user@example.com` | `https://example.com/page` |

### 1.2 URI 各组成部分

```
https://user:pass@www.example.com:8080/api/users?page=1#section
├scheme┤ ├──userInfo─┤ ├────host────┤ ├port┤ ├─path──┤ ├query┤ ├frag┤
```

| 方法 | 返回值 | 说明 |
|------|--------|------|
| `getScheme()` | String | 协议（https） |
| `getHost()` | String | 主机名 |
| `getPort()` | int | 端口（-1 表示未指定） |
| `getPath()` | String | 路径 |
| `getQuery()` | String | 查询参数 |
| `getFragment()` | String | 片段标识（#后面） |
| `getUserInfo()` | String | 用户信息（user:pass） |

### 1.3 相对路径解析

```java
URI base = new URI("https://example.com/docs/java/");
URI rel  = new URI("../xml/index.html");
base.resolve(rel);    // → https://example.com/docs/xml/index.html

URI base2   = new URI("https://example.com/docs/");
URI target  = new URI("https://example.com/docs/chapter/page.html");
base2.relativize(target);  // → chapter/page.html
```

> ⚠️ `relativize()` 仅在 base 路径是 target 路径的**前缀**时才生效。

---

## 二、URLConnection —— 传统 HTTP 客户端

**教材原话**：
> URLConnection 类是所有协议的 URL 连接类的父类。通过它可以获取 Web 数据。

### 2.1 GET 请求流程

```java
// 1. 创建 URL 对象（JDK 20+ 推荐用 URI.toURL()）
java.net.URL url = new URI("https://api.example.com/data").toURL();

// 2. 打开连接
java.net.URLConnection conn = url.openConnection();

// 3. 设置超时和请求头
conn.setConnectTimeout(10000);
conn.setReadTimeout(10000);
conn.setRequestProperty("Accept", "application/json");

// 4. 建立连接
conn.connect();

// 5. 读取响应头
conn.getContentType();   // "application/json"
conn.getContentLength(); // 509
conn.getHeaderFields();  // Map<String, List<String>>

// 6. 读取响应体
try (Scanner in = new Scanner(conn.getInputStream(), StandardCharsets.UTF_8)) {
    while (in.hasNextLine()) System.out.println(in.nextLine());
}
```

### 2.2 常用响应头方法

| 方法 | 返回值 | 说明 |
|------|--------|------|
| `getContentType()` | String | Content-Type |
| `getContentLength()` | int | 内容长度（-1 表示未知） |
| `getDate()` | long | 日期（毫秒时间戳） |
| `getHeaderFields()` | Map | 所有响应头 |

---

## 三、提交表单数据（POST）

**教材原话**：
> 如果要向服务器提交数据，需要使用 POST 方法，将数据写入输出流。

### 3.1 POST 请求流程

```java
// 1. URL 编码表单参数
String formData = "name=" + URLEncoder.encode("张三", StandardCharsets.UTF_8)
    + "&age=" + URLEncoder.encode("25", StandardCharsets.UTF_8);

// 2. 配置 HttpURLConnection
HttpURLConnection conn = (HttpURLConnection) url.openConnection();
conn.setDoOutput(true);  // 关键：允许输出
conn.setRequestMethod("POST");
conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");

// 3. 写入表单数据
try (PrintWriter out = new PrintWriter(conn.getOutputStream())) {
    out.print(formData);
}

// 4. 读取响应
int status = conn.getResponseCode();  // 200 / 201 / 400 ...
try (Scanner in = new Scanner(conn.getInputStream())) { ... }
```

### 3.2 GET vs POST

| | GET | POST |
|--|-----|------|
| 参数位置 | URL 查询字符串 | 请求体 |
| 数据可见性 | 可见（浏览器地址栏） | 不可见 |
| 长度限制 | URL 长度限制（约 2KB） | 无限制 |
| 幂等性 | 幂等（刷新安全） | 非幂等 |
| 适用场景 | 查询/搜索 | 提交表单/创建资源 |

---

## 四、知识点关系图

```mermaid
graph TD
    S["17.3 获取 Web 数据"] --> UU[URI / URL]
    S --> UC[URLConnection GET]
    S --> HP[HttpURLConnection POST]

    UU --> UU1["URI: 资源标识符"]
    UU --> UU2["URL: 资源定位符，可 openConnection"]
    UU --> UU3["resolve() / relativize() 相对路径"]
    UU --> UU4["JDK 20+: new URI(str).toURL()"]

    UC --> UC1["openConnection() → connect()"]
    UC --> UC2["setConnectTimeout / setReadTimeout"]
    UC --> UC3["getHeaderFields() 读取响应头"]
    UC --> UC4["getInputStream() 读取响应体"]

    HP --> HP1["setDoOutput(true)"]
    HP --> HP2["URLEncoder.encode() 编码参数"]
    HP --> HP3["getResponseCode() 检查状态码"]
```

---

## 五、重点总结

### 5.1 必须掌握

| 知识点 | 重要程度 | 说明 |
|--------|---------|------|
| URI 各部分解析 | ⭐⭐⭐⭐ | 理解 URL 结构 |
| URLConnection GET | ⭐⭐⭐⭐ | 传统 HTTP 请求 |
| POST 表单提交 | ⭐⭐⭐⭐ | URLEncoder 编码 |
| GET vs POST 区别 | ⭐⭐⭐⭐⭐ | 面试必问 |

### 5.2 易错点

1. ❌ 自定义类名 `URLConnection` 与 `java.net.URLConnection` 冲突——用全限定名
2. ❌ `URL(String)` 构造器在 JDK 20+ 已弃用——改用 `new URI(str).toURL()`
3. ❌ POST 忘记 `setDoOutput(true)` → 无法写入数据
4. ❌ 表单参数没有 URL 编码 → 特殊字符（中文、&、=）导致数据错误
5. ❌ `relativize()` 的 base 不是 target 的前缀 → 返回原始 URI 而非相对路径
