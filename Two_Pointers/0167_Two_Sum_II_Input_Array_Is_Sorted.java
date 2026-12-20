class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int end = numbers.length - 1;
        int start = 0;
        while (start < end) {
            int res = numbers[start] + numbers[end];

            if (res == target) {
                return new int[]{start + 1, end + 1};
            }

            if (res > target) {
                end--;
            } else {
                start++;
            }

        }
        return null;  
        
    }
}