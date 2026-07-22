package My_Java_Lessons.Section7.No7_5;

/**
 * Java 类包
 * 
 * 【教材原话】
 * 在 Java 中每定义好一个类，通过 Java 编译器进行编译之后，都会生成一个扩展名为.class 的文件，JVM 会将.class 文件加载到内存中并执行。当这个程序的规模逐
 * 渐庞大时，就很容易发生类名冲突的现象。那么 JDK API 中提供了成千上万具有各种功能的类，又是如何管理的呢？
 * 
 * Java 提供了一种管理文件的机制，即 ———— 类包，用于将类进行分类和管理。在 Java 中采用类包非常重要，类包不仅可以解决类名冲突问题，还可以在开发大型应
 * 用程序时，帮助开发人员管理很多应用程序组件，方便软件复用。类包可以看作是类的容器，一个类包中可以包含多个类。类包的定义和使用非常简单，只需要在类定
 * 义的之前添加一个 package 关键字，后跟类包的名称即可。例如：
 * package com.example;
 * 
 * 在 Java 中，包名设计应与文件结构相对应，如一个包名为 com.mingrisoft，那么 com.mingrisoft 包中的类就会被保存至 com 文件夹下的 mingrisoft 子文件夹
 * 下。没有定义包的类会被归纳在预设包（默认包）中。在实际开发中，应该为所有类设置包名，以避免类名冲突，并且使类的结构更加清晰，便于代码的维护和管理。
 * 
 * 在类中定义包名的语法如下：
 * package 包名 1[.包名 2[.包名 3[...]]];
 * 
 * 在上面的语法中，包名可以设置多个，包名与包名之间使用"."点号分割，包名的个数没有限制，其中前面的包名包含后面的包名，即包名是 hierarchical
 * （分层）的。
 * 在类中指定包名时需要将 package 放置在程序的最开始处，即一个源文件中只能存在一个 package 语句，并且必须放在第一行。它必须是文件中的第一行非注释代码，
 * 当使用 package 关键字为类指定包名后，包名将会称为类名的一部分，预示着这个类必须指定全名，即包名。类名。例如，如果一个类被定义在 com.mingrisoft 包中，
 * 那么这个类必须被定义为 com.mingrisoft.ClassName，其中 ClassName 是类名。
 * 
 * 定义完包名之后，JVM 在加载类时会根据包名的指定路径去加载类，因此包名的定义对于类的加载非常重要。如果要使用某个包中的类，可以使用 import 关键字指定，
 * 其语法如下：
 * import 包名 1.包名 2.包名 3.类名;
 * 
 * 在使用 import 关键字时，可以指定类的完整描述，但如果为了使用包中更多的类，则可以在包名后面加上".*"，表示导入该包中的所有类（此时可以在程序中使用包中
 * 的所有类，无需再使用包名进行限定）。例如：
 * import com.mingrisoft.*;
 * 
 * 在上面的代码中，import com.mingrisoft.*;表示导入 com.mingrisoft 包中的所有类，这样在使用该包中的类时，就无需再使用包名进行限定。
 * 
 * 【补充知识点】
 * 
 * 1. 包命名规范（约定俗成）
 *    - 全部小写
 *    - 使用域名反转：com.公司名。项目名。模块名
 *    - 例如：com.alibaba.fastjson.parser
 * 
 * 2. import 的两种方式
 *    - 单个导入：import java.util.ArrayList;
 *    - 通配符导入：import java.util.*;
 * 
 * 3. 默认导入的包
 *    - java.lang.* 自动导入，无需声明
 *    - 包含：String、System、Object、Math 等常用类
 * 
 * 4. static import（静态导入）
 *    - import static java.lang.Math.PI;
 *    - 可以直接使用 PI，而不需要 Math.PI
 * 
 * 5. 包的作用
 *    - 解决命名冲突
 *    - 访问控制（package、protected）
 *    - 代码组织和管理
 * 
 * 【示例代码】
 * 见下方演示类
 */
public class SectionSeven_5_2 {
    
    /**
     * 包的层次结构示例
     * 
     * 假设项目结构如下：
     * src/
     * └── com/
     *     └── example/
     *         ├── FileExam.Main.java              package com.example;
     *         ├── util/
     *         │   ├── StringUtils.java   package com.example.util;
     *         │   └── DateUtils.java     package com.example.util;
     *         └── model/
     *             ├── User.java          package com.example.model;
     *             └── Product.java       package com.example.model;
     */
    
    /**
     * import 使用示例
     * 
     * 【方式 1：单个类导入（推荐）】
     * import java.util.ArrayList;
     * import java.util.HashMap;
     * 
     * 优点：清晰明确，知道使用了哪些类
     * 缺点：类多时需要多行导入
     */
    
    /**
     * 【方式 2：通配符导入】
     * import java.util.*;
     * 
     * 优点：一行代码导入所有类
     * 缺点：不清楚具体使用了哪些类，可能导入不需要的类
     */
    
    /**
     * 【方式 3：静态导入】
     * import static java.lang.Math.PI;
     * import static java.lang.Math.*;
     * 
     * 使用：
     * double area = PI * r * r;  // 不需要写 Math.PI
     * double sqrt = sqrt(16);    // 不需要写 Math.sqrt
     */
    
    /**
     * 演示包的使用
     */
    public void demonstratePackageUsage() {
        // 使用 java.lang 包中的类（自动导入，无需 import）
        String str = "Hello, Package!";
        int length = str.length();
        
        // 使用 java.util 包中的类（需要 import）
        java.util.ArrayList<String> list = new java.util.ArrayList<>();
        list.add("包示例 1");
        list.add("包示例 2");
        
        System.out.println("包的使用演示：");
        System.out.println("  字符串：" + str);
        System.out.println("  长度：" + length);
        System.out.println("  列表：" + list);
    }
    
    /**
     * main 方法：运行测试
     */
    public static void main(String[] args) {
        SectionSeven_5_2 demo = new SectionSeven_5_2();
        demo.demonstratePackageUsage();
        
        System.out.println("\n【包（Package）总结】");
        System.out.println("1. 包的作用：");
        System.out.println("   - 解决类名冲突");
        System.out.println("   - 访问控制");
        System.out.println("   - 代码组织和管理");
        System.out.println("2. 包命名规范：");
        System.out.println("   - 全部小写");
        System.out.println("   - 域名反转：com.公司名。项目名");
        System.out.println("3. import 方式：");
        System.out.println("   - 单个导入：import java.util.ArrayList;");
        System.out.println("   - 通配符导入：import java.util.*;");
        System.out.println("   - 静态导入：import static java.lang.Math.PI;");
        System.out.println("4. 默认导入：");
        System.out.println("   - java.lang.* 自动导入");
        System.out.println("5. package 语句：");
        System.out.println("   - 必须在第一行（注释除外）");
        System.out.println("   - 一个文件只能有一个 package 语句");
    }
}
