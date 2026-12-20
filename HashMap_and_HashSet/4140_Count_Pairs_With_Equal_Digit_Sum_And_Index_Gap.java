class Solution {
    public long countPairs(int[] nums, int d) {
        HashMap<Integer, Integer> map = new HashMap<>();
        long count = 0;

        for (int j = 0; j < nums.length; j++) {
            int idx = j - Math.max(d, 1);

            if (idx >= 0) {
                int sum = digitSum(nums[idx]);
                map.put(sum, map.getOrDefault(sum, 0) + 1);
            }

            int sum = digitSum(nums[j]);
            count += map.getOrDefault(sum, 0);
        }

        return count;
    }

    private int digitSum(int num) {
        int sum = 0;

        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }

        return sum;
        // int n=nums.length;
        // int[] res=new int[nums.length];
        
        // for(int i=0;i<n;i++){
        //     int sum=0;
        //     int temp=nums[i];
        //     while(temp!=0){
        //         int digit=temp%10;
        //         sum+=digit;
        //         temp=temp/10;
        //     }
        //     res[i]=sum;
        // }
        // long count=0;
        // for(int i=0;i<res.length-1;i++){
        //     for(int j=i+d;j<res.length;j++){
        //         if(res[j]==res[i] && (j-i)>=d){
        //             count++;
        //         }
        //     }
        // }
        
        // return count;
    }
}