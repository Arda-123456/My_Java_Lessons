package My_Java_Lessons.Section18.No18_5;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.zone.ZoneRules;

/**
 * 18.5 时区时间
 *
 * 本节学习时区相关的类：
 * - ZoneId: 时区标识符（如 Asia/Shanghai, America/New_York）
 * - ZonedDateTime: 带时区的日期时间 = LocalDateTime + ZoneId
 *
 * 核心概念：
 * 1. IANA 时区数据库：全球时区的标准命名（如 Asia/Shanghai）
 * 2. UTC（协调世界时）：全球统一的时间标准
 * 3. DST（夏令时）：某些地区夏季将时钟拨快 1 小时
 *
 * 常用场景：
 * 1. 跨时区会议安排
 * 2. 国际航班时间显示
 * 3. 全球化应用的时间处理
 *
 * 与旧 API 对比：
 * - java.util.Calendar: 可变、非线程安全、月份从 0 开始
 * - ZonedDateTime: 不可变、线程安全、语义清晰
 */
public class SectionEighteen05 {

    public static void main(String[] args) {
        demoZoneId();
        demoZonedDateTime();
        demoTimeZoneRules();
    }

    /**
     * 演示 ZoneId 类 - 时区标识符
     *
     * ZoneId 代表时区，使用 IANA 数据库的时区 ID
     * 常用时区：Asia/Shanghai, Asia/Tokyo, America/New_York, Europe/London
     */
    static void demoZoneId() {
        System.out.println("=== ZoneId 时区标识符 ===");

        // 获取系统默认时区
        ZoneId systemZone = ZoneId.systemDefault();
        System.out.println("系统默认时区: " + systemZone);

        // 从时区 ID 创建 ZoneId
        ZoneId shanghai = ZoneId.of("Asia/Shanghai");
        ZoneId tokyo = ZoneId.of("Asia/Tokyo");
        ZoneId newyork = ZoneId.of("America/New_York");
        ZoneId london = ZoneId.of("Europe/London");

        System.out.println("上海: " + shanghai);
        System.out.println("东京: " + tokyo);
        System.out.println("纽约: " + newyork);
        System.out.println("伦敦: " + london);

        // 获取可用时区数量
        int zoneCount = ZoneId.getAvailableZoneIds().size();
        System.out.println("可用时区数量: " + zoneCount);

        // 常用时区 ID 列表
        System.out.println("\n常用时区:");
        System.out.println("  Asia/Shanghai (中国)");
        System.out.println("  Asia/Tokyo (日本)");
        System.out.println("  America/New_York (美国东部)");
        System.out.println("  America/Los_Angeles (美国西部)");
        System.out.println("  Europe/London (英国)");
        System.out.println("  Europe/Paris (法国)");
        System.out.println("  UTC (协调世界时)");
    }

    /**
     * 演示 ZonedDateTime 类 - 带时区的日期时间
     *
     * ZonedDateTime = LocalDateTime + ZoneId
     * 表示带时区的完整时间，可做全球时间比较
     */
    static void demoZonedDateTime() {
        System.out.println("\n=== ZonedDateTime 时区时间 ===");

        // ========== 创建 ZonedDateTime ==========

        // now(): 获取当前系统时区时间
        ZonedDateTime now = ZonedDateTime.now();
        System.out.println("当前系统时区时间: " + now);

        // now(ZoneId): 获取指定时区的当前时间
        ZonedDateTime tokyoTime = ZonedDateTime.now(ZoneId.of("Asia/Tokyo"));
        ZonedDateTime newyorkTime = ZonedDateTime.now(ZoneId.of("America/New_York"));
        ZonedDateTime londonTime = ZonedDateTime.now(ZoneId.of("Europe/London"));

        System.out.println("东京现在: " + tokyoTime);
        System.out.println("纽约现在: " + newyorkTime);
        System.out.println("伦敦现在: " + londonTime);

        // ========== 从 LocalDateTime 创建 ==========

        // atZone(): 为 LocalDateTime 附加时区
        LocalDateTime ldt = LocalDateTime.of(2025, 7, 4, 12, 0);
        ZonedDateTime shanghaiZdt = ldt.atZone(ZoneId.of("Asia/Shanghai"));
        System.out.println("\n上海 2025-07-04 12:00: " + shanghaiZdt);

        // ========== 时区转换（核心功能）==========

        System.out.println("\n--- 时区转换 ---");

        // withZoneSameInstant(): 保持同一世界时刻，转换时区
        // 用途：跨时区会议、航班时刻
        ZonedDateTime tokyoConverted = shanghaiZdt.withZoneSameInstant(ZoneId.of("Asia/Tokyo"));
        ZonedDateTime utcConverted = shanghaiZdt.withZoneSameInstant(ZoneId.of("UTC"));
        ZonedDateTime nyConverted = shanghaiZdt.withZoneSameInstant(ZoneId.of("America/New_York"));

        System.out.println("上海 12:00 → 东京: " + tokyoConverted);
        System.out.println("上海 12:00 → UTC: " + utcConverted);
        System.out.println("上海 12:00 → 纽约: " + nyConverted);

        // withZoneSameLocal(): 保持本地时间，只换时区标签
        // 用途：用户切换时区设置
        ZonedDateTime tokyoLocal = shanghaiZdt.withZoneSameLocal(ZoneId.of("Asia/Tokyo"));
        System.out.println("\n上海 12:00（换标签到东京）: " + tokyoLocal);

        // ========== 获取 ZonedDateTime 的分量 ==========

        System.out.println("\n--- ZonedDateTime 分量 ---");
        System.out.println("日期: " + now.toLocalDate());
        System.out.println("时间: " + now.toLocalTime());
        System.out.println("时区: " + now.getZone());
        System.out.println("偏移: " + now.getOffset());
    }

    /**
     * 演示时区规则（DST 夏令时等）
     *
     * ZoneRules 包含时区的详细规则，如夏令时切换时间
     */
    static void demoTimeZoneRules() {
        System.out.println("\n=== 时区规则 ===");

        ZoneId shanghai = ZoneId.of("Asia/Shanghai");
        ZoneRules rules = shanghai.getRules();

        // 是否有固定偏移（中国没有夏令时，所以是固定的）
        boolean fixed = rules.isFixedOffset();
        System.out.println("上海时区是否有固定偏移: " + fixed);

        // 当前偏移量
        var offset = rules.getOffset(java.time.Instant.now());
        System.out.println("当前偏移: " + offset);

        // 美国纽约有夏令时
        ZoneId newyork = ZoneId.of("America/New_York");
        ZoneRules nyRules = newyork.getRules();
        boolean nyFixed = nyRules.isFixedOffset();
        System.out.println("纽约时区是否有固定偏移: " + nyFixed);

        // 判断某个时间点是否在夏令时
        boolean isDst = nyRules.isDaylightSavings(java.time.Instant.now());
        System.out.println("纽约当前是否在夏令时: " + isDst);
    }
}
