class TimeStampValue{

    String value;
    int timeStamp;

    public TimeStampValue(String value, int timeStamp){
        this.value = value;
        this.timeStamp = timeStamp;
    }
}

class TimeMap {

    private Map<String, List<TimeStampValue>> map;

    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        
        if(!map.containsKey(key)){
            map.put(key, new ArrayList<>());
        }
        map.get(key).add(new TimeStampValue(value, timestamp));
    }
    
    public String get(String key, int timestamp) {
        
        List<TimeStampValue> values = map.getOrDefault(key, new ArrayList<>());

        String result = "";

        if(values.size() == 0) return result;

        int left = 0, right = values.size()-1;

        while(left <= right){
            int mid = left + (right - left) / 2;
            if(values.get(mid).timeStamp == timestamp){
                result = values.get(mid).value;
                break;
            }
            else if(values.get(mid).timeStamp < timestamp) {
                result = values.get(mid).value;
                left = mid + 1;
            }
            else right = mid - 1;
        }
        return result;
    }
}

/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */