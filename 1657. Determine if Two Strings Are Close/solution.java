class Solution {
    public boolean closeStrings(String word1, String word2) {
        if(word1.length()!= word2.length()){
            return false;
        }
        HashMap<Character,Integer> map1= new HashMap<>();
        HashMap<Character,Integer>  map2= new HashMap<>();
         // Step 1: Store character frequencies
        for( char ch: word1.toCharArray()){
            map1.put(ch,map1.getOrDefault(ch,0)+1);

        }

for( char ch: word2.toCharArray()){
            map2.put(ch,map2.getOrDefault(ch,0)+1);

        }
 // Step 2: Check whether both contain same characters
 if(!map1.keySet().equals(map2.keySet())){
    return false;
 }

 // Step 3: Extract frequencies
 List<Integer> freq1= new ArrayList<>(map1.values());

List<Integer> freq2= new ArrayList<>(map2.values());
 // Step 4: Sort frequencies
 Collections.sort(freq1);
        Collections.sort(freq2);
// Step 5: Compare frequencies
        return freq1.equals(freq2);


    }
}