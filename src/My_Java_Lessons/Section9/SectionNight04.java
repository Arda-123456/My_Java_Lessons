package My_Java_Lessons.Section9;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;

/**
 * 9.4 Date 类与 DateFormat 类
 * 
 * ==============================================================================
 * 一、Date 类
 * ==============================================================================
 * 
 * Java的java.util中提供了Date类，用于表示和操作日期和时间。使用Date类时，需要先创建Date类对象，Date类的构造方法如下：
 * 
 * |构造方法：|功能描述|
 * |---|---|
 * |Date()|用于创建一个表示当前时间的Date对象：分配一个Date对象并初始化此对象以表示分配它的时间（精确到毫秒）|
 * |Date(long date)|用于创建一个表示指定时间的Date对象：分配一个Date对象并初始化此对象以表示自从标准基准时间（1970年1月1日00:00:00 GMT）以来的指定时间date（精确到毫秒）|
 * 
 * 以下为已过时的构造方法（JDK 1.1 起标记为 @Deprecated，不建议使用）：
 * |构造方法：|功能描述|
 * |---|---|
 * |Date(String s)|用于创建一个表示指定时间的Date对象：分配一个Date对象并初始化此对象以表示时间s|
 * |Date(int year, int month, int day)|用于创建一个表示指定时间的Date对象：分配一个Date对象并初始化此对象以表示时间year, month, day|
 * |Date(int year, int month, int day, int hour, int minute)|用于创建一个表示指定时间的Date对象：分配一个Date对象并初始化此对象以表示时间year, month, day, hour, minute|
 * |Date(int year, int month, int day, int hour, int minute, int second)|用于创建一个表示指定时间的Date对象：分配一个Date对象并初始化此对象以表示时间year, month, day, hour, minute, second|
 * 
 * 
 * ==============================================================================
 * 二、Date 类的现状（JDK 26 注意事项）
 * ==============================================================================
 * 
 * 【⚠️ 重要提示：JDK 26 开发者必读】
 * 
 * 1. Date 类的设计存在诸多问题（如线程不安全、月份从 0 开始、年份从 1900 开始计数等）
 * 2. 从 JDK 1.1 开始，Date 类的大多数方法已被标记为过时（@Deprecated）
 * 3. Java 8 引入的 java.time 包（LocalDate、LocalTime、LocalDateTime 等）是官方推荐的最佳选择
 * 4. 在 JDK 9+ 中，Date 类的构造方法也被标记为 @Deprecated（forRemoval=false）
 * 5. 在 JDK 26 中，Date 类仍然存在但仅建议用于与遗留代码兼容，新代码应完全使用 java.time API
 * 
 * 【废弃时间线】
 * - JDK 1.1 (1997)：Date 的大多数方法标记为 @Deprecated
 * - JDK 9 (2017)：Date 的构造方法标记为 @Deprecated
 * - JDK 26 (2026)：Date 类仍然存在，但强烈建议不再使用
 * 
 * 【现代替代方案】
 * - 日期和时间：LocalDateTime、LocalDate、LocalTime
 * - 带时区的时间：ZonedDateTime、OffsetDateTime
 * - 时间戳：Instant（替代 Date）
 * - 格式化：DateTimeFormatter（替代 SimpleDateFormat，线程安全）
 * - 时间段：Duration、Period
 * 
 * 
 * ==============================================================================
 * 三、DateFormat 类
 * ==============================================================================
 * 
 * DateFormat类还可以自定义日期、时间的格式。要自定义日期、时间的格式，首先要创建一个DateFormat类的对象，然后调用其format()方法。由
 * 于DateFormat类是抽象类，因此不能直接实例化，需要使用DateFormat类的静态方法getInstance()获取一个DateFormat类的对象。语法如下：
 * 
 * DateFormat df = DateFormat.getInstance();
 * 
 * DateFormat类的常用方法及说明如下：
 * |方法名|返回值|功能描述|
 * |---|---|---|
 * |format(Date date)|String|将一个Date对象格式化为字符串|
 * |format(Date date, StringBuffer toAppendTo, FieldPosition pos)|StringBuffer|将Date对象格式化为字符串，并追加到StringBuffer对象中|
 * |parse(String source)|Date|将字符串解析为Date对象（需处理 ParseException）|
 * |getInstance()|DateFormat|获取默认语言和默认时区的日期/时间格式化器|
 * |getDateInstance()|DateFormat|获取默认语言的日期格式化器|
 * |getTimeInstance()|DateFormat|获取默认语言的时间格式化器|
 * |getDateTimeInstance()|DateFormat|获取默认语言的日期/时间格式化器|
 * |setCalendar(Calendar cal)|void|设置用于生成时间的日历|
 * |getCalendar()|Calendar|获取与日期/时间格式化相关的日历|
 * 
 * 注意：SimpleDateFormat 是 DateFormat 的子类，支持自定义格式模式（如 "yyyy-MM-dd HH:mm:ss"）。
 * 
 * 
 * ==============================================================================
 * 四、⚠️ SimpleDateFormat 线程安全问题（JDK 26 开发者必读）
 * ==============================================================================
 * 
 * SimpleDateFormat 不是线程安全的。在多线程环境下，共享同一个 SimpleDateFormat 实例可能导致格式化错误或抛出异常。
 * 
 * 【解决方案】
 * 1. 每次使用时创建新的实例（简单但性能较低）
 * 2. 使用 ThreadLocal 为每个线程提供独立的实例
 * 3. 使用 Java 8 引入的 DateTimeFormatter（线程安全，JDK 26 强烈推荐）
 * 
 * 【JDK 26 最佳实践】
 * 永远不要在新代码中使用 SimpleDateFormat，直接使用 DateTimeFormatter。
 * 
 * 
 * ==============================================================================
 * 五、补充知识点：Java 8+ 推荐的替代方案（JDK 26 标准）
 * ==============================================================================
 * 
 * java.time 包中的类（Java 8+，JDK 26 默认标准）：
 * - LocalDate：表示日期（年-月-日）
 * - LocalTime：表示时间（时:分:秒）
 * - LocalDateTime：表示日期和时间
 * - ZonedDateTime：表示带时区的日期和时间
 * - Instant：表示时间戳（精确到纳秒，替代 java.util.Date）
 * - Duration：表示两个时间点之间的时间段
 * - Period：表示两个日期之间的时间段
 * - DateTimeFormatter：线程安全的日期时间格式化器（替代 SimpleDateFormat）
 * 
 * 示例：
 * LocalDateTime now = LocalDateTime.now();
 * DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
 * String formatted = now.format(formatter);
 */
public class SectionNight04 {
    public static void main(String[] args) throws ParseException {
        // ========== 示例1：Date() 构造方法 ==========
        // 【⚠️ JDK 9+ 已标记为 @Deprecated，仅用于演示和学习】
        // 现代替代方案：Instant.now() 或 LocalDateTime.now()
        System.out.println("===== Date 基础（遗留 API，仅供参考） =====");
        @SuppressWarnings("deprecation")
        Date now = new Date();
        System.out.println("当前时间（Date()）：" + now);
        
        // ========== 示例2：Date(long date) 构造方法 ==========
        // 【⚠️ JDK 9+ 已标记为 @Deprecated，仅用于演示和学习】
        // 现代替代方案：Instant.ofEpochMilli(long)
        long timeMilli = System.currentTimeMillis();
        System.out.println("当前时间戳：" + timeMilli);
        
        @SuppressWarnings("deprecation")
        Date dateFromTimestamp = new Date(timeMilli);
        System.out.println("根据时间戳创建的 Date 对象：" + dateFromTimestamp);
        
        @SuppressWarnings("deprecation")
        Date epoch = new Date(0);
        System.out.println("纪元时间（时间戳为0）：" + epoch);
        
        // ========== 示例3：Date 类的常用方法 ==========
        System.out.println("\n===== Date 类的常用方法（遗留 API，仅供参考） =====");
        
        // getTime()：获取时间戳（仍推荐使用）
        System.out.println("getTime() 获取时间戳：" + now.getTime());
        
        // before() 和 after()：日期比较（仍推荐使用）
        @SuppressWarnings("deprecation")
        Date earlier = new Date(1000);
        @SuppressWarnings("deprecation")
        Date later = new Date(2000);
        System.out.println("earlier.before(later)：" + earlier.before(later));
        System.out.println("later.after(earlier)：" + later.after(earlier));
        
        // equals()：日期相等比较（仍推荐使用）
        @SuppressWarnings("deprecation")
        Date sameAsEarlier = new Date(1000);
        System.out.println("earlier.equals(sameAsEarlier)：" + earlier.equals(sameAsEarlier));
        
        // compareTo()：日期顺序比较（仍推荐使用）
        System.out.println("earlier.compareTo(later)：" + earlier.compareTo(later));
        System.out.println("later.compareTo(earlier)：" + later.compareTo(earlier));
        
        // setTime()：设置时间（仍推荐使用）
        now.setTime(5000);
        System.out.println("setTime(5000) 后：" + now);
        
        // toString()：转换为字符串（仍推荐使用）
        System.out.println("toString()：" + now.toString());

        // ========== 示例4：DateFormat 与 SimpleDateFormat 格式化 ==========
        // 【⚠️ SimpleDateFormat 不是线程安全的，JDK 26 推荐使用 DateTimeFormatter】
        System.out.println("\n===== DateFormat 格式化（遗留 API，仅供参考） =====");
        
        @SuppressWarnings("deprecation")
        Date date = new Date();

        // 使用默认格式化器
        DateFormat df1 = DateFormat.getInstance();
        System.out.println("默认格式化 (getInstance)：" + df1.format(date));
        
        // 使用 SimpleDateFormat 自定义格式（⚠️ 非线程安全）
        DateFormat df2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss EE");
        System.out.println("自定义格式 (yyyy-MM-dd HH:mm:ss EE)：" + df2.format(date));
        
        DateFormat df3 = new SimpleDateFormat("yyyy年MM月dd日 HH时mm分ss秒 EE");
        System.out.println("中文自定义格式：" + df3.format(date));
        
        // 使用 Locale 指定语言环境
        DateFormat df4 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss EE", Locale.US);
        System.out.println("英文环境 (Locale.US)：" + df4.format(date));
        
        DateFormat df5 = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);
        System.out.println("英文日期 (Locale.ENGLISH)：" + df5.format(date));
        
        DateFormat df6 = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINESE);
        System.out.println("中文日期 (Locale.CHINESE)：" + df6.format(date));
        
        // ========== 示例5：DateFormat 解析字符串为 Date ==========
        // 【⚠️ 需要处理 ParseException，现代 API 使用 DateTimeParseException】
        System.out.println("\n===== DateFormat 解析（遗留 API，仅供参考） =====");
        String dateStr = "2023-04-01 12:30:00";
        SimpleDateFormat parser = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date parsedDate = parser.parse(dateStr);
        System.out.println("解析 '" + dateStr + "' 得到：" + parsedDate);
        
        // ========================================================================
        // 以下示例为 JDK 26 推荐的现代 API（java.time 包）
        // 新代码应该只使用这些 API
        // ========================================================================
        
        // ========== 示例6：Java 8+ Instant（替代 Date） ==========
        System.out.println("\n===== Instant（现代 API，推荐） =====");
        
        // 获取当前时间戳（替代 Date）
        Instant nowInstant = Instant.now();
        System.out.println("当前时间 (Instant)：" + nowInstant);
        
        // 从时间戳创建 Instant（替代 new Date(long)）
        Instant epochInstant = Instant.ofEpochMilli(0);
        System.out.println("纪元时间 (Instant)：" + epochInstant);
        
        // Instant 转 LocalDateTime
        LocalDateTime localDateTime = LocalDateTime.ofInstant(nowInstant, ZoneId.systemDefault());
        System.out.println("Instant 转 LocalDateTime：" + localDateTime);
        
        // ========== 示例7：Java 8+ LocalDateTime ==========
        System.out.println("\n===== LocalDateTime（现代 API，推荐） =====");
        
        // 获取当前日期和时间
        LocalDateTime nowLocal = LocalDateTime.now();
        System.out.println("当前时间 (LocalDateTime)：" + nowLocal);
        
        // 获取当前日期（只有年月日）
        LocalDateTime today = LocalDateTime.now();
        System.out.println("当前日期 (LocalDateTime)：" + today.toLocalDate());
        
        // 获取当前时间（只有时分秒）
        System.out.println("当前时间 (LocalDateTime)：" + nowLocal.toLocalTime());
        
        // ========== 示例8：Java 8+ DateTimeFormatter（替代 SimpleDateFormat） ==========
        System.out.println("\n===== DateTimeFormatter（现代 API，强烈推荐） =====");
        
        // DateTimeFormatter 是线程安全的，替代 SimpleDateFormat
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formatted = nowLocal.format(formatter);
        System.out.println("DateTimeFormatter 格式化：" + formatted);
        
        // 解析字符串为 LocalDateTime
        LocalDateTime parsedLocal = LocalDateTime.parse("2023-04-01 12:30:00", formatter);
        System.out.println("DateTimeFormatter 解析：" + parsedLocal);
        
        // 使用预定义的格式化器
        DateTimeFormatter isoFormatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        System.out.println("ISO 格式：" + nowLocal.format(isoFormatter));
        
        // 使用 Locale
        DateTimeFormatter cnFormatter = DateTimeFormatter.ofPattern("yyyy年MM月dd日 HH:mm:ss");
        System.out.println("中文格式：" + nowLocal.format(cnFormatter));
        
        // ========== 示例9：时区处理（ZonedDateTime） ==========
        System.out.println("\n===== 时区处理（现代 API，推荐） =====");
        
        // 获取带时区的当前时间
        ZonedDateTime zonedNow = ZonedDateTime.now();
        System.out.println("当前时间 (系统默认时区)：" + zonedNow);
        
        // 指定时区
        ZonedDateTime tokyoTime = ZonedDateTime.now(ZoneId.of("Asia/Tokyo"));
        System.out.println("东京时间：" + tokyoTime);
        
        ZonedDateTime newYorkTime = ZonedDateTime.now(ZoneId.of("America/New_York"));
        System.out.println("纽约时间：" + newYorkTime);
        
        // ========== 示例10：日期时间运算 ==========
        System.out.println("\n===== 日期时间运算（现代 API，推荐） =====");
        
        LocalDateTime baseTime = LocalDateTime.now();
        System.out.println("基准时间：" + baseTime);
        System.out.println("加1天：" + baseTime.plusDays(1));
        System.out.println("减1小时：" + baseTime.minusHours(1));
        System.out.println("加30分钟：" + baseTime.plusMinutes(30));
        System.out.println("设置为当月第一天：" + baseTime.withDayOfMonth(1));
        
        // ========== 示例11：遗留代码与现代代码对照表 ==========
        System.out.println("\n===== 遗留代码 vs 现代代码对照 =====");
        System.out.println("创建当前时间：");
        System.out.println("  遗留：new Date() -> " + now);
        System.out.println("  现代：Instant.now() -> " + Instant.now());
        System.out.println("  现代：LocalDateTime.now() -> " + LocalDateTime.now());
        System.out.println("\n格式化：");
        System.out.println("  遗留：new SimpleDateFormat(\"yyyy-MM-dd\").format(date) -> " + new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        System.out.println("  现代：LocalDateTime.now().format(DateTimeFormatter.ofPattern(\"yyyy-MM-dd\")) -> " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
    }
}
