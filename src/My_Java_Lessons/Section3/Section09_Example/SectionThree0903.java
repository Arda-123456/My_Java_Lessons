package My_Java_Lessons.Section3.Section09_Example;

/**
 * SectionThree0903 - break 语句示例：for 循环中使用 break
 * 
 * 知识点：break 语句在 for 循环中的使用
 * - break 语句用于立即终止循环
 * - 当满足某个条件时，使用 break 可以提前结束循环
 * - break 会跳出整个循环，不再执行循环的任何部分
 * 
 * 程序功能：
 * - 循环变量 i 从 1 到 10
 * - 当遇到第一个偶数时，输出该偶数并跳出循环
 * - 结果：只输出第一个偶数 2
 */
public class SectionThree0903 {
    /**
     * 主方法 - 程序的入口点
     * 功能：演示在 for 循环中使用 break 语句
     */
    public static void main(String[] args) {
        // for 循环：i 从 1 到 10
        // - 初始化：int i = 1，循环变量 i 从 1 开始
        // - 条件：i <= 10，当 i 小于等于 10 时继续循环
        // - 更新：i++，每次循环后 i 增加 1
        for (int i = 1; i <= 10; i++) {
            
            // if 条件判断：检查 i 是否为偶数
            // i % 2 是取余运算，如果 i 除以 2 的余数为 0，则 i 是偶数
            if (i % 2 == 0) {
                // 如果 i 是偶数，输出 i 的值
                System.out.print(i);
                
                // break 语句：立即跳出 for 循环
                // 一旦找到第一个偶数，就结束整个循环
                // 后续的 i 值（3, 4, 5, ... , 10）都不会再处理
                break;
            }
            // 如果 i 是奇数，不执行任何操作，继续下一次循环
        }
        // 循环结束，程序结束
        // 输出结果：2（第一个偶数）
    }
}
