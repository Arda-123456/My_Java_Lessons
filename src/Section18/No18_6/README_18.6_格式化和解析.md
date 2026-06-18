# Section 18.6 知识点总结 - 格式化和解析

## 目录结构

```
No18_6/
├── SectionEighteen06.java   # DateTimeFormatter 主演示
└── FormattingTest.java      # 格式化独立演示
```

---

## 一、DateTimeFormatter —— 格式化和解析

**核心概念**：DateTimeFormatter 是 `java.time` 包中格式化/解析日期时间的核心类，替代旧的 `SimpleDateFormat`（线程不安全）。

### 1.1 创建格式器

```java
// 自定义格式（ofPattern）
DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

// 本地化格式（根据 Locale 自动选择）
DateTimeFormatter localized = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM);

// ISO 标准格式
DateTimeFormatter iso = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
```

### 1.2 格式化符号速查

| 符号 | 含义 | 示例 |
|------|------|------|
| `yyyy` | 年（4位） | 2025 |
| `MM` | 月（01-12） | 06 |
| `dd` | 日（01-31） | 15 |
| `HH` | 时（00-23，24小时制） | 14 |
| `hh` | 时（01-12，12小时制） | 02 |
| `mm` | 分（00-59） | 30 |
| `ss` | 秒（00-59） | 45 |
| `SSS` | 毫秒 | 123 |
| `E` | 星期几 | 周四 |
| `EEEE` | 星期几（全称） | 星期四 |
| `a` | 上午/下午 | 下午 |

### 1.3 常用格式示例

| 模式 | 输出 |
|------|------|
| `"yyyy-MM-dd"` | 2025-06-15 |
| `"yyyy/MM/dd HH:mm:ss"` | 2025/06/15 14:30:45 |
| `"MM月dd日 EEEE a HH:mm"` | 06月15日 星期日 下午 14:30 |
| `"yyyy-MM-dd'T'HH:mm:ss"` | 2025-06-15T14:30:45 |

### 1.4 本地化格式（FormatStyle）

| 格式风格 | 日期示例 | 时间示例 |
|---------|---------|---------|
| `SHORT` | 2025/6/15 | 下午2:30 |
| `MEDIUM` | 2025年6月15日 | 14:30:45 |
| `LONG` | 2025年6月15日 | CST 14:30:45 |
| `FULL` | 2025年6月15日星期日 | 中国标准时间 14:30:45 |

---

## 二、格式化（format）

```java
LocalDateTime now = LocalDateTime.now();
DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

String formatted = now.format(fmt);  // "2025-06-15 14:30:45"

// 等价写法
String formatted2 = fmt.format(now);
```

---

## 三、解析（parse）

```java
// ISO 格式直接解析
LocalDate date = LocalDate.parse("2025-06-15");
LocalTime time = LocalTime.parse("14:30:00");
LocalDateTime dt = LocalDateTime.parse("2025-06-15T14:30:00");

// 自定义格式解析（需指定格式器）
DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
LocalDateTime custom = LocalDateTime.parse("2025/06/15 14:30:00", fmt);
```

---

## 四、知识点关系图

```mermaid
graph TD
    S["18.6 格式化和解析"] --> FMT[DateTimeFormatter]
    S --> FMT2["format 格式化"]
    S --> PARSE["parse 解析"]

    FMT --> FMT1["ofPattern（自定义格式）"]
    FMT --> FMT3["ofLocalizedDateTime（本地化）"]
    FMT --> FMT4["ISO 标准格式"]

    FMT2 --> FMT21["date.format(fmt) → String"]
    PARSE --> PARSE1["LocalDate.parse(str)"]
    PARSE --> PARSE2["LocalDate.parse(str, fmt)"]
```

---

## 五、重点总结

| 知识点 | 重要程度 | 说明 |
|--------|---------|------|
| ofPattern 格式符号 | ⭐⭐⭐⭐⭐ | 最常用格式化方式 |
| format 格式化 | ⭐⭐⭐⭐⭐ | 日期转字符串 |
| parse 解析 | ⭐⭐⭐⭐⭐ | 字符串转日期 |
| FormatStyle 本地化 | ⭐⭐⭐ | 国际化场景 |
