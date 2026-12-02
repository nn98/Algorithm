package BaekJoon.MST.P1922;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int N = Integer.parseInt(br.readLine());
        int M = Integer.parseInt(br.readLine());
        int answer = 0;

        int[] visited = new int[N + 1];
        int[] parent = new int[N + 1];
        Arrays.fill(visited, Integer.MAX_VALUE);
        for (int i = 1; i < N + 1; i++) {
            parent[i] = i;
        }

        PriorityQueue<Edge> priorityQueue = new PriorityQueue<>((a, b) -> a.weight - b.weight);

        for (int i = 0; i < M; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int left = Integer.parseInt(st.nextToken());
            int right = Integer.parseInt(st.nextToken());
            int weight = Integer.parseInt(st.nextToken());
            priorityQueue.add(new Edge(left, right, weight));
        }

        while (!priorityQueue.isEmpty()) {
//            System.out.println(Arrays.toString(visited));
            Edge now = priorityQueue.poll();
            int left = now.left;
            int right = now.right;
            int leftRoot = find(left, parent);
            int rightRoot = find(right, parent);
            if (leftRoot == rightRoot) {
                continue;
            }
            int weight = now.weight;
            if (visited[left] > weight) {
                visited[left] = weight;
            }
            if (visited[right] > weight) {
                visited[right] = weight;
            }
            parent[find(leftRoot, parent)] = find(rightRoot, parent);
            answer += weight;
        }
        bw.write(String.valueOf(answer));

        bw.flush();
    }

    private static int find(int index, int[] parent) {
        return parent[index] = parent[index] == index ? index : find(parent[index], parent);
    }

    private static class Edge {
        int left;
        int right;
        int weight;

        private Edge(int left, int right, int weight) {
            this.left = left;
            this.right = right;
            this.weight = weight;
        }
    }
}
