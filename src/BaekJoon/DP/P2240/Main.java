package BaekJoon.DP.P2240;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Main {

    // 시간, 이동, 자두의 수 세개의 변수.
    // 최대 자두 개수.
    // 현재 위치와 무관하게 같은 시간에 더 적은 이동으로 더 많은 자두를 가진 값이 있으면 가지치기
    // 이동 다했으면 현재 위치에서 고정.
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int col_timePassed = Integer.parseInt(st.nextToken());
        int row_moved = Integer.parseInt(st.nextToken());
        Status[][] dp = new Status[row_moved + 1][col_timePassed + 1];
        dp[0][0] = new Status(1, 0);
        dp[1][0] = new Status(2, 0);
        for (int col = 1; col <= col_timePassed; col++) {
            int targetPosition = Integer.parseInt(br.readLine());
            for (int row = 1; row <= row_moved; row++) {
                if (dp[row - 1][col - 1] == null) { // 지금까지 이동한적이 없으면
                    dp[row][col] = dp[row][col - 1]; // 이동 안한 1초 전 기록을 가져옴
                } else if (dp[row - 1][col - 1].count > dp[row][col
                        - 1].count) { // 이동 한번 덜한 1초 전 값이 이동 한번 더한 1초 전 값보다 크면
                    int position = dp[row - 1][col - 1].position == 1 ? 2 : 1; // 위치를 바꾸고
                    int count = dp[row - 1][col - 1].count; // 1초 전 자두 개수를 가져오고
                    if (position == targetPosition) { // 받았는지 확인
                        count += 1;
                    }
                    dp[row][col] = new Status(position, count);
                } else if (dp[row - 1][col - 1].count < dp[row][col - 1].count) { // 이동한 값이 안한 값보다 크면
                    int position = dp[row][col - 1].position; // 위치 유지
                    int count = dp[row - 1][col - 1].count; // 1초 전 자두 개수를 가져오고
                    if (position == targetPosition) { // 받았는지 확인
                        count += 1;
                    }
                    dp[row][col] = new Status(position, count);
                } else { // 둘의 개수가 같으면
                    int movePosition = dp[row - 1][col - 1].position == 1 ? 2 : 1; // 위치 변경한 경우와
                    int holdPosition = dp[row][col - 1].position; // 위치 유지한 경우
                    int count = dp[row - 1][col - 1].count; // 자두 개수는 동일하고
                    if (movePosition == targetPosition) { // 위치 변경해서 받으면
                        dp[row][col] = new Status(movePosition, count + 1); // 변경한 값으로
                    } else if (holdPosition == targetPosition) { // 위치 유지해서 받으면
                        dp[row][col] = new Status(holdPosition, count + 1); // 유지한 값으로
                    }
                }
            }
        }
        for (Status[] a : dp) {
            for (Status s : a) {
                if (s == null) {
                    continue;
                }
                System.out.printf("position: %d / count: %d ", s.position, s.count);
            }
            System.out.println();
        }

        bw.flush();
    }

    private static class Status {
        int position;
        int count;

        public Status(int position, int count) {
            this.position = position;
            this.count = count;
        }
    }
}
