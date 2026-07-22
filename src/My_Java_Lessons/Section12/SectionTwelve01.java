package My_Java_Lessons.Section12;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

public class SectionTwelve01 {
    /**
     * 12.1 流概述
     *
     * 在程序开发过程中，将输入与输出设备之间的数据传递抽象为流，例如用键盘可以输入数据，显示器可以显示键盘输入的数据等。按照不同的分类方式，可以将流
     * 分为不同的类型：根据操作数据流的单元不同，可以分为字节流（操作的最小单位是字节）和字符流（操作的最小单位是字符，字符是字节的逻辑集合）；根据流
     * 的流向不同，可以分为输入流和输出流。
     *
     * 从内存的角度出发，输入流是指数据从数据源（如文件、压缩包或者视频等）流入到内存的过程；输出流是指数据从内存流出到目的地（如文件、压缩包或者视频
     * 等）的过程。如下：
     * 数据源 -> 输入流 -> 内存 -> 输出流 -> 目的地
     *
     *
     * ==============================================================================
     * 12.1.1 流的分类
     * ==============================================================================
     *
     * 1. 按数据单位分类
     *
     * （1）字节流（Byte Stream）
     * 字节流以字节（8位，即1 byte）为单位进行数据传输，适用于处理二进制数据，如图片、音频、视频等。字节流的抽象父类是InputStream（输入）和
     * OutputStream（输出）。字节流每次读取或写入一个字节（8 bit），可以处理任何类型的数据，但不适合直接处理字符数据，因为一个中文字符在UTF-8
     * 编码下占用多个字节（通常3个字节），使用字节流逐个读取可能导致乱码。
     *
     * （2）字符流（Character Stream）
     * 字符流以字符为单位进行数据传输，适用于处理文本数据，如文本文件、配置文件等。字符流的抽象父类是Reader（输入）和Writer（输出）。字符流每次
     * 读取或写入一个字符（16 bit，即2个字节的Unicode字符），内部使用字节流读取数据，再通过字符编码转换为字符，因此可以正确处理各种编码的文本
     * 数据。
     *
     * 2. 按流向分类
     *
     * （1）输入流（Input Stream）
     * 输入流用于从数据源读取数据到内存中。数据源可以是文件、网络连接、内存缓冲区等。输入流的抽象父类是InputStream（字节输入流）和Reader（字符
     * 输入流）。
     *
     * （2）输出流（Output Stream）
     * 输出流用于将内存中的数据写入到目的地。目的地可以是文件、网络连接、内存缓冲区等。输出流的抽象父类是OutputStream（字节输出流）和Writer
     * （字符输出流）。
     *
     * 综合以上两种分类方式，Java中的流可以分为四类：
     * | 分类     | 输入流        | 输出流          |
     * |----------|---------------|-----------------|
     * | 字节流   | InputStream   | OutputStream    |
     * | 字符流   | Reader        | Writer          |
     *
     *
     * ==============================================================================
     * 12.1.2 四大抽象类
     * ==============================================================================
     *
     * Java中所有输入/输出流相关的类都放在java.io包中，其中有四个抽象类是所有流的基础：
     *
     * 1. InputStream：字节输入流的抽象父类，是所有字节输入流的超类
     * 2. OutputStream：字节输出流的抽象父类，是所有字节输出流的超类
     * 3. Reader：字符输入流的抽象父类，是所有字符输入流的超类
     * 4. Writer：字符输出流的抽象父类，是所有字符输出流的超类
     *
     * 这四个抽象类中定义的方法在遇到错误时都会抛出IOException异常。IOException是检查异常（checked exception），使用时必须显式处理（使用
     * try-catch捕获或在方法声明中throws抛出）。
     *
     * 字节流与字符流的区别总结：
     * | 特点         | 字节流                    | 字符流                    |
     * |--------------|---------------------------|---------------------------|
     * | 数据单位     | 字节（byte, 8 bit）       | 字符（char, 16 bit）      |
     * | 抽象父类     | InputStream/OutputStream  | Reader/Writer             |
     * | 适用场景     | 二进制文件（图片、音频等）| 文本文件（txt、csv等）    |
     * | 编码处理     | 不涉及编码                | 涉及字符编码转换          |
     * | 缓冲区       | 不使用缓冲区（直接操作文件）| 使用缓冲区              |
     *
     * 选择原则：如果处理的是文本数据（如.txt文件、配置文件），优先使用字符流；如果处理的是二进制数据（如图片、音频、视频），则使用字节流。
     *
     *
     * ==============================================================================
     * 补充知识点：标准流
     * ==============================================================================
     *
     * Java提供了三个标准流对象，由System类提供，在程序启动时自动创建：
     * - System.in  ：标准输入流，类型为InputStream，通常连接到键盘
     * - System.out ：标准输出流，类型为PrintStream（OutputStream的子类），通常连接到控制台
     * - System.err ：标准错误流，类型为PrintStream，通常连接到控制台
     *
     * 可以通过System.setIn()、System.setOut()、System.setErr()方法重定向这三个标准流，将它们指向文件或其他目的地。
     *
     *
     * ==============================================================================
     * 补充知识点：NIO.2 现代替代方案
     * ==============================================================================
     *
     * Java 7引入的java.nio.file包（NIO.2）提供了更简洁的文件操作方式，Path和Files类可以替代传统的IO流进行文件读写：
     * - Files.readAllBytes(Path)    ：一次性读取文件的所有字节
     * - Files.readString(Path)      ：一次性读取文件的全部内容为字符串（Java 11+）
     * - Files.writeString(Path, CharSequence)：一次性写入字符串到文件（Java 11+）
     * - Files.readAllLines(Path)    ：读取文件的所有行到List<String>
     * - Files.write(Path, byte[])   ：写入字节数组到文件
     * - Files.copy(Path, Path)      ：复制文件
     * - Files.move(Path, Path)      ：移动/重命名文件
     * - Files.delete(Path)          ：删除文件
     *
     * NIO.2的方式通常比传统IO流更简洁，且会自动处理资源的打开和关闭。但在需要逐字节/逐字符读取、细粒度控制或流式处理大文件的场景下，传统IO流仍然
     * 有其不可替代的优势。
     */

    public static void main(String[] args) throws IOException {
        // ========================================================================
        // 示例1：字节流基本使用
        // 说明：演示InputStream和OutputStream的基本使用
        //       使用ByteArrayInputStream和ByteArrayOutputStream（内存中的字节流，不需要文件）
        // ========================================================================
        System.out.println("===== 示例1：字节流基本使用 =====");

        // 准备数据：将字符串转换为字节数组
        // getBytes(StandardCharsets.UTF_8) 表示使用UTF-8编码将字符串转换为字节数组
        // UTF-8编码中，英文字符占1个字节，中文字符通常占3个字节
        byte[] data = "Hello, Java IO Stream!".getBytes(StandardCharsets.UTF_8);
        System.out.println("原始数据：" + new String(data, StandardCharsets.UTF_8));
        System.out.println("字节数组长度：" + data.length + " 字节");

        // --- 字节输入流 ByteArrayInputStream ---
        // ByteArrayInputStream 从字节数组中读取数据，是一种内存中的字节输入流
        // 不需要操作文件，适合演示字节流的基本概念
        System.out.println("\n--- 字节输入流 ByteArrayInputStream ---");
        ByteArrayInputStream bis = new ByteArrayInputStream(data);

        // read() 方法：从输入流中读取一个字节，返回该字节的值（0~255），到达流末尾时返回-1
        int firstByte = bis.read();
        System.out.println("读取第一个字节：" + firstByte + "（对应字符: '" + (char) firstByte + "'）");

        // skip(n) 方法：跳过输入流中的n个字节
        bis.skip(4);
        int afterSkip = bis.read();
        System.out.println("跳过4个字节后，下一个字节：" + afterSkip + "（对应字符: '" + (char) afterSkip + "'）");

        // available() 方法：返回输入流中还可以读取的字节数
        System.out.println("剩余可读字节数：" + bis.available());

        // close() 方法：关闭输入流，释放资源
        // 注意：ByteArrayInputStream的close()实际上不做任何操作，但养成关闭流的好习惯很重要
        bis.close();

        // --- 字节输出流 ByteArrayOutputStream ---
        // ByteArrayOutputStream 将数据写入内存中的字节数组，是一种内存中的字节输出流
        System.out.println("\n--- 字节输出流 ByteArrayOutputStream ---");
        ByteArrayOutputStream bos = new ByteArrayOutputStream();

        // write(byte[]) 方法：将字节数组中的数据写入输出流
        bos.write("Hello".getBytes(StandardCharsets.UTF_8));

        // write(int) 方法：向输出流中写入一个字节
        bos.write(',');       // 写入逗号字符对应的ASCII值
        bos.write(' ');       // 写入空格字符

        // write(byte[], int off, int len) 方法：将字节数组中从off位置开始的len个字节写入输出流
        bos.write("Stream".getBytes(StandardCharsets.UTF_8), 0, 6);

        // toByteArray() 方法：将输出流中的数据转换为字节数组
        byte[] result = bos.toByteArray();
        System.out.println("输出流中的数据：" + new String(result, StandardCharsets.UTF_8));
        System.out.println("输出字节数：" + result.length);

        // toString() 方法：将输出流中的数据转换为字符串
        System.out.println("toString()结果：" + bos.toString(StandardCharsets.UTF_8));
        bos.close();

        // 验证类的继承关系
        System.out.println("\n--- 类的继承关系验证 ---");
        System.out.println("ByteArrayInputStream 的父类：" + ByteArrayInputStream.class.getSuperclass().getSimpleName());
        System.out.println("ByteArrayOutputStream 的父类：" + ByteArrayOutputStream.class.getSuperclass().getSimpleName());

        // ========================================================================
        // 示例2：字符流基本使用
        // 说明：演示Reader和Writer的基本使用
        //       使用StringReader和StringWriter（内存中的字符流，不需要文件）
        // ========================================================================
        System.out.println("\n===== 示例2：字符流基本使用 =====");

        // --- 字符输入流 StringReader ---
        // StringReader 从字符串中读取字符数据，是一种内存中的字符输入流
        System.out.println("--- 字符输入流 StringReader ---");
        String text = "你好，Java字符流！";
        StringReader sr = new StringReader(text);

        // read() 方法：从输入流中读取一个字符，返回该字符的Unicode值，到达流末尾时返回-1
        int firstChar = sr.read();
        System.out.println("读取第一个字符：'" + (char) firstChar + "'（Unicode值: " + firstChar + "）");

        // read(char[]) 方法：从输入流中读取多个字符到字符数组中，返回实际读取的字符数
        char[] buffer = new char[4];
        int readCount = sr.read(buffer);
        System.out.println("读取" + readCount + "个字符到数组：" + new String(buffer, 0, readCount));

        // skip(n) 方法：跳过输入流中的n个字符
        sr.skip(1);

        // ready() 方法：判断流是否准备好读取（即是否还有数据可读）
        System.out.println("是否准备好读取：" + sr.ready());

        // 读取剩余字符
        StringBuilder remaining = new StringBuilder();
        int ch;
        while ((ch = sr.read()) != -1) {        // 循环读取直到返回-1（流末尾）
            remaining.append((char) ch);
        }
        System.out.println("剩余字符：" + remaining);
        sr.close();

        // --- 字符输出流 StringWriter ---
        // StringWriter 将字符数据写入内存中的字符串缓冲区，是一种内存中的字符输出流
        System.out.println("\n--- 字符输出流 StringWriter ---");
        StringWriter sw = new StringWriter();

        // write(String) 方法：向输出流中写入一个字符串
        sw.write("Hello");

        // write(int) 方法：向输出流中写入一个字符
        sw.write(',');

        // append(CharSequence) 方法：向输出流中追加一个字符序列（与write类似，但返回Writer本身，可链式调用）
        sw.append(" World!");

        // append(CharSequence, int, int) 方法：追加字符序列的一部分
        sw.append("123456789", 0, 3);        // 只追加 "123"

        // toString() 方法：将输出流中的内容转换为字符串
        System.out.println("StringWriter内容：" + sw.toString());

        // getBuffer() 方法：获取内部的StringBuffer对象
        System.out.println("缓冲区长度：" + sw.getBuffer().length());
        sw.close();

        // 验证类的继承关系
        System.out.println("\n--- 类的继承关系验证 ---");
        System.out.println("StringReader 的父类：" + StringReader.class.getSuperclass().getSimpleName());
        System.out.println("StringWriter 的父类：" + StringWriter.class.getSuperclass().getSimpleName());

        // ========================================================================
        // 示例3：字节流与字符流的区别（中文处理）
        // 说明：演示字节流和字符流处理中文时的差异
        //       这是理解"何时用字节流、何时用字符流"的关键
        // ========================================================================
        System.out.println("\n===== 示例3：字节流与字符流的区别（中文处理） =====");

        String chineseText = "你好世界";

        // 字节流视角：将字符串转换为字节数组后，按字节处理
        byte[] chineseBytes = chineseText.getBytes(StandardCharsets.UTF_8);
        System.out.println("\"你好世界\" 的UTF-8字节数组长度：" + chineseBytes.length + " 字节");
        // 说明：在UTF-8编码中，每个中文字符占3个字节，4个中文字符 = 12个字节
        System.out.print("各字节值：");
        for (byte b : chineseBytes) {
            System.out.print(b + " ");
        }
        System.out.println();

        // 字符流视角：按字符处理
        System.out.println("\"你好世界\" 的字符数：" + chineseText.length() + " 个字符");
        // 说明：字符流中，每个中文字符算1个字符（Java内部使用UTF-16编码，大多数常用字符占1个char）
        System.out.print("各字符的Unicode值：");
        for (char c : chineseText.toCharArray()) {
            System.out.print((int) c + " ");
        }
        System.out.println();

        // 对比总结
        System.out.println("\n对比：");
        System.out.println("  字节流处理单位：" + chineseBytes.length + " 个字节（UTF-8编码）");
        System.out.println("  字符流处理单位：" + chineseText.length() + " 个字符");
        System.out.println("  结论：字符流更适合处理文本数据，可以正确处理多字节编码的字符");

        // ========================================================================
        // 示例4：标准流（System.in / System.out / System.err）
        // 说明：演示Java中的三个标准流对象
        //       这三个流在程序启动时由JVM自动创建，不需要手动打开或关闭
        // ========================================================================
        System.out.println("\n===== 示例4：标准流 =====");

        // System.in 的类型
        System.out.println("System.in 类型：" + System.in.getClass().getName());
        // System.in 是 InputStream 的子类（实际类型通常是 BufferedInputStream）

        // System.out 的类型
        System.out.println("System.out 类型：" + System.out.getClass().getName());
        // System.out 是 PrintStream 类型，继承自 FilterOutputStream -> OutputStream

        // System.err 的类型
        System.out.println("System.err 类型：" + System.err.getClass().getName());
        // System.err 也是 PrintStream 类型

        // PrintStream 提供了 print()、println()、printf() 等方便的输出方法
        // 这些方法不会抛出 IOException，内部会自动处理异常
        PrintWriter pw = new PrintWriter(System.out, true);    // 用PrintWriter包装System.out，true表示自动刷新
        pw.println("通过PrintWriter输出的内容");                // println() 方法：输出内容并换行
        pw.printf("格式化输出：%s = %d%n", "年龄", 20);        // printf() 方法：格式化输出
        pw.print("print方法");                                  // print() 方法：输出内容不换行
        pw.print("可以连续调用\n");                             // 手动添加换行符

        // ========================================================================
        // 示例5：传统IO与NIO.2对比
        // 说明：演示传统IO流和NIO.2（java.nio.file.Files）的对比
        //       NIO.2是Java 7引入的现代文件操作方式，代码更简洁
        // ========================================================================
        System.out.println("\n===== 示例5：传统IO与NIO.2对比 =====");

        // 创建临时文件用于演示
        Path tempFile = Files.createTempFile("io_demo_", ".txt");

        // 方式一：传统IO流写入文件
        // 使用 try-with-resources 语法自动关闭流（Java 7+）
        // try(...) 中的资源会在try块结束后自动调用close()方法，即使发生异常也会关闭
        try (FileOutputStream fos = new FileOutputStream(tempFile.toFile())) {
            fos.write("Hello, 传统IO！".getBytes(StandardCharsets.UTF_8));
        }   // fos 在这里自动关闭

        // 方式一：传统IO流读取文件（使用包装类简化读取）
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(tempFile.toFile()), StandardCharsets.UTF_8))) {
            System.out.println("传统IO读取：" + reader.readLine());
        }   // reader 在这里自动关闭（会连带关闭内部的InputStreamReader和FileInputStream）

        // 方式二：NIO.2 写入文件（Java 11+，一行代码搞定）
        Files.writeString(tempFile, "Hello, NIO.2！");
        System.out.println("NIO.2写入成功");

        // 方式二：NIO.2 读取文件（Java 11+，一行代码搞定）
        String nioContent = Files.readString(tempFile);
        System.out.println("NIO.2读取：" + nioContent);

        // 输出文件信息
        System.out.println("临时文件路径：" + tempFile);
        System.out.println("文件大小：" + Files.size(tempFile) + " 字节");
        System.out.println("文件是否存在：" + Files.exists(tempFile));

        // 清理临时文件
        Files.deleteIfExists(tempFile);
        System.out.println("临时文件已删除");
    }
}
