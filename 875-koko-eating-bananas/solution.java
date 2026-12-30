// 8 ms | 47.6 MB
class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = 0;

        for(int pile : piles){
            right = Math.max(right, pile);
        }

        while(left < right){
            int mid = (left + right) / 2;

            int total_hours = 0;
            for(int pile : piles){
                int hour = (pile + mid - 1 ) / mid;
                total_hours = total_hours + hour;
            }
            if(total_hours > h){
                left = mid + 1;
            }
            else{
                right = mid;
            }
        }
        return left;
    }
}