/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        int n = intervals.size();
        if (n == 0)
            return 0;

        // sort the interval
        Collections.sort(intervals, (a, b) -> Integer.compare(a.start, b.start));
        Queue<Interval> acquiredRooms = new LinkedList<>();

        acquiredRooms.offer(intervals.get(0));
        for (int i = 1; i < n; i++) {
            int size = acquiredRooms.size();
            Interval currentInterval = intervals.get(i);
            boolean canMerge = false;
            while (size > 0) {
                Interval lastInterval = acquiredRooms.poll();
                // System.out.println(lastInterval.start + " " + lastInterval.end);
                if (lastInterval.start >= currentInterval.end
                    || lastInterval.end <= currentInterval.start) {
                    // you have to merge
                    // int newStart = Math.min(lastInterval.start, currentInterval.start);
                    // int newEnd = Math.min(lastInterval.end, currentInterval.end);
                    // Interval newInterval = new Interval(newStart, newEnd);
                    acquiredRooms.offer(currentInterval);
                    canMerge = true;
                    break;
                }else{
                    acquiredRooms.offer(lastInterval);
                }
                size--;
            }

            if(!canMerge){
                acquiredRooms.offer(currentInterval);
            }
        }

        return acquiredRooms.size();
    }
}
