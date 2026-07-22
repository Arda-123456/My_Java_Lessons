package My_Java_Lessons.Section5;

public class SectionFive02 {
    public static void main(String[] args) {                                   //字符串的连接
        //连接字符串 符号 +
        String a = "我叫王先生";
        String b = "刚满十八岁";
        String c = a + "，" + b;
        String d = "家住在屎坑";
        String e = "我来做个自我介绍：";
        e += c;
        System.out.println("a=" + a);
        System.out.println("b=" + b);
        System.out.println("c=" + c);
        System.out.println("d=" + d);
        System.out.println("e=" + e);
        System.out.println("e+" + " "+" " + "+d=" + e + d);
        //字符串不可以直接分成两行，若换行需通过加号“+”连接
        System.out.println("I like Java");
        System.out.println("I like " +
                "Java");
        //使用concat()方法拼接字符串       tips：在java中方法与对象紧密相关，必须定义在类中，通过对象或类名调用（面向对象编程语言）；
        //                                   不同于结构化语言（C），函数是独立的代码单元。
        String f = "a,b,c,d,e,f,g,";
        String g = "h,i,j,k,l,m,n,";
        System.out.println(f.concat(g));
        System.out.println(f + g.concat("o,p,q,r,s,t,u,v,w,x,y,z"));


        //连接其他数据类型
        byte b1 = 1;
        short s1 = 1;
        int i1 = 1;
        long l1 = 1L;

        float f1 = 12.3f;
        double d1 = 12.34;

        char ch1 = 'a';

        boolean bl1 = true;
        boolean bl2 = false;
        System.out.println("大杂烩：" + b1 + " " + s1 + " " + i1 + " " + l1 + " " + f1 + " " + d1 + " " + bl1 + " " + bl2 + " " + f.concat("还有") + ch1);  //自动转换成字符串型输出
        System.out.println("通过圆括号改变运算优先级：" + (b1 + s1 + i1 + l1 + f1 + d1));
    }
}
