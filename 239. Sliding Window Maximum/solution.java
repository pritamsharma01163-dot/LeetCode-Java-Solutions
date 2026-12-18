class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] ans = new int[n - k + 1];

        Deque<Integer> deque = new ArrayDeque<>();

        int index = 0;

        for (int right = 0; right < n; right++) {

            // Remove elements outside current window
            while (!deque.isEmpty() &&
                   deque.peekFirst() <= right - k) {
                deque.pollFirst();
            } 
            // Remove smaller elements from back
            while (!deque.isEmpty() &&
                   nums[deque.peekLast()] <= nums[right]) {
                deque.pollLast();
            }

            // Add current index
            deque.offerLast(right);

            // Store maximum
            if (right >= k - 1) {
                ans[index++] = nums[deque.peekFirst()];
            }
        }
     return ans;
    }
}