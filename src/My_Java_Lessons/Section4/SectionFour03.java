package My_Java_Lessons.Section4;

import java.util.Arrays;

/**
 * SectionFour03 - 数组的基本操作示例
 * 
 * 知识点：数组的基本操作
 * - 使用双 for 循环遍历二维数组
 * - 使用双 foreach 循环遍历二维数组
 * - 使用 Arrays.fill() 方法填充和批量替换数组元素
 */
public class SectionFour03 {
    /**
     * 主方法 - 程序的入口点
     * 功能：演示数组的基本操作
     */
    public static void main(String[] args) {
        // ==================== 双 for 循环遍历二维数组 ====================
        // 创建一个 3x3 的二维数组
        int[][] a = new int[][] {{0, 0, 0}, {0, 1, 0}, {1, 0, 1}};
        
        // 外层 for 循环：遍历二维数组的第一维（行）
        // a.length 返回二维数组的行数（第一维的长度）
        for (int i = 0; i < a.length; i++) {
            // 内层 for 循环：遍历二维数组的第二维（列）
            // a[i].length 返回第 i 行的列数（第二维的长度）
            for (int j = 0; j < a[i].length; j++) {
                // 输出第 i 行第 j 列的元素
                System.out.print(a[i][j]);
            }
            // 每行输出结束后换行
            System.out.println();
        }
        // 输出结果：
        // 000
        // 010
        // 101


        // ==================== 双 foreach 循环遍历二维数组 ====================
        // foreach 循环（增强型 for 循环）：更简洁的遍历方式
        // 与双 for 循环遍历等效，但语法更简洁
        
        // 外层 foreach 循环：依次将 a 的每一行（一维数组）赋值给 int1[]
        // int[] int1：声明一个整型一维数组变量
        // a：要遍历的二维数组
        for (int[] int1 : a) {
            // 内层 foreach 循环：依次将 int1[] 的每个元素赋值给 int2
            // int int2：声明一个整型变量
            // int1：要遍历的一维数组
            for (int int2 : int1) {
                // 输出当前元素的值
                System.out.print(int2);
            }
            // 每行输出结束后换行
            System.out.println();
        }
        // 输出结果：
        // 000
        // 010
        // 101


        // ==================== 填充和批量替换数组元素 ====================
        // 使用 Arrays 类中的 fill() 静态方法对数组的元素进行分配
        // 作用：起到填充和替换的效果
        // 语法：Arrays.fill(数组名，值)
        // 功能：将指定的值分配给数组的每个元素
        
        // 示例 1：填充 int 类型数组
        int[] b = new int[5];                    // 创建长度为 5 的整型数组
        Arrays.fill(b, 1);                       // 将数组 b 的所有元素设置为 1
        // 遍历输出数组 b 的所有元素
        for (int i = 0; i < b.length; i++) {
            System.out.println("第" + i + "个元素是：" + b[i]);
        }
        // 输出结果：
        // 第 0 个元素是：1
        // 第 1 个元素是：1
        // 第 2 个元素是：1
        // 第 3 个元素是：1
        // 第 4 个元素是：1

        // 示例 2：填充 String 类型数组
        String[] c = new String[5];              // 创建长度为 5 的 String 类型数组
        Arrays.fill(c, "王先生");                // 将数组 c 的所有元素设置为"王先生"
        // 遍历输出数组 c 的所有元素
        for (int i = 0; i < 5; i++) {
            System.out.println("第" + i + "个元素是：" + c[i]);
        }
        // 输出结果：
        // 第 0 个元素是：王先生
        // 第 1 个元素是：王先生
        // 第 2 个元素是：王先生
        // 第 3 个元素是：王先生
        // 第 4 个元素是：王先生
        
        // 注意：
        // - 需要导入 java.util.Arrays 包
        // - fill() 方法适用于一维数组
        // - 可以填充任何数据类型的数组
    }
}
