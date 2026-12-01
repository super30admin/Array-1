# Time Complexity : O(m * n)
# Space Complexity : O(1)
# Did this code successfully run on Leetcode : Yes
# Any problem you faced while coding this : No
#Approach: 1. Initiate the res array with same len as total cells in the given matrix.
#          2. Use a flag to decide the direction and check boundary conditions for both directions and increment r & c accordingly.
#          3. Else, default to the directional r & c increment/decrement and return the formed res array.

class Solution:
    def findDiagonalOrder(self, mat: list[list[int]]) -> list[int]:
        ROWS = len(mat)
        COLS = len(mat[0])
        flag = True
        res = [0] * (ROWS * COLS)
        r, c = 0, 0

        for i in range(len(res)):
            res[i] = mat[r][c]
            if flag:
                if c == COLS - 1:
                    r += 1
                    flag = False
                elif r == 0:
                    c += 1
                    flag = False
                else:
                    r -= 1
                    c += 1
            else:
                if r == ROWS - 1:
                    c += 1
                    flag = True
                elif c == 0:
                    r += 1
                    flag = True
                else:
                    r += 1
                    c -= 1
        return res

