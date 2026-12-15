
class Solution {
    public int maxSubarraySumCircular(int[] nums) {

        int total = 0, max = nums[0], min = nums[0];
        int sum = 0, small = 0;

        for (int n : nums) {
            sum = sum + n;
            if (sum > max)
                max = sum;
            if (sum < 0)
                sum = 0;

            small = small + n;
            if (small < min)
                min = small;
            if (small > 0)
                small = 0;

            total = total + n;
        }

        if (max < 0)
            return max;

        if (max > total - min)
            return max;

        return total - min;
    }
}
