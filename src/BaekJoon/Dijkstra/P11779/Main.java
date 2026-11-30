package BaekJoon.Dijkstra.P11779;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Stack;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int cityNumber = Integer.parseInt(br.readLine());
        int busNumber = Integer.parseInt(br.readLine());
        int[][] graph = new int[cityNumber + 1][cityNumber + 1];
        int[] parent = new int[cityNumber + 1];
        for (int[] row : graph) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        for (int i = 0; i < busNumber; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int start = Integer.parseInt(st.nextToken());
            int to = Integer.parseInt(st.nextToken());
            int dist = Integer.parseInt(st.nextToken());
            graph[start][to] = Math.min(graph[start][to], dist);
        }
        StringTokenizer st = new StringTokenizer(br.readLine());
        int startCity = Integer.parseInt(st.nextToken());
        int endCity = Integer.parseInt(st.nextToken());

        PriorityQueue<Point> queue = new PriorityQueue<>((a, b) -> a.cost - b.cost);
        int[] dijkstra = new int[cityNumber + 1];
        Arrays.fill(dijkstra, Integer.MAX_VALUE);
        queue.add(new Point(startCity, 0));

        while (!queue.isEmpty()) {
            Point now = queue.poll();
            int nowCity = now.target;
            int nowCost = now.cost;
            if (dijkstra[nowCity] < nowCost) {
                continue;
            }
            dijkstra[nowCity] = nowCost;
            for (int nextCity = 1; nextCity <= cityNumber; nextCity++) {
                if (graph[nowCity][nextCity] != Integer.MAX_VALUE) {
                    int nextCost = nowCost + graph[nowCity][nextCity];
//                    System.out.println(nowCity + " " + nextCity + " " + nextCost);
                    if (dijkstra[nextCity] > nextCost) {
                        dijkstra[nextCity] = nextCost;
                        parent[nextCity] = nowCity;
                        queue.add(new Point(nextCity, nextCost));
                    }
                }
            }
        }

        int trace = parent[endCity];
        int taceCount = 1;
        Stack<Integer> history = new Stack<>();
        history.push(endCity);
        while (trace != 0) {
            history.push(trace);
            taceCount += 1;
            trace = parent[trace];
        }
//        System.out.println(Arrays.toString(dijkstra));
        System.out.println(dijkstra[endCity]);
        System.out.println(taceCount);
        while (!history.isEmpty()) {
            System.out.print(history.pop() + " ");
        }
    }

    private static class Point {
        int target;
        int cost;

        private Point(int target, int cost) {
            this.target = target;
            this.cost = cost;
        }
    }
}
