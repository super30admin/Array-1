// Time Complexity : O(N)
// Space Complexity : O(1)
// Did this code successfully run on Leetcode : Yes

// There are 2 approach for this 1st is by creating 2 arrays Left and Right
// Left containing prodect of elements to the left of the certain element
// Right containg product of elements to the right of the certain elements
// Since Space Complexity comes out to be O(N)
// So we can maintain only one array i.e Left and now multiply it with the right element traversing it

class Solution {
    public int[] productExceptSelf(int[] nums) {

        int n = nums.length;
        int[] res = new int[n];


        int rp = 1;
        res[0] = rp;
        for(int i = 1; i < n; i++){
            rp = rp * nums[i-1];
            res[i] = rp;
        }
        rp = 1;
        for(int i = n - 2; i>=0; i--){
            rp = rp * nums[i+1];
            res[i] = res[i] * rp;
        }
        return res;
    }
}