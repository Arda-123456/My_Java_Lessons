# Section 24.5 知识点总结 - Lambda中的变量作用域

## 📚 目录结构

```
No24_5/
└── VariableScopeDemo.java    # 变量作用域综合演示
```

---

## 一、effectively final（有效最终）

### 1.1 规则

Lambda 只能捕获 **effectively final** 的局部变量 —— 变量初始化后不再被修改。

```java
// ✅ 正确：变量初始化后不再修改
String msg = "hello";
Runnable r = () -> System.out.println(msg);

// ❌ 错误：变量被修改了
int x = 0;
Runnable r = () -> System.out.println(x);  // 编译错误！
x = 1;  // 修改了 x

// ❌ 错误：Lambda内修改
int x = 0;
Runnable r = () -> x++;  // 编译错误！
```

### 1.2 为什么有这个限制？

Lambda被调用的时机可能晚于方法栈帧销毁，捕获的变量实际上被**复制**进Lambda对象的字段。如果允许修改，会出现不一致。

### 1.3 常见错误及解决

| 错误场景 | 错误代码 | 解决方案 |
|---------|---------|---------|
| Lambda外修改变量 | `int x=0; r=()->sout(x); x=1;` | 确保变量不修改 |
| Lambda内修改变量 | `Runnable r = () -> x++;` | 用成员变量或AtomicInteger |
| 循环变量 | `for(int i=0;...){ r=()->sout(i); }` | `final int temp = i;` |

### 1.4 哪些是 effectively final？

| 变量类型 | 是否 effectively final | 说明 |
|---------|----------------------|------|
| 方法参数 | ✅ 默认是 | 不重新赋值即可 |
| 初始化后不修改的局部变量 | ✅ | 最典型 |
| 显式 `final` 变量 | ✅ | 当然可以 |
| try-with-resources 变量 | ✅ | 隐式 final |
| 循环中重新赋值的变量 | ❌ | 每次循环值都变 |

---

## 二、成员变量与静态变量

与局部变量不同，成员变量和静态变量不受限制：

```java
public class MyClass {
    private int count = 0;          // 成员变量
    private static int total = 0;   // 静态变量

    public void demo() {
        Consumer<String> c = s -> {
            count++;    // ✅ 可以修改成员变量
            total++;    // ✅ 可以修改静态变量
        };
    }
}
```

### 变量捕获规则对比

| 变量类型 | 能否在Lambda中修改 | 原因 |
|---------|------------------|------|
| 局部变量 | ❌ | 存于栈，被复制到Lambda字段 |
| 成员变量 | ✅ | 存于堆，Lambda持有this引用 |
| 静态变量 | ✅ | 存于方法区，全局可访问 |

---

## 三、this关键字的指向

### 3.1 核心区别

| 特性 | Lambda | 匿名内部类 |
|------|--------|----------|
| **this 指向** | **外部类实例** | **匿名类自身** |
| 访问外部类成员 | 直接 `this.field` | `OuterClass.this.field` |
| getClass() | 外部类 | `$1` / `$2` 等匿名类 |

### 3.2 代码对比

```java
// Lambda
Runnable lambdaRunnable = () -> {
    System.out.println(this.getClass());  // 外部类！
};

// 匿名内部类
Runnable anonymousRunnable = new Runnable() {
    @Override
    public void run() {
        System.out.println(this.getClass());  // 匿名类 $1！
        System.out.println(Outer.this.field); // 需要 Outer.this 访问外部成员
    }
};
```

---

## 四、重点总结

| 知识点 | 重要程度 | 说明 |
|--------|---------|------|
| effectively final | ⭐⭐⭐⭐⭐ | 局部变量捕获的核心规则 |
| 成员变量读写 | ⭐⭐⭐⭐ | 不受限制 |
| this 指向 | ⭐⭐⭐⭐⭐ | Lambda vs 匿名内部类的关键区别 |

### 易错点

1. ❌ 在Lambda中修改局部变量
2. ❌ Lambda外修改已被Lambda捕获的局部变量
3. ❌ 循环中直接捕获循环变量
4. ❌ 认为Lambda的this指向自身（实际指向外部类）

---

**📝 最后更新**：2026-05-31  
**✏️ 作者**：教学示例  
**📚 适用**：Java 初学者，第 24 章第 5 节学习总结
