package My_Java_Lessons.Section18.No18_2;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.TemporalAdjusters;

/**
 * 18.2 本地日期
 *
 * 本节学习两个核心类：
 * - LocalDate: 表示不带时区的日期（年-月-日），用于表示生日、纪念日、截止日期等
 * - Period: 表示基于日期的时间量（年-月-日），用于计算两个日期之间的差
 *
 * 核心特点：
 * 1. LocalDate 不包含时区和时间信息，只表示日期
 * 2. 所有修改方法（plusDays、minusMonths 等）返回新对象，原对象不变
 * 3. 月份运算会自动调整（如 1 月 31 日 +1 月 = 2 月 29 日）
 *
 * 与旧 API 对比：
 * - java.util.Date: 可变、非线程安全、月份从 0 开始
 * - LocalDate: 不可变、线程安全、语义清晰
 */
public class SectionEighteen02 {

    public static void main(String[] args) {
        demoLocalDate();
        demoPeriod();
    }

    /**
     * 演示 LocalDate 类 - 不带时区的日期
     *
     * LocalDate 表示「年-月-日」，不包含时区信息
     * 常用场景：生日、纪念日、截止日期、日历计算
     */
    static void demoLocalDate() {
        // ========== 创建 LocalDate ==========

        // now(): 获取当前系统日期
        LocalDate today = LocalDate.now();
        System.out.println("今天: " + today);

        // of(year, month, day): 指定年月日创建
        LocalDate birthday = LocalDate.of(2000, 6, 15);
        System.out.println("生日: " + birthday);

        // parse(CharSequence): 从 ISO 格式字符串解析（yyyy-MM-dd）
        LocalDate christmas = LocalDate.parse("2024-12-25");
        System.out.println("圣诞节: " + christmas);

        // ========== 获取日期分量 ==========

        System.out.println("\n--- 日期分量 ---");
        int year = today.getYear();                 // 年（如 2025）
        int monthValue = today.getMonthValue();     // 月（1-12）
        int day = today.getDayOfMonth();            // 日（1-31）
        DayOfWeek dow = today.getDayOfWeek();       // 星期几（MONDAY, TUESDAY...）
        int length = today.lengthOfMonth();         // 当月天数（28/29/30/31）
        boolean leap = today.isLeapYear();          // 是否闰年

        System.out.println("年: " + year);
        System.out.println("月: " + monthValue);
        System.out.println("日: " + day);
        System.out.println("星期: " + dow);
        System.out.println("本月天数: " + length);
        System.out.println("是否闰年: " + leap);

        // ========== 日期运算 ==========

        System.out.println("\n--- 日期运算 ---");

        // plus/minus 方法（不可变，返回新对象）
        LocalDate nextWeek = today.plusDays(7);     // 加 7 天
        LocalDate lastMonth = today.minusMonths(1); // 减 1 个月
        LocalDate nextYear = today.plusYears(1);    // 加 1 年

        System.out.println("7 天后: " + nextWeek);
        System.out.println("1 个月前: " + lastMonth);
        System.out.println("1 年后: " + nextYear);

        // ========== 日期调整器（TemporalAdjusters）==========

        System.out.println("\n--- 日期调整器 ---");

        // firstDayOfMonth(): 本月第一天
        LocalDate firstOfMonth = today.with(TemporalAdjusters.firstDayOfMonth());
        System.out.println("本月第一天: " + firstOfMonth);

        // lastDayOfMonth(): 本月最后一天
        LocalDate lastOfMonth = today.with(TemporalAdjusters.lastDayOfMonth());
        System.out.println("本月最后一天: " + lastOfMonth);

        // next(DayOfWeek): 下个指定星期几
        LocalDate nextMonday = today.with(TemporalAdjusters.next(DayOfWeek.MONDAY));
        System.out.println("下个周一: " + nextMonday);

        // previous(DayOfWeek): 上个指定星期几
        LocalDate lastFriday = today.with(TemporalAdjusters.previous(DayOfWeek.FRIDAY));
        System.out.println("上个周五: " + lastFriday);

        // 日期比较
        boolean isBefore = today.isBefore(nextWeek);    // true
        boolean isAfter = today.isAfter(lastMonth);     // true
        System.out.println("今天.isBefore(下周) = " + isBefore);
        System.out.println("今天.isAfter(上月) = " + isAfter);
    }

    /**
     * 演示 Period 类 - 基于日期的时间段
     *
     * Period 表示「年-月-日」的时间量，用于计算两个日期之间的差
     * 与 Duration 的区别：Duration 基于秒，Period 基于日期单位
     *
     * 常用场景：计算年龄、工作年限、项目工期
     */
    static void demoPeriod() {
        // ========== 计算两个日期之间的 Period ==========

        LocalDate startDate = LocalDate.of(2020, 1, 1);    // 项目开始日期
        LocalDate endDate = LocalDate.of(2024, 6, 15);     // 项目结束日期

        // Period.between(): 计算两个日期之间的差
        Period period = Period.between(startDate, endDate);
        System.out.println("项目工期: " + period.getYears() + " 年 " +
                period.getMonths() + " 月 " + period.getDays() + " 天");

        // ========== 创建 Period ==========

        System.out.println("\n--- Period 创建 ---");

        // 工厂方法
        Period p1 = Period.ofYears(2);      // 2 年
        Period p2 = Period.ofMonths(6);     // 6 个月
        Period p3 = Period.ofWeeks(3);      // 3 周（自动转为天）
        Period p4 = Period.of(1, 2, 15);    // 1 年 2 月 15 天

        System.out.println("ofYears(2) = " + p1);
        System.out.println("ofMonths(6) = " + p2);
        System.out.println("ofWeeks(3) = " + p3);
        System.out.println("of(1, 2, 15) = " + p4);

        // ========== Period 与日期结合 ==========

        System.out.println("\n--- 日期 + Period ---");

        // 日期加 Period（不可变，返回新对象）
        LocalDate future = LocalDate.now().plus(p4);
        System.out.println("现在 + 1年2月15天 = " + future);

        // 日期减 Period
        LocalDate past = LocalDate.now().minus(Period.ofMonths(6));
        System.out.println("现在 - 6个月 = " + past);

        // ========== Period 与 Duration 的区别 ==========

        System.out.println("\n--- Period vs Duration ---");

        // Period 用于日期（年-月-日）
        LocalDate date1 = LocalDate.of(2024, 1, 1);
        LocalDate date2 = LocalDate.of(2024, 12, 31);
        Period datePeriod = Period.between(date1, date2);
        System.out.println("2024 年有 " + datePeriod.getMonths() + " 个月");

        // Duration 用于时间（秒-纳秒）
        // Duration 不支持年月日，因为长度不固定
        // 如需计算时间差，用 Instant + Duration
    }
}
