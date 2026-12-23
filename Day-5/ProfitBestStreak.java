// package Day-5;

public class ProfitBestStreak {
   public static void main(String[] args) {
      int[] prices = {-2, 1, -3, 4, -1, 2, 1, -5};
      int maxProfit = 0;
      int currentProfit = 0;
      for (int i = 0; i < prices.length; i++) {
         currentProfit += prices[i];
         if (currentProfit < 0) {
            currentProfit = 0;
         }
         maxProfit = Math.max(maxProfit, currentProfit);
      }
      System.out.println("Maximum Profit: " + maxProfit);
   } 
}
