class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        result={}
        for indx,num in enumerate(nums):
            if num in result:
                return [result[num],indx]
            else:
                result[target-num]=indx
    

        
                
        
              
            
        