package My_Java_Lessons.Section5;

public class SectionFive04 {
    public static void main(String[] args) {                                   //字符串的操作
        //创建字符串 以下str代表任意字符串
        String demo1 = "202505201314";                     //2025年5月20日13时14分
        String demo2 = "baidu.com;bilibili.com;douyin.com;taobao.com;ctrip.com";    //一些网址
        String demo3 = "A b C d E f G h I j K l M n O p Q r S t U v W x Y z";
        String demo4 = "  ???  ";


        //substring(); 方法截取字符串 语法：str.substring(beingIndex)/str.substring(beingIndex,endIndex) beingIndex-起始索引 endIndex-结束索引
        String year = demo1.substring(0, 4);
        String month = demo1.substring(5, 7);
        String day = demo1.substring(8);                             //从当前位置开始截取到字符串末尾
        System.out.println("截取年：" + year + "截取月：" + month + "截取日：" + day);

        //replace(); 方法可以实现将指定的字符序列替换成新的字符序列 语法：replace(oldStr,newStr); oldStr-将要被替换的字符序列（旧） newStr-替换后的字符序列（新）
        String rep1 = demo1.replace("2025", "2026");
        String rep2 = demo1.replaceAll("\\d", "?");             //支持正则化表达式,此处"\\d"代表任意数字 正则化表达式详见java.util.regx包
        String rep3 = demo1.replaceFirst("2", "1");             //仅替换一次
        System.out.println(" " + rep1 + " " + rep2 + " " + rep3);

        //split(); 方法可以根据给定的分隔符对字符串进行拆分，支持正则表达式，最后返回一个字符串数组 语法：str.split(regex) regex-分割符表达式
        String[] spl1 = demo2.split(";");                            //使用limit值限制分割的份数：str.split(regex,limit);
        for (int i = 0; i < spl1.length; i++) {
            System.out.println("索引第" + i + "的元素是：" + spl1[i]);
        }
        //toLowerCase(); toUpperCase();  语法：str.toLowerCase(); str.toUpperCase();
        //上述方法可以将字符串中的所有字符全部转换成小写/大写，若字符串中没有应该被转换的字符则将原字符串返回，否则将返回一个新的字符串且转置后的新字符串长度与原字符串相同
        String tlc = demo3.toLowerCase();
        String tuc = demo3.toUpperCase();
        System.out.println("原字符串：" + demo3);
        System.out.println("小写转置：" + tlc);
        System.out.println("无效转置（小写）：" + demo1.toLowerCase() + "无效转置（大写）：" + demo1.toUpperCase());

        //trim(); 方法可以将字符串首尾处的空格内容都删除 语法：str.trim();
        System.out.println("原字符串："+demo4+"删除首尾的空格："+demo4.trim());

        //eqals(); 方法可以比较两个字符串对象的内容是否相等，注意：当且仅当字符串不为null，被比较的字符串内容相同时结果才为true 语法：str1.eqals(str2);
        // == 与 .eqals(); 判断区别的成因：字符串创建时会在内存的堆/栈中保存，故不同字符串创建保存的位置在不同的内存地址当中。
        // == 比较时会判断内存地址，地址不同的对象比较结果必然不同。而 .eqals(); 仅判断字面值
        String a = null;
        String b = "Hello World!";                              //引用字符串
        String c = new String("Hello World!");          //创建字符串对象（已实例化）
        String d = b;
        String e = c;                                           //简单声明
        String f = new String(b);                               //创建字符串对象（已实例化）
        System.out.println(a == b);                                     //空值判断

        try {
            System.out.println(a.equals(b));                              //将抛出空指针异常
        } catch (Exception ex) {
            System.out.println("空指针异常：java.lang.NullPointerException: Cannot invoke \"String.equals(Object)\" because \"a\" is null\n" +
                    "\tat SectionFive04.main(SectionFive04.java:50)");    //异常提示
            ex.printStackTrace();                                         //输出异常信息
        }

        System.out.println(b == c);                                       //两个字符串指向的内存地址（对象/堆地址）不一致
        System.out.println(b.equals(c));                                  //两个字符串字面值比较

        //引用字符串 创建时字符串常量存放在栈当中 执行时java虚拟机会在堆中自动创建一个匿名字符串对象new String();并指向字符串常量，地址交给字符串a,b,c等引用
        System.out.println(b == d);       //在常量区中发现有相同的字符串常量，直接将该常量的匿名对象交给b引用。此时b和d、c和e、d和e均指向同一匿名对象（堆地址一致）
        System.out.println(b.equals(d));  //字面值一致，故为true
        System.out.println(c == e);       //字面值和内存地址均一直（同一匿名对象）故为true
        System.out.println(c.equals(e));
        System.out.println(d == e);
        System.out.println(d.equals(e));

        System.out.println(b == f);       //创建了新的字符串对象，故地址不一致
        System.out.println(b.equals(f));

        String demo5 = "ABC";
        String demo6 = "abc";
        System.out.println(demo5.equalsIgnoreCase(demo6));                        //忽略大小写的比较
    }
}
