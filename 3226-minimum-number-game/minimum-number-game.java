class Solution {
    public int[] numberGame(int[] nums) {
        int n = nums.length;
        int[] arr = new int[n];

        Arrays.sort(nums);

        int alice = 1,bob = 0;

        for(int i = 1 ;i < n ; i+=2){
            arr[bob] = nums[i];
            bob += 2;
        }
        for(int i = 0 ;i < n ; i+=2){
            arr[alice] = nums[i];
            alice += 2;
        }
        return arr;
    }
}