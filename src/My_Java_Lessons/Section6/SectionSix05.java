package My_Java_Lessons.Section6;

public class SectionSix05 {                         //类与对象 补充知识：对象的创建、使用和销毁
    static void main(String[] args) {
        /**
         * 对象的创建
         * 使用new操作符（关键字）调用构造方法可以创建一个对象
         */

        /**
         * SectionSix02 s = new SectionSix02(); 详解
         * ### 1. SectionSix02 s - 声明对象引用
         * - SectionSix02 ：引用类型，表示这是一个 SectionSix02 类的引用
         * - s ：引用变量名，用来存储对象的内存地址
         * - 作用 ：在栈内存中分配空间，准备存储对象引用
         * ### 2. = - 赋值操作符
         * - 将右边创建的对象的内存地址赋值给左边的引用变量 s
         * ### 3. new SectionSix02() - 创建对象
         * - new ：关键字，用于在堆内存中分配空间创建对象
         * - SectionSix02() ：调用构造方法（constructor）初始化对象
         *   - 因为 SectionSix02 类没有显式定义构造方法，Java会自动提供一个 默认无参构造方法
         * - 作用 ：
         *   1. 在堆内存中为对象分配空间
         *   2. 初始化对象的成员变量（赋予默认值）
         *   3. 返回对象的内存地址
         *
         *     栈内存 (Stack)                       堆内存 (Heap)
         * ┌───────────────────┐             ┌───────────────────────┐
         * │ s (quote)         │ ──────────> │ SectionSix02 object   │
         * │ (address 0x...)   │             │ - type_byte = 0       │
         * └───────────────────┘             │ - type_short = 0      │
         *                                   │ - type_int = 0        │
         *                                   │ - type_long = 0       │
         *                                   │ - type_float = 0.0    │
         *                                   │ - type_double = 0.0   │
         *                                   │ - type_char = '\u0000'│
         *                                   │ - type_string = null  │
         *                                   │ - type_boolean = false│
         *                                   └───────────────────────┘
         * ## 完整执行流程
         * 1. 声明引用 ： SectionSix02 s - 在栈中创建引用变量
         * 2. 创建对象 ： new SectionSix02() - 在堆中分配内存并初始化
         * 3. 建立关联 ： = - 将对象地址赋值给引用变量 s
         * 之后就可以通过 s 来访问对象的成员变量和方法了
         */
        SectionSix02 s = new SectionSix02();

        /**
         * 对象的使用
         * 对象.类成员 →属性/方法();
         */
        s.type_byte = 1;                              //使用类成员属性（变量）
        s.type_short = 2;
        s.type_int = 3;
        s.type_long = 4;
        s.type_float = 5;
        s.type_double = 6;
        s.type_char = 7;
        s.type_string = "类成员属性的使用";
        s.type_boolean = true;

        s.int_add((byte) 1, (short) 10, (int) 100, (long) 1000L);  //使用类成员方法
        s.withoutArgument();
        s.argument_int();
        s.argument_double();
        s.argument_char();
        s.argument_boolean();
        s.argument_string();
        s.returnStringObject();
        s.returnIntegerObject();
        s.returnDoubleObject();
        s.returnIntArray();
        s.returnSelfObject();
        s.hasArgumentNoReturn("输入消息");
        s.takeObjectAsArgument("字符串对象", 999);

        /**
         * 对象的销毁（了解即可）
         *<p>
         * 一、垃圾回收机制概述
         * Java使用自动垃圾回收（GC）机制管理对象生命周期，开发者无需手动释放内存
         *<p>
         * 二、核心概念：不可达 vs 消亡
         * - 不可达：对象没有任何引用指向它，程序无法再访问到该对象
         * - 消亡：对象被垃圾回收器回收，占用的内存被释放
         * - 关系：不可达是消亡的必要前提，但不可达不等于立即消亡
         *   不可达对象会被GC标记，在未来某个不确定的时间点被回收
         *<p>
         * 三、对象变得不可达的常见情况
         * 1. 对象引用超出其作用域，引用变量失效
         * 2. 将对象引用显式赋值为null，断开引用与对象的关联
         * 3. 引用重新指向其他对象，原对象失去引用
         *<p>
         * 四、资源释放（与对象销毁的区别）
         * - 对象销毁：由GC自动管理，释放堆内存
         * - 资源释放：需要手动处理，释放系统资源（文件句柄、网络连接、数据库连接等）
         * - 对于实现了AutoCloseable接口的对象，推荐使用try-with-resources语句自动管理
         *<p>
         * 五、垃圾回收相关注意事项
         * - finalize()方法：Java 9已标记为过时，JDK 18起标记为@Deprecated(forRemoval=true)（计划移除），不应依赖它进行资源清理
         *   替代方案：try-with-resources（推荐）或 Cleaner API（JDK 9+）
         * - System.gc()：只是建议JVM进行垃圾回收，JVM可以忽略此请求，无法强制启动
         */

        //s.finalize();           会报错！注释掉！ - finalize()方法：Java 9+已弃用，JDK 18+标记forRemoval（计划移除），不应依赖它进行资源清理
        /**手动调用 finalize() 的问题：
         * 1. finalize() 是垃圾回收器自动调用的方法 ，不是给开发者手动调用的
         * 2. Java 9+ 已标记为过时（deprecated）
         * 3. 即使手动调用，也不会触发对象销毁 ，只是执行了该方法的代码
         * 4. 违反了Java的设计原则
         */
        System.gc();                                //建议JVM进行垃圾回收（只是建议，JVM可以忽略此请求，无法强制启动）
    }
}
