// 0 ms | 20.2 MB
class Solution:
    def countNegatives(self, grid: list[list[int]]) -> int:
        m = len(grid)
        n = len(grid[0])
        count = 0
        for i in range(m):
            left = 0
            right = n-1
            non_negative_number = n

            while left <= right:
                mid = (left + right) // 2

                if grid[i][mid] >= 0:
                    left = mid + 1
                else:
                    non_negative_number = mid
                    right = mid - 1
            count += n - non_negative_number
        return count