class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
       int sum=0;
       int count=0;
       for(int i=0;i<k;i++){
        sum+=arr[i];
       }
       int average=sum/k;
       if(average>=threshold){
        count++;
       }
       int maxcount=count;
       for(int i=k;i<arr.length;i++){
        sum=sum-arr[i-k]+arr[i];
        average=sum/k;
        if(average>=threshold){
            maxcount--;
        }
        if(average>=threshold){
            count++;
        }
        maxcount=Math.max(maxcount,count);

       }
return maxcount;
    }
}