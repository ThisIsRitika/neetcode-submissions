class Solution {
    static class Pair{
        char ch;
        int idx;
        Pair(char ch, int idx){
            this.ch=ch;
            this.idx=idx;
        }
    }
    public boolean checkValidString(String s) {
        Stack<Pair> stOpen=new Stack<>();
        Stack<Pair> stStar=new Stack<>();

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='(') stOpen.push(new Pair(ch,i));
            else if(ch=='*') stStar.push(new Pair(ch,i));
            else{
                if(!stOpen.isEmpty()) stOpen.pop();
                else if(!stStar.isEmpty()) stStar.pop();
                else return false;
            }
        }

        while(!stStar.isEmpty() && !stOpen.isEmpty()){
            int indexStar=stStar.pop().idx;
            int indexOpen=stOpen.pop().idx;
            if(indexOpen>indexStar) return false;
        }
        return stOpen.isEmpty();
    }
}
