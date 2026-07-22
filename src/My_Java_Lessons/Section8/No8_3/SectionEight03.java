package My_Java_Lessons.Section8.No8_3;

/**
 * 8.3 声明异常（抛出异常）
 * 
 * 使用 throws 关键字抛出异常
 * 
 * throws 关键字常被应用于方法上，表示该方法可能抛出异常，调用该方法时必须处理异常。当方法抛出异常时，可用逗号分隔异常类型名。使用 throws 关键字抛出异
 * 常的语法如下：
 * 
 * 访问修饰符 返回值类型名 方法名(参数列表) throws 异常类型 1, 异常类型 2, ... {
 *     // 方法体
 *     使用 throw 关键字抛出异常
 * }
 * 
 * 示例：
 * public void methodName() throws ExceptionType1, ExceptionType2, ... {
 *     // 方法体
 *     throw new ExceptionType("异常信息");
 * }
 * 
 * 使用 throw 关键字抛出异常
 * 
 * throw 关键字虽然可以用于抛出 Exception 异常、Exception 中的子类异常，但更重要的用途是抛出自定义异常。注意：throw 不能用于抛出错误（Error）。
 * 使用 throw 关键字抛出异常的语法如下：
 * throw new ExceptionType("异常信息");
 * 
 * throws 和 throw 的区别：
 * 1. throws 用于方法声明处，表示该方法可能抛出的异常类型
 *    throw 用于方法体内，用于实际抛出一个具体的异常对象
 * 2. throws 后面跟的是异常类名（可以多个，用逗号分隔）
 *    throw 后面跟的是一个异常对象实例（一次只能抛出一个）
 * 3. throws 表示一种可能性（可能抛出，也可能不抛出）
 *    throw 表示一个确定的动作（一定会抛出这个异常）
 * 
 * throws 的使用规则：
 * 1. 编译时异常（Checked Exception）必须在方法签名中声明（使用 throws）
 * 2. 运行时异常（Runtime Exception）可以不在方法签名中声明
 * 3. 调用带有 throws 声明的方法时，必须处理这些异常（try-catch 或继续 throws）
 * 4. 子类重写父类方法时，不能抛出比父类方法更多的异常（可以少抛或不抛）
 * 
 * throw 的使用场景：
 * 1. 抛出自定义异常
 * 2. 在特定业务逻辑下抛出异常（如参数校验失败）
 * 3. 包装异常（捕获一个异常后，包装成另一个异常抛出）
 * 4. 重新抛出异常（在 catch 块中再次 throw）
 */
public class SectionEight03 {
    
    /**
     * 演示 throws 和 throw 的使用
     * 
     * @param str1 参数 1
     * @param str2 参数 2
     * @throws Exception 声明该方法可能抛出 Exception 类型的异常
     * 
     * 方法执行流程：
     * 1. 执行字符串分割和提取操作
     * 2. 打印处理后的结果
     * 3. 使用 throw 关键字抛出一个 Exception 异常
     * 
     * 注意：
     * - 由于方法声明了 throws Exception，调用该方法时必须处理异常
     * - throw 语句执行后，方法会立即结束，后面的代码不会执行
     * - 异常会传递给调用者处理
     */
    public void method1(String str1, String str2) throws Exception {
        // 方法体：演示字符串分割和提取操作
        // 定义一个包含冒号的字符串，用于演示 split() 方法的使用
        String message = "异常信息:error";
        
        // 使用冒号分割字符串，返回字符串数组
        // split(":") 会以冒号为分隔符，将字符串分割成两部分
        // strArr[0] = "异常信息", strArr[1] = "error"
        String[] strArr = message.split(":");
        
        // 提取冒号前的部分（异常信息的中文部分）
        // strArr[0] 存储的是"异常信息"
        String s_c = strArr[0];
        
        // 提取冒号后的部分的前 5 个字符
        // strArr[1] = "error"，substring(0, 5) 提取前 5 个字符 "error"
        String s_e = strArr[1].substring(0, 5);
        
        // 拼接并输出结果
        // 输出格式：C 异常信息 error
        System.out.println("Chinese部分：" + s_c + " English部分：" + s_e);

        /**
         * throw
         * 
         * 使用 throw 关键字抛出一个具体的异常对象
         * 抛出的异常会被传递给调用者处理
         * 
         * 注意：
         * - throw 后面必须跟一个异常对象实例（使用 new 关键字创建）
         * - throw 语句执行后，方法立即结束
         * - throw 语句后面的代码不会被执行（如果有）
         */
        throw new Exception("自定义异常信息:error");
    }
    
    /**
     * 演示多个异常的 throws 声明
     * 
     * @param input 输入字符串
     * @throws NumberFormatException 当输入字符串无法解析为数字时抛出
     * @throws IllegalArgumentException 当输入参数不合法时抛出
     * 
     * 说明：
     * - 当方法可能抛出多种异常时，可以用逗号分隔列出所有异常类型
     * - 调用者需要分别处理这些异常，或者使用通用的 Exception 捕获
     */
    public void method2(String input) throws NumberFormatException, IllegalArgumentException {
        // 参数校验：如果输入为空，抛出非法参数异常
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("输入参数不能为空");
        }
        
        // 尝试将字符串解析为整数，可能抛出 NumberFormatException
        int number = Integer.parseInt(input);
        
        // 业务逻辑校验：如果数字为负数，抛出非法参数异常
        if (number < 0) {
            throw new IllegalArgumentException("输入参数不能为负数");
        }
        
        System.out.println("输入的数字是：" + number);
    }
    
    /**
     * 演示自定义异常的使用
     * 
     * @param age 年龄
     * @throws AgeException 当年龄不合法时抛出
     * 
     * 说明：
     * - throw 关键字更重要的用途是抛出自定义异常
     * - 自定义异常可以更好地表达业务错误
     * - 自定义异常通常继承自 Exception 或 RuntimeException
     */
    public void setAge(int age) throws AgeException {
        if (age < 0 || age > 150) {
            // 抛出自定义异常
            throw new AgeException("年龄不合法，必须在 0-150 之间");
        }
        System.out.println("设置的年龄是：" + age);
    }
}
