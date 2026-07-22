package My_Java_Lessons.Section18.No18_2;

import java.time.LocalDate;
import java.time.Period;

/**
 * LocalDate 和 Period 独立演示
 */
public class LocalDatesTest {

    public static void main(String[] args) {
        // LocalDate 创建方式
        LocalDate today = LocalDate.now();
        LocalDate date1 = LocalDate.of(2025, 1, 1);
        LocalDate date2 = LocalDate.parse("2025-06-15");

        System.out.println("today = " + today);
        System.out.println("date1 = " + date1);
        System.out.println("date2 = " + date2);

        // 日期运算
        System.out.println("today + 30 days = " + today.plusDays(30));
        System.out.println("today - 1 year = " + today.minusYears(1));
        System.out.println("today.withMonth(1) = " + today.withMonth(1));

        // Period: 两个日期之间的差
        Period p = Period.between(date1, date2);
        System.out.println("between: " + p.getYears() + "y " + p.getMonths() + "m " + p.getDays() + "d");

        // Period 与日期结合
        LocalDate future = today.plus(Period.ofMonths(6));
        System.out.println("now + 6 months = " + future);
    }
}
