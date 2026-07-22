package My_Java_Lessons.Section12.No12_4;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class SectionTwelve04 {
    /**
     * 12.4 文件输入/输出流
     *
     * 程序运行期间，大部分数据都被存储在内存中，当程序结束或者被关闭时，存储在内存中的数据就会丢失。如果需要永久保存数据，那么最好的办法就是把数据保
     * 存储到磁盘中，这样数据就不会因为程序的结束或者关闭而丢失。为此，Java提供了文件输入/输出流，即FileInputStream类和FileOutputStream类和
     * FileReader类和FileWriter类。
     *
     * 按数据单位可分为两组：
     * - 字节流：FileInputStream / FileOutputStream（以字节为单位，适合二进制文件）
     * - 字符流：FileReader / FileWriter（以字符为单位，适合文本文件，避免中文乱码）
     *
     *
     * ==============================================================================
     * 12.4.1 FileInputStream 类和 FileOutputStream 类
     * ==============================================================================
     *
     * Java提供了操作磁盘文件的输入/输出流，即FileInputStream类和FileOutputStream类。其中FileInputStream类用于从文件中读取字节数据，
     * FileOutputStream类用于将字节数据写入文件。
     *
     * FileInputStream 类的构造方法如下：
     * FileInputStream(String name)：根据指定的文件路径名创建一个 FileInputStream 输入流对象，用于从指定路径的文件中读取字节数据。
     * FileInputStream(File file)：使用 File 对象创建一个 FileInputStream 输入流对象，用于从指定的 File 对象表示的文件中读取字节数据。
     * 该构造方法允许在把文件连接输入流之前对文件做进一步分析（如判断文件是否存在、获取文件大小等）。
     *
     * FileOutputStream 类的构造方法如下：
     * FileOutputStream(File file)：创建一个向指定 File 对象表示的文件中写入数据的文件输出流。如果文件不存在则创建新文件，如果文件存在则覆盖
     * 原有内容。
     * FileOutputStream(File file, boolean append)：创建一个向指定 File 对象表示的文件中写入数据的文件输出流。如果第二个参数 append 为 true，
     * 则将数据追加到文件末尾；如果为 false，则覆盖文件中的原有数据。
     * FileOutputStream(String name)：创建一个向指定路径名的文件中写入数据的文件输出流。如果文件不存在则创建新文件，如果文件存在则覆盖。
     * FileOutputStream(String name, boolean append)：创建一个向指定路径名的文件中写入数据的文件输出流。如果第二个参数 append 为 true，则将
     * 数据追加到文件末尾；如果为 false，则覆盖文件中的原有数据。
     *
     * 注意事项：
     * - 文件不存在时：FileInputStream 抛出 FileNotFoundException；FileOutputStream 自动创建文件
     * - 父目录不存在时：都会抛出 FileNotFoundException（FileOutputStream 不会自动创建父目录）
     * - 操作的数据单元是字节，如果文件中有中文字符（UTF-8编码中占3个字节），逐个字节读取会产生乱码
     * - 解决中文乱码：使用字符流 FileReader/FileWriter，或用 InputStreamReader 包装字节流并指定编码
     *
     *
     * ==============================================================================
     * 12.4.2 FileReader 类和 FileWriter 类
     * ==============================================================================
     *
     * FileReader 类和 FileWriter 类分别对应了 FileInputStream 类和 FileOutputStream 类，用于读写字符数据。其中 FileReader 类用于从文件中读
     * 取字符数据，FileWriter 类用于将字符数据写入文件。FileReader 类和 FileWriter 类操作的数据单元是一个字符，因此如果文件中有中文字符，那么
     * 使用 FileReader 类和 FileWriter 类读写文件时就可以避免产生乱码。
     *
     * FileReader 类的构造方法如下：
     * FileReader(String name)：根据指定的文件路径名创建一个 FileReader 输入流对象。
     * FileReader(File file)：使用 File 对象创建一个 FileReader 输入流对象。
     * FileReader(String name, Charset charset)：创建指定编码的 FileReader（Java 11+，推荐）。
     * FileReader(File file, Charset charset)：创建指定编码的 FileReader（Java 11+，推荐）。
     *
     * FileWriter 类的构造方法如下：
     * FileWriter(String name)：根据指定的文件路径名创建一个 FileWriter 输出流对象（覆盖模式）。
     * FileWriter(String name, boolean append)：创建 FileWriter，append 为 true 时追加数据，为 false 时覆盖。
     * FileWriter(File file)：使用 File 对象创建一个 FileWriter 输出流对象（覆盖模式）。
     * FileWriter(File file, boolean append)：使用 File 对象创建 FileWriter，指定追加/覆盖模式。
     * FileWriter(String name, Charset charset)：创建指定编码的 FileWriter（Java 11+，推荐）。
     * FileWriter(File file, Charset charset, boolean append)：创建指定编码和模式的 FileWriter（Java 11+）。
     *
     * 注意事项：
     * - FileReader 使用平台默认编码，如果文件编码与平台默认编码不一致仍可能产生乱码
     * - 需要指定编码时，推荐使用 Java 11+ 的 FileReader(File, Charset) 构造方法
     * - 或使用 InputStreamReader(new FileInputStream(file), charset) 来指定编码
     * - FileWriter 同理，需要指定编码时使用 FileWriter(File, Charset) 或 OutputStreamWriter
     *
     *
     * ==============================================================================
     * 补充知识点：字节流 vs 字符流选择
     * ==============================================================================
     *
     * - 文本文件（.txt, .csv, .java 等）→ 使用 FileReader / FileWriter（字符流）
     * - 二进制文件（图片、音频、视频、.class 等）→ 使用 FileInputStream / FileOutputStream（字节流）
     * - 需要指定编码时 → 使用 InputStreamReader / OutputStreamWriter 包装字节流
     * - Java 11+ 可以直接用 FileReader(File, Charset) / FileWriter(File, Charset)
     */

    // 测试目录
    static final String TEST_DIR = "D:\\project\\java_project\\src\\Section12\\TestRunningFiles";

    public static void main(String[] args) throws IOException {
        // ======================================================================
        // 示例1：FileOutputStream / FileInputStream 字节流读写文件
        // 说明：字节流以字节为单位读写，适合二进制文件
        // ======================================================================
        System.out.println("===== 示例1：FileOutputStream / FileInputStream =====");

        File byteFile = new File(TEST_DIR, "byte_test.txt");

        // --- 写入文件（字节流）---
        // FileOutputStream 写入数据，如果文件不存在会自动创建
        // 注意：默认是覆盖模式，每次运行都会清空文件内容重新写入
        try (FileOutputStream fos = new FileOutputStream(byteFile)) {
            String content = "Hello, FileOutputStream!";
            fos.write(content.getBytes(StandardCharsets.UTF_8));   // 将字符串转为字节数组后写入
            System.out.println("字节流写入成功：" + content.getBytes(StandardCharsets.UTF_8).length + " 字节");
        }

        // --- 读取文件（字节流）---
        // FileInputStream 逐字节读取文件内容
        try (FileInputStream fis = new FileInputStream(byteFile)) {
            System.out.print("字节流读取结果：");
            int b;
            while ((b = fis.read()) != -1) {        // read() 每次读取一个字节，返回-1表示文件结束
                System.out.print((char) b);
            }
            System.out.println();
        }

        // ======================================================================
        // 示例2：字节流读写中文（乱码演示）
        // 说明：字节流逐个字节读取中文时，因UTF-8中每个中文字符占3个字节，
        //       逐字节读取无法正确还原，导致乱码
        // ======================================================================
        System.out.println("\n===== 示例2：字节流读写中文（乱码演示） =====");

        File chineseFile = new File(TEST_DIR, "chinese_test.txt");
        String chineseContent = "你好，世界";

        // 用字节流写入中文（写入本身没问题，因为写入的是完整的字节数组）
        try (FileOutputStream fos = new FileOutputStream(chineseFile)) {
            byte[] bytes = chineseContent.getBytes(StandardCharsets.UTF_8);
            fos.write(bytes);
            System.out.println("写入中文（" + bytes.length + " 字节）：" + chineseContent);
        }

        // 用字节流逐字节读取中文（会产生乱码！）
        try (FileInputStream fis = new FileInputStream(chineseFile)) {
            System.out.print("字节流逐字节读取中文（乱码）：");
            int b;
            while ((b = fis.read()) != -1) {
                System.out.print((char) b);        // 每个中文字符占3个字节，逐个读取无法还原
            }
            System.out.println();
        }

        // 解决方案：一次性读取所有字节再转换为字符串
        try (FileInputStream fis = new FileInputStream(chineseFile)) {
            byte[] allBytes = fis.readAllBytes();   // readAllBytes()：一次读取文件所有字节（Java 9+）
            System.out.println("一次性读取（正确）：" + new String(allBytes, StandardCharsets.UTF_8));
        }

        // ======================================================================
        // 示例3：FileWriter / FileReader 字符流读写文件
        // 说明：字符流以字符为单位读写，可以正确处理中文，不会产生乱码
        // ======================================================================
        System.out.println("\n===== 示例3：FileWriter / FileReader =====");

        File charFile = new File(TEST_DIR, "char_test.txt");

        // --- 写入文件（字符流）---
        // FileWriter 可以直接写入字符串，内部自动处理字符编码
        try (FileWriter fw = new FileWriter(charFile)) {
            fw.write("你好，FileWriter！");          // write(String)：写入字符串
            fw.write("\n");                           // 写入换行符
            fw.write("这是字符流写入的第二行。");
            System.out.println("字符流写入成功");
        }

        // --- 读取文件（字符流）---
        // FileReader 逐字符读取，中文不会乱码
        try (FileReader fr = new FileReader(charFile)) {
            System.out.print("字符流读取结果：");
            int c;
            while ((c = fr.read()) != -1) {           // read() 每次读取一个字符
                System.out.print((char) c);
            }
            System.out.println();
        }

        // --- 字符流批量读取 ---
        try (FileReader fr = new FileReader(charFile)) {
            char[] buffer = new char[20];             // 创建字符缓冲区
            int count;
            System.out.print("批量读取：");
            while ((count = fr.read(buffer)) != -1) { // read(char[]) 批量读取到字符数组
                System.out.print(new String(buffer, 0, count));
            }
            System.out.println();
        }

        // ======================================================================
        // 示例4：FileWriter 追加模式
        // 说明：构造方法第二个参数 append=true 时，数据追加到文件末尾
        //       append=false（默认）时，覆盖原有内容
        // ======================================================================
        System.out.println("\n===== 示例4：FileWriter 追加模式 =====");

        File appendFile = new File(TEST_DIR, "append_test.txt");

        // 第一次写入（覆盖模式，默认 append=false）
        try (FileWriter fw = new FileWriter(appendFile)) {
            fw.write("第一行内容\n");
            System.out.println("第一次写入（覆盖模式）");
        }

        // 第二次写入（追加模式，append=true）
        // 新数据会添加到文件末尾，不会覆盖已有内容
        try (FileWriter fw = new FileWriter(appendFile, true)) {
            fw.write("第二行内容（追加）\n");
            System.out.println("第二次写入（追加模式）");
        }

        // 第三次写入（继续追加）
        try (FileWriter fw = new FileWriter(appendFile, true)) {
            fw.write("第三行内容（追加）\n");
            System.out.println("第三次写入（追加模式）");
        }

        // 读取验证
        try (FileReader fr = new FileReader(appendFile)) {
            System.out.println("\n文件内容（共3行）：");
            int c;
            while ((c = fr.read()) != -1) {
                System.out.print((char) c);
            }
        }

        // ======================================================================
        // 清理测试文件
        // ======================================================================
        byteFile.delete();
        chineseFile.delete();
        charFile.delete();
        appendFile.delete();
        System.out.println("\n测试文件已清理");
    }
}
