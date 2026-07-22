package My_Java_Lessons.Section3.Section08_Example;

import java.util.Scanner;

/**
 * SectionThree0803 - while 循环嵌套 for 循环示例
 * 
 * 知识点：while 循环与 for 循环的嵌套
 * - 定义：在 while 循环体内嵌套 for 循环
 * - 执行流程：
 *   1. while 循环判断条件 i < 10
 *   2. 如果 while 条件为 true，执行 while 循环体
 *   3. for 循环初始化：j = 0
 *   4. for 循环判断条件 j < 10
 *   5. 如果 for 条件为 true，执行 for 循环体
 *   6. for 循环更新：j++
 *   7. 回到步骤 4，直到 for 条件为 false
 *   8. for 循环结束后，执行 while 循环体的剩余部分
 *   9. i 自增，回到步骤 1
 *   10. 直到 while 条件 i < 10 为 false
 * 
 * 程序功能：
 * - 用户输入一个小于 10 的数 i
 * - 外层 while 循环：当 i < 10 时继续
 * - 内层 for 循环：j 从 0 到 9，共执行 10 次
 * - 每轮 while 循环，for 循环都会完整执行一遍
 * - 当 i >= 10 时，while 循环结束
 */
public class SectionThree0803 {
    /**
     * 主方法 - 程序的入口点
     * 功能：演示 while 循环嵌套 for 循环的执行流程
     */
    public static void main(String[] args) {
        // 声明循环变量 i 和 j
        // i：外层 while 循环变量
        // j：内层 for 循环变量
        int i;
        int j;
        
        // 创建 Scanner 扫描器对象，用于接收控制台输入
        Scanner sc = new Scanner(System.in);
        
        // 提示用户输入
        // 用户应该输入一个小于 10 的数，这样 while 循环才会执行
        System.out.println("请输入一个小于 10 的数");
        
        // 获取用户输入的 i 值
        i = sc.nextInt();
        
        // 外层 while 循环：当 i < 10 时执行循环体
        // 每次循环 i 会自增 1，直到 i >= 10 时循环结束
        while (i < 10) {
            // 内层 for 循环：j 从 0 到 9
            // - 初始化：j = 0，循环变量 j 从 0 开始
            // - 条件：j < 10，当 j 小于 10 时继续循环
            // - 更新：j++（在每次循环体执行后），j 自增 1
            // for 循环会完整执行 10 次（j = 0, 1, 2, ..., 9）
            for (j = 0; j < 10; j++) {
                // 输出当前循环状态
                // 显示 i 和 j 都满足条件
                // 例如：i=5, j=3 时，输出"i 满足条件，j 满足条件，此时 i=5 j=3"
                System.out.println("i 满足条件，j 满足条件，此时 i=" + i + " j=" + j);
            }
            
            // for 循环结束后，执行 while 循环体的剩余部分
            // 此时 j = 10（for 循环最后一次执行 j++ 后的值），不满足 for 循环条件 j < 10
            // 输出当前 i 和 j 的值，说明 for 循环已结束
            System.out.println("j 不满足条件，跳出 for 循环进入下一个 while 循环，此时，i=" + i + " j=" + j);
            
            // i 自增 1
            // i++ 等价于 i = i + 1
            // 准备下一次 while 循环
            i++;
        }
        
        // while 循环结束后，输出最终状态
        // 此时 i >= 10，不满足 while 循环条件
        // j 的值保持为 10（最后一次 for 循环结束时的值）
        System.out.println("i 不满足条件，此时 i=" + i + "，j 未能进入 for 循环初始化");
        
        // 程序结束
    }
}
