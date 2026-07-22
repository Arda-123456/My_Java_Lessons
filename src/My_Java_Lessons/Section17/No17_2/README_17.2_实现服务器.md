# Section 17.2 知识点总结 - 实现服务器

## 📚 目录结构

```
No17_2/
├── SectionSeventeen02.java     # Echo 服务器 + 多线程 + NIO 可中断
├── EchoServer.java             # 独立单线程 Echo 服务器
├── ThreadEchoServer.java       # 独立多线程 Echo 服务器（虚拟线程）
└── InterruptibleSocketTest.java # NIO 可中断套接字演示
```

---

## 一、ServerSocket —— 服务器套接字

**教材原话**：
> ServerSocket 类用于创建一个服务器端的套接字，它等待来自客户端的连接请求。

### 1.1 工作原理

```mermaid
graph TD
    SS["ServerSocket<br/>(port 8189)"] -->|"accept() 阻塞等待"| A1["Client 1 连接"]
    A1 --> C1["返回 Socket 对象<br/>双向字节流通信"]
    SS -->|"accept() 再次阻塞"| A2["Client 2 连接"]
    A2 --> C2["返回 Socket 对象<br/>双向字节流通信"]
    SS -->|"..."| AN["Client N 连接"]
```

### 1.2 核心 API

| 方法 | 返回值 | 说明 |
|------|--------|------|
| `new ServerSocket(port)` | ServerSocket | 监听指定端口 |
| `accept()` | Socket | 阻塞等待客户端连接，返回通信 Socket |
| `close()` | void | 关闭服务器（中断 accept 阻塞） |

### 1.3 基本用法

```java
try (ServerSocket server = new ServerSocket(8189);
     Socket client = server.accept()) {
    // client 用于和这个客户端通信
    var in = new Scanner(client.getInputStream());
    var out = new PrintWriter(client.getOutputStream(), true);

    out.println("Hello! Enter BYE to exit.");
    while (in.hasNextLine()) {
        String line = in.nextLine();
        out.println("Echo: " + line);
        if ("BYE".equals(line.strip())) break;
    }
}
```

> ⚠️ `ServerSocket` 和 `accept()` 返回的 `Socket` 是两个不同的对象：前者监听端口，后者负责通信。

---

## 二、为多个客户端服务

**教材原话**：
> 一旦建立了服务器套接字，就可以使用 accept 方法不断接收来自客户端的连接。如果要同时处理多个客户端，可以为每个连接启动一个新线程。

### 2.1 三种方案对比

| 方案 | 实现 | 适用场景 |
|------|------|---------|
| 单线程 | 一次只处理一个客户端 | 测试、单用户工具 |
| 多线程（传统） | `new Thread().start()` | 客户端数少 |
| 多线程（虚拟线程）⭐ | `Executors.newVirtualThreadPerTaskExecutor()` | 大量并发连接（JDK 21+）|

### 2.2 虚拟线程方案（推荐，JDK 21+）

```java
ExecutorService pool = Executors.newVirtualThreadPerTaskExecutor();

try (ServerSocket server = new ServerSocket(8189)) {
    while (true) {
        Socket incoming = server.accept();
        pool.submit(() -> handleClient(incoming));
    }
}

static void handleClient(Socket incoming) {
    try (var in = new Scanner(incoming.getInputStream());
         var out = new PrintWriter(incoming.getOutputStream(), true)) {
        out.println("Hello!");
        while (in.hasNextLine()) {
            out.println("Echo: " + in.nextLine());
        }
    } catch (IOException e) { /* 客户端断开 */ }
}
```

> 💡 JDK 21+ 的虚拟线程使得"每连接一个线程"模式重新变得实用——虚拟线程极轻量（几 KB 栈内存），不再受平台线程数限制。

---

## 三、半关闭

**教材原话**：
> 半关闭提供了关闭一个套接字的输入流或输出流的能力。

### 3.1 方法

| 方法 | 说明 |
|------|------|
| `shutdownOutput()` | 关闭输出流（告诉对方"我写完了"），仍可读取 |
| `shutdownInput()` | 关闭输入流（不再读取），仍可写入 |
| `close()` | 完全关闭（同时关闭输入输出） |

### 3.2 使用场景

```java
// 客户端发送完数据后，通知服务器"我发完了"
socket.shutdownOutput();  // 服务器端读到 EOF
// 但仍然可以读取服务器的响应
String response = reader.readLine();
socket.close();
```

> 用于单向通知对方数据发送完毕，而不关闭整个连接。HTTP/1.0 的连接关闭就是基于半关闭。

---

## 四、可中断套接字（NIO）

**教材原话**：
> 如果想中断一个正在阻塞的套接字操作，可以使用 SocketChannel 类。

### 4.1 普通 Socket vs NIO Channel

| 对比 | 普通 Socket | NIO SocketChannel |
|------|-----------|-------------------|
| `read()` 阻塞时 `interrupt()` | **无效**（只设置标志位） | **有效**（抛 `ClosedByInterruptException`）|
| 适用场景 | 简单场景 | 需要优雅中断的 I/O |

### 4.2 NIO 可中断客户端

```java
try (SocketChannel channel = SocketChannel.open(
        new InetSocketAddress("localhost", 8189));
     Scanner in = new Scanner(channel)) {
    while (in.hasNextLine()) {
        System.out.println(in.nextLine());
    }
} catch (IOException e) {
    // ClosedByInterruptException: 被 interrupt() 中断
    // AsynchronousCloseException: channel 被异步关闭
}

// 其他线程中中断:
clientThread.interrupt();  // channel.read() 立即抛异常
```

---

## 五、知识点关系图

```mermaid
graph TD
    S["17.2 实现服务器"] --> SS[ServerSocket]
    S --> MC[多客户端并发]
    S --> HC[半关闭]
    S --> NIO[可中断套接字 NIO]

    SS --> SS1["new ServerSocket(port) 监听端口"]
    SS --> SS2["accept() 阻塞等待 → 返回 Socket"]
    SS --> SS3["一个 ServerSocket 可接受多个客户端"]

    MC --> MC1["单线程（一次一个）"]
    MC --> MC2["传统多线程（Thread per connection）"]
    MC --> MC3["虚拟线程 ⭐（JDK 21+，推荐）"]

    HC --> HC1["shutdownOutput() / shutdownInput()"]
    HC --> HC2["单向通知，不完全关闭"]

    NIO --> NIO1["SocketChannel.open()"]
    NIO --> NIO2["interrupt() → ClosedByInterruptException"]
```

---

## 六、重点总结

### 6.1 必须掌握

| 知识点 | 重要程度 | 说明 |
|--------|---------|------|
| ServerSocket + accept | ⭐⭐⭐⭐⭐ | 服务器编程基础 |
| 虚拟线程并发服务器 | ⭐⭐⭐⭐⭐ | JDK 21+ 最佳实践 |
| NIO 可中断套接字 | ⭐⭐⭐⭐ | 优雅中断阻塞 I/O |
| 半关闭 | ⭐⭐⭐ | 了解概念即可 |

### 6.2 易错点

1. ❌ 混淆 `ServerSocket`（监听）和 `Socket`（通信）——accept 返回的是通信 Socket
2. ❌ 单线程服务器 accept 阻塞时无法处理新客户端——必须用多线程
3. ❌ 普通 Socket 的 `read()` 阻塞时 `interrupt()` 无效——需要 NIO Channel
4. ❌ 虚拟线程中不要使用 `synchronized` 和 native 方法（会 pin 到平台线程）
