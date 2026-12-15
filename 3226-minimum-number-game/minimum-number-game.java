class Solution {
    public int[] numberGame(int[] nums) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(int n: nums){
            pq.offer(n);
        }

        int[] res = new int[nums.length];
        int i =0;
        while(!pq.isEmpty()){
            int alice = pq.poll();
            int bob = pq.poll();

            res[i++] = bob;
            res[i++] = alice;
        }
        return res;
    }
}

// class Solution {
//     public int[] numberGame(int[] nums) {
//         int n = nums.length;
//         int[] arr = new int[n];

//         Arrays.sort(nums);

//         int alice = 1,bob = 0;

//         for(int i = 1 ;i < n ; i+=2){
//             arr[bob] = nums[i];
//             bob += 2;
//         }
//         for(int i = 0 ;i < n ; i+=2){
//             arr[alice] = nums[i];
//             alice += 2;
//         }
//         return arr;
//     }
// }