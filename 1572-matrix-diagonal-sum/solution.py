// 0 ms | 19.8 MB
class Solution:
    def diagonalSum(self, mat: list[list[int]]) -> int:
        left = 0
        right = len(mat[0]) - 1
        total = 0

        for i in range(len(mat)):
            if left == right:
                total += mat[i][left]
            else:
                total += mat[i][left] + mat[i][right]
            left += 1
            right -= 1
        return total
