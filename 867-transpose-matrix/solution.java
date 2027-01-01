// 0 ms | 46.5 MB
class Solution {
    public int[][] transpose(int[][] matrix) {
        int rows = matrix.length;
        int col = matrix[0].length;
        int[][] new_mat = new int[col][rows];
        for(int i = 0; i< col; i++){
            for(int j = 0; j< rows; j++){
                new_mat[i][j] = matrix[j][i];
            }
        }
        return new_mat;
    }
}