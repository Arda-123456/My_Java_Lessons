第十九章 国际化
19.1Locale
19.1.1为什么需要Locale
19.1.2指定Locale
19.1.3默认Locale
19.1.4显示名字
19.2数字格式
19.2.1格式化数字值
19.2.2货币
19.3日期和时间
19.4排序和格式化
19.5消息格式化
19.6文本输入和输出
19.6.1文本文件
19.6.2行结束符
19.6.3控制台
19.6.4日志文件
19.6.5UTF-8字节顺序标志
19.6.6源文件的字符编码
19.7资源包
19.7.1定位资源包
19.7.2属性文件
19.7.3包类
19.8一个完整的例子
19.9难点解答
19.9.1ResourceBundle的回退机制是什么？
当请求一个特定Locale的资源包时，Java按照以下顺序查找：language_country_variant → language_country → language → 默认Locale → 根资源包。
例如请求zh_CN_BEIJING，依次查找：XXX_zh_CN_BEIJING.properties → XXX_zh_CN.properties → XXX_zh.properties → 默认Locale对应文件 →
XXX.properties。这种机制允许通用的语言翻译放在父包中，特定地区的差异放在子包中。
19.9.2为什么需要Collator而不是直接用String.compareTo()？
String.compareTo()基于Unicode编码值比较字符，这对于英文字母有效，但对于中文、日文等语言会产生错误的排序结果。Collator是语言敏感的字符串
比较器，它按照特定语言的字典顺序排序。例如中文按拼音排序、德语按变音符号规则排序。
19.10小结及补充
