class Solution {
    public int eraseOverlapIntervals(int[][] arr) {
        Arrays.sort(arr, (a, b) -> Integer.compare(a[1], b[1]));

        int end = Integer.MIN_VALUE;
        int count = 0;

        for (int[] a : arr) {
            if (a[0] >= end) {
                count++;
                end = a[1];
            }
        }

        return arr.length - count;
    }
}