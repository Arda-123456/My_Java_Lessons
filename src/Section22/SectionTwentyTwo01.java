package Section22;

import javax.crypto.*;
import javax.crypto.spec.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.spec.*;
import java.util.*;

/**
 * 第22章 安全
 *
 * 本章涵盖 Java 安全相关的核心内容：
 *   22.1 类加载器（ClassLoader）与双亲委派模型
 *   22.2 消息摘要（MessageDigest）—— 哈希函数
 *   22.3 对称加密（AES）
 *   22.4 非对称加密（RSA）
 *   22.5 数字签名（Signature）
 *   22.6 安全管理器（SecurityManager）—— 已废弃，简要说明
 *
 * 注意：
 *   - 本章跳过 JAAS（Java Authentication and Authorization Service）
 *   - SecurityManager 已在 JDK 17 废弃（JEP 411），JDK 24 移除
 *   - 加密相关 API 位于 javax.crypto 和 java.security 包中
 *
 * 参考资料：
 *   - corejava-bookcode/v2ch09（原书第12版 aes/hash/rsa 示例）
 *   - https://docs.oracle.com/en/java/javase/21/docs/api/java.base/javax/crypto/Cipher.html
 *
 * @author Auto-generated
 * @version JDK 26
 */
public class SectionTwentyTwo01 {

    public static void main(String[] args) throws Exception {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                   第22章 安全                            ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println();

        demoClassLoader();
        demoMessageDigest();
        demoAES();
        demoRSA();
        demoDigitalSignature();
        demoSecurityManager();

        printSummary();
    }

    // =========================================================================
    // 22.1 类加载器（ClassLoader）与双亲委派模型
    // =========================================================================

    /**
     * ClassLoader 负责将 .class 文件加载到 JVM 中。
     *
     * 三种内置 ClassLoader（从父到子）：
     *   1. Bootstrap ClassLoader  —— 加载 JDK 核心类（java.*）
     *   2. Platform ClassLoader   —— 加载 JDK 平台模块（JDK 9+，替代 Ext ClassLoader）
     *   3. Application ClassLoader—— 加载 classpath 上的类
     *
     * 双亲委派模型（Parent Delegation）：
     *   - 加载类时先委托父加载器，父加载器无法加载时才自己加载
     *   - 保证核心类（如 java.lang.String）不会被篡改
     *   - 防止重复加载同一个类
     *
     * 自定义 ClassLoader 的场景：
     *   - 热部署（如 Tomcat）
     *   - 隔离不同版本的库（如 OSGi）
     *   - 加密类文件
     *   - 从网络加载类
     */
    static void demoClassLoader() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  22.1 类加载器（ClassLoader）与双亲委派模型");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        // --- 1. 查看各层 ClassLoader ---
        ClassLoader appLoader = SectionTwentyTwo01.class.getClassLoader();
        System.out.println("  ClassLoader 层级:");
        System.out.printf("    Application ClassLoader: %s%n", appLoader.getClass().getName());

        ClassLoader platformLoader = appLoader.getParent();
        System.out.printf("    Platform ClassLoader:    %s%n",
                platformLoader != null ? platformLoader.getClass().getName() : "null");

        ClassLoader bootstrapLoader = platformLoader != null ? platformLoader.getParent() : null;
        System.out.printf("    Bootstrap ClassLoader:   %s （JVM 内部实现，Java 中为 null）%n",
                bootstrapLoader != null ? bootstrapLoader.getClass().getName() : "null");
        System.out.println();

        // --- 2. 不同类由不同 ClassLoader 加载 ---
        System.out.println("  类与 ClassLoader 的对应关系:");
        Class<?>[] classes = {
            String.class,                  // Bootstrap
            javax.sql.DataSource.class,    // Platform
            SectionTwentyTwo01.class,      // Application
        };
        for (Class<?> clazz : classes) {
            ClassLoader cl = clazz.getClassLoader();
            String clName = cl == null ? "Bootstrap ClassLoader" : cl.getClass().getName();
            System.out.printf("    %-35s → %s%n", clazz.getName(), clName);
        }
        System.out.println();

        // --- 3. 双亲委派流程 ---
        System.out.println("  双亲委派模型加载流程:");
        System.out.println("  ┌──────────────────────────────────────────────────────────┐");
        System.out.println("  │  加载请求: new MyClass()                                 │");
        System.out.println("  │       ↓                                                  │");
        System.out.println("  │  App ClassLoader  →  委托给 Platform                     │");
        System.out.println("  │       ↓                                                  │");
        System.out.println("  │  Platform         →  委托给 Bootstrap                    │");
        System.out.println("  │       ↓                                                  │");
        System.out.println("  │  Bootstrap        →  能在 rt.jar/jmods 中找到?           │");
        System.out.println("  │       ├─ 是 → 加载并返回                                 │");
        System.out.println("  │       └─ 否 → 返回给 Platform                            │");
        System.out.println("  │                    ├─ 能在平台模块中找到? → 加载         │");
        System.out.println("  │                    └─ 否 → 返回给 App ClassLoader         │");
        System.out.println("  │                              ├─ 能在 classpath 中找到?   │");
        System.out.println("  │                              └─ 否 → ClassNotFoundException│");
        System.out.println("  └──────────────────────────────────────────────────────────┘");
        System.out.println();
    }

    // =========================================================================
    // 22.2 消息摘要（MessageDigest）—— 哈希函数
    // =========================================================================

    /**
     * 消息摘要（Hash）将任意长度的数据映射为固定长度的摘要值。
     *
     * 特点：
     *   - 单向性：无法从摘要值反推原始数据
     *   - 确定性：相同输入总是产生相同摘要
     *   - 雪崩效应：输入微小变化导致摘要完全不同
     *
     * 常用算法：
     *   - MD5:    128位，已不安全（碰撞攻击），仅用于校验
     *   - SHA-1:  160位，已不安全，不推荐
     *   - SHA-256: 256位，安全，推荐使用
     *   - SHA-512: 512位，更安全
     */
    static void demoMessageDigest() throws Exception {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  22.2 消息摘要（MessageDigest）—— 哈希函数");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        String data = "Hello, Java Security!";
        byte[] input = data.getBytes(StandardCharsets.UTF_8);

        System.out.printf("  原始数据: \"%s\"%n%n", data);

        // --- 1. 多种哈希算法对比 ---
        String[] algorithms = { "MD5", "SHA-1", "SHA-256", "SHA-512" };
        for (String alg : algorithms) {
            MessageDigest md = MessageDigest.getInstance(alg);
            byte[] hash = md.digest(input);
            StringBuilder hex = new StringBuilder();
            for (byte b : hash) {
                hex.append(String.format("%02x", b & 0xFF));
            }
            System.out.printf("  %-10s (%d位): %s%n", alg, hash.length * 8, hex);
        }
        System.out.println();

        // --- 2. 密码哈希（推荐用 PBKDF2 或 bcrypt，而非直接 SHA-256）---
        System.out.println("  密码哈希最佳实践:");
        System.out.println("    ❌ 不推荐: SHA-256(password)  —— 容易被彩虹表攻击");
        System.out.println("    ✅ 推荐:   PBKDF2 + 盐值     —— 慢哈希，抗暴力破解");
        System.out.println();

        // PBKDF2 演示
        String password = "MySecretPassword123";
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);

        KeySpec spec = new PBEKeySpec(password.toCharArray(), salt, 65536, 256);
        SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        byte[] hash = factory.generateSecret(spec).getEncoded();

        System.out.printf("  PBKDF2 示例:%n");
        System.out.printf("    密码: %s%n", password);
        System.out.printf("    盐值: %s%n", bytesToHex(salt));
        System.out.printf("    迭代: 65536 次%n");
        System.out.printf("    哈希: %s...%n", bytesToHex(hash).substring(0, 32));
        System.out.println();
    }

    // =========================================================================
    // 22.3 对称加密（AES）
    // =========================================================================

    /**
     * AES（Advanced Encryption Standard）是最常用的对称加密算法。
     *
     * 特点：
     *   - 加密和解密使用同一个密钥
     *   - 速度快，适合大量数据
     *   - 密钥长度: 128/192/256 位
     *
     * 工作模式：
     *   - ECB: 电子密码本模式（不安全，不推荐）
     *   - CBC: 密码块链接模式（需要 IV）
     *   - GCM: 伽罗瓦/计数器模式（推荐！提供认证）
     *
     * 核心 API：
     *   - KeyGenerator: 生成密钥
     *   - Cipher: 执行加密/解密
     *   - SecretKey: 密钥对象
     */
    static void demoAES() throws Exception {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  22.3 对称加密（AES）");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        // --- 1. 生成 AES 密钥 ---
        KeyGenerator keyGen = KeyGenerator.getInstance("AES");
        keyGen.init(256, new SecureRandom());  // 256位密钥
        SecretKey secretKey = keyGen.generateKey();
        System.out.printf("  AES 密钥生成: 长度 = %d 位%n", secretKey.getEncoded().length * 8);
        System.out.printf("  密钥（Hex）: %s%n", bytesToHex(secretKey.getEncoded()));
        System.out.println();

        // --- 2. AES/GCM 加密（推荐模式）---
        String plaintext = "这是需要加密的敏感数据：银行账号 6222021234567890";
        System.out.printf("  明文: %s%n", plaintext);

        // 生成 IV（初始化向量），GCM 推荐 12 字节
        byte[] iv = new byte[12];
        new SecureRandom().nextBytes(iv);

        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        GCMParameterSpec gcmSpec = new GCMParameterSpec(128, iv);  // 128位认证标签
        cipher.init(Cipher.ENCRYPT_MODE, secretKey, gcmSpec);
        byte[] ciphertext = cipher.doFinal(plaintext.getBytes(StandardCharsets.UTF_8));

        System.out.printf("  密文（Hex）: %s%n", bytesToHex(ciphertext).substring(0, Math.min(64, bytesToHex(ciphertext).length())) + "...");
        System.out.printf("  密文长度: %d 字节（含 %d 字节认证标签）%n",
                ciphertext.length, 16);
        System.out.println();

        // --- 3. 解密 ---
        cipher.init(Cipher.DECRYPT_MODE, secretKey, gcmSpec);
        byte[] decrypted = cipher.doFinal(ciphertext);
        String decryptedText = new String(decrypted, StandardCharsets.UTF_8);
        System.out.printf("  解密: %s%n", decryptedText);
        System.out.printf("  验证: %s%n", plaintext.equals(decryptedText) ? "✓ 一致" : "✗ 不一致");
        System.out.println();

        // --- 4. 不同模式对比 ---
        System.out.println("  AES 工作模式对比:");
        System.out.println("    ECB: 无 IV，相同明文块产生相同密文 → 不安全");
        System.out.println("    CBC: 需要 IV，密文块相互依赖     → 较安全");
        System.out.println("    GCM: 需要 IV，提供认证+加密       → 推荐！（当前演示）");
        System.out.println();
    }

    // =========================================================================
    // 22.4 非对称加密（RSA）
    // =========================================================================

    /**
     * RSA 基于大整数分解的数学难题，使用公钥/私钥对。
     *
     * 特点：
     *   - 公钥加密，私钥解密（或反过来：私钥签名，公钥验签）
     *   - 速度慢，不适合大量数据
     *   - 常用于加密对称密钥（密钥交换）
     *
     * 典型应用场景：
     *   - HTTPS/TLS: RSA 交换 AES 密钥
     *   - 数字签名: 私钥签名 + 公钥验签
     *   - 数字信封: RSA 加密 AES 密钥 + AES 加密数据
     */
    static void demoRSA() throws Exception {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  22.4 非对称加密（RSA）");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        // --- 1. 生成 RSA 密钥对 ---
        KeyPairGenerator pairGen = KeyPairGenerator.getInstance("RSA");
        pairGen.initialize(2048, new SecureRandom());
        KeyPair keyPair = pairGen.generateKeyPair();

        System.out.println("  RSA 密钥对生成:");
        System.out.printf("    公钥算法: %s, 长度: %d 位%n",
                keyPair.getPublic().getAlgorithm(),
                ((java.security.interfaces.RSAPublicKey) keyPair.getPublic()).getModulus().bitLength());
        System.out.printf("    公钥（Hex）: %s...%n",
                bytesToHex(keyPair.getPublic().getEncoded()).substring(0, 40));
        System.out.printf("    私钥（Hex）: %s...%n",
                bytesToHex(keyPair.getPrivate().getEncoded()).substring(0, 40));
        System.out.println();

        // --- 2. RSA 加密/解密 ---
        String message = "RSA加密测试";
        byte[] plainBytes = message.getBytes(StandardCharsets.UTF_8);

        // 公钥加密
        Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
        cipher.init(Cipher.ENCRYPT_MODE, keyPair.getPublic());
        byte[] encrypted = cipher.doFinal(plainBytes);
        System.out.printf("  公钥加密: \"%s\" → %d 字节密文%n", message, encrypted.length);

        // 私钥解密
        cipher.init(Cipher.DECRYPT_MODE, keyPair.getPrivate());
        byte[] decrypted = cipher.doFinal(encrypted);
        System.out.printf("  私钥解密: → \"%s\"%n", new String(decrypted, StandardCharsets.UTF_8));
        System.out.printf("  验证: %s%n", message.equals(new String(decrypted, StandardCharsets.UTF_8)) ? "✓ 一致" : "✗ 不一致");
        System.out.println();

        // --- 3. 数字信封概念 ---
        System.out.println("  数字信封（Hybrid Encryption）:");
        System.out.println("    1. 生成随机 AES 密钥（快）");
        System.out.println("    2. AES 加密大量数据（快）");
        System.out.println("    3. RSA 加密 AES 密钥（安全）");
        System.out.println("    4. 传输: [RSA加密的AES密钥] + [AES加密的数据]");
        System.out.println("    5. 接收方: RSA解密得到AES密钥 → AES解密数据");
        System.out.println();
    }

    // =========================================================================
    // 22.5 数字签名（Signature）
    // =========================================================================

    /**
     * 数字签名 = 哈希 + 非对称加密，用于验证数据的完整性和来源。
     *
     * 流程：
     *   签名方: 数据 → Hash → 私钥加密 → 签名
     *   验签方: 数据 → Hash → 公钥解密签名 → 比对哈希值
     *
     * 常用算法：
     *   - SHA256withRSA
     *   - SHA256withECDSA（更短的密钥，同等安全性）
     *   - Ed25519（JDK 15+，现代推荐）
     */
    static void demoDigitalSignature() throws Exception {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  22.5 数字签名（Signature）");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        // 生成密钥对
        KeyPairGenerator pairGen = KeyPairGenerator.getInstance("RSA");
        pairGen.initialize(2048);
        KeyPair keyPair = pairGen.generateKeyPair();

        String document = "合同内容：甲方支付乙方100万元整。";
        byte[] docBytes = document.getBytes(StandardCharsets.UTF_8);

        // --- 1. 签名 ---
        Signature signer = Signature.getInstance("SHA256withRSA");
        signer.initSign(keyPair.getPrivate());
        signer.update(docBytes);
        byte[] signature = signer.sign();

        System.out.printf("  文档: \"%s\"%n", document);
        System.out.printf("  签名（Hex前40字符）: %s...%n", bytesToHex(signature).substring(0, 40));
        System.out.println();

        // --- 2. 验签 ---
        Signature verifier = Signature.getInstance("SHA256withRSA");
        verifier.initVerify(keyPair.getPublic());
        verifier.update(docBytes);
        boolean valid = verifier.verify(signature);
        System.out.printf("  验签结果: %s%n", valid ? "✓ 签名有效" : "✗ 签名无效");

        // --- 3. 篡改数据后验签 ---
        String tampered = "合同内容：甲方支付乙方200万元整。";  // 100万→200万
        verifier.initVerify(keyPair.getPublic());
        verifier.update(tampered.getBytes(StandardCharsets.UTF_8));
        boolean validAfterTamper = verifier.verify(signature);
        System.out.printf("  篡改后验签: %s%n", validAfterTamper ? "✓ 有效（危险！）" : "✗ 签名无效（正确！检测到篡改）");
        System.out.println();
    }

    // =========================================================================
    // 22.6 安全管理器（SecurityManager）—— 已废弃
    // =========================================================================

    /**
     * SecurityManager 是 Java 早期版本的安全沙箱机制，
     * 允许在运行时限制代码的权限（如文件访问、网络访问、反射等）。
     *
     * 当前状态：
     *   - JDK 17: 标记为废弃（JEP 411, forRemoval=true）
     *   - JDK 24: 已移除
     *
     * 废弃原因：
     *   - 复杂且难以正确配置
     *   - 几乎无人使用（<0.1% 的应用）
     *   - 维护成本高，引入安全风险
     *   - 有更好的替代方案（容器、模块系统、策略文件）
     */
    static void demoSecurityManager() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  22.6 安全管理器（SecurityManager）—— 已废弃");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println();

        System.out.println("  SecurityManager 状态:");
        System.out.printf("    当前 JDK 版本: %s%n", System.getProperty("java.version"));
        // System.getSecurityManager() 在 JDK 17+ 废弃，JDK 24+ 移除
        // 此处仅做说明，不实际调用
        System.out.println("    SecurityManager: 已废弃（JDK 17+）/ 已移除（JDK 24+）");
        System.out.println();

        System.out.println("  历史时间线:");
        System.out.println("    JDK 1.0 (1996): 引入 SecurityManager");
        System.out.println("    JDK 17  (2021): 标记为废弃 (JEP 411)");
        System.out.println("    JDK 24  (2025): 移除 SecurityManager");
        System.out.println();

        System.out.println("  替代方案:");
        System.out.println("    • 容器化（Docker）: 操作系统级别的隔离");
        System.out.println("    • 模块系统（JPMS）: 编译时 + 运行时的包封装");
        System.out.println("    • 沙箱框架: 如 GraalVM Sandbox");
        System.out.println();
    }

    // =========================================================================
    // 辅助方法
    // =========================================================================

    /**
     * 将字节数组转换为十六进制字符串。
     */
    static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02x", b & 0xFF));
        }
        return sb.toString();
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
        System.out.println("  │ 1. ClassLoader 双亲委派: Bootstrap → Platform → App       │");
        System.out.println("  │ 2. MessageDigest: SHA-256 推荐，MD5/SHA-1 已不安全         │");
        System.out.println("  │ 3. AES 对称加密: GCM 模式推荐（加密+认证一体）              │");
        System.out.println("  │ 4. RSA 非对称加密: 慢，用于密钥交换和数字签名               │");
        System.out.println("  │ 5. 数字信封: RSA加密AES密钥 + AES加密数据 = 最佳实践        │");
        System.out.println("  │ 6. SecurityManager 已废弃，用容器/模块系统替代               │");
        System.out.println("  └─────────────────────────────────────────────────────────────┘");
        System.out.println();
        System.out.println("  实用建议:");
        System.out.println("    • 密码存储用 BCrypt 或 PBKDF2，不要直接 SHA-256");
        System.out.println("    • 数据传输用 AES-256-GCM + RSA 数字信封");
        System.out.println("    • 了解 ClassLoader 对理解框架（如 Spring）很重要");
        System.out.println();
    }
}
