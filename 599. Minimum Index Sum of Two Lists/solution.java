class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {
        /**
        1. Tumhara approach samjho
Step 1: First HashMap banayenge.
- Key = String from list1
- Value = Us string ka index in list1
Example:
list1 = ["Shogun", "Tapioca Express", "Burger King", "KFC"];


HashMap:
Key	Value (Index)
Shogun	0
Tapioca Express	1
Burger King	2
KFC
     Step 2: Ab list2 traverse karenge.

Har string check karenge ki woh first HashMap mein present hai ya nahi.
if (map.containsKey(list2[j]))


Agar present hai, toh:
\[
indexSum = map.get(list2[j]) + j
\]

Yahan map.get(list2[j]) se list1 ka index milega aur j list2 ka index hai.

Step 3: Minimum index sum maintain karenge.

Teen possibilities hongi:
1. indexSum < minSum → Purana answer clear karo aur current string add karo.
2. indexSum == minSum → Current string bhi answer mein add karo.
3. indexSum > minSum → Ignore karo.   
        
        
         */
HashMap<String,Integer> map= new HashMap<>();
// Step 1: Store list1 strings and their indices
for( int i=0;i<list1.length;i++){
    map.put(list1[i],i);
}
List<String> ans= new ArrayList<>();
int minSum= Integer.MAX_VALUE;
 // Step 2: Traverse list2
   for (int j = 0; j < list2.length; j++) {

            String word = list2[j];

            if (map.containsKey(word)) {

                int indexSum = map.get(word) + j;

                // Step 3: Update minimum index sum
                if (indexSum < minSum) {

                    minSum = indexSum;
                    ans.clear();
                    ans.add(word);

                } else if (indexSum == minSum) {

                    ans.add(word);
                }
            }
        }

        return ans.toArray(new String[0]);
    }
}