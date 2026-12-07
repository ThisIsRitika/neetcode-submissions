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
        int n=intervals.size();
        int[] start=new int[n];
        int[] end=new int[n];

        //create seperate arrays for start and end points
        for(int i=0;i<n;i++){
            start[i]=intervals.get(i).start;
            end[i]=intervals.get(i).end;
        }

        //sort them
        Arrays.sort(start);
        Arrays.sort(end);

        int i=0;
        int j=0;
        int count=0;
        int maxCount=0;

        //check if a start point is smaller than the end point that means a meeting is in progress so increase the count by 1 and check for next start point if that is also smaller than the end point that means one more meeting before the first meeting ends so increase count and check for next start point

        //if end point becomes smaller than the start point that means a meeting has just ended so we can decrease the count by 1 and move to the next ending point

        //the loop only check i<n because the start array will be completely iterated before the end array because atleast an end time will always be larger than the start time
        while(i<n){
            if(start[i]<end[j]){
                count++;
                i++;
            }else{
                j++;
                count--;
            }

            //keep track of max room ever needed
            maxCount=Math.max(count, maxCount);
        }

        return maxCount;

    }
}
