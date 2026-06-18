# Section 18.2 知识点总结 - 本地日期

## 目录结构

```
No18_2/
├── SectionEighteen02.java   # LocalDate + Period 主演示
└── LocalDatesTest.java      # LocalDate + Period 独立演示
```

---

## 一、LocalDate —— 不带时区的日期

**核心概念**：LocalDate 表示「年-月-日」，不包含时区信息。用于表示生日、纪念日、截止日期等纯日期场景。

### 1.1 创建方式

```java
LocalDate today = LocalDate.now();                  // 当前日期
LocalDate date = LocalDate.of(2025, 6, 15);        // 指定日期
LocalDate parsed = LocalDate.parse("2025-06-15");   // ISO 格式解析
LocalDate leap = LocalDate.of(2024, 2, 29);         // 闰年 2 月 29 日
```

### 1.2 常用方法

| 方法 | 返回值 | 说明 |
|------|--------|------|
| `now()` | LocalDate | 当前系统日期 |
| `of(year, month, day)` | LocalDate | 指定日期 |
| `parse(CharSequence)` | LocalDate | ISO 格式解析 |
| `getYear()` | int | 年 |
| `getMonthValue()` | int | 月（1-12） |
| `getMonth()` | Month | 月枚举 |
| `getDayOfMonth()` | int | 日 |
| `getDayOfWeek()` | DayOfWeek | 星期几 |
| `lengthOfMonth()` | int | 当月天数 |
| `lengthOfYear()` | int | 当年天数 |
| `isLeapYear()` | boolean | 是否闰年 |
| `plusDays(long)` | LocalDate | 加天 |
| `plusWeeks(long)` | LocalDate | 加周 |
| `plusMonths(long)` | LocalDate | 加月 |
| `plusYears(long)` | LocalDate | 加年 |
| `minusDays(long)` | LocalDate | 减天 |
| `with(TemporalAdjuster)` | LocalDate | 日期调整 |

### 1.3 不可变性

所有 java.time 类都是**不可变的**，修改操作返回新对象：

```java
LocalDate today = LocalDate.now();
LocalDate tomorrow = today.plusDays(1);  // today 不变！
System.out.println(today);    // 仍然是今天
System.out.println(tomorrow); // 明天
```

---

## 二、Period —— 基于日期的时间段

**核心概念**：Period 表示「年-月-日」的时间量，用于计算两个日期之间的差。

### 2.1 创建方式

```java
Period p1 = Period.ofYears(2);           // 2 年
Period p2 = Period.ofMonths(6);          // 6 个月
Period p3 = Period.ofWeeks(3);           // 3 周
Period p4 = Period.of(1, 2, 15);         // 1 年 2 月 15 天
Period between = Period.between(date1, date2); // 两个日期之间的差
```

### 2.2 常用方法

| 方法 | 返回值 | 说明 |
|------|--------|------|
| `ofYears(int)` | Period | 指定年 |
| `ofMonths(int)` | Period | 指定月 |
| `ofWeeks(int)` | Period | 指定周（自动转为天） |
| `of(int, int, int)` | Period | 年+月+天 |
| `between(LocalDate, LocalDate)` | Period | 两日期之差 |
| `getYears()` | int | 年份分量 |
| `getMonths()` | int | 月份分量 |
| `getDays()` | int | 天数分量 |
| `plus(Period)` | Period | 加 |
| `minus(Period)` | Period | 减 |

---

## 三、Period 与日期运算

```java
// 日期加 Period
LocalDate future = LocalDate.now().plus(Period.ofMonths(6));

// 日期减 Period
LocalDate past = LocalDate.now().minus(Period.ofYears(1));

// Period 只操作对应分量
LocalDate date = LocalDate.of(2024, 1, 31);
LocalDate result = date.plusMonths(1);  // 2024-02-29（自动调整，非 2024-02-31）
```

---

## 四、知识点关系图

```mermaid
graph TD
    S["18.2 本地日期"] --> LD[LocalDate]
    S --> P[Period]

    LD --> LD1["now() / of() / parse()"]
    LD --> LD2["getYear / getMonth / getDay"]
    LD --> LD3["plusDays / minusMonths / with"]
    LD --> LD4["isLeapYear / lengthOfMonth"]

    P --> P1["ofYears / ofMonths / ofWeeks"]
    P --> P2["between(LocalDate, LocalDate)"]
    P --> P3["getYears / getMonths / getDays"]
```

---

## 五、重点总结

| 知识点 | 重要程度 | 说明 |
|--------|---------|------|
| LocalDate 创建和获取 | ⭐⭐⭐⭐⭐ | 日期核心类 |
| Period 日期段 | ⭐⭐⭐⭐⭐ | 计算年龄、工期等 |
| 不可变性 | ⭐⭐⭐⭐ | 修改返回新对象 |
| 月份自动调整 | ⭐⭐⭐ | 1月31日 +1月 = 2月29日 |
