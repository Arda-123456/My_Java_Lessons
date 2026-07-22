package My_Java_Lessons.Section17.No17_2;

import java.io.*;
import java.net.*;
import java.util.Scanner;
import java.util.concurrent.*;

/**
 * 多线程 Echo 服务器（虚拟线程）—— 支持并发客户端
 * 运行: javac -d bin src/My_Java_Lessons.Section17/No17_2/ThreadEchoServer.java
 *       java -cp bin My_Java_Lessons.Section17.ThreadEchoServer
 * 测试: 多个 telnet localhost 17302
 */
public class ThreadEchoServer {
    public static void main(String[] args) throws Exception {
        int port = 17302;
        ExecutorService pool = Executors.newVirtualThreadPerTaskExecutor();

        System.out.printf("多线程 Echo 服务器启动于端口 %d（虚拟线程）%n", port);
        System.out.println("按 Ctrl+C 停止");

        try (ServerSocket server = new ServerSocket(port)) {
            int counter = 0;
            while (true) {
                Socket incoming = server.accept();
                counter++;
                final int id = counter;
                System.out.printf("客户端 #%d 连接: %s%n", id, incoming.getInetAddress());
                pool.submit(() -> handleClient(incoming, id));
            }
        }
    }

    private static void handleClient(Socket incoming, int id) {
        try (var in = new Scanner(incoming.getInputStream());
             var out = new PrintWriter(incoming.getOutputStream(), true)) {
            out.printf("Hello! 你是客户端 #%d。输入 BYE 退出。%n", id);
            while (in.hasNextLine()) {
                String line = in.nextLine();
                out.println("Echo: " + line);
                if ("BYE".equals(line.strip())) break;
            }
        } catch (IOException e) { /* 客户端断开 */ }
        System.out.printf("客户端 #%d 断开%n", id);
    }
}
