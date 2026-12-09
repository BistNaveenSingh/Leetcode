class Solution {
    public int mySqrt(int x) {
        if( x < 2) return x;
        int ans = 0 ,low = 1, high = x, mid;

        while(low <= high){
            mid = low + (high - low ) /2;
            if((long)mid * mid == x){
                return mid;
            }else if((long)mid * mid > x){
                high = mid - 1;
            }
            else{
                ans = mid ;
                low = mid + 1;
            }
        }
        return ans;
    }
}