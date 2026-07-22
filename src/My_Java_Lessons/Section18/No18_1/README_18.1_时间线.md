# Section 18.1 知识点总结 - 时间线

## 目录结构

```
No18_1/
├── SectionEighteen01.java   # Instant + Duration 主演示
└── TimeLineTest.java        # Instant + Duration 独立演示
```

---

## 一、时间线概述

Java 8 引入的 `java.time` 包基于 Unix 时间线（UTC），所有时间类都是**不可变**且**线程安全**的。

| 旧 API (java.util) | 新 API (java.time) | 说明 |
|---------------------|-------------------|------|
| `Date` | `Instant` | 时间线上的精确点 |
| `Calendar` | `ZonedDateTime` | 带时区的时间 |
| `SimpleDateFormat` | `DateTimeFormatter` | 格式化/解析 |

---

## 二、Instant —— 时间线上的点

**核心概念**：Instant 表示时间线上一个精确的纳秒精度时间点，内部存储为「秒 + 纳秒偏移」。

### 2.1 创建方式

```java
Instant now = Instant.now();                           // 当前时刻
Instant epoch = Instant.ofEpochSecond(0);              // 1970-01-01T00:00:00Z
Instant fromMs = Instant.ofEpochMilli(millis);         // 从毫秒创建
Instant custom = Instant.ofEpochSecond(1000, 500_000_000); // 秒 + 纳秒
```

### 2.2 常用方法

| 方法 | 返回值 | 说明 |
|------|--------|------|
| `now()` | Instant | 当前 UTC 时刻 |
| `ofEpochSecond(long)` | Instant | 从秒创建 |
| `ofEpochMilli(long)` | Instant | 从毫秒创建 |
| `getEpochSecond()` | long | Unix 秒 |
| `toEpochMilli()` | long | Unix 毫秒 |
| `getNano()` | int | 纳秒偏移（0-999999999） |
| `plusSeconds(long)` | Instant | 加秒 |
| `minusSeconds(long)` | Instant | 减秒 |
| `isBefore(Instant)` | boolean | 比较 |
| `isAfter(Instant)` | boolean | 比较 |
| `toString()` | String | ISO 8601 格式 |

---

## 三、Duration —— 时间段

**核心概念**：Duration 表示两个时间点之间的精确时间量，内部基于「秒 + 纳秒」。**不支持年/月/日**（用 Period）。

### 3.1 创建方式

```java
Duration d1 = Duration.ofSeconds(10);      // 10 秒
Duration d2 = Duration.ofMinutes(5);       // 5 分钟
Duration d3 = Duration.ofHours(2);         // 2 小时
Duration d4 = Duration.ofDays(1);          // 1 天（= 86400 秒）
Duration between = Duration.between(start, end);  // 两个时间点之间
```

### 3.2 常用方法

| 方法 | 返回值 | 说明 |
|------|--------|------|
| `ofSeconds(long)` | Duration | 指定秒数 |
| `ofMinutes(long)` | Duration | 指定分钟数 |
| `ofHours(long)` | Duration | 指定小时数 |
| `between(Instant, Instant)` | Duration | 两点之间的差 |
| `plus(Duration)` | Duration | 加 |
| `minus(Duration)` | Duration | 减 |
| `toMillis()` | long | 转毫秒 |
| `toSeconds()` | long | 转秒 |
| `toMinutes()` | long | 转分钟 |
| `toHours()` | long | 转小时 |
| `toString()` | String | ISO 8601 格式（PT10S, PT5M, PT2H） |

### 3.3 ISO 8601 格式

| Duration | ISO 格式 |
|----------|----------|
| 10 秒 | PT10S |
| 5 分钟 | PT5M |
| 2 小时 | PT2H |
| 1 天 | P1D |

---

## 四、Duration vs Period

| | Duration | Period |
|--|----------|--------|
| 精度 | 秒 + 纳秒 | 年 + 月 + 日 |
| 适用 | Instant、LocalTime | LocalDate |
| ISO 格式 | PT10S | P1Y2M15D |
| 示例 | 两个时间点之间的差 | 两个日期之间的差 |

---

## 五、知识点关系图

```mermaid
graph TD
    S["18.1 时间线"] --> I[Instant]
    S --> D[Duration]
    S --> CMP[Duration vs Period]

    I --> I1["now() / ofEpochSecond / ofEpochMilli"]
    I --> I2["getEpochSecond / toEpochMilli / getNano"]
    I --> I3["plusSeconds / minusSeconds"]

    D --> D1["ofSeconds / ofMinutes / ofHours"]
    D --> D2["between(Instant, Instant)"]
    D --> D3["toMillis / toSeconds / toMinutes"]

    CMP --> CMP1["Duration: 秒+纳秒，适用 Instant"]
    CMP --> CMP2["Period: 年+月+日，适用 LocalDate"]
```

---

## 六、重点总结

| 知识点 | 重要程度 | 说明 |
|--------|---------|------|
| Instant 创建和获取 | ⭐⭐⭐⭐⭐ | 时间戳核心类 |
| Duration 时间段 | ⭐⭐⭐⭐⭐ | 性能计时、超时控制 |
| Duration vs Period | ⭐⭐⭐⭐ | 面试高频 |
| Instant 不可变性 | ⭐⭐⭐ | plus 返回新对象 |
