package My_Java_Lessons.Section18.No18_6;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;

/**
 * 18.6 格式化和解析
 *
 * 本节学习 DateTimeFormatter 类 - 日期时间的格式化和解析
 *
 * 核心概念：
 * - 格式化（format）：将日期时间对象转为字符串
 * - 解析（parse）：将字符串转为日期时间对象
 *
 * 与旧 API 对比：
 * - SimpleDateFormat: 非线程安全，需要手动同步
 * - DateTimeFormatter: 不可变，线程安全，推荐使用
 *
 * 常用场景：
 * 1. 用户界面显示日期时间
 * 2. 日志记录格式化
 * 3. 解析用户输入的日期时间
 * 4. 数据库/文件存储格式
 */
public class SectionEighteen06 {

    public static void main(String[] args) {
        demoCustomFormat();
        demoLocalizedFormat();
        demoParse();
    }

    /**
     * 演示自定义格式化（ofPattern）
     *
     * 使用 DateTimeFormatter.ofPattern() 创建自定义格式器
     * 常用格式符号：
     * - yyyy: 年（4 位）
     * - MM: 月（01-12）
     * - dd: 日（01-31）
     * - HH: 时（00-23，24 小时制）
     * - hh: 时（01-12，12 小时制）
     * - mm: 分（00-59）
     * - ss: 秒（00-59）
     * - SSS: 毫秒
     * - E: 星期几
     * - a: 上午/下午
     */
    static void demoCustomFormat() {
        System.out.println("=== 自定义格式化 ===");

        LocalDateTime now = LocalDateTime.now();
        System.out.println("原始时间: " + now);

        // 创建自定义格式器
        DateTimeFormatter f1 = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter f2 = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
        DateTimeFormatter f3 = DateTimeFormatter.ofPattern("MM月dd日 EEEE a HH时mm分");
        DateTimeFormatter f4 = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

        // 格式化为字符串
        System.out.println("格式 1 (yyyy-MM-dd): " + now.format(f1));
        System.out.println("格式 2 (yyyy/MM/dd HH:mm:ss): " + now.format(f2));
        System.out.println("格式 3 (中文格式): " + now.format(f3));
        System.out.println("格式 4 (ISO 格式): " + now.format(f4));

        // 常用格式示例
        System.out.println("\n常用格式示例:");
        System.out.println("日期: " + LocalDate.now().format(f1));
        System.out.println("时间: " + LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));
        System.out.println("带毫秒: " + now.format(DateTimeFormatter.ofPattern("HH:mm:ss.SSS")));
    }

    /**
     * 演示本地化格式（FormatStyle）
     *
     * FormatStyle 提供 4 种格式风格：
     * - SHORT: 最短格式（2025/6/15）
     * - MEDIUM: 中等格式（2025年6月15日）
     * - LONG: 长格式（2025年6月15日 CST）
     * - FULL: 完整格式（2025年6月15日星期日 中国标准时间）
     */
    static void demoLocalizedFormat() {
        System.out.println("\n=== 本地化格式 ===");

        LocalDateTime now = LocalDateTime.now();
        ZonedDateTime zdt = ZonedDateTime.now();

        // 本地化日期时间格式
        System.out.println("SHORT: " + now.format(DateTimeFormatter.ofLocalizedDateTime(FormatStyle.SHORT)));
        System.out.println("MEDIUM: " + now.format(DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM)));
        System.out.println("LONG: " + zdt.format(DateTimeFormatter.ofLocalizedDateTime(FormatStyle.LONG)));
        System.out.println("FULL: " + zdt.format(DateTimeFormatter.ofLocalizedDateTime(FormatStyle.FULL)));

        // 单独格式化日期或时间
        System.out.println("\n日期格式:");
        System.out.println("SHORT: " + LocalDate.now().format(DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT)));
        System.out.println("MEDIUM: " + LocalDate.now().format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM)));

        System.out.println("\n时间格式:");
        System.out.println("SHORT: " + LocalTime.now().format(DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT)));
        System.out.println("MEDIUM: " + LocalTime.now().format(DateTimeFormatter.ofLocalizedTime(FormatStyle.MEDIUM)));

        // 使用不同 Locale（需要 JVM 支持）
        System.out.println("\n不同 Locale 的格式:");
        DateTimeFormatter localized = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM);
        System.out.println("默认: " + now.format(localized));
        System.out.println("US: " + now.format(localized.withLocale(Locale.US)));
        System.out.println("Japan: " + now.format(localized.withLocale(Locale.JAPAN)));
    }

    /**
     * 演示字符串解析为日期时间对象
     *
     * 使用 DateTimeFormatter.parse() 将字符串解析为日期时间对象
     * 注意：解析时必须使用与字符串格式匹配的格式器
     */
    static void demoParse() {
        System.out.println("\n=== 字符串解析 ===");

        // ========== ISO 格式直接解析 ==========

        System.out.println("--- ISO 格式解析 ---");

        // parse(CharSequence): 使用 ISO 格式解析
        LocalDate date = LocalDate.parse("2025-06-15");
        LocalTime time = LocalTime.parse("14:30:00");
        LocalDateTime dt = LocalDateTime.parse("2025-06-15T14:30:00");

        System.out.println("解析日期: " + date);
        System.out.println("解析时间: " + time);
        System.out.println("解析日期时间: " + dt);

        // ========== 自定义格式解析 ==========

        System.out.println("\n--- 自定义格式解析 ---");

        // 使用自定义格式器解析
        DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        DateTimeFormatter fmt2 = DateTimeFormatter.ofPattern("yyyy年MM月dd日 HH时mm分");
        DateTimeFormatter fmt3 = DateTimeFormatter.ofPattern("MM-dd-yyyy HH:mm");

        LocalDate date1 = LocalDate.parse("2025/06/15", fmt1);
        LocalDateTime dt2 = LocalDateTime.parse("2025年06月15日 14时30分", fmt2);
        LocalDateTime dt3 = LocalDateTime.parse("06-15-2025 14:30", fmt3);

        System.out.println("解析 yyyy/MM/dd: " + date1);
        System.out.println("解析中文格式: " + dt2);
        System.out.println("解析 MM-dd-yyyy: " + dt3);

        // ========== 解析注意事项 ==========

        System.out.println("\n--- 解析注意事项 ---");

        // 1. 格式必须完全匹配
        try {
            LocalDate.parse("2025/06/15");  // 错误：期望 yyyy-MM-dd
        } catch (Exception e) {
            System.out.println("格式不匹配: " + e.getMessage());
        }

        // 2. 正确做法：使用匹配的格式器
        LocalDate correct = LocalDate.parse("2025/06/15", fmt1);
        System.out.println("正确解析: " + correct);

        // 3. 月份/日期必须有效
        try {
            LocalDate.parse("2025-13-01");  // 错误：月份 13 无效
        } catch (Exception e) {
            System.out.println("月份无效: " + e.getMessage());
        }
    }
}
