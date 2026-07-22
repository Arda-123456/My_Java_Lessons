package My_Java_Lessons.Section6.Section02_Example;

/**
 * 成员方法的三种参数类型示例类
 * 包含值参数、引用参数和不定长参数的演示方法
 */
public class SectionSix02_class1 {                                  //演示类的成员方法及实例化  自定义方法/函数类文件
    /**
     * 值参数：
     * 表明实参和形参之间按值传递，当使用值参数的方法被调用时，编译器为形参分配存储单元，然后将对应的实参值赋值到形参中。
     * 由于是值类型的传递方式，所以方法中对应形参的修改并不会影响实参。
     */
    /**
     * 值参数 - 加法运算
     * @param a 加数1
     * @param b 加数2
     * @return a + b 的结果
     */
    int calculate_add(int a, int b) {
        int result = a + b;
        System.out.println();
        return result;
    }

    /**
     * 值参数 - 减法运算
     * @param a 被减数
     * @param b 减数
     * @return a - b 的结果
     */
    int calculate_minus(int a, int b) {
        int result = a - b;
        System.out.println();
        return result;
    }

    /**
     * 值参数 - 乘法运算
     * @param a 乘数1
     * @param b 乘数2
     * @return a * b 的结果
     */
    int calculate_multiply(int a, int b) {
        int result = a * b;
        System.out.println();
        return result;
    }

    /**
     * 值参数 - 除法运算
     * @param a 被除数
     * @param b 除数
     * @return a / b 的结果
     */
    int calculate_division(int a, int b) {
        int result = -1;
        if (b < 0)
            System.out.println("被除数不能小于0");
        result = a / b;
        System.out.println();
        return result;
    }


    /**
     * 引用参数：
     * 如果在给方法传递参数时，参数的类型是数组或者其他引用类型，那么在方法中对参数的修改会反映到原有的数组或者其他引用类型上，这种类型的参数被称之为引用参数。
     */
    /**
     * 引用参数 - 计算圆的周长
     * 注意：由于是引用参数，方法内对数组的修改会直接影响原数组
     * @param i 包含半径的数组，方法执行后会被修改为周长
     */
    void cycle_perimeter(double[] i) {
        for (int j = 0; j < i.length; j++)
            i[j] = 2 * i[j] * 3.14;
    }

    /**
     * 不定长参数：
     * 声明方法时如果有若干个相同类型的参数，可以定义为不定长参数，该类型的参数声明如下：
     * 权限修饰符 返回值类型 方法名(参数类型... 参数名)
     */
    /**
     * 不定长参数 - 累加运算
     * @param x 不定长参数，可以接收任意数量的int值
     * @return 所有参数的累加和
     */
    int calculate_sigma(int... x) {
        int result = 0;
        for (int j : x)
            result += j;
        return result;
    }
}
