# Object 类完整详细说明（JDK 26）

## 一、Object 类概述

`java.lang.Object` 是 Java 编程语言中所有类的根类。在 Java 中，每个类都直接或间接地继承自 Object 类。Object 类是 Java 类层次结构的顶层类，提供了所有对象共有的基本行为。

### 类声明

```java
public class Object
```

### JDK 26 中的 Object 类状态

**重要说明**：Object 类是 Java 中最稳定的类之一，在 JDK 26 中保持完全稳定，没有 API 变化。

### 核心特点

- **默认继承**：当创建一个类时，除非已经显式地指定要从其他类继承，否则默认都是从 `java.lang.Object` 类继承而来
- **最高层类**：Object 类是 Java 类层中的最高层类
- **通用性**：如 `String`、`Integer` 等类都是继承于 Object 类，自定义的类也都继承于 Object 类
- **省略语法**：由于所有类都是 Object 类的子类，所以在定义类时省略了 `extends Object` 语句
- **稳定性**：Object 类是 Java 中最稳定的类之一，自 Java 1.0 以来基本没有变化

---

## 二、构造函数

### Object()

**语法**：
```java
public Object()
```

**功能**：构造一个新的 Object 对象

**说明**：
- Object 类只有一个无参构造函数
- 当子类构造函数没有显式调用父类构造函数时，会自动调用此构造函数
- 虽然 Object 类没有实例变量，但它的构造函数仍然会被执行以完成对象的初始化

**示例代码**：
```java
// 直接创建 Object 对象
Object obj = new Object();

// 自定义类会自动调用 Object 构造函数
class MyClass {
    // 编译器会自动插入 super() 调用 Object() 构造函数
}
```

---

## 三、方法详解

### 1. getClass()

**语法**：
```java
public final native Class<?> getClass()
```

**功能**：返回此 Object 的运行时类

**返回值**：表示此对象运行时类的 `Class` 对象

**修饰符说明**：
- `public`：可以从任何地方访问
- `final`：不能被子类重写
- `native`：由本地代码实现，非 Java 实现

**特点**：
- 返回的 `Class` 对象是被 `static synchronized` 方法锁定的对象
- 实际结果类型是 `Class<? extends |X|>`，其中 `|X|` 是对调用 `getClass` 的表达式静态类型的擦除
- 此方法是 Java 反射机制的基础

**使用场景**：
- 反射操作
- 获取类的元数据信息
- 动态加载类
- 类型检查

**示例代码**：
```java
class Dog {
    String name;
}

Dog dog = new Dog();
Class<?> clazz = dog.getClass();

System.out.println(clazz.getName());           // 输出：Dog
System.out.println(clazz.getSimpleName());    // 输出：Dog
System.out.println(clazz.getCanonicalName()); // 输出：Dog

// 获取父类
Class<?> superClass = clazz.getSuperclass();
System.out.println(superClass.getName());     // 输出：java.lang.Object

// 获取包信息
Package pkg = clazz.getPackage();
System.out.println(pkg.getName());            // 输出：（默认包或实际包名）

// 检查是否是某个类的实例
System.out.println(clazz.isInstance(dog));    // 输出：true
```

---

### 2. hashCode()

**语法**：
```java
public native int hashCode()
```

**功能**：返回对象的哈希码值

**返回值**：此对象的哈希码值（int 类型）

**修饰符说明**：
- `public`：可以从任何地方访问
- `native`：由本地代码实现

**hashCode 通用约定**：

1. **一致性**：在 Java 应用程序执行期间，只要在同一对象上多次调用 `hashCode` 方法，它必须始终返回相同的整数，前提是将对象进行 `equals` 比较时所用的信息没有被修改。从应用程序的一次执行到同一应用程序的另一次执行，该整数无需保持一致。

2. **相等性**：如果根据 `equals(Object)` 方法，两个对象相等，那么对这两个对象中的每个对象调用 `hashCode` 方法都必须生成相同的整数结果。

3. **非必要性**：如果根据 `equals(Object)` 方法，两个对象不相等，那么对这两个对象中的任一对象上调用 `hashCode` 方法不要求一定生成不同的整数结果。但是，程序员应该意识到，为不相等的对象生成不同整数结果可以提高哈希表的性能。

**实际实现**：
- 默认实现通常将对象的内部地址转换为整数，但这并不是 Java 编程语言所要求的
- 不同的 JVM 实现可能有不同的哈希码生成策略
- Object 类的 `hashCode` 是 native 方法，具体实现由 JVM 提供

**用途**：
- 配合哈希表（如 `HashMap`、`HashSet`、`Hashtable`）使用
- 提高集合操作的性能
- 对象快速比较（先比较哈希码，再比较 equals）

**重写建议**：
- 重写 `equals` 方法时必须重写 `hashCode` 方法
- 使用相同的字段来计算哈希码
- 选择合适的算法生成哈希码，减少哈希冲突

**示例代码**：
```java
class Person {
    String name;
    int age;

    @Override
    public int hashCode() {
        // 简单的哈希码计算方式
        int result = 17;
        result = 31 * result + (name != null ? name.hashCode() : 0);
        result = 31 * result + age;
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Person person = (Person) obj;
        return age == person.age && Objects.equals(name, person.name);
    }
}

Person p1 = new Person();
p1.name = "张三";
p1.age = 25;

Person p2 = new Person();
p2.name = "张三";
p2.age = 25;

System.out.println(p1.hashCode());  // 输出哈希值
System.out.println(p2.hashCode());  // 输出相同的哈希值
System.out.println(p1.equals(p2));  // 输出：true
```

**使用 Objects.hashCode() 辅助方法**（Java 7+）：
```java
import java.util.Objects;

class Person {
    String name;
    int age;

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }
}
```

---

### 3. equals(Object obj)

**语法**：
```java
public boolean equals(Object obj)
```

**功能**：指示某个其他对象是否与此对象"相等"

**参数**：
- `obj` - 要与之比较的引用对象

**返回值**：
- `true`：如果此对象与 obj 参数相同
- `false`：否则

**equals 方法的等价关系**：

`equals` 方法在非空对象引用上实现等价关系：

1. **自反性（reflexive）**：对于任何非空引用值 x，`x.equals(x)` 都应该返回 true。

2. **对称性（symmetric）**：对于任何非空引用值 x 和 y，当且仅当 `y.equals(x)` 返回 true 时，`x.equals(y)` 才应返回 true。

3. **传递性（transitive）**：对于任何非空引用值 x、y 和 z，如果 `x.equals(y)` 返回 true，并且 `y.equals(z)` 返回 true，那么 `x.equals(z)` 也应该返回 true。

4. **一致性（consistent）**：对于任何非空引用值 x 和 y，只要对象上的 equals 比较操作中所用的信息没有被修改，多次调用 `x.equals(y)` 就会始终返回 true 或始终返回 false。

5. **非空性（non-nullity）**：对于任何非空引用值 x，`x.equals(null)` 都应返回 false。

**默认实现**：
Object 类的 `equals` 方法实现了对象上最可能的等价关系；也就是说，对于任何非空引用值 x 和 y，当且仅当 x 和 y 引用同一个对象时，此方法才返回 true（`x == y` 的值为 true）。

```java
// Object 类中 equals 的默认实现（概念上）
public boolean equals(Object obj) {
    return (this == obj);
}
```

**重写建议**：
- 当类有自己独特的"逻辑相等"概念时，应该重写 `equals` 方法
- 重写 `equals` 时必须同时重写 `hashCode`
- 使用 `getClass()` 而不是 `instanceof` 进行类型检查（除非类设计为允许子类参与等价关系）
- 先检查是否是同一对象引用，再检查类型，最后比较关键字段

**标准重写模板**：
```java
@Override
public boolean equals(Object obj) {
    // 1. 检查是否是同一对象引用
    if (this == obj) {
        return true;
    }
    
    // 2. 检查参数是否为 null
    if (obj == null) {
        return false;
    }
    
    // 3. 检查类型是否匹配
    if (getClass() != obj.getClass()) {
        return false;
    }
    
    // 4. 转换为正确的类型
    MyClass other = (MyClass) obj;
    
    // 5. 比较关键字段
    return Objects.equals(field1, other.field1)
        && field2 == other.field2
        && Objects.equals(field3, other.field3);
}
```

**示例代码**：
```java
import java.util.Objects;

class Student {
    private String name;
    private int id;
    private double score;

    public Student(String name, int id, double score) {
        this.name = name;
        this.id = id;
        this.score = score;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student student = (Student) obj;
        return id == student.id && 
               Double.compare(student.score, score) == 0 && 
               Objects.equals(name, student.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, id, score);
    }
}

Student s1 = new Student("张三", 1001, 95.5);
Student s2 = new Student("张三", 1001, 95.5);
Student s3 = new Student("李四", 1002, 88.0);

System.out.println(s1.equals(s2));  // 输出：true
System.out.println(s1.equals(s3));  // 输出：false
System.out.println(s1.equals(null)); // 输出：false
```

---

### 4. clone()

**语法**：
```java
protected native Object clone() throws CloneNotSupportedException
```

**功能**：创建并返回此对象的一个副本

**返回值**：此实例的一个克隆

**异常**：
- `CloneNotSupportedException`：如果对象的类不支持 `Cloneable` 接口

**修饰符说明**：
- `protected`：只能在本类、同包或子类中访问
- `native`：由本地代码实现

**clone 方法的约定**：

1. **x.clone() != x**：对于任何对象 x，表达式 `x.clone() != x` 为 true。

2. **x.clone().getClass() == x.getClass()**：表达式 `x.clone().getClass() == x.getClass()` 也为 true，但这些都不是绝对的要求。

3. **x.clone().equals(x)**：通常情况下，`x.clone().equals(x)` 为 true，但这也不是绝对的要求。

**Cloneable 接口**：

`Cloneable` 接口是一个标记接口（marker interface），它不包含任何方法。它的作用是指示 `Object.clone()` 方法可以合法地对该类的实例进行按字段复制。

```java
public interface Cloneable {
}
```

如果在没有实现 `Cloneable` 接口的实例上调用 Object 的 clone 方法，则会导致抛出 `CloneNotSupportedException` 异常。

**浅拷贝 vs 深拷贝**：

**浅拷贝（Shallow Copy）**：
- Object 类的 clone 方法执行的是浅拷贝
- 创建一个新对象，新对象的字段值与原对象相同
- 如果字段是引用类型，则复制引用，不复制引用的对象
- 原对象和副本共享引用类型的字段

**深拷贝（Deep Copy）**：
- 创建一个新对象，递归复制所有字段
- 如果字段是引用类型，也复制引用的对象
- 原对象和副本完全独立，不共享任何对象
- 需要手动实现或使用序列化/反序列化

**示例代码 - 基本使用**：
```java
class Person implements Cloneable {
    String name;
    int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}

Person p1 = new Person("张三", 25);
System.out.println("原对象: " + p1);

try {
    Person p2 = (Person) p1.clone();
    System.out.println("克隆对象: " + p2);
    System.out.println("p1 != p2: " + (p1 != p2));
    System.out.println("p1.getClass() == p2.getClass(): " + (p1.getClass() == p2.getClass()));
} catch (CloneNotSupportedException e) {
    e.printStackTrace();
}
```

**示例代码 - 浅拷贝问题**：
```java
class Address {
    String city;
    
    public Address(String city) {
        this.city = city;
    }
}

class Person implements Cloneable {
    String name;
    Address address;
    
    public Person(String name, Address address) {
        this.name = name;
        this.address = address;
    }
    
    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone(); // 浅拷贝
    }
}

Address address = new Address("北京");
Person p1 = new Person("张三", address);
Person p2 = (Person) p1.clone();

// 修改 p2 的 address
p2.address.city = "上海";

// p1 的 address 也被修改了！
System.out.println(p1.address.city);  // 输出：上海
System.out.println(p2.address.city);  // 输出：上海
```

**示例代码 - 深拷贝实现**：
```java
class Address implements Cloneable {
    String city;
    
    public Address(String city) {
        this.city = city;
    }
    
    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}

class Person implements Cloneable {
    String name;
    Address address;
    
    public Person(String name, Address address) {
        this.name = name;
        this.address = address;
    }
    
    @Override
    protected Object clone() throws CloneNotSupportedException {
        Person cloned = (Person) super.clone();
        cloned.address = (Address) address.clone(); // 深拷贝 address
        return cloned;
    }
}

Address address = new Address("北京");
Person p1 = new Person("张三", address);
Person p2 = (Person) p1.clone();

p2.address.city = "上海";

System.out.println(p1.address.city);  // 输出：北京
System.out.println(p2.address.city);  // 输出：上海
```

**clone() 的替代方案**：

由于 clone() 方法存在一些问题（如类型安全、需要处理异常等），通常建议使用以下替代方案：

1. **拷贝构造函数**：
```java
class Person {
    String name;
    int age;
    
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    // 拷贝构造函数
    public Person(Person other) {
        this.name = other.name;
        this.age = other.age;
    }
}

Person p1 = new Person("张三", 25);
Person p2 = new Person(p1); // 使用拷贝构造函数
```

2. **静态工厂方法**：
```java
class Person {
    String name;
    int age;
    
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public static Person copyOf(Person other) {
        return new Person(other.name, other.age);
    }
}

Person p1 = new Person("张三", 25);
Person p2 = Person.copyOf(p1);
```

3. **序列化/反序列化**：
```java
import java.io.*;

class Person implements Serializable {
    String name;
    int age;
    
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    @SuppressWarnings("unchecked")
    public <T> T deepClone() throws IOException, ClassNotFoundException {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(bos);
        oos.writeObject(this);
        
        ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
        ObjectInputStream ois = new ObjectInputStream(bis);
        return (T) ois.readObject();
    }
}
```

---

### 5. toString()

**语法**：
```java
public String toString()
```

**功能**：返回该对象的字符串表示

**返回值**：该对象的字符串表示形式

**默认实现**：
Object 类的 `toString` 方法返回一个字符串，该字符串由类名、at 标记符 "@" 和此对象哈希码的无符号十六进制表示组成。换句话说，该方法返回一个等于以下值的字符串：

```java
getClass().getName() + '@' + Integer.toHexString(hashCode())
```

例如：`com.example.Person@15db9742`

**推荐重写**：
建议所有子类都重写此方法，返回一个简洁但信息丰富的字符串表示，以便于阅读和调试。

**重写建议**：
- 返回对象的关键信息
- 格式清晰易读
- 包含所有重要字段
- 考虑使用 JSON 风格或键值对风格

**示例代码**：
```java
class Book {
    String title;
    String author;
    int pages;
    double price;

    public Book(String title, String author, int pages, double price) {
        this.title = title;
        this.author = author;
        this.pages = pages;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", pages=" + pages +
                ", price=" + price +
                '}';
    }
}

Book book01 = new Book("Java 编程思想", "Bruce Eckel", 880, 108.00);
System.out.println(book01);
// 输出：Book{title='Java 编程思想', author='Bruce Eckel', pages=880, price=108.0}

// 默认实现（未重写时）：
// Book@15db9742
```

**使用 String.format()**：
```java
class Person {
    String name;
    int age;

    @Override
    public String toString() {
        return String.format("Person[name=%s, age=%d]", name, age);
    }
}
```

**使用 Objects.toString() 处理 null**（Java 7+）：
```java
import java.util.Objects;

class Person {
    String name;
    Address address;

    @Override
    public String toString() {
        return "Person{name='" + Objects.toString(name, "null") + 
               "', address=" + Objects.toString(address, "null") + "}";
    }
}
```

**toString() 的使用场景**：
- 调试输出
- 日志记录
- 用户界面显示
- 字符串拼接
- `System.out.println()` 自动调用

---

### 6. notify()

**语法**：
```java
public final native void notify()
```

**功能**：唤醒在此对象监视器上等待的单个线程

**修饰符说明**：
- `public`：可以从任何地方访问
- `final`：不能被子类重写
- `native`：由本地代码实现
- `void`：无返回值

**使用前提**：
- 当前线程必须拥有此对象的监视器
- 必须在 `synchronized` 方法或块中调用

**工作原理**：
1. 如果有多个线程在此对象上等待，则选择其中一个唤醒
2. 被唤醒的线程不会立即执行，它需要等待当前线程放弃对象上的锁
3. 被唤醒的线程将以常规方式与可能正在积极竞争同步此对象的其他线程进行竞争

**示例代码**：
```java
class Message {
    private String content;
    private boolean hasMessage = false;

    public synchronized void put(String message) {
        while (hasMessage) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        this.content = message;
        this.hasMessage = true;
        notify(); // 唤醒一个等待线程
    }

    public synchronized String take() {
        while (!hasMessage) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return null;
            }
        }
        this.hasMessage = false;
        notify(); // 唤醒一个等待线程
        return this.content;
    }
}

Message msg = new Message();

// 生产者线程
new Thread(() -> {
    msg.put("Hello World");
}).start();

// 消费者线程
new Thread(() -> {
    String message = msg.take();
    System.out.println("收到消息: " + message);
}).start();
```

**注意事项**：
- `notify()` 只唤醒一个线程，选择是任意的
- 如果有多个线程等待，可能会导致"线程饥饿"问题
- 通常推荐使用 `notifyAll()` 而不是 `notify()`

---

### 7. notifyAll()

**语法**：
```java
public final native void notifyAll()
```

**功能**：唤醒在此对象监视器上等待的所有线程

**修饰符说明**：
- `public`：可以从任何地方访问
- `final`：不能被子类重写
- `native`：由本地代码实现
- `void`：无返回值

**使用前提**：
- 当前线程必须拥有此对象的监视器
- 必须在 `synchronized` 方法或块中调用

**工作原理**：
1. 唤醒所有在此对象上等待的线程
2. 被唤醒的线程不会立即执行，它们需要等待当前线程放弃对象上的锁
3. 被唤醒的线程将以常规方式与可能正在积极竞争同步此对象的其他线程进行竞争

**notify() vs notifyAll()**：

| 特性 | notify() | notifyAll() |
|------|----------|-------------|
| 唤醒线程数 | 1个 | 所有等待的线程 |
| 适用场景 | 只有一个线程需要被唤醒 | 多个线程可能需要被唤醒 |
| 风险 | 可能导致线程饥饿 | 唤醒更多线程，性能略低 |
| 推荐度 | 低 | 高 |

**示例代码**：
```java
class TaskQueue {
    private List<Runnable> tasks = new ArrayList<>();

    public synchronized void addTask(Runnable task) {
        tasks.add(task);
        notifyAll(); // 唤醒所有等待的工作线程
    }

    public synchronized Runnable getTask() throws InterruptedException {
        while (tasks.isEmpty()) {
            wait();
        }
        return tasks.remove(0);
    }
}

TaskQueue queue = new TaskQueue();

// 启动多个工作线程
for (int i = 0; i < 3; i++) {
    final int threadId = i;
    new Thread(() -> {
        try {
            while (true) {
                Runnable task = queue.getTask();
                System.out.println("线程 " + threadId + " 执行任务");
                task.run();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }).start();
}

// 添加任务
for (int i = 0; i < 5; i++) {
    final int taskId = i;
    queue.addTask(() -> System.out.println("执行任务 " + taskId));
}
```

**推荐使用 notifyAll() 的原因**：
1. 更安全：不会遗漏任何需要唤醒的线程
2. 更健壮：即使条件变化，也能正确工作
3. 更容易调试：所有等待线程都有机会执行

---

### 8. wait()

**语法**：
```java
public final native void wait() throws InterruptedException
```

**功能**：导致当前线程等待，直到另一个线程调用此对象的 `notify()` 方法或 `notifyAll()` 方法

**异常**：
- `InterruptedException`：如果任何线程在当前线程等待之前或等待期间中断了当前线程

**修饰符说明**：
- `public`：可以从任何地方访问
- `final`：不能被子类重写
- `native`：由本地代码实现
- `void`：无返回值

**使用前提**：
- 当前线程必须拥有此对象的监视器
- 必须在 `synchronized` 方法或块中调用

**工作原理**：
1. 当前线程释放此对象上的锁
2. 当前线程进入等待状态
3. 等待其他线程调用 `notify()` 或 `notifyAll()`
4. 被唤醒后，重新获取锁并继续执行

**标准使用模式**：
```java
synchronized (obj) {
    while (<condition does not hold>) {
        obj.wait();
    }
    // 执行适合条件的操作
}
```

**为什么使用 while 而不是 if？**：
- 防止"虚假唤醒"（spurious wakeup）
- 即使被唤醒，条件可能已经改变
- 确保条件满足后才继续执行

**示例代码**：
```java
class BoundedBuffer {
    private final Object[] items;
    private int putIndex, takeIndex, count;

    public BoundedBuffer(int capacity) {
        items = new Object[capacity];
    }

    public synchronized void put(Object x) throws InterruptedException {
        while (count == items.length) {
            wait(); // 等待空间可用
        }
        items[putIndex] = x;
        if (++putIndex == items.length) putIndex = 0;
        count++;
        notifyAll();
    }

    public synchronized Object take() throws InterruptedException {
        while (count == 0) {
            wait(); // 等待有元素可取
        }
        Object x = items[takeIndex];
        items[takeIndex] = null;
        if (++takeIndex == items.length) takeIndex = 0;
        count--;
        notifyAll();
        return x;
    }
}

BoundedBuffer buffer = new BoundedBuffer(10);

// 生产者
new Thread(() -> {
    try {
        for (int i = 0; i < 20; i++) {
            buffer.put("Item " + i);
            System.out.println("放入: Item " + i);
        }
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
    }
}).start();

// 消费者
new Thread(() -> {
    try {
        for (int i = 0; i < 20; i++) {
            Object item = buffer.take();
            System.out.println("取出: " + item);
        }
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
    }
}).start();
```

**InterruptedException 处理**：
```java
synchronized (obj) {
    try {
        while (condition) {
            obj.wait();
        }
    } catch (InterruptedException e) {
        // 恢复中断状态
        Thread.currentThread().interrupt();
        // 或处理中断
        throw new RuntimeException("被中断", e);
    }
}
```

---

### 9. wait(long timeoutMillis)

**语法**：
```java
public final native void wait(long timeoutMillis) throws InterruptedException
```

**功能**：导致当前线程等待，直到另一个线程调用此对象的 `notify()` 方法或 `notifyAll()` 方法，或者已经过了指定的超时时间

**参数**：
- `timeoutMillis` - 等待的最长时间，以毫秒为单位

**异常**：
- `IllegalArgumentException` - 如果 timeoutMillis 的值为负数
- `InterruptedException` - 如果任何线程在当前线程等待之前或等待期间中断了当前线程

**修饰符说明**：
- `public`：可以从任何地方访问
- `final`：不能被子类重写
- `native`：由本地代码实现
- `void`：无返回值

**特殊情况**：
- 如果 `timeoutMillis` 为 0，则不考虑实际时间，线程会一直等待直到被通知
- 这与无参 `wait()` 方法行为相同

**使用场景**：
- 避免无限期等待
- 超时控制
- 定时检查

**示例代码**：
```java
class Connection {
    private boolean connected = false;

    public synchronized void connect() {
        connected = true;
        notifyAll();
    }

    public synchronized boolean waitForConnection(long timeout) throws InterruptedException {
        long startTime = System.currentTimeMillis();
        long remaining = timeout;

        while (!connected && remaining > 0) {
            wait(remaining);
            remaining = timeout - (System.currentTimeMillis() - startTime);
        }

        return connected;
    }
}

Connection conn = new Connection();

// 等待连接的线程
new Thread(() -> {
    try {
        boolean success = conn.waitForConnection(5000); // 最多等待 5 秒
        if (success) {
            System.out.println("连接成功");
        } else {
            System.out.println("连接超时");
        }
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
    }
}).start();

// 3 秒后连接
Thread.sleep(3000);
conn.connect();
```

---

### 10. wait(long timeoutMillis, int nanos)

**语法**：
```java
public final void wait(long timeoutMillis, int nanos) throws InterruptedException
```

**功能**：导致当前线程等待，直到另一个线程调用此对象的 `notify()` 方法或 `notifyAll()` 方法，或者已经过了指定的超时时间

**参数**：
- `timeoutMillis` - 等待的最长时间，以毫秒为单位
- `nanos` - 额外的时间，以纳秒为单位，范围 0-999999

**异常**：
- `IllegalArgumentException` - 如果 timeoutMillis 的值为负数，或者 nanos 的值不在 0-999999 范围内
- `InterruptedException` - 如果任何线程在当前线程等待之前或等待期间中断了当前线程

**修饰符说明**：
- `public`：可以从任何地方访问
- `final`：不能被子类重写
- `void`：无返回值

**实现逻辑**：
```java
// 概念上的实现
public final void wait(long timeoutMillis, int nanos) throws InterruptedException {
    if (timeoutMillis < 0) {
        throw new IllegalArgumentException("timeoutMillis is negative");
    }
    if (nanos < 0 || nanos > 999999) {
        throw new IllegalArgumentException("nanos out of range");
    }
    if (nanos > 0) {
        timeoutMillis++;
    }
    wait(timeoutMillis);
}
```

**使用场景**：
- 需要更高精度的超时控制
- 实时系统
- 性能测试

**示例代码**：
```java
class HighResolutionTimer {
    private boolean signaled = false;

    public synchronized void signal() {
        signaled = true;
        notifyAll();
    }

    public synchronized boolean waitForSignal(long timeoutMillis, int nanos) throws InterruptedException {
        long startTime = System.nanoTime();
        long timeoutNanos = timeoutMillis * 1000000L + nanos;

        while (!signaled) {
            long elapsedNanos = System.nanoTime() - startTime;
            long remainingNanos = timeoutNanos - elapsedNanos;

            if (remainingNanos <= 0) {
                return false; // 超时
            }

            long remainingMillis = remainingNanos / 1000000;
            int remainingNanosPart = (int) (remainingNanos % 1000000);

            wait(remainingMillis, remainingNanosPart);
        }

        return true;
    }
}
```

---

### 11. finalize()

**语法**：
```java
@Deprecated(since="9", forRemoval=true)
protected void finalize() throws Throwable
```

**功能**：当垃圾回收器确定不存在对该对象的更多引用时，由对象的垃圾回收器调用此方法

**异常**：
- `Throwable` - finalize 方法抛出的任何异常

**修饰符说明**：
- `@Deprecated(since="9", forRemoval=true)`：从 Java 9 开始已过时，计划在将来的版本中删除
- `protected`：只能在本类、同包或子类中访问
- `void`：无返回值

**JDK 26 状态**：
在 JDK 26 中，`finalize()` 方法**仍然存在但已过时**。虽然计划删除，但尚未从 Object 类中移除。

**官方说明**：
finalize 方法的主要目的是在对象被不可撤销地丢弃之前执行清理操作。但是，finalize 方法的执行时机是不确定的，可能永远不会执行。

**不推荐使用的原因**：
1. **执行时机不确定**：无法保证 finalize 何时执行，甚至可能永远不执行
2. **性能影响**：使用 finalize 会显著影响性能
3. **内存泄漏风险**：finalize 可能导致对象复活，造成内存泄漏
4. **线程安全问题**：finalize 由 finalizer 线程调用，可能存在并发问题
5. **已过时**：Java 9 标记为过时，计划删除

**替代方案**：
1. **try-with-resources**（推荐）：
```java
class Resource implements AutoCloseable {
    public void use() {
        System.out.println("使用资源");
    }

    @Override
    public void close() {
        System.out.println("关闭资源");
    }
}

try (Resource r = new Resource()) {
    r.use();
} // 自动调用 close()
```

2. **显式清理方法**：
```java
class Resource {
    private boolean closed = false;

    public void use() {
        if (closed) throw new IllegalStateException("资源已关闭");
        System.out.println("使用资源");
    }

    public void close() {
        if (!closed) {
            System.out.println("关闭资源");
            closed = true;
        }
    }
}

Resource r = new Resource();
try {
    r.use();
} finally {
    r.close(); // 确保资源被关闭
}
```

3. **Cleaner**（Java 9+）：
```java
import java.lang.ref.Cleaner;

class Resource implements AutoCloseable {
    private static final Cleaner cleaner = Cleaner.create();
    private final Cleaner.Cleanable cleanable;

    private static class State implements Runnable {
        // 保存需要清理的资源
        @Override
        public void run() {
            System.out.println("清理资源");
        }
    }

    public Resource() {
        this.cleanable = cleaner.register(this, new State());
    }

    public void use() {
        System.out.println("使用资源");
    }

    @Override
    public void close() {
        cleanable.clean();
    }
}
```

**finalize 的历史示例**（仅作了解，不推荐使用）：
```java
class Resource {
    @Override
    protected void finalize() throws Throwable {
        try {
            System.out.println("资源正在被回收...");
            // 清理资源
        } finally {
            super.finalize();
        }
    }
}

Resource res = new Resource();
res = null;  // 使对象可被回收
System.gc();  // 建议 JVM 进行垃圾回收
// 注意：finalize 可能不会立即执行，甚至可能永远不执行
```

---

## 四、方法总结表（JDK 26）

| 方法 | 返回类型 | 修饰符 | 是否 native | 是否 final | 是否过时 | JDK 26 状态 | 主要功能 |
|------|----------|--------|------------|-----------|---------|-------------|---------|
| `Object()` | - | public | 否 | 否 | 否 | ✅ 稳定 | 构造函数 |
| `getClass()` | `Class<?>` | public | 是 | 是 | 否 | ✅ 稳定 | 获取运行时类 |
| `hashCode()` | `int` | public | 是 | 否 | 否 | ✅ 稳定 | 返回哈希码 |
| `equals(Object)` | `boolean` | public | 否 | 否 | 否 | ✅ 稳定 | 对象比较 |
| `clone()` | `Object` | protected | 是 | 否 | 否 | ✅ 稳定 | 对象克隆 |
| `toString()` | `String` | public | 否 | 否 | 否 | ✅ 稳定 | 字符串表示 |
| `notify()` | `void` | public | 是 | 是 | 否 | ✅ 稳定 | 唤醒一个线程 |
| `notifyAll()` | `void` | public | 是 | 是 | 否 | ✅ 稳定 | 唤醒所有线程 |
| `wait()` | `void` | public | 是 | 是 | 否 | ✅ 稳定 | 无限等待 |
| `wait(long)` | `void` | public | 是 | 是 | 否 | ✅ 稳定 | 超时等待 |
| `wait(long, int)` | `void` | public | 否 | 是 | 否 | ✅ 稳定 | 高精度超时等待 |
| `finalize()` | `void` | protected | 否 | 否 | 是 | ⚠️ 已过时 | 垃圾回收清理 |

**状态说明**：
- ✅ 稳定：方法稳定可用
- ⚠️ 已过时：方法已过时，不推荐使用

---

## 五、Object 类没有字段！

**重要说明**：Object 类**没有任何实例变量或静态变量**。它是一个纯行为类，只提供方法，不定义任何字段。

这意味着：
- Object 类不存储任何状态
- 所有状态都由子类管理
- Object 类的方法都基于对象的身份或运行时类型工作

---

## 六、教学重点总结

### 常用方法
- `equals()` - 对象比较
- `hashCode()` - 哈希码
- `toString()` - 字符串表示
- `getClass()` - 获取运行时类

### 需要重写的方法
- `equals()`：根据业务逻辑比较对象内容
- `hashCode()`：与 `equals()` 配合使用
- `toString()`：返回有意义的字符串表示
- `clone()`：如果需要对象克隆功能

### 不能重写的方法（final）
- `getClass()`
- `notify()`
- `notifyAll()`
- `wait()`（所有重载版本）

### 已过时的方法
- `finalize()`（Java 9+ 弃用，JDK 18+ 标记 forRemoval，计划移除）

### 重要约定
- 重写 `equals()` 时必须重写 `hashCode()`
- `equals()` 相等的对象，`hashCode()` 必须相等
- `hashCode()` 相等的对象，`equals()` 不一定相等（哈希冲突）
- `wait()` 应该总是在循环中调用，检查条件

---

## 七、最佳实践

1. **总是重写 toString()**：便于调试和日志输出
2. **重写 equals() 时必须重写 hashCode()**：遵守 Object 类的约定
3. **使用 getClass() 而不是 instanceof**：在 equals() 中进行类型检查时，优先使用 `getClass()` 确保类型完全匹配
4. **避免使用 finalize()**：使用 try-with-resources 或显式的清理方法代替
5. **谨慎使用 clone()**：考虑使用拷贝构造函数或静态工厂方法代替
6. **多线程同步时使用 notifyAll()**：避免使用 notify() 可能导致的线程饥饿问题
7. **wait() 应该在循环中调用**：防止虚假唤醒
8. **处理 InterruptedException**：恢复中断状态或适当处理
9. **使用 Objects 工具类**：Java 7+ 提供的 Objects 类简化了 equals 和 hashCode 的实现

---

## 八、参考资料

- [Java Platform, Standard Edition & Java Development Kit Version 26 API Specification - Object Class](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/lang/Object.html)
- [《Effective Java》- Joshua Bloch](https://www.oracle.com/technical-resources/articles/java/effective-javarevisited.html)
- [Java 官方教程 - The Object Class](https://docs.oracle.com/javase/tutorial/java/IandI/objectclass.html)
- [Java 官方教程 - Concurrency](https://docs.oracle.com/javase/tutorial/essential/concurrency/)
- [JDK 26 Release Notes](https://www.oracle.com/java/technologies/javase/26all-relnotes.html)
- [JDK 26 Consolidated Release Notes](https://www.oracle.com/java/technologies/javase/26all-relnotes.html)

---

## 九、JDK 26 平台更新

JDK 26 平台包含了一些与 Object 类相关的更新：

### 1. 语言特性
- **原始类型模式匹配**（第四预览版）：增强模式匹配，允许在所有模式上下文中使用原始类型
- **延迟常量**（第二预览版）：引入延迟常量 API，这些对象保存不可修改的数据

### 2. 库更新
- **结构化并发**（第六预览版）：通过引入结构化并发 API 简化并发编程
- **HTTP/3 支持**：HTTP 客户端 API 现在支持 HTTP/3 协议

### 3. 性能改进
- **AOT 对象缓存**：增强提前编译缓存，可与任何垃圾收集器一起使用
- **G1 GC 改进**：通过减少同步来提高吞吐量

### 4. 重要变化
- **Thread.stop() 已移除**：`java.lang.Thread.stop()` 方法已从 JDK 26 中移除。推荐使用 `interrupt()` 机制和适当的线程协作模式来安全地停止线程。
- **final 字段完整性警告**：当使用深度反射修改 final 字段时发出警告

### 5. 其他更新
- **Unicode 17.0 支持**：升级到 Unicode 17.0
- **Process 实现 AutoCloseable**：`java.lang.Process` 现在实现了 `AutoCloseable` 接口

---

## 十、文档版本信息

- **版本**：3.0（JDK 26 更新版）
- **JDK 版本**：26
- **最后更新**：2026-04-02
- **文档状态**：完整、权威、基于官方文档，已更新至 JDK 26

---

**说明**：本文档基于 JDK 26 官方文档编写，包含了 Object 类的所有构造函数和方法的完整说明。
