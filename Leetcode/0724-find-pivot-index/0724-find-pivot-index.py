class Solution:
    def pivotIndex(self, nums: List[int]) -> int:
        total = sum(nums)
        leftSum = 0
        for index in range(len(nums)):
            rightSum = total - nums[index] - leftSum
            if leftSum == rightSum:
                return index
            leftSum += nums[index]
        return -1
        