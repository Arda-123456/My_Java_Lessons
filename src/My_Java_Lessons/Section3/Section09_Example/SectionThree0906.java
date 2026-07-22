package My_Java_Lessons.Section3.Section09_Example;

/**
 * SectionThree0906 - continue 语句示例：for 循环中使用 continue
 * 
 * 知识点：continue 语句在 for 循环中的使用
 * - continue 语句：跳过当前循环的剩余语句，直接进入下一次循环
 * - 在 for 循环中，continue 会跳转到更新表达式处，然后进行条件判断
 * - 与 break 的区别：
 *   - break：跳出整个循环，终止循环
 *   - continue：跳过本次循环，继续下一次循环
 * 
 * 程序功能：
 * - 输出 10 以内的所有奇数
 * - 当遇到偶数时，使用 continue 跳过，不执行后续的输出语句
 * - 当遇到奇数时，正常输出
 */
public class SectionThree0906 {
    /**
     * 主方法 - 程序的入口点
     * 功能：演示在 for 循环中使用 continue 语句输出 10 以内的奇数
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
                // 如果 i 是偶数，执行 continue 语句
                // 跳过本次循环的剩余语句（即跳过下面的输出语句）
                // 程序跳转到更新表达式 i++，然后进行条件判断，开始下一次循环
                continue;
            }
            
            // 只有当 i 是奇数时，才会执行到这里
            // 输出奇数
            System.out.print(i);
        }
        // 循环结束，程序结束
        // 输出结果：1 3 5 7 9（所有 10 以内的奇数）
    }
}
