class Solution:
    def threeSum(self, nums: List[int]) -> List[List[int]]:
        nums.sort()
        result=[]
        for i in range(len(nums)-2):
            if i > 0 and nums[i]==nums[i-1]:
                continue
            l,r=i+1,len(nums)-1
            while l < r:
                sum=nums[i]+nums[l]+nums[r]
                if sum < 0:
                    l+=1
                elif sum > 0:
                    r-=1
                else:
                    triplets=nums[i],nums[l],nums[r]
                    result.append(triplets)          
                    while l < r and nums[l]==triplets[1]:
                        l+=1
                    while l < r and nums[r]==triplets[2]:
                        r-=1
        return result               
        