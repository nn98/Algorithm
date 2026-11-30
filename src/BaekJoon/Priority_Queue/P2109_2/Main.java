package BaekJoon.Priority_Queue.P2109_2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int N = Integer.parseInt(br.readLine());

        PriorityQueue<Point> dayPriorityQueue = new PriorityQueue<>((a, b) -> b.day - a.day);
        int possibleDay = 0;
        for (int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int pay = Integer.parseInt(st.nextToken());
            int day = Integer.parseInt(st.nextToken());
            dayPriorityQueue.add(new Point(pay, day));
            possibleDay = Math.max(possibleDay, day);
        }

        PriorityQueue<Integer> payPriorityQueue = new PriorityQueue<>(Comparator.reverseOrder());
        int answer = 0;
        for (; possibleDay >= 1; possibleDay--) {
            while (!dayPriorityQueue.isEmpty() && dayPriorityQueue.peek().day >= possibleDay) {
                payPriorityQueue.add(dayPriorityQueue.poll().pay);
            }
            if (!payPriorityQueue.isEmpty()) {
                answer += payPriorityQueue.poll();
            }
        }
        bw.write(answer + "");

        bw.flush();
    }

    private static class Point {
        int pay;
        int day;

        private Point(int pay, int day) {
            this.pay = pay;
            this.day = day;
        }

        @Override
        public String toString() {
            return "Point{" +
                    "pay=" + pay +
                    ", day=" + day +
                    '}';
        }
    }
}
