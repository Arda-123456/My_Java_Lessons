package My_Java_Lessons.Section17.No17_2;

import java.io.*;
import java.net.*;
import java.nio.channels.SocketChannel;
import java.util.Scanner;
import java.util.concurrent.*;

/**
 * 第17章 Java网络编程 —— 17.2 实现服务器
 *
 * 演示内容：
 *   17.2.1 ServerSocket + 单客户端 Echo 服务器
 *   17.2.2 多线程服务器（虚拟线程）+ 多客户端并发
 *   17.2.4 可中断套接字（NIO SocketChannel）
 *
 * @version JDK 26
 */
public class SectionSeventeen02 {

    private static final int ECHO_PORT = 17201;
    private static final int NIO_PORT = 17202;

    public static void main(String[] args) throws Exception {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║        第17章 网络编程 —— 17.2 实现服务器                ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println();

        demoEchoServer();
        demoMultiThreadServer();
        demoInterruptibleSocket();
    }

    // =========================================================================
    // 17.2.1 ServerSocket —— 单客户端 Echo 服务器
    // =========================================================================
    private static void demoEchoServer() throws Exception {
        System.out.println("═══════════ 17.2.1 Echo 服务器（单客户端）═══════════");
        System.out.printf("服务器监听 localhost:%d，客户端连接后回显消息%n", ECHO_PORT);
        System.out.println();

        // 后台启动服务器
        Thread serverThread = Thread.ofVirtual().start(() -> {
            try (ServerSocket server = new ServerSocket(ECHO_PORT);
                 Socket client = server.accept();
                 PrintWriter out = new PrintWriter(client.getOutputStream(), true);
                 Scanner in = new Scanner(client.getInputStream())) {

                out.println("Hello! 输入 BYE 退出。");
                while (in.hasNextLine()) {
                    String line = in.nextLine();
                    out.println("Echo: " + line);
                    if ("BYE".equals(line.strip())) break;
                }
            } catch (IOException e) { /* 服务器关闭 */ }
        });

        Thread.sleep(100); // 等待服务器就绪

        // 客户端连接
        try (Socket socket = new Socket("localhost", ECHO_PORT);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             Scanner in = new Scanner(socket.getInputStream())) {

            System.out.println("[客户端] 收到: " + in.nextLine());  // Hello!

            String[] messages = {"Hello Server", "Java Network Programming", "BYE"};
            for (String msg : messages) {
                out.println(msg);
                String response = in.nextLine();
                System.out.printf("[客户端] 发送: %-30s → %s%n", msg, response);
            }
        }

        serverThread.join(2000);
        System.out.println();
    }

    // =========================================================================
    // 17.2.2 多线程服务器（虚拟线程）
    // =========================================================================
    private static void demoMultiThreadServer() throws Exception {
        System.out.println("═══════ 17.2.2 多线程服务器（虚拟线程并发）═══════");
        System.out.printf("服务器监听 localhost:%d，3 个客户端同时连接%n", ECHO_PORT + 1);
        System.out.println();

        int port = ECHO_PORT + 1;
        ExecutorService pool = Executors.newVirtualThreadPerTaskExecutor();

        // 启动多线程服务器
        Thread serverThread = Thread.ofVirtual().start(() -> {
            try (ServerSocket server = new ServerSocket(port)) {
                while (!Thread.currentThread().isInterrupted()) {
                    Socket incoming = server.accept();
                    pool.submit(() -> handleClient(incoming));
                }
            } catch (IOException e) { /* 服务器关闭 */ }
        });

        Thread.sleep(100);

        // 3 个客户端并发连接
        Thread[] clients = new Thread[3];
        for (int i = 0; i < 3; i++) {
            final int clientId = i + 1;
            clients[i] = Thread.ofVirtual().start(() -> {
                try (Socket socket = new Socket("localhost", port);
                     PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                     Scanner in = new Scanner(socket.getInputStream())) {

                    in.nextLine(); // 读取 Hello
                    String msg = "消息来自客户端" + clientId;
                    out.println(msg);
                    String response = in.nextLine();
                    System.out.printf("  [客户端%d] %s → %s%n", clientId, msg, response);
                    out.println("BYE");
                } catch (IOException e) {
                    System.out.printf("  [客户端%d] 错误: %s%n", clientId, e.getMessage());
                }
            });
            Thread.sleep(50); // 错开连接
        }

        for (Thread t : clients) t.join(3000);
        Thread.sleep(200);

        serverThread.interrupt();
        pool.shutdown();
        System.out.println();
    }

    /** 处理单个客户端连接 */
    private static void handleClient(Socket incoming) {
        try (var in = new Scanner(incoming.getInputStream());
             var out = new PrintWriter(incoming.getOutputStream(), true)) {
            out.println("Hello! 输入 BYE 退出。");
            while (in.hasNextLine()) {
                String line = in.nextLine();
                out.println("Echo: " + line);
                if ("BYE".equals(line.strip())) break;
            }
        } catch (IOException e) { /* 客户端断开 */ }
    }

    // =========================================================================
    // 17.2.4 可中断套接字（NIO SocketChannel）
    // =========================================================================
    private static void demoInterruptibleSocket() throws Exception {
        System.out.println("═══════ 17.2.4 可中断套接字（NIO SocketChannel）═══════");
        System.out.println("普通 Socket: read() 阻塞时 thread.interrupt() 无效");
        System.out.println("NIO Channel: read() 阻塞时 thread.interrupt() 抛出 ClosedByInterruptException");
        System.out.println();

        // 启动模拟服务器（发送几条数据后挂起）
        Thread serverThread = Thread.ofVirtual().start(() -> {
            try (ServerSocket server = new ServerSocket(NIO_PORT);
                 Socket client = server.accept();
                 PrintWriter out = new PrintWriter(client.getOutputStream(), true)) {
                for (int i = 1; i <= 3; i++) {
                    out.println("Message " + i);
                    Thread.sleep(100);
                }
                Thread.sleep(10000); // 模拟服务器挂起
            } catch (Exception e) { /* ignore */ }
        });

        Thread.sleep(100);

        // NIO Channel 客户端（可中断）
        Thread clientThread = Thread.ofPlatform().start(() -> {
            try (SocketChannel channel = SocketChannel.open(
                    new InetSocketAddress("localhost", NIO_PORT));
                 Scanner in = new Scanner(channel)) {

                System.out.println("[NIO客户端] 已连接，等待数据...");
                while (in.hasNextLine()) {
                    String line = in.nextLine();
                    System.out.println("  收到: " + line);
                }
            } catch (IOException e) {
                System.out.println("  [NIO客户端] 被中断: " + e.getClass().getSimpleName());
            }
        });

        Thread.sleep(500);  // 让客户端接收几条数据
        System.out.println("[主线程] 发送 interrupt()...");
        clientThread.interrupt();

        clientThread.join(3000);
        serverThread.interrupt();
        System.out.println();

        System.out.println("  💡 对比总结:");
        System.out.println("    Socket.read()    → 阻塞中 interrupt() 只设置标志位，不会抛异常");
        System.out.println("    Channel.read()   → 阻塞中 interrupt() 抛 ClosedByInterruptException");
        System.out.println("    推荐: 使用 NIO Channel 实现可优雅中断的网络 I/O");
        System.out.println();
    }
}
