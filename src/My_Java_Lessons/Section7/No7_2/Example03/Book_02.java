package My_Java_Lessons.Section7.No7_2.Example03;

/**
 * Book_02 类 - 演示 toString() 方法（方式 2：String.format 格式化）
 *
 * 使用 String.format 进行格式化输出，代码更优雅
 */
public class Book_02 {
    String title;    // 书名
    String author;   // 作者
    double price;    // 价格（使用 double 类型）

    /**
     * 构造方法
     */
    public Book_02(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    /**
     * 重写 toString() 方法 - 方式 2：String.format 格式化
     *
     * 优点：
     * 1. 代码格式清晰
     * 2. 易于控制数字格式（如保留 2 位小数）
     * 3. 可读性好
     *
     * 缺点：
     * 1. 性能略低于手动拼接（需要解析格式字符串）
     * 2. 需要记忆格式化符号
     *
     * 常用格式化符号：
     * %s - 字符串
     * %d - 整数
     * %f - 浮点数（%.2f 表示保留 2 位小数）
     * %% - 百分号
     */
    @Override
    public String toString() {
        // 使用 String.format 格式化
        // %.2f 表示保留 2 位小数
        return String.format(
                "Book_02{title='%s', author='%s', price=%.2f}",
                title,
                author,
                price
        );
    }

    /**
     * 主方法 - 演示 toString() 的使用
     */
    public static void main(String[] args) {
        System.out.println("=== 方式 2：String.format 格式化 ===\n");

        // 创建 Book_02 对象
        Book_02 book02 = new Book_02("Java 核心技术", "凯 S.霍斯特曼", 108.0);

        // 打印对象
        System.out.println("【场景 1】直接打印：");
        System.out.println(book02);
        System.out.println();

        // 创建另一个对象（价格有很多小数位）
        Book_02 book02_2 = new Book_02("Effective Java", "Joshua Bloch", 79.999);
        System.out.println("【场景 2】价格格式化（自动保留 2 位小数）：");
        System.out.println("原价：" + book02_2.price);
        System.out.println("toString: " + book02_2);
        System.out.println("注意：price=%.2f 自动将 79.999 格式化为 80.00");
        System.out.println();

        // 字符串拼接
        System.out.println("【场景 3】字符串拼接：");
        String info = "推荐书籍：" + book02;
        System.out.println(info);
        System.out.println();

        // 对比两种方式
        System.out.println("【对比】手动拼接 vs String.format：");
        System.out.println("手动拼接：Book{title='xxx', price='88.00'}  (价格需要手动处理)");
        System.out.println("格式化：  Book{title='xxx', price=88.00}   (自动保留 2 位小数)");
        System.out.println();

        System.out.println("总结：String.format 适合需要精确控制格式的场景！");
    }
}
