class Solution:
    def romanToInt(self, s: str) -> int:
        char_set = {"I" : 1, "V" : 5, "X" : 10, "L" : 50, "C" : 100,
         "D": 500, "M":1000}
        result = 0
        for i in range(len(s)):
            if i + 1 < len(s) and char_set[s[i]] < char_set[s[i + 1]]:
                result -= char_set[s[i]]
            else:
                result += char_set[s[i]]
        return result
                
        