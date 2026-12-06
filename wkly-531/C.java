import java.util.Arrays;

class Solution {
    private int[] p;

    public int minOperations(int[] nums) {
        int n = nums.length;
        int[] values = unique(nums);
        int m = values.length;
        p = new int[m];
        for (int i = 0; i < m; i++) {
            p[i] = i;
        }
        int ans = 0;
        for (int i = 0; i < n / 2; i++) {
            int j = n - 1 - i;
            int a = find(Arrays.binarySearch(values, nums[i]));
            int b = find(Arrays.binarySearch(values, nums[j]));
            if (a != b) {
                p[a] = b;
                ans++;
            }
        }
        return ans;
    }

    private int find(int x) {
        while (p[x] != x) {
            p[x] = p[p[x]];
            x = p[x];
        }
        return x;
    }

    private int[] unique(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int m = 0;
        for (int i = 0; i < a.length; i++) {
            if (i == 0 || a[i] != a[i - 1]) {
                a[m++] = a[i];
            }
        }
        return Arrays.copyOf(a, m);
    }
}