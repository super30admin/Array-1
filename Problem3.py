# Time Complexity : O(m * n)
# Space Complexity : O(1)
# Did this code successfully run on Leetcode : Yes
# Any problem you faced while coding this : No
#Approach: 1. Use four pointers to figure out the current boundaries in all four directions.
#          2. Whenever the elements of particular row or column has been processed move the boundaries to avoid duplication in the res array. 
#          3. Check the conditions again inside the loop to avoid IOB errors and return the formed res array.


class Solution:
    def spiralOrder(self, matrix: List[List[int]]) -> List[int]:
        top, left = 0, 0
        bottom, right = len(matrix), len(matrix[0])
        res = []

        while left < right and top < bottom:
            for i in range(left,right):
                res.append(matrix[top][i])
            top += 1

            for i in range(top,bottom):
                res.append(matrix[i][right - 1])
            right -= 1

            if not (top < bottom and left < right):
                break

            for i in range(right - 1,left - 1, -1):
                res.append(matrix[bottom - 1][i])
            bottom -= 1

            for i in range(bottom - 1,top - 1, -1 ):
                res.append(matrix[i][left])
            left += 1
        return res