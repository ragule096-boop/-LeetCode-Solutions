class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        
        Map<Integer,Integer>freq = new HashMap<>();
        Set<Integer> set = new HashSet<>();

        for(int n : arr){
            freq.put(n, freq.getOrDefault(n, 0) + 1);
        }

        for(int value : freq.values()){
            if(set.contains(value))
               return false;
            set.add(value);
        }
        return true;
    }
}