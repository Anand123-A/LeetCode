// 0 ms | 20.2 MB
class Solution:
    def transpose(self, matrix: list[list[int]]) -> list[list[int]]:
        new_mat = []
        for i in range(len(matrix[0])):
            new_row = []
            for j in range(len(matrix)):
                new_row.append(matrix[j][i])
            new_mat.append(new_row)
        return new_mat
