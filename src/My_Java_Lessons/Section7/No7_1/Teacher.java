package My_Java_Lessons.Section7.No7_1;

/**
 * 教师类，封装了教师的基本信息和行为
 * <p>
 * 该类包含教师的姓名、年龄、科目、邮箱和电话等信息，
 * 以及教师的各种行为，如上班、回家、自我介绍、备课、授课、开会、获取学生信息、修改作业和检查作业状态等。
 */
public class Teacher {
    private String name;     //教师姓名
    private int age;         //教师年龄
    private String subject;  //教师科目
    private String email;    //教师邮箱
    private String phone;    //教师电话

    /**
     * 无参构造函数，初始化教师的基本信息
     */
    public Teacher() {
        name = "setting_name";
        age = 0;
        subject = "setting_subject";
        email = "setting_email";
        phone = "setting_phone";
    }

    /**
     * 获取教师姓名
     * @return 教师姓名
     */
    public String getName() {
        return name;
    }

    /**
     * 获取教师年龄
     * @return 教师年龄
     */
    public int getAge() {
        return age;
    }

    /**
     * 获取教师科目
     * @return 教师科目
     */
    public String getSubject() {
        return subject;
    }

    /**
     * 获取教师邮箱
     * @return 教师邮箱
     */
    public String getEmail() {
        return email;
    }

    /**
     * 获取教师电话
     * @return 教师电话
     */
    public String getPhone() {
        return phone;
    }

    /**
     * 设置教师姓名
     * @param name 教师姓名
     */
    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        } else {
            System.out.println("姓名不能为空");
        }
    }

    /**
     * 设置教师年龄
     * @param age 教师年龄
     */
    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("年龄必须是正数");
        }
    }

    /**
     * 设置教师科目
     * @param subject 教师科目
     */
    public void setSubject(String subject) {
        this.subject = subject;
    }

    /**
     * 设置教师邮箱
     * @param email 教师邮箱
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * 设置教师电话
     * @param phone 教师电话
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }

    /**
     * 教师上班
     */
    public void goToWork() {
        System.out.println("I am going to work");
    }

    /**
     * 教师回家
     */
    public void goToHome() {
        System.out.println("I am going home");
    }

    /**
     * 教师自我介绍
     */
    public void introduceSelf() {
        System.out.println("I am " + name + ", My email is '" + email + "', My phone is " + phone + "I am your " + subject + " teacher");
    }

    /**
     * 教师备课
     */
    public void prepare() {
        System.out.println("I am preparing for the class");
    }

    /**
     * 教师授课
     */
    public void teach() {
        System.out.println("I teach " + subject);
    }

    /**
     * 教师授课班级
     */
    public void teachingClass() {
        School school = new School("School Name", "Address", "Phone", "Email", "Website");
        school.setGrade("Grade 1");
        school.setClasses("Class A");
        System.out.println("I am teaching " + subject + " in " + school.getGrade() + " " + school.getClasses());
    }

    /**
     * 教师开会
     */
    public void meeting() {
        System.out.println("We are meeting with captain");
    }

    /**
     * 教师获得学生信息
     * @param student 学生对象
     */
    public void getInformation(Student student) {
        System.out.println("My student " + student.getName() + " is " + student.getAge() + " years old, he is " + student.getSex() + ", he is in " + student.getTime() + ", he is in " + student.getClasses());
    }

    /**
     * 教师修改作业
     */
    public void modifyHomework() {
        System.out.println("I have modified homework, today we need to finish chapter 10");
    }

    /**
     * 检查学生作业状态
     * @param student 学生对象
     */
    public void checkHomeworkStatus(Student student) {
        System.out.println("Checking homework status for student " + student.getName());
        System.out.println("Student " + student.getName() + " has submitted homework");
    }

}
