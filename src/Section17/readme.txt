第十七章 网络
17.1连接到服务器
17.1.1使用telnet
17.1.2用Java连接到服务器
17.1.3套接字超时间
17.1.4因特网地址
17.2实现服务器
17.2.1服务器套接字
17.2.2为多个客户端服务
17.2.3半关闭
17.2.4可中断套接字
17.3获取Web数据
17.3.1URL和URI
17.3.2使用URLConnection获取信息
17.3.3提交表单数据
17.4HTTP客户端
17.5发送E-mail
17.6难点解答
17.6.1Socket与HTTP的区别是什么？
Socket是TCP层的编程接口，提供两台计算机之间的双向字节流通信，需要自己定义数据格式和协议。HTTP是应用层协议，基于TCP实现，有固定的请求/响应格式。
Java中Socket编程适合自定义协议的长连接通信（如聊天服务器），HTTP适合标准的Web服务交互。
17.6.2为什么服务器需要多线程？
一个ServerSocket一次只能accept()一个客户端连接，如果使用单线程处理，当一个客户端连接后，其他客户端必须等待。多线程服务器为每个客户端连接创建独立
的线程（或使用线程池），使得多个客户端可以同时与服务器通信，提高并发处理能力。
17.7小结及补充
本章覆盖 Java 网络编程的核心 API：Socket/ServerSocket（TCP 通信）、InetAddress（DNS 解析）、URLConnection（传统 HTTP）、
HttpClient（JDK 11+ 现代 HTTP API）、HttpServer（JDK 内置轻量级服务器）。多线程服务器推荐使用 JDK 21+ 虚拟线程。详细知识
见 Section17_summary.md。