class Solution:
    def spiralOrder(self, matrix):
        # I use four variables to keep track of the top, bottom, left, and right boundaries.
        # I move across the top, down the right, across the bottom, and up the left.
        # After each round, I update the boundaries and stop when all elements are added.

        if not matrix or not matrix[0]:
            return []

        result = []

        top = 0
        bottom = len(matrix) - 1
        left = 0
        right = len(matrix[0]) - 1

        while top <= bottom and left <= right:

            for col in range(left, right + 1):
                result.append(matrix[top][col])
            top += 1

            for row in range(top, bottom + 1):
                result.append(matrix[row][right])
            right -= 1

            if top <= bottom:
                for col in range(right, left - 1, -1):
                    result.append(matrix[bottom][col])
                bottom -= 1

            if left <= right:
                for row in range(bottom, top - 1, -1):
                    result.append(matrix[row][left])
                left += 1

        return result

# Time Complexity: O(m * n) - Every element is visited once.
# Space Complexity: O(1) - Excluding the output array, only a few variables are used.