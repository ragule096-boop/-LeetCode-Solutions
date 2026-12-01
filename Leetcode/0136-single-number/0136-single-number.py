class Solution:
    def singleNumber(self, nums: List[int]) -> int:
        result={}
        for i in nums:
                if i not in result:
                        result[i]=1
                else:
                        result[i]+=1
              
        for key,val in result.items():
                if val==1:
                        return key
                
                
        
        
         
          

        
                        
        