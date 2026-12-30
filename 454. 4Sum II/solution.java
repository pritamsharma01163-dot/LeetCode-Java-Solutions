class Solution {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        /**Humein find karna hai:
\[
nums1[i]+nums2[j]+nums3[k]+nums4[l]=0
\]

Is equation ko rearrange karte hain:
\[
nums1[i]+nums2[j]=-(nums3[k]+nums4[l])
\]

Ab dekho kya hua!

Humne 4 arrays ko 2 groups mein divide kar diya:
- Group 1: nums1 + nums2
- Group 2: nums3 + nums4
Ab humein Group 1 ke sums ko HashMap mein store karna hai aur Group 2 ke sums ka negative HashMap mein search karna hai. 
HashMap kaise use hoga?
Suppose:
nums1 = [1, 2]
nums2 = [-2, -1]
nums3 = [-1, 2]
nums4 = [0, 2]


Step 1: nums1 aur nums2 ke pair sums calculate karo.
nums1	nums2	Sum
1	-2	-1
1	-1	0
2	-2	0
2	-1	1
Ab HashMap mein sum aur uski frequency store karenge.
HashMap:
-1 → 1
 0 → 2
 1 → 1


Dhyan dena: 0 do baar aaya hai, isliye uski frequency 2 hai.

Step 2: Ab nums3 aur nums4 ke pair sums calculate karo.

Har pair ke liye:
\[
required=-(nums3[k]+nums4[l])
\]

Ab HashMap mein required search karenge.
nums3	nums4	Pair Sum	Required	HashMap Frequency
-1	0	-1	1	1
-1	2	1	-1	1
2	0	2	-2	0
2	2	4	-4	0
Ab in frequencies ko add karenge:
\[
count=1+1+0+0=2
\]

Answer = 2
*/
   HashMap<Integer,Integer> map= new HashMap<>();
    // Step 1: Store sum frequencies of nums1 and nums2
   for(int a: nums1){
    for(int b: nums2){
        int sum=a+b;
        map.put(sum, map.getOrDefault(sum, 0) + 1);
    }
   }
   int count=0;
    // Step 2: Find complementary sums using nums3 and nums4
    for(int c: nums3){
        for(int d: nums4){
 int required=-(c+d);
 count+=map.getOrDefault(required,0);

        }
    }
   return count;
    }
}