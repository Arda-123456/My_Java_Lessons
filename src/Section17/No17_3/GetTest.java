package Section17.No17_3;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * HTTP GET 请求演示 —— 使用 URLConnection 获取网页内容
 */
public class GetTest {
    public static void main(String[] args) throws Exception {
        System.out.println("══════ HTTP GET 请求 ══════");

        java.net.URL url = new URI("https://httpbin.org/get?name=Java&version=26").toURL();
        java.net.URLConnection conn = url.openConnection();
        conn.setConnectTimeout(10000);
        conn.setReadTimeout(10000);
        conn.connect();

        System.out.printf("URL:  %s%n", conn.getURL());
        System.out.printf("类型: %s%n", conn.getContentType());
        System.out.printf("长度: %d%n", conn.getContentLength());
        System.out.println("[响应体]");
        try (Scanner in = new Scanner(conn.getInputStream(), StandardCharsets.UTF_8)) {
            while (in.hasNextLine()) System.out.println("  " + in.nextLine());
        }
    }
}
