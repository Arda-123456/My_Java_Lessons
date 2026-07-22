package My_Java_Lessons.Section3.Section09_Example;

import java.util.Scanner;

/**
 * SectionThree0902 - break 语句示例：密码验证系统
 * 
 * 知识点 1：do-while 循环
 * - 先执行后判断的循环结构
 * - 最少执行次数：1 次（无论条件是否为 true，循环体至少会执行一次）
 * - 适用于需要至少执行一次的场景，如密码输入
 * 
 * 知识点 2：break 语句在 do-while 循环中的使用
 * - 当密码正确时，使用 break 立即跳出循环
 * - 当错误次数达到 3 次时，循环条件为 false，自然结束
 * 
 * 知识点 3：字符串的比较
 * - 使用 equals() 方法比较字符串内容是否相等
 * - 不能使用 == 比较字符串内容
 * - !a.equals(password) 表示字符串不相等
 * 
 * 功能说明：
 * - 预设密码为"123456"
 * - 用户有 3 次机会输入密码
 * - 密码正确：提示"密码正确"，跳出循环
 * - 密码错误：提示"密码错误"，继续下一次输入
 * - 3 次都错误：提示"账号已被锁定"
 */
public class SectionThree0902 {
    /**
     * 主方法 - 程序的入口点
     * 功能：实现一个简单的密码验证系统
     */
    public static void main(String[] args) {
        // 预设的正确密码
        // String 是字符串类型，用双引号包围
        String a = "123456";
        
        // 声明变量用于存储用户输入的密码
        String password;
        
        // 声明并初始化计数器变量，用于记录密码输入次数
        int count = 0;
        
        // do-while 循环：密码验证
        // 特点：先执行循环体，然后判断条件
        // 最少执行次数：1 次（即使用户第一次就输入正确，循环体也会执行一次）
        do {
            // 创建 Scanner 扫描器对象，用于接收控制台输入
            // 注意：在循环内部创建 Scanner 对象（实际应用中建议在循环外创建）
            Scanner sc = new Scanner(System.in);
            
            // 提示用户输入密码
            System.out.println("请输入密码。");
            
            // 获取用户输入的密码
            // nextLine() 方法获取整行输入（包括空格）
            password = sc.nextLine();
            
            // 计数器加 1，记录用户已经输入了一次密码
            count++;
            
            // if-else 条件判断：检查密码是否正确
            // !a.equals(password)：如果密码不正确
            // equals() 方法用于比较两个字符串的内容是否相等
            if (!a.equals(password)) {
                // 密码不正确，输出错误提示
                System.out.print("密码错误！");
            } else {
                // 密码正确，输出成功提示
                System.out.println("密码正确!");
                
                // break 语句：立即跳出 do-while 循环
                // 密码验证成功，不再需要继续输入
                break;
            }
            
            // 检查是否已经达到最大尝试次数
            // 如果 count 等于 3，说明用户已经尝试了 3 次
            if (count == 3) {
                // 输出账号锁定提示
                System.out.println("\n您已多次输入错误密码，账号已被锁定！");
            }
        } while (count < 3);  // 循环条件：当 count 小于 3 时继续循环
        // 即用户最多有 3 次机会输入密码
        
        // 循环结束后，输出返回主界面的提示
        System.out.println("返回主界面");
    }
}
