class Solution {
    public int maxProduct(int[] nums) {
        int max = nums[0], min = nums[0], ans = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int x = nums[i];
            int a = max * x, b = min * x;

            // 1st: max in current subarray
            max = x;
            if (a > max) max = a;
            if (b > max) max = b;

            // 2nd: min in current subarray
            min = x;
            if (a < min) min = a;
            if (b < min) min = b;

            if (max > ans) ans = max;
        }
        return ans;
    }
}