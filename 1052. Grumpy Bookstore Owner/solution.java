class Solution {
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        // allready satisfy+ jinko satisfy kiya gya 
        int totalsatisfied =0;
         // Step 1: Count already satisfied customers
        for(int i=0;i<customers.length;i++){
            if(grumpy[i]==0){
                totalsatisfied+=customers[i];

            }
        }
        //   // Step 2: Calculate extra customers in the first window
        int windowSum=0;
        for(int i=0;i<minutes;i++){
            if(grumpy[i]==1){
                windowSum+=customers[i];

            }
        }
        int maxExtra = windowSum;
         // Step 3: Slide the fixed-size window
         for(int right=minutes;right<customers.length;right++){
        // Add the new element entering the window
         if(grumpy[right]==1){
            windowSum+=customers[right];

         }
           // Remove the element leaving the window
           int left=right- minutes;
           if(grumpy[left]==1){
            windowSum-=customers[left];

           }
           maxExtra=Math.max(maxExtra,windowSum);

         }
 // Step 4: Return total satisfied + maximum extra
        return totalsatisfied + maxExtra;
    }
}