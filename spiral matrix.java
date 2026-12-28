// Time Complexity : O(m * n), where m is the number of rows and n is the number of columns
// Space Complexity : O(1) extra space (the output list doesn't count)
// Did this code successfully run on Leetcode : Yes
// Any problem you faced while coding this : No problems faced


// Your code here along with comments explaining your approach
// I keep four boundaries (top, bottom, left, right) to mark the part of the matrix I haven't visited yet.
// First I read the top row from left to right and the right column from top to bottom, then I shrink those two boundaries.
// Before reading the bottom row from right to left, I check top <= bottom so I don't read the same row twice.
// Before reading the left column from bottom to top, I check left <= right so I don't read the same column twice.
// I keep going inwards until the boundaries cross, and then I return my list.
class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> list=new ArrayList<>();
        int top=0,left=0,bottom=matrix.length-1,right=matrix[0].length-1;
        while(top<=bottom && left<=right){
            for(int i=left;i<=right;i++){
                list.add(matrix[top][i]);
            }
            top++;
            for(int j=top;j<=bottom;j++){
                list.add(matrix[j][right]);
            }
            right--;
            if(top<=bottom){
                for(int p=right;p>=left;p--){
                    list.add(matrix[bottom][p]);
                }
                bottom--;
            }
            
            
            if(left<=right){
                for(int u=bottom;u>=top;u--){
                    list.add(matrix[u][left]);
                }
                left++;
            }
            
        }
        return list;
    }
}
