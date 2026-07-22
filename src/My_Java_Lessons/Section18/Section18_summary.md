# 第18章 日期和时间 API

> Java 8 引入的 `java.time` 包彻底革新了日期时间处理，解决了旧 `Date`/`Calendar` API 的设计缺陷。本章覆盖时间线（Instant/Duration）、本地日期（LocalDate/Period）、日期调整器（TemporalAdjusters）、本地时间（LocalTime）、时区时间（ZonedDateTime）、格式化解析（DateTimeFormatter）和新旧互操作七大核心。

---

## 本章文件

| 文件 | 说明 |
|------|------|
| [SectionEighteen01.java](./No18_1/SectionEighteen01.java) | 18.1 Instant + Duration |
| [TimeLineTest.java](./No18_1/TimeLineTest.java) | Instant/Duration 独立演示 |
| [SectionEighteen02.java](./No18_2/SectionEighteen02.java) | 18.2 LocalDate + Period + TemporalAdjusters |
| [LocalDatesTest.java](./No18_2/LocalDatesTest.java) | LocalDate/Period 独立演示 |
| [SectionEighteen03.java](./No18_3/SectionEighteen03.java) | 18.3 日期调整器 |
| [SectionEighteen04.java](./No18_4/SectionEighteen04.java) | 18.4 本地时间 LocalTime |
| [SectionEighteen05.java](./No18_5/SectionEighteen05.java) | 18.5 ZoneId + ZonedDateTime |
| [ZoneDataTimeTest.java](./No18_5/ZoneDataTimeTest.java) | 时区转换独立演示 |
| [ZonedTimesTest.java](./No18_5/ZonedTimesTest.java) | ZoneId 列表演示 |
| [SectionEighteen06.java](./No18_6/SectionEighteen06.java) | 18.6 DateTimeFormatter |
| [FormattingTest.java](./No18_6/FormattingTest.java) | 格式化独立演示 |
| [SectionEighteen07.java](./No18_7/SectionEighteen07.java) | 18.7 新旧 API 互操作 |

**运行命令**：
```bash
javac -encoding UTF-8 --release 26 -d bin/My_Java_Lessons.Section18 src/My_Java_Lessons.Section18/**/*.java
java -cp bin/My_Java_Lessons.Section18 My_Java_Lessons.Section18.No18_1.SectionEighteen01
```

---

## 1. 为什么要用 java.time？

旧 API（`Date`/`Calendar`/`SimpleDateFormat`）存在严重设计缺陷：

| 问题 | 旧 API | java.time |
|------|--------|-----------|
| 可变性 | `Date`/`Calendar` 可变，多线程不安全 | 所有类不可变，天然线程安全 |
| 月份计数 | 从 0 开始（January=0） | 从 1 开始，语义清晰 |
| 年份计数 | `getYear()` 返回 1900 的差值 | `getYear()` 返回实际年份 |
| 时间和日期混用 | `Date` 同时包含日期和时间 | `LocalDate`/`LocalTime` 分离 |
| 格式化线程安全 | `SimpleDateFormat` 非线程安全 | `DateTimeFormatter` 不可变，线程安全 |
| 时区处理 | `Calendar` 设计复杂 | `ZonedDateTime` 语义清晰 |

**核心设计原则**：所有 `java.time` 类都是**不可变**（immutable）且**线程安全**的。所有修改方法（`plus`、`minus`、`with`）都返回新对象。

---

## 2. java.time 类体系

```mermaid
graph TD
    S["java.time 包"] --> I[Instant<br/>时间线上的点]
    S --> LD[LocalDate<br/>年-月-日]
    S --> LT[LocalTime<br/>时:分:秒]
    S --> LDT[LocalDateTime<br/>日期+时间]
    S --> ZDT[ZonedDateTime<br/>日期+时间+时区]
    S --> D[Duration<br/>时间段-秒级]
    S --> P[Period<br/>时间段-日期级]
    S --> FMT[DateTimeFormatter<br/>格式化器]

    LDT -->|"atZone(ZoneId)"| ZDT
    I + ZI[ZoneId] --> ZDT
```

**选择指南**：

| 场景 | 推荐类 | 说明 |
|------|--------|------|
| 时间戳/计时/超时 | `Instant` + `Duration` | 纳秒精度，类似 `System.currentTimeMillis()` |
| 生日/截止日期/日历 | `LocalDate` + `Period` | 无时区，只关心年月日 |
| 营业时间/闹钟 | `LocalTime` | 无日期，只关心时分秒 |
| 本地日期+时间（无时区） | `LocalDateTime` | 数据库 TIMESTAMP、日志时间 |
| 跨时区的完整时间 | `ZonedDateTime` | 跨时区会议、国际航班 |
| 格式化/解析 | `DateTimeFormatter` | 线程安全的格式化器 |

---

## 3. Instant —— 时间线上的点（18.1）

Instant 表示时间线上一个精确的纳秒精度时间点，内部存储为「Unix 秒 + 纳秒偏移」。相当于 `System.currentTimeMillis()` 的面向对象版本。

```java
// 创建
Instant now = Instant.now();                           // 当前 UTC 时刻
Instant epoch = Instant.ofEpochSecond(0);              // 1970-01-01T00:00:00Z
Instant fromMs = Instant.ofEpochMilli(millis);         // 从毫秒创建

// 获取时间戳
now.getEpochSecond();    // Unix 秒（long）
now.toEpochMilli();      // Unix 毫秒（long）
now.getNano();           // 纳秒偏移（0-999999999）

// 运算（不可变，返回新对象）
Instant later = now.plusSeconds(3600);      // 加 1 小时
Instant earlier = now.minusSeconds(1800);   // 减 30 分钟

// 比较
now.isBefore(later);     // true
later.isAfter(now);      // true

// toString() 输出 ISO 8601: 2025-06-15T14:30:45.123456789Z
```

### Instant vs Date

| | `java.util.Date` | `java.time.Instant` |
|--|------------------|---------------------|
| 精度 | 毫秒 | 纳秒 |
| 可变性 | 可变 | 不可变 |
| 线程安全 | 否 | 是 |
| 时区 | 包含（混乱） | 纯 UTC |

---

## 4. Duration —— 时间段（秒级）（18.1）

Duration 表示两个时间点之间的精确时间量，内部基于「秒 + 纳秒」。**不支持年/月/日**（因为这些单位长度不固定，如闰年）。

```java
// 创建
Duration d1 = Duration.ofSeconds(10);       // 10 秒
Duration d2 = Duration.ofMinutes(5);        // 5 分钟
Duration d3 = Duration.ofHours(2);          // 2 小时
Duration d4 = Duration.ofDays(1);           // 1 天（= 86400 秒）

// 两个时间点之间的差
Instant start = Instant.now();
// ... 执行操作 ...
Instant end = Instant.now();
Duration elapsed = Duration.between(start, end);

// 运算
Duration sum = d1.plus(d2);                 // 10秒 + 5分钟
Duration diff = d3.minus(d1);               // 2小时 - 10秒
Duration multiplied = d1.multipliedBy(3);   // 10秒 × 3

// 单位转换
d2.toMillis();      // 300000
d3.toMinutes();     // 120
d4.toHours();       // 24

// ISO 8601 格式: PT10S, PT5M, PT2H, P1D
d1.toString();      // "PT10S"
```

---

## 5. LocalDate —— 不带时区的日期（18.2）

LocalDate 表示「年-月-日」，不包含时区和时间信息。用于生日、纪念日、截止日期等纯日期场景。

```java
// 创建
LocalDate today = LocalDate.now();                  // 当前日期
LocalDate date = LocalDate.of(2025, 6, 15);         // 指定日期
LocalDate parsed = LocalDate.parse("2025-06-15");    // ISO 格式解析

// 获取分量
today.getYear();         // 2025
today.getMonthValue();   // 6（1-12，不是从 0 开始！）
today.getMonth();        // JUNE（Month 枚举）
today.getDayOfMonth();   // 15
today.getDayOfWeek();    // SUNDAY（DayOfWeek 枚举）
today.lengthOfMonth();   // 30（当月天数）
today.isLeapYear();      // false

// 运算（不可变，返回新对象）
today.plusDays(7);       // 7 天后
today.minusMonths(1);    // 1 个月前
today.plusYears(1);      // 1 年后

// 比较
today.isBefore(other);   // true/false
today.isAfter(other);    // true/false
today.isEqual(other);    // true/false

// 特殊日期
LocalDate.now().withDayOfMonth(1);    // 本月第一天
LocalDate.now().withMonth(1);         // 本年第一天
```

### 月份自动调整

```java
// 1月31日 + 1个月 = 2月28日（或29日），而不是2月31日
LocalDate jan31 = LocalDate.of(2025, 1, 31);
LocalDate feb = jan31.plusMonths(1);   // 2025-02-28

// 2月28日 + 1年 = 2026-02-28（不是闰年）
LocalDate feb28 = LocalDate.of(2024, 2, 28);
LocalDate nextYear = feb28.plusYears(1);  // 2026-02-28
```

---

## 6. Period —— 时间段（日期级）（18.2）

Period 表示「年-月-日」的时间量，用于计算两个日期之间的差。与 Duration 的区别：Duration 基于秒，Period 基于日期单位。

```java
// 创建
Period p1 = Period.ofYears(2);           // 2 年
Period p2 = Period.ofMonths(6);          // 6 个月
Period p3 = Period.ofWeeks(3);           // 3 周（自动转为 21 天）
Period p4 = Period.of(1, 2, 15);         // 1 年 2 月 15 天

// 两个日期之间的差
LocalDate start = LocalDate.of(2020, 1, 1);
LocalDate end = LocalDate.of(2024, 6, 15);
Period between = Period.between(start, end);
between.getYears();    // 4
between.getMonths();   // 5
between.getDays();     // 14

// 日期 + Period
LocalDate future = LocalDate.now().plus(p4);
```

### Duration vs Period 速查

| | Duration | Period |
|--|----------|--------|
| 精度 | 秒 + 纳秒 | 年 + 月 + 日 |
| 适用类型 | Instant, LocalTime | LocalDate |
| ISO 格式 | PT10S, PT2H | P1Y2M15D |
| 典型场景 | 代码计时、超时控制 | 计算年龄、工作年限 |
| 闰年/夏令时 | 自动处理（基于秒） | 自动调整（月份天数） |

---

## 7. TemporalAdjusters —— 日期调整器（18.3）

TemporalAdjusters 提供大量预定义的日期调整规则，用于常见日期计算。TemporalAdjuster 是函数式接口，可用 lambda 自定义。

```java
LocalDate today = LocalDate.now();

// 月份边界
today.with(TemporalAdjusters.firstDayOfMonth());      // 本月第一天
today.with(TemporalAdjusters.lastDayOfMonth());       // 本月最后一天
today.with(TemporalAdjusters.firstDayOfNextMonth());  // 下月第一天

// 年份边界
today.with(TemporalAdjusters.firstDayOfYear());       // 当年第一天
today.with(TemporalAdjusters.lastDayOfYear());        // 当年最后一天

// 星期几定位
today.with(TemporalAdjusters.next(DayOfWeek.FRIDAY));     // 下个周五
today.with(TemporalAdjusters.previous(DayOfWeek.MONDAY)); // 上个周一
today.with(TemporalAdjusters.dayOfWeekInMonth(2, DayOfWeek.WEDNESDAY)); // 本月第二个周三
today.with(TemporalAdjusters.lastInMonth(DayOfWeek.SUNDAY));           // 本月最后一个周日

// 自定义：下一个工作日（跳过周末）
TemporalAdjuster nextWorkday = (Temporal temporal) -> {
    LocalDate date = LocalDate.from(temporal);
    int daysToAdd = switch (date.getDayOfWeek()) {
        case FRIDAY -> 3;
        case SATURDAY -> 2;
        case SUNDAY -> 1;
        default -> 1;
    };
    return date.plusDays(daysToAdd);
};
today.with(nextWorkday);
```

---

## 8. LocalTime —— 不带时区的时间（18.4）

LocalTime 表示「时:分:秒.纳秒」，不包含日期和时区信息。用于营业时间、会议时间、闹钟等每日时刻。

```java
// 创建
LocalTime now = LocalTime.now();                     // 当前时间
LocalTime noon = LocalTime.of(12, 0);                // 12:00
LocalTime parsed = LocalTime.parse("14:30:00");       // ISO 解析

// 获取分量
now.getHour();           // 时（0-23）
now.getMinute();         // 分（0-59）
now.getSecond();         // 秒（0-59）
now.toSecondOfDay();     // 当天第几秒（从午夜开始）

// 运算
now.plusHours(2);        // 加 2 小时
now.minusMinutes(30);    // 减 30 分钟

// 计算时间差
LocalTime closing = LocalTime.of(18, 0);
now.until(closing, ChronoUnit.MINUTES);   // 距下班的分钟数
now.until(closing, ChronoUnit.SECONDS);   // 距下班的秒数

// 时间段判断
boolean isOpen = now.isAfter(LocalTime.of(9, 0)) && now.isBefore(LocalTime.of(18, 0));
boolean isLunch = now.isAfter(LocalTime.of(12, 0)) && now.isBefore(LocalTime.of(13, 30));

// 常量
LocalTime.MIDNIGHT;      // 00:00:00
LocalTime.NOON;          // 12:00:00
LocalTime.MAX;           // 23:59:59.999999999
```

---

## 9. ZonedDateTime —— 带时区的时间（18.5）

ZonedDateTime = LocalDateTime + ZoneId，表示带时区的完整时间。等价于旧 API 中的 `GregorianCalendar`，但设计更清晰。

### ZoneId —— 时区标识符

```java
ZoneId shanghai = ZoneId.of("Asia/Shanghai");     // IANA 时区 ID
ZoneId utc = ZoneId.of("UTC");
ZoneId system = ZoneId.systemDefault();            // 系统默认时区
int count = ZoneId.getAvailableZoneIds().size();   // 可用时区数量（约 600）
```

### ZonedDateTime 创建

```java
// 当前时区时间
ZonedDateTime now = ZonedDateTime.now();

// 指定时区
ZonedDateTime tokyo = ZonedDateTime.now(ZoneId.of("Asia/Tokyo"));
ZonedDateTime newyork = ZonedDateTime.now(ZoneId.of("America/New_York"));

// LocalDateTime + ZoneId
LocalDateTime ldt = LocalDateTime.of(2025, 7, 4, 12, 0);
ZonedDateTime zdt = ldt.atZone(ZoneId.of("Asia/Shanghai"));
```

### 时区转换（核心）

```java
ZonedDateTime shanghai = ZonedDateTime.now(ZoneId.of("Asia/Shanghai"));

// withZoneSameInstant: 同一世界时刻，不同时区显示
// 用途：跨时区会议、航班时刻
ZonedDateTime tokyo = shanghai.withZoneSameInstant(ZoneId.of("Asia/Tokyo"));
// 上海 12:00 → 东京 13:00（东京比上海快 1 小时）

// withZoneSameLocal: 本地时间不变，只换时区标签
// 用途：用户切换时区设置
ZonedDateTime tokyoLocal = shanghai.withZoneSameLocal(ZoneId.of("Asia/Tokyo"));
// 上海 12:00 → 东京 12:00（时间不变，只是标签变了）
```

### DST 夏令时

ZonedDateTime 自动处理夏令时（DST）切换。美国纽约有夏令时，中国没有。

```java
ZoneId newyork = ZoneId.of("America/New_York");
ZoneRules rules = newyork.getRules();
rules.isFixedOffset();              // false（有夏令时）
rules.isDaylightSavings(Instant.now()); // true/false（当前是否在夏令时）
```

---

## 10. DateTimeFormatter —— 格式化与解析（18.6）

DateTimeFormatter 是 `java.time` 包中格式化/解析的核心类，替代旧的 `SimpleDateFormat`（非线程安全）。

### 格式化（日期 → 字符串）

```java
LocalDateTime now = LocalDateTime.now();

// 自定义格式
DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
String str = now.format(fmt);    // "2025-06-15 14:30:45"

// 本地化格式
DateTimeFormatter.ofLocalizedDateTime(FormatStyle.SHORT);  // 2025/6/15 14:30
DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM); // 2025年6月15日 14:30:45
DateTimeFormatter.ofLocalizedDateTime(FormatStyle.LONG);   // 2025年6月15日 CST 14:30:45
DateTimeFormatter.ofLocalizedDateTime(FormatStyle.FULL);   // 2025年6月15日星期日 中国标准时间 14:30:45
```

### 解析（字符串 → 日期）

```java
// ISO 格式直接解析
LocalDate date = LocalDate.parse("2025-06-15");
LocalTime time = LocalTime.parse("14:30:00");
LocalDateTime dt = LocalDateTime.parse("2025-06-15T14:30:00");

// 自定义格式解析（必须使用匹配的格式器）
DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
LocalDateTime custom = LocalDateTime.parse("2025/06/15 14:30:00", fmt);
```

### 格式符号速查

| 符号 | 含义 | 示例 | 符号 | 含义 | 示例 |
|------|------|------|------|------|------|
| `yyyy` | 年 | 2025 | `HH` | 时（24h） | 14 |
| `MM` | 月 | 06 | `hh` | 时（12h） | 02 |
| `dd` | 日 | 15 | `mm` | 分 | 30 |
| `E` | 星期 | 周四 | `ss` | 秒 | 45 |
| `EEEE` | 星期全称 | 星期四 | `a` | 上午/下午 | 下午 |

---

## 11. 新旧 API 互操作（18.7）

Instant 是新旧 API 转换的关键桥梁。ZoneId 用于指定时区（转换时必须）。

### Date ↔ java.time

```java
// Date → Instant → java.time
Instant instant = oldDate.toInstant();
LocalDateTime ldt = LocalDateTime.ofInstant(instant, ZoneId.systemDefault());
LocalDate ld = oldDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

// java.time → Date
Date date = Date.from(ldt.atZone(ZoneId.systemDefault()).toInstant());
```

### Calendar ↔ java.time

```java
// Calendar → ZonedDateTime
ZonedDateTime zdt = cal.toInstant().atZone(ZoneId.systemDefault());

// ZonedDateTime → Calendar
GregorianCalendar cal = GregorianCalendar.from(zdt);
```

### java.sql ↔ java.time

```java
// LocalDate ↔ sql.Date
java.sql.Date sqlDate = java.sql.Date.valueOf(localDate);
LocalDate ld = sqlDate.toLocalDate();

// LocalDateTime ↔ Timestamp
java.sql.Timestamp ts = java.sql.Timestamp.valueOf(ldt);
LocalDateTime ldt = ts.toLocalDateTime();
```

---

## 12. 常见陷阱

| 陷阱 | 说明 |
|------|------|
| 修改后未接收返回值 | `today.plusDays(7)` 不会改变 `today`，必须 `today = today.plusDays(7)` |
| Duration 不支持年月日 | 年月日长度不固定，用 `Period` |
| 时区转换用错方法 | 跨时区用 `withZoneSameInstant`，不要用 `withZoneSameLocal` |
| 解析格式不匹配 | `LocalDate.parse("2025/06/15")` 会报错，必须用匹配的格式器 |
| 旧 API 的月份从 0 开始 | `Calendar.JANUARY = 0`，java.time 的 `Month.JANUARY = 1` |
| SimpleDateFormat 非线程安全 | 并发环境用 `DateTimeFormatter`（不可变，线程安全） |
