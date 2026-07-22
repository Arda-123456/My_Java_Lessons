package My_Java_Lessons.Section3.Section08_Example;

import java.util.Scanner;

/**
 * SectionThree0802 - while 循环嵌套示例
 * 
 * 知识点：while 循环的嵌套
 * - 定义：在一个 while 循环体内嵌套另一个 while 循环
 * - 执行流程：
 *   1. 外层 while 循环判断条件 i < 0
 *   2. 如果外层条件为 true，执行外层循环体
 *   3. 内层 while 循环判断条件 j > 0
 *   4. 如果内层条件为 true，执行内层循环体，直到 j <= 0
 *   5. 内层循环结束后，执行外层循环体的剩余部分
 *   6. i 自增，回到步骤 1
 *   7. 直到外层条件 i < 0 为 false
 * 
 * 程序功能：
 * - 用户输入 i（负数）和 j（正数）
 * - 外层循环：当 i < 0 时继续
 * - 内层循环：当 j > 0 时继续，每次 j 减 1
 * - 内层循环结束后，i 自增 1
 * - 当 i >= 0 时，外层循环结束
 */
public class SectionThree0802 {
    /**
     * 主方法 - 程序的入口点
     * 功能：演示 while 循环嵌套的执行流程
     */
    public static void main(String[] args) {
        // 创建 Scanner 扫描器对象，用于接收控制台输入
        Scanner sc = new Scanner(System.in);
        
        // 声明两个循环变量 i 和 j
        // i：外层循环变量
        // j：内层循环变量
        int i, j;
        
        // 提示用户输入 i 的值
        // i 应该是一个负数（< 0），这样外层 while 循环才会执行
        System.out.println("请输入 i 的值（< 0），i 开始自增");
        
        // 获取用户输入的 i 值
        i = sc.nextInt();
        
        // 提示用户输入 j 的值
        // j 应该是一个正数（> 0），这样内层 while 循环才会执行
        System.out.println("请输入 j 的值（> 0），j 开始自减");
        
        // 获取用户输入的 j 值
        j = sc.nextInt();
        
        // 外层 while 循环：当 i < 0 时执行循环体
        // 每次循环 i 会自增 1，直到 i >= 0 时循环结束
        while (i < 0) {
            // 内层 while 循环：当 j > 0 时执行循环体
            // 每次循环 j 会减 1，直到 j <= 0 时循环结束
            // 注意：内层循环只在第一次外层循环时完整执行
            // 后续外层循环时，j 已经 <= 0，内层循环不会执行
            while (j > 0) {
                // 输出内层循环的执行状态
                // 显示 j 满足条件（j > 0）
                System.out.println("j 满足条件，j=" + j);
                
                // j 自减 1
                // j -= 1 等价于 j = j - 1
                j -= 1;
            }
            
            // 内层循环结束后，执行外层循环体的剩余部分
            // 此时 j 已经 <= 0，不满足内层循环条件
            // 输出当前 i 和 j 的值
            System.out.println("j 不满足条件，i 满足条件，i=" + i + " " + "j=" + j);
            
            // i 自增 1
            // i += 1 等价于 i = i + 1
            i += 1;
        }
        
        // 外层循环结束后，输出最终状态
        // 此时 i >= 0，不满足外层循环条件
        System.out.println("i 不满足条件，i=" + i + " " + "j=" + j);
        
        // 程序结束
    }
}