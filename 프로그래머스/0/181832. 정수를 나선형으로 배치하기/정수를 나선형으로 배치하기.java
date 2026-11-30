class Solution {
    public int[][] solution(int n) {
        final int DIRECTION = 4;
        
        int[][] answer = new int[n][n];
        
        int[] dx = {0, 1, 0, -1};
        int[] dy = {1, 0, -1, 0};
        
        int dir = 0;
        int curX = 0;
        int curY = 0;
        int num = 1;
        
        while (true) {
            answer[curX][curY] = num++;
            
            int nx = curX + dx[dir];
            int ny = curY + dy[dir];
            if (nx < 0 || nx >= n || ny < 0 || ny >= n
                || answer[nx][ny] != 0) {
                dir = (dir + 1) % DIRECTION;
            }
            
            nx = curX + dx[dir];
            ny = curY + dy[dir];
            if (nx < 0 || nx >= n || ny < 0 || ny >= n
                || answer[nx][ny] != 0) {
                break;
            }
            
            curX = nx;
            curY = ny;
        }
        
        return answer;
    }
}