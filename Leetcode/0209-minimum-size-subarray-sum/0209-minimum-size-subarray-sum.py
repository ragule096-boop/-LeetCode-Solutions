class Solution:
    def minSubArrayLen(self, target: int, nums: List[int]) -> int:
        left, sum = 0, 0
        result = float("inf")
        for right in range(len(nums)):
            sum += nums[right]
            while sum >= target:
                result = min(right - left + 1, result)
                sum -= nums[left]
                left +=1
        return 0 if result == float(inf) else result
                
        