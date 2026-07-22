package My_Java_Lessons.Section8.No8_3;

/**
 * 测试 SectionEight03 中 throws 和 throw 的使用
 * 
 * 调用带有 throws 声明的方法时，必须处理异常：
 * 1. 使用 try-catch 块捕获并处理异常
 * 2. 或者在调用方法上也声明 throws（继续向上抛出）
 */
public class SectionEight03_Test {
    public static void main(String[] args) {
        // 创建测试对象
        SectionEight03 sectionEight03 = new SectionEight03();
        
        // 测试 method1：演示 throws 和 throw 的使用
        System.out.println("===== 测试 method1 =====");
        try {
            sectionEight03.method1("参数1", "参数2");
        } catch (Exception e) {
            // 使用System.err打印错误信息，比printStackTrace更可控
            System.err.println("捕获到异常: " + e.getMessage());
        }
        
        // 测试 method2：演示多个异常的 throws 声明
        System.out.println("\n===== 测试 method2 =====");
        try {
            // 正常情况
            sectionEight03.method2("123");
            
            // 测试空字符串情况（会抛出 IllegalArgumentException）
            sectionEight03.method2("");
        } catch (NumberFormatException e) {
            // 捕获数字格式异常
            System.err.println("数字格式错误: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            // 捕获非法参数异常
            System.err.println("参数错误: " + e.getMessage());
        }
        
        // 测试自定义异常的使用
        System.out.println("\n===== 测试自定义异常 =====");
        try {
            // 正常情况
            sectionEight03.setAge(25);
            
            // 测试不合法的年龄（会抛出 AgeException）
            sectionEight03.setAge(200);
        } catch (AgeException e) {
            // 捕获自定义异常
            System.err.println("年龄异常: " + e.getMessage());
        }
    }
}
