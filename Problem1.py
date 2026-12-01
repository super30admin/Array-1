# Time Complexity : O(n)
# Space Complexity : O(1)
# Did this code successfully run on Leetcode : Yes
# Any problem you faced while coding this : No
#Approach: 1. Initiate the output array with 1s at all the indecies.
#          2. Initiate a prefix variable and multiply the current index value with it after saving the current prefix value in the output array, res.
#          3. Now, initiate a suffix variable and do a backward iteration and keep multiplying the current index value in res array with the suffix. Multiply the suffix with the current value for further elements.


class Solution:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        res = [1] * len(nums)

        prefix = 1
        for i in range(len(nums)):
            res[i] = prefix
            prefix *= nums[i]

        suffix = 1
        for i in range(len(nums)-1,-1,-1):
            res[i] *= suffix
            suffix *= nums[i]
        return res



