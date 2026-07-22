package My_Java_Lessons.Section6.Section02_Example;

import java.util.Scanner;

/**
 * 不定长参数示例 - 演示程序
 * 本类用于测试和展示 SectionSix0201a 中的不定长参数方法
 */
public class SectionSix02_object3 {                                  //
    /**
     * 程序入口方法
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        // ==========================================
        // 示例：不定长参数传递演示
        // 不定长参数特点：可以接收任意数量的同类型参数
        // 语法：方法名(参数类型... 参数名)
        // ==========================================
        
        // 创建 SectionSix0201a 对象
        SectionSix02_class1 s = new SectionSix02_class1();
        
        // 创建 Scanner 对象用于读取用户输入
        Scanner sc = new Scanner(System.in);
        
        // 提示用户输入要累加的数字
        System.out.println("请输入要累加的数字，用空格分隔（输入后按回车）：");
        
        // 读取整行输入
        String input = sc.nextLine();
        
        // 将输入的字符串按空格分割成字符串数组
        // 例如：输入 "1 2 3 4 5" 会被分割成 ["1", "2", "3", "4", "5"]
        String[] numbers = input.split(" ");
        
        // 创建 int 数组，用于存储转换后的数字
        int[] nums = new int[numbers.length];
        
        // 遍历字符串数组，将每个字符串转换为 int 类型
        for (int i = 0; i < numbers.length; i++) {
            nums[i] = Integer.parseInt(numbers[i]);
        }
        
        // 调用不定长参数方法 calculate_sigma 计算累加和
        // 注意：不定长参数可以接收数组作为参数
        int sum = s.calculate_sigma(nums);
        
        // 输出累加结果
        System.out.println("累加结果为：" + sum);
        
        // 关闭 Scanner 释放资源
        sc.close();
    }
}
