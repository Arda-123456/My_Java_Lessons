package My_Java_Lessons.Section10.No10_1;

public class Book_Exam02<T1, T2, T3> {  // 定义一个泛型类Book_Exam02，包含三个泛型类型T1, T2, T3
    private T1 t1;  // 定义一个泛型变量t1
    private T2 t2;  // 定义一个泛型变量t2
    private T3 t3;  // 定义一个泛型变量t3

    public Book_Exam02(T1 t1, T2 t2, T3 t3) {  // 定义一个构造方法，用于初始化变量t1, t2, t3
        this.t1 = t1;  // 将传入的参数t1赋值给变量t1
        this.t2 = t2;  // 将传入的参数t2赋值给变量t2
        this.t3 = t3;  // 将传入的参数t3赋值给变量t3
    }

    public void show() {  // 定义一个方法，用于显示变量t1, t2, t3的值
        System.out.println(t1);  // 打印变量t1的值
        System.out.println(t2);  // 打印变量t2的值
        System.out.println(t3);  // 打印变量t3的值

    }

    public static void main(String[] args) {  // 定义一个主方法，用于测试类Book_Exam02
        Book_Exam02<String, Integer, Double> book = new Book_Exam02<String, Integer, Double>("Java基础知识", 20260101, 108.00);  // 创建一个Book_Exam02对象book
        book.show();  // 调用方法show()，显示变量t1, t2, t3的值
    }
}
