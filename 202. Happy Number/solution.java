class Solution {
    public boolean isHappy(int n) {
        /**
        Ismein HashSet ka use bahut interesting hai, kyunki humein check karna hai ki koi number repeat toh nahi ho raha.
1. Problem ko samjho
Humein ek number diya hai. Uske har digit ka square karna hai aur sabko add karna hai.

Example:
n = 19

1² + 9² = 82

8² + 2² = 68

6² + 8² = 100

1² + 0² + 0² = 1


Finally number 1 aa gaya.

Isliye answer true hai.
Lekin kuch numbers kabhi 1 tak nahi pahunchte aur ek cycle mein repeat hote rehte hain.

Example:
2 → 4 → 16 → 37 → 58 → 89 → 145
  → 42 → 20 → 4 → ...


Yahan 4 repeat ho gaya. Matlab cycle start ho gayi.

Isliye answer false hoga.
2. Main approach: HashSet
Hum ek HashSet maintain karenge jo previously visited numbers store karega.

Do conditions hongi:
- Agar n == 1, return true.
- Agar number pehle se HashSet mein present hai, return false, kyunki cycle mil gayi.
Otherwise, us number ke digits ka square sum calculate karenge. */
HashSet<Integer> set= new HashSet<>();
while(n!=1&&!set.contains(n)){
    set.add(n);
    int sum=0;
    while(n>0){
        int digits= n%10;
        sum+=digits*digits;
        n=n/10;
    }
    n=sum;
}
return n==1;
    }
}