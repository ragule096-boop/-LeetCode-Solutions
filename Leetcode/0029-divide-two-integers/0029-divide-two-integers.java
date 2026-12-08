class Solution {
    public int divide(int dividend, int divisor) {
        
        if(dividend == divisor) return 1;

        boolean sign = true;

        if(dividend < 0 && divisor >= 0 || dividend >= 0 && divisor < 0) sign = false;

        int result = 0;

        long n = Math.abs((long)dividend);
        long d = Math.abs((long)divisor);

        while(n >= d){
            int count = 0;
            while(n >= (d << (count + 1))){
                count++;
            }
            result += (1 << count);
            n -= d << count;
        }

        if(result == (1 << 31) && sign) return Integer.MAX_VALUE;
        if(result == (1 << 31) && !sign) return Integer.MIN_VALUE;

        return sign ? result : -result;

    }
}