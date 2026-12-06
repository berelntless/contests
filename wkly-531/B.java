import java.util.Arrays;

class Solution {
    private static final int[] DR = {-1, 0, 1, 0};
    private static final int[] DC = {0, 1, 0, -1};

    public int minStepsToTarget(int[][] grid, int[] target) {
        int r = grid.length;
        int c = grid[0].length;
        int[] dist = new int[r * c];
        Arrays.fill(dist, -1);
        int[] q = new int[r * c];
        int head = 0, tail = 0;

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (opensOut(grid[i][j], i, j, r, c)) {
                    int x = i * c + j;
                    dist[x] = 1;
                    q[tail++] = x;
                }
            }
        }

        while (head < tail) {
            int x = q[head++];
            int i = x / c;
            int j = x % c;
            for (int d = 0; d < 4; d++) {
                if (((grid[i][j] >> d) & 1) == 0) continue;
                int ni = i + DR[d];
                int nj = j + DC[d];
                if (ni < 0 || ni >= r || nj < 0 || nj >= c) continue;
                int nx = ni * c + nj;
                if (dist[nx] != -1) continue;
                dist[nx] = dist[x] + 1;
                q[tail++] = nx;
            }
        }
        return dist[target[0] * c + target[1]];
    }

    private boolean opensOut(int mask, int i, int j, int r, int c) {
        return i == 0 && (mask & 1) != 0
            || j == c - 1 && (mask & 2) != 0
            || i == r - 1 && (mask & 4) != 0
            || j == 0 && (mask & 8) != 0;
    }
}