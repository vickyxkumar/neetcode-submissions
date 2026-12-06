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
        int starts [] = new int[n];
        int ends[] = new int[n];

        for(int i = 0; i< n; i++){
            Interval interval = intervals.get(i);
            starts[i] = interval.start;
            ends[i] = interval.end;
        }

        Arrays.sort(starts);
        Arrays.sort(ends);

        int rooms = 0, maxRoom = 0;
        int s = 0, e = 0;
        while(s < n){
            if(starts[s] < ends[e]){
                s++;
                rooms++;
            }else{
                e++;
                rooms--;
            }

            maxRoom = Math.max(maxRoom, rooms);
        }

        return maxRoom;
    }
}
