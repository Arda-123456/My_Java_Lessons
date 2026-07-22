package My_Java_Lessons.Section8.No8_1;

/**
 * 第 8 章 异常处理
 * <p>
 * 8.1 异常概述
 * <p>
 * 在 Java 中，异常就是在程序运行时产生的错误，例如：向一个不存在的文本文件写入数据时，就会产生 FileNotFoundException 异常（系统找到不到指定文件）。
 * 接下来，通过一个简单的实例认识一下一个基本的异常————ArithmeticException 算术异常。
 * <p>
 * 异常的分类：
 * 1. 编译时异常（Checked Exception）：在编译阶段就会产生的异常，例如：FileNotFoundException
 * - 特点：必须在代码中显式处理（try-catch 或 throws），否则编译失败
 * - 常见类型：IOException、SQLException、ClassNotFoundException 等
 * <p>
 * 2. 运行时异常（Runtime Exception）：在运行阶段就会产生的异常，例如：ArithmeticException
 * - 特点：编译器不强制要求处理，可以选择性捕获
 * - 常见类型：NullPointerException、ArrayIndexOutOfBoundsException、ClassCastException 等
 * <p>
 * 3. 错误（Error）：错误不是异常，而是程序无法克服的严重问题，例如：StackOverflowError、OutOfMemoryError
 * - 特点：程序无法处理，通常会导致 JVM 终止
 * - 常见类型：VirtualMachineError、ThreadDeath、AWTError 等
 */
public class SectionEight01 {

    /**
     * 主方法 - 异常处理示例
     *
     * @param args 命令行参数
     *             <p>
     *             运行该实例时，产生了算术异常 ArithmeticException，导致算术异常的根源在于代码中算术表达式"3/0"中，0 作为除数出现存在除零操作。所以正在执行
     *             的程序被中断（第 48 行以后，包括第 48 行的代码都不会执行）
     *             <p>
     *             异常处理机制：
     *             1. 当程序执行到某一方法处产生异常时，Java 虚拟机 JVM 就会创建一个与已产生异常向匹配的异常对象
     *             2. 并将该异常对象抛出
     *             3. 如果程序没有捕捉到该异常对象（即没有对异常对象进行异常处理），则程序会中断
     *             4. 所有的异常和错误都继承自 Throwable 类
     *             <p>
     *             异常处理的最佳实践：
     *             - 尽量使用具体的异常类型，而不是通用的 Exception
     *             - 不要捕获异常后不做任何处理（空 catch 块）
     *             - 在 catch 块中记录异常堆栈信息（e.printStackTrace() 或日志）
     *             - 对于可恢复的异常进行处理，对于不可恢复的异常应该抛出
     */
    public static void main(String[] args) {
        // 示例：除零操作会抛出 ArithmeticException
        int result = 3 / 0;
        System.out.println(result);

        // 注意：由于上一行代码抛出异常，以下代码不会执行
        System.out.println("这行代码不会被执行");
    }

    /**
     * 异常类的继承体系：
     *
     * java.lang.Throwable（所有异常和错误的根类）
     * ├── Error（错误，程序无法处理）
     * │   ├── VirtualMachineError（虚拟机错误）
     * │   ├── StackOverflowError（栈溢出错误）
     * │   └── OutOfMemoryError（内存溢出错误）
     * │
     * └── Exception（异常，程序可以处理）
     *     ├── RuntimeException（运行时异常）
     *     │   ├── ArithmeticException（算术异常）
     *     │   ├── NullPointerException（空指针异常）
     *     │   ├── ArrayIndexOutOfBoundsException（数组下标越界异常）
     *     │   ├── ClassCastException（类型转换异常）
     *     │   └── IllegalArgumentException（非法参数异常）
     *     │
     *     └── 非运行时异常（编译时异常，必须处理）
     *         ├── IOException（输入输出异常）
     *         ├── FileNotFoundException（文件未找到异常）
     *         ├── ClassNotFoundException（类未找到异常）
     *         ├── SQLException（数据库操作异常）
     *         └── InterruptedException（中断异常）
     *
     * 其他常见异常：
     * - HibernateException（Hibernate 操作异常）
     * - EJBException（EJB 操作异常）
     * - JMSException（JMS 操作异常）
     * - NamingException（命名异常）
     *
     * 由于 Java 是一门面向对象的编程语言，所以在 Java 中，把上述异常都称为异常对象。当程序
     * 执行到某一方法处产生异常时，Java 虚拟机 JVM 就会创建一个与已产生异常向匹配的异常对象，并将该异常对象抛出，如果程序没有捕捉到该异常对象（即
     * 没有对异常对象进行异常处理），则程序会中断。所有的异常和错误都继承自 Throwable 类。
     */
}
