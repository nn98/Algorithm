# 전체 문제 풀이 명세

> `python3 scripts/gen_spec.py` 로 생성됨 — 직접 수정하지 말 것.

- BOJ: **1426문제** / 2172개 풀이 파일
- Programmers: **32문제** / 53개 풀이 파일
- Coding_Test: 9회차
- 분류는 폴더(= solved.ac 태그 기준 재분류) 기준. 한 문제가 여러 폴더에 있으면 파일이 많은 쪽을 대표 분류로 두고 `기타 분류`에 표기.
- `시도` = 해당 문제의 풀이 파일 수(재풀이/실패본 포함). 날짜는 git 최초 추가/최근 수정일.
- 티어: README 표기분만 있음. 전체 티어는 `python3 scripts/fetch_tiers.py` 실행 후 재생성

## 목차

- [Simple_Implementation](#simple_implementation) (401)
- [Math](#math) (174)
- [DP](#dp) (130)
- [String](#string) (109)
- [Brute_Force](#brute_force) (64)
- [BFS](#bfs) (62)
- [Greedy](#greedy) (61)
- [Sorting](#sorting) (38)
- [BackTracking](#backtracking) (35)
- [Segment_Tree](#segment_tree) (35)
- [DFS](#dfs) (33)
- [Graph](#graph) (24)
- [Dijkstra](#dijkstra) (23)
- [Two_Pointer](#two_pointer) (23)
- [Data_Structure](#data_structure) (19)
- [Geometry](#geometry) (19)
- [Simulation](#simulation) (18)
- [Divide_Conquer](#divide_conquer) (17)
- [GCD_LCM](#gcd_lcm) (16)
- [Binary_Search](#binary_search) (14)
- [Stack](#stack) (14)
- [Hashing](#hashing) (13)
- [Prefix_Sum](#prefix_sum) (12)
- [Recursive](#recursive) (9)
- [Bitmask](#bitmask) (8)
- [Priority_Queue](#priority_queue) (8)
- [Fenwick_Tree](#fenwick_tree) (7)
- [LIS](#lis) (7)
- [Ad_Hoc](#ad_hoc) (6)
- [Topological_Sort](#topological_sort) (5)
- [LCA](#lca) (4)
- [Floyd_Warshall](#floyd_warshall) (3)
- [Tree](#tree) (3)
- [Union_Find](#union_find) (3)
- [Sweeping](#sweeping) (2)
- [ROKA](#roka) (5)
- [_Before_Tagging](#_before_tagging) (1)
- [_Contest](#_contest) (1)
- [Programmers](#programmers)
- [Coding_Test](#coding_test)

## Simple_Implementation

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1000](https://www.acmicpc.net/problem/1000) |  | java | 2 | 2020-03-02 | 2026-11-25 |  | [P1000.java](../src/BaekJoon/Simple_Implementation/P1000.java) [Q1000.java](../src/BaekJoon/Simple_Implementation/Q1000.java) |
| [1001](https://www.acmicpc.net/problem/1001) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [Q1001.java](../src/BaekJoon/Simple_Implementation/Q1001.java) |
| [1008](https://www.acmicpc.net/problem/1008) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [Q1008.java](../src/BaekJoon/Simple_Implementation/Q1008.java) |
| [1009](https://www.acmicpc.net/problem/1009) |  | java | 4 | 2019-08-19 | 2026-11-25 |  | [P1009.java](../src/BaekJoon/Simple_Implementation/P1009.java) [P1009_2.java](../src/BaekJoon/Simple_Implementation/P1009_2.java) [P1009_3.java](../src/BaekJoon/Simple_Implementation/P1009_3.java) [P1009_4.java](../src/BaekJoon/Simple_Implementation/P1009_4.java) |
| [1076](https://www.acmicpc.net/problem/1076) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [P1076.java](../src/BaekJoon/Simple_Implementation/P1076.java) |
| [1110](https://www.acmicpc.net/problem/1110) |  | java | 1 | 2019-06-24 | 2026-11-25 |  | [B1110.java](../src/BaekJoon/Simple_Implementation/B1110.java) |
| [1237](https://www.acmicpc.net/problem/1237) |  | java | 1 | 2019-07-17 | 2026-11-25 |  | [P1237.java](../src/BaekJoon/Simple_Implementation/P1237.java) |
| [1247](https://www.acmicpc.net/problem/1247) |  | java | 1 | 2022-09-03 | 2023-01-24 |  | [P1247.java](../src/BaekJoon/Simple_Implementation/P1247.java) |
| [1251](https://www.acmicpc.net/problem/1251) |  | py | 1 | 2023-05-25 | 2023-05-25 |  | [P1251.py](../src/BaekJoon/Simple_Implementation/P1251.py) |
| [1252](https://www.acmicpc.net/problem/1252) |  | java | 7 | 2019-08-19 | 2026-11-25 |  | [P1252.java](../src/BaekJoon/Simple_Implementation/P1252.java) [P1252_2.java](../src/BaekJoon/Simple_Implementation/P1252_2.java) [P1252_2_A.java](../src/BaekJoon/Simple_Implementation/P1252_2_A.java) [P1252_3.java](../src/BaekJoon/Simple_Implementation/P1252_3.java) [P1252_3_A.java](../src/BaekJoon/Simple_Implementation/P1252_3_A.java) [P1252_4.java](../src/BaekJoon/Simple_Implementation/P1252_4.java) [P1252_5.java](../src/BaekJoon/Simple_Implementation/P1252_5.java) |
| [1268](https://www.acmicpc.net/problem/1268) |  | py | 1 | 2025-06-22 | 2025-06-22 |  | [P1268.py](../src/BaekJoon/Simple_Implementation/P1268.py) |
| [1284](https://www.acmicpc.net/problem/1284) |  | java | 1 | 2022-08-27 | 2023-01-24 |  | [P1284.java](../src/BaekJoon/Simple_Implementation/P1284.java) |
| [1292](https://www.acmicpc.net/problem/1292) |  | java | 1 | 2019-09-11 | 2026-11-25 |  | [P1292.java](../src/BaekJoon/Simple_Implementation/P1292.java) |
| [1308](https://www.acmicpc.net/problem/1308) |  | py | 1 | 2025-09-06 | 2025-09-06 |  | [P1308.py](../src/BaekJoon/Simple_Implementation/P1308.py) |
| [1330](https://www.acmicpc.net/problem/1330) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [P1330.java](../src/BaekJoon/Simple_Implementation/P1330.java) |
| [1331](https://www.acmicpc.net/problem/1331) |  | py | 1 | 2023-07-02 | 2023-06-03 |  | [P1331.py](../src/BaekJoon/Simple_Implementation/P1331.py) |
| [1343](https://www.acmicpc.net/problem/1343) |  | py | 1 | 2023-05-14 | 2023-05-14 |  | [P1343.py](../src/BaekJoon/Simple_Implementation/P1343.py) |
| [1408](https://www.acmicpc.net/problem/1408) |  | java | 2 | 2019-09-18 | 2026-11-25 |  | [P1408.java](../src/BaekJoon/Simple_Implementation/P1408.java) [P1408_2.java](../src/BaekJoon/Simple_Implementation/P1408_2.java) |
| [1417](https://www.acmicpc.net/problem/1417) |  | py | 1 | 2023-05-21 | 2023-05-21 |  | [P1417.py](../src/BaekJoon/Simple_Implementation/P1417.py) |
| [1434](https://www.acmicpc.net/problem/1434) |  | java | 1 | 2020-08-09 | 2026-11-25 |  | [P1434.java](../src/BaekJoon/Simple_Implementation/P1434.java) |
| [1453](https://www.acmicpc.net/problem/1453) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [P1453.java](../src/BaekJoon/Simple_Implementation/P1453.java) |
| [1475](https://www.acmicpc.net/problem/1475) |  | java | 1 | 2019-04-29 | 2026-11-25 |  | [P1475.java](../src/BaekJoon/Simple_Implementation/P1475.java) |
| [1550](https://www.acmicpc.net/problem/1550) |  | java | 1 | 2019-08-20 | 2026-11-25 |  | [P1550.java](../src/BaekJoon/Simple_Implementation/P1550.java) |
| [1568](https://www.acmicpc.net/problem/1568) |  | java | 1 | 2019-12-07 | 2026-11-25 |  | [P1568.java](../src/BaekJoon/Simple_Implementation/P1568.java) |
| [1645](https://www.acmicpc.net/problem/1645) |  | java | 2 | 2020-10-25 | 2026-11-25 |  | [P1645.java](../src/BaekJoon/Simple_Implementation/P1645.java) [P1645_2.java](../src/BaekJoon/Simple_Implementation/P1645_2.java) |
| [1652](https://www.acmicpc.net/problem/1652) |  | py | 1 | 2023-05-10 | 2023-05-10 |  | [P1652.py](../src/BaekJoon/Simple_Implementation/P1652.py) |
| [1703](https://www.acmicpc.net/problem/1703) |  | py | 1 | 2022-10-17 | 2022-10-19 |  | [P1703.py](../src/BaekJoon/Simple_Implementation/P1703.py) |
| [1748](https://www.acmicpc.net/problem/1748) |  | java | 1 | 2019-05-28 | 2026-11-25 |  | [P1748.java](../src/BaekJoon/Simple_Implementation/P1748.java) |
| [1769](https://www.acmicpc.net/problem/1769) |  | py | 1 | 2023-05-19 | 2023-05-19 |  | [P1769.py](../src/BaekJoon/Simple_Implementation/P1769.py) |
| [1905](https://www.acmicpc.net/problem/1905) |  | java | 1 | 2022-12-22 | 2026-11-25 |  | [P1905.java](../src/BaekJoon/Simple_Implementation/P1905.java) |
| [1913](https://www.acmicpc.net/problem/1913) |  | java | 1 | 2021-11-14 | 2025-08-21 |  | [P1913.java](../src/BaekJoon/Simple_Implementation/P1913.java) |
| [1924](https://www.acmicpc.net/problem/1924) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [Q1924.java](../src/BaekJoon/Simple_Implementation/Q1924.java) |
| [2033](https://www.acmicpc.net/problem/2033) |  | java | 1 | 2019-11-15 | 2026-11-25 |  | [P2033.java](../src/BaekJoon/Simple_Implementation/P2033.java) |
| [2083](https://www.acmicpc.net/problem/2083) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [P2083.java](../src/BaekJoon/Simple_Implementation/P2083.java) |
| [2139](https://www.acmicpc.net/problem/2139) |  | java | 1 | 2020-05-07 | 2026-11-25 |  | [P2139.java](../src/BaekJoon/Simple_Implementation/P2139.java) |
| [2145](https://www.acmicpc.net/problem/2145) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [P2145.java](../src/BaekJoon/Simple_Implementation/P2145.java) |
| [2303](https://www.acmicpc.net/problem/2303) |  | py | 1 | 2023-05-29 | 2023-05-29 |  | [P2303.py](../src/BaekJoon/Simple_Implementation/P2303.py) |
| [2331](https://www.acmicpc.net/problem/2331) |  | java | 1 | 2020-06-28 | 2026-11-25 |  | [P2331.java](../src/BaekJoon/Simple_Implementation/P2331.java) |
| [2438](https://www.acmicpc.net/problem/2438) |  | java | 2 | 2019-12-13 | 2026-11-25 |  | [P2438.java](../src/BaekJoon/Simple_Implementation/P2438.java) [Q2438.java](../src/BaekJoon/Simple_Implementation/Q2438.java) |
| [2439](https://www.acmicpc.net/problem/2439) |  | java | 2 | 2019-06-24 | 2026-11-25 |  | [B2439.java](../src/BaekJoon/Simple_Implementation/B2439.java) [Q2439.java](../src/BaekJoon/Simple_Implementation/Q2439.java) |
| [2440](https://www.acmicpc.net/problem/2440) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [Q2440.java](../src/BaekJoon/Simple_Implementation/Q2440.java) |
| [2441](https://www.acmicpc.net/problem/2441) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [Q2441.java](../src/BaekJoon/Simple_Implementation/Q2441.java) |
| [2442](https://www.acmicpc.net/problem/2442) |  | java | 1 | 2019-04-29 | 2026-11-25 |  | [P2442.java](../src/BaekJoon/Simple_Implementation/P2442.java) |
| [2443](https://www.acmicpc.net/problem/2443) |  | java | 1 | 2019-04-29 | 2026-11-25 |  | [P2443.java](../src/BaekJoon/Simple_Implementation/P2443.java) |
| [2444](https://www.acmicpc.net/problem/2444) |  | java | 1 | 2019-04-29 | 2026-11-25 |  | [P2444.java](../src/BaekJoon/Simple_Implementation/P2444.java) |
| [2445](https://www.acmicpc.net/problem/2445) |  | java | 1 | 2019-04-29 | 2026-11-25 |  | [P2445.java](../src/BaekJoon/Simple_Implementation/P2445.java) |
| [2446](https://www.acmicpc.net/problem/2446) |  | java | 1 | 2019-04-29 | 2026-11-25 |  | [P2446.java](../src/BaekJoon/Simple_Implementation/P2446.java) |
| [2475](https://www.acmicpc.net/problem/2475) |  | java | 1 | 2019-09-04 | 2026-11-25 |  | [P2475.java](../src/BaekJoon/Simple_Implementation/P2475.java) |
| [2476](https://www.acmicpc.net/problem/2476) |  | java | 1 | 2020-05-05 | 2026-11-25 |  | [P2476.java](../src/BaekJoon/Simple_Implementation/P2476.java) |
| [2490](https://www.acmicpc.net/problem/2490) |  | java | 1 | 2019-09-04 | 2026-11-25 |  | [P2490.java](../src/BaekJoon/Simple_Implementation/P2490.java) |
| [2506](https://www.acmicpc.net/problem/2506) |  | java | 1 | 2019-09-04 | 2026-11-25 |  | [P2506.java](../src/BaekJoon/Simple_Implementation/P2506.java) |
| [2522](https://www.acmicpc.net/problem/2522) |  | java | 1 | 2019-09-11 | 2026-11-25 |  | [P2522.java](../src/BaekJoon/Simple_Implementation/P2522.java) |
| [2523](https://www.acmicpc.net/problem/2523) |  | java | 1 | 2019-09-11 | 2026-11-25 |  | [P2523.java](../src/BaekJoon/Simple_Implementation/P2523.java) |
| [2535](https://www.acmicpc.net/problem/2535) |  | py | 1 | 2023-05-31 | 2023-05-31 |  | [P2535.py](../src/BaekJoon/Simple_Implementation/P2535.py) |
| [2547](https://www.acmicpc.net/problem/2547) |  | java | 1 | 2022-10-11 | 2023-01-24 |  | [P2547.java](../src/BaekJoon/Simple_Implementation/P2547.java) |
| [2555](https://www.acmicpc.net/problem/2555) |  | java | 1 | 2019-07-21 | 2026-11-25 |  | [P2555.java](../src/BaekJoon/Simple_Implementation/P2555.java) |
| [2556](https://www.acmicpc.net/problem/2556) |  | java | 1 | 2019-07-21 | 2026-11-25 |  | [P2556.java](../src/BaekJoon/Simple_Implementation/P2556.java) |
| [2557](https://www.acmicpc.net/problem/2557) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [Q2557.java](../src/BaekJoon/Simple_Implementation/Q2557.java) |
| [2558](https://www.acmicpc.net/problem/2558) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [Q2558.java](../src/BaekJoon/Simple_Implementation/Q2558.java) |
| [2562](https://www.acmicpc.net/problem/2562) |  | java | 1 | 2019-09-01 | 2026-11-25 |  | [P2562.java](../src/BaekJoon/Simple_Implementation/P2562.java) |
| [2566](https://www.acmicpc.net/problem/2566) |  | java | 2 | 2019-09-01 | 2026-11-25 |  | [P2566.java](../src/BaekJoon/Simple_Implementation/P2566.java) [P2566_2.java](../src/BaekJoon/Simple_Implementation/P2566_2.java) |
| [2576](https://www.acmicpc.net/problem/2576) |  | java | 1 | 2019-09-01 | 2026-11-25 |  | [P2576.java](../src/BaekJoon/Simple_Implementation/P2576.java) |
| [2577](https://www.acmicpc.net/problem/2577) |  | java | 1 | 2019-04-29 | 2026-11-25 |  | [P2577.java](../src/BaekJoon/Simple_Implementation/P2577.java) |
| [2628](https://www.acmicpc.net/problem/2628) |  | py | 1 | 2023-05-18 | 2023-05-18 |  | [P2628.py](../src/BaekJoon/Simple_Implementation/P2628.py) |
| [2669](https://www.acmicpc.net/problem/2669) |  | py | 1 | 2023-05-09 | 2023-05-09 |  | [P2669.py](../src/BaekJoon/Simple_Implementation/P2669.py) |
| [2712](https://www.acmicpc.net/problem/2712) |  | py | 1 | 2022-10-28 | 2022-10-28 |  | [P2712.py](../src/BaekJoon/Simple_Implementation/P2712.py) |
| [2729](https://www.acmicpc.net/problem/2729) |  | java | 2 | 2019-08-23 | 2026-11-25 |  | [P2729.java](../src/BaekJoon/Simple_Implementation/P2729.java) [P2729_2.java](../src/BaekJoon/Simple_Implementation/P2729_2.java) |
| [2739](https://www.acmicpc.net/problem/2739) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [Q2739.java](../src/BaekJoon/Simple_Implementation/Q2739.java) |
| [2741](https://www.acmicpc.net/problem/2741) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [Q2741.java](../src/BaekJoon/Simple_Implementation/Q2741.java) |
| [2742](https://www.acmicpc.net/problem/2742) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [Q2742.java](../src/BaekJoon/Simple_Implementation/Q2742.java) |
| [2753](https://www.acmicpc.net/problem/2753) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [P2753.java](../src/BaekJoon/Simple_Implementation/P2753.java) |
| [2765](https://www.acmicpc.net/problem/2765) |  | py | 1 | 2022-12-24 | 2022-12-24 |  | [P2765.py](../src/BaekJoon/Simple_Implementation/P2765.py) |
| [2783](https://www.acmicpc.net/problem/2783) |  | java | 1 | 2020-01-15 | 2026-11-25 |  | [P2783.java](../src/BaekJoon/Simple_Implementation/P2783.java) |
| [2828](https://www.acmicpc.net/problem/2828) |  | py | 1 | 2023-05-23 | 2023-05-23 |  | [P2828.py](../src/BaekJoon/Simple_Implementation/P2828.py) |
| [2845](https://www.acmicpc.net/problem/2845) |  | java | 1 | 2020-01-15 | 2026-11-25 |  | [P2845.java](../src/BaekJoon/Simple_Implementation/P2845.java) |
| [2846](https://www.acmicpc.net/problem/2846) |  | java | 1 | 2021-06-15 | 2023-01-24 |  | [P2846.java](../src/BaekJoon/Simple_Implementation/P2846.java) |
| [2863](https://www.acmicpc.net/problem/2863) |  | java | 1 | 2022-09-07 | 2023-01-24 |  | [P2863.java](../src/BaekJoon/Simple_Implementation/P2863.java) |
| [2875](https://www.acmicpc.net/problem/2875) |  | java | 2 | 2020-01-28 | 2026-11-25 |  | [P2875.java](../src/BaekJoon/Simple_Implementation/P2875.java) [P2875_S.java](../src/BaekJoon/Simple_Implementation/P2875_S.java) |
| [2908](https://www.acmicpc.net/problem/2908) |  | java | 1 | 2019-04-29 | 2026-11-25 |  | [P2908.java](../src/BaekJoon/Simple_Implementation/P2908.java) |
| [2909](https://www.acmicpc.net/problem/2909) |  | java | 1 | 2019-12-07 | 2026-11-25 |  | [P2909.java](../src/BaekJoon/Simple_Implementation/P2909.java) |
| [2914](https://www.acmicpc.net/problem/2914) |  | java | 1 | 2020-01-31 | 2026-11-25 |  | [P2914.java](../src/BaekJoon/Simple_Implementation/P2914.java) |
| [2953](https://www.acmicpc.net/problem/2953) |  | java | 1 | 2019-09-18 | 2026-11-25 |  | [P2953.java](../src/BaekJoon/Simple_Implementation/P2953.java) |
| [2975](https://www.acmicpc.net/problem/2975) |  | py | 1 | 2022-12-09 | 2022-12-09 |  | [P2975.py](../src/BaekJoon/Simple_Implementation/P2975.py) |
| [2991](https://www.acmicpc.net/problem/2991) |  | java | 1 | 2022-09-27 | 2023-01-24 |  | [P2991.java](../src/BaekJoon/Simple_Implementation/P2991.java) |
| [2997](https://www.acmicpc.net/problem/2997) |  | java | 1 | 2020-03-20 | 2026-11-25 |  | [P2997.java](../src/BaekJoon/Simple_Implementation/P2997.java) |
| [3003](https://www.acmicpc.net/problem/3003) |  | java | 1 | 2020-06-02 | 2026-11-25 |  | [P3003.java](../src/BaekJoon/Simple_Implementation/P3003.java) |
| [3004](https://www.acmicpc.net/problem/3004) |  | java | 1 | 2022-08-26 | 2023-01-24 |  | [P3004.java](../src/BaekJoon/Simple_Implementation/P3004.java) |
| [3047](https://www.acmicpc.net/problem/3047) |  | java | 2 | 2020-01-19 | 2026-11-25 |  | [P3047.java](../src/BaekJoon/Simple_Implementation/P3047.java) [P3047_S.java](../src/BaekJoon/Simple_Implementation/P3047_S.java) |
| [3276](https://www.acmicpc.net/problem/3276) |  | py | 1 | 2023-04-12 | 2023-04-12 |  | [P3276.py](../src/BaekJoon/Simple_Implementation/P3276.py) |
| [3460](https://www.acmicpc.net/problem/3460) |  | java | 3 | 2020-01-23 | 2026-11-25 |  | [P3460.java](../src/BaekJoon/Simple_Implementation/P3460.java) [P3460_2.java](../src/BaekJoon/Simple_Implementation/P3460_2.java) [P3460_S.java](../src/BaekJoon/Simple_Implementation/P3460_S.java) |
| [3566](https://www.acmicpc.net/problem/3566) |  | java/py | 2 | 2022-11-25 | 2023-01-24 |  | [P3566.java](../src/BaekJoon/Simple_Implementation/P3566.java) [P3566.py](../src/BaekJoon/Simple_Implementation/P3566.py) |
| [4084](https://www.acmicpc.net/problem/4084) |  | py | 1 | 2022-11-23 | 2022-11-23 |  | [P4084.py](../src/BaekJoon/Simple_Implementation/P4084.py) |
| [4101](https://www.acmicpc.net/problem/4101) |  | java | 1 | 2019-12-07 | 2026-11-25 |  | [P4101.java](../src/BaekJoon/Simple_Implementation/P4101.java) |
| [4388](https://www.acmicpc.net/problem/4388) |  | py | 1 | 2023-01-25 | 2023-01-25 |  | [P4388.py](../src/BaekJoon/Simple_Implementation/P4388.py) |
| [4493](https://www.acmicpc.net/problem/4493) |  | java | 1 | 2020-03-21 | 2026-11-25 |  | [P4493.java](../src/BaekJoon/Simple_Implementation/P4493.java) |
| [4504](https://www.acmicpc.net/problem/4504) |  | java | 1 | 2022-08-25 | 2023-01-24 |  | [P4504.java](../src/BaekJoon/Simple_Implementation/P4504.java) |
| [4635](https://www.acmicpc.net/problem/4635) |  | py | 1 | 2023-02-12 | 2023-02-12 |  | [4635.py](../src/BaekJoon/Simple_Implementation/4635.py) |
| [4659](https://www.acmicpc.net/problem/4659) |  | py | 1 | 2023-05-27 | 2023-05-27 |  | [P4659.py](../src/BaekJoon/Simple_Implementation/P4659.py) |
| [4740](https://www.acmicpc.net/problem/4740) |  | py | 1 | 2022-10-25 | 2022-10-25 |  | [P4740.py](../src/BaekJoon/Simple_Implementation/P4740.py) |
| [4806](https://www.acmicpc.net/problem/4806) |  | java | 1 | 2022-11-25 | 2023-01-24 |  | [P4806.java](../src/BaekJoon/Simple_Implementation/P4806.java) |
| [4892](https://www.acmicpc.net/problem/4892) |  | java | 1 | 2022-09-11 | 2023-01-24 |  | [P4892.java](../src/BaekJoon/Simple_Implementation/P4892.java) |
| [5032](https://www.acmicpc.net/problem/5032) |  | java | 1 | 2019-08-26 | 2026-11-25 |  | [P5032.java](../src/BaekJoon/Simple_Implementation/P5032.java) |
| [5073](https://www.acmicpc.net/problem/5073) |  | java | 1 | 2022-09-01 | 2023-01-24 |  | [P5073.java](../src/BaekJoon/Simple_Implementation/P5073.java) |
| [5074](https://www.acmicpc.net/problem/5074) |  | py | 1 | 2023-04-30 | 2023-04-30 |  | [P5074.py](../src/BaekJoon/Simple_Implementation/P5074.py) |
| [5101](https://www.acmicpc.net/problem/5101) |  | py | 1 | 2023-03-06 | 2023-03-06 |  | [P5101.py](../src/BaekJoon/Simple_Implementation/P5101.py) |
| [5217](https://www.acmicpc.net/problem/5217) |  | java | 1 | 2022-09-13 | 2023-01-24 |  | [P5217.java](../src/BaekJoon/Simple_Implementation/P5217.java) |
| [5235](https://www.acmicpc.net/problem/5235) |  | py | 1 | 2023-04-05 | 2023-04-05 |  | [P5235.py](../src/BaekJoon/Simple_Implementation/P5235.py) |
| [5337](https://www.acmicpc.net/problem/5337) |  | java | 1 | 2019-08-21 | 2026-11-25 |  | [P5337.java](../src/BaekJoon/Simple_Implementation/P5337.java) |
| [5338](https://www.acmicpc.net/problem/5338) |  | java | 1 | 2019-08-21 | 2026-11-25 |  | [P5338.java](../src/BaekJoon/Simple_Implementation/P5338.java) |
| [5339](https://www.acmicpc.net/problem/5339) |  | java | 1 | 2019-08-21 | 2026-11-25 |  | [P5339.java](../src/BaekJoon/Simple_Implementation/P5339.java) |
| [5354](https://www.acmicpc.net/problem/5354) |  | java | 1 | 2022-08-29 | 2023-01-24 |  | [P5354.java](../src/BaekJoon/Simple_Implementation/P5354.java) |
| [5355](https://www.acmicpc.net/problem/5355) |  | java | 1 | 2020-01-08 | 2026-11-25 |  | [P5355.java](../src/BaekJoon/Simple_Implementation/P5355.java) |
| [5523](https://www.acmicpc.net/problem/5523) |  | java | 1 | 2019-08-31 | 2026-11-25 |  | [P5523.java](../src/BaekJoon/Simple_Implementation/P5523.java) |
| [5533](https://www.acmicpc.net/problem/5533) |  | java | 1 | 2019-10-26 | 2026-11-25 |  | [P5533.java](../src/BaekJoon/Simple_Implementation/P5533.java) |
| [5554](https://www.acmicpc.net/problem/5554) |  | java | 1 | 2020-01-20 | 2026-11-25 |  | [P5554.java](../src/BaekJoon/Simple_Implementation/P5554.java) |
| [5565](https://www.acmicpc.net/problem/5565) |  | java | 1 | 2019-09-08 | 2026-11-25 |  | [P5565.java](../src/BaekJoon/Simple_Implementation/P5565.java) |
| [5575](https://www.acmicpc.net/problem/5575) |  | java | 2 | 2019-09-13 | 2026-11-25 |  | [P5575.java](../src/BaekJoon/Simple_Implementation/P5575.java) [P5575_S.java](../src/BaekJoon/Simple_Implementation/P5575_S.java) |
| [5596](https://www.acmicpc.net/problem/5596) |  | java | 1 | 2020-01-15 | 2026-11-25 |  | [P5596.java](../src/BaekJoon/Simple_Implementation/P5596.java) |
| [5597](https://www.acmicpc.net/problem/5597) |  | java | 1 | 2019-09-08 | 2026-11-25 |  | [P5597.java](../src/BaekJoon/Simple_Implementation/P5597.java) |
| [5613](https://www.acmicpc.net/problem/5613) |  | java | 1 | 2022-09-20 | 2023-01-24 |  | [P5613.java](../src/BaekJoon/Simple_Implementation/P5613.java) |
| [5622](https://www.acmicpc.net/problem/5622) |  | java | 1 | 2019-04-29 | 2026-11-25 |  | [P5622.java](../src/BaekJoon/Simple_Implementation/P5622.java) |
| [5635](https://www.acmicpc.net/problem/5635) |  | py | 1 | 2023-05-12 | 2023-05-12 |  | [P5635.py](../src/BaekJoon/Simple_Implementation/P5635.py) |
| [5666](https://www.acmicpc.net/problem/5666) |  | java | 1 | 2022-12-11 | 2023-01-24 |  | [P5666.java](../src/BaekJoon/Simple_Implementation/P5666.java) |
| [5691](https://www.acmicpc.net/problem/5691) |  | py | 1 | 2022-11-01 | 2022-11-01 |  | [P5691.py](../src/BaekJoon/Simple_Implementation/P5691.py) |
| [5692](https://www.acmicpc.net/problem/5692) |  | py | 1 | 2023-01-15 | 2023-01-15 |  | [P5692.py](../src/BaekJoon/Simple_Implementation/P5692.py) |
| [5724](https://www.acmicpc.net/problem/5724) |  | py | 1 | 2022-09-30 | 2022-09-30 |  | [P5724.py](../src/BaekJoon/Simple_Implementation/P5724.py) |
| [5751](https://www.acmicpc.net/problem/5751) |  | py | 1 | 2023-03-27 | 2023-03-27 |  | [P5751.py](../src/BaekJoon/Simple_Implementation/P5751.py) |
| [6131](https://www.acmicpc.net/problem/6131) |  | java | 1 | 2022-09-25 | 2023-01-24 |  | [P6131.java](../src/BaekJoon/Simple_Implementation/P6131.java) |
| [6321](https://www.acmicpc.net/problem/6321) |  | java | 1 | 2022-09-14 | 2023-01-24 |  | [P6321.java](../src/BaekJoon/Simple_Implementation/P6321.java) |
| [6322](https://www.acmicpc.net/problem/6322) |  | java | 1 | 2022-11-10 | 2023-01-24 |  | [P6322.java](../src/BaekJoon/Simple_Implementation/P6322.java) |
| [6378](https://www.acmicpc.net/problem/6378) |  | java | 1 | 2022-09-10 | 2023-01-24 |  | [P6378.java](../src/BaekJoon/Simple_Implementation/P6378.java) |
| [6778](https://www.acmicpc.net/problem/6778) |  | java | 1 | 2022-08-09 | 2023-01-24 |  | [P6778.java](../src/BaekJoon/Simple_Implementation/P6778.java) |
| [7287](https://www.acmicpc.net/problem/7287) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [Q7287.java](../src/BaekJoon/Simple_Implementation/Q7287.java) |
| [7572](https://www.acmicpc.net/problem/7572) |  | java | 1 | 2020-01-15 | 2026-11-25 |  | [P7572.java](../src/BaekJoon/Simple_Implementation/P7572.java) |
| [7581](https://www.acmicpc.net/problem/7581) |  | py | 1 | 2023-04-29 | 2023-04-29 |  | [P7581.py](../src/BaekJoon/Simple_Implementation/P7581.py) |
| [8320](https://www.acmicpc.net/problem/8320) |  | java | 2 | 2020-01-18 | 2026-11-25 |  | [P8320.java](../src/BaekJoon/Simple_Implementation/P8320.java) [P8320_S.java](../src/BaekJoon/Simple_Implementation/P8320_S.java) |
| [8371](https://www.acmicpc.net/problem/8371) |  | py | 1 | 2023-04-20 | 2023-04-20 |  | [P8371.py](../src/BaekJoon/Simple_Implementation/P8371.py) |
| [8393](https://www.acmicpc.net/problem/8393) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [Q8393.java](../src/BaekJoon/Simple_Implementation/Q8393.java) |
| [8741](https://www.acmicpc.net/problem/8741) |  | java | 2 | 2019-09-08 | 2026-11-25 |  | [P8741.java](../src/BaekJoon/Simple_Implementation/P8741.java) [P8741_2.java](../src/BaekJoon/Simple_Implementation/P8741_2.java) |
| [8932](https://www.acmicpc.net/problem/8932) |  | py | 1 | 2022-12-28 | 2022-12-28 |  | [P8932.py](../src/BaekJoon/Simple_Implementation/P8932.py) |
| [8979](https://www.acmicpc.net/problem/8979) |  | py | 1 | 2023-05-08 | 2023-05-08 |  | [P8979.py](../src/BaekJoon/Simple_Implementation/P8979.py) |
| [9063](https://www.acmicpc.net/problem/9063) |  | java | 1 | 2023-03-14 | 2023-04-18 |  | [P9063.java](../src/BaekJoon/Simple_Implementation/P9063.java) |
| [9070](https://www.acmicpc.net/problem/9070) |  | py | 1 | 2022-11-25 | 2022-11-25 |  | [P9070.py](../src/BaekJoon/Simple_Implementation/P9070.py) |
| [9085](https://www.acmicpc.net/problem/9085) |  | java | 1 | 2020-01-08 | 2026-11-25 |  | [P9085.java](../src/BaekJoon/Simple_Implementation/P9085.java) |
| [9286](https://www.acmicpc.net/problem/9286) |  | py | 1 | 2023-05-03 | 2023-05-03 |  | [P9286.py](../src/BaekJoon/Simple_Implementation/P9286.py) |
| [9288](https://www.acmicpc.net/problem/9288) |  | py | 1 | 2023-04-15 | 2023-04-15 |  | [P9288.py](../src/BaekJoon/Simple_Implementation/P9288.py) |
| [9295](https://www.acmicpc.net/problem/9295) |  | java | 1 | 2020-01-23 | 2026-11-25 |  | [P9295.java](../src/BaekJoon/Simple_Implementation/P9295.java) |
| [9316](https://www.acmicpc.net/problem/9316) |  | java | 1 | 2019-09-08 | 2026-11-25 |  | [P9316.java](../src/BaekJoon/Simple_Implementation/P9316.java) |
| [9328](https://www.acmicpc.net/problem/9328) |  | py | 1 | 2023-06-18 | 2023-06-18 |  | [P9328.py](../src/BaekJoon/Simple_Implementation/P9328.py) |
| [9366](https://www.acmicpc.net/problem/9366) |  | py | 1 | 2022-10-27 | 2022-10-28 |  | [P9366.py](../src/BaekJoon/Simple_Implementation/P9366.py) |
| [9493](https://www.acmicpc.net/problem/9493) |  | py | 1 | 2023-03-16 | 2023-03-16 |  | [P9493.py](../src/BaekJoon/Simple_Implementation/P9493.py) |
| [9498](https://www.acmicpc.net/problem/9498) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [Q9498.java](../src/BaekJoon/Simple_Implementation/Q9498.java) |
| [9501](https://www.acmicpc.net/problem/9501) |  | java | 1 | 2022-10-04 | 2023-01-24 |  | [P9501.java](../src/BaekJoon/Simple_Implementation/P9501.java) |
| [9517](https://www.acmicpc.net/problem/9517) |  | java | 1 | 2022-09-16 | 2023-01-24 |  | [P9517.java](../src/BaekJoon/Simple_Implementation/P9517.java) |
| [9550](https://www.acmicpc.net/problem/9550) |  | java | 1 | 2022-09-08 | 2023-01-24 |  | [P9550.java](../src/BaekJoon/Simple_Implementation/P9550.java) |
| [9610](https://www.acmicpc.net/problem/9610) |  | java | 1 | 2020-05-05 | 2026-11-25 |  | [P9610.java](../src/BaekJoon/Simple_Implementation/P9610.java) |
| [9653](https://www.acmicpc.net/problem/9653) |  | java | 1 | 2019-08-20 | 2026-11-25 |  | [P9653.java](../src/BaekJoon/Simple_Implementation/P9653.java) |
| [9654](https://www.acmicpc.net/problem/9654) |  | java | 1 | 2019-08-20 | 2026-11-25 |  | [P9654.java](../src/BaekJoon/Simple_Implementation/P9654.java) |
| [9699](https://www.acmicpc.net/problem/9699) |  | py | 1 | 2023-04-27 | 2023-04-27 |  | [P9699.py](../src/BaekJoon/Simple_Implementation/P9699.py) |
| [9950](https://www.acmicpc.net/problem/9950) |  | py | 1 | 2023-03-25 | 2023-03-25 |  | [P9950.py](../src/BaekJoon/Simple_Implementation/P9950.py) |
| [9999](https://www.acmicpc.net/problem/9999) |  | java | 1 | 2019-07-21 | 2026-11-25 |  | [P9999.java](../src/BaekJoon/Simple_Implementation/P9999.java) |
| [10093](https://www.acmicpc.net/problem/10093) |  | java | 1 | 2019-09-08 | 2026-11-25 |  | [P10093.java](../src/BaekJoon/Simple_Implementation/P10093.java) |
| [10103](https://www.acmicpc.net/problem/10103) |  | java | 1 | 2022-08-24 | 2023-01-24 |  | [P10103.java](../src/BaekJoon/Simple_Implementation/P10103.java) |
| [10170](https://www.acmicpc.net/problem/10170) |  | java | 1 | 2019-07-21 | 2026-11-25 |  | [P10170.java](../src/BaekJoon/Simple_Implementation/P10170.java) |
| [10171](https://www.acmicpc.net/problem/10171) |  | java | 1 | 2019-07-20 | 2026-11-25 |  | [P10171.java](../src/BaekJoon/Simple_Implementation/P10171.java) |
| [10172](https://www.acmicpc.net/problem/10172) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [Q10172.java](../src/BaekJoon/Simple_Implementation/Q10172.java) |
| [10179](https://www.acmicpc.net/problem/10179) |  | java | 1 | 2019-09-23 | 2026-11-25 |  | [P10179.java](../src/BaekJoon/Simple_Implementation/P10179.java) |
| [10180](https://www.acmicpc.net/problem/10180) |  | py | 1 | 2023-03-23 | 2023-03-23 |  | [P10180.py](../src/BaekJoon/Simple_Implementation/P10180.py) |
| [10205](https://www.acmicpc.net/problem/10205) |  | py | 1 | 2022-12-27 | 2022-12-27 |  | [P10205.py](../src/BaekJoon/Simple_Implementation/P10205.py) |
| [10212](https://www.acmicpc.net/problem/10212) |  | java/py | 2 | 2020-02-01 | 2026-11-25 |  | [P10212.java](../src/BaekJoon/Simple_Implementation/P10212.java) [P10212.py](../src/BaekJoon/Simple_Implementation/P10212.py) |
| [10214](https://www.acmicpc.net/problem/10214) |  | java | 1 | 2020-01-23 | 2026-11-25 |  | [P10214.java](../src/BaekJoon/Simple_Implementation/P10214.java) |
| [10250](https://www.acmicpc.net/problem/10250) |  | java | 1 | 2019-04-29 | 2026-11-25 |  | [P10250.java](../src/BaekJoon/Simple_Implementation/P10250.java) |
| [10395](https://www.acmicpc.net/problem/10395) |  | py | 1 | 2023-04-03 | 2023-04-03 |  | [P10395.py](../src/BaekJoon/Simple_Implementation/P10395.py) |
| [10406](https://www.acmicpc.net/problem/10406) |  | py | 1 | 2023-04-02 | 2023-04-02 |  | [P10406.py](../src/BaekJoon/Simple_Implementation/P10406.py) |
| [10409](https://www.acmicpc.net/problem/10409) |  | java | 1 | 2019-10-25 | 2026-11-25 |  | [P10409.java](../src/BaekJoon/Simple_Implementation/P10409.java) |
| [10419](https://www.acmicpc.net/problem/10419) |  | java | 1 | 2022-09-23 | 2023-01-24 |  | [P10419.java](../src/BaekJoon/Simple_Implementation/P10419.java) |
| [10430](https://www.acmicpc.net/problem/10430) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [Q10430.java](../src/BaekJoon/Simple_Implementation/Q10430.java) |
| [10474](https://www.acmicpc.net/problem/10474) |  | java | 1 | 2022-09-12 | 2023-01-24 |  | [P10474.java](../src/BaekJoon/Simple_Implementation/P10474.java) |
| [10599](https://www.acmicpc.net/problem/10599) |  | java | 1 | 2022-10-13 | 2023-01-24 |  | [P10599.java](../src/BaekJoon/Simple_Implementation/P10599.java) |
| [10698](https://www.acmicpc.net/problem/10698) |  | py | 1 | 2023-01-12 | 2023-01-12 |  | [P10698.py](../src/BaekJoon/Simple_Implementation/P10698.py) |
| [10699](https://www.acmicpc.net/problem/10699) |  | java | 2 | 2019-07-20 | 2026-11-25 |  | [P10699.java](../src/BaekJoon/Simple_Implementation/P10699.java) [P10699_2.java](../src/BaekJoon/Simple_Implementation/P10699_2.java) |
| [10709](https://www.acmicpc.net/problem/10709) |  | py | 1 | 2023-05-29 | 2023-05-29 |  | [P10709.py](../src/BaekJoon/Simple_Implementation/P10709.py) |
| [10718](https://www.acmicpc.net/problem/10718) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [Q10718.java](../src/BaekJoon/Simple_Implementation/Q10718.java) |
| [10768](https://www.acmicpc.net/problem/10768) |  | java | 1 | 2020-01-01 | 2026-11-25 |  | [P10768.java](../src/BaekJoon/Simple_Implementation/P10768.java) |
| [10797](https://www.acmicpc.net/problem/10797) |  | java | 1 | 2020-01-07 | 2026-11-25 |  | [P10797.java](../src/BaekJoon/Simple_Implementation/P10797.java) |
| [10807](https://www.acmicpc.net/problem/10807) |  | java | 1 | 2020-05-10 | 2026-11-25 |  | [P10807.java](../src/BaekJoon/Simple_Implementation/P10807.java) |
| [10810](https://www.acmicpc.net/problem/10810) |  | py | 1 | 2025-05-26 | 2025-05-26 |  | [P10810.py](../src/BaekJoon/Simple_Implementation/P10810.py) |
| [10811](https://www.acmicpc.net/problem/10811) |  | py | 1 | 2025-06-18 | 2025-06-18 |  | [P10811.py](../src/BaekJoon/Simple_Implementation/P10811.py) |
| [10813](https://www.acmicpc.net/problem/10813) |  | py | 1 | 2025-06-17 | 2025-06-17 |  | [P10813.py](../src/BaekJoon/Simple_Implementation/P10813.py) |
| [10818](https://www.acmicpc.net/problem/10818) |  | java | 1 | 2019-09-24 | 2026-11-25 |  | [P10818.java](../src/BaekJoon/Simple_Implementation/P10818.java) |
| [10865](https://www.acmicpc.net/problem/10865) |  | py | 1 | 2022-12-15 | 2022-12-15 |  | [P10865.py](../src/BaekJoon/Simple_Implementation/P10865.py) |
| [10869](https://www.acmicpc.net/problem/10869) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [Q10869.java](../src/BaekJoon/Simple_Implementation/Q10869.java) |
| [10870](https://www.acmicpc.net/problem/10870) |  | java | 1 | 2019-05-19 | 2026-11-25 |  | [P10870.java](../src/BaekJoon/Simple_Implementation/P10870.java) |
| [10871](https://www.acmicpc.net/problem/10871) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [Q10871.java](../src/BaekJoon/Simple_Implementation/Q10871.java) |
| [10872](https://www.acmicpc.net/problem/10872) |  | java | 1 | 2019-05-19 | 2026-11-25 |  | [P10872.java](../src/BaekJoon/Simple_Implementation/P10872.java) |
| [10886](https://www.acmicpc.net/problem/10886) |  | java | 2 | 2019-08-27 | 2026-11-25 |  | [P10886.java](../src/BaekJoon/Simple_Implementation/P10886.java) [P10886_2.java](../src/BaekJoon/Simple_Implementation/P10886_2.java) |
| [10926](https://www.acmicpc.net/problem/10926) |  | java | 1 | 2019-07-20 | 2026-11-25 |  | [P10926.java](../src/BaekJoon/Simple_Implementation/P10926.java) |
| [10950](https://www.acmicpc.net/problem/10950) |  | java | 1 | 2019-05-07 | 2026-11-25 |  | [P10950.java](../src/BaekJoon/Simple_Implementation/P10950.java) |
| [10951](https://www.acmicpc.net/problem/10951) |  | java | 1 | 2019-05-07 | 2026-11-25 |  | [P10951.java](../src/BaekJoon/Simple_Implementation/P10951.java) |
| [10952](https://www.acmicpc.net/problem/10952) |  | java | 1 | 2019-05-07 | 2026-11-25 |  | [P10952.java](../src/BaekJoon/Simple_Implementation/P10952.java) |
| [10984](https://www.acmicpc.net/problem/10984) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [P10984.java](../src/BaekJoon/Simple_Implementation/P10984.java) |
| [10990](https://www.acmicpc.net/problem/10990) |  | java | 1 | 2019-08-27 | 2026-11-25 |  | [P10990.java](../src/BaekJoon/Simple_Implementation/P10990.java) |
| [10991](https://www.acmicpc.net/problem/10991) |  | java | 1 | 2019-08-31 | 2026-11-25 |  | [P10991.java](../src/BaekJoon/Simple_Implementation/P10991.java) |
| [10992](https://www.acmicpc.net/problem/10992) |  | java | 1 | 2019-08-31 | 2026-11-25 |  | [P10992.java](../src/BaekJoon/Simple_Implementation/P10992.java) |
| [10995](https://www.acmicpc.net/problem/10995) |  | java | 1 | 2019-08-26 | 2026-11-25 |  | [P10995.java](../src/BaekJoon/Simple_Implementation/P10995.java) |
| [10996](https://www.acmicpc.net/problem/10996) |  | java | 1 | 2019-08-26 | 2026-11-25 |  | [P10996.java](../src/BaekJoon/Simple_Implementation/P10996.java) |
| [10998](https://www.acmicpc.net/problem/10998) |  | java | 2 | 2022-05-23 | 2026-11-25 |  | [P10998.java](../src/BaekJoon/Simple_Implementation/P10998.java) [Q10998.java](../src/BaekJoon/Simple_Implementation/Q10998.java) |
| [11005](https://www.acmicpc.net/problem/11005) |  | java | 1 | 2020-01-14 | 2026-11-25 |  | [P11005.java](../src/BaekJoon/Simple_Implementation/P11005.java) |
| [11006](https://www.acmicpc.net/problem/11006) |  | java | 1 | 2022-08-28 | 2023-01-24 |  | [P11006.java](../src/BaekJoon/Simple_Implementation/P11006.java) |
| [11021](https://www.acmicpc.net/problem/11021) |  | java | 1 | 2019-05-07 | 2026-11-25 |  | [P11021.java](../src/BaekJoon/Simple_Implementation/P11021.java) |
| [11022](https://www.acmicpc.net/problem/11022) |  | java | 1 | 2019-05-07 | 2026-11-25 |  | [P11022.java](../src/BaekJoon/Simple_Implementation/P11022.java) |
| [11023](https://www.acmicpc.net/problem/11023) |  | java | 1 | 2019-12-13 | 2026-11-25 |  | [P11023.java](../src/BaekJoon/Simple_Implementation/P11023.java) |
| [11104](https://www.acmicpc.net/problem/11104) |  | java | 1 | 2019-08-27 | 2026-11-25 |  | [P11104.java](../src/BaekJoon/Simple_Implementation/P11104.java) |
| [11109](https://www.acmicpc.net/problem/11109) |  | py | 1 | 2022-11-18 | 2022-11-18 |  | [P11109.py](../src/BaekJoon/Simple_Implementation/P11109.py) |
| [11134](https://www.acmicpc.net/problem/11134) |  | java | 1 | 2022-10-01 | 2023-01-24 |  | [P11134.java](../src/BaekJoon/Simple_Implementation/P11134.java) |
| [11282](https://www.acmicpc.net/problem/11282) |  | java | 1 | 2022-08-04 | 2023-01-24 |  | [P11282.java](../src/BaekJoon/Simple_Implementation/P11282.java) |
| [11283](https://www.acmicpc.net/problem/11283) |  | java | 1 | 2021-01-14 | 2023-01-24 |  | [P11283.java](../src/BaekJoon/Simple_Implementation/P11283.java) |
| [11312](https://www.acmicpc.net/problem/11312) |  | py | 1 | 2023-01-02 | 2023-01-02 |  | [P11312.py](../src/BaekJoon/Simple_Implementation/P11312.py) |
| [11367](https://www.acmicpc.net/problem/11367) |  | py | 1 | 2022-11-21 | 2022-11-21 |  | [P11367.py](../src/BaekJoon/Simple_Implementation/P11367.py) |
| [11382](https://www.acmicpc.net/problem/11382) |  | java | 1 | 2020-03-22 | 2026-11-25 |  | [P11382.java](../src/BaekJoon/Simple_Implementation/P11382.java) |
| [11466](https://www.acmicpc.net/problem/11466) |  | py | 1 | 2023-02-08 | 2023-02-08 |  | [P11466.py](../src/BaekJoon/Simple_Implementation/P11466.py) |
| [11506](https://www.acmicpc.net/problem/11506) |  | java | 1 | 2019-07-19 | 2026-11-25 |  | [P11506.java](../src/BaekJoon/Simple_Implementation/P11506.java) |
| [11522](https://www.acmicpc.net/problem/11522) |  | py | 1 | 2023-04-23 | 2023-04-23 |  | [P11522.py](../src/BaekJoon/Simple_Implementation/P11522.py) |
| [11549](https://www.acmicpc.net/problem/11549) |  | java | 1 | 2019-08-27 | 2026-11-25 |  | [P11549.java](../src/BaekJoon/Simple_Implementation/P11549.java) |
| [11576](https://www.acmicpc.net/problem/11576) |  | py | 1 | 2023-05-16 | 2023-05-16 |  | [P11576.py](../src/BaekJoon/Simple_Implementation/P11576.py) |
| [11648](https://www.acmicpc.net/problem/11648) |  | java | 2 | 2019-08-27 | 2026-11-25 |  | [P11648.java](../src/BaekJoon/Simple_Implementation/P11648.java) [P11648_A.java](../src/BaekJoon/Simple_Implementation/P11648_A.java) |
| [11654](https://www.acmicpc.net/problem/11654) |  | java | 1 | 2019-04-29 | 2026-11-25 |  | [P11654.java](../src/BaekJoon/Simple_Implementation/P11654.java) |
| [11723](https://www.acmicpc.net/problem/11723) |  | py | 1 | 2023-05-04 | 2023-05-04 |  | [P11723.py](../src/BaekJoon/Simple_Implementation/P11723.py) |
| [11772](https://www.acmicpc.net/problem/11772) |  | py | 1 | 2022-12-21 | 2022-12-21 |  | [P11772.py](../src/BaekJoon/Simple_Implementation/P11772.py) |
| [11800](https://www.acmicpc.net/problem/11800) |  | py | 1 | 2023-01-11 | 2023-01-11 |  | [P11800.py](../src/BaekJoon/Simple_Implementation/P11800.py) |
| [11908](https://www.acmicpc.net/problem/11908) |  | py | 1 | 2023-03-21 | 2023-03-21 |  | [P11908.py](../src/BaekJoon/Simple_Implementation/P11908.py) |
| [11942](https://www.acmicpc.net/problem/11942) |  | java | 2 | 2019-08-27 | 2026-11-25 |  | [P11942.java](../src/BaekJoon/Simple_Implementation/P11942.java) [P11942_A.java](../src/BaekJoon/Simple_Implementation/P11942_A.java) |
| [11943](https://www.acmicpc.net/problem/11943) |  | java | 2 | 2019-08-27 | 2026-11-25 |  | [P11943.java](../src/BaekJoon/Simple_Implementation/P11943.java) [P11943_A.java](../src/BaekJoon/Simple_Implementation/P11943_A.java) |
| [11970](https://www.acmicpc.net/problem/11970) |  | java | 1 | 2022-11-13 | 2023-01-24 |  | [P11970.java](../src/BaekJoon/Simple_Implementation/P11970.java) |
| [12096](https://www.acmicpc.net/problem/12096) |  | java | 1 | 2019-07-19 | 2026-11-25 |  | [P12096.java](../src/BaekJoon/Simple_Implementation/P12096.java) |
| [12756](https://www.acmicpc.net/problem/12756) |  | java | 1 | 2022-10-07 | 2023-01-24 |  | [P12756.java](../src/BaekJoon/Simple_Implementation/P12756.java) |
| [12790](https://www.acmicpc.net/problem/12790) |  | java | 1 | 2020-01-31 | 2026-11-25 |  | [P12790.java](../src/BaekJoon/Simple_Implementation/P12790.java) |
| [12791](https://www.acmicpc.net/problem/12791) |  | java | 1 | 2019-10-25 | 2026-11-25 |  | [P12791.java](../src/BaekJoon/Simple_Implementation/P12791.java) |
| [12836](https://www.acmicpc.net/problem/12836) |  | java | 1 | 2022-06-29 | 2026-11-25 |  | [P12836.java](../src/BaekJoon/Simple_Implementation/P12836.java) |
| [12840](https://www.acmicpc.net/problem/12840) |  | py | 1 | 2023-01-03 | 2023-01-03 |  | [P12840.py](../src/BaekJoon/Simple_Implementation/P12840.py) |
| [13015](https://www.acmicpc.net/problem/13015) |  | java | 2 | 2019-10-06 | 2026-11-25 |  | [P13015.java](../src/BaekJoon/Simple_Implementation/P13015.java) [P13015_S.java](../src/BaekJoon/Simple_Implementation/P13015_S.java) |
| [13073](https://www.acmicpc.net/problem/13073) |  | py | 1 | 2023-04-06 | 2023-04-06 |  | [P13073.py](../src/BaekJoon/Simple_Implementation/P13073.py) |
| [13118](https://www.acmicpc.net/problem/13118) |  | java | 1 | 2022-09-02 | 2023-01-24 |  | [P13118.java](../src/BaekJoon/Simple_Implementation/P13118.java) |
| [13129](https://www.acmicpc.net/problem/13129) |  | py | 1 | 2023-04-14 | 2023-04-14 |  | [P13129.py](../src/BaekJoon/Simple_Implementation/P13129.py) |
| [13223](https://www.acmicpc.net/problem/13223) |  | py | 1 | 2023-04-07 | 2023-04-07 |  | [P13223.py](../src/BaekJoon/Simple_Implementation/P13223.py) |
| [13236](https://www.acmicpc.net/problem/13236) |  | py | 1 | 2023-02-03 | 2023-02-03 |  | [P13236.py](../src/BaekJoon/Simple_Implementation/P13236.py) |
| [13240](https://www.acmicpc.net/problem/13240) |  | py | 1 | 2023-03-11 | 2023-03-11 |  | [P13240.py](../src/BaekJoon/Simple_Implementation/P13240.py) |
| [13416](https://www.acmicpc.net/problem/13416) |  | py | 1 | 2022-10-18 | 2022-10-18 |  | [P13416.py](../src/BaekJoon/Simple_Implementation/P13416.py) |
| [13459](https://www.acmicpc.net/problem/13459) |  | py | 1 | 2023-06-22 | 2023-06-22 |  | [P13459.py](../src/BaekJoon/Simple_Implementation/P13459.py) |
| [13460](https://www.acmicpc.net/problem/13460) |  | py | 1 | 2023-06-08 | 2023-06-08 |  | [P13460.py](../src/BaekJoon/Simple_Implementation/P13460.py) |
| [13484](https://www.acmicpc.net/problem/13484) |  | py | 1 | 2023-03-22 | 2023-03-22 |  | [P13484.py](../src/BaekJoon/Simple_Implementation/P13484.py) |
| [13610](https://www.acmicpc.net/problem/13610) |  | py | 1 | 2023-02-13 | 2023-02-13 |  | [P13610.py](../src/BaekJoon/Simple_Implementation/P13610.py) |
| [13698](https://www.acmicpc.net/problem/13698) |  | java | 1 | 2022-10-16 | 2023-01-24 |  | [P13698.java](../src/BaekJoon/Simple_Implementation/P13698.java) |
| [13752](https://www.acmicpc.net/problem/13752) |  | java | 2 | 2019-08-27 | 2026-11-25 |  | [P13752.java](../src/BaekJoon/Simple_Implementation/P13752.java) [P13752_A.java](../src/BaekJoon/Simple_Implementation/P13752_A.java) |
| [13866](https://www.acmicpc.net/problem/13866) |  | java | 1 | 2022-07-17 | 2023-01-24 |  | [P13866.java](../src/BaekJoon/Simple_Implementation/P13866.java) |
| [13985](https://www.acmicpc.net/problem/13985) |  | java | 1 | 2022-08-10 | 2023-01-24 |  | [P13985.java](../src/BaekJoon/Simple_Implementation/P13985.java) |
| [14173](https://www.acmicpc.net/problem/14173) |  | java | 1 | 2022-08-19 | 2023-01-24 |  | [P14173.java](../src/BaekJoon/Simple_Implementation/P14173.java) |
| [14182](https://www.acmicpc.net/problem/14182) |  | py | 1 | 2023-03-31 | 2023-03-31 |  | [P14182.py](../src/BaekJoon/Simple_Implementation/P14182.py) |
| [14406](https://www.acmicpc.net/problem/14406) |  | java | 1 | 2019-07-17 | 2026-11-25 |  | [P14406.java](../src/BaekJoon/Simple_Implementation/P14406.java) |
| [14443](https://www.acmicpc.net/problem/14443) |  | java | 1 | 2019-07-17 | 2026-11-25 |  | [P14443.java](../src/BaekJoon/Simple_Implementation/P14443.java) |
| [14491](https://www.acmicpc.net/problem/14491) |  | java | 1 | 2020-03-25 | 2026-11-25 |  | [P14491.java](../src/BaekJoon/Simple_Implementation/P14491.java) |
| [14541](https://www.acmicpc.net/problem/14541) |  | py | 1 | 2023-04-08 | 2023-04-08 |  | [P14541.py](../src/BaekJoon/Simple_Implementation/P14541.py) |
| [14568](https://www.acmicpc.net/problem/14568) |  | py | 1 | 2022-10-20 | 2022-10-20 |  | [P14568.py](../src/BaekJoon/Simple_Implementation/P14568.py) |
| [14581](https://www.acmicpc.net/problem/14581) |  | java | 1 | 2020-01-01 | 2026-11-25 |  | [P14581.java](../src/BaekJoon/Simple_Implementation/P14581.java) |
| [14582](https://www.acmicpc.net/problem/14582) |  | py | 1 | 2023-06-05 | 2023-06-05 |  | [P14582.py](../src/BaekJoon/Simple_Implementation/P14582.py) |
| [14592](https://www.acmicpc.net/problem/14592) |  | py | 1 | 2022-12-30 | 2022-12-30 |  | [P14592.py](../src/BaekJoon/Simple_Implementation/P14592.py) |
| [14652](https://www.acmicpc.net/problem/14652) |  | java | 1 | 2021-01-13 | 2023-01-24 |  | [P14652.java](../src/BaekJoon/Simple_Implementation/P14652.java) |
| [14682](https://www.acmicpc.net/problem/14682) |  | py | 1 | 2023-02-07 | 2023-02-07 |  | [P14682.py](../src/BaekJoon/Simple_Implementation/P14682.py) |
| [14720](https://www.acmicpc.net/problem/14720) |  | java | 1 | 2022-08-31 | 2023-01-24 |  | [P14720.java](../src/BaekJoon/Simple_Implementation/P14720.java) |
| [14761](https://www.acmicpc.net/problem/14761) |  | py | 1 | 2023-02-20 | 2023-02-20 |  | [P14761.py](../src/BaekJoon/Simple_Implementation/P14761.py) |
| [14913](https://www.acmicpc.net/problem/14913) |  | java | 1 | 2022-12-19 | 2023-01-24 |  | [P14913.java](../src/BaekJoon/Simple_Implementation/P14913.java) |
| [14918](https://www.acmicpc.net/problem/14918) |  | java | 1 | 2020-01-10 | 2026-11-25 |  | [P14918.java](../src/BaekJoon/Simple_Implementation/P14918.java) |
| [14920](https://www.acmicpc.net/problem/14920) |  | java | 1 | 2022-09-18 | 2023-01-24 |  | [P14920.java](../src/BaekJoon/Simple_Implementation/P14920.java) |
| [15178](https://www.acmicpc.net/problem/15178) |  | py | 1 | 2023-04-21 | 2023-04-22 |  | [P15178.py](../src/BaekJoon/Simple_Implementation/P15178.py) |
| [15340](https://www.acmicpc.net/problem/15340) |  | py | 1 | 2023-05-01 | 2023-05-01 |  | [P15340.py](../src/BaekJoon/Simple_Implementation/P15340.py) |
| [15351](https://www.acmicpc.net/problem/15351) |  | java | 1 | 2022-04-21 | 2023-01-24 |  | [P15351.java](../src/BaekJoon/Simple_Implementation/P15351.java) |
| [15552](https://www.acmicpc.net/problem/15552) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [Q15552.java](../src/BaekJoon/Simple_Implementation/Q15552.java) |
| [15596](https://www.acmicpc.net/problem/15596) |  | java | 2 | 2019-08-27 | 2026-11-25 |  | [P15596.java](../src/BaekJoon/Simple_Implementation/P15596.java) [P15596_A.java](../src/BaekJoon/Simple_Implementation/P15596_A.java) |
| [15653](https://www.acmicpc.net/problem/15653) |  | py | 1 | 2023-07-02 | 2023-07-02 |  | [P15653.py](../src/BaekJoon/Simple_Implementation/P15653.py) |
| [15680](https://www.acmicpc.net/problem/15680) |  | java | 1 | 2019-07-17 | 2026-11-25 |  | [P15680.java](../src/BaekJoon/Simple_Implementation/P15680.java) |
| [15686](https://www.acmicpc.net/problem/15686) |  | py | 1 | 2023-06-07 | 2023-06-07 |  | [P15686.py](../src/BaekJoon/Simple_Implementation/P15686.py) |
| [15733](https://www.acmicpc.net/problem/15733) |  | java | 1 | 2019-07-17 | 2026-11-25 |  | [P15733.java](../src/BaekJoon/Simple_Implementation/P15733.java) |
| [15734](https://www.acmicpc.net/problem/15734) |  | java | 1 | 2022-11-15 | 2023-01-24 |  | [P15734.java](../src/BaekJoon/Simple_Implementation/P15734.java) |
| [15751](https://www.acmicpc.net/problem/15751) |  | java | 1 | 2022-12-17 | 2023-01-24 |  | [P15751.java](../src/BaekJoon/Simple_Implementation/P15751.java) |
| [15780](https://www.acmicpc.net/problem/15780) |  | java | 1 | 2022-09-24 | 2023-01-24 |  | [P15780.java](../src/BaekJoon/Simple_Implementation/P15780.java) |
| [15781](https://www.acmicpc.net/problem/15781) |  | java | 1 | 2022-09-20 | 2023-01-24 |  | [P15781.java](../src/BaekJoon/Simple_Implementation/P15781.java) |
| [15802](https://www.acmicpc.net/problem/15802) |  | java | 1 | 2019-07-17 | 2026-11-25 |  | [P15802.java](../src/BaekJoon/Simple_Implementation/P15802.java) |
| [15818](https://www.acmicpc.net/problem/15818) |  | py | 1 | 2022-12-29 | 2022-12-29 |  | [P15818.py](../src/BaekJoon/Simple_Implementation/P15818.py) |
| [15820](https://www.acmicpc.net/problem/15820) |  | java | 1 | 2020-01-14 | 2026-11-25 |  | [P15820.java](../src/BaekJoon/Simple_Implementation/P15820.java) |
| [15890](https://www.acmicpc.net/problem/15890) |  | java | 1 | 2019-09-18 | 2026-11-25 |  | [P15890.java](../src/BaekJoon/Simple_Implementation/P15890.java) |
| [15891](https://www.acmicpc.net/problem/15891) |  | java | 1 | 2019-09-18 | 2026-11-25 |  | [P15891.java](../src/BaekJoon/Simple_Implementation/P15891.java) |
| [15913](https://www.acmicpc.net/problem/15913) |  | java | 2 | 2019-08-27 | 2026-11-25 |  | [P15913.java](../src/BaekJoon/Simple_Implementation/P15913.java) [P15913_A.java](../src/BaekJoon/Simple_Implementation/P15913_A.java) |
| [15917](https://www.acmicpc.net/problem/15917) |  | py | 1 | 2022-10-21 | 2022-10-22 |  | [P15917.py](../src/BaekJoon/Simple_Implementation/P15917.py) |
| [15923](https://www.acmicpc.net/problem/15923) |  | py | 1 | 2023-01-22 | 2023-01-22 |  | [P15923.py](../src/BaekJoon/Simple_Implementation/P15923.py) |
| [15953](https://www.acmicpc.net/problem/15953) |  | java | 1 | 2022-08-23 | 2023-01-24 |  | [P15953.java](../src/BaekJoon/Simple_Implementation/P15953.java) |
| [15962](https://www.acmicpc.net/problem/15962) |  | java | 1 | 2023-01-24 | 2026-11-25 |  | [P15962.java](../src/BaekJoon/Simple_Implementation/P15962.java) |
| [15963](https://www.acmicpc.net/problem/15963) |  | java | 1 | 2020-01-23 | 2026-11-25 |  | [P15963.java](../src/BaekJoon/Simple_Implementation/P15963.java) |
| [15964](https://www.acmicpc.net/problem/15964) |  | java | 2 | 2019-08-27 | 2026-11-25 |  | [P15964.java](../src/BaekJoon/Simple_Implementation/P15964.java) [P15964_A.java](../src/BaekJoon/Simple_Implementation/P15964_A.java) |
| [16170](https://www.acmicpc.net/problem/16170) |  | java | 2 | 2019-08-27 | 2026-11-25 |  | [P16170.java](../src/BaekJoon/Simple_Implementation/P16170.java) [P16170_A.java](../src/BaekJoon/Simple_Implementation/P16170_A.java) |
| [16199](https://www.acmicpc.net/problem/16199) |  | java | 1 | 2022-07-31 | 2023-01-24 |  | [P16199.java](../src/BaekJoon/Simple_Implementation/P16199.java) |
| [16396](https://www.acmicpc.net/problem/16396) |  | java | 1 | 2025-11-18 | 2025-11-18 |  | [P16396.java](../src/BaekJoon/Simple_Implementation/P16396.java) |
| [16431](https://www.acmicpc.net/problem/16431) |  | java | 1 | 2022-09-06 | 2023-01-24 |  | [P16431.java](../src/BaekJoon/Simple_Implementation/P16431.java) |
| [16503](https://www.acmicpc.net/problem/16503) |  | java | 2 | 2020-02-19 | 2026-11-25 |  | [P16503.java](../src/BaekJoon/Simple_Implementation/P16503.java) [P16503_2.java](../src/BaekJoon/Simple_Implementation/P16503_2.java) |
| [16504](https://www.acmicpc.net/problem/16504) |  | py | 1 | 2022-11-08 | 2022-11-08 |  | [P16504.py](../src/BaekJoon/Simple_Implementation/P16504.py) |
| [16546](https://www.acmicpc.net/problem/16546) |  | py | 1 | 2023-02-19 | 2023-02-19 |  | [P16546.py](../src/BaekJoon/Simple_Implementation/P16546.py) |
| [16785](https://www.acmicpc.net/problem/16785) |  | py | 1 | 2023-01-14 | 2023-01-14 |  | [P16785.py](../src/BaekJoon/Simple_Implementation/P16785.py) |
| [16926](https://www.acmicpc.net/problem/16926) |  | java | 2 | 2020-04-22 | 2026-11-25 |  | [P16926.java](../src/BaekJoon/Simple_Implementation/P16926.java) [P16926_2.java](../src/BaekJoon/Simple_Implementation/P16926_2.java) |
| [17009](https://www.acmicpc.net/problem/17009) |  | java | 1 | 2022-08-03 | 2023-01-24 |  | [P17009.java](../src/BaekJoon/Simple_Implementation/P17009.java) |
| [17010](https://www.acmicpc.net/problem/17010) |  | py | 1 | 2022-10-30 | 2022-11-02 |  | [P17010.py](../src/BaekJoon/Simple_Implementation/P17010.py) |
| [17072](https://www.acmicpc.net/problem/17072) |  | java | 1 | 2019-05-19 | 2026-11-25 |  | [P17072.java](../src/BaekJoon/Simple_Implementation/P17072.java) |
| [17094](https://www.acmicpc.net/problem/17094) |  | java | 1 | 2022-11-13 | 2023-01-24 |  | [P17094.java](../src/BaekJoon/Simple_Implementation/P17094.java) |
| [17143](https://www.acmicpc.net/problem/17143) |  | py | 1 | 2023-06-09 | 2023-06-09 |  | [P17143.py](../src/BaekJoon/Simple_Implementation/P17143.py) |
| [17210](https://www.acmicpc.net/problem/17210) |  | py | 1 | 2023-01-10 | 2023-01-10 |  | [P17210.py](../src/BaekJoon/Simple_Implementation/P17210.py) |
| [17284](https://www.acmicpc.net/problem/17284) |  | py | 1 | 2023-01-05 | 2023-01-05 |  | [P17284.py](../src/BaekJoon/Simple_Implementation/P17284.py) |
| [17293](https://www.acmicpc.net/problem/17293) |  | java | 4 | 2019-06-27 | 2026-11-25 |  | [AP17293.java](../src/BaekJoon/Simple_Implementation/AP17293.java) [P17293_2.java](../src/BaekJoon/Simple_Implementation/P17293_2.java) [P17293_S.java](../src/BaekJoon/Simple_Implementation/P17293_S.java) [P17293_U.java](../src/BaekJoon/Simple_Implementation/P17293_U.java) |
| [17294](https://www.acmicpc.net/problem/17294) |  | java | 1 | 2019-06-27 | 2026-11-25 |  | [P17294.java](../src/BaekJoon/Simple_Implementation/P17294.java) |
| [17300](https://www.acmicpc.net/problem/17300) |  | java | 2 | 2022-05-13 | 2023-01-24 |  | [P17300.java](../src/BaekJoon/Simple_Implementation/P17300.java) [P17300_2.java](../src/BaekJoon/Simple_Implementation/P17300_2.java) |
| [17350](https://www.acmicpc.net/problem/17350) |  | py | 1 | 2022-12-05 | 2022-12-05 |  | [P17350.py](../src/BaekJoon/Simple_Implementation/P17350.py) |
| [17356](https://www.acmicpc.net/problem/17356) |  | java | 1 | 2022-08-20 | 2023-01-24 |  | [P17356.java](../src/BaekJoon/Simple_Implementation/P17356.java) |
| [17363](https://www.acmicpc.net/problem/17363) |  | java | 3 | 2019-07-31 | 2026-11-25 |  | [P17363.java](../src/BaekJoon/Simple_Implementation/P17363.java) [P17363_2.java](../src/BaekJoon/Simple_Implementation/P17363_2.java) [P17363_A.java](../src/BaekJoon/Simple_Implementation/P17363_A.java) |
| [17388](https://www.acmicpc.net/problem/17388) |  | java | 1 | 2022-07-10 | 2023-01-24 |  | [P17388.java](../src/BaekJoon/Simple_Implementation/P17388.java) |
| [17389](https://www.acmicpc.net/problem/17389) |  | java | 2 | 2021-01-21 | 2023-01-24 |  | [P17389.java](../src/BaekJoon/Simple_Implementation/P17389.java) [P17389_2.java](../src/BaekJoon/Simple_Implementation/P17389_2.java) |
| [17450](https://www.acmicpc.net/problem/17450) |  | py | 1 | 2023-01-07 | 2023-01-07 |  | [P17450.py](../src/BaekJoon/Simple_Implementation/P17450.py) |
| [17472](https://www.acmicpc.net/problem/17472) |  | py | 1 | 2023-06-13 | 2023-06-13 |  | [P17472.py](../src/BaekJoon/Simple_Implementation/P17472.py) |
| [17504](https://www.acmicpc.net/problem/17504) |  | java | 1 | 2019-10-05 | 2026-11-25 |  | [P17504.java](../src/BaekJoon/Simple_Implementation/P17504.java) |
| [17530](https://www.acmicpc.net/problem/17530) |  | py | 1 | 2023-03-02 | 2023-03-02 |  | [P17530.py](../src/BaekJoon/Simple_Implementation/P17530.py) |
| [17614](https://www.acmicpc.net/problem/17614) |  | java | 1 | 2022-09-04 | 2023-01-24 |  | [P17614.java](../src/BaekJoon/Simple_Implementation/P17614.java) |
| [17618](https://www.acmicpc.net/problem/17618) |  | java | 1 | 2022-09-27 | 2023-01-24 |  | [P17618.java](../src/BaekJoon/Simple_Implementation/P17618.java) |
| [17863](https://www.acmicpc.net/problem/17863) |  | java | 1 | 2022-08-15 | 2023-01-24 |  | [P17863.java](../src/BaekJoon/Simple_Implementation/P17863.java) |
| [17869](https://www.acmicpc.net/problem/17869) |  | py | 1 | 2023-04-04 | 2023-04-04 |  | [P17869.py](../src/BaekJoon/Simple_Implementation/P17869.py) |
| [18130](https://www.acmicpc.net/problem/18130) |  | py | 1 | 2022-11-25 | 2022-11-25 |  | [P18130.py](../src/BaekJoon/Simple_Implementation/P18130.py) |
| [18247](https://www.acmicpc.net/problem/18247) |  | py | 1 | 2022-10-22 | 2022-10-22 |  | [P18247.py](../src/BaekJoon/Simple_Implementation/P18247.py) |
| [18301](https://www.acmicpc.net/problem/18301) |  | java | 1 | 2022-06-08 | 2023-01-24 |  | [P18301.java](../src/BaekJoon/Simple_Implementation/P18301.java) |
| [18856](https://www.acmicpc.net/problem/18856) |  | py | 1 | 2023-04-09 | 2023-04-09 |  | [P18856.py](../src/BaekJoon/Simple_Implementation/P18856.py) |
| [18883](https://www.acmicpc.net/problem/18883) |  | java | 1 | 2020-04-27 | 2026-11-25 |  | [P18883.java](../src/BaekJoon/Simple_Implementation/P18883.java) |
| [18917](https://www.acmicpc.net/problem/18917) |  | java | 1 | 2022-06-21 | 2026-11-25 |  | [P18917.java](../src/BaekJoon/Simple_Implementation/P18917.java) |
| [19572](https://www.acmicpc.net/problem/19572) |  | py | 1 | 2023-01-30 | 2023-01-30 |  | [P19572.py](../src/BaekJoon/Simple_Implementation/P19572.py) |
| [19944](https://www.acmicpc.net/problem/19944) |  | java | 1 | 2022-07-16 | 2023-01-24 |  | [P19944.java](../src/BaekJoon/Simple_Implementation/P19944.java) |
| [20001](https://www.acmicpc.net/problem/20001) |  | java | 1 | 2023-01-24 | 2026-11-25 |  | [P20001.java](../src/BaekJoon/Simple_Implementation/P20001.java) |
| [20053](https://www.acmicpc.net/problem/20053) |  | java | 1 | 2022-10-09 | 2023-01-24 |  | [P20053.java](../src/BaekJoon/Simple_Implementation/P20053.java) |
| [20254](https://www.acmicpc.net/problem/20254) |  | java | 1 | 2022-06-09 | 2023-01-24 |  | [P20254.java](../src/BaekJoon/Simple_Implementation/P20254.java) |
| [20299](https://www.acmicpc.net/problem/20299) |  | java | 1 | 2022-11-06 | 2023-01-24 |  | [P20299.java](../src/BaekJoon/Simple_Implementation/P20299.java) |
| [20332](https://www.acmicpc.net/problem/20332) |  | py | 1 | 2023-03-19 | 2023-03-19 |  | [P20332.py](../src/BaekJoon/Simple_Implementation/P20332.py) |
| [20540](https://www.acmicpc.net/problem/20540) |  | java | 1 | 2022-10-15 | 2023-01-24 |  | [P20540.java](../src/BaekJoon/Simple_Implementation/P20540.java) |
| [21312](https://www.acmicpc.net/problem/21312) |  | java | 1 | 2022-12-20 | 2023-01-24 |  | [P21312.java](../src/BaekJoon/Simple_Implementation/P21312.java) |
| [21598](https://www.acmicpc.net/problem/21598) |  | py | 1 | 2022-11-23 | 2022-11-23 |  | [P21598.py](../src/BaekJoon/Simple_Implementation/P21598.py) |
| [21603](https://www.acmicpc.net/problem/21603) |  | java | 1 | 2023-04-28 | 2023-05-20 |  | [P21603.java](../src/BaekJoon/Simple_Implementation/P21603.java) |
| [21866](https://www.acmicpc.net/problem/21866) |  | py | 1 | 2022-11-05 | 2022-11-05 |  | [P21866.py](../src/BaekJoon/Simple_Implementation/P21866.py) |
| [23080](https://www.acmicpc.net/problem/23080) |  | py | 1 | 2023-01-08 | 2023-01-08 |  | [P23080.py](../src/BaekJoon/Simple_Implementation/P23080.py) |
| [23290](https://www.acmicpc.net/problem/23290) |  | py | 1 | 2023-06-29 | 2023-06-29 |  | [P23290.py](../src/BaekJoon/Simple_Implementation/P23290.py) |
| [23303](https://www.acmicpc.net/problem/23303) |  | py | 1 | 2022-12-06 | 2022-12-07 |  | [P23303.py](../src/BaekJoon/Simple_Implementation/P23303.py) |
| [23348](https://www.acmicpc.net/problem/23348) |  | py | 1 | 2022-12-14 | 2022-12-14 |  | [P23348.py](../src/BaekJoon/Simple_Implementation/P23348.py) |
| [23375](https://www.acmicpc.net/problem/23375) |  | java | 1 | 2023-02-27 | 2023-04-18 |  | [P23375.java](../src/BaekJoon/Simple_Implementation/P23375.java) |
| [23794](https://www.acmicpc.net/problem/23794) |  | java | 1 | 2022-12-23 | 2023-01-24 |  | [P23794.java](../src/BaekJoon/Simple_Implementation/P23794.java) |
| [23795](https://www.acmicpc.net/problem/23795) |  | java | 1 | 2022-08-21 | 2023-01-24 |  | [P23795.java](../src/BaekJoon/Simple_Implementation/P23795.java) |
| [23802](https://www.acmicpc.net/problem/23802) |  | py | 1 | 2023-01-04 | 2023-01-04 |  | [P23802.py](../src/BaekJoon/Simple_Implementation/P23802.py) |
| [23803](https://www.acmicpc.net/problem/23803) |  | js | 1 | 2022-12-23 | 2022-12-23 |  | [P23803.js](../src/BaekJoon/Simple_Implementation/P23803.js) |
| [23804](https://www.acmicpc.net/problem/23804) |  | py | 1 | 2022-12-27 | 2022-12-27 |  | [P23804.py](../src/BaekJoon/Simple_Implementation/P23804.py) |
| [23805](https://www.acmicpc.net/problem/23805) |  | py | 1 | 2023-02-02 | 2023-02-02 |  | [P23805.py](../src/BaekJoon/Simple_Implementation/P23805.py) |
| [23806](https://www.acmicpc.net/problem/23806) |  | py | 1 | 2022-12-30 | 2022-12-30 |  | [P23806.py](../src/BaekJoon/Simple_Implementation/P23806.py) |
| [23808](https://www.acmicpc.net/problem/23808) |  | py | 1 | 2023-01-21 | 2023-01-21 |  | [P23808.py](../src/BaekJoon/Simple_Implementation/P23808.py) |
| [23809](https://www.acmicpc.net/problem/23809) |  | py | 1 | 2023-03-09 | 2023-03-09 |  | [P23809.py](../src/BaekJoon/Simple_Implementation/P23809.py) |
| [23810](https://www.acmicpc.net/problem/23810) |  | py | 1 | 2023-02-14 | 2023-02-14 |  | [P23810.py](../src/BaekJoon/Simple_Implementation/P23810.py) |
| [23811](https://www.acmicpc.net/problem/23811) |  | py | 1 | 2023-02-01 | 2023-02-01 |  | [P23811.py](../src/BaekJoon/Simple_Implementation/P23811.py) |
| [23812](https://www.acmicpc.net/problem/23812) |  | py | 1 | 2023-01-26 | 2023-01-26 |  | [P23812.py](../src/BaekJoon/Simple_Implementation/P23812.py) |
| [23971](https://www.acmicpc.net/problem/23971) |  | py | 1 | 2023-01-29 | 2023-01-29 |  | [P23971.py](../src/BaekJoon/Simple_Implementation/P23971.py) |
| [24082](https://www.acmicpc.net/problem/24082) |  | java | 1 | 2022-06-17 | 2023-01-24 |  | [P24082.java](../src/BaekJoon/Simple_Implementation/P24082.java) |
| [24264](https://www.acmicpc.net/problem/24264) |  | py | 1 | 2023-02-16 | 2023-02-16 |  | [P24264.py](../src/BaekJoon/Simple_Implementation/P24264.py) |
| [24265](https://www.acmicpc.net/problem/24265) |  | py | 1 | 2023-02-25 | 2023-02-25 |  | [P24265.py](../src/BaekJoon/Simple_Implementation/P24265.py) |
| [24266](https://www.acmicpc.net/problem/24266) |  | py | 1 | 2023-02-26 | 2023-02-26 |  | [P24266.py](../src/BaekJoon/Simple_Implementation/P24266.py) |
| [24723](https://www.acmicpc.net/problem/24723) |  | java | 1 | 2022-08-19 | 2023-01-24 |  | [P24723.java](../src/BaekJoon/Simple_Implementation/P24723.java) |
| [24724](https://www.acmicpc.net/problem/24724) |  | py | 1 | 2023-02-04 | 2023-02-04 |  | [P24724.py](../src/BaekJoon/Simple_Implementation/P24724.py) |
| [24883](https://www.acmicpc.net/problem/24883) |  | java | 1 | 2022-08-18 | 2023-01-24 |  | [P24883.java](../src/BaekJoon/Simple_Implementation/P24883.java) |
| [24900](https://www.acmicpc.net/problem/24900) |  | java | 1 | 2022-06-02 | 2023-01-24 |  | [P24900.java](../src/BaekJoon/Simple_Implementation/P24900.java) |
| [25083](https://www.acmicpc.net/problem/25083) |  | js | 1 | 2022-05-22 | 2026-11-25 |  | [25083.js](../src/BaekJoon/Simple_Implementation/25083.js) |
| [25165](https://www.acmicpc.net/problem/25165) |  | java | 1 | 2022-05-17 | 2023-01-24 |  | [P25165.java](../src/BaekJoon/Simple_Implementation/P25165.java) |
| [25175](https://www.acmicpc.net/problem/25175) |  | py | 1 | 2023-02-05 | 2023-02-06 |  | [P25175.py](../src/BaekJoon/Simple_Implementation/P25175.py) |
| [25206](https://www.acmicpc.net/problem/25206) |  | py | 1 | 2023-05-13 | 2023-05-13 |  | [P25206.py](../src/BaekJoon/Simple_Implementation/P25206.py) |
| [25285](https://www.acmicpc.net/problem/25285) |  | cpp | 1 | 2023-03-07 | 2023-03-07 |  | [P25285.cpp](../src/BaekJoon/Simple_Implementation/P25285.cpp) |
| [25286](https://www.acmicpc.net/problem/25286) |  | py | 1 | 2023-03-13 | 2023-03-13 |  | [P25286.py](../src/BaekJoon/Simple_Implementation/P25286.py) |
| [25314](https://www.acmicpc.net/problem/25314) |  | java | 1 | 2022-07-03 | 2023-01-24 |  | [P25314.java](../src/BaekJoon/Simple_Implementation/P25314.java) |
| [25372](https://www.acmicpc.net/problem/25372) |  | java | 1 | 2022-08-17 | 2023-01-24 |  | [P25372.java](../src/BaekJoon/Simple_Implementation/P25372.java) |
| [25495](https://www.acmicpc.net/problem/25495) |  | java | 1 | 2023-03-08 | 2023-04-18 |  | [P25495.java](../src/BaekJoon/Simple_Implementation/P25495.java) |
| [25630](https://www.acmicpc.net/problem/25630) |  | py | 1 | 2023-03-04 | 2023-03-04 |  | [P25630.py](../src/BaekJoon/Simple_Implementation/P25630.py) |
| [25641](https://www.acmicpc.net/problem/25641) |  | py | 1 | 2023-03-04 | 2023-03-04 |  | [P25641.py](../src/BaekJoon/Simple_Implementation/P25641.py) |
| [25642](https://www.acmicpc.net/problem/25642) |  | py | 1 | 2023-03-30 | 2023-03-30 |  | [P25642.py](../src/BaekJoon/Simple_Implementation/P25642.py) |
| [25756](https://www.acmicpc.net/problem/25756) |  | py | 1 | 2023-03-20 | 2023-03-20 |  | [P25756.py](../src/BaekJoon/Simple_Implementation/P25756.py) |
| [25904](https://www.acmicpc.net/problem/25904) |  | py | 1 | 2023-02-15 | 2023-02-15 |  | [P25904.py](../src/BaekJoon/Simple_Implementation/P25904.py) |
| [25915](https://www.acmicpc.net/problem/25915) |  | py | 1 | 2023-02-07 | 2023-02-07 |  | [P25915.py](../src/BaekJoon/Simple_Implementation/P25915.py) |
| [25965](https://www.acmicpc.net/problem/25965) |  | py | 1 | 2023-03-16 | 2023-03-16 |  | [P25965.py](../src/BaekJoon/Simple_Implementation/P25965.py) |
| [26004](https://www.acmicpc.net/problem/26004) |  | java | 1 | 2022-11-23 | 2023-01-24 |  | [P26004.java](../src/BaekJoon/Simple_Implementation/P26004.java) |
| [26082](https://www.acmicpc.net/problem/26082) |  | py | 1 | 2023-11-28 | 2023-11-28 |  | [P26082.py](../src/BaekJoon/Simple_Implementation/P26082.py) |
| [26145](https://www.acmicpc.net/problem/26145) |  | py | 1 | 2023-03-29 | 2023-03-29 |  | [P26145.py](../src/BaekJoon/Simple_Implementation/P26145.py) |
| [26594](https://www.acmicpc.net/problem/26594) |  | py | 1 | 2023-03-28 | 2023-03-28 |  | [P26594.py](../src/BaekJoon/Simple_Implementation/P26594.py) |
| [26645](https://www.acmicpc.net/problem/26645) |  | py | 1 | 2023-03-17 | 2023-03-18 |  | [P26645.py](../src/BaekJoon/Simple_Implementation/P26645.py) |
| [26711](https://www.acmicpc.net/problem/26711) |  | java | 1 | 2023-12-14 | 2023-12-14 |  | [P26711.java](../src/BaekJoon/Simple_Implementation/P26711.java) |
| [27159](https://www.acmicpc.net/problem/27159) |  | py | 1 | 2023-01-16 | 2023-01-16 |  | [P27159.py](../src/BaekJoon/Simple_Implementation/P27159.py) |
| [27736](https://www.acmicpc.net/problem/27736) |  | py | 1 | 2023-03-18 | 2023-03-18 |  | [P27736.py](../src/BaekJoon/Simple_Implementation/P27736.py) |
| [27889](https://www.acmicpc.net/problem/27889) |  | py | 1 | 2023-12-15 | 2023-12-15 |  | [P27889.py](../src/BaekJoon/Simple_Implementation/P27889.py) |
| [27939](https://www.acmicpc.net/problem/27939) |  | java/py | 2 | 2023-04-10 | 2023-04-10 |  | [P27939.java](../src/BaekJoon/Simple_Implementation/P27939.java) [P27939.py](../src/BaekJoon/Simple_Implementation/P27939.py) |
| [27941](https://www.acmicpc.net/problem/27941) |  | py | 1 | 2023-04-16 | 2023-04-16 |  | [P27941.py](../src/BaekJoon/Simple_Implementation/P27941.py) |

## Math

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1007](https://www.acmicpc.net/problem/1007) |  | py | 1 | 2025-06-30 | 2025-06-30 |  | [P1007.py](../src/BaekJoon/Math/P1007.py) |
| [1011](https://www.acmicpc.net/problem/1011) |  | java | 3 | 2019-04-29 | 2026-11-25 |  | [P1011.java](../src/BaekJoon/Math/P1011.java) [P1011_2.java](../src/BaekJoon/Math/P1011_2.java) [P1011_3.java](../src/BaekJoon/Math/P1011_3.java) |
| [1016](https://www.acmicpc.net/problem/1016) |  | java | 3 | 2019-08-26 | 2026-11-25 |  | [P1016.java](../src/BaekJoon/Math/P1016.java) [P1016_2.java](../src/BaekJoon/Math/P1016_2.java) [P1016_P.java](../src/BaekJoon/Math/P1016_P.java) |
| [1017](https://www.acmicpc.net/problem/1017) |  | py | 2 | 2025-02-01 | 2025-07-07 |  | [P1017.py](../src/BaekJoon/Math/P1017.py) [P1017_S.py](../src/BaekJoon/Math/P1017_S.py) |
| [1019](https://www.acmicpc.net/problem/1019) |  | java | 1 | 2023-01-18 | 2023-01-24 |  | [P1019.java](../src/BaekJoon/Math/P1019.java) |
| [1022](https://www.acmicpc.net/problem/1022) |  | py | 2 | 2025-06-05 | 2025-06-05 |  | [P1022.py](../src/BaekJoon/Math/P1022.py) [P1022_S.py](../src/BaekJoon/Math/P1022_S.py) |
| [1024](https://www.acmicpc.net/problem/1024) |  | py | 1 | 2025-06-03 | 2025-06-04 |  | [P1024.py](../src/BaekJoon/Math/P1024.py) |
| [1027](https://www.acmicpc.net/problem/1027) |  | py | 1 | 2025-06-25 | 2025-06-26 |  | [P1027.py](../src/BaekJoon/Math/P1027.py) |
| [1036](https://www.acmicpc.net/problem/1036) |  | py | 1 | 2023-07-15 | 2023-07-15 |  | [P1036.py](../src/BaekJoon/Math/P1036.py) |
| [1037](https://www.acmicpc.net/problem/1037) |  | java | 1 | 2019-09-15 | 2026-11-25 |  | [P1037.java](../src/BaekJoon/Math/P1037.java) |
| [1059](https://www.acmicpc.net/problem/1059) |  | java/py | 2 | 2020-10-31 | 2025-01-18 | Sorting | [P1059.java](../src/BaekJoon/Math/P1059.java) [P1059.py](../src/BaekJoon/Sorting/P1059.py) |
| [1081](https://www.acmicpc.net/problem/1081) |  | py | 1 | 2023-07-17 | 2023-07-17 |  | [P1081.py](../src/BaekJoon/Math/P1081.py) |
| [1089](https://www.acmicpc.net/problem/1089) |  | py | 1 | 2025-07-31 | 2025-07-31 |  | [P1089.py](../src/BaekJoon/Math/P1089.py) |
| [1112](https://www.acmicpc.net/problem/1112) |  | py | 1 | 2023-09-09 | 2023-09-09 |  | [P1112.py](../src/BaekJoon/Math/P1112.py) |
| [1117](https://www.acmicpc.net/problem/1117) |  | java | 1 | 2025-10-01 | 2025-10-01 |  | [P1117.java](../src/BaekJoon/Math/P1117.java) |
| [1242](https://www.acmicpc.net/problem/1242) |  | java/py | 3 | 2019-09-18 | 2026-11-25 |  | [P1242.java](../src/BaekJoon/Math/P1242.java) [P1242.py](../src/BaekJoon/Math/P1242.py) [P1242_2.java](../src/BaekJoon/Math/P1242_2.java) |
| [1267](https://www.acmicpc.net/problem/1267) |  | java | 3 | 2019-10-22 | 2026-11-25 |  | [P1267.java](../src/BaekJoon/Math/P1267.java) [P1267_2.java](../src/BaekJoon/Math/P1267_2.java) [P1267_3.java](../src/BaekJoon/Math/P1267_3.java) |
| [1271](https://www.acmicpc.net/problem/1271) |  | java | 1 | 2020-03-14 | 2026-11-25 |  | [P1271.java](../src/BaekJoon/Math/P1271.java) |
| [1341](https://www.acmicpc.net/problem/1341) |  | py | 1 | 2025-09-20 | 2025-09-20 |  | [P1341.py](../src/BaekJoon/Math/P1341.py) |
| [1402](https://www.acmicpc.net/problem/1402) |  | java | 1 | 2020-05-26 | 2026-11-25 |  | [P1402.java](../src/BaekJoon/Math/P1402.java) |
| [1404](https://www.acmicpc.net/problem/1404) |  | py | 1 | 2025-09-12 | 2025-09-12 |  | [P1404.py](../src/BaekJoon/Math/P1404.py) |
| [1407](https://www.acmicpc.net/problem/1407) |  | py | 1 | 2025-08-17 | 2025-08-17 |  | [P1407.py](../src/BaekJoon/Math/P1407.py) |
| [1415](https://www.acmicpc.net/problem/1415) |  | py | 1 | 2023-08-13 | 2023-08-13 |  | [P1415.py](../src/BaekJoon/Math/P1415.py) |
| [1418](https://www.acmicpc.net/problem/1418) |  | py | 1 | 2025-08-18 | 2025-08-19 |  | [P1418.py](../src/BaekJoon/Math/P1418.py) |
| [1500](https://www.acmicpc.net/problem/1500) |  | py | 1 | 2025-08-07 | 2025-08-07 |  | [P1500.py](../src/BaekJoon/Math/P1500.py) |
| [1546](https://www.acmicpc.net/problem/1546) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [Q1546.java](../src/BaekJoon/Math/Q1546.java) |
| [1564](https://www.acmicpc.net/problem/1564) |  | java | 8 | 2019-05-19 | 2026-11-25 |  | [P1564.java](../src/BaekJoon/Math/P1564.java) [P1564_2.java](../src/BaekJoon/Math/P1564_2.java) [P1564_3.java](../src/BaekJoon/Math/P1564_3.java) [P1564_4.java](../src/BaekJoon/Math/P1564_4.java) [P1564_5.java](../src/BaekJoon/Math/P1564_5.java) [P1564_6.java](../src/BaekJoon/Math/P1564_6.java) [P1564_7.java](../src/BaekJoon/Math/P1564_7.java) [P1564_T.java](../src/BaekJoon/Math/P1564_T.java) |
| [1598](https://www.acmicpc.net/problem/1598) |  | java | 1 | 2020-03-19 | 2026-11-25 |  | [P1598.java](../src/BaekJoon/Math/P1598.java) |
| [1612](https://www.acmicpc.net/problem/1612) |  | java/py | 2 | 2025-11-04 | 2025-11-04 |  | [P1612.java](../src/BaekJoon/Math/P1612.java) [P1612.py](../src/BaekJoon/Math/P1612.py) |
| [1614](https://www.acmicpc.net/problem/1614) |  | py | 1 | 2025-08-13 | 2025-08-13 |  | [P1614.py](../src/BaekJoon/Math/P1614.py) |
| [1676](https://www.acmicpc.net/problem/1676) |  | java | 1 | 2019-05-19 | 2026-11-25 |  | [P1676.java](../src/BaekJoon/Math/P1676.java) |
| [1712](https://www.acmicpc.net/problem/1712) |  | java | 2 | 2019-09-29 | 2026-11-25 |  | [P1712.java](../src/BaekJoon/Math/P1712.java) [P1712_S.java](../src/BaekJoon/Math/P1712_S.java) |
| [1788](https://www.acmicpc.net/problem/1788) |  | java | 1 | 2022-11-07 | 2023-01-24 |  | [P1788.java](../src/BaekJoon/Math/P1788.java) |
| [1834](https://www.acmicpc.net/problem/1834) |  | java | 1 | 2019-05-23 | 2026-11-25 |  | [P1834.java](../src/BaekJoon/Math/P1834.java) |
| [1929](https://www.acmicpc.net/problem/1929) |  | java | 1 | 2019-04-29 | 2026-11-25 |  | [P1929.java](../src/BaekJoon/Math/P1929.java) |
| [1930](https://www.acmicpc.net/problem/1930) |  | py | 1 | 2025-10-17 | 2025-10-18 |  | [P1930.py](../src/BaekJoon/Math/P1930.py) |
| [1964](https://www.acmicpc.net/problem/1964) |  | java | 2 | 2020-01-01 | 2026-11-25 |  | [P1964.java](../src/BaekJoon/Math/P1964.java) [P1964_S.java](../src/BaekJoon/Math/P1964_S.java) |
| [1978](https://www.acmicpc.net/problem/1978) |  | java | 1 | 2019-04-29 | 2026-11-25 |  | [P1978.java](../src/BaekJoon/Math/P1978.java) |
| [2004](https://www.acmicpc.net/problem/2004) |  | java | 3 | 2020-10-20 | 2023-01-24 |  | [P2004.java](../src/BaekJoon/Math/P2004.java) [P2004_2.java](../src/BaekJoon/Math/P2004_2.java) [P2004_S.java](../src/BaekJoon/Math/P2004_S.java) |
| [2010](https://www.acmicpc.net/problem/2010) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [P2010.java](../src/BaekJoon/Math/P2010.java) |
| [2052](https://www.acmicpc.net/problem/2052) |  | java | 1 | 2020-10-20 | 2023-01-24 |  | [P2052.java](../src/BaekJoon/Math/P2052.java) |
| [2089](https://www.acmicpc.net/problem/2089) |  | java | 1 | 2025-10-28 | 2025-10-28 |  | [P2089.java](../src/BaekJoon/Math/P2089.java) |
| [2097](https://www.acmicpc.net/problem/2097) |  | py | 1 | 2025-10-27 | 2025-10-27 |  | [P2097.py](../src/BaekJoon/Math/P2097.py) |
| [2153](https://www.acmicpc.net/problem/2153) |  | py | 1 | 2025-12-10 | 2025-12-10 |  | [P2153.py](../src/BaekJoon/Math/P2153.py) |
| [2163](https://www.acmicpc.net/problem/2163) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [P2163.java](../src/BaekJoon/Math/P2163.java) |
| [2312](https://www.acmicpc.net/problem/2312) |  | java | 2 | 2019-09-21 | 2026-11-25 |  | [P2312.java](../src/BaekJoon/Math/P2312.java) [P2312_S.java](../src/BaekJoon/Math/P2312_S.java) |
| [2338](https://www.acmicpc.net/problem/2338) |  | java | 1 | 2019-09-04 | 2026-11-25 |  | [P2338.java](../src/BaekJoon/Math/P2338.java) |
| [2355](https://www.acmicpc.net/problem/2355) |  | java | 2 | 2019-12-24 | 2026-11-25 |  | [P2355.java](../src/BaekJoon/Math/P2355.java) [P2355_2.java](../src/BaekJoon/Math/P2355_2.java) |
| [2399](https://www.acmicpc.net/problem/2399) |  | java | 1 | 2020-08-13 | 2023-01-24 |  | [P2399.java](../src/BaekJoon/Math/P2399.java) |
| [2480](https://www.acmicpc.net/problem/2480) |  | java | 1 | 2019-09-04 | 2026-11-25 |  | [P2480.java](../src/BaekJoon/Math/P2480.java) |
| [2525](https://www.acmicpc.net/problem/2525) |  | java | 1 | 2020-03-19 | 2026-11-25 |  | [P2525.java](../src/BaekJoon/Math/P2525.java) |
| [2530](https://www.acmicpc.net/problem/2530) |  | java | 1 | 2020-05-05 | 2026-11-25 |  | [P2530.java](../src/BaekJoon/Math/P2530.java) |
| [2581](https://www.acmicpc.net/problem/2581) |  | java | 1 | 2019-04-29 | 2026-11-25 |  | [P2581.java](../src/BaekJoon/Math/P2581.java) |
| [2588](https://www.acmicpc.net/problem/2588) |  | java | 1 | 2019-09-01 | 2026-11-25 |  | [P2588.java](../src/BaekJoon/Math/P2588.java) |
| [2738](https://www.acmicpc.net/problem/2738) |  | java | 1 | 2020-08-15 | 2023-01-24 |  | [P2738.java](../src/BaekJoon/Math/P2738.java) |
| [2740](https://www.acmicpc.net/problem/2740) |  | java | 2 | 2019-10-06 | 2026-11-25 |  | [P2740.java](../src/BaekJoon/Math/P2740.java) [P2740_2.java](../src/BaekJoon/Math/P2740_2.java) |
| [2869](https://www.acmicpc.net/problem/2869) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [P2869.java](../src/BaekJoon/Math/P2869.java) |
| [2921](https://www.acmicpc.net/problem/2921) |  | java | 1 | 2020-01-23 | 2026-11-25 |  | [P2921.java](../src/BaekJoon/Math/P2921.java) |
| [2959](https://www.acmicpc.net/problem/2959) |  | java | 1 | 2020-01-05 | 2026-11-25 |  | [P2959.java](../src/BaekJoon/Math/P2959.java) |
| [2965](https://www.acmicpc.net/problem/2965) |  | java | 2 | 2020-01-31 | 2026-11-25 |  | [P2965.java](../src/BaekJoon/Math/P2965.java) [P2965_2.java](../src/BaekJoon/Math/P2965_2.java) |
| [2985](https://www.acmicpc.net/problem/2985) |  | java | 1 | 2019-09-15 | 2026-11-25 |  | [P2985.java](../src/BaekJoon/Math/P2985.java) |
| [3049](https://www.acmicpc.net/problem/3049) |  | py | 1 | 2023-06-01 | 2023-06-01 |  | [P3049.py](../src/BaekJoon/Math/P3049.py) |
| [3474](https://www.acmicpc.net/problem/3474) |  | java | 4 | 2020-07-30 | 2023-01-24 |  | [P3474.java](../src/BaekJoon/Math/P3474.java) [P3474_2.java](../src/BaekJoon/Math/P3474_2.java) [P3474_3.java](../src/BaekJoon/Math/P3474_3.java) [P3474_G.java](../src/BaekJoon/Math/P3474_G.java) |
| [3733](https://www.acmicpc.net/problem/3733) |  | java | 1 | 2022-07-05 | 2023-01-24 |  | [P3733.java](../src/BaekJoon/Math/P3733.java) |
| [4150](https://www.acmicpc.net/problem/4150) |  | java | 1 | 2020-01-23 | 2026-11-25 |  | [P4150.java](../src/BaekJoon/Math/P4150.java) |
| [4299](https://www.acmicpc.net/problem/4299) |  | java | 1 | 2022-07-11 | 2023-01-24 |  | [P4299.java](../src/BaekJoon/Math/P4299.java) |
| [4328](https://www.acmicpc.net/problem/4328) |  | py | 1 | 2025-11-21 | 2025-11-21 |  | [P4328.py](../src/BaekJoon/Math/P4328.py) |
| [4344](https://www.acmicpc.net/problem/4344) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [Q4344.java](../src/BaekJoon/Math/Q4344.java) |
| [4355](https://www.acmicpc.net/problem/4355) |  | java | 1 | 2023-08-11 | 2023-08-18 |  | [P4355.java](../src/BaekJoon/Math/P4355.java) |
| [4766](https://www.acmicpc.net/problem/4766) |  | java | 1 | 2021-06-15 | 2023-01-24 |  | [P4766.java](../src/BaekJoon/Math/P4766.java) |
| [4948](https://www.acmicpc.net/problem/4948) |  | java | 1 | 2019-06-03 | 2026-11-25 |  | [P4948.java](../src/BaekJoon/Math/P4948.java) |
| [5063](https://www.acmicpc.net/problem/5063) |  | java | 1 | 2020-01-31 | 2026-11-25 |  | [P5063.java](../src/BaekJoon/Math/P5063.java) |
| [5086](https://www.acmicpc.net/problem/5086) |  | java | 4 | 2019-07-16 | 2026-11-25 |  | [P5086.java](../src/BaekJoon/Math/P5086.java) [P5086_2.java](../src/BaekJoon/Math/P5086_2.java) [P5086_2_A.java](../src/BaekJoon/Math/P5086_2_A.java) [P5086_3.java](../src/BaekJoon/Math/P5086_3.java) |
| [5361](https://www.acmicpc.net/problem/5361) |  | java | 1 | 2020-05-06 | 2026-11-25 |  | [P5361.java](../src/BaekJoon/Math/P5361.java) |
| [5522](https://www.acmicpc.net/problem/5522) |  | java | 1 | 2020-03-21 | 2026-11-25 |  | [P5522.java](../src/BaekJoon/Math/P5522.java) |
| [5532](https://www.acmicpc.net/problem/5532) |  | java | 1 | 2019-08-31 | 2026-11-25 |  | [P5532.java](../src/BaekJoon/Math/P5532.java) |
| [5543](https://www.acmicpc.net/problem/5543) |  | java | 2 | 2020-01-20 | 2026-11-25 |  | [P5543.java](../src/BaekJoon/Math/P5543.java) [P5543_S.java](../src/BaekJoon/Math/P5543_S.java) |
| [5717](https://www.acmicpc.net/problem/5717) |  | java | 1 | 2019-11-07 | 2026-11-25 |  | [P5717.java](../src/BaekJoon/Math/P5717.java) |
| [5893](https://www.acmicpc.net/problem/5893) |  | java | 1 | 2019-08-21 | 2026-11-25 |  | [P5893.java](../src/BaekJoon/Math/P5893.java) |
| [5928](https://www.acmicpc.net/problem/5928) |  | java | 1 | 2022-08-13 | 2023-01-24 |  | [P5928.java](../src/BaekJoon/Math/P5928.java) |
| [6376](https://www.acmicpc.net/problem/6376) |  | java | 1 | 2019-09-08 | 2026-11-25 |  | [P6376.java](../src/BaekJoon/Math/P6376.java) |
| [6463](https://www.acmicpc.net/problem/6463) |  | java | 1 | 2019-07-17 | 2026-11-25 |  | [P6463.java](../src/BaekJoon/Math/P6463.java) |
| [6588](https://www.acmicpc.net/problem/6588) |  | java | 2 | 2019-09-24 | 2026-11-25 |  | [P6588.java](../src/BaekJoon/Math/P6588.java) [P6588_2.java](../src/BaekJoon/Math/P6588_2.java) |
| [6591](https://www.acmicpc.net/problem/6591) |  | java | 2 | 2019-09-08 | 2026-11-25 |  | [P6591.java](../src/BaekJoon/Math/P6591.java) [P6591_C.java](../src/BaekJoon/Math/P6591_C.java) |
| [6749](https://www.acmicpc.net/problem/6749) |  | java | 1 | 2021-01-13 | 2023-01-24 |  | [P6749.java](../src/BaekJoon/Math/P6749.java) |
| [6768](https://www.acmicpc.net/problem/6768) |  | py | 1 | 2023-01-02 | 2023-01-02 |  | [P6768.py](../src/BaekJoon/Math/P6768.py) |
| [6794](https://www.acmicpc.net/problem/6794) |  | py | 1 | 2023-04-25 | 2023-04-25 |  | [P6794.py](../src/BaekJoon/Math/P6794.py) |
| [7489](https://www.acmicpc.net/problem/7489) |  | java | 1 | 2019-07-15 | 2026-11-25 |  | [P7489.java](../src/BaekJoon/Math/P7489.java) |
| [7523](https://www.acmicpc.net/problem/7523) |  | java | 1 | 2019-09-08 | 2026-11-25 |  | [P7523.java](../src/BaekJoon/Math/P7523.java) |
| [7770](https://www.acmicpc.net/problem/7770) |  | py | 1 | 2025-11-25 | 2025-11-25 |  | [P7770.py](../src/BaekJoon/Math/P7770.py) |
| [7806](https://www.acmicpc.net/problem/7806) |  | java | 2 | 2020-02-08 | 2026-11-25 |  | [P7806.java](../src/BaekJoon/Math/P7806.java) [P7806_C.java](../src/BaekJoon/Math/P7806_C.java) |
| [7894](https://www.acmicpc.net/problem/7894) |  | java | 2 | 2019-07-15 | 2026-11-25 |  | [P7894.java](../src/BaekJoon/Math/P7894.java) [P7894_2.java](../src/BaekJoon/Math/P7894_2.java) |
| [8370](https://www.acmicpc.net/problem/8370) |  | java | 1 | 2021-01-13 | 2023-01-24 |  | [P8370.java](../src/BaekJoon/Math/P8370.java) |
| [8437](https://www.acmicpc.net/problem/8437) |  | java | 2 | 2021-01-14 | 2023-01-24 |  | [P8437.java](../src/BaekJoon/Math/P8437.java) [P8437_2.java](../src/BaekJoon/Math/P8437_2.java) |
| [9020](https://www.acmicpc.net/problem/9020) |  | java | 7 | 2019-06-03 | 2026-11-25 |  | [P9020.java](../src/BaekJoon/Math/P9020.java) [P9020_2.java](../src/BaekJoon/Math/P9020_2.java) [P9020_2_A.java](../src/BaekJoon/Math/P9020_2_A.java) [P9020_3.java](../src/BaekJoon/Math/P9020_3.java) [P9020_4.java](../src/BaekJoon/Math/P9020_4.java) [P9020_A.java](../src/BaekJoon/Math/P9020_A.java) [P9020_B.java](../src/BaekJoon/Math/P9020_B.java) |
| [9359](https://www.acmicpc.net/problem/9359) |  | py | 1 | 2023-08-10 | 2023-08-10 |  | [P9359.py](../src/BaekJoon/Math/P9359.py) |
| [9411](https://www.acmicpc.net/problem/9411) |  | java | 2 | 2019-07-15 | 2026-11-25 |  | [P9411.java](../src/BaekJoon/Math/P9411.java) [P9411_T.java](../src/BaekJoon/Math/P9411_T.java) |
| [9713](https://www.acmicpc.net/problem/9713) |  | java | 1 | 2019-09-08 | 2026-11-25 |  | [P9713.java](../src/BaekJoon/Math/P9713.java) |
| [10039](https://www.acmicpc.net/problem/10039) |  | java | 1 | 2019-04-29 | 2026-11-25 |  | [P10039.java](../src/BaekJoon/Math/P10039.java) |
| [10156](https://www.acmicpc.net/problem/10156) |  | java | 1 | 2019-12-07 | 2026-11-25 |  | [P10156.java](../src/BaekJoon/Math/P10156.java) |
| [10178](https://www.acmicpc.net/problem/10178) |  | java | 1 | 2019-09-08 | 2026-11-25 |  | [P10178.java](../src/BaekJoon/Math/P10178.java) |
| [10539](https://www.acmicpc.net/problem/10539) |  | java | 1 | 2019-10-26 | 2026-11-25 |  | [P10539.java](../src/BaekJoon/Math/P10539.java) |
| [10707](https://www.acmicpc.net/problem/10707) |  | java | 1 | 2020-01-01 | 2026-11-25 |  | [P10707.java](../src/BaekJoon/Math/P10707.java) |
| [10757](https://www.acmicpc.net/problem/10757) |  | java | 1 | 2019-07-20 | 2026-11-25 |  | [P10757.java](../src/BaekJoon/Math/P10757.java) |
| [10827](https://www.acmicpc.net/problem/10827) |  | java | 1 | 2019-07-20 | 2026-11-25 |  | [P10827.java](../src/BaekJoon/Math/P10827.java) |
| [10833](https://www.acmicpc.net/problem/10833) |  | java | 1 | 2020-01-23 | 2026-11-25 |  | [P10833.java](../src/BaekJoon/Math/P10833.java) |
| [11024](https://www.acmicpc.net/problem/11024) |  | java | 1 | 2019-07-20 | 2026-11-25 |  | [P11024.java](../src/BaekJoon/Math/P11024.java) |
| [11050](https://www.acmicpc.net/problem/11050) |  | java | 5 | 2019-08-27 | 2026-11-25 |  | [P11050.java](../src/BaekJoon/Math/P11050.java) [P11050_2.java](../src/BaekJoon/Math/P11050_2.java) [P11050_3.java](../src/BaekJoon/Math/P11050_3.java) [P11050_4.java](../src/BaekJoon/Math/P11050_4.java) [P11050_S.java](../src/BaekJoon/Math/P11050_S.java) |
| [11653](https://www.acmicpc.net/problem/11653) |  | java | 6 | 2019-07-16 | 2026-11-25 |  | [P11653.java](../src/BaekJoon/Math/P11653.java) [P11653_2.java](../src/BaekJoon/Math/P11653_2.java) [P11653_3.java](../src/BaekJoon/Math/P11653_3.java) [P11653_4.java](../src/BaekJoon/Math/P11653_4.java) [P11653_A.java](../src/BaekJoon/Math/P11653_A.java) [P11653_S.java](../src/BaekJoon/Math/P11653_S.java) |
| [11689](https://www.acmicpc.net/problem/11689) |  | java | 1 | 2020-02-09 | 2026-11-25 |  | [P11689.java](../src/BaekJoon/Math/P11689.java) |
| [11778](https://www.acmicpc.net/problem/11778) |  | py | 1 | 2023-07-10 | 2023-07-10 |  | [P11778.py](../src/BaekJoon/Math/P11778.py) |
| [11948](https://www.acmicpc.net/problem/11948) |  | java | 1 | 2022-07-05 | 2023-01-24 |  | [P11948.java](../src/BaekJoon/Math/P11948.java) |
| [11966](https://www.acmicpc.net/problem/11966) |  | java | 2 | 2019-08-27 | 2026-11-25 |  | [P11966.java](../src/BaekJoon/Math/P11966.java) [P11966_A.java](../src/BaekJoon/Math/P11966_A.java) |
| [12866](https://www.acmicpc.net/problem/12866) |  | java | 1 | 2022-08-16 | 2023-01-24 |  | [P12866.java](../src/BaekJoon/Math/P12866.java) |
| [13136](https://www.acmicpc.net/problem/13136) |  | java | 1 | 2020-08-16 | 2023-01-24 |  | [P13136.java](../src/BaekJoon/Math/P13136.java) |
| [13226](https://www.acmicpc.net/problem/13226) |  | java | 1 | 2020-01-18 | 2026-11-25 |  | [P13226.java](../src/BaekJoon/Math/P13226.java) |
| [13277](https://www.acmicpc.net/problem/13277) |  | java | 1 | 2019-07-19 | 2026-11-25 |  | [P13277.java](../src/BaekJoon/Math/P13277.java) |
| [13458](https://www.acmicpc.net/problem/13458) |  | java | 3 | 2022-05-23 | 2026-11-25 |  | [P13458.java](../src/BaekJoon/Math/P13458.java) [P13458_2.java](../src/BaekJoon/Math/P13458_2.java) [P13458_S.java](../src/BaekJoon/Math/P13458_S.java) |
| [13909](https://www.acmicpc.net/problem/13909) |  | py | 1 | 2023-06-04 | 2023-06-04 |  | [P13909.py](../src/BaekJoon/Math/P13909.py) |
| [14470](https://www.acmicpc.net/problem/14470) |  | java | 1 | 2022-07-22 | 2023-01-24 |  | [P14470.java](../src/BaekJoon/Math/P14470.java) |
| [14545](https://www.acmicpc.net/problem/14545) |  | py | 1 | 2023-04-26 | 2023-04-26 |  | [P14545.py](../src/BaekJoon/Math/P14545.py) |
| [14579](https://www.acmicpc.net/problem/14579) |  | java | 4 | 2020-01-24 | 2026-11-25 |  | [AP14579.java](../src/BaekJoon/Math/AP14579.java) [P14579_2.java](../src/BaekJoon/Math/P14579_2.java) [P14579_3.java](../src/BaekJoon/Math/P14579_3.java) [P14579_4.java](../src/BaekJoon/Math/P14579_4.java) |
| [14623](https://www.acmicpc.net/problem/14623) |  | java | 1 | 2022-08-02 | 2023-01-24 |  | [P14623.java](../src/BaekJoon/Math/P14623.java) |
| [14854](https://www.acmicpc.net/problem/14854) |  | java | 1 | 2020-05-11 | 2026-11-25 |  | [P14854.java](../src/BaekJoon/Math/P14854.java) |
| [14924](https://www.acmicpc.net/problem/14924) |  | java | 1 | 2022-07-18 | 2023-01-24 |  | [P14924.java](../src/BaekJoon/Math/P14924.java) |
| [14928](https://www.acmicpc.net/problem/14928) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [P14928.java](../src/BaekJoon/Math/P14928.java) |
| [15236](https://www.acmicpc.net/problem/15236) |  | py | 1 | 2023-03-01 | 2023-03-01 |  | [P15236.py](../src/BaekJoon/Math/P15236.py) |
| [15439](https://www.acmicpc.net/problem/15439) |  | java | 1 | 2021-01-14 | 2023-01-24 |  | [P15439.java](../src/BaekJoon/Math/P15439.java) |
| [15700](https://www.acmicpc.net/problem/15700) |  | java | 1 | 2022-07-23 | 2023-01-24 |  | [P15700.java](../src/BaekJoon/Math/P15700.java) |
| [15726](https://www.acmicpc.net/problem/15726) |  | java | 1 | 2022-07-24 | 2023-01-24 |  | [P15726.java](../src/BaekJoon/Math/P15726.java) |
| [15727](https://www.acmicpc.net/problem/15727) |  | java | 1 | 2020-06-03 | 2026-11-25 |  | [P15727.java](../src/BaekJoon/Math/P15727.java) |
| [15740](https://www.acmicpc.net/problem/15740) |  | java | 1 | 2019-05-07 | 2026-11-25 |  | [P15740.java](../src/BaekJoon/Math/P15740.java) |
| [15791](https://www.acmicpc.net/problem/15791) |  | py | 1 | 2023-08-05 | 2023-08-05 |  | [P15791.py](../src/BaekJoon/Math/P15791.py) |
| [15792](https://www.acmicpc.net/problem/15792) |  | java | 1 | 2019-05-07 | 2026-11-25 |  | [P15792.java](../src/BaekJoon/Math/P15792.java) |
| [15873](https://www.acmicpc.net/problem/15873) |  | java | 2 | 2019-08-27 | 2026-11-25 |  | [P15873.java](../src/BaekJoon/Math/P15873.java) [P15873_A.java](../src/BaekJoon/Math/P15873_A.java) |
| [15894](https://www.acmicpc.net/problem/15894) |  | java | 2 | 2019-09-18 | 2026-11-25 |  | [P15894.java](../src/BaekJoon/Math/P15894.java) [P15894_U.java](../src/BaekJoon/Math/P15894_U.java) |
| [15921](https://www.acmicpc.net/problem/15921) |  | java | 1 | 2022-08-10 | 2023-01-24 |  | [P15921.java](../src/BaekJoon/Math/P15921.java) |
| [16204](https://www.acmicpc.net/problem/16204) |  | java | 1 | 2022-07-28 | 2023-01-24 |  | [P16204.java](../src/BaekJoon/Math/P16204.java) |
| [16394](https://www.acmicpc.net/problem/16394) |  | java | 1 | 2019-09-18 | 2026-11-25 |  | [P16394.java](../src/BaekJoon/Math/P16394.java) |
| [16428](https://www.acmicpc.net/problem/16428) |  | java | 1 | 2020-06-01 | 2026-11-25 |  | [P16428.java](../src/BaekJoon/Math/P16428.java) |
| [16430](https://www.acmicpc.net/problem/16430) |  | java | 2 | 2019-08-27 | 2026-11-25 |  | [P16430.java](../src/BaekJoon/Math/P16430.java) [P16430_A.java](../src/BaekJoon/Math/P16430_A.java) |
| [16433](https://www.acmicpc.net/problem/16433) |  | java | 1 | 2020-01-28 | 2026-11-25 |  | [P16433.java](../src/BaekJoon/Math/P16433.java) |
| [16486](https://www.acmicpc.net/problem/16486) |  | java | 1 | 2022-07-14 | 2023-01-24 |  | [P16486.java](../src/BaekJoon/Math/P16486.java) |
| [16673](https://www.acmicpc.net/problem/16673) |  | java | 1 | 2019-09-18 | 2026-11-25 |  | [P16673.java](../src/BaekJoon/Math/P16673.java) |
| [17103](https://www.acmicpc.net/problem/17103) |  | java | 1 | 2019-09-24 | 2026-11-25 |  | [P17103.java](../src/BaekJoon/Math/P17103.java) |
| [17174](https://www.acmicpc.net/problem/17174) |  | java | 1 | 2019-05-09 | 2026-11-25 |  | [P17174.java](../src/BaekJoon/Math/P17174.java) |
| [17206](https://www.acmicpc.net/problem/17206) |  | java | 4 | 2019-05-22 | 2026-11-25 |  | [P17206.java](../src/BaekJoon/Math/P17206.java) [P17206_2.java](../src/BaekJoon/Math/P17206_2.java) [P17206_3.java](../src/BaekJoon/Math/P17206_3.java) [P17206_4.java](../src/BaekJoon/Math/P17206_4.java) |
| [17252](https://www.acmicpc.net/problem/17252) |  | java | 1 | 2019-06-03 | 2026-11-25 |  | [P17252.java](../src/BaekJoon/Math/P17252.java) |
| [17256](https://www.acmicpc.net/problem/17256) |  | java | 1 | 2022-05-29 | 2023-01-24 |  | [P17256.java](../src/BaekJoon/Math/P17256.java) |
| [17362](https://www.acmicpc.net/problem/17362) |  | java | 3 | 2019-07-31 | 2026-11-25 |  | [P17362.java](../src/BaekJoon/Math/P17362.java) [P17362_2.java](../src/BaekJoon/Math/P17362_2.java) [P17362_A.java](../src/BaekJoon/Math/P17362_A.java) |
| [17436](https://www.acmicpc.net/problem/17436) |  | java | 3 | 2019-09-08 | 2026-11-25 |  | [P17436.java](../src/BaekJoon/Math/P17436.java) [P17436_2.java](../src/BaekJoon/Math/P17436_2.java) [P17436_3.java](../src/BaekJoon/Math/P17436_3.java) |
| [17496](https://www.acmicpc.net/problem/17496) |  | java | 1 | 2019-10-05 | 2026-11-25 |  | [P17496.java](../src/BaekJoon/Math/P17496.java) |
| [17874](https://www.acmicpc.net/problem/17874) |  | java | 1 | 2020-04-17 | 2026-11-25 |  | [P17874.java](../src/BaekJoon/Math/P17874.java) |
| [17944](https://www.acmicpc.net/problem/17944) |  | py | 2 | 2023-04-16 | 2025-04-14 | Simple_Implementation | [P17944.py](../src/BaekJoon/Math/P17944.py) [P17944.py](../src/BaekJoon/Simple_Implementation/P17944.py) |
| [18005](https://www.acmicpc.net/problem/18005) |  | py | 1 | 2022-10-25 | 2022-10-25 |  | [P18005.py](../src/BaekJoon/Math/P18005.py) |
| [18096](https://www.acmicpc.net/problem/18096) |  | java | 1 | 2022-06-09 | 2026-11-25 |  | [P18096.java](../src/BaekJoon/Math/P18096.java) |
| [18108](https://www.acmicpc.net/problem/18108) |  | java | 1 | 2020-01-05 | 2026-11-25 |  | [P18108.java](../src/BaekJoon/Math/P18108.java) |
| [20492](https://www.acmicpc.net/problem/20492) |  | java | 1 | 2022-05-26 | 2026-11-25 |  | [P20492.java](../src/BaekJoon/Math/P20492.java) |
| [20499](https://www.acmicpc.net/problem/20499) |  | java | 1 | 2022-07-15 | 2023-01-24 |  | [P20499.java](../src/BaekJoon/Math/P20499.java) |
| [21185](https://www.acmicpc.net/problem/21185) |  | py | 1 | 2023-03-05 | 2023-03-05 |  | [P21185.py](../src/BaekJoon/Math/P21185.py) |
| [22193](https://www.acmicpc.net/problem/22193) |  | java | 1 | 2022-06-22 | 2023-01-24 |  | [P22193.java](../src/BaekJoon/Math/P22193.java) |
| [23530](https://www.acmicpc.net/problem/23530) |  | py | 1 | 2023-03-24 | 2023-03-24 |  | [P23530.py](../src/BaekJoon/Math/P23530.py) |
| [23825](https://www.acmicpc.net/problem/23825) |  | java | 1 | 2022-08-11 | 2023-01-24 |  | [P23825.java](../src/BaekJoon/Math/P23825.java) |
| [23832](https://www.acmicpc.net/problem/23832) |  | java | 1 | 2023-11-28 | 2023-11-28 |  | [P23832.java](../src/BaekJoon/Math/P23832.java) |
| [24309](https://www.acmicpc.net/problem/24309) |  | java | 1 | 2022-07-04 | 2023-01-24 |  | [P24309.java](../src/BaekJoon/Math/P24309.java) |
| [24313](https://www.acmicpc.net/problem/24313) |  | py | 1 | 2023-05-30 | 2023-05-30 |  | [P24313.py](../src/BaekJoon/Math/P24313.py) |
| [24736](https://www.acmicpc.net/problem/24736) |  | java | 1 | 2020-05-15 | 2023-01-24 |  | [P24736.java](../src/BaekJoon/Math/P24736.java) |
| [24860](https://www.acmicpc.net/problem/24860) |  | java | 1 | 2022-07-04 | 2023-01-24 |  | [P24860.java](../src/BaekJoon/Math/P24860.java) |
| [25191](https://www.acmicpc.net/problem/25191) |  | java | 1 | 2022-08-12 | 2023-01-24 |  | [P25191.java](../src/BaekJoon/Math/P25191.java) |
| [25345](https://www.acmicpc.net/problem/25345) |  | java | 1 | 2022-08-16 | 2023-01-24 |  | [P25345.java](../src/BaekJoon/Math/P25345.java) |
| [25629](https://www.acmicpc.net/problem/25629) |  | py | 1 | 2023-03-26 | 2023-03-26 |  | [P25629.py](../src/BaekJoon/Math/P25629.py) |
| [26148](https://www.acmicpc.net/problem/26148) |  | java | 1 | 2025-11-16 | 2025-11-16 |  | [P26148.java](../src/BaekJoon/Math/P26148.java) |
| [27465](https://www.acmicpc.net/problem/27465) |  | py | 1 | 2023-02-18 | 2023-02-18 |  | [P27465.py](../src/BaekJoon/Math/P27465.py) |
| [34010](https://www.acmicpc.net/problem/34010) |  | py | 1 | 2025-06-20 | 2025-06-20 |  | [P34010.py](../src/BaekJoon/Math/P34010.py) |

## DP

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1003](https://www.acmicpc.net/problem/1003) |  | java | 1 | 2019-05-07 | 2026-11-25 |  | [P1003.java](../src/BaekJoon/DP/P1003.java) |
| [1006](https://www.acmicpc.net/problem/1006) |  | py | 1 | 2025-06-29 | 2025-06-29 |  | [P1006.py](../src/BaekJoon/DP/P1006.py) |
| [1010](https://www.acmicpc.net/problem/1010) |  | java | 1 | 2019-05-23 | 2026-11-25 |  | [P1010.java](../src/BaekJoon/DP/P1010.java) |
| [1014](https://www.acmicpc.net/problem/1014) |  | py | 1 | 2025-02-02 | 2025-02-04 |  | [P1014.py](../src/BaekJoon/DP/P1014.py) |
| [1029](https://www.acmicpc.net/problem/1029) |  | py | 1 | 2023-07-06 | 2023-07-06 |  | [P1029.py](../src/BaekJoon/DP/P1029.py) |
| [1053](https://www.acmicpc.net/problem/1053) |  | py | 1 | 2023-08-15 | 2023-08-16 |  | [P1053.py](../src/BaekJoon/DP/P1053.py) |
| [1082](https://www.acmicpc.net/problem/1082) |  | py | 1 | 2025-08-01 | 2025-08-01 |  | [P1082.py](../src/BaekJoon/DP/P1082.py) |
| [1099](https://www.acmicpc.net/problem/1099) |  | py | 1 | 2025-07-29 | 2025-07-29 |  | [P1099.py](../src/BaekJoon/DP/P1099.py) |
| [1149](https://www.acmicpc.net/problem/1149) |  | java | 5 | 2019-07-06 | 2026-11-25 |  | [P1149.java](../src/BaekJoon/DP/P1149.java) [P1149_2.java](../src/BaekJoon/DP/P1149_2.java) [P1149_3.java](../src/BaekJoon/DP/P1149_3.java) [P1149_4.java](../src/BaekJoon/DP/P1149_4.java) [P1149_S.java](../src/BaekJoon/DP/P1149_S.java) |
| [1162](https://www.acmicpc.net/problem/1162) |  | py | 1 | 2023-07-08 | 2023-07-08 |  | [P1162.py](../src/BaekJoon/DP/P1162.py) |
| [1176](https://www.acmicpc.net/problem/1176) |  | py | 1 | 2025-09-30 | 2025-09-30 |  | [P1176.py](../src/BaekJoon/DP/P1176.py) |
| [1301](https://www.acmicpc.net/problem/1301) |  | py | 1 | 2025-09-14 | 2025-09-14 |  | [P1301.py](../src/BaekJoon/DP/P1301.py) |
| [1309](https://www.acmicpc.net/problem/1309) |  | java | 1 | 2020-09-19 | 2023-01-24 |  | [P1309.java](../src/BaekJoon/DP/P1309.java) |
| [1311](https://www.acmicpc.net/problem/1311) |  | py | 1 | 2023-07-04 | 2023-07-04 |  | [P1311.py](../src/BaekJoon/DP/P1311.py) |
| [1463](https://www.acmicpc.net/problem/1463) |  | java | 4 | 2019-05-07 | 2026-11-26 |  | [P1463.java](../src/BaekJoon/DP/P1463.java) [P1463_2.java](../src/BaekJoon/DP/P1463_2.java) [P1463_3.java](../src/BaekJoon/DP/P1463_3.java) [P1463_5/Main.java](../src/BaekJoon/DP/P1463_5/Main.java) |
| [1480](https://www.acmicpc.net/problem/1480) |  | py | 1 | 2023-09-04 | 2023-09-04 |  | [P1480.py](../src/BaekJoon/DP/P1480.py) |
| [1509](https://www.acmicpc.net/problem/1509) |  | py | 1 | 2023-06-17 | 2023-06-17 |  | [P1509.py](../src/BaekJoon/DP/P1509.py) |
| [1520](https://www.acmicpc.net/problem/1520) |  | java/py | 2 | 2025-11-10 | 2025-11-10 |  | [P1520.java](../src/BaekJoon/DP/P1520.java) [P1520.py](../src/BaekJoon/DP/P1520.py) |
| [1660](https://www.acmicpc.net/problem/1660) |  | java/py | 2 | 2019-10-20 | 2026-11-25 |  | [P1660.java](../src/BaekJoon/DP/P1660.java) [P1660.py](../src/BaekJoon/DP/P1660.py) |
| [1695](https://www.acmicpc.net/problem/1695) |  | py | 1 | 2025-12-02 | 2025-12-02 |  | [P1695.py](../src/BaekJoon/DP/P1695.py) |
| [1699](https://www.acmicpc.net/problem/1699) |  | java | 2 | 2020-09-20 | 2023-01-24 |  | [P1699.java](../src/BaekJoon/DP/P1699.java) [P1699_2.java](../src/BaekJoon/DP/P1699_2.java) |
| [1890](https://www.acmicpc.net/problem/1890) |  | java | 4 | 2019-05-08 | 2026-11-25 |  | [P1890.java](../src/BaekJoon/DP/P1890.java) [P1890_2.java](../src/BaekJoon/DP/P1890_2.java) [P1890_3.java](../src/BaekJoon/DP/P1890_3.java) [P1890_4.java](../src/BaekJoon/DP/P1890_4.java) |
| [1904](https://www.acmicpc.net/problem/1904) |  | java | 1 | 2025-09-15 | 2025-09-15 |  | [P1904.java](../src/BaekJoon/DP/P1904.java) |
| [1912](https://www.acmicpc.net/problem/1912) |  | java | 6 | 2019-09-01 | 2026-11-25 |  | [AP1912.java](../src/BaekJoon/DP/AP1912.java) [P1912_2.java](../src/BaekJoon/DP/P1912_2.java) [P1912_3.java](../src/BaekJoon/DP/P1912_3.java) [P1912_4.java](../src/BaekJoon/DP/P1912_4.java) [P1912_S.java](../src/BaekJoon/DP/P1912_S.java) [P1912_Short.java](../src/BaekJoon/DP/P1912_Short.java) |
| [1915](https://www.acmicpc.net/problem/1915) |  | java | 4 | 2019-10-20 | 2026-11-25 |  | [P1915.java](../src/BaekJoon/DP/P1915.java) [P1915_2.java](../src/BaekJoon/DP/P1915_2.java) [P1915_3.java](../src/BaekJoon/DP/P1915_3.java) [P1915_S.java](../src/BaekJoon/DP/P1915_S.java) |
| [1932](https://www.acmicpc.net/problem/1932) |  | java | 2 | 2019-07-12 | 2026-11-25 |  | [P1932.java](../src/BaekJoon/DP/P1932.java) [P1932_2.java](../src/BaekJoon/DP/P1932_2.java) |
| [1949](https://www.acmicpc.net/problem/1949) |  | py | 2 | 2025-06-11 | 2025-06-11 |  | [P1949.py](../src/BaekJoon/DP/P1949.py) [P1949_2.py](../src/BaekJoon/DP/P1949_2.py) |
| [1958](https://www.acmicpc.net/problem/1958) |  | java | 1 | 2020-02-05 | 2026-11-25 |  | [P1958.java](../src/BaekJoon/DP/P1958.java) |
| [1994](https://www.acmicpc.net/problem/1994) |  | py | 1 | 2023-08-16 | 2023-08-16 |  | [P1994.py](../src/BaekJoon/DP/P1994.py) |
| [2011](https://www.acmicpc.net/problem/2011) |  | py | 1 | 2025-10-15 | 2025-10-15 |  | [P2011.py](../src/BaekJoon/DP/P2011.py) |
| [2038](https://www.acmicpc.net/problem/2038) |  | py | 1 | 2025-03-01 | 2025-06-05 |  | [P2038.py](../src/BaekJoon/DP/P2038.py) |
| [2073](https://www.acmicpc.net/problem/2073) |  | py | 1 | 2025-10-30 | 2025-10-30 |  | [P2073.py](../src/BaekJoon/DP/P2073.py) |
| [2079](https://www.acmicpc.net/problem/2079) |  | java/py | 2 | 2019-07-20 | 2026-11-25 |  | [P2079.java](../src/BaekJoon/DP/P2079.java) [P2079.py](../src/BaekJoon/DP/P2079.py) |
| [2096](https://www.acmicpc.net/problem/2096) |  | py | 2 | 2025-01-19 | 2025-01-19 |  | [P2096.py](../src/BaekJoon/DP/P2096.py) [P2096_2.py](../src/BaekJoon/DP/P2096_2.py) |
| [2133](https://www.acmicpc.net/problem/2133) |  | py | 1 | 2025-11-09 | 2025-11-09 |  | [P2133.py](../src/BaekJoon/DP/P2133.py) |
| [2156](https://www.acmicpc.net/problem/2156) |  | java/js | 3 | 2019-08-26 | 2026-11-25 |  | [P2156.java](../src/BaekJoon/DP/P2156.java) [P2156.js](../src/BaekJoon/DP/P2156.js) [P2156_2.java](../src/BaekJoon/DP/P2156_2.java) |
| [2193](https://www.acmicpc.net/problem/2193) |  | py | 1 | 2025-07-10 | 2025-07-10 |  | [P2193.py](../src/BaekJoon/DP/P2193.py) |
| [2225](https://www.acmicpc.net/problem/2225) |  | py | 1 | 2025-07-09 | 2025-07-09 |  | [P2225.py](../src/BaekJoon/DP/P2225.py) |
| [2240](https://www.acmicpc.net/problem/2240) |  | java | 2 | 2026-11-30 | 2026-11-30 |  | [P2240/Main.java](../src/BaekJoon/DP/P2240/Main.java) [P2240_2/Main.java](../src/BaekJoon/DP/P2240_2/Main.java) |
| [2293](https://www.acmicpc.net/problem/2293) |  | java | 1 | 2020-02-07 | 2026-11-25 |  | [P2293.java](../src/BaekJoon/DP/P2293.java) |
| [2294](https://www.acmicpc.net/problem/2294) |  | java | 1 | 2020-02-07 | 2026-11-25 |  | [P2294.java](../src/BaekJoon/DP/P2294.java) |
| [2320](https://www.acmicpc.net/problem/2320) |  | py | 1 | 2023-09-07 | 2023-09-07 |  | [P2320.py](../src/BaekJoon/DP/P2320.py) |
| [2342](https://www.acmicpc.net/problem/2342) |  | java | 1 | 2025-11-14 | 2025-11-14 |  | [P2342.java](../src/BaekJoon/DP/P2342.java) |
| [2449](https://www.acmicpc.net/problem/2449) |  | java | 1 | 2019-04-29 | 2026-11-25 |  | [P2449.java](../src/BaekJoon/DP/P2449.java) |
| [2482](https://www.acmicpc.net/problem/2482) |  | py | 1 | 2025-11-28 | 2025-11-29 |  | [P2482.py](../src/BaekJoon/DP/P2482.py) |
| [2491](https://www.acmicpc.net/problem/2491) |  | py | 1 | 2025-07-15 | 2025-07-15 |  | [P2491.py](../src/BaekJoon/DP/P2491.py) |
| [2494](https://www.acmicpc.net/problem/2494) |  | java | 2 | 2023-03-05 | 2023-03-05 |  | [P2494.java](../src/BaekJoon/DP/P2494.java) [P2494_C.java](../src/BaekJoon/DP/P2494_C.java) |
| [2515](https://www.acmicpc.net/problem/2515) |  | py | 2 | 2025-02-23 | 2025-06-04 |  | [P2515.py](../src/BaekJoon/DP/P2515.py) [P2515_S.py](../src/BaekJoon/DP/P2515_S.py) |
| [2533](https://www.acmicpc.net/problem/2533) |  | py | 1 | 2023-02-17 | 2023-02-17 |  | [P2533.py](../src/BaekJoon/DP/P2533.py) |
| [2565](https://www.acmicpc.net/problem/2565) |  | java | 1 | 2020-01-07 | 2026-11-25 |  | [P2565.java](../src/BaekJoon/DP/P2565.java) |
| [2579](https://www.acmicpc.net/problem/2579) |  | java | 9 | 2019-05-22 | 2026-11-30 |  | [P2579.java](../src/BaekJoon/DP/P2579.java) [P2579_2.java](../src/BaekJoon/DP/P2579_2.java) [P2579_3.java](../src/BaekJoon/DP/P2579_3.java) [P2579_4.java](../src/BaekJoon/DP/P2579_4.java) [P2579_5.java](../src/BaekJoon/DP/P2579_5.java) [P2579_6.java](../src/BaekJoon/DP/P2579_6.java) [P2579_7/Main.java](../src/BaekJoon/DP/P2579_7/Main.java) [P2579_8/Main.java](../src/BaekJoon/DP/P2579_8/Main.java) [P2579_C.java](../src/BaekJoon/DP/P2579_C.java) |
| [2618](https://www.acmicpc.net/problem/2618) |  | java | 1 | 2023-03-01 | 2023-03-01 |  | [P2618.java](../src/BaekJoon/DP/P2618.java) |
| [2629](https://www.acmicpc.net/problem/2629) |  | py | 1 | 2025-11-13 | 2025-11-13 |  | [P2629.py](../src/BaekJoon/DP/P2629.py) |
| [2631](https://www.acmicpc.net/problem/2631) |  | java | 1 | 2022-07-13 | 2023-01-24 |  | [P2631.java](../src/BaekJoon/DP/P2631.java) |
| [2637](https://www.acmicpc.net/problem/2637) |  | py | 2 | 2025-06-12 | 2025-06-12 |  | [P2637.py](../src/BaekJoon/DP/P2637.py) [P2637_S.py](../src/BaekJoon/DP/P2637_S.py) |
| [2670](https://www.acmicpc.net/problem/2670) |  | py | 1 | 2025-07-16 | 2025-07-16 |  | [P2670.py](../src/BaekJoon/DP/P2670.py) |
| [2718](https://www.acmicpc.net/problem/2718) |  | py | 1 | 2023-07-01 | 2023-07-01 |  | [P2718.py](../src/BaekJoon/DP/P2718.py) |
| [2747](https://www.acmicpc.net/problem/2747) |  | java | 1 | 2019-05-19 | 2026-11-25 |  | [P2747.java](../src/BaekJoon/DP/P2747.java) |
| [2748](https://www.acmicpc.net/problem/2748) |  | java | 1 | 2019-05-19 | 2026-11-25 |  | [P2748.java](../src/BaekJoon/DP/P2748.java) |
| [2775](https://www.acmicpc.net/problem/2775) |  | java | 1 | 2019-04-29 | 2026-11-25 |  | [P2775.java](../src/BaekJoon/DP/P2775.java) |
| [2839](https://www.acmicpc.net/problem/2839) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [Q2839.java](../src/BaekJoon/DP/Q2839.java) |
| [4198](https://www.acmicpc.net/problem/4198) |  | py | 1 | 2023-08-30 | 2023-08-30 |  | [P4198.py](../src/BaekJoon/DP/P4198.py) |
| [5573](https://www.acmicpc.net/problem/5573) |  | java | 2 | 2020-01-08 | 2026-11-25 |  | [P5573.java](../src/BaekJoon/DP/P5573.java) [P5573_2.java](../src/BaekJoon/DP/P5573_2.java) |
| [5582](https://www.acmicpc.net/problem/5582) |  | java | 2 | 2020-02-05 | 2026-11-25 |  | [P5582.java](../src/BaekJoon/DP/P5582.java) [P5582_2.java](../src/BaekJoon/DP/P5582_2.java) |
| [6221](https://www.acmicpc.net/problem/6221) |  | java | 1 | 2022-07-13 | 2023-01-24 |  | [P6221.java](../src/BaekJoon/DP/P6221.java) |
| [6988](https://www.acmicpc.net/problem/6988) |  | py | 1 | 2023-08-24 | 2023-08-24 |  | [P6988.py](../src/BaekJoon/DP/P6988.py) |
| [7579](https://www.acmicpc.net/problem/7579) |  | py | 2 | 2025-11-12 | 2025-11-12 |  | [P7579.py](../src/BaekJoon/DP/P7579.py) [P7579_2.py](../src/BaekJoon/DP/P7579_2.py) |
| [7976](https://www.acmicpc.net/problem/7976) |  | py | 4 | 2025-05-14 | 2025-05-14 |  | [P7976.py](../src/BaekJoon/DP/P7976.py) [P7976_2.py](../src/BaekJoon/DP/P7976_2.py) [P7976_3.py](../src/BaekJoon/DP/P7976_3.py) [P7976_4.py](../src/BaekJoon/DP/P7976_4.py) |
| [8895](https://www.acmicpc.net/problem/8895) |  | java | 1 | 2023-07-28 | 2023-07-29 |  | [P8895.java](../src/BaekJoon/DP/P8895.java) |
| [9084](https://www.acmicpc.net/problem/9084) |  | java | 3 | 2020-01-10 | 2026-11-25 |  | [P9084.java](../src/BaekJoon/DP/P9084.java) [P9084_2.java](../src/BaekJoon/DP/P9084_2.java) [P9084_3.java](../src/BaekJoon/DP/P9084_3.java) |
| [9095](https://www.acmicpc.net/problem/9095) |  | java | 1 | 2023-01-24 | 2026-11-25 |  | [P9095.java](../src/BaekJoon/DP/P9095.java) |
| [9251](https://www.acmicpc.net/problem/9251) |  | java | 6 | 2019-09-18 | 2026-11-25 |  | [P9251.java](../src/BaekJoon/DP/P9251.java) [P9251_2.java](../src/BaekJoon/DP/P9251_2.java) [P9251_3.java](../src/BaekJoon/DP/P9251_3.java) [P9251_4.java](../src/BaekJoon/DP/P9251_4.java) [P9251_5.java](../src/BaekJoon/DP/P9251_5.java) [P9251_6.java](../src/BaekJoon/DP/P9251_6.java) |
| [9252](https://www.acmicpc.net/problem/9252) |  | java | 1 | 2020-02-05 | 2026-11-25 |  | [P9252.java](../src/BaekJoon/DP/P9252.java) |
| [9461](https://www.acmicpc.net/problem/9461) |  | java | 2 | 2020-01-08 | 2026-11-25 |  | [P9461.java](../src/BaekJoon/DP/P9461.java) [P9461_Q.java](../src/BaekJoon/DP/P9461_Q.java) |
| [9465](https://www.acmicpc.net/problem/9465) |  | java | 3 | 2020-02-02 | 2026-11-25 |  | [P9465.java](../src/BaekJoon/DP/P9465.java) [P9465_2.java](../src/BaekJoon/DP/P9465_2.java) [P9465_C.java](../src/BaekJoon/DP/P9465_C.java) |
| [9507](https://www.acmicpc.net/problem/9507) |  | java | 2 | 2020-01-10 | 2026-11-25 |  | [P9507.java](../src/BaekJoon/DP/P9507.java) [P9507_2.java](../src/BaekJoon/DP/P9507_2.java) |
| [9625](https://www.acmicpc.net/problem/9625) |  | py | 1 | 2023-05-10 | 2023-05-10 |  | [P9625.py](../src/BaekJoon/DP/P9625.py) |
| [9656](https://www.acmicpc.net/problem/9656) |  | py | 1 | 2025-06-21 | 2025-06-21 |  | [P9656.py](../src/BaekJoon/DP/P9656.py) |
| [9711](https://www.acmicpc.net/problem/9711) |  | java | 1 | 2020-05-14 | 2026-11-25 |  | [P9711.java](../src/BaekJoon/DP/P9711.java) |
| [10160](https://www.acmicpc.net/problem/10160) |  | py | 1 | 2023-08-09 | 2023-08-09 |  | [P10160.py](../src/BaekJoon/DP/P10160.py) |
| [10211](https://www.acmicpc.net/problem/10211) |  | py | 1 | 2025-07-18 | 2025-07-18 |  | [P10211.py](../src/BaekJoon/DP/P10211.py) |
| [10826](https://www.acmicpc.net/problem/10826) |  | java | 1 | 2019-05-19 | 2026-11-25 |  | [P10826.java](../src/BaekJoon/DP/P10826.java) |
| [10844](https://www.acmicpc.net/problem/10844) |  | java | 2 | 2019-10-13 | 2026-11-25 |  | [P10844.java](../src/BaekJoon/DP/P10844.java) [P10844_S.java](../src/BaekJoon/DP/P10844_S.java) |
| [10942](https://www.acmicpc.net/problem/10942) |  | java | 1 | 2019-07-20 | 2026-11-25 |  | [P10942.java](../src/BaekJoon/DP/P10942.java) |
| [11048](https://www.acmicpc.net/problem/11048) |  | java | 2 | 2019-10-19 | 2026-11-25 |  | [P11048.java](../src/BaekJoon/DP/P11048.java) [P11048_U.java](../src/BaekJoon/DP/P11048_U.java) |
| [11049](https://www.acmicpc.net/problem/11049) |  | java | 1 | 2020-08-30 | 2025-11-11 |  | [P11049.java](../src/BaekJoon/DP/P11049.java) |
| [11051](https://www.acmicpc.net/problem/11051) |  | java | 1 | 2019-10-12 | 2026-11-25 |  | [P11051.java](../src/BaekJoon/DP/P11051.java) |
| [11052](https://www.acmicpc.net/problem/11052) |  | java | 3 | 2020-02-01 | 2026-11-25 |  | [P11052.java](../src/BaekJoon/DP/P11052.java) [P11052_2.java](../src/BaekJoon/DP/P11052_2.java) [P11052_3.java](../src/BaekJoon/DP/P11052_3.java) |
| [11054](https://www.acmicpc.net/problem/11054) |  | py | 1 | 2025-11-07 | 2026-11-25 |  | [P11054.py](../src/BaekJoon/DP/P11054.py) |
| [11055](https://www.acmicpc.net/problem/11055) |  | java | 2 | 2019-08-21 | 2026-11-25 |  | [P11055.java](../src/BaekJoon/DP/P11055.java) [P11055_2.java](../src/BaekJoon/DP/P11055_2.java) |
| [11062](https://www.acmicpc.net/problem/11062) |  | java | 2 | 2020-01-01 | 2026-11-25 |  | [P11062.java](../src/BaekJoon/DP/P11062.java) [P11062_2.java](../src/BaekJoon/DP/P11062_2.java) |
| [11066](https://www.acmicpc.net/problem/11066) |  | java | 7 | 2019-10-17 | 2026-11-25 |  | [P11066.java](../src/BaekJoon/DP/P11066.java) [P11066_2.java](../src/BaekJoon/DP/P11066_2.java) [P11066_3.java](../src/BaekJoon/DP/P11066_3.java) [P11066_4.java](../src/BaekJoon/DP/P11066_4.java) [P11066_5.java](../src/BaekJoon/DP/P11066_5.java) [P11066_T.java](../src/BaekJoon/DP/P11066_T.java) [P11066_T2.java](../src/BaekJoon/DP/P11066_T2.java) |
| [11402](https://www.acmicpc.net/problem/11402) |  | java | 1 | 2020-05-11 | 2026-11-25 |  | [P11402.java](../src/BaekJoon/DP/P11402.java) |
| [11660](https://www.acmicpc.net/problem/11660) |  | py | 1 | 2025-07-11 | 2025-07-11 |  | [P11660.py](../src/BaekJoon/DP/P11660.py) |
| [11722](https://www.acmicpc.net/problem/11722) |  | java | 2 | 2019-10-23 | 2026-11-25 |  | [P11722.java](../src/BaekJoon/DP/P11722.java) [P11722_U.java](../src/BaekJoon/DP/P11722_U.java) |
| [11726](https://www.acmicpc.net/problem/11726) |  | java | 1 | 2020-01-27 | 2026-11-25 |  | [P11726.java](../src/BaekJoon/DP/P11726.java) |
| [11727](https://www.acmicpc.net/problem/11727) |  | java | 1 | 2020-01-27 | 2026-11-25 |  | [P11727.java](../src/BaekJoon/DP/P11727.java) |
| [11909](https://www.acmicpc.net/problem/11909) |  | py | 2 | 2025-04-15 | 2025-04-15 | Dijkstra | [P11909_2.py](../src/BaekJoon/DP/P11909_2.py) [P11909.py](../src/BaekJoon/Dijkstra/P11909.py) |
| [12355](https://www.acmicpc.net/problem/12355) |  | java | 1 | 2022-07-13 | 2023-01-24 |  | [P12355.java](../src/BaekJoon/DP/P12355.java) |
| [12852](https://www.acmicpc.net/problem/12852) |  | java | 1 | 2026-11-26 | 2026-11-26 |  | [P12852/Main.java](../src/BaekJoon/DP/P12852/Main.java) |
| [12865](https://www.acmicpc.net/problem/12865) |  | py | 1 | 2023-06-06 | 2023-06-06 |  | [P12865.py](../src/BaekJoon/DP/P12865.py) |
| [12872](https://www.acmicpc.net/problem/12872) |  | py | 1 | 2023-08-20 | 2023-08-20 |  | [P12872.py](../src/BaekJoon/DP/P12872.py) |
| [12969](https://www.acmicpc.net/problem/12969) |  | py | 1 | 2023-08-17 | 2023-08-18 |  | [P12969.py](../src/BaekJoon/DP/P12969.py) |
| [13301](https://www.acmicpc.net/problem/13301) |  | py | 1 | 2023-05-15 | 2023-05-15 |  | [P13301.py](../src/BaekJoon/DP/P13301.py) |
| [13392](https://www.acmicpc.net/problem/13392) |  | py | 1 | 2023-08-02 | 2023-08-02 |  | [P13392.py](../src/BaekJoon/DP/P13392.py) |
| [13398](https://www.acmicpc.net/problem/13398) |  | java | 1 | 2026-11-30 | 2026-11-30 |  | [P13398/Main.java](../src/BaekJoon/DP/P13398/Main.java) |
| [13699](https://www.acmicpc.net/problem/13699) |  | java | 1 | 2022-07-08 | 2023-01-24 |  | [P13699.java](../src/BaekJoon/DP/P13699.java) |
| [14002](https://www.acmicpc.net/problem/14002) |  | java | 5 | 2019-09-25 | 2026-11-25 |  | [P14002.java](../src/BaekJoon/DP/P14002.java) [P14002_2.java](../src/BaekJoon/DP/P14002_2.java) [P14002_3.java](../src/BaekJoon/DP/P14002_3.java) [P14002_4.java](../src/BaekJoon/DP/P14002_4.java) [P14002_5.java](../src/BaekJoon/DP/P14002_5.java) |
| [14501](https://www.acmicpc.net/problem/14501) |  | java | 5 | 2020-01-09 | 2026-11-25 |  | [P14501.java](../src/BaekJoon/DP/P14501.java) [P14501_2.java](../src/BaekJoon/DP/P14501_2.java) [P14501_3.java](../src/BaekJoon/DP/P14501_3.java) [P14501_B.java](../src/BaekJoon/DP/P14501_B.java) [P14501_C.java](../src/BaekJoon/DP/P14501_C.java) |
| [14606](https://www.acmicpc.net/problem/14606) |  | py | 1 | 2025-06-23 | 2025-06-23 |  | [P14606.py](../src/BaekJoon/DP/P14606.py) |
| [14607](https://www.acmicpc.net/problem/14607) |  | py | 1 | 2025-02-11 | 2025-02-12 |  | [P14607.py](../src/BaekJoon/DP/P14607.py) |
| [14916](https://www.acmicpc.net/problem/14916) |  | py | 1 | 2023-05-07 | 2023-05-07 |  | [P14916.py](../src/BaekJoon/DP/P14916.py) |
| [15483](https://www.acmicpc.net/problem/15483) |  | java | 3 | 2019-10-13 | 2026-11-25 |  | [P15483.java](../src/BaekJoon/DP/P15483.java) [P15483_2.java](../src/BaekJoon/DP/P15483_2.java) [P15483_S.java](../src/BaekJoon/DP/P15483_S.java) |
| [15560](https://www.acmicpc.net/problem/15560) |  | java | 2 | 2021-01-30 | 2026-11-25 |  | [P15560.java](../src/BaekJoon/DP/P15560.java) [P15560_2.java](../src/BaekJoon/DP/P15560_2.java) |
| [15624](https://www.acmicpc.net/problem/15624) |  | java | 1 | 2019-05-19 | 2026-11-25 |  | [P15624.java](../src/BaekJoon/DP/P15624.java) |
| [16395](https://www.acmicpc.net/problem/16395) |  | java | 1 | 2020-05-11 | 2026-11-25 |  | [P16395.java](../src/BaekJoon/DP/P16395.java) |
| [16639](https://www.acmicpc.net/problem/16639) |  | py | 1 | 2023-08-14 | 2023-08-14 |  | [P16639.py](../src/BaekJoon/DP/P16639.py) |
| [16991](https://www.acmicpc.net/problem/16991) |  | py | 1 | 2023-07-29 | 2023-07-29 |  | [P16991.py](../src/BaekJoon/DP/P16991.py) |
| [17175](https://www.acmicpc.net/problem/17175) |  | java | 1 | 2019-05-09 | 2026-11-25 |  | [P17175.java](../src/BaekJoon/DP/P17175.java) |
| [17212](https://www.acmicpc.net/problem/17212) |  | java | 3 | 2019-10-04 | 2026-11-25 |  | [P17212.java](../src/BaekJoon/DP/P17212.java) [P17212_2.java](../src/BaekJoon/DP/P17212_2.java) [P17212_3.java](../src/BaekJoon/DP/P17212_3.java) |
| [17404](https://www.acmicpc.net/problem/17404) |  | py | 1 | 2025-11-08 | 2025-11-08 |  | [P17404.py](../src/BaekJoon/DP/P17404.py) |
| [17498](https://www.acmicpc.net/problem/17498) |  | java | 1 | 2019-10-05 | 2026-11-25 |  | [P17498.java](../src/BaekJoon/DP/P17498.java) |
| [18353](https://www.acmicpc.net/problem/18353) |  | java | 1 | 2022-07-13 | 2023-01-24 |  | [P18353.java](../src/BaekJoon/DP/P18353.java) |
| [19621](https://www.acmicpc.net/problem/19621) |  | java | 1 | 2021-01-15 | 2023-01-24 |  | [P19621.java](../src/BaekJoon/DP/P19621.java) |
| [19622](https://www.acmicpc.net/problem/19622) |  | java | 1 | 2021-01-16 | 2023-01-24 |  | [P19622.java](../src/BaekJoon/DP/P19622.java) |
| [19947](https://www.acmicpc.net/problem/19947) |  | py | 1 | 2025-02-13 | 2025-02-15 |  | [P19947.py](../src/BaekJoon/DP/P19947.py) |
| [20500](https://www.acmicpc.net/problem/20500) |  | java | 3 | 2022-07-07 | 2023-01-24 |  | [P20500.java](../src/BaekJoon/DP/P20500.java) [P20500_C.java](../src/BaekJoon/DP/P20500_C.java) [P20500_N.java](../src/BaekJoon/DP/P20500_N.java) |
| [22114](https://www.acmicpc.net/problem/22114) |  | java | 1 | 2021-10-24 | 2026-11-25 |  | [P22114.java](../src/BaekJoon/DP/P22114.java) |
| [24416](https://www.acmicpc.net/problem/24416) |  | py | 1 | 2025-06-13 | 2025-06-13 |  | [P24416.py](../src/BaekJoon/DP/P24416.py) |
| [25378](https://www.acmicpc.net/problem/25378) |  | py | 1 | 2023-09-01 | 2023-09-01 |  | [P25378.py](../src/BaekJoon/DP/P25378.py) |

## String

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1013](https://www.acmicpc.net/problem/1013) |  | py | 1 | 2025-07-03 | 2025-07-03 |  | [P1013.py](../src/BaekJoon/String/P1013.py) |
| [1032](https://www.acmicpc.net/problem/1032) |  | java | 1 | 2019-07-17 | 2026-11-25 |  | [P1032.java](../src/BaekJoon/String/P1032.java) |
| [1100](https://www.acmicpc.net/problem/1100) |  | java | 1 | 2019-07-17 | 2026-11-25 |  | [P1100.java](../src/BaekJoon/String/P1100.java) |
| [1152](https://www.acmicpc.net/problem/1152) |  | java | 1 | 2019-04-29 | 2026-11-25 |  | [P1152.java](../src/BaekJoon/String/P1152.java) |
| [1157](https://www.acmicpc.net/problem/1157) |  | java | 1 | 2019-04-29 | 2026-11-25 |  | [P1157.java](../src/BaekJoon/String/P1157.java) |
| [1159](https://www.acmicpc.net/problem/1159) |  | java | 1 | 2019-05-23 | 2026-11-25 |  | [P1159.java](../src/BaekJoon/String/P1159.java) |
| [1212](https://www.acmicpc.net/problem/1212) |  | java | 3 | 2019-07-17 | 2026-11-25 |  | [P1212.java](../src/BaekJoon/String/P1212.java) [P1212_2.java](../src/BaekJoon/String/P1212_2.java) [P1212_3.java](../src/BaekJoon/String/P1212_3.java) |
| [1225](https://www.acmicpc.net/problem/1225) |  | java | 3 | 2020-05-07 | 2026-11-25 |  | [P1225.java](../src/BaekJoon/String/P1225.java) [P1225_2.java](../src/BaekJoon/String/P1225_2.java) [P1225_3.java](../src/BaekJoon/String/P1225_3.java) |
| [1254](https://www.acmicpc.net/problem/1254) |  | java | 1 | 2020-08-27 | 2023-01-24 |  | [P1254.java](../src/BaekJoon/String/P1254.java) |
| [1259](https://www.acmicpc.net/problem/1259) |  | java | 1 | 2019-09-13 | 2026-11-25 |  | [P1259.java](../src/BaekJoon/String/P1259.java) |
| [1264](https://www.acmicpc.net/problem/1264) |  | java | 2 | 2020-02-28 | 2026-11-25 |  | [P1264.java](../src/BaekJoon/String/P1264.java) [P1264_2.java](../src/BaekJoon/String/P1264_2.java) |
| [1305](https://www.acmicpc.net/problem/1305) |  | java | 3 | 2021-03-08 | 2023-01-24 |  | [KMP/P1305.java](../src/BaekJoon/String/KMP/P1305.java) [KMP/P1305_2.java](../src/BaekJoon/String/KMP/P1305_2.java) [KMP/P1305_3.java](../src/BaekJoon/String/KMP/P1305_3.java) |
| [1316](https://www.acmicpc.net/problem/1316) |  | java | 1 | 2019-04-29 | 2026-11-25 |  | [P1316.java](../src/BaekJoon/String/P1316.java) |
| [1357](https://www.acmicpc.net/problem/1357) |  | java | 1 | 2019-05-23 | 2026-11-25 |  | [P1357.java](../src/BaekJoon/String/P1357.java) |
| [1371](https://www.acmicpc.net/problem/1371) |  | java | 1 | 2020-02-07 | 2026-11-25 |  | [P1371.java](../src/BaekJoon/String/P1371.java) |
| [1373](https://www.acmicpc.net/problem/1373) |  | java | 1 | 2019-07-17 | 2026-11-25 |  | [P1373.java](../src/BaekJoon/String/P1373.java) |
| [1501](https://www.acmicpc.net/problem/1501) |  | py | 1 | 2025-08-09 | 2025-08-09 |  | [P1501.py](../src/BaekJoon/String/P1501.py) |
| [1543](https://www.acmicpc.net/problem/1543) |  | py | 1 | 2025-06-14 | 2025-06-15 |  | [P1543.py](../src/BaekJoon/String/P1543.py) |
| [1701](https://www.acmicpc.net/problem/1701) |  | java | 2 | 2022-07-21 | 2023-01-24 |  | [KMP/P1701.java](../src/BaekJoon/String/KMP/P1701.java) [KMP/P1701_2.java](../src/BaekJoon/String/KMP/P1701_2.java) |
| [1786](https://www.acmicpc.net/problem/1786) |  | java | 1 | 2021-03-10 | 2023-01-24 |  | [KMP/P1786.java](../src/BaekJoon/String/KMP/P1786.java) |
| [2495](https://www.acmicpc.net/problem/2495) |  | java | 1 | 2020-05-09 | 2026-11-25 |  | [P2495.java](../src/BaekJoon/String/P2495.java) |
| [2608](https://www.acmicpc.net/problem/2608) |  | java | 2 | 2020-08-26 | 2023-01-24 |  | [P2608.java](../src/BaekJoon/String/P2608.java) [P2608_2.java](../src/BaekJoon/String/P2608_2.java) |
| [2675](https://www.acmicpc.net/problem/2675) |  | java | 1 | 2019-04-29 | 2026-11-25 |  | [P2675.java](../src/BaekJoon/String/P2675.java) |
| [2711](https://www.acmicpc.net/problem/2711) |  | java | 1 | 2020-04-30 | 2026-11-25 |  | [P2711.java](../src/BaekJoon/String/P2711.java) |
| [2743](https://www.acmicpc.net/problem/2743) |  | java | 1 | 2019-08-20 | 2026-11-25 |  | [P2743.java](../src/BaekJoon/String/P2743.java) |
| [2744](https://www.acmicpc.net/problem/2744) |  | java | 1 | 2019-08-20 | 2026-11-25 |  | [P2744.java](../src/BaekJoon/String/P2744.java) |
| [2745](https://www.acmicpc.net/problem/2745) |  | java | 1 | 2020-01-14 | 2026-11-25 |  | [P2745.java](../src/BaekJoon/String/P2745.java) |
| [2754](https://www.acmicpc.net/problem/2754) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [P2754.java](../src/BaekJoon/String/P2754.java) |
| [2789](https://www.acmicpc.net/problem/2789) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [P2789.java](../src/BaekJoon/String/P2789.java) |
| [2804](https://www.acmicpc.net/problem/2804) |  | java | 1 | 2019-10-26 | 2026-11-25 |  | [P2804.java](../src/BaekJoon/String/P2804.java) |
| [2857](https://www.acmicpc.net/problem/2857) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [P2857.java](../src/BaekJoon/String/P2857.java) |
| [2902](https://www.acmicpc.net/problem/2902) |  | java | 1 | 2019-05-07 | 2026-11-25 |  | [P2902.java](../src/BaekJoon/String/P2902.java) |
| [2935](https://www.acmicpc.net/problem/2935) |  | java | 2 | 2022-05-23 | 2026-11-25 |  | [P2935.java](../src/BaekJoon/String/P2935.java) [P2935_S.java](../src/BaekJoon/String/P2935_S.java) |
| [2941](https://www.acmicpc.net/problem/2941) |  | java | 2 | 2019-04-29 | 2026-11-25 |  | [P2941.java](../src/BaekJoon/String/P2941.java) [P2941_RE.java](../src/BaekJoon/String/P2941_RE.java) |
| [2998](https://www.acmicpc.net/problem/2998) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [P2998.java](../src/BaekJoon/String/P2998.java) |
| [3023](https://www.acmicpc.net/problem/3023) |  | java | 3 | 2019-11-15 | 2026-11-25 |  | [P3023.java](../src/BaekJoon/String/P3023.java) [P3023_2.java](../src/BaekJoon/String/P3023_2.java) [P3023_3.java](../src/BaekJoon/String/P3023_3.java) |
| [3029](https://www.acmicpc.net/problem/3029) |  | java | 1 | 2020-01-15 | 2026-11-25 |  | [P3029.java](../src/BaekJoon/String/P3029.java) |
| [3059](https://www.acmicpc.net/problem/3059) |  | java | 1 | 2020-01-23 | 2026-11-25 |  | [P3059.java](../src/BaekJoon/String/P3059.java) |
| [3449](https://www.acmicpc.net/problem/3449) |  | java | 1 | 2020-01-23 | 2026-11-25 |  | [P3449.java](../src/BaekJoon/String/P3449.java) |
| [3613](https://www.acmicpc.net/problem/3613) |  | java | 1 | 2020-01-15 | 2026-11-25 |  | [P3613.java](../src/BaekJoon/String/P3613.java) |
| [4354](https://www.acmicpc.net/problem/4354) |  | java | 3 | 2019-09-08 | 2026-11-25 | KMP | [P4354.java](../src/BaekJoon/KMP/P4354.java) [KMP/P4354.java](../src/BaekJoon/String/KMP/P4354.java) [KMP/P4354_C.java](../src/BaekJoon/String/KMP/P4354_C.java) |
| [4470](https://www.acmicpc.net/problem/4470) |  | java | 1 | 2019-12-07 | 2026-11-25 |  | [P4470.java](../src/BaekJoon/String/P4470.java) |
| [4613](https://www.acmicpc.net/problem/4613) |  | java | 1 | 2019-09-08 | 2026-11-25 |  | [P4613.java](../src/BaekJoon/String/P4613.java) |
| [4999](https://www.acmicpc.net/problem/4999) |  | java | 1 | 2020-01-28 | 2026-11-25 |  | [P4999.java](../src/BaekJoon/String/P4999.java) |
| [5026](https://www.acmicpc.net/problem/5026) |  | java | 1 | 2019-09-08 | 2026-11-25 |  | [P5026.java](../src/BaekJoon/String/P5026.java) |
| [5218](https://www.acmicpc.net/problem/5218) |  | java | 1 | 2019-09-18 | 2026-11-25 |  | [P5218.java](../src/BaekJoon/String/P5218.java) |
| [5524](https://www.acmicpc.net/problem/5524) |  | java | 1 | 2019-08-31 | 2026-11-25 |  | [P5524.java](../src/BaekJoon/String/P5524.java) |
| [5525](https://www.acmicpc.net/problem/5525) |  | java | 2 | 2019-08-31 | 2026-11-25 |  | [P5525.java](../src/BaekJoon/String/P5525.java) [P5525_C.java](../src/BaekJoon/String/P5525_C.java) |
| [5586](https://www.acmicpc.net/problem/5586) |  | java | 1 | 2019-12-13 | 2026-11-25 |  | [P5586.java](../src/BaekJoon/String/P5586.java) |
| [5598](https://www.acmicpc.net/problem/5598) |  | java | 1 | 2019-08-23 | 2026-11-25 |  | [P5598.java](../src/BaekJoon/String/P5598.java) |
| [5656](https://www.acmicpc.net/problem/5656) |  | java | 1 | 2019-09-08 | 2026-11-25 |  | [P5656.java](../src/BaekJoon/String/P5656.java) |
| [5988](https://www.acmicpc.net/problem/5988) |  | java | 1 | 2019-08-31 | 2026-11-25 |  | [P5988.java](../src/BaekJoon/String/P5988.java) |
| [7567](https://www.acmicpc.net/problem/7567) |  | java | 1 | 2020-04-26 | 2026-11-25 |  | [P7567.java](../src/BaekJoon/String/P7567.java) |
| [7575](https://www.acmicpc.net/problem/7575) |  | java | 1 | 2021-06-11 | 2023-01-24 |  | [KMP/P7575.java](../src/BaekJoon/String/KMP/P7575.java) |
| [7790](https://www.acmicpc.net/problem/7790) |  | java | 1 | 2020-02-25 | 2026-11-25 |  | [P7790.java](../src/BaekJoon/String/P7790.java) |
| [8545](https://www.acmicpc.net/problem/8545) |  | java | 1 | 2022-07-02 | 2023-01-24 |  | [P8545.java](../src/BaekJoon/String/P8545.java) |
| [8595](https://www.acmicpc.net/problem/8595) |  | java | 1 | 2020-05-18 | 2023-01-24 |  | [P8595.java](../src/BaekJoon/String/P8595.java) |
| [8958](https://www.acmicpc.net/problem/8958) |  | java | 1 | 2019-04-29 | 2026-11-25 |  | [P8958.java](../src/BaekJoon/String/P8958.java) |
| [9086](https://www.acmicpc.net/problem/9086) |  | java | 1 | 2022-06-05 | 2023-01-24 |  | [P9086.java](../src/BaekJoon/String/P9086.java) |
| [9093](https://www.acmicpc.net/problem/9093) |  | java | 1 | 2019-11-15 | 2026-11-25 |  | [P9093.java](../src/BaekJoon/String/P9093.java) |
| [9249](https://www.acmicpc.net/problem/9249) |  | java | 1 | 2020-07-26 | 2023-01-24 |  | [P9249.java](../src/BaekJoon/String/P9249.java) |
| [9253](https://www.acmicpc.net/problem/9253) |  | java | 2 | 2021-06-11 | 2023-01-24 |  | [KMP/P9253.java](../src/BaekJoon/String/KMP/P9253.java) [KMP/P9253_2.java](../src/BaekJoon/String/KMP/P9253_2.java) |
| [9933](https://www.acmicpc.net/problem/9933) |  | java | 3 | 2020-08-19 | 2023-01-24 |  | [P9933.java](../src/BaekJoon/String/P9933.java) [P9933_2.java](../src/BaekJoon/String/P9933_2.java) [P9933_3.java](../src/BaekJoon/String/P9933_3.java) |
| [10102](https://www.acmicpc.net/problem/10102) |  | java | 1 | 2019-09-18 | 2026-11-25 |  | [P10102.java](../src/BaekJoon/String/P10102.java) |
| [10173](https://www.acmicpc.net/problem/10173) |  | java | 1 | 2019-07-20 | 2026-11-25 |  | [P10173.java](../src/BaekJoon/String/P10173.java) |
| [10174](https://www.acmicpc.net/problem/10174) |  | java | 1 | 2019-07-20 | 2026-11-25 |  | [P10174.java](../src/BaekJoon/String/P10174.java) |
| [10769](https://www.acmicpc.net/problem/10769) |  | java | 1 | 2020-01-01 | 2026-11-25 |  | [P10769.java](../src/BaekJoon/String/P10769.java) |
| [10798](https://www.acmicpc.net/problem/10798) |  | java | 3 | 2020-01-31 | 2026-11-25 |  | [P10798.java](../src/BaekJoon/String/P10798.java) [P10798_2.java](../src/BaekJoon/String/P10798_2.java) [P10798_S.java](../src/BaekJoon/String/P10798_S.java) |
| [10808](https://www.acmicpc.net/problem/10808) |  | java | 1 | 2019-07-20 | 2026-11-25 |  | [P10808.java](../src/BaekJoon/String/P10808.java) |
| [10809](https://www.acmicpc.net/problem/10809) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [Q10809.java](../src/BaekJoon/String/Q10809.java) |
| [10820](https://www.acmicpc.net/problem/10820) |  | java | 1 | 2019-07-20 | 2026-11-25 |  | [P10820.java](../src/BaekJoon/String/P10820.java) |
| [10822](https://www.acmicpc.net/problem/10822) |  | java | 1 | 2020-03-14 | 2026-11-25 |  | [P10822.java](../src/BaekJoon/String/P10822.java) |
| [10823](https://www.acmicpc.net/problem/10823) |  | java | 1 | 2020-05-08 | 2026-11-25 |  | [P10823.java](../src/BaekJoon/String/P10823.java) |
| [10824](https://www.acmicpc.net/problem/10824) |  | java | 1 | 2019-07-20 | 2026-11-25 |  | [P10824.java](../src/BaekJoon/String/P10824.java) |
| [10953](https://www.acmicpc.net/problem/10953) |  | java | 1 | 2019-05-07 | 2026-11-25 |  | [P10953.java](../src/BaekJoon/String/P10953.java) |
| [10987](https://www.acmicpc.net/problem/10987) |  | java | 1 | 2019-07-20 | 2026-11-25 |  | [P10987.java](../src/BaekJoon/String/P10987.java) |
| [10988](https://www.acmicpc.net/problem/10988) |  | java | 1 | 2019-07-20 | 2026-11-25 |  | [P10988.java](../src/BaekJoon/String/P10988.java) |
| [11098](https://www.acmicpc.net/problem/11098) |  | java | 1 | 2020-01-01 | 2026-11-25 |  | [P11098.java](../src/BaekJoon/String/P11098.java) |
| [11179](https://www.acmicpc.net/problem/11179) |  | java | 1 | 2019-07-19 | 2026-11-25 |  | [P11179.java](../src/BaekJoon/String/P11179.java) |
| [11365](https://www.acmicpc.net/problem/11365) |  | java | 1 | 2019-07-19 | 2026-11-25 |  | [P11365.java](../src/BaekJoon/String/P11365.java) |
| [11586](https://www.acmicpc.net/problem/11586) |  | java | 2 | 2019-10-20 | 2026-11-25 |  | [P11586.java](../src/BaekJoon/String/P11586.java) [P11586_2.java](../src/BaekJoon/String/P11586_2.java) |
| [11655](https://www.acmicpc.net/problem/11655) |  | java | 1 | 2019-07-19 | 2026-11-25 |  | [P11655.java](../src/BaekJoon/String/P11655.java) |
| [11718](https://www.acmicpc.net/problem/11718) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [Q11718.java](../src/BaekJoon/String/Q11718.java) |
| [11719](https://www.acmicpc.net/problem/11719) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [Q11719.java](../src/BaekJoon/String/Q11719.java) |
| [11720](https://www.acmicpc.net/problem/11720) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [Q11720.java](../src/BaekJoon/String/Q11720.java) |
| [11721](https://www.acmicpc.net/problem/11721) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [Q11721.java](../src/BaekJoon/String/Q11721.java) |
| [11816](https://www.acmicpc.net/problem/11816) |  | java | 2 | 2019-08-27 | 2026-11-25 |  | [P11816.java](../src/BaekJoon/String/P11816.java) [P11816_A.java](../src/BaekJoon/String/P11816_A.java) |
| [11944](https://www.acmicpc.net/problem/11944) |  | java | 1 | 2019-12-13 | 2026-11-25 |  | [P11944.java](../src/BaekJoon/String/P11944.java) |
| [11945](https://www.acmicpc.net/problem/11945) |  | java | 3 | 2019-10-20 | 2026-11-25 |  | [P11945.java](../src/BaekJoon/String/P11945.java) [P11945_2.java](../src/BaekJoon/String/P11945_2.java) [P11945_S.java](../src/BaekJoon/String/P11945_S.java) |
| [13235](https://www.acmicpc.net/problem/13235) |  | java | 1 | 2019-10-26 | 2026-11-25 |  | [P13235.java](../src/BaekJoon/String/P13235.java) |
| [14405](https://www.acmicpc.net/problem/14405) |  | java | 6 | 2020-01-07 | 2026-11-25 |  | [P14405.java](../src/BaekJoon/String/P14405.java) [P14405_2.java](../src/BaekJoon/String/P14405_2.java) [P14405_3.java](../src/BaekJoon/String/P14405_3.java) [P14405_4.java](../src/BaekJoon/String/P14405_4.java) [P14405_5.java](../src/BaekJoon/String/P14405_5.java) [P14405_S.java](../src/BaekJoon/String/P14405_S.java) |
| [15000](https://www.acmicpc.net/problem/15000) |  | java | 2 | 2019-08-27 | 2026-11-25 |  | [P15000.java](../src/BaekJoon/String/P15000.java) [P15000_A.java](../src/BaekJoon/String/P15000_A.java) |
| [15353](https://www.acmicpc.net/problem/15353) |  | java | 1 | 2020-02-08 | 2026-11-25 |  | [P15353.java](../src/BaekJoon/String/P15353.java) |
| [15813](https://www.acmicpc.net/problem/15813) |  | py | 1 | 2025-11-23 | 2025-11-23 |  | [P15813.py](../src/BaekJoon/String/P15813.py) |
| [15814](https://www.acmicpc.net/problem/15814) |  | java | 1 | 2025-11-24 | 2025-11-24 |  | [P15814.java](../src/BaekJoon/String/P15814.java) |
| [15927](https://www.acmicpc.net/problem/15927) |  | java | 1 | 2020-07-20 | 2023-01-24 |  | [P15927.java](../src/BaekJoon/String/P15927.java) |
| [15947](https://www.acmicpc.net/problem/15947) |  | java | 2 | 2020-01-28 | 2026-11-25 |  | [P15947.java](../src/BaekJoon/String/P15947.java) [P15947_2.java](../src/BaekJoon/String/P15947_2.java) |
| [16172](https://www.acmicpc.net/problem/16172) |  | java | 2 | 2021-06-15 | 2023-01-24 |  | [KMP/P16172.java](../src/BaekJoon/String/KMP/P16172.java) [KMP/P16172_2.java](../src/BaekJoon/String/KMP/P16172_2.java) |
| [16916](https://www.acmicpc.net/problem/16916) |  | java | 4 | 2020-05-17 | 2026-11-25 |  | [P16916.java](../src/BaekJoon/String/P16916.java) [P16916_2.java](../src/BaekJoon/String/P16916_2.java) [P16916_3.java](../src/BaekJoon/String/P16916_3.java) [P16916_4.java](../src/BaekJoon/String/P16916_4.java) |
| [17176](https://www.acmicpc.net/problem/17176) |  | java | 1 | 2019-05-09 | 2026-11-25 |  | [P17176.java](../src/BaekJoon/String/P17176.java) |
| [17502](https://www.acmicpc.net/problem/17502) |  | java | 1 | 2020-01-05 | 2026-11-25 |  | [P17502.java](../src/BaekJoon/String/P17502.java) |
| [18245](https://www.acmicpc.net/problem/18245) |  | java | 1 | 2020-01-29 | 2026-11-25 |  | [P18245.java](../src/BaekJoon/String/P18245.java) |
| [18406](https://www.acmicpc.net/problem/18406) |  | java | 2 | 2020-05-03 | 2026-11-25 |  | [P18406.java](../src/BaekJoon/String/P18406.java) [P18406_2.java](../src/BaekJoon/String/P18406_2.java) |
| [20944](https://www.acmicpc.net/problem/20944) |  | py | 1 | 2022-11-03 | 2022-11-03 |  | [P20944.py](../src/BaekJoon/String/P20944.py) |
| [21360](https://www.acmicpc.net/problem/21360) |  | java | 1 | 2021-09-01 | 2026-11-25 |  | [P21360.java](../src/BaekJoon/String/P21360.java) |
| [21964](https://www.acmicpc.net/problem/21964) |  | py | 1 | 2022-03-14 | 2022-03-14 |  | [P21964.py](../src/BaekJoon/String/P21964.py) |
| [23905](https://www.acmicpc.net/problem/23905) |  | java | 1 | 2022-07-20 | 2023-01-24 |  | [KMP/P23905.java](../src/BaekJoon/String/KMP/P23905.java) |
| [25183](https://www.acmicpc.net/problem/25183) |  | java | 1 | 2022-05-26 | 2026-11-25 |  | [P25183.java](../src/BaekJoon/String/P25183.java) |
| [26264](https://www.acmicpc.net/problem/26264) |  | py | 1 | 2023-01-31 | 2023-01-31 |  | [P26264.py](../src/BaekJoon/String/P26264.py) |

## Brute_Force

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1018](https://www.acmicpc.net/problem/1018) |  | java | 1 | 2019-10-22 | 2026-11-25 |  | [P1018.java](../src/BaekJoon/Brute_Force/P1018.java) |
| [1025](https://www.acmicpc.net/problem/1025) |  | py | 1 | 2025-06-15 | 2025-06-15 |  | [P1025.py](../src/BaekJoon/Brute_Force/P1025.py) |
| [1051](https://www.acmicpc.net/problem/1051) |  | java | 1 | 2019-10-17 | 2026-11-25 |  | [P1051.java](../src/BaekJoon/Brute_Force/P1051.java) |
| [1057](https://www.acmicpc.net/problem/1057) |  | java | 2 | 2019-10-17 | 2026-11-25 |  | [P1057.java](../src/BaekJoon/Brute_Force/P1057.java) [P1057_2.java](../src/BaekJoon/Brute_Force/P1057_2.java) |
| [1065](https://www.acmicpc.net/problem/1065) |  | java | 1 | 2019-04-30 | 2026-11-25 |  | [P1065.java](../src/BaekJoon/Brute_Force/P1065.java) |
| [1075](https://www.acmicpc.net/problem/1075) |  | java | 1 | 2019-10-17 | 2026-11-25 |  | [P1075.java](../src/BaekJoon/Brute_Force/P1075.java) |
| [1107](https://www.acmicpc.net/problem/1107) |  | java | 2 | 2019-09-20 | 2026-11-25 |  | [P1107.java](../src/BaekJoon/Brute_Force/P1107.java) [P1107_2.java](../src/BaekJoon/Brute_Force/P1107_2.java) |
| [1120](https://www.acmicpc.net/problem/1120) |  | java | 1 | 2019-10-17 | 2026-11-25 |  | [P1120.java](../src/BaekJoon/Brute_Force/P1120.java) |
| [1145](https://www.acmicpc.net/problem/1145) |  | java | 1 | 2020-05-11 | 2026-11-25 |  | [P1145.java](../src/BaekJoon/Brute_Force/P1145.java) |
| [1411](https://www.acmicpc.net/problem/1411) |  | java/py | 2 | 2025-08-06 | 2025-08-08 |  | [P1411.java](../src/BaekJoon/Brute_Force/P1411.java) [P1411.py](../src/BaekJoon/Brute_Force/P1411.py) |
| [1421](https://www.acmicpc.net/problem/1421) |  | py | 1 | 2025-09-01 | 2025-09-01 |  | [P1421.py](../src/BaekJoon/Brute_Force/P1421.py) |
| [1436](https://www.acmicpc.net/problem/1436) |  | java | 2 | 2022-05-23 | 2026-11-25 |  | [P1436.java](../src/BaekJoon/Brute_Force/P1436.java) [P1436_C.java](../src/BaekJoon/Brute_Force/P1436_C.java) |
| [1476](https://www.acmicpc.net/problem/1476) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [P1476.java](../src/BaekJoon/Brute_Force/P1476.java) |
| [1503](https://www.acmicpc.net/problem/1503) |  | py | 1 | 2025-08-10 | 2025-08-10 |  | [P1503.py](../src/BaekJoon/Brute_Force/P1503.py) |
| [1639](https://www.acmicpc.net/problem/1639) |  | java | 1 | 2025-11-04 | 2025-11-04 |  | [P1639.java](../src/BaekJoon/Brute_Force/P1639.java) |
| [1773](https://www.acmicpc.net/problem/1773) |  | java | 1 | 2019-10-25 | 2026-11-25 |  | [P1773.java](../src/BaekJoon/Brute_Force/P1773.java) |
| [1816](https://www.acmicpc.net/problem/1816) |  | js/py | 2 | 2025-12-02 | 2025-12-02 |  | [P1816.js](../src/BaekJoon/Brute_Force/P1816.js) [P1816.py](../src/BaekJoon/Brute_Force/P1816.py) |
| [1837](https://www.acmicpc.net/problem/1837) |  | java | 1 | 2022-09-05 | 2026-11-25 |  | [P1837.java](../src/BaekJoon/Brute_Force/P1837.java) |
| [1977](https://www.acmicpc.net/problem/1977) |  | java | 1 | 2019-05-07 | 2026-11-25 |  | [P1977.java](../src/BaekJoon/Brute_Force/P1977.java) |
| [2061](https://www.acmicpc.net/problem/2061) |  | py | 1 | 2022-11-04 | 2022-11-04 |  | [P2061.py](../src/BaekJoon/Brute_Force/P2061.py) |
| [2154](https://www.acmicpc.net/problem/2154) |  | py | 1 | 2025-12-11 | 2025-12-12 |  | [P2154.py](../src/BaekJoon/Brute_Force/P2154.py) |
| [2160](https://www.acmicpc.net/problem/2160) |  | py | 1 | 2025-12-13 | 2025-12-14 |  | [P2160.py](../src/BaekJoon/Brute_Force/P2160.py) |
| [2231](https://www.acmicpc.net/problem/2231) |  | java | 1 | 2019-09-11 | 2026-11-25 |  | [P2231.java](../src/BaekJoon/Brute_Force/P2231.java) |
| [2246](https://www.acmicpc.net/problem/2246) |  | java | 2 | 2020-01-20 | 2026-11-25 |  | [P2246.java](../src/BaekJoon/Brute_Force/P2246.java) [P2246_2.java](../src/BaekJoon/Brute_Force/P2246_2.java) |
| [2309](https://www.acmicpc.net/problem/2309) |  | java | 1 | 2019-08-20 | 2026-11-25 |  | [P2309.java](../src/BaekJoon/Brute_Force/P2309.java) |
| [2422](https://www.acmicpc.net/problem/2422) |  | py | 1 | 2023-05-26 | 2023-05-26 |  | [P2422.py](../src/BaekJoon/Brute_Force/P2422.py) |
| [2501](https://www.acmicpc.net/problem/2501) |  | java | 1 | 2022-08-22 | 2026-11-25 |  | [P2501.java](../src/BaekJoon/Brute_Force/P2501.java) |
| [2503](https://www.acmicpc.net/problem/2503) |  | java | 2 | 2020-06-12 | 2023-01-24 |  | [P2503.java](../src/BaekJoon/Brute_Force/P2503.java) [P2503_2.java](../src/BaekJoon/Brute_Force/P2503_2.java) |
| [2508](https://www.acmicpc.net/problem/2508) |  | java | 1 | 2019-10-05 | 2026-11-25 |  | [P2508.java](../src/BaekJoon/Brute_Force/P2508.java) |
| [2635](https://www.acmicpc.net/problem/2635) |  | py | 1 | 2023-05-24 | 2023-05-24 |  | [P2635.py](../src/BaekJoon/Brute_Force/P2635.py) |
| [2702](https://www.acmicpc.net/problem/2702) |  | java | 1 | 2019-09-11 | 2026-11-25 |  | [P2702.java](../src/BaekJoon/Brute_Force/P2702.java) |
| [2798](https://www.acmicpc.net/problem/2798) |  | java | 3 | 2020-03-25 | 2026-11-25 |  | [P2798.java](../src/BaekJoon/Brute_Force/P2798.java) [P2798_2.java](../src/BaekJoon/Brute_Force/P2798_2.java) [P2798_3.java](../src/BaekJoon/Brute_Force/P2798_3.java) |
| [3040](https://www.acmicpc.net/problem/3040) |  | java | 5 | 2019-09-27 | 2026-11-25 |  | [P3040.java](../src/BaekJoon/Brute_Force/P3040.java) [P3040_2.java](../src/BaekJoon/Brute_Force/P3040_2.java) [P3040_3.java](../src/BaekJoon/Brute_Force/P3040_3.java) [P3040_C.java](../src/BaekJoon/Brute_Force/P3040_C.java) [P3040_S.java](../src/BaekJoon/Brute_Force/P3040_S.java) |
| [3085](https://www.acmicpc.net/problem/3085) |  | java | 4 | 2021-07-27 | 2023-01-24 |  | [P3085.java](../src/BaekJoon/Brute_Force/P3085.java) [P3085_2.java](../src/BaekJoon/Brute_Force/P3085_2.java) [P3085_3.java](../src/BaekJoon/Brute_Force/P3085_3.java) [P3085_R.java](../src/BaekJoon/Brute_Force/P3085_R.java) |
| [3507](https://www.acmicpc.net/problem/3507) |  | py | 1 | 2023-03-13 | 2023-03-13 |  | [P3507.py](../src/BaekJoon/Brute_Force/P3507.py) |
| [4619](https://www.acmicpc.net/problem/4619) |  | py | 1 | 2022-12-08 | 2022-12-08 |  | [P4619.py](../src/BaekJoon/Brute_Force/P4619.py) |
| [4641](https://www.acmicpc.net/problem/4641) |  | java | 1 | 2019-09-08 | 2026-11-25 |  | [P4641.java](../src/BaekJoon/Brute_Force/P4641.java) |
| [4673](https://www.acmicpc.net/problem/4673) |  | java | 2 | 2019-05-28 | 2026-11-25 |  | [B4673.java](../src/BaekJoon/Brute_Force/B4673.java) [P4673.java](../src/BaekJoon/Brute_Force/P4673.java) |
| [4902](https://www.acmicpc.net/problem/4902) |  | java | 1 | 2025-08-15 | 2025-08-21 |  | [P4902.java](../src/BaekJoon/Brute_Force/P4902.java) |
| [5555](https://www.acmicpc.net/problem/5555) |  | java | 1 | 2020-03-14 | 2026-11-25 |  | [P5555.java](../src/BaekJoon/Brute_Force/P5555.java) |
| [5618](https://www.acmicpc.net/problem/5618) |  | java | 1 | 2019-09-13 | 2026-11-25 |  | [P5618.java](../src/BaekJoon/Brute_Force/P5618.java) |
| [5671](https://www.acmicpc.net/problem/5671) |  | java | 2 | 2019-09-08 | 2026-11-25 |  | [P5671.java](../src/BaekJoon/Brute_Force/P5671.java) [P5671_E.java](../src/BaekJoon/Brute_Force/P5671_E.java) |
| [6030](https://www.acmicpc.net/problem/6030) |  | cpp | 1 | 2023-03-10 | 2023-03-10 |  | [P6030.cpp](../src/BaekJoon/Brute_Force/P6030.cpp) |
| [6064](https://www.acmicpc.net/problem/6064) |  | java | 7 | 2019-07-16 | 2026-11-25 |  | [P6064.java](../src/BaekJoon/Brute_Force/P6064.java) [P6064_2.java](../src/BaekJoon/Brute_Force/P6064_2.java) [P6064_2_A.java](../src/BaekJoon/Brute_Force/P6064_2_A.java) [P6064_3.java](../src/BaekJoon/Brute_Force/P6064_3.java) [P6064_4.java](../src/BaekJoon/Brute_Force/P6064_4.java) [P6064_5.java](../src/BaekJoon/Brute_Force/P6064_5.java) [P6064_6.java](../src/BaekJoon/Brute_Force/P6064_6.java) |
| [8892](https://www.acmicpc.net/problem/8892) |  | java | 1 | 2019-07-20 | 2026-11-25 |  | [P8892.java](../src/BaekJoon/Brute_Force/P8892.java) |
| [9094](https://www.acmicpc.net/problem/9094) |  | java | 1 | 2022-09-17 | 2026-11-25 |  | [P9094.java](../src/BaekJoon/Brute_Force/P9094.java) |
| [11170](https://www.acmicpc.net/problem/11170) |  | java | 1 | 2019-08-27 | 2026-11-25 |  | [P11170.java](../src/BaekJoon/Brute_Force/P11170.java) |
| [11874](https://www.acmicpc.net/problem/11874) |  | py | 1 | 2023-04-01 | 2023-04-01 |  | [P11874.py](../src/BaekJoon/Brute_Force/P11874.py) |
| [12005](https://www.acmicpc.net/problem/12005) |  | java | 1 | 2021-09-03 | 2026-11-25 |  | [P12005.java](../src/BaekJoon/Brute_Force/P12005.java) |
| [12755](https://www.acmicpc.net/problem/12755) |  | java | 4 | 2020-01-26 | 2026-11-25 |  | [AP12755.java](../src/BaekJoon/Brute_Force/AP12755.java) [P12755_2.java](../src/BaekJoon/Brute_Force/P12755_2.java) [P12755_3.java](../src/BaekJoon/Brute_Force/P12755_3.java) [P12755_S.java](../src/BaekJoon/Brute_Force/P12755_S.java) |
| [13225](https://www.acmicpc.net/problem/13225) |  | java | 2 | 2020-01-18 | 2026-11-25 |  | [P13225.java](../src/BaekJoon/Brute_Force/P13225.java) [P13225_S.java](../src/BaekJoon/Brute_Force/P13225_S.java) |
| [13908](https://www.acmicpc.net/problem/13908) |  | java | 2 | 2020-05-16 | 2026-11-25 |  | [P13908.java](../src/BaekJoon/Brute_Force/P13908.java) [P13908_2.java](../src/BaekJoon/Brute_Force/P13908_2.java) |
| [14697](https://www.acmicpc.net/problem/14697) |  | java | 1 | 2019-07-21 | 2026-11-25 |  | [P14697.java](../src/BaekJoon/Brute_Force/P14697.java) |
| [14782](https://www.acmicpc.net/problem/14782) |  | py | 1 | 2023-02-10 | 2023-02-10 |  | [P14782.py](../src/BaekJoon/Brute_Force/P14782.py) |
| [14912](https://www.acmicpc.net/problem/14912) |  | py | 1 | 2025-12-17 | 2025-12-18 |  | [P14912.py](../src/BaekJoon/Brute_Force/P14912.py) |
| [15633](https://www.acmicpc.net/problem/15633) |  | java | 1 | 2022-10-07 | 2026-11-25 |  | [P15633.java](../src/BaekJoon/Brute_Force/P15633.java) |
| [15660](https://www.acmicpc.net/problem/15660) |  | java | 1 | 2023-06-10 | 2023-06-10 |  | [P15660.java](../src/BaekJoon/Brute_Force/P15660.java) |
| [15668](https://www.acmicpc.net/problem/15668) |  | java | 2 | 2019-08-19 | 2026-11-25 |  | [AP15668.java](../src/BaekJoon/Brute_Force/AP15668.java) [P15668_2.java](../src/BaekJoon/Brute_Force/P15668_2.java) |
| [15898](https://www.acmicpc.net/problem/15898) |  | cpp | 1 | 2023-08-19 | 2023-08-19 |  | [P15898.cpp](../src/BaekJoon/Brute_Force/P15898.cpp) |
| [16561](https://www.acmicpc.net/problem/16561) |  | java | 1 | 2019-09-18 | 2026-11-25 |  | [P16561.java](../src/BaekJoon/Brute_Force/P16561.java) |
| [17085](https://www.acmicpc.net/problem/17085) |  | java | 1 | 2022-07-12 | 2023-01-24 |  | [P17085.java](../src/BaekJoon/Brute_Force/P17085.java) |
| [17173](https://www.acmicpc.net/problem/17173) |  | java | 1 | 2019-05-09 | 2026-11-25 |  | [P17173.java](../src/BaekJoon/Brute_Force/P17173.java) |
| [18809](https://www.acmicpc.net/problem/18809) |  | py | 1 | 2023-07-03 | 2023-07-03 |  | [P18809.py](../src/BaekJoon/Brute_Force/P18809.py) |
| [20410](https://www.acmicpc.net/problem/20410) |  | py | 1 | 2023-02-28 | 2023-02-28 |  | [P20410.py](../src/BaekJoon/Brute_Force/P20410.py) |

## BFS

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1012](https://www.acmicpc.net/problem/1012) |  | java | 3 | 2019-09-15 | 2026-11-25 |  | [P1012.java](../src/BaekJoon/BFS/P1012.java) [P1012_2.java](../src/BaekJoon/BFS/P1012_2.java) [P1012_C.java](../src/BaekJoon/BFS/P1012_C.java) |
| [1035](https://www.acmicpc.net/problem/1035) |  | py | 1 | 2023-08-06 | 2023-08-06 |  | [P1035.py](../src/BaekJoon/BFS/P1035.py) |
| [1039](https://www.acmicpc.net/problem/1039) |  | py | 1 | 2025-08-04 | 2025-08-04 |  | [P1039.py](../src/BaekJoon/BFS/P1039.py) |
| [1113](https://www.acmicpc.net/problem/1113) |  | py | 1 | 2023-07-09 | 2023-07-09 |  | [P1113.py](../src/BaekJoon/BFS/P1113.py) |
| [1175](https://www.acmicpc.net/problem/1175) |  | py | 1 | 2023-07-21 | 2023-07-21 |  | [P1175.py](../src/BaekJoon/BFS/P1175.py) |
| [1260](https://www.acmicpc.net/problem/1260) |  | java | 3 | 2019-07-31 | 2026-11-25 |  | [P1260.java](../src/BaekJoon/BFS/P1260.java) [P1260_2.java](../src/BaekJoon/BFS/P1260_2.java) [P1260_2_A.java](../src/BaekJoon/BFS/P1260_2_A.java) |
| [1303](https://www.acmicpc.net/problem/1303) |  | py | 1 | 2025-09-07 | 2025-09-07 |  | [P1303.py](../src/BaekJoon/BFS/P1303.py) |
| [1325](https://www.acmicpc.net/problem/1325) |  | java | 20 | 2019-10-19 | 2026-11-25 | DFS | [P1325.java](../src/BaekJoon/BFS/P1325.java) [P1325_0.java](../src/BaekJoon/BFS/P1325_0.java) [P1325_1.java](../src/BaekJoon/BFS/P1325_1.java) [P1325_10.java](../src/BaekJoon/BFS/P1325_10.java) [P1325_11.java](../src/BaekJoon/BFS/P1325_11.java) [P1325_12.java](../src/BaekJoon/BFS/P1325_12.java) [P1325_2.java](../src/BaekJoon/BFS/P1325_2.java) [P1325_3.java](../src/BaekJoon/BFS/P1325_3.java) [P1325_4.java](../src/BaekJoon/BFS/P1325_4.java) [P1325_5.java](../src/BaekJoon/BFS/P1325_5.java) [P1325_6.java](../src/BaekJoon/BFS/P1325_6.java) [P1325_7.java](../src/BaekJoon/BFS/P1325_7.java) [P1325_8.java](../src/BaekJoon/BFS/P1325_8.java) [P1325_9.java](../src/BaekJoon/BFS/P1325_9.java) [P1325_G.java](../src/BaekJoon/BFS/P1325_G.java) [P1325.java](../src/BaekJoon/DFS/P1325.java) [P1325_2.java](../src/BaekJoon/DFS/P1325_2.java) [P1325_3.java](../src/BaekJoon/DFS/P1325_3.java) [P1325_4.java](../src/BaekJoon/DFS/P1325_4.java) [P1325_5.java](../src/BaekJoon/DFS/P1325_5.java) |
| [1389](https://www.acmicpc.net/problem/1389) |  | py | 2 | 2025-05-19 | 2025-05-19 |  | [P1389.py](../src/BaekJoon/BFS/P1389.py) [P1389_2.py](../src/BaekJoon/BFS/P1389_2.py) |
| [1525](https://www.acmicpc.net/problem/1525) |  | py | 2 | 2025-02-16 | 2025-02-20 |  | [P1525.py](../src/BaekJoon/BFS/P1525.py) [P1525_S.py](../src/BaekJoon/BFS/P1525_S.py) |
| [1600](https://www.acmicpc.net/problem/1600) |  | py | 1 | 2025-11-03 | 2025-11-03 |  | [P1600.py](../src/BaekJoon/BFS/P1600.py) |
| [1697](https://www.acmicpc.net/problem/1697) |  | java | 7 | 2019-08-20 | 2026-11-25 |  | [P1697.java](../src/BaekJoon/BFS/P1697.java) [P1697_2.java](../src/BaekJoon/BFS/P1697_2.java) [P1697_2_A.java](../src/BaekJoon/BFS/P1697_2_A.java) [P1697_3.java](../src/BaekJoon/BFS/P1697_3.java) [P1697_4.java](../src/BaekJoon/BFS/P1697_4.java) [P1697_5.java](../src/BaekJoon/BFS/P1697_5.java) [P1697_6.java](../src/BaekJoon/BFS/P1697_6.java) |
| [1926](https://www.acmicpc.net/problem/1926) |  | java | 2 | 2025-08-22 | 2025-08-26 | Graph | [P1926.java](../src/BaekJoon/BFS/P1926.java) [P1926.java](../src/BaekJoon/Graph/P1926.java) |
| [1937](https://www.acmicpc.net/problem/1937) |  | java | 4 | 2019-10-25 | 2026-11-25 |  | [P1937.java](../src/BaekJoon/BFS/P1937.java) [P1937_Time.java](../src/BaekJoon/BFS/P1937_Time.java) [P1937_Time2.java](../src/BaekJoon/BFS/P1937_Time2.java) [P1937_Time3.java](../src/BaekJoon/BFS/P1937_Time3.java) |
| [1944](https://www.acmicpc.net/problem/1944) |  | py | 1 | 2023-07-12 | 2023-07-12 |  | [P1944.py](../src/BaekJoon/BFS/P1944.py) |
| [2001](https://www.acmicpc.net/problem/2001) |  | py | 1 | 2023-08-30 | 2023-08-30 |  | [P2001.py](../src/BaekJoon/BFS/P2001.py) |
| [2178](https://www.acmicpc.net/problem/2178) |  | java | 2 | 2020-02-24 | 2026-11-25 |  | [P2178.java](../src/BaekJoon/BFS/P2178.java) [P2178_2.java](../src/BaekJoon/BFS/P2178_2.java) |
| [2210](https://www.acmicpc.net/problem/2210) |  | java | 2 | 2020-01-14 | 2026-11-25 | DFS | [P2210.java](../src/BaekJoon/BFS/P2210.java) [P2210.java](../src/BaekJoon/DFS/P2210.java) |
| [2251](https://www.acmicpc.net/problem/2251) |  | java | 3 | 2020-01-15 | 2026-11-25 | DFS | [P2251.java](../src/BaekJoon/BFS/P2251.java) [P2251_2.java](../src/BaekJoon/BFS/P2251_2.java) [P2251.java](../src/BaekJoon/DFS/P2251.java) |
| [2423](https://www.acmicpc.net/problem/2423) |  | py | 1 | 2023-09-04 | 2023-09-04 |  | [P2423.py](../src/BaekJoon/BFS/P2423.py) |
| [2468](https://www.acmicpc.net/problem/2468) |  | py | 2 | 2025-06-27 | 2025-06-27 |  | [P2468.py](../src/BaekJoon/BFS/P2468.py) [P2468_2.py](../src/BaekJoon/BFS/P2468_2.py) |
| [2536](https://www.acmicpc.net/problem/2536) |  | py | 1 | 2023-07-31 | 2023-07-31 |  | [P2536.py](../src/BaekJoon/BFS/P2536.py) |
| [2589](https://www.acmicpc.net/problem/2589) |  | py | 1 | 2025-01-24 | 2025-07-05 |  | [P2589.py](../src/BaekJoon/BFS/P2589.py) |
| [2606](https://www.acmicpc.net/problem/2606) |  | java | 9 | 2019-07-10 | 2026-11-25 |  | [P2606.java](../src/BaekJoon/BFS/P2606.java) [P2606_2.java](../src/BaekJoon/BFS/P2606_2.java) [P2606_2_A.java](../src/BaekJoon/BFS/P2606_2_A.java) [P2606_3.java](../src/BaekJoon/BFS/P2606_3.java) [P2606_4.java](../src/BaekJoon/BFS/P2606_4.java) [P2606_5.java](../src/BaekJoon/BFS/P2606_5.java) [P2606_6.java](../src/BaekJoon/BFS/P2606_6.java) [P2606_7.java](../src/BaekJoon/BFS/P2606_7.java) [P2606_C.java](../src/BaekJoon/BFS/P2606_C.java) |
| [2644](https://www.acmicpc.net/problem/2644) |  | java | 3 | 2019-08-20 | 2026-11-25 | DFS | [P2644.java](../src/BaekJoon/BFS/P2644.java) [P2644_2.java](../src/BaekJoon/BFS/P2644_2.java) [P2644.java](../src/BaekJoon/DFS/P2644.java) |
| [2660](https://www.acmicpc.net/problem/2660) |  | java | 1 | 2022-11-09 | 2023-01-24 |  | [P2660.java](../src/BaekJoon/BFS/P2660.java) |
| [2933](https://www.acmicpc.net/problem/2933) |  | py | 1 | 2023-06-23 | 2023-06-23 |  | [P2933.py](../src/BaekJoon/BFS/P2933.py) |
| [3055](https://www.acmicpc.net/problem/3055) |  | java | 1 | 2026-11-24 | 2026-11-24 |  | [P3055/Main.java](../src/BaekJoon/BFS/P3055/Main.java) |
| [3184](https://www.acmicpc.net/problem/3184) |  | java | 2 | 2022-05-15 | 2026-11-25 | DFS | [P3184.java](../src/BaekJoon/BFS/P3184.java) [P3184.java](../src/BaekJoon/DFS/P3184.java) |
| [4963](https://www.acmicpc.net/problem/4963) |  | java | 2 | 2022-05-22 | 2026-11-25 | DFS | [P4963.java](../src/BaekJoon/BFS/P4963.java) [P4963.java](../src/BaekJoon/DFS/P4963.java) |
| [4991](https://www.acmicpc.net/problem/4991) |  | py | 1 | 2023-06-24 | 2023-06-24 |  | [P4991.py](../src/BaekJoon/BFS/P4991.py) |
| [5022](https://www.acmicpc.net/problem/5022) |  | py | 1 | 2023-08-26 | 2023-08-26 |  | [P5022.py](../src/BaekJoon/BFS/P5022.py) |
| [5639](https://www.acmicpc.net/problem/5639) |  | java | 4 | 2019-07-16 | 2026-11-25 |  | [P5639.java](../src/BaekJoon/BFS/P5639.java) [P5639_2.java](../src/BaekJoon/BFS/P5639_2.java) [P5639_2_A.java](../src/BaekJoon/BFS/P5639_2_A.java) [P5639_3.java](../src/BaekJoon/BFS/P5639_3.java) |
| [6118](https://www.acmicpc.net/problem/6118) |  | java | 2 | 2022-11-09 | 2023-01-24 |  | [P6118.java](../src/BaekJoon/BFS/P6118.java) [P6118_2.java](../src/BaekJoon/BFS/P6118_2.java) |
| [7569](https://www.acmicpc.net/problem/7569) |  | java | 2 | 2022-06-16 | 2023-01-24 |  | [P7569.java](../src/BaekJoon/BFS/P7569.java) [P7569_2.java](../src/BaekJoon/BFS/P7569_2.java) |
| [7576](https://www.acmicpc.net/problem/7576) |  | java | 3 | 2022-05-27 | 2023-01-24 |  | [P7576.java](../src/BaekJoon/BFS/P7576.java) [P7576_2.java](../src/BaekJoon/BFS/P7576_2.java) [P7576_3.java](../src/BaekJoon/BFS/P7576_3.java) |
| [9019](https://www.acmicpc.net/problem/9019) |  | java | 2 | 2026-11-30 | 2026-11-30 |  | [P9019/Main.java](../src/BaekJoon/BFS/P9019/Main.java) [P9019_2/Main.java](../src/BaekJoon/BFS/P9019_2/Main.java) |
| [9177](https://www.acmicpc.net/problem/9177) |  | java | 2 | 2020-05-14 | 2026-11-25 |  | [P9177.java](../src/BaekJoon/BFS/P9177.java) [P9177_2.java](../src/BaekJoon/BFS/P9177_2.java) |
| [9205](https://www.acmicpc.net/problem/9205) |  | py | 1 | 2025-12-03 | 2025-12-04 |  | [P9205.py](../src/BaekJoon/BFS/P9205.py) |
| [10026](https://www.acmicpc.net/problem/10026) |  | java | 2 | 2019-10-18 | 2026-11-25 |  | [P10026.java](../src/BaekJoon/BFS/P10026.java) [P10026_S.java](../src/BaekJoon/BFS/P10026_S.java) |
| [10451](https://www.acmicpc.net/problem/10451) |  | java | 1 | 2019-07-12 | 2026-11-25 |  | [P10451.java](../src/BaekJoon/BFS/P10451.java) |
| [11558](https://www.acmicpc.net/problem/11558) |  | java | 2 | 2019-08-27 | 2026-11-25 |  | [P11558.java](../src/BaekJoon/BFS/P11558.java) [P11558_A.java](../src/BaekJoon/BFS/P11558_A.java) |
| [11724](https://www.acmicpc.net/problem/11724) |  | java | 6 | 2019-09-18 | 2026-11-25 |  | [P11724.java](../src/BaekJoon/BFS/P11724.java) [P11724_2.java](../src/BaekJoon/BFS/P11724_2.java) [P11724_3.java](../src/BaekJoon/BFS/P11724_3.java) [P11724_4.java](../src/BaekJoon/BFS/P11724_4.java) [P11724_5.java](../src/BaekJoon/BFS/P11724_5.java) [P11724_C.java](../src/BaekJoon/BFS/P11724_C.java) |
| [11725](https://www.acmicpc.net/problem/11725) |  | java | 7 | 2019-07-10 | 2026-11-25 |  | [P11725.java](../src/BaekJoon/BFS/P11725.java) [P11725_2.java](../src/BaekJoon/BFS/P11725_2.java) [P11725_2_A.java](../src/BaekJoon/BFS/P11725_2_A.java) [P11725_3.java](../src/BaekJoon/BFS/P11725_3.java) [P11725_4.java](../src/BaekJoon/BFS/P11725_4.java) [P11725_A.java](../src/BaekJoon/BFS/P11725_A.java) [P11725_C.java](../src/BaekJoon/BFS/P11725_C.java) |
| [12851](https://www.acmicpc.net/problem/12851) |  | java | 2 | 2022-11-28 | 2023-01-24 |  | [P12851.java](../src/BaekJoon/BFS/P12851.java) [P12851_2.java](../src/BaekJoon/BFS/P12851_2.java) |
| [13549](https://www.acmicpc.net/problem/13549) |  | java | 1 | 2022-09-17 | 2023-01-24 |  | [P13549.java](../src/BaekJoon/BFS/P13549.java) |
| [14502](https://www.acmicpc.net/problem/14502) |  | java | 2 | 2022-05-23 | 2023-01-24 |  | [P14502.java](../src/BaekJoon/BFS/P14502.java) [P14502_2.java](../src/BaekJoon/BFS/P14502_2.java) |
| [15644](https://www.acmicpc.net/problem/15644) |  | py | 1 | 2023-07-13 | 2023-07-13 |  | [P15644.py](../src/BaekJoon/BFS/P15644.py) |
| [16234](https://www.acmicpc.net/problem/16234) |  | java | 1 | 2022-09-14 | 2023-01-24 |  | [P16234.java](../src/BaekJoon/BFS/P16234.java) |
| [16236](https://www.acmicpc.net/problem/16236) |  | java/py | 2 | 2025-07-21 | 2025-08-29 |  | [P16236.java](../src/BaekJoon/BFS/P16236.java) [P16236.py](../src/BaekJoon/BFS/P16236.py) |
| [16509](https://www.acmicpc.net/problem/16509) |  | java | 1 | 2025-04-10 | 2025-04-10 |  | [P16509.java](../src/BaekJoon/BFS/P16509.java) |
| [16928](https://www.acmicpc.net/problem/16928) |  | py | 1 | 2025-01-26 | 2026-11-25 |  | [P16928.py](../src/BaekJoon/BFS/P16928.py) |
| [16933](https://www.acmicpc.net/problem/16933) |  | py | 1 | 2023-06-27 | 2023-06-27 |  | [P16933.py](../src/BaekJoon/BFS/P16933.py) |
| [16953](https://www.acmicpc.net/problem/16953) |  | java | 2 | 2020-01-01 | 2026-11-25 |  | [P16953.java](../src/BaekJoon/BFS/P16953.java) [P16953_S.java](../src/BaekJoon/BFS/P16953_S.java) |
| [17086](https://www.acmicpc.net/problem/17086) |  | java | 1 | 2022-07-10 | 2023-01-24 |  | [P17086.java](../src/BaekJoon/BFS/P17086.java) |
| [17114](https://www.acmicpc.net/problem/17114) |  | py | 1 | 2023-08-27 | 2023-08-27 |  | [P17114.py](../src/BaekJoon/BFS/P17114.py) |
| [17501](https://www.acmicpc.net/problem/17501) |  | java | 1 | 2020-01-05 | 2026-11-25 |  | [P17501.java](../src/BaekJoon/BFS/P17501.java) |
| [18500](https://www.acmicpc.net/problem/18500) |  | py | 1 | 2023-07-24 | 2023-07-24 |  | [P18500.py](../src/BaekJoon/BFS/P18500.py) |
| [21736](https://www.acmicpc.net/problem/21736) |  | java | 1 | 2022-06-10 | 2023-01-24 |  | [P21736.java](../src/BaekJoon/BFS/P21736.java) |
| [21738](https://www.acmicpc.net/problem/21738) |  | java | 2 | 2022-08-29 | 2023-01-24 |  | [P21738.java](../src/BaekJoon/BFS/P21738.java) [P21738_2.java](../src/BaekJoon/BFS/P21738_2.java) |
| [25418](https://www.acmicpc.net/problem/25418) |  | js | 3 | 2025-05-09 | 2025-05-09 |  | [P25418.js](../src/BaekJoon/BFS/P25418.js) [P25418_2.js](../src/BaekJoon/BFS/P25418_2.js) [P25418_3.js](../src/BaekJoon/BFS/P25418_3.js) |
| [27211](https://www.acmicpc.net/problem/27211) |  | java/py | 3 | 2025-04-10 | 2025-04-10 |  | [P27211.java](../src/BaekJoon/BFS/P27211.java) [P27211.py](../src/BaekJoon/BFS/P27211.py) [P27211_2.java](../src/BaekJoon/BFS/P27211_2.java) |

## Greedy

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1026](https://www.acmicpc.net/problem/1026) |  | java | 1 | 2019-08-26 | 2026-11-25 |  | [P1026.java](../src/BaekJoon/Greedy/P1026.java) |
| [1041](https://www.acmicpc.net/problem/1041) | G5 | py | 1 | 2025-05-06 | 2025-04-05 |  | [P1041.py](../src/BaekJoon/Greedy/P1041.py) |
| [1049](https://www.acmicpc.net/problem/1049) |  | java | 6 | 2019-09-28 | 2026-11-25 |  | [P1049.java](../src/BaekJoon/Greedy/P1049.java) [P1049_2.java](../src/BaekJoon/Greedy/P1049_2.java) [P1049_3.java](../src/BaekJoon/Greedy/P1049_3.java) [P1049_4.java](../src/BaekJoon/Greedy/P1049_4.java) [P1049_5.java](../src/BaekJoon/Greedy/P1049_5.java) [P1049_S.java](../src/BaekJoon/Greedy/P1049_S.java) |
| [1052](https://www.acmicpc.net/problem/1052) |  | py | 1 | 2025-07-01 | 2025-07-02 |  | [P1052.py](../src/BaekJoon/Greedy/P1052.py) |
| [1080](https://www.acmicpc.net/problem/1080) |  | py | 1 | 2025-08-21 | 2025-08-21 |  | [P1080.py](../src/BaekJoon/Greedy/P1080.py) |
| [1092](https://www.acmicpc.net/problem/1092) | G5 | java/py | 2 | 2021-03-28 | 2025-05-25 |  | [P1092.java](../src/BaekJoon/Greedy/P1092.java) [P1092.py](../src/BaekJoon/Greedy/P1092.py) |
| [1101](https://www.acmicpc.net/problem/1101) | G4 | java | 2 | 2025-08-26 | 2025-08-26 |  | [P1101.java](../src/BaekJoon/Greedy/P1101.java) [P1101_2.java](../src/BaekJoon/Greedy/P1101_2.java) |
| [1114](https://www.acmicpc.net/problem/1114) |  | py | 1 | 2023-07-23 | 2023-07-23 |  | [P1114.py](../src/BaekJoon/Greedy/P1114.py) |
| [1138](https://www.acmicpc.net/problem/1138) |  | java | 1 | 2020-02-26 | 2026-11-25 |  | [P1138.java](../src/BaekJoon/Greedy/P1138.java) |
| [1202](https://www.acmicpc.net/problem/1202) | G2 | py | 1 | 2025-03-22 | 2025-03-17 |  | [P1202.py](../src/BaekJoon/Greedy/P1202.py) |
| [1213](https://www.acmicpc.net/problem/1213) |  | java | 1 | 2020-08-06 | 2026-11-25 |  | [P1213.java](../src/BaekJoon/Greedy/P1213.java) |
| [1339](https://www.acmicpc.net/problem/1339) |  | py | 1 | 2025-09-19 | 2025-09-19 |  | [P1339.py](../src/BaekJoon/Greedy/P1339.py) |
| [1439](https://www.acmicpc.net/problem/1439) |  | java | 1 | 2023-02-24 | 2026-11-25 |  | [P1439.java](../src/BaekJoon/Greedy/P1439.java) |
| [1449](https://www.acmicpc.net/problem/1449) |  | java | 1 | 2020-02-26 | 2026-11-25 |  | [P1449.java](../src/BaekJoon/Greedy/P1449.java) |
| [1541](https://www.acmicpc.net/problem/1541) |  | java | 1 | 2019-12-08 | 2026-11-25 |  | [P1541.java](../src/BaekJoon/Greedy/P1541.java) |
| [1700](https://www.acmicpc.net/problem/1700) |  | py | 1 | 2023-06-12 | 2023-06-12 |  | [P1700.py](../src/BaekJoon/Greedy/P1700.py) |
| [1744](https://www.acmicpc.net/problem/1744) |  | java | 1 | 2021-11-08 | 2023-01-24 |  | [P1744.java](../src/BaekJoon/Greedy/P1744.java) |
| [1789](https://www.acmicpc.net/problem/1789) |  | java | 1 | 2020-01-30 | 2026-11-25 |  | [P1789.java](../src/BaekJoon/Greedy/P1789.java) |
| [1946](https://www.acmicpc.net/problem/1946) |  | py | 1 | 2025-11-26 | 2025-11-27 |  | [P1946.py](../src/BaekJoon/Greedy/P1946.py) |
| [2012](https://www.acmicpc.net/problem/2012) |  | py | 1 | 2025-10-23 | 2025-10-25 |  | [P2012.py](../src/BaekJoon/Greedy/P2012.py) |
| [2084](https://www.acmicpc.net/problem/2084) |  | py | 1 | 2025-10-29 | 2025-10-29 |  | [P2084.py](../src/BaekJoon/Greedy/P2084.py) |
| [2212](https://www.acmicpc.net/problem/2212) | G5 | py | 1 | 2025-05-02 | 2025-05-02 |  | [P2212.py](../src/BaekJoon/Greedy/P2212.py) |
| [2217](https://www.acmicpc.net/problem/2217) |  | java | 1 | 2020-01-22 | 2026-11-25 |  | [P2217.java](../src/BaekJoon/Greedy/P2217.java) |
| [2437](https://www.acmicpc.net/problem/2437) | G2 | py | 1 | 2025-03-16 | 2025-03-14 |  | [P2437.py](../src/BaekJoon/Greedy/P2437.py) |
| [2464](https://www.acmicpc.net/problem/2464) |  | py | 1 | 2023-08-23 | 2023-08-23 |  | [P2464.py](../src/BaekJoon/Greedy/P2464.py) |
| [2720](https://www.acmicpc.net/problem/2720) |  | java/py | 2 | 2022-05-23 | 2026-11-25 |  | [P2720.java](../src/BaekJoon/Greedy/P2720.java) [P2720.py](../src/BaekJoon/Greedy/P2720.py) |
| [2810](https://www.acmicpc.net/problem/2810) |  | java | 1 | 2020-01-09 | 2026-11-25 |  | [P2810.java](../src/BaekJoon/Greedy/P2810.java) |
| [2812](https://www.acmicpc.net/problem/2812) | G3 | java | 4 | 2020-07-04 | 2023-01-24 |  | [P2812.java](../src/BaekJoon/Greedy/P2812.java) [P2812_2.java](../src/BaekJoon/Greedy/P2812_2.java) [P2812_3.java](../src/BaekJoon/Greedy/P2812_3.java) [P2812_C.java](../src/BaekJoon/Greedy/P2812_C.java) |
| [2864](https://www.acmicpc.net/problem/2864) |  | java | 1 | 2019-08-23 | 2026-11-25 |  | [P2864.java](../src/BaekJoon/Greedy/P2864.java) |
| [4716](https://www.acmicpc.net/problem/4716) |  | py | 1 | 2023-07-26 | 2023-07-26 |  | [P4716.py](../src/BaekJoon/Greedy/P4716.py) |
| [4796](https://www.acmicpc.net/problem/4796) |  | java | 1 | 2021-06-08 | 2023-01-24 |  | [P4796.java](../src/BaekJoon/Greedy/P4796.java) |
| [5585](https://www.acmicpc.net/problem/5585) |  | java | 1 | 2019-05-07 | 2026-11-25 |  | [P5585.java](../src/BaekJoon/Greedy/P5585.java) |
| [8980](https://www.acmicpc.net/problem/8980) |  | py | 1 | 2023-07-08 | 2023-07-08 |  | [P8980.py](../src/BaekJoon/Greedy/P8980.py) |
| [9237](https://www.acmicpc.net/problem/9237) |  | py | 1 | 2023-05-22 | 2023-05-22 |  | [P9237.py](../src/BaekJoon/Greedy/P9237.py) |
| [10162](https://www.acmicpc.net/problem/10162) |  | java | 1 | 2020-04-28 | 2026-11-25 |  | [P10162.java](../src/BaekJoon/Greedy/P10162.java) |
| [10610](https://www.acmicpc.net/problem/10610) |  | java | 2 | 2020-01-07 | 2026-11-25 |  | [P10610.java](../src/BaekJoon/Greedy/P10610.java) [P10610_2.java](../src/BaekJoon/Greedy/P10610_2.java) |
| [11000](https://www.acmicpc.net/problem/11000) | G5 | py | 2 | 2025-04-18 | 2025-05-01 |  | [P11000.py](../src/BaekJoon/Greedy/P11000.py) [P11000_2.py](../src/BaekJoon/Greedy/P11000_2.py) |
| [11034](https://www.acmicpc.net/problem/11034) |  | java | 1 | 2022-10-08 | 2026-11-25 |  | [P11034.java](../src/BaekJoon/Greedy/P11034.java) |
| [11047](https://www.acmicpc.net/problem/11047) |  | java | 3 | 2019-09-29 | 2026-11-25 |  | [P11047.java](../src/BaekJoon/Greedy/P11047.java) [P11047_2.java](../src/BaekJoon/Greedy/P11047_2.java) [P11047_S.java](../src/BaekJoon/Greedy/P11047_S.java) |
| [11399](https://www.acmicpc.net/problem/11399) |  | java | 1 | 2019-08-27 | 2026-11-25 |  | [P11399.java](../src/BaekJoon/Greedy/P11399.java) |
| [11497](https://www.acmicpc.net/problem/11497) | S1 | py | 1 | 2025-05-22 | 2025-05-22 |  | [P11497.py](../src/BaekJoon/Greedy/P11497.py) |
| [11597](https://www.acmicpc.net/problem/11597) |  | java | 1 | 2021-09-03 | 2026-11-25 |  | [P11597.java](../src/BaekJoon/Greedy/P11597.java) |
| [12904](https://www.acmicpc.net/problem/12904) |  | java | 2 | 2020-05-16 | 2026-11-25 |  | [P12904.java](../src/BaekJoon/Greedy/P12904.java) [P12904_2.java](../src/BaekJoon/Greedy/P12904_2.java) |
| [13904](https://www.acmicpc.net/problem/13904) | G3 | py | 1 | 2025-03-26 | 2025-03-25 |  | [P13904.py](../src/BaekJoon/Greedy/P13904.py) |
| [14464](https://www.acmicpc.net/problem/14464) |  | py | 1 | 2023-08-03 | 2023-08-03 |  | [P14464.py](../src/BaekJoon/Greedy/P14464.py) |
| [14659](https://www.acmicpc.net/problem/14659) |  | java | 2 | 2019-10-18 | 2026-11-25 |  | [P14659.java](../src/BaekJoon/Greedy/P14659.java) [P14659_U.java](../src/BaekJoon/Greedy/P14659_U.java) |
| [14908](https://www.acmicpc.net/problem/14908) |  | py | 1 | 2023-08-20 | 2023-08-20 |  | [P14908.py](../src/BaekJoon/Greedy/P14908.py) |
| [15889](https://www.acmicpc.net/problem/15889) | S3 | py | 1 | 2025-05-20 | 2025-05-20 |  | [P15889.py](../src/BaekJoon/Greedy/P15889.py) |
| [15904](https://www.acmicpc.net/problem/15904) |  | java | 1 | 2020-04-23 | 2026-11-25 |  | [P15904.java](../src/BaekJoon/Greedy/P15904.java) |
| [16435](https://www.acmicpc.net/problem/16435) |  | py | 1 | 2023-05-20 | 2023-05-20 |  | [P16435.py](../src/BaekJoon/Greedy/P16435.py) |
| [16471](https://www.acmicpc.net/problem/16471) |  | py | 1 | 2025-05-15 | 2025-05-15 |  | [P16471.py](../src/BaekJoon/Greedy/P16471.py) |
| [17371](https://www.acmicpc.net/problem/17371) |  | py | 1 | 2023-07-16 | 2023-07-16 |  | [P17371.py](../src/BaekJoon/Greedy/P17371.py) |
| [20300](https://www.acmicpc.net/problem/20300) |  | py | 1 | 2025-10-22 | 2025-10-22 |  | [P20300.py](../src/BaekJoon/Greedy/P20300.py) |
| [21761](https://www.acmicpc.net/problem/21761) |  | py | 1 | 2023-08-08 | 2023-08-08 |  | [P21761.py](../src/BaekJoon/Greedy/P21761.py) |
| [23351](https://www.acmicpc.net/problem/23351) |  | py | 1 | 2025-05-15 | 2025-05-15 |  | [P23351.py](../src/BaekJoon/Greedy/P23351.py) |
| [25315](https://www.acmicpc.net/problem/25315) |  | py | 1 | 2023-09-05 | 2023-09-06 |  | [P25315.py](../src/BaekJoon/Greedy/P25315.py) |
| [27940](https://www.acmicpc.net/problem/27940) |  | py | 1 | 2023-04-11 | 2023-04-11 |  | [P27940.py](../src/BaekJoon/Greedy/P27940.py) |
| [28015](https://www.acmicpc.net/problem/28015) |  | java | 1 | 2023-05-20 | 2026-11-25 |  | [P28015.java](../src/BaekJoon/Greedy/P28015.java) |
| [29155](https://www.acmicpc.net/problem/29155) |  | py | 1 | 2025-05-15 | 2025-05-15 |  | [P29155.py](../src/BaekJoon/Greedy/P29155.py) |
| [30018](https://www.acmicpc.net/problem/30018) |  | py | 1 | 2025-04-26 | 2025-04-27 |  | [P30018.py](../src/BaekJoon/Greedy/P30018.py) |
| [32407](https://www.acmicpc.net/problem/32407) | G4 | py | 1 | 2025-03-30 | 2025-04-01 |  | [P32407.py](../src/BaekJoon/Greedy/P32407.py) |

## Sorting

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1015](https://www.acmicpc.net/problem/1015) |  | java | 1 | 2019-06-08 | 2026-11-25 |  | [P1015.java](../src/BaekJoon/Sorting/P1015.java) |
| [1060](https://www.acmicpc.net/problem/1060) |  | py | 1 | 2025-07-27 | 2025-07-27 |  | [P1060.py](../src/BaekJoon/Sorting/P1060.py) |
| [1083](https://www.acmicpc.net/problem/1083) |  | java | 5 | 2020-08-21 | 2023-01-24 |  | [P1083.java](../src/BaekJoon/Sorting/P1083.java) [P1083_2.java](../src/BaekJoon/Sorting/P1083_2.java) [P1083_3.java](../src/BaekJoon/Sorting/P1083_3.java) [P1083_4.java](../src/BaekJoon/Sorting/P1083_4.java) [P1083_C.java](../src/BaekJoon/Sorting/P1083_C.java) |
| [1181](https://www.acmicpc.net/problem/1181) |  | java | 1 | 2019-05-08 | 2026-11-25 |  | [P1181.java](../src/BaekJoon/Sorting/P1181.java) |
| [1377](https://www.acmicpc.net/problem/1377) |  | java | 11 | 2020-01-15 | 2026-11-25 |  | [P1377.java](../src/BaekJoon/Sorting/P1377.java) [P1377_10.java](../src/BaekJoon/Sorting/P1377_10.java) [P1377_11.java](../src/BaekJoon/Sorting/P1377_11.java) [P1377_2.java](../src/BaekJoon/Sorting/P1377_2.java) [P1377_3.java](../src/BaekJoon/Sorting/P1377_3.java) [P1377_4.java](../src/BaekJoon/Sorting/P1377_4.java) [P1377_5.java](../src/BaekJoon/Sorting/P1377_5.java) [P1377_6.java](../src/BaekJoon/Sorting/P1377_6.java) [P1377_7.java](../src/BaekJoon/Sorting/P1377_7.java) [P1377_8.java](../src/BaekJoon/Sorting/P1377_8.java) [P1377_9.java](../src/BaekJoon/Sorting/P1377_9.java) |
| [1427](https://www.acmicpc.net/problem/1427) |  | java | 1 | 2019-05-07 | 2026-11-25 |  | [P1427.java](../src/BaekJoon/Sorting/P1427.java) |
| [1517](https://www.acmicpc.net/problem/1517) |  | java | 5 | 2020-05-12 | 2026-11-25 | Segment_Tree | [P1517.java](../src/BaekJoon/Segment_Tree/P1517.java) [P1517.java](../src/BaekJoon/Sorting/P1517.java) [P1517_2.java](../src/BaekJoon/Sorting/P1517_2.java) [P1517_3.java](../src/BaekJoon/Sorting/P1517_3.java) [P1517_4.java](../src/BaekJoon/Sorting/P1517_4.java) |
| [1622](https://www.acmicpc.net/problem/1622) |  | py | 1 | 2025-08-14 | 2025-08-14 |  | [P1622.py](../src/BaekJoon/Sorting/P1622.py) |
| [1706](https://www.acmicpc.net/problem/1706) |  | py | 1 | 2025-11-26 | 2025-11-26 |  | [P1706.py](../src/BaekJoon/Sorting/P1706.py) |
| [1838](https://www.acmicpc.net/problem/1838) |  | java | 5 | 2020-06-29 | 2023-01-24 |  | [P1838.java](../src/BaekJoon/Sorting/P1838.java) [P1838_2.java](../src/BaekJoon/Sorting/P1838_2.java) [P1838_3.java](../src/BaekJoon/Sorting/P1838_3.java) [P1838_4.java](../src/BaekJoon/Sorting/P1838_4.java) [P1838_5.java](../src/BaekJoon/Sorting/P1838_5.java) |
| [1931](https://www.acmicpc.net/problem/1931) |  | java | 2 | 2021-01-14 | 2023-01-24 |  | [P1931.java](../src/BaekJoon/Sorting/P1931.java) [P1931_2.java](../src/BaekJoon/Sorting/P1931_2.java) |
| [2103](https://www.acmicpc.net/problem/2103) |  | py | 1 | 2025-12-06 | 2025-12-07 |  | [P2103.py](../src/BaekJoon/Sorting/P2103.py) |
| [2108](https://www.acmicpc.net/problem/2108) |  | java | 2 | 2019-05-07 | 2026-11-25 |  | [AP2108.java](../src/BaekJoon/Sorting/AP2108.java) [P2108_3.java](../src/BaekJoon/Sorting/P2108_3.java) |
| [2136](https://www.acmicpc.net/problem/2136) |  | py | 1 | 2023-08-21 | 2023-08-21 |  | [P2136.py](../src/BaekJoon/Sorting/P2136.py) |
| [2149](https://www.acmicpc.net/problem/2149) |  | py | 1 | 2025-12-09 | 2025-12-09 |  | [P2149.py](../src/BaekJoon/Sorting/P2149.py) |
| [2750](https://www.acmicpc.net/problem/2750) |  | java | 2 | 2019-05-07 | 2026-11-25 |  | [AP2750.java](../src/BaekJoon/Sorting/AP2750.java) [P2750_3.java](../src/BaekJoon/Sorting/P2750_3.java) |
| [2751](https://www.acmicpc.net/problem/2751) |  | java | 3 | 2019-05-07 | 2026-11-25 |  | [P2751.java](../src/BaekJoon/Sorting/P2751.java) [P2751_2.java](../src/BaekJoon/Sorting/P2751_2.java) [P2751_3.java](../src/BaekJoon/Sorting/P2751_3.java) |
| [2752](https://www.acmicpc.net/problem/2752) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [P2752.java](../src/BaekJoon/Sorting/P2752.java) |
| [2822](https://www.acmicpc.net/problem/2822) |  | java | 1 | 2020-01-09 | 2026-11-25 |  | [P2822.java](../src/BaekJoon/Sorting/P2822.java) |
| [2870](https://www.acmicpc.net/problem/2870) |  | py | 1 | 2025-10-21 | 2025-10-21 |  | [P2870.py](../src/BaekJoon/Sorting/P2870.py) |
| [5576](https://www.acmicpc.net/problem/5576) |  | java | 1 | 2020-01-08 | 2026-11-25 |  | [P5576.java](../src/BaekJoon/Sorting/P5576.java) |
| [5648](https://www.acmicpc.net/problem/5648) |  | py | 1 | 2025-12-19 | 2025-12-20 |  | [P5648.py](../src/BaekJoon/Sorting/P5648.py) |
| [5800](https://www.acmicpc.net/problem/5800) |  | java | 1 | 2019-09-18 | 2026-11-25 |  | [P5800.java](../src/BaekJoon/Sorting/P5800.java) |
| [10431](https://www.acmicpc.net/problem/10431) |  | java | 1 | 2025-12-13 | 2025-12-14 |  | [P10431.java](../src/BaekJoon/Sorting/P10431.java) |
| [10817](https://www.acmicpc.net/problem/10817) |  | java | 1 | 2022-05-23 | 2026-11-25 |  | [Q10817.java](../src/BaekJoon/Sorting/Q10817.java) |
| [10825](https://www.acmicpc.net/problem/10825) |  | java | 1 | 2020-07-05 | 2023-01-24 |  | [P10825.java](../src/BaekJoon/Sorting/P10825.java) |
| [10867](https://www.acmicpc.net/problem/10867) |  | java | 1 | 2019-10-26 | 2026-11-25 |  | [P10867.java](../src/BaekJoon/Sorting/P10867.java) |
| [10989](https://www.acmicpc.net/problem/10989) |  | java | 1 | 2019-05-07 | 2026-11-25 |  | [P10989.java](../src/BaekJoon/Sorting/P10989.java) |
| [11004](https://www.acmicpc.net/problem/11004) |  | java | 2 | 2020-02-01 | 2026-11-25 |  | [P11004.java](../src/BaekJoon/Sorting/P11004.java) [P11004_2.java](../src/BaekJoon/Sorting/P11004_2.java) |
| [11557](https://www.acmicpc.net/problem/11557) |  | java | 2 | 2019-08-27 | 2026-11-25 |  | [P11557.java](../src/BaekJoon/Sorting/P11557.java) [P11557_2.java](../src/BaekJoon/Sorting/P11557_2.java) |
| [11650](https://www.acmicpc.net/problem/11650) |  | java | 6 | 2019-09-20 | 2026-11-25 |  | [P11650.java](../src/BaekJoon/Sorting/P11650.java) [P11650_2.java](../src/BaekJoon/Sorting/P11650_2.java) [P11650_3.java](../src/BaekJoon/Sorting/P11650_3.java) [P11650_4.java](../src/BaekJoon/Sorting/P11650_4.java) [P11650_5.java](../src/BaekJoon/Sorting/P11650_5.java) [P11650_S.java](../src/BaekJoon/Sorting/P11650_S.java) |
| [11651](https://www.acmicpc.net/problem/11651) |  | java | 1 | 2019-09-24 | 2026-11-25 |  | [P11651.java](../src/BaekJoon/Sorting/P11651.java) |
| [11656](https://www.acmicpc.net/problem/11656) |  | java | 1 | 2019-07-19 | 2026-11-25 |  | [P11656.java](../src/BaekJoon/Sorting/P11656.java) |
| [11931](https://www.acmicpc.net/problem/11931) |  | java | 1 | 2020-01-05 | 2026-11-25 |  | [P11931.java](../src/BaekJoon/Sorting/P11931.java) |
| [14602](https://www.acmicpc.net/problem/14602) |  | py | 1 | 2025-01-20 | 2025-01-23 |  | [P14602.py](../src/BaekJoon/Sorting/P14602.py) |
| [15688](https://www.acmicpc.net/problem/15688) |  | java | 2 | 2019-07-17 | 2026-11-25 |  | [P15688.java](../src/BaekJoon/Sorting/P15688.java) [P15688_C.java](../src/BaekJoon/Sorting/P15688_C.java) |
| [16212](https://www.acmicpc.net/problem/16212) |  | java | 3 | 2020-01-28 | 2026-11-25 |  | [P16212.java](../src/BaekJoon/Sorting/P16212.java) [P16212_2.java](../src/BaekJoon/Sorting/P16212_2.java) [P16212_3.java](../src/BaekJoon/Sorting/P16212_3.java) |
| [20920](https://www.acmicpc.net/problem/20920) |  | py | 1 | 2025-10-31 | 2025-10-31 |  | [P20920.py](../src/BaekJoon/Sorting/P20920.py) |

## BackTracking

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1038](https://www.acmicpc.net/problem/1038) |  | java | 2 | 2019-09-15 | 2026-11-25 |  | [P1038.java](../src/BaekJoon/BackTracking/P1038.java) [P1038_C.java](../src/BaekJoon/BackTracking/P1038_C.java) |
| [1062](https://www.acmicpc.net/problem/1062) |  | java/py | 2 | 2020-02-24 | 2026-11-25 | Bitmask | [P1062.py](../src/BaekJoon/BackTracking/P1062.py) [P1062.java](../src/BaekJoon/Bitmask/P1062.java) |
| [1079](https://www.acmicpc.net/problem/1079) |  | py | 1 | 2025-08-05 | 2025-08-05 |  | [P1079.py](../src/BaekJoon/BackTracking/P1079.py) |
| [1174](https://www.acmicpc.net/problem/1174) |  | java | 2 | 2019-10-17 | 2026-11-25 |  | [P1174.java](../src/BaekJoon/BackTracking/P1174.java) [P1174_2.java](../src/BaekJoon/BackTracking/P1174_2.java) |
| [1182](https://www.acmicpc.net/problem/1182) |  | java | 3 | 2019-09-15 | 2026-11-25 |  | [P1182.java](../src/BaekJoon/BackTracking/P1182.java) [P1182_2.java](../src/BaekJoon/BackTracking/P1182_2.java) [P1182_3.java](../src/BaekJoon/BackTracking/P1182_3.java) |
| [1342](https://www.acmicpc.net/problem/1342) |  | java | 1 | 2020-05-11 | 2026-11-25 |  | [P1342.java](../src/BaekJoon/BackTracking/P1342.java) |
| [1759](https://www.acmicpc.net/problem/1759) |  | java | 1 | 2021-04-07 | 2023-01-24 |  | [P1759.java](../src/BaekJoon/BackTracking/P1759.java) |
| [1799](https://www.acmicpc.net/problem/1799) |  | py | 1 | 2023-06-15 | 2023-06-15 |  | [P1799.py](../src/BaekJoon/BackTracking/P1799.py) |
| [1987](https://www.acmicpc.net/problem/1987) |  | java | 4 | 2019-09-18 | 2026-11-25 |  | [P1987.java](../src/BaekJoon/BackTracking/P1987.java) [P1987_2.java](../src/BaekJoon/BackTracking/P1987_2.java) [P1987_3.java](../src/BaekJoon/BackTracking/P1987_3.java) [P1987_4.java](../src/BaekJoon/BackTracking/P1987_4.java) |
| [2023](https://www.acmicpc.net/problem/2023) |  | java | 2 | 2020-05-16 | 2026-11-25 |  | [P2023.java](../src/BaekJoon/BackTracking/P2023.java) [P2023_2.java](../src/BaekJoon/BackTracking/P2023_2.java) |
| [2239](https://www.acmicpc.net/problem/2239) |  | java | 1 | 2026-11-25 | 2026-11-25 |  | [P2239/Main.java](../src/BaekJoon/BackTracking/P2239/Main.java) |
| [2580](https://www.acmicpc.net/problem/2580) |  | java | 1 | 2026-11-25 | 2026-11-25 |  | [P2580/Main.java](../src/BaekJoon/BackTracking/P2580/Main.java) |
| [4574](https://www.acmicpc.net/problem/4574) |  | py | 1 | 2023-07-19 | 2023-07-19 |  | [P4574.py](../src/BaekJoon/BackTracking/P4574.py) |
| [5568](https://www.acmicpc.net/problem/5568) |  | java | 1 | 2020-01-20 | 2026-11-25 |  | [P5568.java](../src/BaekJoon/BackTracking/P5568.java) |
| [6443](https://www.acmicpc.net/problem/6443) |  | java | 2 | 2020-05-01 | 2026-11-25 |  | [P6443.java](../src/BaekJoon/BackTracking/P6443.java) [P6443_2.java](../src/BaekJoon/BackTracking/P6443_2.java) |
| [6603](https://www.acmicpc.net/problem/6603) |  | java | 1 | 2019-10-23 | 2026-11-25 |  | [P6603.java](../src/BaekJoon/BackTracking/P6603.java) |
| [9207](https://www.acmicpc.net/problem/9207) |  | py | 1 | 2025-12-05 | 2025-12-05 |  | [P9207.py](../src/BaekJoon/BackTracking/P9207.py) |
| [9663](https://www.acmicpc.net/problem/9663) |  | java | 3 | 2020-05-26 | 2026-11-25 |  | [P9663.java](../src/BaekJoon/BackTracking/P9663.java) [P9663_2.java](../src/BaekJoon/BackTracking/P9663_2.java) [P9663_3.java](../src/BaekJoon/BackTracking/P9663_3.java) |
| [14888](https://www.acmicpc.net/problem/14888) |  | java | 1 | 2020-03-01 | 2026-11-25 |  | [P14888.java](../src/BaekJoon/BackTracking/P14888.java) |
| [14889](https://www.acmicpc.net/problem/14889) |  | java/py | 2 | 2023-06-21 | 2026-11-25 |  | [P14889.py](../src/BaekJoon/BackTracking/P14889.py) [P14889/Main.java](../src/BaekJoon/BackTracking/P14889/Main.java) |
| [15649](https://www.acmicpc.net/problem/15649) |  | java | 4 | 2019-10-25 | 2026-11-25 |  | [P15649.java](../src/BaekJoon/BackTracking/P15649.java) [P15649_2.java](../src/BaekJoon/BackTracking/P15649_2.java) [P15649_3.java](../src/BaekJoon/BackTracking/P15649_3.java) [P15649_4.java](../src/BaekJoon/BackTracking/P15649_4.java) |
| [15650](https://www.acmicpc.net/problem/15650) |  | java | 1 | 2020-05-18 | 2023-01-24 |  | [P15650.java](../src/BaekJoon/BackTracking/P15650.java) |
| [15651](https://www.acmicpc.net/problem/15651) |  | java | 1 | 2020-05-18 | 2023-01-24 |  | [P15651.java](../src/BaekJoon/BackTracking/P15651.java) |
| [15652](https://www.acmicpc.net/problem/15652) |  | java | 1 | 2020-05-18 | 2023-01-24 |  | [P15652.java](../src/BaekJoon/BackTracking/P15652.java) |
| [15654](https://www.acmicpc.net/problem/15654) |  | java | 1 | 2020-05-18 | 2023-01-24 |  | [P15654.java](../src/BaekJoon/BackTracking/P15654.java) |
| [15655](https://www.acmicpc.net/problem/15655) |  | java | 1 | 2020-05-18 | 2023-01-24 |  | [P15655.java](../src/BaekJoon/BackTracking/P15655.java) |
| [15656](https://www.acmicpc.net/problem/15656) |  | java | 1 | 2020-05-18 | 2023-01-24 |  | [P15656.java](../src/BaekJoon/BackTracking/P15656.java) |
| [15657](https://www.acmicpc.net/problem/15657) |  | java | 1 | 2020-05-18 | 2023-01-24 |  | [P15657.java](../src/BaekJoon/BackTracking/P15657.java) |
| [15663](https://www.acmicpc.net/problem/15663) |  | java | 2 | 2020-05-18 | 2023-01-24 |  | [P15663_Sol1.java](../src/BaekJoon/BackTracking/P15663_Sol1.java) [P15663_Sol2.java](../src/BaekJoon/BackTracking/P15663_Sol2.java) |
| [15664](https://www.acmicpc.net/problem/15664) |  | java | 1 | 2020-05-18 | 2023-01-24 |  | [P15664.java](../src/BaekJoon/BackTracking/P15664.java) |
| [15665](https://www.acmicpc.net/problem/15665) |  | java/js | 2 | 2020-05-18 | 2025-05-08 |  | [P15665.java](../src/BaekJoon/BackTracking/P15665.java) [P15665.js](../src/BaekJoon/BackTracking/P15665.js) |
| [15666](https://www.acmicpc.net/problem/15666) |  | java | 1 | 2020-05-18 | 2023-01-24 |  | [P15666.java](../src/BaekJoon/BackTracking/P15666.java) |
| [16198](https://www.acmicpc.net/problem/16198) |  | java | 1 | 2019-11-19 | 2026-11-25 |  | [P16198.java](../src/BaekJoon/BackTracking/P16198.java) |
| [16638](https://www.acmicpc.net/problem/16638) |  | py | 1 | 2023-07-30 | 2023-07-30 |  | [P16638.py](../src/BaekJoon/BackTracking/P16638.py) |
| [17136](https://www.acmicpc.net/problem/17136) |  | java | 1 | 2019-10-21 | 2026-11-25 |  | [P17136.java](../src/BaekJoon/BackTracking/P17136.java) |

## Segment_Tree

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1275](https://www.acmicpc.net/problem/1275) |  | java | 1 | 2021-01-13 | 2023-01-24 |  | [P1275.java](../src/BaekJoon/Segment_Tree/P1275.java) |
| [1306](https://www.acmicpc.net/problem/1306) |  | java | 1 | 2022-07-01 | 2023-01-24 |  | [P1306.java](../src/BaekJoon/Segment_Tree/P1306.java) |
| [1725](https://www.acmicpc.net/problem/1725) |  | java | 3 | 2020-06-11 | 2026-11-25 |  | [P1725.java](../src/BaekJoon/Segment_Tree/P1725.java) [P1725_2.java](../src/BaekJoon/Segment_Tree/P1725_2.java) [P1725_3.java](../src/BaekJoon/Segment_Tree/P1725_3.java) |
| [1777](https://www.acmicpc.net/problem/1777) |  | java | 3 | 2020-06-17 | 2023-01-24 |  | [P1777.java](../src/BaekJoon/Segment_Tree/P1777.java) [P1777_2.java](../src/BaekJoon/Segment_Tree/P1777_2.java) [P1777_C.java](../src/BaekJoon/Segment_Tree/P1777_C.java) |
| [1849](https://www.acmicpc.net/problem/1849) |  | java | 5 | 2020-06-16 | 2023-01-24 |  | [P1849.java](../src/BaekJoon/Segment_Tree/P1849.java) [P1849_2.java](../src/BaekJoon/Segment_Tree/P1849_2.java) [P1849_3.java](../src/BaekJoon/Segment_Tree/P1849_3.java) [P1849_4.java](../src/BaekJoon/Segment_Tree/P1849_4.java) [P1849_5.java](../src/BaekJoon/Segment_Tree/P1849_5.java) |
| [1989](https://www.acmicpc.net/problem/1989) |  | java | 3 | 2022-12-14 | 2023-01-24 |  | [P1989.java](../src/BaekJoon/Segment_Tree/P1989.java) [P1989_2.java](../src/BaekJoon/Segment_Tree/P1989_2.java) [P1989_C.java](../src/BaekJoon/Segment_Tree/P1989_C.java) |
| [2042](https://www.acmicpc.net/problem/2042) |  | java | 8 | 2019-09-27 | 2026-11-25 | Fenwick_Tree | [P2042.java](../src/BaekJoon/Fenwick_Tree/P2042.java) [P2042_2.java](../src/BaekJoon/Fenwick_Tree/P2042_2.java) [P2042.java](../src/BaekJoon/Segment_Tree/P2042.java) [P2042_2.java](../src/BaekJoon/Segment_Tree/P2042_2.java) [P2042_3.java](../src/BaekJoon/Segment_Tree/P2042_3.java) [P2042_4.java](../src/BaekJoon/Segment_Tree/P2042_4.java) [P2042_5.java](../src/BaekJoon/Segment_Tree/P2042_5.java) [P2042_6.java](../src/BaekJoon/Segment_Tree/P2042_6.java) |
| [2243](https://www.acmicpc.net/problem/2243) |  | java | 2 | 2021-04-13 | 2023-01-24 |  | [P2243.java](../src/BaekJoon/Segment_Tree/P2243.java) [P2243_2.java](../src/BaekJoon/Segment_Tree/P2243_2.java) |
| [2268](https://www.acmicpc.net/problem/2268) |  | java | 2 | 2021-01-26 | 2023-01-24 |  | [P2268.java](../src/BaekJoon/Segment_Tree/P2268.java) [P2268_2.java](../src/BaekJoon/Segment_Tree/P2268_2.java) |
| [2357](https://www.acmicpc.net/problem/2357) |  | java | 1 | 2020-06-14 | 2023-01-24 |  | [P2357.java](../src/BaekJoon/Segment_Tree/P2357.java) |
| [2832](https://www.acmicpc.net/problem/2832) |  | java | 3 | 2022-05-28 | 2026-11-25 |  | [P2832.java](../src/BaekJoon/Segment_Tree/P2832.java) [P2832_2.java](../src/BaekJoon/Segment_Tree/P2832_2.java) [P2832_3.java](../src/BaekJoon/Segment_Tree/P2832_3.java) |
| [3653](https://www.acmicpc.net/problem/3653) |  | java | 6 | 2020-06-15 | 2026-11-25 |  | [P3653.java](../src/BaekJoon/Segment_Tree/P3653.java) [P3653_2.java](../src/BaekJoon/Segment_Tree/P3653_2.java) [P3653_3.java](../src/BaekJoon/Segment_Tree/P3653_3.java) [P3653_4.java](../src/BaekJoon/Segment_Tree/P3653_4.java) [P3653_5.java](../src/BaekJoon/Segment_Tree/P3653_5.java) [P3653_C.java](../src/BaekJoon/Segment_Tree/P3653_C.java) |
| [3770](https://www.acmicpc.net/problem/3770) |  | java | 5 | 2020-07-01 | 2026-11-25 | Fenwick_Tree | [P3770.java](../src/BaekJoon/Fenwick_Tree/P3770.java) [P3770_2.java](../src/BaekJoon/Fenwick_Tree/P3770_2.java) [P3770.java](../src/BaekJoon/Segment_Tree/P3770.java) [P3770_2.java](../src/BaekJoon/Segment_Tree/P3770_2.java) [P3770_3.java](../src/BaekJoon/Segment_Tree/P3770_3.java) |
| [5676](https://www.acmicpc.net/problem/5676) |  | java | 2 | 2021-01-10 | 2023-01-24 |  | [P5676.java](../src/BaekJoon/Segment_Tree/P5676.java) [P5676_2.java](../src/BaekJoon/Segment_Tree/P5676_2.java) |
| [6213](https://www.acmicpc.net/problem/6213) |  | java | 1 | 2022-11-09 | 2023-01-24 |  | [P6213.java](../src/BaekJoon/Segment_Tree/P6213.java) |
| [6549](https://www.acmicpc.net/problem/6549) |  | java/py | 4 | 2020-06-08 | 2026-11-25 | Divide_Conquer | [P6549.java](../src/BaekJoon/Divide_Conquer/P6549.java) [P6549.java](../src/BaekJoon/Segment_Tree/P6549.java) [P6549.py](../src/BaekJoon/Segment_Tree/P6549.py) [P6549_RE.java](../src/BaekJoon/Segment_Tree/P6549_RE.java) |
| [7578](https://www.acmicpc.net/problem/7578) |  | java | 5 | 2020-06-25 | 2026-11-25 |  | [P7578.java](../src/BaekJoon/Segment_Tree/P7578.java) [P7578_2.java](../src/BaekJoon/Segment_Tree/P7578_2.java) [P7578_3.java](../src/BaekJoon/Segment_Tree/P7578_3.java) [P7578_4.java](../src/BaekJoon/Segment_Tree/P7578_4.java) [P7578_5.java](../src/BaekJoon/Segment_Tree/P7578_5.java) |
| [9426](https://www.acmicpc.net/problem/9426) |  | java | 1 | 2022-11-30 | 2023-01-24 |  | [P9426.java](../src/BaekJoon/Segment_Tree/P9426.java) |
| [9463](https://www.acmicpc.net/problem/9463) |  | java | 1 | 2020-06-26 | 2026-11-25 |  | [P9463.java](../src/BaekJoon/Segment_Tree/P9463.java) |
| [10070](https://www.acmicpc.net/problem/10070) |  | java | 1 | 2022-08-31 | 2023-01-24 |  | [P10070.java](../src/BaekJoon/Segment_Tree/P10070.java) |
| [10090](https://www.acmicpc.net/problem/10090) |  | java | 1 | 2022-12-10 | 2023-01-24 |  | [P10090.java](../src/BaekJoon/Segment_Tree/P10090.java) |
| [10868](https://www.acmicpc.net/problem/10868) |  | java | 1 | 2020-06-14 | 2023-01-24 |  | [P10868.java](../src/BaekJoon/Segment_Tree/P10868.java) |
| [10999](https://www.acmicpc.net/problem/10999) |  | java | 8 | 2020-11-11 | 2023-01-24 |  | [P10999.java](../src/BaekJoon/Segment_Tree/P10999.java) [P10999_2.java](../src/BaekJoon/Segment_Tree/P10999_2.java) [P10999_3.java](../src/BaekJoon/Segment_Tree/P10999_3.java) [P10999_4.java](../src/BaekJoon/Segment_Tree/P10999_4.java) [P10999_5.java](../src/BaekJoon/Segment_Tree/P10999_5.java) [P10999_6.java](../src/BaekJoon/Segment_Tree/P10999_6.java) [P10999_7.java](../src/BaekJoon/Segment_Tree/P10999_7.java) [P10999_C.java](../src/BaekJoon/Segment_Tree/P10999_C.java) |
| [11505](https://www.acmicpc.net/problem/11505) |  | java | 7 | 2020-06-14 | 2026-11-25 |  | [P11505.java](../src/BaekJoon/Segment_Tree/P11505.java) [P11505_2.java](../src/BaekJoon/Segment_Tree/P11505_2.java) [P11505_3.java](../src/BaekJoon/Segment_Tree/P11505_3.java) [P11505_4.java](../src/BaekJoon/Segment_Tree/P11505_4.java) [P11505_5.java](../src/BaekJoon/Segment_Tree/P11505_5.java) [P11505_6.java](../src/BaekJoon/Segment_Tree/P11505_6.java) [P11505_7.java](../src/BaekJoon/Segment_Tree/P11505_7.java) |
| [11861](https://www.acmicpc.net/problem/11861) |  | java | 1 | 2022-11-19 | 2026-11-25 |  | [P11861.java](../src/BaekJoon/Segment_Tree/P11861.java) |
| [12837](https://www.acmicpc.net/problem/12837) |  | java | 1 | 2022-06-28 | 2023-01-24 |  | [P12837.java](../src/BaekJoon/Segment_Tree/P12837.java) |
| [12858](https://www.acmicpc.net/problem/12858) |  | java | 1 | 2020-02-08 | 2026-11-25 |  | [P12858.java](../src/BaekJoon/Segment_Tree/P12858.java) |
| [14427](https://www.acmicpc.net/problem/14427) |  | java | 1 | 2022-06-04 | 2023-01-24 |  | [P14427.java](../src/BaekJoon/Segment_Tree/P14427.java) |
| [14428](https://www.acmicpc.net/problem/14428) |  | java | 2 | 2022-06-20 | 2023-01-24 |  | [P14428.java](../src/BaekJoon/Segment_Tree/P14428.java) [P14428_2.java](../src/BaekJoon/Segment_Tree/P14428_2.java) |
| [14438](https://www.acmicpc.net/problem/14438) |  | java | 1 | 2022-06-04 | 2023-01-24 |  | [P14438.java](../src/BaekJoon/Segment_Tree/P14438.java) |
| [14727](https://www.acmicpc.net/problem/14727) |  | java | 1 | 2022-11-20 | 2026-11-25 |  | [P14727.java](../src/BaekJoon/Segment_Tree/P14727.java) |
| [15561](https://www.acmicpc.net/problem/15561) |  | java | 3 | 2021-02-15 | 2023-05-07 | Fenwick_Tree | [P15561.java](../src/BaekJoon/Fenwick_Tree/P15561.java) [P15561.java](../src/BaekJoon/Segment_Tree/P15561.java) [P15561_2.java](../src/BaekJoon/Segment_Tree/P15561_2.java) |
| [15678](https://www.acmicpc.net/problem/15678) |  | py | 1 | 2025-05-19 | 2025-05-19 |  | [P15678.py](../src/BaekJoon/Segment_Tree/P15678.py) |
| [18436](https://www.acmicpc.net/problem/18436) |  | java | 2 | 2022-06-21 | 2023-01-24 |  | [P18436.java](../src/BaekJoon/Segment_Tree/P18436.java) [P18436_2.java](../src/BaekJoon/Segment_Tree/P18436_2.java) |
| [24441](https://www.acmicpc.net/problem/24441) |  | py | 4 | 2025-05-19 | 2026-11-25 | Data_Structure | [P24441.py](../src/BaekJoon/Data_Structure/P24441.py) [P24441.py](../src/BaekJoon/Segment_Tree/P24441.py) [P24441_2.py](../src/BaekJoon/Segment_Tree/P24441_2.py) [P24441_3.py](../src/BaekJoon/Segment_Tree/P24441_3.py) |

## DFS

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1068](https://www.acmicpc.net/problem/1068) |  | java | 1 | 2021-11-10 | 2023-01-24 |  | [P1068.java](../src/BaekJoon/DFS/P1068.java) |
| [1240](https://www.acmicpc.net/problem/1240) |  | java | 2 | 2021-12-16 | 2023-01-24 |  | [P1240.java](../src/BaekJoon/DFS/P1240.java) [P1240_2.java](../src/BaekJoon/DFS/P1240_2.java) |
| [1245](https://www.acmicpc.net/problem/1245) |  | java | 1 | 2022-07-30 | 2023-01-24 |  | [P1245.java](../src/BaekJoon/DFS/P1245.java) |
| [1388](https://www.acmicpc.net/problem/1388) |  | java | 3 | 2022-05-16 | 2023-01-24 |  | [P1388.java](../src/BaekJoon/DFS/P1388.java) [P1388_2.java](../src/BaekJoon/DFS/P1388_2.java) [P1388_3.java](../src/BaekJoon/DFS/P1388_3.java) |
| [1405](https://www.acmicpc.net/problem/1405) |  | java | 1 | 2021-11-13 | 2023-01-24 |  | [P1405_C.java](../src/BaekJoon/DFS/P1405_C.java) |
| [1953](https://www.acmicpc.net/problem/1953) |  | java | 2 | 2022-03-08 | 2023-01-24 |  | [P1953.java](../src/BaekJoon/DFS/P1953.java) [P1953_2.java](../src/BaekJoon/DFS/P1953_2.java) |
| [1967](https://www.acmicpc.net/problem/1967) |  | java | 1 | 2022-06-02 | 2023-01-24 |  | [P1967.java](../src/BaekJoon/DFS/P1967.java) |
| [2573](https://www.acmicpc.net/problem/2573) |  | java | 1 | 2021-11-08 | 2023-01-24 |  | [P2573.java](../src/BaekJoon/DFS/P2573.java) |
| [2583](https://www.acmicpc.net/problem/2583) |  | java | 1 | 2022-06-01 | 2023-01-24 |  | [P2583.java](../src/BaekJoon/DFS/P2583.java) |
| [2617](https://www.acmicpc.net/problem/2617) |  | java | 1 | 2021-12-01 | 2023-01-24 |  | [P2617.java](../src/BaekJoon/DFS/P2617.java) |
| [2642](https://www.acmicpc.net/problem/2642) |  | py | 1 | 2023-08-29 | 2023-08-29 |  | [P2642.py](../src/BaekJoon/DFS/P2642.py) |
| [2667](https://www.acmicpc.net/problem/2667) |  | java | 1 | 2021-11-09 | 2023-01-24 |  | [P2667.java](../src/BaekJoon/DFS/P2667.java) |
| [2668](https://www.acmicpc.net/problem/2668) |  | java | 3 | 2020-01-10 | 2026-11-25 | BFS | [P2668.java](../src/BaekJoon/BFS/P2668.java) [P2668.java](../src/BaekJoon/DFS/P2668.java) [P2668_2.java](../src/BaekJoon/DFS/P2668_2.java) |
| [3187](https://www.acmicpc.net/problem/3187) |  | java | 1 | 2022-05-22 | 2023-01-24 |  | [P3187.java](../src/BaekJoon/DFS/P3187.java) |
| [3584](https://www.acmicpc.net/problem/3584) |  | java | 3 | 2022-08-15 | 2023-01-27 |  | [P3584.java](../src/BaekJoon/DFS/P3584.java) [P3584_2.java](../src/BaekJoon/DFS/P3584_2.java) [P3584_UP.java](../src/BaekJoon/DFS/P3584_UP.java) |
| [5567](https://www.acmicpc.net/problem/5567) |  | java | 1 | 2020-08-18 | 2023-01-24 |  | [P5567.java](../src/BaekJoon/DFS/P5567.java) |
| [10216](https://www.acmicpc.net/problem/10216) |  | java | 1 | 2021-11-13 | 2023-01-24 |  | [P10216.java](../src/BaekJoon/DFS/P10216.java) |
| [11266](https://www.acmicpc.net/problem/11266) |  | java | 2 | 2020-05-21 | 2023-01-24 |  | [P11266.java](../src/BaekJoon/DFS/P11266.java) [P11266_2.java](../src/BaekJoon/DFS/P11266_2.java) |
| [11400](https://www.acmicpc.net/problem/11400) |  | java | 2 | 2020-05-24 | 2023-01-24 |  | [P11400.java](../src/BaekJoon/DFS/P11400.java) [P11400_2.java](../src/BaekJoon/DFS/P11400_2.java) |
| [13023](https://www.acmicpc.net/problem/13023) |  | java | 4 | 2020-09-04 | 2023-01-24 |  | [P13023.java](../src/BaekJoon/DFS/P13023.java) [P13023_2.java](../src/BaekJoon/DFS/P13023_2.java) [P13023_3.java](../src/BaekJoon/DFS/P13023_3.java) [P13023_C.java](../src/BaekJoon/DFS/P13023_C.java) |
| [13265](https://www.acmicpc.net/problem/13265) |  | java | 3 | 2022-08-01 | 2023-01-24 |  | [P13265.java](../src/BaekJoon/DFS/P13265.java) [P13265_2.java](../src/BaekJoon/DFS/P13265_2.java) [P13265_3.java](../src/BaekJoon/DFS/P13265_3.java) |
| [13565](https://www.acmicpc.net/problem/13565) |  | java | 1 | 2022-05-31 | 2023-01-24 |  | [P13565.java](../src/BaekJoon/DFS/P13565.java) |
| [14248](https://www.acmicpc.net/problem/14248) |  | java | 1 | 2022-05-31 | 2023-01-24 |  | [P14248.java](../src/BaekJoon/DFS/P14248.java) |
| [14570](https://www.acmicpc.net/problem/14570) |  | py | 1 | 2023-09-06 | 2023-09-06 |  | [P14570.py](../src/BaekJoon/DFS/P14570.py) |
| [14615](https://www.acmicpc.net/problem/14615) |  | java | 2 | 2022-08-16 | 2023-01-24 |  | [P14615.java](../src/BaekJoon/DFS/P14615.java) [P14615_2.java](../src/BaekJoon/DFS/P14615_2.java) |
| [14942](https://www.acmicpc.net/problem/14942) |  | java | 3 | 2023-01-13 | 2023-01-28 |  | [P14942.java](../src/BaekJoon/DFS/P14942.java) [P14942_2.java](../src/BaekJoon/DFS/P14942_2.java) [P14942_3.java](../src/BaekJoon/DFS/P14942_3.java) |
| [15681](https://www.acmicpc.net/problem/15681) |  | java | 1 | 2021-11-13 | 2023-01-24 |  | [P15681.java](../src/BaekJoon/DFS/P15681.java) |
| [15971](https://www.acmicpc.net/problem/15971) |  | java | 4 | 2021-12-04 | 2023-01-24 |  | [P15971.java](../src/BaekJoon/DFS/P15971.java) [P15971_2.java](../src/BaekJoon/DFS/P15971_2.java) [P15971_3.java](../src/BaekJoon/DFS/P15971_3.java) [P15971_4.java](../src/BaekJoon/DFS/P15971_4.java) |
| [16173](https://www.acmicpc.net/problem/16173) |  | java | 1 | 2022-05-15 | 2023-01-24 |  | [P16173.java](../src/BaekJoon/DFS/P16173.java) |
| [17073](https://www.acmicpc.net/problem/17073) |  | java | 1 | 2022-01-05 | 2023-01-24 |  | [P17073.java](../src/BaekJoon/DFS/P17073.java) |
| [17265](https://www.acmicpc.net/problem/17265) |  | java | 3 | 2022-01-10 | 2023-01-24 |  | [P17265.java](../src/BaekJoon/DFS/P17265.java) [P17265_2.java](../src/BaekJoon/DFS/P17265_2.java) [P17265_3.java](../src/BaekJoon/DFS/P17265_3.java) |
| [22352](https://www.acmicpc.net/problem/22352) |  | java | 2 | 2022-01-21 | 2023-01-24 |  | [P22352.java](../src/BaekJoon/DFS/P22352.java) [P22352_2.java](../src/BaekJoon/DFS/P22352_2.java) |
| [24230](https://www.acmicpc.net/problem/24230) |  | java | 1 | 2023-04-24 | 2023-04-24 |  | [P24230.java](../src/BaekJoon/DFS/P24230.java) |

## Graph

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1033](https://www.acmicpc.net/problem/1033) |  | py | 1 | 2025-08-02 | 2025-08-02 |  | [P1033.py](../src/BaekJoon/Graph/P1033.py) |
| [1043](https://www.acmicpc.net/problem/1043) |  | py | 1 | 2025-07-26 | 2025-07-26 |  | [P1043.py](../src/BaekJoon/Graph/P1043.py) |
| [1045](https://www.acmicpc.net/problem/1045) |  | py | 3 | 2025-06-06 | 2025-06-07 |  | [P1045.py](../src/BaekJoon/Graph/P1045.py) [P1045_A.py](../src/BaekJoon/Graph/P1045_A.py) [P1045_S.py](../src/BaekJoon/Graph/P1045_S.py) |
| [1167](https://www.acmicpc.net/problem/1167) |  | py | 1 | 2025-06-10 | 2025-06-10 |  | [P1167.py](../src/BaekJoon/Graph/P1167.py) |
| [1197](https://www.acmicpc.net/problem/1197) |  | py | 1 | 2025-07-14 | 2025-07-14 |  | [P1197.py](../src/BaekJoon/Graph/P1197.py) |
| [1368](https://www.acmicpc.net/problem/1368) |  | py | 1 | 2025-10-16 | 2025-10-16 |  | [P1368.py](../src/BaekJoon/Graph/P1368.py) |
| [1414](https://www.acmicpc.net/problem/1414) |  | py | 1 | 2025-08-18 | 2025-08-18 |  | [P1414.py](../src/BaekJoon/Graph/P1414.py) |
| [1707](https://www.acmicpc.net/problem/1707) |  | java | 1 | 2020-11-04 | 2023-01-24 |  | [P1707.java](../src/BaekJoon/Graph/P1707.java) |
| [1738](https://www.acmicpc.net/problem/1738) |  | py | 1 | 2025-03-09 | 2025-03-09 |  | [P1738.py](../src/BaekJoon/Graph/P1738.py) |
| [1800](https://www.acmicpc.net/problem/1800) |  | py | 1 | 2025-03-09 | 2025-03-09 |  | [P1800.py](../src/BaekJoon/Graph/P1800.py) |
| [2206](https://www.acmicpc.net/problem/2206) | G3 | java | 1 | 2025-08-27 | 2025-08-27 |  | [P2206.java](../src/BaekJoon/Graph/P2206.java) |
| [2307](https://www.acmicpc.net/problem/2307) |  | py | 1 | 2023-07-18 | 2023-07-18 |  | [P2307.py](../src/BaekJoon/Graph/P2307.py) |
| [3182](https://www.acmicpc.net/problem/3182) |  | java | 1 | 2025-08-21 | 2025-08-21 |  | [P3182.java](../src/BaekJoon/Graph/P3182.java) |
| [6091](https://www.acmicpc.net/problem/6091) |  | py | 1 | 2025-03-09 | 2025-03-09 |  | [P6091.py](../src/BaekJoon/Graph/P6091.py) |
| [7562](https://www.acmicpc.net/problem/7562) |  | py | 1 | 2025-07-13 | 2025-07-13 |  | [P7562.py](../src/BaekJoon/Graph/P7562.py) |
| [9372](https://www.acmicpc.net/problem/9372) |  | py | 1 | 2025-07-23 | 2025-07-23 |  | [P9372.py](../src/BaekJoon/Graph/P9372.py) |
| [11404](https://www.acmicpc.net/problem/11404) |  | py | 1 | 2025-07-12 | 2025-07-12 |  | [P11404.py](../src/BaekJoon/Graph/P11404.py) |
| [11559](https://www.acmicpc.net/problem/11559) |  | java | 1 | 2021-06-16 | 2023-01-24 |  | [P11559.java](../src/BaekJoon/Graph/P11559.java) |
| [15886](https://www.acmicpc.net/problem/15886) |  | py | 1 | 2025-07-24 | 2025-07-24 |  | [P15886.py](../src/BaekJoon/Graph/P15886.py) |
| [16118](https://www.acmicpc.net/problem/16118) |  | java | 1 | 2023-07-14 | 2023-07-14 |  | [P16118.java](../src/BaekJoon/Graph/P16118.java) |
| [16137](https://www.acmicpc.net/problem/16137) |  | py | 1 | 2025-03-09 | 2025-03-11 |  | [P16137.py](../src/BaekJoon/Graph/P16137.py) |
| [17070](https://www.acmicpc.net/problem/17070) |  | py | 2 | 2025-01-26 | 2025-07-08 |  | [P17070.py](../src/BaekJoon/Graph/P17070.py) [P17070_S.py](../src/BaekJoon/Graph/P17070_S.py) |
| [24042](https://www.acmicpc.net/problem/24042) |  | py | 1 | 2025-03-09 | 2025-03-09 |  | [P24042.py](../src/BaekJoon/Graph/P24042.py) |
| [32942](https://www.acmicpc.net/problem/32942) |  | py | 1 | 2025-07-22 | 2025-07-22 |  | [P32942.py](../src/BaekJoon/Graph/P32942.py) |

## Dijkstra

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1238](https://www.acmicpc.net/problem/1238) |  | java | 3 | 2019-10-17 | 2026-11-25 |  | [P1238.java](../src/BaekJoon/Dijkstra/P1238.java) [P1238_2.java](../src/BaekJoon/Dijkstra/P1238_2.java) [P1238_3.java](../src/BaekJoon/Dijkstra/P1238_3.java) |
| [1261](https://www.acmicpc.net/problem/1261) |  | py | 1 | 2025-04-30 | 2025-04-30 |  | [P1261.py](../src/BaekJoon/Dijkstra/P1261.py) |
| [1400](https://www.acmicpc.net/problem/1400) |  | py | 1 | 2025-08-12 | 2025-08-12 |  | [P1400.py](../src/BaekJoon/Dijkstra/P1400.py) |
| [1446](https://www.acmicpc.net/problem/1446) |  | java/py | 2 | 2025-04-14 | 2025-04-14 |  | [P1446.java](../src/BaekJoon/Dijkstra/P1446.java) [P1446.py](../src/BaekJoon/Dijkstra/P1446.py) |
| [1504](https://www.acmicpc.net/problem/1504) |  | py | 2 | 2025-04-24 | 2025-04-24 |  | [P1504.py](../src/BaekJoon/Dijkstra/P1504.py) [P1504_2.py](../src/BaekJoon/Dijkstra/P1504_2.py) |
| [1507](https://www.acmicpc.net/problem/1507) |  | java | 1 | 2025-10-04 | 2025-10-08 |  | [P1507.java](../src/BaekJoon/Dijkstra/P1507.java) |
| [1584](https://www.acmicpc.net/problem/1584) |  | py | 1 | 2025-04-13 | 2025-04-15 |  | [P1584.py](../src/BaekJoon/Dijkstra/P1584.py) |
| [1719](https://www.acmicpc.net/problem/1719) |  | java | 1 | 2025-10-07 | 2025-10-09 |  | [P1719.java](../src/BaekJoon/Dijkstra/P1719.java) |
| [1753](https://www.acmicpc.net/problem/1753) |  | java/py | 4 | 2019-08-20 | 2026-11-25 |  | [P1753.java](../src/BaekJoon/Dijkstra/P1753.java) [P1753.py](../src/BaekJoon/Dijkstra/P1753.py) [P1753_2.java](../src/BaekJoon/Dijkstra/P1753_2.java) [P1753_2_A.java](../src/BaekJoon/Dijkstra/P1753_2_A.java) |
| [1916](https://www.acmicpc.net/problem/1916) |  | java/py | 3 | 2025-04-14 | 2026-11-30 |  | [P1916.py](../src/BaekJoon/Dijkstra/P1916.py) [P1916/Main.java](../src/BaekJoon/Dijkstra/P1916/Main.java) [P1916_2.py](../src/BaekJoon/Dijkstra/P1916_2.py) |
| [2665](https://www.acmicpc.net/problem/2665) |  | java | 1 | 2025-10-02 | 2025-10-03 |  | [P2665.java](../src/BaekJoon/Dijkstra/P2665.java) |
| [4485](https://www.acmicpc.net/problem/4485) |  | py | 1 | 2025-09-16 | 2025-09-16 |  | [P4485.py](../src/BaekJoon/Dijkstra/P4485.py) |
| [5972](https://www.acmicpc.net/problem/5972) |  | py | 1 | 2025-04-14 | 2025-04-14 |  | [P5972.py](../src/BaekJoon/Dijkstra/P5972.py) |
| [6248](https://www.acmicpc.net/problem/6248) |  | py | 1 | 2025-10-10 | 2025-10-10 |  | [P6248.py](../src/BaekJoon/Dijkstra/P6248.py) |
| [10282](https://www.acmicpc.net/problem/10282) |  | java | 1 | 2025-10-05 | 2025-10-06 |  | [P10282.java](../src/BaekJoon/Dijkstra/P10282.java) |
| [11779](https://www.acmicpc.net/problem/11779) |  | java | 1 | 2026-11-30 | 2026-11-30 |  | [P11779/Main.java](../src/BaekJoon/Dijkstra/P11779/Main.java) |
| [14497](https://www.acmicpc.net/problem/14497) |  | py | 1 | 2025-10-11 | 2025-10-11 |  | [P14497.py](../src/BaekJoon/Dijkstra/P14497.py) |
| [14938](https://www.acmicpc.net/problem/14938) |  | py | 1 | 2025-07-06 | 2025-07-06 |  | [P14938.py](../src/BaekJoon/Dijkstra/P14938.py) |
| [17396](https://www.acmicpc.net/problem/17396) |  | py | 2 | 2025-04-14 | 2025-04-14 |  | [P17396.py](../src/BaekJoon/Dijkstra/P17396.py) [P17396_2.py](../src/BaekJoon/Dijkstra/P17396_2.py) |
| [18223](https://www.acmicpc.net/problem/18223) |  | java | 1 | 2025-10-12 | 2025-10-12 |  | [P18223.java](../src/BaekJoon/Dijkstra/P18223.java) |
| [18352](https://www.acmicpc.net/problem/18352) |  | py | 1 | 2025-04-07 | 2025-04-11 |  | [P18352.py](../src/BaekJoon/Dijkstra/P18352.py) |
| [20168](https://www.acmicpc.net/problem/20168) |  | py | 4 | 2025-04-15 | 2025-04-16 |  | [20168_4.py](../src/BaekJoon/Dijkstra/20168_4.py) [P20168.py](../src/BaekJoon/Dijkstra/P20168.py) [P20168_2.py](../src/BaekJoon/Dijkstra/P20168_2.py) [P20168_3.py](../src/BaekJoon/Dijkstra/P20168_3.py) |
| [28707](https://www.acmicpc.net/problem/28707) |  | py | 1 | 2025-06-08 | 2025-06-09 |  | [P28707.py](../src/BaekJoon/Dijkstra/P28707.py) |

## Two_Pointer

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1644](https://www.acmicpc.net/problem/1644) |  | java | 2 | 2019-09-29 | 2026-11-25 |  | [P1644.java](../src/BaekJoon/Two_Pointer/P1644.java) [P1644_S.java](../src/BaekJoon/Two_Pointer/P1644_S.java) |
| [1806](https://www.acmicpc.net/problem/1806) |  | java | 3 | 2019-12-13 | 2026-11-25 |  | [P1806.java](../src/BaekJoon/Two_Pointer/P1806.java) [P1806_2.java](../src/BaekJoon/Two_Pointer/P1806_2.java) [P1806_S.java](../src/BaekJoon/Two_Pointer/P1806_S.java) |
| [1940](https://www.acmicpc.net/problem/1940) |  | java | 1 | 2021-09-10 | 2023-01-24 |  | [P1940.java](../src/BaekJoon/Two_Pointer/P1940.java) |
| [2003](https://www.acmicpc.net/problem/2003) |  | java | 2 | 2019-09-29 | 2026-11-25 |  | [P2003.java](../src/BaekJoon/Two_Pointer/P2003.java) [P2003_S.java](../src/BaekJoon/Two_Pointer/P2003_S.java) |
| [2018](https://www.acmicpc.net/problem/2018) |  | java | 2 | 2021-09-03 | 2023-01-24 |  | [P2018.java](../src/BaekJoon/Two_Pointer/P2018.java) [P2018_2.java](../src/BaekJoon/Two_Pointer/P2018_2.java) |
| [2230](https://www.acmicpc.net/problem/2230) |  | java | 1 | 2026-11-24 | 2026-11-24 |  | [P2230/Main.java](../src/BaekJoon/Two_Pointer/P2230/Main.java) |
| [2531](https://www.acmicpc.net/problem/2531) |  | java | 2 | 2021-08-30 | 2023-01-24 |  | [P2531.java](../src/BaekJoon/Two_Pointer/P2531.java) [P2531_2.java](../src/BaekJoon/Two_Pointer/P2531_2.java) |
| [2559](https://www.acmicpc.net/problem/2559) |  | java | 1 | 2021-10-16 | 2023-01-24 |  | [P2559.java](../src/BaekJoon/Two_Pointer/P2559.java) |
| [3273](https://www.acmicpc.net/problem/3273) |  | java | 1 | 2021-10-13 | 2023-01-24 |  | [P3273.java](../src/BaekJoon/Two_Pointer/P3273.java) |
| [6159](https://www.acmicpc.net/problem/6159) |  | java | 1 | 2021-09-22 | 2023-01-24 |  | [P6159.java](../src/BaekJoon/Two_Pointer/P6159.java) |
| [6503](https://www.acmicpc.net/problem/6503) |  | java | 2 | 2021-10-31 | 2023-01-24 |  | [P6503.java](../src/BaekJoon/Two_Pointer/P6503.java) [P6503_2.java](../src/BaekJoon/Two_Pointer/P6503_2.java) |
| [7453](https://www.acmicpc.net/problem/7453) |  | java | 1 | 2020-07-07 | 2026-11-25 |  | [P7453.java](../src/BaekJoon/Two_Pointer/P7453.java) |
| [7795](https://www.acmicpc.net/problem/7795) |  | java | 1 | 2021-10-18 | 2023-01-24 |  | [P7795.java](../src/BaekJoon/Two_Pointer/P7795.java) |
| [10025](https://www.acmicpc.net/problem/10025) |  | java | 1 | 2021-09-11 | 2023-01-24 |  | [P10025.java](../src/BaekJoon/Two_Pointer/P10025.java) |
| [11728](https://www.acmicpc.net/problem/11728) |  | java | 1 | 2020-02-06 | 2026-11-25 |  | [P11728.java](../src/BaekJoon/Two_Pointer/P11728.java) |
| [14246](https://www.acmicpc.net/problem/14246) |  | java | 6 | 2021-10-06 | 2023-01-24 |  | [P14246.java](../src/BaekJoon/Two_Pointer/P14246.java) [P14246_2.java](../src/BaekJoon/Two_Pointer/P14246_2.java) [P14246_3.java](../src/BaekJoon/Two_Pointer/P14246_3.java) [P14246_4.java](../src/BaekJoon/Two_Pointer/P14246_4.java) [P14246_5.java](../src/BaekJoon/Two_Pointer/P14246_5.java) [P14246_C.java](../src/BaekJoon/Two_Pointer/P14246_C.java) |
| [14465](https://www.acmicpc.net/problem/14465) |  | java | 1 | 2021-10-20 | 2023-01-24 |  | [P14465.java](../src/BaekJoon/Two_Pointer/P14465.java) |
| [15459](https://www.acmicpc.net/problem/15459) |  | py | 1 | 2023-09-03 | 2023-09-03 |  | [P15459.py](../src/BaekJoon/Two_Pointer/P15459.py) |
| [15565](https://www.acmicpc.net/problem/15565) |  | java | 2 | 2021-11-07 | 2023-01-24 |  | [P15565.java](../src/BaekJoon/Two_Pointer/P15565.java) [P15565_2.java](../src/BaekJoon/Two_Pointer/P15565_2.java) |
| [16472](https://www.acmicpc.net/problem/16472) |  | java | 1 | 2020-05-17 | 2026-11-25 |  | [P16472.java](../src/BaekJoon/Two_Pointer/P16472.java) |
| [17164](https://www.acmicpc.net/problem/17164) |  | java | 1 | 2021-09-17 | 2023-01-24 |  | [P17164.java](../src/BaekJoon/Two_Pointer/P17164.java) |
| [17609](https://www.acmicpc.net/problem/17609) |  | java | 2 | 2021-10-31 | 2023-01-24 |  | [P17609.java](../src/BaekJoon/Two_Pointer/P17609.java) [P17609_2.java](../src/BaekJoon/Two_Pointer/P17609_2.java) |
| [20922](https://www.acmicpc.net/problem/20922) |  | java | 1 | 2021-11-08 | 2023-01-24 |  | [P20922.java](../src/BaekJoon/Two_Pointer/P20922.java) |

## Data_Structure

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1021](https://www.acmicpc.net/problem/1021) |  | java | 5 | 2020-02-18 | 2026-11-25 |  | [P1021.java](../src/BaekJoon/Data_Structure/P1021.java) [P1021_2.java](../src/BaekJoon/Data_Structure/P1021_2.java) [P1021_3.java](../src/BaekJoon/Data_Structure/P1021_3.java) [P1021_4.java](../src/BaekJoon/Data_Structure/P1021_4.java) [P1021_5.java](../src/BaekJoon/Data_Structure/P1021_5.java) |
| [1158](https://www.acmicpc.net/problem/1158) |  | java | 1 | 2019-07-04 | 2026-11-25 |  | [P1158.java](../src/BaekJoon/Data_Structure/P1158.java) |
| [1351](https://www.acmicpc.net/problem/1351) |  | py | 1 | 2025-09-20 | 2025-09-20 |  | [P1351.py](../src/BaekJoon/Data_Structure/P1351.py) |
| [1966](https://www.acmicpc.net/problem/1966) |  | java | 3 | 2019-07-10 | 2026-11-25 |  | [P1966.java](../src/BaekJoon/Data_Structure/P1966.java) [P1966_2.java](../src/BaekJoon/Data_Structure/P1966_2.java) [P1966_3.java](../src/BaekJoon/Data_Structure/P1966_3.java) |
| [2002](https://www.acmicpc.net/problem/2002) |  | java | 1 | 2025-08-30 | 2025-08-30 |  | [P2002.java](../src/BaekJoon/Data_Structure/P2002.java) |
| [2161](https://www.acmicpc.net/problem/2161) |  | java | 3 | 2019-08-20 | 2026-11-25 |  | [AP2161.java](../src/BaekJoon/Data_Structure/AP2161.java) [P2161_2.java](../src/BaekJoon/Data_Structure/P2161_2.java) [P2161_3.java](../src/BaekJoon/Data_Structure/P2161_3.java) |
| [2164](https://www.acmicpc.net/problem/2164) |  | java | 1 | 2019-10-10 | 2026-11-25 |  | [P2164.java](../src/BaekJoon/Data_Structure/P2164.java) |
| [3117](https://www.acmicpc.net/problem/3117) |  | py | 1 | 2023-08-12 | 2023-08-12 |  | [P3117.py](../src/BaekJoon/Data_Structure/P3117.py) |
| [5430](https://www.acmicpc.net/problem/5430) |  | java | 7 | 2019-07-10 | 2026-11-25 |  | [P5430.java](../src/BaekJoon/Data_Structure/P5430.java) [P5430_2.java](../src/BaekJoon/Data_Structure/P5430_2.java) [P5430_2_A.java](../src/BaekJoon/Data_Structure/P5430_2_A.java) [P5430_3.java](../src/BaekJoon/Data_Structure/P5430_3.java) [P5430_4.java](../src/BaekJoon/Data_Structure/P5430_4.java) [P5430_5.java](../src/BaekJoon/Data_Structure/P5430_5.java) [P5430_Fuck.java](../src/BaekJoon/Data_Structure/P5430_Fuck.java) |
| [10845](https://www.acmicpc.net/problem/10845) |  | java | 8 | 2019-07-10 | 2026-11-25 |  | [P10845.java](../src/BaekJoon/Data_Structure/P10845.java) [P10845_2.java](../src/BaekJoon/Data_Structure/P10845_2.java) [P10845_2_A.java](../src/BaekJoon/Data_Structure/P10845_2_A.java) [P10845_3.java](../src/BaekJoon/Data_Structure/P10845_3.java) [P10845_3_A.java](../src/BaekJoon/Data_Structure/P10845_3_A.java) [P10845_4.java](../src/BaekJoon/Data_Structure/P10845_4.java) [P10845_5.java](../src/BaekJoon/Data_Structure/P10845_5.java) [P10845_6.java](../src/BaekJoon/Data_Structure/P10845_6.java) |
| [10866](https://www.acmicpc.net/problem/10866) |  | java | 1 | 2019-07-06 | 2026-11-25 |  | [P10866.java](../src/BaekJoon/Data_Structure/P10866.java) |
| [11279](https://www.acmicpc.net/problem/11279) |  | java | 2 | 2020-01-10 | 2026-11-25 | Priority_Queue | [P11279.java](../src/BaekJoon/Data_Structure/P11279.java) [P11279.java](../src/BaekJoon/Priority_Queue/P11279.java) |
| [11866](https://www.acmicpc.net/problem/11866) |  | java | 2 | 2019-09-25 | 2026-11-25 |  | [P11866.java](../src/BaekJoon/Data_Structure/P11866.java) [P11866_S.java](../src/BaekJoon/Data_Structure/P11866_S.java) |
| [12767](https://www.acmicpc.net/problem/12767) |  | py | 1 | 2023-09-03 | 2023-09-03 |  | [P12767.py](../src/BaekJoon/Data_Structure/P12767.py) |
| [14425](https://www.acmicpc.net/problem/14425) |  | py | 1 | 2025-06-19 | 2025-06-19 |  | [P14425.py](../src/BaekJoon/Data_Structure/P14425.py) |
| [14725](https://www.acmicpc.net/problem/14725) |  | py | 2 | 2023-01-17 | 2023-01-17 |  | [P14725.py](../src/BaekJoon/Data_Structure/P14725.py) [P14725_2.py](../src/BaekJoon/Data_Structure/P14725_2.py) |
| [17398](https://www.acmicpc.net/problem/17398) |  | py | 1 | 2023-07-27 | 2023-07-27 |  | [P17398.py](../src/BaekJoon/Data_Structure/P17398.py) |
| [18258](https://www.acmicpc.net/problem/18258) |  | java | 2 | 2020-03-01 | 2026-11-25 |  | [P18258.java](../src/BaekJoon/Data_Structure/P18258.java) [P18258_2.java](../src/BaekJoon/Data_Structure/P18258_2.java) |
| [25757](https://www.acmicpc.net/problem/25757) |  | java | 1 | 2025-12-15 | 2025-12-16 |  | [P25757.java](../src/BaekJoon/Data_Structure/P25757.java) |

## Geometry

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1002](https://www.acmicpc.net/problem/1002) |  | java | 6 | 2019-08-20 | 2026-11-25 |  | [P1002.java](../src/BaekJoon/Geometry/P1002.java) [P1002_2.java](../src/BaekJoon/Geometry/P1002_2.java) [P1002_2_A.java](../src/BaekJoon/Geometry/P1002_2_A.java) [P1002_3.java](../src/BaekJoon/Geometry/P1002_3.java) [P1002_3_A.java](../src/BaekJoon/Geometry/P1002_3_A.java) [P1002_4.java](../src/BaekJoon/Geometry/P1002_4.java) |
| [1004](https://www.acmicpc.net/problem/1004) |  | java | 1 | 2020-02-24 | 2026-11-25 |  | [P1004.java](../src/BaekJoon/Geometry/P1004.java) |
| [1064](https://www.acmicpc.net/problem/1064) |  | java | 1 | 2020-10-20 | 2026-11-25 |  | [P1064.java](../src/BaekJoon/Geometry/P1064.java) |
| [1297](https://www.acmicpc.net/problem/1297) |  | java | 1 | 2020-08-07 | 2026-11-25 |  | [P1297.java](../src/BaekJoon/Geometry/P1297.java) |
| [3009](https://www.acmicpc.net/problem/3009) |  | java | 2 | 2020-01-05 | 2026-11-25 |  | [P3009.java](../src/BaekJoon/Geometry/P3009.java) [P3009_2.java](../src/BaekJoon/Geometry/P3009_2.java) |
| [3034](https://www.acmicpc.net/problem/3034) |  | java | 1 | 2020-03-20 | 2026-11-25 |  | [P3034.java](../src/BaekJoon/Geometry/P3034.java) |
| [3053](https://www.acmicpc.net/problem/3053) |  | java | 1 | 2020-02-19 | 2026-11-25 |  | [P3053.java](../src/BaekJoon/Geometry/P3053.java) |
| [6439](https://www.acmicpc.net/problem/6439) |  | py | 1 | 2023-08-16 | 2023-08-16 |  | [P6439.py](../src/BaekJoon/Geometry/P6439.py) |
| [9015](https://www.acmicpc.net/problem/9015) |  | py | 1 | 2023-08-22 | 2023-08-22 |  | [P9015.py](../src/BaekJoon/Geometry/P9015.py) |
| [10101](https://www.acmicpc.net/problem/10101) |  | java | 1 | 2019-09-08 | 2026-11-25 |  | [P10101.java](../src/BaekJoon/Geometry/P10101.java) |
| [10569](https://www.acmicpc.net/problem/10569) |  | java | 1 | 2020-01-26 | 2026-11-25 |  | [P10569.java](../src/BaekJoon/Geometry/P10569.java) |
| [11758](https://www.acmicpc.net/problem/11758) |  | java | 1 | 2020-01-26 | 2026-11-25 |  | [P11758.java](../src/BaekJoon/Geometry/P11758.java) |
| [13222](https://www.acmicpc.net/problem/13222) |  | java | 1 | 2023-05-02 | 2026-11-25 |  | [P13222.java](../src/BaekJoon/Geometry/P13222.java) |
| [14681](https://www.acmicpc.net/problem/14681) |  | java | 2 | 2019-08-27 | 2026-11-25 |  | [P14681.java](../src/BaekJoon/Geometry/P14681.java) [P14681_A.java](../src/BaekJoon/Geometry/P14681_A.java) |
| [16479](https://www.acmicpc.net/problem/16479) |  | java | 1 | 2022-12-04 | 2026-11-25 |  | [P16479.java](../src/BaekJoon/Geometry/P16479.java) |
| [16483](https://www.acmicpc.net/problem/16483) |  | java | 1 | 2019-09-18 | 2026-11-25 |  | [P16483.java](../src/BaekJoon/Geometry/P16483.java) |
| [16485](https://www.acmicpc.net/problem/16485) |  | py | 1 | 2023-01-13 | 2023-01-13 |  | [P16485.py](../src/BaekJoon/Geometry/P16485.py) |
| [17177](https://www.acmicpc.net/problem/17177) |  | java | 1 | 2019-05-19 | 2026-11-25 |  | [P17177.java](../src/BaekJoon/Geometry/P17177.java) |
| [22938](https://www.acmicpc.net/problem/22938) |  | py | 1 | 2022-12-12 | 2022-12-12 |  | [P22938.py](../src/BaekJoon/Geometry/P22938.py) |

## Simulation

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1063](https://www.acmicpc.net/problem/1063) |  | py | 1 | 2025-06-28 | 2025-06-28 |  | [P1063.py](../src/BaekJoon/Simulation/P1063.py) |
| [1091](https://www.acmicpc.net/problem/1091) |  | py | 1 | 2025-07-30 | 2025-07-30 |  | [P1091.py](../src/BaekJoon/Simulation/P1091.py) |
| [1547](https://www.acmicpc.net/problem/1547) |  | java | 3 | 2019-09-29 | 2026-11-25 |  | [P1547.java](../src/BaekJoon/Simulation/P1547.java) [P1547_2.java](../src/BaekJoon/Simulation/P1547_2.java) [P1547_S.java](../src/BaekJoon/Simulation/P1547_S.java) |
| [1592](https://www.acmicpc.net/problem/1592) |  | java | 1 | 2020-08-16 | 2026-11-25 |  | [P1592.java](../src/BaekJoon/Simulation/P1592.java) |
| [1672](https://www.acmicpc.net/problem/1672) |  | java | 2 | 2020-10-21 | 2026-11-25 |  | [P1672.java](../src/BaekJoon/Simulation/P1672.java) [P1672_2.java](../src/BaekJoon/Simulation/P1672_2.java) |
| [1917](https://www.acmicpc.net/problem/1917) |  | py | 1 | 2023-08-29 | 2023-08-29 |  | [P1917.py](../src/BaekJoon/Simulation/P1917.py) |
| [2979](https://www.acmicpc.net/problem/2979) |  | java | 1 | 2020-01-08 | 2026-11-25 |  | [P2979.java](../src/BaekJoon/Simulation/P2979.java) |
| [3028](https://www.acmicpc.net/problem/3028) |  | java | 2 | 2020-01-15 | 2026-11-25 |  | [P3028.java](../src/BaekJoon/Simulation/P3028.java) [P3028_Q.java](../src/BaekJoon/Simulation/P3028_Q.java) |
| [3954](https://www.acmicpc.net/problem/3954) |  | py | 1 | 2023-09-10 | 2023-09-10 |  | [P3954.py](../src/BaekJoon/Simulation/P3954.py) |
| [5212](https://www.acmicpc.net/problem/5212) |  | java | 2 | 2019-09-23 | 2026-11-25 |  | [P5212.java](../src/BaekJoon/Simulation/P5212.java) [P5212_S.java](../src/BaekJoon/Simulation/P5212_S.java) |
| [5566](https://www.acmicpc.net/problem/5566) |  | java | 1 | 2019-10-26 | 2026-11-25 |  | [P5566.java](../src/BaekJoon/Simulation/P5566.java) |
| [5612](https://www.acmicpc.net/problem/5612) |  | java | 1 | 2020-03-22 | 2026-11-25 |  | [P5612.java](../src/BaekJoon/Simulation/P5612.java) |
| [6359](https://www.acmicpc.net/problem/6359) |  | java | 2 | 2019-12-13 | 2026-11-25 |  | [P6359.java](../src/BaekJoon/Simulation/P6359.java) [P6359_2.java](../src/BaekJoon/Simulation/P6359_2.java) |
| [14503](https://www.acmicpc.net/problem/14503) |  | py | 1 | 2025-07-07 | 2025-07-07 |  | [P14503.py](../src/BaekJoon/Simulation/P14503.py) |
| [14719](https://www.acmicpc.net/problem/14719) |  | java | 1 | 2020-02-04 | 2026-11-25 |  | [P14719.java](../src/BaekJoon/Simulation/P14719.java) |
| [14891](https://www.acmicpc.net/problem/14891) |  | java | 1 | 2020-02-04 | 2026-11-25 |  | [P14891.java](../src/BaekJoon/Simulation/P14891.java) |
| [21611](https://www.acmicpc.net/problem/21611) |  | java | 1 | 2023-07-27 | 2023-07-27 |  | [P21611.java](../src/BaekJoon/Simulation/P21611.java) |
| [24263](https://www.acmicpc.net/problem/24263) |  | py | 1 | 2025-11-17 | 2025-11-17 |  | [P24263.py](../src/BaekJoon/Simulation/P24263.py) |

## Divide_Conquer

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1074](https://www.acmicpc.net/problem/1074) |  | java | 3 | 2019-05-07 | 2026-11-25 |  | [P1074.java](../src/BaekJoon/Divide_Conquer/P1074.java) [P1074_2.java](../src/BaekJoon/Divide_Conquer/P1074_2.java) [Q1074.java](../src/BaekJoon/Divide_Conquer/Q1074.java) |
| [1629](https://www.acmicpc.net/problem/1629) |  | java | 2 | 2019-08-20 | 2026-11-25 |  | [P1629.java](../src/BaekJoon/Divide_Conquer/P1629.java) [P1629_C.java](../src/BaekJoon/Divide_Conquer/P1629_C.java) |
| [1780](https://www.acmicpc.net/problem/1780) |  | java | 1 | 2020-01-10 | 2026-11-25 |  | [P1780.java](../src/BaekJoon/Divide_Conquer/P1780.java) |
| [1802](https://www.acmicpc.net/problem/1802) |  | py | 1 | 2025-09-11 | 2025-09-11 |  | [P1802.py](../src/BaekJoon/Divide_Conquer/P1802.py) |
| [1992](https://www.acmicpc.net/problem/1992) |  | java | 1 | 2020-02-08 | 2026-11-25 |  | [P1992.java](../src/BaekJoon/Divide_Conquer/P1992.java) |
| [2086](https://www.acmicpc.net/problem/2086) |  | java | 2 | 2020-05-14 | 2026-11-25 | Math | [P2086.java](../src/BaekJoon/Divide_Conquer/P2086.java) [P2086.java](../src/BaekJoon/Math/P2086.java) |
| [2104](https://www.acmicpc.net/problem/2104) |  | java | 12 | 2020-06-08 | 2026-11-25 | Segment_Tree | [P2104.java](../src/BaekJoon/Divide_Conquer/P2104.java) [P2104_2.java](../src/BaekJoon/Divide_Conquer/P2104_2.java) [P2104_3.java](../src/BaekJoon/Divide_Conquer/P2104_3.java) [P2104_4.java](../src/BaekJoon/Divide_Conquer/P2104_4.java) [P2104_5.java](../src/BaekJoon/Divide_Conquer/P2104_5.java) [P2104_6.java](../src/BaekJoon/Divide_Conquer/P2104_6.java) [P2104.java](../src/BaekJoon/Segment_Tree/P2104.java) [P2104_2.java](../src/BaekJoon/Segment_Tree/P2104_2.java) [P2104_3.java](../src/BaekJoon/Segment_Tree/P2104_3.java) [P2104_4.java](../src/BaekJoon/Segment_Tree/P2104_4.java) [P2104_5.java](../src/BaekJoon/Segment_Tree/P2104_5.java) [P2104_6.java](../src/BaekJoon/Segment_Tree/P2104_6.java) |
| [2339](https://www.acmicpc.net/problem/2339) |  | py | 1 | 2023-08-04 | 2023-08-04 |  | [P2339.py](../src/BaekJoon/Divide_Conquer/P2339.py) |
| [2447](https://www.acmicpc.net/problem/2447) |  | java | 4 | 2019-04-29 | 2026-11-25 |  | [P2447.java](../src/BaekJoon/Divide_Conquer/P2447.java) [P2447_2.java](../src/BaekJoon/Divide_Conquer/P2447_2.java) [P2447_3.java](../src/BaekJoon/Divide_Conquer/P2447_3.java) [P2447_4.java](../src/BaekJoon/Divide_Conquer/P2447_4.java) |
| [2749](https://www.acmicpc.net/problem/2749) |  | java | 2 | 2019-05-19 | 2026-11-25 |  | [P2749.java](../src/BaekJoon/Divide_Conquer/P2749.java) [P2749_X.java](../src/BaekJoon/Divide_Conquer/P2749_X.java) |
| [11444](https://www.acmicpc.net/problem/11444) |  | java | 3 | 2019-05-19 | 2026-11-25 |  | [P11444.java](../src/BaekJoon/Divide_Conquer/P11444.java) [P11444_123.java](../src/BaekJoon/Divide_Conquer/P11444_123.java) [P11444_2.java](../src/BaekJoon/Divide_Conquer/P11444_2.java) |
| [12846](https://www.acmicpc.net/problem/12846) |  | java | 4 | 2020-06-08 | 2023-01-24 |  | [P12846.java](../src/BaekJoon/Divide_Conquer/P12846.java) [P12846_2.java](../src/BaekJoon/Divide_Conquer/P12846_2.java) [P12846_3.java](../src/BaekJoon/Divide_Conquer/P12846_3.java) [P12846_4.java](../src/BaekJoon/Divide_Conquer/P12846_4.java) |
| [12850](https://www.acmicpc.net/problem/12850) |  | py | 1 | 2023-07-05 | 2023-07-05 |  | [P12850.py](../src/BaekJoon/Divide_Conquer/P12850.py) |
| [13977](https://www.acmicpc.net/problem/13977) |  | java | 1 | 2020-05-11 | 2026-11-25 |  | [P13977.java](../src/BaekJoon/Divide_Conquer/P13977.java) |
| [14289](https://www.acmicpc.net/problem/14289) |  | py | 1 | 2023-08-07 | 2023-08-07 |  | [P14289.py](../src/BaekJoon/Divide_Conquer/P14289.py) |
| [16134](https://www.acmicpc.net/problem/16134) |  | java | 2 | 2020-05-11 | 2026-11-25 |  | [P16134.java](../src/BaekJoon/Divide_Conquer/P16134.java) [P16134_2.java](../src/BaekJoon/Divide_Conquer/P16134_2.java) |
| [18222](https://www.acmicpc.net/problem/18222) |  | java | 3 | 2020-01-29 | 2026-11-25 |  | [P18222.java](../src/BaekJoon/Divide_Conquer/P18222.java) [P18222_2.java](../src/BaekJoon/Divide_Conquer/P18222_2.java) [P18222_3.java](../src/BaekJoon/Divide_Conquer/P18222_3.java) |

## GCD_LCM

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1188](https://www.acmicpc.net/problem/1188) |  | java | 2 | 2019-11-19 | 2026-11-25 |  | [P1188.java](../src/BaekJoon/GCD_LCM/P1188.java) [P1188_S.java](../src/BaekJoon/GCD_LCM/P1188_S.java) |
| [1850](https://www.acmicpc.net/problem/1850) |  | java | 1 | 2019-09-15 | 2026-11-25 |  | [P1850.java](../src/BaekJoon/GCD_LCM/P1850.java) |
| [1934](https://www.acmicpc.net/problem/1934) |  | java | 1 | 2019-05-08 | 2026-11-25 |  | [P1934.java](../src/BaekJoon/GCD_LCM/P1934.java) |
| [2436](https://www.acmicpc.net/problem/2436) |  | java | 1 | 2019-04-29 | 2026-11-25 |  | [P2436.java](../src/BaekJoon/GCD_LCM/P2436.java) |
| [2485](https://www.acmicpc.net/problem/2485) |  | java | 3 | 2020-04-19 | 2026-11-25 |  | [P2485.java](../src/BaekJoon/GCD_LCM/P2485.java) [P2485_2.java](../src/BaekJoon/GCD_LCM/P2485_2.java) [P2485_C.java](../src/BaekJoon/GCD_LCM/P2485_C.java) |
| [2609](https://www.acmicpc.net/problem/2609) |  | java | 4 | 2019-07-16 | 2026-11-25 |  | [P2609.java](../src/BaekJoon/GCD_LCM/P2609.java) [P2609_2.java](../src/BaekJoon/GCD_LCM/P2609_2.java) [P2609_2_A.java](../src/BaekJoon/GCD_LCM/P2609_2_A.java) [P2609_3.java](../src/BaekJoon/GCD_LCM/P2609_3.java) |
| [2942](https://www.acmicpc.net/problem/2942) |  | java | 2 | 2019-10-26 | 2026-11-25 |  | [P2942.java](../src/BaekJoon/GCD_LCM/P2942.java) [P2942_S.java](../src/BaekJoon/GCD_LCM/P2942_S.java) |
| [2981](https://www.acmicpc.net/problem/2981) |  | java | 9 | 2019-07-16 | 2026-11-25 |  | [P2981.java](../src/BaekJoon/GCD_LCM/P2981.java) [P2981_2.java](../src/BaekJoon/GCD_LCM/P2981_2.java) [P2981_2_A.java](../src/BaekJoon/GCD_LCM/P2981_2_A.java) [P2981_2_A0.java](../src/BaekJoon/GCD_LCM/P2981_2_A0.java) [P2981_3.java](../src/BaekJoon/GCD_LCM/P2981_3.java) [P2981_4.java](../src/BaekJoon/GCD_LCM/P2981_4.java) [P2981_5.java](../src/BaekJoon/GCD_LCM/P2981_5.java) [P2981_6S.java](../src/BaekJoon/GCD_LCM/P2981_6S.java) [P2981_T.java](../src/BaekJoon/GCD_LCM/P2981_T.java) |
| [3036](https://www.acmicpc.net/problem/3036) |  | java | 4 | 2019-07-16 | 2026-11-25 |  | [P3036.java](../src/BaekJoon/GCD_LCM/P3036.java) [P3036_2.java](../src/BaekJoon/GCD_LCM/P3036_2.java) [P3036_2_A.java](../src/BaekJoon/GCD_LCM/P3036_2_A.java) [P3036_3.java](../src/BaekJoon/GCD_LCM/P3036_3.java) |
| [5347](https://www.acmicpc.net/problem/5347) |  | py | 1 | 2023-05-28 | 2023-05-28 |  | [P5347.py](../src/BaekJoon/GCD_LCM/P5347.py) |
| [9417](https://www.acmicpc.net/problem/9417) |  | java | 1 | 2020-02-08 | 2026-11-25 |  | [P9417.java](../src/BaekJoon/GCD_LCM/P9417.java) |
| [9613](https://www.acmicpc.net/problem/9613) |  | java/py | 2 | 2020-02-05 | 2026-11-25 |  | [P9613.java](../src/BaekJoon/GCD_LCM/P9613.java) [P9613.py](../src/BaekJoon/GCD_LCM/P9613.py) |
| [10244](https://www.acmicpc.net/problem/10244) |  | java | 4 | 2020-11-07 | 2023-01-24 |  | [P10244.java](../src/BaekJoon/GCD_LCM/P10244.java) [P10244_2.java](../src/BaekJoon/GCD_LCM/P10244_2.java) [P10244_3.java](../src/BaekJoon/GCD_LCM/P10244_3.java) [P10244_4.java](../src/BaekJoon/GCD_LCM/P10244_4.java) |
| [13241](https://www.acmicpc.net/problem/13241) |  | py | 1 | 2023-05-11 | 2023-05-11 |  | [P13241.py](../src/BaekJoon/GCD_LCM/P13241.py) |
| [14490](https://www.acmicpc.net/problem/14490) |  | java | 2 | 2019-08-27 | 2026-11-25 |  | [P14490.java](../src/BaekJoon/GCD_LCM/P14490.java) [P14490_A.java](../src/BaekJoon/GCD_LCM/P14490_A.java) |
| [17087](https://www.acmicpc.net/problem/17087) |  | java | 1 | 2022-11-09 | 2023-01-24 |  | [P17087.java](../src/BaekJoon/GCD_LCM/P17087.java) |

## Binary_Search

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1072](https://www.acmicpc.net/problem/1072) |  | py | 1 | 2025-07-20 | 2025-07-20 |  | [P1072.py](../src/BaekJoon/Binary_Search/P1072.py) |
| [1208](https://www.acmicpc.net/problem/1208) |  | py | 1 | 2023-01-09 | 2023-01-09 |  | [P1208.py](../src/BaekJoon/Binary_Search/P1208.py) |
| [1300](https://www.acmicpc.net/problem/1300) |  | java | 3 | 2019-10-20 | 2026-11-25 |  | [P1300.java](../src/BaekJoon/Binary_Search/P1300.java) [P1300_2.java](../src/BaekJoon/Binary_Search/P1300_2.java) [P1300_3.java](../src/BaekJoon/Binary_Search/P1300_3.java) |
| [1450](https://www.acmicpc.net/problem/1450) |  | py | 1 | 2023-06-26 | 2023-06-26 |  | [P1450.py](../src/BaekJoon/Binary_Search/P1450.py) |
| [1654](https://www.acmicpc.net/problem/1654) |  | java | 2 | 2022-06-04 | 2026-11-25 |  | [P1654.java](../src/BaekJoon/Binary_Search/P1654.java) [P1654_2.java](../src/BaekJoon/Binary_Search/P1654_2.java) |
| [1920](https://www.acmicpc.net/problem/1920) |  | java | 2 | 2019-08-20 | 2026-11-25 |  | [P1920.java](../src/BaekJoon/Binary_Search/P1920.java) [P1920_2.java](../src/BaekJoon/Binary_Search/P1920_2.java) |
| [2110](https://www.acmicpc.net/problem/2110) |  | py | 1 | 2025-12-08 | 2025-12-08 |  | [P2110.py](../src/BaekJoon/Binary_Search/P2110.py) |
| [2512](https://www.acmicpc.net/problem/2512) |  | java | 1 | 2026-11-24 | 2026-11-24 |  | [P2512.java](../src/BaekJoon/Binary_Search/P2512.java) |
| [2776](https://www.acmicpc.net/problem/2776) |  | java | 1 | 2022-12-09 | 2023-01-24 |  | [P2776.java](../src/BaekJoon/Binary_Search/P2776.java) |
| [2805](https://www.acmicpc.net/problem/2805) |  | java | 2 | 2019-08-23 | 2026-11-25 |  | [P2805.java](../src/BaekJoon/Binary_Search/P2805.java) [P2805_2.java](../src/BaekJoon/Binary_Search/P2805_2.java) |
| [2866](https://www.acmicpc.net/problem/2866) |  | java | 1 | 2025-10-20 | 2025-10-21 |  | [P2866.java](../src/BaekJoon/Binary_Search/P2866.java) |
| [10815](https://www.acmicpc.net/problem/10815) |  | java | 3 | 2019-07-04 | 2026-11-25 |  | [P10815.java](../src/BaekJoon/Binary_Search/P10815.java) [P10815_2.java](../src/BaekJoon/Binary_Search/P10815_2.java) [P10815_3.java](../src/BaekJoon/Binary_Search/P10815_3.java) |
| [10816](https://www.acmicpc.net/problem/10816) |  | java | 2 | 2022-05-07 | 2026-11-25 |  | [P10816.java](../src/BaekJoon/Binary_Search/P10816.java) [P10816_2.java](../src/BaekJoon/Binary_Search/P10816_2.java) |
| [11687](https://www.acmicpc.net/problem/11687) |  | java | 3 | 2019-05-22 | 2026-11-25 | Math | [P11687.java](../src/BaekJoon/Binary_Search/P11687.java) [P11687_2.java](../src/BaekJoon/Binary_Search/P11687_2.java) [P11687.java](../src/BaekJoon/Math/P11687.java) |

## Stack

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1287](https://www.acmicpc.net/problem/1287) |  | java | 3 | 2019-08-26 | 2026-11-25 |  | [AP1287.java](../src/BaekJoon/Stack/AP1287.java) [P1287_2.java](../src/BaekJoon/Stack/P1287_2.java) [P1287_3.java](../src/BaekJoon/Stack/P1287_3.java) |
| [1406](https://www.acmicpc.net/problem/1406) |  | java | 4 | 2020-02-01 | 2026-11-25 |  | [P1406.java](../src/BaekJoon/Stack/P1406.java) [P1406_2.java](../src/BaekJoon/Stack/P1406_2.java) [P1406_3.java](../src/BaekJoon/Stack/P1406_3.java) [P1406_C.java](../src/BaekJoon/Stack/P1406_C.java) |
| [1662](https://www.acmicpc.net/problem/1662) |  | py | 1 | 2025-11-02 | 2025-11-02 |  | [P1662.py](../src/BaekJoon/Stack/P1662.py) |
| [1874](https://www.acmicpc.net/problem/1874) |  | java | 10 | 2019-06-03 | 2026-11-25 |  | [P1874.java](../src/BaekJoon/Stack/P1874.java) [P1874_2.java](../src/BaekJoon/Stack/P1874_2.java) [P1874_2_A.java](../src/BaekJoon/Stack/P1874_2_A.java) [P1874_3.java](../src/BaekJoon/Stack/P1874_3.java) [P1874_4.java](../src/BaekJoon/Stack/P1874_4.java) [P1874_5.java](../src/BaekJoon/Stack/P1874_5.java) [P1874_6.java](../src/BaekJoon/Stack/P1874_6.java) [P1874_7.java](../src/BaekJoon/Stack/P1874_7.java) [P1874_8.java](../src/BaekJoon/Stack/P1874_8.java) [P1874_C.java](../src/BaekJoon/Stack/P1874_C.java) |
| [1918](https://www.acmicpc.net/problem/1918) |  | java | 6 | 2019-07-10 | 2026-11-25 |  | [P1918.java](../src/BaekJoon/Stack/P1918.java) [P1918_2.java](../src/BaekJoon/Stack/P1918_2.java) [P1918_2_A.java](../src/BaekJoon/Stack/P1918_2_A.java) [P1918_3.java](../src/BaekJoon/Stack/P1918_3.java) [P1918_4.java](../src/BaekJoon/Stack/P1918_4.java) [P1918_5.java](../src/BaekJoon/Stack/P1918_5.java) |
| [2493](https://www.acmicpc.net/problem/2493) |  | java | 5 | 2020-09-02 | 2023-01-24 |  | [P2493.java](../src/BaekJoon/Stack/P2493.java) [P2493_2.java](../src/BaekJoon/Stack/P2493_2.java) [P2493_3.java](../src/BaekJoon/Stack/P2493_3.java) [P2493_4.java](../src/BaekJoon/Stack/P2493_4.java) [P2493_5.java](../src/BaekJoon/Stack/P2493_5.java) |
| [2504](https://www.acmicpc.net/problem/2504) |  | java | 7 | 2019-09-21 | 2026-11-25 |  | [P2504.java](../src/BaekJoon/Stack/P2504.java) [P2504_2.java](../src/BaekJoon/Stack/P2504_2.java) [P2504_3.java](../src/BaekJoon/Stack/P2504_3.java) [P2504_4.java](../src/BaekJoon/Stack/P2504_4.java) [P2504_5.java](../src/BaekJoon/Stack/P2504_5.java) [P2504_6.java](../src/BaekJoon/Stack/P2504_6.java) [P2504_7.java](../src/BaekJoon/Stack/P2504_7.java) |
| [3986](https://www.acmicpc.net/problem/3986) |  | java | 2 | 2020-02-07 | 2026-11-25 |  | [P3986.java](../src/BaekJoon/Stack/P3986.java) [P3986_S.java](../src/BaekJoon/Stack/P3986_S.java) |
| [9012](https://www.acmicpc.net/problem/9012) |  | java | 1 | 2019-05-07 | 2026-11-25 |  | [P9012.java](../src/BaekJoon/Stack/P9012.java) |
| [9935](https://www.acmicpc.net/problem/9935) |  | java | 7 | 2019-08-20 | 2026-11-25 |  | [P9935.java](../src/BaekJoon/Stack/P9935.java) [P9935_2.java](../src/BaekJoon/Stack/P9935_2.java) [P9935_3.java](../src/BaekJoon/Stack/P9935_3.java) [P9935_4.java](../src/BaekJoon/Stack/P9935_4.java) [P9935_5.java](../src/BaekJoon/Stack/P9935_5.java) [P9935_6.java](../src/BaekJoon/Stack/P9935_6.java) [P9935_T.java](../src/BaekJoon/Stack/P9935_T.java) |
| [10773](https://www.acmicpc.net/problem/10773) |  | java | 3 | 2019-09-21 | 2026-11-25 |  | [P10773.java](../src/BaekJoon/Stack/P10773.java) [P10773_2.java](../src/BaekJoon/Stack/P10773_2.java) [P10773_S.java](../src/BaekJoon/Stack/P10773_S.java) |
| [10799](https://www.acmicpc.net/problem/10799) |  | java | 1 | 2020-01-28 | 2026-11-25 |  | [P10799.java](../src/BaekJoon/Stack/P10799.java) |
| [10828](https://www.acmicpc.net/problem/10828) |  | java | 2 | 2019-08-19 | 2026-11-25 |  | [P10828.java](../src/BaekJoon/Stack/P10828.java) [P10828_2.java](../src/BaekJoon/Stack/P10828_2.java) |
| [17413](https://www.acmicpc.net/problem/17413) |  | java | 2 | 2019-09-24 | 2026-11-25 |  | [P17413.java](../src/BaekJoon/Stack/P17413.java) [P17413_2.java](../src/BaekJoon/Stack/P17413_2.java) |

## Hashing

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1269](https://www.acmicpc.net/problem/1269) |  | java | 2 | 2020-05-12 | 2026-11-25 |  | [P1269.java](../src/BaekJoon/Hashing/P1269.java) [P1269_2.java](../src/BaekJoon/Hashing/P1269_2.java) |
| [1302](https://www.acmicpc.net/problem/1302) |  | java | 2 | 2020-05-01 | 2026-11-25 |  | [P1302.java](../src/BaekJoon/Hashing/P1302.java) [P1302_2.java](../src/BaekJoon/Hashing/P1302_2.java) |
| [1620](https://www.acmicpc.net/problem/1620) |  | java | 2 | 2019-10-12 | 2026-11-25 |  | [P1620.java](../src/BaekJoon/Hashing/P1620.java) [P1620_S.java](../src/BaekJoon/Hashing/P1620_S.java) |
| [1764](https://www.acmicpc.net/problem/1764) |  | java | 6 | 2019-06-08 | 2026-11-25 |  | [P1764.java](../src/BaekJoon/Hashing/P1764.java) [P1764_2.java](../src/BaekJoon/Hashing/P1764_2.java) [P1764_2_A.java](../src/BaekJoon/Hashing/P1764_2_A.java) [P1764_3.java](../src/BaekJoon/Hashing/P1764_3.java) [P1764_4.java](../src/BaekJoon/Hashing/P1764_4.java) [P1764_5.java](../src/BaekJoon/Hashing/P1764_5.java) |
| [1919](https://www.acmicpc.net/problem/1919) |  | java | 2 | 2020-04-29 | 2026-11-25 |  | [P1919.java](../src/BaekJoon/Hashing/P1919.java) [P1919_2.java](../src/BaekJoon/Hashing/P1919_2.java) |
| [3052](https://www.acmicpc.net/problem/3052) |  | java | 1 | 2019-09-24 | 2026-11-25 |  | [P3052.java](../src/BaekJoon/Hashing/P3052.java) |
| [7785](https://www.acmicpc.net/problem/7785) |  | py | 1 | 2023-05-05 | 2023-05-05 |  | [P7785.py](../src/BaekJoon/Hashing/P7785.py) |
| [9375](https://www.acmicpc.net/problem/9375) |  | java | 1 | 2020-01-05 | 2026-11-25 |  | [P9375.java](../src/BaekJoon/Hashing/P9375.java) |
| [10814](https://www.acmicpc.net/problem/10814) |  | java | 1 | 2019-07-20 | 2026-11-25 |  | [P10814.java](../src/BaekJoon/Hashing/P10814.java) |
| [10840](https://www.acmicpc.net/problem/10840) |  | py | 1 | 2023-08-01 | 2023-08-01 |  | [P10840.py](../src/BaekJoon/Hashing/P10840.py) |
| [11652](https://www.acmicpc.net/problem/11652) |  | java | 1 | 2019-06-03 | 2026-11-25 |  | [P11652.java](../src/BaekJoon/Hashing/P11652.java) |
| [12972](https://www.acmicpc.net/problem/12972) |  | java | 1 | 2020-02-13 | 2026-11-25 |  | [P12972.java](../src/BaekJoon/Hashing/P12972.java) |
| [15829](https://www.acmicpc.net/problem/15829) |  | java | 3 | 2020-05-04 | 2026-11-25 |  | [P15829.java](../src/BaekJoon/Hashing/P15829.java) [P15829_2.java](../src/BaekJoon/Hashing/P15829_2.java) [P15829_3.java](../src/BaekJoon/Hashing/P15829_3.java) |

## Prefix_Sum

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1687](https://www.acmicpc.net/problem/1687) |  | java | 1 | 2025-11-06 | 2025-11-06 |  | [P1687.java](../src/BaekJoon/Prefix_Sum/P1687.java) |
| [2015](https://www.acmicpc.net/problem/2015) |  | java | 1 | 2025-10-24 | 2025-10-24 |  | [P2015.java](../src/BaekJoon/Prefix_Sum/P2015.java) |
| [2167](https://www.acmicpc.net/problem/2167) |  | java | 1 | 2019-12-13 | 2026-11-25 |  | [P2167.java](../src/BaekJoon/Prefix_Sum/P2167.java) |
| [2616](https://www.acmicpc.net/problem/2616) |  | py | 2 | 2025-11-30 | 2025-12-01 |  | [P2616.py](../src/BaekJoon/Prefix_Sum/P2616.py) [P2616_2.py](../src/BaekJoon/Prefix_Sum/P2616_2.py) |
| [2811](https://www.acmicpc.net/problem/2811) |  | java | 2 | 2021-09-03 | 2026-11-25 |  | [P2811.java](../src/BaekJoon/Prefix_Sum/P2811.java) [P2811_2.java](../src/BaekJoon/Prefix_Sum/P2811_2.java) |
| [2851](https://www.acmicpc.net/problem/2851) |  | java | 1 | 2019-06-03 | 2026-11-25 |  | [P2851.java](../src/BaekJoon/Prefix_Sum/P2851.java) |
| [5874](https://www.acmicpc.net/problem/5874) |  | java | 1 | 2025-11-19 | 2025-11-19 |  | [P5874.java](../src/BaekJoon/Prefix_Sum/P5874.java) |
| [11658](https://www.acmicpc.net/problem/11658) |  | java | 2 | 2022-12-25 | 2023-01-24 |  | [P11658.java](../src/BaekJoon/Prefix_Sum/P11658.java) [P11658_2.java](../src/BaekJoon/Prefix_Sum/P11658_2.java) |
| [11659](https://www.acmicpc.net/problem/11659) |  | java | 1 | 2022-06-16 | 2023-01-24 |  | [P11659.java](../src/BaekJoon/Prefix_Sum/P11659.java) |
| [13229](https://www.acmicpc.net/problem/13229) |  | py | 1 | 2023-04-13 | 2023-04-13 |  | [P13229.py](../src/BaekJoon/Prefix_Sum/P13229.py) |
| [14929](https://www.acmicpc.net/problem/14929) |  | java | 1 | 2022-12-26 | 2026-11-25 |  | [P14929.java](../src/BaekJoon/Prefix_Sum/P14929.java) |
| [20002](https://www.acmicpc.net/problem/20002) |  | java | 1 | 2020-11-05 | 2026-11-25 |  | [P20002.java](../src/BaekJoon/Prefix_Sum/P20002.java) |

## Recursive

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1030](https://www.acmicpc.net/problem/1030) |  | py | 1 | 2025-07-19 | 2025-07-20 |  | [P1030.py](../src/BaekJoon/Recursive/P1030.py) |
| [2448](https://www.acmicpc.net/problem/2448) |  | java | 6 | 2019-05-07 | 2026-11-25 |  | [AP2448.java](../src/BaekJoon/Recursive/AP2448.java) [P2448_2.java](../src/BaekJoon/Recursive/P2448_2.java) [P2448_3.java](../src/BaekJoon/Recursive/P2448_3.java) [P2448_5.java](../src/BaekJoon/Recursive/P2448_5.java) [P2448_C.java](../src/BaekJoon/Recursive/P2448_C.java) [P2448_S.java](../src/BaekJoon/Recursive/P2448_S.java) |
| [2554](https://www.acmicpc.net/problem/2554) |  | java | 3 | 2019-07-17 | 2026-11-25 |  | [P2554.java](../src/BaekJoon/Recursive/P2554.java) [P2554_2.java](../src/BaekJoon/Recursive/P2554_2.java) [P2554_3.java](../src/BaekJoon/Recursive/P2554_3.java) |
| [10993](https://www.acmicpc.net/problem/10993) |  | java | 2 | 2019-10-05 | 2026-11-25 |  | [P10993.java](../src/BaekJoon/Recursive/P10993.java) [P10993_2.java](../src/BaekJoon/Recursive/P10993_2.java) |
| [10994](https://www.acmicpc.net/problem/10994) |  | java | 3 | 2019-08-31 | 2026-11-25 |  | [P10994.java](../src/BaekJoon/Recursive/P10994.java) [P10994_2.java](../src/BaekJoon/Recursive/P10994_2.java) [P10994_S.java](../src/BaekJoon/Recursive/P10994_S.java) |
| [10997](https://www.acmicpc.net/problem/10997) |  | java | 3 | 2019-08-31 | 2026-11-25 |  | [P10997.java](../src/BaekJoon/Recursive/P10997.java) [P10997_2.java](../src/BaekJoon/Recursive/P10997_2.java) [P10997_3.java](../src/BaekJoon/Recursive/P10997_3.java) |
| [11729](https://www.acmicpc.net/problem/11729) |  | java | 2 | 2019-08-20 | 2026-11-25 |  | [P11729.java](../src/BaekJoon/Recursive/P11729.java) [P11729_2.java](../src/BaekJoon/Recursive/P11729_2.java) |
| [16505](https://www.acmicpc.net/problem/16505) |  | java | 1 | 2019-09-18 | 2026-11-25 |  | [P16505.java](../src/BaekJoon/Recursive/P16505.java) |
| [20164](https://www.acmicpc.net/problem/20164) |  | java | 1 | 2021-07-12 | 2026-11-25 |  | [P20164.java](../src/BaekJoon/Recursive/P20164.java) |

## Bitmask

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1094](https://www.acmicpc.net/problem/1094) |  | java | 1 | 2019-08-19 | 2026-11-25 |  | [P1094.java](../src/BaekJoon/Bitmask/P1094.java) |
| [1194](https://www.acmicpc.net/problem/1194) |  | py | 1 | 2023-06-14 | 2023-06-14 |  | [P1194.py](../src/BaekJoon/Bitmask/P1194.py) |
| [1285](https://www.acmicpc.net/problem/1285) |  | py | 1 | 2023-06-30 | 2023-06-30 |  | [P1285.py](../src/BaekJoon/Bitmask/P1285.py) |
| [1562](https://www.acmicpc.net/problem/1562) |  | py | 1 | 2023-06-16 | 2023-06-16 |  | [P1562.py](../src/BaekJoon/Bitmask/P1562.py) |
| [2098](https://www.acmicpc.net/problem/2098) |  | py | 1 | 2023-06-11 | 2023-06-11 |  | [P2098.py](../src/BaekJoon/Bitmask/P2098.py) |
| [4907](https://www.acmicpc.net/problem/4907) |  | java | 1 | 2025-08-16 | 2026-11-25 |  | [P4907.java](../src/BaekJoon/Bitmask/P4907.java) |
| [17497](https://www.acmicpc.net/problem/17497) |  | java | 4 | 2019-10-05 | 2026-11-25 |  | [P17497.java](../src/BaekJoon/Bitmask/P17497.java) [P17497_2.java](../src/BaekJoon/Bitmask/P17497_2.java) [P17497_3.java](../src/BaekJoon/Bitmask/P17497_3.java) [P17497_4.java](../src/BaekJoon/Bitmask/P17497_4.java) |
| [25166](https://www.acmicpc.net/problem/25166) |  | java | 2 | 2022-05-18 | 2026-11-25 | Math | [P25166.java](../src/BaekJoon/Bitmask/P25166.java) [P25166.java](../src/BaekJoon/Math/P25166.java) |

## Priority_Queue

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1655](https://www.acmicpc.net/problem/1655) |  | java | 1 | 2020-08-20 | 2026-11-25 |  | [P1655.java](../src/BaekJoon/Priority_Queue/P1655.java) |
| [1927](https://www.acmicpc.net/problem/1927) |  | java | 2 | 2020-01-10 | 2026-11-25 |  | [P1927.java](../src/BaekJoon/Priority_Queue/P1927.java) [P1927_2.java](../src/BaekJoon/Priority_Queue/P1927_2.java) |
| [1933](https://www.acmicpc.net/problem/1933) |  | py | 1 | 2023-07-22 | 2023-07-22 |  | [P1933.py](../src/BaekJoon/Priority_Queue/P1933.py) |
| [2014](https://www.acmicpc.net/problem/2014) |  | py | 1 | 2023-06-21 | 2023-06-21 |  | [P2014.py](../src/BaekJoon/Priority_Queue/P2014.py) |
| [2075](https://www.acmicpc.net/problem/2075) |  | py | 1 | 2025-10-26 | 2025-10-26 |  | [P2075.py](../src/BaekJoon/Priority_Queue/P2075.py) |
| [2109](https://www.acmicpc.net/problem/2109) |  | java | 2 | 2026-11-30 | 2026-11-30 |  | [P2109/Main.java](../src/BaekJoon/Priority_Queue/P2109/Main.java) [P2109_2/Main.java](../src/BaekJoon/Priority_Queue/P2109_2/Main.java) |
| [11286](https://www.acmicpc.net/problem/11286) |  | java | 1 | 2020-01-10 | 2026-11-25 |  | [P11286.java](../src/BaekJoon/Priority_Queue/P11286.java) |
| [11920](https://www.acmicpc.net/problem/11920) |  | java | 1 | 2023-08-18 | 2023-08-18 |  | [P11920.java](../src/BaekJoon/Priority_Queue/P11920.java) |

## Fenwick_Tree

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1321](https://www.acmicpc.net/problem/1321) |  | java | 1 | 2023-02-23 | 2023-02-23 |  | [P1321.java](../src/BaekJoon/Fenwick_Tree/P1321.java) |
| [1615](https://www.acmicpc.net/problem/1615) |  | cpp/java/py | 3 | 2022-12-31 | 2023-01-24 |  | [P1615.cpp](../src/BaekJoon/Fenwick_Tree/P1615.cpp) [P1615.java](../src/BaekJoon/Fenwick_Tree/P1615.java) [P1615.py](../src/BaekJoon/Fenwick_Tree/P1615.py) |
| [3895](https://www.acmicpc.net/problem/3895) |  | java | 1 | 2023-04-18 | 2023-04-18 |  | [P3895.java](../src/BaekJoon/Fenwick_Tree/P3895.java) |
| [14245](https://www.acmicpc.net/problem/14245) |  | java | 2 | 2022-12-14 | 2023-01-24 | Segment_Tree | [P14245.java](../src/BaekJoon/Fenwick_Tree/P14245.java) [P14245.java](../src/BaekJoon/Segment_Tree/P14245.java) |
| [16975](https://www.acmicpc.net/problem/16975) |  | java | 2 | 2022-11-30 | 2023-01-24 | Segment_Tree | [P16975.java](../src/BaekJoon/Fenwick_Tree/P16975.java) [P16975.java](../src/BaekJoon/Segment_Tree/P16975.java) |
| [17400](https://www.acmicpc.net/problem/17400) |  | java | 1 | 2023-04-19 | 2023-04-19 |  | [P17400.java](../src/BaekJoon/Fenwick_Tree/P17400.java) |
| [19646](https://www.acmicpc.net/problem/19646) |  | java | 1 | 2023-04-22 | 2023-04-22 |  | [P19646.java](../src/BaekJoon/Fenwick_Tree/P19646.java) |

## LIS

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1365](https://www.acmicpc.net/problem/1365) |  | java | 6 | 2020-01-07 | 2026-11-25 |  | [P1365.java](../src/BaekJoon/LIS/P1365.java) [P1365_2.java](../src/BaekJoon/LIS/P1365_2.java) [P1365_C.java](../src/BaekJoon/LIS/P1365_C.java) [P1365_C2.java](../src/BaekJoon/LIS/P1365_C2.java) [P1365_CC.java](../src/BaekJoon/LIS/P1365_CC.java) [P1365_CCC.java](../src/BaekJoon/LIS/P1365_CCC.java) |
| [1818](https://www.acmicpc.net/problem/1818) |  | java | 1 | 2022-07-18 | 2023-01-24 |  | [P1818.java](../src/BaekJoon/LIS/P1818.java) |
| [2550](https://www.acmicpc.net/problem/2550) |  | java | 1 | 2022-07-18 | 2023-01-24 |  | [P2550.java](../src/BaekJoon/LIS/P2550.java) |
| [2568](https://www.acmicpc.net/problem/2568) |  | java | 2 | 2020-01-07 | 2026-11-25 |  | [P2568.java](../src/BaekJoon/LIS/P2568.java) [P2568_2.java](../src/BaekJoon/LIS/P2568_2.java) |
| [11053](https://www.acmicpc.net/problem/11053) |  | java/py | 6 | 2019-07-20 | 2026-11-25 |  | [P11053.java](../src/BaekJoon/LIS/P11053.java) [P11053.py](../src/BaekJoon/LIS/P11053.py) [P11053_2.java](../src/BaekJoon/LIS/P11053_2.java) [P11053_2_A.java](../src/BaekJoon/LIS/P11053_2_A.java) [P11053_3.java](../src/BaekJoon/LIS/P11053_3.java) [P11053_4.java](../src/BaekJoon/LIS/P11053_4.java) |
| [12015](https://www.acmicpc.net/problem/12015) |  | java | 1 | 2020-01-07 | 2026-11-25 |  | [P12015.java](../src/BaekJoon/LIS/P12015.java) |
| [12738](https://www.acmicpc.net/problem/12738) |  | java | 1 | 2020-01-07 | 2026-11-25 |  | [P12738.java](../src/BaekJoon/LIS/P12738.java) |

## Ad_Hoc

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1034](https://www.acmicpc.net/problem/1034) |  | py | 2 | 2025-07-03 | 2025-08-03 | Brute_Force | [P1034.py](../src/BaekJoon/Ad_Hoc/P1034.py) [P1034.py](../src/BaekJoon/Brute_Force/P1034.py) |
| [1419](https://www.acmicpc.net/problem/1419) |  | py | 1 | 2025-08-31 | 2025-08-31 |  | [P1419.py](../src/BaekJoon/Ad_Hoc/P1419.py) |
| [1606](https://www.acmicpc.net/problem/1606) |  | py | 1 | 2025-07-17 | 2025-07-25 |  | [P1606.py](../src/BaekJoon/Ad_Hoc/P1606.py) |
| [3158](https://www.acmicpc.net/problem/3158) |  | py | 1 | 2025-11-15 | 2025-11-15 |  | [P3158.py](../src/BaekJoon/Ad_Hoc/P3158.py) |
| [15501](https://www.acmicpc.net/problem/15501) |  | java | 2 | 2020-08-17 | 2026-11-25 |  | [P15501.java](../src/BaekJoon/Ad_Hoc/P15501.java) [P15501_2.java](../src/BaekJoon/Ad_Hoc/P15501_2.java) |
| [34009](https://www.acmicpc.net/problem/34009) |  | py | 1 | 2025-06-16 | 2025-06-16 |  | [P34009.py](../src/BaekJoon/Ad_Hoc/P34009.py) |

## Topological_Sort

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1005](https://www.acmicpc.net/problem/1005) |  | java | 3 | 2019-06-08 | 2026-11-25 |  | [P1005.java](../src/BaekJoon/Topological_Sort/P1005.java) [P1005_2.java](../src/BaekJoon/Topological_Sort/P1005_2.java) [P1005_3.java](../src/BaekJoon/Topological_Sort/P1005_3.java) |
| [1516](https://www.acmicpc.net/problem/1516) |  | java | 5 | 2020-05-28 | 2026-11-25 |  | [P1516.java](../src/BaekJoon/Topological_Sort/P1516.java) [P1516_2.java](../src/BaekJoon/Topological_Sort/P1516_2.java) [P1516_3.java](../src/BaekJoon/Topological_Sort/P1516_3.java) [P1516_4.java](../src/BaekJoon/Topological_Sort/P1516_4.java) [P1516_5.java](../src/BaekJoon/Topological_Sort/P1516_5.java) |
| [1766](https://www.acmicpc.net/problem/1766) |  | java | 3 | 2020-06-05 | 2026-11-25 |  | [P1766.java](../src/BaekJoon/Topological_Sort/P1766.java) [P1766_2.java](../src/BaekJoon/Topological_Sort/P1766_2.java) [P1766_3.java](../src/BaekJoon/Topological_Sort/P1766_3.java) |
| [2252](https://www.acmicpc.net/problem/2252) |  | java | 1 | 2020-01-23 | 2026-11-25 |  | [P2252.java](../src/BaekJoon/Topological_Sort/P2252.java) |
| [3665](https://www.acmicpc.net/problem/3665) |  | py | 1 | 2023-06-19 | 2023-06-19 |  | [P3665.py](../src/BaekJoon/Topological_Sort/P3665.py) |

## LCA

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1761](https://www.acmicpc.net/problem/1761) |  | java | 3 | 2023-01-30 | 2026-11-25 |  | [P1761.java](../src/BaekJoon/LCA/P1761.java) [P1761_2.java](../src/BaekJoon/LCA/P1761_2.java) [P1761_3.java](../src/BaekJoon/LCA/P1761_3.java) |
| [11437](https://www.acmicpc.net/problem/11437) |  | java | 4 | 2023-01-19 | 2023-01-24 |  | [P11437.java](../src/BaekJoon/LCA/P11437.java) [P11437_2.java](../src/BaekJoon/LCA/P11437_2.java) [P11437_AC.java](../src/BaekJoon/LCA/P11437_AC.java) [P11437_C.java](../src/BaekJoon/LCA/P11437_C.java) |
| [11438](https://www.acmicpc.net/problem/11438) |  | java | 1 | 2023-01-25 | 2023-01-30 |  | [P11438.java](../src/BaekJoon/LCA/P11438.java) |
| [17435](https://www.acmicpc.net/problem/17435) |  | py | 1 | 2023-06-28 | 2023-06-28 |  | [P17435.py](../src/BaekJoon/LCA/P17435.py) |

## Floyd_Warshall

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1058](https://www.acmicpc.net/problem/1058) |  | py | 1 | 2025-07-21 | 2025-07-21 |  | [P1058.py](../src/BaekJoon/Floyd_Warshall/P1058.py) |
| [11403](https://www.acmicpc.net/problem/11403) |  | java | 3 | 2019-10-26 | 2026-11-25 |  | [P11403.java](../src/BaekJoon/Floyd_Warshall/P11403.java) [P11403_2.java](../src/BaekJoon/Floyd_Warshall/P11403_2.java) [P11403_S.java](../src/BaekJoon/Floyd_Warshall/P11403_S.java) |
| [13141](https://www.acmicpc.net/problem/13141) |  | java | 1 | 2023-02-21 | 2023-02-22 |  | [P13141.java](../src/BaekJoon/Floyd_Warshall/P13141.java) |

## Tree

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1991](https://www.acmicpc.net/problem/1991) |  | java | 1 | 2019-07-06 | 2026-11-25 |  | [P1991.java](../src/BaekJoon/Tree/P1991.java) |
| [2213](https://www.acmicpc.net/problem/2213) |  | py | 1 | 2023-06-25 | 2023-06-25 |  | [P2213.py](../src/BaekJoon/Tree/P2213.py) |
| [2263](https://www.acmicpc.net/problem/2263) |  | py | 1 | 2023-06-10 | 2023-06-10 |  | [P2263.py](../src/BaekJoon/Tree/P2263.py) |

## Union_Find

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1717](https://www.acmicpc.net/problem/1717) |  | java | 1 | 2026-11-30 | 2026-11-30 |  | [P1717/Main.java](../src/BaekJoon/Union_Find/P1717/Main.java) |
| [1976](https://www.acmicpc.net/problem/1976) |  | java | 1 | 2019-09-28 | 2026-11-25 |  | [P1976.java](../src/BaekJoon/Union_Find/P1976.java) |
| [4803](https://www.acmicpc.net/problem/4803) |  | java | 1 | 2025-09-27 | 2025-09-27 |  | [P4803.java](../src/BaekJoon/Union_Find/P4803.java) |

## Sweeping

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [1911](https://www.acmicpc.net/problem/1911) |  | java | 5 | 2019-07-12 | 2026-11-25 |  | [P1911.java](../src/BaekJoon/Sweeping/P1911.java) [P1911_2.java](../src/BaekJoon/Sweeping/P1911_2.java) [P1911_3.java](../src/BaekJoon/Sweeping/P1911_3.java) [P1911_4.java](../src/BaekJoon/Sweeping/P1911_4.java) [P1911_C.java](../src/BaekJoon/Sweeping/P1911_C.java) |
| [2170](https://www.acmicpc.net/problem/2170) |  | java | 1 | 2020-09-27 | 2023-01-24 |  | [P2170.java](../src/BaekJoon/Sweeping/P2170.java) |

## ROKA

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [27294](https://www.acmicpc.net/problem/27294) |  | py | 1 | 2023-11-11 | 2023-11-11 |  | [P27294.py](../src/BaekJoon/ROKA/P27294.py) |
| [27323](https://www.acmicpc.net/problem/27323) |  | py | 1 | 2023-11-11 | 2023-11-11 |  | [P27323.py](../src/BaekJoon/ROKA/P27323.py) |
| [27433](https://www.acmicpc.net/problem/27433) |  | py | 1 | 2023-11-11 | 2023-11-11 |  | [P27433.py](../src/BaekJoon/ROKA/P27433.py) |
| [27866](https://www.acmicpc.net/problem/27866) |  | py | 1 | 2023-11-11 | 2023-11-11 |  | [P27866.py](../src/BaekJoon/ROKA/P27866.py) |
| [27959](https://www.acmicpc.net/problem/27959) |  | py | 1 | 2023-11-11 | 2023-11-11 |  | [P27959.py](../src/BaekJoon/ROKA/P27959.py) |

## _Before_Tagging

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [15857](https://www.acmicpc.net/problem/15857) |  | java | 2 | 2019-12-13 | 2023-01-24 |  | [P15857.java](../src/BaekJoon/_Before_Tagging/P15857.java) [P15857_2.java](../src/BaekJoon/_Before_Tagging/P15857_2.java) |

## _Contest

| 문제 | 티어 | 언어 | 시도 | 최초 | 최근 | 기타 분류 | 파일 |
|---|---|---|---:|---|---|---|---|
| [28014](https://www.acmicpc.net/problem/28014) |  | py | 1 | 2023-05-17 | 2023-05-17 |  | [C994/P28014.py](../src/BaekJoon/_Contest/C994/P28014.py) |

## Programmers

| 문제 | 분류 | 언어 | 시도 | 최초 | 최근 | 파일 |
|---|---|---|---:|---|---|---|
| [1835](https://school.programmers.co.kr/learn/courses/30/lessons/1835) | (root) | java | 2 | 2022-07-27 | 2022-07-27 | [](../src/Programmers/P1835.java) [](../src/Programmers/P1835_S.java) |
| [12938](https://school.programmers.co.kr/learn/courses/30/lessons/12938) | (root) | java | 1 | 2023-03-03 | 2023-03-03 | [](../src/Programmers/P12938.java) |
| [42583](https://school.programmers.co.kr/learn/courses/30/lessons/42583) | (root) | java | 3 | 2022-08-16 | 2023-04-18 | [](../src/Programmers/P42583.java) [](../src/Programmers/P42583_2.java) [](../src/Programmers/P42583_3.java) |
| [42626](https://school.programmers.co.kr/learn/courses/30/lessons/42626) | (root) | java | 4 | 2022-08-24 | 2022-08-24 | [](../src/Programmers/P42626.java) [](../src/Programmers/P42626_2.java) [](../src/Programmers/P42626_3.java) [](../src/Programmers/P42626_4.java) |
| [42883](https://school.programmers.co.kr/learn/courses/30/lessons/42883) | (root) | java | 2 | 2022-06-23 | 2022-06-24 | [](../src/Programmers/P42883.java) [](../src/Programmers/P42883_2.java) |
| [84512](https://school.programmers.co.kr/learn/courses/30/lessons/84512) | (root) | java | 1 | 2022-08-16 | 2022-08-16 | [](../src/Programmers/P84512.java) |
| [118667](https://school.programmers.co.kr/learn/courses/30/lessons/118667) | (root) | java | 4 | 2022-08-24 | 2022-08-24 | [](../src/Programmers/P118667.java) [](../src/Programmers/P118667_2.java) [](../src/Programmers/P118667_3.java) [](../src/Programmers/P118667_4.java) |
| [118668](https://school.programmers.co.kr/learn/courses/30/lessons/118668) | (root) | java | 5 | 2022-08-22 | 2023-01-27 | [](../src/Programmers/P118668.java) [](../src/Programmers/P118668_2.java) [](../src/Programmers/P118668_3.java) [](../src/Programmers/P118668_4C.java) [](../src/Programmers/P118668_C.java) |
| [1829](https://school.programmers.co.kr/learn/courses/30/lessons/1829) | BFS | java | 1 | 2022-07-19 | 2022-07-20 | [P1829.java](../src/Programmers/BFS/P1829.java) |
| [1844](https://school.programmers.co.kr/learn/courses/30/lessons/1844) | BFS | java | 2 | 2022-08-04 | 2022-08-04 | [P1844.java](../src/Programmers/BFS/P1844.java) [P1844_2.java](../src/Programmers/BFS/P1844_2.java) |
| [42895](https://school.programmers.co.kr/learn/courses/30/lessons/42895) | DP | java | 1 | 2023-03-05 | 2023-03-05 | [P42895.java](../src/Programmers/DP/P42895.java) |
| [43105](https://school.programmers.co.kr/learn/courses/30/lessons/43105) | DP | java | 1 | 2023-03-01 | 2023-03-01 | [P43105.java](../src/Programmers/DP/P43105.java) |
| [161988](https://school.programmers.co.kr/learn/courses/30/lessons/161988) | DP | java | 1 | 2023-03-05 | 2023-03-05 | [P161988.java](../src/Programmers/DP/P161988.java) |
| [169199](https://school.programmers.co.kr/learn/courses/30/lessons/169199) | DP | py | 1 | 2025-10-13 | 2025-10-13 | [P169199.py](../src/Programmers/DP/P169199.py) |
| [42576](https://school.programmers.co.kr/learn/courses/30/lessons/42576) | Data_Structure | java | 1 | 2026-11-23 | 2026-11-23 | [P42576.java](../src/Programmers/Data_Structure/P42576.java) |
| [42578](https://school.programmers.co.kr/learn/courses/30/lessons/42578) | Data_Structure | java | 1 | 2026-11-23 | 2026-11-23 | [P42578.java](../src/Programmers/Data_Structure/P42578.java) |
| [42586](https://school.programmers.co.kr/learn/courses/30/lessons/42586) | Data_Structure | java | 1 | 2026-11-23 | 2026-11-23 | [P42586.java](../src/Programmers/Data_Structure/P42586.java) |
| [42587](https://school.programmers.co.kr/learn/courses/30/lessons/42587) | Data_Structure | java | 3 | 2022-08-10 | 2026-11-23 | [P42587.java](../src/Programmers/Data_Structure/P42587.java) [P42587_2.java](../src/Programmers/Data_Structure/P42587_2.java) [P42587.java](../src/Programmers/Simulation/P42587.java) |
| [76502](https://school.programmers.co.kr/learn/courses/30/lessons/76502) | Data_Structure | java | 1 | 2022-08-04 | 2022-08-10 | [P76502.java](../src/Programmers/Data_Structure/P76502.java) |
| [59044](https://school.programmers.co.kr/learn/courses/30/lessons/59044) | SQL | sql | 1 | 2023-03-01 | 2023-03-01 | [P59044.sql](../src/Programmers/SQL/P59044.sql) |
| [59046](https://school.programmers.co.kr/learn/courses/30/lessons/59046) | SQL | sql | 1 | 2023-03-03 | 2023-03-03 | [P59046.sql](../src/Programmers/SQL/P59046.sql) |
| [59047](https://school.programmers.co.kr/learn/courses/30/lessons/59047) | SQL | sql | 1 | 2023-03-03 | 2023-03-03 | [P59047.sql](../src/Programmers/SQL/P59047.sql) |
| [59411](https://school.programmers.co.kr/learn/courses/30/lessons/59411) | SQL | sql | 1 | 2023-03-01 | 2023-03-01 | [P59411.sql](../src/Programmers/SQL/P59411.sql) |
| [131529](https://school.programmers.co.kr/learn/courses/30/lessons/131529) | SQL | sql | 1 | 2023-03-01 | 2023-03-01 | [P131529.sql](../src/Programmers/SQL/P131529.sql) |
| [12981](https://school.programmers.co.kr/learn/courses/30/lessons/12981) | Simulation | java | 2 | 2022-08-10 | 2022-08-10 | [P12981.java](../src/Programmers/Simulation/P12981.java) [P12981_2.java](../src/Programmers/Simulation/P12981_2.java) |
| [42842](https://school.programmers.co.kr/learn/courses/30/lessons/42842) | Simulation | java | 1 | 2025-04-08 | 2025-04-08 | [P42842.java](../src/Programmers/Simulation/P42842.java) |
| [77485](https://school.programmers.co.kr/learn/courses/30/lessons/77485) | Simulation | java | 1 | 2022-08-04 | 2022-08-04 | [P77485.java](../src/Programmers/Simulation/P77485.java) |
| [42888](https://school.programmers.co.kr/learn/courses/30/lessons/42888) | String | java | 4 | 2022-07-20 | 2026-11-23 | [P42888.java](../src/Programmers/String/P42888.java) [P42888_2.java](../src/Programmers/String/P42888_2.java) [P42888_3.java](../src/Programmers/String/P42888_3.java) [P42888_S.java](../src/Programmers/String/P42888_S.java) |
| [60057](https://school.programmers.co.kr/learn/courses/30/lessons/60057) | String | java | 1 | 2022-07-20 | 2022-07-21 | [P60057.java](../src/Programmers/String/P60057.java) |
| [72411](https://school.programmers.co.kr/learn/courses/30/lessons/72411) | String | java | 1 | 2022-07-27 | 2022-07-27 | [P72411.java](../src/Programmers/String/P72411.java) |
| [340199](https://school.programmers.co.kr/learn/courses/30/lessons/340199) | learn | java | 1 | 2024-09-20 | 2025-04-10 | [courses_30/lessons/P340199.java](../src/Programmers/learn/courses_30/lessons/P340199.java) |
| [340213](https://school.programmers.co.kr/learn/courses/30/lessons/340213) | learn | java | 1 | 2024-09-18 | 2025-04-10 | [courses_30/lessons/P340213.java](../src/Programmers/learn/courses_30/lessons/P340213.java) |

## Coding_Test

| 회사 | 회차 | 파일 수 |
|---|---|---:|
| Gabia | [Test_2025-05-10](../src/Coding_Test/Gabia/Test_2025-05-10) | 3 |
| KJob | [Test_2025_05_15](../src/Coding_Test/KJob/Test_2025_05_15) | 6 |
| KJob | [Test_2025_05_29](../src/Coding_Test/KJob/Test_2025_05_29) | 9 |
| Kakao | [Test_2022_05_19](../src/Coding_Test/Kakao/Test_2022_05_19) | 1 |
| Kakao | [Test_2024](../src/Coding_Test/Kakao/Test_2024) | 2 |
| Proten | [Test_2025_11_03](../src/Coding_Test/Proten/Test_2025_11_03) | 3 |
| SSAFY | [Test_2023_01_24](../src/Coding_Test/SSAFY/Test_2023_01_24) | 4 |
| SSAFY | [Test_2025_05_24](../src/Coding_Test/SSAFY/Test_2025_05_24) | 2 |
| SSAFY | [Test_2025_11_22](../src/Coding_Test/SSAFY/Test_2025_11_22) | 4 |

## 번호 없는 BOJ 파일 (템플릿/연습/대회)

- [src/BaekJoon/BFS/AreaTest.java](../src/BaekJoon/BFS/AreaTest.java)
- [src/BaekJoon/BackTracking/BackTracking.java](../src/BaekJoon/BackTracking/BackTracking.java)
- [src/BaekJoon/BackTracking/BackTracking_String.java](../src/BaekJoon/BackTracking/BackTracking_String.java)
- [src/BaekJoon/BackTracking/Test.java](../src/BaekJoon/BackTracking/Test.java)
- [src/BaekJoon/BackTracking/Test1.java](../src/BaekJoon/BackTracking/Test1.java)
- [src/BaekJoon/BackTracking/Test2.java](../src/BaekJoon/BackTracking/Test2.java)
- [src/BaekJoon/BaekJoon_Git.java](../src/BaekJoon/BaekJoon_Git.java)
- [src/BaekJoon/DFS/DFS_Main.java](../src/BaekJoon/DFS/DFS_Main.java)
- [src/BaekJoon/DFS/DFS_Test.java](../src/BaekJoon/DFS/DFS_Test.java)
- [src/BaekJoon/Dijkstra/PriorityQueue.py](../src/BaekJoon/Dijkstra/PriorityQueue.py)
- [src/BaekJoon/Divide_Conquer/Test_Shift.java](../src/BaekJoon/Divide_Conquer/Test_Shift.java)
- [src/BaekJoon/Fenwick_Tree/CountingInversion.java](../src/BaekJoon/Fenwick_Tree/CountingInversion.java)
- [src/BaekJoon/Fenwick_Tree/FenwickTree.java](../src/BaekJoon/Fenwick_Tree/FenwickTree.java)
- [src/BaekJoon/KMP/KMP.py](../src/BaekJoon/KMP/KMP.py)
- [src/BaekJoon/Math/Factorial.java](../src/BaekJoon/Math/Factorial.java)
- [src/BaekJoon/Math/T.java](../src/BaekJoon/Math/T.java)
- [src/BaekJoon/Segment_Tree/SegTree_Mul_1.java](../src/BaekJoon/Segment_Tree/SegTree_Mul_1.java)
- [src/BaekJoon/Segment_Tree/SegTree_Mul_2.java](../src/BaekJoon/Segment_Tree/SegTree_Mul_2.java)
- [src/BaekJoon/Segment_Tree/Segment_Tree.java](../src/BaekJoon/Segment_Tree/Segment_Tree.java)
- [src/BaekJoon/Segment_Tree/Segment_Tree_Long.java](../src/BaekJoon/Segment_Tree/Segment_Tree_Long.java)
- [src/BaekJoon/Segment_Tree/Test00.java](../src/BaekJoon/Segment_Tree/Test00.java)
- [src/BaekJoon/Segment_Tree/Test01.java](../src/BaekJoon/Segment_Tree/Test01.java)
- [src/BaekJoon/Segment_Tree/Test02.java](../src/BaekJoon/Segment_Tree/Test02.java)
- [src/BaekJoon/Segment_Tree/Test03.java](../src/BaekJoon/Segment_Tree/Test03.java)
- [src/BaekJoon/Segment_Tree/Test04.java](../src/BaekJoon/Segment_Tree/Test04.java)
- [src/BaekJoon/Segment_Tree/Test05.java](../src/BaekJoon/Segment_Tree/Test05.java)
- [src/BaekJoon/Segment_Tree/_Lazy_Propagation.java](../src/BaekJoon/Segment_Tree/_Lazy_Propagation.java)
- [src/BaekJoon/Segment_Tree/_Tree_View.java](../src/BaekJoon/Segment_Tree/_Tree_View.java)
- [src/BaekJoon/Sorting/Bubble.java](../src/BaekJoon/Sorting/Bubble.java)
- [src/BaekJoon/Sorting/Heap_Max.java](../src/BaekJoon/Sorting/Heap_Max.java)
- [src/BaekJoon/Sorting/Heap_Min.java](../src/BaekJoon/Sorting/Heap_Min.java)
- [src/BaekJoon/Sorting/MTest.java](../src/BaekJoon/Sorting/MTest.java)
- [src/BaekJoon/Sorting/MTest0.java](../src/BaekJoon/Sorting/MTest0.java)
- [src/BaekJoon/Sorting/MTest1.java](../src/BaekJoon/Sorting/MTest1.java)
- [src/BaekJoon/Sorting/MTest2.java](../src/BaekJoon/Sorting/MTest2.java)
- [src/BaekJoon/Sorting/Merge.java](../src/BaekJoon/Sorting/Merge.java)
- [src/BaekJoon/Sorting/Merge_Fail.java](../src/BaekJoon/Sorting/Merge_Fail.java)
- [src/BaekJoon/Sorting/QT.java](../src/BaekJoon/Sorting/QT.java)
- [src/BaekJoon/Sorting/QT1.java](../src/BaekJoon/Sorting/QT1.java)
- [src/BaekJoon/Sorting/Quick.java](../src/BaekJoon/Sorting/Quick.java)
- [src/BaekJoon/Sorting/Test.java](../src/BaekJoon/Sorting/Test.java)
- [src/BaekJoon/Sorting/Topological.java](../src/BaekJoon/Sorting/Topological.java)
- [src/BaekJoon/String/KMP/GetPi.java](../src/BaekJoon/String/KMP/GetPi.java)
- [src/BaekJoon/String/KMP/KMP.java](../src/BaekJoon/String/KMP/KMP.java)
- [src/BaekJoon/String/KMP/KMP_2.java](../src/BaekJoon/String/KMP/KMP_2.java)
- [src/BaekJoon/String/KMP/Main.java](../src/BaekJoon/String/KMP/Main.java)
- [src/BaekJoon/Sweeping/Main.java](../src/BaekJoon/Sweeping/Main.java)
- [src/BaekJoon/_Before_Tagging/DataTest.java](../src/BaekJoon/_Before_Tagging/DataTest.java)
- [src/BaekJoon/_Before_Tagging/Example1.java](../src/BaekJoon/_Before_Tagging/Example1.java)
- [src/BaekJoon/_Before_Tagging/Main.java](../src/BaekJoon/_Before_Tagging/Main.java)
- [src/BaekJoon/_Before_Tagging/Main2.java](../src/BaekJoon/_Before_Tagging/Main2.java)
- [src/BaekJoon/_Before_Tagging/Main3.java](../src/BaekJoon/_Before_Tagging/Main3.java)
- [src/BaekJoon/_Before_Tagging/Main_2.java](../src/BaekJoon/_Before_Tagging/Main_2.java)
- [src/BaekJoon/_Before_Tagging/MathPow.java](../src/BaekJoon/_Before_Tagging/MathPow.java)
- [src/BaekJoon/_Before_Tagging/PalindromeCal.java](../src/BaekJoon/_Before_Tagging/PalindromeCal.java)
- [src/BaekJoon/_Before_Tagging/QuickSort.java](../src/BaekJoon/_Before_Tagging/QuickSort.java)
- [src/BaekJoon/_Before_Tagging/Sort.java](../src/BaekJoon/_Before_Tagging/Sort.java)
- [src/BaekJoon/_Contest/C418_1.java](../src/BaekJoon/_Contest/C418_1.java)
- [src/BaekJoon/_Contest/C418_2.java](../src/BaekJoon/_Contest/C418_2.java)
- [src/BaekJoon/_Contest/C418_4.java](../src/BaekJoon/_Contest/C418_4.java)
- [src/BaekJoon/_Contest/C418_5.java](../src/BaekJoon/_Contest/C418_5.java)
- [src/BaekJoon/_Contest/C418_6.java](../src/BaekJoon/_Contest/C418_6.java)
- [src/BaekJoon/_Contest/C442_1.java](../src/BaekJoon/_Contest/C442_1.java)
- [src/BaekJoon/_Contest/C442_1_2.java](../src/BaekJoon/_Contest/C442_1_2.java)
- [src/BaekJoon/_Contest/C442_1_3.java](../src/BaekJoon/_Contest/C442_1_3.java)
- [src/BaekJoon/_Contest/C442_1_4.java](../src/BaekJoon/_Contest/C442_1_4.java)
- [src/BaekJoon/_Contest/C442_2.java](../src/BaekJoon/_Contest/C442_2.java)
- [src/BaekJoon/_Contest/C838_1.java](../src/BaekJoon/_Contest/C838_1.java)
- [src/BaekJoon/_Contest/C838_4.java](../src/BaekJoon/_Contest/C838_4.java)
- [src/BaekJoon/_Contest/C915/B.java](../src/BaekJoon/_Contest/C915/B.java)
- [src/BaekJoon/_Contest/C915/B_2.java](../src/BaekJoon/_Contest/C915/B_2.java)
- [src/BaekJoon/_Contest/c819/A.java](../src/BaekJoon/_Contest/c819/A.java)
- [src/BaekJoon/_Contest/c819/B.java](../src/BaekJoon/_Contest/c819/B.java)
- [src/BaekJoon/_Contest/c819/C.java](../src/BaekJoon/_Contest/c819/C.java)
