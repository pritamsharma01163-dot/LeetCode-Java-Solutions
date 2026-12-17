class Solution {
    public int totalFruit(int[] fruits) {
        int left=0;
        int sum=0;
        int max=0;
        Map<Integer,Integer> map = new HashMap<>();

        for(int right=0;right<fruits.length;right++){
           // add current fruit
           map.put(fruits[right],map.getOrDefault(fruits[right],0)+1);
            // More than 2 types means invalid window
            while(map.size()>2){
                int x=fruits[left];
                map.put(x,map.get(x)-1);
                if(map.get(x)==0){
                    map.remove(x);

                }
                left++;
            }
               // Calculate valid window length
               int length=right - left + 1;
            max = Math.max(max, length);
        }
        return max;
    }
}
/* ```java
 map.put(fruits[right],
                map.getOrDefault(fruits[right], 0) + 1);

            while (map.size() > 2) {

                int x = fruits[left];

                map.put(x, map.get(x) - 1);

                if (map.get(x) == 0) {
                    map.remove(x);
                }

                left++;
            } iss part of code ka kya role hai phle yeh btao fir har ek line ko smjao ki woh kya hain
```*/