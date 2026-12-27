class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        // difference array +prefix sum
        int[] diff= new int[n+1];
        for(int [] booking : bookings){
            int first=booking[0]-1;
            int last=booking[1]-1;
            int seats= booking[2];
            diff[first]+= seats;
            diff[last+1]-= seats;
        }
        int [] answer= new int[n];
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=diff[i];
            answer[i]=sum;

        }
        return answer;
    }
}