package My_Java_Lessons.Section7.No7_4.Example02;

/**
 * 接口是抽象类的延伸，可以将它看作是纯粹的抽象类，接口中的所有方法都没有方法体，只有方法签名。
 * 接口存在的意义在于定义一个标准，让实现该接口的类必须实现其中的方法。这样可以让一个类既能继承父类的属性和方法，又能实现接口中定义的方法，从而实现多
 * 态性。
 *
 * 接口使用 interface 关键字定义，接口中的方法默认是 public abstract 的，不能有方法体。接口中的属性默认是 public static final 的，即接口
 * 中的属性是常量。其语法如下：
 * [访问修饰符] interface 接口名 {
 *     [访问修饰符] 类型 常量名 = 值;
 *     [访问修饰符] 方法名 (参数列表);
 * }
 *
 * [访问修饰符]：可选的访问修饰符，可以是 public 或默认（不写访问修饰符）。接口不能使用 protected 和 private 修饰。
 * 如果省略访问修饰符，则为默认（package-private）访问级别；如果指定为 public，则可以被任何类访问。
 * 接口名：必选参数，用于指定接口的名称。接口名的命名必须是合法的 Java 标识符，要求首字母大写，通常采用大写 I 开头，后跟接口名，例如 IMyInterface。
 * extends 父接口名列表：可选参数，用于指定要定义的接口继承于哪个父接口。一个接口可以继承多个父接口，多个父接口之间用逗号分隔。当使用 extends 关键
 * 字时，父接口名为必选参数，必须指定父接口名列表，此时接口继承了父接口中的所有方法和常量。如果接口没有继承任何父接口，则可以省略
 * extends 关键字。
 * interface IMyInterface extends IInterface1, IInterface2 {
 * }
 *
 * 接口示例
 */
public interface ISectionSeven {
    void method1();

    void method2();

    void method3();

}
