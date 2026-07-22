package My_Java_Lessons.Section8.No8_3;

/**
 * 自定义异常类 - 年龄异常
 * 
 * 说明：
 * 1. 自定义异常需要继承 Exception（编译时异常）或 RuntimeException（运行时异常）
 * 2. 继承 Exception 的异常必须在方法签名中声明（使用 throws）
 * 3. 继承 RuntimeException 的异常可以不声明
 * 
 * 什么时候使用自定义异常：
 * 1. 当标准异常类无法准确描述业务错误时
 * 2. 需要区分不同类型的业务错误时
 * 3. 需要为特定异常提供额外信息时
 */
public class AgeException extends Exception {
    
    /**
     * 无参构造函数
     */
    public AgeException() {
        super();
    }
    
    /**
     * 带消息的构造函数
     * 
     * @param message 异常描述信息
     */
    public AgeException(String message) {
        super(message);
    }
    
    /**
     * 带原因异常的构造函数
     * 
     * @param cause 导致当前异常的原因异常
     */
    public AgeException(Throwable cause) {
        super(cause);
    }
    
    /**
     * 带消息和原因异常的构造函数
     * 
     * @param message 异常描述信息
     * @param cause 导致当前异常的原因异常
     */
    public AgeException(String message, Throwable cause) {
        super(message, cause);
    }
}
