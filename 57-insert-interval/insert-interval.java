class Solution {
    public int[][] insert(int[][] arr, int[] newarr) {
        int n = arr.length;
        List<int[]> res = new ArrayList<>();

        int i =0;

        while( i < n && arr[i][1] < newarr[0]){
            res.add(arr[i]);
            i += 1;
        }

        while( i < n && arr[i][0] <= newarr[1]){
            newarr[0] = Math.min(newarr[0], arr[i][0]);
            newarr[1] = Math.max(newarr[1], arr[i][1]);
            i+=1;
        }
        res.add(newarr);
        
        while(i < n){
            res.add(arr[i]);
            i+=1;
        }

        return res.toArray(new int[res.size()][]);
    }
}