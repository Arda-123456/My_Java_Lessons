package My_Java_Lessons.Section5;

public class SectionFive03 {
    public static void main(String[] args) {                                   //提取字符串信息
        //创建字符串 以下str代表任意字符串
        String demo1 = "A B C D E F G H I J K L M N O P Q R S T U V W X Y Z";       //空格也算字符串的内容
        String demo2 = "0123456789";
        String demo3 = "红橙黄绿蓝靛紫";


        //length(); 方法获取字符串长度 语法：str.length();
        int l1 = demo1.length();
        int l2 = demo2.length();
        int l3 = demo3.length();
        System.out.println(l1 + " " + l2 + " " + l3);

        //charAt(); 方法获取指定索引的字符串 语法：str.charAt(index); index-要获取的索引位置
        char c1 = demo1.charAt(0);
        char c2 = demo2.charAt(1);
        char c3 = demo3.charAt(2);
        System.out.println(c1 + " " + c2 + " " + c3);

        //indexOf(); 方法获取搜索的字符或字符串在字符串中首次出现的索引位置，有结果则返回索引值，无结果则返回-1 语法：str.indexOf(sub) sub-搜索的内容（submit）
        int sub1 = demo1.indexOf('e');                          //查字符
        int sub2 = demo2.indexOf("567");                       //查字符串
        int sub3 = demo3.indexOf('黑', 1);        //str.indexOF(sub,fromIndex) fromIndex-从指定的索引位置开始往后查询
        int sub4 = demo1.lastIndexOf('e');                  //lastIndexOf(); 方法用于获取最后一次出现的索引
        int sub5 = demo2.lastIndexOf('3');
        int sub6 = demo3.lastIndexOf('白', 3);    //str.lastIndexOF(sub,fromIndex) fromIndex-从指定的索引位置开始往前查询
        System.out.println(sub1 + " " + sub2 + " " + sub3);
        System.out.println(sub4 + " " + sub5 + " " + sub6);

        //startsWith(); 方法判断字符串是否以指定内容开始，该方法返回值是boolean类型 语法：str.startsWith(prefix) prefix-作为前缀的字符串
        boolean st1 = demo1.startsWith("a");               //相同则返回true
        boolean st2 = demo1.startsWith("z");               //不同则返回false
        System.out.println(st1 + " " + st2);

        //endWith(); 方法判断字符串是否以指定内容结束，该方法返回值是boolean类型 语法：str.endWith(suffix) suffix-指定后缀的字符串
        boolean ed1 = demo1.endsWith("z");               //相同则返回true
        boolean ed2 = demo1.endsWith("a");               //不同则返回false
        System.out.println(ed1 + " " + ed2);

        //toCharArray(); 方法可以将一个字符串转化为一个字符数组 语法：str.toCharArray();
        char[] chars1 = demo1.toCharArray();
        char[] chars2 = demo2.toCharArray();
        char[] chars3 = demo3.toCharArray();
        for (char c : chars1) System.out.print(c + " ");                          //使用foreach循环遍历字符串数组并输出
        System.out.println();                                                     //换行
        for (char c : chars2) System.out.print(c + " ");                          //其等效于：for (int i =1;i<chars1.length;i++)
        System.out.println();
        for (char c : chars3) System.out.print(c + " ");
        System.out.println();

        //contains(); 方法可以判断字符串是否包含指定的内容 语法：str.contains(string); string-查询的子字符串
        boolean cond1 = demo1.contains("a");                              //可使用indexOf();方法实现相同效果：若存在→返回索引位置，若不存在→返回-1
        boolean cond2 = demo2.contains("?");
        System.out.println(cond1 + " " + cond2);
    }
}
