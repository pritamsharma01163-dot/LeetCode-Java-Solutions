class MyCalendarTwo {
    /** Isko bhi Difference Array + Prefix Sum se solve kar sakte hain. ✅

Lekin is problem mein ek important change hai: locations/time ki value 10^9 tak ho sakti hai. Isliye hum normal fixed-size array use nahi karenge. Hum TreeMap + Difference Array concept use karenge.
TreeMap kyun use karenge?
Normal Difference Array mein hum index ke through values store karte hain.

Lekin yahan time 0 se 10^9 tak ho sakta hai. Itna bada array banana practical nahi hai.

Isliye:
TreeMap<Integer, Integer> map = new TreeMap<>();


TreeMap automatically time points ko sorted order mein rakhta hai.*/
 TreeMap<Integer,Integer> map;
    public MyCalendarTwo() {
   map= new TreeMap<>();    
    }
    
    public boolean book(int startTime, int endTime) {
          // Step 1: Apply Difference Array updates
          map.put(startTime,map.getOrDefault(startTime,0)+1);
          map.put(endTime,map.getOrDefault(endTime,0)-1);
 // Step 2: Calculate Prefix Sum
 int active=0;
 for(int value: map.values()){
    active+=value;
    // Step 3: Check Triple Booking
    if(active>2){
         // Rollback the booking
         update(startTime,-1);
         update(endTime,1);
         return false;
    }
 }
 return true;
    }
    private void update(int time,int value){
        int newValue= map.get(time)+value;
        if(newValue==0){
            map.remove(time);

        }else{
            map.put(time,newValue);
        }
    }
}

/**
 * Your MyCalendarTwo object will be instantiated and called as such:
 * MyCalendarTwo obj = new MyCalendarTwo();
 * boolean param_1 = obj.book(startTime,endTime);
 */