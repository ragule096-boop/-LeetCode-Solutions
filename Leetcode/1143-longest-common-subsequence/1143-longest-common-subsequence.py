class Solution:
    def longestCommonSubsequence(self, text1: str, text2: str) -> int:
        lenone, lentwo = len(text1), len(text2)
        result = [[0 for j in range(lentwo + 1)] for i in range(lenone + 1)]
        for i in range(1, lenone + 1):
            for j in range(1, lentwo + 1):
                if text1[i - 1] == text2[j - 1]:
                    result[i][j] = 1 + result[i - 1][j - 1]
                else:
                    result[i][j] = max(result[i][j - 1], result[i - 1][j])
        return result[lenone][lentwo]
        