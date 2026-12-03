class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        ArrayList<int[]> res=new ArrayList<>();
        int n=intervals.length;
        int target=newInterval[0];
        int left=0;
        int right=n-1;

        //find correct position of left and right
        while(left<=right){
            int mid=(left+right)/2;
            if(target<intervals[mid][0]) right=mid-1;
            else left=mid+1;
        }

        //first add all the intervals smaller than newInterval
        for(int i=0;i<left;i++){
            res.add(intervals[i]);
        }
        //then add the newInterval
        res.add(newInterval);
        //now add intervals larger than new interval
        for(int i=left;i<n;i++){
            res.add(intervals[i]);
        }

        //now handle overlapping intervals
        ArrayList<int[]> merged=new ArrayList<>();

        for(int[] interval : res){
    
            if(merged.isEmpty() || merged.get(merged.size()-1)[1]<interval[0]){
                merged.add(interval);
            }
            else{
                merged.get(merged.size()-1)[1]=Math.max(merged.get(merged.size()-1)[1],interval[1]);
            }
        }

        return merged.toArray(new int[0][]);

    }
}
