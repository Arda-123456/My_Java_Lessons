package My_Java_Lessons.Section13.No13_4;

/**
 * interrupt()中断机制演示
 *
 * 本类演示了使用Thread.interrupt()方法中断线程的方式：
 * 1. 线程在run()中通过while(true)无限循环执行任务
 * 2. 循环内使用 ThreadEchoServer.currentThread().isInterrupted() 检查中断标志位
 * 3. 当检测到中断标志时，break退出循环，线程自然结束
 *
 * interrupt()中断机制说明：
 * - interrupt()不会强制终止线程，只是设置线程的中断标志位为true
 * - 线程需要自行检查中断标志并决定是否退出（协作式中断）
 * - 如果线程正在sleep()/wait()/join()中，interrupt()会抛出InterruptedException
 *
 * 与volatile boolean标志位的对比：
 * - interrupt()是JDK提供的标准中断机制
 * - volatile boolean是自定义的协作式中断方式
 * - interrupt()在阻塞场景中更有效（能立即唤醒sleep/wait/join）
 */
public class InterruptedTest implements Runnable {

    @Override
    public void run() {
        // 无限循环执行任务，通过isInterrupted()检查是否被请求中断
        while (true) {
            System.out.println(Thread.currentThread().getName() + " 运行中...");

            // isInterrupted() 检查中断标志位（不清除标志位）
            // 如果其他线程调用了本线程的interrupt()方法，此方法返回true
            if (Thread.currentThread().isInterrupted()) {
                System.out.println(Thread.currentThread().getName() + " 检测到中断标志，准备退出");
                break;    // 退出循环，run()方法结束后线程自然终止
            }
        }
        System.out.println(Thread.currentThread().getName() + " 结束运行");
    }

    public static void main(String[] args) {
        // 1. 创建Runnable实现类对象
        InterruptedTest interruptedTest = new InterruptedTest();

        // 2. 创建线程并启动
        Thread thread = new Thread(interruptedTest, "工作线程");
        thread.start();

        // 3. 主线程休眠500毫秒，让工作线程运行一段时间
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 4. 主线程调用interrupt()设置工作线程的中断标志位
        // 工作线程在下一次循环中检测到标志位后会退出
        System.out.println(Thread.currentThread().getName() + "：请求中断工作线程");
        thread.interrupt();
    }
}
