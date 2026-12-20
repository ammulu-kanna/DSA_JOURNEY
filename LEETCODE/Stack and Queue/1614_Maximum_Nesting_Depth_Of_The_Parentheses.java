class Solution {
    public int maxDepth(String s) {
        int ans=0;
        int openBracketsCount=0;
        for(Character c: s.toCharArray()){
            if(c=='('){
                openBracketsCount+=1;
            }
            else if(c==')'){
                openBracketsCount-=1;
            }
            ans=Math.max(ans,openBracketsCount);
        }
        return ans;
        
    }
}