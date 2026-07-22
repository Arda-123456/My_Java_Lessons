package My_Java_Lessons.Section18.No18_1;

import java.time.Duration;
import java.time.Instant;

/**
 * 18.1 时间线
 *
 * 本节学习 Java 8 引入的时间 API 中最基础的两个类：
 * - Instant: 表示时间线上的一个精确点（纳秒精度），相当于旧 API 中的 Date
 * - Duration: 表示两个时间点之间的时间量（秒+纳秒），用于计时和超时控制
 *
 * 核心特点：
 * 1. 所有 java.time 类都是不可变的（immutable），修改方法返回新对象
 * 2. 所有 java.time 类都是线程安全的
 * 3. Duration 基于秒和纳秒，不支持年/月/日（用 Period）
 *
 * @author Java 教学示例
 */
public class SectionEighteen01 {

    public static void main(String[] args) {
        demoInstant();
        demoDuration();
    }

    /**
     * 演示 Instant 类 - 时间线上的精确点
     *
     * Instant 内部存储为「秒 + 纳秒偏移」，精度到纳秒
     * 常用场景：时间戳、性能计时、日志记录
     */
    static void demoInstant() {
        // now(): 获取当前 UTC 时间点
        Instant now = Instant.now();
        System.out.println("当前时刻: " + now);

        // ofEpochSecond(0): 从 Unix 时间戳（秒）创建 Instant
        // 参数 0 表示 1970-01-01T00:00:00Z（Unix 纪元）
        Instant epoch = Instant.ofEpochSecond(0);
        System.out.println("Unix 纪元: " + epoch);

        // ofEpochMilli(): 从毫秒时间戳创建
        // System.currentTimeMillis() 返回当前毫秒时间戳
        Instant fromMillis = Instant.ofEpochMilli(System.currentTimeMillis());
        System.out.println("从毫秒创建: " + fromMillis);

        // 获取时间戳
        long epochSecond = now.getEpochSecond();    // Unix 秒（自 1970-01-01 00:00:00 UTC）
        int nano = now.getNano();                   // 纳秒偏移（0-999999999）
        System.out.println("Unix 秒: " + epochSecond);
        System.out.println("纳秒偏移: " + nano);

        // 时间运算（不可变，返回新对象）
        Instant later = now.plusSeconds(3600);      // 加 1 小时
        Instant earlier = now.minusSeconds(1800);   // 减 30 分钟
        System.out.println("1 小时后: " + later);
        System.out.println("30 分钟前: " + earlier);

        // 比较方法
        boolean isBefore = now.isBefore(later);     // true
        boolean isAfter = later.isAfter(now);       // true
        System.out.println("now.isBefore(later) = " + isBefore);
        System.out.println("later.isAfter(now) = " + isAfter);
    }

    /**
     * 演示 Duration 类 - 时间段
     *
     * Duration 表示两个时间点之间的精确时间量，内部基于「秒 + 纳秒」
     * 常用场景：性能计时、超时控制、时间间隔计算
     *
     * 注意：Duration 不支持年/月/日，因为这些单位的长度不固定（如闰年）
     * 如果需要计算日期之间的差，应使用 Period 类（见 18.2 节）
     */
    static void demoDuration() {
        // 计算代码执行时间
        Instant start = Instant.now();

        // 模拟耗时操作（循环 100 万次）
        for (int i = 0; i < 1_000_000; i++) { /* busy */ }

        Instant end = Instant.now();

        // Duration.between(): 计算两个时间点之间的 Duration
        Duration elapsed = Duration.between(start, end);
        System.out.println("执行耗时: " + elapsed);
        System.out.println("执行耗时（毫秒）: " + elapsed.toMillis() + " ms");

        // 创建 Duration 的工厂方法
        Duration d1 = Duration.ofSeconds(10);       // 10 秒
        Duration d2 = Duration.ofMinutes(5);        // 5 分钟
        Duration d3 = Duration.ofHours(2);          // 2 小时
        Duration d4 = Duration.ofDays(1);           // 1 天（= 86400 秒）

        System.out.println("\nDuration 创建示例:");
        System.out.println("ofSeconds(10) = " + d1);
        System.out.println("ofMinutes(5) = " + d2);
        System.out.println("ofHours(2) = " + d3);
        System.out.println("ofDays(1) = " + d4);

        // Duration 运算（不可变，返回新对象）
        Duration sum = d1.plus(d2);                 // 10 秒 + 5 分钟 = 5 分 10 秒
        Duration diff = d3.minus(d1);               // 2 小时 - 10 秒
        Duration multiplied = d1.multipliedBy(3);   // 10 秒 × 3 = 30 秒

        System.out.println("\nDuration 运算:");
        System.out.println("10s + 5min = " + sum);
        System.out.println("2h - 10s = " + diff);
        System.out.println("10s × 3 = " + multiplied);

        // 转换为不同单位
        System.out.println("\nDuration 单位转换:");
        System.out.println("5 分钟 = " + d2.toMillis() + " 毫秒");
        System.out.println("2 小时 = " + d3.toMinutes() + " 分钟");
        System.out.println("1 天 = " + d4.toHours() + " 小时");

        // ISO 8601 格式（PT 表示 Time，P 表示 Period）
        // PT10S = 10 秒, PT5M = 5 分钟, PT2H = 2 小时, P1D = 1 天
        System.out.println("\nISO 8601 格式:");
        System.out.println("10 秒: " + d1.toString());
        System.out.println("5 分钟: " + d2.toString());
        System.out.println("2 小时: " + d3.toString());
    }
}
