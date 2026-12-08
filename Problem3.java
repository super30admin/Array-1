import java.util.*;
class Problem3 {
    public List<Integer> spiralOrder(int[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;

        List<Integer> list = new ArrayList<>();


        int right = n -1;
        int left = 0;
        int top  = 0;
        int bottom = m-1;

        while(left<=right && top<=bottom){
                //moving right 

            if(left<=right && top<=bottom){
                for(int i = left; i<= right; i++){
                    list.add(matrix[top][i]);
                }
            }
                top++;
                // down

            if(left<=right && top<=bottom){
                for(int i = top; i<=bottom; i++){
                    list.add(matrix[i][right]);
                }
            } 
                right--;

                // moving left

            if(left<=right && top<=bottom){
                for(int i = right; i>=left;i--){
                    list.add(matrix[bottom][i]);
                }
            }
                bottom --;
                // going up
            if(left<=right && top<=bottom){
                for(int i =bottom;i>=top;i--){
                    list.add(matrix[i][left]);
                }
            }
                left++;
        }
        return list;
    }

     public static void main(String[] args) {
        Problem3 obj = new Problem3();
        int[][] mat = {{1,2,3},{4,5,6},{7,8,9}};
        System.out.println(obj.spiralOrder(mat));
     
    }
}

//Time Complexity : O(m*n) ->For traversing all the elements in that array
//Space Complexity : O(1) -> We are only storing elements in the resultant list