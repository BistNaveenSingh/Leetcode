class Solution {
    public int reverse(int x) {
        int reverse = 0;
        int y = x;
        while( y != 0){
            int digit = y % 10;
            if(reverse > Integer.MAX_VALUE / 10 || reverse < Integer.MIN_VALUE / 10) return 0;
            reverse = reverse * 10 + digit;
            y /= 10;
        }
        return reverse;
    }
}