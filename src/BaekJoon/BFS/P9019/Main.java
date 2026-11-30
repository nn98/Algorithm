package BaekJoon.BFS.P9019;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int N = Integer.parseInt(br.readLine());
        for (int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int from = Integer.parseInt(st.nextToken());
            int to = Integer.parseInt(st.nextToken());
            long answer = 0;
            int[] visited = new int[10000];
            Arrays.fill(visited, Integer.MAX_VALUE);
            visited[from] = 0;
            Queue<Point> queue = new LinkedList<>();
            queue.add(new Point(from, 0, 0));
            while (!queue.isEmpty()) {
                Point start = queue.remove();
//                System.out.println(start.value + " " + start.count + " " + start.history);
                int startNumber = start.value;
                int startCount = start.count;
                long history = start.history;
                if (visited[startNumber] < startCount) {
                    continue;
                }
                if (startNumber == to) {
                    answer = history;
                }
                int nextCount = startCount + 1;
                int[] nextNumbers = calculationStart(startNumber);
                for (int nextIndex = 1; nextIndex <= 4; nextIndex++) {
                    int next = nextNumbers[nextIndex - 1];
                    if (visited[next] <= nextCount) {
                        continue;
                    }
                    visited[next] = nextCount;
                    queue.add(new Point(next, nextCount, (long) (history + Math.pow(10, startCount) * nextIndex)));
                }
            }
            printAnswer(answer, bw);
            bw.newLine();
        }

        bw.flush();
    }

    private static void printAnswer(long answer, BufferedWriter bw) throws IOException {
        for (int i = 1; i < answer; i *= 10) {
            switch ((int) (answer / i % 10)) {
                case 1:
                    bw.write("D");
                    break;
                case 2:
                    bw.write("S");
                    break;
                case 3:
                    bw.write("L");
                    break;
                case 4:
                    bw.write("R");
                    break;

            }
        }
    }

    private static int[] calculationStart(int start) {
        int D = start * 2 % 10000;
        int S = (start + 10000 - 1) % 10000;
        int L = start / 1000 + start % 1000 * 10;
        int R = start % 10 * 1000 + start / 10;
        return new int[]{D, S, L, R};
    }

    private static class Point {
        int value;
        int count;
        long history;

        public Point(int value, int count, long history) {
            this.value = value;
            this.count = count;
            this.history = history;
        }
    }
}
