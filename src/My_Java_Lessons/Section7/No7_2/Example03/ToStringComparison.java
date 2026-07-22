package My_Java_Lessons.Section7.No7_2.Example03;

/**
 * toString() 方法三种实现方式的综合对比测试类
 * 
 * 本类用于演示和对比三种不同的 toString() 实现方式：
 * 1. 手动拼接字符串 - 简单直接，性能好
 * 2. String.format 格式化 - 格式清晰，易于控制数字格式
 * 3. Objects.toString 处理 null - 安全处理 null 值
 * 
 * 通过运行此类，可以一次性查看三种方式的效果对比，
 * 帮助理解不同实现方式的优缺点和适用场景。
 * 
 * @author 教学示例
 * @version 1.0
 * @see Book_01
 * @see Book_02
 * @see Book_03
 */
public class ToStringComparison {
    
    /**
     * 主方法 - 演示 toString() 三种实现方式的对比
     * 
     * @param args 命令行参数（未使用）
     */
    public static void main(String[] args) {
        // 打印标题
        System.out.println("╔═════════════════════════════════════════════════════════╗");
        System.out.println("║     toString() 方法三种实现方式对比                         ║");
        System.out.println("╚═════════════════════════════════════════════════════════╝\n");
        
        // ========== 方式 1：手动拼接 ==========
        // 演示 Book_01 类的手动拼接实现方式
        System.out.println("【方式 1】手动拼接字符串");
        System.out.println("────────────────────────────────────");
        Book_01 book1 = new Book_01("Java 程序设计", "张三", "88.00");
        System.out.println(book1);  // 自动调用 toString()
        System.out.println("优点：简单直接，性能好");
        System.out.println("缺点：代码较长，需手动处理 null\n");
        
        // ========== 方式 2：String.format ==========
        // 演示 Book_02 类的 String.format 格式化实现方式
        System.out.println("【方式 2】String.format 格式化");
        System.out.println("────────────────────────────────────");
        Book_02 book2 = new Book_02("Java 核心技术", "凯 S.霍斯特曼", 108.0);
        System.out.println(book2);  // 自动调用 toString()
        System.out.println("优点：格式清晰，易于控制数字格式");
        System.out.println("缺点：性能略低，需记忆格式化符号\n");
        
        // ========== 方式 3：Objects.toString ==========
        // 演示 Book_03 类的 Objects.toString 处理 null 实现方式
        System.out.println("【方式 3】Objects.toString 处理 null");
        System.out.println("────────────────────────────────────");
        // 创建完整信息的书籍对象
        Book_03 book3_complete = new Book_03("Java 编程思想", "Bruce Eckel", 108.0);
        // 创建所有字段为 null 的书籍对象，演示 null 值处理
        Book_03 book3_null = new Book_03(null, null, null);
        
        System.out.println("完整信息：");
        System.out.println(book3_complete);  // 自动调用 toString()
        System.out.println("\nnull 值处理：");
        System.out.println(book3_null);  // 自动调用 toString()，显示默认值
        System.out.println("优点：安全处理 null，可指定默认值");
        System.out.println("缺点：代码稍长\n");
        
        // ========== 综合对比 ==========
        // 总结三种方式的优缺点和使用建议
        System.out.println("╔═════════════════════════════════════════════════════════╗");
        System.out.println("║             toString() 三种方法使用建议                    ║");
        System.out.println("╚═════════════════════════════════════════════════════════╝\n");
        
        // 推荐优先级
        System.out.println("✅ 推荐优先级：");
        System.out.println("   1. 方式 1（手动拼接）- 日常开发首选");
        System.out.println("   2. 方式 2（格式化）  - 需要精确控制格式时");
        System.out.println("   3. 方式 3（Objects） - 字段可能为 null 时\n");
        
        // 最佳实践建议
        System.out.println("💡 最佳实践：");
        System.out.println("   - 简单场景：使用方式 1");
        System.out.println("   - 需要格式化数字：使用方式 2");
        System.out.println("   - 字段可能为 null：使用方式 3 或 IDE 自动生成");
        System.out.println("   - 实际项目中：直接使用 IDE 的自动生成功能\n");
        
        // IDE 快捷键提示
        System.out.println("🔧 IDE 快捷键：");
        System.out.println("   - IntelliJ IDEA: Alt + Insert → toString()");
        System.out.println("   - Eclipse: Source → Generate toString()");
        System.out.println("   - VS Code: 右键 → Generate toString()\n");
    }
}
