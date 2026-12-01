class Solution:
    def firstPalindrome(self, words: List[str]) -> str:
        for char in words:
            left, right = 0, len(char)-1
            while char[left] == char[right]:
                if left >= right:
                    return char
                left, right = left+1, right-1
        return ""
        