class Solution {
    public int maxProfit(int[] prices) {
        int min=prices[0];
        int max =0;
        int diff =0;
        int maxdiff =0;
        for(int i=1;i<prices.length;i++){
            if(prices[i]<min){
                min=prices[i];
            }else if (prices[i]>prices[i-1]){
                max = prices[i];
                diff = max-min;
            }
            maxdiff = Math.max(maxdiff,diff);
        }
        return maxdiff;
    }
}
