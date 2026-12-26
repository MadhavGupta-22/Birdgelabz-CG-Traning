import java.util.*;

public class Buy_Sell_Stock {
    public static void main(String[] args) {
        int[] stocks = {30, 15, 40, 60, 70, 12};

        int max = 0;
        int min = stocks[0];

        for(int i = 1; i<stocks.length; i++){
            max = Math.max(max, stocks[i]-min);
            min = Math.min(min, stocks[i]);
        }
        System.out.print(max);
    }
}