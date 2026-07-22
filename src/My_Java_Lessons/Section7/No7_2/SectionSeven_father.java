package My_Java_Lessons.Section7.No7_2;

/**
 * --类的继承--
 * 继承的基本思想是基于某个父类的扩展，并制定出一个新的子类，子类可以继承父类原有的属性和方法，也可以增加原来父类所不具备的属性和方法，或者直接重写
 * 父类中的某些方法，例如：平行四边形是特殊的四边形，如果说平行四边形类继承了四边形类，那么平行四边形类就保留了四边形类的所有属性和方法的同时还扩展
 * 了一些平行四边形类特有的属性和方法。
 */
public class SectionSeven_father {
    /**
     * 结果属性，用于存储计算结果
     */
    public int result;
    /**
     * 加法方法，用于计算两个整数的和
     * @param x 第一个整数
     * @param y 第二个整数
     */
    void add(int x, int y) {
        result = x + y;
        System.out.println(result);
    }

    /**
     * 减法方法，用于计算两个整数的差
     * @param x 被减数，第一个整数
     * @param y 减减数，第二个整数
     */
    void minus(int x, int y) {
        result = x - y;
        System.out.println(result);
    }

    /**
     * 乘法方法，用于计算两个整数的积
     * @param x 第一个整数
     * @param y 第二个整数
     */
    void multiply(int x, int y) {
        result = x * y;
        System.out.println(result);
    }

    /**
     * 除法方法，用于计算两个整数的商
     * @param x 第一个整数作被除数
     * @param y 第二个整数作除数，且除数必须大于0，否则会报错
     */
    void division(int x, int y) {
        if (y >= 0) {
            result = x / y;
            System.out.println(result);
        } else {
            System.out.println("除数不合法！请输入大于0的除数");
        }
    }
}
