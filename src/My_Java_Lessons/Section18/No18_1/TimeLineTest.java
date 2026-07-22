package My_Java_Lessons.Section18.No18_1;

import java.time.Duration;
import java.time.Instant;

/**
 * Instant 和 Duration 独立演示
 */
public class TimeLineTest {

    public static void main(String[] args) {
        // Instant: 时间线上的一个点（纳秒精度）
        Instant now = Instant.now();
        System.out.println("Instant.now() = " + now);
        System.out.println("toEpochMilli() = " + now.toEpochMilli());

        // Duration: 两个时间点之间的时间量
        Instant start = Instant.now();
        // 模拟 100ms 延迟
        try { Thread.sleep(100); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        Instant end = Instant.now();

        Duration d = Duration.between(start, end);
        System.out.println("elapsed = " + d.toMillis() + " ms");
        System.out.println("Duration.ofHours(1) = " + Duration.ofHours(1));
        System.out.println("Duration.ofMinutes(90).toHours() = " + Duration.ofMinutes(90).toHours());
    }
}
