// 190 ms | 20.6 MB
class Solution:
    def minEatingSpeed(self, piles: list[int], h: int) -> int:
        left = 1
        right = max(piles)

        while left < right:
            mid  = (left + right) // 2

            total_hours = 0
            for pile in piles:
                hour = (pile + mid - 1) // mid
                total_hours = total_hours + hour

            if total_hours > h:
                left = mid+1
            else:
                right = mid
        return left