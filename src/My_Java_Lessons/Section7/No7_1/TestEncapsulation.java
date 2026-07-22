package My_Java_Lessons.Section7.No7_1;

/**
 * 测试封装类，用于演示学校、教师和学生的封装实现
 * <p>
 * 该类模拟了学校一天的活动，包括学校开学、教师上班、学生上学、教师授课、学生上课、
 * 教师开会、学生下课、学生回家做作业、教师修改作业、教师回家和学校放学等过程。
 */
public class TestEncapsulation {
    /**
     * 主方法，执行学校一天的活动模拟
     * @param args 命令行参数
     */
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
        teacher.setPhone("12345678909");
        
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
        System.out.println("\n--- A new day begins ---");
        
        // 学校开学
        school.openSchool();

        //未经登记拒绝入校
        school.reject();
        
        // 教师活动
        System.out.println("\n=== teachers actions ===");
        // 教师上班
        teacher.goToWork();
        teacher.prepare();
        
        // 学生活动
        System.out.println("\n=== students actions ===");
        // 学生上学
        student.goToSchool();
        student.introduceSelf();
        
        // 教师活动
        System.out.println("\n=== teachers actions ===");
        // 教师获取学生信息
        teacher.getInformation(student);
        
        // 教师获取授课信息
        teacher.teachingClass();
        teacher.teach();
        teacher.introduceSelf();
        
        // 学生活动
        System.out.println("\n=== students actions ===");
        // 学生上课
        student.classStart();
        
        // 教师活动
        System.out.println("\n=== teachers actions ===");
        // 教师开会
        teacher.meeting();
        
        // 学生活动
        System.out.println("\n=== students actions ===");
        // 学生下课
        student.classEnd();
        
        // 学生回家做作业
        student.goToHome();
        student.doHomework();
        student.submitHomework();
        
        // 学生获取完整信息
        student.getFullInformation();
        
        // 教师活动
        System.out.println("\n=== teachers actions ===");
        // 教师修改作业
        teacher.modifyHomework();
        
        // 教师检查学生作业状态
        teacher.checkHomeworkStatus(student);
        
        // 教师回家
        teacher.goToHome();
        
        // 学校放学
        school.closeSchool();
        
        System.out.println("\n--- A day ends ---");
    }
}