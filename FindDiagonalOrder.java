// Time Complexity :O(M*N), where M are rows and N are Columns
// Space Complexity : O(1)
// Did this code successfully run on Leetcode :Yes

//Start at the top-left and move diagonally, alternating between up-right and down-left.
//When you hit an edge, move one step right or down to start the next diagonal and switch direction.

class Solution {
    public int[] findDiagonalOrder(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int res[] = new int[m*n];
        boolean flag = true;
        int row = 0;
        int col = 0;
        for(int i = 0; i < m*n; i++){
            res[i] = mat[row][col];
            if(flag){
                if(col == n-1){
                    row++;
                    flag = false;
                }else if(row == 0){
                    col++;
                    flag = false;
                }else{
                    row--;
                    col++;
                }
            }
            else{
                if(row == m-1){
                    col++;
                    flag = true;
                }else if(col == 0){
                    row++;
                    flag = true;
                }else{
                    row++;
                    col--;
                }
            }
        }
        return res;
    }
}