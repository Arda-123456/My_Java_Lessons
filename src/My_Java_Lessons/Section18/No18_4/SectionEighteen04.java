package My_Java_Lessons.Section18.No18_4;

import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

/**
 * 18.4 本地时间
 *
 * 核心类：LocalTime - 不带时区的时间（时:分:秒.纳秒）
 *
 * 与 LocalDate 的关系：
 * - LocalDate = 年-月-日（无时间）
 * - LocalTime = 时:分:秒.纳秒（无日期）
 * - LocalDateTime = LocalDate + LocalTime（日期+时间，无时区）
 * - ZonedDateTime = LocalDateTime + ZoneId（完整时间）
 *
 * 常用场景：
 * - 营业时间（09:00 - 18:00）
 * - 会议时间（14:30）
 * - 闹钟/定时任务
 * - 时间段判断（是否在午休时间）
 */
public class SectionEighteen04 {

    public static void main(String[] args) {
        // ========== 创建 LocalTime ==========

        // now(): 获取当前系统时间
        LocalTime now = LocalTime.now();
        System.out.println("当前时间: " + now);

        // of(hour, minute): 指定时分创建（秒和纳秒默认为 0）
        LocalTime noon = LocalTime.of(12, 0);       // 12:00:00
        System.out.println("中午: " + noon);

        // parse(CharSequence): 从 ISO 格式字符串解析（HH:mm:ss 或 HH:mm）
        LocalTime parsed = LocalTime.parse("14:30:00");
        System.out.println("解析 14:30:00: " + parsed);

        // ========== 获取时间分量 ==========

        // getHour(): 时（0-23，24小时制）
        // getMinute(): 分（0-59）
        // getSecond(): 秒（0-59）
        // getNano(): 纳秒（0-999999999）
        System.out.println("\n时: " + now.getHour());
        System.out.println("分: " + now.getMinute());
        System.out.println("秒: " + now.getSecond());

        // toSecondOfDay(): 从午夜 00:00:00 到当前时间的总秒数
        // 用途：快速比较两个时间的先后（比较秒数比比较时分秒更高效）
        int secondOfDay = now.toSecondOfDay();
        System.out.println("当天第 " + secondOfDay + " 秒");

        // ========== 时间运算（不可变，返回新对象）==========

        // plusHours/plusMinutes/plusSeconds: 加时/分/秒
        // minusHours/minusMinutes/minusSeconds: 减时/分/秒
        System.out.println("\n2 小时后: " + now.plusHours(2));
        System.out.println("30 分钟前: " + now.minusMinutes(30));
        System.out.println("加 45 秒: " + now.plusSeconds(45));

        // ========== 时间比较 ==========

        // isBefore(): 是否在指定时间之前
        // isAfter(): 是否在指定时间之后
        System.out.println("\n当前在中午前: " + now.isBefore(noon));
        System.out.println("当前在中午后: " + now.isAfter(noon));

        // ========== 计算时间差 ==========

        // until(end, unit): 计算两个时间之间的差，单位由 ChronoUnit 指定
        // ChronoUnit.SECONDS: 秒数差
        // ChronoUnit.MINUTES: 分钟差（向下取整）
        // ChronoUnit.HOURS: 小时差（向下取整）
        LocalTime closing = LocalTime.of(18, 0);    // 18:00 下班
        long minutesUntilClose = now.until(closing, ChronoUnit.MINUTES);
        long secondsUntilClose = now.until(closing, ChronoUnit.SECONDS);
        System.out.println("\n距下班: " + minutesUntilClose + " 分钟");
        System.out.println("距下班: " + secondsUntilClose + " 秒");

        // ========== 实用场景：时间段判断 ==========

        // 判断当前时间是否在营业时间（9:00-18:00）
        LocalTime openTime = LocalTime.of(9, 0);
        LocalTime closeTime = LocalTime.of(18, 0);
        boolean isOpen = now.isAfter(openTime) && now.isBefore(closeTime);
        System.out.println("\n当前是否在营业时间: " + isOpen);

        // 判断当前时间是否在午休时间（12:00-13:30）
        LocalTime lunchStart = LocalTime.of(12, 0);
        LocalTime lunchEnd = LocalTime.of(13, 30);
        boolean isLunchTime = now.isAfter(lunchStart) && now.isBefore(lunchEnd);
        System.out.println("当前是否在午休时间: " + isLunchTime);

        // ========== 常量 ==========
        // MIDNIGHT: 00:00:00（午夜）
        // NOON: 12:00:00（正午）
        // MIN: 00:00:00（最小值，同 MIDNIGHT）
        // MAX: 23:59:59.999999999（最大值）
        System.out.println("\nMIDNIGHT = " + LocalTime.MIDNIGHT);
        System.out.println("NOON = " + LocalTime.NOON);
        System.out.println("MAX = " + LocalTime.MAX);
    }
}
