# Section 17.1 知识点总结 - 连接到服务器

## 📚 目录结构

```
No17_1/
├── SectionSeventeen01.java   # DNS + Socket + 超时演示
├── InetAddressTest.java      # InetAddress 独立演示
├── SocketTest.java           # Socket 客户端独立演示
└── telenet.ps1               # telnet 命令行 + PowerShell 替代方案
```

---

## 一、telnet —— 网络协议调试工具

**教材原话**：
> telnet 是一种用于网络编程的非常强大的工具，可以在命令 shell 中输入 telnet 来启动它。

### 1.1 基本用法

```bash
# 连接时间服务器（Daytime 协议）
telnet time.nist.gov 13

# 连接 Web 服务器（HTTP）
telnet www.example.com 80
# 然后手动输入：GET / HTTP/1.1（回车）Host: www.example.com（回车两次）
```

### 1.2 Windows 启用 telnet

Windows 默认不安装 telnet 客户端，需手动启用：

```powershell
# 管理员权限
dism /online /Enable-Feature /FeatureName:TelnetClient
```

> 💡 PowerShell 可用 `Test-NetConnection -ComputerName host -Port port` 替代 telnet 的连通性测试功能。

---

## 二、Socket 类 —— TCP 客户端

**教材原话**：
> Socket 类实现了客户端套接字。套接字是两台机器之间通信的端点。

### 2.1 核心概念

```mermaid
graph LR
    subgraph Client
        S[Socket<br/>随机端口]
    end
    subgraph Server
        SS[ServerSocket<br/>监听端口]
    end
    S -- "new Socket(host, port)<br/>TCP 三次握手" --> SS
    SS -- "accept() 返回通信 Socket" --> S
    S <-->|"双向字节流<br/>InputStream / OutputStream"| SS
```

### 2.2 构造方法

| 方法 | 说明 |
|------|------|
| `new Socket(host, port)` | 连接指定主机的端口（阻塞直到连接建立） |
| `new Socket()` | 创建未连接的 Socket，后续手动 `connect()` |

### 2.3 基本用法

```java
// 连接时间服务器，读取数据
try (Socket socket = new Socket("time.nist.gov", 13);
     Scanner in = new Scanner(socket.getInputStream())) {
    while (in.hasNextLine()) {
        System.out.println(in.nextLine());
    }
}
// try-with-resources 自动关闭 socket
```

### 2.4 输入输出流

| 方法 | 返回类型 | 说明 |
|------|---------|------|
| `getInputStream()` | InputStream | 从服务器读取数据 |
| `getOutputStream()` | OutputStream | 向服务器发送数据 |

---

## 三、套接字超时

**教材原话**：
> 套接字超时是指在指定的时间内没有接收到数据，就会抛出一个 SocketTimeoutException 异常。

### 3.1 两种超时

| 超时类型 | 设置方式 | 含义 |
|---------|---------|------|
| **connectTimeout** | `socket.connect(addr, timeout)` | 建立 TCP 连接的超时 |
| **soTimeout** | `socket.setSoTimeout(ms)` | 已连接后 `read()` 阻塞的超时 |

### 3.2 代码示例

```java
Socket socket = new Socket();

// connectTimeout: 5 秒内建立连接
socket.connect(new InetSocketAddress("host", 80), 5000);

// soTimeout: 10 秒内读取到数据
socket.setSoTimeout(10000);

try (BufferedReader reader = new BufferedReader(
        new InputStreamReader(socket.getInputStream()))) {
    reader.readLine();  // 超时抛 SocketTimeoutException
}
```

> ⚠️ `Scanner.nextLine()` 会吞掉 `SocketTimeoutException`，改用 `BufferedReader.readLine()` 能正确捕获。

---

## 四、InetAddress 类 —— DNS 解析

**教材原话**：
> InetAddress 类用于表示因特网地址，它封装了 IP 地址和主机名。

### 4.1 常用方法

| 方法 | 返回值 | 说明 |
|------|--------|------|
| `getByName(host)` | InetAddress | 解析域名得到第一个 IP |
| `getAllByName(host)` | InetAddress[] | 获取所有 IP（负载均衡） |
| `getLocalHost()` | InetAddress | 获取本机地址 |
| `getLoopbackAddress()` | InetAddress | 获取回环地址 127.0.0.1 |

### 4.2 实例方法

| 方法 | 返回值 | 说明 |
|------|--------|------|
| `getHostName()` | String | 获取主机名 |
| `getHostAddress()` | String | 获取 IP 字符串 |
| `isReachable(timeout)` | boolean | 测试是否可达 |
| `isLoopbackAddress()` | boolean | 是否是回环地址 |

### 4.3 代码示例

```java
// DNS 解析
InetAddress addr = InetAddress.getByName("www.baidu.com");
System.out.println(addr.getHostAddress());  // 111.45.11.5

// 获取所有 IP（一个域名可能有多个 IP）
InetAddress[] all = InetAddress.getAllByName("www.baidu.com");
for (InetAddress a : all) System.out.println(a.getHostAddress());

// 本机信息
InetAddress local = InetAddress.getLocalHost();
System.out.println(local.getHostName());     // DESKTOP-xxx
System.out.println(local.getHostAddress());  // 192.168.1.x
```

---

## 五、知识点关系图

```mermaid
graph TD
    S["17.1 连接到服务器"] --> T[telnet]
    S --> SK[Socket 客户端]
    S --> TM[超时控制]
    S --> IA[InetAddress DNS]

    T --> T1[调试工具，查看原始协议数据]
    T --> T2[Windows 需手动启用]

    SK --> SK1["new Socket(host, port) 建立 TCP 连接"]
    SK --> SK2["getInputStream() / getOutputStream()"]
    SK --> SK3["try-with-resources 自动关闭"]

    TM --> TM1["connectTimeout（连接超时）"]
    TM --> TM2["soTimeout（读取超时）"]

    IA --> IA1["getByName / getAllByName / getLocalHost"]
    IA --> IA2["getHostName / getHostAddress / isReachable"]
```

---

## 六、重点总结

### 6.1 必须掌握

| 知识点 | 重要程度 | 说明 |
|--------|---------|------|
| Socket 创建和数据收发 | ⭐⭐⭐⭐⭐ | 网络编程基础 |
| InetAddress DNS 解析 | ⭐⭐⭐⭐ | 常用工具类 |
| 两种超时的区别 | ⭐⭐⭐⭐ | 面试常见 |
| try-with-resources 关闭 | ⭐⭐⭐⭐ | 防止资源泄漏 |

### 6.2 易错点

1. ❌ `Scanner` 包装 Socket 流时会吞掉 `SocketTimeoutException`，超时场景用 `BufferedReader`
2. ❌ 忘记关闭 Socket → 连接泄漏
3. ❌ connectTimeout 和 soTimeout 混淆（前者是连接阶段，后者是读取阶段）
4. ❌ `new Socket(host, port)` 构造器会阻塞直到连接建立，网络不可达时长时间卡住
