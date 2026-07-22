package My_Java_Lessons.Section7.No7_2.Example03;

/**
 * Student 类 - 演示 equals() 方法
 * 
 * 通过重写 equals() 方法，实现根据学生的姓名和学号判断两个学生是否相同
 */
public class Student {
    String name;  // 姓名
    int age;      // 年龄
    int id;       // 学号（用于比较的关键字段）
    
    /**
     * 构造方法
     * @param name 学生姓名
     * @param id 学生学号
     */
    public Student(String name, int id) {
        this.name = name;
        this.id = id;
        // age 字段暂时不使用，可以后续设置
    }
    
    /**
     * 重写 equals() 方法 - 判断两个学生是否相等
     * 
     * 比较规则：姓名和学号都相同，则认为是同一个学生
     * 
     * @param obj 要比较的对象
     * @return 如果相等返回 true，否则返回 false
     */
    @Override
    public boolean equals(Object obj) {
        // 第 1 步：快速检查 - 是否是同一个对象（内存地址相同）
        if (this == obj) {
            return true;
        }
        
        // 第 2 步：检查是否为 null 或不同类型
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        
        // 第 3 步：类型转换（向下转型）
        Student other = (Student) obj;
        
        // 第 4 步：比较关键字段
        // id 是基本类型，使用 == 比较
        // name 是引用类型（String），使用 equals() 比较
        return id == other.id && name.equals(other.name);
    }
    
    /**
     * 重写 toString() 方法 - 方便打印学生信息
     * @return 学生的字符串表示
     */
    @Override
    public String toString() {
        return "学生 [姓名=" + name + ", 学号=" + id + "]";
    }
    
    /**
     * 主方法 - 演示 equals() 的使用
     */
    public static void main(String[] args) {
        System.out.println("=== 演示 equals() 方法 ===\n");
        
        // 创建第 1 个学生对象
        Student s1 = new Student("张三", 1001);
        
        // 创建第 2 个学生对象（内容和 s1 相同，但是不同的对象）
        Student s2 = new Student("张三", 1001);
        
        // 创建第 3 个学生对象（s1 的引用，指向同一个对象）
        Student s3 = s1;
        
        // 打印学生信息
        System.out.println(s1);  // 自动调用 toString()
        System.out.println(s2);
        System.out.println(s3);
        System.out.println();
        
        // 比较 1：s1 和 s2（内容相同，但是不同的对象）
        System.out.println("=== 比较 1：s1 和 s2 ===");
        System.out.println("s1 == s2: " + (s1 == s2));           // false（不同的对象）
        System.out.println("s1.equals(s2): " + s1.equals(s2));   // true（内容相同）
        System.out.println();
        
        // 比较 2：s1 和 s3（同一个对象）
        System.out.println("=== 比较 2：s1 和 s3 ===");
        System.out.println("s1 == s3: " + (s1 == s3));           // true（同一个对象）
        System.out.println("s1.equals(s3): " + s1.equals(s3));   // true（内容相同）
        System.out.println();
        
        // 比较 3：创建不同的学生
        Student s4 = new Student("李四", 1002);
        System.out.println("=== 比较 3：s1 和 s4（不同的学生） ===");
        System.out.println(s4);
        System.out.println("s1 == s4: " + (s1 == s4));           // false（不同的对象）
        System.out.println("s1.equals(s4): " + s1.equals(s4));   // false（内容不同）
        System.out.println();
        
        // 总结
        System.out.println("=== 总结 ===");
        System.out.println("== 运算符：比较对象的内存地址（是否是同一个对象）");
        System.out.println("equals() 方法：比较对象的内容（是否相等）");
    }
}
