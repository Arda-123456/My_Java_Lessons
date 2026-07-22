package My_Java_Lessons.Section3;

import java.util.Scanner;

/**
 * SectionThree02 - if-else 条件判断语句示例
 * 知识点：if-else 语句是二选一的条件判断语句
 * - 语法：if (条件表达式) { 执行体 1 } else { 执行体 2 }
 * - 当条件表达式为 true（真）时，执行执行体 1
 * - 当条件表达式为 false（假）时，执行执行体 2
 * - if 和 else 两个分支中有且只有一个会被执行
 */
public class SectionThree02 {
    /**
     * 主方法 - 程序的入口点
     */
    public static void main(String[] args) {
        // 提示用户输入
        System.out.println("请输入一个 0 到 20 之间的数");
        
        // 创建 Scanner 扫描器对象，用于接收控制台输入
        Scanner sc = new Scanner(System.in);
        
        // 获取用户在控制台输入的整数
        int a = sc.nextInt();
        
        // if-else 条件判断
        // 如果 a 小于 10，执行 if 分支；否则执行 else 分支
        if (a < 10) {
            // 当条件 a < 10 为 true 时，输出此信息
            System.out.println("您输入的数小于 10");
        } else {
            // 当条件 a < 10 为 false 时（即 a >= 10），输出此信息
            System.out.println("您输入的数大于 10");
        }
        
        // 关闭 Scanner 对象，释放资源
        sc.close();
    }
}
