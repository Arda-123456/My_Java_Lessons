package My_Java_Lessons.Section1;

/**
 * 第一章 初识Java示例
 * 本示例涵盖了Java入门的主要知识点，包括：
 * 1. Java简介
 * 2. 搭建Java环境
 * 3. Java开发环境（IDEA）
 * 4. 程序调试
 * 5. AI coding开发的新范式
 * 6. Java社区和生态
 */
public class SectionOne {
    /**
     * 主方法 - Java程序的入口点
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        System.out.println("=== 第一章 初识Java ===\n");
        
        // 1.1 Java简介
        System.out.println("=== 1.1 Java简介 ===");
        System.out.println("1.1.1 什么是Java");
        System.out.println("Java是一种面向对象的编程语言，由Sun Microsystems（现Oracle）开发。");
        System.out.println("Java的核心优势：一次编译，到处运行（Write Once, Run Anywhere）。");
        
        System.out.println("\n1.1.2 Java的版本");
        System.out.println("Java的版本体系：");
        System.out.println("- Java SE（Standard Edition）：标准版，适用于桌面应用开发");
        System.out.println("- Jakarta EE（Enterprise Edition，原Java EE）：企业版，适用于企业级应用开发");
        System.out.println("  注：Java EE于2017年由Oracle捐赠给Eclipse基金会，更名为Jakarta EE");
        System.out.println("- Java ME（Micro Edition）：微型版，适用于嵌入式设备开发（现代开发中较少使用）");
        
        System.out.println("\n1.1.3 Java API文档");
        System.out.println("Java API文档是Java类库的官方文档，包含了所有类和方法的详细说明。");
        System.out.println("可通过Oracle官方网站查看：https://www.oracle.com/java/");
        
        // 1.2 搭建Java环境
        System.out.println("\n=== 1.2 搭建Java环境 ===");
        System.out.println("1.2.1 JDK的下载");
        System.out.println("JDK（Java Development Kit）是Java开发工具包，包含了编译器和运行环境。");
        System.out.println("可从Oracle官网或OpenJDK网站下载。");
        
        System.out.println("\n1.2.2 JDK的安装");
        System.out.println("按照安装向导步骤完成JDK的安装。");
        
        System.out.println("\n1.2.3 配置JDK");
        System.out.println("配置环境变量：");
        System.out.println("- JAVA_HOME：指向JDK安装目录");
        System.out.println("- PATH：添加%JAVA_HOME%\\bin");
        
        System.out.println("\n1.2.4 测试开发环境");
        System.out.println("打开命令提示符，输入以下命令测试：");
        System.out.println("- java -version：查看Java版本");
        System.out.println("- javac：查看编译器是否可用");
        
        // 1.3 Java开发环境（IDEA）
        System.out.println("\n=== 1.3 Java开发环境（IDEA） ===");
        System.out.println("1.3.1 集成开发环境简介");
        System.out.println("常用的Java集成开发环境：");
        System.out.println("- IntelliJ IDEA：功能强大的商业IDE");
        System.out.println("- Eclipse：开源的IDE");
        System.out.println("- NetBeans：另一种常用的IDE");
        
        System.out.println("\n1.3.2 创建Java项目");
        System.out.println("在IDEA中：File → New → Project → Java");
        
        System.out.println("\n1.3.3 创建Java类文件");
        System.out.println("在src目录上右键 → New → Java Class");
        
        System.out.println("\n1.3.4 使用代码编辑器编写代码");
        System.out.println("IDEA提供了智能代码补全、语法高亮等功能。");
        
        System.out.println("\n1.3.5 运行Java程序");
        System.out.println("- 点击类名左侧的绿色箭头");
        System.out.println("- 或右键选择Run 'ClassName.main()'");
        
        // 1.4 程序调试
        System.out.println("\n=== 1.4 程序调试 ===");
        System.out.println("调试步骤：");
        System.out.println("1. 在代码行号左侧点击设置断点");
        System.out.println("2. 以调试模式运行程序");
        System.out.println("3. 使用调试工具栏控制程序执行");
        System.out.println("4. 查看变量值和执行流程");
        
        // 1.5 AI coding开发的新范式
        System.out.println("\n=== 1.5 AI coding开发的新范式 ===");
        System.out.println("AI辅助编程工具可以帮助开发者：");
        System.out.println("- 自动生成代码");
        System.out.println("- 提供代码建议");
        System.out.println("- 检测代码错误");
        System.out.println("- 优化代码结构");
        
        // 1.6 Java社区和生态
        System.out.println("\n=== 1.6 Java社区和生态 ===");
        System.out.println("Java社区资源：");
        System.out.println("- Oracle Java官方网站：https://www.oracle.com/java/");
        System.out.println("- GitHub：https://github.com/（代码托管平台）");
        System.out.println("- Stack Overflow：https://stackoverflow.com/（技术问答平台）");
        System.out.println("- Maven中央仓库：https://mvnrepository.com/（依赖管理）");
        
        // 1.7 难点解答
        System.out.println("\n=== 1.7 难点解答 ===");
        System.out.println("1.7.1 JDK的常用组件");
        System.out.println("- javac：Java编译器");
        System.out.println("- java：Java运行时");
        System.out.println("- javadoc：生成API文档");
        System.out.println("- jar：打包工具");
        
        System.out.println("\n1.7.2 配置环境变量后Javac运行正常但编译时仍找不到文件");
        System.out.println("解决方案：");
        System.out.println("- 确保在正确的目录下执行编译命令");
        System.out.println("- 检查文件名和类名是否一致");
        System.out.println("- 检查包路径是否正确");
        
        // 1.8 小结及补充
        System.out.println("\n=== 1.8 小结及补充 ===");
        System.out.println("本章节介绍了Java的基础知识，包括：");
        System.out.println("- Java的简介和核心优势");
        System.out.println("- Java的版本体系");
        System.out.println("- JDK的下载、安装和配置");
        System.out.println("- IDE的使用方法");
        System.out.println("- 程序调试技巧");
        System.out.println("- AI辅助编程的新范式");
        System.out.println("- Java社区和生态资源");
        
        System.out.println("\n补充知识：");
        System.out.println("1. Java之父：詹姆斯·高斯林（James Gosling）");
        System.out.println("2. Java的运行方式：程序源代码 → JDK编译器 → 字节码 → JRE/JVM → 机器码 → 计算机执行");
        System.out.println("3. Java的特点：简单、面向对象、分布式、健壮、安全、平台无关、可移植、多线程、动态");
        
        System.out.println("\n通过本章节的学习，您已经对Java有了初步的了解，为后续的学习打下了基础。");
    }
}