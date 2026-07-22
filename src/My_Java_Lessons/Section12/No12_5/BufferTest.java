package My_Java_Lessons.Section12.No12_5;

import java.io.*;

/**
 * 缓冲字符流示例：演示 BufferedWriter / BufferedReader 的使用
 * <p>
 * BufferedWriter 为 FileWriter 增加缓冲功能，减少底层 I/O 次数
 * BufferedReader 为 FileReader 增加缓冲功能，且提供 readLine() 按行读取
 */
public class BufferTest {
    public static void main(String[] args) {
        String[] content = {"Hello"," ","World"," ", "This"," ", "Is"," ", "A"," ", "Test"," ","!"};
        File file = new File("D:\\project\\java_project\\src\\Section12\\TestRunningFiles\\word.txt");

        // ==================== 写入文件 ====================
        try{
            FileWriter fw = new FileWriter(file);                // 内层：字符输出流
            BufferedWriter bw = new BufferedWriter(fw);           // 外层：缓冲字符输出流，包装 FileWriter
            for(int i = 0; i < content.length; i++){
                bw.write(content[i]);     // write(String)：写入字符串到缓冲区
                bw.newLine();             // newLine()：写入平台相关的换行符（Windows: \r\n, Linux: \n）
            }
            // 关闭顺序：先关外层包装流，再关内层流
            // bw.close() 会先 flush 缓冲区（将缓冲中的数据写入文件），再自动关闭 fw
            // 如果先关 fw，bw 缓冲区中的数据可能丢失！
            bw.close();    // 先关外层（自动 flush + 关闭内层）
            fw.close();    // 再关内层（此时已关闭，相当于空操作）
            // 拓展：现代写法推荐 try-with-resources，自动按正确顺序关闭：
            // try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) { ... }
        }catch (IOException e){
            e.printStackTrace();
        }
        // ==================== 读取文件 ====================
        try {
            FileReader fr = new FileReader(file);                // 内层：字符输入流
            BufferedReader br = new BufferedReader(fr);           // 外层：缓冲字符输入流，包装 FileReader
            String s = null;
            int i = 0;
            // readLine()：读取一行文本（不包含换行符），到达末尾返回 null
            // 这是 BufferedReader 最重要的独有方法
            while ((s = br.readLine()) != null){
                i++;
                System.out.println("Line " + i + ": " + s);
            }
            // 关闭顺序同上：先关外层，再关内层
            br.close();    // 先关外层
            fr.close();    // 再关内层
        }catch (IOException e){
            e.printStackTrace();
        }
    }

}
