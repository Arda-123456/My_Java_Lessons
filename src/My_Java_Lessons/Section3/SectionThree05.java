package My_Java_Lessons.Section3;

import java.util.Scanner;

/**
 * SectionThree05 - while 循环语句示例
 * 知识点：while 循环是先判断后执行的循环结构
 * - 语法：while (条件表达式) { 循环体 }
 * - 执行流程：先判断条件表达式，如果为 true 则执行循环体，然后再次判断，直到条件为 false
 * - 特点：
 *   - 先判断后执行
 *   - 最少执行次数：0 次（如果初始条件为 false，循环体一次都不会执行）
 *   - 适用于循环次数未知的情况
 * - 注意：循环体内必须有改变条件表达式的语句，否则会造成死循环
 */
public class SectionThree05 {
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
        
        // while 循环：当 x 小于等于 z 时，执行循环体
        // 条件表达式 x <= z 的结果是布尔值（true 或 false）
        // while 循环的特点：先判断条件，条件为 true 才执行循环体
        // 最少执行次数：0 次（如果一开始 x > z，循环体一次都不会执行）
        while (x <= z) {
            // 输出当前状态信息，展示循环执行过程
            // 此时条件为 true，循环正在执行
            System.out.println("判断值为真，此时 sum=" + sum + "，x=" + x);
            
            // 累加操作：将 x 的值加到 sum 上
            // sum = sum + x 也可以写作 sum += x
            sum = sum + x;
            
            // 循环变量自增：x 的值加 1
            // 这一步非常重要，如果没有这行代码，x 的值永远不会改变
            // 条件 x <= z 将永远为 true，造成死循环
            x++;
        }
        
        // 当循环结束时（条件 x <= z 为 false），输出最终结果
        // \n 是换行符，用于在输出中换行
        System.out.println("判断值为假，此时 sum=" + sum + "，x=" + x + "\n系统已退出循环");
        
        // 关闭 Scanner 对象，释放资源
        sc.close();
    }
}
