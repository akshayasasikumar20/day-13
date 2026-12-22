import java.util.*;

class Solution {
    public int[] findRightInterval(int[][] intervals) {

        int n = intervals.length;

        TreeMap<Integer, Integer> map = new TreeMap<>();

        for (int i = 0; i < n; i++) {
            map.put(intervals[i][0], i);
        }

        int[] answer = new int[n];

        for (int i = 0; i < n; i++) {

            int end = intervals[i][1];

            Integer key = map.ceilingKey(end);

            if (key != null) {
                answer[i] = map.get(key);
            } else {
                answer[i] = -1;
            }
        }

        return answer;
    }
}