package My_Java_Lessons.Section17.No17_4;

import java.net.*;
import java.net.http.*;
import java.util.concurrent.CompletableFuture;

/**
 * HttpClient API 演示（JDK 11+）—— 现代化 HTTP 客户端
 *
 * 对比 URLConnection:
 *   - 原生异步支持（CompletableFuture）
 *   - Builder 模式 API
 *   - 支持 HTTP/2 多路复用
 */
public class HttpClientTest {
    public static void main(String[] args) throws Exception {
        System.out.println("══════ HttpClient API (JDK 11+) ══════");

        try (HttpClient client = HttpClient.newBuilder()
                .followRedirects(HttpClient.Redirect.NORMAL)
                .build()) {

            // 同步 GET
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI("https://jsonplaceholder.typicode.com/posts/1"))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request,
                    HttpResponse.BodyHandlers.ofString());
            System.out.printf("[同步] HTTP %d%n%s%n%n",
                    response.statusCode(), response.body());

            // 异步 GET
            HttpRequest req2 = HttpRequest.newBuilder()
                    .uri(new URI("https://jsonplaceholder.typicode.com/posts/2"))
                    .GET()
                    .build();

            CompletableFuture<HttpResponse<String>> future =
                    client.sendAsync(req2, HttpResponse.BodyHandlers.ofString());
            future.thenAccept(r -> System.out.printf("[异步] HTTP %d%n%s%n",
                    r.statusCode(), r.body())).join();
        }
    }
}
