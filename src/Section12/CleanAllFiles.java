package Section12;

import java.io.File;
import java.io.IOException;

/**
 * 一键清空测试文件夹
 * <p>
 * 功能：递归删除 TestRunningFiles 目录下的所有文件和子目录，但保留目录本身。
 * <p>
 * 注意：File.delete() 只能删除文件或空目录，非空目录必须先递归删除其中所有内容。
 */
public class CleanAllFiles {
    public static void main(String[] args) {
        // 要清空的测试文件夹
        File testDir = new File("D:\\project\\java_project\\src\\Section12\\TestRunningFiles");

        if (!testDir.exists()) {
            System.out.println("目录不存在：" + testDir.getAbsolutePath());
            return;
        }

        if (!testDir.isDirectory()) {
            System.out.println("路径不是目录：" + testDir.getAbsolutePath());
            return;
        }

        // 列出目录下的所有内容（文件和子目录）
        File[] contents = testDir.listFiles();
        if (contents == null || contents.length == 0) {
            System.out.println("目录已经是空的，无需清理");
            return;
        }

        System.out.println("开始清空目录：" + testDir.getAbsolutePath());
        int count = 0;

        // 遍历并递归删除每个子项
        for (File item : contents) {
            if (deleteRecursively(item)) {
                count++;
                System.out.println("  已删除：" + item.getName());
            } else {
                System.out.println("  删除失败：" + item.getName());
            }
        }

        System.out.println("清理完成！共删除 " + count + " 项");
    }

    /**
     * 递归删除文件或目录
     * <p>
     * 处理逻辑：
     * 1. 如果是文件 → 直接 delete()
     * 2. 如果是目录 → 先递归删除所有子项，再删除目录本身
     *
     * @param file 要删除的文件或目录
     * @return true 表示删除成功，false 表示失败
     */
    static boolean deleteRecursively(File file) {
        if (file.isDirectory()) {
            // 是目录：先递归删除目录中的所有子项
            File[] children = file.listFiles();
            if (children != null) {
                for (File child : children) {
                    deleteRecursively(child);    // 递归删除子项
                }
            }
        }
        // 删除文件，或者删除已经清空的目录
        return file.delete();
    }
}
