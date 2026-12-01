class Solution {
    public int lengthAfterTransformations(String s, int t) {
        
        int[] count = new int[26];
        int mod = (int) 1e9 + 7;

        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            count[ch - 'a']++;
        }

        for(int j=0; j<t; j++){
            int[] temp = new int[26];
            for(int i=0; i<25; i++){
                temp[i+1] = count[i];
            }
            temp[0] = count[25];
            temp[1] = (temp[1] + count[25]) % mod;
            count = temp;
        }

        long result = 0;
        for(int i=0; i<26; i++){
            result = (result + count[i]) % mod;
        }
        return (int) result;
    }
}