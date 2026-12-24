class Solution {
    public int maxProfit(int[] prices) {
       int left = 0;
       int best = 0;
       for(int right = 0; right < prices.length; right++){
        if (prices[right] < prices [left]){
            left = right;
        }
        int profit = prices [right]- prices[left];
        if (profit > best){
            best = profit;
        }
       } 
       return best;
    }
}
