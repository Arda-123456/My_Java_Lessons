package My_Java_Lessons.Section3.Section09_Example;

/**
 * SectionThree0904 - continue 语句示例：while 循环中使用 continue
 * 
 * 知识点：continue 语句
 * - 作用：跳过当前循环的剩余语句，直接进入下一次循环
 * - 与 break 的区别：
 *   - break：跳出整个循环，终止循环
 *   - continue：跳过本次循环，继续下一次循环
 * - 常用于过滤某些不符合条件的情况
 * 
 * 程序功能：
 * - 输出 100 以内的所有奇数
 * - 当遇到偶数时，使用 continue 跳过，不执行后续的输出语句
 * - 当遇到奇数时，正常输出
 */
public class SectionThree0904 {
    /**
     * 主方法 - 程序的入口点
     * 功能：演示在 while 循环中使用 continue 语句输出 100 以内的奇数
     */
    public static void main(String[] args) {
        // 声明并初始化循环变量 count，从 1 开始
        int count = 1;
        
        // while 循环：当 count 小于等于 100 时继续循环
        // 特点：先判断条件，后执行循环体
        while (count <= 100) {
            
            // if 条件判断：检查 count 是否为偶数
            // count % 2 是取余运算，如果 count 除以 2 的余数为 0，则 count 是偶数
            if (count % 2 == 0) {
                // 如果 count 是偶数，输出提示信息
                System.out.println(count + "是偶数，跳过本次循环");
                
                // count 自增，准备下一次循环
                count++;
                
                // continue 语句：跳过当前循环的剩余语句，直接进入下一次循环
                // 下面的"输出奇数"语句不会被执行
                // 程序会回到 while 条件判断处，开始下一次循环
                continue;
            }
            
            // 只有当 count 是奇数时，才会执行到这里
            // 输出奇数
            System.out.println("输出奇数：" + count);
            
            // count 自增，准备下一次循环
            count++;
        }
        // 循环结束，程序结束
        // 输出结果：1, 3, 5, 7, ..., 99（所有 100 以内的奇数）
    }
}
