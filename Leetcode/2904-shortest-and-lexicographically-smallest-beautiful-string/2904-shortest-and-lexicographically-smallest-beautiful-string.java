class Solution {
    public String shortestBeautifulSubstring(String s, int k) {
        
        String result = "";
        int onesCount = 0;

        int length = Integer.MAX_VALUE;

        int left = 0;
        for(int right=0; right<s.length(); right++){
            if(s.charAt(right) == '1')
              onesCount++;
            while(left <= right && onesCount >= k){
                int currentLength = right - left + 1;
                String subResult = s.substring(left, right + 1);
                if(currentLength < length || (currentLength == length && (result.isEmpty() || subResult.compareTo(result) < 0))){
                    result = subResult;
                    length = right - left + 1;
                }
                
                if(s.charAt(left) == '1')
                  onesCount--;
                left++;
            }
        }
        return result;
    }
}