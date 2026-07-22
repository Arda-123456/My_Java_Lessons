package My_Java_Lessons.Section12;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

public class SectionTwelve02 {
    /**
     * 12.2 输入/输出流
     *
     * Java语言把输入/输出流有关的类都放在了java.io包中。其中，所有与输入流有关的类都是抽象类InputStream（字节输入流）的子类或抽象类Reader（字
     * 符输入流）的子类。而所有与输出流有关的类都是抽象类OutputStream（字节输出流）的子类或抽象类Writer（字符输出流）的子类。
     *
     *
     * ==============================================================================
     * 12.2.1 输入流
     * ==============================================================================
     *
     * 输入流抽象类有两种，分别是字节输入流InputStream和字符输入流Reader。
     *
     * 1. InputStream 类
     * InputStream 类是字节输入流的抽象类，是所有字节输入流的超类，它定义了所有字节输入流都具有的共性特征和操作。层次结构如下：
     * InputStream  -> ByteArrayInputStream
     *              -> FileInputStream
     *              -> FilterInputStream -> BufferedInputStream
     *                                   -> DataInputStream
     *                                   -> PushbackInputStream
     *              -> ObjectInputStream
     *              -> PipedInputStream
     *              -> SequenceInputStream
     *
     * 注意：原书中列出了StringBufferInputStream，该类已在Java 9中标记为@Deprecated（已过时），不推荐使用，因为它不能正确地将字符转换为字节。
     * 另外原书中的TeeInputStream不属于标准JDK类，而是来自Apache Commons IO库。
     *
     * InputStream类中的所有方法遇到错误时都会引发IOException异常，该类的常用方法和说明如下表：
     * | 方法名                               | 参数              | 返回值    | 说明                                             |
     * |--------------------------------------|-------------------|-----------|----------------------------------------------|
     * | read()                               | 无                | int       | 从输入流中读取一个字节的数据，返回0~255，末尾返回-1    |
     * | read(byte[] b)                       | byte[]            | int       | 从输入流中读取数据到字节数组，返回实际读取的字节数      |
     * | read(byte[] b, int off, int len)     | byte[], int, int  | int       | 从输入流中读取len个字节到数组off位置，返回实际字节数   |
     * | mark(int readlimit)                  | int               | void      | 标记输入流的当前位置                              |
     * | markSupported()                      | 无                | boolean   | 判断输入流是否支持标记                             |
     * | reset()                              | 无                | void      | 将输入流的当前位置重置为标记位置                     |
     * | skip(long n)                         | long              | long      | 跳过输入流中的n个字节，返回实际跳过的字节数           |
     * | close()                              | 无                | void      | 关闭输入流，释放与之相关的资源                      |
     *
     * 2. Reader 类
     * Java类中的字符是Unicode编码，是双字节的，而InputStream类中的数据是字节，是单字节的，并不适合处理字符数据。为此，Java专门提供了用来处理
     * 字符的Reader类，Reader 类是字符输入流的抽象类，是所有字符输入流的超类，该类中的数据是字符，是双字节的。它定义了所有字符输入流都具有的共性特
     * 征和操作。层次结构如下：
     * Reader  -> BufferedReader -> LineNumberReader
     *         -> CharArrayReader
     *         -> FilterReader -> PushbackReader
     *         -> InputStreamReader -> FileReader
     *         -> PipedReader
     *         -> StringReader
     *
     * Reader类中的方法与InputStream类中的方法类似，但需要注意的一点是，Reader类的read()方法的参数是char[]，即char类型的字符数组，而不是
     * byte[]，即字节数组。Reader类还提供了一个ready()方法，该方法用于判断输入流中是否还有数据/是否准备读取流，其返回值类型为boolean类型。
     * Reader类中的所有方法遇到错误时都会引发IOException异常，该类的常用方法和说明如下表：
     * | 方法名                               | 参数              | 返回值    | 说明                                         |
     * |--------------------------------------|-------------------|-----------|----------------------------------------------|
     * | read()                               | 无                | int       | 从输入流中读取一个字符的数据，末尾返回-1       |
     * | read(char[] c)                       | char[]            | int       | 从输入流中读取数据到字符数组，返回实际读取的字符数 |
     * | read(char[] c, int off, int len)     | char[], int, int  | int       | 从输入流中读取len个字符到数组off位置，返回实际字符数 |
     * | mark(int readlimit)                  | int               | void      | 标记输入流的当前位置                           |
     * | markSupported()                      | 无                | boolean   | 判断输入流是否支持标记                         |
     * | reset()                              | 无                | void      | 将输入流的当前位置重置为标记位置               |
     * | skip(long n)                         | long              | long      | 跳过输入流中的n个字符                         |
     * | ready()                              | 无                | boolean   | 判断是否准备好读取（流中是否还有数据）          |
     * | close()                              | 无                | void      | 关闭输入流，释放与之相关的资源                 |
     *
     *
     * ==============================================================================
     * 12.2.2 输出流
     * ==============================================================================
     *
     * 输出流抽象类有两种，分别是字节输出流OutputStream和字符输出流Writer。
     *
     * 1. OutputStream 类
     * OutputStream 类是字节输出流的抽象类，是所有字节输出流的超类，它定义了所有字节输出流都具有的共性特征和操作。层次结构如下：
     * OutputStream -> ByteArrayOutputStream
     *               -> FileOutputStream
     *               -> FilterOutputStream -> BufferedOutputStream
     *                                     -> DataOutputStream
     *                                     -> PrintStream
     *                                     -> PushbackOutputStream（非标准JDK类）
     *               -> ObjectOutputStream
     *               -> PipedOutputStream
     *
     * 注意：原书中将PrintStream列在OutputStream的直接子类位置，实际上PrintStream是FilterOutputStream的子类。原书中列出的PushbackOutputStream
     * 不属于标准JDK类，标准JDK中只有PushbackInputStream（位于FilterInputStream下），没有PushbackOutputStream。
     *
     * OutputStream 类中的所有方法都返回void类型，即没有返回值。遇到错误时都会引发IOException异常，该类的常用方法和说明如下表：
     * | 方法名                               | 参数              | 返回值 | 说明                                           |
     * |--------------------------------------|-------------------|--------|------------------------------------------------|
     * | write(int b)                         | int               | void   | 向输出流中写入一个字节的数据（取int的低8位）    |
     * | write(byte[] b)                      | byte[]            | void   | 向输出流中写入一个字节数组的全部数据            |
     * | write(byte[] b, int off, int len)    | byte[], int, int  | void   | 向输出流中写入字节数组从off位置开始的len个字节  |
     * | flush()                              | 无                | void   | 刷新输出流，强制将缓冲区中的数据写入目的地      |
     * | close()                              | 无                | void   | 关闭输出流，释放与之相关的资源                  |
     *
     * 2. Writer 类
     * Writer 类是字符输出流的抽象类，是所有字符输出流的超类，它定义了所有字符输出流都具有的共性特征和操作。层次结构如下：
     * Writer  -> BufferedWriter
     *         -> CharArrayWriter
     *         -> FilterWriter
     *         -> OutputStreamWriter -> FileWriter
     *         -> PipedWriter
     *         -> PrintWriter
     *         -> StringWriter
     *
     * 注意：原书中将FileWriter同时列为Writer的直接子类和OutputStreamWriter的子类，实际上FileWriter仅继承自OutputStreamWriter。原书中列出
     * 的PushbackWriter不属于标准JDK类。
     *
     * Writer类的常用方法和说明如下表：
     * | 方法名                                             | 参数                          | 返回值  | 说明                                       |
     * |---------------------------------------------------|------------------------------|--------|--------------------------------------------|
     * | append(char c)                                    | char                         | Writer | 向输出流中追加一个字符数据                  |
     * | append(CharSequence csq)                          | CharSequence                 | Writer | 向输出流中追加一个字符序列                  |
     * | append(CharSequence csq, int start, int end)      | CharSequence, int, int       | Writer | 向输出流中追加字符序列的一部分              |
     * | write(int c)                                      | int                          | void   | 向输出流中写入一个字符的数据                |
     * | write(char[] c)                                   | char[]                       | void   | 向输出流中写入一个字符数组的全部数据        |
     * | write(char[] c, int off, int len)                 | char[], int, int             | void   | 向输出流中写入字符数组从off位置开始的len个字符 |
     * | write(String str)                                 | String                       | void   | 向输出流中写入一个字符串                    |
     * | write(String str, int off, int len)               | String, int, int             | void   | 向输出流中写入字符串从off位置开始的len个字符 |
     * | flush()                                           | 无                           | void   | 刷新输出流，强制将缓冲区中的数据写入目的地  |
     * | close()                                           | 无                           | void   | 关闭输出流，释放与之相关的资源              |
     *
     *
     * ==============================================================================
     * 补充知识点：PrintStream 与 PrintWriter
     * ==============================================================================
     *
     * PrintStream 和 PrintWriter 是两个常用的带打印功能的输出流：
     *
     * 1. PrintStream（字节打印流）
     * - 继承自 FilterOutputStream -> OutputStream
     * - 提供了 print()、println()、printf()、format() 等方便的输出方法
     * - System.out 和 System.err 都是 PrintStream 类型
     * - PrintStream 的 print/println 方法不会抛出 IOException（内部捕获处理）
     * - 构造方法：PrintStream(OutputStream out)、PrintStream(OutputStream out, boolean autoFlush)
     * - 构造方法（Java 10+）：PrintStream(OutputStream out, boolean autoFlush, Charset charset)
     *
     * 2. PrintWriter（字符打印流）
     * - 继承自 Writer
     * - 同样提供了 print()、println()、printf()、format() 等方法
     * - 适合处理字符数据，支持字符编码
     * - 构造方法：PrintWriter(Writer out)、PrintWriter(OutputStream out, boolean autoFlush)
     * - 构造方法（Java 10+）：PrintWriter(OutputStream out, boolean autoFlush, Charset charset)
     *
     * 两者区别：PrintStream 基于字节流，适合输出二进制数据和控制台输出；PrintWriter 基于字符流，适合输出文本数据。
     *
     *
     * ==============================================================================
     * 补充知识点：装饰器模式在IO中的应用
     * ==============================================================================
     *
     * Java IO流体系大量使用了装饰器（Decorator）设计模式：
     * - FilterInputStream / FilterOutputStream：字节流装饰器的基类
     * - BufferedReader / BufferedWriter：字符流装饰器，为其他Reader/Writer提供缓冲功能
     * - InputStreamReader / OutputStreamWriter：桥接器，在字节流和字符流之间架起桥梁
     *
     * 常见组合：
     * - new BufferedInputStream(new FileInputStream("file"))      ：带缓冲的文件字节输入流
     * - new BufferedReader(new InputStreamReader(new FileInputStream("file"), charset)) ：带缓冲和编码的文件字符输入流
     * - new DataOutputStream(new BufferedOutputStream(new FileOutputStream("file")))   ：带缓冲的数据字节输出流
     *
     * 使用 try-with-resources 语法（Java 7+）可以自动关闭流，避免资源泄漏：
     * try (InputStream is = new FileInputStream("file")) {
     *     // 使用流
     * } // is 在这里自动调用 close()，即使发生异常也会关闭
     */

    public static void main(String[] args) throws IOException {
        // ========================================================================
        // 示例1：ByteArrayInputStream 和 ByteArrayOutputStream
        // 说明：演示基于内存字节数组的字节流
        //       ByteArrayInputStream 从字节数组读取数据（模拟输入源）
        //       ByteArrayOutputStream 将数据写入字节数组（模拟输出目的地）
        // ========================================================================
        System.out.println("===== 示例1：ByteArrayInputStream 和 ByteArrayOutputStream =====");

        // --- 第一部分：使用 ByteArrayInputStream 逐字节读取 ---
        byte[] sourceData = "Hello, IO!".getBytes(StandardCharsets.UTF_8);
        try (ByteArrayInputStream bis = new ByteArrayInputStream(sourceData)) {
            System.out.println("--- ByteArrayInputStream 逐字节读取 ---");
            int b;
            while ((b = bis.read()) != -1) {        // read() 每次读取一个字节，返回-1表示读取完毕
                System.out.print((char) b + " ");    // 将字节值转换为字符输出
            }
            System.out.println();
        }

        // --- 第二部分：使用 ByteArrayInputStream 批量读取 ---
        try (ByteArrayInputStream bis = new ByteArrayInputStream(sourceData)) {
            System.out.println("\n--- ByteArrayInputStream 批量读取 ---");
            byte[] buffer = new byte[5];
            int bytesRead;
            int offset = 0;
            // read(byte[]) 每次最多读取 buffer.length 个字节，返回实际读取的字节数
            while ((bytesRead = bis.read(buffer)) != -1) {
                System.out.println("第" + (++offset) + "次读取 " + bytesRead + " 个字节："
                        + new String(buffer, 0, bytesRead, StandardCharsets.UTF_8));
            }
        }

        // --- 第三部分：使用 ByteArrayOutputStream 写入数据 ---
        try (ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
            System.out.println("\n--- ByteArrayOutputStream 写入数据 ---");
            bos.write("Hello".getBytes(StandardCharsets.UTF_8));       // write(byte[])：写入字节数组
            bos.write(',');                                              // write(int)：写入一个字节
            bos.write(' ');
            bos.write("World!".getBytes(StandardCharsets.UTF_8), 0, 6); // write(byte[],off,len)：写入部分字节数组

            byte[] result = bos.toByteArray();                           // toByteArray()：获取内部字节数组的副本
            System.out.println("写入结果：" + new String(result, StandardCharsets.UTF_8));
            System.out.println("总字节数：" + bos.size());               // size()：返回已写入的字节数
        }

        // ========================================================================
        // 示例2：StringReader 和 StringWriter
        // 说明：演示基于字符串的字符流
        //       StringReader 从字符串中读取字符数据
        //       StringWriter 将字符数据写入内部字符串缓冲区
        // ========================================================================
        System.out.println("\n===== 示例2：StringReader 和 StringWriter =====");

        // --- 第一部分：StringReader ---
        String source = "Java字符流示例";
        try (StringReader reader = new StringReader(source)) {
            System.out.println("--- StringReader 读取 ---");
            System.out.println("原始字符串：" + source);

            // read() 每次读取一个字符，返回该字符的int值，到达末尾返回-1
            int ch = reader.read();
            System.out.println("read() 读取第一个字符：'" + (char) ch + "'（int值: " + ch + "）");

            // read(char[]) 读取多个字符到字符数组中，返回实际读取的字符数
            char[] charBuffer = new char[4];
            int count = reader.read(charBuffer);
            System.out.println("read(char[]) 读取" + count + "个字符：" + new String(charBuffer, 0, count));

            // skip(n) 跳过n个字符
            reader.skip(1);
            System.out.println("skip(1) 跳过了1个字符");

            // ready() 判断流中是否还有可读数据
            System.out.println("ready() = " + reader.ready());

            // 读取剩余字符
            StringBuilder sb = new StringBuilder();
            while ((ch = reader.read()) != -1) {
                sb.append((char) ch);
            }
            System.out.println("剩余字符：" + sb);
        }

        // --- 第二部分：StringWriter ---
        try (StringWriter writer = new StringWriter()) {
            System.out.println("\n--- StringWriter 写入 ---");

            // write(String) 写入字符串
            writer.write("Hello");

            // write(int) 写入单个字符
            writer.write(',');

            // append(CharSequence) 追加字符序列（返回Writer本身，支持链式调用）
            writer.append(" World!");

            // append(CharSequence, int start, int end) 追加字符序列的一部分
            writer.append("ABCDEFGHIJ", 0, 3);         // 只追加 "ABC"

            System.out.println("StringWriter 内容：" + writer.toString());
            System.out.println("缓冲区长度：" + writer.getBuffer().length());    // getBuffer() 返回内部StringBuffer
        }

        // ========================================================================
        // 示例3：字节流与字符流处理中文的差异
        // 说明：演示字节流和字符流在处理多字节编码字符时的区别
        //       这是理解"何时用字节流、何时用字符流"的关键
        // ========================================================================
        System.out.println("\n===== 示例3：字节流与字符流处理中文的差异 =====");

        String chinese = "你好世界";

        // --- 字节流视角：将字符串编码为字节后处理 ---
        byte[] utf8Bytes = chinese.getBytes(StandardCharsets.UTF_8);
        System.out.println("\"" + chinese + "\" 的UTF-8编码：");
        System.out.println("  字节数：" + utf8Bytes.length + "（每个中文字符在UTF-8中占3个字节）");
        System.out.print("  各字节值：");
        for (byte b : utf8Bytes) {
            System.out.printf("%d ", b);
        }
        System.out.println();

        // 使用 ByteArrayInputStream 逐字节读取（无法正确还原中文字符）
        System.out.print("  逐字节读取（乱码）：");
        try (ByteArrayInputStream bis = new ByteArrayInputStream(utf8Bytes)) {
            int b;
            while ((b = bis.read()) != -1) {
                System.out.print((char) b);        // 直接将字节值转为char会导致乱码
            }
        }
        System.out.println();

        // --- 字符流视角：按字符处理（能正确处理中文） ---
        System.out.println("\n字符流视角：");
        System.out.println("  字符数：" + chinese.length() + "（每个中文字符算1个字符）");
        System.out.print("  逐字符读取（正确）：");
        try (StringReader sr = new StringReader(chinese)) {
            int c;
            while ((c = sr.read()) != -1) {
                System.out.print((char) c);        // 字符流能正确读取每个中文字符
            }
        }
        System.out.println();
        System.out.println("\n结论：处理文本数据时应使用字符流，避免因多字节编码导致的乱码问题。");

        // ========================================================================
        // 示例4：FileInputStream / FileOutputStream 文件字节流
        // 说明：演示使用字节流读写文件
        //       文件流是最常用的流之一，必须注意正确关闭流以释放系统资源
        //       这里使用 try-with-resources 语法自动关闭流（Java 7+）
        // ========================================================================
        System.out.println("\n===== 示例4：FileInputStream / FileOutputStream =====");

        // 创建临时文件用于演示（程序结束时自动清理）
        Path tempFile = Files.createTempFile("stream_demo_", ".txt");
        tempFile.toFile().deleteOnExit();

        // --- 写入文件 ---
        // FileOutputStream 将字节数据写入文件
        // try-with-resources 会在 try 块结束后自动调用 close()
        try (FileOutputStream fos = new FileOutputStream(tempFile.toFile())) {
            String content = "你好，Java IO流！\n第二行内容。\n第三行内容。";
            fos.write(content.getBytes(StandardCharsets.UTF_8));
            System.out.println("写入文件成功：" + tempFile);
            System.out.println("写入字节数：" + content.getBytes(StandardCharsets.UTF_8).length);
        }

        // --- 读取文件（方式一：逐字节读取）---
        try (FileInputStream fis = new FileInputStream(tempFile.toFile())) {
            System.out.println("\n--- 方式一：逐字节读取 ---");
            // available() 返回可读取的估计字节数（不保证精确，但可作为参考）
            System.out.println("可用字节数（估计）：" + fis.available());

            int b;
            int byteCount = 0;
            while ((b = fis.read()) != -1) {
                byteCount++;
            }
            System.out.println("实际读取字节数：" + byteCount);
        }

        // --- 读取文件（方式二：批量读取，更常用）---
        try (FileInputStream fis = new FileInputStream(tempFile.toFile())) {
            System.out.println("\n--- 方式二：批量读取 ---");
            byte[] readBuffer = new byte[1024];        // 创建缓冲区（通常1024~8192字节）
            int bytesRead;
            StringBuilder fileContent = new StringBuilder();
            while ((bytesRead = fis.read(readBuffer)) != -1) {
                // 将读取的字节转换为字符串（注意只转换实际读取的字节数，不是整个数组）
                fileContent.append(new String(readBuffer, 0, bytesRead, StandardCharsets.UTF_8));
            }
            System.out.println("文件内容：\n" + fileContent);
        }

        // --- 使用包装类简化读取 ---
        // InputStreamReader 是字节流和字符流之间的"桥梁"，将字节流转换为字符流，并可指定字符编码
        // BufferedReader 为 Reader 提供缓冲功能，并增加了 readLine() 方法（按行读取）
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(tempFile.toFile()), StandardCharsets.UTF_8))) {
            System.out.println("\n--- 使用 BufferedReader + InputStreamReader 按行读取 ---");
            String line;
            int lineNum = 1;
            while ((line = reader.readLine()) != null) {        // readLine() 读取一行，不包含换行符
                System.out.println("第" + lineNum + "行：" + line);
                lineNum++;
            }
        }

        // 输出文件信息
        System.out.println("\n文件路径：" + tempFile);
        System.out.println("文件大小：" + Files.size(tempFile) + " 字节");

        // ========================================================================
        // 示例5：装饰器模式 —— BufferedInputStream / OutputStreamWriter
        // 说明：演示IO流中装饰器模式的实际应用
        //       装饰器模式通过"包装"基础流来增强功能（如添加缓冲、编码转换等）
        // ========================================================================
        System.out.println("\n===== 示例5：装饰器模式 =====");

        // --- 使用 OutputStreamWriter 指定编码写入文件 ---
        // FileOutputStream 是字节流，本身不支持字符编码
        // OutputStreamWriter 将字节流"包装"为字符流，并指定字符编码
        Path encodedFile = Files.createTempFile("encoded_demo_", ".txt");
        encodedFile.toFile().deleteOnExit();

        try (OutputStreamWriter osw = new OutputStreamWriter(
                new FileOutputStream(encodedFile.toFile()), StandardCharsets.UTF_8)) {
            osw.write("使用OutputStreamWriter指定UTF-8编码写入");
            System.out.println("已用UTF-8编码写入文件");
        }

        // 使用 NIO.2 验证写入内容
        System.out.println("读取验证：" + Files.readString(encodedFile, StandardCharsets.UTF_8));

        // --- 演示 BufferedInputStream 的标记(mark)和重置(reset)功能 ---
        System.out.println("\n--- BufferedInputStream 的 mark/reset ---");
        byte[] markData = "ABCDEFGH".getBytes(StandardCharsets.UTF_8);
        // BufferedInputStream 包装 ByteArrayInputStream，添加缓冲和mark/reset支持
        try (BufferedInputStream bis = new BufferedInputStream(new ByteArrayInputStream(markData))) {
            // 先读取3个字节
            for (int i = 0; i < 3; i++) {
                System.out.print((char) bis.read() + " ");
            }
            System.out.println("（已读取3个字节）");

            // mark(readlimit) 标记当前位置，readlimit表示在标记失效前最多可读的字节数
            bis.mark(10);
            System.out.println("在当前位置做了标记 mark(10)");

            // 继续读取2个字节
            for (int i = 0; i < 2; i++) {
                System.out.print((char) bis.read() + " ");
            }
            System.out.println("（标记后又读取2个字节）");

            // reset() 重置到标记位置
            bis.reset();
            System.out.println("调用 reset() 回到标记位置");

            // 从标记位置重新读取
            System.out.print("从标记位置重新读取：");
            int b;
            while ((b = bis.read()) != -1) {
                System.out.print((char) b + " ");
            }
            System.out.println();
        }

        // --- 演示 DataOutputStream / DataInputStream 读写基本数据类型 ---
        // DataOutputStream 可以写入 int、double、boolean 等基本数据类型
        // DataInputStream 可以读取 int、double、boolean 等基本数据类型
        System.out.println("\n--- DataOutputStream / DataInputStream ---");
        ByteArrayOutputStream dataBuffer = new ByteArrayOutputStream();

        // DataOutputStream 包装 ByteArrayOutputStream，添加写入基本数据类型的能力
        try (DataOutputStream dos = new DataOutputStream(dataBuffer)) {
            dos.writeInt(100);                // 写入一个int（4字节）
            dos.writeDouble(3.14159);         // 写入一个double（8字节）
            dos.writeBoolean(true);           // 写入一个boolean（1字节）
            dos.writeUTF("你好");              // 写入一个UTF字符串（先写长度，再写内容）
            System.out.println("DataOutputStream 写入了：int=100, double=3.14159, boolean=true, UTF=\"你好\"");
        }

        // DataInputStream 包装 ByteArrayInputStream，添加读取基本数据类型的能力
        try (DataInputStream dis = new DataInputStream(new ByteArrayInputStream(dataBuffer.toByteArray()))) {
            System.out.println("DataInputStream 读取：");
            System.out.println("  readInt()     = " + dis.readInt());         // 读取int
            System.out.println("  readDouble()  = " + dis.readDouble());      // 读取double
            System.out.println("  readBoolean() = " + dis.readBoolean());     // 读取boolean
            System.out.println("  readUTF()     = " + dis.readUTF());         // 读取UTF字符串
        }

        // ========================================================================
        // 补充：输出IO流装饰器组合的常见模式
        // ========================================================================
        System.out.println("\n===== 常见IO流组合模式 =====");
        System.out.println("字节输入：BufferedInputStream(FileInputStream)       → 带缓冲的文件字节输入");
        System.out.println("字节输出：DataOutputStream(BufferedOutputStream(FileOutputStream)) → 带缓冲的数据字节输出");
        System.out.println("字符输入：BufferedReader(InputStreamReader(FileInputStream, charset)) → 带编码和缓冲的文件字符输入");
        System.out.println("字符输出：BufferedWriter(OutputStreamWriter(FileOutputStream, charset)) → 带编码和缓冲的文件字符输出");
        System.out.println("打印输出：PrintWriter(OutputStream, autoFlush, charset) → 带自动刷新的打印字符输出（Java 10+）");
    }
}
