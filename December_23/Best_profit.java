package December_23;
public class Best_profit {
    public static void main(String[] args) {
        int[] prices = {70, 15, 50, 30, 65, 40};
        int minPrice = prices[0];
        int maxProfit = 0;
        int bestBuy = prices[0];
        int bestSell = prices[0];
        for (int i = 1; i < prices.length; i++) {
            int currentPrice = prices[i];
            if (currentPrice < minPrice) {
                minPrice = currentPrice;
            } else if (currentPrice - minPrice > maxProfit) {
                maxProfit = currentPrice - minPrice;
                bestBuy = minPrice;
                bestSell = currentPrice;
            }
        }
        if (maxProfit > 0) {
            System.out.println("Best Trade Profit: Rs " + maxProfit + 
                               " (Buy @ Rs " + bestBuy + ", Sell @ Rs " + bestSell + ")");
        } else {
            System.out.println("Best Trade Profit: Rs 0 (No profitable trade possible)");
        }
    }
}