package My_Java_Lessons.Section17.No17_1;

import java.io.*;
import java.net.*;
import java.util.Scanner;

/**
 * Socket 客户端演示 —— 连接时间服务器获取标准时间
 */
public class SocketTest {
    public static void main(String[] args) {
        System.out.println("══════ Socket 客户端演示 ══════");
        System.out.println("连接到 time.nist.gov:13 (Daytime 协议)");

        try (Socket socket = new Socket("time.nist.gov", 13);
             Scanner in = new Scanner(socket.getInputStream())) {
            while (in.hasNextLine()) {
                String line = in.nextLine();
                if (!line.isBlank()) System.out.println("  " + line);
            }
        } catch (IOException e) {
            System.out.println("  [失败] " + e.getMessage());
        }
    }
}
