# 第17章 网络编程

> Java 网络编程覆盖从底层 Socket 通信到高层 HTTP API 的完整栈。本章梳理核心概念和 API，侧重实际开发中最常用的部分。

---

## 本章文件

| 文件 | 说明 |
|------|------|
| [SectionSeventeen01.java](./No17_1/SectionSeventeen01.java) | 17.1 DNS 解析 + Socket 连接 + 超时 |
| [SectionSeventeen02.java](./No17_2/SectionSeventeen02.java) | 17.2 Echo 服务器 + 多线程 + NIO 可中断套接字 |
| [SectionSeventeen03.java](./No17_3/SectionSeventeen03.java) | 17.3 URI/URL 解析 + URLConnection GET/POST |
| [SectionSeventeen04.java](./No17_4/SectionSeventeen04.java) | 17.4 HttpClient API (JDK 11+) + HttpServer |
| [SectionSeventeen05.java](./No17_5/SectionSeventeen05.java) | 17.5 SMTP 协议原理 + JavaMail API |

**运行命令**：
```bash
javac -encoding UTF-8 --release 26 --add-modules jdk.httpserver -d bin/My_Java_Lessons.Section17 src/My_Java_Lessons.Section17/**/*.java
java --add-modules jdk.httpserver -cp bin/My_Java_Lessons.Section17 My_Java_Lessons.Section17.SectionSeventeen01
```

---

## 1. 网络协议栈

```mermaid
graph TB
    A[应用层] -->|HTTP/FTP/SMTP/DNS| B[传输层]
    B -->|TCP/UDP| C[网络层]
    C -->|IP| D[链路层]
    E["Java API"] -->|"HttpClient / URLConnection"| A
    E -->|"Socket / ServerSocket"| B
```

| 层级 | 协议 | Java 类 |
|------|------|--------|
| 应用层 | HTTP/1.1, HTTP/2 | `HttpClient`, `HttpURLConnection` |
| 应用层 | DNS | `InetAddress` |
| 应用层 | SMTP | `Socket`（端口 25） |
| 传输层 | TCP | `Socket`, `ServerSocket`, `SocketChannel` |

---

## 2. InetAddress —— DNS 解析

```java
// 域名 → IP
InetAddress addr = InetAddress.getByName("www.baidu.com");
addr.getHostAddress();  // "111.45.11.5"
addr.getHostName();     // "www.baidu.com"
addr.isReachable(3000); // true

// 获取所有 IP（DNS 负载均衡）
InetAddress[] all = InetAddress.getAllByName("www.baidu.com");

// 本机信息
InetAddress.getLocalHost();        // 本机地址
InetAddress.getLoopbackAddress();  // 127.0.0.1
```

---

## 3. Socket —— TCP 客户端

```java
// 基本连接
try (Socket socket = new Socket("time.nist.gov", 13);
     Scanner in = new Scanner(socket.getInputStream())) {
    while (in.hasNextLine()) System.out.println(in.nextLine());
}

// 超时控制
Socket socket = new Socket();
socket.connect(new InetSocketAddress("host", 80), 5000); // connectTimeout
socket.setSoTimeout(10000);                               // readTimeout
```

**两种超时的区别**：
- `connectTimeout` — 建立 TCP 三次握手的超时（`Socket.connect` 参数）
- `soTimeout` — 已连接后 `read()` 阻塞的超时（`setSoTimeout` 设置）

---

## 4. ServerSocket —— TCP 服务器

### 单线程服务器

```java
try (ServerSocket server = new ServerSocket(8189);
     Socket client = server.accept()) {
    var in = new Scanner(client.getInputStream());
    var out = new PrintWriter(client.getOutputStream(), true);
    out.println("Hello!");
    while (in.hasNextLine()) {
        out.println("Echo: " + in.nextLine());
    }
}
```

### 多线程服务器（虚拟线程，JDK 21+）

```java
ExecutorService pool = Executors.newVirtualThreadPerTaskExecutor();
try (ServerSocket server = new ServerSocket(8189)) {
    while (true) {
        Socket incoming = server.accept();
        pool.submit(() -> {
            // 处理客户端...
        });
    }
}
```

> JDK 21+ 的虚拟线程使得每个连接一个线程的模式重新变得实用（不再受平台线程数限制）。

---

## 5. NIO 可中断套接字

普通 `Socket.read()` 阻塞时 `thread.interrupt()` **无效**。
NIO `SocketChannel.read()` 阻塞时 `thread.interrupt()` 抛出 `ClosedByInterruptException`。

```java
// NIO Channel 客户端（可中断）
try (SocketChannel channel = SocketChannel.open(
        new InetSocketAddress("localhost", 8189));
     Scanner in = new Scanner(channel)) {
    while (in.hasNextLine()) System.out.println(in.nextLine());
} catch (IOException e) {
    // ClosedByInterruptException 或 AsynchronousCloseException
}
```

---

## 6. URI / URL 解析

### URI 各部分

```
https://user:pass@www.example.com:8080/api/users?page=1#section
├scheme┤ ├─userInfo─┤ ├────host────┤ ├port┤ ├─path──┤ ├query┤ ├frag┤
```

### 相对路径解析

```java
URI base = new URI("https://example.com/docs/java/");
URI rel = new URI("../xml/index.html");
base.resolve(rel);   // → https://example.com/docs/xml/index.html

URI base2 = new URI("https://example.com/docs/");
URI target = new URI("https://example.com/docs/chapter/page.html");
base2.relativize(target);  // → chapter/page.html
```

> `relativize()` 仅在 base 路径是 target 路径的前缀时生效。

---

## 7. URLConnection —— 传统 HTTP 客户端

```java
java.net.URL url = new URI("https://api.example.com/data").toURL();
java.net.URLConnection conn = url.openConnection();
conn.setConnectTimeout(10000);
conn.setReadTimeout(10000);
conn.setRequestProperty("Accept", "application/json");
conn.connect();

// 响应头
conn.getContentType();
conn.getContentLength();
conn.getHeaderFields();  // Map<String, List<String>>

// 响应体
try (Scanner in = new Scanner(conn.getInputStream())) { ... }
```

### POST 表单提交

```java
HttpURLConnection conn = (HttpURLConnection) url.openConnection();
conn.setDoOutput(true);
conn.setRequestMethod("POST");
conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");

try (PrintWriter out = new PrintWriter(conn.getOutputStream())) {
    out.print("name=" + URLEncoder.encode("value", StandardCharsets.UTF_8));
}
```

> `URLConnection` 是 JDK 1.0 时代的 API，设计笨重。JDK 11+ 推荐使用 `HttpClient`。

---

## 8. HttpClient API（JDK 11+）⭐

### 同步 GET

```java
try (HttpClient client = HttpClient.newBuilder()
        .followRedirects(HttpClient.Redirect.NORMAL)
        .build()) {

    HttpRequest request = HttpRequest.newBuilder()
            .uri(new URI("https://api.example.com/data"))
            .header("Accept", "application/json")
            .GET()
            .build();

    HttpResponse<String> response = client.send(request,
            HttpResponse.BodyHandlers.ofString());

    response.statusCode();       // 200
    response.headers().map();    // Map<String, List<String>>
    response.body();             // String
}
```

### 异步 GET

```java
CompletableFuture<HttpResponse<String>> future =
    client.sendAsync(request, HttpResponse.BodyHandlers.ofString());

future.thenAccept(response -> {
    System.out.println("HTTP " + response.statusCode());
    System.out.println(response.body());
}).join();
```

### HttpClient vs URLConnection

| | URLConnection | HttpClient |
|--|---------------|------------|
| JDK 版本 | 1.0 | 11+ |
| 异步 | 不支持 | 原生 CompletableFuture |
| HTTP/2 | 不支持 | 支持（多路复用） |
| WebSocket | 不支持 | 支持 |
| API 风格 | 笨重 | Builder / Fluent |
| 模块 | `java.base` | `java.net.http` |

---

## 9. HttpServer（JDK 内置）

```java
import com.sun.net.httpserver.*;

HttpServer server = HttpServer.create(new InetSocketAddress(0), 0);
server.createContext("/api", exchange -> {
    String json = "{\"status\":\"ok\"}";
    exchange.getResponseHeaders().set("Content-Type", "application/json");
    byte[] bytes = json.getBytes();
    exchange.sendResponseHeaders(200, bytes.length);
    exchange.getResponseBody().write(bytes);
    exchange.getResponseBody().close();
});
server.setExecutor(Executors.newVirtualThreadPerTaskExecutor());
server.start();
```

> 模块 `jdk.httpserver`，适合测试和轻量级工具。生产环境用 Tomcat / Spring Boot。

---

## 10. 发送邮件

### SMTP 协议流程

```
S: 220 mail.example.com ESMTP
C: HELO client.example.com
C: MAIL FROM:<sender@example.com>
C: RCPT TO:<recipient@example.com>
C: DATA
C: Subject: Test
C: Hello!
C: .
C: QUIT
```

### JavaMail API（实际开发）

```xml
<dependency>
    <groupId>com.sun.mail</groupId>
    <artifactId>jakarta.mail</artifactId>
    <version>2.0.1</version>
</dependency>
```

Spring Boot 中用 `JavaMailSender` 自动配置 SMTP。常用端口：
- Gmail: 587 (STARTTLS)
- QQ 邮箱: 465 (SSL)
- 163 邮箱: 465 (SSL)

---

## 11. 半关闭

```java
socket.shutdownOutput();  // 告诉对方"我写完了"，但仍然可以读
socket.shutdownInput();   // 不再读取，但仍然可以写
```

用于单向通知对方数据发送完毕，而不关闭整个连接。

---

## 小结

| 场景 | 推荐 API |
|------|---------|
| DNS 解析 | `InetAddress` |
| 自定义 TCP 协议 | `Socket` / `ServerSocket` |
| 可中断网络 I/O | NIO `SocketChannel` |
| 并发 TCP 服务器 | `ServerSocket` + 虚拟线程 |
| HTTP 请求（JDK 11+）| `HttpClient` ⭐ |
| HTTP 请求（旧代码）| `URLConnection`（了解即可）|
| 轻量 HTTP 服务器 | `HttpServer`（jdk.httpserver）|
| 发送邮件 | JavaMail API / Spring `JavaMailSender` |
| 生产 Web 服务器 | Spring Boot（内嵌 Tomcat）|
