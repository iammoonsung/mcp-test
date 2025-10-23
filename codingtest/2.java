import java.util.*;
class Solution {
    public int[] solution(int n, int k, int[] capitals, int[][] edges) {
        //int[] answer = {};
        Map<Integer, List<int[]>> roadMap = new HashMap<>();
        Map<Integer, Integer> minDistances = new HashMap<>();

        for (int i = 1; i <= n; i++) {
            roadMap.put(i, new ArrayList<>());
        }

        //roadMap.get(i)[0] : 인접 node 번호, roadMap.get(i)[1] : 거리
        for (int[] edge : edges) {
            roadMap.get(edge[0]).add(new int[]{edge[1],edge[2]});
            roadMap.get(edge[1]).add(new int[]{edge[0],edge[2]});
        }

        //인접 수도까지 거리값 수도권 기준보다 큰 값으로 초기값 설정
        for (int i = 1; i <= n; i++) {
            minDistances.put(i,k+1);
        }

        //priority queue : 도시번호 - 거리
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        for (int capital : capitals) {
            minDistances.put(capital, 0);
            pq.add(new int[]{capital, 0});
        }

        //dijkstra
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int curCity = cur[0];
            int distance = cur[1];

            if (distance > minDistances.get(curCity)) continue;

            for (int[]adjacent : roadMap.get(curCity)) {
                int nextCity = adjacent[0];
                int nextDistance = distance + adjacent[1];

                if (nextDistance < minDistances.get(nextCity)) {
                    minDistances.put(nextCity, nextDistance);
                    pq.add(new int[] {nextCity, nextDistance});
                }
            }
        }

        List<Integer> answerArray = new ArrayList<>();
        for (int i = 1; i <= n; i ++) {
            if(0 < minDistances.get(i) && minDistances.get(i) <= k) {
                answerArray.add(i);
            }
        }

        int[] answer = new int[answerArray.size()];
        for (int i = 0; i < answer.length; i++) {
            answer[i] = answerArray.get(i);
        }

        return answer;
    }
}