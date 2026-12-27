class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
        // diff arary+ PREFIX SUM
        int n= s.length();
        int[]diff= new int[n+1];
        for(int[] shift: shifts){
            int start= shift[0];
            int end=shift[1];
            int direction=shift[2];
            int value=(direction==1)?1:-1;
            diff[start]+= value;
            diff[end+1]-= value;

        }
      StringBuilder ans= new StringBuilder();
      int currentShift=0;
      for(int i=0;i<n;i++){
        currentShift+=diff[i];
        int shift=currentShift%26;
        int newChar=(s.charAt(i)-'a'+shift+26)%26;
        ans.append((char)('a'+newChar));
      }
    
     return ans.toString();
    }
}