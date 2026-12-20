class Solution {
    public int reverse(int x) {
        int sign=1;
        if(x<0) sign =-1;
        x=Math.abs(x);
        int r=0;
        while(x>0){
            int n=x%10;
             if (r > (Integer.MAX_VALUE - n) / 10) {
                return 0;  
            }
            r=r*10+n;
            x=(int)x/10;
        }

        return sign*r;
        
    }
}