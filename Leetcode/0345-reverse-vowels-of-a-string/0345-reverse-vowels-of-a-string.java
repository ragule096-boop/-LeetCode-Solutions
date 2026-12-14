class Solution {
    public String reverseVowels(String s) {
        
        Set<Character> vowelsSet = Set.of('a','e','i','o','u','A','E','I','O','U');

        char[] charArray = s.toCharArray();

        int left = 0;
        int right = charArray.length-1;

        while(left < right){
            if(!vowelsSet.contains(charArray[left])){
                left++;
            }
            else if(!vowelsSet.contains(charArray[right])){
                right--;
            }
            else{
                swap(left, right, charArray);
                left++;
                right--;
            }
        }

        return new String(charArray);
    }

    public void swap(int left, int right, char[] charArray){

        char temp = charArray[left];
        charArray[left] = charArray[right];
        charArray[right] = temp;
    }
}