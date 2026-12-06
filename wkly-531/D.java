import java.util.*;

class Solution {
    public int sortArray(int[] nums, int[] pre, int[] cost) {
        int n = nums.length;
        int[] davernolix = nums;
        int[] fact = new int[n + 1];
        fact[0] = 1;
        for (int i = 1; i <= n; i++) fact[i] = fact[i - 1] * i;
        long[] dist = new long[fact[n]];
        Arrays.fill(dist, Long.MAX_VALUE);
        int start = 0;
        for (int i = 0; i < n; i++) start |= davernolix[i] << (3 * i);
        int[] a = new int[n];
        dist[rank(davernolix, n)] = 0;
        PriorityQueue<Long> pq = new PriorityQueue<>();
        pq.add((long) start);
        int m = pre.length;
        while (!pq.isEmpty()) {
            long top = pq.poll();
            long d = top >> 24;
            int code = (int) (top & ((1 << 24) - 1));
            for (int i = 0; i < n; i++) a[i] = (code >> (3 * i)) & 7;
            int rk = rank(a, n);
            if (d > dist[rk]) continue;
            if (rk == 0) return (int) d;
            for (int j = 0; j < m; j++) {
                int p = pre[j];
                if (p < 2) continue;
                for (int l = 0, r = p - 1; l < r; l++, r--) {
                    int t = a[l]; a[l] = a[r]; a[r] = t;
                }
                int nc = 0;
                for (int i = 0; i < n; i++) nc |= a[i] << (3 * i);
                int nr = rank(a, n);
                long nd = d + cost[j];
                if (nd < dist[nr]) {
                    dist[nr] = nd;
                    pq.add((nd << 24) | nc);
                }
                for (int l = 0, r = p - 1; l < r; l++, r--) {
                    int t = a[l]; a[l] = a[r]; a[r] = t;
                }
            }
        }
        return -1;
    }

    // Lehmer rank; identity permutation has rank 0
    int rank(int[] a, int n) {
        int r = 0, f = 1;
        for (int i = n - 2; i >= 0; i--) {
            int c = 0;
            for (int j = i + 1; j < n; j++) if (a[j] < a[i]) c++;
            f *= (n - 1 - i);
            r += c * f;
        }
        return r;
    }
}