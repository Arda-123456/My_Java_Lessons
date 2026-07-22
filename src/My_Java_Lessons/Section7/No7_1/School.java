package My_Java_Lessons.Section7.No7_1;

/**
 * --类的封装--
 * 封装是面向对象编程的核心思想。封装的载体是类，且对象的属性和方法都被封装在这个类中。
 * 特点：将类的属性和方法封装起来，只暴露必要的接口，以保护类的内部状态和实现细节。
 * 优势：
 * 1. 提高代码的安全性，防止外部直接访问和修改类的内部状态。
 * 2. 保护类的实现细节，隐藏内部实现逻辑，只暴露必要的接口。
 * 3. 便维护和扩展，因为类的属性和方法都被封装起来，所以可以独立地修改和扩展。
 */

/**
 * 学校类，封装了学校的基本信息和行为
 * <p>
 * 该类包含学校的名称、地址、电话、邮箱、网址、年级和班级等信息，
 * 以及学校的各种行为，如显示信息、拒绝访问、开学和放学等。
 */
public class School {
    private String schoolName; //学校名称
    private String address;    //学校地址
    private String phone;      //学校电话
    private String email;      //学校邮箱
    private String website;    //学校网址

    private String grade; //学校年级
    private String classes; //学校班级

    /**
     * 有参构造函数，初始化学校的基本信息
     * @param schoolName 学校名称
     * @param address 学校地址
     * @param phone 学校电话
     * @param email 学校邮箱
     * @param website 学校网址
     */
    public School(String schoolName, String address, String phone, String email, String website) {
        this.schoolName = schoolName;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.website = website;
        this.grade = "";
        this.classes = "";
    }

    /**
     * 获取学校年级
     * @return 学校年级
     */
    public String getGrade() {
        return grade;
    }

    /**
     * 设置学校年级
     * @param grade 学校年级
     */
    public void setGrade(String grade) {
        this.grade = grade;
    }

    /**
     * 获取学校班级
     * @return 学校班级
     */
    public String getClasses() {
        return classes;
    }

    /**
     * 设置学校班级
     * @param classes 学校班级
     */
    public void setClasses(String classes) {
        this.classes = classes;
    }

    /**
     * 获取学校名称
     * @return 学校名称
     */
    public String getSchoolName() {
        return schoolName;
    }

    /**
     * 获取学校地址
     * @return 学校地址
     */
    public String getAddress() {
        return address;
    }

    /**
     * 获取学校电话
     * @return 学校电话
     */
    public String getPhone() {
        return phone;
    }

    /**
     * 获取学校邮箱
     * @return 学校邮箱
     */
    public String getEmail() {
        return email;
    }

    /**
     * 获取学校网址
     * @return 学校网址
     */
    public String getWebsite() {
        return website;
    }

    /**
     * 设置学校名称
     * @param schoolName 学校名称
     */
    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    /**
     * 设置学校地址
     * @param address 学校地址
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * 设置学校电话
     * @param phone 学校电话
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }

    /**
     * 设置学校邮箱
     * @param email 学校邮箱
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * 设置学校网址
     * @param website 学校网址
     */
    public void setWebsite(String website) {
        this.website = website;
    }

    /**
     * 显示学校信息
     */
    public void showInformation() {
        System.out.println("Welcome to our school");
        System.out.println("school information:");
        System.out.println("School Name: " + schoolName);
        System.out.println("Address: " + address);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
        System.out.println("Website: " + website);
    }

    /**
     * 学校拒绝未登记人员访问
     */
    public void reject() {
        System.out.println("You are not allow to enter our school.");
    }

    /**
     * 开学
     */
    public void openSchool() {
        System.out.println("Now is 7:00 am.");
        System.out.println("Welcome to our school");
    }

    /**
     * 放学
     */
    public void closeSchool() {
        System.out.println("Now is 17:00 pm.");
        System.out.println("Good bye.");
    }
}

