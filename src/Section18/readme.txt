第十八章 日期和时间API
18.1时间线
18.2本地日期
18.3日期调整器
18.4本地时间
18.5时区时间
18.6格式化和解析
18.7与遗留代码的互操作
18.8难点解答
18.8.1LocalDate和Date有什么区别？
Date是可变的（mutable）且非线程安全的，内部用毫秒时间戳表示，getYear()返回的是减去1900的值，月份从0开始，设计混乱。LocalDate是不可变的
（immutable）且线程安全的，语义清晰（年/月/日），是Java 8引入的现代API。新项目应优先使用java.time包。
18.8.2Duration和Period的区别？
Duration表示基于时间的精确时间量（秒/纳秒），适用于两个时间点之间的差值计算。Period表示基于日期的时间量（年/月/日），适用于两个日期之间的差值。
例如：两个LocalDateTime之间用Duration，两个LocalDate之间用Period。
18.9小结及补充
