class Solution:
    def rob(self, nums: List[int]) -> int:
        prev = 0
        curr = 0
        for n in nums:
            temp = prev
            prev = curr
            curr = max(n + temp, prev)
        return curr
        