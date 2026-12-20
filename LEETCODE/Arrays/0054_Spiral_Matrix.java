class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int row=matrix.length;
        int cols=matrix[0].length;
        int left=0, right=cols-1;
        int top=0, bottom=row-1;
        List<Integer> spiralmax=new ArrayList<>();
        while(top<=bottom && left<=right){
            for(int i=left;i<=right;i++){
                  spiralmax.add(matrix[top][i]);
            }
            top++;
            for(int i=top;i<=bottom;i++){
                spiralmax.add(matrix[i][right]);
            }
            right--;
            if(top<=bottom){
                for(int i=right;i>=left;i--){
                    spiralmax.add(matrix[bottom][i]);
                }
                bottom--;
            }
            if(left<=right){
                for(int i=bottom;i>=top;i--){
                    spiralmax.add(matrix[i][left]);
                }
                left++;
            }
        }
        return spiralmax;
    }
}