package My_Java_Lessons.Section9.No9_1;

/**
 * Integer 类详解
 * <p>
 * java.lang包中的Byte类、Short类、Integer类、Long类分别对应基本数据类型byte、short、int、long。由于上述包装类都是Number类的子类，
 * 都继承了Number类中的方法，且都是对整数进行操作，所以上述4个包装类包含的方法也基本相同。下面将以Integer类为例，介绍这些类中的构造方法、常用
 * 的方法和常用属性、常量。
 * <p>
 * <p>
 * ==============================================================================
 * 一、构造方法
 * ==============================================================================
 * <p>
 * Integer类的构造方法有4个，分别如下：
 * <p>
 * 【构造方法1】public Integer(int value)
 * 该方法以一个int类型的变量value作为参数，创建一个Integer对象。
 * 示例代码：
 * int num = 10;
 * Integer integer = new Integer(num);
 * <p>
 * <p>
 * 【构造方法2】public Integer(String s) throws NumberFormatException
 * 该方法以一个String类型的变量s作为参数，创建一个Integer对象。
 * 示例代码：
 * String str = "10";
 * Integer integer = new Integer(str);
 * 注意：如果字符串不是有效的整数格式，将抛出 NumberFormatException 异常。
 * 例如：new Integer("abc") 会抛出异常。
 * <p>
 * <p>
 * 【构造方法3】public Integer(long value)（已过时，Java 9 起标记为 @Deprecated）
 * 该方法以一个long类型的变量value作为参数，创建一个Integer对象。
 * 示例代码：
 * long num = 10;
 * Integer integer = new Integer(num);
 * 注意：从 Java 9 开始，所有 Integer 的构造方法都被标记为过时，推荐使用 valueOf() 方法代替。
 * <p>
 * <p>
 * 【构造方法4】public Integer(Integer value)（已过时，Java 9 起标记为 @Deprecated）
 * 该方法以一个Integer类型的变量value作为参数，创建一个Integer对象。
 * 示例代码：
 * Integer num = new Integer(10);
 * Integer integer = new Integer(num);
 * 注意：从 Java 9 开始被标记为过时，直接使用原对象即可，或使用 valueOf() 方法。
 * <p>
 * <p>
 * 【补充说明：推荐的创建方式（Java 9+）】
 * - 使用 valueOf() 方法：Integer i = Integer.valueOf(10);  // 可利用缓存，性能更好
 * - 使用自动装箱：Integer i = 10;  // 编译器自动调用 valueOf()
 */

/**
 * ==============================================================================
 * 二、常用方法
 * ==============================================================================
 * 见下表
 *
 * | 方法名 | 返回值 | 功能描述 |
 * | ---- | ---- | ---- |
 * | valueOf(String str) | Integer | 返回String型参数值的Integer对象，将字符串str转换为Integer对象 |
 * | valueOf(String str, int radix) | Integer | 以指定进制解析字符串，返回Integer对象。如 valueOf("1010", 2) 返回 10 |
 * | valueOf(int i) | Integer | 返回指定int值的Integer对象（优先从缓存中获取） |
 * | parseInt(String str) | int | 返回与String型参数值等价的int值，将字符串str转换为int值 |
 * | parseInt(String str, int radix) | int | 以指定进制解析字符串，返回int值。如 parseInt("1010", 2) 返回 10 |
 * | toString() | String | 返回一个表示Integer对象值的String字符串对象（可以指定进制基数，如二进制、八进制、十六进制） |
 * | toString(int i) | String | 静态方法，返回指定int值的字符串表示 |
 * | toString(int i, int radix) | String | 静态方法，以指定进制返回int值的字符串表示 |
 * | toBinaryString(int i) | String | 以二进制无符号整数形式返回一个表示Integer对象值的二进制字符串对象（表现形式） |
 * | toOctalString(int i) | String | 以八进制无符号整数形式返回一个表示Integer对象值的八进制字符串对象（表现形式） |
 * | toHexString(int i) | String | 以十六进制无符号整数形式返回一个表示Integer对象值的十六进制字符串对象（表现形式） |
 * | equals(Object obj) | boolean | 比较此对象与指定对象是否相等 |
 * | intValue() | int | 返回此Integer对象的值 |
 * | shortValue() | short | 返回此Integer对象的值 |
 * | byteValue() | byte | 返回此Integer对象的值 |
 * | longValue() | long | 返回此Integer对象的值 |
 * | floatValue() | float | 返回此Integer对象转换为float类型的值 |
 * | doubleValue() | double | 返回此Integer对象转换为double类型的值 |
 * | compareTo(Integer anotherInteger) | int | 比较两个Integer对象的值，返回一个int值。如果这两个值相等，则返回0；如果调用此方法的
 *   Integer对象的值比参数anotherInteger大，则返回一个正数；如果调用此方法的Integer对象的值比参数anotherInteger小，则返回一个负数 |
 * | compare(int x, int y) | int | 静态方法，比较两个int值。x>y返回正数，x<y返回负数，x==y返回0（Java 7+） |
 * | hashCode() | int | 返回此Integer对象的哈希码值（等于其int值） |
 * | hashCode(int value) | int | 静态方法，返回指定int值的哈希码（Java 8+） |
 * | decode(String nm) | Integer | 静态方法，解码字符串为Integer，支持十进制、十六进制（0x/0X/#开头）、八进制（0开头） |
 * | getInteger(String nm) | Integer | 静态方法，获取系统属性指定的整数值 |
 * | getInteger(String nm, int val) | Integer | 静态方法，获取系统属性指定的整数值，若不存在则返回默认值val |
 * | reverse(int i) | int | 静态方法，返回指定int值的二进制补码表示形式的镜像位序列 |
 * | rotateLeft(int i, int distance) | int | 静态方法，将int值向左循环移位指定距离 |
 * | reverseBytes(int i) | int | 静态方法，反转int值的字节顺序 |
 * | signum(int i) | int | 静态方法，返回int值的符号函数值：负数返回-1，0返回0，正数返回1 |
 * | sum(int a, int b) | int | 静态方法，返回两个int值的和（Java 8+） |
 * | max(int a, int b) | int | 静态方法，返回两个int值中的较大值（Java 8+） |
 * | min(int a, int b) | int | 静态方法，返回两个int值中的较小值（Java 8+） |
 * | numberOfLeadingZeros(int i) | int | 静态方法，返回int值最高位之前0的个数 |
 * | numberOfTrailingZeros(int i) | int | 静态方法，返回int值最低位之后0的个数 |
 * | bitCount(int i) | int | 静态方法，返回int值二进制表示中1的个数（汉明重量） |
 * | highestOneBit(int i) | int | 静态方法，保留int值最高位的1，其余位设为0 |
 * | lowestOneBit(int i) | int | 静态方法，保留int值最低位的1，其余位设为0 |
 */

/**
 * ==============================================================================
 * 三、常用属性、常量
 * ==============================================================================
 * Integer类中定义了一些常用属性、常量，见下表
 *
 * | 属性名 | 属性值 | 功能描述 |
 * | ---- | ---- | ---- |
 * | MAX_VALUE | 2147483647 | int数据类型的最大值 |
 * | MIN_VALUE | -2147483648 | int数据类型的最小值 |
 * | SIZE | 32 | int数据类型所占的位数 |
 * | BYTES | 4 | int数据类型所占的字节数 |
 * | TYPE | int.class | 表示基本类型int的Class实例 |
 *
 *
 * ==============================================================================
 * 四、补充知识点：进制转换示例
 * ==============================================================================
 *
 * 【十进制转其他进制】
 * Integer.toBinaryString(10)   -> "1010"
 * Integer.toOctalString(10)    -> "12"
 * Integer.toHexString(255)     -> "ff"
 * Integer.toString(10, 2)      -> "1010"  （任意进制）
 *
 * 【其他进制转十进制】
 * Integer.parseInt("1010", 2)      -> 10
 * Integer.parseInt("12", 8)        -> 10
 * Integer.parseInt("ff", 16)       -> 255
 * Integer.decode("0xff")           -> 255
 * Integer.decode("012")            -> 10（八进制）
 *
 *
 * ==============================================================================
 * 五、补充知识点：字符串与整数的相互转换
 * ==============================================================================
 *
 * 【字符串转整数（推荐方式）】
 * int num1 = Integer.parseInt("123");         // 返回基本类型int
 * Integer num2 = Integer.valueOf("123");      // 返回包装类Integer（可利用缓存）
 *
 * 【整数转字符串】
 * String s1 = String.valueOf(123);            // 通用方式
 * String s2 = Integer.toString(123);          // Integer类的方法
 * String s3 = 123 + "";                       // 隐式转换（性能较差，不推荐）
 *
 *
 * ==============================================================================
 * 六、补充知识点：parseInt() 和 valueOf() 的区别
 * ==============================================================================
 *
 * - parseInt(String) 返回基本数据类型 int
 * - valueOf(String) 返回包装类 Integer 对象
 *
 * 实际上，valueOf() 的内部实现是先调用 parseInt()，再调用 valueOf(int)：
 * public static Integer valueOf(String s) throws NumberFormatException {
 *     return Integer.valueOf(parseInt(s, 10));
 * }
 *
 * 如果只需要基本类型，使用 parseInt() 更高效；如果需要对象，使用 valueOf()。
 *
 *
 * ==============================================================================
 * 七、补充知识点：NumberFormatException 异常处理
 * ==============================================================================
 *
 * 当字符串无法解析为整数时，会抛出 NumberFormatException 异常。
 * 常见情况：
 * - 字符串包含非数字字符：Integer.parseInt("abc")
 * - 字符串为空：Integer.parseInt("")
 * - 字符串为null：Integer.parseInt(null)
 * - 超出int范围：Integer.parseInt("9999999999")
 *
 * 最佳实践：在转换前应进行验证或使用 try-catch 捕获异常。
 * 示例：
 * try {
 *     int num = Integer.parseInt(str);
 * } catch (NumberFormatException e) {
 *     // 处理异常，如设置默认值或提示用户
 * }
 */
public class SectionNignt01_Integer {
}
