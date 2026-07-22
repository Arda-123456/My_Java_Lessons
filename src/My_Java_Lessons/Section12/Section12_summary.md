# My_Java_Lessons.Section12 I/O（输入/输出） - 知识总结

## 📖 章节概述

本章主要介绍 Java 中的 I/O（输入/输出）流体系，包括流的基本概念与分类、四大抽象类（InputStream、OutputStream、Reader、Writer）、File 类文件操作、文件输入/输出流（字节流与字符流）、以及带缓冲的输入/输出流。通过本章的学习，你将掌握 Java I/O 流的核心概念和使用方法，理解字节流与字符流的区别，能够正确使用各种流进行文件读写操作。

---

## ⚠️ I/O 编程重要规范

> **在开始学习 I/O 流之前，必须先了解以下核心规范。** 违反这些规范是 I/O 编程中最常见也最难以排查的 Bug 来源。

### 1. 资源管理：必须关闭流

I/O 流在使用完毕后**必须关闭**，否则会导致系统资源泄漏（文件句柄、内存等）。

**规范要求**：

```java
// ✅ 正确做法：使用 try-with-resources 自动关闭流（Java 7+）
try (FileInputStream fis = new FileInputStream("file.txt")) {
    // 使用流
} // 自动调用 close()，即使发生异常也会关闭

// ✅ 正确做法：传统 try-catch-finally 手动关闭
FileInputStream fis = null;
try {
    fis = new FileInputStream("file.txt");
    // 使用流
} catch (IOException e) {
    e.printStackTrace();
} finally {
    if (fis != null) {
        fis.close();    // finally 块保证即使异常也会关闭
    }
}

// ❌ 错误做法：不关闭流（资源泄漏）
FileInputStream fis = new FileInputStream("file.txt");
fis.read();    // 读取完毕后没有关闭！
```

**不关闭流可能出现的问题**：

| 问题 | 表现 |
|------|------|
| 文件句柄泄漏 | 打开文件数超限，程序崩溃 |
| 数据丢失 | 缓冲区中的数据未写入文件 |
| 文件锁定 | 其他程序无法访问该文件 |
| 内存泄漏 | 长时间运行后内存耗尽 |

> **记忆口诀**："用完流，一定要关；try-with-resources 最方便"

### 2. 包装流关闭顺序

当使用装饰器模式包装流时（如 `new BufferedInputStream(new FileInputStream(...))`），关闭顺序很重要。

```java
// ✅ 正确做法：先关外层包装流，再关内层流
FileWriter fw = new FileWriter("file.txt");
BufferedWriter bw = new BufferedWriter(fw);
bw.write("内容");
bw.close();    // 先关外层（自动 flush + 关闭内层）
fw.close();    // 再关内层（此时已关闭，相当于空操作）

// ✅ 最佳做法：try-with-resources 自动按正确顺序关闭
try (BufferedWriter bw = new BufferedWriter(new FileWriter("file.txt"))) {
    bw.write("内容");
} // bw.close() 自动关闭内部的 fw

// ❌ 错误做法：先关内层，外层缓冲区数据可能丢失
fw.close();    // 先关内层 → bw 缓冲区数据可能丢失！
bw.close();    // 后关外层 → 可能抛异常或数据不完整
```

**关键要点**：
- 外层包装流的 `close()` 会先 `flush()` 缓冲区，再关闭内层流
- 如果先关内层流，外层缓冲区中尚未写入的数据可能丢失
- `try-with-resources` 会自动按正确的逆序关闭所有流（**推荐**）

### 3. 字符编码规范

```java
// ✅ 正确做法：指定编码读写文件（Java 11+）
try (FileReader fr = new FileReader(file, StandardCharsets.UTF_8)) { ... }
try (FileWriter fw = new FileWriter(file, StandardCharsets.UTF_8)) { ... }

// ✅ 正确做法：使用 InputStreamReader/OutputStreamWriter 指定编码（Java 7+）
try (BufferedReader br = new BufferedReader(
        new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) { ... }

// ❌ 错误做法：不指定编码，依赖平台默认编码（不同系统可能乱码）
try (FileReader fr = new FileReader("file.txt")) { ... }    // 使用平台默认编码
```

**常见编码问题**：

| 场景 | 问题 | 解决方案 |
|------|------|----------|
| 中文乱码 | 使用字节流逐字节读取中文 | 使用字符流或一次性读取再转字符串 |
| 跨平台乱码 | FileReader 使用平台默认编码 | 指定 UTF-8 编码 |
| BOM 标记 | 某些编辑器写入 UTF-8 BOM | 使用 BOMInputStream 处理 |

### 4. 字节流与字符流选择

| 数据类型 | 推荐流类型 | 原因 |
|----------|-----------|------|
| 文本文件（.txt, .csv, .java） | FileReader / FileWriter | 正确处理字符编码 |
| 二进制文件（图片、音频、视频） | FileInputStream / FileOutputStream | 不涉及编码转换 |
| 需要指定编码的文本 | InputStreamReader / OutputStreamWriter | 可指定任意编码 |

### 5. 其他重要规范

| 规范 | 说明 | 违反后果 |
|------|------|----------|
| read() 返回值必须检查 | read() 返回 -1 表示流末尾 | 死循环或越界 |
| read(byte[]) 只用实际读取的字节 | `new String(buf, 0, bytesRead)` | 输出垃圾数据 |
| 缓冲流写入后要 flush 或 close | 数据可能在缓冲区中 | 文件为空或数据不完整 |
| File.delete() 只能删空目录 | 非空目录需递归删除 | 删除失败（返回 false） |
| FileInputStream 文件不存在抛异常 | FileNotFoundException | 程序崩溃 |

---

## 📚 章节结构

```
第十二章 I/O(输入/输出)
├── 12.1 流概述
│   ├── 12.1.1 流的分类
│   └── 12.1.2 四大抽象类
├── 12.2 输入/输出流
│   ├── 12.2.1 输入流
│   │   ├── InputStream 类
│   │   └── Reader 类
│   └── 12.2.2 输出流
│       ├── OutputStream 类
│       └── Writer 类
├── 12.3 File 类
│   ├── 12.3.1 创建文件对象
│   ├── 12.3.2 文件操作
│   └── 12.3.3 文件夹操作
├── 12.4 文件输入/输出流
│   ├── 12.4.1 FileInputStream 类和 FileOutputStream 类
│   └── 12.4.2 FileReader 类与 FileWriter 类
├── 12.5 带缓冲的输入/输出流
│   ├── 12.5.1 BufferedInputStream 类与 BufferedOutputStream 类
│   ├── 12.5.2 BufferedReader 类与 BufferedWriter 类
│   ├── 12.5.3 CharArrayReader 类与 CharArrayWriter 类（补充）
│   ├── 12.5.4 StringReader 类与 StringWriter 类（补充）
│   └── 12.5.5 PrintStream 类与 PrintWriter 类（补充）
├── 12.6 难点解答
│   ├── 12.6.1 字节流与字符流
│   └── 12.6.2 输入/输出流的使用
└── 12.7 小结及补充
```

---

## 12.1 流概述

### 📌 核心概念

**教材原话**：
> 在程序开发过程中，将输入与输出设备之间的数据传递抽象为流。按照不同的分类方式，可以将流分为不同的类型：根据操作数据流的单元不同，可以分为字节流和字符流；根据流的流向不同，可以分为输入流和输出流。

**数据流向**：
```
数据源 → 输入流 → 内存 → 输出流 → 目的地
```

### 🔑 知识点

1. **流的分类**

**按数据单位分类**：

| 分类 | 数据单位 | 输入流抽象类 | 输出流抽象类 | 适用场景 |
|------|----------|-------------|-------------|----------|
| 字节流 | 字节（byte, 8 bit） | InputStream | OutputStream | 二进制文件（图片、音频、视频） |
| 字符流 | 字符（char, 16 bit） | Reader | Writer | 文本文件（txt、csv 等） |

**按流向分类**：

| 分类 | 字节流 | 字符流 | 说明 |
|------|--------|--------|------|
| 输入流 | InputStream | Reader | 从数据源读取数据到内存 |
| 输出流 | OutputStream | Writer | 将内存中的数据写入目的地 |

2. **四大抽象类**

| 抽象类 | 类型 | 说明 |
|--------|------|------|
| InputStream | 字节输入流 | 所有字节输入流的超类 |
| OutputStream | 字节输出流 | 所有字节输出流的超类 |
| Reader | 字符输入流 | 所有字符输入流的超类 |
| Writer | 字符输出流 | 所有字符输出流的超类 |

> 这四个抽象类中定义的方法在遇到错误时都会抛出 **IOException** 异常。IOException 是检查异常（checked exception），使用时必须显式处理（try-catch 捕获或方法声明 throws 抛出）。

3. **字节流与字符流的区别**

| 特点 | 字节流 | 字符流 |
|------|--------|--------|
| 数据单位 | 字节（byte, 8 bit） | 字符（char, 16 bit） |
| 抽象父类 | InputStream / OutputStream | Reader / Writer |
| 适用场景 | 二进制文件（图片、音频等） | 文本文件（txt、csv 等） |
| 编码处理 | 不涉及编码 | 涉及字符编码转换 |
| 缓冲区 | 不使用缓冲区（直接操作文件） | 使用缓冲区 |

**选择原则**：如果处理的是文本数据，优先使用字符流；如果处理的是二进制数据，则使用字节流。

4. **标准流**

Java 提供了三个标准流对象，由 System 类提供，在程序启动时自动创建：

| 标准流 | 类型 | 说明 |
|--------|------|------|
| System.in | InputStream | 标准输入流，通常连接到键盘 |
| System.out | PrintStream | 标准输出流，通常连接到控制台 |
| System.err | PrintStream | 标准错误流，通常连接到控制台 |

> 可以通过 `System.setIn()`、`System.setOut()`、`System.setErr()` 方法重定向这三个标准流。

### 📝 示例代码位置
```
My_Java_Lessons.Section12/
└── SectionTwelve01.java     # 流概述
```

---

## 12.2 输入/输出流

### 📌 核心概念

**教材原话**：
> Java 语言把输入/输出流有关的类都放在了 java.io 包中。所有与输入流有关的类都是 InputStream 或 Reader 的子类，所有与输出流有关的类都是 OutputStream 或 Writer 的子类。

### 🔑 知识点

1. **InputStream 类（字节输入流）**

**层次结构**：
```
InputStream
├── ByteArrayInputStream（内存字节数组输入流）
├── FileInputStream（文件字节输入流）
├── FilterInputStream
│   ├── BufferedInputStream（缓冲字节输入流）
│   ├── DataInputStream（数据字节输入流）
│   └── PushbackInputStream（推回字节输入流）
├── ObjectInputStream（对象输入流）
├── PipedInputStream（管道输入流）
└── SequenceInputStream（序列输入流）
```

**常用方法**：

| 方法名 | 返回值 | 说明 |
|--------|--------|------|
| read() | int | 读取一个字节（0~255），末尾返回 -1 |
| read(byte[] b) | int | 读取数据到字节数组，返回实际读取字节数 |
| read(byte[] b, int off, int len) | int | 读取 len 个字节到数组 off 位置 |
| mark(int readlimit) | void | 标记当前位置 |
| markSupported() | boolean | 判断是否支持标记 |
| reset() | void | 重置为标记位置 |
| skip(long n) | long | 跳过 n 个字节 |
| close() | void | 关闭输入流，释放资源 |

2. **Reader 类（字符输入流）**

**层次结构**：
```
Reader
├── BufferedReader → LineNumberReader
├── CharArrayReader
├── FilterReader → PushbackReader
├── InputStreamReader → FileReader
├── PipedReader
└── StringReader
```

**常用方法**：

| 方法名 | 返回值 | 说明 |
|--------|--------|------|
| read() | int | 读取一个字符，末尾返回 -1 |
| read(char[] c) | int | 读取数据到字符数组，返回实际读取字符数 |
| read(char[] c, int off, int len) | int | 读取 len 个字符到数组 off 位置 |
| mark(int readlimit) | void | 标记当前位置 |
| reset() | void | 重置为标记位置 |
| skip(long n) | long | 跳过 n 个字符 |
| ready() | boolean | 判断是否准备好读取 |
| close() | void | 关闭输入流，释放资源 |

> **注意**：Reader 的 `read()` 参数是 `char[]`（字符数组），而非 `byte[]`（字节数组）。Reader 还提供了 `ready()` 方法判断流中是否还有数据。

3. **OutputStream 类（字节输出流）**

**层次结构**：
```
OutputStream
├── ByteArrayOutputStream（内存字节数组输出流）
├── FileOutputStream（文件字节输出流）
├── FilterOutputStream
│   ├── BufferedOutputStream（缓冲字节输出流）
│   ├── DataOutputStream（数据字节输出流）
│   └── PrintStream（打印字节输出流）
├── ObjectOutputStream（对象输出流）
└── PipedOutputStream（管道输出流）
```

**常用方法**：

| 方法名 | 返回值 | 说明 |
|--------|--------|------|
| write(int b) | void | 写入一个字节（取 int 的低 8 位） |
| write(byte[] b) | void | 写入字节数组的全部数据 |
| write(byte[] b, int off, int len) | void | 写入字节数组从 off 开始的 len 个字节 |
| flush() | void | 刷新输出流，强制将缓冲区数据写入目的地 |
| close() | void | 关闭输出流，释放资源 |

4. **Writer 类（字符输出流）**

**层次结构**：
```
Writer
├── BufferedWriter
├── CharArrayWriter
├── FilterWriter
├── OutputStreamWriter → FileWriter
├── PipedWriter
├── PrintWriter
└── StringWriter
```

**常用方法**：

| 方法名 | 返回值 | 说明 |
|--------|--------|------|
| append(char c) | Writer | 追加一个字符 |
| append(CharSequence csq) | Writer | 追加一个字符序列 |
| write(int c) | void | 写入一个字符 |
| write(char[] c) | void | 写入字符数组的全部数据 |
| write(char[] c, int off, int len) | void | 写入字符数组从 off 开始的 len 个字符 |
| write(String str) | void | 写入一个字符串 |
| flush() | void | 刷新输出流 |
| close() | void | 关闭输出流，释放资源 |

> **append() vs write()**：`append()` 返回 Writer 本身（支持链式调用），`write()` 返回 void。

5. **PrintStream 与 PrintWriter**

| 特性 | PrintStream | PrintWriter |
|------|-------------|-------------|
| 基类 | FilterOutputStream（字节流） | Writer（字符流） |
| 便捷方法 | print()、println()、printf() | print()、println()、printf() |
| 典型实例 | System.out、System.err | 无内置实例 |
| 异常处理 | print/println 不抛 IOException | print/println 不抛 IOException |
| 适用场景 | 控制台输出、二进制数据 | 文本数据输出 |

6. **装饰器模式在 IO 中的应用**

Java IO 流体系大量使用了装饰器设计模式，通过"包装"基础流来增强功能：

| 装饰器 | 增强功能 | 常见组合 |
|--------|---------|---------|
| BufferedInputStream | 添加缓冲区 | `new BufferedInputStream(new FileInputStream(...))` |
| BufferedReader | 添加缓冲区 + readLine() | `new BufferedReader(new FileReader(...))` |
| InputStreamReader | 字节流→字符流桥接 | `new InputStreamReader(fis, charset)` |
| DataOutputStream | 写入基本数据类型 | `new DataOutputStream(new BufferedOutputStream(...))` |

### 📝 示例代码位置
```
My_Java_Lessons.Section12/
└── SectionTwelve02.java     # 输入/输出流
```

---

## 12.3 File 类

### 📌 核心概念

**教材原话**：
> File 类是 java.io 包中用来操作文件的类，通过调用 File 类的方法，可以实现创建、删除、重命名文件和目录，获取文件的大小、最后修改时间等信息的功能。

### 🔑 知识点

1. **创建文件对象（三种构造方法）**

| 构造方法 | 说明 | 示例 |
|---------|------|------|
| File(String pathname) | 传入完整路径字符串 | `new File("D:\\dir\\file.txt")` |
| File(String parent, String child) | 父路径 + 子名称 | `new File("D:\\dir", "file.txt")` |
| File(File parent, String child) | 父 File 对象 + 子名称 | `new File(parentDir, "file.txt")` |

> **注意**：File 对象只是路径的抽象表示，创建 File 对象**不会**在磁盘上创建文件/目录。

2. **文件操作方法**

| 方法名 | 返回值 | 说明 |
|--------|--------|------|
| exists() | boolean | 判断文件或目录是否存在 |
| createNewFile() | boolean | 不存在时创建文件，已存在返回 false |
| delete() | boolean | 删除文件或空目录 |
| renameTo(File dest) | boolean | 重命名或移动文件 |
| isFile() | boolean | 判断是否为文件 |
| isDirectory() | boolean | 判断是否为目录 |
| isHidden() | boolean | 判断是否隐藏文件 |
| canRead() / canWrite() / canExecute() | boolean | 判断可读/可写/可执行 |
| getName() | String | 获取文件/目录名称 |
| getPath() | String | 获取构造时传入的路径 |
| getAbsolutePath() | String | 获取绝对路径 |
| getParent() | String | 获取父目录路径 |
| length() | long | 获取文件大小（字节） |
| lastModified() | long | 获取最后修改时间（毫秒时间戳） |

**注意事项**：
- `createNewFile()` 不会创建父目录，父目录不存在时抛出 IOException
- `delete()` 只能删除文件或**空目录**，非空目录需要先递归删除所有内容
- `renameTo()` 在不同文件系统间可能失败，建议使用 NIO.2 的 `Files.move()`
- `length()` 对目录返回的值是不确定的，获取目录大小需要递归计算

3. **文件夹/目录操作方法**

| 方法名 | 返回值 | 说明 |
|--------|--------|------|
| mkdir() | boolean | 创建单级目录（父目录必须已存在） |
| mkdirs() | boolean | 创建多级目录（自动创建所有不存在的父目录） |
| list() | String[] | 返回子项名称数组 |
| list(FilenameFilter) | String[] | 返回满足过滤条件的子项名称 |
| listFiles() | File[] | 返回子项 File 对象数组 |
| listFiles(FilenameFilter) | File[] | 返回满足文件名过滤条件的 File 数组 |
| listFiles(FileFilter) | File[] | 返回满足文件过滤条件的 File 数组 |
| listRoots()（静态） | File[] | 列出系统文件系统根目录（如 C:\、D:\） |
| getFreeSpace() | long | 分区未分配的字节数 |
| getTotalSpace() | long | 分区总字节数 |
| getUsableSpace() | long | 分区当前可用字节数 |

**注意事项**：
- `mkdir()` 要求父目录已存在，否则失败；`mkdirs()` 会自动创建所有缺失的父目录
- `list()` 和 `listFiles()` 在 File 不代表目录时返回 **null**，必须判空
- `FilenameFilter`：`boolean accept(File dir, String name)`，按文件名过滤
- `FileFilter`：`boolean accept(File pathname)`，按 File 对象过滤，更灵活

4. **NIO.2 现代替代方案（Java 7+）**

| File 类操作 | NIO.2 替代方案 | 优势 |
|-------------|---------------|------|
| new File("path") | Path.of("path")（Java 11+） | 更丰富的路径操作 |
| file.exists() | Files.exists(path) | 支持链接选项 |
| file.createNewFile() | Files.createFile(path) | 已存在抛异常（更安全） |
| file.delete() | Files.delete(path) | 不存在抛异常（有详细原因） |
| file.renameTo() | Files.move(src, dst) | 更可靠，支持选项 |
| file.listFiles() | Files.list(path) | 返回 Stream\<Path\> |

> File 类操作失败时只返回 boolean，无法知道失败原因；NIO.2 的 Files 类操作失败时抛出详细异常（如 NoSuchFileException、AccessDeniedException）。新代码推荐使用 NIO.2，但了解 File 类仍有必要（大量现有代码使用 File）。

### 📝 示例代码位置
```
No12_3/
├── SectionTwelve03.java     # File 类综合示例
├── FileTest.java            # 文件操作练习
└── FloderTest.java          # 文件夹操作练习
```

---

## 12.4 文件输入/输出流

### 📌 核心概念

**教材原话**：
> 程序运行期间，大部分数据都被存储在内存中，当程序结束或者被关闭时，存储在内存中的数据就会丢失。如果需要永久保存数据，那么最好的办法就是把数据存储到磁盘中。Java 提供了文件输入/输出流：FileInputStream / FileOutputStream（字节流）和 FileReader / FileWriter（字符流）。

### 🔑 知识点

1. **FileInputStream 类（文件字节输入流）**

**构造方法**：

| 构造方法 | 说明 |
|---------|------|
| FileInputStream(String name) | 根据文件路径名创建输入流 |
| FileInputStream(File file) | 使用 File 对象创建输入流（推荐） |

**关键特性**：
- 文件不存在 → 抛出 `FileNotFoundException`
- 父目录不存在 → 抛出 `FileNotFoundException`
- 以**字节**为单位读取，中文（UTF-8 占 3 字节）逐字节读取会乱码

2. **FileOutputStream 类（文件字节输出流）**

**构造方法**：

| 构造方法 | 说明 |
|---------|------|
| FileOutputStream(File file) | 覆盖模式，文件不存在则创建 |
| FileOutputStream(File file, boolean append) | append=true 追加，false 覆盖 |
| FileOutputStream(String name) | 覆盖模式 |
| FileOutputStream(String name, boolean append) | 指定追加/覆盖模式 |

**关键特性**：
- 文件不存在 → **自动创建文件**
- 父目录不存在 → 抛出 `FileNotFoundException`（不会自动创建父目录）

3. **FileReader 类（文件字符输入流）**

| 构造方法 | 说明 |
|---------|------|
| FileReader(String name) | 使用平台默认编码 |
| FileReader(File file) | 使用平台默认编码 |
| FileReader(File file, Charset charset) | 指定编码（Java 11+，推荐） |

4. **FileWriter 类（文件字符输出流）**

| 构造方法 | 说明 |
|---------|------|
| FileWriter(File file) | 覆盖模式（平台默认编码） |
| FileWriter(File file, boolean append) | 指定追加/覆盖模式 |
| FileWriter(File file, Charset charset) | 指定编码（Java 11+，推荐） |
| FileWriter(File file, Charset charset, boolean append) | 指定编码+模式（Java 11+） |

5. **四种文件流对比**

| 特性 | FileInputStream | FileOutputStream | FileReader | FileWriter |
|------|----------------|------------------|------------|------------|
| 数据类型 | 字节流 | 字节流 | 字符流 | 字符流 |
| 适用场景 | 二进制文件 | 二进制文件 | 文本文件 | 文本文件 |
| 中文处理 | 逐字节读取会乱码 | 写入无问题 | 正确处理 | 正确处理 |
| 文件不存在 | 抛异常 | 自动创建 | 抛异常 | 自动创建 |

**字节流处理中文的解决方案**：
```java
// 方案1：一次性读取所有字节再转字符串（Java 9+）
byte[] allBytes = fis.readAllBytes();
String content = new String(allBytes, StandardCharsets.UTF_8);

// 方案2：使用 InputStreamReader 桥接器（Java 7+）
try (BufferedReader br = new BufferedReader(
        new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) { ... }
```

### 📝 示例代码位置
```
No12_4/
├── SectionTwelve04.java     # 文件输入/输出流综合示例
├── FileStreamTest.java      # 字节流读写示例
└── ReadAndWrite.java        # 字符流读写综合程序
```

---

## 12.5 带缓冲的输入/输出流

### 📌 核心概念

**教材原话**：
> 缓冲是 I/O 的一种性能优化。缓冲流为 I/O 流增加了内存缓冲区，从而减少了与底层设备的交互次数，提高了 I/O 操作的效率。

**缓冲原理**：
```
无缓冲：程序 → 磁盘（每次读写都访问磁盘，效率低）
有缓冲：程序 → 缓冲区 → 磁盘（批量读写，减少磁盘访问次数，效率高）
```

> **注意**：书中提到的默认缓冲区大小为 32 字节，这是早期 JDK 版本的值。在现代 JDK（Java 8+）中，默认缓冲区大小已改为 **8192 字节（8KB）**。

### 🔑 知识点

1. **BufferedInputStream / BufferedOutputStream（字节缓冲流）**

| 构造方法 | 说明 |
|---------|------|
| BufferedInputStream(InputStream in) | 默认缓冲区（8192 字节） |
| BufferedInputStream(InputStream in, int size) | 指定缓冲区大小 |
| BufferedOutputStream(OutputStream out) | 默认缓冲区（8192 字节） |
| BufferedOutputStream(OutputStream out, int size) | 指定缓冲区大小 |

- BufferedInputStream 支持 `mark()/reset()` 操作
- BufferedOutputStream 的 `flush()` 强制将缓冲区数据写入底层设备
- `close()` 会自动调用 `flush()`

2. **BufferedReader / BufferedWriter（字符缓冲流）**

**BufferedReader 独有方法**：

| 方法名 | 返回值 | 说明 |
|--------|--------|------|
| **readLine()** | **String** | **读取一行文本（不含换行符），末尾返回 null** |

**BufferedWriter 独有方法**：

| 方法名 | 返回值 | 说明 |
|--------|--------|------|
| **newLine()** | **void** | **写入平台相关的换行符（Windows: \r\n，Linux: \n）** |

> `readLine()` 是 BufferedReader 最重要的方法，`newLine()` 是 BufferedWriter 最重要的方法。

3. **CharArrayReader / CharArrayWriter（字符数组流，书本补充）**

以内存中的字符数组为数据源/目的地，不涉及文件 I/O。

4. **StringReader / StringWriter（字符串流，书本补充）**

以字符串为数据源/目的地，不涉及文件 I/O。

5. **PrintStream / PrintWriter（打印流，书本补充）**

| 特性 | PrintStream | PrintWriter |
|------|-------------|-------------|
| 基类 | FilterOutputStream（字节流） | Writer（字符流） |
| 便捷方法 | print()、println()、printf() | print()、println()、printf() |
| 典型实例 | System.out、System.err | 无内置实例 |

### 📝 示例代码位置
```
No12_5/
├── SectionTwelve05.java     # 带缓冲的输入/输出流综合示例
├── BufferTest.java          # 字符缓冲流示例
└── BufferStreamTest.java    # 字节缓冲流示例
```

---

## 12.6 难点解答

### 12.6.1 字节流与字符流

**教材原话**：
> 字节流与字符流

**核心区别**：

| 对比维度 | 字节流 | 字符流 |
|----------|--------|--------|
| 处理单位 | 字节（byte, 8 bit） | 字符（char, 16 bit） |
| 抽象父类 | InputStream / OutputStream | Reader / Writer |
| 编码处理 | 不涉及 | 涉及字符编码转换 |
| 适用场景 | 二进制文件（图片、音频、视频） | 文本文件（txt、csv、java） |
| 中文处理 | 逐字节读取会乱码 | 正确处理多字节字符 |
| 缓冲区 | 不默认使用 | 使用缓冲区 |

**选择原则**：
1. 处理文本数据 → 优先使用字符流（FileReader/FileWriter）
2. 处理二进制数据 → 使用字节流（FileInputStream/FileOutputStream）
3. 需要指定编码 → 使用 InputStreamReader/OutputStreamWriter 包装字节流

### 12.6.2 输入/输出流的使用

**教材原话**：
> 输入/输出流的使用

**常见 IO 流组合模式**：

| 用途 | 组合方式 | 说明 |
|------|----------|------|
| 字节输入 | `BufferedInputStream(FileInputStream)` | 带缓冲的文件字节输入 |
| 字节输出 | `DataOutputStream(BufferedOutputStream(FileOutputStream))` | 带缓冲的数据字节输出 |
| 字符输入 | `BufferedReader(InputStreamReader(FileInputStream, charset))` | 带编码和缓冲的文件字符输入 |
| 字符输出 | `BufferedWriter(OutputStreamWriter(FileOutputStream, charset))` | 带编码和缓冲的文件字符输出 |
| 打印输出 | `PrintWriter(OutputStream, autoFlush, charset)` | 带自动刷新的打印字符输出（Java 10+） |

**使用原则**：
1. 总是使用 try-with-resources 或 finally 确保流被关闭
2. 总是检查 read() 返回值是否为 -1（流末尾）
3. read(byte[]) 只用实际读取的字节数（`new String(buf, 0, bytesRead)`）
4. 包装流关闭顺序：先关外层，再关内层
5. 缓冲流写入后要 flush 或 close，否则数据可能丢失

---

## 12.7 小结及补充

### try-with-resources（Java 7+）

> ⚠️ 资源管理的详细规范请参见文档开头的 **「I/O 编程重要规范 → 资源管理：必须关闭流」** 部分。

try-with-resources 是 Java 7 引入的资源自动管理语法，在 try 块结束后自动调用 `close()` 方法：

```java
// 传统写法：手动关闭
FileInputStream fis = null;
try {
    fis = new FileInputStream("file.txt");
    // 使用流
} finally {
    if (fis != null) fis.close();
}

// 现代写法：try-with-resources（推荐）
try (FileInputStream fis = new FileInputStream("file.txt")) {
    // 使用流
} // 自动调用 close()，即使发生异常也会关闭
```

**多个资源的关闭顺序**：
```java
// 多个资源时，按声明的逆序关闭（后声明的先关）
try (FileWriter fw = new FileWriter("file.txt");
     BufferedWriter bw = new BufferedWriter(fw)) {
    bw.write("内容");
} // 先关 bw，再关 fw（正确顺序！）
```

### NIO.2 现代替代方案

> NIO.2 的详细说明请参见各节中的 **「NIO.2 现代替代方案」** 补充部分。

Java 7 引入的 NIO.2（java.nio.file 包）提供了更简洁的文件操作方式：

| 传统 IO | NIO.2 替代 | 优势 |
|---------|-----------|------|
| new File("path") | Path.of("path") | 更丰富的路径操作 |
| file.exists() | Files.exists(path) | 支持链接选项 |
| file.createNewFile() | Files.createFile(path) | 已存在抛异常（更安全） |
| file.delete() | Files.delete(path) | 有详细失败原因 |
| file.renameTo() | Files.move(src, dst) | 更可靠 |
| 传统 IO 流读写 | Files.readString/writeString | 一行代码搞定 |
| 传统 IO 流读写 | Files.readAllBytes/write | 简洁且自动关闭 |

> 在需要逐字节/逐字符读取、细粒度控制或流式处理大文件的场景下，传统 IO 流仍有不可替代的优势。

---

## 📊 知识点关系图

```
第十二章 I/O（输入/输出）
│
├── 流概述（12.1）
│   ├── 流的分类
│   │   ├── 按数据单位：字节流 vs 字符流
│   │   └── 按流向：输入流 vs 输出流
│   ├── 四大抽象类
│   │   ├── InputStream / OutputStream（字节流）
│   │   └── Reader / Writer（字符流）
│   └── 标准流（System.in/out/err）
│
├── 输入/输出流（12.2）
│   ├── 输入流
│   │   ├── InputStream 类（方法表）
│   │   └── Reader 类（方法表）
│   ├── 输出流
│   │   ├── OutputStream 类（方法表）
│   │   └── Writer 类（方法表）
│   ├── PrintStream / PrintWriter（打印流）
│   └── 装饰器模式在 IO 中的应用
│
├── File 类（12.3）
│   ├── 创建文件对象（三种构造方法）
│   ├── 文件操作（exists/create/delete/rename）
│   ├── 文件夹操作（mkdir/mkdirs/list/listFiles）
│   └── NIO.2 替代方案（Path/Files）
│
├── 文件输入/输出流（12.4）
│   ├── 字节流：FileInputStream / FileOutputStream
│   ├── 字符流：FileReader / FileWriter
│   ├── 中文乱码问题与解决方案
│   └── 覆盖模式 vs 追加模式
│
├── 带缓冲的输入/输出流（12.5）
│   ├── 字节缓冲流：BufferedInputStream / BufferedOutputStream
│   ├── 字符缓冲流：BufferedReader / BufferedWriter
│   ├── 字符数组流：CharArrayReader / CharArrayWriter（补充）
│   ├── 字符串流：StringReader / StringWriter（补充）
│   └── 打印流：PrintStream / PrintWriter（补充）
│
├── 难点解答（12.6）
│   ├── 字节流与字符流的选择
│   └── 输入/输出流的使用（常见组合模式）
│
└── 小结及补充（12.7）
    ├── try-with-resources（资源自动管理）
    └── NIO.2 现代替代方案
```

---

## 🎯 重点总结

### 重要程度表格

| 知识点 | 重要程度 | 考试频率 | 实际应用 | 优先级 |
|--------|---------|---------|---------|--------|
| 字节流与字符流的区别 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| FileInputStream / FileOutputStream | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| FileReader / FileWriter | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| BufferedReader / BufferedWriter | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| File 类文件/目录操作 | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| 资源管理（try-with-resources） | ⭐⭐⭐⭐⭐ | 高 | 高 | P0 |
| 中文编码与乱码处理 | ⭐⭐⭐⭐⭐ | 中 | 高 | P0 |
| 包装流关闭顺序 | ⭐⭐⭐⭐ | 中 | 高 | P1 |
| BufferedInputStream mark/reset | ⭐⭐⭐⭐ | 中 | 中 | P1 |
| InputStreamReader 桥接器 | ⭐⭐⭐⭐ | 中 | 高 | P1 |
| CharArrayReader / Writer | ⭐⭐⭐ | 低 | 中 | P2 |
| StringReader / Writer | ⭐⭐⭐ | 低 | 中 | P2 |
| PrintStream / PrintWriter | ⭐⭐⭐⭐ | 中 | 高 | P1 |
| NIO.2 Path/Files | ⭐⭐⭐⭐ | 中 | 高 | P1 |

### 常见面试题

1. **字节流和字符流有什么区别？什么时候用哪个？**
2. **Java I/O 流中为什么要关闭流？不关闭会怎样？**
3. **什么是 try-with-resources？它解决了什么问题？**
4. **BufferedReader 的 readLine() 方法有什么特点？**
5. **File.delete() 删除非空目录会怎样？如何删除非空目录？**
6. **FileInputStream 和 FileReader 有什么区别？**
7. **什么是装饰器模式？在 Java IO 中是如何应用的？**
8. **BufferedWriter 的 newLine() 和直接写 "\n" 有什么区别？**
9. **为什么字节流逐字节读取中文会乱码？如何解决？**
10. **File 类的 mkdir() 和 mkdirs() 有什么区别？**
11. **什么是 NIO.2？与传统 IO 流有什么区别？**
12. **System.out 是什么类型的流？**
13. **包装流的关闭顺序为什么很重要？**
14. **flush() 和 close() 有什么区别？**
15. **File 类的 listFiles() 返回 null 是什么情况？**

### 易错点提醒

1. ❌ 忘记关闭流导致资源泄漏
2. ❌ 包装流关闭顺序错误（先关内层导致缓冲区数据丢失）
3. ❌ read() 返回值不检查 -1，导致死循环
4. ❌ read(byte[]) 使用整个数组而非实际读取的字节数
5. ❌ 字节流逐字节读取中文产生乱码
6. ❌ FileReader 不指定编码，跨平台时乱码
7. ❌ File.delete() 删除非空目录失败（需递归删除）
8. ❌ listFiles() 返回值不判空导致 NullPointerException
9. ❌ 忘记调用 flush() 导致数据未写入文件
10. ❌ FileInputStream 文件不存在时不处理 FileNotFoundException
11. ❌ 先 setVisible(true) 再操作流（与 GUI 无关，但 IO 操作应在正确的时机）
12. ❌ 误以为 close() 会抛出异常就不需要关闭
13. ❌ 混淆 read() 返回字节值（0~255）和 read(char[]) 返回字符数
14. ❌ 使用平台默认编码导致跨平台乱码
15. ❌ createNewFile() 不检查返回值（文件已存在时返回 false）

---

## 📖 学习建议

### 学习顺序

1. **先阅读 I/O 编程重要规范** → 掌握资源管理、关闭顺序等核心规范
2. **学习流概述** → 理解字节流/字符流、输入流/输出流的分类
3. **学习四大抽象类** → 掌握 InputStream/OutputStream/Reader/Writer 的方法表
4. **学习 File 类** → 掌握文件和目录的基本操作
5. **学习文件输入/输出流** → 掌握字节流和字符流的文件读写
6. **学习带缓冲的流** → 掌握 Buffered 系列和 readLine()/newLine()
7. **学习难点解答** → 理解字节流与字符流的选择原则

### 实践建议

1. ✅ 用字节流和字符流分别读写同一文件，对比差异
2. ✅ 用字节流读取中文文件，观察乱码现象并解决
3. ✅ 练习 try-with-resources 和传统 try-catch-finally 两种写法
4. ✅ 使用 BufferedReader.readLine() 逐行读取文本文件
5. ✅ 练习 File 类的 mkdir/mkdirs/listFiles 操作
6. ✅ 尝试用 NIO.2 的 Files 类替代传统 IO 流操作

### 调试技巧

1. 使用 `e.printStackTrace()` 打印异常信息（学习阶段）
2. 使用 `System.out.println(file.getAbsolutePath())` 确认文件路径
3. 使用 `file.exists()` 和 `file.length()` 检查文件状态
4. 使用 `fis.available()` 查看可读取的字节数
5. 在 read 循环中输出 bytesRead 确认每次实际读取的字节数

---

## 📚 扩展阅读

### 相关知识点

- **DataInputStream / DataOutputStream**（读写基本数据类型）
- **ObjectInputStream / ObjectOutputStream**（对象序列化）
- **RandomAccessFile**（随机访问文件）
- **ZipInputStream / ZipOutputStream**（压缩文件）
- **Socket / ServerSocket**（网络 IO）
- **NIO Channels**（NIO 通道，非阻塞 IO）
- **Files.walkFileTree()**（递归遍历目录）
- **java.time 与 IO 结合**（文件时间戳转换）

### 推荐资源

- 《Java 核心技术》卷 I 第 1 章：输入与输出
- Oracle 官方文档：The Java Tutorials - Basic I/O
- Oracle 官方文档：The Java Tutorials - File I/O (NIO.2)

---

## 📁 代码清单

所有示例代码位置：
```
d:\project\java_project\src\My_Java_Lessons.Section12\
```

代码结构：
```
My_Java_Lessons.Section12/
├── SectionTwelve01.java         # 12.1 流概述
├── SectionTwelve02.java         # 12.2 输入/输出流
├── No12_3/
│   ├── SectionTwelve03.java     # 12.3 File 类
│   ├── FileTest.java            # 文件操作练习
│   └── FloderTest.java          # 文件夹操作练习
├── No12_4/
│   ├── SectionTwelve04.java     # 12.4 文件输入/输出流
│   ├── FileStreamTest.java      # 字节流读写示例
│   └── ReadAndWrite.java        # 字符流读写综合程序
├── No12_5/
│   ├── SectionTwelve05.java     # 12.5 带缓冲的输入/输出流
│   ├── BufferTest.java          # 字符缓冲流示例
│   └── BufferStreamTest.java    # 字节缓冲流示例
├── TestRunningFiles/            # 测试文件目录
├── CleanAllFiles.java           # 一键清空测试文件夹
├── Section12_summary.md         # 知识总结
└── readme.txt                   # 章节大纲
```

运行示例：
```bash
# 编译所有文件
javac -encoding UTF-8 -d out src/My_Java_Lessons.Section12/SectionTwelve01.java
javac -encoding UTF-8 -d out src/My_Java_Lessons.Section12/SectionTwelve02.java
javac -encoding UTF-8 -d out src/My_Java_Lessons.Section12/No12_3/*.java
javac -encoding UTF-8 -d out src/My_Java_Lessons.Section12/No12_4/*.java
javac -encoding UTF-8 -d out src/My_Java_Lessons.Section12/No12_5/*.java

# 运行 12.1 流概述
java -cp out My_Java_Lessons.Section12.SectionTwelve01

# 运行 12.2 输入/输出流
java -cp out My_Java_Lessons.Section12.SectionTwelve02

# 运行 12.3 File 类
java -cp out My_Java_Lessons.Section12.No12_3.SectionTwelve03

# 运行 12.4 文件输入/输出流
java -cp out My_Java_Lessons.Section12.No12_4.SectionTwelve04

# 运行 12.5 带缓冲的输入/输出流
java -cp out My_Java_Lessons.Section12.No12_5.SectionTwelve05
```

---

**📝 最后更新**：2026-06-02
**✏️ 作者**：教学示例
**📚 适用**：Java 初学者，第十二章 I/O（输入/输出）完整总结
**🎓 目标**：掌握 Java I/O 流体系，能够正确使用各种流进行文件读写操作

