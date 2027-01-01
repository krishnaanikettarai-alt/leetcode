import java.util.HashMap;

class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> counts = new HashMap<>();
        int half = nums.length / 2;

        for (int num : nums) {
            int oldCount = counts.getOrDefault(num, 0);
            int newCount = oldCount + 1;
            counts.put(num, newCount);

            if (newCount > half) {
                return num;
            }
        }

        throw new IllegalStateException("No majority element found");
    }
}