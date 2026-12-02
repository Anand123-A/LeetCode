// 1 ms | 47.1 MB
class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int left = 0;
        int right = n - 1;

        int[] result = new int[n];
        int position = n - 1;

        while (left <= right) {
            if (Math.abs(nums[left]) > Math.abs(nums[right])) {
                result[position] = nums[left] * nums[left];
                left++;
            } else {
                result[position] = nums[right] * nums[right];
                right--;
            }

            position--;
        }

        return result;
    }
}