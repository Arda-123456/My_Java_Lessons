package My_Java_Lessons.Section6;

/**
 * 类的定义 语法：class 类名 {......}
 */
public class SectionSix02 {                 //类与对象 成员变量和成员方法
    /**
     * 类的成员变量 语法：数据类型 变量名称 [ = 值 ]； 与普通变量的定义一样
     */
    byte type_byte;                                         //整形
    short type_short;
    int type_int;
    long type_long;

    float type_float;                                       //浮点型
    double type_double;

    char type_char;                                         //字符型
    String type_string;                                     //字符串型

    boolean type_boolean;                                   //布尔型


    /**
     类的成员方法语法示例：
     [权限修饰符][返回值类型] 方法名/函数名 ([参数类型][参数名]) [throw 异常类型] {
     ...方法体（完成业务逻辑的代码）...
     return 返回值;  // 如果有返回值的话
     }

     方法的返回值：
     凡是可以用来创建对象的类型（任意基础类型、任意可用的类、任意类型的数组）都可以被返回，若有返回值则一定使用return关键字返回相应类型的数据。
     注意：return会强制终端方法

     方法的参数：
     调用方法时可以给该方法传递一个或多个值，传给方法的值叫实参，在方法内部接收实参的变量叫形参。形参的声明语法与普通变量的声明语法一样，且形参只在方法内部有效。
     在Java中方法的参数主要有三种，分别是：值参数、引用参数和不定长参数。
     1.参数可以有多个，不限类型 2.每一个参数都必须声明参数类型 3.调用方法时需要注意参数的顺序
     */

    /**
     * 示例1：有参数、有返回值、声明异常的完整方法
     *
     * @param a byte类型参数
     * @param b short类型参数
     * @param c int类型参数
     * @param d long类型参数
     * @return 四个参数相加的结果（int类型）
     * @throws ArithmeticException 如果结果超出int范围会抛出异常
     */
    public int int_add(byte a, short b, int c, long d) throws ArithmeticException {             //这里a、b、c、d为传入参数
        long add_result = (a + b + c + d);             // 计算四个数的和
        return Math.toIntExact(add_result);            // 将long类型转换为int类型返回                 这里add_result为返回值
    }

    /**
     * 示例2：无参数、无返回值的方法
     * void表示该方法没有返回值
     */
    void withoutArgument() {
        System.out.println("无参方法 - 没有参数也没有返回值");
    }

    /**
     * 示例3：无参数、返回int基本数据类型
     *
     * @return 返回int类型的0
     */
    int argument_int() {
        System.out.println("返回基本数据类型（int）");
        return 0;
    }

    /**
     * 示例4：无参数、返回double基本数据类型
     *
     * @return 返回double类型的0.1
     */
    double argument_double() {
        System.out.println("返回基本数据类型（double）");
        return 0.1;
    }

    /**
     * 示例5：无参数、返回char基本数据类型
     *
     * @return 返回字符'a'
     */
    char argument_char() {
        System.out.println("返回基本数据类型（char）");
        return 'a';
    }

    /**
     * 示例6：无参数、返回boolean基本数据类型
     *
     * @return 返回true
     */
    boolean argument_boolean() {
        System.out.println("返回基本数据类型（boolean）");
        return true;
    }

    /**
     * 示例7：无参数、返回String（字符串字面量）
     *
     * @return 返回字符串"String"
     */
    String argument_string() {
        System.out.println("返回字符串字面量");
        return "String";
    }

    /**
     * 示例8：无参数、返回String对象
     * 使用new关键字显式创建一个新的String对象
     *
     * @return 返回新创建的字符串对象
     */
    String returnStringObject() {
        System.out.println("返回一个字符串对象（使用new创建）");
        return new String("Object");
    }

    /**
     * 示例9：无参数、返回Integer包装类对象
     * Integer是int的包装类，可以将基本数据类型包装成对象
     *
     * @return 返回值为100的Integer对象
     */
    Integer returnIntegerObject() {
        System.out.println("返回Integer包装类对象");
        return Integer.valueOf(100);
    }

    /**
     * 示例10：无参数、返回Double包装类对象
     * Double是double的包装类
     *
     * @return 返回值为3.14159的Double对象
     */
    Double returnDoubleObject() {
        System.out.println("返回Double包装类对象");
        return Double.valueOf(3.14159);
    }

    /**
     * 示例11：无参数、返回int数组对象
     * 数组也是对象
     *
     * @return 返回包含1-5的int数组
     */
    int[] returnIntArray() {
        System.out.println("返回int数组对象");
        return new int[]{1, 2, 3, 4, 5};
    }

    /**
     * 示例12：无参数、返回当前类的对象
     * 方法可以返回自定义类的对象
     *
     * @return 返回新创建的SectionSix02对象
     */
    SectionSix02 returnSelfObject() {                       //注意：此方法是一个普通的成员方法，不是构造方法！构造方法的方法名必须与类名一致！
        System.out.println("返回当前类对象");                          //这里 返回值类型：SectionSix02  方法名：returnSelfObject
        return new SectionSix02();
    }

    /**
     * 示例13：有参数、无返回值的方法
     *
     * @param message 传入的字符串参数
     */
    void hasArgumentNoReturn(String message) {
        System.out.println("有参数无返回值的方法，接收到: " + message);
    }

    /**
     * 示例14：接收对象作为参数的方法
     * 参数可以是对象类型
     *
     * @param str String对象参数
     * @param num Integer对象参数
     */
    void takeObjectAsArgument(String str, Integer num) {
        System.out.println("接收对象作为参数的方法");
        System.out.println("字符串对象: " + str);
        System.out.println("Integer对象: " + num);
    }
}
