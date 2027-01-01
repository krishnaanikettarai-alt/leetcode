class Solution {
    public int maxSubArray(int[] nums) {
        int currentSum = nums[0];
        int bestSum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int num = nums[i];

            currentSum = Math.max(num, currentSum + num);
            bestSum = Math.max(bestSum, currentSum);
        }

        return bestSum;
    }
}