# My_Java_Lessons.Section5 字符串 - 知识总结

## 📖 章节概述

本章介绍Java字符串的相关知识，包括String类的声明、创建、连接、信息提取和各种操作方法，以及StringBuffer可变字符串类的使用。字符串是Java编程中最常用的数据类型之一，熟练掌握字符串操作对于后续的学习和实际开发都至关重要。

---

## ⚠️ 字符串编程重要规范

> **在开始学习字符串之前，必须先了解以下核心规范。** 字符串是初学者踩坑最多的章节之一，违反这些规范是导致 Bug 的最常见原因。

### 1. == 与 equals() 的区别

字符串比较是 Java 初学者最常犯的错误。`==` 比较的是**引用地址**（是否同一个对象），`equals()` 比较的是**内容值**（是否相等）。

**规范要求**：

```java
String a = "hello";
String b = "hello";
String c = new String("hello");

// ❌ 错误做法：用 == 比较字符串内容
if (a == c) { ... }        // false！a 和 c 是不同的对象

// ✅ 正确做法：用 equals() 比较字符串内容
if (a.equals(c)) { ... }   // true！内容相同

// ⚠️ 字面量之间的 == 可能返回 true（字符串池复用）
if (a == b) { ... }        // true！但这只是巧合，不要依赖它
```

**字符串池（String Pool）原理**：

| 创建方式 | 存储位置 | == 比较结果 |
|----------|----------|----------------|
| `String s = "abc"` | 字符串池 | 相同内容的字面量复用同一对象 |
| `String s = new String("abc")` | 堆内存 | 每次都创建新对象，== 不相等 |

> **记忆口诀**：“字符串比较用 equals，永远不要用 ==”

### 2. 字符串的不可变性

String 对象一旦创建就**不可修改**，任何看似修改的操作（如 `concat()`、`replace()`、`toUpperCase()`）都会返回一个**新的 String 对象**，原对象不变。

```java
String s = "hello";
s.toUpperCase();              // 返回新字符串 "HELLO"，但 s 仍然是 "hello"
System.out.println(s);         // 输出 "hello"（不是 "HELLO"！）

// ✅ 正确做法：接收返回值
s = s.toUpperCase();           // 现在 s 才是 "HELLO"
```

### 3. 字符串拼接的性能

| 拼接方式 | 底层实现 | 适用场景 |
|----------|----------|----------|
| `+` 运算符 | 编译时优化为 StringBuilder | 少量拼接（编译器优化） |
| `StringBuilder` | 可变字符序列，非线程安全 | 大量拼接（推荐，性能最好） |
| `StringBuffer` | 可变字符序列，线程安全 | 多线程大量拼接（性能略低于 StringBuilder） |

```java
// ❌ 错误做法：在循环中用 + 拼接（每次创建新对象，性能差）
String result = "";
for (int i = 0; i < 1000; i++) {
    result += i;    // 每次循环都创建新的 String 对象！
}

// ✅ 正确做法：使用 StringBuilder
StringBuilder sb = new StringBuilder();
for (int i = 0; i < 1000; i++) {
    sb.append(i);   // 在原对象上追加，不创建新对象
}
String result = sb.toString();
```

### 4. 其他重要规范

| 规范 | 说明 | 违反后果 |
|------|------|----------|
| `equals()` 前检查 null | `str != null && str.equals("abc")` 或 `"abc".equals(str)` | NullPointerException |
| `split()` 参数是正则 | 特殊字符需转义：`split("\\.")` | 分割结果不符合预期 |
| `substring()` 索引从0开始 | `substring(0, 3)` 取前3个字符 | IndexOutOfBoundsException |
| 不要用 `== ""` 判断空串 | 应使用 `isEmpty()` 或 `isBlank()` | 逻辑错误 |

---

## 📚 章节结构

```
第五章 字符串
├── 5.1 String 类
│   ├── 字符串概述
│   ├── 声明字符串
│   └── 创建字符串
├── 5.2 字符串的连接
│   ├── 连接字符串
│   └── 连接其他数据类型
├── 5.3 提取字符串信息
│   ├── 获取字符串长度
│   ├── 获取指定位置的字符
│   ├── 获取子字符串的索引位置
│   ├── 判断字符串的首尾内容
│   ├── 获取字符数组
│   └── 判断子字符串是否存在
├── 5.4 字符串的操作
│   ├── 截取字符串
│   ├── 字符串替换
│   ├── 字符串分割
│   ├── 大小写转换
│   ├── 去除空白内容
│   └── 比较字符串是否相等
├── 5.5 可变字符串 StringBuffer 类
│   ├── StringBuffer 类概述
│   ├── 创建 StringBuffer 对象
│   ├── StringBuffer 的常用方法
│   └── StringBuffer 类似 String 的方法
└── 5.6 难点解答
    ├── 字符串与 String 类
    ├── 堆和栈的概念
    ├── String 与 StringBuffer 的区别
    └── 字符串创建的内存模型
```

---

## 5.1 String 类

### 📌 核心概念

**字符串** 是常量，可以显示任何文字信息。String类是Java中用于处理字符串的核心类。

### 5.1.1 字符串概述

| 特性 | 说明 |
|------|------|
| **定义** | 字符串是常量，可以显示任何文字信息 |
| **不可变性** | 字符串的值在创建之后不能更改 |
| **表示方式** | 字符：单引号 `'a'`；字符串：双引号 `"abc"` |

### 5.1.2 声明字符串

**语法**：
```java
String 变量名;
```

### 📝 示例代码

```java
String a;           // 声明一个字符串变量
String b, c;        // 声明多个字符串变量
```

### 5.1.3 创建字符串

#### 方式 1：引用字符串常量

**语法**：
```java
String 变量名 = "字符串内容";
```

### 📝 示例代码

```java
String name = "王先生";
String minnong = "锄禾日当午，汗滴禾下土。谁知盘中餐，粒粒皆辛苦";

String a;
a = "红小姐";

String b, c;
b = "橙小姐";
c = "黄小姐";
```

#### 方式 2：利用构造方法实例化

**语法**：
```java
String 变量名 = new String(参数);
```

### 📝 示例代码

```java
// 使用字符串字面量实例化
String d = new String("绿小姐");

// 使用已有字符串变量实例化
String e = new String(d);
String e1 = e;  // 等效写法（直接使用引用）
```

#### 方式 3：利用字符数组实例化

**语法**：
```java
String 变量名 = new String(字符数组);
```

### 📝 示例代码

```java
char[] charArray1 = {'t', 'i', 'm', 'e'};
String f = new String(charArray1);  // 结果为"time"
```

#### 方式 4：提取字符数组的一部分创建字符串

**语法**：
```java
String 变量名 = new String(字符数组, offset, count);
```

| 参数 | 说明 |
|------|------|
| `offset` | 起始索引位置 |
| `count` | 提取的字符个数 |

### 📝 示例代码

```java
char[] charArray2 = {'零', '壹', '贰', '叁', '肆', '伍', '陆', '柒', '捌', '玖', '拾'};
String g = new String(charArray2, 2, 3);  // 从索引 2 开始提取 3 个字符，结果为"贰叁肆"
```

---

## 5.2 字符串的连接

### 📌 核心概念

字符串连接是将多个字符串合并为一个字符串的操作。

### 5.2.1 连接字符串

#### 使用 + 运算符连接

**语法**：
```java
字符串1 + 字符串2
```

### 📝 示例代码

```java
String a = "我叫王先生";
String b = "刚满十八岁";
String c = a + "，" + b;  // 结果为"我叫王先生，刚满十八岁"

String d = "家住在屎坑";
String e = "我来做个自我介绍：";
e += c;  // 复合赋值运算符，相当于 e = e + c
```

⚠️ **注意**：字符串换行需通过加号"+"连接

```java
System.out.println("I like " +
           "Java");
```

> 💡 **现代写法：文本块 Text Blocks（JDK 15+，JDK 25 推荐）**
>
> Java 15 引入了**文本块**（Text Blocks），使用三个双引号 `"""` 包裹，可以方便地编写多行字符串，无需手动拼接 `+` 和 `\n`：
>
> ```java
> // 旧写法：+ 拼接，容易出错
> String json = "{\n" +
>               "  \"name\": \"张三\",\n" +
>               "  \"age\": 18\n" +
>               "}";
>
> // 新写法：文本块，清晰直观
> String json = """
>         {
>           "name": "张三",
>           "age": 18
>         }
>         """;
>
> // SQL 示例
> String sql = """
>         SELECT id, name, age
>         FROM students
>         WHERE age > 18
>         ORDER BY name
>         """;
> ```
>
> **文本块特点**：
> - 以 `"""` 开始，后面换行
> - 以 `"""` 结束
> - 自动处理缩进（以结束 `"""` 的位置为基准去除公共前导空格）
> - 无需转义双引号（除了连续三个双引号的情况）
> - 保留字符串内的换行符
>
> **新旧对比**：
>
> | 特性 | + 拼接 | 文本块 |
> |------|--------|--------|
> | 多行字符串 | 需要 `\n` + `+` | 直接换行 |
> | 双引号转义 | 需要 `\"` | 不需要 |
> | 可读性 | 差 | 好 |
> | 缩进处理 | 手动 | 自动 |

#### 使用 concat() 方法连接

**语法**：
```java
str1.concat(str2);
```

### 📝 示例代码

```java
String f = "a,b,c,d,e,f,g,";
String g = "h,i,j,k,l,m,n,";
System.out.println(f.concat(g));  // 结果为"a,b,c,d,e,f,g,h,i,j,k,l,m,n,"
System.out.println(f + g.concat("o,p,q,r,s,t,u,v,w,x,y,z"));
```

**特点**：
- concat() 是 String 类的方法
- 方法与对象紧密相关，必须通过对象调用
- 可以连续调用多个 concat()

### 5.2.2 连接其他数据类型

#### 自动类型转换

**规则**：当字符串与任何其他数据类型使用 + 连接时，其他类型会自动转换为字符串

### 📝 示例代码

```java
byte b1 = 1;
short s1 = 1;
int i1 = 1;
long l1 = 1L;
float f1 = 12.3f;
double d1 = 12.34;
char ch1 = 'a';
boolean bl1 = true;
boolean bl2 = false;

System.out.println("大杂烩：" + b1 + " " + s1 + " " + i1 + " " + l1 + " " + f1 + " " + d1 + " " + bl1 + " " + bl2 + " " + ch1);
// 所有数据类型都自动转换成字符串输出
```

> 💡 **现代写法：字符串格式化（JDK 25 推荐）**
>
> 当需要将多个变量嵌入字符串时，使用 `+` 拼接容易出错且可读性差。Java 提供了更优雅的格式化方式：
>
> ```java
> String name = "张三";
> int age = 18;
> double score = 95.5;
>
> // 旧写法：+ 拼接，可读性差
> String info = "姓名：" + name + "，年龄：" + age + "，成绩：" + score;
>
> // 写法1：String.format()（JDK 5+）
> String info = String.format("姓名：%s，年龄：%d，成绩：%.1f", name, age, score);
>
> // 写法2：formatted() 实例方法（JDK 15+，更直观）
> String info = "姓名：%s，年龄：%d，成绩：%.1f".formatted(name, age, score);
> ```
>
> **常用格式说明符**：
>
> | 说明符 | 类型 | 示例 | 输出 |
> |--------|------|------|------|
> | `%s` | 字符串 | `"%s".formatted("张三")` | 张三 |
> | `%d` | 整数 | `"%d".formatted(18)` | 18 |
> | `%f` | 浮点数 | `"%f".formatted(3.14)` | 3.140000 |
> | `%.2f` | 保留2位小数 | `"%.2f".formatted(3.14)` | 3.14 |
> | `%n` | 换行符 | 平台无关的换行 | - |
>
> **使用建议**：当拼接的变量较多或需要控制数字格式时，推荐使用 `formatted()` 代替 `+` 拼接。

#### 使用圆括号改变运算优先级

**注意**：当需要数值运算时，使用圆括号确保先进行数值计算

### 📝 示例代码

```java
System.out.println("通过圆括号改变运算优先级：" + (b1 + s1 + i1 + l1 + f1 + d1));
// 先计算数值和，再转换为字符串
```

---

## 5.3 提取字符串信息

### 📌 核心概念

String类提供了丰富的方法来提取字符串的各种信息。

### 5.3.1 获取字符串长度

**方法**：`length()`

**语法**：
```java
str.length();
```

**返回值**：int 类型，表示字符串的字符个数

### 📝 示例代码

```java
String demo1 = "A B C D E F G H I J K L M N O P Q R S T U V W X Y Z";
String demo2 = "0123456789";
String demo3 = "红橙黄绿蓝靛紫";

int l1 = demo1.length();  // 51（包含空格）
int l2 = demo2.length();  // 10
int l3 = demo3.length();  // 7
```

### 5.3.2 获取指定位置的字符

**方法**：`charAt()`

**语法**：
```java
str.charAt(index);
```

| 参数 | 说明 |
|------|------|
| `index` | 要获取的索引位置（从 0 开始） |

**返回值**：char 类型，指定位置的字符

### 📝 示例代码

```java
char c1 = demo1.charAt(0);  // 'A'
char c2 = demo2.charAt(1);  // '1'
char c3 = demo3.charAt(2);  // '黄'
```

### 5.3.3 获取子字符串的索引位置

#### indexOf() 方法（正向查找）

**语法**：
```java
str.indexOf(sub)              // 查找子字符串首次出现的位置
str.indexOf(sub, fromIndex)   // 从指定位置开始查找
```

| 参数 | 说明 |
|------|------|
| `sub` | 要搜索的内容（字符或字符串） |
| `fromIndex` | 从指定的索引位置开始往后查询 |

**返回值**：

| 情况 | 返回值 |
|------|--------|
| 找到 | 返回首次出现的索引值 |
| 未找到 | 返回 -1 |

### 📝 示例代码

```java
int sub1 = demo1.indexOf('e');           // 查找字符，返回 21
int sub2 = demo2.indexOf("567");         // 查找字符串，返回 5
int sub3 = demo3.indexOf('黑', 1);       // 从索引 1 开始查找，返回 -1（未找到）
```

#### lastIndexOf() 方法（反向查找）

**语法**：
```java
str.lastIndexOf(sub)              // 查找子字符串最后一次出现的位置
str.lastIndexOf(sub, fromIndex)   // 从指定位置开始往前查找
```

**返回值**：最后一次出现的索引值，未找到返回 -1

### 📝 示例代码

```java
int sub4 = demo1.lastIndexOf('e');       // 查找最后一次出现的位置
int sub5 = demo2.lastIndexOf('3');       // 返回 3
int sub6 = demo3.lastIndexOf('白', 3);   // 从索引 3 开始往前查找
```

### 5.3.4 判断字符串的首尾内容

#### startsWith() 方法

**语法**：
```java
str.startsWith(prefix);
```

| 参数 | 说明 |
|------|------|
| `prefix` | 作为前缀的字符串 |

**返回值**：boolean 类型

| 情况 | 返回值 |
|------|--------|
| 字符串以指定内容开始 | true |
| 字符串不以指定内容开始 | false |

### 📝 示例代码

```java
boolean st1 = demo1.startsWith("A");     // true
boolean st2 = demo1.startsWith("Z");     // false
```

#### endsWith() 方法

**语法**：
```java
str.endsWith(suffix);
```

| 参数 | 说明 |
|------|------|
| `suffix` | 指定后缀的字符串 |

**返回值**：boolean 类型

| 情况 | 返回值 |
|------|--------|
| 字符串以指定内容结束 | true |
| 字符串不以指定内容结束 | false |

### 📝 示例代码

```java
boolean ed1 = demo1.endsWith("Z");       // true
boolean ed2 = demo1.endsWith("A");       // false
```

### 5.3.5 获取字符数组

**方法**：`toCharArray()`

**语法**：
```java
str.toCharArray();
```

**返回值**：char 类型数组，包含字符串的所有字符

### 📝 示例代码

```java
char[] chars1 = demo1.toCharArray();
char[] chars2 = demo2.toCharArray();
char[] chars3 = demo3.toCharArray();

// 使用 foreach 循环遍历字符数组
for (char c : chars1) {
    System.out.print(c + " ");
}
```

### 5.3.6 判断子字符串是否存在

**方法**：`contains()`

**语法**：
```java
str.contains(string);
```

| 参数 | 说明 |
|------|------|
| `string` | 查询的子字符串 |

**返回值**：boolean 类型

| 情况 | 返回值 |
|------|--------|
| 包含指定的子字符串 | true |
| 不包含指定的子字符串 | false |

### 📝 示例代码

```java
boolean cond1 = demo1.contains("ABC");   // true
boolean cond2 = demo2.contains("?");     // false
```

**替代方法**：使用 `indexOf()` 方法
- 若存在：返回索引位置
- 若不存在：返回 -1

---

## 5.4 字符串的操作

### 📌 核心概念

String类提供了丰富的方法来操作字符串，包括截取、替换、分割、大小写转换等。

### 5.4.1 截取字符串

**方法**：`substring()`

**语法**：
```java
str.substring(beginIndex)                  // 从起始索引截取到字符串末尾
str.substring(beginIndex, endIndex)        // 从起始索引截取到结束索引（不包含 endIndex）
```

| 参数 | 说明 |
|------|------|
| `beginIndex` | 起始索引（包含） |
| `endIndex` | 结束索引（不包含） |

**返回值**：截取后的新字符串

### 📝 示例代码

```java
String demo1 = "202505201314";
String year = demo1.substring(0, 4);      // "2025"
String month = demo1.substring(4, 6);     // "05"
String day = demo1.substring(6, 8);       // "20"
String time = demo1.substring(8);         // "1314"（从索引 8 到末尾）
```

### 5.4.2 字符串替换

#### replace() 方法

**语法**：
```java
str.replace(oldStr, newStr);
```

| 参数 | 说明 |
|------|------|
| `oldStr` | 将要被替换的字符序列（旧） |
| `newStr` | 替换后的字符序列（新） |

**返回值**：替换后的新字符串

### 📝 示例代码

```java
String rep1 = demo1.replace("2025", "2026");  // "202605201314"
```

#### replaceAll() 方法

**语法**：
```java
str.replaceAll(regex, newStr);
```

| 参数 | 说明 |
|------|------|
| `regex` | 正则表达式 |
| `newStr` | 替换后的字符序列 |

**特点**：支持正则表达式，替换所有匹配项

### 📝 示例代码

```java
String rep2 = demo1.replaceAll("\\d", "?");  // "????????????"（所有数字替换为?）
```

#### replaceFirst() 方法

**语法**：
```java
str.replaceFirst(regex, newStr);
```

**特点**：只替换第一次匹配的项

### 📝 示例代码

```java
String rep3 = demo1.replaceFirst("2", "1");  // "102505201314"（只替换第一个 2）
```

### 5.4.3 字符串分割

**方法**：`split()`

**语法**：
```java
str.split(regex)              // 使用分隔符分割
str.split(regex, limit)       // 使用 limit 限制分割的份数
```

| 参数 | 说明 |
|------|------|
| `regex` | 分隔符表达式（支持正则表达式） |

**返回值**：字符串数组

### 📝 示例代码

```java
String demo2 = "baidu.com;bilibili.com;douyin.com;taobao.com;ctrip.com";
String[] spl1 = demo2.split(";");  // 使用分号分割

// 遍历分割后的数组
for (int i = 0; i < spl1.length; i++) {
    System.out.println("索引第" + i + "的元素是：" + spl1[i]);
}
```

### 5.4.4 大小写转换

#### toLowerCase() 方法

**语法**：
```java
str.toLowerCase();
```

**功能**：将字符串中的所有字符转换为小写

**返回值**：转换后的小写字符串

### 📝 示例代码

```java
String demo3 = "A b C d E f G h I j K l M n O p Q r S t U v W x Y z";
String tlc = demo3.toLowerCase();  // "a b c d e f g h i j k l m n o p q r s t u v w x y z"
```

#### toUpperCase() 方法

**语法**：
```java
str.toUpperCase();
```

**功能**：将字符串中的所有字符转换为大写

**返回值**：转换后的大写字符串

### 📝 示例代码

```java
String tuc = demo3.toUpperCase();  // "A B C D E F G H I J K L M N O P Q R S T U V W X Y Z"
```

**特点**：
- 若字符串中没有应该被转换的字符，则将原字符串返回
- 转换后的新字符串长度与原字符串相同

### 5.4.5 去除空白内容

**方法**：`trim()`

**语法**：
```java
str.trim();
```

**功能**：删除字符串首尾处的空格

**返回值**：去除首尾空格后的新字符串

### 📝 示例代码

```java
String demo4 = "  ???  ";
System.out.println("原字符串：" + demo4);           // "  ???  "
System.out.println("删除首尾的空格：" + demo4.trim()); // "???"
```

### 5.4.6 比较字符串是否相等

#### equals() 方法

**语法**：
```java
str1.equals(str2);
```

**功能**：比较两个字符串的内容是否相等

**返回值**：boolean 类型

| 情况 | 返回值 |
|------|--------|
| 内容相等 | true |
| 内容不相等 | false |

⚠️ **注意**：当且仅当字符串不为 null 且内容相同时结果才为 true

### 📝 示例代码

```java
String b = "Hello World!";
String c = new String("Hello World!");
String d = b;
String e = c;
String f = new String(b);

System.out.println(b.equals(c));  // true（内容相同）
System.out.println(b.equals(d));  // true（同一对象的引用）
System.out.println(c.equals(e));  // true（内容相同）
```

#### == 运算符

**功能**：比较两个字符串对象的内存地址

**特点**：

| 特性 | 说明 |
|------|------|
| 比较内容 | 对象的引用（内存地址） |
| 结果 | 地址不同的对象比较结果必然不同 |

### 📝 示例代码

```java
System.out.println(b == c);  // false（不同的对象，地址不同）
System.out.println(b == d);  // true（指向同一匿名对象）
System.out.println(c == e);  // true（同一对象）
System.out.println(b == f);  // false（创建了新对象，地址不同）
```

#### equals() 与 == 的区别

| 比较方式 | 比较内容 | 返回值说明 |
|---------|---------|-----------|
| **equals()** | 字符串的内容（字面值） | 只要内容相同就返回 true |
| **==** | 对象的内存地址 | 只有指向同一对象才返回 true |

**内存原理**：
- **引用字符串**：创建时字符串常量存放在常量区，JVM 在堆中创建匿名对象，变量指向该对象
- **创建字符串对象**：每次 new 都会在堆中创建新对象

#### equalsIgnoreCase() 方法

**语法**：
```java
str1.equalsIgnoreCase(str2);
```

**功能**：忽略大小写比较字符串是否相等

**返回值**：boolean 类型

### 📝 示例代码

```java
String demo5 = "ABC";
String demo6 = "abc";
System.out.println(demo5.equalsIgnoreCase(demo6));  // true
```

#### 空值判断

⚠️ **注意**：使用 equals() 方法前要确保字符串不为 null

### 📝 示例代码

```java
String a = null;
String b = "Hello World!";

System.out.println(a == b);  // false（空值判断）

try {
    System.out.println(a.equals(b));  // 抛出空指针异常
} catch (Exception ex) {
    System.out.println("空指针异常：java.lang.NullPointerException");
}
```

---

## 5.5 可变字符串 StringBuffer 类

### 📌 核心概念

**StringBuffer** 是线程安全的可变字符串序列，适用于频繁修改字符串的场景。

> 💡 **现代开发建议（JDK 25）**：在单线程场景下，推荐优先使用 **StringBuilder**（JDK 5 引入），它与 StringBuffer API 完全相同，但不加同步锁，性能更优。仅在多线程共享同一个字符串缓冲区时才需要使用 StringBuffer。实际开发中，绝大多数场景应使用 StringBuilder。

### 5.5.1 StringBuffer 类概述

| 特性 | 说明 |
|------|------|
| **定义** | StringBuffer 类是线程安全的可变字符串序列 |
| **特点** | 类似于 String 类的字符串缓冲区 |
| **可修改性** | 创建的字符串序列可修改 |
| **容量** | 实体容量会随着存放的字符串变化而变化 |
| **性能** | 执行效率比 String 更高（适用于频繁修改字符串的场景） |

### 5.5.2 创建 StringBuffer 对象

#### 无参构造

**语法**：
```java
StringBuffer sbf = new StringBuffer();
```

### 📝 示例代码

```java
StringBuffer sbf1 = new StringBuffer();  // 创建一个 StringBuffer 对象，无初始值
```

#### 带初始值构造

**语法**：
```java
StringBuffer sbf = new StringBuffer("初始内容");
```

### 📝 示例代码

```java
StringBuffer sbf2 = new StringBuffer("A B C D E F G");  // 创建并赋值
```

#### 指定容量构造

**语法**：
```java
StringBuffer sbf = new StringBuffer(capacity);
```

### 📝 示例代码

```java
StringBuffer sbf3 = new StringBuffer(64);  // 初始容量为 64 个字符（默认 16 个字符）
```

### 5.5.3 StringBuffer 的常用方法

#### append() 方法（追加）

**语法**：
```java
sbf.append(obj);
```

| 参数 | 说明 |
|------|------|
| `obj` | 任意数据类型的对象（String、int、double、boolean 等） |

**功能**：将参数转换成字符串，然后追加到此序列中

**返回值**：StringBuffer 对象本身（支持链式调用）

### 📝 示例代码

```java
int a = 123456;
double b = 12.34;
char c = '?';
boolean d = true;
String e = "大河之剑天上来";

sbf1.append("I am sbf1:")
    .append(a)
    .append(b)
    .append(c)
    .append(d)
    .append(e);
System.out.println(sbf1);
```

#### setCharAt() 方法（修改字符）

**语法**：
```java
sbf.setCharAt(index, ch);
```

| 参数 | 说明 |
|------|------|
| `index` | 索引位置 |
| `ch` | 任意字符（替换原有字符） |

**功能**：修改指定索引处的字符

### 📝 示例代码

```java
StringBuffer sbf2 = new StringBuffer("A B C D E F G");
for (int i = 0; i < sbf2.length(); i++) {
    if (sbf2.charAt(i) == ' ')
        sbf2.setCharAt(i, '#');  // 将空格替换为#
}
System.out.println(sbf2);  // "A#B#C#D#E#F#G"
```

#### insert() 方法（插入）

**语法**：
```java
sbf.insert(offset, str);
```

| 参数 | 说明 |
|------|------|
| `offset` | 插入位置的索引 |
| `str` | 要插入的字符串 |

**功能**：将字符串插入到指定索引位置

### 📝 示例代码

```java
for (int i = 0; i < 27; i++) {
    if (i % 2 == 0)
        sbf2.insert(i, "^");  // 在偶数索引位置插入^
}
System.out.println(sbf2);
```

#### reverse() 方法（反转）

**语法**：
```java
sbf.reverse();
```

**功能**：将字符串序列进行反序

**返回值**：反转后的 StringBuffer 对象

### 📝 示例代码

```java
StringBuffer sbf4 = sbf2.reverse();
System.out.println(sbf4);
```

#### delete() 方法（删除）

**语法**：
```java
sbf.delete(start, end);
```

| 参数 | 说明 |
|------|------|
| `start` | 起始索引（包含） |
| `end` | 结束索引（不包含） |

**功能**：删除从 start 到 end-1 的字符

⚠️ **注意**：
- 若 end-1 超出最大索引范围，则删除到序列尾部
- 若 start = end，则不发生任何更改

### 📝 示例代码

```java
sbf1.delete(3, 33);  // 删除索引 3 到 32 的字符
System.out.println(sbf1);
```

### 5.5.4 StringBuffer 类似 String 的方法

| 方法 | 说明 | 示例 |
|------|------|------|
| **length()** | 获取字符串序列长度 | `int l = sbf5.length();` |
| **charAt()** | 获取指定索引的字符 | `char ch = sbf5.charAt(3);` |
| **indexOf()** | 获取子字符串的索引位置 | `int index = sbf5.indexOf("黄绿蓝");` |
| **substring()** | 截取字符串 | `String substr = sbf5.substring(1, 5);` |
| **replace()** | 替换字符串序列 | `StringBuffer tmp = sbf5.replace(2, 4, "*****");` |

---

## 5.6 难点解答

### ❓ 字符串与 String 类

**关系**：字符串是内容，String 是 Java 中用于处理字符串的类

### 📝 示例说明

```java
String a = "字符串";
```

| 元素 | 说明 |
|------|------|
| `String` | 声明的变量 a 是 String 对象 |
| `"字符串"` | 才是真正的字符串常量 |
| `a` | 是一个保存字符串内容的变量（引用） |

### ❓ 堆和栈的概念

| 区域 | 说明 |
|------|------|
| **堆（Heap）** | 用来保存对象，动态分配内存，生命周期由垃圾回收器管理 |
| **栈（Stack）** | 用来保存变量的值（基本类型）或对象的引用（引用类型），自动分配和释放内存，生命周期与方法调用相关 |

### ❓ String 与 StringBuffer 的区别

| 特性 | String | StringBuffer | StringBuilder |
|------|--------|--------------|---------------|
| **可变性** | 不可变字符串 | 可变字符串 | 可变字符串 |
| **内存创建** | 每一次内容改变都会在堆中创建新的对象 | 每次内容改变都在操作自身对象 | 每次内容改变都在操作自身对象 |
| **线程安全** | 不可变，天然线程安全 | 线程安全（方法加 synchronized） | 非线程安全（无同步锁） |
| **适用场景** | 字符串不频繁改变的场景 | 多线程下字符串频繁修改的场景 | 单线程下字符串频繁修改的场景（推荐） |
| **性能** | 频繁修改时性能较差 | 频繁修改时性能较好 | 频繁修改时性能最好 |
| **引入版本** | JDK 1.0 | JDK 1.0 | JDK 1.5 |

> 💡 **选择建议**：日常开发中优先使用 **StringBuilder**；只有在多线程共享同一字符串缓冲区的罕见场景下才使用 StringBuffer。

### ❓ 字符串创建的内存模型

#### 引用字符串

```java
String b = "Hello World!";
```

| 步骤 | 说明 |
|------|------|
| 1 | 字符串常量存放在常量区 |
| 2 | JVM 在堆中自动创建匿名对象 |
| 3 | 变量 b 指向该匿名对象 |

#### 创建字符串对象

```java
String c = new String("Hello World!");
```

| 特点 | 说明 |
|------|------|
| 创建方式 | 每次 new 都会在堆中创建新对象 |
| 对象关系 | 即使内容相同，也是不同的对象 |

---

## 🎯 重点总结

### 必须掌握的知识点

| 知识点 | 重要程度 | 考试频率 | 实际应用 |
|--------|---------|---------|---------|
| String 创建方式 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| 字符串连接 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| length() 方法 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| charAt() 方法 | ⭐⭐⭐⭐ | 高 | 高 |
| substring() 方法 | ⭐⭐⭐⭐⭐ | 高 | 高 |
| indexOf()/lastIndexOf() | ⭐⭐⭐⭐ | 高 | 高 |
| equals() vs == | ⭐⭐⭐⭐⭐ | 高 | 高 |
| replace()/replaceAll() | ⭐⭐⭐⭐ | 高 | 高 |
| split() 方法 | ⭐⭐⭐⭐ | 高 | 高 |
| StringBuffer 常用方法 | ⭐⭐⭐⭐ | 中 | 高 |
| StringBuilder 与 StringBuffer 的区别 | ⭐⭐⭐⭐⭐ | 高 | 高 |

### 常见面试题

1. **String、StringBuffer 和 StringBuilder 的区别是什么？**
2. **== 和 equals() 的区别是什么？**
3. **String 的不可变性是什么意思？有什么优点？**
4. **substring() 方法的参数是什么意思？**
5. **如何高效地拼接字符串？**

### 易错点提醒

1. ❌ 使用 == 比较字符串内容（应该用 equals()）
2. ❌ 忽略 equals() 的空指针异常风险
3. ❌ substring() 的 endIndex 不包含在结果中
4. ❌ StringBuffer 的 append() 返回的是自身，支持链式调用
5. ❌ 频繁修改字符串时使用 String（应该用 StringBuffer）

---

## 📖 学习建议

### 学习顺序

1. **理解字符串的不可变性** → String 对象一旦创建，内容就不能改变
2. **掌握字符串的创建方式** → 四种创建方式及其区别
3. **熟练使用常用方法** → length()、charAt()、substring()、indexOf() 等
4. **理解 equals() 与 == 的区别** → 内容比较 vs 地址比较
5. **区分 String 和 StringBuffer** → 不可变 vs 可变
6. **注意空指针异常** → 使用 equals() 前确保对象不为 null
7. **多做练习** → 通过实际问题练习字符串的各种操作

### 实践建议

1. ✅ 尝试不同方式创建字符串
2. ✅ 练习字符串的截取、替换、分割操作
3. ✅ 使用 StringBuffer 进行大量字符串拼接
4. ✅ 编写代码验证 equals() 和 == 的区别
5. ✅ 处理用户输入时注意 trim() 去除空格

### 调试技巧

1. 使用断点观察字符串对象的变化
2. 打印字符串长度验证操作正确性
3. 检查 null 值避免空指针异常
4. 使用 IDE 的字符串查看工具

---

## 📚 扩展阅读

### 相关知识点

- StringBuilder 类
- 正则表达式
- 字符串编码（UTF-8、GBK等）
- 字符串常量池
- 字符串格式化（String.format()）

### 推荐资源

- 《Java核心技术》第4章
- 《Head First Java》第7章
- Oracle官方文档：String类
- 正则表达式教程

---

## 📁 代码清单

示例代码位置：
```
d:\project\java_project\src\My_Java_Lessons.Section5\
```

知识点总结文档：
```
Section5_summary.md ✅
```

---

**📝 最后更新**：2026-04-19  
**✏️ 作者**：教学示例  
**📚 适用**：Java初学者，第五章完整总结  
**🎓 目标**：掌握Java字符串操作，熟练使用String和StringBuffer类
