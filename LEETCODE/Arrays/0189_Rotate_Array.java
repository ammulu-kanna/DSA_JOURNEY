class Solution {
    public void rotate(int[] nums, int k) {
        int n=nums.length;
        k=k%n;
        //  for(int i=0;i<k;i++){
        //      int last=nums[n-1];
        //      for(int j=n-1;j>0;j--){
        //          nums[j]=nums[j-1];
        //      }
        //    nums[0]=last;
        // }
        Reversed(nums,0,n-1);
        Reversed(nums,0,k-1);
        Reversed(nums,k,n-1);
      }
        void Reversed(int[] nums,int start,int end){
            while(end>start){
                int temp=nums[start];
                nums[start]=nums[end];
                nums[end]=temp;
                start++;
                end--;
        }
    
    }
}