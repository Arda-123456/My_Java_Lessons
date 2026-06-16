package Section17.No17_4;

import java.io.*;
import java.net.*;
import java.net.http.*;
import java.util.concurrent.*;

/**
 * 第17章 Java网络编程 —— 17.4 HTTP 客户端 API（JDK 11+）
 *
 * 演示内容：
 *   17.4.1 HttpClient 同步 GET —— 现代化 HTTP API
 *   17.4.2 HttpClient 异步 GET —— CompletableFuture 非阻塞
 *   17.4.3 HttpServer —— JDK 内置 HTTP 服务器
 *
 * HttpClient 对比 URLConnection:
 *   - 原生支持异步（CompletableFuture）
 *   - API 设计现代化（Builder 模式、Fluent API）
 *   - 支持 HTTP/2（多路复用、服务器推送）
 *   - 支持 WebSocket
 *
 * @version JDK 26
 */
public class SectionSeventeen04 {

    public static void main(String[] args) throws Exception {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║        第17章 网络编程 —— 17.4 HTTP 客户端 API          ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println();

        demoSyncGet();
        demoAsyncGet();
        demoHttpServer();
    }

    // =========================================================================
    // 17.4.1 HttpClient 同步 GET
    // =========================================================================
    private static void demoSyncGet() throws Exception {
        System.out.println("═══════════ 17.4.1 HttpClient 同步 GET ═══════════");

        try (HttpClient client = HttpClient.newBuilder()
                .connectTimeout(java.time.Duration.ofSeconds(10))
                .followRedirects(HttpClient.Redirect.NORMAL)
                .build()) {

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI("https://jsonplaceholder.typicode.com/users/1"))
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request,
                    HttpResponse.BodyHandlers.ofString());

            System.out.printf("[响应] HTTP %d%n", response.statusCode());
            System.out.println();

            // 响应头
            System.out.println("[响应头]");
            response.headers().map().forEach((name, values) ->
                    System.out.printf("    %s: %s%n", name, String.join(", ", values)));
            System.out.println();

            // 响应体
            System.out.println("[响应体]");
            for (String line : response.body().split("\n")) {
                System.out.println("    " + line);
            }
        }
        System.out.println();
    }

    // =========================================================================
    // 17.4.2 HttpClient 异步 GET
    // =========================================================================
    private static void demoAsyncGet() throws Exception {
        System.out.println("═══════════ 17.4.2 HttpClient 异步 GET ═══════════");

        try (HttpClient client = HttpClient.newHttpClient()) {

            // 单个异步请求
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI("https://jsonplaceholder.typicode.com/users/2"))
                    .GET()
                    .build();

            CompletableFuture<HttpResponse<String>> future = client.sendAsync(request,
                    HttpResponse.BodyHandlers.ofString());

            future.thenAccept(response -> {
                System.out.printf("[异步] HTTP %d%n", response.statusCode());
                String body = response.body();
                // 简单提取 name 字段
                int nameStart = body.indexOf("\"name\"");
                if (nameStart >= 0) {
                    int colonPos = body.indexOf(":", nameStart);
                    int commaPos = body.indexOf(",", colonPos);
                    if (commaPos < 0) commaPos = body.indexOf("}", colonPos);
                    System.out.println("  用户: " + body.substring(colonPos + 1, commaPos).trim());
                }
            }).join(); // 等待完成

            // 并发发送多个请求
            System.out.println();
            System.out.println("[并发] 同时请求 3 个用户:");
            CompletableFuture<?>[] futures = new CompletableFuture[3];
            for (int i = 1; i <= 3; i++) {
                HttpRequest req = HttpRequest.newBuilder()
                        .uri(new URI("https://jsonplaceholder.typicode.com/users/" + i))
                        .GET()
                        .build();
                final int id = i;
                futures[i - 1] = client.sendAsync(req, HttpResponse.BodyHandlers.ofString())
                        .thenAccept(resp -> {
                            String body = resp.body();
                            int nameStart = body.indexOf("\"name\"");
                            String name = "unknown";
                            if (nameStart >= 0) {
                                int colonPos = body.indexOf(":", nameStart);
                                int commaPos = body.indexOf(",", colonPos);
                                if (commaPos < 0) commaPos = body.indexOf("}", colonPos);
                                name = body.substring(colonPos + 1, commaPos).trim().replace("\"", "");
                            }
                            System.out.printf("  用户 %d: %s (HTTP %d)%n",
                                    id, name, resp.statusCode());
                        });
            }
            CompletableFuture.allOf(futures).join();
        }
        System.out.println();
    }

    // =========================================================================
    // 17.4.3 HttpServer（JDK 内置 HTTP 服务器）
    // =========================================================================
    private static void demoHttpServer() throws Exception {
        System.out.println("═══════════ 17.4.3 HttpServer (JDK 内置) ═══════════");

        com.sun.net.httpserver.HttpServer server =
                com.sun.net.httpserver.HttpServer.create(new InetSocketAddress(0), 0);

        // 端点1: 根路径
        server.createContext("/", exchange -> {
            String response = "Welcome to Java HttpServer!";
            byte[] bytes = response.getBytes();
            exchange.sendResponseHeaders(200, bytes.length);
            exchange.getResponseBody().write(bytes);
            exchange.getResponseBody().close();
        });

        // 端点2: JSON API
        server.createContext("/api/users", exchange -> {
            String json = "{\"users\": [{\"id\": 1, \"name\": \"Alice\"}, {\"id\": 2, \"name\": \"Bob\"}]}";
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            byte[] bytes = json.getBytes();
            exchange.sendResponseHeaders(200, bytes.length);
            exchange.getResponseBody().write(bytes);
            exchange.getResponseBody().close();
        });

        server.setExecutor(Executors.newVirtualThreadPerTaskExecutor());
        server.start();

        int port = server.getAddress().getPort();
        System.out.printf("[服务器] 启动于 http://localhost:%d%n", port);
        System.out.println("[端点]");
        System.out.printf("    GET /           → 欢迎页%n");
        System.out.printf("    GET /api/users  → JSON API%n");
        System.out.println();

        // 用 HttpClient 测试
        try (HttpClient client = HttpClient.newHttpClient()) {
            // 测试根路径
            HttpRequest req1 = HttpRequest.newBuilder()
                    .uri(new URI("http://localhost:" + port + "/"))
                    .build();
            HttpResponse<String> resp1 = client.send(req1, HttpResponse.BodyHandlers.ofString());
            System.out.printf("[测试 /]          HTTP %d: %s%n", resp1.statusCode(), resp1.body());

            // 测试 API
            HttpRequest req2 = HttpRequest.newBuilder()
                    .uri(new URI("http://localhost:" + port + "/api/users"))
                    .build();
            HttpResponse<String> resp2 = client.send(req2, HttpResponse.BodyHandlers.ofString());
            System.out.printf("[测试 /api/users] HTTP %d: %s%n", resp2.statusCode(), resp2.body());
        }

        server.stop(0);
        System.out.println();

        System.out.println("  💡 HttpClient vs URLConnection 对比:");
        System.out.println("    URLConnection — JDK 1.0 时代，阻塞式，API 笨重");
        System.out.println("    HttpClient    — JDK 11+，支持异步/HTTP2/WebSocket，Builder 模式");
        System.out.println("    实际开发中推荐 Spring 的 RestTemplate 或 WebClient");
        System.out.println();
    }
}
