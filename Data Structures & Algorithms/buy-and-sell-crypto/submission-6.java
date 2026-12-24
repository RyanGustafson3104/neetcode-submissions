class Solution {
    public int maxProfit(int[] prices) {
        int l = 0;
        int max = 0;

        for(int r = 1; r < prices.length; r++){
            final int low = prices[l];
            final int high = prices[r];
            if(high - low < 0)
                l = r;
            else
                max = Math.max(max, high - low);
        }

        return max;
    }
}
