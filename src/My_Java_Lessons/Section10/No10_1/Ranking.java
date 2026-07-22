package My_Java_Lessons.Section10.No10_1;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

public class Ranking {
    static void main(String[] args) {
        String[] teams = {"America", "England", "France", "Germany", "Italy",
                "Brazil", "Spain", "Portugal", "Mexico", "Japan"};

        Map<String, Integer> map = new HashMap<String, Integer>();
        for (String team : teams) {
            map.put(team, 0); // Changed from map.put(team, 0); to map.put(team, 0);
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入一个整数（1-10）：");

        try {
            int number = scanner.nextInt();
            if (number > 0 && number <= 10) {
                System.out.println("排名第" + number + "的队伍是 " + teams[number - 1]);
                scanner.close();
            } else {
                System.out.println("Input is not an integer.Please input an integer amount 1-10");
            }
        } catch (InputMismatchException e) {
            System.out.println("Input is not an integer.Please input an integer amount 1-10");
        }
    }
}
