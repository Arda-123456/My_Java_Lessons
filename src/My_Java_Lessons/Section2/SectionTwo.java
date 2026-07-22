package My_Java_Lessons.Section2;

/**
 * 第二章 Java语言基础示例
 * 本示例涵盖了Java语言基础的主要知识点，包括：
 * 1. 代码注释
 * 2. 变量与常量
 * 3. 基本数据类型
 * 4. 数据类型转换
 * 5. 运算符
 */
public class SectionTwo {
    /**
     * 主方法 - Java程序的入口点
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        System.out.println("=== 第二章 Java语言基础 ===\n");
        
        // 2.1 代码注释
        System.out.println("=== 2.1 代码注释 ===");
        System.out.println("Java中有三种注释方式：");
        // 单行注释：以//开头，注释一行内容
        // 多行注释：以/*开头，以*/结尾，注释多行内容
        // 文档注释：以/**开头，以*/结尾，用于生成API文档
        System.out.println("- 单行注释：// 这是单行注释");
        System.out.println("- 多行注释：/* 这是多行注释 */");
        System.out.println("- 文档注释：/** 这是文档注释 */");
        
        // 2.2 变量与常量
        System.out.println("\n=== 2.2 变量与常量 ===");
        
        // 2.2.1 标识符与关键字
        System.out.println("2.2.1 标识符与关键字");
        System.out.println("标识符命名规则：");
        System.out.println("- 由字母、数字、下划线(_)和美元符号($)组成");
        System.out.println("- 不能以数字开头");
        System.out.println("- 不能使用Java关键字");
        System.out.println("- 区分大小写");
        System.out.println("常见Java关键字：public, private, protected, class, interface, extends, implements, static, final, void等");
        
        // 2.2.2 变量 - 不同类型的变量声明
        System.out.println("\n2.2.2 变量");
        String wifiPassword = "Arda1479147"; // 字符串变量
        System.out.println("字符串变量wifiPassword: " + wifiPassword);
        
        // 2.2.3 常量 - 使用final关键字声明
        System.out.println("\n2.2.3 常量");
        final double PI = 3.1415926535; // 声明一个常量
        System.out.println("常量PI: " + PI);
        
        // 2.3 基本数据类型
        System.out.println("\n=== 2.3 基本数据类型 ===");
        
        // 2.3.1 整数类型
        System.out.println("2.3.1 整数类型");
        byte a = 100; // byte：-128~127 1字节
        short b = 10000; // short：-32768~32767 2字节
        int c = 1000000000; // int：-2147483648~2147483647 4字节（整数的默认类型）
        long d = 1000000000000000000L; // long：需在最后加L或l后缀
        
        System.out.println("byte类型: " + a + " (范围: -128~127, 1字节)");
        System.out.println("short类型: " + b + " (范围: -32768~32767, 2字节)");
        System.out.println("int类型: " + c + " (范围: -2147483648~2147483647, 4字节)");
        System.out.println("long类型: " + d + " (范围: -9223372036854775808~9223372036854775807, 8字节)");
        
        // 2.3.2 浮点类型
        System.out.println("\n2.3.2 浮点类型");
        float e = 12.3f; // float：需在最后加F或f后缀 4字节
        double f = 12.34; // double：8字节（浮点数的默认类型）
        
        System.out.println("float类型: " + e + " (4字节，精度约6-7位小数)");
        System.out.println("double类型: " + f + " (8字节，精度约15-16位小数)");
        
        // 2.3.3 字符类型
        System.out.println("\n2.3.3 字符类型");
        char g = 'g'; // 字符型变量，用单引号包含
        
        System.out.println("char类型: '" + g + "' (2字节，Unicode编码)");
        System.out.println("常用转义字符：");
        System.out.println("- \\n: 换行符");
        System.out.println("- \\t: 制表符");
        System.out.println("- \\r: 回车符");
        System.out.println("- \\b: 退格符");
        System.out.println("- \\\\: 反斜杠");
        System.out.println("- \": 双引号");
        System.out.println("- \': 单引号");
        
        // 2.3.4 布尔类型
        System.out.println("\n2.3.4 布尔类型");
        boolean h = true; // 布尔型变量，值为true
        boolean i = false; // 布尔型变量，值为false
        
        System.out.println("布尔类型true: " + h);
        System.out.println("布尔类型false: " + i);
        System.out.println("布尔类型主要用于条件判断");
        
        // 2.4 数据类型转换
        System.out.println("\n=== 2.4 数据类型转换 ===");
        
        // 2.4.1 隐式转换 - 小范围类型自动转换为大范围类型
        System.out.println("2.4.1 隐式转换");
        System.out.println("转换规则：byte → short → int → long → float → double");
        int intValue = 100;
        double doubleValue = intValue; // 隐式转换：int → double
        System.out.println("int隐式转换为double: " + doubleValue);
        
        // 2.4.2 显式转换（强制转换） - 需要手动指定转换类型
        System.out.println("\n2.4.2 显式转换（强制转换）");
        System.out.println("注意：强制转换可能会导致精度丢失或溢出");
        int j = (int) 37.55; // 显式转换：double → int，小数部分被截断
        long k = (long) 456.6F; // 显式转换：float → long，小数部分被截断
        char l = (char) 94; // 显式转换：int → char，转换为对应的ASCII字符
        
        System.out.println("double显式转换为int: " + j);
        System.out.println("float显式转换为long: " + k);
        System.out.println("int显式转换为char: '" + l + "'");
        
        // 2.5 运算符
        System.out.println("\n=== 2.5 运算符 ===");
        
        double m = 1, n = 2;
        int o = 100, p = 10;
        String q;
        
        // 2.5.1 赋值运算符
        System.out.println("2.5.1 赋值运算符");
        int assignValue = 50; // 基本赋值运算符
        System.out.println("赋值运算符: " + assignValue);
        
        // 2.5.2 算术运算符
        System.out.println("\n2.5.2 算术运算符");
        System.out.println("加法: " + (m + n));
        System.out.println("减法: " + (m - n));
        System.out.println("乘法: " + (m * n));
        System.out.println("除法: " + (m / n));
        System.out.println("取余: " + (m % n));
        
        // 2.5.3 自增和自减运算符
        System.out.println("\n2.5.3 自增和自减运算符");
        System.out.println("初始值m: " + m);
        
        // m++：先使用m的值，再自增
        System.out.println("m++后的值: " + m++);
        System.out.println("执行m++后m的值: " + m);
        
        // ++m：先自增，再使用m的值
        System.out.println("++m后的值: " + ++m);
        System.out.println("执行++m后m的值: " + m);
        
        // m--：先使用m的值，再自减
        System.out.println("m--后的值: " + m--);
        System.out.println("执行m--后m的值: " + m);
        
        // --m：先自减，再使用m的值
        System.out.println("--m后的值: " + --m);
        System.out.println("执行--m后m的值: " + m);
        
        System.out.println("自增自减运算符常用于循环和计数场景");
        
        // 2.5.4 关系运算符
        System.out.println("\n2.5.4 关系运算符");
        System.out.println("m == n: " + (m == n)); // 等于
        System.out.println("m < n: " + (m < n)); // 小于
        System.out.println("m > n: " + (m > n)); // 大于
        System.out.println("m <= n: " + (m <= n)); // 小于等于
        System.out.println("m >= n: " + (m >= n)); // 大于等于
        System.out.println("m != n: " + (m != n)); // 不等于
        
        // 2.5.5 逻辑运算符
        System.out.println("\n2.5.5 逻辑运算符");
        System.out.println("逻辑与(h && i): " + (h && i)); // 与运算：有false则结果false
        System.out.println("逻辑或(h || i): " + (h || i)); // 或运算：有true则结果true
        System.out.println("逻辑非(!i): " + (!i)); // 非运算：取反
        System.out.println("逻辑运算符常用于条件判断和逻辑表达式");
        
        // 2.5.6 位运算符
        System.out.println("\n2.5.6 位运算符");
        
        // 2.5.6.1 位逻辑运算符
        System.out.println("2.5.6.1 位逻辑运算符");
        System.out.println("位运算原理：对操作数的二进制位进行逐位运算");
        System.out.println("0 & 0: " + (0 & 0)); // 与：全1则1，否则0
        System.out.println("0 | 0: " + (0 | 0)); // 或：有1则1，否则0
        System.out.println("0 ^ 0: " + (0 ^ 0)); // 异或：不同则1，相同则0
        System.out.println("~0: " + (~0)); // 取反：0变1，1变0
        
        System.out.println("1 & 0: " + (1 & 0));
        System.out.println("1 | 0: " + (1 | 0));
        System.out.println("1 ^ 0: " + (1 ^ 0));
        System.out.println("~1: " + (~1));
        
        // 2.5.6.2 位移运算符
        System.out.println("\n2.5.6.2 位移运算符");
        System.out.println("10 << 2: " + (10 << 2)); // 左移：左边溢出舍去，右边补0，相当于乘以2的n次方
        System.out.println("10 >> 2: " + (10 >> 2)); // 右移：右边溢出舍去，左边正数补0，负数补1，相当于除以2的n次方
        System.out.println("10 >>> 2: " + (10 >>> 2)); // 无符号右移：无论正负左边补0
        
        // 2.5.7 复合赋值运算符
        System.out.println("\n2.5.7 复合赋值运算符");
        System.out.println("o += 3: " + (o += 3)); // 加法赋值：o = o + 3
        System.out.println("o -= 3: " + (o -= 3)); // 减法赋值：o = o - 3
        System.out.println("o *= 3: " + (o *= 3)); // 乘法赋值：o = o * 3
        System.out.println("o /= 3: " + (o /= 3)); // 除法赋值：o = o / 3
        System.out.println("o %= 3: " + (o %= 3)); // 取余赋值：o = o % 3
        
        // 位运算相关的复合赋值运算符
        int bitValue = 10;
        System.out.println("\n位运算复合赋值运算符：");
        System.out.println("bitValue &= 3: " + (bitValue &= 3)); // 与赋值：bitValue = bitValue & 3
        System.out.println("bitValue |= 3: " + (bitValue |= 3)); // 或赋值：bitValue = bitValue | 3
        System.out.println("bitValue ^= 3: " + (bitValue ^= 3)); // 异或赋值：bitValue = bitValue ^ 3
        System.out.println("bitValue <<= 2: " + (bitValue <<= 2)); // 左移赋值：bitValue = bitValue << 2
        System.out.println("bitValue >>= 2: " + (bitValue >>= 2)); // 右移赋值：bitValue = bitValue >> 2
        System.out.println("bitValue >>>= 2: " + (bitValue >>>= 2)); // 无符号右移赋值：bitValue = bitValue >>> 2
        
        // 2.5.8 三元运算符
        System.out.println("\n2.5.8 三元运算符");
        q = o < p ? "对" : "错"; // 三元运算符：条件表达式 ? 值1 : 值2  
        System.out.println("o < p ? \"对\" : \"错\": " + q);
        System.out.println("三元运算符可用于简化if-else语句");
        
        // 2.5.9 圆括号
        System.out.println("\n2.5.9 圆括号");
        // 圆括号可以提升运算优先级，使表达式更清晰
        int result1 = 1 + 2 * 3; // 先乘后加
        int result2 = (1 + 2) * 3; // 先加后乘
        System.out.println("1 + 2 * 3: " + result1);
        System.out.println("(1 + 2) * 3: " + result2);
        
        // 2.5.10 运算符优先级
        System.out.println("\n2.5.10 运算符优先级");
        System.out.println("运算符优先级从高到低：");
        System.out.println("1. () [] .");
        System.out.println("2. ++ -- ~ !");
        System.out.println("3. * / %");
        System.out.println("4. + -");
        System.out.println("5. << >> >>>");
        System.out.println("6. < <= > >= instanceof");
        System.out.println("7. == !=");
        System.out.println("8. &");
        System.out.println("9. ^");
        System.out.println("10. |");
        System.out.println("11. &&");
        System.out.println("12. ||");
        System.out.println("13. ?:（三元运算符）");
        System.out.println("14. = += -= *= /= %= &= |= ^= <<= >>= >>>=");
        System.out.println("建议：使用圆括号明确运算顺序，提高代码可读性");
        
        // 字符串连接运算符
        System.out.println("\n字符串连接运算符");
        String str1 = "Hello"; 
        String str2 = "World"; 
        String result = str1 + " " + str2; // + 运算符用于字符串连接
        System.out.println("字符串连接: " + result);
        System.out.println("数字与字符串连接: " + 123 + "abc"); // 数字会被自动转换为字符串
        
        // 2.6 难点解答
        System.out.println("\n=== 2.6 难点解答 ===");
        System.out.println("Java中的变量包括局部变量和成员变量：");
        System.out.println("- 成员变量：声明在类中，方法外，声明后会被初始化为默认值");
        System.out.println("- 局部变量：声明在方法或代码块中，声明后需要显式初始化");
        System.out.println("- 常量：使用final定义，程序运行期间不能被修改");
        System.out.println("- 变量命名规范：驼峰命名法，如studentName、getUserInfo");
        
        // 2.7 小结及补充
        System.out.println("\n=== 2.7 小结及补充 ===");
        System.out.println("本章节介绍了Java语言的基础知识，包括：");
        System.out.println("- 代码注释的使用（单行注释、多行注释、文档注释）");
        System.out.println("- 变量与常量的定义和使用");
        System.out.println("- 标识符的命名规则和Java关键字");
        System.out.println("- 基本数据类型及其范围");
        System.out.println("- 数据类型转换（隐式和显式）");
        System.out.println("- 各种运算符的使用");
        System.out.println("- 运算符优先级");
        System.out.println("- 字符串连接运算符");
        System.out.println("\n通过本章节的学习，您已经掌握了Java语言的基础知识，为后续的学习打下了坚实的基础。");
    }
}

