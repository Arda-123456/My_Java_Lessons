package My_Java_Lessons.Section10.No10_4;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class TreeSetTest {
    static void main(String[] args) {
        Set<Integer> set = new TreeSet<>();     // 创建一个TreeSet对象（自然升序）
        set.add(10);                            // 添加元素
        set.add(-2);
        set.add(23);
        set.add(4);
        set.add(-5);

        Iterator<Integer> iterator = set.iterator();    // 创建一个Iterator对象
        System.out.println("TreeSet: ");                // 输出TreeSet
        while (iterator.hasNext()) {                    // 遍历TreeSet
            System.out.println(iterator.next()+" ");    // 输出当前元素
        }
    }
}
