package My_Java_Lessons.Section12.No12_4;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * 文件读写程序：演示 FileWriter / FileReader 的综合应用
 * <p>
 * 功能菜单：
 * 1. 写入文件 —— 使用 FileWriter 追加模式写入用户输入的内容
 * 2. 读取文件 —— 使用 FileReader 读取并显示文件内容
 * 3. 重置文件 —— 删除文件并重新创建（清空内容）
 * 0. 退出程序
 */
public class ReadAndWrite {
    public static void main(String[] args) {
        while (true) {
            try {
                // 创建 File 对象，表示要操作的目标文件
                File file = new File("D:\\project\\java_project\\src\\Section12\\TestRunningFiles\\word.txt");

                // 如果文件不存在，先创建它
                // createNewFile()：文件不存在时创建并返回 true，已存在则返回 false
                if (!file.exists()) {
                    System.out.println("文件不存在");
                    file.createNewFile();
                    System.out.println("文件已创建");
                }
                System.out.println("请输入要执行的操作：1.写入文件 2.读取文件 3.格式化文件 0.退出程序 ");
                // Scanner(System.in)：创建连接键盘输入的 Scanner 对象
                // 注意：nextInt() 只读取数字，不会消耗行末的换行符，
                //       后续调用 next() 或 nextLine() 时可能会读到这个残留的换行符
                Scanner sc = new Scanner(System.in);
                int choice = sc.nextInt();
                switch (choice) {
                    case 1 -> {
                        System.out.println("写入文件, 请输入要写入的内容：");
                        // next() 只读取到第一个空格/换行为止，不能读取带空格的字符串
                        // 如需读取整行（含空格），可用 nextLine()，但要注意先消耗 nextInt() 残留的换行符
                        String tempStr = sc.next();
                        // FileWriter(file, true)：以追加模式打开，新内容写入文件末尾，不覆盖已有内容
                        // try-with-resources：try 块结束后自动调用 close()，无需手动关闭
                        try (FileWriter fw = new FileWriter(file, true)) {
                            fw.write(tempStr + "\n");
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        System.out.println("上述内容已成功写入文件中！");
                    }
                    case 2 -> {
                        // FileReader 未使用 try-with-resources，而是用传统的 try-catch-finally 手动关闭
                        // finally 块保证即使发生异常，fr.close() 也会被执行
                        FileReader fr = null;
                        if (file.length() == 0) {  // length() 返回文件大小（字节），为0表示空文件
                            System.out.println("文件为空！");
                        } else {
                            try {
                                fr = new FileReader(file);
                                char[] chars = new char[1024];
                                int hasRead = -1;
                                while ((hasRead = fr.read(chars)) != -1) {
                                    System.out.print("文件内容：" + new String(chars, 0, hasRead));
                                }
                            } catch (IOException e) {
                                e.printStackTrace();
                            } finally {
                                if (fr != null) {
                                    fr.close();
                                }
                            }
                        }
                    }
                    case 3 -> {
                        // 重置文件：先删除再依赖下次循环的 exists() 检查自动重建
                        System.out.println("确认重置文件吗？这将会删除文件并重新创建(y/n)");
                        if (sc.next().equalsIgnoreCase("y")) {
                            if (file.delete()) {
                                System.out.println("正在重置文件......");
                            } else {
                                System.out.println("文件重置失败！");
                            }
                        } else {
                            System.out.println("文件重置已取消！");
                        }
                    }
                    default -> {
                        // default 分支：输入非 1/2/3 的任何值都会进入这里，退出程序
                        System.out.println("退出程序！");
                        sc.close();
                        System.exit(0);
                    }
                }
            } catch (InputMismatchException ime) {
                // InputMismatchException：当 Scanner 读取的类型与期望不匹配时抛出
                //   例如 nextInt() 期望输入整数，用户却输入了字母
                // 注意：异常发生后 Scanner 缓冲区中的非法输入未被消耗，下次循环可能再次触发此异常
                System.out.println("输入的文本格式不正确，请重新输入......");
            } catch (IOException e) {
                // 捕获文件创建(createNewFile)等操作可能抛出的 IOException
                e.printStackTrace();
            }
        }
    }
}
