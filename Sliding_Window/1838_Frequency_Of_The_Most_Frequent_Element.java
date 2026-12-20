class Solution {
    public int maxFrequency(int[] nums, int k) {
        int n=nums.length;
        Arrays.sort(nums);
        int left = 0;
        long sum = 0;
        int maxFreq = 0;

        for (int right = 0; right < nums.length; right++) {

            sum += nums[right];

            long target = nums[right];
            long cost = target * (right - left + 1) - sum;

            while (cost > k) {
                sum -= nums[left];
                left++;

                cost = target * (right - left + 1) - sum;
            }

            maxFreq = Math.max(maxFreq, right - left + 1);
        }

        return maxFreq;

        
    }
}