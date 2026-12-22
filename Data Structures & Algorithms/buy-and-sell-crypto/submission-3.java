class Solution {
    public int maxProfit(int[] prices) {
        int low = 0;
        int high = 1;
        int max = 0;

        while(high < prices.length){
            if(prices[high] > prices[low])
                max = Math.max(max, prices[high] - prices[low]);
            else
                low = high;
            
            high++;
        }

        return max;
    }
}
