class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        Arrays.sort(hand);
        Map<Integer, Integer> map=new HashMap<>();

        for(int i=0;i<hand.length;i++){
            map.put(hand[i],map.getOrDefault(hand[i],0)+1);
        }

        int i=0;
        while(i<hand.length){
            if(map.get(hand[i])!=0){
                for(int j=hand[i];j<hand[i]+groupSize;j++){
                    if(map.get(j)==null || map.get(j)==0) return false;
                    map.put(j,map.get(j)-1);
                }
            }
            i++;
            
        }

        return true;
    }
}
