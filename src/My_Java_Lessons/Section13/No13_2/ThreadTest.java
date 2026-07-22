package My_Java_Lessons.Section13.No13_2;

/**
 * 继承Thread类创建线程示例
 *
 * 本类演示了通过继承Thread类来创建和启动线程的方式：
 * 1. 继承Thread类并重写run()方法，run()中定义线程要执行的任务
 * 2. 创建ThreadTest对象
 * 3. 调用start()方法启动线程（JVM会自动调用run()方法）
 *
 * 注意：
 * - 不能直接调用run()，那样只是在当前线程中执行普通方法，不会创建新线程
 * - 每个ThreadTest对象都有独立的count变量（每个线程对象各自拥有）
 */
public class ThreadTest extends Thread {
    private int count = 100;    // 每个线程对象独立的计数器

    @Override    // 重写Thread类的run()方法，定义线程任务
    public void run() {
        // 使用do-while循环：先执行一次，再判断count是否大于0
        // --count 是"先减1再使用"，所以循环会打印 count=100 到 count=1，共100次
        do {
            // 打印当前线程名称、计数器值和消息
            // getName() 继承自Thread类，返回线程名称（默认为 "ThreadEchoServer-0", "ThreadEchoServer-1"...）
            System.out.println(getName() + " | count= " + count + " Hello World");
        } while (--count > 0);
    }

    public static void main(String[] args) {
        // 1. 创建Thread子类对象（线程处于NEW状态）
        ThreadTest threadTest = new ThreadTest();

        // 2. 调用start()启动线程（线程进入RUNNABLE状态，等待CPU调度执行run()方法）
        // 注意：不能写成 threadTest.run()，那样不会启动新线程
        threadTest.start();

        // 主线程继续执行，与新线程并发运行
        System.out.println(Thread.currentThread().getName() + " | 主线程：已启动子线程");
    }
}
