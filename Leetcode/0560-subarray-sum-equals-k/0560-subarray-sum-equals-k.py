class Solution:
    def subarraySum(self, nums: List[int], k: int) -> int:
        total = counter = 0
        result = {}
        for n in range(len(nums)):
            total += nums[n]

            if total == k:
                counter += 1
            
            if (total - k) in result:
                counter += result[total - k]

            if total in result:
                result[total] += 1
            
            else:
                result[total] = 1
        
        return counter
        