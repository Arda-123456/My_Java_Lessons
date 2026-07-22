package My_Java_Lessons.Section6;

import java.util.Scanner;

/**
 * ==========================================
 * this 关键字示例
 * ==========================================
 * <p>
 * this 关键字的作用：
 * this 代表当前对象的引用（即当前正在执行的对象）
 * <p>
 * this 关键字的四种主要用法：
 * <p>
 * 用法1：this.成员变量
 * - 用于区分成员变量和局部变量（参数）重名的情况
 * - 例如：this.name = name;
 * <p>
 * 用法2：this()
 * - 用于调用本类的其他构造方法
 * - 必须放在构造方法的第一行
 * - 例如：this(参数);
 * <p>
 * 用法3：this.方法()
 * - 用于调用本类的其他方法
 * - 例如：this.sayHello();
 * <p>
 * 用法4：this
 * - 代表当前对象本身，可以作为返回值或参数传递
 * - 例如：return this;
 */

public class SectionSix06 {                 //类与对象 this关键字

    String name;
    int age;

    public SectionSix06() {                                                    //无参构造方法0：初始化默认值
        System.out.println("【无参构造方法0被调用】");
        this.name = "默认名字 null";                                             //默认姓名为 null
        this.age = 0;                                                          //默认年龄为 0
    }

    public SectionSix06(String name) {                                         //有参构造方法1：初始化姓名
        System.out.println("【有参构造方法1被调用】");
        this.name = name;                                                      //初始化姓名
        this.age = 18;                                                         //默认年龄为 18
    }

    public SectionSix06(String name, int age) {                                 //有参构造方法2：初始化姓名和年龄
        this(name);                                                             //调用有参构造方法1，初始化姓名
        System.out.println("【有参构造方法2被调用】");
        this.age = age;                                                         //初始化年龄
    }

    public void ask_name() {                                                   //普通成员方法：询问名字
        System.out.println("你好，我是" + this.name);
    }

    public void introduce() {                                                  //普通成员方法：介绍自己
        System.out.println("大家好，我是" + this.name + "，今年" + this.age + "岁");
        this.ask_name();
    }

    public SectionSix06 getMyself() {                                          //返回当前对象
        return this;
    }

    public static void main(String[] args) {
        System.out.println("========== 测试 this 关键字 ==========");
        System.out.println("\n--- 测试0：无参构造方法---");
        SectionSix06 obj0 = new SectionSix06();                                //调用无参构造方法0
        obj0.ask_name();

        System.out.println("\n--- 测试1：有参构造方法（一个参数）---");
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入名字：");
        SectionSix06 obj1 = new SectionSix06(sc.next());                       //调用有参构造方法1
        obj1.ask_name();

        System.out.println("\n--- 测试2：有参构造方法（两个参数）---");
        SectionSix06 obj2 = new SectionSix06("王先生", 30);           //调用有参构造方法2，传入参数name"王先生"和age"30"
        obj2.introduce();

        System.out.println("\n--- 测试3：返回当前对象 ---");
        SectionSix06 obj3 = obj2.getMyself();                                  //调用 getMyself 方法，返回当前对象 obj2
        System.out.println("obj2 和 obj3 是同一个对象吗？" + (obj2 == obj3));              //输出 true，说明 obj2 和 obj3 是同一个对象

        System.out.println("\n========== 总结 ==========");
        System.out.println("1. this.成员变量：区分成员变量和参数");
        System.out.println("2. this()：调用本类的其他构造方法");
        System.out.println("3. this.方法()：调用本类的其他方法");
        System.out.println("4. this：代表当前对象本身");
    }
}
