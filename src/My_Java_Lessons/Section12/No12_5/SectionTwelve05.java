package My_Java_Lessons.Section12.No12_5;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class SectionTwelve05 {
    /**
     * 12.5 带缓冲的输入/输出流
     * 缓冲是I/O的一种性能优化。缓冲流为I/O流增加了内存缓冲区，从而减少了与底层设备的交互次数，提高了I/O操作的效率，使得在I/O流上执行skip()、
     * available()、mark()、reset()和read()等操作成为可能，使得在I/O流上执行这些操作的效率大大提高。
     *
     * 缓冲流的核心思想：将数据先写入/读取到内存缓冲区中，等缓冲区满（或手动flush）时再一次性写入/读取底层设备，从而减少I/O操作次数，提高效率。
     *
     * 注意：书中提到的默认缓冲区大小为32字节，这是早期JDK版本的值。在现代JDK（Java 8+）中，默认缓冲区大小已改为 8192 字节（8KB）。
     *
     *
     * ==============================================================================
     * 12.5.1 BufferedInputStream类和BufferedOutputStream类
     * ==============================================================================
     *
     * BufferedInputStream类可以对所有InputStream类的子类进行带缓冲区的包装，增加缓冲功能，从而提高读取数据的效率。BufferedInputStream类
     * 的构造方法如下：
     * BufferedInputStream(InputStream in)：创建一个带有默认大小缓冲区（现代JDK为8192字节）的BufferedInputStream输入缓冲区对象，用于对指定
     * 的输入流对象 in 增加缓冲功能。
     * BufferedInputStream(InputStream in, int size)：创建一个带有指定大小缓冲区的BufferedInputStream输入缓冲区对象，用于对指定的输入
     * 流对象 in 增加缓冲功能，缓冲区大小为 size。
     *
     * BufferedOutputStream类中的flush()方法被用来把缓冲区中的数据（字节）写入底层设备（文件）中。BufferedOutputStream类可以对所有
     * OutputStream类的子类增加缓冲功能，从而提高写入数据的效率。BufferedOutputStream类的构造方法如下：
     * BufferedOutputStream(OutputStream out)：创建一个带有默认大小缓冲区（现代JDK为8192字节）的BufferedOutputStream输出缓冲区对象，用于
     * 对指定的输出流对象 out 增加缓冲功能。
     * BufferedOutputStream(OutputStream out, int size)：创建一个带有指定大小缓冲区的BufferedOutputStream输出缓冲区对象，用于对指定
     * 的输出流对象 out 增加缓冲功能，缓冲区大小为 size。
     *
     *
     * ==============================================================================
     * 12.5.2 BufferedReader类和BufferedWriter类
     * ==============================================================================
     *
     * BufferedReader类和BufferedWriter类分别继承自Reader类和Writer类，因此它们可以对所有Reader类和Writer类的子类增加缓冲功能（内部缓冲
     * 机制），从而提高读取数据的效率。BufferedReader类和BufferedWriter类以行为单位进行输入/输出操作。
     *
     * BufferedReader类可以对所有Reader类的子类增加缓冲功能，从而提高读取数据的效率。BufferedReader类的构造方法如下：
     * BufferedReader(Reader in)：创建一个带有默认大小缓冲区的BufferedReader输入缓冲区对象，用于对指定的输入流对象 in 增加缓冲功能。
     * BufferedReader(Reader in, int size)：创建一个带有指定大小缓冲区的BufferedReader输入缓冲区对象，用于对指定的输入流对象 in 增加缓冲
     * 功能，缓冲区大小为 size。
     *
     * 常用方法及说明如下：
     * | 方法名 | 返回值 | 功能 |
     * | read() | int | 从输入流中读取一个字符 |
     * | read(char[] cbuf) | int | 从输入流中读取一个字符数组 |
     * | read(char[] cbuf, int off, int len) | int | 从输入流中读取一个字符数组，从 offset 处开始，长度为 len |
     * | readLine() | String | 读取一行文本（不包含换行符），到达末尾返回null。这是BufferedReader最重要的方法 |
     * | skip(long n) | long | 跳过 n 个字符 |
     * | available() | int | 返回输入流中可读的字符数 |
     * | mark(int readlimit) | void | 标记输入流的当前位置 |
     * | reset() | void | 将输入流重置为标记的位置 |
     * | close() | void | 关闭输入流 |
     *
     * BufferedWriter类可以对所有Writer类的子类增加缓冲功能，从而提高写入数据的效率。BufferedWriter类的构造方法如下：
     * BufferedWriter(Writer out)：创建一个BufferedWriter对象，用于对指定的输出流对象 out 增加缓冲功能。
     * BufferedWriter(Writer out, int size)：创建一个BufferedWriter对象，用于对指定的输出流对象 out 增加缓冲功能，缓冲区大小为 size。
     *
     * 常用方法及说明如下：
     * | 方法名 | 返回值 | 功能 |
     * | write(int c) | void | 写一个字符 |
     * | write(char[] cbuf) | void | 写一个字符数组 |
     * | write(char[] cbuf, int off, int len) | void | 写一个字符数组，从 offset 处开始，长度为 len |
     * | write(String str) | void | 写一个字符串 |
     * | flush() | void | 刷新输出流，将缓冲区中的数据强制写入底层设备 |
     * | newLine() | void | 写入一个平台相关的换行符（Windows为\r\n，Linux为\n） |
     * | close() | void | 关闭输出流（关闭前会自动flush） |
     *
     *
     * ==============================================================================
     * 12.5.3 字符数组输入流CharArrayReader类和字符数组输出流CharArrayWriter类
     * ==============================================================================
     *
     * 注意：本节内容书本未涉及，以下为补充整理。CharArrayReader 和 CharArrayWriter 并非"缓冲流"，而是以内存中的字符数组为数据源的流，
     * 使得可以将字符数组当作输入/输出流来操作，常用于测试或将数组数据适配到流接口中。
     *
     * CharArrayReader类可以从字符数组中读取数据，构造方法如下：
     * CharArrayReader(char[] buf)：使用指定的字符数组 buf 创建一个CharArrayReader对象，读取范围为整个数组。
     * CharArrayReader(char[] buf, int offset, int length)：使用指定的字符数组 buf 创建一个CharArrayReader对象，从 offset 处开始，读取
     * 长度为 length 的数据。
     *
     * CharArrayWriter类可以将数据写入内存中的字符数组，构造方法如下：
     * CharArrayWriter()：创建一个CharArrayWriter对象，内部缓冲区自动增长。
     * CharArrayWriter(int initialSize)：创建一个CharArrayWriter对象，初始缓冲区大小为 initialSize，超出后自动增长。
     *
     * 常用方法：
     * - toCharArray()：将写入的数据转换为字符数组
     * - toString()：将写入的数据转换为字符串
     * - size()：返回已写入的字符数
     *
     *
     * ==============================================================================
     * 12.5.4 字符串输入流StringReader类和字符串输出流StringWriter类
     * ==============================================================================
     *
     * 注意：本节内容书本未涉及。StringReader 和 StringWriter 同样不是"缓冲流"，而是以字符串为数据源的流，使得可以将字符串当作输入/输出流来操作。
     *
     * StringReader类可以从字符串中读取字符数据，构造方法如下：
     * StringReader(String s)：使用指定的字符串 s 创建一个StringReader对象。
     *
     * StringWriter类可以将字符数据写入内存中的字符串缓冲区（内部使用StringBuffer），构造方法如下：
     * StringWriter()：创建一个StringWriter对象，缓冲区自动增长。
     * StringWriter(int initialSize)：创建一个StringWriter对象，初始缓冲区大小为 initialSize。
     *
     * 常用方法：
     * - toString()：将写入的数据转换为字符串
     * - getBuffer()：获取内部的StringBuffer对象
     *
     * 对比总结：
     * - CharArrayReader/Writer 基于字符数组（char[]），适合固定大小的字符数据
     * - StringReader/Writer 基于字符串（String/StringBuffer），适合字符串数据
     * - 两者都是内存流，不涉及文件I/O，关闭后仍可调用toCharArray()/toString()获取数据
     * - 两者不是缓冲流（Buffered Stream），而是独立的内存数据源流
     *
     *
     * ==============================================================================
     * 12.5.5 打印流 PrintStream 类和 PrintWriter 类
     * ==============================================================================
     *
     * 打印流在缓冲流的基础上增加了 print()、println()、printf() 等方便输出的方法，是日常开发中最常用的流之一：
     *
     * PrintStream（字节打印流，继承自 FilterOutputStream）：
     * - System.out 和 System.err 都是 PrintStream 类型
     * - 提供 print()、println()、printf()、format() 等方法
     * - print/println 方法不会抛出 IOException（内部捕获处理）
     * - 构造方法：PrintStream(OutputStream out)、PrintStream(OutputStream out, boolean autoFlush)
     *
     * PrintWriter（字符打印流，继承自 Writer）：
     * - 适合输出字符数据，支持指定编码
     * - 同样提供 print()、println()、printf() 等方法
     * - 构造方法：PrintWriter(Writer out)、PrintWriter(OutputStream out, boolean autoFlush)
     *
     * 与缓冲流的区别：
     * - 缓冲流（Buffered*）主要目的是提高I/O效率（减少底层交互次数）
     * - 打印流（Print*）主要目的是提供方便的输出方法（print/println/printf）
     * - PrintStream 是字节流，PrintWriter 是字符流
     */

    static final String TEST_DIR = "D:\\project\\java_project\\src\\Section12\\TestRunningFiles";

    public static void main(String[] args) throws IOException {
        // ======================================================================
        // 示例1：BufferedInputStream / BufferedOutputStream
        // 说明：为字节流添加缓冲区，减少与底层设备的交互次数，提高读写效率
        // ======================================================================
        System.out.println("===== 示例1：BufferedInputStream / BufferedOutputStream =====");

        File byteFile = new File(TEST_DIR, "buffered_byte.txt");

        // --- BufferedOutputStream 写入 ---
        // 用 BufferedOutputStream 包装 FileOutputStream，添加缓冲功能
        // 数据先写入内存缓冲区，缓冲区满或调用 flush() 时才写入文件
        try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(byteFile))) {
            bos.write("Hello, BufferedStream!".getBytes(StandardCharsets.UTF_8));
            // flush()：强制将缓冲区中的数据写入底层设备
            // 如果不调用 flush()，数据可能在缓冲区中尚未写入文件
            // 注意：close() 方法会自动调用 flush()，所以在 try-with-resources 中可以不显式调用
            bos.flush();
            System.out.println("BufferedOutputStream 写入成功");
        }

        // --- BufferedInputStream 读取 ---
        // 用 BufferedInputStream 包装 FileInputStream，添加缓冲功能
        try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(byteFile))) {
            System.out.print("BufferedInputStream 读取：");
            int b;
            while ((b = bis.read()) != -1) {
                System.out.print((char) b);
            }
            System.out.println();
        }

        // --- BufferedInputStream 的 mark/reset 功能 ---
        // mark(readlimit)：标记当前位置，readlimit 表示标记失效前最多可读字节数
        // reset()：回到标记位置重新读取
        try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(byteFile))) {
            bis.skip(7);                // 跳过 "Hello, "（7个字节）
            bis.mark(20);               // 在当前位置做标记
            System.out.print("mark后读取3字节：");
            for (int i = 0; i < 3; i++) System.out.print((char) bis.read());
            System.out.println();
            bis.reset();                // 回到标记位置
            System.out.print("reset后重新读取：");
            int b;
            while ((b = bis.read()) != -1) System.out.print((char) b);
            System.out.println();
        }

        // ======================================================================
        // 示例2：BufferedReader / BufferedWriter
        // 说明：为字符流添加缓冲功能，且支持按行读写
        //       BufferedReader.readLine() 是其最重要的独有方法
        // ======================================================================
        System.out.println("\n===== 示例2：BufferedReader / BufferedWriter =====");

        File charFile = new File(TEST_DIR, "buffered_char.txt");

        // --- BufferedWriter 写入多行文本 ---
        // newLine() 方法写入平台相关的换行符（Windows: \r\n，Linux: \n）
        // 比直接写 "\n" 更规范，能适配不同操作系统
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(charFile))) {
            bw.write("第一行：BufferedWriter 写入");
            bw.newLine();                               // 写入换行符
            bw.write("第二行：支持 newLine() 换行");
            bw.newLine();
            bw.write("第三行：效率比 FileWriter 更高");
            // close() 前会自动调用 flush()，确保缓冲区中的数据写入文件
            System.out.println("BufferedWriter 写入3行文本");
        }

        // --- BufferedReader 按行读取 ---
        // readLine() 是 BufferedReader 最重要的方法：读取一行文本，不包含换行符
        // 到达文件末尾时返回 null，常用于 while 循环中逐行读取
        try (BufferedReader br = new BufferedReader(new FileReader(charFile))) {
            System.out.println("BufferedReader 按行读取：");
            String line;
            int lineNum = 1;
            while ((line = br.readLine()) != null) {    // readLine() 读取一行
                System.out.println("  第" + lineNum + "行：" + line);
                lineNum++;
            }
            System.out.println("共 " + (lineNum - 1) + " 行");
        }

        // 常见的 BufferedReader 组合：用 InputStreamReader 指定编码
        // new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))
        // 这种写法可以同时获得：缓冲功能 + 指定编码，是读取文本文件的经典写法

        // ======================================================================
        // 示例3：CharArrayReader / CharArrayWriter（字符数组流）
        // 说明：以内存中的字符数组为数据源/目的地，不涉及文件I/O
        // ======================================================================
        System.out.println("\n===== 示例3：CharArrayReader / CharArrayWriter =====");

        // --- CharArrayWriter 写入 ---
        // 数据写入内存中的字符数组缓冲区（自动增长）
        try (CharArrayWriter caw = new CharArrayWriter()) {
            caw.write("Hello, ");
            caw.write("CharArray!");
            System.out.println("CharArrayWriter 内容：" + caw.toString());    // 转为字符串
            System.out.println("已写入字符数：" + caw.size());                 // 已写入的字符数
            char[] result = caw.toCharArray();                                // 转为字符数组
            System.out.println("toCharArray() 长度：" + result.length);
        }

        // --- CharArrayReader 读取 ---
        // 从字符数组中读取数据
        char[] sourceData = "你好，CharArrayReader！".toCharArray();
        try (CharArrayReader car = new CharArrayReader(sourceData)) {
            System.out.print("CharArrayReader 读取：");
            int c;
            while ((c = car.read()) != -1) {
                System.out.print((char) c);
            }
            System.out.println();
        }

        // CharArrayReader 支持 offset + length 构造，只读取数组的一部分
        try (CharArrayReader car = new CharArrayReader(sourceData, 0, 2)) {
            System.out.print("只读取前2个字符：");
            int c;
            while ((c = car.read()) != -1) {
                System.out.print((char) c);
            }
            System.out.println();
        }

        // ======================================================================
        // 示例4：StringReader / StringWriter（字符串流）
        // 说明：以字符串为数据源/目的地，不涉及文件I/O
        // ======================================================================
        System.out.println("\n===== 示例4：StringReader / StringWriter =====");

        // --- StringWriter 写入 ---
        // 数据写入内存中的 StringBuffer 缓冲区
        try (StringWriter sw = new StringWriter()) {
            sw.write("Hello");
            sw.write(", ");
            sw.write("StringWriter!");
            System.out.println("StringWriter 内容：" + sw.toString());       // 转为字符串
            System.out.println("内部缓冲区长度：" + sw.getBuffer().length());  // getBuffer() 返回 StringBuffer
        }

        // --- StringReader 读取 ---
        // 从字符串中逐字符读取
        try (StringReader sr = new StringReader("Java字符串流示例")) {
            System.out.print("StringReader 读取：");
            int c;
            while ((c = sr.read()) != -1) {
                System.out.print((char) c);
            }
            System.out.println();
        }

        // ======================================================================
        // 清理测试文件
        // ======================================================================
        byteFile.delete();
        charFile.delete();
        System.out.println("\n测试文件已清理");
    }
}
