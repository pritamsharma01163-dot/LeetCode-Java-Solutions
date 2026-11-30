class Solution {
    public int largestAltitude(int[] gain) {
        int height=0;
        int sum=0;
        for(int num:gain){
            sum+=num;
           height= Math.max(sum,height);
        }
        return height;
    }
}