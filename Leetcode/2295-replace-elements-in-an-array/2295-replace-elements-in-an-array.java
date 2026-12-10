class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        
        Map<Integer,Integer> indexToNum = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            indexToNum.put(nums[i], i);
        }

        for(int[] operation : operations){
            int op1 = operation[0];
            int op2 = operation[1];
            int index = indexToNum.get(op1);
            nums[index] = op2;
            indexToNum.remove(op1);
            indexToNum.put(nums[index], index);
        }

        return nums;
    }
}