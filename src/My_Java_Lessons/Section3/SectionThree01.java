package My_Java_Lessons.Section3;

import java.util.Scanner;

/**
 * SectionThree01 - if 条件判断语句示例
 * 知识点：if 语句是最基本的条件判断语句
 * - 语法：if (条件表达式) { 执行体 }
 * - 当条件表达式为 true（真）时，执行大括号内的代码
 * - 当条件表达式为 false（假）时，跳过大括号内的代码
 * - 条件表达式的结果必须是布尔类型（boolean）
 */
public class SectionThree01 {
    /**
     * 主方法 - 程序的入口点
     */
    public static void main(String[] args) {
        // 提示用户输入
        System.out.println("请输入一个小于 10 的数");
        
        // 创建 Scanner 扫描器对象，用于接收控制台输入
        // Scanner 是 Java 内置的类，可以方便地获取用户输入
        Scanner sc = new Scanner(System.in);
        
        // 调用 sc.nextInt() 方法获取用户在控制台输入的整数
        // nextInt() 会等待用户输入并按下回车键
        int a = sc.nextInt();
        
        // if 条件判断：如果 a 小于 10，则执行大括号内的代码
        // 条件表达式 a < 10 的结果是布尔值（true 或 false）
        if (a < 10) {
            // 当条件为 true 时，输出提示信息
            // + 号用于连接字符串和变量
            System.out.println("您输入的数字是" + a + "，该数小于 10");
        }
        
        // 关闭 Scanner 对象，释放资源
        sc.close();
    }
}