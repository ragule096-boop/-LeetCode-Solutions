class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {

        Arrays.sort(potions);
        
        int n = spells.length, m = potions.length;
        int[] result = new int[n];

        int index = 0;

        for(int spell : spells){
            int left = 0, right = m-1;
            while(left <= right){
                int mid = left + (right - left) / 2;
                if((long)potions[mid] * spell >= success){
                    right = mid - 1;
                }
                else{
                    left = mid + 1;
                }
            }
            result[index] = m - left;
            index++;
        }
        return result;
    }
}