class Solution {
    public int maxSubarrayLength(int[] nums, int k) {
        
        Map<Integer,Integer> freqMap = new HashMap<>();
        int result = 0;

        int left = 0;
        for(int right=0; right<nums.length; right++){
            int val = nums[right];
            freqMap.put(val, freqMap.getOrDefault(val, 0) + 1);
            while(left <= right && freqMap.get(val) > k){
                int mapVal = freqMap.get(nums[left]) - 1;
                if(freqMap.get(nums[left]) == 0)
                   freqMap.remove(nums[left]);
                freqMap.put(nums[left], mapVal);
                left++;
            }
            result = Math.max(result, right - left + 1);
        }
        return result;
    }
}