package My_Java_Lessons.Section6.Section02_Example;

import java.util.Scanner;

/**
 * 成员方法参数类型示例 - 演示程序
 * 本类用于测试和展示 SectionSix0201a 中的各种方法参数类型
 */
public class SectionSix02_object1 {                                  //值参数示例 p133
    /**
     * 程序入口方法
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        // ==========================================
        // 示例1：值参数传递演示
        // 值参数特点：方法中对参数的修改不会影响原变量
        // ==========================================
        
        // 创建 SectionSix0201a 对象
        SectionSix02_class1 s = new SectionSix02_class1();
        
        // 创建 Scanner 对象用于读取用户输入
        Scanner sc = new Scanner(System.in);
        
        // 提示用户输入两个整数
        System.out.println("请输入value_a的值和value_b的值");
        int value_a = sc.nextInt();
        int value_b = sc.nextInt();
        
        // 调用值参数方法进行四则运算
        // 注意：虽然方法接收了 value_a 和 value_b，但方法内部不会修改这两个原始变量
        System.out.println("+" + s.calculate_add(value_a, value_b) + " " + value_a + " " + value_b);
        System.out.println("-" + s.calculate_minus(value_a, value_b) + " " + value_a + " " + value_b);
        System.out.println("*" + s.calculate_multiply(value_a, value_b) + " " + value_a + " " + value_b);
        System.out.println("/" + s.calculate_division(value_a, value_b) + " " + value_a + " " + value_b);
        
        // 关闭 Scanner 释放资源
        sc.close();
    }
}
