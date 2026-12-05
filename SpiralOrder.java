// Time Complexity : O(M*N)
// Space Complexity : O(1)
// Did this code successfully run on Leetcode :Yes

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> list = new ArrayList<>();
        int m = matrix.length;
        int n = matrix[0].length;
        int top = 0;
        int bottom = m - 1;
        int left = 0;
        int right = n - 1;

        while(top <= bottom && left <= right){
            //top row
            for(int j = left; j <= right; j++){
                list.add(matrix[top][j]);
            }
            top++;
            //right col
            for(int i = top; i <= bottom; i++){
                list.add(matrix[i][right]);
            }
            right--;


            //bottom row
            if(top <= bottom){
                for(int j = right; j>= left; j--){
                    list.add(matrix[bottom][j]);
                }
                bottom--;
            }

            //left col
            if(left <= right){
                for(int i = bottom; i >= top; i--){
                    list.add(matrix[i][left]);
                }
                left++;
            }

        }
        return list;
    }
}