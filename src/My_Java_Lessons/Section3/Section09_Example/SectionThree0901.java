package My_Java_Lessons.Section3.Section09_Example;

import java.util.Scanner;

/**
 * SectionThree0901 - break 语句示例：猜数字游戏
 * 
 * 知识点 1：break 语句
 * - 作用：终止循环或 switch 语句
 * - 在循环中使用 break 时，会立即跳出整个循环，不再执行循环的任何部分
 * - 常用于满足某个条件时提前结束循环
 * 
 * 知识点 2：while 循环与 if 条件判断的结合使用
 * - while 循环提供重复执行的能力
 * - if 条件判断提供分支选择的能力
 * - break 语句提供提前终止的能力
 * 
 * 游戏规则：
 * - 玩家 a 输入一个目标数字
 * - 玩家 b 有 10 次机会猜测这个数字
 * - 每次猜测后，系统会提示"猜大了"、"猜小了"或"猜对了"
 * - 如果猜对了，使用 break 跳出循环，游戏结束
 * - 如果 10 次都没猜对，循环自然结束
 */
public class SectionThree0901 {
    /**
     * 主方法 - 程序的入口点
     * 功能：实现一个简单的猜数字游戏
     */
    public static void main(String[] args) {
        // 声明并初始化计数器变量，用于记录玩家 b 的猜测次数
        int count = 0;
        
        // 创建 Scanner 扫描器对象，用于接收控制台输入
        Scanner sc = new Scanner(System.in);
        
        // 提示玩家 a 输入目标数字
        System.out.println("玩家 a 输入数字");
        
        // 获取玩家 a 输入的目标数字
        // 这个数字将被玩家 b 猜测
        int a = sc.nextInt();
        
        // while 循环：玩家 b 开始猜测
        // 条件：count < 10，表示最多有 10 次猜测机会
        // 当 count 达到 10 时，循环自动结束
        while (count < 10) {
            // 提示玩家 b 输入猜测的数字
            System.out.println("玩家 b 输入数字猜测 a 输入的是多少");
            
            // 获取玩家 b 输入的猜测数字
            int b = sc.nextInt();
            
            // if-else if-else 多分支条件判断
            // 比较玩家 b 的猜测数字和目标数字
            
            if (a > b) {
                // 如果目标数字大于猜测数字，提示"猜小了"
                // 然后循环继续，玩家可以再次猜测
                System.out.println("猜小了");
            } else if (a < b) {
                // 如果目标数字小于猜测数字，提示"猜大了"
                // 然后循环继续，玩家可以再次猜测
                System.out.println("猜大了");
            } else {
                // 如果目标数字等于猜测数字，提示"猜对了"
                System.out.println("猜对了，玩家 a 输入的是：" + a);
                
                // break 语句：立即跳出 while 循环
                // 游戏结束，不再执行后续的猜测
                break;
            }
            
            // 每轮猜测结束，计数器加 1
            // 记录玩家 b 已经猜测了一次
            count++;
        }
        
        // 循环结束后，关闭 Scanner 对象，释放资源
        sc.close();
    }
}

