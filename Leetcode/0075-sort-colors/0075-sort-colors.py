class Solution:
    def sortColors(self, lst: List[int]) -> None:
        """
        Do not return anything, modify nums in-place instead.
        """
        cur, left = 0, 0
        right = len(lst)-1
        while cur <= right:
            if lst[cur] == 0:
                lst[left], lst[cur] = lst[cur], lst[left]
                left +=1
                cur +=1
            elif lst[cur] == 2:
                lst[cur], lst[right] = lst[right], lst[cur]
                right -=1
            else:
                cur +=1
                