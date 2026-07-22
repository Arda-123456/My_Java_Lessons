package My_Java_Lessons.Section10.No10_1;

public class Book_Exam03<T> {   // 定义一个泛型类Book_Exam03，包含一个泛型数组bookInfo
    private T[] bookInfo;   // 定义一个泛型数组bookInfo

    public Book_Exam03(T[] bookInfo) {   // 定义一个构造方法，用于初始化数组bookInfo
        this.bookInfo = bookInfo;
    }

    public void showBookInfo() {   // 定义一个方法，用于显示数组元素
        System.out.println("Book name\tAuthor\tPrice\n");   // 打印表头
        System.out.println("--------------------------------------------------\n");  // 打印分隔线

        for (T t : bookInfo) {           // 遍历数组
            System.out.print(t + "\t");  // 打印数组元素
        }
    }

    static void main(String[] args) {   // 定义一个主方法，用于测试类Book_Exam03
        String[] info = {"Java基础知识", "Arda", "108.00"};   // 定义一个字符串数组info
        Book_Exam03<String> book = new Book_Exam03<String>(info);   // 创建一个Book_Exam03对象book
        book.showBookInfo();
    }
}
