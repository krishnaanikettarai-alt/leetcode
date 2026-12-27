import java.util.Arrays;
import java.util.List;

class Solution {
    public int findMinDifference(List<String> timePoints) {
        int minutesInDay = 24 * 60;
        int[] times = new int[timePoints.size()];

        int index = 0;
        for (String time : timePoints) {
            int hours = Integer.parseInt(time.substring(0, 2));
            int minutes = Integer.parseInt(time.substring(3, 5));
            times[index++] = hours * 60 + minutes;
        }

        Arrays.sort(times);

        int first = times[0];
        int last = times[times.length - 1];
        int minGap = (minutesInDay - last) + first;

        for (int i = 1; i < times.length; i++) {
            int gap = times[i] - times[i - 1];
            minGap = Math.min(minGap, gap);
        }

        return minGap;
    }
}