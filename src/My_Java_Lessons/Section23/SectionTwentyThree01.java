package My_Java_Lessons.Section23;

import java.lang.foreign.*;
import java.lang.invoke.*;
import java.util.*;

/**
 * 第23章 本地方法（JNI 传统方式 + JDK 22+ Panama API 对比）
 *
 * 本章涵盖 Java 调用本地（C/C++）代码的两种方式：
 *
 *   23.1 JNI（Java Native Interface）—— 传统方式
 *   23.2 Panama API（Foreign Function & Memory API）—— JDK 22+ 现代方式
 *   23.3 两种方式的详细对比
 *
 * 传统 JNI 流程（概念演示，需要 C 编译器才能实际运行）：
 *   1. Java 中声明 native 方法
 *   2. javac 编译 → .class
 *   3. javac -h 生成 .h 头文件
 *   4. 编写 C 代码实现 native 方法
 *   5. 编译 C 代码为 .dll/.so 动态库
 *   6. Java 中 System.loadLibrary() 加载 → 调用
 *
 * Panama API 流程（JDK 22+，无需 C 编译器）：
 *   1. 使用 Linker 查找本地函数
 *   2. 创建 MethodHandle
 *   3. 使用 Arena 管理内存
 *   4. 直接调用，无需 JNI 胶水代码
 *
 * 运行 Panama 示例需要添加 JVM 参数：
 *   java --enable-native-access=ALL-UNNAMED -cp out My_Java_Lessons.Section23.SectionTwentyThree01
 *
 * 参考资料：
 *   - corejava-bookcode/v2ch13（原书第12版 jnidemo + ffmdemo 示例）
 *   - JEP 454: Foreign Function & Memory API (Final)
 *   - https://docs.oracle.com/en/java/javase/22/docs/api/java.base/java/lang/foreign/package-summary.html
 *
 * @author Auto-generated
 * @version JDK 26
 */
public class SectionTwentyThree01 {

    public static void main(String[] args) throws Throwable {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║       第23章 本地方法（JNI vs Panama API）                ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println();

        demoJNIConcept();
        demoPanamaPrintf();
        demoPanamaGetenv();
        demoPanamaQsort();
        demoPanamaMemoryManagement();
        demoComparison();

        printSummary();
    }

    // =========================================================================
    // 23.1 JNI 传统方式（概念演示）
    // =========================================================================

    /**
     * JNI 是 Java 调用本地代码的传统方式，自 JDK 1.1 (1997) 起可用。
     *
     * native 方法声明：
     *   public native int printf(String format);
     *
     * JNI 的缺点：
     *   - 需要 C/C++ 编译器
     *   - 需要编写 JNI 胶水代码（jni.h）
     *   - 手动管理内存（容易内存泄漏）
     *   - 跨平台编译麻烦
     *   - 性能开销（JNI 边界穿越）
     *   - 调试困难（Java + C 混合调试）
     */
    static void demoJNIConcept() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  23.1 JNI 传统方式（概念演示）");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        System.out.println("  JNI 完整流程（以调用 C 的 printf 为例）:");
        System.out.println();

        // 步骤 1: Java native 声明
        System.out.println("  步骤 1: 在 Java 中声明 native 方法");
        System.out.println("  ┌──────────────────────────────────────────────────────┐");
        System.out.println("  │  public class HelloNative {                          │");
        System.out.println("  │      public static native int printf(String format); │");
        System.out.println("  │                                                      │");
        System.out.println("  │      static {                                        │");
        System.out.println("  │          System.loadLibrary(\"HelloNative\");          │");
        System.out.println("  │      }                                               │");
        System.out.println("  │  }                                                   │");
        System.out.println("  └──────────────────────────────────────────────────────┘");
        System.out.println();

        // 步骤 2: 生成头文件
        System.out.println("  步骤 2: 生成 JNI 头文件");
        System.out.println("    javac HelloNative.java");
        System.out.println("    javac -h . HelloNative.java  // 生成 HelloNative.h");
        System.out.println();

        // 步骤 3: C 实现
        System.out.println("  步骤 3: 编写 C 实现代码 (HelloNative.c)");
        System.out.println("  ┌──────────────────────────────────────────────────────┐");
        System.out.println("  │  #include \"HelloNative.h\"                            │");
        System.out.println("  │  #include <stdio.h>                                   │");
        System.out.println("  │                                                      │");
        System.out.println("  │  JNIEXPORT jint JNICALL                              │");
        System.out.println("  │  Java_HelloNative_printf(JNIEnv* env,                │");
        System.out.println("  │      jclass cls, jstring format) {                   │");
        System.out.println("  │      const char* str =                               │");
        System.out.println("  │          (*env)->GetStringUTFChars(env, format, 0);  │");
        System.out.println("  │      int result = printf(\"%s\", str);                 │");
        System.out.println("  │      (*env)->ReleaseStringUTFChars(env, format, str);│");
        System.out.println("  │      return result;                                  │");
        System.out.println("  │  }                                                   │");
        System.out.println("  └──────────────────────────────────────────────────────┘");
        System.out.println();

        // 步骤 4: 编译动态库
        System.out.println("  步骤 4: 编译为动态链接库");
        System.out.println("    # Windows:");
        System.out.println("    cl -I\"%JAVA_HOME%\\include\" -I\"%JAVA_HOME%\\include\\win32\" \\");
        System.out.println("       -LD HelloNative.c -FeHelloNative.dll");
        System.out.println();
        System.out.println("    # Linux:");
        System.out.println("    gcc -shared -fPIC -I$JAVA_HOME/include \\");
        System.out.println("        -I$JAVA_HOME/include/linux HelloNative.c -o libHelloNative.so");
        System.out.println();

        // 步骤 5: 运行
        System.out.println("  步骤 5: 运行");
        System.out.println("    java -Djava.library.path=. HelloNative");
        System.out.println();
    }

    // =========================================================================
    // 23.2 Panama API —— JDK 22+ 现代方式
    // =========================================================================

    /**
     * Panama API (JEP 454) 是 JDK 22+ 的 Foreign Function & Memory API。
     * 它让 Java 可以直接调用本地函数，无需 JNI 胶水代码。
     *
     * 核心 API：
     *   - Linker:          本地函数链接器
     *   - MethodHandle:    函数句柄（用于调用）
     *   - Arena:           内存管理（类似 C 的 malloc/free）
     *   - MemorySegment:   内存段（操作本地内存）
     *   - FunctionDescriptor: 函数签名描述
     *   - ValueLayout:     值布局（int, long, float, address 等）
     *
     * 优势：无需 C 编译器，纯 Java 代码，自动内存管理。
     */
    static void demoPanamaPrintf() throws Throwable {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  23.2a Panama API —— 调用 C 的 printf");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        // 获取本地链接器
        Linker linker = Linker.nativeLinker();

        // 查找 C 的 printf 函数
        // printf 签名: int printf(const char* format, ...)
        MethodHandle printf = linker.downcallHandle(
                linker.defaultLookup().findOrThrow("printf"),
                FunctionDescriptor.of(ValueLayout.JAVA_INT, ValueLayout.ADDRESS));

        // 使用 Arena 管理内存（类似 C 的 malloc）
        try (Arena arena = Arena.ofConfined()) {
            // 在本地内存中分配字符串
            MemorySegment str = arena.allocateFrom("  Panama calling C printf: Hello from Java!\n");

            // 调用 printf
            int result = (int) printf.invoke(str);
            System.out.printf("  printf 返回打印字符数: %d%n", result);
        }
        System.out.println();
    }

    /**
     * 调用 C 的 getenv 函数获取环境变量。
     *
     * getenv 签名: char* getenv(const char* name)
     * 返回指向字符串的指针，如果环境变量不存在则返回 NULL。
     */
    static void demoPanamaGetenv() throws Throwable {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  23.2b Panama API —— 调用 C 的 getenv");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        Linker linker = Linker.nativeLinker();

        // getenv: char* getenv(const char* name)
        MethodHandle getenv = linker.downcallHandle(
                linker.defaultLookup().findOrThrow("getenv"),
                FunctionDescriptor.of(ValueLayout.ADDRESS, ValueLayout.ADDRESS));

        try (Arena arena = Arena.ofConfined()) {
            // 查询几个环境变量
            String[] envNames = { "OS", "USERNAME", "COMPUTERNAME", "PROCESSOR_ARCHITECTURE" };
            for (String name : envNames) {
                MemorySegment namePtr = arena.allocateFrom(name);
                MemorySegment result = (MemorySegment) getenv.invoke(namePtr);

                if (result.equals(MemorySegment.NULL)) {
                    System.out.printf("    %s = (not set)%n", name);
                } else {
                    // 从本地内存读取 C 字符串
                    String value = result.reinterpret(Long.MAX_VALUE).getString(0);
                    System.out.printf("    %s = %s%n", name, value);
                }
            }
        }
        System.out.println();
    }

    /**
     * 使用 Panama 调用 C 的 qsort 函数，演示 upcall（Java 回调 C）。
     *
     * qsort 签名:
     *   void qsort(void* base, size_t nmemb, size_t size,
     *              int (*compar)(const void*, const void*));
     *
     * 这里 Java 提供比较函数，C 的 qsort 回调 Java —— 这就是 upcall。
     */
    static void demoPanamaQsort() throws Throwable {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  23.2c Panama API —— 调用 C 的 qsort（含 upcall）");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        Linker linker = Linker.nativeLinker();

        // 查找 qsort
        MethodHandle qsort = linker.downcallHandle(
                linker.defaultLookup().findOrThrow("qsort"),
                FunctionDescriptor.ofVoid(
                        ValueLayout.ADDRESS,          // void* base
                        ValueLayout.JAVA_LONG,        // size_t nmemb
                        ValueLayout.JAVA_LONG,        // size_t size
                        ValueLayout.ADDRESS));         // comparator function pointer

        // 定义 Java 比较函数（upcall 目标）
        MethodHandle compHandle = MethodHandles.lookup()
                .findStatic(SectionTwentyThree01.class, "intCompare",
                        MethodType.methodType(int.class, MemorySegment.class, MemorySegment.class));

        // 将 Java 方法包装为 C 函数指针
        MemorySegment compStub = linker.upcallStub(
                compHandle,
                FunctionDescriptor.of(ValueLayout.JAVA_INT,
                        ValueLayout.ADDRESS.withTargetLayout(ValueLayout.JAVA_INT),
                        ValueLayout.ADDRESS.withTargetLayout(ValueLayout.JAVA_INT)),
                Arena.ofAuto());

        // 准备排序数据
        int[] data = { 42, 17, 88, 3, 55, 23, 71, 9, 64, 31 };
        System.out.printf("  排序前: %s%n", Arrays.toString(data));

        try (Arena arena = Arena.ofConfined()) {
            // 将 int 数组写入本地内存
            MemorySegment cdata = arena.allocateFrom(ValueLayout.JAVA_INT, data);

            // 调用 C 的 qsort，Java 提供比较函数
            qsort.invoke(cdata, (long) data.length, ValueLayout.JAVA_INT.byteSize(), compStub);

            // 从本地内存读回排序后的数组
            int[] sorted = cdata.toArray(ValueLayout.JAVA_INT);
            System.out.printf("  排序后: %s%n", Arrays.toString(sorted));
        }
        System.out.println("  （qsort 是 C 函数，比较函数是 Java 回调 —— 这就是 upcall）");
        System.out.println();
    }

    /**
     * Java 回调函数，供 C 的 qsort 使用。
     * 比较两个 int 值。
     */
    static int intCompare(MemorySegment a, MemorySegment b) {
        return Integer.compare(a.get(ValueLayout.JAVA_INT, 0),
                b.get(ValueLayout.JAVA_INT, 0));
    }

    // =========================================================================
    // 23.3 Panama 内存管理
    // =========================================================================

    /**
     * Arena 是 Panama API 的内存管理核心，类似 C 的 malloc/free，
     * 但更安全（自动释放、防止 use-after-free）。
     *
     * Arena 类型：
     *   - Arena.ofConfined():  限定范围，try-with-resources 自动释放
     *   - Arena.ofShared():    多线程共享
     *   - Arena.ofAuto():      GC 自动回收
     *   - Arena.global():      全局（永不释放，类似 C 的 static）
     *
     * MemorySegment:
     *   - 表示一块本地内存，可以读写基本类型
     *   - allocateFrom() 分配并初始化
     *   - get()/set() 读写数据
     */
    static void demoPanamaMemoryManagement() throws Throwable {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  23.3 Panama 内存管理（Arena + MemorySegment）");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        // --- 1. 分配和读写基本类型 ---
        System.out.println("  基本类型内存操作:");
        try (Arena arena = Arena.ofConfined()) {
            // 分配一个 int 大小的内存
            MemorySegment intPtr = arena.allocate(ValueLayout.JAVA_INT);
            intPtr.set(ValueLayout.JAVA_INT, 0, 42);
            System.out.printf("    写入 int: 42, 读取: %d%n", intPtr.get(ValueLayout.JAVA_INT, 0));

            // 分配一个 double 数组
            MemorySegment doubleArray = arena.allocateFrom(ValueLayout.JAVA_DOUBLE,
                    3.14, 2.72, 1.41, 1.73);
            System.out.print("    double 数组: ");
            for (long i = 0; i < 4; i++) {
                System.out.printf("%.2f ", doubleArray.get(ValueLayout.JAVA_DOUBLE, i * 8));
            }
            System.out.println();

            // 分配结构体（模拟 C 的 struct { int x; int y; }）
            System.out.println();
            System.out.println("  模拟 C 结构体 (struct Point { int x; int y; }):");
            MemorySegment point = arena.allocate(8);  // 2 * 4 bytes
            point.set(ValueLayout.JAVA_INT, 0, 100);   // x
            point.set(ValueLayout.JAVA_INT, 4, 200);   // y
            System.out.printf("    Point { x: %d, y: %d }%n",
                    point.get(ValueLayout.JAVA_INT, 0),
                    point.get(ValueLayout.JAVA_INT, 4));
        }
        // Arena 关闭后，内存自动释放（安全！）
        System.out.println("  （Arena 关闭，内存已自动释放 —— 无内存泄漏风险）");
        System.out.println();

        // --- 2. Arena 类型对比 ---
        System.out.println("  Arena 类型对比:");
        System.out.println("    ofConfined()  —— 限定范围，try 结束自动释放（推荐）");
        System.out.println("    ofShared()    —— 多线程共享，需手动关闭");
        System.out.println("    ofAuto()      —— GC 自动回收（性能较低）");
        System.out.println("    global()      —— 永不释放（类似 C 的 static/malloc 不 free）");
        System.out.println();
    }

    // =========================================================================
    // 23.4 JNI vs Panama 详细对比
    // =========================================================================

    static void demoComparison() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  23.4 JNI vs Panama API 详细对比");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        System.out.println("  ┌──────────────────┬────────────────────┬────────────────────┐");
        System.out.println("  │ 对比维度         │ JNI (传统)         │ Panama (JDK 22+)   │");
        System.out.println("  ├──────────────────┼────────────────────┼────────────────────┤");
        System.out.println("  │ 需要 C 编译器    │ ✓ 是              │ ✗ 否               │");
        System.out.println("  │ 胶水代码         │ 需要 JNI .h/.c     │ 纯 Java            │");
        System.out.println("  │ 内存管理         │ 手动（易泄漏）      │ Arena 自动管理      │");
        System.out.println("  │ 类型安全         │ 弱（void*）        │ 强（ValueLayout）   │");
        System.out.println("  │ 跨平台编译       │ 每平台单独编译      │ 纯 Java，无需编译   │");
        System.out.println("  │ 调试难度         │ 高（Java+C混合）    │ 中（纯 Java 调试）  │");
        System.out.println("  │ 性能             │ JNI 边界有开销      │ 较低（直接调用）    │");
        System.out.println("  │ 可用版本         │ JDK 1.1+           │ JDK 22+（正式版）  │");
        System.out.println("  │ 回调(upcall)     │ 复杂（JNI env）     │ 简洁（upcallStub）  │");
        System.out.println("  │ 生态成熟度       │ 非常成熟            │ 较新，持续发展      │");
        System.out.println("  └──────────────────┴────────────────────┴────────────────────┘");
        System.out.println();

        System.out.println("  何时使用本地方法？");
        System.out.println("    ✓ 需要调用操作系统 API（如 Windows Registry）");
        System.out.println("    ✓ 需要调用已有的 C/C++ 库（如 OpenCV、FFmpeg）");
        System.out.println("    ✓ 需要极致性能（如密码学、科学计算）");
        System.out.println("    ✗ 日常业务开发不需要（Java 标准库已足够）");
        System.out.println();
    }

    // =========================================================================
    // 总结
    // =========================================================================

    static void printSummary() {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                      本章要点总结                        ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("  ┌─────────────────────────────────────────────────────────────┐");
        System.out.println("  │ 1. JNI 是传统方式：native 声明 → C 实现 → 动态库加载       │");
        System.out.println("  │ 2. JNI 缺点：需 C 编译器、胶水代码、手动内存管理            │");
        System.out.println("  │ 3. Panama API 是 JDK 22+ 现代方式：纯 Java 调用 C 函数      │");
        System.out.println("  │ 4. Arena 自动管理本地内存，杜绝内存泄漏                      │");
        System.out.println("  │ 5. upcall 让 C 函数可以回调 Java 方法                        │");
        System.out.println("  │ 6. 新项目优先使用 Panama API，旧项目可逐步迁移               │");
        System.out.println("  └─────────────────────────────────────────────────────────────┘");
        System.out.println();
        System.out.println("  实用建议:");
        System.out.println("    • JDK 26 项目优先使用 Panama API（无需 C 编译器）");
        System.out.println("    • 了解 JNI 概念即可，实际开发中越来越少见");
        System.out.println("    • 性能敏感场景可考虑 Panama，但先用 Java 优化");
        System.out.println();
    }
}
