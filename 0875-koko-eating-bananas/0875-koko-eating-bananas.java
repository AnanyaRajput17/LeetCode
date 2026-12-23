class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = 0;
        int sum =0;
        for(int x:piles){
            right=Math.max(right,x);
            sum+=x;
        }
        if(piles.length==h)return right;
        
        int speed = 0;
        while(left<=right){
            int mid = left+(right-left)/2;
            if(calspeed(piles,h,mid)){
                speed = mid;
                right = mid-1;
            }
            else
            {
                left = mid+1;
            }
        }
        return speed;
    }
    public static boolean calspeed(int[] piles, int hours, int mid) {
    long totalHours = 0; 
    for (int pile : piles) {
        
        totalHours += (long)(pile + mid - 1) / mid;
    }
    return totalHours <= (long)hours;
}
}
