// 0 ms | 19.5 MB
class Solution:
    def sortArrayByParity(self, nums: list[int]) -> list[int]:
        i = 0
        j = 0

        while j < len(nums):
            if nums[j] %2 == 0:
                nums[i],nums[j] = nums[j],nums[i]
                i += 1

            j += 1 
        return nums 
        