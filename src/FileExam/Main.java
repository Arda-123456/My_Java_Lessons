package FileExam;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("请输入a和b的值");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        sc.close();

        Calculate calculate = new Calculate();
        calculate.a = 1;
        calculate.b = 2;

        System.out.println(calculate.a);
        System.out.println(calculate.b);
        System.out.println(calculate.result);

        calculate.add(a, b);
        calculate.minus(a, b);
        calculate.multiply(a, b);
        calculate.division(a, b);

        System.out.println(calculate.c);
        System.out.println(calculate.d);
    }

}