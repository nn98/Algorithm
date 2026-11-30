package BaekJoon.DP.P2240_2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int col_timePassed = Integer.parseInt(st.nextToken());
        int row_moved = Integer.parseInt(st.nextToken()) + 1;
        int[][] dp = new int[row_moved + 1][col_timePassed + 1];
        int answer = 0;
        for (int col = 1; col <= col_timePassed; col++) {
            int targetPosition = Integer.parseInt(br.readLine());
            for (int row = 1; row <= row_moved; row++) {
                dp[row][col] = Math.max(dp[row - 1][col - 1], dp[row][col - 1]);
                if (row % 2 == 0 && targetPosition == 2) {
                    dp[row][col] += 1;
                }
                if (row % 2 == 1 && targetPosition == 1) {
                    dp[row][col] += 1;
                }
                answer = Math.max(answer, dp[row][col]);
            }
        }
        bw.write(String.valueOf(answer));

        bw.flush();
    }
}
