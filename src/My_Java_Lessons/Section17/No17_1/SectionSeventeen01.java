package My_Java_Lessons.Section17.No17_1;

import java.io.*;
import java.net.*;
import java.util.Scanner;

/**
 * 第17章 Java网络编程 —— 17.1 连接到服务器
 *
 * 演示内容：
 *   17.1.1 InetAddress 类 —— DNS 解析、获取 IP 地址
 *   17.1.2 Socket 连接 —— 连接时间服务器获取标准时间
 *   17.1.3 套接字超时 —— setSoTimeout 控制读取超时
 *
 * @version JDK 26
 */
public class SectionSeventeen01 {

    public static void main(String[] args) throws Exception {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║        第17章 网络编程 —— 17.1 连接到服务器              ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println();

        demoInetAddress();
        demoSocketConnection();
        demoSocketTimeout();

        printSummary();
    }

    // =========================================================================
    // 17.1.1 InetAddress 类 —— DNS 解析
    // =========================================================================
    private static void demoInetAddress() throws Exception {
        System.out.println("═══════════════ 17.1.1 InetAddress 类 ═══════════════");
        System.out.println("InetAddress 封装 IP 地址，常用方法：");
        System.out.printf("  %-25s %s%n", "getByName(host)", "→ 解析域名得到 InetAddress");
        System.out.printf("  %-25s %s%n", "getAllByName(host)", "→ 获取所有 IP（负载均衡）");
        System.out.printf("  %-25s %s%n", "getLocalHost()", "→ 获取本机地址");
        System.out.printf("  %-25s %s%n", "getHostName()", "→ 获取主机名");
        System.out.printf("  %-25s %s%n", "getHostAddress()", "→ 获取 IP 字符串");
        System.out.println();

        // 1) 解析域名
        InetAddress addr = InetAddress.getByName("www.baidu.com");
        System.out.println("[1] 解析 www.baidu.com:");
        System.out.printf("    主机名: %s%n", addr.getHostName());
        System.out.printf("    IP地址: %s%n", addr.getHostAddress());
        System.out.printf("    可达性: %s%n", addr.isReachable(3000) ? "可达" : "不可达");
        System.out.println();

        // 2) 获取所有 IP（DNS 负载均衡时一个域名对应多个 IP）
        InetAddress[] allAddrs = InetAddress.getAllByName("www.baidu.com");
        System.out.println("[2] getAllByName() — 所有 IP 地址:");
        for (int i = 0; i < allAddrs.length; i++) {
            System.out.printf("    [%d] %s%n", i + 1, allAddrs[i].getHostAddress());
        }
        System.out.println();

        // 3) 获取本机信息
        InetAddress local = InetAddress.getLocalHost();
        System.out.println("[3] 本机信息:");
        System.out.printf("    主机名: %s%n", local.getHostName());
        System.out.printf("    IP地址: %s%n", local.getHostAddress());
        System.out.printf("    回环:   %s%n", local.isLoopbackAddress());
        System.out.println();
    }

    // =========================================================================
    // 17.1.2 Socket 连接 —— 连接 NIST 时间服务器
    // =========================================================================
    private static void demoSocketConnection() {
        System.out.println("═══════════ 17.1.2 Socket 连接时间服务器 ═══════════");
        System.out.println("Socket 连接到 time.nist.gov:13（Daytime 协议）");
        System.out.println();

        try (Socket socket = new Socket("time.nist.gov", 13);
             Scanner in = new Scanner(socket.getInputStream())) {

            System.out.println("[连接成功] 服务器响应:");
            while (in.hasNextLine()) {
                String line = in.nextLine();
                if (!line.isBlank()) {
                    System.out.println("    " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("[连接失败] " + e.getMessage());
            System.out.println("    可能原因：无网络连接、防火墙拦截、服务器不可用");
        }
        System.out.println();
    }

    // =========================================================================
    // 17.1.3 套接字超时
    // =========================================================================
    private static void demoSocketTimeout() {
        System.out.println("═══════════════ 17.1.3 套接字超时 ═══════════════");
        System.out.println("setSoTimeout(ms) 设置读取超时，超时抛出 SocketTimeoutException");
        System.out.println();

        // 演示1: 连接成功但读取超时
        System.out.println("[1] 连接时间服务器，设置极短超时（1ms）:");
        try {
            Socket socket = new Socket();
            socket.setSoTimeout(1);  // 1ms 超时
            socket.connect(new InetSocketAddress("time.nist.gov", 13), 5000);
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            try {
                reader.readLine();  // 几乎必然超时
            } catch (SocketTimeoutException e) {
                System.out.println("    ✓ SocketTimeoutException: 读取超时（1ms 太短）");
            }
            socket.close();
        } catch (IOException e) {
            System.out.println("    [连接失败] " + e.getMessage());
        }
        System.out.println();

        // 演示2: 连接超时
        System.out.println("[2] 连接不可达地址，设置 connectTimeout=1000ms:");
        try {
            Socket socket = new Socket();
            socket.connect(new InetSocketAddress("192.0.2.1", 80), 1000);
            socket.close();
            System.out.println("    [意外] 连接成功");
        } catch (SocketTimeoutException e) {
            System.out.println("    ✓ SocketTimeoutException: 连接超时");
        } catch (IOException e) {
            System.out.println("    ✓ IOException: " + e.getClass().getSimpleName());
        }
        System.out.println();

        System.out.println("  💡 connectTimeout 和 soTimeout 是两个不同的超时:");
        System.out.println("    connectTimeout — 建立 TCP 连接的超时（Socket.connect 参数）");
        System.out.println("    soTimeout      — 已连接后 read() 的超时（setSoTimeout 设置）");
        System.out.println();
    }

    // =========================================================================
    // 小结
    // =========================================================================
    private static void printSummary() {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                       本章小结                          ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println("  1. InetAddress — DNS 解析，getByName/getAllByName/getLocalHost");
        System.out.println("  2. Socket      — TCP 客户端，getInputStream/getOutputStream");
        System.out.println("  3. ServerSocket— TCP 服务器，accept() 阻塞等待连接");
        System.out.println("  4. 超时控制    — connectTimeout（连接）+ soTimeout（读取）");
        System.out.println("  5. 虚拟线程    — JDK 21+ 推荐 newVirtualThreadPerTaskExecutor()");
        System.out.println("  6. HttpClient  — JDK 11+ 现代 HTTP API，替代 URLConnection");
        System.out.println();
    }
}
