package Section17.No17_4;

import com.sun.net.httpserver.*;
import java.io.*;
import java.net.*;
import java.net.http.*;
import java.util.concurrent.Executors;

/**
 * HttpServer 演示（JDK 内置）—— 轻量级 HTTP 服务器
 *
 * 模块: jdk.httpserver（com.sun.net.httpserver）
 * 适用: 测试、工具类、嵌入式服务器
 * 生产环境推荐: Tomcat / Jetty / Undertow
 */
public class HttpServerTest {
    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(0), 0);
        server.setExecutor(Executors.newVirtualThreadPerTaskExecutor());

        server.createContext("/", exchange -> {
            String body = "Hello from Java HttpServer!";
            byte[] bytes = body.getBytes();
            exchange.sendResponseHeaders(200, bytes.length);
            exchange.getResponseBody().write(bytes);
            exchange.getResponseBody().close();
        });

        server.createContext("/api/status", exchange -> {
            String json = "{\"status\":\"ok\",\"version\":\"JDK 26\"}";
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            byte[] bytes = json.getBytes();
            exchange.sendResponseHeaders(200, bytes.length);
            exchange.getResponseBody().write(bytes);
            exchange.getResponseBody().close();
        });

        server.start();
        int port = server.getAddress().getPort();
        System.out.printf("HttpServer 启动于 http://localhost:%d%n", port);

        // 测试
        try (HttpClient client = HttpClient.newHttpClient()) {
            var resp = client.send(HttpRequest.newBuilder()
                    .uri(new URI("http://localhost:" + port + "/")).build(),
                    HttpResponse.BodyHandlers.ofString());
            System.out.printf("GET /          → HTTP %d: %s%n", resp.statusCode(), resp.body());

            var resp2 = client.send(HttpRequest.newBuilder()
                    .uri(new URI("http://localhost:" + port + "/api/status")).build(),
                    HttpResponse.BodyHandlers.ofString());
            System.out.printf("GET /api/status→ HTTP %d: %s%n", resp2.statusCode(), resp2.body());
        }

        server.stop(0);
    }
}
