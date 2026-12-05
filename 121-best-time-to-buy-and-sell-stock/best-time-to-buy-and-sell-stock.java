class Solution {
    public int maxProfit(int[] prices) {
        if(prices.length == 1)
            return 0;
        int min=prices[0];
        int profit =0;
        for(int i=1;i<prices.length;i++){
            if(min > prices[i]){
                min = prices[i];
            }
            else{
                int a = prices[i] - min;
                if(profit < a){
                    profit = a;
                }
            }
        }
        return profit;
    }
}
