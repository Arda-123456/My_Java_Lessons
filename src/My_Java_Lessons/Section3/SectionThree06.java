package My_Java_Lessons.Section3;

import java.util.Scanner;

/**
 * SectionThree06 - do-while 循环语句示例
 * 知识点：do-while 循环是先执行后判断的循环结构
 * - 语法：do { 循环体 } while (条件表达式);
 * - 执行流程：先执行一次循环体，然后判断条件表达式，如果为 true 则继续执行循环体，直到条件为 false
 * - 特点：
 *   - 先执行后判断
 *   - 最少执行次数：1 次（无论条件是否为 true，循环体至少会执行一次）
 *   - 适用于需要至少执行一次的场景
 * - 注意：while 后面有分号，这是 do-while 循环的语法要求
 * 
 * while 与 do-while 的区别：
 * - while：先判断后执行，可能一次都不执行
 * - do-while：先执行后判断，至少执行一次
 */
public class SectionThree06 {
    /**
     * 主方法 - 程序的入口点
     */
    public static void main(String[] args) {
        // 初始化循环变量 x，从 1 开始
        int x = 1;
        
        // 初始化累加和变量 sum，用于存储累加的结果
        int sum = 0;
        
        // 创建 Scanner 扫描器对象，用于接收控制台输入
        Scanner sc = new Scanner(System.in);
        
        // 提示用户输入
        System.out.println("请输入一个数，程序将从 1 开始累加数到输入的数");
        
        // 获取用户在控制台输入的整数，作为累加的上限
        int z = sc.nextInt();
        
        // do-while 循环：先执行循环体，然后判断条件
        // 与 while 循环的区别：do-while 至少会执行一次循环体
        // 最少执行次数：1 次（即使条件一开始就为 false，循环体也会执行一次）
        do {
            // 输出当前状态信息，展示循环执行过程
            // 此时循环体正在执行
            System.out.println("判断值为真，此时 sum=" + sum + "，x=" + x);
            
            // 累加操作：将 x 的值加到 sum 上
            // sum = sum + x 也可以写作 sum += x
            sum = sum + x;
            
            // 循环变量自增：x 的值加 1
            // 这一步非常重要，如果没有这行代码，会造成死循环
            x++;
        } while (x <= z);  // 注意：while 后面有分号，这是 do-while 循环的语法要求
        // 当条件 x <= z 为 false 时，循环结束
        
        // 当循环结束时，输出最终结果
        // \n 是换行符，用于在输出中换行
        System.out.println("判断值为假，此时 sum=" + sum + "，x=" + x + "\n系统已退出循环");
        
        // 关闭 Scanner 对象，释放资源
        sc.close();
    }
}
