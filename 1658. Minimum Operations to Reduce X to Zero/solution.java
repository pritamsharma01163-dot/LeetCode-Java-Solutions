class Solution {
    public int minOperations(int[] nums, int x) {
        /**2. Important observation
Instead of thinking ki kaunse elements remove karne hain, hum ye sochenge:

Kaunsa longest subarray hum array mein chhod sakte hain?

Kyun?

Suppose:
nums = [1, 1, 4, 2, 3]
x = 5


Total sum:
\[
1+1+4+2+3=11
\] 
Humein remove karne wale elements ka sum 5 chahiye.

Toh jo elements hum nahi remove karenge, unka sum hoga:
\[
11-5=6
\]

Ab longest subarray jiska sum 6 hai:
[1, 1, 4]


Hum remaining elements [2,3] remove karenge.

Operations = 2.

Formula:
\[
\text{Minimum Operations} = n - \text{Longest Subarray Length}
\]*/
int totalSum=0;
for(int num : nums){
    totalSum+=num;

}
int target=totalSum-x;
if(target<0){// yeh woh case jb array ka sum ho jjhese 6 aur x ho 10
    return -1;
}
        int left=0;
        int  ans=-1;
        int sum=0;
        for(int right=0;right<nums.length;right++){
            sum+= nums[right];
            while(sum>target){
                       sum-= nums[left];
                       left++;
            }
            if(sum == target){
int length= right-left+1;
            ans=Math.max(ans,length);
            }
            
        }
        if(ans==-1){
                return -1;
            }
    return nums.length-ans;
    }
}