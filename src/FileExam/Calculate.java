package FileExam;

public class Calculate {                                            //实例代码：计算类
    public int a;
    public int b;
    public int c;
    public int d;
    public int result;

    void add(int x, int y) {
        result = x + y;
        System.out.println(result);
    }

    void minus(int x, int y) {
        result = x - y;
        System.out.println(result);
    }

    void multiply(int x, int y) {
        result = x * y;
        System.out.println(result);
    }

    void division(int x, int y) {
        if (y >= 0) {
            result = x / y;
            System.out.println(result);
        } else {
            IO.println("除数不合法！请输入大于0的除数");
        }
    }

    Calculate() {
        a = 1;
        b = 1;
        c = 1;
        d = 1;
        System.out.println();
    }
}