package My_Java_Lessons.Section12.No12_3;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FileTest {
    public static void main(String[] args) {
        // 第一步：创建 File 对象
        // File(String pathname) 构造方法：传入一个路径字符串，创建一个 File 对象
        // 注意：这里只是在内存中创建一个"表示路径"的对象，并不会真正去磁盘上创建文件
        //       也就是说，即使这个路径对应的文件不存在，new File() 也不会报错
        File f = new File("D:\\project\\java_project\\src\\Section12\\TestRunningFiles\\Test.txt");

        // 第二步：判断文件是否存在
        // exists() 方法：检查这个路径在磁盘上是否真实存在
        //   true  = 文件/目录确实存在
        //   false = 不存在
        if (!f.exists()) {
            // ----- 文件不存在，尝试创建 -----
            System.out.println("File doesn't exist, creating a new file.");

            // createNewFile() 会抛出 IOException（检查异常），必须用 try-catch 处理
            // 常见原因：父目录不存在、没有写入权限、磁盘已满等
            try {
                // createNewFile() 的返回值：
                //   true  → 文件原本不存在，现在成功创建了
                //   false → 文件已经存在，没有做任何操作
                // 注意：如果路径中的父目录不存在（比如 TestRunningFiles 文件夹不存在），会直接抛出 IOException
                if (f.createNewFile()) {
                    System.out.println("File created successfully: " + f.getName());
                } else {
                    System.out.println("File already exists: " + f.getName());
                }
            } catch (IOException e) {
                // printStackTrace()：将异常的详细信息打印到控制台（标准错误流），方便调试
                //   输出内容包括：异常类型、异常消息、以及从哪行代码开始出错的调用链（堆栈跟踪）
                e.printStackTrace();

                // 关于 fillInStackTrace()：
                //   这个方法不是用来"打印"异常的，它的作用是重新填充堆栈跟踪信息
                //   通常只在自定义异常且需要隐藏调用来源时才使用，日常开发中不需要调用它
            }
        } else {
            // ----- 文件已存在，获取文件信息 -----
            System.out.println("File already exists.");

            // isFile() 方法：判断这个路径对应的是一个"文件"还是"目录"
            //   true  = 是一个文件
            //   false = 不是文件（可能是目录，也可能不存在）
            if (f.isFile()) {
                System.out.println("It's a file, readable.");

                // 获取文件的各种属性信息
                String fileName = f.getName();          // 文件名，如 "Test.txt"
                String filePath = f.getPath();          // 构造时传入的路径字符串
                boolean hidden = f.isHidden();          // 是否是隐藏文件
                long len = f.length();                  // 文件大小，单位是字节（byte）
                long fileTime = f.lastModified();       // 最后修改时间，单位是毫秒时间戳
                                                        // （从 1970-01-01 00:00:00 UTC 到现在的毫秒数）

                // 将毫秒时间戳格式化为人类可读的日期字符串
                // SimpleDateFormat 是书本写法，用指定的格式把 Date 对象转换为字符串
                //   "dd/MM/yyyy HH:mm:ss" 表示：日/月/年 时:分:秒
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
                Date date = new Date(fileTime);         // 用毫秒时间戳创建 Date 对象
                String formattedDate = sdf.format(date); // 按指定格式输出日期字符串

                // 拓展：现代写法（Java 8+）使用 java.time API 替代 SimpleDateFormat + Date
                // java.time 是更新的日期时间API，线程安全、设计更合理，后续会学到
                // var formatter = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
                // String formattedDate = java.time.Instant.ofEpochMilli(fileTime)
                //         .atZone(java.time.ZoneId.systemDefault())
                //         .toLocalDateTime().format(formatter);

                // 输出文件信息
                System.out.println("File name: " + fileName);
                System.out.println("File path: " + filePath);
                System.out.println("File hidden: " + hidden);
                System.out.println("File length: " + len);
                System.out.println("File last modified: " + formattedDate);

                // 第三步：删除文件
                // delete() 的返回值：
                //   true  → 删除成功
                //   false → 删除失败（可能原因：文件不存在、是目录且非空、权限不足等）
                //   注意：delete() 只能删除文件或者空目录，非空目录删不掉
                if (f.delete()) {
                    System.out.println("File deleted successfully: " + f.getName());
                } else {
                    System.out.println("File deleted failed: " + f.getName());
                }
            } else {
                // 路径存在但不是文件，说明它是一个目录（文件夹）
                System.out.println("It's a directory, not readable.");
            }
        }
    }
}
