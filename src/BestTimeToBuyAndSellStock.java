import java.util.Arrays;
import java.util.Collections;

public class BestTimeToBuyAndSellStock {

    public static void main(String[] args) {

        int[] prices = new int[]{7,6,4,3,1};
        System.out.println(maxProfit(prices));
    }

    public static int maxProfit(int[] prices) {
        int min = prices[0];
        int max = 0 ;
        for(int i = 0; i<prices.length;i++){
            if(prices[i]<min){
                min = prices[i];
            }
            else if(prices[i]-min>max){
                max = prices[i]-min;
            }
        }
        return max;
    }
}
