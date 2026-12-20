class Solution {
    public String largestOddNumber(String num) {
        String res="";
        int i=num.length()-1;
        while(i>=0){
            if(Integer.parseInt(String.valueOf(num.charAt(i)))%2==1){
                return num.substring(0,i+1);
            }
            i--;
        }
        return "";

    }
}