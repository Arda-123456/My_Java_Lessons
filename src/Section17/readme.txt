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
17.1小结：InetAddress封装DNS解析（getByName/getAllByName/getLocalHost），Socket用于建立TCP连接并通过输入输出流收发数据。
connectTimeout控制连接超时，soTimeout控制读取超时，两者独立配置。telnet是验证端口连通和理解协议最直接的工具。

17.2小结：ServerSocket监听端口，accept()阻塞等待客户端连接后返回Socket用于通信。单线程服务器一次只能服务一个客户端，
多线程方案（JDK 21+推荐虚拟线程Executors.newVirtualThreadPerTaskExecutor()）为每个连接分配独立线程实现并发。NIO的
SocketChannel支持可中断I/O——阻塞中调用thread.interrupt()会抛ClosedByInterruptException，普通Socket则无效。

17.3小结：URI表示资源标识符（scheme/host/port/path/query/fragment），URL是URI的子集可直接openConnection()获取数据。
URLConnection设置超时和请求头后connect()建立连接，通过getInputStream()读取响应。POST请求需setDoOutput(true)后向
getOutputStream()写入URL编码的表单参数。相对路径用resolve()解析，relativize()仅在base是target前缀时生效。

17.4小结：HttpClient（JDK 11+，模块java.net.http）是URLConnection的现代化替代。Builder模式构建Client和Request，
send()同步获取HttpResponse，sendAsync()返回CompletableFuture实现非阻塞请求。原生支持HTTP/2多路复用和WebSocket。
JDK内置HttpServer（模块jdk.httpserver）可快速搭建轻量HTTP服务器，适合测试和工具场景，生产环境用Tomcat/Spring Boot。

17.5小结：邮件发送基于SMTP协议（TCP 25端口），流程为HELO→MAIL FROM→RCPT TO→DATA→QUIT。Java标准库不包含邮件
API，实际开发用JavaMail（jakarta.mail）或Spring的JavaMailSender。常用SMTP端口：Gmail 587(STARTTLS)、QQ/163 465(SSL)。