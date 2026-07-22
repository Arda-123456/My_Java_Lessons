package My_Java_Lessons.Section12.No12_3;

import java.io.File;
import java.io.IOException;

public class SectionTwelve03 {
    /**
     * 12.3 File类
     *
     * File 类是java.io包中用来操作文件的类，通过调用File类的方法，可以实现创建、删除、重命名文件和目录，获取文件的大小、最后修改时间等信息的功能。
     *
     * 12.3.1 创建文件对象
     * 使用File 类的构造方法可以创建一个文件对象，该对象表示文件或目录的路径名。常用的构造方法有三种：
     * 1. File(String pathname)
     * 根据传入的路径名字符串创建一个File文件对象
     * pathname 表示文件或目录的路径名
     * 代码如下：
     * File file = new File("pathname");
     *
     * 2. File(String parent, String child)
     * 根据传入的父目录路径（磁盘根目录或磁盘中的某一个文件夹）名字符串和子目录（文件名）名字符串创建一个File文件对象
     * parent 表示父目录的路径名（磁盘根目录或磁盘中的某一个文件夹），例如 "C:\\"
     * child 表示子目录的名称（文件名），例如 "file.txt"
     * 代码如下：
     * File file = new File("parent", "child");
     *
     * 3. File(File parent, String child)
     * 根据传入的父文件对象（磁盘中的某一个文件夹）对象和子目录（文件名）名字符串创建一个File文件对象
     * parent 表示父目录对象，例如 new File("C:\\docx\\")
     * child 表示子目录的名称（文件名），例如 "file.txt"
     * 代码如下：
     * File file = new File(new File("parent"), "child");
     *
     * 12.3.2 文件和目录操作
     * File 类提供了许多方法来操作文件和目录的相应方法，常见的文件操作主要包括判断文件是否存在、创建文件、重命名文件、删除文件以及获取文件基本信息等。
     * File类中操作文件的常用方法及说明如下表：
     * | 方法名                          | 返回值    | 说明                                                 |
     * |---------------------------------|-----------|------------------------------------------------------|
     * | boolean exists()                | boolean   | 判断文件或目录是否存在                                |
     * | boolean createNewFile()         | boolean   | 当文件不存在时创建新文件，返回true；已存在则返回false   |
     * | boolean delete()                | boolean   | 删除文件或空目录，成功返回true                         |
     * | boolean renameTo(File dest)     | boolean   | 重命名文件或移动文件到指定路径                        |
     * | boolean isFile()                | boolean   | 判断是否为文件                                        |
     * | boolean isDirectory()           | boolean   | 判断是否为目录                                        |
     * | boolean isAbsolute()            | boolean   | 判断路径是否为绝对路径                                |
     * | boolean isHidden()              | boolean   | 判断文件是否为隐藏文件                                |
     * | boolean canRead()               | boolean   | 判断文件是否可读                                      |
     * | boolean canWrite()              | boolean   | 判断文件是否可写                                      |
     * | boolean canExecute()            | boolean   | 判断文件是否可执行                                    |
     * | String getName()                | String    | 获取文件或目录的名称                                  |
     * | String getPath()                | String    | 获取构造方法中传入的路径字符串                        |
     * | String getAbsolutePath()        | String    | 获取绝对路径字符串                                    |
     * | File getAbsoluteFile()          | File      | 获取绝对路径对应的File对象                            |
     * | String getCanonicalPath()       | String    | 获取规范路径字符串（解析.和..等符号链接）              |
     * | String getParent()              | String    | 获取父目录路径字符串，无父目录则返回null               |
     * | File getParentFile()            | File      | 获取父目录对应的File对象，无父目录则返回null           |
     * | long length()                   | long      | 获取文件的大小（字节数），对目录无意义                 |
     * | long lastModified()             | long      | 获取文件最后修改时间（毫秒时间戳，自1970-01-01起）     |
     * | boolean setLastModified(long)   | boolean   | 设置文件最后修改时间                                  |
     * | boolean setReadOnly()           | boolean   | 设置文件为只读                                        |
     * | boolean setWritable(boolean)    | boolean   | 设置文件的可写权限                                    |
     * | boolean setReadable(boolean)    | boolean   | 设置文件的可读权限                                    |
     * | boolean setExecutable(boolean)  | boolean   | 设置文件的可执行权限                                  |
     *
     * 注意事项：
     * - createNewFile() 方法不会创建父目录，如果父目录不存在会抛出IOException
     * - delete() 方法只能删除文件或空目录，非空目录需要先删除其中所有内容才能删除
     * - renameTo() 方法在不同文件系统间移动文件时可能失败，建议使用NIO.2的Files.move()
     * - length() 方法对目录返回的值是不确定的，获取目录大小需要递归计算
     * - File对象代表的文件/目录不一定实际存在于磁盘上，File对象只是路径的抽象表示
     *
     * 12.3.3 文件夹和目录操作
     * File 类不仅提供了操作文件的相应方法，还提供了许多来操作文件夹和目录的方法，常见的文件夹操作包括判断文件夹是否存在、创建文件夹、删除文件夹以及
     * 获取文件夹基本信息等。File类中操作文件夹的常用方法及说明如下表：
     * | 方法名                                     | 返回值      | 说明                                             |
     * |--------------------------------------------|-------------|--------------------------------------------------|
     * | boolean mkdir()                             | boolean     | 创建单级目录（父目录必须已存在）                   |
     * | boolean mkdirs()                            | boolean     | 创建多级目录（自动创建所有不存在的父目录）          |
     * | String[] list()                             | String[]    | 返回目录下的文件和子目录名称数组                   |
     * | String[] list(FilenameFilter filter)        | String[]    | 返回目录下满足过滤条件的文件和子目录名称           |
     * | File[] listFiles()                          | File[]      | 返回目录下的文件和子目录的File对象数组             |
     * | File[] listFiles(FilenameFilter filter)     | File[]      | 返回目录下满足文件名过滤条件的File对象数组         |
     * | File[] listFiles(FileFilter filter)         | File[]      | 返回目录下满足文件过滤条件的File对象数组           |
     * | File[] listRoots()（静态方法）              | File[]      | 列出系统可用的文件系统根目录（如C:\、D:\）       |
     * | long getFreeSpace()                         | long        | 获取分区中未分配的字节数                          |
     * | long getTotalSpace()                        | long        | 获取分区的总字节数                                |
     * | long getUsableSpace()                       | long        | 获取分区中当前可用的字节数                        |
     * | String toString()                           | String      | 返回File对象的路径字符串                          |
     * | int compareTo(File pathname)                | int         | 按路径名字典序比较两个File对象                    |
     * | boolean equals(Object obj)                  | boolean     | 判断两个File对象的路径是否相同                    |
     *
     * 注意事项：
     * - mkdir() 与 mkdirs() 的区别：mkdir()要求父目录已存在，否则创建失败；mkdirs()会自动创建所有缺失的父目录
     * - list() 和 listFiles() 在File对象不代表目录或目录不存在时返回null
     * - FilenameFilter 接口：boolean accept(File dir, String name)，按文件名过滤
     * - FileFilter 接口：boolean accept(File pathname)，按File对象过滤，比FilenameFilter更灵活
     *
     *
     * ==============================================================================
     * 补充知识点：NIO.2 现代替代方案（java.nio.file）
     * ==============================================================================
     *
     * Java 7引入的NIO.2（java.nio.file包）提供了Path和Files类来替代传统的File类：
     * - Path：替代File，表示文件或目录的路径，支持更丰富的路径操作
     *   Path path = Path.of("dir", "file.txt");           // 创建Path对象（Java 11+）
     *   Path path = Paths.get("dir", "file.txt");          // 创建Path对象（Java 7+）
     *
     * - Files：提供大量静态方法操作文件/目录，方法更简洁且提供详细异常信息
     *   Files.exists(Path)                                 // 判断是否存在
     *   Files.createFile(Path)                             // 创建文件（已存在则抛异常）
     *   Files.createDirectory(Path)                        // 创建单级目录
     *   Files.createDirectories(Path)                      // 创建多级目录
     *   Files.delete(Path)                                 // 删除（不存在则抛异常，比File.delete()更安全）
     *   Files.move(Path, Path)                             // 移动/重命名（比File.renameTo()更可靠）
     *   Files.copy(Path, Path)                             // 复制文件
     *   Files.size(Path)                                   // 获取文件大小
     *   Files.isDirectory(Path)                            // 判断是否为目录
     *   Files.isRegularFile(Path)                          // 判断是否为普通文件
     *   Files.list(Path)                                   // 列出目录内容（返回Stream<Path>）
     *   Files.walk(Path)                                   // 递归遍历目录（返回Stream<Path>）
     *
     * File类 vs NIO.2 对比：
     * - File类操作失败时只返回boolean，无法知道失败原因
     * - NIO.2的Files类操作失败时抛出详细异常（如NoSuchFileException、AccessDeniedException）
     * - NIO.2的Files类支持更多选项参数（如StandardCopyOption、StandardOpenOption）
     * - 新代码推荐使用NIO.2，但了解File类仍有必要（大量现有代码使用File）
     */

    // 本章节所有文件/目录操作的测试目录
    static final String TEST_DIR = "D:\\project\\java_project\\src\\My_Java_Lessons.Section12\\TestRunningFiles";

    public static void main(String[] args) throws IOException {
        // ======================================================================
        // 示例1：创建File对象的三种方式（12.3.1）
        // ======================================================================
        System.out.println("===== 示例1：创建File对象的三种方式 =====");

        // 方式一：File(String pathname)
        //   直接传入完整路径字符串，可以是绝对路径也可以是相对路径
        File f1 = new File(TEST_DIR + "\\demo.txt");
        System.out.println("方式一 pathname: " + f1.getPath());

        // 方式二：File(String parent, String child)
        //   父目录路径 + 文件名分开写，拼接更清晰，不容易出错
        File f2 = new File(TEST_DIR, "demo.txt");
        System.out.println("方式二 parent+child: " + f2.getPath());

        // 方式三：File(File parent, String child)
        //   先用父目录创建 File 对象，再拼接子文件名
        //   适合需要对父目录做额外操作的场景（如检查父目录是否存在）
        File parentDir = new File(TEST_DIR);
        File f3 = new File(parentDir, "demo.txt");
        System.out.println("方式三 File+child: " + f3.getPath());

        // 路径相关方法对比
        System.out.println("\n--- 路径相关方法对比 ---");
        System.out.println("getPath()          : " + f1.getPath());           // 构造时传入的原始路径
        System.out.println("getAbsolutePath()  : " + f1.getAbsolutePath());   // 完整的绝对路径
        System.out.println("getParent()        : " + f1.getParent());         // 父目录路径
        System.out.println("getName()          : " + f1.getName());           // 文件/目录名称

        // 拓展：相对路径 vs 绝对路径
        File relative = new File("src/My_Java_Lessons.Section12/TestRunningFiles/demo.txt");  // 相对路径（相对于程序运行目录）
        File absolute = new File(TEST_DIR, "demo.txt");                        // 绝对路径（从盘符开始）
        System.out.println("\n相对路径: " + relative.getPath());
        System.out.println("绝对路径: " + absolute.getAbsolutePath());
        System.out.println("isAbsolute(): relative=" + relative.isAbsolute()
                + ", absolute=" + absolute.isAbsolute());
        // 注意：相对路径的最终位置取决于程序从哪个目录启动（如IDE的工作目录），容易出问题
        //       实际开发中建议使用绝对路径，避免歧义

        // ======================================================================
        // 示例2：文件操作（12.3.2）
        // ======================================================================
        System.out.println("\n===== 示例2：文件操作 =====");

        File testFile = new File(TEST_DIR, "test_file.txt");

        // --- 创建文件 ---
        // createNewFile()：文件不存在时创建，返回 true；已存在则返回 false
        // 注意：如果父目录（TestRunningFiles）不存在，会抛出 IOException
        if (testFile.createNewFile()) {
            System.out.println("文件创建成功：" + testFile.getName());
        } else {
            System.out.println("文件已存在：" + testFile.getName());
        }

        // --- 获取文件信息 ---
        System.out.println("\n--- 文件信息 ---");
        System.out.println("exists()        : " + testFile.exists());          // 文件是否存在
        System.out.println("isFile()        : " + testFile.isFile());          // 是否为文件（而非目录）
        System.out.println("isDirectory()   : " + testFile.isDirectory());     // 是否为目录
        System.out.println("isHidden()      : " + testFile.isHidden());        // 是否隐藏文件
        System.out.println("canRead()       : " + testFile.canRead());         // 是否可读
        System.out.println("canWrite()      : " + testFile.canWrite());        // 是否可写
        System.out.println("canExecute()    : " + testFile.canExecute());      // 是否可执行
        System.out.println("length()        : " + testFile.length() + " 字节");  // 文件大小（字节）
        System.out.println("lastModified()  : " + testFile.lastModified());    // 最后修改时间（毫秒时间戳）
        // lastModified() 返回的是从 1970-01-01 00:00:00 UTC 到现在的毫秒数
        // 如需转换为可读格式，可使用 SimpleDateFormat（书本写法）或 java.time（现代写法，见 FileTest.java）

        // --- 删除文件 ---
        // delete()：删除成功返回 true，失败返回 false
        //   失败原因可能是：文件不存在、文件被占用、权限不足等
        if (testFile.delete()) {
            System.out.println("\n文件删除成功：" + testFile.getName());
        } else {
            System.out.println("\n文件删除失败：" + testFile.getName());
        }

        // ======================================================================
        // 示例3：目录操作（12.3.3）
        // ======================================================================
        System.out.println("\n===== 示例3：目录操作 =====");

        // --- 创建目录 ---
        // mkdir()：创建单级目录，要求父目录已存在，否则返回 false
        File singleDir = new File(TEST_DIR, "SingleDir");
        if (singleDir.mkdir()) {
            System.out.println("mkdir() 创建单级目录成功：" + singleDir.getName());
        } else {
            System.out.println("mkdir() 失败（已存在或父目录不存在）：" + singleDir.getName());
        }

        // mkdirs()：创建多级目录，自动创建所有不存在的父目录
        //   例如创建 a/b/c，如果 a 和 b 都不存在，mkdirs() 会一并创建
        File multiDir = new File(TEST_DIR, "Level1\\Level2\\Level3");
        if (multiDir.mkdirs()) {
            System.out.println("mkdirs() 创建多级目录成功：" + multiDir.getPath());
        } else {
            System.out.println("mkdirs() 失败（已存在）：" + multiDir.getPath());
        }

        // --- 列出目录内容 ---
        // list()：返回子项名称字符串数组；listFiles()：返回子项 File 对象数组
        // 注意：如果 File 不代表目录或目录不存在，这两个方法返回 null，必须判空！
        File dir = new File(TEST_DIR);
        System.out.println("\n--- list() 列出目录名称 ---");
        String[] names = dir.list();
        if (names != null) {
            for (String name : names) {
                System.out.println("  " + name);
            }
            System.out.println("共 " + names.length + " 项");
        }

        // listFiles() 返回 File 对象，可以进一步调用 isFile()/isDirectory() 判断类型
        System.out.println("\n--- listFiles() 列出详细信息 ---");
        File[] items = dir.listFiles();
        if (items != null) {
            for (File item : items) {
                String type = item.isDirectory() ? "[目录]" : "[文件]";
                System.out.println("  " + type + " " + item.getName());
            }
        }

        // listFiles(FileFilter)：使用过滤器只列出符合条件的项
        // FileFilter 是函数式接口，可以用 Lambda 表达式简化
        // 下面只列出目录（过滤掉文件）
        System.out.println("\n--- listFiles(FileFilter) 只列出目录 ---");
        File[] onlyDirs = dir.listFiles(File::isDirectory);       // 方法引用，等价于 f -> f.isDirectory()
        if (onlyDirs != null) {
            for (File d : onlyDirs) {
                System.out.println("  [目录] " + d.getName());
            }
        }

        // --- 磁盘空间信息 ---
        // 这些方法作用于磁盘分区（根目录），而非普通文件夹
        System.out.println("\n--- 磁盘空间信息 ---");
        File drive = new File("C:\\");
        long totalGB = drive.getTotalSpace() / (1024 * 1024 * 1024);        // 总空间（GB）
        long freeGB = drive.getFreeSpace() / (1024 * 1024 * 1024);          // 未分配空间（GB）
        long usableGB = drive.getUsableSpace() / (1024 * 1024 * 1024);      // 可用空间（GB）
        System.out.println("C盘总空间：" + totalGB + " GB");
        System.out.println("C盘未分配：" + freeGB + " GB");
        System.out.println("C盘可用：" + usableGB + " GB");

        // --- 删除目录 ---
        // delete() 只能删除空目录，非空目录需要先递归删除其中所有内容
        singleDir.delete();     // 空目录，可以直接删除

        // 递归删除多级目录：从最深层开始，逐层往上删
        deleteRecursively(new File(TEST_DIR, "Level1"));
        System.out.println("\n多级目录 Level1/Level2/Level3 已递归删除");

        // ======================================================================
        // 示例4：列出系统根目录（静态方法）
        // ======================================================================
        System.out.println("\n===== 示例4：系统根目录 =====");
        // File.listRoots() 是静态方法，列出系统中所有可用的文件系统根目录
        //   Windows 下通常是 C:\、D:\ 等盘符
        //   Linux/macOS 下通常只有 /
        File[] roots = File.listRoots();
        for (File root : roots) {
            System.out.println("  " + root.getPath());
        }
    }

    /**
     * 递归删除目录及其所有内容
     * <p>
     * 原理：delete() 只能删除空目录，所以需要先递归删除目录中的所有文件和子目录，
     * 最后再删除目录本身。
     * <p>
     * 拓展：NIO.2 提供了更简洁的方式（Java 7+）：
     * Files.walkFileTree(path, new SimpleFileVisitor<>() { ... });
     */
    static void deleteRecursively(File file) {
        if (file.isDirectory()) {
            File[] children = file.listFiles();
            if (children != null) {
                for (File child : children) {
                    deleteRecursively(child);    // 递归删除子项
                }
            }
        }
        file.delete();                           // 删除文件或空目录
    }
}
