class Solution {
    public boolean checkInclusion(String s1, String s2) {
        // isme fixed size window use aur frequency array agr use hoga lowercase  hai isliye size 26 ok
        // agr s1 ki length badi hai toh bhi false 
        // aur agr dono ke chARacter ki frequencybsame hai toh bho9 true 
        int n =s1.length();
        int m=s2.length();
        if(n>m){
            return false;

        }
        int[] s1freq= new int[26];
        int[] windowfreq= new int[26];
// store frequency of s1
for(int i=0;i<n;i++){
    s1freq[s1.charAt(i)-'a']++;// charcter index calculate hota  hai a minus krke like  a-a=0 b-a =1
}

        int left=0;
       
        for(int right=0;right<s2.length();right++){
            // add incoming character
            windowfreq[s2.charAt(right)-'a']++;
            // maintain fixed window size
            if(right-left+1>n){
                windowfreq[s2.charAt(left)-'a']--;
                left++;
            }
            // compare frequencies
            if(Arrays.equals(s1freq,windowfreq)){
                return true;
            }
        }
        return false;
    }
}