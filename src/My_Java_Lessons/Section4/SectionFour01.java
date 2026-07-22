package My_Java_Lessons.Section4;

/**
 * SectionFour01 - 一维数组示例
 * 
 * 知识点：一维数组的创建、赋值和使用
 * - 数组声明的两种方式
 * - 为数组分配内存空间
 * - 数组的初始化（静态初始化和动态初始化）
 * - 获取数组长度
 * - 数组的遍历
 */
public class SectionFour01 {
    /**
     * 主方法 - 程序的入口点
     * 功能：演示一维数组的基本操作
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        // ==================== 声明一维数组 ====================
        // Java 类型数组声明样式：
        // 方式一（推荐）：数组元素类型 数组名字 [];
        // 方式二：数组元素类型 [] 数组名字;
        
        // 整型数组声明（byte, short, int, long）
        byte[] a;                                // 方式一（建议）：声明 byte 类型数组
        byte a1[];                               // 方式二：声明 byte 类型数组
        short[] b;                               // 声明 short 类型数组
        short b1[];                              // 声明 short 类型数组
        int[] c;                                 // 声明 int 类型数组
        int c1[];                                // 声明 int 类型数组
        long[] d;                                // 声明 long 类型数组
        long d1[];                               // 声明 long 类型数组

        // 浮点型数组声明（float, double）
        float[] e;                               // 声明 float 类型数组
        float e1[];                              // 声明 float 类型数组
        double[] f;                              // 声明 double 类型数组
        double f1[];                             // 声明 double 类型数组

        // 字符型数组声明（char）
        char[] g;                                // 声明 char 类型数组
        char g1[];                               // 声明 char 类型数组

        // 布尔型数组声明（boolean）
        boolean[] h;                             // 声明 boolean 类型数组
        boolean h1[];                            // 声明 boolean 类型数组

        // 字符串型数组声明（String）
        String[] i;                              // 声明 String 类型数组
        String i1[];                             // 声明 String 类型数组


        // ==================== 为数组分配内存空间 ====================
        // 语法：数组名字 = new 数组元素类型 [数组元素的个数];
        // 注意：数组元素个数上限为 256 个
        a = new byte[256];                       // 为数组 a 分配 256 个 byte 类型的空间
        b = new short[256];                      // 为数组 b 分配 256 个 short 类型的空间
        c = new int[256];                        // 为数组 c 分配 256 个 int 类型的空间
        d = new long[256];                       // 为数组 d 分配 256 个 long 类型的空间

        e = new float[256];                      // 为数组 e 分配 256 个 float 类型的空间
        f = new double[256];                     // 为数组 f 分配 256 个 double 类型的空间

        g = new char[256];                       // 为数组 g 分配 256 个 char 类型的空间
        h = new boolean[256];                    // 为数组 h 分配 256 个 boolean 类型的空间

        i = new String[256];                     // 为数组 i 分配 256 个 String 类型的空间


        // ==================== 声明数组的同时为数组分配内存 ====================
        // 语法：数组元素类型 数组名 = new 数组元素类型 [数组元素个数];
        int[] array1 = new int[256];             // 声明 int 类型数组并分配 256 个元素的空间


        // ==================== 一维数组的赋值（初始化） ====================
        
        // 方式 1：静态初始化（简化形式）
        // 语法：数组元素类型 数组名 = {元素 1, 元素 2, ..., 元素 n};
        int[] array2 = {1, 2, 3};                // 直接赋值，数组长度为 3

        // 方式 2：静态初始化（完整形式）
        // 语法：数组元素类型 数组名 = new 数组元素类型[]{元素 1, 元素 2, ..., 元素 n};
        int[] array3 = new int[]{1, 2, 3};       // 使用 new 关键字赋值

        // 方式 3：动态初始化
        // 语法：先分配内存，再逐个赋值
        int[] array4 = new int[3];               // 分配 3 个 int 类型的空间
        // 注意：数组下标从 0 开始，最大下标数 = 元素个数 - 1
        // 若超出最大下标数会导致数组越界异常（ArrayIndexOutOfBoundsException）
        array4[0] = 1;                           // 给第一个元素（下标 0）赋值
        array4[1] = 2;                           // 给第二个元素（下标 1）赋值
        array4[2] = 3;                           // 给第三个元素（下标 2）赋值


        // ==================== 获取数组长度 ====================
        // 语法：数组名.length
        // 注意：length 是数组的属性，不是方法，所以不需要加括号
        String[] array5 = {"王先生", "红小姐", "橙小姐", "黄小姐", "绿小姐", "蓝小姐", "靛小姐", "紫小姐"};
        System.out.println("该班级共有" + array5.length + "人");    // 输出：该班级共有 8 人
        // 通过索引访问数组元素，索引从 0 开始
        System.out.println("分别是:" + array5[0] + " " + array5[1] + " " + array5[2] + " " + array5[3] + " " + array5[4] + " " + array5[5] + " " + array5[6] + " " + array5[7]);


        // ==================== 一维数组的使用场景 ====================
        // 示例：存储每个月的天数
        int[] day = new int[]{31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        
        // 利用 for 循环遍历数组，输出每个月的天数
        // month 从 0 开始，到 11 结束（共 12 个月）
        for (int month = 0; month < 12; month++) {
            // day[month] 访问数组中索引为 month 的元素
            System.out.println((month) + "月有" + day[month] + "天");
        }
        // 输出结果：
        // 0 月有 31 天
        // 1 月有 28 天
        // 2 月有 31 天
        // ...
        // 11 月有 31 天
    }
}