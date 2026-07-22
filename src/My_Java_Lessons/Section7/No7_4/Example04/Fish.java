package My_Java_Lessons.Section7.No7_4.Example04;

/**
 * 鱼类：继承自动物抽象类，实现游泳接口
 * 
 * 【专业知识点】
 * 展示一个类如何继承抽象类并实现接口
 * 鱼不会飞，所以只实现 Swimmable 接口
 */
public class Fish extends Animal implements Swimmable {
    private String fishType;  // 鱼的种类（淡水鱼/海水鱼）
    
    public Fish(String name, int age, String color, String fishType) {
        super(name, age, color);
        this.fishType = fishType;
        System.out.println("【构造方法】创建了一条鱼：" + name + "，种类：" + fishType);
    }
    
    // ========== 实现 Animal 抽象类的方法 ==========
    @Override
    public void makeSound() {
        System.out.println(name + " 吐泡泡...（鱼不会发出声音）");
    }
    
    @Override
    public void move() {
        System.out.println(name + " 用鳍和尾巴游动");
    }
    
    // ========== 实现 Swimmable 接口的方法 ==========
    @Override
    public void swim() {
        System.out.println(name + " 在" + fishType + "中游泳，最大深度：" + MAX_DEPTH + "米");
    }
    
    /**
     * 鱼的特有方法
     */
    public void showFishType() {
        System.out.println(name + " 是" + fishType);
    }
}
