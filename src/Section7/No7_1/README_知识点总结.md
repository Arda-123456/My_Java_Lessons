# Section 7.1 知识点总结 - 类的封装

## 一、封装的概念

封装（Encapsulation）是面向对象编程的三大特性之一（另外两个是继承和多态），它是指将对象的状态（属性）和行为（方法）封装在一起，对外部隐藏对象的内部实现细节，只提供公共的访问接口。

## 二、封装的思想

封装的思想源于现实世界中的封装概念，例如一个电视遥控器，我们只需要知道如何使用它的按钮来控制电视，而不需要了解其内部的电路结构和工作原理。在编程中，封装的思想体现在以下几个方面：

### 1. 数据抽象

封装通过数据抽象，将对象的内部状态和行为隐藏起来，只暴露必要的接口。这样，外部代码不需要了解对象的内部实现细节，只需要通过公共接口与对象交互。

### 2. 信息隐藏

信息隐藏是封装的核心思想之一，它强调将对象的内部实现细节隐藏起来，只暴露必要的信息。这样可以减少外部代码对对象内部实现的依赖，提高代码的可维护性和可扩展性。

### 3. 模块化设计

封装促进了模块化设计，每个类都可以看作是一个独立的模块，具有明确的职责和接口。这种模块化设计使得代码更加组织化，便于管理和维护。

### 4. 安全性

封装通过限制对对象内部状态的直接访问，提高了代码的安全性。外部代码只能通过公共接口与对象交互，无法直接修改对象的内部状态，从而减少了错误的发生。

### 5. 可维护性

封装使得对象的内部实现与外部接口分离，当内部实现需要修改时，只需要修改类内部的代码，而不需要修改使用该类的外部代码，从而提高了代码的可维护性。

## 三、封装的实现

在 Java 中，封装的实现主要通过以下方式：

### 1. 使用访问修饰符

- **private**：私有访问修饰符，只能在类内部访问
- **public**：公共访问修饰符，可以在任何地方访问
- **protected**：受保护访问修饰符，可以在同一个包内或子类中访问
- **default**：默认访问修饰符，可以在同一个包内访问

### 2. 提供 getter 和 setter 方法

- **getter 方法**：用于获取私有属性的值
- **setter 方法**：用于设置私有属性的值，通常包含输入验证

## 四、No7_1 中的封装实现

### 1. Student 类的封装

#### 类结构

```java
public class Student {
    // 私有属性
    private String name;     //学生姓名
    private int age;         //学生年龄
    private String number;   //学生学号
    private String email;    //学生邮箱
    private String phone;    //学生电话
    private String sex;      //学生性别
    private String time;     //学生入学时间
    private String classes;  //学生班级
    
    // 构造函数
    public Student() {
        // 初始化默认值
    }
    
    // getter 和 setter 方法
    // 行为方法
}
```

#### 详细实现

- **私有属性**：所有属性都使用 `private` 修饰符，确保只能在类内部访问
- **构造函数**：提供无参构造函数，初始化默认值
- **getter 方法**：每个属性都有对应的 getter 方法，用于获取属性值
- **setter 方法**：每个属性都有对应的 setter 方法，用于设置属性值
  - **输入验证**：在 `setName()` 和 `setAge()` 方法中添加了输入验证，确保数据的有效性
- **行为方法**：封装了学生的各种行为，如上学、回家、自我介绍、上课、下课、做作业和提交作业等

#### 核心代码示例

```java
// setter 方法示例（带输入验证）
public void setName(String name) {
    if (name != null && !name.isEmpty()) {
        this.name = name;
    } else {
        System.out.println("姓名不能为空");
    }
}

public void setAge(int age) {
    if (age > 0) {
        this.age = age;
    } else {
        System.out.println("年龄必须是正数");
    }
}

// 行为方法示例
public void goToSchool() {
    System.out.println("I am going to school");
}

public void getFullInformation() {
    System.out.println("Student Information:");
    System.out.println("Name: " + name);
    System.out.println("Age: " + age);
    // 其他信息...
}
```

### 2. Teacher 类的封装

#### 类结构

```java
public class Teacher {
    // 私有属性
    private String name;     //教师姓名
    private int age;         //教师年龄
    private String subject;  //教师科目
    private String email;    //教师邮箱
    private String phone;    //教师电话
    
    // 构造函数
    public Teacher() {
        // 初始化默认值
    }
    
    // getter 和 setter 方法
    // 行为方法
}
```

#### 详细实现

- **私有属性**：所有属性都使用 `private` 修饰符，确保只能在类内部访问
- **构造函数**：提供无参构造函数，初始化默认值
- **getter 方法**：每个属性都有对应的 getter 方法，用于获取属性值
- **setter 方法**：每个属性都有对应的 setter 方法，用于设置属性值
  - **输入验证**：在 `setName()` 和 `setAge()` 方法中添加了输入验证，确保数据的有效性
- **行为方法**：封装了教师的各种行为，如上班、回家、自我介绍、备课、授课、开会、获取学生信息、修改作业和检查作业状态等

#### 核心代码示例

```java
// 行为方法示例
public void teachingClass() {
    School school = new School("School Name", "Address", "Phone", "Email", "Website");
    school.setGrade("Grade 1");
    school.setClasses("Class A");
    System.out.println("I am teaching " + subject + " in " + school.getGrade() + " " + school.getClasses());
}

public void getInformation(Student student) {
    System.out.println("My student " + student.getName() + " is " + student.getAge() + " years old, he is " + student.getSex() + ", he is in " + student.getTime() + ", he is in " + student.getClasses());
}
```

### 3. School 类的封装

#### 类结构

```java
public class School {
    // 私有属性
    private String schoolName; //学校名称
    private String address;    //学校地址
    private String phone;      //学校电话
    private String email;      //学校邮箱
    private String website;    //学校网址
    private String grade;      //学校年级
    private String classes;    //学校班级
    
    // 构造函数
    public School(String schoolName, String address, String phone, String email, String website) {
        // 初始化属性
    }
    
    // getter 和 setter 方法
    // 行为方法
}
```

#### 详细实现

- **私有属性**：所有属性都使用 `private` 修饰符，确保只能在类内部访问
- **构造函数**：提供有参构造函数，初始化学校的基本信息
- **getter 方法**：每个属性都有对应的 getter 方法，用于获取属性值
- **setter 方法**：每个属性都有对应的 setter 方法，用于设置属性值
- **行为方法**：封装了学校的各种行为，如显示信息、拒绝访问、开学和放学等

#### 核心代码示例

```java
// 构造函数示例
public School(String schoolName, String address, String phone, String email, String website) {
    this.schoolName = schoolName;
    this.address = address;
    this.phone = phone;
    this.email = email;
    this.website = website;
    this.grade = "";
    this.classes = "";
}

// 行为方法示例
public void showInformation() {
    System.out.println("Welcome to our school");
    System.out.println("school information:");
    System.out.println("School Name: " + schoolName);
    System.out.println("Address: " + address);
    System.out.println("Phone: " + phone);
    System.out.println("Email: " + email);
    System.out.println("Website: " + website);
}
```

## 五、封装的优点

1. **信息隐藏**：隐藏对象的内部实现细节，只暴露必要的接口
2. **数据安全**：通过 setter 方法可以对输入进行验证，确保数据的有效性
3. **代码可维护性**：当内部实现发生变化时，只需要修改类内部的代码，而不需要修改使用该类的代码
4. **模块化**：每个类都有明确的职责，便于代码的组织和管理

## 六、封装的最佳实践

1. **将属性设为 private**：确保属性只能通过 getter 和 setter 方法访问
2. **提供公共的 getter 和 setter 方法**：用于访问和修改属性
3. **在 setter 方法中进行输入验证**：确保数据的有效性
4. **使用有意义的方法名**：方法名应该清晰地表达其功能
5. **添加详细的注释**：说明类、属性和方法的功能

## 七、示例分析

### 1. 测试类 TestEncapsulation

#### 类结构

```java
public class TestEncapsulation {
    public static void main(String[] args) {
        // 创建对象
        // 调用方法
    }
}
```

#### 详细实现

测试类 `TestEncapsulation` 展示了如何使用封装后的类：

1. **创建对象**：创建学校、教师和学生对象
2. **设置属性**：通过 setter 方法设置对象的属性
3. **调用行为方法**：调用对象的行为方法，模拟学校一天的活动
4. **输出结果**：将结果输出到控制台

#### 核心代码示例

```java
public static void main(String[] args) {
    // 创建学校对象
    School school = new School("北京大学", "北京市海淀区", "010-12345678", "info@pku.edu.cn", "www.pku.edu.cn");
    school.showInformation();
    
    // 创建教师对象
    Teacher teacher = new Teacher();
    teacher.setName("QingHailing");
    teacher.setAge(35);
    teacher.setSubject("Chinese");
    teacher.setEmail("wangxp@example.com");
    teacher.setPhone("1234567890");
    
    // 创建学生对象
    Student student = new Student();
    student.setName("WangXianPing");
    student.setAge(18);
    student.setNumber("20170301");
    student.setEmail("wangxianping@example.com");
    student.setPhone("12345678901");
    student.setSex("male");
    student.setTime("2023-01-01");
    student.setClasses("Class A");
    
    // 模拟学校一天的活动
    System.out.println("\n--- 新的一天开始 ---");
    
    // 学校开学
    school.openSchool();
    
    // 教师活动
    System.out.println("\n=== 教师活动 ===");
    teacher.goToWork();
    teacher.prepare();
    
    // 学生活动
    System.out.println("\n=== 学生活动 ===");
    student.goToSchool();
    student.introduceSelf();
    
    // 教师获取学生信息
    System.out.println("\n=== 教师活动 ===");
    teacher.getInformation(student);
    
    // 教师授课
    teacher.teachingClass();
    teacher.teach();
    teacher.introduceSelf();
    
    // 学生上课
    System.out.println("\n=== 学生活动 ===");
    student.classStart();
    
    // 教师开会
    System.out.println("\n=== 教师活动 ===");
    teacher.meeting();
    
    // 学生下课
    System.out.println("\n=== 学生活动 ===");
    student.classEnd();
    student.goToHome();
    student.doHomework();
    student.submitHomework();
    student.getFullInformation();
    
    // 教师修改作业
    System.out.println("\n=== 教师活动 ===");
    teacher.modifyHomework();
    teacher.checkHomeworkStatus(student);
    teacher.goToHome();
    
    // 学校放学
    school.closeSchool();
    
    System.out.println("\n--- 一天结束 ---");
}
```

### 2. 封装特性分析

在 No7_1 中，我们可以看到：

1. **属性封装**：所有类的属性都使用 private 修饰符，确保只能通过类内部访问
2. ** getter/setter 方法**：每个属性都有对应的 getter 和 setter 方法
3. **输入验证**：在 setName() 和 setAge() 方法中添加了输入验证，确保数据的有效性
4. **行为封装**：将对象的行为封装在方法中，如学生的上学、回家、做作业等行为，教师的上班、备课、授课等行为
5. **信息隐藏**：外部代码只能通过公共方法访问对象的状态和行为，无法直接访问私有属性
6. **模块化设计**：每个类都有明确的职责，便于代码的组织和管理
7. **代码可读性**：通过清晰的方法名和注释，提高了代码的可读性

## 八、总结

封装是面向对象编程的重要特性，它通过隐藏对象的内部实现细节，提供公共的访问接口，实现了信息隐藏、数据安全、代码可维护性和模块化等优点。在 No7_1 中，我们通过 private 修饰符、getter 和 setter 方法，以及行为方法的封装，实现了学生、教师和学校三个类的封装，展示了封装的基本实现和最佳实践。