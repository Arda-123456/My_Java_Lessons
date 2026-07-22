package My_Java_Lessons.Section17.No17_3;

import java.net.*;

/**
 * URI 解析演示 —— 解析 URI 各组成部分、相对路径解析
 */
public class URIConnection {
    public static void main(String[] args) throws Exception {
        System.out.println("══════ URI 解析演示 ══════");

        // 1. 解析 URI 各部分
        URI uri = new URI("https://user:pass@www.example.com:8080/api/v1/users?page=1#top");
        System.out.printf("URI:     %s%n", uri);
        System.out.printf("scheme:  %s%n", uri.getScheme());
        System.out.printf("host:    %s%n", uri.getHost());
        System.out.printf("port:    %d%n", uri.getPort());
        System.out.printf("path:    %s%n", uri.getPath());
        System.out.printf("query:   %s%n", uri.getQuery());
        System.out.printf("fragment:%s%n", uri.getFragment());
        System.out.printf("userInfo:%s%n", uri.getUserInfo());
        System.out.println();

        // 2. 相对路径解析
        URI base = new URI("https://www.example.com/docs/java/");
        URI rel = new URI("../xml/index.html");
        System.out.printf("base:     %s%n", base);
        System.out.printf("relative: %s%n", rel);
        System.out.printf("resolved: %s%n", base.resolve(rel));
    }
}
