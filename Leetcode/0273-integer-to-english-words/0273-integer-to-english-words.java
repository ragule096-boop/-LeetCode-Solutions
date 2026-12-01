class Solution {

    private final static Map<Integer,String> onesMap = new HashMap<>();
    private final static Map<Integer,String> tensMap = new HashMap<>();
    
    static {
        onesMap.put(1, "One");
        onesMap.put(2, "Two");
        onesMap.put(3, "Three");
        onesMap.put(4, "Four");
        onesMap.put(5, "Five");
        onesMap.put(6, "Six");
        onesMap.put(7, "Seven");
        onesMap.put(8, "Eight");
        onesMap.put(9, "Nine");
        onesMap.put(10, "Ten");
        onesMap.put(11, "Eleven");
        onesMap.put(12, "Twelve");
        onesMap.put(13, "Thirteen");
        onesMap.put(14, "Fourteen");
        onesMap.put(15, "Fifteen");
        onesMap.put(16, "Sixteen");
        onesMap.put(17, "Seventeen");
        onesMap.put(18, "Eighteen");
        onesMap.put(19, "Nineteen");
        
        tensMap.put(20, "Twenty");
        tensMap.put(30, "Thirty");
        tensMap.put(40, "Forty");
        tensMap.put(50, "Fifty");
        tensMap.put(60, "Sixty");
        tensMap.put(70, "Seventy");
        tensMap.put(80, "Eighty");
        tensMap.put(90, "Ninety");
    }
    
    public static String getString(int num){
            
            List<String> subResult = new ArrayList<>();
            
            int hundredCount = num / 100;
            if(hundredCount != 0)
               subResult.add(onesMap.get(hundredCount) + " Hundred");
            
            int lastTwoDigit = num % 100;
            
            if(lastTwoDigit >= 20){
                int tens = lastTwoDigit / 10;
                int ones = lastTwoDigit % 10;
                
                if(tens != 0)
                   subResult.add(tensMap.get(tens * 10));
                if(ones != 0)
                   subResult.add(onesMap.get(ones));
            }
            else if(lastTwoDigit != 0)
                subResult.add(onesMap.get(lastTwoDigit));
            
            return String.join(" ", subResult);
            
    }
    
    public String numberToWords(int n) {
        
        if(n == 0) return "Zero";
        
        
        String[] postFix = {"", " Thousand", " Million", " Billion"};
        List<String> result = new ArrayList<>();
        
        int index = 0;
        
        while(n != 0){
            String subResult = getString(n % 1000);
            if(!subResult.isEmpty())
                result.add(subResult + postFix[index]);
            n /= 1000;
            index++;
        }
        Collections.reverse(result);
        return String.join(" ", result);
    }
}