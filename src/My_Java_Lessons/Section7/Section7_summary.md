# My_Java_Lessons.Section7 面向对象核心技术 - 知识总结

## 📖 章节概述

本章是 Java 面向对象编程的核心，涵盖了面向对象的三大特性（封装、继承、多态）以及相关的核心技术。通过本章的学习，你将掌握如何设计高质量、可维护的 Java 类。

---

## 📚 章节结构

```
第七章 面向对象核心技术
├── 7.1 类的封装
├── 7.2 类的继承
│   ├── 7.2.1 extends 关键字
│   ├── 7.2.2 方法的重写
│   └── 7.2.3 Object 类
├── 7.3 类的多态
│   ├── 7.3.1 方法的重载
│   ├── 7.3.2 向上转型
│   ├── 7.3.3 向下转型
│   └── 7.3.4 instanceof 关键字
├── 7.4 抽象类与接口
│   ├── 7.4.1 抽象类与抽象方法
│   ├── 7.4.2 接口的声明及实现
│   ├── 7.4.3 多重继承
│   └── 7.4.4 区分抽象类与接口
├── 7.5 访问控制
│   ├── 7.5.1 访问控制符
│   ├── 7.5.2 Java 类包
│   └── 7.5.3 final 关键字
├── 7.6 内部类
│   ├── 7.6.1 成员内部类
│   └── 7.6.2 匿名内部类
└── 7.7 难点解答
```

---

## 7.1 类的封装

### 📌 核心概念

**封装（Encapsulation）** 是面向对象编程的三大特性之一，指将数据（属性）和操作数据的方法绑定在一起，隐藏内部实现细节，只暴露必要的接口给外部使用。

### 🔑 知识点

1. **封装的优点**
   - 隐藏实现细节，提高安全性
   - 便于修改实现，不影响外部代码
   - 提高代码的可维护性和可复用性

2. **封装的实现**
   ```java
   public class Student {
       // 私有属性（隐藏）
       private String name;
       private int age;
       
       // 公共方法（暴露）
       public String getName() {
           return name;
       }
       
       public void setName(String name) {
           this.name = name;
       }
   }
   ```

3. **访问控制符的使用**
   - `private`：私有，仅本类可见
   - `public`：公有，所有类可见

### 📝 示例代码位置
```
No7_1/
├── Student.java      # 学生类（封装示例）
├── Teacher.java      # 教师类（封装示例）
├── School.java       # 学校类（封装示例）
└── TestEncapsulation.java  # 测试类
```

---

## 7.2 类的继承

### 📌 核心概念

**继承（Inheritance）** 是面向对象编程的三大特性之一，指一个类（子类）可以继承另一个类（父类）的属性和方法，实现代码复用。

### 7.2.1 extends 关键字

**语法**：
```java
public class 子类 extends 父类 {
    // 子类可以继承父类的属性和方法
    // 可以扩展新的功能
}
```

**特点**：
- ✅ Java 只支持单继承（一个类只能有一个直接父类）
- ✅ 继承具有传递性（A 继承 B，B 继承 C，则 A 也继承 C）
- ✅ 子类可以访问父类的 public 和 protected 成员
- ❌ 不能继承构造方法和 private 成员

**示例**：
```java
public class Example01 extends SectionSeven_father {
    double result;  // 重写 result 属性（double 类型）
    
    // 新增科学计算方法
    public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }
}
```

### 7.2.2 方法的重写（Override）

**重写的定义**：子类重新定义父类中已有的方法。

**重写的规则**：
- ✅ 方法名必须相同
- ✅ 参数类型及个数必须相同
- ✅ 返回值类型必须相同
- ✅ 访问权限不能更严格（可以扩大）

**示例**：
```java
@Override
void add(int x, int y) {
    result = 0;
    for (int i = x; i <= y; i++) {
        result += i;  // 累加
    }
    System.out.println(result);
}
```

**super 关键字的用法**：
```java
// 1. 访问父类属性
super.property

// 2. 调用父类方法
super.method()

// 3. 调用父类构造器
super()
```

### 7.2.3 Object 类（所有类的父类）

**重要地位**：
- 所有 Java 类的根父类
- 任何类都直接或间接继承 Object
- 默认继承，省略 `extends Object`

**主要方法**：

| 方法 | 说明 | 使用场景 |
|------|------|---------|
| `getClass()` | 获取运行时类 | 反射、类型检查 |
| `toString()` | 字符串表示 | 打印对象信息 |
| `equals(Object obj)` | 对象比较 | 判断对象是否相等 |
| `hashCode()` | 哈希码 | 哈希表、HashSet |
| `clone()` | 对象克隆 | 创建对象副本 |
| `finalize()` | 垃圾回收前清理 | Java 9+ 弃用，JDK 18+ 标记 forRemoval（计划移除），推荐使用 try-with-resources 或 Cleaner API |
| `wait()/notify()` | 线程同步 | 多线程编程 |

**示例**：
```java
// toString() 方法
@Override
public String toString() {
    return "Book{title='" + title + "', price=" + price + "}";
}

// equals() 方法
@Override
public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null || getClass() != obj.getClass()) return false;
    Student other = (Student) obj;
    return id == other.id && name.equals(other.name);
}
```

### 📝 示例代码位置
```
No7_2/
├── SectionSeven_father.java           # 父类：四则运算
├── Example01.java                     # extends 关键字
├── Example02.java                     # 方法的重写
├── Example03/                         # Object 类方法演示
│   ├── Person.java                    # clone()
│   ├── Resource.java                  # finalize()
│   ├── Student.java                   # equals()
│   ├── Users.java                     # hashCode()
│   ├── Book_01/02/03.java             # toString()
│   ├── Dog.java                       # getClass()
│   ├── Message.java                   # wait()/notify()
│   └── Task.java                      # wait(timeout)
└── README_知识点总结.md
```

---

## 7.3 类的多态

### 📌 核心概念

**多态（Polymorphism）** 是面向对象编程的三大特性之一，指"一种定义，多种实现"。同一个方法调用，由于对象不同，可以表现出不同的行为。

### 🔑 知识点对比表

| 概念 | 定义 | 发生位置 | 条件 |
|------|------|---------|------|
| **重载（Overload）** | 方法名相同，参数不同 | 同一个类 | 编译时多态 |
| **重写（Override）** | 子类重新定义父类方法 | 父子类之间 | 运行时多态 |

### 7.3.1 方法的重载（Overload）

**重载的定义**：在同一个类中，方法名相同但参数列表不同的多个方法。

**重载的规则**：
- ✅ 同一类中
- ✅ 方法名相同
- ✅ 参数列表不同（类型、个数、顺序）
- ❌ 与返回值无关
- ❌ 与访问修饰符无关

**示例**：
```java
public class Calculator {
    void add(int x, int y) {
        System.out.println("整数加法：" + (x + y));
    }
    
    void add(double x, double y) {
        System.out.println("浮点数加法：" + (x + y));
    }
    
    void add(int x, int y, int z) {
        System.out.println("三数相加：" + (x + y + z));
    }
    
    String add(String x, String y) {
        return x + y;  // 字符串拼接
    }
}
```

### 7.3.2 向上转型（Upcasting）

**定义**：将子类对象赋值给父类引用。

**语法**：
```java
父类类型 引用名 = new 子类类名();
```

**特点**：
- ✅ 自动完成，无需强制转换
- ✅ 安全，不会抛出异常
- ✅ 调用的是子类重写的方法（多态性）
- ❌ 不能访问子类特有方法

**示例**：
```java
Animal dog = new Dog();    // 自动转型
Animal cat = new Cat();

dog.speak();  // 实际调用 Dog 的 speak()
cat.speak();  // 实际调用 Cat 的 speak()

// 数组形式的多态
Animal[] animals = {new Dog(), new Cat(), new Bird()};
for (Animal a : animals) {
    a.speak();  // 多态性
}
```

### 7.3.3 向下转型（Downcasting）

**定义**：将父类引用转换为子类类型。

**语法**：
```java
子类类型 引用名 = (子类类型) 父类引用;
```

**特点**：
- ❌ 必须使用强制转换符 `()`
- ⚠️ 有风险，可能抛出 `ClassCastException`
- ✅ 可以访问子类特有方法
- ✅ 必须使用 `instanceof` 检查

**示例**：
```java
Animal animal = new Cat();  // 向上转型

// 安全的向下转型
if (animal instanceof Cat) {
    Cat cat = (Cat) animal;  // 向下转型
    cat.catchMouse();        // 访问子类特有方法
}
```

### 7.3.4 instanceof 关键字

**语法**：
```java
对象引用 instanceof 类名
```

**返回值**：
- `true`：对象是指定类或其子类的实例
- `false`：对象不是指定类或其子类的实例，或对象为 `null`

**使用场景**：
```java
// 向下转型前的安全检查
if (obj instanceof Dog) {
    Dog dog = (Dog) obj;
    dog.bark();
}

// 多层继承
GrandSon gs = new GrandSon();
gs instanceof GrandSon   // true
gs instanceof Son        // true
gs instanceof Father     // true

// 接口检查
if (obj instanceof Runnable) {
    ((Runnable) obj).run();
}
```

> 💡 **现代写法：instanceof 模式匹配（JDK 16+，JDK 25 推荐）**
>
> Java 16 引入了 **instanceof 模式匹配**，可以在类型检查的同时绑定变量，省去强制类型转换：
>
> ```java
> // 旧写法：先检查，再转换
> if (obj instanceof Dog) {
>     Dog dog = (Dog) obj;   // 需要再次强制转换
>     dog.bark();
> }
>
> // 新写法：模式匹配，一步到位
> if (obj instanceof Dog dog) {   // 检查通过后 dog 自动可用
>     dog.bark();
> }
>
> // 结合条件表达式使用
> if (obj instanceof Cat cat && cat.getAge() > 2) {
>     cat.catchMouse();
> }
> ```
>
> **新旧对比**：
>
> | 特性 | 旧写法 | 模式匹配（JDK 16+） |
> |------|--------|-------------------|
> | 语法 | `instanceof Dog` + `(Dog) obj` | `instanceof Dog dog` |
> | 步骤 | 两步：检查 + 转换 | 一步：检查并绑定 |
> | 代码量 | 较多 | 更简洁 |
> | 安全性 | 转换可能出错 | 编译器保证类型安全 |

### 📝 示例代码位置
```
No7_3/
├── Example01/                  # 方法的重载
│   ├── Calculator_father.java
│   ├── Calculator.java
│   └── CalculateTest.java
├── Example02/                  # 向上转型
│   ├── Animal.java
│   ├── Dog.java
│   ├── Cat.java
│   ├── Bird.java
│   └── AnimalActionTest.java
├── Example03/                  # 向下转型
│   ├── Animal.java
│   ├── Dog.java
│   ├── Cat.java
│   ├── Bird.java
│   └── AnimalActionTest.java
├── Example04/                  # instanceof 关键字
│   ├── Example04_Father.java
│   ├── Example04_Son.java
│   ├── Example_GrandSon.java
│   ├── Example_Interface.java
│   └── Example04_Test.java
└── README_知识点总结.md
```

---

## 7.4 抽象类与接口

### 📌 核心概念

抽象类和接口都用于定义规范，让子类或实现类遵循。它们是 Java 实现抽象的重要工具。

### 7.4.1 抽象类与抽象方法

**抽象类的定义**：
```java
public abstract class 类名 {
    // 抽象方法
    public abstract void 方法名 ();
    
    // 具体方法
    public void 方法名 2() {
        // 方法体
    }
}
```

**特点**：
- ❌ 不能实例化（不能 `new`）
- ✅ 可以有构造方法（供子类调用）
- ✅ 可以有抽象方法和具体方法
- ✅ 可以有各种类型的成员变量
- ✅ 可以有静态方法和静态代码块

**使用场景**：
- 定义一类事物的共同特征
- 提供部分实现，减少代码重复
- 强制子类实现某些方法

**示例**：
```java
public abstract class Animal {
    protected String name;
    
    // 构造方法
    public Animal(String name, int age, String color) {
        this.name = name;
    }
    
    // 抽象方法
    public abstract void makeSound();
    
    // 具体方法
    public void sleep() {
        System.out.println(name + " 正在睡觉...");
    }
}
```

### 7.4.2 接口的声明及实现

**接口的定义**：
```java
public interface 接口名 {
    // 常量（默认 public static final）
    int MAX_VALUE = 100;
    
    // 抽象方法（默认 public abstract）
    void method();
    
    // 默认方法（Java 8+）
    default void defaultMethod() {
        // 方法体
    }
    
    // 静态方法（Java 8+）
    static void staticMethod() {
        // 方法体
    }
}
```

**实现接口**：
```java
public class MyClass implements MyInterface {
    @Override
    public void method() {
        // 实现接口方法
    }
}
```

### 7.4.3 多重继承

**Java 的继承规则**：
- ❌ 不支持多重继承（一个类只能继承一个父类）
- ✅ 支持多实现（一个类可以实现多个接口）

**多实现的语法**：
```java
public class Duck extends Animal implements Swimmable, Flyable {
    @Override
    public void swim() {
        // 实现游泳方法
    }
    
    @Override
    public void fly() {
        // 实现飞行方法
    }
}
```

### 7.4.4 区分抽象类与接口

| 特性 | 抽象类 | 接口 |
|------|--------|------|
| **设计目的** | 对"根源"抽象（是什么 is-a） | 对"行为"抽象（能做什么 can-do） |
| **继承限制** | 单继承 | 多实现 |
| **成员变量** | 各种类型 | 仅 `public static final` |
| **方法类型** | 抽象 + 非抽象 + 静态 | 抽象 + 默认 + 静态（Java 8+） |
| **构造方法** | 可以有 | 没有 |
| **静态代码块** | 可以有 | 不可以有 |

**使用建议**：
- 优先使用接口（更灵活）
- 需要共享代码或状态时使用抽象类
- 实际项目中常常组合使用

> 💡 **现代写法：sealed 密封类（JDK 17+，JDK 25 可用）**
>
> Java 17 引入了 **sealed class**（密封类），可以精确控制哪些类可以继承它。这在需要限制继承层次时非常有用：
>
> ```java
> // 旧写法：无法限制继承，任何类都可以继承
> abstract class Shape {
>     abstract double area();
> }
> // 任何人都可以写 class WeirdShape extends Shape { ... }
>
> // 新写法：sealed 密封类，只允许指定的子类继承
> sealed class Shape permits Circle, Rectangle, Triangle {
>     abstract double area();
> }
>
> // permitted 子类必须是 final、sealed 或 non-sealed
> final class Circle extends Shape {
>     double radius;
>     double area() { return Math.PI * radius * radius; }
> }
>
> final class Rectangle extends Shape {
>     double width, height;
>     double area() { return width * height; }
> }
>
> final class Triangle extends Shape {
>     double base, height;
>     double area() { return 0.5 * base * height; }
> }
> ```
>
> **子类修饰符要求**：
>
> | 修饰符 | 含义 |
> |--------|------|
> | `final` | 不能再被继承（最严格） |
> | `sealed` | 继续限制继承（需要 `permits`） |
> | `non-sealed` | 取消继承限制（任何人可继承） |
>
> **sealed 与传统继承的对比**：
>
> | 特性 | 普通类 | 抽象类 | sealed 类 |
> |------|--------|--------|----------|
> | 可被继承 | 任意类 | 任意类 | 仅 permits 指定的类 |
> | 编译器检查 | 无 | 无 | 编译器强制检查 |
> | 模式匹配配合 | 无 | 无 | switch 模式匹配可穷举检查 |
>
> **适用场景**：领域模型中类型固定不变的场景（如支付方式、订单状态、表达式类型等）

### 📝 示例代码位置
```
No7_4/
├── Example01/                  # 抽象类示例
│   ├── SectionSevenE1_Father.java
│   ├── SectionSeven_E1_Son01.java
│   ├── SectionSeven_E1_Son02.java
│   ├── SectionSeven_E1_Son03.java
│   └── SectionSeven_Text.java
├── Example02/                  # 接口与继承的组合
│   ├── ISectionSeven.java
│   ├── SectionSevenE2_Extends_And_Implement.java
│   └── SectionSeven_Test.java
├── Example03/                  # 多重继承与多实现
│   ├── ISectionSeven_Father.java
│   ├── ISectionSeven_Mother.java
│   ├── MultipleInheritance.java
│   ├── MultipleImplement.java
│   └── SectionSeven_Test.java
└── Example04/                  # 抽象类与接口的区别
    ├── Animal.java
    ├── Swimmable.java
    ├── Flyable.java
    ├── Dog.java
    ├── Duck.java
    ├── Fish.java
    └── SectionSeven_Test.java
```

---

## 7.5 访问控制

### 📌 核心概念

访问控制符用于控制类、方法、变量的访问权限，是实现封装的重要手段。

### 7.5.1 访问控制符

**4 种访问控制符对比**：

| 访问控制符 | 本类 | 本类所在包 | 其他包的子类 | 其他包的非子类 |
|-----------|------|-----------|-------------|---------------|
| **public** | ✅ | ✅ | ✅ | ✅ |
| **protected** | ✅ | ✅ | ✅ | ❌ |
| **default** | ✅ | ✅ | ❌ | ❌ |
| **private** | ✅ | ❌ | ❌ | ❌ |

**使用建议**：
- 变量：通常使用 `private`
- 方法：根据需求选择
- 类：通常使用 `public` 或 `default`

### 7.5.2 Java 类包

**package 语法**：
```java
// 必须在源文件第一行（注释除外）
package com.example.project.module;
```

**import 语法**：
```java
// 单个导入
import java.util.ArrayList;

// 通配符导入
import java.util.*;

// 静态导入
import static java.lang.Math.PI;
```

**包命名规范**：
- 全部小写
- 域名反转：`com.公司名。项目名`
- 例如：`com.alibaba.fastjson.parser`

### 7.5.3 final 关键字

**final 类**：
```java
final class MyClass {
    // 不能被继承
}
```

**final 方法**：
```java
class Parent {
    final void method() {
        // 不能被子类重写
    }
}
```

**final 变量**：
```java
final int MAX_VALUE = 100;  // 常量
final String name = "John"; // 引用不能改变

// final 数组
final int[] arr = {1, 2, 3};
arr[0] = 100;  // ✅ 可以修改元素
// arr = new int[]{4, 5, 6};  // ❌ 不能改变引用
```

**static final**：
```java
static final double PI = 3.14159;  // 静态常量
```

### 📝 示例代码位置
```
No7_5/
├── SectionSeven_5_1.java    # 访问控制符
├── SectionSeven_5_2.java    # Java 类包
└── SectionSeven_5_3.java    # final 关键字
```

---

## 7.6 内部类

### 📌 核心概念

内部类是定义在另一个类内部的类，可以访问外部类的所有成员（包括私有）。

### 7.6.1 成员内部类

**分类**：
1. **非静态内部类**
   - 可以访问外部类所有成员
   - 创建需要外部类实例
   ```java
   Outer outer = new Outer();
   Outer.Inner inner = outer.new Inner();
   ```

2. **静态内部类**
   - 只能访问外部类静态成员
   - 创建不需要外部类实例
   ```java
   Outer.StaticInner inner = new Outer.StaticInner();
   ```

3. **局部内部类**
   - 定义在方法中
   - 作用域限于方法

### 7.6.2 匿名内部类

**特点**：
- 没有类名，一次性使用
- 不能有访问修饰符
- 不能有构造方法
- 不能有静态成员（Java 8 前）
- 不能有抽象方法

**语法**：
```java
// 实现接口
Runnable r = new Runnable() {
    @Override
    public void run() {
        System.out.println("匿名内部类");
    }
};

// 继承抽象类
Thread t = new Thread() {
    @Override
    public void run() {
        System.out.println("匿名内部类");
    }
};
```

**应用场景**：
- GUI 事件处理
- 线程创建
- 回调函数
- 集合排序

> 💡 **现代写法：Lambda 表达式（JDK 8+，JDK 25 推荐）**
>
> 当匿名内部类实现的接口**只有一个抽象方法**（函数式接口）时，可以用 Lambda 表达式大幅简化代码：
>
> ```java
> // 1. 实现 Runnable 接口
> // 旧写法：匿名内部类
> Runnable r = new Runnable() {
>     @Override
>     public void run() {
>         System.out.println("匿名内部类");
>     }
> };
>
> // 新写法：Lambda 表达式
> Runnable r = () -> System.out.println("匿名内部类");
>
> // 2. 集合排序
> // 旧写法
> Collections.sort(list, new Comparator<String>() {
>     @Override
>     public int compare(String s1, String s2) {
>         return s1.compareTo(s2);
>     }
> });
>
> // 新写法：Lambda 表达式
> Collections.sort(list, (s1, s2) -> s1.compareTo(s2));
> // 或更简洁：
> list.sort(Comparator.naturalOrder());
> ```
>
> **Lambda 与匿名内部类的区别**：
>
> | 特性 | 匿名内部类 | Lambda 表达式 |
> |------|----------|-------------|
> | 适用范围 | 任意接口/抽象类 | 仅限函数式接口（只有一个抽象方法） |
> | 语法 | 较冗长 | 简洁 |
> | this 指向 | 指向匿名类自身 | 指向外部类 |
> | 变量捕获 | 可捕获 final 或 effectively final 变量 | 同左 |
> | 类型信息 | 编译器可推断 | 编译器可推断 |
>
> **注意**：Lambda 表达式不能完全替代匿名内部类。当需要实现多个抽象方法、使用 this 指向匿名类自身、或需要访问匿名类的成员时，仍需使用匿名内部类。

### 📝 示例代码位置
```
No7_6/
├── SectionSeven_6.java    # 内部类主类
└── Example.java           # 综合示例
```

> 💡 **现代写法：record 类（JDK 16+，JDK 25 推荐）**
>
> Java 16 引入了 **record 类**，专门用于定义纯数据载体类。对于只包含字段、构造方法和 getter 的简单类，record 可以大幅简化代码：
>
> ```java
> // 旧写法：普通类（约 20 行）
> class No7_6_1A {
>     int a;
>     String name;
>
>     No7_6_1A(int a, String name) {
>         this.a = a;
>         this.name = name;
>     }
>
>     void display() {
>         System.out.println("a = " + a + ", name = " + name);
>     }
> }
>
> // 新写法：record 类（1 行）
> record No7_6_1A(int a, String name) {}
>
> // record 自动提供：
> // - 所有字段的 getter 方法（a()、name()）
> // - equals()、hashCode() 方法
> // - toString() 方法
> // - 构造方法
>
> // 使用示例
> No7_6_1A obj = new No7_6_1A(1, "张三");
> System.out.println(obj.a());      // getter：1
> System.out.println(obj.name());   // getter：张三
> System.out.println(obj);          // toString()：No7_6_1A[a=1, name=张三]
> ```
>
> **record 与普通类的对比**：
>
> | 特性 | 普通类 | record 类 |
> |------|--------|----------|
> | 定义 | `class` | `record` |
> | 字段 | 可变 | 自动 final，不可变 |
> | 构造方法 | 手动编写 | 自动生成 |
> | getter | `getName()` | `name()` |
> | equals/hashCode | 需手动重写 | 自动生成 |
> | toString | 需手动重写 | 自动生成 |
> | 继承 | 可继承其他类 | 隐式继承 java.lang.Record |
> | 可变性 | 可变 | 不可变 |
>
> **适用场景**：DTO（数据传输对象）、方法返回多个值、不可变数据封装

---

## 7.7 难点解答

### 7.7.1 类的三大特性详解

**封装（Encapsulation）**：
- 定义：将数据和操作数据的方法绑定在一起，隐藏内部实现细节
- 实现方式：使用访问控制符（private、protected、public）
- 优点：提高安全性和可维护性
- 示例：getter/setter 方法
```java
public class Student {
    private String name;
    private int age;
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public int getAge() { return age; }
    public void setAge(int age) {
        if (age > 0 && age < 150) {
            this.age = age;
        } else {
            System.out.println("年龄不合法");
        }
    }
}
```

**继承（Inheritance）**：
- 定义：子类继承父类的属性和方法，实现代码复用
- 关键字：extends
- 特点：单继承、传递性
- 注意：不能继承构造方法和 private 成员
```java
public class Animal {
    protected String name;
    protected int age;
    
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public void eat() {
        System.out.println(name + " 正在吃饭");
    }
}

public class Dog extends Animal {
    private String breed;
    
    public Dog(String name, int age, String breed) {
        super(name, age);  // 调用父类构造器
        this.breed = breed;
    }
    
    @Override
    public void eat() {
        System.out.println(name + "（" + breed + "）正在吃狗粮");
    }
    
    public void bark() {
        System.out.println(name + " 汪汪叫");
    }
}
```

**多态（Polymorphism）**：
- 定义：同一方法调用表现出不同的行为
- 实现方式：方法重写、方法重载、向上/向下转型
- 优点：提高代码扩展性和可维护性
```java
public class Test {
    public static void main(String[] args) {
        // 向上转型
        Animal dog = new Dog("旺财", 3, "金毛");
        Animal cat = new Cat("咪咪", 2, "英短");
        
        // 多态调用
        dog.eat();  // 实际调用 Dog 的 eat()
        cat.eat();  // 实际调用 Cat 的 eat()
        
        // 向下转型
        if (dog instanceof Dog) {
            Dog d = (Dog) dog;
            d.bark();  // 访问子类特有方法
        }
    }
}
```

### 7.7.2 抽象类与接口如何选择？

| 场景 | 推荐选择 | 原因 |
|------|---------|------|
| 多个类有共同属性和方法 | 抽象类 | 可以共享实现代码 |
| 只需要定义行为规范 | 接口 | 更灵活，支持多实现 |
| 需要定义常量 | 接口 | 接口天然支持常量 |
| 需要构造方法 | 抽象类 | 接口不能有构造方法 |
| 需要静态方法 | 都可以 | Java 8+ 接口也支持 |

### 7.7.3 什么时候使用匿名内部类？

**使用场景**：
1. 只使用一次的类
2. 简化代码，提高可读性
3. 事件处理、回调函数
4. 线程创建

**示例**：
```java
// 1. 实现 Runnable 接口创建线程
new Thread(new Runnable() {
    @Override
    public void run() {
        System.out.println("线程执行中...");
    }
}).start();

// 2. 按钮点击事件监听
button.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("按钮被点击");
    }
});

// 3. 集合排序
List<String> list = Arrays.asList("banana", "apple", "orange");
Collections.sort(list, new Comparator<String>() {
    @Override
    public int compare(String s1, String s2) {
        return s1.compareTo(s2);
    }
});
```

### 7.7.4 向上转型和向下转型的区别

| 特性 | 向上转型 | 向下转型 |
|------|---------|---------|
| 定义 | 子类→父类 | 父类→子类 |
| 语法 | 自动转换 | 强制转换 |
| 安全性 | 安全 | 有风险 |
| 方法调用 | 调用重写的方法 | 可调用子类特有方法 |
| 是否需要 instanceof | 不需要 | 必须检查 |

### 7.7.5 equals() 和 == 的区别

| 对比项 | `==` | `equals()` |
|--------|------|-----------|
| 类型 | 运算符 | 方法 |
| 基本数据类型 | 比较值 | 不适用 |
| 引用数据类型 | 比较内存地址 | 默认比较地址，可重写 |

```java
String s1 = new String("hello");
String s2 = new String("hello");

System.out.println(s1 == s2);        // false（地址不同）
System.out.println(s1.equals(s2));   // true（值相同）
```

---

## 📊 知识点关系图

```
第七章 面向对象核心技术
│
├── 封装（7.1）
│   ├── 访问控制符（7.5.1）
│   ├── private/public
│   └── getter/setter
│
├── 继承（7.2）
│   ├── extends 关键字
│   ├── 方法重写
│   ├── super 关键字
│   └── Object 类
│
├── 多态（7.3）
│   ├── 方法重载
│   ├── 向上转型
│   ├── 向下转型
│   └── instanceof
│
├── 抽象类与接口（7.4）
│   ├── 抽象类
│   ├── 接口
│   ├── 多实现
│   └── 区别对比
│
├── 访问控制（7.5）
│   ├── 访问控制符
│   ├── 类包（package/import）
│   └── final 关键字
│
└── 内部类（7.6）
    ├── 成员内部类
    │   ├── 非静态
    │   └── 静态
    ├── 局部内部类
    └── 匿名内部类
```

---

## 🎯 重点总结

### 重要程度表格

| 知识点 | 重要程度 | 考试频率 | 实际应用 | 优先级 |
|--------|---------|---------|---------|--------|
| 封装 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| 继承 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| 多态 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| 方法重写 vs 重载 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| Object 类方法 | ⭐⭐⭐⭐ | 高 | 高 | P1 |
| 抽象类 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| 接口 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| 访问控制符 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| final 关键字 | ⭐⭐⭐⭐ | 中 | 高 | P1 |
| 内部类 | ⭐⭐⭐⭐ | 中 | 高 | P1 |
| 匿名内部类 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |

### 常见面试题

1. **封装、继承、多态的含义和优点？**
2. **方法重写和方法重载的区别？**
3. **抽象类和接口的区别？**
4. **为什么 Java 不支持多重继承？**
5. **== 和 equals() 的区别？**
6. **为什么要重写 hashCode()？**
7. **final、finally、finalize 的区别？**（注：finalize 在 JDK 18+ 已标记 forRemoval，计划移除）
8. **向上转型和向下转型的区别？**
9. **instanceof 的作用和使用场景？**
10. **匿名内部类的特点和使用场景？**

### 易错点提醒

1. ❌ 重写时方法签名不一致
2. ❌ 重写时缩小访问权限
3. ❌ 重写 equals() 忘记重写 hashCode()
4. ❌ 向下转型前不使用 instanceof 检查
5. ❌ 一个类继承多个父类
6. ❌ 抽象类创建对象
7. ❌ final 变量不初始化
8. ❌ 创建非静态内部类忘记使用外部类实例
9. ❌ 匿名内部类访问非 final 局部变量
10. ❌ 混淆编译时类型和运行时类型

---

## 📖 学习建议

### 学习顺序

1. **先学封装** → 理解面向对象的基础
2. **再学继承** → 理解代码复用
3. **学习多态** → 理解灵活性
4. **学习抽象类和接口** → 理解抽象
5. **学习访问控制** → 深入理解封装
6. **最后学习内部类** → 高级特性

### 实践建议

1. ✅ 多写代码，亲自动手实现每个示例
2. ✅ 对比相似概念（重写 vs 重载、抽象类 vs 接口）
3. ✅ 结合实际场景练习（事件处理、线程）
4. ✅ 尝试错误用法，观察编译错误
5. ✅ 阅读优秀开源项目的代码

### 调试技巧

1. 使用断点调试，观察方法调用过程
2. 打印对象的类型和状态
3. 使用 instanceof 检查对象类型
4. 使用 IDE 查看继承层次结构

---

## 📚 扩展阅读

### 相关知识点

- 面向对象三大特性
- 设计模式
- Lambda 表达式（Java 8+）
- 函数式接口
- 反射机制
- 泛型

### 推荐资源

- 《Java 核心技术》第 5-6 章
- 《Effective Java》
- 《Head First Java》
- Oracle 官方文档

---

## 📁 代码清单

所有示例代码位置：
```
d:\project\java_project\src\My_Java_Lessons.Section7\
```

知识点总结文档：
```
No7_1/README_知识点总结.md（未创建，建议补充）
No7_2/README_知识点总结.md ✅
No7_3/README_知识点总结.md ✅
No7_4/README_知识点总结.md ✅
No7_5/README_知识点总结.md ✅
No7_6/README_知识点总结.md ✅
```

---

**📝 最后更新**：2026-04-18  
**✏️ 作者**：教学示例  
**📚 适用**：Java 初学者，第七章完整总结  
**🎓 目标**：掌握面向对象核心技术，为后续学习打下坚实基础
