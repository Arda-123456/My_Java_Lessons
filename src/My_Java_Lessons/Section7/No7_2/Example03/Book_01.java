package My_Java_Lessons.Section7.No7_2.Example03;

/**
 * Book_01 类 - 演示 toString() 方法（方式 1：手动拼接）
 * 
 * 这是最常用、最简单的方式
 */
public class Book_01 {
    String title;   // 书名
    String author;  // 作者
    String price;   // 价格（注意：实际应该用 double 类型）
    
    /**
     * 构造方法
     */
    public Book_01(String title, String author, String price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
    
    /**
     * 重写 toString() 方法 - 方式 1：手动拼接
     * 
     * 优点：
     * 1. 简单直接
     * 2. 性能好（不需要额外方法调用）
     * 3. 灵活控制格式
     * 
     * 缺点：
     * 1. 代码较长
     * 2. 需要手动处理 null 值
     */
    @Override
    public String toString() {
        // 手动拼接字符串
        // 格式：Book_01{title='xxx', author='xxx', price='xxx'}
        return "Book_01{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", price='" + price + '\'' +
                '}';
    }
    
    /**
     * 主方法 - 演示 toString() 的自动调用
     */
    public static void main(String[] args) {
        System.out.println("=== 方式 1：手动拼接字符串 ===\n");
        
        // 创建 Book_01 对象
        Book_01 book01 = new Book_01("Java 程序设计", "张三", "88.00");
        
        // 场景 1：直接打印对象（自动调用 toString()）
        System.out.println("【场景 1】直接打印对象：");
        System.out.println(book01);
        System.out.println();
        
        // 场景 2：字符串拼接（自动调用 toString()）
        System.out.println("【场景 2】字符串拼接：");
        String info = "书籍信息：" + book01;
        System.out.println(info);
        System.out.println();
        
        // 场景 3：字符串格式化（自动调用 toString()）
        System.out.println("【场景 3】字符串格式化：");
        String msg = String.format("详细信息：%s", book01);
        System.out.println(msg);
        System.out.println();
        
        // 场景 4：放入集合中打印
        System.out.println("【场景 4】放入集合中：");
        java.util.ArrayList<Book_01> list = new java.util.ArrayList<>();
        list.add(book01);
        list.add(new Book_01("Python 编程", "李四", "75.00"));
        System.out.println(list);
        System.out.println();
        
        System.out.println("总结：手动拼接简单直接，适合大多数场景！");
    }
}
