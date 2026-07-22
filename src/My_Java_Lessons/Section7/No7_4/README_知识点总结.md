# Section 7.4 知识点总结 - 抽象类与接口

## 📚 目录结构

```
No7_4/
├── Example01/                  # 抽象类示例
│   ├── SectionSevenE1_Father.java     # 抽象父类
│   ├── SectionSeven_E1_Son01.java     # 普通子类 1
│   ├── SectionSeven_E1_Son02.java     # 普通子类 2
│   ├── SectionSeven_E1_Son03.java     # 抽象子类
│   └── SectionSeven_Text.java         # 抽象类测试类
├── Example02/                  # 接口与继承的组合
│   ├── ISectionSeven.java             # 基础接口
│   ├── ISectionSeven_son.java         # 子接口
│   ├── SectionSevenE2_Father.java     # 父类
│   ├── SectionSeven_Implement01.java  # 只实现接口
│   ├── SectionSeven_Implement02.java  # 实现子接口
│   ├── SectionSevenE2_Extends_And_Implement.java  # 既继承又实现（核心）
│   └── SectionSeven_Test.java         # 接口测试类
├── Example03/                  # 多重继承与多实现
│   ├── ISectionSeven_Father.java      # 父亲接口
│   ├── ISectionSeven_Mother.java      # 母亲接口
│   ├── MultipleInheritance.java       # 实现两个接口
│   ├── MultipleImplement.java         # 继承实现类
│   └── SectionSeven_Test.java         # 多重继承测试类
└── Example04/                  # 抽象类与接口的综合应用
    ├── Animal.java                    # 抽象类：动物
    ├── Swimmable.java                 # 接口：可游泳的
    ├── Flyable.java                   # 接口：可飞行的
    ├── Dog.java                       # 狗类（继承抽象类）
    ├── Duck.java                      # 鸭子类（继承 + 多接口）
    ├── Fish.java                      # 鱼类（继承 + 单接口）
    └── SectionSeven_Test.java         # 综合测试类
```

---

## 一、抽象类（Abstract Class）- Example01

### 1.1 抽象类的概念

**教材原话**：
> 虽然可以使用两组对边分别平行的四边形和两条边相等的三角形分别定义平行四边形和等腰三角形，但却不能使用具体的语言定义图像。在 Java 中，把类似无法使用具体语言定义的图形类称之为抽象类。

**抽象类的定义**：
> 在 Java 中抽象类不能产生对象实例，只能作为其他类的父类使用。定义抽象类时需要使用 `abstract` 关键字，抽象类中可以包含抽象方法，也可以包含具体方法。

**定义抽象类的语法**：
```java
[访问修饰符] abstract class 类名 {
    类体
}
```

**定义抽象方法的语法**：
```java
[访问修饰符] abstract void 方法名 (参数列表);
```

### 1.2 Example01 示例：抽象类体系

**抽象父类**：
```java
public abstract class SectionSevenE1_Father {
    // 抽象类的属性
    public int a;        // 公共整型变量 a
    public String b;     // 公共字符串变量 b
    
    /**
     * 抽象方法 method1
     * 没有方法体，必须由子类实现
     */
    public abstract void method1();
    
    /**
     * 具体方法 method2
     * 有方法体，子类可以直接使用或重写
     */
    public void method2() {
        System.out.println("Father - 具体方法 method2");
    }
}
```

**普通子类（实现所有抽象方法）**：
```java
public class SectionSeven_E1_Son01 extends SectionSevenE1_Father {
    /**
     * 实现父类的抽象方法 method1
     */
    @Override
    public void method1() {
        System.out.println("Son01 - 实现 method1：方式 1");
    }
}

public class SectionSeven_E1_Son02 extends SectionSevenE1_Father {
    /**
     * 实现父类的抽象方法 method1（不同的实现）
     */
    @Override
    public void method1() {
        System.out.println("Son02 - 实现 method1：方式 2");
    }
}
```

**抽象子类（可以不实现父类抽象方法）**：
```java
public abstract class SectionSeven_E1_Son03 extends SectionSevenE1_Father {
    /**
     * 新增的抽象方法 method3
     * 该方法必须由 Son03 的非抽象子类实现
     */
    public abstract void method3();
}
```

### 1.3 抽象类的特点

| 特点 | 说明 |
|------|------|
| ❌ 不能实例化 | 抽象类不能创建对象（`new AbstractClass()` 编译错误） |
| ✅ 可以有构造方法 | 供子类调用（使用 `super()`） |
| ✅ 可以有抽象方法 | 没有方法体，必须由子类实现 |
| ✅ 可以有具体方法 | 有方法体，子类可以直接使用或重写 |
| ✅ 可以有属性 | 与普通类相同，可以有各种类型的属性 |
| ⚠️ 有抽象方法必须是抽象类 | 包含抽象方法的类必须声明为抽象类 |
| ⚠️ 子类必须实现所有抽象方法 | 除非子类也是抽象类 |

### 1.4 抽象类的使用场景

**场景 1：匿名内部类实现抽象类**：
```java
SectionSevenE1_Father father = new SectionSevenE1_Father() {
    @Override
    public void method1() {
        System.out.println("匿名内部类 - 实现 method1");
    }
};

father.method1();  // 调用实现的方法
father.method2();  // 调用继承的具体方法
```

**场景 2：普通子类实现**：
```java
SectionSeven_E1_Son01 son01 = new SectionSeven_E1_Son01();
son01.method1();  // 调用子类实现的 method1
son01.method2();  // 调用继承自父类的 method2

SectionSeven_E1_Son02 son02 = new SectionSeven_E1_Son02();
son02.method1();  // 调用子类实现的 method1（不同的实现）
```

**场景 3：抽象子类的匿名实现**：
```java
SectionSeven_E1_Son03 son03 = new SectionSeven_E1_Son03() {
    @Override
    public void method1() {
        System.out.println("Son03 匿名类 - 实现 method1");
    }
    
    @Override
    public void method3() {
        System.out.println("Son03 匿名类 - 实现 method3");
    }
};

son03.method1();  // 实现父类的抽象方法
son03.method3();  // 实现抽象子类新增的抽象方法
```

### 1.5 抽象类的核心知识点

**抽象类 vs 普通类**：
```java
// ❌ 错误：抽象类不能直接实例化
SectionSevenE1_Father father = new SectionSevenE1_Father();

// ✅ 正确：抽象类引用指向子类对象
SectionSevenE1_Father father1 = new SectionSeven_E1_Son01();
SectionSevenE1_Father father2 = new SectionSeven_E1_Son02();
SectionSevenE1_Father father3 = new SectionSeven_E1_Son03() {
    @Override
    public void method1() { /* 实现 */ }
    @Override
    public void method3() { /* 实现 */ }
};
```

**抽象方法 vs 具体方法**：
| 特性 | 抽象方法 | 具体方法 |
|------|---------|---------|
| 方法体 | 无（以分号结尾） | 有（方法体） |
| 修饰符 | 必须有 `abstract` | 不能有 `abstract` |
| 实现 | 子类必须实现 | 子类可以直接使用或重写 |
| 目的 | 定义规范，强制子类实现 | 提供通用实现，减少代码重复 |

---

## 二、接口（Interface）- Example02

### 2.1 接口的概念

**教材原话**：
> 接口是抽象类的延伸，可以将它看作是纯粹的抽象类，接口中的所有方法都没有方法体，只有方法签名。
> 接口存在的意义在于定义一个标准，让实现该接口的类必须实现其中的方法。

**接口的定义**：
> 接口使用 `interface` 关键字定义，接口中的方法默认是 `public abstract` 的，不能有方法体。接口中的属性默认是 `public static final` 的，即接口中的属性是常量。

**定义接口的语法**：
```java
[访问修饰符] interface 接口名 {
    [访问修饰符] 类型 常量名 = 值;
    [访问修饰符] 方法名 (参数列表);
}
```

**接口继承的语法**：
```java
[访问修饰符] interface 接口名 extends 父接口 1, 父接口 2, ... {
    // 接口体
}
```

### 2.2 Example02 示例：接口体系

**基础接口**：
```java
public interface ISectionSeven {
    void method1();
    void method2();
    void method3();
}
```

**子接口（继承父接口）**：
```java
public interface ISectionSeven_son extends ISectionSeven {
    void method4();
    void method5();
}
```

**只实现接口的类**：
```java
public class SectionSeven_Implement01 implements ISectionSeven {
    @Override
    public void method1() {
        System.out.println("Implement01 - 实现 method1");
    }
    
    @Override
    public void method2() {
        System.out.println("Implement01 - 实现 method2");
    }
    
    @Override
    public void method3() {
        System.out.println("Implement01 - 实现 method3");
    }
}
```

**实现子接口的类**：
```java
public class SectionSeven_Implement02 implements ISectionSeven_son {
    // 必须实现父接口的方法
    @Override
    public void method1() {
        System.out.println("Implement02 - 实现 method1");
    }
    
    @Override
    public void method2() {
        System.out.println("Implement02 - 实现 method2");
    }
    
    @Override
    public void method3() {
        System.out.println("Implement02 - 实现 method3");
    }
    
    // 必须实现子接口新增的方法
    @Override
    public void method4() {
        System.out.println("Implement02 - 实现 method4");
    }
    
    @Override
    public void method5() {
        System.out.println("Implement02 - 实现 method5");
    }
}
```

### 2.3 接口的特点

| 特点 | 说明 |
|------|------|
| ✅ 多实现 | 一个类可以实现多个接口 |
| ✅ 接口继承接口 | 接口可以继承多个父接口 |
| ❌ 不能继承类 | 接口不能继承类（只能 `extends` 接口） |
| ✅ 属性是常量 | 默认 `public static final` |
| ✅ 方法是抽象的 | 默认 `public abstract`（Java 8+ 除外） |
| ✅ Java 8+ 默认方法 | 可以有 `default` 方法 |
| ✅ Java 8+ 静态方法 | 可以有 `static` 方法 |

### 2.4 接口的使用场景

**场景 1：只实现接口**：
```java
SectionSeven_Implement01 impl01 = new SectionSeven_Implement01();
impl01.method1();
impl01.method2();
impl01.method3();
```

**场景 2：实现子接口**：
```java
SectionSeven_Implement02 impl02 = new SectionSeven_Implement02();
// 调用继承自父接口的方法
impl02.method1();
impl02.method2();
impl02.method3();
// 调用子接口新增的方法
impl02.method4();
impl02.method5();
```

---

## 三、既继承父类又实现接口 - Example02（核心）

### 3.1 核心示例：Extends_And_Implement

**类定义**：
```java
public class SectionSevenE2_Extends_And_Implement 
    extends SectionSevenE2_Father      // 继承父类
    implements ISectionSeven {         // 实现接口
    
    // 子类特有的属性
    public int sonX = 100;
    public int sonY = 200;
    public String sonName = "Son";
    
    /**
     * 实现接口的 method1 方法
     */
    @Override
    public void method1() {
        System.out.println("Extends_And_Implement - 实现接口的 method1");
    }
    
    /**
     * 实现接口的 method2 方法
     */
    @Override
    public void method2() {
        System.out.println("Extends_And_Implement - 实现接口的 method2");
    }
    
    /**
     * 实现接口的 method3 方法
     */
    @Override
    public void method3() {
        System.out.println("Extends_And_Implement - 实现接口的 method3");
    }
    
    /**
     * 重写父类的 MethodExtends1 方法
     */
    @Override
    public void MethodExtends1() {
        System.out.println("Extends_And_Implement - 重写父类的 MethodExtends1");
        super.MethodExtends1();  // 调用父类方法
    }
    
    /**
     * 重写父类的 MethodExtends2 方法
     */
    @Override
    public void MethodExtends2() {
        System.out.println("Extends_And_Implement - 重写父类的 MethodExtends2");
        super.MethodExtends2();  // 调用父类方法
    }
    
    /**
     * 子类自己的特有方法
     */
    public void myOwnMethod1() {
        System.out.println("Extends_And_Implement - 自己的特有方法 myOwnMethod1");
    }
    
    /**
     * 访问所有属性（继承的 + 自己的）
     */
    public void printAllAttributes() {
        System.out.println("【继承的父类属性】");
        System.out.println("  fatherX = " + fatherX);
        System.out.println("  fatherY = " + fatherY);
        System.out.println("  fatherName = \"" + fatherName + "\"");
        
        System.out.println("\n【子类特有属性】");
        System.out.println("  sonX = " + sonX);
        System.out.println("  sonY = " + sonY);
        System.out.println("  sonName = \"" + sonName + "\"");
    }
}
```

### 3.2 父类定义

```java
public class SectionSevenE2_Father {
    // 父类的属性
    public int fatherX = 10;
    public int fatherY = 20;
    public String fatherName = "Father";
    
    /**
     * 父类方法 1
     */
    public void MethodExtends1() {
        System.out.println("Father - MethodExtends1");
    }
    
    /**
     * 父类方法 2
     */
    public void MethodExtends2() {
        System.out.println("Father - MethodExtends2");
    }
}
```

### 3.3 测试代码

```java
public class SectionSeven_Test {
    public static void main(String[] args) {
        SectionSevenE2_Extends_And_Implement impl = 
            new SectionSevenE2_Extends_And_Implement();
        
        // 调用实现的接口方法
        impl.method1();
        impl.method2();
        impl.method3();
        
        // 调用继承并重写的父类方法
        impl.MethodExtends1();
        impl.MethodExtends2();
        
        // 调用子类自己的特有方法
        impl.myOwnMethod1();
        
        // 访问继承的父类属性
        System.out.println("fatherX = " + impl.fatherX);
        System.out.println("fatherY = " + impl.fatherY);
        System.out.println("fatherName = \"" + impl.fatherName + "\"");
        
        // 访问子类的特有属性
        System.out.println("sonX = " + impl.sonX);
        System.out.println("sonY = " + impl.sonY);
        System.out.println("sonName = \"" + impl.sonName + "\"");
        
        // 使用专门的方法访问所有属性
        impl.printAllAttributes();
    }
}
```

**运行结果**：
```
===== 既继承父类又实现接口示例 =====

--- 示例 3：既继承父类又实现接口（核心示例） ---
说明：同时继承父类和实现接口，并且有自己的特有属性
类定义：class SectionSevenE2_Extends_And_Implement extends SectionSevenE2_Father implements ISectionSeven

【调用实现的接口方法】：
  implement03.method1():
SectionSevenE2_Extends_And_Implement - 实现接口的 method1
  implement03.method2():
SectionSevenE2_Extends_And_Implement - 实现接口的 method2
  implement03.method3():
SectionSevenE2_Extends_And_Implement - 实现接口的 method3

【调用继承并重写的父类方法】：
  implement03.MethodExtends1():
SectionSevenE2_Extends_And_Implement - 重写父类的 MethodExtends1
Father - MethodExtends1
  implement03.MethodExtends2():
SectionSevenE2_Extends_And_Implement - 重写父类的 MethodExtends2
Father - MethodExtends2

【调用子类自己的特有方法】：
  implement03.myOwnMethod1():
SectionSevenE2_Extends_And_Implement - 自己的特有方法 myOwnMethod1

【访问继承的父类属性】：
  implement03.fatherX = 10
  implement03.fatherY = 20
  implement03.fatherName = "Father"

【访问子类的特有属性】：
  implement03.sonX = 100
  implement03.sonY = 200
  implement03.sonName = "Son"
```

### 3.4 核心知识点总结

**Java 的继承与实现规则**：

| 规则 | 说明 |
|------|------|
| ✅ 单继承 | 一个类只能有一个直接父类 |
| ✅ 多实现 | 一个类可以实现多个接口 |
| ✅ 继承 + 实现 | 可以同时继承父类和实现接口 |
| ✅ 方法共存 | 继承的方法和实现的方法可以共存 |
| ✅ 属性来源 | 父类继承 + 子类自己定义 |
| ✅ 方法来源 | 接口实现 + 父类继承/重写 + 子类特有 |

**属性来源分析**：
```
父类属性（fatherX, fatherY, fatherName）：
  - 来源：extends SectionSevenE2_Father（继承）
  - 特点：直接访问，无需实现

子类属性（sonX, sonY, sonName）：
  - 来源：SectionSevenE2_Extends_And_Implement 自己定义
  - 特点：子类独有，父类和接口都不能访问

接口方法（method1-3）：
  - 来源：implements ISectionSeven（实现）
  - 特点：必须提供实现，否则编译错误
```

---

## 四、多重继承与多实现 - Example03

### 4.1 接口定义

**父亲接口**：
```java
public interface ISectionSeven_Father {
    void FatherMethod_1(); // 父类方法 1
    void FatherMethod_2(); // 父类方法 2
}
```

**母亲接口**：
```java
public interface ISectionSeven_Mother {
    void MotherMethod_1(); // 母亲方法 1
    void MotherMethod_2(); // 母亲方法 2
}
```

### 4.2 多实现示例

**实现两个接口**：
```java
/**
 * 多重继承
 * Java 不支持多重继承，即一个类不能继承多个类。但使用接口可以实现多重继承的效果。
 * Java 支持多实现，即一个类可以实现多个接口。
 */
public class MultipleInheritance 
    implements ISectionSeven_Father, ISectionSeven_Mother {
    
    @Override
    public void FatherMethod_1() {
        System.out.println("FatherMethod_ReWrite");
    }
    
    @Override
    public void FatherMethod_2() {
        System.out.println("FatherMethod_ReWrite_2");
    }
    
    @Override
    public void MotherMethod_1() {
        System.out.println("MotherMethod_ReWrite_1");
    }
    
    @Override
    public void MotherMethod_2() {
        System.out.println("MotherMethod_ReWrite_2");
    }
}
```

**单继承示例**：
```java
/**
 * 多重实现
 * Java 不支持多重继承，即一个类不能继承多个类。
 * Java 支持多实现，即一个类可以实现多个接口。
 * 
 * 本类演示：Java 的单继承特性
 * - 一个类只能继承一个父类（extends MultipleInheritance）
 * - 通过继承父类，间接获得了父类实现的两个接口的所有方法
 */
public class MultipleImplement extends MultipleInheritance {
    @Override
    public void FatherMethod_1() {
        System.out.println("FatherMethod_1");
    }
    
    @Override
    public void FatherMethod_2() {
        System.out.println("FatherMethod_2");
    }
    
    @Override
    public void MotherMethod_1() {
        System.out.println("MotherMethod_1");
    }
    
    @Override
    public void MotherMethod_2() {
        System.out.println("MotherMethod_2");
    }
}
```

### 4.3 对比总结

| 类 | 关键字 | 关系 | 特点 |
|----|--------|------|------|
| MultipleInheritance | `implements` | 实现两个接口 | 多实现 |
| MultipleImplement | `extends` | 继承一个类 | 单继承 |

---

## 五、抽象类与接口的区别 - Example04

### 5.1 抽象类定义

```java
/**
 * 抽象类：动物
 * 
 * 【专业知识点】
 * 抽象类是对"根源"的抽象，表示"是什么"（is-a）的关系
 */
public abstract class Animal {
    // 成员变量可以是各种类型
    protected String name;
    protected int age;
    protected String color;
    
    // 静态变量
    protected static int animalCount = 0;
    
    /**
     * 构造方法
     * 抽象类可以有构造方法，用于子类调用
     */
    public Animal(String name, int age, String color) {
        this.name = name;
        this.age = age;
        this.color = color;
        animalCount++;
    }
    
    /**
     * 抽象方法：没有方法体，由子类实现
     */
    public abstract void makeSound();
    public abstract void move();
    
    /**
     * 非抽象方法：有具体实现
     */
    public void sleep() {
        System.out.println(name + " 正在睡觉...");
    }
    
    public void eat(String food) {
        System.out.println(name + " 正在吃 " + food);
    }
    
    /**
     * 静态方法
     */
    public static void showAnimalCount() {
        System.out.println("当前动物总数：" + animalCount);
    }
    
    /**
     * 静态代码块
     */
    static {
        System.out.println("【静态代码块】Animal 类已加载到内存");
    }
}
```

### 5.2 接口定义

**可游泳的接口**：
```java
/**
 * 接口：可游泳的
 * 
 * 【专业知识点】
 * 接口是对"行为"的抽象，表示"能做什么"（can-do）的关系
 */
public interface Swimmable {
    // 静态常量
    String SWIMMING_STYLE = "自由泳";
    double MAX_DEPTH = 10.0;
    
    // 抽象方法
    void swim();
    
    /**
     * 默认方法（Java 8+）
     */
    default void breatheInWater() {
        System.out.println("在水中呼吸...");
    }
    
    /**
     * 静态方法（Java 8+）
     */
    static void showSwimmingStyle() {
        System.out.println("游泳方式：" + SWIMMING_STYLE);
    }
}
```

**可飞行的接口**：
```java
public interface Flyable {
    int MAX_ALTITUDE = 1000;
    String FLYING_METHOD = "振翅飞行";
    
    void fly();
    
    default void land() {
        System.out.println("正在降落...");
    }
    
    static void showFlyingMethod() {
        System.out.println("飞行方式：" + FLYING_METHOD);
    }
}
```

### 5.3 实现类

**狗类（只继承抽象类）**：
```java
public class Dog extends Animal {
    private String breed;
    
    public Dog(String name, int age, String color, String breed) {
        super(name, age, color);
        this.breed = breed;
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + " 汪汪汪！");
    }
    
    @Override
    public void move() {
        System.out.println(name + " 用四条腿奔跑");
    }
    
    @Override
    public void sleep() {
        System.out.println(name + " 蜷缩在狗窝里睡觉...");
    }
    
    public void guardHouse() {
        System.out.println(name + " 正在看家护院");
    }
}
```

**鸭子类（继承 + 多接口）**：
```java
/**
 * 鸭子类：继承自动物抽象类，同时实现多个接口
 * 
 * 关系说明：
 * - extends Animal: 鸭子"是什么"（是一种动物）
 * - implements Swimmable, Flyable: 鸭子"能做什么"（能游泳、能飞行）
 */
public class Duck extends Animal implements Swimmable, Flyable {
    private String wingColor;
    
    public Duck(String name, int age, String color, String wingColor) {
        super(name, age, color);
        this.wingColor = wingColor;
    }
    
    // 实现 Animal 抽象类的方法
    @Override
    public void makeSound() {
        System.out.println(name + " 嘎嘎嘎！");
    }
    
    @Override
    public void move() {
        System.out.println(name + " 摇摆着走路");
    }
    
    // 实现 Swimmable 接口的方法
    @Override
    public void swim() {
        System.out.println(name + " 在水中用蹼游泳，游泳方式：" + SWIMMING_STYLE);
        breatheInWater();  // 调用接口默认方法
    }
    
    // 实现 Flyable 接口的方法
    @Override
    public void fly() {
        System.out.println(name + " 振翅高飞，飞行高度可达 " + MAX_ALTITUDE + " 米");
    }
    
    // 重写接口默认方法
    @Override
    public void land() {
        System.out.println(name + " 优雅地降落在水面上");
    }
}
```

**鱼类（继承 + 单接口）**：
```java
public class Fish extends Animal implements Swimmable {
    private String fishType;
    
    public Fish(String name, int age, String color, String fishType) {
        super(name, age, color);
        this.fishType = fishType;
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + " 吐泡泡...（鱼不会发出声音）");
    }
    
    @Override
    public void move() {
        System.out.println(name + " 用鳍和尾巴游动");
    }
    
    @Override
    public void swim() {
        System.out.println(name + " 在" + fishType + "中游泳，最大深度：" + MAX_DEPTH + "米");
    }
}
```

### 5.4 抽象类与接口的核心区别

| 特性 | 抽象类 | 接口 |
|------|--------|------|
| **设计目的** | 对"根源"抽象，表示"是什么"（is-a） | 对"行为"抽象，表示"能做什么"（can-do） |
| **继承限制** | 单继承（一个类只能继承一个抽象类） | 多实现（一个类可以实现多个接口） |
| **成员变量** | 可以是各种类型 | 只能是 `public static final`（静态常量） |
| **方法类型** | 抽象方法、非抽象方法、静态方法 | 抽象方法、默认方法（Java 8+）、静态方法（Java 8+） |
| **构造方法** | 可以有（供子类调用） | 没有 |
| **静态代码块** | 可以有 | 不可以有 |
| **访问修饰符** | 可以有各种修饰符 | 接口方法默认 `public`，属性默认 `public static final` |

### 5.5 使用建议

| 场景 | 推荐方式 |
|------|---------|
| 需要共享代码或状态 | 使用抽象类 |
| 需要定义行为规范 | 使用接口 |
| 需要多重继承效果 | 使用接口 |
| 需要构造方法 | 使用抽象类 |
| 需要非 public 成员 | 使用抽象类 |
| 需要灵活性 | 优先使用接口 |

---

## 六、知识点关系图

```
抽象类与接口
├─→ 抽象类（Abstract Class）- Example01
│      ├─→ 定义：abstract class
│      ├─→ 特点：不能实例化、可以有构造方法
│      ├─→ 方法：抽象方法 + 具体方法
│      ├─→ 使用场景：共享代码、定义根源
│      └─→ 示例：SectionSeven_Father → Son01/02/03
│
├─→ 接口（Interface）- Example02
│      ├─→ 定义：interface
│      ├─→ 特点：多实现、属性是常量
│      ├─→ 方法：抽象方法 + 默认方法 + 静态方法
│      ├─→ 使用场景：定义规范、行为抽象
│      └─→ 示例：ISectionSeven → Implement01/02
│
├─→ 继承 + 实现 - Example02（核心）
│      ├─→ 语法：extends 父类 implements 接口
│      ├─→ 特点：单继承 + 多实现
│      ├─→ 属性：父类继承 + 子类自己定义
│      └─→ 示例：Extends_And_Implement
│
├─→ 多重继承与多实现 - Example03
│      ├─→ 多实现：implements 接口 1, 接口 2
│      ├─→ 单继承：extends 父类
│      └─→ 示例：MultipleInheritance vs MultipleImplement
│
└─→ 抽象类 vs 接口 - Example04
       ├─→ 抽象类：Animal（根源抽象，is-a）
       ├─→ 接口：Swimmable, Flyable（行为抽象，can-do）
       ├─→ 组合使用：Duck extends Animal implements Swimmable, Flyable
       └─→ 6 大核心区别对比
```

---

## 七、重点总结

### 7.1 必须掌握的知识点

| 知识点 | 重要程度 | 考试频率 | 实际应用 |
|--------|---------|---------|---------|
| 抽象类定义与特点 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| 接口定义与特点 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| 抽象类 vs 接口 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| 继承 + 实现 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| 多实现 | ⭐⭐⭐⭐ | 高 | 高 |
| 匿名内部类 | ⭐⭐⭐ | 中 | 中 |

### 7.2 常见面试题

1. **抽象类和接口的区别？**
2. **为什么 Java 不支持多重继承？**
3. **接口和抽象类的使用场景？**
4. **Java 8 中接口的默认方法有什么作用？**
5. **抽象类可以有构造方法吗？有什么作用？**
6. **一个类可以同时继承父类和实现接口吗？**
7. **接口中的属性有什么特点？**

### 7.3 易错点提醒

1. ❌ 抽象类创建对象：`new AbstractClass()`
2. ❌ 有抽象方法但不是抽象类
3. ❌ 子类不实现所有抽象方法（除非也是抽象类）
4. ❌ 接口中定义非 final 属性
5. ❌ 接口中定义有方法体的方法（Java 8 之前）
6. ❌ 一个类继承多个父类
7. ❌ 混淆 `extends` 和 `implements`

---

## 八、学习建议

### 8.1 学习顺序

1. **先学抽象类** → 理解抽象的概念和用途
2. **再学接口** → 理解行为规范的定义
3. **学习继承 + 实现** → 掌握组合使用
4. **对比抽象类与接口** → 理解本质区别
5. **综合应用** → 实际项目中合理使用

### 8.2 实践建议

1. ✅ 多写代码，亲自动手实现每个示例
2. ✅ 对比抽象类和接口的区别
3. ✅ 尝试同时继承父类和实现接口
4. ✅ 使用匿名内部类快速实现抽象类和接口
5. ✅ 结合实际场景，理解抽象类和接口的选择

### 8.3 调试技巧

1. 打印对象的实际类型
2. 观察方法调用的实际执行
3. 使用 IDE 查看继承层次结构
4. 尝试错误的用法，观察编译错误

---

## 九、扩展阅读

### 9.1 相关知识点

- **封装、继承、多态**（面向对象三大特性）
- **内部类**
- **泛型**
- **反射机制**
- **函数式接口**（Java 8+）
- **Lambda 表达式**（Java 8+）

### 9.2 推荐资源

- 《Java 核心技术》第 6 章：接口与抽象类
- 《Effective Java》第 2 章：对于所有对象都通用的方法
- Oracle 官方文档：Abstract Classes and Interfaces

---

## 十、代码清单

所有示例代码位置：
```
d:\project\java_project\src\My_Java_Lessons.Section7\No7_4\
```

运行测试：
```bash
# 编译所有文件
javac -d out/production/java_project src/My_Java_Lessons.Section7/No7_4/Example01/*.java
javac -d out/production/java_project src/My_Java_Lessons.Section7/No7_4/Example02/*.java
javac -d out/production/java_project src/My_Java_Lessons.Section7/No7_4/Example03/*.java
javac -d out/production/java_project src/My_Java_Lessons.Section7/No7_4/Example04/*.java

# 运行示例
java -cp out/production/java_project My_Java_Lessons.Section7.No7_4.Example01.SectionSeven_Text
java -cp out/production/java_project My_Java_Lessons.Section7.No7_4.Example02.SectionSeven_Test
java -cp out/production/java_project My_Java_Lessons.Section7.No7_4.Example03.SectionSeven_Test
java -cp out/production/java_project My_Java_Lessons.Section7.No7_4.Example04.SectionSeven_Test
```

---

**📝 最后更新**：2026-04-18  
**✏️ 作者**：教学示例  
**📚 适用**：Java 初学者，第 7 章第 4 节学习总结
