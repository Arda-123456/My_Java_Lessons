# Section 7.5 知识点总结 - 访问控制、包与 final 关键字

## 📚 目录结构

```
No7_5/
├── SectionSeven_5_1.java    # 访问控制符详解
├── SectionSeven_5_2.java    # Java 类包（package 和 import）
└── SectionSeven_5_3.java    # final 关键字
```

---

## 一、访问控制符（Access Modifiers）- SectionSeven_5_1

### 1.1 访问控制符的概念

**教材原话**：
> public 公有，所有类可见   [本类 - 可见][本类所在包 - 可见][其他包中的子类 - 可见][其他包中的非子类 - 可见]
> protected 保护，子类可见 [本类 - 可见][本类所在包 - 可见][其他包中的子类 - 可见][其他包中的非子类 - 不可见]
> default 默认，包内可见   [本类 - 可见][本类所在包 - 可见][其他包中的子类 - 不可见][其他包中的非子类 - 不可见]
> private 私有，类内可见   [本类 - 可见][本类所在包 - 不可见][其他包中的子类 - 不可见][其他包中的非子类 - 不可见]

### 1.2 访问权限对比表

| 访问控制符 | 本类 | 本类所在包 | 其他包的子类 | 其他包的非子类 |
|-----------|------|-----------|-------------|---------------|
| **public** | ✅ 可见 | ✅ 可见 | ✅ 可见 | ✅ 可见 |
| **protected** | ✅ 可见 | ✅ 可见 | ✅ 可见 | ❌ 不可见 |
| **default** | ✅ 可见 | ✅ 可见 | ❌ 不可见 | ❌ 不可见 |
| **private** | ✅ 可见 | ❌ 不可见 | ❌ 不可见 | ❌ 不可见 |

**访问范围由大到小**：`public > protected > default > private`

### 1.3 示例代码

**变量访问控制符**：
```java
public class SectionSeven_5_1 {
    // public 变量：所有类可见
    public int publicVar = 1;
    
    // protected 变量：子类可见
    protected int protectedVar = 2;
    
    // default 变量：包内可见（不写访问修饰符）
    int defaultVar = 3;
    
    // private 变量：仅本类可见
    private int privateVar = 4;
    
    // getter/setter 方法（封装的标准做法）
    public int getPrivateVar() {
        return privateVar;
    }
    
    public void setPrivateVar(int value) {
        this.privateVar = value;
    }
}
```

**方法访问控制符**：
```java
public class SectionSeven_5_1 {
    // public 方法：所有类可见
    public void publicMethod() {
        System.out.println("public 方法：所有类可见");
    }
    
    // protected 方法：子类可见
    protected void protectedMethod() {
        System.out.println("protected 方法：子类可见");
    }
    
    // default 方法：包内可见
    void defaultMethod() {
        System.out.println("default 方法：包内可见");
    }
    
    // private 方法：仅本类可见（内部辅助方法）
    private void privateMethod() {
        System.out.println("private 方法：仅本类可见");
    }
}
```

### 1.4 使用建议

| 场景 | 推荐访问控制符 | 说明 |
|------|--------------|------|
| 类的定义 | `public` 或 `default` | 外部可访问用 public，仅包内用 default |
| 变量 | `private` | 封装数据，通过 getter/setter 访问 |
| 构造方法 | `public` | 允许外部创建对象 |
| 工具方法 | `public` | 提供公共服务 |
| 内部辅助方法 | `private` | 仅内部使用 |
| 希望子类访问 | `protected` | 允许子类访问，但对外隐藏 |

### 1.5 封装原则

```java
// ✅ 推荐：良好的封装
public class Person {
    private String name;  // 私有变量
    private int age;
    
    // 公共的 getter/setter 方法
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        if (age > 0 && age < 150) {  // 可以在 setter 中添加验证逻辑
            this.age = age;
        }
    }
}
```

---

## 二、Java 类包（Package）- SectionSeven_5_2

### 2.1 包的概念

**教材原话**：
> Java 提供了一种管理文件的机制，即 ———— 类包，用于将类进行分类和管理。在 Java 中采用类包非常重要，类包不仅可以解决类名冲突问题，还可以在开发大型应用程序时，帮助开发人员管理很多应用程序组件，方便软件复用。

### 2.2 包的定义语法

```java
// 必须在源文件的第一行（注释除外）
package 包名 1.包名 2.包名 3;

// 示例
package com.example.project.module;
```

**重要规则**：
- `package` 语句必须在第一行（注释和空行除外）
- 一个源文件只能有一个 `package` 语句
- 包名与文件目录结构对应

### 2.3 包命名规范

| 规范 | 说明 | 示例 |
|------|------|------|
| 全部小写 | 避免大小写混淆 | `com.example` |
| 域名反转 | 使用公司域名的反转 | `com.alibaba` |
| 分层命名 | 按功能模块分层 | `com.taobao.user.service` |

**实际项目包结构**：
```
src/
└── com/
    └── example/
        ├── FileExam.Main.java              package com.example;
        ├── util/
        │   ├── StringUtils.java   package com.example.util;
        │   └── DateUtils.java     package com.example.util;
        ├── model/
        │   ├── User.java          package com.example.model;
        │   └── Product.java       package com.example.model;
        └── service/
            └── UserService.java   package com.example.service;
```

### 2.4 import 关键字

**导入方式 1：单个类导入（推荐）**
```java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

// 使用
ArrayList<String> list = new ArrayList<>();
```

**优点**：清晰明确，知道使用了哪些类  
**缺点**：类多时需要多行导入

**导入方式 2：通配符导入**
```java
import java.util.*;

// 使用
ArrayList<String> list = new ArrayList<>();
HashMap<String, Object> map = new HashMap<>();
```

**优点**：一行代码导入所有类  
**缺点**：不清楚具体使用了哪些类

**导入方式 3：静态导入（Java 5+）**
```java
import static java.lang.Math.PI;
import static java.lang.Math.*;

// 使用
double area = PI * r * r;      // 不需要写 Math.PI
double sqrt = sqrt(16);        // 不需要写 Math.sqrt
```

### 2.5 默认导入的包

**java.lang 包自动导入，无需声明**：
```java
// 以下类无需 import，可以直接使用
String str = "Hello";
System.out.println(str);
Object obj = new Object();
Math.abs(-5);
```

**包含的常用类**：
- `String`、`StringBuilder`
- `System`、`Object`
- `Math`、`Integer`、`Double`
- `Thread`、`Runnable`

### 2.6 包的作用

1. **解决命名冲突**
   ```java
   // 不同包中可以有相同类名
   com.example.model.User
   com.admin.model.User
   ```

2. **访问控制**
   - `default` 访问控制符：仅包内可见
   - `protected` 访问控制符：包内 + 子类可见

3. **代码组织和管理**
   - 按功能模块分类
   - 便于团队协作
   - 方便代码复用

---

## 三、final 关键字 - SectionSeven_5_3

### 3.1 final 的含义

**教材原话**：
> final 的含义是"最后的，最终的"，换言之，被 final 修饰的类、方法、变量都不能被继承、重写、修改。

### 3.2 final 类

**定义**：
```java
final class 类名 {
    // 类体
}
```

**特点**：
- ❌ 不能被继承（没有子类）
- ✅ 类中的所有方法默认都是 final 的
- ✅ 可以创建对象实例

**使用场景**：
- 安全性要求高的类
- 不希望被修改的核心类

**示例**：
```java
// String 类是 final 的
public final class String {
    // ...
}

// Math 类是 final 的
public final class Math {
    // ...
}
```

**错误示例**：
```java
// ❌ 编译错误：不能继承 final 类
class SubClass extends String {
    // ...
}
```

### 3.3 final 方法

**定义**：
```java
class 类名 {
    final void 方法名 () {
        // 方法体
    }
}
```

**特点**：
- ❌ 不能被子类重写
- ✅ 可以被子类继承和使用
- ✅ 可以在抽象类中定义 final 方法

**使用场景**：
- 核心算法，不希望被修改
- 安全相关的方法
- 父类希望保持统一实现的方法

**示例**：
```java
public class Parent {
    // final 方法：不能被子类重写
    final void coreMethod() {
        System.out.println("核心方法：不能被重写");
    }
    
    // 普通方法：可以被子类重写
    void normalMethod() {
        System.out.println("普通方法：可以重写");
    }
}

public class Child extends Parent {
    // ❌ 编译错误：不能重写 final 方法
    // @Override
    // void coreMethod() { }
    
    // ✅ 可以重写普通方法
    @Override
    void normalMethod() {
        System.out.println("重写了普通方法");
    }
}
```

### 3.4 final 变量

**定义**：
```java
final 数据类型 变量名 = 值;
```

**特点**：
- ❌ 值不能被修改（常量）
- ✅ 必须在声明时或构造方法中初始化
- ✅ 基本类型：值不能改变
- ✅ 引用类型：引用不能改变，但对象内容可以改变

**示例 1：基本类型**
```java
final int MAX_VALUE = 100;
// MAX_VALUE = 200;  // ❌ 编译错误：final 变量不能修改
```

**示例 2：引用类型**
```java
final StringBuilder sb = new StringBuilder("Hello");
sb.append(" World");  // ✅ 可以修改对象内容
// sb = new StringBuilder();  // ❌ 编译错误：不能改变引用
```

**示例 3：final 数组**
```java
final int[] numbers = {1, 2, 3};
numbers[0] = 100;  // ✅ 可以修改数组元素
// numbers = new int[]{4, 5, 6};  // ❌ 编译错误：不能改变数组引用
```

### 3.5 static final：静态常量

**定义**：
```java
static final 数据类型 常量名 = 值;
```

**特点**：
- 属于类，不属于实例
- 所有实例共享同一个常量
- 命名规范：全部大写，下划线分隔

**示例**：
```java
public class Constants {
    static final double PI = 3.1415926;
    static final String APP_NAME = "MyApplication";
    static final int MAX_RETRY = 3;
}

// 使用
double area = Constants.PI * r * r;
```

### 3.6 空白 final（Blank Final）

**定义**：
```java
final int value;  // 声明时不初始化
```

**特点**：
- 声明时不初始化
- 必须在构造方法中初始化
- 可以实现"每个对象有自己的常量"

**示例**：
```java
public class Person {
    final String id;  // 空白 final
    
    public Person(String id) {
        this.id = id;  // 在构造方法中初始化
    }
}

Person p1 = new Person("001");
Person p2 = new Person("002");
// 每个人的 id 不同，但都不能修改
```

### 3.7 final 参数

**定义**：
```java
public void method(final int x) {
    // x = 100;  // ❌ 编译错误：final 参数不能修改
}
```

**特点**：
- 参数在方法体内不能被修改
- 常用于回调、匿名内部类

### 3.8 final 总结表

| 修饰对象 | 含义 | 使用场景 |
|---------|------|---------|
| **final 类** | 不能被继承 | 安全性要求高的类（String、Math） |
| **final 方法** | 不能被重写 | 核心算法、安全方法 |
| **final 变量** | 值不能修改 | 常量、配置参数 |
| **static final** | 静态常量 | 全局常量、数学常数 |
| **空白 final** | 构造时初始化 | 每个对象有自己的常量 |
| **final 参数** | 方法内不能修改 | 回调、匿名内部类 |

---

## 四、知识点关系图

```
Section 7.5
├─→ 访问控制符
│      ├─→ public：所有类可见
│      ├─→ protected：包内 + 子类可见
│      ├─→ default：包内可见
│      └─→ private：仅本类可见
│
├─→ Java 类包
│      ├─→ package：定义包
│      ├─→ import：导入类
│      │      ├─→ 单个导入
│      │      ├─→ 通配符导入
│      │      └─→ 静态导入
│      └─→ 包的作用：解决冲突、访问控制、代码组织
│
└─→ final 关键字
       ├─→ final 类：不能继承
       ├─→ final 方法：不能重写
       └─→ final 变量：不能修改
              ├─→ 基本类型：值不变
              ├─→ 引用类型：引用不变
              ├─→ static final：静态常量
              ├─→ 空白 final：构造时初始化
              └─→ final 参数：方法内不变
```

---

## 五、重点总结

### 5.1 必须掌握的知识点

| 知识点 | 重要程度 | 考试频率 | 实际应用 |
|--------|---------|---------|---------|
| 访问控制符 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| 包的定义和使用 | ⭐⭐⭐⭐ | 中 | 高 |
| import 方式 | ⭐⭐⭐⭐ | 中 | 高 |
| final 类、方法、变量 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| static final 常量 | ⭐⭐⭐⭐ | 中 | 高 |

### 5.2 常见面试题

1. **4 种访问控制符的区别？**
2. **package 和 import 的作用？**
3. **final、finally、finalize 的区别？**（注：finalize 在 JDK 18+ 已标记 forRemoval，计划移除）
4. **final 类和抽象类的区别？**
5. **final 变量和常量的区别？**
6. **为什么 String 类设计为 final？**
7. **static final 的使用场景？**

### 5.3 易错点提醒

1. ❌ 混淆 `protected` 和 `default` 的访问范围
2. ❌ `package` 语句不在第一行
3. ❌ 一个文件多个 `package` 语句
4. ❌ final 变量不初始化
5. ❌ 尝试修改 final 变量的值
6. ❌ 尝试继承 final 类
7. ❌ 尝试重写 final 方法

---

## 六、学习建议

### 6.1 学习顺序

1. **先学访问控制符** → 理解封装的概念
2. **再学包** → 理解代码组织方式
3. **学习 final** → 理解常量和不可变性

### 6.2 实践建议

1. ✅ 所有变量优先使用 `private`
2. ✅ 提供 `public` 的 getter/setter
3. ✅ 为所有类定义包名
4. ✅ 常量使用 `static final`
5. ✅ 命名规范：常量全大写，变量小写

### 6.3 调试技巧

1. 尝试访问不同控制符的成员，观察编译错误
2. 尝试继承 final 类，观察编译错误
3. 尝试修改 final 变量，观察编译错误
4. 使用 IDE 查看包结构和导入关系

---

## 七、扩展阅读

### 7.1 相关知识点

- **封装、继承、多态**
- **抽象类和接口**
- **静态成员**
- **构造方法**
- **JavaBean 规范**

### 7.2 推荐资源

- 《Java 核心技术》第 5 章：类与对象
- 《Effective Java》第 2 章：对于所有对象都通用的方法
- Oracle 官方文档：Access Modifiers、Packages、Final

---

## 八、代码清单

所有示例代码位置：
```
d:\project\java_project\src\My_Java_Lessons.Section7\No7_5\
```

运行测试：
```bash
# 编译所有文件
javac -d out/production/java_project src/My_Java_Lessons.Section7/No7_5/*.java

# 运行示例
java -cp out/production/java_project My_Java_Lessons.Section7.No7_5.SectionSeven_5_1
java -cp out/production/java_project My_Java_Lessons.Section7.No7_5.SectionSeven_5_2
java -cp out/production/java_project My_Java_Lessons.Section7.No7_5.SectionSeven_5_3
```

---

**📝 最后更新**：2026-04-18  
**✏️ 作者**：教学示例  
**📚 适用**：Java 初学者，第 7 章第 5 节学习总结
