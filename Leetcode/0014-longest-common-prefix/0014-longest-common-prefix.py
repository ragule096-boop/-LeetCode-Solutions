class Solution:
    def longestCommonPrefix(self, strs: List[str]) -> str:
        if not strs:
            return " "
        if len(strs) == 1:
            return strs[0]
        result = ""
        for char in zip(*strs):
            if len(set(char)) > 1:
                break
            else:
                result += char[0]
        return result
    