class Solution:
    def singleNonDuplicate(self, nums: List[int]) -> int:
        n = len(nums)
        if len(nums) == 1:  return nums[0]
        if nums[0] != nums[1]: return nums[0]
        if nums[n-1] != nums[n-2]: return nums[n-1]

        left, right = 1, len(nums)-2
        while left <= right:
            mid = left + ((right - left) // 2)
            if nums[mid -1] != nums[mid] and nums[mid] != nums[mid + 1]:
               return nums[mid]
            if ((mid % 2 and nums[mid-1] == nums[mid]) or (mid % 2 == 0 and nums[mid]) == nums[mid + 1]):
               left = mid + 1
            else:
               right = mid - 1
        