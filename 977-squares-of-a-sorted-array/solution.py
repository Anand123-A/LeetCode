// 11 ms | 21.2 MB
class Solution:
    def sortedSquares(self, nums: list[int]) -> list[int]:
        n =  len(nums)
        left = 0
        right = n-1
        result = [0]*n
        position = n-1
        while left <= right:
            if abs(nums[left]) > abs(nums[right]):
                result[position] = nums[left] * nums[left]
                left += 1
            else:
                result[position] = nums[right] * nums[right]
                right -= 1
            position -= 1
        return result

