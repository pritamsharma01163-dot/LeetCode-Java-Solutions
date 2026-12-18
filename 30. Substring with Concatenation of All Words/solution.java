class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        /**
        - Is problem mein humein complete words ki frequency compare karni hai.
Isliye yahan hum use karenge:

Variable/Fixed Size Sliding Window + HashMap + Two Pointers
1. Problem actually kya keh rahi hai?
Example:
s = "barfoothefoobarman"
words = ["foo", "bar"]


Humein s ke andar aise substrings find karne hain jo words ke saare words ko exactly ek baar contain karein.

Words ka order kuch bhi ho sakta hai:
- "barfoo" → Valid
- "foobar" → Valid
- "foobarb" → Invalid
Yahan dono words ki length 3 hai.

Total required substring length:
\[
3 \times 2 = 6
\]

Isliye humein length 6 ke substrings check karne hain.

Valid matches
Index 0
bar

foo


bar + foo = barfoo
Index 9
foo

bar


foo + bar = foobar

Output: [0, 9]
2. Important observation
Maan lo:
words = ["foo", "bar"]


Hum ek HashMap banayenge:
Map<String, Integer> wordFreq = new HashMap<>();


Ismein:
{
    "foo" = 1,
    "bar" = 1
}


Ab s ko 3-3 characters ke chunks mein divide karke check karenge.
bar | foo | the | foo | bar | man


Har chunk ko HashMap mein check karenge:
- Word required hai → frequency update.
- Word required nahi hai → current window reset.
- Kisi word ki frequency required count se zyada ho → left se words remove karo.
- Required saare words mil gaye → starting index answer mein add karo.
3. Approach step by step
Sabse pehle 3 variables calculate karenge:
int wordLen = words[0].length();
int wordCount = words.length;
int windowSize = wordLen * wordCount;


For example:
words = ["foo", "bar"]


- wordLen = 3
- wordCount = 2
- windowSize = 6
Ab wordFreq mein required words ki frequency store karenge.
Map<String, Integer> wordFreq = new HashMap<>();

for (String word : words) {
    wordFreq.put(word, wordFreq.getOrDefault(word, 0) + 1);
}


Ek important baat: Words duplicate bhi ho sakte hain.

For example:
words = ["foo", "bar", "foo"]


Toh map hoga:
{
    "foo" = 2,
    "bar" = 1
}


Isliye frequency maintain karna zaroori hai.
4. Sliding Window kaise chalegi?
Hum right pointer se wordLen characters ka chunk lenge.
String word = s.substring(right, right + wordLen);


Example:
s = "barfoothefoobarman"


Chunks:
bar | foo | the | foo | bar | man


Har chunk ko seen HashMap mein add karenge.
seen.put(word, seen.getOrDefault(word, 0) + 1);


Agar word required nahi hai, toh window reset kar denge.

Agar kisi word ki frequency required frequency se zyada ho gayi, toh left se words remove karenge.

Finally, jab:
count == wordCount


Toh iska matlab saare required words mil gaye. left answer mein add kar denge.
         */
         List<Integer> ans = new ArrayList<>();
         int wordLen = words[0].length();
         int wordCount= words.length;
         int n=s.length();
         int windowSize=wordLen*wordCount;
         if(n<windowSize){
            return ans;

         }
         // required word frequencies
         Map<String,Integer> wordFreq= new HashMap<>();
         for(String word: words){
            wordFreq.put(word,wordFreq.getOrDefault(word,0)+1);

         }
         // different starting offsets
         for(int i=0;i<wordLen;i++){
            int left=i;
            int count=0;
            Map<String,Integer> seen= new HashMap<>();
            for(int right=i;right+wordLen<=n;right+=wordLen){
                String word=s.substring(right,right+wordLen);
                // word is not required
                if(!wordFreq.containsKey(word)){
                    seen.clear();
                    count=0;
                    left=right+wordLen;
                    continue;
                }
                // add cureent word
                seen.put(word,seen.getOrDefault(word,0)+1);
                count++;
                // remove extra occurences
                 while (seen.get(word) > wordFreq.get(word)) {

                    String leftWord = s.substring(left, left + wordLen);

                    seen.put(leftWord, seen.get(leftWord) - 1);

                    left += wordLen;
                    count--;
                }
                // All required words found
                if (count == wordCount) {

                    ans.add(left);

                    String leftWord = s.substring(left, left + wordLen);

                    seen.put(leftWord, seen.get(leftWord) - 1);

                    left += wordLen;
                    count--;
            }
         }
    }
    return ans;
    }
}