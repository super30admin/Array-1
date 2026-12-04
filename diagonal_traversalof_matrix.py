"""
Given an m x n matrix mat, return an array of all the elements of the array in a diagonal order.

Input: mat = [[1,2,3],[4,5,6],[7,8,9]]
Output: [1,2,4,7,5,3,6,8,9]
Example 2:

Input: mat = [[1,2],[3,4]]
Output: [1,2,3,4]

Time complexity: O(m*n)
Space complexity: O(1)
"""

class Solution:
    def findDiagonalOrder(self, mat: list[list[int]]) -> list[int]:
        m = len(mat)
        n = len(mat[0])
        row = col = 0
        result = []
        flag = True
        for i in range(0, m*n):
            result.append(mat[row][col])
            if flag:
                if row == 0 and col != n-1:
                    col += 1
                    flag = False
                elif col == n - 1:     
                    row += 1
                    flag = False
                else:
                    row -= 1
                    col += 1
            else:
                if col == 0 and row != m - 1:
                    row += 1
                    flag = True
                elif row == m - 1:
                    col += 1
                    flag = True
                else:
                    row += 1
                    col -= 1
        return result