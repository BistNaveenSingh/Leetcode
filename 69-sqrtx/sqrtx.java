class Solution {
    public int mySqrt(int x) {
        if( x < 2 ) return x;
        int ans = 0;
        int left = 1;
        int right = x / 2; 
        while( left <= right){
            int mid = left +(right - left) / 2;

            if((long)mid * mid == x){
                return mid;
            }else if((long)mid * mid > x){
                right = mid - 1;
            }
            else{
                ans = mid;
                left = mid + 1;
            }
        }

        return ans;
    }
}