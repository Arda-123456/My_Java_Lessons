package My_Java_Lessons.Section7.No7_2.Example03;

/**
 * 所有类的父类 -- Object 类
 * <p>
 * 在开始学习使用 class 关键字定义类时，就应用到了继承原理。因为在 Java 中，所有的类都是直接或间接继承了 java.lang.Object 类。
 * Object 类是比较特殊的类，它是所有类的父类，是 Java 类层中的最高层类。
 * 当创建一个类时，除非已经显式地指定要从其他类继承，否则默认都是从 java.lang.Object 类继承而来的，所以 Java 中的每个类都源于 java.lang.Object 类。
 * 如 String、Integer 等类都是继承于 Object 类。除此之外，自定义的类也都继承于 Object 类。
 * 由于所有类都是 Object 类的子类，所以在定义类时省略了 extends Object 语句。
 *
 * @author 教学示例
 * @version 1.0
 */
public class Example03 {

    /**
     * Object 类的主要方法详解
     *
     * Object 类是所有 Java 类的根父类，它定义了以下重要方法：
     *
     * 1. clone() - 对象克隆
     *    - 功能：创建并返回对象的副本
     *    - 语法：protected native Object clone() throws CloneNotSupportedException
     *    - 用途：实现对象的浅拷贝
     *    - 注意：需要实现 Cloneable 接口
     *
     *    示例代码：
     *    ```java
     *    class Person implements Cloneable {
     *        String name;
     *        int age;
     *
     *        @Override
     *        protected Object clone() throws CloneNotSupportedException {
     *            return super.clone();
     *        }
     *    }
     *
     *    Person p1 = new Person();
     *    p1.name = "张三";
     *    p1.age = 25;
     *
     *    Person p2 = (Person) p1.clone();  // 创建副本
     *    System.out.println(p2.name);  // 输出：张三
     *    ```
     */

    /**
     * 2. finalize() - 垃圾回收前的清理（已标记移除）
     *    - 功能：在垃圾回收器回收对象之前调用
     *    - 语法：protected void finalize() throws Throwable
     *    - 用途：释放系统资源（如文件、网络连接等）
     *    - 注意：Java 9 已标记为 @Deprecated，JDK 18 起标记为 @Deprecated(forRemoval=true)，
     *            意味着该方法将来会被移除，不应在任何新代码中使用
     *    - 替代方案：try-with-resources（推荐）、Cleaner API（JDK 9+）
     *
     *    示例代码：
     *    ```java
     *    class Resource {
     *        @Override
     *        protected void finalize() throws Throwable {
     *            System.out.println("资源正在被回收...");
     *            // 释放资源
     *        }
     *    }
     *
     *    Resource res = new Resource();
     *    res = null;  // 使对象可被回收
     *    System.gc();  // 建议 JVM 进行垃圾回收
     *    ```
     */

    /**
     * 3. equals(Object obj) - 对象比较
     *    - 功能：判断当前对象与指定对象是否相等
     *    - 语法：public boolean equals(Object obj)
     *    - 用途：对象内容的比较（需要重写）
     *    - 默认实现：比较对象引用（与 == 相同）
     *
     *    示例代码：
     *    ```java
     *    class Student {
     *        String name;
     *        int id;
     *
     *        @Override
     *        public boolean equals(Object obj) {
     *            if (this == obj) return true;
     *            if (obj == null || getClass() != obj.getClass()) return false;
     *            Student student = (Student) obj;
     *            return id == student.id && name.equals(student.name);
     *        }
     *    }
     *
     *    Student s1 = new Student("张三", 1001);
     *    Student s2 = new Student("张三", 1001);
     *    System.out.println(s1.equals(s2));  // 输出：true
     *    ```
     */

    /**
     * 4. hashCode() - 哈希码
     *    - 功能：返回对象的哈希码值
     *    - 语法：public native int hashCode()
     *    - 用途：配合哈希表（如 HashMap、HashSet）使用
     *    - 约定：equals() 相等的对象，hashCode() 必须相同
     *
     *    示例代码：
     *    ```java
     *    class Users {
     *        String name;
     *        int age;
     *
     *        @Override
     *        public int hashCode() {
     *            return name.hashCode() + age;
     *        }
     *
     *        @Override
     *        public boolean equals(Object obj) {
     *            if (obj instanceof Person) {
     *                Person p = (Person) obj;
     *                return name.equals(p.name) && age == p.age;
     *            }
     *            return false;
     *        }
     *    }
     *
     *    Person p1 = new Person("张三", 25);
     *    Person p2 = new Person("张三", 25);
     *    System.out.println(p1.hashCode());  // 输出：哈希值
     *    System.out.println(p1.equals(p2));  // 输出：true
     *    ```
     */

    /**
     * 5. toString() - 字符串表示
     *    - 功能：返回对象的字符串表示形式
     *    - 语法：public String toString()
     *    - 用途：调试、日志输出
     *    - 默认实现：类名@哈希码（十六进制）
     *    - 示例：Example03@15db9742
     *
     *    示例代码：
     *    ```java
     *    class Book {
     *        String title;
     *        String author;
     *
     *        @Override
     *        public String toString() {
     *            return "Book{title='" + title + "', author='" + author + "'}";
     *        }
     *    }
     *
     *    Book book = new Book();
     *    book.title = "Java 编程思想";
     *    book.author = "Bruce Eckel";
     *
     *    System.out.println(book);  // 自动调用 toString()
     *    // 输出：Book{title='Java 编程思想', author='Bruce Eckel'}
     *
     *    // 默认实现（未重写时）：
     *    // Book@15db9742
     *    ```
     */

    /**
     * 6. getClass() - 获取运行时类
     *    - 功能：返回对象的运行时类
     *    - 语法：public final native Class<?> getClass()
     *    - 用途：反射、获取类信息
     *    - 注意：final 方法，不能重写
     *
     *    示例代码：
     *    ```java
     *    class Dog {
     *        String name;
     *    }
     *
     *    Dog dog = new Dog();
     *    Class<?> clazz = dog.getClass();
     *
     *    System.out.println(clazz.getName());    // 输出：Dog
     *    System.out.println(clazz.getSimpleName()); // 输出：Dog
     *
     *    // 获取父类
     *    Class<?> superClass = clazz.getSuperclass();
     *    System.out.println(superClass.getName()); // 输出：java.lang.Object
     *    ```
     */

    /**
     * 7-9. 多线程相关方法（wait、notify、notifyAll）
     *
     *    7. notify() - 唤醒等待线程
     *       - 功能：唤醒在此对象监视器上等待的单个线程
     *       - 语法：public final native void notify()
     *       - 用途：多线程同步
     *       - 注意：final 方法，必须在同步块中使用
     *
     *    8. notifyAll() - 唤醒所有等待线程
     *       - 功能：唤醒在此对象监视器上等待的所有线程
     *       - 语法：public final native void notifyAll()
     *       - 用途：多线程同步
     *       - 注意：final 方法，必须在同步块中使用
     *
     *    9. wait() - 等待线程
     *       - 功能：使当前线程等待，直到其他线程调用 notify() 或 notifyAll()
     *       - 语法：public final native void wait() throws InterruptedException
     *       - 用途：多线程同步
     *       - 注意：final 方法，必须在同步块中使用
     *
     *    综合示例代码：
     *    ```java
     *    class Message {
     *        private String message;
     *        private boolean empty = true;
     *
     *        public synchronized void put(String msg) {
     *            while (!empty) {
     *                try {
     *                    wait();  // 等待消息被消费
     *                } catch (InterruptedException e) {
     *                    e.printStackTrace();
     *                }
     *            }
     *            message = msg;
     *            empty = false;
     *            notify();  // 唤醒消费线程
     *        }
     *
     *        public synchronized String get() {
     *            while (empty) {
     *                try {
     *                    wait();  // 等待消息
     *                } catch (InterruptedException e) {
     *                    e.printStackTrace();
     *                }
     *            }
     *            empty = true;
     *            notify();  // 唤醒生产线程
     *            return message;
     *        }
     *    }
     *
     *    // 使用示例
     *    Message msg = new Message();
     *
     *    // 生产者线程
     *    new ThreadEchoServer(() -> {
     *        msg.put("Hello");
     *    }).start();
     *
     *    // 消费者线程
     *    new ThreadEchoServer(() -> {
     *        String data = msg.get();
     *        System.out.println(data);  // 输出：Hello
     *    }).start();
     *    ```
     */

    /**
     * 10-11. 带超时的 wait 方法
     *
     *    10. wait(long timeout) - 带超时的等待
     *        - 功能：等待指定毫秒数
     *        - 语法：public final native void wait(long timeout) throws InterruptedException
     *        - 用途：避免无限期等待
     *
     *    11. wait(long timeout, int nanos) - 高精度超时等待
     *        - 功能：等待指定毫秒数 + 纳秒数
     *        - 语法：public final void wait(long timeout, int nanos) throws InterruptedException
     *        - 用途：更高精度的超时控制
     *
     *    示例代码：
     *    ```java
     *    class Task {
     *        private boolean completed = false;
     *
     *        public synchronized void waitForCompletion() {
     *            while (!completed) {
     *                try {
     *                    // 等待最多 5 秒
     *                    wait(5000);  
     *
     *                    if (!completed) {
     *                        System.out.println("等待超时，任务未完成");
     *                        break;
     *                    }
     *                } catch (InterruptedException e) {
     *                    e.printStackTrace();
     *                }
     *            }
     *            System.out.println("任务已完成");
     *        }
     *
     *        public synchronized void complete() {
     *            completed = true;
     *            notifyAll();
     *        }
     *    }
     *
     *    // 使用示例
     *    Task task = new Task();
     *
     *    // 等待线程
     *    new ThreadEchoServer(() -> {
     *        task.waitForCompletion();
     *    }).start();
     *
     *    // 模拟任务完成（3 秒后）
     *    try {
     *        ThreadEchoServer.sleep(3000);
     *    } catch (InterruptedException e) {
     *        e.printStackTrace();
     *    }
     *    task.complete();
     *    ```
     */

    /**
     ========================================
     教学重点总结
     ========================================

     常用方法：
     - equals()、hashCode()、toString()、getClass()

     需要重写的方法：
     - equals()：根据业务逻辑比较对象内容
     - hashCode()：与 equals() 配合使用
     - toString()：返回有意义的字符串表示

     不能重写的方法（final）：
     - getClass()、notify()、notifyAll()、wait()

     已过时的方法：
     - finalize()（Java 9+ 弃用，JDK 18+ 标记 forRemoval，计划移除）

     重要约定：
     - 重写 equals() 时必须重写 hashCode()
     - equals() 相等的对象，hashCode() 必须相等
     - hashCode() 相等的对象，equals() 不一定相等（哈希冲突）
     */
}
