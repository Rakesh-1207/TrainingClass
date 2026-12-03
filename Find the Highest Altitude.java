class Solution {
    public int largestAltitude(int[] gain) {
        int n = gain.length;
        //int[] arr;
        int sum = 0;
        int high = 0;
        for(int i = 0; i < n; i++){
           // arr[i] = sum;
            sum = sum + gain[i];
            if(high < sum){
                high = sum;
            }
        }
        return high;
    }
}