class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        
        int boats = 0;

        int n = people.length;

        int low = 0;
        int high =n-1 ;

        while(low <= high){
            if(people[low] + people[high] <= limit){
                boats++;
                low++;
                high--;
            }else{
                boats++;
                high--;
            }
        }

        return boats;

    }
}