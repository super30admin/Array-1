// Time Complexity : O(n), where n is the number of elements in nums
// Space Complexity : O(1) extra space (the output array doesn't count)
// Did this code successfully run on Leetcode : Yes
// Any problem you faced while coding this : No problems faced


// Your code here along with comments explaining your approach

// I need the product of everything except the current number, so I multiply what is on its left with what is on its right.
// First I go from left to right and store in pre[i] the product of all the numbers before i, starting with 1.
// Then I come back from right to left and keep the product of the numbers after i in a single variable called suf.
// I multiply pre[i] by suf, so each position gets its answer without using division.
// The last element has nothing on its right, so I start from the second last and return pre.
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] pre=new int[nums.length];
        pre[0]=1;
        for(int i=1;i<nums.length;i++){
            pre[i]=nums[i-1]*pre[i-1];
        }
        int suf=1;
        for(int i=nums.length-2;i>=0;i--){
            suf=nums[i+1]*suf;
            pre[i]=pre[i]*suf;
        }
        return pre;

    }
}
