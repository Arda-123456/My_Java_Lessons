package My_Java_Lessons.Section9.No9_1;

/**
 * Number 类详解
 * 
 * number类是一个抽象类，是Byte、Short、Integer、Long、Float、Double、BigDecimal、BigInteger等类的父类。
 * 要把Number类的对象转换为对应的基本数据类型，需使用Number类对应子类中的方法，如下表
 *
 * |类名|方法名|返回值|功能描述|
 * |----|----|----|----|
 * |Byte|byteValue()|byte|返回此Number对象的值|
 * |Short|shortValue()|short|返回此Number对象的值|
 * |Integer|intValue()|int|返回此Number对象的值|
 * |Long|longValue()|long|返回此Number对象的值|
 * |Float|floatValue()|float|返回此Number对象的值|
 * |Double|doubleValue()|double|返回此Number对象的值|
 */
public class StctionNight01_Number {
    public static void main(String[] args) {
        // ========== 1. Number 类的基本转换方法 ==========
        
        // 使用自动装箱创建 Number 对象（实际类型为 Integer）
        // Number 是抽象类，不能直接实例化，只能通过其子类对象赋值
        Number num = 10;
        
        // byteValue()：将 Number 对象转换为 byte 类型
        // 注意：如果数值超出 byte 范围（-128 ~ 127），会发生截断
        byte byteValue = num.byteValue();
        
        // shortValue()：将 Number 对象转换为 short 类型
        // 注意：如果数值超出 short 范围（-32768 ~ 32767），会发生截断
        short shortValue = num.shortValue();
        
        // intValue()：将 Number 对象转换为 int 类型
        int intValue = num.intValue();
        
        // longValue()：将 Number 对象转换为 long 类型
        long longValue = num.longValue();
        
        // floatValue()：将 Number 对象转换为 float 类型
        // 注意：可能会有精度损失
        float floatValue = num.floatValue();
        
        // doubleValue()：将 Number 对象转换为 double 类型
        // 注意：可能会有精度损失
        double doubleValue = num.doubleValue();

        System.out.println("byteValue:"+byteValue);
        System.out.println("shortValue:"+shortValue);
        System.out.println("intValue:"+intValue);
        System.out.println("longValue:"+longValue);
        System.out.println("floatValue:"+floatValue);
        System.out.println("doubleValue:"+doubleValue);
        
        // ========== 2. 补充示例：不同 Number 子类的转换 ==========
        
        // Double 类型转换为其他基本类型
        Double doubleNum = 123.456;
        int doubleToInt = doubleNum.intValue();
        long doubleToLong = doubleNum.longValue();
        float doubleToFloat = doubleNum.floatValue();
        
        System.out.println("\n===== Double 类型转换示例 =====");
        System.out.println("Double 对象："+doubleNum);
        System.out.println("转换为 int："+doubleToInt);
        System.out.println("转换为 long："+doubleToLong);
        System.out.println("转换为 float："+doubleToFloat);
        
        // Long 类型转换为其他基本类型
        Long longNum = 9876543210L;
        int longToInt = longNum.intValue();
        float longToFloat = longNum.floatValue();
        
        System.out.println("\n===== Long 类型转换示例 =====");
        System.out.println("Long 对象："+longNum);
        System.out.println("转换为 int（可能溢出）："+longToInt);
        System.out.println("转换为 float（可能损失精度）："+longToFloat);
        
        // ========== 3. 数值范围截断示例 ==========
        
        System.out.println("\n===== 数值范围截断示例 =====");
        Number bigNum = 1000;
        
        // 1000 超出 byte 范围（-128 ~ 127），会发生截断
        byte truncatedByte = bigNum.byteValue();
        System.out.println("Number(1000) 转换为 byte："+truncatedByte);
        System.out.println("截断原因：1000 的二进制为 00000011 11101000，byte 只保留低8位 11101000");
        System.out.println("11101000 作为有符号 byte 解释为："+truncatedByte);
        
        // ========== 4. 精度损失示例 ==========
        
        System.out.println("\n===== 精度损失示例 =====");
        Double preciseNum = 123456789.123456789;
        
        float precisionLoss = preciseNum.floatValue();
        System.out.println("原始 Double 值："+preciseNum);
        System.out.println("转换为 float（精度损失）："+precisionLoss);
        System.out.println("float 只有约7位有效数字，超出部分会丢失");
        
        // ========== 5. 实际应用场景 ==========
        
        System.out.println("\n===== 实际应用场景 =====");
        
        // 场景1：方法参数为 Number 类型，可以接收任何数值类型
        printNumberValue(100);
        printNumberValue(123.456);
        printNumberValue(9999999999L);
        
        // 场景2：统一处理不同类型的数值
        Number[] numbers = {10, 20.5, 30L, 40.0f};
        double sum = 0;
        for (Number n : numbers) {
            sum += n.doubleValue();
        }
        System.out.println("数组求和结果："+sum);
        
        // ========== 补充知识点 ==========
        // 
        // 【Number 类的继承体系】
        // java.lang.Object
        //   └─ java.lang.Number (抽象类)
        //       ├─ Byte
        //       ├─ Short
        //       ├─ Integer
        //       ├─ Long
        //       ├─ Float
        //       ├─ Double
        //       ├─ BigDecimal (java.math 包)
        //       ├─ BigInteger (java.math 包)
        //       ├─ AtomicInteger (java.util.concurrent.atomic 包)
        //       └─ AtomicLong (java.util.concurrent.atomic 包)
        // 
        // 【注意事项】
        // 1. Number 是抽象类，不能直接 new Number()
        // 2. 大类型转小类型可能发生截断（如 long 转 int）
        // 3. 浮点型转整型会丢失小数部分（如 double 转 int）
        // 4. 整型转浮点型可能损失精度（如大 long 转 float）
        // 5. 自动装箱时，编译器会根据字面量类型选择合适的包装类
        //    - Number n1 = 10;      // 实际是 Integer
        //    - Number n2 = 10L;     // 实际是 Long
        //    - Number n3 = 10.5;    // 实际是 Double
        //    - Number n4 = 10.5f;   // 实际是 Float
    }
    
    // ========== 辅助方法：演示 Number 类型的多态性 ==========
    
    /**
     * 演示 Number 类型参数的多态性
     * 可以接收任何数值类型的参数（自动装箱后）
     * 
     * @param num Number 类型的参数
     */
    private static void printNumberValue(Number num) {
        System.out.println("接收到的值："+num+"，实际类型："+num.getClass().getSimpleName());
        System.out.println("  转换为 int："+num.intValue());
        System.out.println("  转换为 double："+num.doubleValue());
    }
}
