# Section 17.5 知识点总结 - 发送 E-mail

## 📚 目录结构

```
No17_5/
├── SectionSeventeen05.java   # SMTP 协议演示 + JavaMail API
└── MailTest.java             # 邮件发送独立演示
```

---

## 一、SMTP 协议

**教材原话**：
> 电子邮件发送使用的是 SMTP（Simple Mail Transfer Protocol，简单邮件传输协议），它运行在 TCP 25 端口上。

### 1.1 SMTP 对话流程

SMTP 是纯文本协议，客户端与服务器的对话过程：

```mermaid
sequenceDiagram
    participant C as Client
    participant S as SMTP Server

    S->>C: 220 smtp.example.com ESMTP
    C->>S: HELO client.example.com
    S->>C: 250 Hello
    C->>S: MAIL FROM: ‹sender@example.com›
    S->>C: 250 OK
    C->>S: RCPT TO: ‹recipient@example.com›
    S->>C: 250 OK
    C->>S: DATA
    S->>C: 354 Start mail input
    C->>S: From / To / Subject / 正文
    C->>S: . (单独一行结束)
    S->>C: 250 OK
    C->>S: QUIT
    S->>C: 221 Bye
```

### 1.2 关键命令

| 命令 | 说明 |
|------|------|
| `HELO` / `EHLO` | 握手，标识客户端 |
| `MAIL FROM:` | 指定发件人 |
| `RCPT TO:` | 指定收件人（可多次） |
| `DATA` | 开始邮件内容，单独一行 `.` 结束 |
| `QUIT` | 断开连接 |

### 1.3 常用 SMTP 服务器

| 服务商 | SMTP 地址 | 端口 | 加密 |
|--------|----------|------|------|
| Gmail | smtp.gmail.com | 587 | STARTTLS |
| QQ 邮箱 | smtp.qq.com | 465 | SSL |
| 163 邮箱 | smtp.163.com | 465 | SSL |
| Outlook | smtp.office365.com | 587 | STARTTLS |

> ⚠️ 大多数邮件服务商要求开启 SMTP 授权码（非登录密码），QQ 和 163 需要在邮箱设置中开启。

---

## 二、用 Java 发送邮件

**教材原话**：
> Java 本身不包含邮件发送的 API，需要使用第三方库，如 JavaMail。

### 2.1 技术选型

| 方案 | 说明 | 推荐度 |
|------|------|--------|
| JavaMail (jakarta.mail) | 官方邮件 API，功能完整 | ⭐⭐⭐⭐⭐ |
| Spring JavaMailSender | Spring 封装，更简洁 | ⭐⭐⭐⭐⭐（Spring 项目）|
| Apache Commons Email | 简化 API | ⭐⭐⭐ |
| 原生 Socket + SMTP | 教学演示用 | ⭐（不推荐生产）|

### 2.2 JavaMail API 示例

```java
// 1. 配置邮件服务器属性
Properties props = new Properties();
props.put("mail.smtp.host", "smtp.gmail.com");
props.put("mail.smtp.port", "587");
props.put("mail.smtp.auth", "true");
props.put("mail.smtp.starttls.enable", "true");

// 2. 创建 Session（带认证）
Session session = Session.getInstance(props, new Authenticator() {
    @Override
    protected PasswordAuthentication getPasswordAuthentication() {
        return new PasswordAuthentication("user@gmail.com", "app-password");
    }
});

// 3. 构建邮件
MimeMessage message = new MimeMessage(session);
message.setFrom("sender@gmail.com");
message.setRecipient(Message.RecipientType.TO, "recipient@example.com");
message.setSubject("Test Email");
message.setText("Hello from Java!");

// 4. 发送
Transport.send(message);
```

### 2.3 Spring Boot 简化写法

```java
// application.properties
// spring.mail.host=smtp.gmail.com
// spring.mail.port=587
// spring.mail.username=user@gmail.com
// spring.mail.password=app-password

@Autowired
private JavaMailSender mailSender;

public void sendEmail() {
    SimpleMailMessage msg = new SimpleMailMessage();
    msg.setFrom("sender@gmail.com");
    msg.setTo("recipient@example.com");
    msg.setSubject("Test");
    msg.setText("Hello from Spring Boot!");
    mailSender.send(msg);
}
```

### 2.4 Maven 依赖

```xml
<!-- JavaMail (Jakarta Mail) -->
<dependency>
    <groupId>jakarta.mail</groupId>
    <artifactId>jakarta.mail-api</artifactId>
    <version>2.1.3</version>
</dependency>
<dependency>
    <groupId>org.eclipse.angus</groupId>
    <artifactId>angus-mail</artifactId>
    <version>2.0.3</version>
</dependency>
```

---

## 三、知识点关系图

```mermaid
graph TD
    S["17.5 发送 E-mail"] --> SMTP[SMTP 协议]
    S --> JM[Java 发邮件]
    S --> CF[常见配置]

    SMTP --> SMTP1["TCP 端口 25 / 465(SSL) / 587(STARTTLS)"]
    SMTP --> SMTP2["HELO → MAIL FROM → RCPT TO → DATA → QUIT"]
    SMTP --> SMTP3["纯文本协议，可用 telnet 手动测试"]

    JM --> JM1["JavaMail API（jakarta.mail）"]
    JM --> JM2["Spring JavaMailSender（Spring 项目首选）"]
    JM --> JM3["需要第三方库（JDK 不包含）"]

    CF --> CF1["SMTP 服务器地址 / 端口"]
    CF --> CF2["认证（授权码，非登录密码）"]
    CF --> CF3["加密方式（SSL / STARTTLS）"]
```

---

## 四、重点总结

### 4.1 必须掌握

| 知识点 | 重要程度 | 说明 |
|--------|---------|------|
| SMTP 协议对话流程 | ⭐⭐⭐⭐ | 理解底层协议 |
| JavaMail API 发邮件 | ⭐⭐⭐⭐⭐ | 实际开发常用 |
| Spring MailSender | ⭐⭐⭐⭐⭐ | Spring 项目首选 |
| SMTP 服务器配置 | ⭐⭐⭐⭐ | 端口、加密、授权码 |

### 4.2 易错点

1. ❌ Java 标准库**不包含**邮件 API——必须引入第三方库（JavaMail）
2. ❌ 用登录密码当 SMTP 密码——大多数邮件服务商要求使用**授权码**
3. ❌ 端口选错——SSL 用 465，STARTTLS 用 587，明文用 25
4. ❌ Gmail 需要开启"允许不安全应用"或使用应用专用密码
5. ❌ 教学演示用 Socket 直接发 SMTP 可以学习协议，但生产环境**必须**用 JavaMail（处理编码、附件、HTML 等）
