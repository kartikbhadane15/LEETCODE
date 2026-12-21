class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int total = 0;

        int maxEnding = 0;
        int maxSum = nums[0];

        int minEnding = 0;
        int minSum = nums[0];

        for (int num : nums) {
            maxEnding = Math.max(num, num + maxEnding);
            maxSum = Math.max(maxSum, maxEnding);

            minEnding = Math.min(num, minEnding + num);
            minSum = Math.min(minSum, minEnding);

            total += num;
        }

        if (maxSum < 0) {
            return maxSum;
        }
        return Math.max(maxSum ,total - minSum);
    }
}