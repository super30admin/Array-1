
import java.util.*;
class Problem2 {
    public int[] findDiagonalOrder(int[][] mat) {

        int m = mat.length; // rows
        int n = mat[0].length; // columns

        int[] result = new int[m*n]; // resultant array

        boolean flag = true; // To get the direction of up and down

        int r =0; int c = 0;


        for(int i = 0; i< m *n; i++){

            result[i] = mat[r][c];

            //up

            if(flag == true){

                if(c == n-1){
                    r++;
                    flag = false;
                }
                else if(r == 0){
                    c++;
                    flag = false;
                }
                else{
                    r--;
                    c++;
                }
            }
            else{

                //down
                if(r == m-1){
                    c++;
                    flag = true;
                }
                else if(c==0){
                    r++;
                    flag = true;
                }
                else{
                    r++;
                    c--;
                }
            }

        }
        return result;
    }

    public static void main(String[] args) {
        Problem2 obj = new Problem2();
        int[][] mat = {{1,2,3},{4,5,6},{7,8,9}};
        System.out.println(Arrays.toString(obj.findDiagonalOrder(mat)));
    }
    
        
         
}

//Time Complexity:O(m*n)
//Space Complexity:O(1)

        













