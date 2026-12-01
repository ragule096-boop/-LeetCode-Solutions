from collections import defaultdict
class Solution:
    def firstUniqChar(self, s: str) -> int:
        result = defaultdict(int)
        for char in s:
            result[char] += 1
        for index, char in enumerate(s):
            if result[char] == 1:
               return index
        return -1
        