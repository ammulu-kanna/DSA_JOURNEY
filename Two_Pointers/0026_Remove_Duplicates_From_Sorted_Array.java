class Solution {
    public int removeDuplicates(int[] nums) {
        int res=1;
        int i=0;
        int j=1;
        while(j<nums.length){
            if(nums[i]==nums[j]){
                j++;
            }
            else{
                i++;
                nums[res]=nums[j];
                res++;
            }
        }
        return res;
    }
}