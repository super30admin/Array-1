class Solution:
    def findDiagonalOrder(self, mat):
        # I go through the matrix one diagonal at a time.
        # Depending on the diagonal, I move either up-right or down-left.
        # I change direction whenever I reach a boundary and add each element to the result.

        if not mat or not mat[0]:
            return []

        m, n = len(mat), len(mat[0])
        result = []

        for d in range(m + n - 1):
            diagonal = []

            row = max(0, d - n + 1)
            col = min(d, n - 1)

            while row < m and col >= 0:
                diagonal.append(mat[row][col])
                row += 1
                col -= 1

            if d % 2 == 0:
                result.extend(diagonal[::-1])
            else:
                result.extend(diagonal)

        return result

# Time Complexity: O(m * n) - Every matrix element is visited once.
# Space Complexity: O(m * n) - The result and temporary diagonal list store elements.