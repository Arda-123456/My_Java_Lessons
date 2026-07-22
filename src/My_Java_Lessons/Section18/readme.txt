第十八章 日期和时间API
18.1时间线
18.2本地日期
18.3时区时间
18.4格式化和解析
18.5难点解答
18.5.1LocalDate和Date有什么区别？
Date是可变的（mutable）且非线程安全的，内部用毫秒时间戳表示，getYear()返回的是减去1900的值，月份从0开始，设计混乱。LocalDate是不可变的
（immutable）且线程安全的，语义清晰（年/月/日），是Java 8引入的现代API。新项目应优先使用java.time包。
18.5.2Duration和Period的区别？
Duration表示基于时间的精确时间量（秒/纳秒），适用于两个时间点之间的差值计算。Period表示基于日期的时间量（年/月/日），适用于两个日期之间的差值。
例如：两个LocalDateTime之间用Duration，两个LocalDate之间用Period。
18.5.3withZoneSameInstant和withZoneSameLocal有什么区别？
withZoneSameInstant保持同一世界时刻转换时区（上海12:00→东京13:00），用于跨时区会议、航班时刻。withZoneSameLocal保持本地时间只换标签
（上海12:00→东京12:00），用于用户切换时区设置。日常开发中withZoneSameInstant更常用。
18.6小结及补充
18.1小结：Instant表示时间线上的精确点（纳秒精度），Duration表示两个Instant之间的精确时间量（秒+纳秒）。
Duration不支持年/月/日计算，Duration.toString()输出ISO 8601格式（如PT10S、PT2H）。Instant是新旧API转换的关键桥梁：
Date→toInstant()→新API，LocalDateTime→atZone().toInstant()→Date。java.sql.Date/Timestamp也有valueOf()/toLocalDate()互转方法。
LocalTime表示不带时区的时间（时:分:秒.纳秒），用于表示营业时间、会议时间等每日时刻。

18.2小结：LocalDate表示不带时区的日期（年-月-日），所有修改方法（plusDays等）返回新对象（不可变性）。
Period表示基于日期的时间量（年-月-日），用于计算两个LocalDate之间的差。月份自动调整（如1月31日+1月=2月29日）。
TemporalAdjusters提供大量预定义日期调整器（firstDayOfMonth/lastDayOfMonth/next(DayOfWeek)等），TemporalAdjuster是函数式接口，
可用lambda自定义业务规则（如跳过周末的下一个工作日）。

18.3小结：ZonedDateTime=LocalDateTime+ZoneId，表示带时区的完整时间。withZoneSameInstant()保持同一世界时刻
转换时区（跨时区会议/航班），withZoneSameLocal()保持本地时间只换标签（用户切换时区设置）。

18.4小结：DateTimeFormatter替代旧的SimpleDateFormat（线程安全）。ofPattern自定义格式（yyyy/MM/dd HH:mm:ss），
ofLocalizedDateTime(FormatStyle)本地化格式。parse()将字符串转为日期对象，format()将日期对象转为字符串。
格式符号速查：y=年 M=月 d=日 H=时(24h) h=时(12h) m=分 s=秒 E=星期 a=上午/下午。