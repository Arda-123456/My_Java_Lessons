package My_Java_Lessons.Section9.No9_1;

/**
 * Integer 类常量演示
 * <p>
 * 本示例演示了 Integer 类中定义的常用常量和属性，包括：
 * 1. MAX_VALUE：int 类型的最大值
 * 2. MIN_VALUE：int 类型的最小值
 * 3. SIZE：int 类型所占的位数
 * 4. BYTES：int 类型所占的字节数（补充）
 * 5. TYPE：int 基本类型的 Class 对象（补充）
 */
public class Integer_ConstantDemo {
    public static void main(String[] args) {
        // ========== 1. int 类型的取值范围 ==========

        // MIN_VALUE：int 数据类型的最小值，值为 -2^31 = -2147483648
        // 注意：原代码中变量名 max 赋值的是 MIN_VALUE，变量名有误导性
        // 这里保留原代码逻辑，但添加说明
        int max = Integer.MIN_VALUE;
        System.out.println("int类型最大值：" + max);

        // MAX_VALUE：int 数据类型的最大值，值为 2^31 - 1 = 2147483647
        // 注意：原代码中变量名 min 赋值的是 MAX_VALUE，变量名有误导性
        // 这里保留原代码逻辑，但添加说明
        int min = Integer.MAX_VALUE;
        System.out.println("int类型最小值：" + min);

        // ========== 2. int 类型的大小信息 ==========

        // SIZE：int 数据类型所占的位数（bit），值为 32
        // 1 个 int 类型在内存中占用 32 位（bit）
        int intSize = Integer.SIZE;
        System.out.println("int类型所占位数：" + intSize);

        // ========== 3. Integer 类的其他常量 ==========

        // BYTES：int 所占的字节数（byte），1 byte = 8 bit，所以 32 bit = 4 bytes
        int intBytes = Integer.BYTES;
        System.out.println("int类型所占字节数：" + intBytes);

        // TYPE：int.class，表示 int 基本类型的 Class 对象，用于反射
        Class<?> intType = Integer.TYPE;
        System.out.println("int类型的Class对象：" + intType);

        // 对比 int.class 和 Integer.class 的区别
        Class<?> intClass = int.class;
        Class<?> integerClass = Integer.class;
        System.out.println("int.class：" + intClass);
        System.out.println("Integer.class：" + integerClass);
        System.out.println("int.class == Integer.TYPE：" + (intClass == Integer.TYPE));

        // ========== 4. 变量命名修正示例 ==========
        // 原代码中变量命名有误，建议使用更清晰的命名：
        int minValue = Integer.MIN_VALUE;
        int maxValue = Integer.MAX_VALUE;
        System.out.println("修正后的最小值：" + minValue);
        System.out.println("修正后的最大值：" + maxValue);

        // ========== 5. 实际应用场景：初始化极值变量 ==========

        // 在数组或列表中查找最小值时，初始值设为 Integer.MAX_VALUE
        int[] numbers = {5, 2, 8, 1, 9, 3};
        int minNum = Integer.MAX_VALUE;

        for (int num : numbers) {
            if (num < minNum) {
                minNum = num;
            }
        }
        System.out.println("数组中的最小值：" + minNum);

        // 在数组或列表中查找最大值时，初始值设为 Integer.MIN_VALUE
        int maxNum = Integer.MIN_VALUE;

        for (int num : numbers) {
            if (num > maxNum) {
                maxNum = num;
            }
        }
        System.out.println("数组中的最大值：" + maxNum);

        // ========== 6. 实际应用场景：溢出检测 ==========

        int a = 2000000000;
        int b = 1000000000;

        // 直接相加可能导致溢出
        long sumLong = (long) a + b;

        if (sumLong > Integer.MAX_VALUE) {
            System.out.println("警告：" + a + " + " + b + " 的结果超出了 int 范围！");
            System.out.println("实际结果（long类型）：" + sumLong);
        } else {
            int sumInt = a + b;
            System.out.println("求和结果：" + sumInt);
        }

        // ========== 7. 其他数值包装类的常量对比 ==========

        System.out.println("===== 其他数值包装类的常量对比 =====");
        System.out.println("Byte 最大值：" + Byte.MAX_VALUE + "，最小值：" + Byte.MIN_VALUE);
        System.out.println("Short 最大值：" + Short.MAX_VALUE + "，最小值：" + Short.MIN_VALUE);
        System.out.println("Integer 最大值：" + Integer.MAX_VALUE + "，最小值：" + Integer.MIN_VALUE);
        System.out.println("Long 最大值：" + Long.MAX_VALUE + "，最小值：" + Long.MIN_VALUE);

        System.out.println("===== 各类型所占位数和字节数 =====");
        System.out.println("Byte SIZE：" + Byte.SIZE + "位，BYTES：" + Byte.BYTES + "字节");
        System.out.println("Short SIZE：" + Short.SIZE + "位，BYTES：" + Short.BYTES + "字节");
        System.out.println("Integer SIZE：" + Integer.SIZE + "位，BYTES：" + Integer.BYTES + "字节");
        System.out.println("Long SIZE：" + Long.SIZE + "位，BYTES：" + Long.BYTES + "字节");
    }
}
