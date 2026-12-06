class Solution:
    def productExceptSelf(self, nums):
        # I first calculate the product of all numbers to the left of each index.
        # Then I go from right to left and multiply it by the product of numbers on the right.
        # This way, I get the result without using division or an extra array.

        n = len(nums)
        output = [1] * n

        left = 1
        for i in range(n):
            output[i] = left
            left *= nums[i]

        right = 1
        for i in range(n - 1, -1, -1):
            output[i] *= right
            right *= nums[i]

        return output

# Time Complexity: O(n) - We go through the array twice.
# Space Complexity: O(1) - No extra array is used apart from the output array.