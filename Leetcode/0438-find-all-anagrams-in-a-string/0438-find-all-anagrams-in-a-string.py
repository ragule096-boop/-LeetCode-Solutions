class Solution:
    def findAnagrams(self, s: str, p: str) -> List[int]:
        result = []
        if len(p) > len(s): return []
    
        pMap = Counter(p)

        for i in range(len(s)):
            sub1 = s[i : i + len(p)]
            sMap = Counter(sub1)
            if sMap == pMap:
               result.append(i)
        return result
        