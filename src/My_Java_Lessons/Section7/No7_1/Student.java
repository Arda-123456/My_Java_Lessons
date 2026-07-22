package My_Java_Lessons.Section7.No7_1;

/**
 * 学生类，封装了学生的基本信息和行为
 * <p>
 * 该类包含学生的姓名、年龄、学号、邮箱、电话、性别、入学时间和班级等信息，
 * 以及学生的各种行为，如上学、回家、自我介绍、上课、下课、做作业和提交作业等。
 */
public class Student {
    private String name;     //学生姓名
    private int age;         //学生年龄
    private String number;   //学生学号
    private String email;    //学生邮箱
    private String phone;    //学生电话
    private String sex;      //学生性别

    private String time;     //学生入学时间
    private String classes;  //学生班级

    /**
     * 无参构造函数，初始化学生的基本信息
     */
    public Student() {
        name = "setting_name";
        age = 18;
        number = "setting_number";
        email = "setting_email";
        phone = "setting_phone";
        sex = "default";

        time = "setting_tome";
        classes = "setting_class";
    }

    /**
     * 获取学生姓名
     * @return 学生姓名
     */
    public String getName() {
        return name;
    }

    /**
     * 获取学生年龄
     * @return 学生年龄
     */
    public int getAge() {
        return age;
    }

    /**
     * 获取学生学号
     * @return 学生学号
     */
    public String getNumber() {
        return number;
    }

    /**
     * 获取学生邮箱
     * @return 学生邮箱
     */
    public String getEmail() {
        return email;
    }

    /**
     * 获取学生电话
     * @return 学生电话
     */
    public String getPhone() {
        return phone;
    }

    /**
     * 获取学生性别
     * @return 学生性别
     */
    public String getSex() {
        return sex;
    }

    /**
     * 获取学生入学时间
     * @return 学生入学时间
     */
    public String getTime() {
        return time;
    }

    /**
     * 获取学生班级
     * @return 学生班级
     */
    public String getClasses() {
        return classes;
    }

    /**
     * 设置学生姓名
     * @param name 学生姓名
     */
    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        } else {
            System.out.println("姓名不能为空");
        }
    }

    /**
     * 设置学生年龄
     * @param age 学生年龄
     */
    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("年龄必须是正数");
        }
    }

    /**
     * 设置学生学号
     * @param number 学生学号
     */
    public void setNumber(String number) {
        this.number = number;
    }

    /**
     * 设置学生邮箱
     * @param email 学生邮箱
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * 设置学生电话
     * @param phone 学生电话
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }

    /**
     * 设置学生性别
     * @param sex 学生性别
     */
    public void setSex(String sex) {
        this.sex = sex;
    }

    /**
     * 设置学生入学时间
     * @param time 学生入学时间
     */
    public void setTime(String time) {
        this.time = time;
    }

    /**
     * 设置学生班级
     * @param classes 学生班级
     */
    public void setClasses(String classes) {
        this.classes = classes;
    }

    /**
     * 学生上学
     */
    public void goToSchool() {
        System.out.println("I am going to school");
    }

    /**
     * 学生回家
     */
    public void goToHome() {
        System.out.println("I am going home");
    }

    /**
     * 学生自我介绍
     */
    public void introduceSelf() {
        System.out.println("I am " + name + ", I am " + age + " years old, I am " + sex + ", My enrollment time is " + time + ", I am in " + classes);
    }

    /**
     * 学生上课
     */
    public void classStart() {
        System.out.println("I am having class");
    }

    /**
     * 学生下课
     */
    public void classEnd() {
        System.out.println("I am ending class");
    }

    /**
     * 学生做作业
     */
    public void doHomework() {
        System.out.println("I am doing homework");
    }

    /**
     * 学生提交作业
     */
    public void submitHomework() {
        System.out.println("I am submitting homework");
    }

    /**
     * 获取学生完整信息
     */
    public void getFullInformation() {
        System.out.println("Student Information:");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Number: " + number);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("Sex: " + sex);
        System.out.println("Enrollment Time: " + time);
        System.out.println("Class: " + classes);
    }

}
