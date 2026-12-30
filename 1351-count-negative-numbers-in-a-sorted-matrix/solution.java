// 0 ms | 46.5 MB
class Solution {
    public int countNegatives(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int count = 0;

        for(int i = 0; i < n; i++){
            int left = 0;
            int right = m-1;
            int non_negative_number = m;

            while(left <= right){
                int mid  = (left + right) / 2;

                if(grid[i][mid] >= 0){
                    left = mid + 1;
                }
                else{
                    non_negative_number = mid;
                    right = mid - 1;
                }
            }
            count += m - non_negative_number;
        }
        return count;
    }
}