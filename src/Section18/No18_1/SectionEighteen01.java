package Section18.No18_1;

public class SectionEighteen01 {
    /**
     * 第十八章 日期和时间 API
     *
     * Java中日期和时间的发展历程：
     * 1. java.util.Date
     * 2. java.util.Calendar
     * 3. java.text.SimpleDateFormat
     * 4. java.time包（Java 8引入）
     *
     * 18.1 时间线
     * Java的Date和Time API规范要求Java使用的日期和时间API必须符合ISO 8601标准。
     * 1.日期格式为：YYYY-MM-DD
     * 2.时间格式为：HH:MM:SS
     * 3.时间戳格式为：YYYY-MM-DD HH:MM:SS
     * 4.时区格式为：YYYY-MM-DD HH:MM:SS Z
     *
     * 每天86400秒
     * 每天正午与官方时间精确匹配
     * 在其他时间点上，以精确定义的方式与官方时间精确匹配
     * 在其他时区，正午与官方时间的偏差不超过1秒
     *
     * 获取当前时刻
     * java.time.Instant
     * 常用方法
     * 1. now()：获取当前时间的Instant
     * 2. ofEpochSecond(long epochSecond)：从时间戳获取Instant
     * 3. ofEpochSecond(long epochSecond, int nanoOfSecond)：从时间戳和纳秒数获取Instant
     * 4. ofEpochMilli(long epochMilli)：从毫秒时间戳获取Instant
     * 5. toString()：返回ISO 8601格式的字符串
     *
     * java.time.Duration
     * 常用方法
     * 1. between(Temporal start, Temporal end)：计算两个时间点之间的Duration
     * 2. ofSeconds(long seconds)：创建一个表示指定秒数的Duration
     * 3. ofSeconds(long seconds, long nanos)：创建一个表示指定秒数和纳秒数的Duration
     * 4. toString()：返回ISO 8601格式的字符串
     */
}
