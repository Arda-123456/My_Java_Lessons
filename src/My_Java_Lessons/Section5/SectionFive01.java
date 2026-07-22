package My_Java_Lessons.Section5;

public class SectionFive01 {
    public static void main(String[] args) {                    //String类
        //字符串是常量，它们可以显示任何文字信息，字符串的值在创建之后不能更改。在Java中单引号中的内容''表示字符，双引号""中的内容表示字符串
        //字符：'a' 字符串："abc"
        //String a;                                          //声明字符串
        //String b,c;

        //创建字符串
        //1.引用字符串常量
        String name = "王先生";
        String minnong = "锄禾日当午，汗滴禾下土。谁知盘中餐，粒粒皆辛苦";

        String a;
        a = "红小姐";

        String b, c;
        b = "橙小姐";
        c = "黄小姐";

        //2.利用构造方法实例化
        String d = new String("绿小姐");
        String e = new String(d);                                      //使用已有字符串变量实例化
        String e1 = e;                                                 //上一行代码等效（实参）

        //3.利用字符数组实例化
        char[] charArray1 = {'t', 'i', 'm', 'e'};
        String f = new String(charArray1);

        //4.提取字符串数组中的一部分创建字符串对象
        char[] charArray2 = {'零', '壹', '贰', '叁', '肆', '伍', '陆', '柒', '捌', '玖', '拾'};
        String g = new String(charArray2, 2, 3);             //从索引（offset）2的位置提取数量（count）3个元素

        System.out.println("a=" + a);
        System.out.println("b=" + b);
        System.out.println("c=" + c);
        System.out.println("d=" + d);
        System.out.println("e=" + e);
        System.out.println("f=" + f);
        System.out.println("g=" + g);
        System.out.println("name=" + name);
    }
}
