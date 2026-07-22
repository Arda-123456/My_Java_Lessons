package My_Java_Lessons.Section12.No12_3;

import java.io.File;

public class FloderTest {
    public static void main(String[] args) {
        // 文件夹所在的父目录路径
        String path = "D:\\project\\java_project\\src\\Section12\\TestRunningFiles";

        // ======================================================================
        // 第一部分：创建/删除文件夹（toggle 切换）
        // ======================================================================
        // 先检查第一个文件夹是否存在，以此判断当前状态：
        //   不存在 → 首次运行，创建所有文件夹
        //   已存在 → 再次运行，删除所有文件夹
        File first = new File(path + "\\Folder0");

        if (!first.exists()) {
            // ----- 首次运行：创建 Folder0 ~ Folder10 -----
            for (int i = 0; i <= 10; i++) {
                File folder = new File(path + "\\Folder" + i);    // 拼接路径，如 ...\Folder0, ...\Folder1
                // mkdirs() 创建目录（包括所有不存在的父目录）
                // mkdir() 只能创建单级目录，父目录不存在时会失败
                if (folder.mkdirs()) {
                    System.out.println("Created: " + folder.getName());   // getName() 获取文件夹名
                } else {
                    System.out.println("Failed to create: " + folder.getName());
                }
            }
            System.out.println("Folders created successfully.");
        } else {
            // ----- 再次运行：删除 Folder0 ~ Folder10 -----
            for (int i = 0; i <= 10; i++) {
                File folder = new File(path + "\\Folder" + i);
                // delete() 只能删除文件或空目录，非空目录删不掉
                if (folder.delete()) {
                    System.out.println("Deleted: " + folder.getName());
                } else {
                    System.out.println("Failed to delete: " + folder.getName());
                }
            }
            System.out.println("Folders deleted successfully.");
        }

        // ======================================================================
        // 第二部分：列出目录内容
        // ======================================================================
        // listFiles() 返回目录下所有文件和子目录的 File 对象数组
        // 注意：如果路径不存在或不是目录，listFiles() 会返回 null，必须判空！
        File file = new File("D:\\project\\java_project\\src");
        File[] files = file.listFiles();
        if (files != null) {
            for (File floder : files) {       // 遍历每个文件/目录
                if (floder.isFile()) {        // isFile()：判断是否为文件
                    System.out.println(floder.getName() + " is a file.");
                } else if (floder.isDirectory()) {  // isDirectory()：判断是否为目录
                    System.out.println(floder.getName() + " is a folder.");
                }
            }
        } else {
            // listFiles() 返回 null 的常见原因：路径不存在、不是目录、没有读取权限
            System.out.println("Cannot list files: " + file.getPath() + " does not exist or is not a directory.");
        }
    }
}
