package My_Java_Lessons.Section7.No7_2.Example03;

/**
 * Message 类 - 演示 wait()、notify()、notifyAll() 方法
 * 
 * 经典场景：生产者 - 消费者模式
 * - 生产者线程：生产消息
 * - 消费者线程：消费消息
 * - 使用 wait/notify 协调两个线程的执行
 * 
 * ⚠️ 重要规则：
 * 1. wait()、notify()、notifyAll() 必须在 synchronized 方法或同步块中使用
 * 2. wait() 会释放锁，notify() 不释放锁
 * 3. wait() 需要用循环检查条件（防止虚假唤醒）
 * 4. 必须处理 InterruptedException 异常
 */
public class Message {
    private String message;        // 消息内容
    private boolean empty = true;  // 标记：是否有消息可消费（true 表示空，需要生产）
    
    /**
     * 生产方法 - 生产者调用
     * 
     * synchronized 关键字：
     * - 保证同一时间只有一个线程能执行此方法
     * - 这样 wait() 和 notify() 才能正常工作
     * 
     * @param msg 要生产的消息
     */
    public synchronized void produce(String msg) {
        // 如果还有消息没被消费（empty == false），生产者等待
        // 使用 while 循环而不是 if，防止虚假唤醒
        while (!empty) {
            try {
                wait();  // 生产者进入等待状态，释放锁
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        // 生产消息
        this.message = msg;
        this.empty = false;  // 标记为有消息了
        
        System.out.println("【生产者】生产了：" + msg);
        
        // 通知消费者（唤醒一个等待的线程）
        notify();
    }
    
    /**
     * 消费方法 - 消费者调用
     * 
     * @return 消费的消息内容
     */
    public synchronized String consume() {
        // 如果没有消息（empty == true），消费者等待
        while (empty) {
            try {
                wait();  // 消费者进入等待状态，释放锁
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        // 消费消息
        String msg = this.message;
        this.empty = true;  // 标记为已消费，可以生产下一条了
        
        System.out.println("【消费者】消费了：" + msg);
        
        // 通知生产者
        notify();
        
        return msg;
    }
    
    /**
     * 主方法 - 演示多线程版本
     */
    public static void main(String[] args) {
        System.out.println("=== 演示 wait()、notify() 方法（多线程版本）===\n");
        
        // 创建 Message 对象（共享资源）
        Message message = new Message();
        
        // 创建生产者线程
        Thread producerThread = new Thread(() -> {
            for (int i = 1; i <= 6; i++) {
                message.produce("消息" + i);
                
                // 模拟生产时间
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "生产者线程");
        
        // 创建消费者线程
        Thread consumerThread = new Thread(() -> {
            for (int i = 1; i <= 6; i++) {
                message.consume();
                
                // 模拟消费时间
                try {
                    Thread.sleep(150);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "消费者线程");
        
        // 启动线程
        producerThread.start();
        consumerThread.start();
        
        // 等待两个线程执行完成
        try {
            producerThread.join();
            consumerThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("\n=== 所有消息处理完成 ===");
        
        // 演示 notifyAll()
        System.out.println("\n=== 演示 notifyAll() 方法 ===");
        System.out.println("notify()  vs  notifyAll() 的区别：");
        System.out.println("- notify()：只唤醒一个等待的线程（由 JVM 决定）");
        System.out.println("- notifyAll()：唤醒所有等待的线程，让它们竞争锁");
        System.out.println("\n示例：如果有多个消费者线程在等待，");
        System.out.println("使用 notify() 只会唤醒其中一个，");
        System.out.println("使用 notifyAll() 会唤醒所有消费者。");
    }
}
