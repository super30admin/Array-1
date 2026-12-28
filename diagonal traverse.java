// Time Complexity : O(m * n), where m is the number of rows and n is the number of columns
// Space Complexity : O(1) extra space (the output array doesn't count)
// Did this code successfully run on Leetcode : Yes
// Any problem you faced while coding this : No problems faced


// Your code here along with comments explaining your approach

// I walk the matrix one diagonal at a time and use dir to know whether I'm going up or down.
// When I go up, I move row-- and col++ until I hit the top row or the last column.
// Then I step down if I'm at the last column, otherwise I step right, and I flip the direction.
// When I go down, I move row++ and col-- until I hit the bottom row or the first column.
// Then I step right if I'm at the last row, otherwise I step down, and I repeat until my array is full.

class Solution {
    public int[] findDiagonalOrder(int[][] mat) {
        int[] arr=new int[mat.length*mat[0].length];
        int row=0,col=0,counter=0;
        boolean dir=true;
        while(counter<arr.length){
            if(dir){
                while(row>0 && col< mat[0].length-1){
                    arr[counter]=mat[row][col];
                    counter++;
                    row--;
                    col++;
                }
                arr[counter]=mat[row][col];
                counter++;
                dir=false;
                if(col==mat[0].length-1){
                    row++;
                }                
                else{
                    col++;
                }
                

            }
            else{
                while(row<mat.length-1 && col>0){
                    arr[counter]=mat[row][col];
                    counter++;
                    row++;
                    col--;
                }
                arr[counter]=mat[row][col];
                counter++;
                dir=true;
                if(row==mat.length-1){
                    col++;
                }
                else{
                    row++;
                }
                
            }
            

        }
        return arr;
    }
}
