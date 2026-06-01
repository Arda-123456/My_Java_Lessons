package Section12.No12_3;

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
}
