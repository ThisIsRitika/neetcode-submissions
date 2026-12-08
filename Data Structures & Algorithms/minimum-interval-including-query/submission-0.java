class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        int n=queries.length;
        int[] res=new int[n];
        int len=0;

        Arrays.sort(intervals, (a,b)->Integer.compare(a[0],b[0]));
        

        int i=0;
        while(i<n){
            int minLen=Integer.MAX_VALUE;
            for(int[] interval : intervals){
                if(interval[0]<=queries[i] && queries[i]<=interval[1]){
                    len=interval[1]-interval[0]+1;
                    minLen=Math.min(minLen,len);

                }
            }

            res[i]=(minLen==Integer.MAX_VALUE)? -1 : minLen;
            i++;
        }

        return res;
    }
}
