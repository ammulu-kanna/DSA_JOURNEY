class Solution {
    public int maxArea(int[] height) {
        int n=height.length;
        int max=0;
        int left_index=0;
        int right_index=n-1;
        while(left_index<right_index){
            int width=right_index-left_index;
            int h=Math.min(height[left_index],height[right_index]);
            int current_area=width*h;
            max=Math.max(current_area,max);
            if(height[left_index]<=height[right_index]){
                left_index++;
            }
            else{
                right_index--;
            }
            
        }
        return max;
            
    }
}