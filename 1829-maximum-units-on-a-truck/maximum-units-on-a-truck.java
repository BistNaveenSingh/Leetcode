class Solution {
    public int maximumUnits(int[][] bt, int tz) {
        Arrays.sort(bt , (a,b) -> Integer.compare(b[1],a[1]));

        int total = 0;
        for(int[] n : bt){
            if(tz >= n[0]){
                total += n[0] * n[1];
                tz -= n[0];
            }else{
                total += tz * n[1];
                return total;
            }
        }

        return total;
    }
}