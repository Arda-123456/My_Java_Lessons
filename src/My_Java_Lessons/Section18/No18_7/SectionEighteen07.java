package My_Java_Lessons.Section18.No18_7;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

/**
 * 18.7 与遗留代码的互操作
 *
 * 核心概念：Instant 是新旧 API 转换的关键桥梁
 *
 * 转换路径：
 *   Date ↔ Instant ↔ LocalDate / LocalDateTime / ZonedDateTime
 *   Calendar ↔ ZonedDateTime
 *   java.sql.Date ↔ LocalDate
 *   java.sql.Timestamp ↔ LocalDateTime
 *
 * 为什么需要转换：
 * 1. 遗留代码迁移：逐步将旧代码迁移到新 API
 * 2. 第三方库兼容：某些库只支持旧 API
 * 3. 数据库交互：JDBC 仍然使用 java.sql.Date / Timestamp
 *
 * 转换原则：
 * - 新代码优先使用 java.time
 * - 只在与旧 API 交互时转换
 * - 转换时注意时区（ZoneId.systemDefault()）
 */
public class SectionEighteen07 {

    public static void main(String[] args) {
        demoDateConversion();
        demoCalendarConversion();
        demoSqlConversion();
    }

    /**
     * java.util.Date ↔ java.time 转换
     *
     * 转换路径：Date → toInstant() → Instant → atZone() → java.time 类
     * 反向路径：java.time → atZone().toInstant() → Date.from()
     *
     * 关键方法：
     * - Date.toInstant(): Date 转 Instant（UTC 时间点）
     * - Date.from(Instant): Instant 转 Date
     * - LocalDateTime.ofInstant(Instant, ZoneId): Instant 转 LocalDateTime（需指定时区）
     */
    static void demoDateConversion() {
        System.out.println("=== java.util.Date ↔ java.time ===");

        // Date → Instant
        // toInstant() 将 Date 内部的毫秒时间戳转为 Instant（纳秒精度）
        Date oldDate = new Date();
        Instant instant = oldDate.toInstant();
        System.out.println("Date: " + oldDate);
        System.out.println("Instant: " + instant);

        // Instant → Date
        // Date.from() 从 Instant 创建 Date（丢弃纳秒精度，只保留毫秒）
        Date backToDate = Date.from(instant);
        System.out.println("Back to Date: " + backToDate);

        // Date → LocalDateTime
        // 因为 LocalDateTime 不含时区，必须通过 ZoneId 指定时区
        // 否则同一 Date 在不同时区会得到不同的 LocalDateTime
        LocalDateTime ldt = LocalDateTime.ofInstant(instant, ZoneId.systemDefault());
        System.out.println("LocalDateTime: " + ldt);

        // LocalDateTime → Date
        // 步骤：1. atZone(ZoneId) 附加时区 → ZonedDateTime
        //       2. toInstant() 转为 Instant
        //       3. Date.from(Instant) 转为 Date
        Date fromDate = Date.from(ldt.atZone(ZoneId.systemDefault()).toInstant());
        System.out.println("From LocalDateTime: " + fromDate);

        // Date → LocalDate
        // 通过 Instant → ZonedDateTime → LocalDate 逐步转换
        LocalDate ld = oldDate.toInstant()
                .atZone(ZoneId.systemDefault())     // 附加时区
                .toLocalDate();                     // 只取日期部分
        System.out.println("LocalDate: " + ld);
    }

    /**
     * java.util.Calendar ↔ java.time 转换
     *
     * Calendar 是旧 API 中更复杂的日期时间类（支持时区、夏令时等）
     * 转换路径：Calendar → toInstant() → ZonedDateTime
     * 反向路径：GregorianCalendar.from(ZonedDateTime)
     */
    static void demoCalendarConversion() {
        System.out.println("\n=== java.util.Calendar ↔ java.time ===");

        // Calendar → ZonedDateTime
        // 步骤：1. toInstant() 转为 Instant
        //       2. atZone(ZoneId) 附加时区
        Calendar cal = new GregorianCalendar();
        ZonedDateTime zdt = cal.toInstant()
                .atZone(ZoneId.systemDefault());
        System.out.println("Calendar: " + cal.getTime());
        System.out.println("ZonedDateTime: " + zdt);

        // ZonedDateTime → Calendar
        // GregorianCalendar.from() 是 JDK 8 新增的转换方法
        GregorianCalendar backToCal = GregorianCalendar.from(zdt);
        System.out.println("Back to Calendar: " + backToCal.getTime());
    }

    /**
     * java.sql ↔ java.time 转换
     *
     * java.sql 包中有三个日期时间类，专用于数据库交互：
     * - java.sql.Date: 只有日期（对应 SQL DATE）
     * - java.sql.Time: 只有时间（对应 SQL TIME）
     * - java.sql.Timestamp: 日期+时间+纳秒（对应 SQL TIMESTAMP）
     *
     * JDK 8+ 为这三个类都新增了直接转换方法，无需经过 Instant
     */
    static void demoSqlConversion() {
        System.out.println("\n=== java.sql ↔ java.time ===");

        // java.sql.Date ↔ LocalDate
        // valueOf(LocalDate): LocalDate → sql.Date（直接转换，不涉及时区）
        // toLocalDate(): sql.Date → LocalDate
        java.sql.Date sqlDate = java.sql.Date.valueOf(LocalDate.now());
        LocalDate fromSql = sqlDate.toLocalDate();
        System.out.println("sql.Date: " + sqlDate);
        System.out.println("LocalDate: " + fromSql);

        // java.sql.Timestamp ↔ LocalDateTime
        // valueOf(LocalDateTime): LocalDateTime → Timestamp
        // toLocalDateTime(): Timestamp → LocalDateTime
        java.sql.Timestamp ts = java.sql.Timestamp.valueOf(LocalDateTime.now());
        LocalDateTime fromTs = ts.toLocalDateTime();
        System.out.println("Timestamp: " + ts);
        System.out.println("LocalDateTime: " + fromTs);
    }
}
