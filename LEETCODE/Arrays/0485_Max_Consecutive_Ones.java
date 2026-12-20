class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n=nums.length;
        int current_streak=0;
        int max_streak=0;
        for(int i=0;i<n;i++){
            if(nums[i]==1){
                current_streak++;
                max_streak=Math.max(current_streak,max_streak);
            }
            else{
                current_streak=0;
                continue;
            }
        }
        return max_streak;
    }
}