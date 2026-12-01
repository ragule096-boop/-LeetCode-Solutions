class Solution:
    def searchRange(self, nums: List[int], target: int) -> List[int]:
 


        def binary_search(nums,target,is_left):
                left,right=0,len(nums)-1
                index=-1
                while left<=right:
                        mid=(left+right)//2
                        if target<nums[mid]:
                                right=mid-1
                        elif target>nums[mid]:
                                left=mid+1
                        else:
                                index=mid
                                if is_left:
                                        right=mid-1
                                else:
                                        left=mid+1
                return index

                                      
        left=binary_search(nums,target,True)
        right=binary_search(nums,target,False)
        return [left,right]
                                      
                               
                                    
                                    
                                      
                                     
        
                
                             
          
       
