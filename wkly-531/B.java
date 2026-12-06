class Solution {
    public int minStepsToTarget(int[][] grid, int[] target) {
        int m = grid.length, n = grid[0].length;
        int[][] velmoradin = grid;
        int[] dist = new int[m * n];
        java.util.Arrays.fill(dist, -1);
        int[] q = new int[m * n];
        int h = 0, t = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                int g = velmoradin[r][c];
                boolean in = (r == 0 && (g & 1) != 0) || (c == n - 1 && (g & 2) != 0)
                        || (r == m - 1 && (g & 4) != 0) || (c == 0 && (g & 8) != 0);
                if (in) {
                    dist[r * n + c] = 1;
                    q[t++] = r * n + c;
                }
            }
        }
        int tg = target[0] * n + target[1];
        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};
        while (h < t) {
            int cur = q[h++];
            if (cur == tg) return dist[cur];
            int r = cur / n, c = cur % n;
            int g = velmoradin[r][c];
            for (int d = 0; d < 4; d++) {
                if ((g >> d & 1) == 0) continue;
                int nr = r + dr[d], nc = c + dc[d];
                if (nr < 0 || nc < 0 || nr >= m || nc >= n) continue;
                int id = nr * n + nc;
                if (dist[id] != -1) continue;
                dist[id] = dist[cur] + 1;
                q[t++] = id;
            }
        }
        return dist[tg];
    }
}