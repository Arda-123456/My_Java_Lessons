# My_Java_Lessons.Section23 本地方法 - 知识总结

## 📖 章节概述

本章介绍 Java 调用本地（C/C++）代码的两种方式：**传统 JNI**（1997 年至今）和 **现代 Panama API**（JDK 22+）。Panama API 无需 C 编译器，纯 Java 即可调用本地函数，是 JNI 的现代替代方案。

---

## 核心知识

### 1. JNI 传统方式（概念了解）

**JNI 流程**：Java native 声明 → 生成 .h → C 实现 → 编译动态库 → `System.loadLibrary()` 加载

```java
// Java 声明
public static native int printf(String format);
static { System.loadLibrary("HelloNative"); }
```

```c
// C 实现 (HelloNative.c)
JNIEXPORT jint JNICALL Java_HelloNative_printf(
    JNIEnv* env, jclass cls, jstring format) {
    const char* str = (*env)->GetStringUTFChars(env, format, 0);
    int result = printf("%s", str);
    (*env)->ReleaseStringUTFChars(env, format, str);
    return result;
}
```

**JNI 缺点**：需 C 编译器、胶水代码、手动内存管理、跨平台编译麻烦。

### 2. Panama API（JDK 22+，推荐）⭐

**Panama API 无需 C 编译器，纯 Java 调用本地函数。**

#### 核心 API

| 类 | 作用 |
|----|------|
| `Linker` | 本地函数链接器 |
| `MethodHandle` | 函数句柄 |
| `Arena` | 内存管理（类似 malloc/free） |
| `MemorySegment` | 本地内存段 |
| `FunctionDescriptor` | 函数签名描述 |
| `ValueLayout` | 值布局（JAVA_INT, ADDRESS 等） |

#### 调用 C 的 printf

```java
Linker linker = Linker.nativeLinker();
MethodHandle printf = linker.downcallHandle(
    linker.defaultLookup().findOrThrow("printf"),
    FunctionDescriptor.of(ValueLayout.JAVA_INT, ValueLayout.ADDRESS));

try (Arena arena = Arena.ofConfined()) {
    MemorySegment str = arena.allocateFrom("Hello from Panama!\n");
    int result = (int) printf.invoke(str);
}
```

#### 调用 C 的 qsort（含 upcall）

```java
// Java 提供比较函数，C 的 qsort 回调 Java —— upcall
MemorySegment compStub = linker.upcallStub(
    compHandle,
    FunctionDescriptor.of(JAVA_INT, ADDRESS, ADDRESS),
    Arena.ofAuto());
qsort.invoke(cdata, length, JAVA_INT.byteSize(), compStub);
```

#### Arena 类型

| 类型 | 说明 |
|------|------|
| `ofConfined()` | 限定范围，try 结束自动释放 ✅ 推荐 |
| `ofShared()` | 多线程共享，需手动关闭 |
| `ofAuto()` | GC 自动回收（性能较低） |
| `global()` | 永不释放 |

### 3. JNI vs Panama 对比

| 维度 | JNI | Panama |
|------|-----|--------|
| 需要 C 编译器 | ✓ 是 | ✗ 否 |
| 胶水代码 | 需要 | 纯 Java |
| 内存管理 | 手动（易泄漏） | Arena 自动 |
| 类型安全 | 弱（void*） | 强（ValueLayout） |
| 跨平台编译 | 每平台单独编译 | 纯 Java，无需编译 |
| 回调（upcall） | 复杂 | 简洁 |
| 可用版本 | JDK 1.1+ | JDK 22+ |

---

## 示例代码

| 文件 | 说明 |
|------|------|
| [SectionTwentyThree01.java](./SectionTwentyThree01.java) | 综合演示：JNI 概念、Panama printf/getenv/qsort+upcall、内存管理、对比表 |

**运行命令**（需 `--enable-native-access`）：
```bash
javac -encoding UTF-8 -d out src/My_Java_Lessons.Section23/SectionTwentyThree01.java
java --enable-native-access=ALL-UNNAMED -cp out My_Java_Lessons.Section23.SectionTwentyThree01
```

---

## 实用建议

- JDK 26 项目优先使用 **Panama API**（无需 C 编译器）
- 了解 JNI 概念即可，实际开发中越来越少见
- 何时需要本地方法：调用操作系统 API、已有 C/C++ 库、极致性能场景
- 日常业务开发不需要本地方法（Java 标准库已足够）
