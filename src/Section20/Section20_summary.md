# Section20 脚本、编译器与注解 - 知识总结

## 📖 章节概述

本章涵盖三部分内容：

| 小节 | 内容 | 实用程度 |
|------|------|---------|
| 20.1 | JSR 223 脚本引擎 | ⭐ 日常很少使用，了解即可 |
| 20.2 | JavaCompiler 动态编译 API | ⭐⭐ OJ系统、代码生成场景 |
| 20.3 | 注解（Annotation） | ⭐⭐⭐⭐⭐ **Spring 等框架的核心，务必精通** |

---

## 一、注解（Annotation）核心原理 ⭐⭐⭐⭐⭐

### 1.1 什么是注解？

**注解 = 附加在代码上的元数据标签，本身不影响程序逻辑。**

```java
@Override                           // JDK 内置注解
public String toString() { ... }

@MyAnnotation(value = "示例")        // 自定义注解
public class MyClass { ... }
```

**注解的本质**：
- 编译后，注解信息存储在 `.class` 文件的属性区
- 运行时（如果 `@Retention(RUNTIME)`），可通过反射 API 读取
- 注解本身是接口：`@interface MyAnnotation` 编译后生成 `MyAnnotation extends java.lang.annotation.Annotation`

### 1.2 自定义注解语法

```java
@Retention(RetentionPolicy.RUNTIME)   // 元注解：生命周期
@Target({ElementType.TYPE, ElementType.METHOD})  // 元注解：可标注位置
@Documented                           // 元注解：出现在 Javadoc 中
public @interface MyAnnotation {
    // 注解元素（类似接口方法）
    String value() default "默认值";   // 必须有 default 值
    int priority() default 0;
    String[] tags() default {};
}
```

**使用注解**：
```java
@MyAnnotation(value = "用户服务", priority = 1, tags = {"service", "user"})
public class UserService { ... }

// 只有 value 一个元素时，可省略名称
@MyAnnotation("简单标记")
public class SimpleClass { ... }
```

### 1.3 五大元注解详解

| 元注解 | 作用 | 常用值 |
|--------|------|--------|
| `@Retention` | 注解生命周期 | `SOURCE` / `CLASS` / `RUNTIME` |
| `@Target` | 可标注位置 | `TYPE` / `METHOD` / `FIELD` / `PARAMETER` / `CONSTRUCTOR` 等 |
| `@Documented` | 是否出现在 Javadoc | 无参数，标记即可 |
| `@Inherited` | 子类是否继承父类注解 | 无参数，仅对 `@Target(TYPE)` 有效 |
| `@Repeatable` | 是否可重复标注 | 需指定容器注解类 |

#### RetentionPolicy 深入理解

```
源代码 (.java)  ──编译──▶  字节码 (.class)  ──加载──▶  运行时 JVM
      │                           │                          │
      │    SOURCE 级别注解        │    CLASS 级别注解        │  RUNTIME 级别注解
      │    编译时丢弃             │    运行时不可见          │  反射可读取
      ▼                           ▼                          ▼
   @Override                  （默认值）               框架注解常用
   @SuppressWarnings         Lombok 字节码操作        Spring / JPA / MyBatis
```

**选择建议**：
- `SOURCE`：仅给编译器或注解处理器看的（如 `@Override`）
- `CLASS`：需要字节码操作工具处理的（如 Lombok 的 `@Data`）
- `RUNTIME`：需要运行时反射读取的（几乎所有框架注解）

#### @Target 常用值

```java
@Target({
    ElementType.TYPE,           // 类、接口、枚举、注解
    ElementType.FIELD,          // 字段
    ElementType.METHOD,         // 方法
    ElementType.PARAMETER,      // 方法参数
    ElementType.CONSTRUCTOR,    // 构造器
    ElementType.LOCAL_VARIABLE, // 局部变量
    ElementType.ANNOTATION_TYPE,// 注解类型（用于元注解）
    ElementType.PACKAGE,        // 包（package-info.java）
    ElementType.TYPE_PARAMETER, // 类型参数（泛型，JDK 8+）
    ElementType.TYPE_USE        // 类型使用（任何类型引用处，JDK 8+）
})
```

### 1.4 反射读取注解

```java
// 核心 API
Class<?> clazz = UserService.class;

// 1. 类级注解
if (clazz.isAnnotationPresent(MyAnnotation.class)) {
    MyAnnotation ann = clazz.getAnnotation(MyAnnotation.class);
    System.out.println(ann.value());      // "用户服务"
    System.out.println(ann.priority());   // 1
}

// 2. 方法级注解
for (Method method : clazz.getDeclaredMethods()) {
    MethodInfo info = method.getAnnotation(MethodInfo.class);
    if (info != null) {
        System.out.println(method.getName() + " by " + info.author());
    }
}

// 3. 字段级注解
for (Field field : clazz.getDeclaredFields()) {
    if (field.isAnnotationPresent(Column.class)) {
        Column col = field.getAnnotation(Column.class);
        System.out.println(field.getName() + " → " + col.name());
    }
}

// 4. 获取所有注解（包括继承的）
Annotation[] all = clazz.getAnnotations();

// 5. 获取注解的注解（元注解解析）
Annotation[] metaAnnotations = MyAnnotation.class.getAnnotations();
```

**关键方法对比**：

| 方法 | 说明 |
|------|------|
| `isAnnotationPresent(Class)` | 判断是否有某注解 |
| `getAnnotation(Class)` | 获取指定注解（包括继承的） |
| `getAnnotations()` | 获取所有注解 |
| `getDeclaredAnnotation(Class)` | 获取直接声明的注解（不含继承） |
| `getAnnotationsByType(Class)` | 获取重复注解数组（JDK 8+） |

---

## 二、注解处理时机

### 2.1 编译期处理（Annotation Processor）

```java
// 编译期注解处理器（JSR 269）
@SupportedAnnotationTypes("com.example.MyAnnotation")
@SupportedSourceVersion(SourceVersion.RELEASE_21)
public class MyProcessor extends AbstractProcessor {
    @Override
    public boolean process(Set<? extends TypeElement> annotations,
                           RoundEnvironment roundEnv) {
        // 编译期自动生成代码、校验注解使用
        // Lombok、MapStruct、Dagger 都用这个机制
    }
}
```

**编译期处理的应用**：
- **Lombok**：`@Data`, `@Getter`, `@Setter` → 自动生成 getter/setter/equals/hashCode
- **MapStruct**：`@Mapper` → 自动生成对象映射代码
- **Dagger**：`@Inject` → 编译期依赖注入（Android 常用）
- **AutoValue**（Google）：`@AutoValue` → 自动生成不可变值类

### 2.2 运行期处理（反射）

```java
// 运行期读取注解并执行逻辑
// Spring、MyBatis、JUnit 都用这个机制
public class AnnotationProcessor {
    public static void process(Object obj) {
        Class<?> clazz = obj.getClass();

        // 扫描字段，注入依赖
        for (Field field : clazz.getDeclaredFields()) {
            if (field.isAnnotationPresent(Autowired.class)) {
                field.setAccessible(true);
                Object dependency = createDependency(field.getType());
                field.set(obj, dependency);
            }
        }
    }
}
```

**运行期处理的应用**：
- **Spring**：IoC 容器启动时扫描注解，注册 Bean，注入依赖
- **MyBatis**：`@Select`, `@Insert` 等映射 SQL
- **JUnit 5**：`@Test`, `@BeforeEach` 驱动测试执行
- **Hibernate/JPA**：`@Entity`, `@Column` 映射 ORM

---

## 三、Spring 注解体系详解 ⭐⭐⭐⭐⭐

### 3.1 Spring 注解的工作原理

```
你的代码 + Spring 注解
         │
         ▼
  Spring IoC 容器启动
         │
         ├── @ComponentScan ──▶ 扫描指定包下所有类
         │                           │
         │                           ▼
         │                    找出带 @Component 的类
         │                    （含 @Service/@Repository/@Controller）
         │                           │
         │                           ▼
         │                    实例化为 Bean，存入容器
         │                           │
         ├── @Autowired ──────▶ 扫描每个 Bean 的字段/构造器
         │                           │
         │                           ▼
         │                    从容器中找对应类型的 Bean 注入
         │                           │
         ├── @Configuration ──▶ 处理 @Bean 方法
         │                    注册方法返回值为 Bean
         │                           │
         └── 其他注解 ────────▶ @Transactional / @Cacheable / @Async 等
                              由各自的 BeanPostProcessor 处理
```

**核心公式：Spring = 自定义注解 + 反射 + IoC 容器 + AOP 代理**

### 3.2 IoC 容器注解

#### @Component 家族 —— Bean 注册

| 注解 | 语义 | 典型使用位置 |
|------|------|-------------|
| `@Component` | 通用组件 | 任何 Spring 管理的类 |
| `@Service` | 业务服务层 | Service 类 |
| `@Repository` | 数据访问层 | DAO/Mapper 类 |
| `@Controller` | Web 控制器 | Spring MVC Controller |
| `@RestController` | REST 控制器 | `@Controller` + `@ResponseBody` |

```java
// 这四个注解本质上都是 @Component 的"派生注解"
// Spring 对它们一视同仁，只是语义上区分层次

@Service                          // 等同于 @Component("userService")
public class UserService { ... }

@Repository("userDao")            // 指定 Bean 名称
public class UserDao { ... }

@RestController                   // @Controller + @ResponseBody
@RequestMapping("/api/users")     // 类级 URL 前缀
public class UserController { ... }
```

**派生注解的原理**：
```java
// @Service 的源码 —— 注意 @Component 元注解
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Component                        // ← 关键！告诉 Spring 这是组件
public @interface Service {
    @AliasFor(annotation = Component.class)
    String value() default "";    // Bean 名称
}
```

> **注意**：Java 标准反射的 `@Inherited` 只对类继承生效，不会让注解"传递"到注解上。
> Spring 自己实现了元注解解析（`AnnotationUtils.findAnnotation()`），所以能识别 `@Service` 上的 `@Component`。

#### @Autowired —— 依赖注入

```java
@Service
public class OrderService {

    // 方式1: 字段注入（简单但不推荐）
    @Autowired
    private UserService userService;

    // 方式2: 构造器注入（推荐！）
    private final PaymentService paymentService;

    @Autowired                          // 如果只有一个构造器，可省略
    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    // 方式3: Setter 注入
    private NotificationService notifyService;

    @Autowired(required = false)        // 非必需依赖
    public void setNotifyService(NotificationService notifyService) {
        this.notifyService = notifyService;
    }
}
```

**注入方式对比**：

| 方式 | 优点 | 缺点 | 推荐度 |
|------|------|------|--------|
| 构造器注入 | 不可变、必需依赖明确、易测试 | 参数多时冗长 | ⭐⭐⭐⭐⭐ |
| 字段注入 | 代码简洁 | 不可测、隐藏依赖 | ⭐⭐ |
| Setter 注入 | 可选依赖灵活 | 对象状态不完整 | ⭐⭐⭐ |

#### @Qualifier —— 按名称选择 Bean

```java
// 当同一接口有多个实现时
@Service
public class UserService {

    @Autowired
    @Qualifier("mysqlUserDao")     // 指定 Bean 名称
    private UserDao userDao;
}

@Repository("mysqlUserDao")
public class MysqlUserDao implements UserDao { ... }

@Repository("postgresUserDao")
public class PostgresUserDao implements UserDao { ... }
```

#### @Value —— 注入配置值

```java
@Service
public class AppService {

    @Value("${app.name}")                          // 从配置文件读取
    private String appName;

    @Value("${app.maxRetry:3}")                    // 带默认值
    private int maxRetry;

    @Value("#{systemProperties['user.name']}")     // SpEL 表达式
    private String userName;

    @Value("classpath:config.properties")          // 注入资源
    private Resource configResource;
}
```

#### @Configuration + @Bean —— Java 配置类

```java
@Configuration                                     // 标记为配置类
@PropertySource("classpath:application.properties")
public class AppConfig {

    @Bean                                          // 方法返回值注册为 Bean
    public DataSource dataSource() {
        HikariDataSource ds = new HikariDataSource();
        ds.setJdbcUrl(env.getProperty("db.url"));
        return ds;
    }

    @Bean
    @Scope("prototype")                            // 每次请求创建新实例
    public UserDTO userDTO() {
        return new UserDTO();
    }
}
```

### 3.3 Web MVC 注解

#### 请求映射

```java
@RestController
@RequestMapping("/api/users")          // 类级：所有方法的 URL 前缀
public class UserController {

    @GetMapping                         // GET /api/users
    public List<User> list() { ... }

    @PostMapping                        // POST /api/users
    public User create(@RequestBody User user) { ... }

    @GetMapping("/{id}")                // GET /api/users/123
    public User getById(@PathVariable Long id) { ... }

    @PutMapping("/{id}")                // PUT /api/users/123
    public User update(@PathVariable Long id,
                       @RequestBody User user) { ... }

    @DeleteMapping("/{id}")             // DELETE /api/users/123
    public void delete(@PathVariable Long id) { ... }
}
```

#### 参数绑定

```java
@GetMapping("/search")
public Page<User> search(
    @RequestParam String keyword,              // 查询参数 ?keyword=xxx
    @RequestParam(defaultValue = "0") int page, // 带默认值
    @RequestParam(required = false) String sort, // 可选参数
    @RequestHeader("Authorization") String token, // 请求头
    @CookieValue("JSESSIONID") String sessionId   // Cookie
) { ... }

@PostMapping("/upload")
public String upload(
    @RequestParam("file") MultipartFile file    // 文件上传
) { ... }
```

#### 响应处理

```java
@RestController    // 等同于 @Controller + @ResponseBody
public class ApiController {

    @ResponseBody                      // 返回值直接写入 HTTP 响应体
    @GetMapping("/data")
    public Map<String, Object> getData() {
        return Map.of("status", "ok", "data", List.of(1, 2, 3));
    }
    // JSON 输出: {"status":"ok","data":[1,2,3]}
}
```

#### 请求体验证

```java
@PostMapping
public User create(@Valid @RequestBody UserCreateDTO dto) {
    // @Valid 触发 Bean Validation
    // 验证失败会抛出 MethodArgumentNotValidException
    return userService.create(dto);
}

// DTO 中的验证注解
public class UserCreateDTO {
    @NotBlank(message = "用户名不能为空")
    @Size(min = 2, max = 20)
    private String username;

    @Email(message = "邮箱格式不正确")
    private String email;

    @Min(value = 18, message = "年龄必须 ≥ 18")
    private int age;
}
```

### 3.4 AOP 与事务注解

#### @Transactional —— 声明式事务

```java
@Service
public class OrderService {

    @Transactional                                  // 默认：REQUIRED 传播级别
    public void createOrder(Order order) {
        orderDao.insert(order);                     // 操作1
        inventoryService.deduct(order.getItems());  // 操作2
        paymentService.charge(order.getTotal());    // 操作3
        // 任何一个操作失败 → 全部回滚
    }

    @Transactional(
        propagation = Propagation.REQUIRES_NEW,     // 新事务
        isolation = Isolation.READ_COMMITTED,       // 隔离级别
        rollbackFor = Exception.class,              // 所有异常都回滚
        timeout = 30                                // 超时30秒
    )
    public void batchProcess() { ... }

    @Transactional(readOnly = true)                 // 只读事务（优化查询性能）
    public List<Order> getOrders() { ... }
}
```

#### AOP 注解（面向切面编程）

```java
@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* com.example.service.*.*(..))")
    public void before(JoinPoint joinPoint) {
        System.out.println("方法开始: " + joinPoint.getSignature());
    }

    @AfterReturning(pointcut = "@annotation(Log)", returning = "result")
    public void afterReturn(Object result) {
        System.out.println("返回值: " + result);
    }

    @Around("@annotation(Timed)")
    public Object around(ProceedingJoinPoint pjp) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = pjp.proceed();              // 执行原方法
        long elapsed = System.currentTimeMillis() - start;
        System.out.println("耗时: " + elapsed + "ms");
        return result;
    }
}
```

### 3.5 Spring Boot 特有注解

#### 启动与自动配置

```java
@SpringBootApplication               // 一个顶三个：
// = @Configuration                  ← 配置类
// + @EnableAutoConfiguration        ← 启用自动配置（根据 classpath 推断）
// + @ComponentScan                  ← 扫描当前包及子包

public class MyApplication {
    public static void main(String[] args) {
        SpringApplication.run(MyApplication.class, args);
    }
}
```

#### 条件注解 —— 按需加载

```java
@Bean
@ConditionalOnClass(DataSource.class)          // classpath 有 DataSource 才生效
@ConditionalOnProperty(name = "db.enabled", havingValue = "true")  // 配置项为 true 才生效
@ConditionalOnMissingBean                      // 容器中没有该 Bean 才创建
public DataSource dataSource() { ... }
```

| 条件注解 | 何时生效 |
|---------|---------|
| `@ConditionalOnClass` | classpath 存在指定类 |
| `@ConditionalOnMissingClass` | classpath 不存在指定类 |
| `@ConditionalOnBean` | 容器中存在指定 Bean |
| `@ConditionalOnMissingBean` | 容器中不存在指定 Bean |
| `@ConditionalOnProperty` | 配置属性满足条件 |
| `@ConditionalOnWebApplication` | 是 Web 应用时 |

> **这就是 Spring Boot "约定优于配置" 的秘密** —— 自动配置类用条件注解决定是否生效。

#### 常用配置注解

```java
@ConfigurationProperties(prefix = "app")  // 批量绑定配置
public class AppProperties {
    private String name;
    private int maxRetry;
    private Duration timeout;
}

@EnableScheduling              // 启用定时任务
@EnableAsync                   // 启用异步执行
@EnableCaching                 // 启用缓存
```

---

## 四、注解的进阶概念

### 4.1 @Repeatable 可重复注解（JDK 8+）

```java
// 定义可重复注解
@Repeatable(Roles.class)              // 指定容器注解
@Retention(RUNTIME)
@Target(ElementType.TYPE)
@interface Role {
    String value();
}

@Retention(RUNTIME)
@Target(ElementType.TYPE)
@interface Roles {
    Role[] value();                   // 容器注解必须是数组
}

// 使用
@Role("admin")
@Role("editor")                       // 可以重复使用
public class User { ... }

// 读取
Role[] roles = User.class.getAnnotationsByType(Role.class);
```

### 4.2 组合注解（Composition）

这是 **Spring 的核心设计模式**：

```java
// 组合注解 = 将多个注解的能力组合到一个注解中

// @RestController 的源码
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Controller                          // 能力1: 注册为 Spring MVC 控制器
@ResponseBody                        // 能力2: 返回值写入响应体
public @interface RestController {
    String value() default "";
}

// @SpringBootApplication 的源码
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Configuration                       // 能力1: 配置类
@EnableAutoConfiguration             // 能力2: 自动配置
@ComponentScan(...)                  // 能力3: 组件扫描
public @interface SpringBootApplication { ... }

// @GetMapping 的源码
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@RequestMapping(method = RequestMethod.GET)  // 预设 HTTP 方法
public @interface GetMapping {
    String value() default "";
}
```

**组合注解的好处**：
- 减少重复（不用每次写 `@Controller + @ResponseBody`）
- 语义清晰（`@RestController` 比两个注解更直观）
- 统一修改（改一处，所有使用处都生效）

### 4.3 注解 vs 其他机制对比

| 机制 | 时机 | 能力 | 典型用途 |
|------|------|------|---------|
| **注解 + 反射** | 运行时 | 读取元数据，动态处理 | Spring、JPA、JUnit |
| **注解处理器** | 编译时 | 生成代码、校验 | Lombok、MapStruct |
| **接口** | 运行时 | 定义行为契约 | Comparable、Serializable |
| **继承** | 编译时 | 代码复用、多态 | 父类→子类 |
| **配置文件** | 启动时 | 外部化配置 | application.yml |

### 4.4 从 Java 注解到 Spring 的思维桥梁

```
Java 层面（你在本课学到的）         Spring 层面（后续要学的）
─────────────────────────          ─────────────────────────
@interface 定义注解        ──▶     Spring 定义 @Component、@Service 等
@Retention(RUNTIME)        ──▶     Spring 运行时扫描所有注解
反射读取注解               ──▶     Spring BeanPostProcessor 读取注解
Class.isAnnotationPresent  ──▶     Spring AnnotationUtils 工具类
new + 手动注入             ──▶     IoC 容器 + @Autowired 自动注入
无 AOP                     ──▶     @Transactional 等通过 AOP 代理实现
```

**学 Spring 前你需要确认理解的**：
1. ✅ 如何定义自定义注解（`@interface`）
2. ✅ 元注解的作用（`@Retention`, `@Target`）
3. ✅ 反射读取注解（`isAnnotationPresent`, `getAnnotation`）
4. ✅ 注解不产生逻辑，需要处理器解释它
5. ✅ `RUNTIME` 级别的注解才能被框架在运行时使用

理解了这 5 点，Spring 的注解驱动开发对你来说就是 **"在更大的框架里重复这些模式"**。

---

## 五、MyBatis / JPA 中的注解（补充）

### MyBatis 注解

```java
@Mapper
public interface UserMapper {
    @Select("SELECT * FROM users WHERE id = #{id}")
    User findById(@Param("id") Long id);

    @Insert("INSERT INTO users(name, email) VALUES(#{name}, #{email})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);
}
```

### JPA 注解

```java
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_name", nullable = false, length = 50)
    private String userName;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Order> orders;
}
```

> 这些和 Spring 一样，都是 **`@Retention(RUNTIME)` + 反射读取** 的模式。

---

## 示例代码

| 文件 | 说明 |
|------|------|
| [SectionTwenty01.java](./SectionTwenty01.java) | 综合演示：脚本引擎、动态编译、自定义注解 + 反射读取 |

**运行命令**：
```bash
javac -encoding UTF-8 -d out src/Section20/SectionTwenty01.java
java -cp out Section20.SectionTwenty01
```

---

## 实用建议

- **注解是 Spring / MyBatis / JUnit 等框架的核心机制**，务必理解原理
- 学完本节后，重点理解 "注解本身不做事，框架负责解释和执行"
- `@Retention(RUNTIME)` 是框架注解的标配 —— 因为需要反射读取
- 组合注解（元注解）是 Spring 的设计精髓，后续会反复见到
- 学 Spring 时，遇到不认识的注解，先想 "它标注在哪？什么生命周期？框架怎么读取它？"
