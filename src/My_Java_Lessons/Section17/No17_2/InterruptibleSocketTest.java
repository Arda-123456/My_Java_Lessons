package My_Java_Lessons.Section17.No17_2;

import java.io.*;
import java.net.*;
import java.nio.channels.SocketChannel;
import java.util.Scanner;

/**
 * 可中断套接字演示 —— NIO SocketChannel vs 普通 Socket
 *
 * 普通 Socket: read() 阻塞时 thread.interrupt() 无效
 * NIO Channel: read() 阻塞时 thread.interrupt() 抛出 ClosedByInterruptException
 */
public class InterruptibleSocketTest {
    public static void main(String[] args) throws Exception {
        System.out.println("══════ 可中断套接字对比 ══════");

        // 启动慢速服务器
        Thread server = Thread.ofVirtual().start(() -> {
            try (ServerSocket ss = new ServerSocket(17303);
                 Socket client = ss.accept();
                 PrintWriter out = new PrintWriter(client.getOutputStream(), true)) {
                out.println("Line 1");
                Thread.sleep(500);
                out.println("Line 2");
                Thread.sleep(10000); // 模拟挂起
            } catch (Exception e) { /* ignore */ }
        });

        Thread.sleep(100);

        // NIO Channel 客户端（可中断）
        Thread nioClient = Thread.ofPlatform().start(() -> {
            try (SocketChannel ch = SocketChannel.open(
                    new InetSocketAddress("localhost", 17303));
                 Scanner in = new Scanner(ch)) {
                while (in.hasNextLine()) System.out.println("  NIO: " + in.nextLine());
            } catch (IOException e) {
                System.out.println("  NIO 被中断: " + e.getClass().getSimpleName());
            }
        });

        Thread.sleep(800);
        nioClient.interrupt();
        nioClient.join(2000);
        server.interrupt();
    }
}
