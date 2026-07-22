package My_Java_Lessons.Section9.No9_5;

/**
 * 9.5 枚举类型（Enum）
 * 
 * 枚举类型是一种特殊的数据类型，它允许你定义一组常量。传统常量开发中习惯性地被定义在接口中。例如创建接口Constant，在Constant接口中定义两个常
 * 量Constant.A和Constant.B。语法如下：
 * <pre>
 * public interface Constants {
 *     public static final int Constants_A = 1;
 *     public static final int Constants_B = 12;
 * }
 * </pre>
 * 
 * 由于枚举类型是一种数据类型，因此它被视为一系列具有名称的常量的集合，从而在程序编译时检查数据类型的功能，使得枚举类型定义的常量更加安全和可靠，
 * 但也逐渐取代了传统的常量定义方式。使用枚举类型定义常量，可以避免使用静态常量定义时可能出现的命名冲突问题。语法如下：
 * <pre>
 * public enum Constants {
 *     Constants_A, Constants_B;
 * }
 * </pre>
 * 其中，enum是Java关键字，用于定义枚举类型。程序中可以通过Constants.Constants_A和Constants.Constants_B来访问/使用这些枚举类型的常量。
 */
public class SectionNight05 {
}
