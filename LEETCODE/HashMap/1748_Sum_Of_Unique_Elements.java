class Solution {
    public int sumOfUnique(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        int sum=0;
        for(int key:map.keySet()){
            if(map.get(key)==1){
             sum+=key;
            }
        }
        // int freq[]=new int[101];
        // for(int num:nums){
        //     freq[num]++;
        // }
        // int sum=0;
        // for(int i=0;i<100;i++){
        //     if(freq[i]==1){
        //         sum+=i;
        //     }
        // }

        return sum;
    }
}