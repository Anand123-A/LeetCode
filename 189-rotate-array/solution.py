// 129 ms | 35.2 MB
class Solution:
    def rotate(self, nums: list[int], k: int) -> None:
        n = len(nums)
        left = 0
        right = n-1
        k = k % n
        while left < right:
            nums[left],nums[right] = nums[right], nums[left]
            left += 1
            right -= 1
        
        left = 0
        right = k-1
        while left < right:
            nums[left], nums[right] = nums[right],nums[left]
            left += 1
            right -= 1
        

        left = k
        right = n-1
        while left < right:
            nums[left], nums[right] = nums[right],nums[left]
            left += 1
            right -= 1
            

        