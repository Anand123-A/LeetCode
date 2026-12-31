// 0 ms | 46.3 MB
class Solution {
    public int diagonalSum(int[][] mat) {
        int left = 0;
        int right = mat[0].length - 1;
        int total = 0;

        for(int i = 0; i < mat.length; i++){
            if(left == right){
                total += mat[i][left];
            }
            else{
                total += mat[i][left] + mat[i][right];
            }
        left++;
        right--;
        }
        return total;
    }
}