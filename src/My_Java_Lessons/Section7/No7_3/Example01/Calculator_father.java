package My_Java_Lessons.Section7.No7_3.Example01;

/**
 * --类的多态--
 * 在Java中，多态的含义是“一种定义，多种实现”，例如，运算符“+”作用于两个整形变量的目的是求和，作用于两个字符型/字符串型量的目的是将其连接在一起。
 * 类的多态性可以以从两个方面体现：一是方法的重载，二是类的上下转型。
 */
public class Calculator_father {
    int result;

    void add(int x, int y) {
        result = x + y;
        System.out.println(result);
    }

    void minus(int x, int y) {
        result = x - y;
        System.out.println(result);
    }

    void multiply(int x, int y) {
        result = x * y;
        System.out.println(result);
    }

    void division(int x, int y) {
        if (y >= 0) {
            result = x / y;
            System.out.println(result);
        } else {
            System.out.println("除数不合法！请输入大于0的除数");
        }
    }
    void printResult() {
        System.out.println("result=" + result);
    }
}
