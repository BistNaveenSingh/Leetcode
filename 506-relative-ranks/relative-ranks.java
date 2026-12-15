class Solution {
    public String[] findRelativeRanks(int[] score) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> score[b] - score[a]);
        for(int i =0; i < score.length;i++){
            pq.offer(i);
        }
        String[] ans = new String[score.length];
        int rank = 1;
        while(!pq.isEmpty()){
            int idx = pq.poll();
            if(rank==1){
                ans[idx] = "Gold Medal";
                rank++;
            }else if(rank ==2 ){
                ans[idx] = "Silver Medal";
                rank++;
            }else if(rank == 3){
                ans[idx] = "Bronze Medal";
                rank++;
            }else{
                ans[idx] = String.valueOf(rank);
                rank++;
            }
        }
        return ans;
    }
}