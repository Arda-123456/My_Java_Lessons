package Section17.No17_3;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * URLConnection 演示 —— HTTP GET 请求、读取响应头和响应体
 *
 * 注意: 此类名与 java.net.URLConnection 同名，使用时需全限定名引用 java.net.URLConnection
 */
public class URLConnection {
    public static void main(String[] args) throws Exception {
        System.out.println("══════ URLConnection 演示 ══════");

        java.net.URL url = new URI("https://httpbin.org/headers").toURL();
        java.net.URLConnection conn = url.openConnection();
        conn.setConnectTimeout(10000);
        conn.setReadTimeout(10000);
        conn.setRequestProperty("User-Agent", "Java Demo");
        conn.connect();

        // 响应头
        System.out.println("[响应头]");
        Map<String, List<String>> headers = conn.getHeaderFields();
        for (Map.Entry<String, List<String>> e : headers.entrySet())
            System.out.printf("  %s: %s%n",
                    e.getKey() == null ? "Status" : e.getKey(),
                    String.join(", ", e.getValue()));

        // 响应体
        System.out.println("[响应体]");
        try (Scanner in = new Scanner(conn.getInputStream(), StandardCharsets.UTF_8)) {
            while (in.hasNextLine()) System.out.println("  " + in.nextLine());
        }
    }
}
