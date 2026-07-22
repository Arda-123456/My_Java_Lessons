package My_Java_Lessons.Section8.No8_2;

/**
 * 第 8 章 异常处理
 * 
 * 8.2 捕捉处理异常
 * 
 * try-catch 代码块主要用于捕捉并处理异常，实际应用时，该代码块还有一个可选的 finally 代码块，try-catch-finally 代码块的语法结构如下：
 * 
 * try {
 *     // 可能会产生异常的代码
 * } catch (ExceptionType1 e1) {
 *     // 当产生 ExceptionType1 类型的异常时的处理代码
 * } catch (ExceptionType2 e2) {
 *     // 当产生 ExceptionType2 类型的异常时的处理代码
 * } finally {
 *     // 无论是否产生异常都会执行的代码
 * }
 * 
 * 说明：
 * 1. try 块：存放可能会产生异常的代码，如果 try 块中的某行代码产生异常，则程序会立即跳转到对应的 catch 块执行
 * 2. catch 块：用于捕获并处理特定类型的异常，可以有多个 catch 块，分别处理不同类型的异常
 * 3. finally 块：无论是否产生异常都会执行的代码，通常用于释放资源（如关闭文件、数据库连接等）
 * 
 * 注意事项：
 * - catch 块的顺序：应该先捕获具体的异常，再捕获通用的异常（子类异常在前，父类异常在后）
 * - finally 块是可选的，但如果有 finally 块，它总会被执行（除非 JVM 提前终止）
 * - try 块不能单独存在，必须至少有一个 catch 块或 finally 块
 */
public class SectionEight02 {
    
    /**
     * 主方法 - try-catch 异常处理示例
     * 
     * @param args 命令行参数
     * 
     * 本示例演示了如何使用 try-catch 块捕获并处理异常：
     * 1. 解析商品价格字符串，提取单价
     * 2. 根据购买重量计算应付金额
     * 3. 如果解析过程中出现异常（如字符串格式错误、数组越界等），则捕获并处理
     * 
     * 可能的异常点：
     * - message.split(":")：如果 message 为 null，会抛出 NullPointerException
     * - strArr[1]：如果 split 后的数组长度不足，会抛出 ArrayIndexOutOfBoundsException
     * - Double.parseDouble()：如果字符串格式不正确，会抛出 NumberFormatException
     * 
     * 实际应用建议：
     * - 应该针对具体的异常类型分别捕获，而不是统一捕获 Exception
     * - 在 catch 块中应该给出有意义的错误提示，而不是简单的"错误"
     * - 生产环境中应该使用日志框架记录异常信息
     */
    public static void main(String[] args) {
        // 商品描述字符串：包含商品名称和单价信息
        String message = "tomato:$2.59/500g";
        
        try {
            // 1. 使用冒号分割字符串，获取价格部分
            String[] strArr = message.split(":");
            
            // 2. 从价格部分提取数字（去掉末尾的'g'字符）
            String unitPriceStr = strArr[1].substring(0, strArr[1].length() - 1);
            
            // 3. 购买重量（克）
            double weight = 650;
            
            // 4. 将字符串格式的单价转换为 double 类型
            double unitPriceDou = Double.parseDouble(unitPriceStr);
            
            // 5. 计算并输出应付金额
            // 公式：重量（克）/ 500 * 单价
            System.out.println(message + "，顾客购买" + weight + "克的西红柿，需支付" + (float) (weight / 500 * unitPriceDou) + "元");
            
        } catch (Exception e) {
            // 捕获并处理异常
            // 注意：实际开发中应该捕获具体的异常类型，如：
            // catch (NullPointerException e)
            // catch (ArrayIndexOutOfBoundsException e)
            // catch (NumberFormatException e)
            System.out.println("错误：价格信息解析失败，请检查输入格式");
            e.printStackTrace();  // 打印异常堆栈信息，便于调试和定位问题
        }
        
        // 无论 try 块中是否产生异常，这行代码都会执行
        // 如果 try 块中产生异常并被 catch 捕获处理，程序会继续执行这里的代码
        // 如果 try 块中没有产生异常，程序也会继续执行这里的代码
        System.out.println("程序执行完毕！");
    }
}
