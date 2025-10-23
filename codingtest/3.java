import java.util.*;
class Solution {
    public int solution(String[] grid) {

        //방향 idx값에 따라 각각 우, 하, 좌, 상
        int[] dx = {0, 1, 0, -1};
        int[] dy = {1, 0, -1, 0};
        int xLimit = grid.length;
        int yLimit = grid[0].length();

        // x,y,바라보는방향,현재회전횟수 인 이 상황에 방문한 적이 있는지.
        boolean[][][][] visited =new boolean[xLimit][yLimit][4][3];

        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{0, 0, 0, 0, 0}); //x, y, 바라보는방향, 현재회전횟수, 시간
        visited[0][0][0][0] = true;

        //bfs
        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            int x = cur[0];
            int y = cur[1];
            int dir = cur[2];
            int rot = cur[3];
            int t = cur[4];

            if (x == xLimit-1 && y == yLimit-1) {
                return t;
            }

            int nextX = x + dx[dir];
            int nextY = y + dy[dir];
            
            //직진하는 경우
            if ( 0 <= nextX && nextX < xLimit && 0 <= nextY && nextY < yLimit && grid[nextX].charAt(nextY) == '.' && !visited[nextX][nextY][dir][0]) {
                visited[nextX][nextY][dir][0] = true;
                queue.add(new int[]{nextX, nextY, dir, 0, t + 1});
            }

            //회전하는 경우
            if (rot < 2) {
                int newDir = (dir + 3) % 4;
                if (!visited[x][y][newDir][rot + 1]) {
                    visited[x][y][newDir][rot + 1] = true;
                    queue.add(new int[]{x, y, newDir, rot + 1, t + 1});
                }
            }
        }



        return -1;
    }
}