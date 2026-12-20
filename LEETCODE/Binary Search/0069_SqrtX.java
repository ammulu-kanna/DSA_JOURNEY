class Solution {
    public int mySqrt(int x) {
        int left=1;
        int right=x;
        // while(left<=right){
        //     int mid=left+(right-left)/2;
        //     long sqr=mid*mid;
        //     if(sqr==(x)){
        //         return mid;
        //     }
        //     else if(sqr<(x)){
        //         left=mid+1;
        //     }
        //     else{
        //         right=mid-1;
        //     }
        // }
        // return left-1;
    

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (mid <= x / mid) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return left - 1;
    
        
    }
}