class Solution {
    public int[] plusOne(int[] digits) {
       int n=digits.length;
       for(int i=n-1;i>=0;i--) {
        if(digits[i]<9){
            digits[i]++;
            return digits;
        }
        // jab digits[i]=9 hi ho tab usse zero bnado aur aage badho 
        digits[i]=0;
       }
       // jab ssaare digits 9 ho toh loop pura chl jayega toh hum uss case meh new array addd krdege jiska first index ki value 1 baki sab zero automatically 
       int result[]= new int[n+1];
       result[0]=1;
       return result;

    }
}