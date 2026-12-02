package BaekJoon.Sorting.P64065;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        System.out.println(Arrays.toString(Solution.solution("")));
    }

    static class Solution {
        public static int[] solution(String s) {
            String parenRemoved = s.replaceAll("\\{", "").replaceAll("\\}", "");
            String[] numbers = parenRemoved.split(",");
            Set<Integer> originTuple = new HashSet<>();
            for (String number : numbers) {
                originTuple.add(Integer.parseInt(number));
            }

            return originTuple.stream()
                    .mapToInt(Integer::intValue)
                    .toArray();
        }
    }
}
