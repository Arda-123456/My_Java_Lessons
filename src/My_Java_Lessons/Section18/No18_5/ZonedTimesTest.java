package My_Java_Lessons.Section18.No18_5;

import java.time.LocalDateTime;
import java.time.ZoneId;

/**
 * ZoneId 和时区列表独立演示
 */
public class ZonedTimesTest {

    public static void main(String[] args) {
        // ZoneId.of() 创建时区
        ZoneId shanghai = ZoneId.of("Asia/Shanghai");
        ZoneId utc = ZoneId.of("UTC");
        System.out.println("Shanghai: " + shanghai);
        System.out.println("UTC: " + utc);

        // 系统默认时区
        ZoneId systemDefault = ZoneId.systemDefault();
        System.out.println("System default: " + systemDefault);

        // 部分常用时区
        String[] zones = {"Asia/Shanghai", "Asia/Tokyo", "America/New_York",
                "Europe/London", "Europe/Paris", "UTC"};
        LocalDateTime now = LocalDateTime.now();
        for (String zone : zones) {
            ZoneId z = ZoneId.of(zone);
            System.out.println(zone + ": " + now.atZone(z).toLocalTime());
        }
    }
}
