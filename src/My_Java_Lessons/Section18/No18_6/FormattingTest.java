package My_Java_Lessons.Section18.No18_6;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;

/**
 * DateTimeFormatter 格式化独立演示
 */
public class FormattingTest {

    public static void main(String[] args) {
        LocalDateTime now = LocalDateTime.now();

        // 自定义格式
        DateTimeFormatter pattern = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        System.out.println("Pattern: " + now.format(pattern));

        // 本地化格式（不同 Locale）
        DateTimeFormatter localized = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM);
        System.out.println("Default locale: " + now.format(localized));
        System.out.println("US: " + now.format(localized.withLocale(Locale.US)));
        System.out.println("Japan: " + now.format(localized.withLocale(Locale.JAPAN)));

        // 解析
        LocalDate date = LocalDate.parse("2025-01-01");
        System.out.println("Parsed: " + date);

        LocalDate custom = LocalDate.parse("01/01/2025", DateTimeFormatter.ofPattern("MM/dd/yyyy"));
        System.out.println("Custom parsed: " + custom);
    }
}
