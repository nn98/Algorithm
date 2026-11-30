package BaekJoon.DP.P2579_7;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int n = Integer.parseInt(br.readLine());
        int[] stepScores = new int[n];
        int[][] visited = new int[n][3];
        for (int i = 0; i < n; i++) {
            stepScores[i] = Integer.parseInt(br.readLine());
        }
        dp(0, stepScores, 0, 0, visited);
        bw.write(String.valueOf(Math.max(visited[n - 1][0], visited[n - 1][1])));

        bw.flush();
    }

    private static int dp(int index, int[] stepScore, int selectCount, int scoreSum, int[][] visited) {
        if (index == stepScore.length) {
            return scoreSum;
        }
        if (scoreSum < visited[index][selectCount]) {
            return visited[index][selectCount];
        }
        if (selectCount == 2) {
            visited[index][selectCount] = dp(index + 1, stepScore, 0, scoreSum, visited);
            return visited[index][selectCount];
        }
        int selectHere = dp(index + 1, stepScore, selectCount + 1, scoreSum + stepScore[index], visited);
        int unselectHere = dp(index + 1, stepScore, 0, scoreSum, visited);
        visited[index][selectCount] = Math.max(selectHere, unselectHere);
        return visited[index][selectCount];
    }
}
