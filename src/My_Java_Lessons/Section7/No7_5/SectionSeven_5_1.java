package My_Java_Lessons.Section7.No7_5;

/**
 * 访问控制符
 * 
 * 【教材原话】
 * public 公有，所有类可见   [本类 - 可见][本类所在包 - 可见][其他包中的子类 - 可见][其他包中的非子类 - 可见]
 * protected 保护，子类可见 [本类 - 可见][本类所在包 - 可见][其他包中的子类 - 可见][其他包中的非子类 - 不可见]
 * default 默认，包内可见   [本类 - 可见][本类所在包 - 可见][其他包中的子类 - 不可见][其他包中的非子类 - 不可见]
 * private 私有，类内可见   [本类 - 可见][本类所在包 - 不可见][其他包中的子类 - 不可见][其他包中的非子类 - 不可见]
 * 
 * 【访问控制符详解】
 * Java 提供了 4 种访问控制符，用于控制类、方法、变量的访问权限
 * 
 * 【访问权限对比表】
 * +------------+--------+-----------+--------------+------------------+
 * | 访问控制符 | 本类   | 本类所在包 | 其他包的子类 | 其他包的非子类   |
 * +------------+--------+-----------+--------------+------------------+
 * | public     | ✅ 可见 | ✅ 可见    | ✅ 可见       | ✅ 可见           |
 * | protected  | ✅ 可见 | ✅ 可见    | ✅ 可见       | ❌ 不可见         |
 * | default    | ✅ 可见 | ✅ 可见    | ❌ 不可见     | ❌ 不可见         |
 * | private    | ✅ 可见 | ❌ 不可见  | ❌ 不可见     | ❌ 不可见         |
 * +------------+--------+-----------+--------------+------------------+
 * 
 * 【使用建议】
 * 1. 类：通常使用 public 或 default（不写）
 * 2. 方法：根据需求选择，通常使用 public 或 protected
 * 3. 变量：通常使用 private，通过 getter/setter 方法访问
 * 
 * 【示例代码】
 * 见下方演示类
 */
public class SectionSeven_5_1 {
    // ========== 变量访问控制符示例 ==========
    
    /**
     * public 变量：所有类可见
     * 使用场景：常量、需要全局访问的变量
     */
    public int publicVar = 1;
    
    /**
     * protected 变量：子类可见
     * 使用场景：希望子类访问，但不希望外部类访问的变量
     */
    protected int protectedVar = 2;
    
    /**
     * default 变量：包内可见（不写访问修饰符）
     * 使用场景：只希望同一个包中的类访问
     */
    int defaultVar = 3;
    
    /**
     * private 变量：仅本类可见
     * 使用场景：封装数据，通过 getter/setter 访问
     */
    private int privateVar = 4;
    
    // ========== 方法访问控制符示例 ==========
    
    /**
     * public 方法：所有类可见
     */
    public void publicMethod() {
        System.out.println("public 方法：所有类可见");
    }
    
    /**
     * protected 方法：子类可见
     */
    protected void protectedMethod() {
        System.out.println("protected 方法：子类可见");
    }
    
    /**
     * default 方法：包内可见
     */
    void defaultMethod() {
        System.out.println("default 方法：包内可见");
    }
    
    /**
     * private 方法：仅本类可见
     * 使用场景：内部辅助方法
     */
    private void privateMethod() {
        System.out.println("private 方法：仅本类可见");
    }
    
    /**
     * 公共方法，用于访问私有变量
     * 这是封装的标准做法
     */
    public int getPrivateVar() {
        return privateVar;
    }
    
    public void setPrivateVar(int value) {
        this.privateVar = value;
    }
    
    /**
     * 测试方法：演示在本类中可以访问所有控制符的成员
     */
    public void testAccess() {
        // ✅ 在本类中，可以访问所有控制符的成员
        System.out.println("本类访问测试：");
        System.out.println("  publicVar = " + publicVar);
        System.out.println("  protectedVar = " + protectedVar);
        System.out.println("  defaultVar = " + defaultVar);
        System.out.println("  privateVar = " + privateVar);
        
        publicMethod();
        protectedMethod();
        defaultMethod();
        privateMethod();
    }
    
    /**
     * main 方法：运行测试
     */
    public static void main(String[] args) {
        SectionSeven_5_1 obj = new SectionSeven_5_1();
        obj.testAccess();
        
        System.out.println("\n【访问控制符总结】");
        System.out.println("1. public：最宽松，所有类可见");
        System.out.println("2. protected：中等，包内 + 子类可见");
        System.out.println("3. default：较严格，仅包内可见");
        System.out.println("4. private：最严格，仅本类可见");
        System.out.println("\n【封装原则】");
        System.out.println("- 变量通常设为 private");
        System.out.println("- 提供 public 的 getter/setter 方法");
        System.out.println("- 方法根据需求选择合适的访问控制符");
    }
}
