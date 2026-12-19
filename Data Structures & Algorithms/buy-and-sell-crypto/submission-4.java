class Solution {
    public int maxProfit(int[] prices) {
        int buy=0,sell=1;
        int maxprofit=0;
        if(prices.length==0 || prices.length==1) 
            return 0;

        while(sell<prices.length){
            int profit=prices[sell]-prices[buy];
            maxprofit=profit>maxprofit?profit:maxprofit;
            if(prices[sell]<prices[buy]){
                buy=sell;
            }
            sell++;
        }
        return maxprofit;
    }
}
