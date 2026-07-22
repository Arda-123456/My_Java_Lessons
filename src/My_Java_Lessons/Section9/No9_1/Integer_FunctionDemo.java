package My_Java_Lessons.Section9.No9_1;

/**
 * Integer 类常用方法演示
 * <p>
 * 本示例演示了 Integer 类中常用的方法，包括：
 * 1. 字符串与整数的转换（parseInt、valueOf）
 * 2. 对象比较（equals）
 * 3. 进制转换（toBinaryString、toOctalString、toHexString、toString）
 */
public class Integer_FunctionDemo {
    static void main(String[] args) {
        // ========== 1. 字符串转整数 ==========

        // parseInt() 方法：将字符串转换为基本数据类型 int
        // 返回值是基本类型，不能为 null
        // 如果字符串格式不正确，会抛出 NumberFormatException 异常
        int num = Integer.parseInt("123");

        // valueOf() 方法：将字符串转换为包装类 Integer 对象
        // 返回值是 Integer 对象，会利用缓存机制（-128 ~ 127 范围内的值）
        // 内部实现：先调用 parseInt()，再调用 valueOf(int)
        Integer iNum = Integer.valueOf("123");

        // ========== 2. 对象比较 ==========

        // equals() 方法：比较 Integer 对象与指定对象是否相等
        // 注意：equals() 可以比较 Integer 对象和基本类型 int
        // 原理：基本类型 num 会自动装箱为 Integer 对象后再比较
        // 返回值：如果值相等返回 true，否则返回 false
        System.out.println("int数据与Integer对象的比较：" + iNum.equals(num));

        // ========== 3. 进制转换 ==========

        // toBinaryString() 方法：将整数转换为二进制字符串（无符号）
        // 123 的二进制表示为：1111011
        String str1 = Integer.toBinaryString(num);
        System.out.println("int数据的二进制表示：" + str1);

        // toOctalString() 方法：将整数转换为八进制字符串（无符号）
        // 123 的八进制表示为：173
        String str2 = Integer.toOctalString(num);
        System.out.println("int数据的八进制表示：" + str2);

        // toHexString() 方法：将整数转换为十六进制字符串（无符号）
        // 123 的十六进制表示为：7b
        String str3 = Integer.toHexString(num);
        System.out.println("int数据的十六进制表示：" + str3);

        // toString(int i, int radix) 方法：将整数转换为指定进制的字符串
        // 第二个参数 radix 指定进制基数（2 ~ 36）
        // 123 的 20 进制表示为：63（因为 6*20 + 3 = 123）
        String str4 = Integer.toString(num, 20);//获取数字的20进制表示字符串
        System.out.println("int数据的二十进制表示：" + str4);

        // ========== 4. parseInt() 和 valueOf() 的区别 ==========

        // parseInt() 返回基本数据类型 int，性能更好
        int primitiveInt = Integer.parseInt("456");

        // valueOf() 返回包装类 Integer 对象，可利用缓存
        Integer objectInt = Integer.valueOf("456");

        System.out.println("parseInt返回类型：" + primitiveInt + "（基本类型）");
        System.out.println("valueOf返回类型：" + objectInt + "（包装类对象）");

        // 当值为 -128 ~ 127 时，valueOf 会复用缓存对象
        Integer cache1 = Integer.valueOf(100);
        Integer cache2 = Integer.valueOf(100);
        System.out.println("缓存范围内的对象比较（100）：" + (cache1 == cache2));

        Integer cache3 = Integer.valueOf(200);
        Integer cache4 = Integer.valueOf(200);
        System.out.println("缓存范围外的对象比较（200）：" + (cache3 == cache4));

        // ========== 5. 进制转换的其他重载方法 ==========

        // parseInt(String s, int radix)：以指定进制解析字符串
        int fromBinary = Integer.parseInt("1111011", 2);
        int fromOctal = Integer.parseInt("173", 8);
        int fromHex = Integer.parseInt("7b", 16);

        System.out.println("二进制 1111011 转十进制：" + fromBinary);
        System.out.println("八进制 173 转十进制：" + fromOctal);
        System.out.println("十六进制 7b 转十进制：" + fromHex);

        // valueOf(String s, int radix)：以指定进制解析字符串，返回 Integer 对象
        Integer fromHexObj = Integer.valueOf("ff", 16);
        System.out.println("十六进制 ff 转 Integer 对象：" + fromHexObj);

        // decode(String nm)：解码字符串，支持多种进制前缀
        int decodeHex = Integer.decode("0x7b");
        int decodeOctal = Integer.decode("0173");
        int decodeHex2 = Integer.decode("#7b");

        System.out.println("decode解析十六进制 0x7b：" + decodeHex);
        System.out.println("decode解析八进制 0173：" + decodeOctal);
        System.out.println("decode解析十六进制 #7b：" + decodeHex2);

        // ========== 6. toString() 的其他用法 ==========

        // Integer.toString(int i)：静态方法，返回整数的十进制字符串表示
        String strFromInt = Integer.toString(789);
        System.out.println("Integer.toString(789)：" + strFromInt);

        // Integer.toString()：实例方法，返回此 Integer 对象的字符串表示
        Integer numObj = Integer.valueOf(789);
        String strFromObj = numObj.toString();
        System.out.println("numObj.toString()：" + strFromObj);

        // String.valueOf(int i)：通用方法，也可用于整数转字符串
        String strFromValueOf = String.valueOf(789);
        System.out.println("String.valueOf(789)：" + strFromValueOf);
    }
}
