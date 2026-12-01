class Solution:
    def singleNumber(self, nums: List[int]) -> List[int]:
        result={}
        for i in nums:
                if i not in result:
                        result[i]=1
                else:
                        result[i]+=1
        return [key for key,val in result.items() if val==1]    
        