package My_Java_Lessons.Section10.No10_5;

import java.util.*;

public class HashMapTest {
    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();      // 创建 HashMap 集合

        map.put("key1", "value1");                      // 添加键值对
        map.put("key2", "value2");
        map.put("key3", "value3");
        map.put("key4", "value4");
        map.put("key5", "value5");

        Set<String> set = map.keySet();                 // 获取所有键的集合
        Iterator<String> iterator = set.iterator();     // 获取迭代器
        System.out.println("keySet: ");                 // 输出键的集合
        while (iterator.hasNext())                      // 遍历键的集合
            System.out.print(iterator.next() + "  ");   // 输出键
        Collection<String> collection = map.values();   // 获取所有值的集合
        iterator = collection.iterator();               // 获取迭代器
        System.out.println("values: ");                 // 输出值的集合
        while (iterator.hasNext())                      // 遍历值的集合
            System.out.print(iterator.next() + "  ");   // 输出值
    }
}
