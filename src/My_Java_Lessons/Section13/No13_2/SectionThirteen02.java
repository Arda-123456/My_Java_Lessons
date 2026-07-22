package My_Java_Lessons.Section13.No13_2;

public class SectionThirteen02 {
    /**
     * 13.2 实现线程的两种方式
     * Java提供了两种方式实现线程，分别为继承java.lang.Thread类和实现java.lang.Runnable接口。
     *
     *
     * ==============================================================================
     * 13.2.1 继承Thread类
     * ==============================================================================
     *
     * Thread类是java.lang包中的一个类，Thread类的对象用来代表线程，通过继承Thread类创建，启动并执行一个线程的步骤如下：
     * 1. 创建Thread类的子类，并重写run()方法，run()方法中定义线程要执行的任务代码。
     * 2. 创建Thread类的子类对象。
     * 3. 调用Thread类的start()方法启动线程（启动之后会自动调用覆写的run()方法执行线程任务）。
     *
     * Thread类常用的构造方法如下：
     * ThreadEchoServer()                              创建一个新的线程对象。
     * ThreadEchoServer(Runnable target)               创建一个新线程，该线程将运行target的run()方法。
     * ThreadEchoServer(Runnable target, String name)  创建一个新线程，该线程将运行target的run()方法，name为线程名称。
     * ThreadEchoServer(String name)                   创建一个新线程，name为线程名称。
     *
     * 继承Thread类创建一个新线程的语法如下：
     * class MyThread extends ThreadEchoServer {
     *     @Override
     *     public void run() {
     *         // 线程要执行的任务代码
     *     }
     * }
     *
     * Thread类的常用方法如下（已去重，标注了静态/实例方法）：
     * | 方法名                         | 返回值   | 类型 | 描述
     * |-------------------------------|---------|------|------
     * | start()                       | void    | 实例 | 启动线程，JVM会自动调用run()方法
     * | run()                         | void    | 实例 | 线程要执行的任务代码（由子类重写）
     * | getName()                     | String  | 实例 | 获取线程名称
     * | setName(String name)          | void    | 实例 | 设置线程名称
     * | threadId()                    | long    | 实例 | 获取线程的唯一标识符（JDK 19+，替代已弃用的 getId()）
     * | getPriority()                 | int     | 实例 | 获取线程优先级（1~10，默认5）
     * | setPriority(int priority)     | void    | 实例 | 设置线程优先级
     * | getState()                    | State   | 实例 | 获取线程状态（NEW/RUNNABLE/BLOCKED/WAITING/TERMINATED）
     * | isAlive()                     | boolean | 实例 | 判断线程是否还存活（是否已启动且未终止）
     * | isDaemon()                    | boolean | 实例 | 判断线程是否为守护线程
     * | setDaemon(boolean daemon)     | void    | 实例 | 设置线程是否为守护线程（必须在start()前调用）
     * | join()                        | void    | 实例 | 等待该线程执行完毕
     * | join(long millis)             | void    | 实例 | 等待该线程执行完毕，最多等待指定毫秒
     * | interrupt()                   | void    | 实例 | 中断线程（设置中断标志）
     * | isInterrupted()               | boolean | 实例 | 判断该线程是否被中断
     * | interrupted()                 | boolean | 静态 | 判断当前线程是否被中断，并清除中断标志
     * | yield()                       | void    | 静态 | 提示线程调度器让出当前线程，让其他同优先级线程有机会执行
     * | sleep(long millis)            | void    | 静态 | 使当前线程休眠指定毫秒数（抛出InterruptedException）
     * | currentThread()               | ThreadEchoServer  | 静态 | 获取当前正在执行的线程对象
     *
     * 当一个类继承了Thread类之后，该类就成为一个线程类，就需要在线程类中重写run()方法，并将实现线程任务/功能的代码写在run()方法中。然后调用
     * Thread类的start()方法启动线程，线程启动后会自动调用覆写的run()方法执行线程任务。
     * run()方法必须使用以下格式定义：
     * public void run() {
     *     // 线程要执行的任务代码
     * }
     *
     * 注意：
     * 1. run()方法不能直接调用，必须通过start()方法启动线程，否则线程不会启动，run()方法只是线程要执行的任务代码。
     *    直接调用run()只是在当前线程中执行一个普通方法，不会创建新线程。
     * 2. Java虚拟机调用Java程序的main()方法时，就启动了主线程。main()方法是Java程序的入口点。如果程序员想启动其他线程，那么需要通过创建
     *    Thread类的子类对象并调用start()方法来实现。
     *
     *
     * ==============================================================================
     * 13.2.2 实现Runnable接口
     * ==============================================================================
     *
     * 如果当前类不仅要继承其他类（非Thread类），还要实现多线程，那么该如何处理呢？继承Thread类肯定不行，因为Java不支持多继承。在这种
     * 情况下，只能通过实现Runnable接口来实现多线程。
     *
     * 实现Runnable接口的语法如下：
     * class MyRunnable implements Runnable {
     *     @Override
     *     public void run() {
     *         // 线程要执行的任务代码
     *     }
     * }
     *
     * 说明：从Java API中可以发现，Thread类已经实现了Runnable接口，所以Thread类可以作为Runnable接口的实现类。Thread类的run()方法正是
     * Runnable接口的run()方法的具体实现。
     *
     * 实现Runnable接口的程序需要创建一个Thread类对象，并将Runnable接口的实现类对象作为参数传递给Thread类的构造方法中，然后调用Thread类
     * 的start()方法启动线程。Thread类中有以下构造方法：
     * ThreadEchoServer(Runnable target)               创建一个新线程，该线程将运行target的run()方法。
     * ThreadEchoServer(Runnable target, String name)  创建一个新线程，该线程将运行target的run()方法，name为线程名称。
     *
     * 使用实现Runnable接口的方式创建线程的步骤如下：
     * 1. 创建Runnable接口的实现类，并重写run()方法，run()方法中定义线程要执行的任务代码。
     * 2. 创建Runnable接口的实现类对象。
     * 3. 创建Thread类对象，并将Runnable接口的实现类对象作为参数传递给Thread类的构造方法中。
     * 4. 调用Thread类的start()方法启动线程（启动之后会自动调用覆写的run()方法执行线程任务）。
     *
     * 通过Runnable接口创建线程的流程如下：
     * 定义实现类(implements Runnable) → 创建实现类对象 → 传入Thread构造方法 → 调用start() → 自动执行run()
     *
     *
     * ==============================================================================
     * 两种方式的对比
     * ==============================================================================
     *
     * | 对比项     | 继承Thread类                    | 实现Runnable接口                    |
     * |-----------|--------------------------------|-------------------------------------|
     * | 多继承     | 不支持（Java单继承限制）         | 支持（可以同时继承其他类）            |
     * | 代码耦合   | 线程类和任务代码耦合在一起       | 任务代码与线程类分离                  |
     * | 资源共享   | 每个线程对象独立，不便于共享资源  | 多个线程可以共享同一个Runnable对象   |
     * | 推荐程度   | 不推荐（局限性大）              | 推荐（更灵活，符合面向接口编程思想）   |
     *
     * 此外，Java 8+ 可以使用Lambda表达式简化Runnable的实现：
     * ThreadEchoServer thread = new ThreadEchoServer(() -> {
     *     // 线程任务代码
     * });
     * thread.start();
     */

    // ============================= 方式一：继承Thread类 =============================

    /**
     * 自定义线程类，继承Thread并重写run()方法
     */
    static class MyThread extends Thread {
        public MyThread(String name) {
            super(name);    // 调用Thread(String name)构造方法设置线程名称
        }

        @Override
        public void run() {
            // getName() 获取线程名称，currentThread() 获取当前执行的线程
            for (int i = 1; i <= 3; i++) {
                System.out.println("[" + getName() + "] 第 " + i + " 次执行");
                try {
                    Thread.sleep(100);    // sleep() 是静态方法，使当前线程休眠100毫秒
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    // ============================= 方式二：实现Runnable接口 =============================

    /**
     * 自定义Runnable实现类，重写run()方法
     */
    static class MyRunnable implements Runnable {
        @Override
        public void run() {
            // 注意：Runnable不是Thread的子类，不能直接调用getName()
            // 需要通过 ThreadEchoServer.currentThread().getName() 获取当前线程名称
            for (int i = 1; i <= 3; i++) {
                System.out.println("[" + Thread.currentThread().getName() + "] 第 " + i + " 次执行");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args) {
        // ======================================================================
        // 示例1：继承Thread类创建线程
        // 说明：创建Thread子类对象，调用start()启动线程
        // ======================================================================
        System.out.println("===== 示例1：继承Thread类 =====");

        MyThread t1 = new MyThread("线程A");    // 创建线程对象并设置名称
        MyThread t2 = new MyThread("线程B");

        // start() 启动线程，JVM会自动调用run()方法
        // 注意：不能直接调用run()，那样只是在当前线程中执行普通方法，不会创建新线程
        t1.start();
        t2.start();

        // ======================================================================
        // 示例2：实现Runnable接口创建线程
        // 说明：创建Runnable实现类对象，传入Thread构造方法，调用start()
        // ======================================================================
        System.out.println("\n===== 示例2：实现Runnable接口 =====");

        MyRunnable runnable = new MyRunnable();       // 创建Runnable实现类对象

        // 将同一个Runnable对象传给多个Thread，实现资源共享
        Thread t3 = new Thread(runnable, "线程C");
        Thread t4 = new Thread(runnable, "线程D");

        t3.start();
        t4.start();

        // ======================================================================
        // 示例3：Lambda表达式简化Runnable（Java 8+）
        // 说明：Runnable是函数式接口（只有一个run()方法），可以用Lambda简化
        // ======================================================================
        System.out.println("\n===== 示例3：Lambda表达式（Java 8+） =====");

        // 传统写法：
        // ThreadEchoServer t5 = new ThreadEchoServer(new Runnable() {
        //     @Override
        //     public void run() {
        //         System.out.println("匿名内部类线程: " + ThreadEchoServer.currentThread().getName());
        //     }
        // });

        // Lambda写法（推荐）：
        Thread t5 = new Thread(() -> {
            System.out.println("Lambda线程: " + Thread.currentThread().getName());
        }, "Lambda线程");
        t5.start();

        // ======================================================================
        // 等待所有线程执行完毕
        // ======================================================================
        try {
            t1.join();    // join() 使主线程等待t1执行完毕
            t2.join();
            t3.join();
            t4.join();
            t5.join();
            System.out.println("\n所有线程执行完毕！");
            System.out.println("主线程 " + Thread.currentThread().getName() + " 结束");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
