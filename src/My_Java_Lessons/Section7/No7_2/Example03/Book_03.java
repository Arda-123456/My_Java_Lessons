package My_Java_Lessons.Section7.No7_2.Example03;

import java.util.Objects;

/**
 * Book_03 类 - 演示 toString() 方法（方式 3：Objects.toString 处理 null）
 * 
 * 使用 Objects.toString() 安全处理 null 值，避免空指针异常
 */
public class Book_03 {
    String title;    // 书名
    String author;   // 作者
    Double price;    // 价格（使用包装类，可能为 null）
    
    /**
     * 构造方法
     */
    public Book_03(String title, String author, Double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
    
    /**
     * 重写 toString() 方法 - 方式 3：使用 Objects.toString 处理 null
     * 
     * Objects.toString(obj, defaultValue) 的作用：
     * - 如果 obj 不为 null，返回 obj.toString()
     * - 如果 obj 为 null，返回 defaultValue
     * 
     * 优点：
     * 1. 安全处理 null 值
     * 2. 可以指定默认值
     * 3. 代码简洁
     * 
     * 缺点：
     * 1. 代码稍长
     * 2. 需要导入 Objects 类
     */
    @Override
    public String toString() {
        // 使用 Objects.toString 处理可能为 null 的字段
        // 第二个参数是默认值（当字段为 null 时显示）
        return "Book_03{" +
                "title='" + Objects.toString(title, "未知书名") + '\'' +
                ", author='" + Objects.toString(author, "佚名") + '\'' +
                ", price=" + Objects.toString(price, "暂无报价") +
                '}';
    }
    
    /**
     * 主方法 - 演示 null 值处理
     */
    public static void main(String[] args) {
        System.out.println("=== 方式 3：Objects.toString 处理 null ===\n");
        
        // 场景 1：所有字段都有值
        System.out.println("【场景 1】完整信息：");
        Book_03 book03_1 = new Book_03("Java 编程思想", "Bruce Eckel", 108.0);
        System.out.println(book03_1);
        System.out.println();
        
        // 场景 2：部分字段为 null
        System.out.println("【场景 2】作者为 null：");
        Book_03 book03_2 = new Book_03("未知书籍", null, 75.0);
        System.out.println(book03_2);
        System.out.println("注意：author 显示为默认值'佚名'");
        System.out.println();
        
        // 场景 3：多个字段为 null
        System.out.println("【场景 3】书名和价格为 null：");
        Book_03 book03_3 = new Book_03(null, "李四", null);
        System.out.println(book03_3);
        System.out.println("注意：title 和 price 显示为默认值");
        System.out.println();
        
        // 场景 4：所有字段都为 null
        System.out.println("【场景 4】所有字段都为 null：");
        Book_03 book03_4 = new Book_03(null, null, null);
        System.out.println(book03_4);
        System.out.println();
        
        // 对比：如果不使用 Objects.toString 会怎样？
        System.out.println("【对比】不使用 Objects.toString 的后果：");
        System.out.println("如果直接拼接：title='" + null + "'");
        System.out.println("不会抛异常，但会显示'title='null''（字符串\"null\"）");
        System.out.println("使用 Objects.toString 可以显示更有意义的默认值！");
        System.out.println();
        
        System.out.println("总结：Objects.toString 适合处理可能为 null 的字段！");
    }
}
