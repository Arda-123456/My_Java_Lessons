# Section 7.3 知识点总结 - 类的多态性

## 📚 目录结构

```
No7_3/
├── Example01/                  # 方法的重载（Overload）
│   ├── Calculator_father.java  # 父类：基础计算器
│   ├── Calculator.java         # 方法重载示例类
│   └── CalculateTest.java      # 方法重载测试类
├── Example02/                  # 向上转型（Upcasting）
│   ├── Animal.java             # 抽象父类：动物
│   ├── Dog.java                # 子类：狗
│   ├── Cat.java                # 子类：猫
│   ├── Bird.java               # 子类：鸟
│   └── AnimalActionTest.java   # 向上转型测试类
├── Example03/                  # 向下转型（Downcasting）
│   ├── Animal.java             # 父类：动物（扩展版）
│   ├── Dog.java                # 子类：狗（特有方法）
│   ├── Cat.java                # 子类：猫（特有方法）
│   ├── Bird.java               # 子类：鸟（特有方法）
│   └── AnimalActionTest.java   # 向下转型测试类
└── Example04/                  # instanceof 关键字
    ├── Example04_Father.java   # 祖父类
    ├── Example04_Son.java      # 父类（实现接口）
    ├── Example_GrandSon.java   # 孙子类
    ├── Example_Interface.java  # 接口
    └── Example04_Test.java     # instanceof 测试类
```

---

## 一、方法的重载（Overload）- Example01

### 1.1 多态的概念

**教材原话**：
> 在 Java 中，多态的含义是"一种定义，多种实现"，例如，运算符"+"作用于两个整形变量的目的是求和，作用于两个字符型/字符串型量的目的是将其连接在一起。
> 类的多态性可以从两个方面体现：一是方法的重载，二是类的上下转型。

### 1.2 方法重载的定义

**方法的重载**就是在同一个类中允许多个同名方法，只要这些方法的参数个数或参数类型不同即可。

**方法重载的起源**：
构造方法的名称由类名决定。如果以不同的方式创建某个类的对象，那么就需要使用多个形参不同的构造方法来完成。为了让这些方法名相同但形参不同的构造方法同时存在，必须用到"方法的重载"。虽然方法的重载起源于构造方法，但是它也可以应用到其他方法中。

### 1.3 Example01 示例：计算器类的方法重载

```java
public class Calculator {
    
    // 重载方法 1：参数类型不同（int vs double vs String）
    public void add(int x, int y) {
        int result = x + y;
        System.out.println("整数加法：" + x + " + " + y + " = " + result);
    }
    
    public void add(double x, double y) {
        double result = x + y;
        System.out.println("浮点数加法：" + x + " + " + y + " = " + result);
    }
    
    public String add(String x, String y) {
        String result = x + y;
        System.out.println("字符串拼接：\"" + x + "\" + \"" + y + "\" = \"" + result + "\"");
        return result;
    }
    
    // 重载方法 2：参数个数不同（2 个参数 vs 3 个参数）
    public void add(int x, int y) {
        int result = x + y;
        System.out.println("两数相加：" + x + " + " + y + " = " + result);
    }
    
    public void add(int x, int y, int z) {
        int result = x + y + z;
        System.out.println("三数相加：" + x + " + " + y + " + " + z + " = " + result);
    }
}
```

### 1.4 方法重载的关键要素

| 要素 | 说明 |
|------|------|
| ✅ 同一类中 | 必须在同一个类中定义 |
| ✅ 相同方法名 | 方法名称必须相同 |
| ✅ 不同参数列表 | 参数类型、个数或顺序不同 |
| ❌ 与返回值无关 | 返回值类型不同不能构成重载 |
| ❌ 与访问修饰符无关 | 访问修饰符不同不能构成重载 |

### 1.5 重要概念区分

**方法重载（Overload）vs 方法重写（Override）**：

| 特性 | 方法重载（Overload） | 方法重写（Override） |
|------|---------------------|---------------------|
| 发生位置 | 同一个类中 | 父类与子类之间 |
| 方法名 | 相同 | 相同 |
| 参数列表 | 不同 | 相同 |
| 返回值类型 | 可以不同 | 必须相同 |
| 访问修饰符 | 可以不同 | 不能更严格 |
| 注解 | 无特殊要求 | @Override |

### 1.6 变量作用域说明

**局部变量 vs 成员变量**：

```java
// ✅ 推荐：使用局部变量
public void add(int x, int y) {
    int result = x + y;  // 局部变量，仅在方法内有效
    System.out.println(result);
}

// ❌ 不推荐：使用成员变量
int result;  // 成员变量，在整个对象生命周期内有效
public void add(int x, int y) {
    result = x + y;  // 可能会影响其他方法调用
    System.out.println(result);
}
```

**在方法重载场景中，使用局部变量更合适**，因为每次方法调用都应独立处理，避免状态污染。

### 1.7 测试代码

```java
public class CalculateTest {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        
        // 调用整数加法
        calculator.add(1, 2);           // 调用 add(int, int)
        
        // 调用浮点数加法
        calculator.add(1.5, 2.5);       // 调用 add(double, double)
        
        // 调用字符串拼接
        String result = calculator.add("Hello", "World"); // 调用 add(String, String)
        
        // 调用三数相加
        calculator.add(1, 2, 3);        // 调用 add(int, int, int)
    }
}
```

**运行结果**：
```
=== 方法重载（Overload）演示 ===
整数加法：1 + 2 = 3
浮点数加法：1.5 + 2.5 = 4.0
字符串拼接："Hello" + "World" = "HelloWorld"
三数相加：1 + 2 + 3 = 6
```

---

## 二、向上转型（Upcasting）- Example02

### 2.1 向上转型的概念

**教材原话**：
> 在 Java 中，对象类型的转换包括向上转型与向下转型。例如：平行四边形是特殊的四边形，也是说平行四边形是四边形的一种，那么就可以将平行四边形对象看作是一个四边形对象。

**向上转型的定义**：
- 将子类对象赋值给父类引用
- 格式：`父类类型 引用名 = new 子类类名();`
- 自动完成，无需强制转换
- 向上转型后可以调用父类中定义的方法和属性
- 如果子类重写了父类的方法，通过父类引用调用该方法时，实际执行的是子类的方法（**多态性**）

### 2.2 Example02 示例：动物类体系

**父类 Animal**：
```java
public class Animal {
    protected String creature;  // 使用 protected 修饰，允许子类访问
    
    void speak() {
        System.out.println("The animal speaks");
    }
}
```

**子类 Dog、Cat、Bird**：
```java
public class Dog extends Animal {
    Dog() {
        this.creature = "Dog";
    }
    
    @Override
    void speak() {
        System.out.println("I am a Dog and I say Woof!");
    }
}

public class Cat extends Animal {
    Cat() {
        this.creature = "Cat";
    }
    
    @Override
    void speak() {
        System.out.println("I am a Cat and I say Meow!");
    }
}

public class Bird extends Animal {
    Bird() {
        this.creature = "Bird";
    }
    
    @Override
    void speak() {
        System.out.println("I am a Bird and I say Chirp!");
    }
}
```

### 2.3 向上转型的语法

```java
// 向上转型：自动完成，无需强制转换
Animal dog = new Dog();    // 编译时类型：Animal，运行时类型：Dog
Animal cat = new Cat();    // 编译时类型：Animal，运行时类型：Cat
Animal bird = new Bird();  // 编译时类型：Animal，运行时类型：Bird

// 调用方法
dog.speak();   // 实际调用 Dog 类的 speak() 方法（多态性）
cat.speak();   // 实际调用 Cat 类的 speak() 方法
bird.speak();  // 实际调用 Bird 类的 speak() 方法
```

### 2.4 向上转型的特点

| 特点 | 说明 |
|------|------|
| ✅ 自动完成 | 无需强制类型转换 |
| ✅ 安全 | 不会抛出 ClassCastException |
| ✅ 多态性 | 调用的是子类重写的方法 |
| ❌ 限制 | 不能访问子类特有的方法和属性 |

### 2.5 数组形式的向上转型（多态应用）

```java
public class AnimalActionTest {
    public static void main(String[] args) {
        // 创建动物数组，数组类型为 Animal[]
        Animal[] animals = {new Animal(), new Dog(), new Cat(), new Bird()};
        
        // 遍历数组，调用每个对象的 speak() 方法
        for (Animal a : animals) {
            a.speak();  // 实际调用各自子类的方法（动态绑定）
        }
    }
}
```

**运行结果**：
```
===== 向上转型示例 =====

----- 通过父类引用调用方法 -----
注意：虽然引用类型是 Animal，但实际调用的是子类重写的方法
I am a Dog and I say Woof!
I am a Cat and I say Meow!
I am a Bird and I say Chirp!

===== 数组的形式展示向上转型（多态） =====
数组类型为 Animal[]，可以存储 Animal 及其所有子类的对象
The animal speaks
I am a Dog and I say Woof!
I am a Cat and I say Meow!
I am a Bird and I say Chirp!
```

### 2.6 向上转型的限制

```java
Animal dog = new Dog();
dog.speak();        // ✅ 可以调用父类定义的方法（实际执行子类实现）
// dog.harvest();   // ❌ 编译错误：不能调用子类特有方法
```

**说明**：向上转型后，只能访问父类中定义的成员，不能访问子类特有的方法和属性。

---

## 三、向下转型（Downcasting）- Example03

### 3.1 向下转型的概念

**教材原话**：
> 通过向上转型可以推理出向下转型是将较抽象的类转为较具体的类。这样的转型通常会出现问题。例如：不能说所有的四边形都是平行四边形，也不能说所有的鸟都是鸽子，因为这些说法不合乎逻辑。

**向下转型的定义**：
- 向下转型：将父类引用转换为子类类型
- 格式：`子类类型 引用名 = (子类类型) 父类引用;`
- 必须使用强制类型转换符 `()`
- 有风险，可能导致 `ClassCastException`

### 3.2 向下转型的条件

**只有当父类引用实际指向子类对象时，向下转型才安全**。

**安全的向下转型**：
```java
// 步骤 1：向上转型（自动）
Animal animal1 = new Cat();  // animal1 实际指向 Cat 对象

// 步骤 2：向下转型（强制）
Cat cat1 = (Cat) animal1;    // ✅ 安全：animal1 实际是 Cat 对象
cat1.catchMouse();           // 可以调用子类特有方法
```

**危险的向下转型**：
```java
Animal animal2 = new Animal();  // animal2 实际指向 Animal 对象
Dog dog2 = (Dog) animal2;       // ❌ ClassCastException! Animal 不是 Dog
```

### 3.3 instanceof 关键字

**使用 instanceof 进行类型检查**：
```java
Animal animal2 = new Animal();

// 向下转型前使用 instanceof 检查
if (animal2 instanceof Dog) {
    Dog dog2 = (Dog) animal2;  // 安全的向下转型
    dog2.speak();
} else {
    System.out.println("animal2 不是 Dog 类型，不能转换");
}
```

**instanceof 的语法**：
```java
对象引用 instanceof 类名
```

**返回值**：
- `true`：对象是指定类或其子类的实例
- `false`：对象不是指定类或其子类的实例，或者对象为 `null`

### 3.4 Example03 示例：向下转型的完整演示

```java
public class AnimalActionTest {
    public static void main(String[] args) {
        // 场景 1：安全的向下转型
        Animal animal1 = new Cat();  // 向上转型
        Cat cat1 = (Cat) animal1;    // 向下转型
        cat1.catchMouse();           // 访问子类特有方法
        
        // 场景 2：使用 instanceof 检查
        Animal animal2 = new Animal();
        if (animal2 instanceof Dog) {
            Dog dog2 = (Dog) animal2;
            dog2.speak();
        } else {
            System.out.println("animal2 不是 Dog 类型");
        }
        
        // 场景 3：错误的向下转型（抛出异常）
        try {
            Animal animal3 = new Bird();
            Dog dog3 = (Dog) animal3;  // ClassCastException!
        } catch (ClassCastException e) {
            System.out.println("发生类型转换异常！");
        }
        
        // 场景 4：数组中的向下转型（实际应用）
        Animal[] animals = {new Animal(), new Cat(), new Dog(), new Bird()};
        for (int i = 0; i < animals.length; i++) {
            animals[i].speak();  // 调用父类方法
            
            // 根据实际类型进行向下转型
            if (animals[i] instanceof Dog) {
                Dog dog4 = (Dog) animals[i];
                dog4.harvest();  // 访问子类特有方法
            } else if (animals[i] instanceof Cat) {
                Cat cat4 = (Cat) animals[i];
                cat4.catchMouse();  // 访问子类特有方法
            } else if (animals[i] instanceof Bird) {
                Bird bird4 = (Bird) animals[i];
                bird4.fly();  // 访问子类特有方法
            }
        }
    }
}
```

### 3.5 向上转型 vs 向下转型

| 特性 | 向上转型 | 向下转型 |
|------|---------|---------|
| 方向 | 子类 → 父类 | 父类 → 子类 |
| 转换方式 | 自动 | 强制（需要 `()`） |
| 安全性 | 安全 | 有风险（可能抛出异常） |
| 访问权限 | 只能访问父类成员 | 可以访问子类特有成员 |
| 语法 | `父类类型 引用 = new 子类对象();` | `子类类型 引用 = (子类类型) 父类引用;` |

### 3.6 易混淆点

**易混淆点 1：直接创建对象 vs 向下转型**：
```java
// 直接创建对象（不是向下转型）：
Dog dog = new Dog();

// 真正的向下转型：
Animal a = new Dog();  // 先向上转型
Dog d = (Dog) a;       // 再向下转型
```

**易混淆点 2：编译时类型 vs 运行时类型**：
```java
// 向上转型示例：
Animal animal1 = new Cat();
// 编译时类型：Animal（看声明）
// 运行时类型：Cat（看实际对象）

// 向下转型示例：
Cat cat1 = (Cat) animal1;
// 编译时类型：Cat
// 运行时类型：Cat
```

---

## 四、instanceof 关键字 - Example04

### 4.1 instanceof 的概念

**教材原话**：
> 当在程序中执行向下转型操作时，如果父类对象不是子类对象的实例，就会发生 ClassCastException 异常，所以在执行向下转型之前需要使用 instanceof 关键字判断父类对象是否为子类的实例。instanceof 关键字还可以判断某个类是否实现了某个接口。

**instanceof 的语法**：
```java
MyObject instanceof ExampleClass
```

**说明**：
- 返回 `true`：对象是指定类或其子类的实例
- 返回 `false`：对象不是指定类或其子类的实例，或者对象为 `null`

### 4.2 Example04 示例：多层继承与接口

**继承关系**：
```
Example04_Father (祖父类)
    ↑
    |
Example04_Son (父类，实现接口)
    ↑
    |
Example_GrandSon (孙子类)
```

**接口**：
```java
public interface Example_Interface {
    void interfaceMethod();
}
```

**类定义**：
```java
// 祖父类
public class Example04_Father {
    int f_a;
    double f_b;
    String f_str;
    
    void functionOne_Father() {
        System.out.println("Father - functionOne");
    }
}

// 父类（实现接口）
public class Example04_Son extends Example04_Father implements Example_Interface {
    int s_a;
    double s_b;
    String s_str;
    
    void functionOne_Son() {
        System.out.println("Son - functionOne");
    }
    
    @Override
    public void interfaceMethod() {
        System.out.println("Son implements interfaceMethod");
    }
}

// 孙子类
public class Example_GrandSon extends Example04_Son {
    int gs_a;
    double gs_b;
    
    void functionOne_GrandSon() {
        System.out.println("GrandSon - functionOne");
    }
}
```

### 4.3 instanceof 的应用场景

**场景 1：基本的 instanceof 使用（返回 true）**：
```java
Example04_Father father_up1 = new Example04_Son();
if (father_up1 instanceof Example04_Son) {
    System.out.println("✓ true（father_up1 是 Example04_Son 的实例）");
}
```

**场景 2：instanceof 返回 false 的情况**：
```java
Example04_Father father_up2 = new Example04_Father();
if (father_up2 instanceof Example04_Son) {
    System.out.println("father_up2 是 Example04_Son 的实例");
} else {
    System.out.println("✗ false（father_up2 不是 Example04_Son 的实例）");
}
```

**场景 3：instanceof 与 null 的处理**：
```java
Example04_Father nullRef = null;
if (nullRef instanceof Example04_Son) {
    System.out.println("nullRef 是 Example04_Son 的实例");
} else {
    System.out.println("✗ false（nullRef 为 null，instanceof 返回 false）");
}
```

**场景 4：使用 instanceof 保护向下转型（安全做法）**：
```java
Example04_Father father_up4 = new Example04_Son();
if (father_up4 instanceof Example04_Son) {
    Example04_Son son_down_cast = (Example04_Son) father_up4;  // 安全的向下转型
    System.out.println("✓ 向下转型成功");
    son_down_cast.functionOne_Son();
}
```

> 💡 **现代写法：instanceof 模式匹配（JDK 16+，JDK 25 推荐）**
>
> Java 16 引入了 instanceof 模式匹配，可以在类型检查的同时绑定变量，省去强制类型转换：
>
> ```java
> // 旧写法：先检查，再转换
> if (father_up4 instanceof Example04_Son) {
>     Example04_Son son_down_cast = (Example04_Son) father_up4;  // 需要再次强制转换
>     son_down_cast.functionOne_Son();
> }
>
> // 新写法：模式匹配，一步到位
> if (father_up4 instanceof Example04_Son son_down_cast) {  // 检查并绑定
>     son_down_cast.functionOne_Son();
> }
> ```

**场景 5：不使用 instanceof 直接向下转型（危险做法）**：
```java
try {
    Example04_Father father_up5 = new Example04_Father();
    Example04_Son son = (Example04_Son) father_up5;  // ClassCastException!
    son.functionOne_Son();
} catch (ClassCastException e) {
    System.out.println("✗ 发生类型转换异常！");
}
```

### 4.4 instanceof 与继承关系

**多层继承中的 instanceof**：
```java
Example_GrandSon gs = new Example_GrandSon();

System.out.println(gs instanceof Example_GrandSon);    // true（本身）
System.out.println(gs instanceof Example04_Son);       // true（直接父类）
System.out.println(gs instanceof Example04_Father);    // true（祖父类）
```

**结论**：孙子类对象 `instanceof` 所有祖先类都返回 `true`（继承的传递性）。

### 4.5 instanceof 与接口

```java
Example04_Son interfaceSon = new Example04_Son();

// 检查是否实现接口
if (interfaceSon instanceof Example_Interface) {
    System.out.println("✓ true（interfaceSon 实现了 Example_Interface 接口）");
    interfaceSon.interfaceMethod();  // 调用接口方法
}

// 接口的多态性
Example_Interface ref = new Example04_Son();
ref.interfaceMethod();  // 接口类型引用指向实现类对象
```

### 4.6 instanceof 的核心要点

| 要点 | 说明 |
|------|------|
| ✅ 运行时类型检查 | 检查的是对象的实际类型（而非声明类型） |
| ✅ 继承关系 | 子类对象 instanceof 父类 → true |
| ✅ 多层继承 | 孙子类对象 instanceof 祖父类 → true |
| ✅ 接口检查 | 实现接口的类的对象 instanceof 接口 → true |
| ✅ null 处理 | null instanceof 任何类 → false |
| ❌ 不会抛异常 | instanceof 是安全检查，不会抛出异常 |

---

## 五、知识点关系图

```
类的多态性
├─→ 方法的重载（Overload）- Example01
│      ├─→ 同一类中
│      ├─→ 方法名相同
│      ├─→ 参数列表不同（类型、个数、顺序）
│      └─→ Calculator 类演示（int/double/String，2 个/3 个参数）
│
├─→ 向上转型（Upcasting）- Example02
│      ├─→ 子类对象 → 父类引用
│      ├─→ 自动完成，安全
│      ├─→ 多态性：调用子类重写的方法
│      └─→ Animal 数组演示
│
├─→ 向下转型（Downcasting）- Example03
│      ├─→ 父类引用 → 子类类型
│      ├─→ 强制转换，有风险
│      ├─→ 使用 instanceof 检查
│      └─→ 访问子类特有方法
│
└─→ instanceof 关键字 - Example04
       ├─→ 判断对象是否是某类的实例
       ├─→ 返回 true/false
       ├─→ 多层继承中的应用
       └─→ 接口检查
```

---

## 六、重点总结

### 6.1 必须掌握的知识点

| 知识点 | 重要程度 | 考试频率 | 实际应用 |
|--------|---------|---------|---------|
| 方法重载 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| 向上转型 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| 向下转型 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| instanceof 关键字 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| 多态性 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| 方法重写 | ⭐⭐⭐⭐ | 高 | 高 |

### 6.2 常见面试题

1. **方法重载和方法重写的区别？**
2. **向上转型和向下转型的区别？**
3. **为什么要使用 instanceof 关键字？**
4. **编译时类型和运行时类型的区别？**
5. **多态性的好处是什么？**
6. **instanceof 与 null 的处理？**
7. **继承关系中 instanceof 的行为？**

### 6.3 易错点提醒

1. ❌ 认为返回值不同可以构成方法重载
2. ❌ 向上转型后调用子类特有方法
3. ❌ 向下转型前不使用 instanceof 检查
4. ❌ 错误的向下转型导致 ClassCastException
5. ❌ 混淆编译时类型和运行时类型
6. ❌ 认为 instanceof 会抛出异常
7. ❌ 忽略多层继承中 instanceof 的传递性

---

## 七、学习建议

### 7.1 学习顺序

1. **先学方法重载** → 理解"一种定义，多种实现"
2. **再学向上转型** → 理解多态性的基础
3. **学习向下转型** → 理解类型转换的风险
4. **学习 instanceof** → 掌握安全的类型检查方法

### 7.2 实践建议

1. ✅ 多写代码，亲自动手实现每个示例
2. ✅ 对比向上转型和向下转型的区别
3. ✅ 尝试错误的向下转型，观察 ClassCastException
4. ✅ 使用 instanceof 进行安全检查
5. ✅ 结合实际场景，理解多态的应用

### 7.3 调试技巧

1. 打印对象的编译时类型和运行时类型
2. 使用 instanceof 检查对象的实际类型
3. 观察方法调用的实际执行（父类方法 vs 子类方法）
4. 使用 try-catch 捕获 ClassCastException

---

## 八、扩展阅读

### 8.1 相关知识点

- **封装、继承、多态**（面向对象三大特性）
- **抽象类和接口**
- **泛型**
- **反射机制**
- **动态绑定 vs 静态绑定**

### 8.2 推荐资源

- 《Java 核心技术》第 5 章：继承
- 《Effective Java》第 3 章：对于所有对象都通用的方法
- Oracle 官方文档：Polymorphism

---

## 九、代码清单

所有示例代码位置：
```
d:\project\java_project\src\My_Java_Lessons.Section7\No7_3\
```

运行测试：
```bash
# 编译所有文件
javac -d out/production/java_project src/My_Java_Lessons.Section7/No7_3/Example01/*.java
javac -d out/production/java_project src/My_Java_Lessons.Section7/No7_3/Example02/*.java
javac -d out/production/java_project src/My_Java_Lessons.Section7/No7_3/Example03/*.java
javac -d out/production/java_project src/My_Java_Lessons.Section7/No7_3/Example04/*.java

# 运行示例
java -cp out/production/java_project My_Java_Lessons.Section7.No7_3.Example01.CalculateTest
java -cp out/production/java_project My_Java_Lessons.Section7.No7_3.Example02.AnimalActionTest
java -cp out/production/java_project My_Java_Lessons.Section7.No7_3.Example03.AnimalActionTest
java -cp out/production/java_project My_Java_Lessons.Section7.No7_3.Example04.Example04_Test
```

---

**📝 最后更新**：2026-04-18  
**✏️ 作者**：教学示例  
**📚 适用**：Java 初学者，第 7 章第 3 节学习总结
