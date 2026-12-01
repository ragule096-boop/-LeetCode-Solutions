class Solution {
    public int smallestIndex(int[] nums) {
        
        int index = -1;

        for(int i=0; i<nums.length; i++){
            if(i == findSumOfDigit(nums[i])){
                index = i;
                break;
            }
        }
        return index;

    }

     public int findSumOfDigit(int n){

            if(n <= 9) return n;

            int sum = 0;
            
            while(n != 0){
                sum += n % 10;
                n /= 10;
            }
            return sum;
        }
}