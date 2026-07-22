# My_Java_Lessons.Section13 多线程 - 知识总结

## 📖 章节概述

本章主要介绍 Java 中的多线程编程，包括线程的基本概念、创建线程的两种方式、线程的生命周期、操作线程的方法（休眠、加入、中断）以及线程同步机制。通过本章的学习，你将掌握如何创建和管理线程，理解线程安全问题的本质，并学会使用 `synchronized` 关键字实现线程同步。

---

## ⚠️ 多线程编程重要规范

> **在开始学习多线程之前，必须先了解以下核心规范。** 多线程编程是最容易出错也最难以调试的领域之一，违反这些规范会导致难以复现的并发 Bug。

### 1. 线程安全：共享资源的保护

多线程程序中，多个线程同时操作共享资源时，如果不加保护，会出现**竞态条件**（Race Condition），导致数据不一致。

**规范要求**：

```java
// ✅ 正确做法：使用 synchronized 保护共享资源
public synchronized void withdraw(int amount) {
    if (balance >= amount) {
        balance -= amount;
    }
}

// ✅ 正确做法：使用 synchronized 代码块（锁粒度更小）
public void withdraw(int amount) {
    synchronized (this) {
        if (balance >= amount) {
            balance -= amount;
        }
    }
}

// ❌ 错误做法：无同步保护直接操作共享资源
public void withdraw(int amount) {
    if (balance >= amount) {    // 多个线程可能同时判断为true
        balance -= amount;       // 导致余额为负数
    }
}
```

**不遵守线程安全规范可能出现的问题**：

| 问题 | 表现 |
|------|------|
| 重复操作 | 同一张票被多个窗口售出 |
| 数据为负 | 余额/票数变为负数 |
| 数据丢失 | 多个线程同时写，只保留最后一个的值 |
| 对象损坏 | 对象状态不一致，方法调用出错 |

### 2. 线程启动规范

**规范要求**：

```java
// ✅ 正确做法：通过 start() 启动线程
MyThread t = new MyThread();
t.start();    // JVM自动调用run()，创建新线程执行

// ❌ 错误做法：直接调用 run()（不会创建新线程，只是普通方法调用）
MyThread t = new MyThread();
t.run();      // 在当前线程中执行，不是多线程！
```

> **记忆口诀**："start() 启动新线程，run() 只是普通方法"

### 3. 线程终止规范

**规范要求**：

```java
// ✅ 正确做法：使用 volatile boolean 标志位优雅退出
private volatile boolean running = true;

public void run() {
    while (running) {
        // 执行任务
    }
}

public void stopThread() {
    running = false;    // 外部调用，通知线程退出
}

// ✅ 正确做法：使用 interrupt() 中断阻塞中的线程
thread.interrupt();    // 设置中断标志，sleep()/wait() 会抛出 InterruptedException

// ❌ 错误做法：使用 stop() 方法（JDK 1.2 起已废弃，JDK 18 标记 forRemoval）
thread.stop();    // 强制终止，可能导致数据不一致或对象状态损坏！
```

> **记忆口诀**："stop() 已废弃，volatile 和 interrupt() 才是正解"

### 4. Swing 与多线程

Swing 是单线程模型，GUI 操作必须在 EDT（事件派发线程）中执行。耗时操作应放在后台线程中。

**规范要求**：

```java
// ✅ 正确做法：GUI创建在EDT，耗时操作在后台线程
SwingUtilities.invokeLater(() -> {
    frame.setVisible(true);              // GUI操作在EDT
});
new Thread(() -> heavyTask()).start();   // 耗时操作在后台线程

// ❌ 错误做法：在EDT中执行耗时操作（界面卡死）
SwingUtilities.invokeLater(() -> {
    frame.setVisible(true);
    heavyTask();    // EDT被阻塞，界面无法响应用户操作！
});
```

> ⚠️ EDT 规范的详细内容参见 My_Java_Lessons.Section11 的总结文档。

### 5. synchronized 使用速查

| 场景 | 推荐方式 | 说明 |
|------|---------|------|
| 整个方法体都需要同步 | `synchronized` 修饰方法 | 锁对象为 `this` |
| 只有部分代码需要同步 | `synchronized(obj) { }` 代码块 | 锁粒度小，性能更好 |
| 静态方法需要同步 | `static synchronized` 修饰方法 | 锁对象为 `类.class` |

**synchronized 规范速查**：

- ✅ 共享资源的所有操作方法都应加 `synchronized`
- ✅ 尽量缩小同步范围，优先使用同步代码块
- ✅ `sleep()` 在 synchronized 块内**不释放锁**
- ✅ `wait()` 在 synchronized 块内**会释放锁**
- ❌ 不要在 synchronized 块内执行耗时操作（其他线程全部等待）
- ❌ 不要对非共享资源加锁（浪费性能）

---

## 📚 章节结构

```
第十三章 多线程
├── 13.1 线程简介
│   ├── 进程与线程的概念
│   └── 多线程在操作系统中的运行模式
├── 13.2 实现线程的两种方式
│   ├── 13.2.1 继承Thread类
│   └── 13.2.2 实现Runnable接口
├── 13.3 线程的生命周期
│   ├── 教材五状态模型
│   └── Java Thread.State 六状态枚举
├── 13.4 操作线程的方法
│   ├── 13.4.1 线程的休眠（sleep）
│   ├── 13.4.2 线程的加入（join）
│   ├── 13.4.3 线程的中断（interrupt）
│   └── 13.4.4 等待与超时等待（wait/sleep）
├── 13.5 线程的同步
│   ├── 13.5.1 线程安全
│   └── 13.5.2 线程同步机制（synchronized）
├── 13.6 难点解答
│   ├── 13.6.1 run()方法
│   └── 13.6.2 线程的启动
└── 13.7 小结及补充
```

---

## 13.1 线程简介

### 📌 核心概念

**教材原话**：
> 人体可以同时进行呼吸、血液循环、思考问题等活动……这种机制在计算机中被称为并发机制，通过并发机制可以实现多个线程并发执行，这样多线程就应运而生了。

### 🔑 知识点

1. **进程与线程**

| 概念 | 定义 | 特点 |
|------|------|------|
| 进程（Process） | 操作系统分配资源的基本单位 | 每个进程有独立的内存空间 |
| 线程（Thread） | CPU调度的基本单位 | 同一进程内的线程共享该进程的内存空间 |

**关键要点**：
- 一个进程可以包含多个线程，线程是进程的"子任务"
- CPU 通过时间片轮转调度进程和线程，由于切换极快，给人"同时执行"的感觉
- Windows 是多任务操作系统，每个独立执行的程序都是一个进程

2. **多线程运行模式示例**

```
进程1：微信进程
├── 线程 A：处理用户界面
├── 线程 B：处理网络请求
└── 线程 C：处理音频播放

进程2：QQ进程
进程3：浏览器进程
```

3. **获取线程信息的方法**

| 方法 | 返回值 | 功能描述 |
|------|--------|----------|
| `Thread.currentThread()` | Thread | 获取当前正在执行的线程对象（静态方法） |
| `getName()` | String | 获取线程名称（默认 "main"、"Thread-0" 等） |
| `threadId()` | long | 获取线程唯一标识（JDK 19+，替代已弃用的 `getId()`） |
| `getPriority()` | int | 获取线程优先级（1~10，默认5） |
| `getState()` | State | 获取线程当前状态 |
| `isDaemon()` | boolean | 判断是否为守护线程 |
| `isAlive()` | boolean | 判断线程是否存活 |
| `Thread.activeCount()` | int | 获取活跃线程的估计数（静态方法） |

### 📝 示例代码位置
```
No13_1/
└── SectionThirteen01.java     # 线程简介 + 获取主线程信息
```

---

## 13.2 实现线程的两种方式

### 📌 核心概念

**教材原话**：
> Java提供了两种方式实现线程，分别为继承java.lang.Thread类和实现java.lang.Runnable接口。

### 🔑 知识点

1. **方式一：继承 Thread 类**

**创建步骤**：
1. 创建 Thread 类的子类，重写 `run()` 方法
2. 创建子类对象
3. 调用 `start()` 启动线程（JVM 自动调用 `run()`）

```java
class MyThread extends Thread {
    @Override
    public void run() {
        // 线程任务代码
    }
}

MyThread t = new MyThread();
t.start();    // 启动线程
```

2. **方式二：实现 Runnable 接口**

**创建步骤**：
1. 创建 Runnable 接口的实现类，重写 `run()` 方法
2. 创建实现类对象
3. 将对象传入 Thread 构造方法
4. 调用 `start()` 启动线程

```java
class MyRunnable implements Runnable {
    @Override
    public void run() {
        // 线程任务代码
    }
}

MyRunnable runnable = new MyRunnable();
Thread t = new Thread(runnable);
t.start();    // 启动线程
```

**Java 8+ Lambda 简化**：
```java
Thread t = new Thread(() -> {
    // 线程任务代码
});
t.start();
```

3. **两种方式的对比**

| 对比项 | 继承 Thread 类 | 实现 Runnable 接口 |
|--------|---------------|-------------------|
| 多继承 | 不支持（Java 单继承限制） | 支持（可以同时继承其他类） |
| 代码耦合 | 线程类和任务代码耦合 | 任务代码与线程类分离 |
| 资源共享 | 每个线程对象独立 | 多个线程共享同一个 Runnable 对象 |
| Lambda | 不支持 | 支持（Runnable 是函数式接口） |
| **推荐程度** | **不推荐** | **推荐** ✅ |

4. **Thread 类常用构造方法**

| 构造方法 | 说明 |
|---------|------|
| `Thread()` | 创建新线程对象 |
| `Thread(String name)` | 创建新线程，指定名称 |
| `Thread(Runnable target)` | 创建新线程，运行 target 的 run() |
| `Thread(Runnable target, String name)` | 创建新线程，运行 target 的 run()，指定名称 |

5. **Thread 类常用方法**

| 方法名 | 返回值 | 类型 | 描述 |
|--------|--------|------|------|
| `start()` | void | 实例 | 启动线程，JVM 自动调用 run() |
| `run()` | void | 实例 | 线程任务代码（由子类重写） |
| `getName()` | String | 实例 | 获取线程名称 |
| `setName(String)` | void | 实例 | 设置线程名称 |
| `threadId()` | long | 实例 | 获取线程唯一 ID（JDK 19+） |
| `getPriority()` | int | 实例 | 获取优先级（1~10） |
| `setPriority(int)` | void | 实例 | 设置优先级 |
| `getState()` | State | 实例 | 获取线程状态 |
| `isAlive()` | boolean | 实例 | 线程是否存活 |
| `isDaemon()` | boolean | 实例 | 是否为守护线程 |
| `setDaemon(boolean)` | void | 实例 | 设置守护线程（必须在 start() 前调用） |
| `join()` | void | 实例 | 等待该线程执行完毕 |
| `join(long millis)` | void | 实例 | 最多等待指定毫秒 |
| `interrupt()` | void | 实例 | 中断线程 |
| `isInterrupted()` | boolean | 实例 | 判断是否被中断 |
| `interrupted()` | boolean | 静态 | 判断当前线程是否中断（并清除标志） |
| `yield()` | void | 静态 | 让出当前线程 CPU 时间片 |
| `sleep(long millis)` | void | 静态 | 当前线程休眠指定毫秒 |
| `currentThread()` | Thread | 静态 | 获取当前执行的线程对象 |

### 📝 示例代码位置
```
No13_2/
├── SectionThirteen02.java     # 两种方式对比 + Lambda
├── ThreadTest.java            # 继承Thread类示例
├── SwingAndThread.java        # Swing与线程结合（滚动动画）
└── Icon.jpg                   # 图标资源
```

---

## 13.3 线程的生命周期

### 📌 核心概念

**教材原话**：
> 线程具有生命周期，从创建到终止会经历多种状态。教材中描述了五种状态：出生状态、就绪状态、运行状态、阻塞状态和死亡状态。

### 🔑 知识点

1. **教材五状态 vs Java Thread.State 六状态**

| Thread.State 枚举值 | 含义 | 对应教材术语 |
|---------------------|------|-------------|
| NEW | 线程已创建但尚未启动 | 出生状态 |
| RUNNABLE | 线程正在运行或等待 CPU 调度 | 就绪 + 运行 |
| BLOCKED | 线程等待获取监视器锁 | 阻塞状态 |
| WAITING | 线程无限期等待 | 等待状态 |
| TIMED_WAITING | 线程限时等待 | 超时等待状态 |
| TERMINATED | 线程已执行完毕 | 死亡状态 |

**差异说明**：
- 教材将"就绪"和"运行"分为两个状态，Java 合并为 RUNNABLE（因为 Java 无法区分线程是在运行还是在等待 CPU 时间片）
- Java 将阻塞细分为 BLOCKED、WAITING、TIMED_WAITING 三种，更加精确

2. **状态转换**

| 触发事件 | 状态转换 |
|---------|---------|
| 调用 `start()` | NEW → RUNNABLE |
| 获取到 CPU 时间片 | RUNNABLE → 正在执行 |
| 调用 `sleep(millis)` | RUNNABLE → TIMED_WAITING |
| 调用 `wait()` | RUNNABLE → WAITING |
| 调用 `join()` | 当前线程 → WAITING |
| 调用 `yield()` | RUNNABLE → RUNNABLE（让出 CPU，但状态不变） |
| 等待 synchronized 锁 | RUNNABLE → BLOCKED |
| `run()` 执行完毕 | → TERMINATED |

3. **⚠️ 关于 stop() 方法的废弃警告**

教材中提到"调用 stop() 方法时，线程进入死亡状态"。

- `stop()` 自 JDK 1.2 起标记 `@Deprecated`
- JDK 18 起标记 `@Deprecated(forRemoval = true)`
- 原因：强制终止线程并释放所有锁，可能导致数据不一致或对象状态损坏
- **替代方案**：`volatile boolean` 标志位 或 `Thread.interrupt()` 中断机制

### 📝 示例代码位置
```
No13_3/
└── SectionThirteen03.java     # 线程生命周期演示（NEW→TIMED_WAITING→WAITING→TERMINATED）
```

---

## 13.4 操作线程的方法

### 📌 核心概念

**教材原话**：
> 操作线程有很多方法，这些方法都包含在 Thread 类中。这些方法可以使线程从某一种状态过渡到另一种状态，也可以使线程在某一种状态下进行某些操作。

### 🔑 知识点

1. **13.4.1 线程的休眠 —— sleep()**

```java
public static void sleep(long millis) throws InterruptedException
```

| 特性 | 说明 |
|------|------|
| 作用 | 使当前线程休眠指定毫秒数 |
| 类型 | 静态方法（作用于当前执行的线程） |
| 单位 | 毫秒（1000ms = 1秒） |
| 状态变化 | RUNNABLE → TIMED_WAITING → RUNNABLE |
| 锁释放 | ❌ **不释放**已持有的锁 |
| 中断 | 休眠中被 `interrupt()` 会抛出 `InterruptedException` |
| 精度 | 醒来后进入 RUNNABLE，不保证立即获得 CPU 时间片 |

2. **13.4.2 线程的加入 —— join()**

```java
public final void join() throws InterruptedException
public final void join(long millis) throws InterruptedException
```

| 特性 | 说明 |
|------|------|
| 作用 | 调用者线程等待目标线程执行完毕 |
| 状态变化 | 调用者进入 WAITING（或 TIMED_WAITING） |
| 使用场景 | 需要确保某个线程完成后再继续执行 |
| 注意 | 如果目标线程未启动就调用 `join()`，会立即返回 |

**比喻**：T1 正在看电视，T2 上门收物业管理费。T1 需要等 T2 收完费并离开后，才能继续看电视。

3. **13.4.3 线程的中断 —— interrupt()**

```java
public void interrupt()                    // 设置中断标志位
public boolean isInterrupted()             // 判断该线程是否被中断（不清除标志）
public static boolean interrupted()        // 判断当前线程是否中断（并清除标志）
```

**中断机制说明**：
- `interrupt()` **不会**强制终止线程，只是设置中断标志位为 true
- 线程需要自行检查中断标志并决定是否退出（**协作式中断**）
- 如果线程正在 `sleep()`、`wait()` 或 `join()` 中阻塞，会抛出 `InterruptedException`

**两种中断方式对比**：

| 方式 | 适用场景 | 实现方式 | 特点 |
|------|---------|---------|------|
| `volatile boolean` 标志位 | 循环任务 | `while(running)` + `running = false` | 简单直观，线程自行退出 |
| `interrupt()` | 阻塞中的线程 | `thread.interrupt()` | 标准中断机制，能唤醒阻塞 |

**volatile 关键字说明**：
- 保证变量的**可见性**：一个线程修改了值，其他线程能立即看到最新值
- 不使用 `volatile` 时，线程可能读取 CPU 缓存中的旧值
- `volatile` **不保证原子性**，复合操作（如 `i++`）仍需 `synchronized`

4. **13.4.4 等待与超时等待 —— wait() vs sleep()**

| 对比项 | wait() | sleep() |
|--------|--------|--------|
| 所属类 | Object 类 | Thread 类 |
| 是否释放锁 | ✅ 释放 | ❌ 不释放 |
| 调用前提 | 必须在 synchronized 上下文中 | 可以在任意位置调用 |
| 唤醒方式 | `notify()`/`notifyAll()` 或超时 | 时间到期或 `interrupt()` |
| 使用场景 | 线程间通信/协作 | 线程定时休眠 |
| 异常 | 非 synchronized 上下文抛出 `IllegalMonitorStateException` | 休眠中被中断抛出 `InterruptedException` |

### 📝 示例代码位置
```
No13_4/
├── SectionThirteen04.java     # sleep/join/interrupt/volatile 综合示例
├── SleepMethodTest.java       # sleep()演示（随机颜色矩形动画）
├── InterruptedTest.java       # interrupt()中断机制（协作式中断）
├── InterruptedSwing.java      # interrupt() + Swing 进度条
└── JoinTest.java              # join() 双进度条演示
```

---

## 13.5 线程的同步

### 📌 核心概念

**教材原话**：
> 在单线程程序中，每次只能做一件事情，后面的事情需要等待前面的事情完成后才可以进行。如果使用多线程程序，就会发生两个线程抢占资源的问题……为此，Java提供了线程同步机制。

### 🔑 知识点

1. **13.5.1 线程安全**

**问题本质**：两个线程同时操作同一共享资源的数据。

**经典案例 —— 火车站售票系统**：
```
线程A 判断 num>0 → true（此时 num=1）
线程B 判断 num>0 → true（此时 num=1）
线程A 执行 num-- → 售出票号1，num=0
线程B 执行 num-- → 售出票号0，num=-1  ← 出问题！
```

**线程安全问题的原因**：
- "判断 `num>0`" 和 "执行 `num--`" 不是原子操作
- 多个线程在判断和执行之间被打断
- `num--` 本身也不是原子的（读取→计算→写回，三步）

2. **13.5.2 线程同步机制**

**核心思想**：在给定时间只允许一个线程访问共享资源（加锁）。

**(1) 同步代码块**

```java
synchronized (Object object) {
    // 需要同步的代码
}
```

| 特性 | 说明 |
|------|------|
| 锁对象 | 括号中的 Object（通常用 `this`） |
| 锁范围 | 仅代码块内的代码 |
| 锁机制 | 同一时刻只有一个线程能进入代码块 |
| 性能 | 锁粒度小，性能较好 |

**(2) 同步方法**

```java
public synchronized void method() {
    // 需要同步的代码
}
```

| 特性 | 说明 |
|------|------|
| 锁对象 | 当前对象 `this`（静态方法为 `类.class`） |
| 锁范围 | 整个方法体 |
| 锁机制 | 同一时刻只有一个线程能进入方法 |
| 性能 | 锁粒度大，可能影响性能 |

**同步方法 vs 同步代码块**：

| 对比项 | 同步方法 | 同步代码块 |
|--------|---------|----------|
| 锁的范围 | 整个方法体 | 仅代码块内的代码 |
| 锁对象 | 实例方法→this，静态方法→类对象 | 可以是任意对象 |
| 性能 | 锁粒度大 | 锁粒度小，性能更好 |
| 使用场景 | 方法体短，大部分代码需同步 | 方法体长，只有少部分代码需同步 |

**重要细节**：
- `sleep()` 在 synchronized 块内**不释放锁**（即使休眠，其他线程仍无法进入）
- `wait()` 在 synchronized 块内**会释放锁**（让其他线程有机会获取锁）
- 同一个对象的多个 synchronized 方法共享同一把锁

3. **锁对象的工作原理（教材简化描述）**

每个锁对象都有标识位。线程获取锁时标记"已锁定"，释放锁时标记"未锁定"。其他线程必须等待锁被释放。

> 注：JVM 实际的锁实现更为复杂，包括偏向锁、轻量级锁、重量级锁等优化机制（进阶内容）。

### 📝 示例代码位置
```
No13_5/
├── SectionThirteen05.java          # 线程同步原理 + TicketSeller售票示例
├── ThreadSafeTest.java             # 无同步保护（反面教材：重复售票、负数）
├── SynchronizedTest.java           # synchronized 同步代码块（修复版）
└── SynchronizedMethodTest.java     # synchronized 同步方法（银行取款）
```

---

## 13.6 难点解答

### 13.6.1 run() 方法

**关键要点**：
- `run()` 方法必须使用 `public void run()` 格式定义
- 不能直接调用 `run()`，必须通过 `start()` 启动线程
- 直接调用 `run()` 只是在当前线程中执行普通方法，不会创建新线程
- 当 `run()` 方法执行完毕（正常返回或抛出未捕获异常），线程终止

### 13.6.2 线程的启动

**关键要点**：
- `main()` 方法是 Java 程序的入口点，在主线程中执行
- 创建其他线程需要通过 `Thread` 类的 `start()` 方法
- `start()` 只能调用一次，重复调用会抛出 `IllegalThreadStateException`
- 线程启动后处于 RUNNABLE 状态，等待 CPU 调度执行

---

## 13.7 小结及补充

### EDT（事件派发线程）

> ⚠️ EDT 规范的详细内容请参见 My_Java_Lessons.Section11 总结文档。

**核心回顾**：Swing 采用单线程模型，所有 GUI 操作必须在 EDT 上执行。后台线程处理耗时操作，通过 `SwingUtilities.invokeLater()` 将 GUI 更新任务提交给 EDT。

### synchronized 与线程安全

> ⚠️ synchronized 的详细规范和代码示例请参见文档开头的 **「多线程编程重要规范」** 部分。

**核心回顾**：多线程操作共享资源时，使用 `synchronized` 关键字保护临界区代码，确保同一时刻只有一个线程能执行。同步方法锁整个方法体，同步代码块只锁必要代码。

### 线程中断方式总结

| 方式 | 原理 | 适用场景 |
|------|------|--------|
| `volatile boolean` 标志位 | 外部修改变量，循环条件检查 | 循环任务，无阻塞操作 |
| `Thread.interrupt()` | 设置中断标志，sleep/wait/join 抛异常 | 线程正在阻塞中 |
| 两者结合 | 标志位 + catch InterruptedException 双保险 | 生产环境推荐做法 |

### Thread 和 Runnable 选择

| 方式 | 推荐程度 | 原因 |
|------|---------|------|
| 继承 Thread 类 | 不推荐 | 不支持多继承，耦合度高 |
| 实现 Runnable 接口 | 推荐 ✅ | 灵活，支持资源共享，可用 Lambda |

---

## 📊 知识点关系图

```
第十三章 多线程
│
├── 线程简介（13.1）
│   ├── 进程与线程
│   │   ├── 进程：资源分配单位
│   │   └── 线程：CPU调度单位
│   └── 多线程运行模式
│
├── 实现线程的两种方式（13.2）
│   ├── 继承Thread类
│   │   ├── 重写run()方法
│   │   ├── 调用start()启动
│   │   └── 不支持多继承
│   ├── 实现Runnable接口
│   │   ├── 重写run()方法
│   │   ├── 传入Thread构造方法
│   │   └── 支持Lambda（Java 8+）
│   └── 两种方式的对比
│
├── 线程的生命周期（13.3）
│   ├── 教材五状态模型
│   └── Java Thread.State 六状态
│       ├── NEW → RUNNABLE → TERMINATED
│       ├── TIMED_WAITING（sleep/join(millis)）
│       ├── WAITING（wait/join）
│       └── BLOCKED（等待synchronized锁）
│
├── 操作线程的方法（13.4）
│   ├── sleep()：线程休眠
│   ├── join()：线程加入
│   ├── interrupt()：线程中断
│   │   ├── volatile boolean 标志位
│   │   └── Thread.interrupt() 中断机制
│   └── wait() vs sleep() 对比
│
├── 线程的同步（13.5）
│   ├── 线程安全（竞态条件）
│   └── synchronized 同步机制
│       ├── 同步代码块：synchronized(this) { }
│       └── 同步方法：synchronized void method()
│
└── 难点解答（13.6）
    ├── run()方法的核心要点
    └── start()启动线程的机制
```

---

## 🎯 重点总结

### 重要程度表格

| 知识点 | 重要程度 | 考试频率 | 实际应用 | 优先级 |
|--------|---------|---------|---------|--------|
| 实现线程的两种方式（Thread/Runnable） | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| synchronized 同步机制 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| 线程安全与竞态条件 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| sleep() 线程休眠 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| join() 线程加入 | ⭐⭐⭐⭐ | 高 | 高 | P1 |
| interrupt() 线程中断 | ⭐⭐⭐⭐ | 高 | 高 | P1 |
| volatile boolean 标志位 | ⭐⭐⭐⭐ | 中 | 高 | P1 |
| 线程生命周期（Thread.State） | ⭐⭐⭐⭐ | 高 | 中 | P1 |
| wait() vs sleep() 区别 | ⭐⭐⭐⭐ | 高 | 中 | P1 |
| 同步方法 vs 同步代码块 | ⭐⭐⭐⭐ | 中 | 高 | P1 |
| Thread 类常用方法 | ⭐⭐⭐ | 中 | 高 | P2 |
| 进程与线程的概念 | ⭐⭐⭐ | 中 | 低 | P2 |
| stop() 废弃原因 | ⭐⭐⭐ | 低 | 中 | P2 |
| 守护线程（Daemon Thread） | ⭐⭐ | 低 | 中 | P3 |

### 常见面试题

1. **进程和线程有什么区别？**
2. **创建线程有哪几种方式？各有什么优缺点？**
3. **run() 和 start() 有什么区别？能不能直接调用 run()？**
4. **线程有哪些状态？状态之间如何转换？**
5. **sleep() 和 wait() 有什么区别？**
6. **sleep() 会不会释放锁？wait() 会不会释放锁？**
7. **什么是线程安全？举例说明线程不安全的情况。**
8. **synchronized 关键字的作用是什么？同步方法和同步代码块有什么区别？**
9. **为什么 stop() 方法被废弃了？正确的线程终止方式是什么？**
10. **什么是 volatile 关键字？它有什么作用？能保证原子性吗？**
11. **interrupt() 方法能强制终止线程吗？它是如何工作的？**
12. **join() 方法的作用是什么？使用场景是什么？**
13. **synchronized 代码块中调用 sleep()，其他线程能进入该代码块吗？**
14. **什么是守护线程？如何设置守护线程？**
15. **多线程操作共享变量时，`num--` 为什么不是原子操作？**

### 易错点提醒

1. ❌ 直接调用 `run()` 方法（应通过 `start()` 启动线程）
2. ❌ 使用 `stop()` 终止线程（应使用 `volatile` 标志位或 `interrupt()`）
3. ❌ 使用 `suspend()`/`resume()` 暂停/恢复线程（已废弃，可能导致死锁）
4. ❌ 多线程操作共享资源不加 `synchronized` 保护
5. ❌ 在非 synchronized 上下文中调用 `wait()`（会抛出 `IllegalMonitorStateException`）
6. ❌ 以为 `sleep()` 会释放锁（不会，只有 `wait()` 才释放锁）
7. ❌ 以为 `volatile` 能保证原子性（不能，`i++` 仍需要 synchronized）
8. ❌ 忘记 `catch InterruptedException`（sleep/join/wait 都会抛出此异常）
9. ❌ 重复调用 `start()`（会抛出 `IllegalThreadStateException`）
10. ❌ 以为 `interrupt()` 能强制终止线程（只是设置标志，线程需自行检查退出）
11. ❌ 在 EDT 中执行耗时操作（导致界面卡死）
12. ❌ 在非 EDT 线程中操作 Swing 组件（可能导致不可预知的错误）
13. ❌ `join()` 的目标线程未启动就调用（`join()` 会立即返回，效果不符预期）
14. ❌ `getId()` 已过时（JDK 19+ 应使用 `threadId()`）
15. ❌ 以为 `yield()` 会让线程进入阻塞状态（不会，仍然是 RUNNABLE）

---

## 📖 学习建议

### 学习顺序

1. **先阅读多线程编程重要规范** → 掌握线程安全、线程启动/终止等核心规范
2. **学习线程简介** → 理解进程与线程的概念
3. **学习创建线程的两种方式** → 掌握 Thread 类和 Runnable 接口
4. **学习线程的生命周期** → 理解 6 种状态及转换关系
5. **学习操作线程的方法** → sleep、join、interrupt
6. **学习线程同步** → 理解 synchronized 关键字和线程安全
7. **学习难点解答** → 深化对 run() 和 start() 的理解

### 实践建议

1. ✅ 用继承 Thread 和实现 Runnable 两种方式创建线程，对比区别
2. ✅ 运行 ThreadSafeTest（无同步），观察负数和重复售票
3. ✅ 运行 SynchronizedTest（有同步），观察票数严格递减
4. ✅ 用 `Thread.getState()` 观察线程各阶段的状态变化
5. ✅ 分别用 `volatile boolean` 和 `interrupt()` 中断线程，对比效果
6. ✅ 在 Swing 中结合后台线程实现动画效果
7. ✅ 尝试去掉 synchronized，观察线程安全问题

### 调试技巧

1. 使用 `Thread.currentThread().getName()` 输出当前线程名称，定位问题
2. 使用 `Thread.getState()` 检查线程状态，确认线程是否按预期运行
3. 使用 `System.out.println()` 在关键位置输出日志，追踪线程执行顺序
4. 使用 `Thread.sleep()` 放大竞态条件，使线程安全问题更容易复现
5. 使用 `join()` 等待线程执行完毕后打印总结信息

---

## 📚 扩展阅读

### 相关知识点

- **线程池**（`java.util.concurrent.ExecutorService`）
- **Lock 接口**（`java.util.concurrent.locks.ReentrantLock`，比 synchronized 更灵活）
- **原子变量**（`java.util.concurrent.atomic.AtomicInteger` 等）
- **并发集合**（`ConcurrentHashMap`、`CopyOnWriteArrayList`）
- **CountDownLatch / CyclicBarrier**（线程同步工具类）
- **CompletableFuture**（异步编程）
- **虚拟线程**（JDK 21+ 的 Virtual Thread，轻量级线程）
- **SwingWorker**（Swing 后台任务框架）

### 推荐资源

- 《Java 核心技术》第 10 章：并发
- 《Effective Java》第 80~84 条：并发编程最佳实践
- Oracle 官方文档：Java Concurrency in Practice
- Oracle 官方文档：The Java Tutorials - Concurrency

---

## 📁 代码清单

所有示例代码位置：
```
d:\project\java_project\src\My_Java_Lessons.Section13\
```

代码结构：
```
My_Java_Lessons.Section13/
├── No13_1/
│   └── SectionThirteen01.java          # 线程简介 + 获取主线程信息
├── No13_2/
│   ├── SectionThirteen02.java          # 两种方式对比（Thread/Runnable/Lambda）
│   ├── ThreadTest.java                 # 继承Thread类创建线程示例
│   ├── SwingAndThread.java             # Swing与线程结合（滚动标签动画）
│   └── Icon.jpg                        # 图标资源
├── No13_3/
│   └── SectionThirteen03.java          # 线程生命周期状态演示
├── No13_4/
│   ├── SectionThirteen04.java          # sleep/join/interrupt/volatile 综合示例
│   ├── SleepMethodTest.java            # sleep()演示（随机颜色矩形动画）
│   ├── InterruptedTest.java            # interrupt()中断机制（协作式中断）
│   ├── InterruptedSwing.java           # interrupt() + Swing 进度条
│   └── JoinTest.java                   # join() 双进度条演示
├── No13_5/
│   ├── SectionThirteen05.java          # 线程同步原理 + TicketSeller售票
│   ├── ThreadSafeTest.java             # 无同步（反面教材：重复售票/负数）
│   ├── SynchronizedTest.java           # synchronized 同步代码块（修复版）
│   └── SynchronizedMethodTest.java     # synchronized 同步方法（银行取款）
├── Section13_summary.md                # 知识总结
└── readme.txt                          # 章节大纲
```

运行示例：
```bash
# 编译所有文件
javac -d out/production/java_project src/My_Java_Lessons.Section13/No13_1/*.java
javac -d out/production/java_project src/My_Java_Lessons.Section13/No13_2/*.java
javac -d out/production/java_project src/My_Java_Lessons.Section13/No13_3/*.java
javac -d out/production/java_project src/My_Java_Lessons.Section13/No13_4/*.java
javac -d out/production/java_project src/My_Java_Lessons.Section13/No13_5/*.java

# 运行 13.1 线程简介
java -cp out/production/java_project My_Java_Lessons.Section13.No13_1.SectionThirteen01

# 运行 13.2 实现线程的两种方式
java -cp out/production/java_project My_Java_Lessons.Section13.No13_2.SectionThirteen02

# 运行 13.2 ThreadTest（继承Thread类）
java -cp out/production/java_project My_Java_Lessons.Section13.No13_2.ThreadTest

# 运行 13.3 线程生命周期
java -cp out/production/java_project My_Java_Lessons.Section13.No13_3.SectionThirteen03

# 运行 13.4 sleep/join/interrupt 综合示例
java -cp out/production/java_project My_Java_Lessons.Section13.No13_4.SectionThirteen04

# 运行 13.4 interrupt() 中断机制
java -cp out/production/java_project My_Java_Lessons.Section13.No13_4.InterruptedTest

# 运行 13.5 线程安全（无同步 - 反面教材）
java -cp out/production/java_project My_Java_Lessons.Section13.No13_5.ThreadSafeTest

# 运行 13.5 synchronized 同步代码块
java -cp out/production/java_project My_Java_Lessons.Section13.No13_5.SynchronizedTest

# 运行 13.5 synchronized 同步方法
java -cp out/production/java_project My_Java_Lessons.Section13.No13_5.SynchronizedMethodTest
```

---

**📝 最后更新**：2026-06-02
**✏️ 作者**：教学示例
**📚 适用**：Java 初学者，第十三章多线程完整总结
**🎓 目标**：掌握 Java 多线程编程基础，理解线程安全问题的本质，学会使用 synchronized 实现线程同步
