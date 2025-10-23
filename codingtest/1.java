
import java.util.Arrays;

class Solution {
    public int solution(int N, int[][] trees) {
        // 이미 x좌표 기준으로 정렬되어 있는지 확인
        if (!isSortedByXDesc(trees)) {
            // x좌표 기준 내림차순 정렬
            Arrays.sort(trees, (a, b) -> b[0] - a[0]);
        }
        
        int answer = 0;
        int required = 0;
        
        for (int[] curTree : trees) {
            if (required <= N - curTree[1] + 1) {
                required = N - curTree[1] + 1;
                answer++;
            }
        }
        
        return answer;
    }
    
    // x좌표 기준 내림차순 정렬 확인
    private boolean isSortedByXDesc(int[][] trees) {
        for (int i = 0; i < trees.length - 1; i++) {
            if (trees[i][0] < trees[i + 1][0]) {
                return false;
            }
        }
        return true;
    }
}