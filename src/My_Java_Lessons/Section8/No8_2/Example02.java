package My_Java_Lessons.Section8.No8_2;

/**
 * 8.2 捕捉处理异常 - try-catch-finally 完整示例
 * 
 * try-catch-finally 代码块结构：
 * 
 * try {
 *     // 可能会产生异常的代码
 *     // 如果 try 块中的某行代码产生异常，程序会立即跳转到匹配的 catch 块
 * } catch (ExceptionType1 e1) {
 *     // 当产生 ExceptionType1 类型的异常时的处理代码
 * } catch (ExceptionType2 e2) {
 *     // 当产生 ExceptionType2 类型的异常时的处理代码
 * } finally {
 *     // 无论是否产生异常都会执行的代码
 *     // 通常用于释放资源（如关闭文件、数据库连接等）
 * }
 * 
 * finally 块的特性：
 * 1. 无论是否产生异常，finally 块都会被执行
 * 2. 即使 try 或 catch 块中有 return、break、continue 语句，finally 块也会执行
 * 3. 只有在以下情况 finally 块不会执行：
 *    - 在 try 或 catch 块中调用了 System.exit() 终止 JVM
 *    - 程序所在的线程死亡
 *    - 计算机断电或崩溃
 * 
 * 异常对象的常用方法：
 * 1. getMessage()：返回异常的详细描述信息（字符串）
 * 2. toString()：返回异常的完整描述（包含异常类名和消息）
 * 3. printStackTrace()：打印异常的堆栈跟踪信息到标准错误输出
 * 4. getCause()：返回导致当前异常的原因异常（如果有的话）
 * 5. getStackTrace()：返回堆栈跟踪信息的数组（可用于程序化访问堆栈信息）
 * 6. fillInStackTrace()：重新填充当前异常的堆栈跟踪信息
 */
public class Example02 {
    
    /**
     * 主方法 - try-catch-finally 完整示例
     * 
     * @param args 命令行参数
     * 
     * 本示例演示了 try-catch-finally 的完整执行流程：
     * 1. try 块中执行 3/0，会抛出 ArithmeticException（算术异常）
     * 2. 由于产生了异常，程序跳转到第一个 catch 块（ArithmeticException）执行
     * 3. catch 块中演示了异常对象的常用方法
     * 4. 最后执行 finally 块
     * 5. 执行 try-catch-finally 之后的代码（System.out.println("end")）
     * 
     * 程序执行顺序：
     * try 块产生异常 -> 匹配 catch(ArithmeticException) -> finally 块 -> try-catch-finally 之后的代码
     */
    public static void main(String[] args) {
        try {
            // 除零操作会抛出 ArithmeticException
            // 由于产生了异常，这行代码不会完成打印，程序会跳转到 catch 块
            System.out.println(3 / 0);
            
        } catch (ArithmeticException e) {
            // 捕获算术异常（如除零操作、溢出等）
            // 注意：getMessage() 对于 ArithmeticException 通常返回 null
            // 这是因为 Java 标准库中 ArithmeticException 构造函数默认不设置详细消息
            System.out.println("捕获到 ArithmeticException 算术异常");
            
            // 获取异常的详细描述信息
            // 对于 ArithmeticException，通常返回 null
            // 对于其他异常（如 IllegalArgumentException），返回具体的错误描述
            String message = e.getMessage();
            System.out.println("getMessage(): " + message);
            
            // 获取异常的完整描述（类名 + 消息）
            // 格式：java.lang.ArithmeticException: / by zero
            String fullDesc = e.toString();
            System.out.println("toString(): " + fullDesc);
            
            // 打印异常的堆栈跟踪信息
            // 包含：异常类型、异常消息、发生异常的文件、类、方法、行号
            // 以及方法调用的完整调用链
            e.printStackTrace();
            
            // 获取导致当前异常的原因异常
            // 如果异常是由另一个异常引起的（通过 initCause() 或构造函数设置），则返回原因异常
            // 如果没有原因异常，则返回 null
            Throwable cause = e.getCause();
            System.out.println("getCause(): " + cause);
            
        } catch (Exception e) {
            // 兜底捕获：捕获所有其他类型的异常
            // 注意：由于 ArithmeticException 已经被上面的 catch 块捕获，
            // 所以只有当 try 块中产生非 ArithmeticException 的异常时，才会执行这里
            System.out.println("捕获到其他类型的异常");
            
            // 获取异常的详细描述信息
            String message = e.getMessage();
            System.out.println("getMessage(): " + message);
            
            // 获取异常的完整描述
            String fullDesc = e.toString();
            System.out.println("toString(): " + fullDesc);
            
            // 打印异常的堆栈跟踪信息
            e.printStackTrace();
            
            // 获取原因异常
            Throwable cause = e.getCause();
            System.out.println("getCause(): " + cause);
        } finally {
            // finally 块：无论是否产生异常都会执行
            // 通常用于释放资源，如：
            // - 关闭文件流（FileInputStream、FileOutputStream 等）
            // - 关闭数据库连接（Connection、ResultSet、Statement 等）
            // - 释放锁资源
            // - 清理临时文件
            System.out.println("finally 块：无论如何都会执行");
        }
        
        // try-catch-finally 结构之后的代码
        // 由于异常已经被 catch 块捕获并处理，程序会正常执行到这里
        System.out.println("end - 程序正常结束");
    }
}
