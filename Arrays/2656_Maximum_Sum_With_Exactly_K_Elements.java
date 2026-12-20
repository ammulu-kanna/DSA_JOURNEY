class Solution {
    public int maximizeSum(int[] nums, int k) {
        int n=nums.length;
         int max=nums[0];
         for(int i=0;i<n-1;i++){
           if(max<nums[i+1]){
              max=nums[i+1];
           }
        }
       // Arrays.sort(nums);
        int m=max;
        int sum=0;
        for (int i=0;i<k;i++){
            sum+=m;
             m+=1;
        }
        return sum;
    }
}