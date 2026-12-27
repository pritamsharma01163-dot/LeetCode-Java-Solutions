class Solution {
    public int getMaxLen(int[] nums) {
        /**yahan hum normal Prefix Sum ki jagah Prefix Product ka sign maintain karenge.

Ismein HashMap ki zaroorat nahi padegi. Hum ek mathematical observation use karenge.
1. Prefix Product ka concept
Humein subarray ka product positive chahiye.

Mathematically:
\[
SubarrayProduct = \frac{PrefixProduct[j]}{PrefixProduct[i]}
\]

Product positive tab hoga jab dono prefix products ka sign same ho:
- Positive / Positive = Positive
- Negative / Negative = Positive
- Positive / Negative = Negative
- Negative / Positive = Negative
Isliye humein sirf prefix product ka sign track karna hai.
Zero ko kaise handle karenge?
Zero ke saath product hamesha zero hota hai.

Isliye zero aane par prefix product ka naya segment start karenge.

Hum maintain karenge:
- positiveIndex: Last positive prefix product ka index.
- negativeIndex: Last negative prefix product ka index.
- start: Current zero-free segment ka starting index.*/
     int positiveIndex   =-1;
     int negativeIndex=-1;
     int start=0;
     int maxLength=0;
     int sign=1;
     for(int i=0;i<nums.length;i++){
        if(nums[i]==0){
            sign=1;
            positiveIndex=-1;
            negativeIndex=-1;
            start=i+1;
            continue;

        }
        if(nums[i]<0){
            sign*=-1;

        }
        if(sign==1){
            maxLength=Math.max(maxLength,i-start+1);

        }else{
            if(negativeIndex==-1){
                negativeIndex=i;

            }
            maxLength=Math.max(maxLength,i-negativeIndex);

        }
        if(sign==1&& positiveIndex==-1){
            positiveIndex=i;
        }
     }
     return maxLength;
    }
}