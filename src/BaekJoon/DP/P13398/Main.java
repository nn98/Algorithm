package BaekJoon.DP.P13398;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int N = Integer.parseInt(br.readLine());
        int answer = -1001;
        int[][] numbers = new int[3][N + 1];
        Arrays.fill(numbers[1], -1001);
        Arrays.fill(numbers[2], -1001);
        numbers[1][N] = 0;
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            numbers[0][i] = Integer.parseInt(st.nextToken());
        }
        for (int i = N - 1; i >= 0; i--) {
            numbers[1][i] = Math.max(numbers[0][i], numbers[1][i + 1] + numbers[0][i]);
            numbers[2][i] = Math.max(numbers[1][i + 1], numbers[0][i] + numbers[2][i + 1]);
        }
        for (int i = 0; i < N; i++) {
            int value = Math.max(numbers[1][i], numbers[2][i]);
            answer = Math.max(value, answer);
        }

        bw.write(String.valueOf(answer));
        bw.flush();
    }
}
