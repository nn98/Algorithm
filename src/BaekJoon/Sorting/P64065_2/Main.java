package BaekJoon.Sorting.P64065_2;

import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        Main main = new Main();
        System.out.println(main.solution(""));
    }

    public int[] solution(String s) {
        Map<Integer, Integer> xPoints = new HashMap<>();
        Map<Integer, Integer> yPoints = new HashMap<>();
        int[][] v = new int[3][0];
        v[0] = new int[]{1, 4};
        v[1] = new int[]{3, 4};
        v[2] = new int[]{3, 10};

        for (int i = 0; i < 3; i++) {
            System.out.println(v[i][0] + " " + v[i][1]);
            xPoints.put(v[i][0], xPoints.getOrDefault(v[i][0], 0) + 1);
            yPoints.put(v[i][1], yPoints.getOrDefault(v[i][1], 0) + 1);
        }

        xPoints.forEach((key, value) -> {
            System.out.println(key + " " + value);
            if (value == 1) {
                System.out.println(key);
            }
        });
        int X = xPoints.entrySet().stream().filter((entry) -> entry.getValue() == 1).findFirst().get().getKey();

        yPoints.forEach((key, value) -> {
            System.out.println(key + " " + value);
            if (value == 1) {
                System.out.println(key);
            }
        });
        int Y = yPoints.entrySet().stream().filter((entry) -> entry.getValue() == 1).findFirst().get().getKey();

        System.out.println(X + " " + Y);

        String removeParen = s.substring(1, s.length() - 1);
        String[] splitedTuple = removeParen.split("\\},\\{");
        Map<String, Integer> elementMap = new HashMap<>();
        for (String tuple : splitedTuple) {
            String[] elements = tuple.split(",");
            for (String element : elements) {
                elementMap.put(element, elementMap.getOrDefault(element, 0));
            }
        }

        int elementCount = elementMap.size();
        int[] answer = new int[elementCount];
        elementMap.forEach((key, value) -> answer[value - elementCount] = Integer.parseInt(key));
        return answer;
    }
}
