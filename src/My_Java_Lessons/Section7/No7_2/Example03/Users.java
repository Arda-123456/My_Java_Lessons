package My_Java_Lessons.Section7.No7_2.Example03;

import java.util.Objects;

/**
 * Users 类 - 演示 hashCode() 方法
 * 
 * 重点：演示 equals() 和 hashCode() 的关系
 * - equals() 相等的对象，hashCode() 必须相同
 * - hashCode() 相同的对象，equals() 不一定相同（哈希冲突）
 */
public class Users {
    String name;  // 姓名
    int id;       // ID（用于比较的关键字段）
    
    /**
     * 构造方法
     * @param name 用户名
     * @param id 用户 ID
     */
    public Users(String name, int id) {
        this.name = name;
        this.id = id;
    }
    
    /**
     * 重写 hashCode() 方法
     * 
     * 使用 Objects.hash() 方法，根据 name 和 id 计算哈希码
     * 
     * @return 哈希码值
     */
    @Override
    public int hashCode() {
        // Objects.hash() 会自动处理 null 值
        // 它会根据 name 和 id 计算一个整数
        return Objects.hash(name, id);
    }
    
    /**
     * 重写 equals() 方法
     * 
     * 比较规则：name 和 id 都相同，则认为是同一个用户
     * 
     * @param obj 要比较的对象
     * @return 如果相等返回 true，否则返回 false
     */
    @Override
    public boolean equals(Object obj) {
        // 第 1 步：快速检查
        if (this == obj) {
            return true;
        }
        
        // 第 2 步：检查 null 和类型
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        
        // 第 3 步：类型转换
        Users other = (Users) obj;
        
        // 第 4 步：比较字段
        return id == other.id && Objects.equals(name, other.name);
    }
    
    /**
     * 重写 toString() 方法
     * @return 用户的字符串表示
     */
    @Override
    public String toString() {
        return "Users{name='" + name + "', id=" + id + "}";
    }
    
    /**
     * 主方法 - 演示 hashCode() 的使用
     */
    public static void main(String[] args) {
        System.out.println("=== 演示 hashCode() 方法 ===\n");
        
        // 创建第 1 个用户
        Users user1 = new Users("张三", 1001);
        
        // 创建第 2 个用户（内容和 user1 相同）
        Users user2 = new Users("张三", 1001);
        
        // 创建第 3 个用户（指向 user1）
        Users user3 = user1;
        
        // 创建第 4 个用户（不同的用户）
        Users user4 = new Users("李四", 1002);
        
        // 打印所有用户信息
        System.out.println("user1: " + user1);
        System.out.println("user2: " + user2);
        System.out.println("user3: " + user3);
        System.out.println("user4: " + user4);
        System.out.println();
        
        // 演示 1：hashCode() 的值
        System.out.println("=== hashCode() 的值 ===");
        System.out.println("user1.hashCode() = " + user1.hashCode());
        System.out.println("user2.hashCode() = " + user2.hashCode());
        System.out.println("user3.hashCode() = " + user3.hashCode());
        System.out.println("user4.hashCode() = " + user4.hashCode());
        System.out.println();
        
        // 演示 2：比较 user1 和 user2（内容相同，不同对象）
        System.out.println("=== 比较 user1 和 user2 ===");
        System.out.println("user1 == user2: " + (user1 == user2));
        System.out.println("user1.equals(user2): " + user1.equals(user2));
        System.out.println("user1.hashCode() == user2.hashCode(): " + (user1.hashCode() == user2.hashCode()));
        System.out.println("结论：equals() 相同，hashCode() 也相同！");
        System.out.println();
        
        // 演示 3：比较 user1 和 user3（同一个对象）
        System.out.println("=== 比较 user1 和 user3 ===");
        System.out.println("user1 == user3: " + (user1 == user3));
        System.out.println("user1.equals(user3): " + user1.equals(user3));
        System.out.println("user1.hashCode() == user3.hashCode(): " + (user1.hashCode() == user3.hashCode()));
        System.out.println("结论：同一个对象，所有比较都相同！");
        System.out.println();
        
        // 演示 4：比较 user1 和 user4（不同的用户）
        System.out.println("=== 比较 user1 和 user4 ===");
        System.out.println("user1 == user4: " + (user1 == user4));
        System.out.println("user1.equals(user4): " + user1.equals(user4));
        System.out.println("user1.hashCode() == user4.hashCode(): " + (user1.hashCode() == user4.hashCode()));
        System.out.println("结论：不同的用户，所有比较都不同！");
        System.out.println();
        
        // 总结
        System.out.println("=== 重要结论 ===");
        System.out.println("1. equals() 相等的对象，hashCode() 一定相同");
        System.out.println("2. hashCode() 相同的对象，equals() 不一定相同（哈希冲突）");
        System.out.println("3. 重写 equals() 时必须重写 hashCode()");
        System.out.println();
        
        // 实际应用演示：HashSet 中的行为
        System.out.println("=== 实际应用：HashSet 中的行为 ===");
        java.util.HashSet<Users> set = new java.util.HashSet<>();
        set.add(user1);
        set.add(user2);  // 因为 equals() 和 hashCode() 都相同，不会被添加
        
        System.out.println("向 HashSet 中添加 user1 和 user2");
        System.out.println("HashSet 的大小：" + set.size());  // 输出 1
        System.out.println("HashSet 中的元素：" + set);
        System.out.println("说明：HashSet 认为 user1 和 user2 是同一个对象！");
    }
}
