package My_Java_Lessons.Section17.No17_3;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * HTTP POST 请求演示 —— 提交表单数据
 */
public class PostTest {
    public static void main(String[] args) throws Exception {
        System.out.println("══════ HTTP POST 请求 ══════");

        // 构造表单数据
        String formData = "name=" + URLEncoder.encode("Java学生", StandardCharsets.UTF_8)
                + "&course=" + URLEncoder.encode("网络编程", StandardCharsets.UTF_8);
        System.out.printf("表单: %s%n%n", formData);

        java.net.URL url = new URI("https://httpbin.org/post").toURL();
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setDoOutput(true);
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
        conn.setConnectTimeout(10000);
        conn.setReadTimeout(10000);

        try (PrintWriter out = new PrintWriter(conn.getOutputStream())) {
            out.print(formData);
        }

        System.out.printf("HTTP %d %s%n", conn.getResponseCode(), conn.getResponseMessage());
        try (Scanner in = new Scanner(conn.getInputStream(), StandardCharsets.UTF_8)) {
            while (in.hasNextLine()) System.out.println("  " + in.nextLine());
        }
    }
}
