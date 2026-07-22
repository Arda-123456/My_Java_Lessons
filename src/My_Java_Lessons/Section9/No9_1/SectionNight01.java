package My_Java_Lessons.Section9.No9_1;

/**
 * 9.1 包装类概述
 * 
 * Java是一种面向对象的编程语言，为了能把基本数据类型当作对象处理，Java提出了包装类的概念，包装类分别把Java中 8个基本数据类型包装成相应的类，
 * 这样就可以通过对象来调用各自包装类中许多实用的方法。Java中8个基本数据类型各自对应的包装类如下表：
 * <p>
 * |-------------|-------------|
 * | 基本数据类型  | 对应的包装类   |
 * |-------------|-------------|
 * | byte        | Byte        |
 * | short       | Short       |
 * | int         | Integer     |
 * | long        | Long        |
 * | float       | Float       |
 * | double      | Double      |
 * | char        | Character   |
 * | boolean     | Boolean     |
 * |-------------|-------------|
 * 
 * 
 * 【补充知识点1：包装类的继承关系】
 * 所有的数值型包装类（Byte、Short、Integer、Long、Float、Double）都继承自 java.lang.Number 抽象类，
 * Number 类定义了将包装类对象转换为各种基本数据类型的方法：
 * - byteValue()、shortValue()、intValue()、longValue()、floatValue()、doubleValue()
 * 
 * Character 和 Boolean 类直接继承自 Object 类，不继承 Number 类。
 * 
 * 
 * 【补充知识点2：自动装箱（Autoboxing）与自动拆箱（Unboxing）】
 * Java 5.0 引入了自动装箱和自动拆箱机制，可以在基本数据类型和对应的包装类之间自动转换。
 * 
 * 自动装箱：基本数据类型 -> 包装类
 * 示例：Integer i = 100;  // 编译器自动转换为 Integer i = Integer.valueOf(100);
 * 
 * 自动拆箱：包装类 -> 基本数据类型
 * 示例：int n = i;  // 编译器自动转换为 int n = i.intValue();
 * 
 * 
 * 【补充知识点3：包装类的缓存机制】
 * 为了提高性能，某些包装类会对常用值进行缓存，避免重复创建对象：
 * 
 * - Integer：缓存 -128 到 127 之间的值
 *   示例：Integer a = 100; Integer b = 100;  // a == b 为 true（指向同一个对象）
 *         Integer c = 200; Integer d = 200;  // c == d 为 false（超出缓存范围，创建新对象）
 * 
 * - Long：缓存 -128 到 127 之间的值
 * - Short：缓存 -128 到 127 之间的值
 * - Byte：缓存所有值（因为范围是 -128 到 127）
 * - Character：缓存 0 到 127 之间的值
 * - Boolean：缓存 TRUE 和 FALSE 两个对象
 * 
 * 注意：Float 和 Double 没有缓存机制，因为浮点数的取值范围太大。
 * 
 * 
 * 【补充知识点4：包装类与 null 值处理】
 * 包装类是对象，可以为 null，而基本数据类型不能为 null。
 * 在使用包装类时要注意空指针异常（NullPointerException）：
 * 
 * 示例：
 * Integer num = null;
 * int value = num;  // 抛出 NullPointerException（自动拆箱时发生）
 * 
 * 最佳实践：在拆箱前应先检查包装类对象是否为 null。
 * 
 * 
 * 【补充知识点5：为什么需要包装类】
 * 1. 使基本数据类型能够作为对象使用，可以调用方法
 * 2. 集合类（如 ArrayList、HashMap）只能存储对象，不能存储基本数据类型
 * 3. 提供类型转换、进制转换等实用方法
 * 4. 支持泛型（如 List<Integer>）
 * 5. 在反射（Reflection）中作为类型标识
 */
public class SectionNight01 {
    public static void main(String[] args) {
        // ========== 示例1：自动装箱与自动拆箱 ==========
        System.out.println("===== 自动装箱与自动拆箱 =====");
        
        // 自动装箱：基本类型 -> 包装类
        Integer autoBoxed = 100;
        System.out.println("自动装箱：Integer i = 100; -> " + autoBoxed);
        
        // 自动拆箱：包装类 -> 基本类型
        int autoUnboxed = autoBoxed;
        System.out.println("自动拆箱：int n = i; -> " + autoUnboxed);
        
        // ========== 示例2：包装类的缓存机制 ==========
        System.out.println("\n===== 包装类的缓存机制 =====");
        
        // 缓存范围内（-128 ~ 127）：复用同一个对象
        Integer cache1 = 100;
        Integer cache2 = 100;
        System.out.println("缓存范围内（100）：cache1 == cache2 -> " + (cache1 == cache2));
        
        // 缓存范围外：创建新对象
        Integer noCache1 = 200;
        Integer noCache2 = 200;
        System.out.println("缓存范围外（200）：noCache1 == noCache2 -> " + (noCache1 == noCache2));
        
        // 正确比较方式：使用 equals() 比较值
        System.out.println("使用 equals() 比较（200）：noCache1.equals(noCache2) -> " + noCache1.equals(noCache2));
        
        // ========== 示例3：包装类与 null 值处理 ==========
        System.out.println("\n===== 包装类与 null 值处理 =====");
        
        // 包装类可以为 null
        Integer nullableNum = null;
        System.out.println("包装类可以为 null：" + nullableNum);
        
        // 拆箱前必须检查 null，否则抛出 NullPointerException
        if (nullableNum != null) {
            int value = nullableNum;
            System.out.println("安全拆箱：" + value);
        } else {
            System.out.println("拆箱前检查：值为 null，跳过拆箱");
        }
        
        // ========== 示例4：包装类在集合中的应用 ==========
        System.out.println("\n===== 包装类在集合中的应用 =====");
        
        // 基本类型不能直接存入集合，必须使用包装类
        java.util.ArrayList<Integer> list = new java.util.ArrayList<>();
        list.add(10);  // 自动装箱
        list.add(20);
        list.add(30);
        System.out.println("集合中的元素：" + list);
        
        // 获取元素时自动拆箱
        int firstElement = list.get(0);
        System.out.println("获取第一个元素（自动拆箱）：" + firstElement);
        
        // ========== 示例5：数值型包装类继承 Number ==========
        System.out.println("\n===== 数值型包装类继承 Number =====");
        
        Number num1 = Integer.valueOf(100);
        Number num2 = Double.valueOf(3.14);
        Number num3 = Long.valueOf(9999999999L);
        
        // 通过 Number 类的统一方法转换
        System.out.println("Integer 转 int：" + num1.intValue());
        System.out.println("Double 转 double：" + num2.doubleValue());
        System.out.println("Long 转 long：" + num3.longValue());
    }
}
