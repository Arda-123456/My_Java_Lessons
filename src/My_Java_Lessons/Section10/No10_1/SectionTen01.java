package My_Java_Lessons.Section10.No10_1;

public class SectionTen01 {
    /**
     * 10.1 泛型类
     * Java中的参数化类型被称作泛型。以集合为例，集合可以使用泛型限制被添加元素的数据类型，如果将不符合指定数据类型的元素添加到集合内，编译器就会报
     * 错。例如：Set<String> set = new HashSet<String>();这里Set<String>表明Set集合中只能添加String类型的数据或对象，如果将非String
     * 类型的数据或对象添加到集合内，编译器就会报错。如下：
     * set.add(123); // 编译错误。因为123是int类型，而set集合只能添加String类型的数据或对象，所以编辑器会报错。
     *
     * 除了集合，泛型还允许在定义类、接口和方法时声明类型形参，通过类型形参在创建对象、调用方法时指定参数的数据类型。
     *
     * 10.1.1 定义泛型类
     * 语法如下：
     * public class class_name<T1, T2, ...> { }
     * 其中，class_name是类的名称，T1, T2, ...是类型形参列表,代表被传入参数的数据类型。
     *
     * 10.1.2 泛型的用法
     * 在开发过程中，如果需要动态地指定参数类型，那么就需要使用泛型。泛型有多种用法，例如：
     * 定义泛型类时声明多个类型形参，例如：public class class_name<T1, T2, ...> { }
     * 定义泛型类时声明数组类型集合类声明元素的类型，例如：public class class_name<T> { T[] array; }
     * 定义泛型类时声明集合类型，例如：public class class_name<T> { List<T> list; }
     * 定义泛型方法时声明类型形参，例如：public <T> T method_name(T t) { }
     * 定义泛型接口时声明类型形参，例如：public interface interface_name<T> { }
     */
}
