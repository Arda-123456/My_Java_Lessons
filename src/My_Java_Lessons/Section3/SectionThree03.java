package My_Java_Lessons.Section3;

import java.util.Scanner;

/**
 * SectionThree03 - if-else if-else 多分支条件判断语句示例
 * 知识点：if-else if-else 语句用于处理多个条件的情况
 * - 语法：if (条件 1) { 执行体 1 } else if (条件 2) { 执行体 2 } else { 执行体 3 }
 * - 从上到下依次判断每个条件
 * - 当某个条件为 true 时，执行对应的执行体，然后跳出整个判断结构
 * - 如果所有条件都为 false，则执行 else 分支
 * - else if 可以有多个，else 分支是可选的
 */
public class SectionThree03 {
    /**
     * 主方法 - 程序的入口点
     */
    public static void main(String[] args) {
        // 提示用户输入
        System.out.println("请输入一个 0 到 30 之间的数");
        
        // 创建 Scanner 扫描器对象，用于接收控制台输入
        Scanner sc = new Scanner(System.in);
        
        // 获取用户在控制台输入的整数
        int a = sc.nextInt();
        
        // if-else if-else 多分支条件判断
        // 按照从上到下的顺序依次判断每个条件
        if (a < 10) {
            // 当条件 a < 10 为 true 时，输出此信息
            // 如果执行了这个分支，就不会再判断后面的 else if 和 else
            System.out.println("您输入的数小于 10");
        } else if (a < 20) {
            // 当条件 a < 10 为 false 且 a < 20 为 true 时，输出此信息
            // 此时 a 的范围实际上是 10 <= a < 20
            System.out.println("您输入的数大于 10 小于 20");
        } else {
            // 当以上所有条件都为 false 时，输出此信息
            // 此时 a 的范围是 a >= 20
            System.out.println("您输入的数大于 20");
        }
        
        // 关闭 Scanner 对象，释放资源
        sc.close();
    }
}
