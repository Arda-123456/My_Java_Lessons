package My_Java_Lessons.Section17.No17_3;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * 第17章 Java网络编程 —— 17.3 获取 Web 数据
 *
 * 演示内容：
 *   17.3.1 URL/URI 解析 —— 解析各组成部分、相对路径解析
 *   17.3.2 URLConnection —— HTTP GET 请求、读取响应头和内容
 *   17.3.3 POST 请求 —— 提交表单数据
 *
 * @version JDK 26
 */
public class SectionSeventeen03 {

    public static void main(String[] args) throws Exception {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║        第17章 网络编程 —— 17.3 获取 Web 数据             ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println();

        demoURIParsing();
        demoURLConnection();
        demoPostRequest();
    }

    // =========================================================================
    // 17.3.1 URL / URI 解析
    // =========================================================================
    private static void demoURIParsing() throws Exception {
        System.out.println("═══════════════ 17.3.1 URL / URI 解析 ═══════════════");

        // URI 各部分解析
        URI uri = new URI("https://www.example.com:8080/api/users?page=1&size=10#section2");
        System.out.println("[URI 解析] " + uri);
        System.out.printf("  %-12s %s%n", "scheme:", uri.getScheme());
        System.out.printf("  %-12s %s%n", "host:", uri.getHost());
        System.out.printf("  %-12s %d%n", "port:", uri.getPort());
        System.out.printf("  %-12s %s%n", "path:", uri.getPath());
        System.out.printf("  %-12s %s%n", "query:", uri.getQuery());
        System.out.printf("  %-12s %s%n", "fragment:", uri.getFragment());
        System.out.println();

        // 相对路径解析
        URI base = new URI("https://www.example.com/docs/chapter1/");
        URI relative = new URI("../chapter2/index.html");
        URI resolved = base.resolve(relative);
        System.out.println("[相对路径解析]");
        System.out.printf("  base:     %s%n", base);
        System.out.printf("  relative: %s%n", relative);
        System.out.printf("  resolved: %s%n", resolved);
        System.out.println();

        // 相对化（base 路径必须是 target 路径的前缀才能产生相对路径）
        URI base2 = new URI("https://www.example.com/docs/");
        URI target = new URI("https://www.example.com/docs/chapter2/page.html");
        URI relativized = base2.relativize(target);
        System.out.println("[相对化]");
        System.out.printf("  base:        %s%n", base2);
        System.out.printf("  target:      %s%n", target);
        System.out.printf("  relativized: %s%n", relativized);
        System.out.println();

        // URI → URL 转换
        URL url = resolved.toURL();
        System.out.println("[URI → URL]");
        System.out.printf("  url.toString(): %s%n", url);
        System.out.printf("  getProtocol():  %s%n", url.getProtocol());
        System.out.printf("  getAuthority(): %s%n", url.getAuthority());
        System.out.printf("  getFile():      %s%n", url.getFile());
        System.out.println();
    }

    // =========================================================================
    // 17.3.2 URLConnection —— HTTP GET 请求
    // =========================================================================
    private static void demoURLConnection() throws Exception {
        System.out.println("═══════════ 17.3.2 URLConnection (GET) ═══════════");

        try {
            java.net.URL url = new URI("https://jsonplaceholder.typicode.com/users/1").toURL();
            java.net.URLConnection conn = url.openConnection();
            conn.setConnectTimeout(15000);
            conn.setReadTimeout(15000);

            // 设置请求头
            conn.setRequestProperty("User-Agent", "Java/My_Java_Lessons.Section17 Demo");
            conn.setRequestProperty("Accept", "application/json");

            conn.connect();

            // 读取响应头
            System.out.println("[响应头]");
            Map<String, List<String>> headers = conn.getHeaderFields();
            int count = 0;
            for (Map.Entry<String, List<String>> entry : headers.entrySet()) {
                if (count++ >= 8) {
                    System.out.println("    ...");
                    break;
                }
                System.out.printf("    %s: %s%n",
                        entry.getKey() == null ? "Status" : entry.getKey(),
                        String.join(", ", entry.getValue()));
            }
            System.out.println();

            // 便捷方法
            System.out.println("[便捷方法]");
            System.out.printf("  Content-Type:   %s%n", conn.getContentType());
            System.out.printf("  Content-Length: %d%n", conn.getContentLength());
            System.out.printf("  Date:           %d%n", conn.getDate());
            System.out.println();

            // 读取内容
            System.out.println("[响应内容（前15行）]");
            try (Scanner in = new Scanner(conn.getInputStream(), StandardCharsets.UTF_8)) {
                int lineNum = 0;
                while (in.hasNextLine() && lineNum < 15) {
                    System.out.println("    " + in.nextLine());
                    lineNum++;
                }
                if (in.hasNextLine()) System.out.println("    ...");
            }
        } catch (java.net.SocketTimeoutException e) {
            System.out.println("[超时] 网络请求超时，跳过此演示");
        } catch (IOException e) {
            System.out.println("[错误] " + e.getMessage());
        }
        System.out.println();
    }

    // =========================================================================
    // 17.3.3 POST 请求 —— 提交表单数据
    // =========================================================================
    private static void demoPostRequest() throws Exception {
        System.out.println("═══════════ 17.3.3 POST 请求（表单提交）═══════════");

        // 构造表单参数
        Map<String, String> params = new LinkedHashMap<>();
        params.put("name", "Java Student");
        params.put("language", "Java");
        params.put("level", "intermediate");

        // URL 编码
        StringBuilder formData = new StringBuilder();
        boolean first = true;
        for (Map.Entry<String, String> e : params.entrySet()) {
            if (!first) formData.append("&");
            formData.append(URLEncoder.encode(e.getKey(), StandardCharsets.UTF_8));
            formData.append("=");
            formData.append(URLEncoder.encode(e.getValue(), StandardCharsets.UTF_8));
            first = false;
        }
        System.out.println("[编码后的表单数据] " + formData);
        System.out.println();

        // 发送 POST 请求
        java.net.URL url = new URI("https://jsonplaceholder.typicode.com/posts").toURL();
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setDoOutput(true);
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
        conn.setConnectTimeout(15000);
        conn.setReadTimeout(15000);

        // 写入表单数据
        try (PrintWriter out = new PrintWriter(conn.getOutputStream())) {
            out.print(formData.toString());
        }

        // 读取响应
        int statusCode = conn.getResponseCode();
        System.out.printf("[响应] HTTP %d %s%n", statusCode, conn.getResponseMessage());

        try (Scanner in = new Scanner(conn.getInputStream(), StandardCharsets.UTF_8)) {
            StringBuilder body = new StringBuilder();
            while (in.hasNextLine()) body.append(in.nextLine()).append("\n");
            System.out.println("[响应体（前200字符）]");
            System.out.println("    " + body.substring(0, Math.min(200, body.length())));
        } catch (IOException e) {
            System.out.println("[错误] " + e.getMessage());
        }
        System.out.println();

        System.out.println("  💡 GET vs POST:");
        System.out.println("    GET  — 参数在 URL 中，有长度限制，幂等（刷新安全）");
        System.out.println("    POST — 参数在请求体中，无长度限制，非幂等");
        System.out.println();
    }
}
