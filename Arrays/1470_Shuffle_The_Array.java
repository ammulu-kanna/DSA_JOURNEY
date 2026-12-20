class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] arr=new int[nums.length];
        int i=0;
        int j=n;
        int k=0;
        for(int count=0;count<n;count++){
           arr[k]=nums[i];
           k++;
           i++;
           arr[k]=nums[j];
           k++;
           j++;
        }
        return arr;
    }
}