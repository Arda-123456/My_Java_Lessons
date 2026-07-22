package My_Java_Lessons.Section18.No18_5;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

/**
 * ZonedDateTime 时区转换独立演示
 */
public class ZoneDataTimeTest {

    public static void main(String[] args) {
        // 当前系统时区
        ZonedDateTime local = ZonedDateTime.now();
        System.out.println("Local: " + local);
        System.out.println("Zone: " + local.getZone());

        // 同一时刻，不同时区
        ZonedDateTime utc = local.withZoneSameInstant(ZoneId.of("UTC"));
        ZonedDateTime tokyo = local.withZoneSameInstant(ZoneId.of("Asia/Tokyo"));
        System.out.println("UTC: " + utc);
        System.out.println("Tokyo: " + tokyo);

        // LocalDateTime → ZonedDateTime
        LocalDateTime ldt = LocalDateTime.of(2025, 12, 25, 0, 0);
        ZonedDateTime xmas = ldt.atZone(ZoneId.of("Asia/Shanghai"));
        System.out.println("Christmas Shanghai: " + xmas);
        System.out.println("Christmas London: " + xmas.withZoneSameInstant(ZoneId.of("Europe/London")));
    }
}
