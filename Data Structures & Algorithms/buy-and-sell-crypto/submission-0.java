class Solution {
    public int maxProfit(int[] prices) {
     int n = prices.length;
     int cheapest = Integer.MAX_VALUE;
     int max_profit = 0;
    for(int i = 0 ; i<n ;i++){
        if(prices[i]<cheapest){
            cheapest = prices[i];
        }
        int profit = prices[i] - cheapest;
        if(profit>max_profit){
            max_profit = profit;
        }
    }
    return max_profit;
    


    }
}
