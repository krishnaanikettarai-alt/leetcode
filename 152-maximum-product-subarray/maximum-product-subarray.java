class Solution {
    public int maxProduct(int[] nums) {
        int maxEndingHere = nums[0];
        int minEndingHere = nums[0];
        int best = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int num = nums[i];

            int extendMax = num * maxEndingHere;
            int extendMin = num * minEndingHere;

            maxEndingHere = Math.max(num, Math.max(extendMax, extendMin));
            minEndingHere = Math.min(num, Math.min(extendMax, extendMin));

            best = Math.max(best, maxEndingHere);
        }

        return best;
    }
}