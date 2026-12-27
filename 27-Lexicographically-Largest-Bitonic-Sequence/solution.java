class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        long range = (long) r - l;

        // no valid sequence
        if (range <= 0 || n > 2 * range + 1) {
            return new int[]{-1};
        }

        // number of elements before the peak
        int k = (int) Math.max(1L, n - 1 - range);

        int[] ans = new int[n];
        ans[0] = r - k;

        for (int i = 1; i < n; i++) {
            ans[i] = (i <= k) ? ans[i - 1] + 1 : ans[i - 1] - 1;
        }

        return ans;
    }
}
