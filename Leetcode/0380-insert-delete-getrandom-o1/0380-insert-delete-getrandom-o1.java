class RandomizedSet {

    Map<Integer, Integer> map;
    List<Integer> numsList;
    Random random;

    public RandomizedSet() {
        map = new HashMap<>();
        numsList = new ArrayList<>();
        random = new Random();
    }
    
    public boolean insert(int val) {
        
        if(map.containsKey(val)) return false;
        map.put(val, numsList.size());
        numsList.add(val);
        return true;

    }
    
    public boolean remove(int val) {
        
        if(!map.containsKey(val)) return false;

        int index = map.get(val);
        int lastNum = numsList.get(numsList.size()-1);
        numsList.set(index, lastNum);
        map.put(lastNum, index);
        map.remove(val);
        numsList.remove(numsList.size()-1);
        return true;

    }
    
    public int getRandom() {

        int index = random.nextInt(numsList.size());
        return numsList.get(index);
    }
}

/**
 * Your RandomizedSet object will be instantiated and called as such:
 * RandomizedSet obj = new RandomizedSet();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */