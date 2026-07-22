package My_Java_Lessons.Section2;

/**
 * var关键字示例（Java 10+）
 * var是Java 10引入的局部变量类型推断关键字，
 * 允许编译器根据右侧的初始化表达式自动推断变量的类型。
 *
 * 注意：var不是关键字，而是一个保留类型名，
 * 这意味着var可以作为变量名使用（但不推荐）。
 */
public class VarTest {
    public static void main(String[] args) {
        System.out.println("=== var 局部变量类型推断 ===\n");

        // 1. 基本用法：编译器根据右侧表达式推断类型
        System.out.println("1. 基本用法");
        var intValue = 100;           // 推断为 int
        var doubleValue = 3.14;       // 推断为 double
        var floatValue = 2.5f;        // 推断为 float（因为有f后缀）
        var longValue = 100000L;      // 推断为 long（因为有L后缀）
        var booleanValue = true;      // 推断为 boolean
        var charValue = 'A';          // 推断为 char
        var stringValue = "Hello";    // 推断为 String

        System.out.println("var intValue = 100        → 类型: int,    值: " + intValue);
        System.out.println("var doubleValue = 3.14    → 类型: double, 值: " + doubleValue);
        System.out.println("var floatValue = 2.5f     → 类型: float,  值: " + floatValue);
        System.out.println("var longValue = 100000L   → 类型: long,   值: " + longValue);
        System.out.println("var booleanValue = true   → 类型: boolean,值: " + booleanValue);
        System.out.println("var charValue = 'A'       → 类型: char,   值: " + charValue);
        System.out.println("var stringValue = \"Hello\" → 类型: String, 值: " + stringValue);

        // 2. var与数组和集合
        System.out.println("\n2. var与数组和集合");
        var numbers = new int[]{1, 2, 3, 4, 5};           // 推断为 int[]
        var names = new String[]{"Alice", "Bob", "Carol"}; // 推断为 String[]
        System.out.println("var numbers = new int[]{...}  → 类型: int[]");
        System.out.println("var names = new String[]{...} → 类型: String[]");

        // 使用var简化集合的声明（需配合Java 9+的List.of等方法）
        var list = java.util.List.of("苹果", "香蕉", "橘子"); // 推断为 List<String>
        System.out.println("var list = List.of(...)      → 类型: List<String>, 值: " + list);

        // 3. var在for循环中的使用
        System.out.println("\n3. var在for循环中的使用");
        System.out.print("增强for循环: ");
        for (var fruit : list) {
            System.out.print(fruit + " ");
        }
        System.out.println();

        System.out.print("普通for循环: ");
        for (var i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();

        // 4. var的限制
        System.out.println("\n4. var的使用限制");
        System.out.println("以下情况不能使用var：");
        System.out.println("- 没有初始化的变量声明：var x; （错误，编译器无法推断类型）");
        System.out.println("- 初始化为null：var x = null; （错误，无法推断类型）");
        System.out.println("- 方法参数和返回类型：不能用var声明方法参数或返回类型");
        System.out.println("- 成员变量（字段）：不能用var声明类的成员变量");
        System.out.println("- 数组初始化简写：var arr = {1,2,3}; （错误，需写为 new int[]{1,2,3}）");

        // 5. var与var的对比
        System.out.println("\n5. var与传统声明的对比");
        // 传统写法
        java.util.ArrayList<String> traditionalList = new java.util.ArrayList<String>();
        // var写法（更简洁）
        var varList = new java.util.ArrayList<String>(); // 推断为 ArrayList<String>
        varList.add("Java");
        varList.add("Python");
        System.out.println("传统写法: ArrayList<String> list = new ArrayList<String>()");
        System.out.println("var写法:  var list = new ArrayList<String>()");
        System.out.println("var推断结果: " + varList);

        // 6. var的最佳实践
        System.out.println("\n6. var的最佳实践");
        System.out.println("- 当右侧类型显而易见时，使用var可以提高可读性");
        System.out.println("- 当右侧类型复杂时（如泛型嵌套），var可以简化代码");
        System.out.println("- 当类型信息对理解代码很重要时，避免使用var");
        System.out.println("- 变量名应能体现其含义，弥补类型不可见的不足");
        System.out.println("- var是编译期特性，不影响运行时性能");

        // 示例：类型复杂时var的优势
        var map = new java.util.HashMap<String, java.util.List<Integer>>();
        // 对比传统写法：HashMap<String, List<Integer>> map = new HashMap<>();
        System.out.println("\n复杂泛型类型使用var更简洁：");
        System.out.println("传统: HashMap<String, List<Integer>> map = new HashMap<>()");
        System.out.println("var:  var map = new HashMap<String, List<Integer>>()");
    }
}
