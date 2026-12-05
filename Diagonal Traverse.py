#Problem 2
# Start from the top-left and traverse the matrix diagonally.
# Flip direction when hitting the matrix boundaries (top, bottom, left, right).
# Keep updating the result array as you move in up-right or down-left directions.

#T: O(m*n)

#S: O(1)


class Solution:
    def findDiagonalOrder(self, mat: list[list[int]]) -> list[int]:
        if not mat or not mat[0]:
            return []

        m, n = len(mat), len(mat[0])
        r, c = 0, 0
        res = [0] * (m*n)
        dir = True

        for i in range(m*n):
            res[i] = mat[r][c]

            if dir:
                if c == n-1:
                    r += 1
                    dir = False

                elif r == 0:
                    c += 1
                    dir = False

                else:
                    r -= 1
                    c += 1

            else:
                if r == m-1:
                    c += 1
                    dir = True

                elif c == 0:
                    r += 1
                    dir = True

                else:
                    r += 1
                    c -= 1

        return res