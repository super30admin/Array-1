"""
Given an integer array nums, return an array answer such that answer[i] is equal to the product of all the elements of nums except nums[i].

The product of any prefix or suffix of nums is guaranteed to fit in a 32-bit integer.

You must write an algorithm that runs in O(n) time and without using the division operation.

 

Example 1:

Input: nums = [1,2,3,4]
Output: [24,12,8,6]
Example 2:

Input: nums = [-1,1,0,-3,3]
Output: [0,0,9,0,0]

# TIME COMPLEXITY : O(2n)

# Space Complexity : O(1)

"""

class Solution:
    def productExceptSelf(self, nums: list[int]) -> list[int]:
        n = len(nums)
        output = [1] * n
        for i in range(1, n):
            elm = nums[i-1]
            output[i] = elm * output[i-1]
        elm = 1
        for i in range(n-1, -1, -1):
            output[i] = elm * output[i]
            elm *= nums[i]
        return output