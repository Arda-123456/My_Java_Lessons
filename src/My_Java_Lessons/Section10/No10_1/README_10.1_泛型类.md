# Section 10.1 知识点总结 - 泛型类

## 📚 目录结构

```
My_Java_Lessons.Section10/
└── No10_1/
    ├── SectionTen01.java     # 泛型类概述
    ├── Book_Exam01.java      # 泛型类示例（单类型参数）
    ├── Book_Exam02.java      # 泛型类示例（多类型参数）
    ├── Book_Exam03.java      # 泛型类示例（泛型数组）
    └── Ranking.java          # 综合示例
```

---

## 一、泛型的概念

**教材原话**：
> Java 中的参数化类型被称作泛型。以集合为例，集合可以使用泛型限制被添加元素的数据类型，如果将不符合指定数据类型的元素添加到集合内，编译器就会报错。

**教材原话**：
> 除了集合，泛型还允许在定义类、接口和方法时声明类型形参，通过类型形参在创建对象、调用方法时指定参数的数据类型。

### 1.1 泛型的作用

| 作用 | 说明 |
|------|------|
| 类型安全 | 编译时检查类型，避免运行时 ClassCastException |
| 消除强制类型转换 | 不需要手动进行类型转换 |
| 代码复用 | 一套代码可以处理多种数据类型 |

### 1.2 泛型示例

```java
// 不使用泛型（类型不安全）
Set set = new HashSet();
set.add("Hello");
set.add(123);  // 编译通过，但可能导致运行时错误
String s = (String) set.iterator().next();  // 可能抛出 ClassCastException

// 使用泛型（类型安全）
Set<String> set = new HashSet<>();
set.add("Hello");
set.add(123);  // 编译错误！123 是 int 类型，而 set 只能添加 String 类型
```

---

## 二、定义泛型类

### 2.1 基本语法

```java
public class class_name<T1, T2, ...> { }
```

**说明**：
- `class_name` 是类的名称
- `T1, T2, ...` 是类型形参列表，代表被传入参数的数据类型
- 类型形参通常使用单个大写字母表示，如 `T`（Type）、`E`（Element）、`K`（Key）、`V`（Value）等

### 2.2 常见类型形参命名约定

| 字母 | 含义 | 常见场景 |
|------|------|----------|
| T | Type | 任意类型 |
| E | Element | 集合元素类型 |
| K | Key | 键值对的键 |
| V | Value | 键值对的值 |
| N | Number | 数值类型 |
| R | Result | 返回值类型 |

---

## 三、泛型的用法

**教材原话**：
> 在开发过程中，如果需要动态地指定参数类型，那么就需要使用泛型。泛型有多种用法。

### 3.1 定义泛型类时声明单个类型形参

```java
public class Book_Exam01<T> {
    private T bookInfo;

    public Book_Exam01(T bookInfo) {
        this.bookInfo = bookInfo;
    }

    public T getBookInfo() {
        return bookInfo;
    }
}

// 使用示例
Book_Exam01<String> bookName = new Book_Exam01<String>("Java基础知识");
Book_Exam01<Double> bookPrice = new Book_Exam01<Double>(108.00);
Book_Exam01<Integer> bookData = new Book_Exam01<Integer>(20260101);
```

### 3.2 定义泛型类时声明多个类型形参

```java
public class Book_Exam02<T1, T2, T3> {
    private T1 t1;
    private T2 t2;
    private T3 t3;

    public Book_Exam02(T1 t1, T2 t2, T3 t3) {
        this.t1 = t1;
        this.t2 = t2;
        this.t3 = t3;
    }

    public void show() {
        System.out.println(t1);
        System.out.println(t2);
        System.out.println(t3);
    }
}

// 使用示例
Book_Exam02<String, Integer, Double> book = 
    new Book_Exam02<String, Integer, Double>("Java基础知识", 20260101, 108.00);
```

### 3.3 定义泛型类时声明数组类型

```java
public class Book_Exam03<T> {
    private T[] bookInfo;

    public Book_Exam03(T[] bookInfo) {
        this.bookInfo = bookInfo;
    }

    public void showBookInfo() {
        for (T t : bookInfo) {
            System.out.print(t + "\t");
        }
    }
}

// 使用示例
String[] info = {"Java基础知识", "Arda", "108.00"};
Book_Exam03<String> book = new Book_Exam03<String>(info);
book.showBookInfo();
```

### 3.4 定义泛型类时声明集合类型

```java
public class BookManager<T> {
    private List<T> books;

    public BookManager() {
        books = new ArrayList<>();
    }

    public void addBook(T book) {
        books.add(book);
    }

    public List<T> getBooks() {
        return books;
    }
}
```

### 3.5 定义泛型方法

```java
public <T> T method_name(T t) {
    return t;
}

// 使用示例
String result = method_name("Hello");
Integer num = method_name(123);
```

### 3.6 定义泛型接口

```java
public interface interface_name<T> {
    T process(T data);
}

// 实现泛型接口
public class StringProcessor implements interface_name<String> {
    @Override
    public String process(String data) {
        return data.toUpperCase();
    }
}
```

---

## 四、泛型的好处

### 4.1 类型安全

**不使用泛型**：
```java
List list = new ArrayList();
list.add("Hello");
list.add(123);  // 编译通过
String s = (String) list.get(1);  // 运行时抛出 ClassCastException
```

**使用泛型**：
```java
List<String> list = new ArrayList<>();
list.add("Hello");
list.add(123);  // 编译错误！123 不是 String 类型
String s = list.get(0);  // 不需要强制类型转换
```

### 4.2 消除强制类型转换

**不使用泛型**：
```java
Map map = new HashMap();
map.put("name", "Arda");
String name = (String) map.get("name");  // 需要强制转换
```

**使用泛型**：
```java
Map<String, String> map = new HashMap<>();
map.put("name", "Arda");
String name = map.get("name");  // 不需要强制转换
```

---

## 五、知识点关系图

```
泛型类
├─→ 泛型的概念
│      ├─→ 参数化类型
│      ├─→ 类型安全
│      └─→ 消除强制类型转换
│
├─→ 定义泛型类
│      ├─→ 基本语法：class_name<T>
│      └─→ 类型形参命名约定（T、E、K、V 等）
│
├─→ 泛型的用法
│      ├─→ 单个类型形参
│      ├─→ 多个类型形参
│      ├─→ 泛型数组
│      ├─→ 泛型集合
│      ├─→ 泛型方法
│      └─→ 泛型接口
│
└─→ 泛型的好处
       ├─→ 编译时类型检查
       └─→ 代码复用
```

---

## 六、重点总结

### 6.1 必须掌握的知识点

| 知识点 | 重要程度 | 考试频率 | 实际应用 |
|--------|---------|---------|---------|
| 泛型的概念和作用 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| 定义泛型类 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| 多个类型形参 | ⭐⭐⭐⭐ | 中 | 高 |
| 泛型数组 | ⭐⭐⭐ | 中 | 中 |
| 泛型方法 | ⭐⭐⭐⭐ | 高 | 高 |
| 泛型接口 | ⭐⭐⭐⭐ | 中 | 高 |

### 6.2 常见面试题

1. **什么是泛型？为什么需要泛型？**
2. **泛型的作用是什么？**
3. **泛型类和普通类有什么区别？**
4. **如何定义多个类型形参的泛型类？**
5. **泛型方法如何定义？**
6. **泛型在编译时和运行时有什么区别？（类型擦除）**
7. **为什么 `List<String>` 不能赋值给 `List<Object>`？（泛型的不变性）**

### 6.3 易错点提醒

1. ❌ 忘记在创建对象时指定类型参数（如 `new Book_Exam01()` 而不是 `new Book_Exam01<String>()`）
2. ❌ 混淆泛型的类型形参命名约定
3. ❌ 误以为泛型在运行时有类型信息（实际是类型擦除）
4. ❌ 误以为 `List<String>` 是 `List<Object>` 的子类型（泛型是不变的）
5. ❌ 在泛型类中使用基本数据类型作为类型参数（应使用包装类）

---

## 七、学习建议

### 7.1 学习顺序

1. **先理解泛型的概念** → 为什么需要泛型
2. **学习定义泛型类** → 基本语法和类型形参
3. **掌握多种用法** → 单参数、多参数、数组、集合
4. **学习泛型方法和接口** → 扩展泛型的应用场景

### 7.2 实践建议

1. ✅ 多写代码，定义不同的泛型类
2. ✅ 尝试使用多个类型形参
3. ✅ 使用泛型数组和集合
4. ✅ 观察编译时类型检查的效果

### 7.3 调试技巧

1. 尝试向泛型集合添加错误类型的元素，观察编译错误
2. 使用 IDE 查看泛型方法的返回值类型提示
3. 对比使用泛型和不使用泛型的代码差异

---

## 八、扩展阅读

### 8.1 相关知识点

- **泛型的类型擦除**（运行时泛型信息丢失）
- **泛型的通配符**（`?`、`? extends T`、`? super T`）
- **泛型的约束和限制**（不能创建泛型数组、不能使用基本类型等）
- **类型形参的边界**（`<T extends Number>`）

### 8.2 推荐资源

- 《Java 核心技术》第 12 章：泛型
- 《Effective Java》第 5 章：泛型
- Oracle 官方文档：Generics

---

## 九、代码清单

示例代码位置：
```
d:\project\java_project\src\My_Java_Lessons.Section10\No10_1\SectionTen01.java     # 泛型类概述
d:\project\java_project\src\My_Java_Lessons.Section10\No10_1\Book_Exam01.java      # 泛型类示例（单类型参数）
d:\project\java_project\src\My_Java_Lessons.Section10\No10_1\Book_Exam02.java      # 泛型类示例（多类型参数）
d:\project\java_project\src\My_Java_Lessons.Section10\No10_1\Book_Exam03.java      # 泛型类示例（泛型数组）
d:\project\java_project\src\My_Java_Lessons.Section10\No10_1\Ranking.java          # 综合示例
```

运行示例：
```bash
# 编译
javac -d out/production/java_project src/My_Java_Lessons.Section10/No10_1/*.java

# 运行泛型类示例（单类型参数）
java -cp out/production/java_project My_Java_Lessons.Section10.No10_1.Book_Exam01

# 运行泛型类示例（多类型参数）
java -cp out/production/java_project My_Java_Lessons.Section10.No10_1.Book_Exam02

# 运行泛型类示例（泛型数组）
java -cp out/production/java_project My_Java_Lessons.Section10.No10_1.Book_Exam03
```

---

**📝 最后更新**：2026-05-24  
**✏️ 作者**：教学示例  
**📚 适用**：Java 初学者，第 10 章第 1 节学习总结
