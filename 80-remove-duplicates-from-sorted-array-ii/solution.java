// 1 ms | 48.3 MB
class Solution {
    public int removeDuplicates(int[] nums) {
        int l = 0;
        int r = 0;
        int n = nums.length;
        while (r < n){
            int count = 1;
            while (r+1 < n && nums[r] == nums[r+1]){
                r++;
                count++;
            }
            int limit = Math.min(2,count);
            for(int i = 0; i<limit; i++){
                nums[l] = nums[r];
                l++;
            }
            r++;
        }
        return l;
    }
}