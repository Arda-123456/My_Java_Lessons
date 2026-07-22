# My_Java_Lessons.Section22 安全 - 知识总结

## 📖 章节概述

本章介绍 Java 安全相关的核心内容：ClassLoader 双亲委派模型、消息摘要（哈希函数）、对称/非对称加密、数字签名。SecurityManager 已在 JDK 17 废弃、JDK 24 移除，仅做简要说明。本章跳过 JAAS。

---

## 核心知识

### 1. ClassLoader 双亲委派模型

类加载时先委托父加载器，保证核心类不被篡改。

```
加载请求 → App ClassLoader → Platform → Bootstrap
                                       ↓
                              找不到则逐级回退
```

| ClassLoader | 加载内容 |
|-------------|----------|
| Bootstrap | JDK 核心类（java.*） |
| Platform | JDK 平台模块 |
| Application | classpath 上的类 |

### 2. 消息摘要（MessageDigest）

| 算法 | 位数 | 安全性 |
|------|------|--------|
| MD5 | 128 | ❌ 不安全（碰撞攻击） |
| SHA-1 | 160 | ❌ 不安全 |
| **SHA-256** | **256** | **✅ 推荐** |
| SHA-512 | 512 | ✅ 更安全 |

> **密码存储**：不要直接 SHA-256，用 **BCrypt** 或 **PBKDF2 + 盐值**。

### 3. 对称加密（AES）

```java
// 生成 256 位密钥
KeyGenerator keyGen = KeyGenerator.getInstance("AES");
keyGen.init(256);
SecretKey key = keyGen.generateKey();

// AES/GCM 加密（推荐模式）
Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
cipher.init(Cipher.ENCRYPT_MODE, key, gcmSpec);
byte[] ciphertext = cipher.doFinal(plaintext.getBytes());
```

| 模式 | 说明 |
|------|------|
| ECB | 无 IV，不安全 ❌ |
| CBC | 需要 IV，较安全 |
| **GCM** | **需要 IV，加密+认证 ✅ 推荐** |

### 4. 非对称加密（RSA）

```java
// 生成 2048 位密钥对
KeyPairGenerator pairGen = KeyPairGenerator.getInstance("RSA");
pairGen.initialize(2048);
KeyPair keyPair = pairGen.generateKeyPair();
// 公钥加密 → 私钥解密
```

### 5. 数字信封（最佳实践）

```
发送方:
  1. 生成随机 AES 密钥（快）
  2. AES 加密大量数据（快）
  3. RSA 加密 AES 密钥（安全）
  4. 传输: [RSA加密的AES密钥] + [AES加密的数据]

接收方:
  5. RSA 解密得到 AES 密钥
  6. AES 解密数据
```

### 6. SecurityManager（已废弃）

- JDK 17 (2021): 标记废弃 (JEP 411)
- JDK 24 (2025): 已移除
- **替代方案**: Docker 容器化 / 模块系统 (JPMS) / GraalVM Sandbox

---

## 示例代码

| 文件 | 说明 |
|------|------|
| [SectionTwentyTwo01.java](./SectionTwentyTwo01.java) | 综合演示：ClassLoader 层级、SHA-256/PBKDF2、AES-GCM、RSA、数字签名 |

**运行命令**：
```bash
javac -encoding UTF-8 -d out src/My_Java_Lessons.Section22/SectionTwentyTwo01.java
java -cp out My_Java_Lessons.Section22.SectionTwentyTwo01
```

---

## 实用建议

- 密码存储用 **BCrypt** 或 **PBKDF2**，不要直接 SHA-256
- 数据传输用 **AES-256-GCM + RSA** 数字信封
- 了解 ClassLoader 对理解框架（如 Spring、Tomcat 热部署）很重要
