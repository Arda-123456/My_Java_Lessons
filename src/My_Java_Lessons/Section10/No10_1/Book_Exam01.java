package My_Java_Lessons.Section10.No10_1;

public class Book_Exam01<T> {   // 定义一个泛型类Book_Exam01，包含一个泛型类型T
    private T bookInfo;   // 定义一个泛型变量bookInfo

    public Book_Exam01(T bookInfo) {   // 定义一个构造方法，用于初始化变量bookInfo
        this.bookInfo = bookInfo;
    }

    public T getBookInfo() {   // 定义一个方法，用于返回变量bookInfo的值
        return bookInfo;
    }

    public static void main(String[] args) {    // 定义一个主方法，用于测试类Book_Exam01
        Book_Exam01<String> bookName = new Book_Exam01<String>("Java基础知识");   // 创建一个Book_Exam01 对象，储存书名为“Java基础知识”
        Book_Exam01<String> bookAuthor = new Book_Exam01<String>("Arda");
        Book_Exam01<Double> bookPrice = new Book_Exam01<Double>(108.00);
        Book_Exam01<Integer> bookData = new Book_Exam01<Integer>(20260101);
        Book_Exam01<Boolean> bookCheck = new Book_Exam01<Boolean>(true);
        Book_Exam01<String> bookIsbn = new Book_Exam01<String>("978-3-16-148410-0");

        System.out.println("书名：" + bookName.getBookInfo());   // 打印书名（打印书本信息）
        System.out.println("作者：" + bookAuthor.getBookInfo());
        System.out.println("价格：" + bookPrice.getBookInfo());
        System.out.println("出版日期：" + bookData.getBookInfo());
        System.out.println("正版校验：" + bookCheck.getBookInfo());
        System.out.println("ISBN：" + bookIsbn.getBookInfo());
    }
}