package BaekJoon.Priority_Queue.P2109;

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

        PriorityQueue<Point> priorityQueue = new PriorityQueue<>(Comparator.comparingInt((Point a) -> -a.day)
                .thenComparing(a -> -a.pay));

        for (int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int pay = Integer.parseInt(st.nextToken());
            int day = Integer.parseInt(st.nextToken());
            priorityQueue.add(new Point(pay, day));
        }

        int beforeDay = -1;
        int beforeMax = 0;
        int answer = 0;
        while (!priorityQueue.isEmpty()) {
            Point now = priorityQueue.poll();
            if (now.day != beforeDay) {
                answer += beforeMax;
                beforeDay = now.day;
                beforeMax = now.pay;
                continue;
            }
            beforeMax = Math.max(beforeMax, now.pay);
        }
        answer += beforeMax;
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
