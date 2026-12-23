class Solution {
    public long appealSum(String s) {
        int n = s.length();
        long res = 0;
        int[] prev = new int[26];

        Arrays.fill(prev, -1);

        for (int i = 0; i < n; i++) {
            int l = prev[s.charAt(i) - 'a'];

            res += (long) (i - l) * (n - i);

            prev[s.charAt(i) - 'a'] = i;
        }

        return res;
    }
}