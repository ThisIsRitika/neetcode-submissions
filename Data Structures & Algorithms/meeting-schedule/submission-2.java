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
    public boolean canAttendMeetings(List<Interval> intervals) {
        if(intervals.size()==0) return true;
        int n=intervals.size();
        int[][] arr=new int[n][2];
        for(int i=0;i<n;i++){
            arr[i][0]=intervals.get(i).start;
            arr[i][1]=intervals.get(i).end;
        }

        //sort the array
        Arrays.sort(arr,(a,b)->Integer.compare(a[0],b[0]));
        //end of first interval
        int prevEnd=arr[0][1];

        for(int i=1;i<arr.length;i++){
            int start=arr[i][0];
            int end=arr[i][1];
            if(start<prevEnd) return false;
            else prevEnd=end;
        }
        return true;
    }
}
