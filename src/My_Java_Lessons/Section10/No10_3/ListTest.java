package My_Java_Lessons.Section10.No10_3;

import java.util.ArrayList;
import java.util.List;

public class ListTest {
    static void main(String[] args) {
        List<String> list = new ArrayList<>();  // 创建一个字符串类型的 ArrayList
        list.add("A");                          // 向集合中添加元素
        list.add("B");
        list.add("C");
        list.add("D");
        list.add("E");
        list.add("F");
        list.add("G");

        int index = (int) (Math.random() * list.size());            // 随机获取一个索引
        System.out.println("Random element: " + list.get(index));   // 输出随机元素

        list.remove(index);                                         // 删除随机元素
        System.out.println("List after removal: " + list);          // 输出删除元素后的集合
    }
}
