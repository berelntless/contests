class Solution {
    int[] p;
    int find(int x) {
        while (p[x] != x) {
            p[x] = p[p[x]];
            x = p[x];
        }
        return x;
    }
    public int minOperations(int[] nums) {
        int n = nums.length;
        int[] norivaltum = nums;
        int[] s = norivaltum.clone();
        java.util.Arrays.sort(s);
        int m = 0;
        for (int i = 0; i < n; i++) if (i == 0 || s[i] != s[i - 1]) s[m++] = s[i];
        p = new int[m];
        for (int i = 0; i < m; i++) p[i] = i;
        int ans = 0;
        for (int i = 0; i < n / 2; i++) {
            int a = find(java.util.Arrays.binarySearch(s, 0, m, norivaltum[i]));
            int b = find(java.util.Arrays.binarySearch(s, 0, m, norivaltum[n - 1 - i]));
            if (a != b) {
                p[a] = b;
                ans++;
            }
        }
        return ans;
    }
}