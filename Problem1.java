import java.util.*;

class Problem1 {

    public int[] productExceptSelf(int[] nums) {

        int n = nums.length;
        int[] product = new int[n];
        product[0] = 1;
        int rp = 1;

        for(int i =1; i<n;i++){
            product[i] = product[i-1] *nums[i-1];
        }

        for(int j = n-2; j>=0;j--){
            
            rp =  nums[j+1] * rp;
            product[j] = product[j] * rp;
        

        }
        return product;
    }
    public static void main(String[] args) {
        Problem1 obj = new Problem1();
        int[] nums = {1,2,3,4,5};
         System.out.println(Arrays.toString(obj.productExceptSelf(nums)));

    }

}

//Time Complexity: O(n) + O(n) = O(n)
//Space Complexity: O(1) -> As we are not using any extra DS in between


       

       

      