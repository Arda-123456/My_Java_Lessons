package My_Java_Lessons.Section5;

public class SectionFive05 {
    public static void main(String[] args) {                                                  //可变字符串StringBuffer类
        //StringBuffer类是线程安全的可变字符串序列，一个类似于String类的字符串缓冲区。两者本质上一致，但前者执行效率更高。
        // StringBuffer类创建的字符串序列可修改，且实体容量会随着存放的字符串变化而变化。

        //创建StringBuffer类 以下sbf代表任意StringBuffer类型字符串
        StringBuffer sbf1 = new StringBuffer();                           //创建一个StringBuffer对象，无初始值
        StringBuffer sbf2 = new StringBuffer("A B C D E F G");            //创建一个StringBuffer对象并赋值
        StringBuffer sbf3 = new StringBuffer(64);                 //创建一个StringBuffer对象，初始容量为64个字符（默认16个字符）

        //append(); 方法可将参数转换成字符串，然后追加到此序列中 语法：sbf.append(obj); obj-任意数据类型的对象，如String、int、double、boolean等
        int a = 123456;
        double b = 12.34f;
        char c = '?';
        boolean d = true;
        String e = "大河之剑天上来";
        sbf1.append("I am sbf1:").append(a).append(b).append(c).append(d).append(e);
        System.out.println(sbf1);

        //setCharAt(int index,char ch); 方法修改指定索引处的字符 语法：sbf.setCharAt(index,ch) index-索引 ch-任意字符（替换原有字符）
        for (int i = 0; i < sbf2.length(); i++) {
            if (sbf2.charAt(i) == ' ')
                sbf2.setCharAt(i, '#');
        }
        System.out.println(sbf2);

        //insert(int offset,String str); 方法将字符串str插入到索引值为offset的位置上 语法：sbf.insert(offset,str)
        for (int i = 0; i < 27; i++) {
            if (i % 2 == 0)
                sbf2.insert(i, "^");
        }
        System.out.println(sbf2);

        //reverse(); 方法将原字符串序列进行反序 语法：sbf.reverse()
        StringBuffer sbf4 = sbf2.reverse();
        System.out.println(sbf4);

        //delete(int start,int end); 方法删/移除字符串中的字符，从索引start开始一直到end-1处，若end-1超出最大索引范围则一直到序列尾部，若start=end则不发生任何更改
        //语法：sbf.delete(start,end); start-起始索引（包含） end-结束索引（不包含）
        sbf1.delete(3,33);
        System.out.println(sbf1);

        //StringBuffer类中类似String类的方法
        StringBuffer sbf5 = new StringBuffer("红橙黄绿蓝靛紫");
        int l = sbf5.length();                                                 //获取字符串序列长度
        char ch = sbf5.charAt(3);                                              //获取索引为3的字符
        int index = sbf5.indexOf("黄绿蓝");                                     //获取"黄绿蓝"字符串所在的索引位置
        String substr = sbf5.substring(1,5);                                   //截取从索引1开始值索引5之间的字符串
        StringBuffer tmp = sbf5.replace(2,4,"*****");            //将从索引2开始至4之间的字符串序列替换成"*****"
        System.out.println(l+" "+ch+" "+index+" "+substr+" "+tmp);
    }
}
