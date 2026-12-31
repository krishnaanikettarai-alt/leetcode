
class Solution {
    public int findNumberOfLIS(int[] nums) {
        int n = nums.length;
        int[] length = new int[n];
        int[] count = new int[n];
        int longest = 0;

        for (int i = 0; i < n; i++) {
            length[i] = 1;
            count[i] = 1;

            for (int j = 0; j < i; j++) {
                if (nums[j] >= nums[i]) {
                    continue;
                }

                int candidate = length[j] + 1;

                if (candidate > length[i]) {
                    length[i] = candidate;
                    count[i] = count[j];
                } else if (candidate == length[i]) {
                    count[i] += count[j];
                }
            }

            longest = Math.max(longest, length[i]);
        }

        int total = 0;
        for (int i = 0; i < n; i++) {
            if (length[i] == longest) {
                total += count[i];
            }
        }

        return total;
    }
}