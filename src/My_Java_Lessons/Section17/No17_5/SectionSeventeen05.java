package My_Java_Lessons.Section17.No17_5;

import java.io.*;
import java.net.*;
import java.util.Scanner;

/**
 * 第17章 Java网络编程 —— 17.5 发送 E-mail
 *
 * 演示内容：
 *   SMTP 协议原理 —— 用原始 Socket 演示 SMTP 对话过程
 *
 * 实际开发中使用 JavaMail API（javax.mail / jakarta.mail）:
 *   Maven: com.sun.mail:jakarta.mail:2.0.1
 *   通过 Session、MimeMessage、Transport 发送邮件
 *
 * 本节用 Socket 直连 SMTP 端口，展示底层协议交互过程。
 * 需要本地运行 Postfix/Sendmail 等 MTA 才能实际发送。
 *
 * @version JDK 26
 */
public class SectionSeventeen05 {

    public static void main(String[] args) throws Exception {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║        第17章 网络编程 —— 17.5 发送 E-mail               ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println();

        demoSMTPProtocol();
    }

    // =========================================================================
    // 17.5 SMTP 协议原理（Socket 直连演示）
    // =========================================================================
    private static void demoSMTPProtocol() {
        System.out.println("═══════════════ 17.5 SMTP 协议原理 ═══════════════");
        System.out.println("SMTP（Simple Mail Transfer Protocol）在 TCP 25 端口工作。");
        System.out.println("下面是完整的 SMTP 对话过程（尝试连接 localhost:25）：");
        System.out.println();

        // 模拟 SMTP 对话流程（即使没有邮件服务器也展示协议格式）
        System.out.println("[SMTP 协议对话]");
        System.out.println("  S: 220 mail.example.com ESMTP Postfix");
        System.out.println("  C: HELO client.example.com");
        System.out.println("  S: 250 mail.example.com Hello");
        System.out.println("  C: MAIL FROM:<sender@example.com>");
        System.out.println("  S: 250 2.1.0 Ok");
        System.out.println("  C: RCPT TO:<recipient@example.com>");
        System.out.println("  S: 250 2.1.5 Ok");
        System.out.println("  C: DATA");
        System.out.println("  S: 354 End data with <CR><LF>.<CR><LF>");
        System.out.println("  C: From: sender@example.com");
        System.out.println("  C: To: recipient@example.com");
        System.out.println("  C: Subject: Test Email");
        System.out.println("  C: ");
        System.out.println("  C: Hello, this is a test email!");
        System.out.println("  C: .");
        System.out.println("  S: 250 2.0.0 Ok: queued");
        System.out.println("  C: QUIT");
        System.out.println("  S: 221 2.0.0 Bye");
        System.out.println();

        // 尝试连接 SMTP 服务器（需要本地邮件服务器）
        System.out.println("[尝试连接 localhost:25]");
        try (Socket socket = new Socket();
             Scanner in = new Scanner(socket.getInputStream())) {

            socket.connect(new InetSocketAddress("localhost", 25), 2000);
            socket.setSoTimeout(5000);

            // 读取服务器欢迎消息
            while (in.hasNextLine()) {
                String line = in.nextLine();
                System.out.println("  S: " + line);
                if (line.startsWith("220")) break;
            }

            // 发送 HELO
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            out.println("HELO localhost");
            System.out.println("  C: HELO localhost");
            while (in.hasNextLine()) {
                String line = in.nextLine();
                System.out.println("  S: " + line);
                if (line.startsWith("250")) break;
            }

            // 发送 QUIT
            out.println("QUIT");
            System.out.println("  C: QUIT");
            if (in.hasNextLine()) {
                System.out.println("  S: " + in.nextLine());
            }

            System.out.println("  ✓ 成功连接本地邮件服务器");
        } catch (ConnectException e) {
            System.out.println("  [跳过] localhost:25 无邮件服务器");
            System.out.println("  这是正常的 — 大多数开发环境不运行本地 MTA");
        } catch (SocketTimeoutException e) {
            System.out.println("  [超时] 连接 localhost:25 超时");
        } catch (IOException e) {
            System.out.println("  [错误] " + e.getMessage());
        }
        System.out.println();

        // JavaMail API 示例代码（注释形式）
        System.out.println("[JavaMail API 用法（实际开发推荐）]");
        System.out.println("  Maven 依赖: com.sun.mail:jakarta.mail:2.0.1");
        System.out.println();
        System.out.println("  Properties props = new Properties();");
        System.out.println("  props.put(\"mail.smtp.host\", \"smtp.gmail.com\");");
        System.out.println("  props.put(\"mail.smtp.port\", \"587\");");
        System.out.println("  props.put(\"mail.smtp.auth\", \"true\");");
        System.out.println("  props.put(\"mail.smtp.starttls.enable\", \"true\");");
        System.out.println();
        System.out.println("  Session session = Session.getInstance(props,");
        System.out.println("      new Authenticator() {");
        System.out.println("          protected PasswordAuthentication getPasswordAuthentication() {");
        System.out.println("              return new PasswordAuthentication(\"user\", \"app-password\");");
        System.out.println("          }");
        System.out.println("      });");
        System.out.println();
        System.out.println("  MimeMessage msg = new MimeMessage(session);");
        System.out.println("  msg.setFrom(new InternetAddress(\"sender@gmail.com\"));");
        System.out.println("  msg.setRecipient(Message.RecipientType.TO,");
        System.out.println("      new InternetAddress(\"recipient@example.com\"));");
        System.out.println("  msg.setSubject(\"Test Email\");");
        System.out.println("  msg.setText(\"Hello from JavaMail!\");");
        System.out.println("  Transport.send(msg);");
        System.out.println();

        System.out.println("  💡 实际开发:");
        System.out.println("    1. Spring 项目用 JavaMailSender（自动配置 SMTP）");
        System.out.println("    2. Gmail 需要应用专用密码（非登录密码）");
        System.out.println("    3. 常用 SMTP: Gmail(587), QQ(465), 163(465)");
        System.out.println();
    }
}
