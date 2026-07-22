package My_Java_Lessons.Section12.No12_5;

import java.io.*;

/**
 * 缓冲字节流示例：演示 BufferedOutputStream / BufferedInputStream 的使用
 * <p>
 * BufferedOutputStream 为 FileOutputStream 增加缓冲功能，减少底层 I/O 次数
 * BufferedInputStream 为 FileInputStream 增加缓冲功能，支持 mark()/reset()
 */
public class BufferStreamTest {
    public static void main(String[] args) {
        String[] content = {"Hello"," ","World"," ", "This"," ", "Is"," ", "A"," ", "Test"," ","!"};
        File file = new File("D:\\project\\java_project\\src\\Section12\\TestRunningFiles\\test.txt");
        FileOutputStream fos = null;
        FileInputStream fis = null;
        BufferedInputStream bis = null;
        BufferedOutputStream bos = null;

        // ==================== 写入文件 ====================
        try {
            fos = new FileOutputStream(file);                // 内层：字节输出流
            bos = new BufferedOutputStream(fos);              // 外层：缓冲字节输出流，包装 FileOutputStream
            byte[] bContent;                                   // 声明字节数组变量（不需要初始化）
            for (int i = 0; i < content.length; i++) {
                bContent = content[i].getBytes();              // 将字符串转为字节数组
                bos.write(bContent);                           // write(byte[])：写入字节数组到缓冲区
            }
            // 注意：这里没有调用 bos.flush()，依赖 close() 时自动 flush
            // 实际开发中建议显式调用 flush() 确保数据写入文件
            System.out.println("写入完成!\n");
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            // finally 块保证即使发生异常，流也会被关闭
            try {
                // 关闭顺序：先关外层（自动 flush + 关闭内层），再关内层
                bos.close();
                fos.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            // 拓展：现代写法推荐 try-with-resources，自动按正确顺序关闭：
            // try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(file))) { ... }
        }
        // ==================== 读取文件 ====================
        try {
            fis = new FileInputStream(file);                 // 内层：字节输入流
            bis = new BufferedInputStream(fis);               // 外层：缓冲字节输入流，包装 FileInputStream

            // readAllBytes()：一次性读取流中所有字节（Java 9+）
            // 适用于小文件，大文件应使用循环分批读取
            System.out.println("文件中的信息是：\n" + new String(bis.readAllBytes()));
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            // 关闭顺序同上：先关外层，再关内层
            try {
                bis.close();
                fis.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
