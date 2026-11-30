package BaekJoon.DP.P2579_8;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int n = Integer.parseInt(br.readLine());
        int[] stepScores = new int[n + 1];
        int[][] dp = new int[n + 1][3];
        for (int i = 1; i <= n; i++) {
            stepScores[i] = Integer.parseInt(br.readLine());
        }
        dp[1][1] = dp[1][2] = stepScores[1];
        for (int i = 2; i <= n; i++) {
            for (int[] a : dp) {
                System.out.println(Arrays.toString(a));
            }
            System.out.println();
            dp[i][0] = Math.max(dp[i - 1][1], dp[i - 1][2]);
            dp[i][1] = dp[i - 1][0] + stepScores[i];
            dp[i][2] = Math.max(dp[i - 1][1], dp[i - 2][1]) + stepScores[i];
        }
        bw.write(String.valueOf(Math.max(dp[n][1], dp[n][2])));

        bw.flush();
    }
}
