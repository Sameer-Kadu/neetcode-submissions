class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = 0;
        double totalHour = 0;
        int ans = 0;

        for (int i =0;i<piles.length;i++){
            if(high < piles[i]){
                high = piles[i];
            }
        }

        while (high >= low){
           int mid = (low+high)/2;
            totalHour = cal(piles, mid);

            if(totalHour <= h){
                ans = mid;
                high = mid-1;
            }else{
                low = mid+1;
            }
        }

       return ans;
    }

    public double cal(int[] piles, int mid){
        double totalHr = 0;

        for(int i=0;i<piles.length;i++){
            totalHr = totalHr + (piles[i] + mid - 1) / mid;
        }
        return totalHr;
    }
}
