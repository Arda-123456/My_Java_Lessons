package My_Java_Lessons.Section17.No17_2;

import java.io.*;
import java.net.*;
import java.util.Scanner;

/**
 * Echo 服务器（单线程）—— 监听端口，回显客户端消息
 * 运行: javac -d bin src/My_Java_Lessons.Section17/No17_2/EchoServer.java
 *       java -cp bin My_Java_Lessons.Section17.EchoServer
 * 测试: telnet localhost 17301
 */
public class EchoServer {
    public static void main(String[] args) throws Exception {
        int port = 17301;
        System.out.printf("Echo 服务器启动于端口 %d%n", port);

        try (ServerSocket server = new ServerSocket(port);
             Socket client = server.accept()) {
            System.out.printf("客户端已连接: %s%n", client.getInetAddress());

            try (var in = new Scanner(client.getInputStream());
                 var out = new PrintWriter(client.getOutputStream(), true)) {
                out.println("Hello! 输入 BYE 退出。");
                while (in.hasNextLine()) {
                    String line = in.nextLine();
                    out.println("Echo: " + line);
                    if ("BYE".equals(line.strip())) break;
                }
            }
        }
        System.out.println("服务器关闭");
    }
}
