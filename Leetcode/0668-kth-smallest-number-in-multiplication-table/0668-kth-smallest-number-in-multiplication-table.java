class Solution {
    public int findKthNumber(int m, int n, int k) {

        int left = 1, right = m * n;

        while(left <= right){
            int mid = left + (right - left) / 2;
            int count = countLessThanOrEqualToMid(mid, k, n, m);
            if(count < k) {
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }
        return left;
    }

    public int countLessThanOrEqualToMid(int mid, int k, int n, int m){

        int count = 0;

        for(int i=1; i<=m; i++){
            count += Math.min(mid / i, n);
        }
        return count;
    }
}
