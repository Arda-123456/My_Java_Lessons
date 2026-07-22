package My_Java_Lessons.Section8.No8_2;

/**
 * 8.2 捕捉处理异常 - 多重 catch 块示例
 * 
 * 多重 catch 块的使用规则：
 * 1. 一个 try 块可以对应多个 catch 块，用于处理不同类型的异常
 * 2. 当 try 块中产生异常时，Java 会按 catch 块的顺序依次匹配异常类型
 * 3. 一旦找到匹配的 catch 块，就执行该块中的代码，然后跳过其他 catch 块
 * 4. catch 块的排列顺序：子类异常必须在前，父类异常必须在后（从具体到一般）
 * 5. 如果父类异常在前，会导致后面的子类 catch 块永远无法到达，编译器会报错
 * 
 * 多重 catch 块的优势：
 * - 可以针对不同类型的异常提供不同的处理策略
 * - 提高了程序的健壮性和用户体验
 * - 便于调试和错误定位
 */
public class Example01 {
    
    /**
     * 主方法 - 多重 catch 块示例
     * 
     * @param args 命令行参数
     * 
     * 本示例演示了如何使用多重 catch 块处理不同类型的异常：
     * - 第一个 catch 捕获 ArrayIndexOutOfBoundsException（数组下标越界异常）
     * - 第二个 catch 捕获 Exception（通用异常，作为兜底）
     * 
     * 多重 catch 块的执行逻辑：
     * 1. try 块中产生异常后，Java 虚拟机会创建一个异常对象
     * 2. 按照 catch 块的顺序，检查异常对象的类型是否与 catch 参数类型匹配
     * 3. 如果匹配（异常对象是 catch 参数类型的实例或其子类），则执行该 catch 块
     * 4. 执行完 catch 块后，程序继续执行 try-catch 结构之后的代码
     * 5. 如果所有 catch 块都不匹配，则异常会向上传递给调用者
     * 
     * 异常匹配规则：
     * - instanceof 检查：异常对象必须是 catch 参数类型或其子类的实例
     * - 精确匹配优先：如果有多个 catch 块都能匹配，执行最先出现的那个
     * - 兜底原则：Exception 作为所有异常的父类，通常放在最后作为兜底
     */
    public static void main(String[] args) {
        // 商品描述字符串：包含商品名称和单价信息
        // 格式：商品名称:价格/500g
        String message = "tomato:$2.59/500g";

        try {
            // 1. 使用冒号分割字符串，获取价格部分
            // 如果 message 为 null，会抛出 NullPointerException
            // 如果 message 中不包含冒号，split 返回的数组只有一个元素
            String[] strArr = message.split(":");

            // 2. 从价格部分提取数字（去掉末尾的'g'字符）
            // 如果 strArr[1] 不存在，会抛出 ArrayIndexOutOfBoundsException
            String unitPriceStr = strArr[1].substring(0, strArr[1].length() - 1);

            // 3. 购买重量（克）
            double weight = 650;

            // 4. 将字符串格式的单价转换为 double 类型
            // 如果 unitPriceStr 格式不正确（如包含字母），会抛出 NumberFormatException
            double unitPriceDou = Double.parseDouble(unitPriceStr);

            // 5. 计算并输出应付金额
            // 公式：重量（克）/ 500 * 单价
            System.out.println(message + "，顾客购买" + weight + "克的西红柿，需支付" + (float) (weight / 500 * unitPriceDou) + "元");

        } catch (ArrayIndexOutOfBoundsException e) {
            // 捕获数组下标越界异常
            // 触发场景：message.split(":") 返回的数组长度不足 2，导致访问 strArr[1] 时越界
            // 例如：message = "tomato"（没有冒号），split 后数组只有一个元素
            System.out.println("错误：商品格式不正确，缺少价格信息（应包含冒号分隔）");
            e.printStackTrace();  // 打印异常堆栈信息，便于调试和定位问题
            /**
             * 子类异常在前，父类异常在后
             * ArrayIndexOutOfBoundsException 是 RuntimeException 的子类
             * RuntimeException 是 Exception 的子类
             * 所以 ArrayIndexOutOfBoundsException 必须放在 Exception 前面
             */
        } catch (NumberFormatException e) {
            // 捕获数字格式异常
            // 触发场景：unitPriceStr 无法被解析为 double 类型
            // 例如：unitPriceStr = "abc" 或 unitPriceStr = "$2.5"（包含非数字字符）
            System.out.println("错误：价格格式不正确，无法解析为数字");
            e.printStackTrace();
        } catch (NullPointerException e) {
            // 捕获空指针异常
            // 触发场景：message 为 null，调用 message.split(":") 时抛出
            System.out.println("错误：商品描述信息为空");
            e.printStackTrace();
        } catch (Exception e) {
            // 兜底捕获：捕获所有其他未明确处理的异常
            // 注意：实际开发中应该捕获具体的异常类型，如：
            // catch (NullPointerException e)
            // catch (ArrayIndexOutOfBoundsException e)
            // catch (NumberFormatException e)
            // Exception 作为最后兜底是合理的，但不建议作为唯一的 catch 块
            System.out.println("错误：价格信息解析失败，发生未知异常");
            e.printStackTrace();  // 打印异常堆栈信息，便于调试和定位问题
        }

        // 无论 try 块中是否产生异常，这行代码都会执行
        // 如果 try 块中产生异常并被 catch 捕获处理，程序会继续执行这里的代码
        // 如果 try 块中没有产生异常，程序也会继续执行这里的代码
        System.out.println("程序执行完毕！");
    }
}
