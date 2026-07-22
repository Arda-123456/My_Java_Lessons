package My_Java_Lessons.Section7.No7_2.Example03;

/**
 * Person 类 - 演示 clone() 方法
 * 
 * 为什么要实现 Cloneable 接口？
 * - Cloneable 是一个标记接口，告诉 JVM 这个类允许被克隆
 * - 如果不实现，调用 clone() 会抛出 CloneNotSupportedException 异常
 */
public class Person implements Cloneable {
    String name;  // 姓名
    int age;      // 年龄
    
    /**
     * 重写 clone 方法
     * @return 克隆后的对象
     */
    @Override
    protected Object clone() throws CloneNotSupportedException {
        // super.clone() 调用 Object 类的 clone 方法
        // 它会创建一个新对象，并复制所有属性的值
        return super.clone();
    }
    
    /**
     * 主方法 - 演示如何使用 clone()
     */
    public static void main(String[] args) {
        // 创建第 1 个对象（原对象）
        Person p1 = new Person();
        p1.name = "张三";
        p1.age = 25;
        
        System.out.println("=== 克隆前的对象 ===");
        System.out.println("p1 的姓名：" + p1.name);  // 输出：张三
        System.out.println("p1 的年龄：" + p1.age);    // 输出：25
        System.out.println("p1 的哈希码：" + p1.hashCode());
        
        // 克隆对象
        try {
            Person p2 = (Person) p1.clone();
            
            System.out.println("\n=== 克隆后的对象 ===");
            System.out.println("p2 的姓名：" + p2.name);  // 输出：张三
            System.out.println("p2 的年龄：" + p2.age);    // 输出：25
            System.out.println("p2 的哈希码：" + p2.hashCode());
            
            System.out.println("\n=== 验证是独立的对象 ===");
            System.out.println("p1 和 p2 是同一个对象吗？" + (p1 == p2));  // false
            
            // 修改 p2 的属性
            p2.name = "李四";
            p2.age = 30;
            
            System.out.println("\n=== 修改 p2 后的对比 ===");
            System.out.println("p1 的姓名：" + p1.name);  // 仍然是：张三
            System.out.println("p2 的姓名：" + p2.name);  // 变成：李四
            System.out.println("p1 的年龄：" + p1.age);    // 仍然是：25
            System.out.println("p2 的年龄：" + p2.age);    // 变成：30
            
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
    }
}
