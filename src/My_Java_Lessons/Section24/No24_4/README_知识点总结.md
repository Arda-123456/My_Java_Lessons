# Section 24.4 知识点总结 - 方法引用

## 📚 目录结构

```
No24_4/
└── MethodReferenceDemo.java    # 方法引用综合演示
```

---

## 一、方法引用的四种形式

### 总览

| 形式 | 语法 | 等价Lambda | 说明 |
|------|------|-----------|------|
| 1. 静态方法引用 | `ClassName::staticMethod` | `(args) → ClassName.method(args)` | 最常用 |
| 2. 特定对象实例方法引用 | `instance::method` | `(args) → instance.method(args)` | 绑定特定对象 |
| 3. 类的实例方法引用 | `ClassName::instMethod` | `(obj, args) → obj.method(args)` | 第一个参数是接收者 |
| 4. 构造方法引用 | `ClassName::new` | `(args) → new ClassName(args)` | 工厂模式 |

### 形式1：静态方法引用

```java
// Lambda
Function<String, Integer> f1 = s -> Integer.parseInt(s);

// 方法引用
Function<String, Integer> f2 = Integer::parseInt;

// 更多例子
Math::max               // (a,b) -> Math.max(a,b)
System.out::println     // x -> System.out.println(x)
StringUtils::reverse    // s -> StringUtils.reverse(s)
```

### 形式2：特定对象的实例方法引用

```java
StringBuilder sb = new StringBuilder();
Consumer<String> c = sb::append;  // s -> sb.append(s)

String prefix = "Hello, ";
Function<String, String> f = prefix::concat;  // s -> prefix.concat(s)
```

### 形式3：类的实例方法引用（重点！）

**关键规则：第一个参数成为方法调用的接收者（this）。**

```java
// 单参数：第一个参数就是接收者
Function<String, Integer> f = String::length;  // s -> s.length()
        //  ^接收者    ^实例方法

// 双参数：第一个参数是接收者，第二个是方法参数
BinaryOperator<Integer> b = Integer::compareTo;  // (a,b) -> a.compareTo(b)
Comparator<String> c = String::compareTo;        // (a,b) -> a.compareTo(b)

// Stream中提取字段
users.stream().map(User::getName)  // user -> user.getName()
```

### 形式4：构造方法引用

```java
// 无参构造
Supplier<User> s = User::new;              // () -> new User()

// 单参构造
Function<String, User> f = User::new;      // name -> new User(name)

// 双参构造
BiFunction<String, Integer, User> bf = User::new;  // (name,age) -> new User(name,age)

// 数组构造
Function<Integer, String[]> arr = String[]::new;   // n -> new String[n]
```

---

## 二、Lambda与方法的等价转换

### 转换规则

| 方法引用 | Lambda | 转换方式 |
|---------|--------|---------|
| `Integer::parseInt` | `s → Integer.parseInt(s)` | 参数直接传入静态方法 |
| `sb::append` | `s → sb.append(s)` | 参数传入对象的实例方法 |
| `String::length` | `s → s.length()` | **第一个参数**作为接收者 |
| `String::compareTo` | `(a,b) → a.compareTo(b)` | **第一个参数**是接收者，其余是方法参数 |
| `User::new` | `name → new User(name)` | 参数传入构造方法 |

---

## 三、Lambda vs 方法引用的选择

### 使用方法引用的场景

```java
// ✅ 简单方法调用
list.forEach(System.out::println);
list.stream().map(String::toUpperCase);
list.sort(String::compareTo);
list.stream().map(User::new);
```

### 使用Lambda的场景

```java
// ✅ 需要额外逻辑
x -> { log(x); return x.toUpperCase(); }

// ✅ 参数顺序需调整
(a, b) -> someMethod(b, a)

// ✅ 需要捕获外部变量
x -> prefix + x.toUpperCase()
```

### 选择原则

| 场景 | 推荐 |
|------|------|
| Lambda体只有一行方法调用 | **方法引用** ✅ |
| 需要额外参数处理/逻辑 | **Lambda** ✅ |
| Lambda体超过3行 | 提取为命名方法 + **方法引用** ✅ |

---

## 四、重点总结

| 知识点 | 重要程度 | 说明 |
|--------|---------|------|
| 静态方法引用 | ⭐⭐⭐⭐⭐ | `Class::staticMethod` |
| 类的实例方法引用 | ⭐⭐⭐⭐⭐ | 最容易混淆，重点理解 |
| 构造方法引用 | ⭐⭐⭐⭐ | `Class::new` |
| 方法引用 vs Lambda选择 | ⭐⭐⭐⭐ | 简洁优先 |

### 易错点

1. ❌ 混淆形式3（类的实例方法引用）和形式1（静态方法引用）
2. ❌ `String::length` 是实例方法引用，不是静态方法引用
3. ❌ 认为方法引用比Lambda性能更好（实际等价）
4. ❌ Lambda体有复杂逻辑时仍强行用方法引用

### 常见面试题

1. **Java中有哪几种方法引用？**
2. **方法引用和Lambda表达式的关系？**
3. **`String::length` 是哪种方法引用？**

---

**📝 最后更新**：2026-05-31  
**✏️ 作者**：教学示例  
**📚 适用**：Java 初学者，第 24 章第 4 节学习总结
