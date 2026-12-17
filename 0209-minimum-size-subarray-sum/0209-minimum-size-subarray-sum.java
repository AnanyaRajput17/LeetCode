class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int start=0;
        int end=0;
        int n = nums.length;
        int length = Integer.MAX_VALUE;
        int sum = 0;
        while(end<n){
            sum += nums[end];
            while(sum>= target){
                int l = end-start+1;
                length = Math.min(length,l);
                sum-=nums[start];
                start++;
            }
           end++;
        }

        return length == Integer.MAX_VALUE ? 0 : length;
    }
}