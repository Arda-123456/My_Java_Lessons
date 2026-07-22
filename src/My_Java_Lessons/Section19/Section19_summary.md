# My_Java_Lessons.Section19 国际化 - 知识总结

## 📖 章节概述

本章介绍 Java 国际化（i18n）的核心 API，包括 Locale、数字/日期格式化、字符串排序比较、消息格式化和资源包。国际化是让你的程序能适应不同语言和地区的关键技术。

---

## 核心知识

### 1. Locale —— 国际化的基石

Locale 表示一个地理/文化区域，由语言代码和国家代码组成。所有 i18n API 都依赖 Locale。

```java
Locale china  = Locale.CHINA;              // zh_CN
Locale us     = Locale.US;                 // en_US
Locale custom = new Locale.Builder()
    .setLanguage("zh").setRegion("TW").build();  // zh_TW
```

### 2. NumberFormat —— 数字格式化

| 方法 | 说明 |
|------|------|
| `getNumberInstance(locale)` | 普通数字（千位分隔） |
| `getCurrencyInstance(locale)` | 货币（$、¥、€） |
| `getPercentInstance(locale)` | 百分比 |
| `getCompactNumberInstance(locale, style)` | 紧凑格式（JDK 12+） |

### 3. DateTimeFormatter —— 日期格式化（推荐）

```java
// 预定义格式 + Locale
DateTimeFormatter fmt = DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG)
    .withLocale(Locale.CHINA);
String result = LocalDate.now().format(fmt);  // "2026年6月11日"

// 自定义模式
DateTimeFormatter custom = DateTimeFormatter.ofPattern("yyyy年MM月dd日 EEEE");
```

> **注意**：旧 API（`SimpleDateFormat`）线程不安全，推荐使用 `DateTimeFormatter`。

### 4. Collator —— 字符串排序

中文字符串排序必须用 Collator，不要用 `String.compareTo()`。

```java
Collator collator = Collator.getInstance(Locale.CHINA);
Arrays.sort(chineseNames, collator);  // 按拼音排序
```

### 5. MessageFormat + ChoiceFormat

```java
// 带占位符的消息
MessageFormat.format("你好 {0}，今天是 {1, date, long}", "张三", new Date());

// 条件文本（复数处理）
MessageFormat.format("{0, choice, 0#无文件|1#1个文件|1<{0}个文件}", 42);
```

### 6. ResourceBundle —— 多语言资源

回退机制：`messages_zh_CN.properties` → `messages_zh.properties` → `messages.properties`

---

## 示例代码

| 文件 | 说明 |
|------|------|
| [SectionNineteen01.java](./SectionNineteen01.java) | 综合演示：Locale、格式化、排序、消息、资源包、编码 |

**运行命令**：
```bash
javac -encoding UTF-8 -d out src/My_Java_Lessons.Section19/SectionNineteen01.java
java -Dfile.encoding=UTF-8 -cp out My_Java_Lessons.Section19.SectionNineteen01
```

---

## 实用建议

- 日常开发中 `DateTimeFormatter + Locale` 用得最多
- 做国际化项目时 `ResourceBundle` 是核心
- 排序中文数据时，**一定要用 Collator** 而不是 `compareTo`
- JDK 18+ 默认文件编码为 UTF-8（JEP 400）
