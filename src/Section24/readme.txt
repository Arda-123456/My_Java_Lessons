第二十四章 Lambda表达式
24.1 Lambda表达式概述
24.1.1 什么是Lambda表达式
24.1.2 为什么需要Lambda表达式
匿名内部类的局限
代码即数据的思想
24.1.3 Lambda表达式与函数式编程
24.2 函数式接口
24.2.1 函数式接口的定义
SAM（Single Abstract Method）原则
@FunctionalInterface注解
24.2.2 自定义函数式接口
24.2.3 java.util.function常用内置接口
Predicate<T>          断言型，T -> boolean
Function<T,R>         函数型，T -> R
Consumer<T>           消费型，T -> void
Supplier<T>           供给型，() -> T
UnaryOperator<T>      一元运算，T -> T
BinaryOperator<T>     二元运算，(T,T) -> T
24.3 Lambda表达式的语法
24.3.1 基本语法结构
(参数列表) -> { 方法体 }
24.3.2 语法的简化形式
无参数：() -> 表达式
单参数：x -> 表达式（可省略括号）
多参数：(x, y) -> 表达式
单语句体：可省略大括号和return
24.3.3 类型推断
由目标类型推断参数类型
配合var的注意事项
24.4 方法引用
24.4.1 方法引用的四种形式
静态方法引用    ClassName::staticMethod
实例方法引用    instance::method
类的实例方法引用 ClassName::instanceMethod
构造方法引用    ClassName::new
24.4.2 方法引用与Lambda的等价转换
24.5 Lambda表达式中的变量作用域
24.5.1 捕获局部变量（effectively final）
24.5.2 捕获成员变量与静态变量
24.5.3 this关键字的指向
Lambda中的this指向外部类
匿名内部类中的this指向自身
24.6 Lambda与Stream API
24.6.1 Stream简介
24.6.2 中间操作 filter / map / sorted / distinct
24.6.3 终端操作 forEach / collect / reduce / count
24.6.4 集合的Lambda风格遍历与处理
24.7 难点解答
24.7.1 Lambda表达式与匿名内部类的区别
表面上Lambda是匿名内部类的简写，但二者底层机制不同：匿名内部类编译后会生成独立的.class文件，每次使用都会创建新对象；Lambda在底层
使用invokedynamic指令配合LambdaMetafactory按需生成实现，无新增.class文件，且对无状态Lambda会复用同一个实例。此外二者的this含义
也不同：匿名内部类的this指向匿名类实例本身，Lambda的this指向定义它的外部类实例。
24.7.2 effectively final 是什么意思
Lambda（以及匿名内部类）只能捕获"有效最终"（effectively final）的局部变量——即变量虽未显式声明final，但在初始化后不再被修改。
原因在于Lambda被调用的时机可能晚于其所在方法的栈帧销毁，捕获的变量实际上是被复制进Lambda对象的字段。如果允许修改，外部修改与
Lambda内部读到的就会不一致，因此Java在编译期就直接禁止。
24.7.3 函数式接口与SAM类型
"函数式接口"指仅含一个抽象方法的接口（Single Abstract Method）。它可以同时声明若干default方法、static方法、以及继承自Object的
public方法（如equals、toString），这些都不计入"抽象方法"数量。@FunctionalInterface不是必须，但加上后编译器会校验，避免后续误改
导致接口不再函数式。
24.7.4 什么时候用Lambda，什么时候用方法引用？
当Lambda体只是简单调用某个已有方法时优先使用方法引用，例如list.forEach(System.out::println)比list.forEach(x -> System.out.println(x))
更简洁、可读性更好。但若Lambda体需要做额外逻辑、参数顺序需要调整、或要捕获额外上下文时，仍应使用Lambda表达式。
24.7.5 Lambda会带来性能问题吗？
首次调用Lambda时JVM会触发invokedynamic的链接过程，这一次有少量开销；之后调用与普通方法基本相当。无状态Lambda（不捕获外部变量）
会被缓存复用，几乎无额外对象分配开销；有状态Lambda每次都会创建新对象，热点路径中需注意。总体而言，Lambda的性能在绝大多数业务
场景下完全可接受，不必为微优化而回退到匿名内部类。
24.8 小结及补充

补充知识：
1. Lambda表达式由Java 8（2014年）引入，是Java迈向函数式编程的标志性特性，至JDK 25 LTS已成为日常开发的核心工具。
2. Lambda的本质：把"行为"作为参数传递。它配合Stream、Optional、CompletableFuture等API，可极大简化集合处理、异步编程的代码。
3. 函数式接口的常用扩展：
   - BiFunction<T,U,R>、BiPredicate<T,U>、BiConsumer<T,U>：双参版本
   - IntFunction、LongFunction、DoubleFunction：避免基本类型的装箱拆箱
   - 推荐：处理基本类型的大数据量运算时，优先使用基本类型特化接口
4. Lambda的常见使用场景：
   - 集合遍历与转换（list.stream().map(...).filter(...).toList()）
   - 事件回调（按钮点击：button.addActionListener(e -> ...)）
   - 比较器（list.sort(Comparator.comparing(User::getAge)))
   - 资源处理（Optional.ofNullable(x).ifPresent(...)）
   - 多线程任务（new Thread(() -> {...}).start()、ExecutorService.submit(...)）
5. 与现代Java特性的协同（JDK 25 LTS可用）：
   - 与Records组合：Records天然不可变，配合Stream/Lambda做数据流转更简洁
   - 与Switch表达式：复杂判断逻辑可用Switch表达式替代多重三元/if-else
   - 与var关键字：局部变量类型推断让Lambda链式调用更紧凑
   - 与虚拟线程：Thread.startVirtualThread(() -> task())轻量级并发
6. 编码规范建议：
   - 单行Lambda优先省略大括号和return
   - Lambda体超过3行时考虑提取为命名方法 + 方法引用
   - 避免在Lambda里做副作用过强的操作（违反函数式风格、难以调试）
   - 优先使用方法引用提升可读性
7. 学习路径建议：先掌握函数式接口与基本Lambda语法 → 熟练四种方法引用 → 学习Stream API的常用算子 → 在实际项目里替换旧式循环和匿名内部类。
