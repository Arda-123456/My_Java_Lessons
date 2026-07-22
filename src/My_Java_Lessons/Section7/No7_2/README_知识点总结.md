# Section 7.2 知识点总结 - 类的继承与 Object 类

## 📚 目录结构

```
No7_2/
├── SectionSeven_father.java    # 父类：基础四则运算
├── Example01.java              # extends 关键字（科学计算器）
├── Example02.java              # 方法的重写（累加累乘计算器）
├── Example03/                  # Object 类方法演示
│   ├── Person.java             # clone() 方法
│   ├── Resource.java           # finalize() 方法
│   ├── Student.java            # equals() 方法
│   ├── Users.java              # hashCode() 方法
│   ├── Book_01/02/03.java      # toString() 方法（三种实现）
│   ├── Dog.java                # getClass() 方法
│   ├── Message.java            # wait()/notify() 方法
│   └── Task.java               # wait(timeout) 方法
└── README_知识点总结.md         # 本文件
```

---

## 一、extends 关键字（Example01）

### 1.1 基本概念

**继承的语法**：
```java
public class 子类 extends 父类 {
    // 子类可以继承父类的属性和方法
    // 可以扩展新的功能
}
```

**Example01 示例**：科学计算器继承基础计算器
```java
public class Example01 extends SectionSeven_father {
    double result;  // 重写 result 属性（double 类型）
    
    // 新增科学计算方法
    public double power(double base, double exponent) {
        result = Math.pow(base, exponent);
        return result;
    }
    
    public double sqrt(double a) {
        result = Math.sqrt(a);
        return result;
    }
}
```

### 1.2 继承的特点

| 特点 | 说明 |
|------|------|
| ✅ 单继承 | 一个类只能有一个直接父类 |
| ✅ 可传递 | A 继承 B，B 继承 C，则 A 也继承 C |
| ✅ 访问权限 | 子类可访问父类的 public 和 protected 成员 |
| ❌ 不能继承 | 构造方法、private 成员 |

### 1.3 属性隐藏（Shadowing）

```java
// 父类
class Father {
    int result;  // int 类型
}

// 子类
class Son extends Father {
    double result;  // double 类型（隐藏父类的 result）
}

Son s = new Son();
s.result = 3.14;      // 访问子类的 result（double）
((Father)s).result = 10;  // 访问父类的 result（int）
```

---

## 二、方法的重写（Example02）

### 2.1 重写的规则

**必须相同**：
- 方法名
- 参数类型及个数
- 返回值类型

**可以不同**：
- 访问权限（可以扩大，不能缩小）
- 方法实现内容

### 2.2 Example02 示例：累加累乘计算器

```java
public class Example02 extends SectionSeven_father {
    
    // 重写加法：实现累加功能
    @Override
    void add(int x, int y) {
        result = 0;
        for (int i = x; i <= y; i++) {
            result += i;
        }
        System.out.println(result);
    }
    
    // 重写乘法：实现累乘功能
    @Override
    void multiply(int x, int y) {
        result = 1;
        for (int i = x; i <= y; i++) {
            result *= i;
        }
        System.out.println(result);
    }
    
    // 重写除法：实现因式分解
    @Override
    void division(int x, int y) {
        if (y == 0) {
            System.out.println("除数不能为 0！");
            return;
        }
        result = x / y;
        int remainder = x % y;
        System.out.println("商：" + result + ", 余数：" + remainder);
    }
}
```

### 2.3 super 关键字的用法

**方式 1：独立方法调用父类**
```java
int f_add(int x, int y) {
    super.add(x, y);  // 调用父类的 add 方法
    return result;
}
```

**方式 2：在重写方法中嵌入调用**
```java
void addEmbedded(int x, int y) {
    super.add(x, y);  // 先调用父类方法
    System.out.println("（父类普通加法结果：" + result + "）");
    System.out.println("如果需要累加功能，请使用 add 方法");
}
```

### 2.4 super 的使用场景

| 场景 | 语法 | 说明 |
|------|------|------|
| 访问父类属性 | `super.property` | 当子类和父类有同名属性时 |
| 调用父类方法 | `super.method()` | 当子类和父类有同名方法时 |
| 调用父类构造器 | `super()` | 在子类构造方法的第一行 |

---

## 三、Object 类（Example03）

### 3.1 Object 类概述

**重要地位**：
- 所有 Java 类的根父类
- 任何类都直接或间接继承 Object
- 默认继承，省略 `extends Object`

### 3.2 主要方法详解

#### 1. clone() 方法 - 对象克隆

**示例类**：`Person.java`

```java
public class Person implements Cloneable {
    String name;
    int age;
    
    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();  // 调用父类的 clone 方法
    }
}

// 使用
Person p1 = new Person("张三", 25);
Person p2 = (Person) p1.clone();  // 创建副本
```

**关键点**：
- 必须实现 `Cloneable` 接口
- 方法签名固定：`protected native Object clone()`
- 返回 Object 类型，需要类型转换
- **浅拷贝**：只复制属性值，不复制引用的对象

---

#### 2. finalize() 方法 - 垃圾回收前清理

**示例类**：`Resource.java`

```java
public class Resource {
    String resourceName;
    
    @SuppressWarnings("removal")  // 抑制弃用警告
    @Override
    protected void finalize() throws Throwable {
        System.out.println("资源 [" + resourceName + "] 正在被回收...");
        super.finalize();
    }
}
```

**⚠️ 重要提示**：
- Java 9 已标记为 **@Deprecated**（弃用）
- JDK 18 起标记为 **@Deprecated(forRemoval=true)**（计划在未来版本中移除）
- 不保证何时调用，不保证一定调用
- **替代方案**：
  1. 实现 `AutoCloseable` 接口
  2. 使用 try-with-resources
  3. 使用 Cleaner API（Java 9+）

**现代替代方案对比**：

| 方案 | 代码示例 | 推荐度 |
|------|---------|--------|
| **try-with-resources** | `try (Resource r = new Resource()) { }` | ⭐⭐⭐⭐⭐ |
| **try-finally** | `try { } finally { r.close(); }` | ⭐⭐ |
| **Cleaner API** | `Cleaner.create().register(obj, cleanup)` | ⭐⭐⭐ |

---

#### 3. equals() 方法 - 对象比较

**示例类**：`Student.java`

```java
public class Student {
    String name;
    int id;
    
    @Override
    public boolean equals(Object obj) {
        // 第 1 步：快速检查
        if (this == obj) return true;
        
        // 第 2 步：检查 null 和类型
        if (obj == null || getClass() != obj.getClass()) return false;
        
        // 第 3 步：类型转换
        Student other = (Student) obj;
        
        // 第 4 步：比较字段
        return id == other.id && name.equals(other.name);
    }
}
```

**== vs equals()**：
- `==`：比较内存地址（是否是同一个对象）
- `equals()`：比较对象内容（是否相等）

---

#### 4. hashCode() 方法 - 哈希码

**示例类**：`Users.java`

```java
public class Users {
    String name;
    int id;
    
    @Override
    public int hashCode() {
        return Objects.hash(name, id);  // 推荐方式
    }
    
    @Override
    public boolean equals(Object obj) {
        // ... 实现 equals
    }
}
```

**重要约定**：
1. equals() 相等的对象，hashCode() **必须**相同
2. hashCode() 相同的对象，equals() **不一定**相同（哈希冲突）
3. **重写 equals() 时必须重写 hashCode()**

**实际应用**：HashSet、HashMap 等哈希表

```java
Set<Users> set = new HashSet<>();
set.add(user1);
set.add(user2);  // 如果 equals() 和 hashCode() 都相同，不会被添加
```

---

#### 5. toString() 方法 - 字符串表示

**示例类**：`Book_01.java`、`Book_02.java`、`Book_03.java`

**三种实现方式**：

**方式 1：手动拼接（推荐）**
```java
@Override
public String toString() {
    return "Book{title='" + title + "', author='" + author + "', price=" + price + "}";
}
```

**方式 2：String.format 格式化**
```java
@Override
public String toString() {
    return String.format("Book{title='%s', author='%s', price=%.2f}", title, author, price);
}
```

**方式 3：Objects.toString 处理 null**
```java
@Override
public String toString() {
    return "Book{" +
           "title='" + Objects.toString(title, "未知") + "', " +
           "author='" + Objects.toString(author, "佚名") + "', " +
           "price=" + price +
           "}";
}
```

**自动调用的场景**：
```java
System.out.println(book);           // 自动调用 toString()
String s = "书籍：" + book;         // 自动调用 toString()
String.format("%s", book);          // 自动调用 toString()
System.out.println(list);           // 自动调用每个元素的 toString()
```

---

#### 6. getClass() 方法 - 获取运行时类

**示例类**：`Dog.java`

```java
public class Dog {
  String name;

  public static void main(String[] args) {
    Dog dog = new Dog("小白");

    // 方式 1：调用 getClass() 方法
    Class<?> clazz1 = dog.getClass();

    // 方式 2：使用 .class 语法
    Class<?> clazz2 = Dog.class;

    // 方式 3：使用 Class.forName()
    Class<?> clazz3 = Class.forName("My_Java_Lessons.Section7.No7_2.Example03.Dog");

    // 获取类信息
    System.out.println("完整类名：" + clazz1.getName());
    System.out.println("简单类名：" + clazz1.getSimpleName());
    System.out.println("父类：" + clazz1.getSuperclass());
  }
}
```

**⚠️ 重要特点**：
- `final` 方法，**不能重写**
- 返回 Class 对象（单例，同一个类只有一个 Class 对象）
- 三种获取方式返回相同的 Class 对象

---

#### 7-9. wait()、notify()、notifyAll() - 多线程同步

**示例类**：`Message.java`、`Task.java`

**经典场景**：生产者 - 消费者模式

```java
public class Message {
    private String message;
    private boolean empty = true;
    
    public synchronized void produce(String msg) {
        while (!empty) {  // 使用 while 防止虚假唤醒
            try {
                wait();  // 生产者等待
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        this.message = msg;
        this.empty = false;
        notify();  // 通知消费者
    }
    
    public synchronized String consume() {
        while (empty) {
            try {
                wait();  // 消费者等待
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        String msg = this.message;
        this.empty = true;
        notify();  // 通知生产者
        return msg;
    }
}
```

**重要规则**：
1. 必须在 `synchronized` 方法或同步块中使用
2. `wait()` 会释放锁，`notify()` 不释放锁
3. 使用 `while` 循环检查条件（防止虚假唤醒）
4. 必须处理 `InterruptedException`

**wait() vs wait(timeout)**：

| 方法 | 等待时间 | 唤醒方式 | 安全性 |
|------|---------|---------|--------|
| `wait()` | 无限期 | 只能被 notify() 唤醒 | ⚠️ 可能卡死 |
| `wait(timeout)` | 最多 timeout 毫秒 | notify() 或超时自动醒来 | ✅ 更安全 |

**notify() vs notifyAll()**：
- `notify()`：只唤醒一个等待的线程（JVM 决定）
- `notifyAll()`：唤醒所有等待的线程

---

## 四、知识点关系图

```
SectionSeven_father (父类：四则运算)
       │
       ├─→ Example01 (extends 关键字)
       │      └─→ 新增科学计算方法（power、sqrt、log 等）
       │
       ├─→ Example02 (方法重写)
       │      ├─→ 重写 add() → 累加
       │      ├─→ 重写 minus() → 累减
       │      ├─→ 重写 multiply() → 累乘
       │      ├─→ 重写 division() → 因式分解
       │      └─→ super 关键字演示
       │
       └─→ Example03 (Object 类方法)
              ├─→ Person.java → clone()
              ├─→ Resource.java → finalize()
              ├─→ Student.java → equals()
              ├─→ Users.java → hashCode()
              ├─→ Book_01/02/03.java → toString()
              ├─→ Dog.java → getClass()
              ├─→ Message.java → wait()/notify()
              └─→ Task.java → wait(timeout)
```

---

## 五、重点总结

### 5.1 必须掌握的知识点

| 知识点 | 重要程度 | 考试频率 | 实际应用 |
|--------|---------|---------|---------|
| extends 继承 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| 方法重写 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| super 关键字 | ⭐⭐⭐⭐ | 中 | 中 |
| equals() 和 hashCode() | ⭐⭐⭐⭐⭐ | 高 | 高 |
| toString() | ⭐⭐⭐⭐⭐ | 中 | 高 |
| getClass() | ⭐⭐⭐ | 中 | 中 |
| clone() | ⭐⭐⭐ | 低 | 中 |
| finalize() | ⭐⭐ | 低 | 低（JDK 18+ 标记 forRemoval，计划移除） |
| wait/notify | ⭐⭐⭐⭐ | 中 | 中 |

### 5.2 常见面试题

1. **== 和 equals() 的区别？**
2. **为什么要同时重写 equals() 和 hashCode()？**
3. **final、finally、finalize 的区别？**（注：finalize 在 JDK 18+ 已标记 forRemoval，计划移除）
4. **重载和重写的区别？**
5. **深拷贝和浅拷贝的区别？**
6. **wait() 和 sleep() 的区别？**
7. **notify() 和 notifyAll() 的区别？**

### 5.3 易错点提醒

1. ❌ 重写时方法签名不一致
2. ❌ 重写时缩小访问权限
3. ❌ 重写 equals() 忘记重写 hashCode()
4. ❌ 在 non-synchronized 方法中使用 wait/notify
5. ❌ 使用 if 而不是 while 检查 wait 条件
6. ❌ 忘记处理 InterruptedException
7. ❌ clone() 忘记实现 Cloneable 接口

---

## 六、学习建议

### 6.1 学习顺序

1. **先学 extends** → 理解继承的概念
2. **再学方法重写** → 理解如何改变父类方法的行为
3. **学习 super** → 理解如何调用父类方法
4. **学习 Object 类** → 理解所有类的共同行为

### 6.2 实践建议

1. ✅ 多写代码，亲自动手实现每个示例
2. ✅ 对比运行结果，理解不同方法的作用
3. ✅ 尝试修改代码，观察变化
4. ✅ 结合实际场景，理解方法的应用

### 6.3 调试技巧

1. 使用断点调试，观察方法调用过程
2. 打印对象的 hashCode 和 toString，理解对象状态
3. 使用多线程调试，理解 wait/notify 的工作机制

---

## 七、扩展阅读

### 7.1 相关知识点

- **封装、继承、多态**（面向对象三大特性）
- **抽象类和接口**
- **内部类**
- **泛型**
- **反射机制**

### 7.2 推荐资源

- 《Java 核心技术》第 5 章：继承
- 《Effective Java》第 3 章：对于所有对象都通用的方法
- Oracle 官方文档：Object Class

---

## 八、代码清单

所有示例代码位置：
```
d:\project\java_project\src\My_Java_Lessons.Section7\No7_2\
```

运行测试：
```bash
# 编译所有文件
javac -d bin src/My_Java_Lessons.Section7/No7_2/*.java
javac -d bin src/My_Java_Lessons.Section7/No7_2/Example03/*.java

# 运行示例
java -cp bin My_Java_Lessons.Section7.No7_2.Example01
java -cp bin My_Java_Lessons.Section7.No7_2.Example02
java -cp bin My_Java_Lessons.Section7.No7_2.Example03.Person
java -cp bin My_Java_Lessons.Section7.No7_2.Example03.Student
java -cp bin My_Java_Lessons.Section7.No7_2.Example03.Users
java -cp bin My_Java_Lessons.Section7.No7_2.Example03.ToStringComparison
java -cp bin My_Java_Lessons.Section7.No7_2.Example03.Dog
java -cp bin My_Java_Lessons.Section7.No7_2.Example03.Message
java -cp bin My_Java_Lessons.Section7.No7_2.Example03.Task
```

---

**📝 最后更新**：2026-04-02  
**✏️ 作者**：教学示例  
**📚 适用**：Java 初学者，第 7 章第 2 节学习总结
