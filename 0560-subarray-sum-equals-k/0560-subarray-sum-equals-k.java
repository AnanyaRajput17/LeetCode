class Solution {
    public int subarraySum(int[] nums, int k) {
        int left = 0;
        
        int count = 0;
        int n = nums.length;
        int sum = 0;
        Map<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        while(left<n){
            sum+=nums[left];
            if(map.containsKey(sum-k)){
                
                count+=map.get(sum-k);
            }
            map.put(sum,map.getOrDefault(sum,0)+1);
            left++;
        }
        return count;
    }
}