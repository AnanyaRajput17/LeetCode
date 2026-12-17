class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int start=0;
        int end = 0;
        int n = nums.length;
        int max = Integer.MIN_VALUE;
        int sum = 0;

        while(end<n){
            sum+=nums[end];
            if(end-start+1<k) {
                
                end++;
            }
            else{
                max = Math.max(max,sum);
                sum-=nums[start];
                start++;
                end++;
            }
        }
        return (double)max/k;
    }
}