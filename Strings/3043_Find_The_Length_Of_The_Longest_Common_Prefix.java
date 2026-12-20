class Solution {
    public int longestCommonPrefix(int[] arr1, int[] arr2) {
        HashSet<Integer> long_prefix=new HashSet<>();
        int commonPrefixLength=0;
        for(int num : arr1){
            while(num>0){
            long_prefix.add(num);
            num/=10;
        }
        }
        for (int num : arr2){
            while(num>0){
                if(long_prefix.contains(num)){
                    int prefixLength=String.valueOf(num).length();
                    if(prefixLength>commonPrefixLength){
                        commonPrefixLength=prefixLength;
                    }
                    break;
                }
                num/=10;
            }
        }
    return commonPrefixLength;
    }
}