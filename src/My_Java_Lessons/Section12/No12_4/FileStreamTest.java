package My_Java_Lessons.Section12.No12_4;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * 文件字节流示例：演示 FileInputStream / FileOutputStream 的基本使用
 * <p>
 * 本示例演示了：
 * 1. 用 FileOutputStream 将字符串写入文件（字节流）
 * 2. 用 FileInputStream 从文件中读取数据（字节流）
 */
public class FileStreamTest {
    public static void main(String[] args) {
        File file = new File("D:\\project\\java_project\\src\\Section12\\TestRunningFiles\\word.txt");

        // ==================== 写入文件 ====================
        try {
            // FileOutputStream(File)：创建文件字节输出流
            //   文件不存在 → 自动创建新文件
            //   文件已存在 → 覆盖原有内容（如需追加，用 FileOutputStream(file, true)）
            FileOutputStream F_out = new FileOutputStream(file);

            String content = "Hello World!";
            // getBytes(StandardCharsets.UTF_8)：将字符串转换为 UTF-8 编码的字节数组
            //   英文字符在 UTF-8 中占 1 个字节，中文字符通常占 3 个字节
            byte[] bytes = content.getBytes(StandardCharsets.UTF_8);

            F_out.write(bytes);  // write(byte[])：将字节数组中的数据写入文件
            F_out.close();       // close()：关闭流并释放系统资源
            // 注意：这里的 close() 在 write() 抛异常时不会执行（资源泄漏风险）
            // 拓展：现代写法推荐使用 try-with-resources 自动关闭流（见下方注释）
            // try (FileOutputStream F_out = new FileOutputStream(file)) {
            //     F_out.write(content.getBytes(StandardCharsets.UTF_8));
            // } // 自动调用 close()，即使发生异常也会关闭

        } catch (IOException e) {
            // printStackTrace()：将异常信息打印到控制台，方便调试
            e.printStackTrace();
            // fillInStackTrace() 不是用来打印异常的，它的作用是重新填充堆栈跟踪信息
        }

        // ==================== 读取文件 ====================
        try {
            // FileInputStream(File)：创建文件字节输入流，文件不存在会抛出 FileNotFoundException
            FileInputStream F_in = new FileInputStream(file);

            // file.length() 返回文件大小（字节），用于创建刚好能装下文件内容的字节数组
            // 注意：file.length() 返回 long 类型，需要强转为 int（仅适用于小文件）
            byte[] bytes = new byte[(int) file.length()];

            // read(byte[])：将文件中的数据读取到字节数组中，返回实际读取的字节数
            int len = F_in.read(bytes);

            // 将字节数组转换为字符串输出（只转换实际读取的 len 个字节）
            System.out.println("The content of the file is: " + new String(bytes, 0, len, StandardCharsets.UTF_8));
            F_in.close();  // 关闭输入流，释放资源
            // 拓展：现代写法推荐使用 try-with-resources（同上）

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
