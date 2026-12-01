class Solution:
    def sortedSquares(self, arr: List[int]) -> List[int]:
        result = []
        left, right = 0, len(arr)-1
        while left <= right:
            if arr[left] ** 2 > arr[right] ** 2:
                result.append(arr[left] ** 2)
                left +=1
            else:
                result.append(arr[right] ** 2)
                right -=1
        return result[::-1]
                         

        
        