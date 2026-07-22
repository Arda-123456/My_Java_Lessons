package My_Java_Lessons.Section7.No7_4.Example02;

/**
 * 父类 - 用于演示既继承父类又实现接口
 * 
 * 【说明】
 * - 普通类（非抽象类）
 * - 有具体的属性和方法
 * - 可以被子类继承
 * 
 * 【命名规范】
 * - 属性使用前缀标识：fatherX, fatherY, fatherName
 * - 与子类属性命名风格保持一致：sonX, sonY, sonName
 */
public class SectionSevenE2_Father {
    // 父类的属性（使用前缀 father 标识，与子类命名风格一致）
    public int fatherX = 10;      // 公共整型变量 fatherX，初始值为 10
    public int fatherY = 20;      // 公共整型变量 fatherY，初始值为 20
    public String fatherName = "Father";  // 公共字符串变量 fatherName，初始值为"Father"

    /**
     * 父类方法 MethodExtends1
     * 可以被子类继承或重写
     */
    public void MethodExtends1() {
        System.out.println("SectionSevenE2_Father - MethodExtends1");
    }

    /**
     * 父类方法 MethodExtends2
     * 可以被子类继承或重写
     */
    public void MethodExtends2() {
        System.out.println("SectionSevenE2_Father - MethodExtends2");
    }

    public void printFatherAttributes() {
        System.out.println("【父类特有属性】");
        System.out.println("  fatherX = " + fatherX);
        System.out.println("  fatherY = " + fatherY);
        System.out.println("  fatherName = \"" + fatherName + "\"");
    }
}
