import heapq
class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        result = []
        frequency = {}
        for num in nums:
            if num not in frequency:
                frequency[num] = 1
            else:
                frequency[num] += 1
        for key, val in frequency.items():
            if len(result) < k:
                heapq.heappush(result, [val, key])
            else:
                heapq.heappushpop(result, [val,key])
        return [ key for val, key in result]

        