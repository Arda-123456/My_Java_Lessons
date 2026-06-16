# Section 17.4 知识点总结 - HTTP 客户端

## 📚 目录结构

```
No17_4/
├── SectionSeventeen04.java   # HttpClient 同步/异步 + HttpServer
├── HttpClientTest.java       # HttpClient 独立演示
└── HttpServerTest.java       # HttpServer 独立演示
```

---

## 一、HttpClient —— 现代化 HTTP API

**教材原话**：
> JDK 11 引入了新的 HttpClient API（模块 java.net.http），提供了更简洁、更强大的 HTTP 客户端功能，是 URLConnection 的现代化替代方案。

### 1.1 核心架构（Builder 模式）

```mermaid
graph LR
    subgraph Builder["HttpClient.Builder"]
        B1["version(HTTP_2)"]
        B2["connectTimeout"]
        B3["followRedirects"]
    end

    subgraph ReqBuilder["HttpRequest.Builder"]
        R1["uri / method"]
        R2["header / body"]
        R3["timeout"]
    end

    Builder -->|"httpClient.build()"| Client[HttpClient]
    ReqBuilder -->|"request.build()"| Request[HttpRequest]
    Client -->|"client.send(request)"| Response["HttpResponse‹T›"]
    Response --> RSP1["statusCode"]
    Response --> RSP2["headers"]
    Response --> RSP3["body"]
```

### 1.2 构建 HttpClient

```java
HttpClient client = HttpClient.newBuilder()
    .version(HttpClient.Version.HTTP_2)           // HTTP/2（默认）
    .connectTimeout(Duration.ofSeconds(10))        // 连接超时
    .followRedirects(HttpClient.Redirect.NORMAL)   // 自动跟随重定向
    .build();
```

| 方法 | 说明 |
|------|------|
| `newHttpClient()` | 快速创建默认 client（HTTP_2，无超时） |
| `newBuilder()` | Builder 模式自定义配置 |
| `version(HTTP_1_1)` | 强制 HTTP/1.1 |
| `connectTimeout(Duration)` | 连接超时 |
| `followRedirects(Redirect)` | NEVER / ALWAYS / NORMAL |

---

## 二、同步请求 —— send()

**教材原话**：
> `send` 方法同步发送请求并返回响应。

### 2.1 GET 请求

```java
// 构建请求
HttpRequest request = HttpRequest.newBuilder()
    .uri(URI.create("https://jsonplaceholder.typicode.com/posts/1"))
    .timeout(Duration.ofSeconds(10))
    .header("Accept", "application/json")
    .GET()  // GET 是默认，可省略
    .build();

// 发送（同步阻塞）
HttpResponse<String> response = client.send(request,
    HttpResponse.BodyHandlers.ofString());

System.out.println(response.statusCode());  // 200
System.out.println(response.body());         // JSON 字符串
```

### 2.2 BodyHandlers —— 响应体处理器

| BodyHandler | 说明 |
|------------|------|
| `ofString()` | 响应体转为 String |
| `ofInputStream()` | 响应体转为 InputStream（大文件流式读取） |
| `ofFile(Path)` | 响应体直接写入文件 |
| `discarding()` | 丢弃响应体（只关心状态码） |
| `ofLines()` | 响应体按行读取为 Stream<String> |

### 2.3 POST 请求

```java
String jsonBody = "{\"title\":\"foo\",\"body\":\"bar\",\"userId\":1}";

HttpRequest request = HttpRequest.newBuilder()
    .uri(URI.create("https://api.example.com/posts"))
    .header("Content-Type", "application/json")
    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
    .build();

HttpResponse<String> response = client.send(request,
    HttpResponse.BodyHandlers.ofString());
```

### 2.4 BodyPublishers —— 请求体构造器

| BodyPublisher | 说明 |
|--------------|------|
| `ofString(str)` | 字符串作为请求体 |
| `ofFile(Path)` | 文件内容作为请求体 |
| `ofByteArray(byte[])` | 字节数组 |
| `noBody()` | 无请求体（GET/HEAD） |

---

## 三、异步请求 —— sendAsync()

**教材原话**：
> `sendAsync` 方法异步发送请求，立即返回一个 CompletableFuture。

### 3.1 基本用法

```java
CompletableFuture<HttpResponse<String>> future = client.sendAsync(request,
    HttpResponse.BodyHandlers.ofString());

future.thenAccept(response -> {
    System.out.println("Status: " + response.statusCode());
    System.out.println(response.body());
});

// 等待所有异步任务完成
future.join();
```

### 3.2 并发请求

```java
// 同时发送 3 个请求
List<CompletableFuture<HttpResponse<String>>> futures =
    List.of("/posts/1", "/posts/2", "/posts/3").stream()
        .map(path -> client.sendAsync(
            HttpRequest.newBuilder()
                .uri(URI.create("https://api.example.com" + path))
                .build(),
            HttpResponse.BodyHandlers.ofString()))
        .toList();

// 等待全部完成
futures.forEach(CompletableFuture::join);
```

> 💡 异步请求天然支持并发——多个 `sendAsync` 同时发出，不阻塞主线程。

---

## 四、HttpServer —— JDK 内置轻量级服务器

**教材原话**：
> JDK 提供了一个简单的 HTTP 服务器实现（`com.sun.net.httpserver.HttpServer`），可用于测试和工具开发。

### 4.1 基本用法

```java
HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

// 注册路由处理器
server.createContext("/api/hello", exchange -> {
    String body = "{\"message\":\"Hello World\"}";
    exchange.getResponseHeaders().set("Content-Type", "application/json");
    exchange.sendResponseHeaders(200, body.length());
    try (OutputStream os = exchange.getResponseBody()) {
        os.write(body.getBytes());
    }
});

server.setExecutor(Executors.newVirtualThreadPerTaskExecutor());
server.start();
// 访问: http://localhost:8080/api/hello
```

### 4.2 HttpExchange —— 请求/响应对象

| 方法 | 说明 |
|------|------|
| `getRequestURI()` | 请求 URI |
| `getRequestMethod()` | GET / POST 等 |
| `getRequestBody()` | 请求体 InputStream |
| `getResponseHeaders()` | 响应头 Headers |
| `sendResponseHeaders(code, len)` | 发送响应头 |
| `getResponseBody()` | 响应体 OutputStream |

---

## 五、HttpClient vs URLConnection 对比

| 对比 | URLConnection (JDK 1.0) | HttpClient (JDK 11+) |
|------|------------------------|---------------------|
| API 风格 | 命令式 setter | Builder 模式 |
| HTTP 版本 | HTTP/1.1 only | HTTP/2（支持多路复用）|
| 异步 | 不支持 | `sendAsync()` + CompletableFuture |
| 超时 | 分 connect/read 两个 | 统一 timeout |
| 线程安全 | 不安全 | 不可变，线程安全 |
| 推荐度 | ⭐⭐（遗留项目） | ⭐⭐⭐⭐⭐（新项目首选）|

---

## 六、知识点关系图

```mermaid
graph TD
    S["17.4 HTTP 客户端"] --> HC["HttpClient<br/>模块 java.net.http"]
    S --> HS["HttpServer<br/>模块 jdk.httpserver"]
    S --> CMP[URLConnection vs HttpClient]

    HC --> HC1["Builder 模式构建 client"]
    HC --> HC2["send() 同步请求"]
    HC --> HC3["sendAsync() 异步 → CompletableFuture"]
    HC --> HC4["BodyHandlers: ofString / ofInputStream / ofFile"]
    HC --> HC5["BodyPublishers: ofString / ofFile / noBody"]

    HS --> HS1["create(port) → createContext() → start()"]
    HS --> HS2["HttpExchange 处理请求/响应"]

    CMP --> CMP1["新项目推荐 HttpClient<br/>遗留项目用 URLConnection"]
```

---

## 七、重点总结

### 7.1 必须掌握

| 知识点 | 重要程度 | 说明 |
|--------|---------|------|
| HttpClient GET 请求 | ⭐⭐⭐⭐⭐ | 日常开发高频使用 |
| Builder 构建 client 和 request | ⭐⭐⭐⭐⭐ | API 设计模式 |
| sendAsync + CompletableFuture | ⭐⭐⭐⭐ | 异步并发 |
| HttpServer 轻量服务器 | ⭐⭐⭐⭐ | 测试场景常用 |

### 7.2 易错点

1. ❌ 忘记添加 `--add-modules jdk.httpserver`（HttpServer 在 `com.sun.net.httpserver` 模块）
2. ❌ `sendAsync()` 返回 `CompletableFuture`，不调用 `join()` 程序会提前退出
3. ❌ POST 请求忘记设置 `Content-Type` 请求头
4. ❌ HttpServer 的 `exchange.sendResponseHeaders()` 必须在 `getResponseBody()` 之前调用
