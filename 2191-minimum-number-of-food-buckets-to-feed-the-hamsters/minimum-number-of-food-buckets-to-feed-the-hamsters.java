class Solution {
    public int minimumBuckets(String ham) {
        int n = ham.length();
        int buk = 0;


        for(int i = 0; i< n ; i++){
            if(ham.charAt(i) == 'H'){
                if(i + 1 < n && ham.charAt(i + 1) == '.'){
                    buk++;
                    i+=2;
                }else if(i - 1 >= 0 && ham.charAt(i - 1) == '.'){
                    buk++;
                }else{
                    return -1;
                }

            }
        }
        return buk;
    }
}