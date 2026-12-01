class Solution:
    def jump(self, nums: List[int]) -> int:
        left = right = 0
        result = 0
        while right < len(nums)-1:
            maximum = 0
            for i in range(left, right + 1):
                if nums[i] + i > maximum:
                    maximum = nums[i] + i
            left = right + 1
            right = maximum
            result += 1
        return result

        