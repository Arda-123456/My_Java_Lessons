package My_Java_Lessons.Section17.No17_1;

import java.net.*;

/**
 * InetAddress 类演示 —— DNS 解析和 IP 地址操作
 */
public class InetAddressTest {
    public static void main(String[] args) throws Exception {
        System.out.println("══════ InetAddress 演示 ══════");

        // 1. 域名解析
        InetAddress addr = InetAddress.getByName("www.baidu.com");
        System.out.printf("域名:   %s%n", addr.getHostName());
        System.out.printf("IP:     %s%n", addr.getHostAddress());
        System.out.printf("回环:   %s%n", addr.isLoopbackAddress());

        // 2. 所有 IP
        for (InetAddress a : InetAddress.getAllByName("www.baidu.com"))
            System.out.printf("  IP: %s%n", a.getHostAddress());

        // 3. 本机
        InetAddress local = InetAddress.getLocalHost();
        System.out.printf("本机:   %s / %s%n", local.getHostName(), local.getHostAddress());

        // 4. 回环地址
        InetAddress loopback = InetAddress.getLoopbackAddress();
        System.out.printf("回环:   %s / %s%n", loopback.getHostName(), loopback.getHostAddress());
    }
}
