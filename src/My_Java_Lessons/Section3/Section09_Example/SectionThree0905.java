package My_Java_Lessons.Section3.Section09_Example;

/**
 * SectionThree0905 - continue 语句示例：do-while 循环中使用 continue
 * 
 * 知识点：continue 语句在 do-while 循环中的使用
 * - continue 语句：跳过当前循环的剩余语句，直接进入下一次循环
 * - do-while 循环：先执行后判断，最少执行 1 次
 * - 在 do-while 循环中，continue 会跳转到 while 条件判断处
 * 
 * 程序功能：
 * - 输出 100 以内的所有奇数
 * - 当遇到偶数时，使用 continue 跳过，不执行后续的输出语句
 * - 与 SectionThree0904 的区别：使用 do-while 循环而非 while 循环
 */
public class SectionThree0905 {
    /**
     * 主方法 - 程序的入口点
     * 功能：演示在 do-while 循环中使用 continue 语句输出 100 以内的奇数
     */
    public static void main(String[] args) {
        // 声明并初始化循环变量 count，从 1 开始
        int count = 1;
        
        // do-while 循环：先执行循环体，然后判断条件
        // 特点：最少执行 1 次（无论条件是否为 true）
        do {
            // if 条件判断：检查 count 是否为偶数
            // count % 2 是取余运算，如果 count 除以 2 的余数为 0，则 count 是偶数
            if (count % 2 == 0) {
                // 如果 count 是偶数，输出提示信息
                System.out.println(count + "是偶数，跳过本次循环");
                
                // count 自增，准备下一次循环
                count++;
                
                // continue 语句：跳过当前循环的剩余语句，直接进入下一次循环
                // 下面的"输出奇数"语句不会被执行
                // 程序会跳转到 while 条件判断处，判断是否继续下一次循环
                continue;
            }
            
            // 只有当 count 是奇数时，才会执行到这里
            // 输出奇数
            System.out.println("输出奇数" + count);
            
            // count 自增，准备下一次循环
            count++;
        } while (count <= 100);  // 循环条件：当 count 小于等于 100 时继续循环
        // 循环结束，程序结束
        // 输出结果：1, 3, 5, 7, ..., 99（所有 100 以内的奇数）
    }
}
