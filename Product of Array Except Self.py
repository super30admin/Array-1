#Problem 1
# First, we do a left-to-right pass storing running products before each index.
# Then, we do a right-to-left pass multiplying the existing results with right-side products.
#T: O(n)
#S: O(1)


class Solution:
    def productExceptSelf(self, nums: list[int]) -> list[int]:
        prefix = postfix = 1
        n = len(nums)
        res = [1] * n

        for i in range(n):
            res[i] = prefix
            prefix = res[i] * nums[i]

        for i in range(n-1, -1, -1):
            res[i] = res[i] * postfix
            postfix = nums[i] * postfix

        return res