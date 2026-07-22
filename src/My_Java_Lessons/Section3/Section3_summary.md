# My_Java_Lessons.Section3 流程控制 - 知识总结

## 📖 章节概述

本章介绍Java程序的三种基本结构：顺序结构、选择结构和循环结构。掌握条件语句（if、switch）、循环语句（while、do-while、for、foreach）以及跳转语句（break、continue）的使用。这些知识是Java编程的核心，为后续的数组、方法、面向对象编程等内容打下坚实的基础。

---

## 📚 章节结构

```
第三章 流程控制
├── 3.1 程序结构
│   ├── 顺序结构
│   ├── 选择结构（分支结构）
│   └── 循环结构
├── 3.2 条件语句
│   ├── if 语句
│   ├── if-else 语句
│   ├── if-else if-else 语句
│   └── switch 语句
├── 3.3 循环语句
│   ├── while 循环
│   ├── do-while 循环
│   ├── for 循环
│   ├── foreach 语句
│   └── 循环语句的嵌套
├── 3.4 跳转语句
│   ├── break 语句
│   ├── continue 语句
│   └── break 与 continue 的区别
├── 3.5 难点解答
│   ├── 语句后的执行体写法
│   └── Scanner 类的使用
├── 3.6 循环选择指南
└── 3.7 综合应用示例
    ├── 猜数字游戏
    ├── 密码验证系统
    └── 输出九九乘法表
```

---

## 3.1 程序结构

### 📌 核心概念

Java 程序有三种基本结构，它们是所有程序的基础。

### 🔑 知识点

| 结构 | 说明 | 特点 |
|------|------|------|
| **顺序结构** | 程序按照代码的先后顺序依次执行 | 最基本的程序结构 |
| **选择结构** | 根据条件选择执行不同的代码块 | 包括 if 语句和 switch 语句 |
| **循环结构** | 根据条件重复执行某段代码 | 包括 while、do-while、for 和 foreach 循环 |

---

## 3.2 条件语句

### 📌 核心概念

**条件语句** 根据条件的真假选择执行不同的代码块，实现程序的分支逻辑。

### 3.2.1 if 语句

**语法**：
```java
if (条件表达式) {
    // 条件为 true 时执行的代码
}
```

**特点**：当条件表达式为 true 时执行代码块，否则跳过

### 📝 示例代码

```java
int a = 5;
if (a < 10) {
    System.out.println("您输入的数字是" + a + "，该数小于 10");
}
```

### 3.2.2 if-else 语句

**语法**：
```java
if (条件表达式) {
    // 条件为 true 时执行的代码
} else {
    // 条件为 false 时执行的代码
}
```

**特点**：二选一执行

### 📝 示例代码

```java
int a = 15;
if (a < 10) {
    System.out.println("您输入的数小于 10");
} else {
    System.out.println("您输入的数大于 10");
}
```

### 3.2.3 if-else if-else 语句

**语法**：
```java
if (条件表达式 1) {
    // 条件 1 为 true 时执行的代码
} else if (条件表达式 2) {
    // 条件 2 为 true 时执行的代码
} else if (条件表达式 3) {
    // 条件 3 为 true 时执行的代码
} else {
    // 所有条件都为 false 时执行的代码
}
```

**特点**：多条件分支选择

### 📝 示例代码

```java
int a = 15;
if (a < 10) {
    System.out.println("您输入的数小于 10");
} else if (a < 20) {
    System.out.println("您输入的数大于 10 小于 20");
} else {
    System.out.println("您输入的数大于 20");
}
```

### 3.2.4 switch 语句

**语法**：
```java
switch (表达式) {
    case 值 1:
        // 代码块 1
        break;
    case 值 2:
        // 代码块 2
        break;
    // 可以有任意数量的 case 语句
    default:
        // 以上 case 都不匹配时执行的代码
        break;
}
```

**特点**：

| 特性 | 说明 |
|------|------|
| **表达式类型** | int、byte、short、char、枚举、String |
| **case 值** | 必须是常量，类型与表达式一致 |
| **break** | 终止 switch 语句，防止"穿透"现象 |
| **default** | 可选，当所有 case 都不匹配时执行 |
| **共用代码块** | 多个 case 可以共用同一段代码（不使用 break） |

**穿透现象**：如果 case 后面没有 break，程序会继续执行下一个 case 的代码，直到遇到 break 或 switch 结束

### 📝 示例代码

```java
int a = 10;
switch (a) {
    case 10:
        System.out.println("10");
        break;
    case 9:
        System.out.println("9");
        break;
    default:
        System.out.println("输入无效，请重新运行程序");
        break;
}
```

> 💡 **现代写法：switch 表达式（JDK 14+，JDK 25 推荐）**
>
> Java 14 引入了 **switch 表达式**，使用 `->` 箭头语法，无需 `break`，更简洁安全：
>
> ```java
> int a = 10;
>
> // 写法1：switch 表达式（可直接赋值）
> String result = switch (a) {
>     case 10 -> "10";
>     case 9  -> "9";
>     default -> "输入无效，请重新运行程序";
> };
> System.out.println(result);
>
> // 写法2：switch 语句（箭头语法，无需 break）
> switch (a) {
>     case 10 -> System.out.println("10");
>     case 9  -> System.out.println("9");
>     default -> System.out.println("输入无效，请重新运行程序");
> }
>
> // 写法3：多个值匹配（逗号分隔）
> String level = switch (a) {
>     case 10, 9 -> "优秀";
>     case 8, 7  -> "良好";
>     default    -> "一般";
> };
> ```
>
> **新旧对比**：
>
> | 特性 | 传统 switch 语句 | switch 表达式（JDK 14+） |
> |------|----------------|------------------------|
> | 语法 | `case 值:` + `break` | `case 值 ->` |
> | 穿透问题 | 容易遗漏 break 导致穿透 | 无穿透问题 |
> | 赋值 | 不能直接赋值 | 可直接赋值给变量 |
> | 多值匹配 | 需要穿透实现 | 逗号分隔 `case 1, 2, 3` |
> | 返回值 | 无 | 有 |

---

## 3.3 循环语句

### 📌 核心概念

**循环语句** 根据条件重复执行某段代码，是程序中最常用的控制结构之一。

### 3.3.1 while 循环

**语法**：
```java
while (条件表达式) {
    // 循环体
}
```

**执行流程**：先判断条件，条件为 true 时执行循环体，然后再次判断，直到条件为 false

**特点**：
- 先判断后执行
- 最少执行次数：0 次（如果初始条件为 false）

### 📝 示例代码

```java
int x = 1;
int sum = 0;
int z = 10;
while (x <= z) {
    sum = sum + x;
    x++;
}
System.out.println("1到" + z + "的和是：" + sum);
```

### 3.3.2 do-while 循环

**语法**：
```java
do {
    // 循环体
} while (条件表达式);
```

**执行流程**：先执行循环体，然后判断条件，条件为 true 时继续执行，直到条件为 false

**特点**：
- 先执行后判断
- 最少执行次数：1 次（无论条件是否为 true，至少执行一次）

### 📝 示例代码

```java
int x = 1;
int sum = 0;
int z = 10;
do {
    sum = sum + x;
    x++;
} while (x <= z);
System.out.println("1到" + z + "的和是：" + sum);
```

### 3.3.3 for 循环

**语法**：
```java
for (初始化表达式; 条件表达式; 更新表达式) {
    // 循环体
}
```

**执行流程**：
1. 执行初始化表达式（只执行一次）
2. 判断条件表达式
3. 如果条件为 true，执行循环体
4. 执行更新表达式
5. 重复步骤 2-4，直到条件为 false

**特点**：
- 适用于已知循环次数的情况
- 结构紧凑，循环变量管理方便

### 📝 示例代码

```java
for (int x = 1; x <= 100; x++) {
    System.out.println(x);
}
```

### 3.3.4 foreach 语句（增强型 for 循环）

**语法**：
```java
for (元素类型 元素变量 : 数组或集合) {
    // 循环体
}
```

**特点**：

| 特性 | 说明 |
|------|------|
| **用途** | 用于遍历数组或集合 |
| **优点** | 语法简洁，无需关心索引 |
| **限制** | 只能读取元素，不能修改元素 |

### 📝 示例代码

```java
int[] a = {1, 2, 3, 4, 5};
for (int z : a) {
    System.out.println(z);
}
```

### 3.3.5 循环语句的嵌套

**定义**：在一个循环体内嵌套另一个循环

**常见形式**：

| 形式 | 示例 |
|------|------|
| for 嵌套 for | 九九乘法表 |
| while 嵌套 while | 多层数据处理 |
| for 嵌套 while | 混合控制场景 |
| while 嵌套 for | 混合控制场景 |

### 📝 示例代码

```java
// for 循环嵌套 for 循环（九九乘法表）
for (int a = 1; a < 10; a++) {              // 外层循环控制行数
    for (int b = 1; b < a + 1; b++) {       // 内层循环控制列数
        System.out.print(b + "*" + a + "=" + a * b + "\t");
    }
    System.out.println();                    // 换行
}
```

**应用场景**：
- 打印九九乘法表
- 二维数组的遍历
- 图形打印（三角形、菱形等）
- 多层数据处理

---

## 3.4 跳转语句

### 📌 核心概念

**跳转语句** 用于控制程序的执行流程，可以跳出循环或跳过本次循环。

### 3.4.1 break 语句

**作用**：

| 场景 | 说明 |
|------|------|
| **switch 语句** | 终止 switch 语句 |
| **循环语句** | 完全终止循环，不再执行循环的任何部分 |
| **配合标签** | 跳出指定的循环 |

### 📝 示例代码

```java
// 在循环中使用
int count = 0;
while (count < 10) {
    int b = sc.nextInt();  // 玩家输入数字猜测
    
    if (a > b) {
        System.out.println("猜小了");
    } else if (a < b) {
        System.out.println("猜大了");
    } else {
        System.out.println("猜对了，玩家 a 输入的是：" + a);
        break;  // 猜中结果，跳出 while 循环
    }
    
    count++;  // 每轮猜测结束，记录次数 +1
}

// 配合标签使用
outer: for (int i = 0; i < 10; i++) {
    for (int j = 0; j < 10; j++) {
        if (某个条件) {
            break outer;  // 跳出外层循环
        }
    }
}
```

### 3.4.2 continue 语句

**作用**：跳过当前循环的剩余语句，直接进入下一次循环

### 📝 示例代码

```java
// 在循环中使用
for (int i = 0; i < 10; i++) {
    if (i % 2 == 0) {
        continue;  // 跳过偶数，继续下一次循环
    }
    System.out.println(i);  // 只输出奇数
}

// 配合标签使用
outer: for (int i = 0; i < 10; i++) {
    for (int j = 0; j < 10; j++) {
        if (某个条件) {
            continue outer;  // 跳过外层循环的本次迭代
        }
    }
}
```

### 3.4.3 break 与 continue 的区别

| 特性 | break | continue |
|------|-------|----------|
| **作用** | 完全终止循环 | 跳过本次循环，继续下一次 |
| **执行后** | 不再执行循环的任何部分 | 继续执行循环的下一次迭代 |
| **适用场景** | 找到目标、满足条件时退出 | 跳过不满足条件的情况 |

---

## 3.5 难点解答

### ❓ 语句后的执行体写法：大括号与分号

#### 大括号

**作用**：将多个语句组合成一个代码块

**特点**：
- 大括号内的所有语句作为一个整体执行
- 可以嵌套使用
- 在大括号内可以声明局部变量

### 📝 示例代码

```java
if (条件) {
    语句 1;
    语句 2;
    语句 3;
}
```

#### 分号

**作用**：表示单个语句的结束

**特点**：
- 当没有大括号时，if、else、while、for 等语句只控制紧随其后的第一条语句
- 分号单独出现表示空语句（空执行体）

### 📝 示例代码

```java
// 没有大括号时，只能有一条语句
if (条件)
    单条语句;

// 空语句
while (条件);  // 分号表示空执行体
```

#### 最佳实践

**建议**：无论执行体只有一条语句还是多条语句，都使用大括号

**原因**：
- 提高代码可读性
- 避免添加代码时出现逻辑错误
- 符合编码规范

### ❓ Scanner 类的使用

**作用**：获取用户输入

**导入**：
```java
import java.util.Scanner;
```

**常用方法**：

| 方法 | 说明 | 注意事项 |
|------|------|---------|
| `nextInt()` | 获取整数 | 不会读取换行符 |
| `nextDouble()` | 获取双精度浮点数 | - |
| `next()` | 获取字符串（不包含空格） | - |
| `nextLine()` | 获取整行字符串 | 注意换行符问题 |

### 📝 示例代码

```java
import java.util.Scanner;

Scanner sc = new Scanner(System.in);  // 创建扫描器对象
int a = sc.nextInt();                 // 获取整数输入
String str = sc.nextLine();           // 获取整行输入
sc.close();                           // 使用完毕后关闭扫描器
```

> 💡 **现代写法：try-with-resources（JDK 7+，JDK 25 推荐）**
>
> 使用 `try-with-resources` 语句可以自动关闭实现了 `AutoCloseable` 接口的资源，无需手动调用 `close()`：
>
> ```java
> import java.util.Scanner;
>
> // 推荐写法：自动关闭 Scanner
> try (Scanner sc = new Scanner(System.in)) {
>     int a = sc.nextInt();
>     String str = sc.nextLine();
> }  // 离开 try 块后自动调用 sc.close()
> ```
>
> **优点**：
> - 无需手动调用 `close()`，避免忘记关闭导致资源泄漏
> - 即使发生异常也能保证资源被关闭
> - 代码更简洁
>
> **注意**：对于 `System.in` 的 Scanner，关闭它也会关闭 `System.in`，后续无法再从控制台读取输入。在简单练习中手动 `close()` 或不关闭均可；在生产环境中推荐使用 `try-with-resources`。

**注意事项**：
- 使用完毕后应该关闭 Scanner 对象，释放资源
- `nextInt()` 等方法不会读取换行符，后续如果使用 `nextLine()` 需要注意
- 如果输入的类型不匹配，会抛出 `InputMismatchException` 异常

---

## 3.6 循环选择指南

### 🔑 如何选择合适的循环？

| 循环类型 | 适用场景 | 特点 |
|---------|---------|------|
| **while 循环** | 循环次数未知，需要根据条件动态判断 | 先判断后执行 |
| **do-while 循环** | 循环次数未知，需要至少执行一次 | 先执行后判断 |
| **for 循环** | 循环次数已知，需要精确控制循环变量 | 结构紧凑 |
| **foreach 循环** | 遍历数组或集合，只需要读取元素 | 语法简洁 |

---

## 3.7 综合应用示例

### 📝 示例 1：猜数字游戏

```java
import java.util.Scanner;

public class GuessNumber {
    public static void main(String[] args) {
        int targetNumber = 73;  // 目标数字
        int guess;
        int count = 0;
        Scanner sc = new Scanner(System.in);
        
        System.out.println("猜数字游戏开始！请输入 1-100 之间的数字：");
        
        while (count < 10) {
            System.out.print("第 " + (count + 1) + " 次猜测：");
            guess = sc.nextInt();
            count++;
            
            if (guess > targetNumber) {
                System.out.println("猜大了！");
            } else if (guess < targetNumber) {
                System.out.println("猜小了！");
            } else {
                System.out.println("恭喜你，猜对了！答案就是 " + targetNumber);
                break;
            }
        }
        
        if (count >= 10) {
            System.out.println("很遗憾，机会用完了。答案是 " + targetNumber);
        }
        
        sc.close();
    }
}
```

### 📝 示例 2：密码验证系统

```java
import java.util.Scanner;

public class PasswordCheck {
    public static void main(String[] args) {
        String correctPassword = "123456";
        String inputPassword;
        int count = 0;
        Scanner sc = new Scanner(System.in);
        
        do {
            System.out.print("请输入密码（剩余 " + (3 - count) + " 次机会）：");
            inputPassword = sc.nextLine();
            count++;
            
            if (!correctPassword.equals(inputPassword)) {
                System.out.println("密码错误！");
                
                if (count == 3) {
                    System.out.println("您已多次输入错误密码，账号已被锁定！");
                    break;
                }
            } else {
                System.out.println("密码正确，登录成功！");
                break;
            }
        } while (count < 3);
        
        sc.close();
    }
}
```

### 📝 示例 3：输出九九乘法表

```java
public class MultiplicationTable {
    public static void main(String[] args) {
        System.out.println("九九乘法表：");
        
        for (int i = 1; i <= 9; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + "×" + i + "=" + (i * j) + "\t");
            }
            System.out.println();
        }
    }
}
```

---

## 🎯 重点总结

### 必须掌握的知识点

| 知识点 | 重要程度 | 考试频率 | 实际应用 |
|--------|---------|---------|---------|
| if 语句 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| if-else 语句 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| switch 语句 | ⭐⭐⭐⭐ | 高 | 高 |
| while 循环 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| for 循环 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| do-while 循环 | ⭐⭐⭐⭐ | 中 | 高 |
| foreach 循环 | ⭐⭐⭐⭐ | 高 | 高 |
| break 语句 | ⭐⭐⭐⭐ | 高 | 高 |
| continue 语句 | ⭐⭐⭐⭐ | 高 | 高 |
| 循环嵌套 | ⭐⭐⭐⭐⭐ | 高 | 高 |

### 常见面试题

1. **if-else 和 switch 的区别是什么？各自适用什么场景？**
2. **while 循环和 do-while 循环的区别是什么？**
3. **for 循环和 foreach 循环的区别是什么？**
4. **break 和 continue 的区别是什么？**
5. **什么是 switch 的穿透现象？如何避免？**

### 易错点提醒

1. ❌ switch 语句中忘记添加 break 导致穿透
2. ❌ while 循环条件永远为 true 导致死循环
3. ❌ for 循环更新表达式遗漏导致死循环
4. ❌ 混淆 break 和 continue 的作用
5. ❌ 嵌套循环中 break 只能跳出一层循环
6. ❌ 使用 Scanner 后忘记关闭资源

---

## 📖 学习建议

### 学习顺序

1. **理解三种基本结构** → 顺序、选择、循环是程序设计的基石
2. **掌握条件语句** → 熟练使用 if 和 switch 进行条件判断
3. **熟悉循环语句** → 理解 while、do-while、for 的区别和使用场景
4. **注意跳转语句** → 理解 break 和 continue 的作用和区别
5. **多做练习** → 通过实际问题练习流程控制的使用
6. **理解嵌套结构** → 掌握循环嵌套的逻辑和执行流程
7. **规范代码风格** → 始终使用大括号，提高代码可读性

### 实践建议

1. ✅ 编写猜数字游戏练习循环和条件判断
2. ✅ 实现九九乘法表练习嵌套循环
3. ✅ 使用 switch 实现简单的菜单系统
4. ✅ 练习 break 和 continue 的不同用法
5. ✅ 尝试使用 foreach 遍历数组

### 调试技巧

1. 使用断点观察循环变量的变化
2. 打印循环次数，防止死循环
3. 使用 IDE 的调试工具查看执行流程
4. 检查条件表达式的逻辑是否正确

---

## 📚 扩展阅读

### 相关知识点

- 递归
- 异常处理
- Lambda 表达式
- Stream API
- 设计模式中的策略模式

### 推荐资源

- 《Java核心技术》第3章
- 《Head First Java》第5章
- Oracle官方文档：控制流语句
- Java语言规范：语句和控制流

---

## 📁 代码清单

示例代码位置：
```
d:\project\java_project\src\My_Java_Lessons.Section3\
```

知识点总结文档：
```
Section3_summary.md ✅
```

---

**📝 最后更新**：2026-04-19  
**✏️ 作者**：教学示例  
**📚 适用**：Java初学者，第三章完整总结  
**🎓 目标**：掌握Java流程控制，熟练使用条件和循环语句
