class Solution {
    public int shortestSubarray(int[] nums, int k) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        Deque<Integer> queue = new ArrayDeque<>();
        int length = Integer.MAX_VALUE;

        for (int i = 0; i <= n; i++) {
            // Check and pop from the FRONT (smallest prefix sum)
            while (!queue.isEmpty() && prefix[i] - prefix[queue.peekFirst()] >= k) {
                length = Math.min(length, i - queue.pollFirst());
            }

            // Pop from the BACK to keep prefix sums strictly increasing
            while (!queue.isEmpty() && prefix[i] <= prefix[queue.peekLast()]) {
                queue.pollLast();
            }

            // Add to the BACK
            queue.offerLast(i);
        }

        return length == Integer.MAX_VALUE ? -1 : length;
    }
}