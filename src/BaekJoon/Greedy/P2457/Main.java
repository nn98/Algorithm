package BaekJoon.Greedy.P2457;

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
        int N = Integer.parseInt(br.readLine());
        int[] blossom = new int[1232];

        for (int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int startMonth = Integer.parseInt(st.nextToken());
            int startDay = Integer.parseInt(st.nextToken());
            int endMonth = Integer.parseInt(st.nextToken());
            int endDay = Integer.parseInt(st.nextToken());
            int blossomBegin = startMonth * 100 + startDay;
            int blossomFinish = endMonth * 100 + endDay;
            blossom[blossomBegin] = Math.max(blossomFinish, blossom[blossomBegin]);
        }

        int blossomTime = 301;
        int finishTime = 1201;
        int answer = 0;
        while (blossomTime < finishTime) {
            int findBegin = blossomTime;
            int maxRange = 0;
            for (; findBegin >= 101; findBegin--) {
                maxRange = Math.max(maxRange, blossom[findBegin]);
            }
            if (maxRange == 0 || maxRange <= blossomTime) {
                answer = 0;
                break;
            }
            blossomTime = maxRange;
            answer += 1;
        }
        bw.write(answer + "");

        bw.flush();
    }
}
