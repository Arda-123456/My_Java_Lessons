package My_Java_Lessons.Section3;

import java.util.Scanner;

/**
 * SectionThree04 - switch 多分支判断语句示例
 * 知识点：switch 语句用于处理多个固定值的判断情况
 * - 语法：switch (表达式) { case 值 1: 执行体 1; break; case 值 2: 执行体 2; break; ... default: 默认执行体; break; }
 * - 表达式的类型可以是：int、byte、short、char、枚举、String（Java 7+）
 * - case 后的值必须是常量，且类型与表达式一致
 * - break 语句用于终止 switch 语句，防止"穿透"现象
 * - default 语句是可选的，当所有 case 都不匹配时执行
 * - 多个 case 可以共用同一段代码（不使用 break 会产生穿透效果）
 * 
 * 穿透现象：如果 case 后面没有 break，程序会继续执行下一个 case 的代码，直到遇到 break 或 switch 结束
 */
public class SectionThree04 {
    /**
     * 主方法 - 程序的入口点
     */
    public static void main(String[] args) {
        // 创建 Scanner 扫描器对象，用于接收控制台输入
        Scanner sc = new Scanner(System.in);
        
        // 第一部分：使用 switch 判断整数
        System.out.println("请输入一个 0 到 10 之间的数");
        
        // 获取用户在控制台输入的整数
        int a = sc.nextInt();
        
        // switch 语句：根据变量 a 的值进行多分支判断
        // case 后的值必须是整型、字符型、枚举类型或字符串类型
        switch (a) {
            // 如果 a 等于 10，执行此 case 的代码
            case 10:
                System.out.println("10");
                break;  // break 语句：结束 switch 判断，跳出整个 switch 结构
            
            // 如果 a 等于 9，执行此 case 的代码
            case 9:
                System.out.println("9");
                break;
            
            // 如果 a 等于 8，执行此 case 的代码
            case 8:
                System.out.println("8");
                break;
            
            case 7:
                System.out.println("7");
                break;
            
            case 6:
                System.out.println("6");
                break;
            
            case 5:
                System.out.println("5");
                break;
            
            case 4:
                System.out.println("4");
                break;
            
            case 3:
                System.out.println("3");
                break;
            
            case 2:
                System.out.println("2");
                break;
            
            case 1:
                System.out.println("1");
                break;
            
            case 0:
                System.out.println("0");
                break;
            
            // default：当以上所有 case 的值都不匹配时，执行此分支
            default:
                System.out.println("输入无效，请重新运行程序");
                break;
        }
        
        // 第二部分：使用 switch 判断字符串
        System.out.println("请输入一个 A 到 Z 之间的字母（大写）");
        
        // 获取用户在控制台输入的字符串
        // next() 方法获取一个单词（不包含空格）
        String b = sc.next();
        
        // switch 语句：根据字符串 b 的值进行多分支判断
        // Java 7 开始支持 String 类型的 switch
        switch (b) {
            // 如果 b 等于"A"，执行此 case 的代码
            case "A":
                System.out.println("A");
                break;  // 结束 switch 判断
            
            // 穿透现象示例：多个 case 共用同一段代码
            // 如果 b 等于"B"、"C"、"D"、"E"、"F"中的任何一个
            // 都会执行同一个输出语句
            case "B":  // 没有 break，会继续执行下一个 case
            case "C":  // 没有 break，会继续执行下一个 case
            case "D":  // 没有 break，会继续执行下一个 case
            case "E":  // 没有 break，会继续执行下一个 case
            case "F":
                System.out.println("F");  // 输出结果
                break;  // 结束 switch 判断
            
            // 类似的穿透现象
            case "G":
            case "H":
            case "I":
            case "J":
            case "K":
                System.out.println("K");
                break;
            
            case "L":
            case "M":
            case "N":
            case "O":
            case "P":
                System.out.println("P");
                break;
            
            case "Q":
            case "R":
            case "S":
            case "T":
            case "U":
                System.out.println("U");
                break;
            
            case "V":
            case "W":
            case "X":
            case "Y":
            case "Z":
                System.out.println("Z");
                break;
            
            // default：当以上所有 case 的值都不匹配时，执行此分支
            default:
                System.out.println("输入无效，请重新运行程序");
                break;
        }
        
        // 关闭 Scanner 对象，释放资源
        sc.close();
    }
}
