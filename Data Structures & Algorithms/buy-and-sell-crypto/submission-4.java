class Solution {
    public int maxProfit(int[] prices) {
        if(prices.length <= 1) return 0;

        int l = 0;
        int max = 0;

        for(int r = 1; r < prices.length; r++){
            if(prices[r] - prices[l] < 0)
                l = r;
            else
                max = Math.max(max, prices[r] - prices[l]);
        }

        return max;
    }
}
