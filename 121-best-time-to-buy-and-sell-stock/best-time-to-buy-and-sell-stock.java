class Solution {
    public int maxProfit(int[] prices) {
        int min = Integer.MAX_VALUE;
        int count = 0;

        for(int price : prices){
            min = Math.min(min,price);

            count = Math.max(count,price - min);
        }

        return count;
    }
}