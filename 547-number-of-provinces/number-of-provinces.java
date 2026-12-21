class Solution {
    public int findCircleNum(int[][] c) {
        int n = c.length;
        boolean[] vist = new boolean[n];
        int pro = 0;
        for(int i  =0 ; i< n ;i++){
            if(!vist[i]){
                pro++;
                dfs(i,c,vist);
            }
        }

        return pro;
    }


    public void dfs(int city , int[][] c, boolean[] vist){
        vist[city] = true;
        for(int i = 0; i < c.length ;i++){
            if(c[city][i] == 1 && !vist[i]){
                dfs(i,c,vist);
            }
        }
    }
}