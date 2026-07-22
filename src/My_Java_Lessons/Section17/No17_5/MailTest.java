package My_Java_Lessons.Section17.No17_5;

import java.io.*;
import java.net.*;
import java.util.Scanner;

/**
 * 邮件发送演示 —— SMTP 协议底层交互
 *
 * 本演示尝试连接 localhost:25（SMTP 端口）。
 * 大多数开发环境没有本地 MTA，会显示"连接失败"，这是正常的。
 *
 * 实际开发使用 JavaMail API (jakarta.mail):
 *   Maven: com.sun.mail:jakarta.mail:2.0.1
 */
public class MailTest {
    public static void main(String[] args) {
        System.out.println("══════ SMTP 协议演示 ══════");
        System.out.println("尝试连接 localhost:25 ...");

        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress("localhost", 25), 2000);
            socket.setSoTimeout(5000);
            Scanner in = new Scanner(socket.getInputStream());
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            // 读取欢迎消息
            System.out.println("S: " + in.nextLine());
            out.println("HELO localhost");
            System.out.println("C: HELO localhost");
            System.out.println("S: " + in.nextLine());
            out.println("QUIT");
            System.out.println("C: QUIT");
            System.out.println("S: " + in.nextLine());
            System.out.println("✓ 本地邮件服务器可用");
        } catch (ConnectException e) {
            System.out.println("[跳过] 无本地邮件服务器（localhost:25）");
            System.out.println("这是正常的。实际开发用 JavaMail + SMTP 服务器。");
        } catch (IOException e) {
            System.out.println("[错误] " + e.getMessage());
        }
    }
}
