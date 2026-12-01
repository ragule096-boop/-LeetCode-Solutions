class Solution:
    def diagonalSum(self, mat: List[List[int]]) -> int:
        result, n = 0, len(mat)
        for i in range(n):
            result += mat[i][i]
            result += mat[i][len(mat) -1 -i]
        return result - (mat[n //2 ][n // 2] if n % 2 else 0)
