class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;
        int[] a = nums.clone();
        int[] b = new int[n];
        while (k-- > 0) {
            for (int i = 0; i < n; i++) {
                int v = a[i];
                if (i > 0 && a[i] > a[i - 1]) v++;
                if (i < n - 1 && a[i] <= a[i + 1]) v--;
                b[i] = v;
            }
            int[] t = a; a = b; b = t;
        }
        return a;
    }
}