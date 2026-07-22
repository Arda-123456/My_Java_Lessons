package My_Java_Lessons.Section10.No10_3;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class IteratorTest {
    static void main(String[] args) {
        Collection<String> list = new ArrayList<>();    // 创建一个字符串类型的 ArrayList
        list.add("A");                                  // 向集合中添加元素
        list.add("B");
        list.add("C");
        list.add("D");
        list.add("E");
        list.add("F");
        list.add("G");

        Iterator<String> iterator = list.iterator();    // 创建一个迭代器
        while (iterator.hasNext()) {                    // 判断是否还有下一个元素
            String element = iterator.next();           // 获取下一个元素
            System.out.println(element);                // 输出元素
        }

    }
}
