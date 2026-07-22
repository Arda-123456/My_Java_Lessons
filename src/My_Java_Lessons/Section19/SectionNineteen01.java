package My_Java_Lessons.Section19;

import java.text.*;
import java.time.*;
import java.time.format.*;
import java.util.*;

/**
 * 第19章 国际化（Internationalization, i18n）
 *
 * 本章涵盖 Java 国际化相关的核心 API：
 *   19.1 Locale —— 国际化的基石
 *   19.2 数字格式化（NumberFormat）
 *   19.3 日期和时间格式化（DateTimeFormatter / DateFormat）
 *   19.4 字符串排序与比较（Collator / CollationKey）
 *   19.5 消息格式化（MessageFormat / ChoiceFormat）
 *   19.6 资源包（ResourceBundle）
 *   19.7 字符编码与文本文件 I/O
 *
 * 注意：本章所有 Demo 均为控制台演示，无需 GUI。
 *
 * 参考资料：
 *   - corejava-bookcode/v2ch07（原书第12版 i18n 示例）
 *   - https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Locale.html
 *
 * @author Auto-generated
 * @version JDK 26
 */
public class SectionNineteen01 {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║         第19章 国际化（Internationalization, i18n）        ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println();

        demoLocale();
        demoNumberFormat();
        demoDateFormat();
        demoCollator();
        demoMessageFormat();
        demoResourceBundle();
        demoCharsets();

        printSummary();
    }

    // =========================================================================
    // 19.1 Locale —— 国际化的基石
    // =========================================================================

    /**
     * Locale 表示一个特定的地理、政治或文化区域。
     * 它由语言代码（language）和国家/地区代码（country）组成，例如：
     *   - zh_CN  中文（中国）
     *   - en_US  英语（美国）
     *   - ja_JP  日语（日本）
     *   - de_DE  德语（德国）
     *   - fr_FR  法语（法国）
     *
     * Locale 是所有国际化 API 的基础，NumberFormat、DateFormat、Collator 等
     * 都需要传入 Locale 来决定行为。
     */
    static void demoLocale() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  19.1 Locale —— 国际化的基石");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        // --- 1. 系统默认 Locale ---
        Locale defaultLocale = Locale.getDefault();
        System.out.printf("  默认 Locale: %s (%s)%n", defaultLocale, defaultLocale.getDisplayName());
        System.out.printf("  语言: %s, 国家: %s%n", defaultLocale.getLanguage(), defaultLocale.getCountry());
        System.out.println();

        // --- 2. 常用 Locale 常量 ---
        System.out.println("  常用 Locale 常量:");
        Locale[] locales = {
            Locale.CHINA, Locale.US, Locale.JAPAN,
            Locale.GERMANY, Locale.FRANCE, Locale.KOREA,
            Locale.UK, Locale.ITALY, Locale.CANADA_FRENCH
        };
        for (Locale loc : locales) {
            System.out.printf("    %-20s → %s%n", loc, loc.getDisplayName());
        }
        System.out.println();

        // --- 3. 自定义 Locale（Builder 模式，JDK 7+）---
        System.out.println("  使用 Locale.Builder 构建:");
        Locale taiwan = new Locale.Builder()
                .setLanguage("zh")
                .setRegion("TW")
                .build();
        System.out.printf("    构建结果: %s → %s%n", taiwan, taiwan.getDisplayName());

        // --- 4. 获取所有可用 Locale ---
        Locale[] available = Locale.getAvailableLocales();
        System.out.printf("  系统可用 Locale 总数: %d%n", available.length);
        System.out.println();
    }

    // =========================================================================
    // 19.2 数字格式化（NumberFormat）
    // =========================================================================

    /**
     * NumberFormat 可以根据不同的 Locale 格式化数字，包括：
     *   - 普通数字格式（千位分隔符、小数点符号）
     *   - 货币格式（$、¥、€ 等）
     *   - 百分比格式
     *   - 紧凑数字格式（1.2万、3.5M 等）
     *
     * 核心类：
     *   - NumberFormat.getNumberInstance(locale)
     *   - NumberFormat.getCurrencyInstance(locale)
     *   - NumberFormat.getPercentInstance(locale)
     *   - NumberFormat.getCompactNumberInstance(locale, style)  -- JDK 12+
     */
    static void demoNumberFormat() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  19.2 数字格式化（NumberFormat）");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        double amount = 1234567.89;
        double rate = 0.156;

        Locale[] locales = { Locale.CHINA, Locale.US, Locale.GERMANY, Locale.JAPAN, Locale.FRANCE };

        // --- 1. 普通数字格式 ---
        System.out.printf("  普通数字格式（数值: %.2f）:%n", amount);
        System.out.printf("    %-15s %-20s%n", "Locale", "格式化结果");
        System.out.println("    " + "-".repeat(40));
        for (Locale loc : locales) {
            NumberFormat nf = NumberFormat.getNumberInstance(loc);
            System.out.printf("    %-15s %s%n", loc.getDisplayName(), nf.format(amount));
        }
        System.out.println();

        // --- 2. 货币格式 ---
        System.out.printf("  货币格式（金额: %.2f）:%n", amount);
        System.out.printf("    %-15s %-20s%n", "Locale", "格式化结果");
        System.out.println("    " + "-".repeat(40));
        for (Locale loc : locales) {
            NumberFormat cf = NumberFormat.getCurrencyInstance(loc);
            System.out.printf("    %-15s %s%n", loc.getDisplayName(), cf.format(amount));
        }
        System.out.println();

        // --- 3. 百分比格式 ---
        System.out.printf("  百分比格式（数值: %.3f）:%n", rate);
        for (Locale loc : locales) {
            NumberFormat pf = NumberFormat.getPercentInstance(loc);
            pf.setMinimumFractionDigits(1);
            System.out.printf("    %-15s %s%n", loc.getDisplayName(), pf.format(rate));
        }
        System.out.println();

        // --- 4. 紧凑数字格式（JDK 12+）---
        System.out.println("  紧凑数字格式（JDK 12+）:");
        double[] numbers = { 1_500, 1_500_000, 1_500_000_000 };
        for (double num : numbers) {
            NumberFormat compact = NumberFormat.getCompactNumberInstance(Locale.CHINA, NumberFormat.Style.LONG);
            NumberFormat compactShort = NumberFormat.getCompactNumberInstance(Locale.CHINA, NumberFormat.Style.SHORT);
            System.out.printf("    %,.0f → LONG: %s, SHORT: %s%n",
                    num, compact.format(num), compactShort.format(num));
        }

        // --- 5. 解析字符串为数字（逆向操作）---
        System.out.println();
        System.out.println("  解析字符串为数字:");
        try {
            NumberFormat nf = NumberFormat.getNumberInstance(Locale.US);
            Number n1 = nf.parse("1,234,567.89");
            System.out.printf("    解析 \"1,234,567.89\" (US) → %s%n", n1);

            NumberFormat nfCN = NumberFormat.getNumberInstance(Locale.CHINA);
            Number n2 = nfCN.parse("1,234,567.89");
            System.out.printf("    解析 \"1,234,567.89\" (CN) → %s%n", n2);
        } catch (ParseException e) {
            System.out.println("    解析失败: " + e.getMessage());
        }
        System.out.println();
    }

    // =========================================================================
    // 19.3 日期和时间格式化
    // =========================================================================

    /**
     * 日期格式化有两套 API：
     *   - 旧 API: DateFormat / SimpleDateFormat（可变、线程不安全）
     *   - 新 API: DateTimeFormatter（不可变、线程安全，推荐！JDK 8+）
     *
     * 旧 API 通过 Locale 控制输出语言和格式风格（SHORT/MEDIUM/LONG/FULL）。
     * 新 API 通过 DateTimeFormatter.ofLocalizedDate() 等方法 + Locale 控制。
     */
    static void demoDateFormat() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  19.3 日期和时间格式化");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        LocalDate today = LocalDate.now();
        LocalDateTime now = LocalDateTime.now();

        // --- 1. 旧 API: DateFormat（了解即可，不推荐）---
        System.out.println("  旧 API: DateFormat（线程不安全，了解即可）:");
        int[] styles = { DateFormat.SHORT, DateFormat.MEDIUM, DateFormat.LONG, DateFormat.FULL };
        String[] styleNames = { "SHORT", "MEDIUM", "LONG", "FULL" };
        for (int i = 0; i < styles.length; i++) {
            DateFormat df = DateFormat.getDateInstance(styles[i], Locale.CHINA);
            System.out.printf("    %-8s (CN): %s%n", styleNames[i], df.format(new Date()));
        }
        System.out.println();

        // --- 2. 新 API: DateTimeFormatter（推荐！）---
        System.out.println("  新 API: DateTimeFormatter（JDK 8+，线程安全，推荐！）:");

        // 预定义格式 + Locale
        Locale[] locales = { Locale.CHINA, Locale.US, Locale.JAPAN, Locale.FRANCE };
        System.out.println();
        System.out.printf("    %-15s %-15s %-15s %-15s%n", "Locale", "SHORT", "MEDIUM", "LONG");
        System.out.println("    " + "-".repeat(65));
        for (Locale loc : locales) {
            String s = today.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT).withLocale(loc));
            String m = today.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM).withLocale(loc));
            String l = today.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG).withLocale(loc));
            System.out.printf("    %-15s %-15s %-15s %-15s%n", loc.getDisplayName(), s, m, l);
        }

        // --- 3. 自定义格式模式 ---
        System.out.println();
        System.out.println("  自定义格式模式（DateTimeFormatter.ofPattern）:");
        String[] patterns = {
            "yyyy-MM-dd",
            "yyyy年MM月dd日",
            "MM/dd/yyyy",
            "dd.MM.yyyy",
            "yyyy-MM-dd HH:mm:ss",
            "yyyy年MM月dd日 EEEE",
            "G yyyy年MM月dd日"     // G = 纪元（如"公元"）
        };
        for (String pattern : patterns) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern, Locale.CHINA);
            System.out.printf("    %-30s → %s%n", pattern, now.format(formatter));
        }
        System.out.println();
    }

    // =========================================================================
    // 19.4 字符串排序与比较（Collator）
    // =========================================================================

    /**
     * 字符串的默认排序（String.compareTo）按 Unicode 码点排序，
     * 对于中文、德文等有特殊排序规则的语言，结果往往不符合预期。
     *
     * Collator 可以根据指定 Locale 的排序规则进行正确排序：
     *   - Collator.getInstance(locale) 获取对应 Locale 的比较器
     *   - CollationKey 可缓存排序键，提高大量字符串比较的效率
     *   - 可设置 strength（PRIMARY / SECONDARY / TERTIARY / IDENTICAL）
     */
    static void demoCollator() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  19.4 字符串排序与比较（Collator）");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        // --- 1. 中文排序对比 ---
        String[] words = { "张三", "李四", "王五", "刘备", "曹操", "赵云" };
        String[] wordsCopy = words.clone();

        System.out.println("  中文排序对比:");
        System.out.printf("    原始顺序: %s%n", Arrays.toString(words));

        // String.compareTo 按 Unicode 排序（可能不符合中文习惯）
        Arrays.sort(wordsCopy, String::compareTo);
        System.out.printf("    String.compareTo: %s%n", Arrays.toString(wordsCopy));

        // Collator 按中文拼音排序
        wordsCopy = words.clone();
        Collator collator = Collator.getInstance(Locale.CHINA);
        Arrays.sort(wordsCopy, collator);
        System.out.printf("    Collator (zh_CN): %s%n", Arrays.toString(wordsCopy));
        System.out.println();

        // --- 2. 英文大小写不敏感比较 ---
        System.out.println("  英文比较（大小写敏感度）:");
        String a = "Apple", b = "apple";
        System.out.printf("    \"%s\" vs \"%s\"%n", a, b);
        System.out.printf("    String.compareTo:     %d%n", a.compareTo(b));

        Collator enCollator = Collator.getInstance(Locale.US);
        System.out.printf("    Collator (TERTIARY):  %d  （区分大小写）%n", enCollator.compare(a, b));

        enCollator.setStrength(Collator.SECONDARY);  // 忽略大小写，但区分重音
        System.out.printf("    Collator (SECONDARY): %d  （忽略大小写）%n", enCollator.compare(a, b));

        enCollator.setStrength(Collator.PRIMARY);    // 忽略大小写和重音
        System.out.printf("    Collator (PRIMARY):   %d  （忽略大小写+重音）%n", enCollator.compare(a, b));
        System.out.println();

        // --- 3. CollationKey 性能优化 ---
        System.out.println("  CollationKey（适合大量排序场景）:");
        System.out.println("    普通 Collator: 每次比较都要计算排序规则 → O(n) 比较次数多时慢");
        System.out.println("    CollationKey:  预先计算排序键并缓存 → 后续比较直接用 key 的字节数组");
        CollationKey key1 = collator.getCollationKey("张三");
        CollationKey key2 = collator.getCollationKey("李四");
        System.out.printf("    \"张三\" vs \"李四\" → CollationKey.compareTo = %d%n", key1.compareTo(key2));
        System.out.println();
    }

    // =========================================================================
    // 19.5 消息格式化（MessageFormat / ChoiceFormat）
    // =========================================================================

    /**
     * MessageFormat 用于生成带有占位符的国际化消息。
     * 语法: MessageFormat.format(pattern, args...)
     *
     * 占位符格式: {索引, 类型, 风格}
     *   类型: number, date, time, choice
     *   风格: SHORT, MEDIUM, LONG, FULL, 或自定义模式
     *
     * ChoiceFormat 可以根据数值选择不同的文本片段，常用于复数处理：
     *   "0#无文件|1#1个文件|1<{0}个文件"
     */
    static void demoMessageFormat() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  19.5 消息格式化（MessageFormat / ChoiceFormat）");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        // --- 1. 基本 MessageFormat ---
        System.out.println("  基本 MessageFormat:");
        String pattern1 = "你好，{0}！今天是 {1, date, long}，当前时间 {1, time, short}。";
        String msg1 = MessageFormat.format(pattern1, "张三", new Date());
        System.out.println("    " + msg1);
        System.out.println();

        // --- 2. 数字格式化 ---
        System.out.println("  数字格式化:");
        String pattern2 = "总销售额: {0, number, currency}，增长率: {1, number, percent}";
        String msg2 = MessageFormat.format(pattern2, 123456.78, 0.156);
        System.out.println("    " + msg2);
        System.out.println();

        // --- 3. ChoiceFormat 处理复数/条件文本 ---
        System.out.println("  ChoiceFormat 处理条件文本:");
        String pattern3 = "搜索结果: {0, choice, 0#无匹配|1#找到1条记录|1<找到{0}条记录}";
        System.out.println("    " + MessageFormat.format(pattern3, 0));
        System.out.println("    " + MessageFormat.format(pattern3, 1));
        System.out.println("    " + MessageFormat.format(pattern3, 42));
        System.out.println();

        // --- 4. 多语言消息模板对比 ---
        System.out.println("  多语言消息模板对比:");
        String zhPattern = "{0} 在 {1, date, medium} 提交了 {2} 个文件。";
        String enPattern = "{0} committed {2} file(s) on {1, date, medium}.";
        Object[] args = { "张三", new Date(), 5 };
        System.out.printf("    中文: %s%n", MessageFormat.format(zhPattern, args));
        System.out.printf("    英文: %s%n", MessageFormat.format(enPattern, args));
        System.out.println();
    }

    // =========================================================================
    // 19.6 资源包（ResourceBundle）
    // =========================================================================

    /**
     * ResourceBundle 用于将程序中的文本（如 UI 标签、提示信息等）
     * 从代码中分离出来，存放在 .properties 文件中，实现多语言切换。
     *
     * 工作原理（回退机制）：
     *   请求 zh_CN → 查找 messages_zh_CN.properties
     *               → 找不到则查找 messages_zh.properties
     *               → 找不到则查找 messages.properties（默认）
     *               → 都找不到则抛出 MissingResourceException
     *
     * 本 Demo 通过内存中模拟演示 ResourceBundle 的使用方式。
     * 实际项目中需要在 classpath 下创建 .properties 文件。
     */
    static void demoResourceBundle() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  19.6 资源包（ResourceBundle）");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        System.out.println("  ResourceBundle 回退机制:");
        System.out.println("    请求 Locale: zh_CN");
        System.out.println("    查找顺序:");
        System.out.println("      1. messages_zh_CN.properties  ← 最精确匹配");
        System.out.println("      2. messages_zh.properties     ← 语言匹配");
        System.out.println("      3. messages.properties        ← 默认回退");
        System.out.println();

        // --- 模拟 ResourceBundle 使用 ---
        System.out.println("  模拟多语言切换:");
        Map<String, Map<String, String>> bundles = new LinkedHashMap<>();

        // 中文资源
        bundles.put("zh_CN", Map.of(
                "greeting", "你好",
                "farewell", "再见",
                "menu.file", "文件",
                "menu.edit", "编辑",
                "menu.help", "帮助"
        ));

        // 英文资源
        bundles.put("en_US", Map.of(
                "greeting", "Hello",
                "farewell", "Goodbye",
                "menu.file", "File",
                "menu.edit", "Edit",
                "menu.help", "Help"
        ));

        // 日文资源
        bundles.put("ja_JP", Map.of(
                "greeting", "こんにちは",
                "farewell", "さようなら",
                "menu.file", "ファイル",
                "menu.edit", "編集",
                "menu.help", "ヘルプ"
        ));

        String[] keys = { "greeting", "farewell", "menu.file", "menu.edit", "menu.help" };
        System.out.printf("    %-12s %-12s %-12s %-12s%n", "Key", "zh_CN", "en_US", "ja_JP");
        System.out.println("    " + "-".repeat(52));
        for (String key : keys) {
            System.out.printf("    %-12s %-12s %-12s %-12s%n",
                    key,
                    bundles.get("zh_CN").get(key),
                    bundles.get("en_US").get(key),
                    bundles.get("ja_JP").get(key));
        }
        System.out.println();

        System.out.println("  实际用法示例:");
        System.out.println("    // 1. 在 classpath 下创建 messages_zh_CN.properties:");
        System.out.println("    //    greeting=你好");
        System.out.println("    //    farewell=再见");
        System.out.println("    // 2. Java 代码:");
        System.out.println("    //    ResourceBundle bundle = ResourceBundle.getBundle(\"messages\", Locale.CHINA);");
        System.out.println("    //    String greeting = bundle.getString(\"greeting\");  // → \"你好\"");
        System.out.println();
    }

    // =========================================================================
    // 19.7 字符编码与文本文件 I/O
    // =========================================================================

    /**
     * 国际化中文本文件的读写需要正确处理字符编码：
     *   - UTF-8: 变长编码，英文1字节，中文3字节，是互联网标准编码
     *   - UTF-16: 定长2字节或4字节，Java 内部使用
     *   - GBK: 中文编码，Windows 中文系统默认
     *   - ISO-8859-1: 单字节编码，不支持中文
     *
     * JDK 18+ 默认文件编码为 UTF-8（JEP 400）。
     *
     * 读写文本文件时务必指定编码，避免跨平台乱码。
     */
    static void demoCharsets() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  19.7 字符编码与文本文件 I/O");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        // --- 1. 系统编码信息 ---
        System.out.println("  系统编码信息:");
        System.out.printf("    file.encoding:     %s%n", System.getProperty("file.encoding"));
        System.out.printf("    native.encoding:   %s%n", System.getProperty("native.encoding"));
        System.out.printf("    sun.jnu.encoding:  %s%n", System.getProperty("sun.jnu.encoding"));
        System.out.println("    注: JDK 18+ (JEP 400) 默认 file.encoding=UTF-8");
        System.out.println();

        // --- 2. 常用 Charset ---
        System.out.println("  常用 Charset:");
        String[] charsetNames = { "UTF-8", "UTF-16", "GBK", "ISO-8859-1", "US-ASCII", "GB2312" };
        String sample = "Hello你好";
        System.out.printf("    %-15s %-10s %s%n", "Charset", "字节数", "编码后十六进制（前20字节）");
        System.out.println("    " + "-".repeat(55));
        for (String name : charsetNames) {
            try {
                var charset = java.nio.charset.Charset.forName(name);
                byte[] bytes = sample.getBytes(charset);
                StringBuilder hex = new StringBuilder();
                for (int i = 0; i < Math.min(bytes.length, 20); i++) {
                    hex.append(String.format("%02X ", bytes[i]));
                }
                System.out.printf("    %-15s %-10d %s%n", name, bytes.length, hex.toString().trim());
            } catch (Exception e) {
                System.out.printf("    %-15s %s%n", name, "不支持");
            }
        }
        System.out.println();

        // --- 3. BOM（字节序标记）---
        System.out.println("  BOM（Byte Order Mark，字节序标记）:");
        System.out.println("    UTF-8 BOM:    EF BB BF（3字节，可选，不推荐）");
        System.out.println("    UTF-16 LE:    FF FE（小端序）");
        System.out.println("    UTF-16 BE:    FE FF（大端序）");
        System.out.println("    注意: Java 的 UTF-8 编码不输出 BOM");
        System.out.println();
    }

    // =========================================================================
    // 总结
    // =========================================================================

    static void printSummary() {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                      本章要点总结                        ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("  ┌─────────────────────────────────────────────────────────────┐");
        System.out.println("  │ 1. Locale 是国际化的基石，所有 i18n API 都依赖它           │");
        System.out.println("  │ 2. NumberFormat 可格式化数字、货币、百分比，支持多种语言   │");
        System.out.println("  │ 3. DateTimeFormatter 是线程安全的日期格式化器（推荐）       │");
        System.out.println("  │ 4. Collator 按语言习惯排序，不要用 String.compareTo 比中文  │");
        System.out.println("  │ 5. MessageFormat + ChoiceFormat 实现带占位符的国际化消息      │");
        System.out.println("  │ 6. ResourceBundle 将文本从代码中分离，实现多语言切换        │");
        System.out.println("  │ 7. 文本 I/O 务必指定编码，JDK 18+ 默认 UTF-8               │");
        System.out.println("  └─────────────────────────────────────────────────────────────┘");
        System.out.println();
        System.out.println("  实用建议:");
        System.out.println("    • 日常开发中，DateTimeFormatter + Locale 用得最多");
        System.out.println("    • 做国际化项目时，ResourceBundle 是核心");
        System.out.println("    • 排序中文数据时，一定要用 Collator 而不是 compareTo");
        System.out.println();
    }
}
