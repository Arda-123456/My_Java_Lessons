package My_Java_Lessons.Section18.No18_3;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.Temporal;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;

/**
 * 18.3 日期调整器
 *
 * 核心类：TemporalAdjusters（预定义调整器工厂）和 TemporalAdjuster（函数式接口）
 *
 * 作用：对 LocalDate 等日期对象进行「调整」，如取本月第一天、下个周五等
 * 使用方式：localDate.with(TemporalAdjusters.xxx())
 *
 * 常用场景：
 * - 账单周期：取本月第一天/最后一天
 * - 工作日计算：跳过周末的下一个工作日
 * - 日历应用：本月第 N 个星期几
 */
public class SectionEighteen03 {

    public static void main(String[] args) {
        demoBuiltInAdjusters();
        demoCustomAdjuster();
    }

    /**
     * 演示 TemporalAdjusters 预定义的日期调整器
     *
     * TemporalAdjusters 是工具类，提供大量静态方法返回 TemporalAdjuster 实例
     * 覆盖月份边界、年份边界、星期几定位等常见需求
     */
    static void demoBuiltInAdjusters() {
        LocalDate today = LocalDate.now();
        System.out.println("今天: " + today + " (" + today.getDayOfWeek() + ")");

        // ========== 月份边界 ==========
        // firstDayOfMonth(): 本月第一天（如 2025-06-01）
        // lastDayOfMonth(): 本月最后一天（如 2025-06-30），自动处理不同月份天数
        // firstDayOfNextMonth(): 下月第一天
        System.out.println("本月第一天: " + today.with(TemporalAdjusters.firstDayOfMonth()));
        System.out.println("本月最后一天: " + today.with(TemporalAdjusters.lastDayOfMonth()));
        System.out.println("下月第一天: " + today.with(TemporalAdjusters.firstDayOfNextMonth()));

        // ========== 年份边界 ==========
        // firstDayOfYear(): 当年第一天（1月1日）
        // lastDayOfYear(): 当年最后一天（12月31日）
        System.out.println("当年第一天: " + today.with(TemporalAdjusters.firstDayOfYear()));
        System.out.println("当年最后一天: " + today.with(TemporalAdjusters.lastDayOfYear()));

        // ========== 星期几定位 ==========
        // next(DayOfWeek): 下个指定星期几（如果今天就是，返回下周的）
        // previous(DayOfWeek): 上个指定星期几（如果今天就是，返回上周的）
        System.out.println("下个周五: " + today.with(TemporalAdjusters.next(DayOfWeek.FRIDAY)));
        System.out.println("上个周一: " + today.with(TemporalAdjusters.previous(DayOfWeek.MONDAY)));

        // ========== 第 N 个星期几 ==========
        // dayOfWeekInMonth(n, dow): 本月第 n 个指定星期几
        //   示例：dayOfWeekInMonth(2, WEDNESDAY) = 本月第二个周三
        //   常用于「每月第 N 个 X」的业务规则（如每月第二个周五发工资）
        System.out.println("本月第二个周三: " +
                today.with(TemporalAdjusters.dayOfWeekInMonth(2, DayOfWeek.WEDNESDAY)));

        // lastInMonth(DayOfWeek): 本月最后一个指定星期几
        //   示例：lastInMonth(SUNDAY) = 本月最后一个周日
        System.out.println("本月最后一个周日: " +
                today.with(TemporalAdjusters.lastInMonth(DayOfWeek.SUNDAY)));
    }

    /**
     * 演示自定义 TemporalAdjuster
     *
     * TemporalAdjuster 是函数式接口（只有一个 adjustInto 方法）
     * 因此可以用 lambda 表达式自定义日期调整逻辑
     *
     * 典型场景：
     * - 跳过周末的下一个工作日
     * - 跳过节假日的发货日期
     * - 业务规则驱动的日期计算
     */
    static void demoCustomAdjuster() {
        // 自定义：计算下一个工作日（跳过周末）
        // 逻辑：
        //   周五 → 下周一（+3天）
        //   周六 → 下周一（+2天）
        //   周日 → 下周一（+1天）
        //   周一~周四 → 次日（+1天）
        TemporalAdjuster nextWorkday = (Temporal temporal) -> {
            // Temporal 是 LocalDate/LocalDateTime 等的公共接口
            // 用 LocalDate.from() 转换为具体类型
            LocalDate date = LocalDate.from(temporal);
            DayOfWeek dow = date.getDayOfWeek();

            int daysToAdd = switch (dow) {
                case FRIDAY -> 3;       // 周五 + 3 = 下周一
                case SATURDAY -> 2;     // 周六 + 2 = 下周一
                case SUNDAY -> 1;       // 周日 + 1 = 下周一
                default -> 1;           // 周一~周四 + 1 = 次日
            };

            return date.plusDays(daysToAdd);
        };

        LocalDate today = LocalDate.now();
        LocalDate nextWork = today.with(nextWorkday);
        System.out.println("\n今天: " + today + " (" + today.getDayOfWeek() + ")");
        System.out.println("下个工作日: " + nextWork + " (" + nextWork.getDayOfWeek() + ")");
    }
}
