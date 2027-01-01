import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int firstCandidate = 0;
        int secondCandidate = 0;
        int firstVotes = 0;
        int secondVotes = 0;

        for (int num : nums) {
            if (firstVotes > 0 && num == firstCandidate) {
                firstVotes++;
            } else if (secondVotes > 0 && num == secondCandidate) {
                secondVotes++;
            } else if (firstVotes == 0) {
                firstCandidate = num;
                firstVotes = 1;
            } else if (secondVotes == 0) {
                secondCandidate = num;
                secondVotes = 1;
            } else {
                firstVotes--;
                secondVotes--;
            }
        }

        // Count the actual occurrences of the candidates.
        int firstCount = 0;
        int secondCount = 0;

        for (int num : nums) {
            if (num == firstCandidate) {
                firstCount++;
            } else if (num == secondCandidate) {
                secondCount++;
            }
        }

        List<Integer> result = new ArrayList<>();
        int threshold = nums.length / 3;

        if (firstCount > threshold) {
            result.add(firstCandidate);
        }
        if (secondCount > threshold) {
            result.add(secondCandidate);
        }

        Collections.sort(result);
        return result;
    }
}