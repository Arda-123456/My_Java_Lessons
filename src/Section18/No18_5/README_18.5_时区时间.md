# Section 18.5 知识点总结 - 时区时间

## 目录结构

```
No18_5/
├── SectionEighteen05.java   # ZonedDateTime + ZoneId 主演示
├── ZoneDataTimeTest.java    # 时区转换独立演示
└── ZonedTimesTest.java      # ZoneId + 时区列表独立演示
```

---

## 一、ZoneId —— 时区标识符

**核心概念**：ZoneId 代表时区（如 Asia/Shanghai），使用 IANA 数据库的时区 ID。

```java
// 获取时区
ZoneId shanghai = ZoneId.of("Asia/Shanghai");
ZoneId utc = ZoneId.of("UTC");
ZoneId system = ZoneId.systemDefault();  // 系统默认时区

// 常用时区
ZoneId.of("Asia/Tokyo")        // 东京
ZoneId.of("America/New_York")  // 纽约
ZoneId.of("Europe/London")     // 伦敦
ZoneId.of("Europe/Paris")      // 巴黎
```

---

## 二、ZonedDateTime —— 带时区的日期时间

**核心概念**：ZonedDateTime = LocalDateTime + ZoneId，等价于 JDK 8 前的 GregorianCalendar。

### 2.1 创建方式

```java
// 当前时区时间
ZonedDateTime now = ZonedDateTime.now();

// 指定时区
ZonedDateTime tokyo = ZonedDateTime.now(ZoneId.of("Asia/Tokyo"));

// LocalDateTime + ZoneId
LocalDateTime ldt = LocalDateTime.of(2025, 7, 4, 12, 0);
ZonedDateTime zdt = ldt.atZone(ZoneId.of("Asia/Shanghai"));
```

### 2.2 常用方法

| 方法 | 返回值 | 说明 |
|------|--------|------|
| `now()` | ZonedDateTime | 当前系统时区时间 |
| `now(ZoneId)` | ZonedDateTime | 指定时区的当前时间 |
| `of(LocalDateTime, ZoneId)` | ZonedDateTime | 合并 |
| `atZone(ZoneId)` | ZonedDateTime | LocalDateTime 附加时区 |
| `withZoneSameInstant(ZoneId)` | ZonedDateTime | **转时区**（保持同一时刻） |
| `withZoneSameLocal(ZoneId)` | ZonedDateTime | 换时区标签（保持本地时间不变） |
| `getZone()` | ZoneId | 获取时区 |
| `toLocalDateTime()` | LocalDateTime | 转本地日期时间 |
| `toLocalDate()` | LocalDate | 转本地日期 |
| `toLocalTime()` | LocalTime | 转本地时间 |

### 2.3 时区转换

```java
ZonedDateTime shanghaiTime = ZonedDateTime.now(ZoneId.of("Asia/Shanghai"));

// 同一时刻，不同时区
ZonedDateTime tokyoTime = shanghaiTime.withZoneSameInstant(ZoneId.of("Asia/Tokyo"));
ZonedDateTime utcTime = shanghaiTime.withZoneSameInstant(ZoneId.of("UTC"));
ZonedDateTime nyTime = shanghaiTime.withZoneSameInstant(ZoneId.of("America/New_York"));
```

---

## 三、ZonedDateTime 的本质

```mermaid
graph LR
    subgraph ZonedDateTime
        LD[LocalDateTime<br/>年月日时分秒纳秒]
        ZI[ZoneId<br/>Asia/Shanghai]
    end
    LD --- ZI
```

| 组合方式 | 含义 |
|---------|------|
| LocalDateTime | 本地日期时间，无时区信息 |
| + ZoneId | 附加时区 → ZonedDateTime |
| = 确定的世界时间点 | 可做全球时间比较 |

---

## 四、withZoneSameInstant vs withZoneSameLocal

```mermaid
graph TD
    S["Shanghai: 2025-07-04 12:00"] --> A["withZoneSameInstant(Tokyo)"]
    S --> B["withZoneSameLocal(Tokyo)"]
    A --> A1["Tokyo: 2025-07-04 13:00<br/>同一时刻，东京显示 +1 小时"]
    B --> B1["Tokyo: 2025-07-04 12:00<br/>时间不变，只是标签变了"]
```

| 方法 | 含义 | 用途 |
|------|------|------|
| `withZoneSameInstant` | 同一世界时刻 | 跨时区会议、航班时刻 |
| `withZoneSameLocal` | 同一本地时间 | 时区切换（如用户改时区设置） |

---

## 五、知识点关系图

```mermaid
graph TD
    S["18.5 时区时间"] --> ZI[ZoneId]
    S --> ZDT[ZonedDateTime]
    S --> DST[DST 夏令时]

    ZI --> ZI1["of('Asia/Shanghai') / systemDefault()"]
    ZI --> ZI2["getAvailableZoneIds()"]

    ZDT --> ZDT1["now() / now(ZoneId) / atZone()"]
    ZDT --> ZDT2["withZoneSameInstant（跨时区转换）"]
    ZDT --> ZDT3["withZoneSameLocal（换标签）"]
    ZDT --> ZDT4["toLocalDateTime / toLocalDate"]
```

---

## 六、重点总结

| 知识点 | 重要程度 | 说明 |
|--------|---------|------|
| ZoneId 创建 | ⭐⭐⭐⭐⭐ | IANA 时区 ID |
| ZonedDateTime | ⭐⭐⭐⭐⭐ | 带时区的完整时间 |
| withZoneSameInstant | ⭐⭐⭐⭐⭐ | 跨时区转换核心 |
| withZoneSameLocal | ⭐⭐⭐ | 区分两个 withZone 方法 |
| DST 夏令时 | ⭐⭐⭐ | ZonedDateTime 自动处理 |
