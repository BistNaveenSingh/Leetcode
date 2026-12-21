class Solution {
    public int findCircleNum(int[][] c) {
        int n = c.length;
        boolean[] vist = new boolean[n];
        int pro = 0;
        Queue<Integer> queue = new LinkedList<>();
        for(int i=0 ; i < n ;i++){
            if(!vist[i]){
                pro++;
                queue.add(i);
                vist[i] = true;
                while(!queue.isEmpty()){
                    int city = queue.poll();
                    for(int j =0; j < n ;j++){
                        if(c[city][j] == 1 && !vist[j]){
                            vist[j] = true;
                            queue.add(j);
                        }
                    }
                }
            }
        }

        return pro;
    }
}